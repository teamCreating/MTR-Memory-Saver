package site.benli06;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LegacyNativeHooksTest {
    private static final String IDENTIFIER = "Lorg/mtr/mapping/holder/Identifier;";
    private static final String RESOURCE_MANAGER = "org/mtr/mapping/mapper/ResourceManagerHelper";
    private static final String OBJ_LOADER = "org/mtr/mapping/render/obj/ObjModelLoader";
    private static final String IO_UTILS = "org/apache/commons/io/IOUtils";

    @Test void oldDefaultReaderUsesTheNativeHelperAndOwnRawMap() throws IOException {
        String caller = "org/mtr/mod/client/CustomResourceLoader";
        String read = "(" + IDENTIFIER + ")Ljava/lang/String;";
        assertEquals(1, nativeCalls(caller, "readResource", read, RESOURCE_MANAGER, "readResource", read));

        String map = "org/mtr/libraries/it/unimi/dsi/fastutil/objects/Object2ObjectAVLTreeMap";
        assertEquals(1, nativeCalls(caller, "readResource", read, map, "get", "(Ljava/lang/Object;)Ljava/lang/Object;"));
        assertEquals(2, nativeCalls(caller, "readResource", read, map, "put",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
    }

    @Test void exactNativeResourceObjAndMtlConversionsRemainPresent() throws IOException {
        assertEquals(1, nativeCalls(RESOURCE_MANAGER, "lambda$readResource$1", "([Ljava/lang/String;Ljava/io/InputStream;)V",
                IO_UTILS, "toString", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;"));

        String splits = "org/mtr/libraries/de/javagl/obj/ObjSplitting";
        String split = "(Lorg/mtr/libraries/de/javagl/obj/ReadableObj;)Ljava/util/Map;";
        assertEquals(1, nativeCalls(OBJ_LOADER, "loadModel",
                "(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;Lorg/mtr/mapping/render/obj/AtlasManager;Z)Ljava/util/Map;",
                splits, "splitByGroups", split));
        assertEquals(1, nativeCalls(OBJ_LOADER, "loadModel",
                "(Lorg/mtr/libraries/de/javagl/obj/Obj;Ljava/util/Map;Ljava/util/function/Function;Lorg/mtr/mapping/render/obj/AtlasManager;)Ljava/util/List;",
                splits, "splitByMaterialGroups", split));
        String conversion = "(Ljava/lang/String;Ljava/nio/charset/Charset;)Ljava/io/InputStream;";
        assertEquals(1, nativeCalls(OBJ_LOADER, "loadModel",
                "(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;Lorg/mtr/mapping/render/obj/AtlasManager;Z)Ljava/util/Map;",
                IO_UTILS, "toInputStream", conversion));
        assertEquals(1, nativeCalls(OBJ_LOADER, "lambda$loadModel$1", "(Ljava/util/function/Function;Ljava/util/Map;Ljava/lang/String;)V",
                IO_UTILS, "toInputStream", conversion));
    }

    @Test void nativeCacheRegistrationAndExpiryUseOneRegistry() throws IOException {
        String cache = "org/mtr/mod/resource/CachedResource";
        String list = "org/mtr/libraries/it/unimi/dsi/fastutil/objects/ObjectArrayList";
        assertEquals(1, nativeCalls(cache, "<init>", "(Ljava/util/function/Supplier;J)V",
                list, "add", "(Ljava/lang/Object;)Z"));
        assertEquals(1, nativeCalls(cache, "tick", "()V", list, "forEach", "(Ljava/util/function/Consumer;)V"));
    }

    @Test void legacyColorParsingMatchesNativeFallbackAndSignedHex() throws Exception {
        assertEquals(1, nativeCalls("org/mtr/mod/resource/ModelPropertiesPart",
                "parseColor", "(Ljava/lang/String;I)I", "java/lang/Integer",
                "parseInt", "(Ljava/lang/String;I)I"));
        var mixin = Class.forName("site.benli06.mixin.LegacyColorParserMixin");
        var action = mixin.getDeclaredMethod("parseColorOrDefault",
                String.class, int.class, String.class, int.class);
        action.setAccessible(true);
        int fallback = 23;
        for (String value : new String[]{null, "", "+", "-", "+0", "-0", "fF", "+7fffffff",
                "-80000000", "80000000", "-80000001", "000000000000ff", "ff ",
                "#ffffff", "0xffffff", "锛︼鸡", "佟a", "\uD800"}) {
            int expected;
            try {
                expected = Integer.parseInt(value, 16);
            } catch (NumberFormatException error) {
                expected = fallback;
            }
            assertEquals(expected, action.invoke(null, value, 16, value, fallback), String.valueOf(value));
        }
    }

    @Test void incrementalObjAndMaterialInputUsesTheOriginalUtf8Bytes() throws Exception {
        var mixin = Class.forName("site.benli06.mixin.LegacyObjUtf8Mixin");
        var action = mixin.getDeclaredMethod("streamModelText", String.class, Charset.class);
        action.setAccessible(true);
        for (int size : new int[]{0, 8191, 8192, 16383, 150000, 150000}) {
            String value = "v ".repeat(size) + "g m茅tro_\uD83D\uDE87\nusemtl \uD800texture\n";
            try (InputStream stream = (InputStream) action.invoke(null, value, StandardCharsets.UTF_8)) {
                assertArrayEquals(value.getBytes(StandardCharsets.UTF_8), stream.readAllBytes());
            }
        }
    }

    @Test void streamedGroupsMatchNativeSplitsInOrder() throws Exception {
        String obj = "v 0 0 0\nv 0 1 0\nv 1 0 0\ng first second\nusemtl a\nf 1 2 3\ng third\nusemtl b\nf 3 2 1\n";
        var source = org.mtr.libraries.de.javagl.obj.ObjReader.read(
                new java.io.ByteArrayInputStream(obj.getBytes(StandardCharsets.UTF_8)));
        for (boolean materials : new boolean[]{false, true}) {
            var groups = new LegacyObjGroups(source, materials);
            var expected = new java.util.ArrayList<String>();
            var actual = new java.util.ArrayList<String>();
            groups.entrySet().forEach(e -> expected.add(e.getKey() + ":" + e.getValue().getNumFaces()));
            groups.forEach((key, part) -> actual.add(key + ":" + part.getNumFaces()));
            assertEquals(expected, actual);
        }
    }

    private static long nativeCalls(String caller, String method, String descriptor, String owner, String name,
                                    String targetDescriptor) throws IOException {
        var type = new ClassNode();
        try (InputStream bytes = Objects.requireNonNull(LegacyNativeHooksTest.class.getClassLoader()
                .getResourceAsStream(caller + ".class"), caller)) {
            new ClassReader(bytes).accept(type, 0);
        }
        var nativeMethod = type.methods.stream()
                .filter(candidate -> candidate.name.equals(method) && candidate.desc.equals(descriptor))
                .findFirst().orElseThrow(() -> new AssertionError(caller + "." + method + descriptor));
        return StreamSupport.stream(nativeMethod.instructions.spliterator(), false)
                .filter(instruction -> instruction instanceof MethodInsnNode call
                        && call.owner.equals(owner) && call.name.equals(name) && call.desc.equals(targetDescriptor))
                .count();
    }
}
