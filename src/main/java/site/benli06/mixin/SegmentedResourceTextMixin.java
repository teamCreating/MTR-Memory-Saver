package site.benli06.mixin;

import site.benli06.SegmentedResourceText;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import net.minecraft.resources.ResourceLocation;
import org.mtr.resource.ResourceManagerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = ResourceManagerHelper.class, remap = false)
abstract class SegmentedResourceTextMixin {
    @Redirect(target = @Desc(value = "lambda$readResource$1", args = {String[].class, ResourceLocation.class, InputStream.class}),
            at = @At(value = "INVOKE", target = "Lorg/apache/commons/io/IOUtils;toString(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;"))
    private static String read(InputStream input, Charset charset) throws IOException {
        return SegmentedResourceText.read(input, charset);
    }
}
