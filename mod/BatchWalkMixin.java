package hk.anson.grind.mixin;

import hk.anson.grind.BatchFetch;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Apply fetch movement through vanilla keyboard input only while an active job requests it. */
@Mixin(KeyboardInput.class)
abstract class BatchWalkMixin extends ClientInput {
    // Do not change key bindings or hold the user's physical keys down.
    @Inject(method="tick",at=@At("TAIL"))
    private void stillwater$walk(CallbackInfo ci) {
        float amount=BatchFetch.forward(keyPresses);
        if (amount>0) {
            keyPresses=new Input(true,false,false,false,BatchFetch.jump(),false,false);
            moveVector=new Vec2(0,amount);
        }
    }
}
