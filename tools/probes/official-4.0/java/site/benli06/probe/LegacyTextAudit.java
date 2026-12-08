package site.benli06.probe;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import org.mtr.libraries.com.google.gson.JsonObject;
import org.mtr.mapping.holder.Identifier;
import org.mtr.mod.client.CustomResourceLoader;

/** Tests a real loaded resource after a separate, unmeasured candidate launch. */
final class LegacyTextAudit {
    private LegacyTextAudit() {}

    static JsonObject check(JsonObject request) throws Exception {
        String resourceId = request.get("resource_id").getAsString();
        String expected = request.get("expected_sha256").getAsString();
        if (!expected.matches("[0-9a-f]{64}")) throw new IllegalArgumentException("Expected a SHA-256 digest");
        Identifier id = new Identifier(resourceId);
        var nativeRead = CustomResourceLoader.class.getDeclaredMethod("readResource", Identifier.class);
        nativeRead.setAccessible(true);
        // This capability is optional. Standard probe startup has no companion linkage.
        var activity = Class.forName("site.benli06.CompressedResourceTextCache").getMethod("activity");

        String first = (String) nativeRead.invoke(null, id);
        long[] beforeSecond = (long[]) activity.invoke(null);
        String second = (String) nativeRead.invoke(null, id);
        long[] afterSecond = (long[]) activity.invoke(null);
        String actual = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(first.getBytes(StandardCharsets.UTF_8)));
        if (!first.equals(second) || !expected.equals(actual)) {
            throw new IllegalStateException("Native read does not match the exact fixture text");
        }
        if (afterSecond[0] != beforeSecond[0] || afterSecond[1] != beforeSecond[1] + 1) {
            throw new IllegalStateException("The second native read did not reuse the bounded cache entry");
        }

        JsonObject result = new JsonObject();
        result.addProperty("resource_id", resourceId);
        result.addProperty("sha256", actual);
        result.addProperty("decoded_code_units", first.length());
        result.addProperty("reads_before_second", beforeSecond[0]);
        result.addProperty("reads_after_second", afterSecond[0]);
        result.addProperty("hits_before_second", beforeSecond[1]);
        result.addProperty("hits_after_second", afterSecond[1]);
        return result;
    }
}
