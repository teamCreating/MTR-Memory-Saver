package site.benli06;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** One outstanding page per admitted parser. Only the feeder touches the snapshot stream. */
public final class ObjReadAhead extends InputStream {
    private static final ExecutorService FEEDER = Executors.newSingleThreadExecutor(action -> {
        Thread thread = new Thread(action, "MTR-memory-OBJ-input");
        thread.setDaemon(true);
        return thread;
    });
    private static final int PAGE = 64 * 1024;
    private final InputStream source;
    private byte[] current = new byte[PAGE], next = new byte[PAGE];
    private int offset, limit;
    private CompletableFuture<Integer> pending;
    private boolean closed;

    public ObjReadAhead(InputStream source) {
        this.source = source;
        schedule(next);
    }

    private void schedule(byte[] target) {
        pending = CompletableFuture.supplyAsync(() -> {
            try {
                int used = 0;
                while (used < target.length) {
                    int n = source.read(target, used, target.length - used);
                    if (n < 0) break;
                    if (n == 0) throw new IOException("OBJ input made no progress");
                    used += n;
                }
                return used;
            }
            catch (IOException e) { throw new UncheckedIOException(e); }
        }, FEEDER);
    }

    private int awaitPage() throws IOException {
        var task = pending;
        pending = null;
        try { return task.join(); }
        catch (CompletionException e) {
            if (e.getCause() instanceof UncheckedIOException io) throw io.getCause();
            if (e.getCause() instanceof RuntimeException runtime) throw runtime;
            if (e.getCause() instanceof Error error) throw error;
            throw e;
        }
    }

    private boolean availablePage() throws IOException {
        if (closed) throw new IOException("OBJ input closed");
        if (offset < limit) return true;
        if (pending == null) return false;
        ReadAdmission.GLOBAL.checkLength(0);
        limit = awaitPage();
        offset = 0;
        byte[] swap = current;
        current = next;
        next = swap;
        if (limit == PAGE) schedule(next);
        return limit > 0;
    }

    @Override public int read() throws IOException {
        return availablePage() ? current[offset++] & 255 : -1;
    }

    @Override public int read(byte[] dst, int start, int length) throws IOException {
        Objects.checkFromIndexSize(start, length, dst.length);
        if (length == 0) return 0;
        if (!availablePage()) return -1;
        int count = Math.min(length, limit - offset);
        System.arraycopy(current, offset, dst, start, count);
        offset += count;
        return count;
    }

    @Override public void close() throws IOException {
        if (closed) return;
        closed = true;
        // Even on cancellation do not close the channel underneath a feeder.
        try (source) {
            if (pending != null) awaitPage();
        }
    }
}
