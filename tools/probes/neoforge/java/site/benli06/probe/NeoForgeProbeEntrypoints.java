package site.benli06.probe;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class NeoForgeProbeEntrypoints {
    private NeoForgeProbeEntrypoints() {}

    @Mod(value = "mtr_memory_loader_probe", dist = Dist.CLIENT)
    public static final class Lifecycle {
        public Lifecycle() {
            var probe = new LoaderLifecycleProbe();
            NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> probe.tick(Minecraft.getInstance()));
        }
    }

    @Mod(value = "mtr_packaged_client_observer", dist = Dist.CLIENT)
    public static final class PackagedClient {
        public PackagedClient() {
            var probe = new PackagedClientObservation();
            NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> probe.tick(Minecraft.getInstance()));
        }
    }

    @Mod(value = "vehicle_performance_probe", dist = Dist.CLIENT)
    public static final class Performance {
        public Performance() {
            var probe = new PerformanceProbe();
            NeoForge.EVENT_BUS.addListener((RenderFrameEvent.Pre event) -> probe.frame(Minecraft.getInstance()));
            NeoForge.EVENT_BUS.addListener((ServerTickEvent.Pre event) -> probe.beforeTick());
            NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post event) -> probe.afterTick());
        }
    }
}
