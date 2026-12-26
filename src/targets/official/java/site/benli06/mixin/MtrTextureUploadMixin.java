package site.benli06.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.server.packs.resources.ResourceManager;
import java.io.BufferedInputStream;
import java.io.IOException;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import site.benli06.TextureStamp;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Limit the amount submitted per GL call without changing resolution or texture ownership. */
@Mixin(SimpleTexture.class)
abstract class MtrTextureUploadMixin extends AbstractTexture {
    @Shadow @Final protected ResourceLocation location;

    @Shadow private void doLoad(NativeImage image, boolean blur, boolean clamp) { throw new AssertionError(); }
    @Unique private TextureStamp mtrMemory$uploaded;

    @Inject(method = "load", at = @At("HEAD"), cancellable = true)
    private void mtrMemory$validate(ResourceManager manager, CallbackInfo callback) throws IOException {
        var previous = mtrMemory$uploaded;
        mtrMemory$uploaded = null;
        if (!SimpleTexture.class.equals(getClass()) || !"mtr".equals(location.getNamespace())
                || !RenderSystem.isOnRenderThread() || Boolean.getBoolean("mtr.memory.disableTextureReuse")) return;

        var resource = manager.getResourceOrThrow(location);
        try (var input = new BufferedInputStream(resource.open())) {
            if (!TextureStamp.largePng(input)) return;
            TextureMetadataSection metadata;
            try { metadata = resource.metadata().getSection(TextureMetadataSection.SERIALIZER).orElse(null); }
            catch (IOException | RuntimeException invalidMetadata) { return; } // Vanilla logs and recovers.
            boolean blur = metadata != null && metadata.isBlur();
            boolean clamp = metadata != null && metadata.isClamp();
            var stream = TextureStamp.hashing(input);
            if (previous != null) {
                // Re-read the actual pack entry on every reload. A miss goes through vanilla;
                // never stamp a different read of a mutable resource.
                if (previous.matches(id, blur, clamp, stream) && GL11.glIsTexture(id)) {
                    bind();
                    if (GL11.glGetTexLevelParameteri(GL11.GL_TEXTURE_2D, 0, GL11.GL_TEXTURE_WIDTH) == 0) return;
                    setFilter(blur, false);
                    if (clamp) {
                        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
                        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
                    }
                    mtrMemory$uploaded = previous;
                    TextureStamp.reused();
                    callback.cancel();
                }
                return;
            }
            // Hash precisely the bytes NativeImage consumes. Keep only the digest after upload.
            NativeImage image = NativeImage.read(stream);
            doLoad(image, blur, clamp);
            mtrMemory$uploaded = new TextureStamp(id, blur, clamp, TextureStamp.finish(stream));
            callback.cancel();
        }
    }

    @Redirect(method = "doLoad", at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/platform/NativeImage;upload(IIIIIIIZZZZ)V"), require = 0)
    private void mtrMemory$upload(NativeImage image, int level, int x, int y, int skipX, int skipY,
                                  int width, int height, boolean blur, boolean clamp, boolean mipmap, boolean close) {
        if (!"mtr".equals(location.getNamespace()) || (long) width * height < 8L * 1024 * 1024
                || !RenderSystem.isOnRenderThread() || !close || skipY != 0 || mipmap
                || Boolean.getBoolean("mtr.memory.disableTextureStripes")) {
            image.upload(level, x, y, skipX, skipY, width, height, blur, clamp, mipmap, close);
            return;
        }
        // The full image remains alive until the last strip. NativeImage uses UNPACK_SKIP_ROWS.
        int rows = Math.max(1, (2 * 1024 * 1024) / width);
        try (image) {
            for (int row = 0; row < height; row += rows) {
                image.upload(level, x, y + row, skipX, row, width, Math.min(rows, height - row),
                        blur, clamp, false, false);
            }
        } finally {
            GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, 0);
        }
    }
}
