package site.benli06.mixin;

import org.mtr.Keys;
import org.mtr.model.ModelLoaderBase;
import org.mtr.resource.ResourceProvider;
import org.mtr.resource.VehicleModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import site.benli06.SnapshotResourceProvider;
import site.benli06.StreamedObjCache;
import site.benli06.SharedBlockbenchLoader;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = VehicleModel.class, remap = false)
abstract class ObjVehicleFactoryMixin {
    @Redirect(method = {
            "<init>(Lorg/mtr/core/serializer/ReaderBase;Lorg/mtr/resource/ResourceProvider;)V",
            "<init>(Lorg/mtr/core/serializer/ReaderBase;Lorg/mtr/core/serializer/JsonReader;Lorg/mtr/core/serializer/JsonReader;Lorg/mtr/resource/ResourceProvider;)V",
            "<init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLorg/mtr/resource/ResourceProvider;)V"
    }, at = @At(value = "INVOKE",
            target = "Lorg/mtr/resource/VehicleModel;getModelLoaderBase(Ljava/lang/String;Ljava/lang/String;Lorg/mtr/resource/ResourceProvider;Z)Lorg/mtr/model/ModelLoaderBase;"), require = 3)
    private static ModelLoaderBase mtrMemory$vehicleLoader(String model, String texture, ResourceProvider provider, boolean flipV) {
        if (model.endsWith(".bbmodel") && provider instanceof SnapshotResourceProvider snapshots && !Keys.DEBUG
                && !Boolean.getBoolean("mtr.memory.disableBlockbenchReuse"))
            return SharedBlockbenchLoader.vehicle(model, texture, snapshots, flipV);
        return VehicleModel.getModelLoaderBase(model, texture, provider, flipV);
    }

    @Inject(method = "getModelLoaderBase", at = @At("HEAD"), cancellable = true)
    private static void streamObj(String model, String texture, ResourceProvider provider, boolean flipV,
                                  CallbackInfoReturnable<ModelLoaderBase> callback) {
        if (model.endsWith(".obj") && provider instanceof SnapshotResourceProvider snapshots && !Keys.DEBUG)
            callback.setReturnValue(StreamedObjCache.get(model, texture, snapshots, flipV));
    }
}
