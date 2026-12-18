package hk.anson.grind.mixin;

import hk.anson.grind.BatchCostSync;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Record only received anvil cost updates. A new revision distinguishes equal prices on consecutive steps. */
@Mixin(AbstractContainerMenu.class)
abstract class BatchCostMixin implements BatchCostSync {
    @Unique private long stillwater$revision;
    @Unique private int stillwater$serverCost;
    public long stillwater$revision() { return stillwater$revision; }
    public int stillwater$serverCost() { return stillwater$serverCost; }

    @Inject(method="setData(II)V",at=@At("TAIL"))
    private void stillwater$receiveCost(int id,int value,CallbackInfo ci) {
        if (id==0 && (Object)this instanceof AnvilMenu) {
            stillwater$serverCost=value;
            stillwater$revision++;
        }
    }
}
