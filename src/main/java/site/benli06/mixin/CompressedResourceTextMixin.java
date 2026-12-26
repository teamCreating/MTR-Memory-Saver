package site.benli06.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Unique;
import site.benli06.ReloadEvents;
import site.benli06.CompressedResourceTextCache;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import org.mtr.MTR;
import org.mtr.client.CustomResourceLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CustomResourceLoader.class, remap = false)
abstract class CompressedResourceTextMixin {
    @Unique private static final ReloadEvents mtrMemoryEvents =
            new ReloadEvents(System::nanoTime, GLFW::glfwPollEvents);

    @Redirect(target = @Desc(value = "readResource", args = ResourceLocation.class, ret = String.class),
            at = @At(value = "INVOKE", target = "Ljava/util/concurrent/ConcurrentMap;computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;"))
    private static Object read(ConcurrentMap<String, String> nativeCache, Object key, Function<String, String> reader) {
        mtrMemoryEvents.betweenReads();
        return CompressedResourceTextCache.get((String) key, reader);
    }

    @Inject(method = "reload", at = @At("HEAD"))
    private static void begin(CallbackInfo callback) {
        CompressedResourceTextCache.clear();
        if (RenderSystem.isOnRenderThread() && !Boolean.getBoolean("mtr.memory.disableEventPolling")) {
            mtrMemoryEvents.begin();
        }
    }

    @Inject(method = "reload", at = @At("RETURN"))
    private static void finish(CallbackInfo callback) {
        int polls = mtrMemoryEvents.finish();
        long[] stats = CompressedResourceTextCache.statistics();
        long[] budget = CompressedResourceTextCache.budgetStatistics();
        long[] activity = CompressedResourceTextCache.activity();
        CompressedResourceTextCache.clear();
        MTR.LOGGER.info("MTR reload window event polls: {}", polls);
        MTR.LOGGER.info("MTR compressed text: {} entries, {} compressed, {} input code units, {} packed bytes, {} uncompressed code units; cache released",
                stats[0], stats[1], stats[2], stats[3], stats[4]);
        MTR.LOGGER.info("MTR resource text budget: {} bytes, {} retained weight, {} peak admitted weight, {} evictions",
                budget[0], budget[1], budget[2], budget[3]);
        MTR.LOGGER.info("MTR resource text activity: {} reads, {} hits, {} unpacks, {} compression attempts, {} bypasses, {} failures, {} pending; {} active read scopes, peak {}",
                activity[0], activity[1], activity[2], activity[3], activity[4], activity[5], activity[6],
                site.benli06.ReadAdmission.GLOBAL.active(), site.benli06.ReadAdmission.GLOBAL.peak());
    }
}
