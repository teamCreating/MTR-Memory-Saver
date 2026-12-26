package site.benli06;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.zip.Deflater;
import org.mtr.model.StoredVertexData;

/** Lossless parsed vertex storage; decompression uses a bounded temporary buffer. */
public final class PackedVertices {
    @FunctionalInterface
    public interface Sink {
        void vertex(float x, float y, float z, int argb, float u, float v,
                    float normalX, float normalY, float normalZ);
    }
    private record Block(int count, byte[] bytes) {}
    private static final int RECORD_BYTES = 9 * Integer.BYTES;
    // Keep even incompressible block output below the usual G1 humongous threshold.
    private static final int BLOCK_VERTICES = 6144;
    private static final int STRIDE = BLOCK_VERTICES * Integer.BYTES;
    private static final ArrayBlockingQueue<Writer> WRITERS = new ArrayBlockingQueue<>(2);
    private static final ArrayBlockingQueue<Decoder> READERS = new ArrayBlockingQueue<>(2);
    private Block first;
    private ArrayList<Block> additional;
    private int size;

    public int size() { return size; }

    public long payloadBytes() {
        long total = first == null ? 0 : first.bytes().length;
        if (additional != null) for (Block block : additional) total += block.bytes().length;
        return total;
    }

    public void append(List<StoredVertexData> vertices) {
        if (!vertices.isEmpty()) write(sink -> vertices.forEach(v -> sink.vertex(
                v.x(), v.y(), v.z(), v.color().getRGB(), v.u(), v.v(),
                v.normalX(), v.normalY(), v.normalZ())));
    }

    void write(Consumer<Sink> source) {
        Writer writer = WRITERS.poll();
        if (writer == null) writer = new Writer();
        try {
            writer.destination = this;
            source.accept(writer);
            writer.flush();
        } finally {
            writer.destination = null;
            writer.used = 0;
            writer.zip.reset();
            if (!WRITERS.offer(writer)) writer.zip.end();
        }
    }

    public void appendTransformed(PackedVertices source, double x, double y, double z, boolean flip) {
        if (source.size() == 0) return;
        int factor = flip ? -1 : 1;
        // The release casts offsets to float before addition, including signed-zero behavior.
        // Preserve block boundaries even for nested transforms and self-appends.
        int more = source.additional == null ? 0 : source.additional.size();
        transform(source.first, x, y, z, factor);
        for (int i = 0; i < more; i++) transform(source.additional.get(i), x, y, z, factor);
    }

    private void transform(Block block, double x, double y, double z, int factor) {
        write(sink -> decode(block, (vx, vy, vz, color, u, v, nx, ny, nz) ->
                sink.vertex(vx * factor + (float) x, vy + (float) y, vz * factor + (float) z,
                        color, u, v, nx * factor, ny, nz * factor)));
    }

    public void emit(Sink sink) {
        if (first != null) decode(first, sink);
        if (additional != null) for (Block block : additional) decode(block, sink);
    }

    private void add(Block block) {
        int nextSize = Math.addExact(size, block.count());
        if (first == null) first = block;
        else {
            if (additional == null) additional = new ArrayList<>(2);
            additional.add(block);
        }
        size = nextSize;
    }

    // Store each attribute contiguously. Repeated coordinates, normals and colors
    // can then share DEFLATE matches without quantization or a per-vertex object.
    private static final class Writer implements Sink {
        final Deflater zip = new Deflater(Deflater.BEST_SPEED);
        final ByteBuffer columns = ByteBuffer.allocate(BLOCK_VERTICES * RECORD_BYTES);
        final byte[] compact = new byte[BLOCK_VERTICES * RECORD_BYTES];
        final byte[] output = new byte[compact.length + 1024];
        PackedVertices destination;
        int used;

        public void vertex(float x, float y, float z, int argb, float u, float v,
                           float nx, float ny, float nz) {
            int p = used * Integer.BYTES;
            columns.putFloat(p, x).putFloat(p + STRIDE, y).putFloat(p + 2 * STRIDE, z)
                    .putInt(p + 3 * STRIDE, argb).putFloat(p + 4 * STRIDE, u).putFloat(p + 5 * STRIDE, v)
                    .putFloat(p + 6 * STRIDE, nx).putFloat(p + 7 * STRIDE, ny).putFloat(p + 8 * STRIDE, nz);
            if (++used == BLOCK_VERTICES) flush();
        }

        void flush() {
            if (used == 0) return;
            byte[] data = columns.array();
            if (used < BLOCK_VERTICES) {
                int bytes = used * Integer.BYTES;
                for (int i = 0; i < 9; i++) System.arraycopy(data, i * STRIDE, compact, i * bytes, bytes);
                data = compact;
            }
            zip.reset();
            zip.setInput(data, 0, used * RECORD_BYTES);
            zip.finish();
            int length = 0;
            while (!zip.finished()) {
                int written = zip.deflate(output, length, output.length - length);
                if (written == 0) throw new IllegalStateException("Vertex compression stalled");
                length += written;
            }
            destination.add(new Block(used, Arrays.copyOf(output, length)));
            used = 0;
        }
    }

    private static final class Decoder {
        final Inflater zip = new Inflater();
        final ByteBuffer data = ByteBuffer.allocate(BLOCK_VERTICES * RECORD_BYTES);
    }

    private static void decode(Block block, Sink sink) {
        Decoder decoder = READERS.poll();
        if (decoder == null) decoder = new Decoder();
        Inflater zip = decoder.zip;
        ByteBuffer data = decoder.data;
        try {
            zip.setInput(block.bytes());
            int length = zip.inflate(data.array());
            if (length != block.count() * RECORD_BYTES || !zip.finished() || zip.getRemaining() != 0)
                throw new IllegalStateException("Invalid vertex block length");
            int stride = block.count() * Integer.BYTES;
            for (int p = 0; p < stride; p += Integer.BYTES) sink.vertex(
                    data.getFloat(p), data.getFloat(p + stride), data.getFloat(p + 2 * stride),
                    data.getInt(p + 3 * stride), data.getFloat(p + 4 * stride), data.getFloat(p + 5 * stride),
                    data.getFloat(p + 6 * stride), data.getFloat(p + 7 * stride), data.getFloat(p + 8 * stride));
        } catch (DataFormatException error) {
            throw new IllegalStateException("Invalid vertex block", error);
        } finally {
            zip.reset();
            if (!READERS.offer(decoder)) zip.end();
        }
    }
}
