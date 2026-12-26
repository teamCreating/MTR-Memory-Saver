package site.benli06.mixin;

import java.awt.Color;
import net.minecraft.client.model.geom.ModelPart;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import site.benli06.BlockbenchVertices;
import org.mtr.model.StoredVertexData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = StoredVertexData.class, remap = false)
abstract class VertexColorMixin {
    @Inject(method = "write", at = @At("HEAD"), cancellable = true)
    private static void stream(ModelPart part, ObjectArrayList<StoredVertexData> vertices, CallbackInfo callback) {
        if (vertices instanceof BlockbenchVertices direct) {
            direct.render(part);
            callback.cancel();
        }
    }

    @Redirect(method = "write", at = @At(value = "NEW", target = "java/awt/Color"))
    private static Color shareWhite(int red, int green, int blue, int alpha) {
        return red == 255 && green == 255 && blue == 255 && alpha == 255
                ? Color.WHITE : new Color(red, green, blue, alpha);
    }
}
