package site.benli06.probe.mixin;

import org.mtr.mod.client.CustomResourceLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import site.benli06.probe.LegacyAcceptanceProbe;

/** Observes the real MTR reload alongside stock and candidate clients. */
@Mixin(value = CustomResourceLoader.class, remap = false)
abstract class LegacyResourceEpochMixin {
    @Inject(method = "reload()V", at = @At("HEAD"))
    private static void observeStart(CallbackInfo callback) {
        LegacyAcceptanceProbe.reloadStarted();
    }

    @Inject(method = "reload()V", at = @At("RETURN"))
    private static void observeReturn(CallbackInfo callback) {
        LegacyAcceptanceProbe.reloadReturned();
    }
}
