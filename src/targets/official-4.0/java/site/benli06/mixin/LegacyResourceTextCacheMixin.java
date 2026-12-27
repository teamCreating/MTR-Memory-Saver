package site.benli06.mixin;

import org.mtr.mapping.holder.Identifier;
import org.mtr.mapping.mapper.ResourceManagerHelper;
import org.mtr.mod.Init;
import org.mtr.mod.Keys;
import org.mtr.mod.client.CustomResourceLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import site.benli06.CompressedResourceTextCache;

/** Replaces the unbounded default-provider String cache for the current native reload epoch. */
@Mixin(value = CustomResourceLoader.class, remap = false)
abstract class LegacyResourceTextCacheMixin {
    @Inject(method = "readResource(Lorg/mtr/mapping/holder/Identifier;)Ljava/lang/String;",
            at = @At("HEAD"), cancellable = true)
    private static void boundedResourceText(Identifier id, CallbackInfoReturnable<String> callback) {
        // The native debug branch has its own local-file lookup and cache lifetime.
        if (!Keys.DEBUG) {
            callback.setReturnValue(CompressedResourceTextCache.get(id.getNamespace() + ":" + id.getPath(),
                    key -> ResourceManagerHelper.readResource(id)));
        }
    }

    @Inject(method = "reload()V", at = @At("HEAD"))
    private static void beginReload(CallbackInfo callback) {
        CompressedResourceTextCache.clear();
    }

    @Inject(method = "reload()V", at = @At("RETURN"))
    private static void reportResourceText(CallbackInfo callback) {
        long[] budget = CompressedResourceTextCache.budgetStatistics();
        long[] activity = CompressedResourceTextCache.activity();
        // 4.0.5 may load more resources lazily while the current catalogue is in use.
        Init.LOGGER.info("MTR Memory Saver resource text: {} retained bytes of {}, {} reads, {} hits, {} evictions",
                budget[1], budget[0], activity[0], activity[1], budget[3]);
    }
}
