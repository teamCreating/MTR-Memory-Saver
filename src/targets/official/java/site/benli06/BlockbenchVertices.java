package site.benli06;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.mtr.model.StoredVertexData;

/** Only the owned Blockbench baker passes this destination to StoredVertexData.write. */
public final class BlockbenchVertices extends ObjectArrayList<StoredVertexData> {
    private final PackedVertices target;

    public BlockbenchVertices(PackedVertices target) { this.target = target; }

    public void render(ModelPart part) {
        target.write(sink -> part.render(new PoseStack(), new Corners(sink), 15728816, OverlayTexture.NO_OVERLAY));
    }

    static final class Corners implements VertexConsumer {
        private final PackedVertices.Sink sink;
        private float x, y, z, u, v;

        Corners(PackedVertices.Sink sink) { this.sink = sink; }

        @Override public VertexConsumer addVertex(float x, float y, float z) {
            this.x = x;
            this.y = -y;
            this.z = -z;
            return this;
        }

        @Override public VertexConsumer setUv(float u, float v) {
            this.u = u;
            this.v = v;
            return this;
        }

        @Override public VertexConsumer setNormal(float nx, float ny, float nz) {
            // ModelPart emits the normal last. MTR uses opaque white and reverses Y and Z.
            sink.vertex(x, y, z, -1, u, v, nx, -ny, -nz);
            return this;
        }

        @Override public VertexConsumer setColor(int r, int g, int b, int a) { return this; }
        @Override public VertexConsumer setUv1(int u, int v) { return this; }
        @Override public VertexConsumer setUv2(int u, int v) { return this; }
    }
}
