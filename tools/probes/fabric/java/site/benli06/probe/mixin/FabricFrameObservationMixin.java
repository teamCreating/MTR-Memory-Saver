package site.benli06.probe.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import site.benli06.probe.FabricProbeEntrypoint;

/** Samples immediately before the game's frame render, including title screens. */
@Mixin(Minecraft.class)
abstract class FabricFrameObservationMixin {
    @Inject(method = "runTick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/GameRenderer;render(Lnet/minecraft/client/DeltaTracker;Z)V"))
    private void observeRenderFrame(CallbackInfo callback) {
        FabricProbeEntrypoint.onRenderFrame(Minecraft.getInstance());
    }
}
