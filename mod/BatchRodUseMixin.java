package hk.anson.grind.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import hk.anson.grind.BatchFishing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Wrap manual rod use after block interaction handling so opening a chest cannot toggle fishing. */
@Mixin(Minecraft.class)
abstract class BatchRodUseMixin {
    // Only the normal use binding reaches this call. Automated casts call
    // the game mode directly, and successful chest interactions return earlier.
    @WrapOperation(method="startUseItem", at=@At(value="INVOKE",
        target="Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"))
    private InteractionResult batchGrindstone$manualRod(MultiPlayerGameMode mode, Player player,
            InteractionHand hand, Operation<InteractionResult> original) {
        if (!player.getItemInHand(hand).is(Items.FISHING_ROD)) return original.call(mode,player,hand);
        return BatchFishing.manualUse((Minecraft)(Object)this,hand,
                () -> original.call(mode,player,hand));
    }
}
