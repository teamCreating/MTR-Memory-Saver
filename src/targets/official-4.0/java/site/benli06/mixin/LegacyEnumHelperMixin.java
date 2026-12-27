package site.benli06.mixin;

import org.mtr.core.tool.EnumHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import site.benli06.LegacyEnumLookup;

@Mixin(value = EnumHelper.class, remap = false)
interface LegacyEnumHelperMixin {
    /**
     * @author A-BenLi06
     * @reason Legacy resource parsing frequently supplies absent or unrecognized enum names.
     */
    @Overwrite
    static <T extends Enum<T>> T valueOf(T fallback, String name) {
        return LegacyEnumLookup.valueOf(fallback, name);
    }
}
