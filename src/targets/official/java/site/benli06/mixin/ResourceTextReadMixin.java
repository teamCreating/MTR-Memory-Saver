package site.benli06.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.mtr.client.CustomResourceLoader;
import org.mtr.resource.ResourceManagerHelper;
import org.mtr.resource.ResourceProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import site.benli06.NativeResourceSnapshots;
import site.benli06.StrictResourceText;

/** Preserve native missing-resource semantics while propagating failures of existing resources. */
@Mixin(value = CustomResourceLoader.class, remap = false)
abstract class ResourceTextReadMixin {
    @ModifyArg(method = "reload", index = 2, at = @At(value = "INVOKE",
            target = "Lorg/mtr/resource/RailResource;<init>(Ljava/lang/String;Ljava/lang/String;Lorg/mtr/resource/ResourceProvider;)V"))
    private static ResourceProvider nativeRailProvider(ResourceProvider original) {
        return NativeResourceSnapshots.wrap(original);
    }

    @ModifyArg(method = "reload", index = 1, at = @At(value = "INVOKE",
            target = "Lorg/mtr/legacy/resource/CustomResourcesConverter;convertRails(Ljava/util/function/Consumer;Lorg/mtr/resource/ResourceProvider;)V"))
    private static ResourceProvider nativeLegacyRailProvider(ResourceProvider original) {
        return NativeResourceSnapshots.wrap(original);
    }

    @ModifyArg(method = "reload", index = 1, at = @At(value = "INVOKE",
            target = "Lorg/mtr/legacy/resource/CustomResourcesConverter;convertObjects(Ljava/util/function/Consumer;Lorg/mtr/resource/ResourceProvider;)V"))
    private static ResourceProvider nativeLegacyObjectProvider(ResourceProvider original) {
        return NativeResourceSnapshots.wrap(original);
    }

    // The audited builds number their synthetic lambdas differently. Match the converter calls.
    @ModifyArg(method = "/^lambda\\$reload\\$[0-9]+$/", index = 1, require = 2, allow = 2, at = @At(value = "INVOKE",
            target = "Lorg/mtr/legacy/resource/CustomResourcesConverter;convert(Lorg/mtr/libraries/com/google/gson/JsonObject;Lorg/mtr/resource/ResourceProvider;)Lorg/mtr/resource/CustomResources;"))
    private static ResourceProvider nativeConvertedProvider(ResourceProvider original) {
        return NativeResourceSnapshots.wrap(original);
    }

    @Redirect(method = "/^lambda\\$readResource\\$[0-9]+$/", require = 1, allow = 1,
            at = @At(value = "INVOKE", desc = @Desc(owner = ResourceManagerHelper.class, value = "readResource",
                    args = ResourceLocation.class, ret = String.class)))
    private static String read(ResourceLocation resourceId) {
        var resource = Minecraft.getInstance().getResourceManager().getResource(resourceId);
        if (resource.isEmpty()) return "";
        return StrictResourceText.read(resourceId.toString(), resource.get()::open);
    }
}
