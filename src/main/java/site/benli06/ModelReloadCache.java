package site.benli06;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mtr.model.ModelLoaderBase;
import site.benli06.mixin.ModelLoaderAccess;

/** At most one previous registration. Values are CPU sources, never live vehicle facades. */
final class ModelReloadCache<V> {
    record Key(String model, String texture, boolean flipV, java.util.Set<String> displays) {
        Key(String model, String texture, boolean flipV) { this(model, texture, flipV, java.util.Set.of()); }
        Key { displays = java.util.Set.copyOf(displays); }
    }
    record Material(String name, String digest) {}
    record Entry<V>(String digest, List<Material> materials, V source, long weight) {
        Entry { materials = List.copyOf(materials); }
        boolean matches(List<Material> current, boolean complete) { return complete && materials.equals(current); }
    }

    static long weight(ModelLoaderBase source, ModelReloadCache.Key key, List<ModelReloadCache.Material> deps) {
        long weight = 1024L + 2L * (key.model().length() + key.texture().length());
        for (var dep : deps) weight += 256L + 2L * dep.name().length();
        for (String name : key.displays()) weight += 96L + 2L * name.length();
        var access = (ModelLoaderAccess) source;
        for (var parts : access.displays().values()) weight += 256L + 1024L * parts.size();
        for (var entry : access.meshes().entrySet()) {
            var group = entry.getValue();
            weight += 512L + 2L * entry.getKey().length() + 80L * group.boxes.size();
            var mesh = ((PackedModelGroupAccess<?>) (Object) group).packedMeshStore();
            for (var textures : mesh.groups().values()) {
                weight += 256;
                for (var vertices : textures.values()) weight += 256L + vertices.payloadBytes();
            }
        }
        return weight;
    }

    private final long budget;
    private Map<Key, Entry<V>> previous = new HashMap<>(), next = new HashMap<>();
    private long generation, used, hits;
    private boolean active;

    ModelReloadCache(long budget) { this.budget = budget; }

    synchronized void begin() {
        generation++;
        // An abandoned registration cannot seed a later one.
        previous = active ? new HashMap<>() : next;
        next = new HashMap<>();
        used = previous.values().stream().mapToLong(Entry::weight).sum();
        active = true;
        hits = 0;
    }

    synchronized long weight() { return used; }

    synchronized long generation() { return generation; }

    synchronized Entry<V> take(long epoch, Key key, String digest) {
        if (!active || epoch != generation) return null;
        Entry<V> entry = previous.remove(key);
        if (entry == null) return null;
        used -= entry.weight();
        return entry.digest().equals(digest) ? entry : null;
    }

    synchronized void remember(long epoch, Key key, Entry<V> entry, boolean reused) {
        if (!active || epoch != generation) return;
        if (reused) hits++;
        if (entry.weight() <= 0 || entry.weight() > budget - used) return;
        if (next.putIfAbsent(key, entry) == null) used += entry.weight();
    }

    synchronized long finish() {
        previous.clear();
        active = false;
        return hits;
    }
}
