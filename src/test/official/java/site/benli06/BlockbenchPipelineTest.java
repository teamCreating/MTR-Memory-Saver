package site.benli06;

import static org.junit.jupiter.api.Assertions.*;
import java.io.StringReader;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import org.junit.jupiter.api.Test;
import org.mtr.core.serializer.JsonReader;
import org.mtr.core.serializer.JsonWriter;
import org.mtr.libraries.com.google.gson.JsonObject;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.mtr.model.StoredVertexData;
import org.mtr.resource.BlockbenchModel;

class BlockbenchPipelineTest {
    @Test void bulkBakePreservesEncounterOrderAndMergeSemantics() {
        var keys = new java.util.ArrayList<String>();
        for (int i = 0; i < 512; i++) keys.add("part-" + (i * 31 % 401));
        var expected = keys.stream().collect(java.util.stream.Collectors.toMap(
                String::toString, String::length, Integer::sum,
                it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap<String, Integer>::new));
        var actual = keys.stream().collect(BakedChildren.ordered(String::toString, String::length, Integer::sum));
        assertEquals(expected.getClass(), actual.getClass());
        assertEquals(expected, actual);
        assertArrayEquals(expected.keySet().toArray(), actual.keySet().toArray());
        assertArrayEquals(expected.values().toArray(), actual.values().toArray());
    }

    @Test void nativeSchemaMatchesProjectedEditorInput() {
        String text = """
                {"resolution":{"width":32,"height":16},"elements":[
                {"name":"part","inflate":0.25,"uuid":"id","from":[1,2,3],"to":[4,5,6],
                 "shade":false,"mirror_uv":true,"rotation":[0,45,0],"origin":[1,1,1],
                 "uv_offset":[2,3],"faces":{"west":{"uv":[1,2,3,4]}}}],
                 "groups":[],"outliner":[{"name":"root","uuid":"group","children":["id"]}],
                 "textures":[{"source":"ignored"}],"meta":{"box_uv":true}}
                """;
        var projected = BlockbenchInput.read(new StringReader(text));
        assertFalse(projected.has("textures"));
        assertFalse(projected.getAsJsonArray("elements").get(0).getAsJsonObject().has("faces"));
        var reference = new JsonObject();
        var actual = new JsonObject();
        SharedBlockbenchCache.parseInput(text).serializeFullData(new JsonWriter(reference));
        new BlockbenchModel(new JsonReader(projected)).serializeFullData(new JsonWriter(actual));
        assertEquals(reference, actual);
        for (String bad : new String[] {"{", "{}", "[]", "{textures:[", "{elements:[{faces:[1,2}"}) {
            assertThrows(RuntimeException.class, () -> BlockbenchInput.read(new StringReader(bad + " garbage")));
        }
    }

    @Test void directBakingMatchesNativeCornersAcrossBlockBoundary() {
        var root = new MeshDefinition().getRoot();
        var cubes = CubeListBuilder.create().texOffs(2, 3);
        for (int i = 0; i < 257; i++) cubes.addBox(i, -2, 3, 4, 5, 6);
        root.addOrReplaceChild("rotated", cubes, PartPose.offsetAndRotation(3, 4, -2, .5f, .125f, -.25f));
        var part = root.bake(64, 64);
        var reference = new ObjectArrayList<StoredVertexData>();
        StoredVertexData.write(part, reference);
        var packed = new PackedVertices();
        new BlockbenchVertices(packed).render(part);
        assertEquals(257 * 24, packed.size());
        assertEquals(reference.size(), packed.size());
        var index = new AtomicInteger();
        packed.emit((x, y, z, color, u, v, nx, ny, nz) -> {
            var r = reference.get(index.getAndIncrement());
            assertEquals(r.color().getRGB(), color);
            assertArrayEquals(new float[]{r.x(), r.y(), r.z(), r.u(), r.v(), r.normalX(), r.normalY(), r.normalZ()},
                    new float[]{x, y, z, u, v, nx, ny, nz});
        });
        assertEquals(reference.size(), index.get());
    }
}
