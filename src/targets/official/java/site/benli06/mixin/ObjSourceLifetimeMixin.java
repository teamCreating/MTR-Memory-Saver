package site.benli06.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.mtr.client.CustomResourceLoader;
import site.benli06.ReloadHeapPolicy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import site.benli06.StreamedObjCache;

@Mixin(value = CustomResourceLoader.class, remap = false)
abstract class ObjSourceLifetimeMixin {
    @WrapMethod(method = "reload")
    private static void mtrMemory$registration(Operation<Void> original) {
        if (StreamedObjCache.hasLargeWorkingSet()) ReloadHeapPolicy.duringRegistration(() -> original.call());
        else original.call();
    }

    @Inject(method = "reload", at = @At("HEAD"))
    private static void begin(CallbackInfo callback) { StreamedObjCache.beginReload(); }
    @Inject(method = "reload", at = @At("RETURN"))
    private static void finish(CallbackInfo callback) {
        StreamedObjCache.report();
        StreamedObjCache.finishRegistration();
    }
}
