package site.benli06.probe;

import jdk.jfr.*;
import net.minecraft.client.Minecraft;

/** Observation only, installed exclusively in a copied performance instance. */
public final class PerformanceProbe {
    private long previousFrame;
    private Tick tick;

    @Name("mtrtest.ClientFrame") @Label("Client render frame interval")
    @StackTrace(false) public static final class Frame extends Event {
        public double intervalMs;
        public boolean inWorld;
        public boolean paused;
        public String screen;
    }

    @Name("mtrtest.ServerTick") @Label("Server tick event span")
    @StackTrace(false) public static final class Tick extends Event {}

    public PerformanceProbe() {
        if (!Boolean.getBoolean("mtr.memory.acceptance")) throw new IllegalStateException("Enable the isolated acceptance probe with -Dmtr.memory.acceptance=true");
    }

    void frame(Minecraft mc) {
        long now = System.nanoTime();
        if (previousFrame != 0) {
            Frame event = new Frame();
            if (event.isEnabled()) {
                event.intervalMs = (now - previousFrame) / 1e6;
                event.inWorld = mc.level != null;
                event.paused = mc.isPaused();
                event.screen = mc.screen == null ? "game" : mc.screen.getClass().getName();
                event.commit();
            }
        }
        previousFrame = now;
    }

    void beforeTick() {
        tick = new Tick();
        tick.begin();
    }

    void afterTick() {
        if (tick != null) {
            tick.end();
            tick.commit();
            tick = null;
        }
    }
}
