package site.benli06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;

class StartupHooksTest {
    private void oneCall(String type, String method, String owner, String name) throws IOException {
        var node = new ClassNode();
        try (var bytes = getClass().getClassLoader().getResourceAsStream(type + ".class")) {
            assertNotNull(bytes, type);
            new ClassReader(bytes).accept(node, 0);
        }
        assertEquals(1, node.methods.stream().filter(m -> m.name.matches(method))
                .flatMap(m -> StreamSupport.stream(m.instructions.spliterator(), false))
                .filter(insn -> insn instanceof MethodInsnNode call && call.owner.equals(owner)
                        && call.name.equals(name)).count(), type + "." + method + " -> " + name);
    }

    @Test void modelBakeStillCollectsChildrenOnce() throws IOException {
        oneCall("net/minecraft/client/model/geom/builders/PartDefinition", "bake",
                "java/util/stream/Collectors", "toMap");
    }

    @Test void nativeMeshBuilderReadsIndependentIndices() throws IOException {
        String type = "org/mtr/model/ObjModelLoader";
        String obj = "org/mtr/libraries/de/javagl/obj/";
        oneCall(type, "lambda\\$loadModel\\$[0-9]+", obj + "ObjUtils", "convertToRenderable");
        for (String index : new String[]{"getVertexIndex", "getTexCoordIndex", "getNormalIndex"})
            oneCall(type, "writeVertex", obj + "ObjFace", index);
    }
}
