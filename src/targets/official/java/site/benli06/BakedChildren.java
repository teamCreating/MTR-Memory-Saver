package site.benli06;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.LinkedHashMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/** Keep the original mapping, duplicate-key policy, order and concrete result type. */
public final class BakedChildren {
    private BakedChildren() {}

    public static <T, K, V> Collector<T, ?, Object2ObjectArrayMap<K, V>> ordered(
            Function<T, K> key, Function<T, V> value, BinaryOperator<V> merge) {
        return Collectors.collectingAndThen(
                Collectors.toMap(key, value, merge, LinkedHashMap<K, V>::new),
                entries -> new Object2ObjectArrayMap<>(entries.keySet().toArray(), entries.values().toArray()));
    }
}
