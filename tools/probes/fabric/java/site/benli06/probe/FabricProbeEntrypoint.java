package site.benli06.probe;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.client.Minecraft;

public final class FabricProbeEntrypoint implements ClientModInitializer {
    private static PerformanceProbe performance;

    @Override
    public void onInitializeClient() {
        performance = new PerformanceProbe();
        var lifecycle = new LoaderLifecycleProbe();
        var observer = new PackagedClientObservation();
        ClientTickEvents.END_CLIENT_TICK.register(observer::tick);
        ClientTickEvents.END_CLIENT_TICK.register(lifecycle::tick);
        ServerTickEvents.START_SERVER_TICK.register(server -> performance.beforeTick());
        ServerTickEvents.END_SERVER_TICK.register(server -> performance.afterTick());
    }

    public static void onRenderFrame(Minecraft client) {
        if (performance != null) performance.frame(client);
    }
}
