package site.benli06;

import java.util.HashMap;
import java.util.Map;

/** Indexes declared constants without retaining names that failed to match. */
public final class LegacyEnumLookup {
    private static final ClassValue<Map<String, Enum<?>>> CONSTANTS = new ClassValue<>() {
        @Override
        protected Map<String, Enum<?>> computeValue(Class<?> type) {
            Object[] values = type.getEnumConstants();
            if (values == null) {
                throw new IllegalArgumentException("Enum constants are unavailable for " + type.getName());
            }
            Map<String, Enum<?>> byName = new HashMap<>();
            for (Object value : values) {
                Enum<?> constant = (Enum<?>) value;
                byName.put(constant.name(), constant);
            }
            return Map.copyOf(byName);
        }
    };

    private LegacyEnumLookup() {}

    public static <T extends Enum<T>> T valueOf(T fallback, String name) {
        if (fallback == null || name == null) {
            return fallback;
        }
        try {
            Class<T> type = fallback.getDeclaringClass();
            Enum<?> constant = CONSTANTS.get(type).get(name);
            return constant == null ? fallback : type.cast(constant);
        } catch (Exception ignored) {
            return fallback;
        }
    }
}
