package site.benli06;

import java.io.InputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.mtr.MTR;
import org.mtr.model.ModelLoaderBase;
import org.mtr.model.ObjModelLoader;
import org.mtr.resource.CustomResourceTools;
import org.mtr.resource.ResourceProvider;
import org.mtr.libraries.de.javagl.obj.Obj;
import org.mtr.libraries.de.javagl.obj.ObjReader;
import org.mtr.libraries.de.javagl.obj.Mtl;
import org.mtr.libraries.de.javagl.obj.MtlReader;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;

/** Admits descriptors before reading OBJ input; material dependencies are not content-aliased. */
public final class StreamedObjCache {
    private static final GenerationWorkCache<ResourceSourceKey, ResourceSourceKey, ModelLoaderBase> CACHE =
            new GenerationWorkCache<>(ReadAdmission.positiveProperty("mtr.memory.parsers", 2),
                    ReadAdmission.positiveProperty("mtr.memory.parseQueue", 64),
                    Duration.ofSeconds(ReadAdmission.positiveProperty("mtr.memory.parseTimeoutSeconds", 300)),
                    ReadAdmission.GLOBAL, ModelLoaderBase::parseStarted, ModelLoaderBase::parseFinished);
    // An unchanged entry points at the same packed groups already used by the facades.
    // Bound the extra lifetime if packs are replaced or removed on the next reload.
    private static final ModelReloadCache<ModelLoaderBase> RELOAD = new ModelReloadCache<>(
            Boolean.getBoolean("mtr.memory.disableObjReuse") ? 0 : Math.min(256L << 20, Runtime.getRuntime().maxMemory() / 12));
    private static final Semaphore LARGE = new Semaphore(1, true);
    private static final long LARGE_UNITS = Math.min(8L << 20, Runtime.getRuntime().maxMemory() / 384);
    private static final AtomicInteger pipelined = new AtomicInteger();

    private StreamedObjCache() {}

    public static ModelLoaderBase get(String model, String texture, SnapshotResourceProvider provider, boolean flipV) {
        var defaultTexture = CustomResourceTools.formatIdentifierWithDefault(texture, "png");
        var modelId = CustomResourceTools.formatIdentifierWithDefault(model, "obj");
        var key = new ResourceSourceKey(provider.delegate(), model, texture, flipV);
        long epoch = RELOAD.generation();
        var reuseKey = new ModelReloadCache.Key(model, defaultTexture.toString(), flipV);
        var future = CACHE.get(key, () -> {
            var captured = provider.snapshot(modelId);
            if (captured.isPresent()) {
                var snapshot = captured.get();
                try {
                    return new GenerationWorkCache.Prepared<>(key,
                            () -> load(snapshot, null, reuseKey, defaultTexture, provider, epoch), snapshot);
                } catch (Throwable error) {
                    try { snapshot.close(); }
                    catch (Throwable close) { if (close != error) error.addSuppressed(close); }
                    throw error;
                }
            }
            String raw = provider.get(modelId);
            if (raw == null) throw new IllegalStateException("Missing OBJ resource: " + modelId);
            ReadAdmission.GLOBAL.checkLength(raw.length());
            return new GenerationWorkCache.Prepared<>(key, () -> load(null, raw, reuseKey, defaultTexture, provider, epoch));
        });
        return new SharedObjLoader(defaultTexture, future, modelId.toString());
    }

    private static ModelLoaderBase load(ResourceTextSnapshot snapshot, String raw, ModelReloadCache.Key key,
                                        ResourceLocation defaultTexture, SnapshotResourceProvider provider, long epoch) {
        String model = key.model();
        var prior = snapshot == null ? null : RELOAD.take(epoch, key, snapshot.digest());
        // The OBJ digest fixes the ordered list of MTL names, but not their current contents.
        // Resolve them once, using this generation's provider, even on a geometry hit.
        Materials resolved = null;
        if (prior != null) {
            resolved = readMaterials(prior.materials().stream().map(ModelReloadCache.Material::name).toList(), model, provider);
            if (prior.matches(resolved.dependencies, resolved.complete)) {
                closeSnapshot(snapshot, model);
                RELOAD.remember(epoch, key, prior, true);
                return prior.source();
            }
        }

        boolean large = (snapshot == null ? raw.length() : snapshot.length()) >= LARGE_UNITS;
        if (large) {
            try { LARGE.acquire(); }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new CancellationException("Interrupted waiting for large OBJ");
            }
        }
        try {
            Obj obj;
            try (InputStream input = openObj(snapshot, raw)) {
                // Keep the native InputStream entry point, including its US-ASCII decoding.
                obj = ObjReader.read(input);
            }
            if (snapshot != null) closeSnapshot(snapshot, model);
            if (resolved == null) resolved = readMaterials(obj.getMtlFileNames(), model, provider);
            Function<String, ResourceLocation> textures = name -> texture(model, defaultTexture, name);
            var source = new ObjModelLoader(defaultTexture);
            ((ObjModelAssembly) (Object) source).assemble(obj, resolved.values, textures, key.flipV());
            if (snapshot != null && resolved.complete) {
                long weight = ModelReloadCache.weight(source, key, resolved.dependencies);
                RELOAD.remember(epoch, key, new ModelReloadCache.Entry<>(snapshot.digest(), resolved.dependencies, source, weight), false);
            }
            return source;
        } catch (IOException error) { throw new UncheckedIOException(model, error); }
        finally { if (large) LARGE.release(); }
    }

    private static InputStream openObj(ResourceTextSnapshot snapshot, String raw) throws IOException {
        if (snapshot == null) return IOUtils.toInputStream(raw, StandardCharsets.UTF_8);
        InputStream input = snapshot.utf8Stream();
        if (snapshot.length() < 256 * 1024 || Boolean.getBoolean("mtr.memory.disableObjReadAhead")) return input;
        try {
            var ahead = new ObjReadAhead(input);
            pipelined.incrementAndGet();
            return ahead;
        } catch (Throwable error) {
            try { input.close(); } catch (Throwable close) { if (close != error) error.addSuppressed(close); }
            throw error;
        }
    }

    private static void closeSnapshot(ResourceTextSnapshot snapshot, String model) {
        try { snapshot.close(); }
        catch (IOException e) { throw new UncheckedIOException(model, e); }
    }

    private static final class Materials {
        final Object2ObjectOpenHashMap<String, Mtl> values = new Object2ObjectOpenHashMap<>();
        final List<ModelReloadCache.Material> dependencies = new ArrayList<>();
        boolean complete = true;
    }

    static Object2ObjectOpenHashMap<String, Mtl> materials(Obj obj, String model, SnapshotResourceProvider provider) {
        return readMaterials(obj.getMtlFileNames(), model, provider).values;
    }

    private static Materials readMaterials(Iterable<String> names, String model, SnapshotResourceProvider provider) {
        var result = new Materials();
        for (String name : names) {
            try {
                var id = CustomResourceTools.getResourceFromSamePath(model, materialPath(name), "mtl");
                var captured = provider.snapshot(id);
                if (captured.isPresent()) {
                    try (var snapshot = captured.get(); var input = snapshot.utf8Stream()) {
                        for (Mtl material : MtlReader.read(input)) result.values.put(material.getName(), material);
                        result.dependencies.add(new ModelReloadCache.Material(name, snapshot.digest()));
                    }
                } else {
                    result.complete = false;
                    String raw = provider.get(id);
                    if (raw != null) ReadAdmission.GLOBAL.checkLength(raw.length());
                    try (var input = IOUtils.toInputStream(raw, StandardCharsets.UTF_8)) {
                        for (Mtl material : MtlReader.read(input)) result.values.put(material.getName(), material);
                    }
                }
            } catch (CancellationException error) { throw error; }
            catch (Exception error) {
                result.complete = false;
                // Native MTL parsing logs an Exception and continues; Errors still escape.
                MTR.LOGGER.error("Failed to parse MTL file [{}] referenced by OBJ model", name, error);
            }
        }
        return result;
    }

    static String materialPath(String name) { return name.replace("\\\\", "/").replace("\\", "/"); }
    static ResourceLocation texture(String model, ResourceLocation fallback, String name) {
        if (name == null || name.isEmpty()) return ResourceLocation.fromNamespaceAndPath("mtr", "textures/block/white.png");
        return name.equals("default.png") ? fallback : CustomResourceTools.getResourceFromSamePath(model, name, "png");
    }
    public static boolean hasLargeWorkingSet() {
        return RELOAD.weight() + SharedBlockbenchCache.retainedMeshWeight() >= Runtime.getRuntime().maxMemory() / 8;
    }

    public static void beginReload() { CACHE.beginReload(); RELOAD.begin(); pipelined.set(0); }
    public static void finishRegistration() {
        CACHE.finishRegistration();
        MTR.LOGGER.info("MTR texture uploads avoided since last registration: {}", TextureStamp.takeReuses());
        MTR.LOGGER.info("MTR OBJ pipeline: {} meshes reused, {} read-ahead streams", RELOAD.finish(), pipelined.get());
    }
    public static GenerationWorkCache.Statistics statistics() { return CACHE.statistics(); }
    public static void report() {
        var s = CACHE.statistics();
        MTR.LOGGER.info("MTR streamed OBJ: {} requests, {} path hits, {} parses, {} failures, {} pending, {} outstanding, {} queued",
                s.requests(), s.pathHits(), s.uniqueParses(), s.failures(), s.pending(), s.outstanding(), s.queued());
    }
}
