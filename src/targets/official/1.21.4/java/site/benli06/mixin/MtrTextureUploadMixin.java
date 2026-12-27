package site.benli06.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** 1.21.4 applies texture filters before upload and owns the decoded image until doLoad. */
@Mixin(ReloadableTexture.class)
abstract class MtrTextureUploadMixin {
    @Shadow public abstract ResourceLocation resourceId();

    @Redirect(method = "doLoad", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/platform/NativeImage;upload(IIIIIIIZ)V"))
    private void mtrMemory$upload(NativeImage image, int level, int x, int y, int skipX, int skipY,
                                  int width, int height, boolean close) {
        if (!"mtr".equals(resourceId().getNamespace()) || (long) width * height < 8L * 1024 * 1024
                || !RenderSystem.isOnRenderThread() || !close || skipY != 0
                || Boolean.getBoolean("mtr.memory.disableTextureStripes")) {
            image.upload(level, x, y, skipX, skipY, width, height, close);
            return;
        }
        int rows = Math.max(1, (2 * 1024 * 1024) / width);
        try (image) {
            for (int row = 0; row < height; row += rows)
                image.upload(level, x, y + row, skipX, row, width, Math.min(rows, height - row), false);
        } finally {
            GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, 0);
        }
    }
}
