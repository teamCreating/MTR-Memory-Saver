package site.benli06.mixin;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.mtr.mapping.mapper.ResourceManagerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import site.benli06.SegmentedResourceText;

/** Preserves the native helper's missing-resource and stream-ownership behavior. */
@Mixin(value = ResourceManagerHelper.class, remap = false)
abstract class LegacyResourceTextDecodeMixin {
    @Redirect(method = "lambda$readResource$1([Ljava/lang/String;Ljava/io/InputStream;)V",
            at = @At(value = "INVOKE", target = "Lorg/apache/commons/io/IOUtils;toString(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;"))
    private static String decode(InputStream input, Charset charset) throws IOException {
        return SegmentedResourceText.read(input, charset);
    }
}
