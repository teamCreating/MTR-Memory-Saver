package site.benli06.mixin;

import org.mtr.mod.resource.ModelPropertiesPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Parses legacy color settings without constructing exceptions for fallback values. */
@Mixin(value = ModelPropertiesPart.class, remap = false)
abstract class LegacyColorParserMixin {
    @Redirect(method = "parseColor(Ljava/lang/String;I)I", at = @At(value = "INVOKE",
            target = "Ljava/lang/Integer;parseInt(Ljava/lang/String;I)I"))
    private static int parseColorOrDefault(String value, int radix, String colorArgument, int fallback) {
        if (value == null || value.isEmpty()) {
            return fallback;
        }

        char sign = value.charAt(0);
        boolean negative = sign == '-';
        int start = negative || sign == '+' ? 1 : 0;
        if (start == value.length()) {
            return fallback;
        }

        long limit = negative ? -(long) Integer.MIN_VALUE : Integer.MAX_VALUE;
        long magnitude = 0;
        for (int index = start; index < value.length(); index++) {
            int digit = Character.digit(value.charAt(index), radix);
            if (digit < 0) {
                return fallback;
            }
            magnitude = magnitude * radix + digit;
            if (magnitude > limit) {
                return fallback;
            }
        }
        return (int) (negative ? -magnitude : magnitude);
    }
}
