package site.benli06;

import java.util.Set;
import java.util.function.Function;
import java.util.concurrent.CompletableFuture;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.resources.ResourceLocation;
import org.mtr.model.ModelLoaderBase;
import site.benli06.mixin.ModelLoaderAccess;
import org.mtr.resource.CustomResourceTools;

/** Each facade retains the display groups its property-dependent build can consume. */
public final class SharedBlockbenchLoader extends ModelLoaderBase implements DisplayRetention.Loader {
    // Only the three vehicle constructors synchronously provide properties after the factory call.
    public static ModelLoaderBase vehicle(String model, String texture, SnapshotResourceProvider provider, boolean flipV) {
        var modelId = CustomResourceTools.formatIdentifierWithDefault(model, "bbmodel");
        var textureId = CustomResourceTools.formatIdentifierWithDefault(texture, "png");
        return new SharedBlockbenchLoader(textureId, modelId.toString(),
                names -> SharedBlockbenchCache.request(modelId, textureId, provider, flipV, names));
    }

    private Set<String> displayNames;
    private Function<Set<String>, CompletableFuture<ModelLoaderBase>> deferred;
    private volatile Throwable failure;
    private final String resourceId;

    SharedBlockbenchLoader(ResourceLocation texture, CompletableFuture<ModelLoaderBase> source, String resourceId) {
        super(texture, VertexFormat.Mode.QUADS);
        this.resourceId = resourceId;
        subscribe(source);
    }

    SharedBlockbenchLoader(ResourceLocation texture, String resourceId,
                           Function<Set<String>, CompletableFuture<ModelLoaderBase>> deferred) {
        super(texture, VertexFormat.Mode.QUADS);
        this.resourceId = resourceId;
        this.deferred = deferred;
    }

    private void subscribe(CompletableFuture<ModelLoaderBase> source) {
        source.whenComplete((loaded, error) -> {
            synchronized (this) {
                if (error != null) { failed(error); return; }
                try {
                    ModelLoaderAccess data = (ModelLoaderAccess) loaded;
                    data.meshes().forEach(this::addModel);
                    data.displays().forEach((name, parts) -> {
                        if (displayNames == null || displayNames.contains(name)) addModelDisplayParts(name, parts);
                    });
                    setModelLoaded();
                } catch (Throwable publicationError) { failed(publicationError); }
            }
        });
    }

    private void failed(Throwable error) {
        failure = error;
        if (!(error instanceof java.util.concurrent.CancellationException))
            org.mtr.MTR.LOGGER.error("Shared Blockbench loader failed for {}", resourceId, error);
    }
    public Throwable failure() { return failure; }

    @Override public synchronized void selectDisplays(Set<String> names) {
        displayNames = Set.copyOf(names);
        if (deferred != null) {
            var start = deferred;
            deferred = null;
            subscribe(start.apply(displayNames));
        }
        DisplayRetention.retain(((ModelLoaderAccess) (Object) this).displays(), displayNames);
    }
}
