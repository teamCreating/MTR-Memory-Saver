package site.benli06.mixin;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.mtr.mod.resource.CachedResource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Keep native expiry without making the tick registry an owner of old model generations. */
@Mixin(value = CachedResource.class, remap = false)
abstract class LegacyCachedResourceMixin {
    @Unique
    private static final Set<CachedResource<?>> mtrMemorySaver$trackedCaches =
            Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Redirect(method = "<init>(Ljava/util/function/Supplier;J)V", at = @At(value = "INVOKE",
            target = "Lorg/mtr/libraries/it/unimi/dsi/fastutil/objects/ObjectArrayList;add(Ljava/lang/Object;)Z"))
    private boolean trackLiveCache(ObjectArrayList<?> registry, Object resource) {
        return mtrMemorySaver$trackedCaches.add((CachedResource<?>) resource);
    }

    @Redirect(method = "tick()V", at = @At(value = "INVOKE",
            target = "Lorg/mtr/libraries/it/unimi/dsi/fastutil/objects/ObjectArrayList;forEach(Ljava/util/function/Consumer;)V"))
    private static void expireLiveCaches(ObjectArrayList<?> registry, Consumer<CachedResource<?>> expire) {
        mtrMemorySaver$trackedCaches.forEach(expire);
    }
}
