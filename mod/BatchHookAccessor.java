package hk.anson.grind.mixin;

import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Read the vanilla bite flag without guessing from nearby sound events. */
@Mixin(FishingHook.class)
public interface BatchHookAccessor {
    @Accessor("biting") boolean batchGrindstone$biting();
}
