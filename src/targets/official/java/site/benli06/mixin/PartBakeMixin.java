package site.benli06.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.PartDefinition;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import site.benli06.BakedChildren;
import site.benli06.SharedBlockbenchCache;

@Mixin(PartDefinition.class)
abstract class PartBakeMixin {
    @Shadow @Final private Map<String, PartDefinition> children;

    @WrapOperation(method = "bake", at = @At(value = "INVOKE", remap = false,
            target = "Ljava/util/stream/Collectors;toMap(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;Ljava/util/function/Supplier;)Ljava/util/stream/Collector;"))
    private Collector<?, ?, ?> mtrMemory$bakeChildren(
            Function<Map.Entry<String, PartDefinition>, String> key,
            Function<Map.Entry<String, PartDefinition>, ModelPart> value,
            BinaryOperator<ModelPart> merge, Supplier<?> factory, Operation<Collector<?, ?, ?>> original) {
        if (children.size() < 32 || !SharedBlockbenchCache.ownsParse())
            return original.call(key, value, merge, factory);
        return BakedChildren.ordered(key, value, merge);
    }
}
