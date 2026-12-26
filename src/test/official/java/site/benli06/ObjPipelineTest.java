package site.benli06;

import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.mtr.libraries.de.javagl.obj.*;
import org.junit.jupiter.api.Timeout;

@Timeout(20)
class ObjPipelineTest {
    @Test void largeTextureRequiresSameBytesFlagsAndLiveId() throws Exception {
        byte[] png = java.nio.ByteBuffer.allocate(25).putLong(0x89504E470D0A1A0AL).putInt(13)
                .putInt(0x49484452).putInt(4096).putInt(2048).put((byte) 1).array();
        var start = new BufferedInputStream(new ByteArrayInputStream(png));
        assertTrue(TextureStamp.largePng(start));
        var hashed = TextureStamp.hashing(start);
        assertArrayEquals(png, hashed.readAllBytes());
        var stamp = new TextureStamp(2, true, false, TextureStamp.finish(hashed));
        assertTrue(stamp.matches(2, true, false, TextureStamp.hashing(new ByteArrayInputStream(png))));
        assertFalse(stamp.matches(3, true, false, TextureStamp.hashing(new ByteArrayInputStream(png))));
        assertFalse(stamp.matches(2, false, false, TextureStamp.hashing(new ByteArrayInputStream(png))));
        assertFalse(stamp.matches(2, true, true, TextureStamp.hashing(new ByteArrayInputStream(png))));
        png[24]++;
        assertFalse(stamp.matches(2, true, false, TextureStamp.hashing(new ByteArrayInputStream(png))));
        png[22] = 0;
        assertFalse(TextureStamp.largePng(new BufferedInputStream(new ByteArrayInputStream(png))));
    }

    @Test void independentCornerIndicesMatchNativeConversionAcrossSeams() throws Exception {
        String input = """
                v 0 0 0
                v 1 0 0
                v 1 1 0
                v 0 1 0
                vt 0 0
                vt 1 0
                vt 1 1
                vt 0 1
                vn 0 0 1
                vn 0 0 -1
                f 1/1/1 2/2/1 3/3/1
                f 3/1/2 2/4/2 1/3/2
                """;
        for (String extra : List.of("", "f 1/2/1 2/3/1 3/4/1 4/1/1")) {
            var source = ObjReader.read(new StringReader(input + extra));
            var expected = ObjUtils.convertToRenderable(source);
            var actual = ObjFaceInput.triangles(source);
            if (extra.isEmpty()) assertSame(source, actual);
            assertEquals(expected.getNumFaces(), actual.getNumFaces());
            for (int i = 0; i < expected.getNumFaces(); i++) {
                var a = expected.getFace(i);
                var b = actual.getFace(i);
                for (int j = 0; j < 3; j++) {
                    sameTuple(expected.getVertex(a.getVertexIndex(j)), actual.getVertex(b.getVertexIndex(j)));
                    sameTuple(expected.getTexCoord(a.getTexCoordIndex(j)), actual.getTexCoord(b.getTexCoordIndex(j)));
                    sameTuple(expected.getNormal(a.getNormalIndex(j)), actual.getNormal(b.getNormalIndex(j)));
                }
            }
        }
    }

    private static void sameTuple(FloatTuple a, FloatTuple b) {
        assertEquals(a.getDimensions(), b.getDimensions());
        for (int i = 0; i < a.getDimensions(); i++)
            assertEquals(Float.floatToRawIntBits(a.get(i)), Float.floatToRawIntBits(b.get(i)));
    }

    @Test void nativeModelPagesAndSpillsPreserveContentAndRepeatability() throws Exception {
        var admission = new ReadAdmission(1, 500_000);
        for (int length : new int[]{0, 1, 32767, 32768, 32769, 65536, 300001}) {
            String value = "a".repeat(length) + (length % 2 == 0 ? "" : "😀é中文");
            byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
            try (var snapshot = ResourceTextSnapshot.openModel(() -> new ByteArrayInputStream(bytes), admission)) {
                assertEquals(ResourceTextDigest.sha256(value), snapshot.digest());
                for (int i = 0; i < 2; i++) {
                    try (var input = new ObjReadAhead(snapshot.utf8Stream())) {
                        assertArrayEquals(bytes, input.readAllBytes());
                        assertEquals(-1, input.read());
                    }
                }
            }
        }
        assertThrows(IllegalStateException.class, () -> ResourceTextSnapshot.openModel(
                () -> new ByteArrayInputStream(new byte[500001]), admission));
        assertEquals(0, admission.active());
    }

    @Test void nextPageIsReadWhileConsumerStillHasFirstPage() throws Exception {
        byte[] data = new byte[3 * 65536];
        new Random(5).nextBytes(data);
        var started = new CountDownLatch(1);
        var source = new ByteArrayInputStream(data) {
            @Override public synchronized int read(byte[] b, int off, int len) {
                if (pos >= 65536) started.countDown();
                return super.read(b, off, Math.min(len, 513));
            }
        };
        try (var in = new ObjReadAhead(source)) {
            assertEquals(data[0] & 255, in.read());
            assertTrue(started.await(3, TimeUnit.SECONDS));
            assertArrayEquals(java.util.Arrays.copyOfRange(data, 1, data.length), in.readAllBytes());
        }
    }

    @Test void feederFailurePropagatesAndClosesOnce() throws Exception {
        var failure = new IOException("broken page");
        var source = new InputStream() {
            int closes;
            @Override public int read() throws IOException { throw failure; }
            @Override public void close() { closes++; }
        };
        try (var in = new ObjReadAhead(source)) {
            assertSame(failure, assertThrows(IOException.class, in::read));
        }
        assertEquals(1, source.closes);
    }

    @Test void reuseRequiresMatchingGeometryMaterialsAndGeneration() {
        var cache = new ModelReloadCache<String>(10);
        var key = new ModelReloadCache.Key("a/car.obj", "body", false);
        var other = new ModelReloadCache.Key("b/car.obj", "body", false);
        var dep = new ModelReloadCache.Material("a.mtl", "hash");
        var entry = new ModelReloadCache.Entry<>("digest", List.of(dep), "mesh", 6);
        cache.begin();
        long first = cache.generation();
        cache.remember(first, key, entry, false);
        cache.remember(first, other, entry, false);
        cache.finish();
        cache.begin();
        long second = cache.generation();
        assertNull(cache.take(first, key, "digest"));
        assertNull(cache.take(second, other, "digest"));
        assertNull(cache.take(second, new ModelReloadCache.Key("a/car.obj", "body", true), "digest"));
        assertNull(cache.take(second, new ModelReloadCache.Key("a/car.obj", "roof", false), "digest"));
        assertNull(cache.take(second, new ModelReloadCache.Key("a/car.obj", "body", false, java.util.Set.of("lcd")), "digest"));
        var hit = cache.take(second, key, "digest");
        assertSame(entry, hit);
        assertTrue(hit.matches(List.of(dep), true));
        assertFalse(hit.matches(List.of(dep), false));
        assertFalse(hit.matches(List.of(new ModelReloadCache.Material("a.mtl", "new")), true));
        cache.remember(second, key, hit, true);
        assertEquals(1, cache.finish());
        cache.begin();
        assertNull(cache.take(cache.generation(), key, "changed"));
        cache.remember(first, key, entry, false);
        cache.finish();
        cache.begin();
        assertNull(cache.take(cache.generation(), key, "digest"));
    }
}
