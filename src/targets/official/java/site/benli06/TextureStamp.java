package site.benli06;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.concurrent.atomic.AtomicInteger;

/** Identity for one uploaded, unmodified vanilla texture, never a global GL cache. */
public record TextureStamp(int id, boolean blur, boolean clamp, String digest) {
    private static final AtomicInteger REUSES = new AtomicInteger();
    public static void reused() { REUSES.incrementAndGet(); }
    static int takeReuses() { return REUSES.getAndSet(0); }

    public static boolean largePng(BufferedInputStream input) throws IOException {
        input.mark(24);
        byte[] header = input.readNBytes(24);
        input.reset();
        if (header.length != 24) return false;
        var bytes = ByteBuffer.wrap(header);
        if (bytes.getLong() != 0x89504E470D0A1A0AL || bytes.getInt() != 13 || bytes.getInt() != 0x49484452) return false;
        int width = bytes.getInt(), height = bytes.getInt();
        return width > 0 && height > 0 && (long) width * height >= 8L * 1024 * 1024;
    }

    public static DigestInputStream hashing(java.io.InputStream input) {
        try { return new DigestInputStream(input, MessageDigest.getInstance("SHA-256")); }
        catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }

    public static String finish(DigestInputStream input) {
        return HexFormat.of().formatHex(input.getMessageDigest().digest());
    }

    public boolean matches(int currentId, boolean currentBlur, boolean currentClamp, DigestInputStream input) throws IOException {
        if (currentId < 0 || id != currentId || blur != currentBlur || clamp != currentClamp) return false;
        input.transferTo(OutputStream.nullOutputStream());
        return digest.equals(finish(input));
    }
}
