package site.benli06.mixin;

import java.util.function.Function;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.resources.ResourceLocation;
import org.mtr.model.ModelLoaderBase;
import org.mtr.model.ObjModelLoader;
import org.mtr.model.NewOptimizedModelGroup;
import org.mtr.libraries.de.javagl.obj.Obj;
import org.mtr.libraries.de.javagl.obj.Mtl;
import org.mtr.libraries.de.javagl.obj.ObjUtils;
import org.mtr.libraries.de.javagl.obj.ReadableObj;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import site.benli06.ObjFaceInput;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import site.benli06.ObjModelAssembly;

@Mixin(value = ObjModelLoader.class, remap = false)
abstract class ObjModelInputMixin extends ModelLoaderBase implements ObjModelAssembly {
    protected ObjModelInputMixin(ResourceLocation texture, VertexFormat.Mode mode) { super(texture, mode); }

    @Invoker("loadModel")
    protected abstract NewOptimizedModelGroup buildNative(Obj obj, Object2ObjectOpenHashMap<String, Mtl> materials,
                                                          Function<String, ResourceLocation> textures, boolean flipV);

    // Fabric and NeoForge give this synthetic method different ordinals.
    @Redirect(method = "/^lambda\\$loadModel\\$[0-9]+$/", require = 1, allow = 1, at = @At(value = "INVOKE",
            target = "Lorg/mtr/libraries/de/javagl/obj/ObjUtils;convertToRenderable(Lorg/mtr/libraries/de/javagl/obj/ReadableObj;)Lorg/mtr/libraries/de/javagl/obj/Obj;"))
    private Obj mtrMemory$faceInput(ReadableObj input) {
        return ObjFaceInput.triangles(input);
    }

    @Override public void assemble(Obj obj, Object2ObjectOpenHashMap<String, Mtl> materials,
                                   Function<String, ResourceLocation> textures, boolean flipV) {
        if (!canLoadModel()) throw new IllegalStateException("OBJ source was already loaded");
        // VehicleModel's audited OBJ factory always requests splitModel=true.
        // Same order and nonempty filter as splitByGroups, without retaining all submeshes.
        for (int i = 0; i < obj.getNumGroups(); i++) {
            var group = obj.getGroup(i);
            if (group.getNumFaces() == 0) continue;
            var part = ObjUtils.groupToObj(obj, group, null);
            addModel(group.getName(), buildNative(part, materials, textures, flipV));
        }
        setModelLoaded();
    }
}
