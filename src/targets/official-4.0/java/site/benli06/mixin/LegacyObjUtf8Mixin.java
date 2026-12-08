package site.benli06.mixin;

import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import org.apache.commons.io.input.ReaderInputStream;
import org.mtr.mapping.render.obj.ObjModelLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Supplies both native OBJ and MTL readers with incrementally encoded text. */
@Mixin(value = ObjModelLoader.class, remap = false)
abstract class LegacyObjUtf8Mixin {
    @Redirect(method = {
            "loadModel(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;Lorg/mtr/mapping/render/obj/AtlasManager;Z)Ljava/util/Map;",
            "lambda$loadModel$1(Ljava/util/function/Function;Ljava/util/Map;Ljava/lang/String;)V"
    }, require = 2, allow = 2,
            at = @At(value = "INVOKE", target = "Lorg/apache/commons/io/IOUtils;toInputStream(Ljava/lang/String;Ljava/nio/charset/Charset;)Ljava/io/InputStream;"))
    private static InputStream streamModelText(String text, Charset charset) {
        return new ReaderInputStream(new StringReader(text), charset, 8192);
    }
}
