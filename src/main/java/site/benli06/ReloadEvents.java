package site.benli06;

import java.util.function.LongSupplier;

/** Service window messages between synchronous resource requests, outside cache locks. */
public final class ReloadEvents {
    private static final long INTERVAL_NANOS = 100_000_000L;
    private final LongSupplier clock;
    private final Runnable pump;
    private volatile Thread owner;
    private long last;
    private boolean polling;
    private int polls;

    public ReloadEvents(LongSupplier clock, Runnable pump) {
        this.clock = clock;
        this.pump = pump;
    }

    public void begin() {
        last = clock.getAsLong();
        polls = 0;
        owner = Thread.currentThread();
    }

    public void betweenReads() {
        if (Thread.currentThread() != owner || polling) return;
        long now = clock.getAsLong();
        if (now - last < INTERVAL_NANOS) return;
        polling = true;
        try {
            pump.run();
            polls++;
        } finally {
            last = clock.getAsLong();
            polling = false;
        }
    }

    public int finish() {
        owner = null;
        return polls;
    }
}
