package hk.anson.grind;

import static hk.anson.grind.BatchText.tr;

import com.mojang.blaze3d.platform.InputConstants;
import hk.anson.grind.mixin.BatchHookAccessor;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import java.util.function.Supplier;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/** Own rod and food actions for the current player, including seat checks and manual overrides. */
public final class BatchFishing {
    private static final BatchFishing INSTANCE=new BatchFishing();
    private KeyMapping fishKey,eatKey;
    private LocalPlayer owner;
    private Object level;
    private Vec3 origin;
    private net.minecraft.world.entity.Entity seat;
    private float yaw,pitch;
    private boolean active,autoEat,sessionFood,manualHeld;
    private FishingHook stoppedHook;
    private int rodSlot;
    private InteractionHand rodHand;
    private final BatchFishingPlan plan=new BatchFishingPlan();
    private int eatSlot=-1,returnSlot,mealTicks,eatDelay;
    private InteractionHand mealHand;

    static void register() {
        INSTANCE.fishKey=BatchKeys.register("fish",InputConstants.KEY_J,0);
        INSTANCE.eatKey=BatchKeys.register("eat",InputConstants.KEY_K,1);
        ClientTickEvents.END_CLIENT_TICK.register(INSTANCE::tick);
    }
    public static boolean ownsRod() {
        return INSTANCE.active || INSTANCE.eatSlot>=0 || INSTANCE.stoppedHook!=null;
    }

    static boolean food(ItemStack s) {
        if (s.isEmpty() || s.has(DataComponents.CUSTOM_NAME) || !s.has(DataComponents.FOOD)
                || !s.has(DataComponents.CONSUMABLE)) return false;
        return s.is(Items.BREAD) || s.is(Items.COOKED_BEEF) || s.is(Items.COOKED_PORKCHOP)
            || s.is(Items.COOKED_CHICKEN) || s.is(Items.COOKED_MUTTON) || s.is(Items.COOKED_RABBIT)
            || s.is(Items.COOKED_COD) || s.is(Items.COOKED_SALMON) || s.is(Items.BAKED_POTATO)
            || s.is(Items.CARROT) || s.is(Items.APPLE) || s.is(Items.MELON_SLICE)
            || s.is(Items.PUMPKIN_PIE) || s.is(Items.DRIED_KELP) || s.is(Items.COOKIE)
            || s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES) || s.is(Items.BEETROOT)
            || s.is(Items.POTATO) || s.is(Items.COD) || s.is(Items.SALMON);
    }
    static boolean goodRod(ItemStack s) {
        return s.is(Items.FISHING_ROD) && (!s.isDamageableItem() || s.getMaxDamage()-s.getDamageValue()>5);
    }
    private void message(String text) { owner.sendOverlayMessage(Component.literal(text)); }
    private void stop(String text) {
        active=false;
        seat=null;
        stoppedHook=owner.fishing;
        plan.reset();
        message(text);
    }
    public static InteractionResult manualUse(Minecraft mc, InteractionHand hand, Supplier<InteractionResult> use) {
        return INSTANCE.onRodUse(mc,hand,use);
    }

    InteractionResult onRodUse(Minecraft mc, InteractionHand hand, Supplier<InteractionResult> use) {
        LocalPlayer p=mc.player;
        if (p==null || mc.level==null || !p.isAlive() || p.isSpectator()
                || !p.getItemInHand(hand).is(Items.FISHING_ROD)) return use.get();
        // Vanilla repeats a held button every four ticks. Consume repeats
        // until release, including while waiting for the first server packet.
        if (manualHeld && p==owner && level==mc.level) return InteractionResult.SUCCESS;
        boolean retrieving=p.fishing!=null;
        InteractionResult result=use.get();
        if (!(result instanceof InteractionResult.Success)) return result;
        if (p!=owner || level!=mc.level) {
            endMeal(mc,false);
            owner=p; level=mc.level; active=autoEat=false; stoppedHook=null;
        }
        manualHeld=mc.options.keyUse.isDown();
        if (retrieving) {
            if (active) stop(tr("fish.manual"));
        } else {
            start(hand,true);
        }
        return result;
    }

    private void start(InteractionHand hand,boolean alreadyCast) {
        rodHand=hand;
        if (!goodRod(owner.getItemInHand(rodHand))) {
            stop(tr("fish.rod")); return;
        }
        rodSlot=owner.getInventory().getSelectedSlot();
        origin=owner.position();
        seat=owner.getVehicle();
        yaw=owner.getYRot(); pitch=owner.getXRot();
        plan.reset();
        sessionFood=true;
        stoppedHook=null;
        active=true;
        eatDelay=alreadyCast?61:0;
        if (alreadyCast) plan.awaitCast();
        message(tr("fish.start"));
    }

    private boolean startMeal(Minecraft mc) {
        var inv=owner.getInventory();
        returnSlot=inv.getSelectedSlot();
        mealHand=InteractionHand.OFF_HAND;
        int slot=returnSlot;
        if (!food(owner.getOffhandItem())) {
            mealHand=InteractionHand.MAIN_HAND;
            slot=0;
            while (slot<9 && !food(inv.getItem(slot))) slot++;
            if (slot==9) {
                message(tr("fish.food"));
                eatDelay=400; return false;
            }
        }
        inv.setSelectedSlot(slot);
        mc.gameMode.useItem(owner,mealHand);
        if (!owner.isUsingItem() || owner.getUsedItemHand()!=mealHand) {
            inv.setSelectedSlot(returnSlot);
            eatDelay=60; return true;
        }
        eatSlot=slot; mealTicks=0;
        mc.options.keyUse.setDown(true);
        return true;
    }
    private void endMeal(Minecraft mc,boolean restore) {
        if (eatSlot<0) return;
        mc.options.keyUse.setDown(false);
        // In toggle-use mode a key-up is ignored. A second press clears it.
        if (mc.options.keyUse.isDown()) mc.options.keyUse.setDown(true);
        if (restore && owner==mc.player && owner.getInventory().getSelectedSlot()==eatSlot) {
            if (owner.isUsingItem() && owner.getUsedItemHand()==mealHand && mc.gameMode!=null)
                mc.gameMode.releaseUsingItem(owner);
            owner.getInventory().setSelectedSlot(returnSlot);
        }
        eatSlot=-1;
        eatDelay=20;
        plan.afterMeal();
    }
    private boolean checkRod() {
        var inv=owner.getInventory();
        if (inv.getSelectedSlot()!=rodSlot) {
            stop(tr("fish.slot")); return false;
        }
        ItemStack s=owner.getItemInHand(rodHand);
        if (goodRod(s)) return true;
        if (s.isEmpty() || s.is(Items.FISHING_ROD)) {
            for (int i=0;i<9;i++) if (goodRod(inv.getItem(i))) {
                rodHand=InteractionHand.MAIN_HAND;
                inv.setSelectedSlot(rodSlot=i);
                message(tr("fish.spare")); return true;
            }
        }
        stop(tr("fish.worn"));
        return false;
    }
    void tick(Minecraft mc) {
        LocalPlayer p=mc.player;
        if (owner!=p || level!=mc.level || p==null || mc.level==null || mc.gameMode==null
                || !p.isAlive() || p.isSpectator()) {
            endMeal(mc,false);
            owner=p; level=mc.level;
            seat=null; active=false; autoEat=false; stoppedHook=null; eatDelay=0; manualHeld=false;
            if (p==null || level==null || mc.gameMode==null || !p.isAlive() || p.isSpectator()) return;
        }
        if (!mc.options.keyUse.isDown()) manualHeld=false;
        if (stoppedHook!=p.fishing) stoppedHook=null;
        boolean toggle=fishKey.consumeClick(), eatToggle=eatKey.consumeClick();
        boolean background=mc.gui.screen() instanceof PauseScreen && !mc.isLocalServer() && !mc.isWindowActive();
        if (BatchFetch.busy() || mc.isPaused() || mc.gui.overlay()!=null || (mc.gui.screen()!=null && !background)
                || p.containerMenu!=p.inventoryMenu) {
            endMeal(mc,true);
            return;
        }
        if (toggle) {
            endMeal(mc,true);
            if (active) { stop(tr("fish.off")); return; }
            start(goodRod(owner.getMainHandItem())?InteractionHand.MAIN_HAND:InteractionHand.OFF_HAND,false);
        }
        if (eatToggle) {
            if (active) sessionFood=!sessionFood; else autoEat=!autoEat;
            boolean enabled=active?sessionFood:autoEat;
            if (!enabled) endMeal(mc,true);
            eatDelay=0;
            message(tr((active?"afk.eat.":"eat.")+(enabled?"on":"off")));
        }
        // Sitting in the same cart or boat is safe. Stop on mounting, leaving,
        // switching vehicles, or drifting beyond the original one-block radius.
        if (active && (p.position().distanceToSqr(origin)>1.0 || p.getVehicle()!=seat || p.isSleeping())) {
            endMeal(mc,true);
            stop(tr("fish.moved")); return;
        }
        if (eatSlot>=0) {
            if (p.getInventory().getSelectedSlot()!=eatSlot || !p.isUsingItem()
                    || p.getUsedItemHand()!=mealHand || ++mealTicks>65 || !mc.options.keyUse.isDown())
                endMeal(mc,true);
            return;
        }
        if (eatDelay>0) eatDelay--;
        if (!active && !autoEat) return;
        if (p.isUsingItem() || mc.options.keyUse.isDown() || mc.options.keyAttack.isDown()
                || p.isSleeping() || (!active && p.isPassenger())) return;
        if (active) {
            if (!checkRod()) return;
            p.setYRot(yaw);
            p.setXRot(pitch);
        }
        FishingHook hook=p.fishing;
        if (hook==null && (active?sessionFood:autoEat) && eatDelay==0
                && !p.getAbilities().invulnerable && p.getFoodData().getFoodLevel()<=16
                && startMeal(mc)) return;
        if (!active) return;
        boolean wet=hook!=null && mc.level.getFluidState(hook.blockPosition()).is(FluidTags.WATER);
        boolean bite=hook!=null && ((BatchHookAccessor)hook).batchGrindstone$biting();
        boolean snag=hook!=null && hook.getHookedIn()!=null;
        switch (plan.advance(hook!=null,wet,bite,snag)) {
            case WAIT -> {}
            case STOP -> stop(snag?tr("fish.snag"):tr("fish.aim"));
            case CAST, REEL -> {
                if (mc.gameMode.useItem(p,rodHand).consumesAction()) {
                    p.swing(rodHand,p.getItemInHand(rodHand).getInteractAnimation(),false);
                    p.itemUsed(rodHand);
                }
            }
        }
    }
}
