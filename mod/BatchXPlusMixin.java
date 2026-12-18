package hk.anson.grind.mixin;

import hk.anson.grind.BatchFishing;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Optional compatibility with XPlus 2.0.0. Leave its config and hotkey alone.
/** Avoid competing rod actions while Stillwater owns the rod. XPlus remains optional. */
@Pseudo
@Mixin(targets="troy.autofish.Autofish",remap=false)
abstract class BatchXPlusMixin {
    @Inject(method={"catchFish","useRod","switchToFirstRod","checkPersistentMode"},
            at=@At("HEAD"),cancellable=true,require=0,remap=false)
    private void batchGrindstone$managed(CallbackInfo ci) {
        if (BatchFishing.ownsRod()) ci.cancel();
    }
}
