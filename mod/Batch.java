package hk.anson.grind;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Grindstone queue. Copy the exact preview stacks so a changed slot cannot be silently disenchanted. */
final class Batch {
    interface Click { void send(int slot, ContainerInput action); }
    final GrindstoneMenu menu;
    final Map<Integer,ItemStack> pending = new LinkedHashMap<>();
    Batch(GrindstoneMenu menu) { this.menu = menu; }
    ItemStack at(int i) { return menu.getSlot(i).getItem(); }

    boolean clear() {
        return menu.slots.size() == 39 && menu.getCarried().isEmpty()
            && at(0).isEmpty() && at(1).isEmpty() && at(2).isEmpty();
    }
    static boolean removable(ItemStack s) {
        return s.getEnchantments().keySet().stream().anyMatch(h -> !h.is(EnchantmentTags.CURSE));
    }
    static boolean tool(ItemStack s) {
        return s.getCount() == 1 && s.isDamageableItem() && (
            s.is(ItemTags.PICKAXES) || s.is(ItemTags.AXES) || s.is(ItemTags.SHOVELS)
            || s.is(ItemTags.HOES) || s.is(ItemTags.SWORDS) || s.is(ItemTags.SPEARS)
            || s.is(Items.BOW) || s.is(Items.CROSSBOW) || s.is(Items.TRIDENT)
            || s.is(Items.MACE) || s.is(Items.FISHING_ROD) || s.is(Items.SHEARS)
            || s.is(Items.BRUSH) || s.is(Items.FLINT_AND_STEEL)
            || s.is(Items.CARROT_ON_A_STICK) || s.is(Items.WARPED_FUNGUS_ON_A_STICK));
    }
    void scan(boolean hotbar, boolean named) {
        pending.clear();
        if (!clear()) return;
        for (int i=3; i<(hotbar ? 39 : 30); i++) {
            ItemStack s = at(i);
            if ((named || !s.has(DataComponents.CUSTOM_NAME)) && tool(s) && removable(s))
                pending.put(i, s.copy());
        }
    }
    boolean valid() {
        if (!clear()) return false;
        for (var e : pending.entrySet())
            if (!ItemStack.matches(e.getValue(), at(e.getKey()))) return false;
        return true;
    }
    // Complete one item on the client thread. Vanilla predicts the three clicks
    // locally and the server processes them in order, including its XP roll.
    boolean step(Click click) {
        if (pending.isEmpty() || !valid()) return false;
        int i = pending.keySet().iterator().next();
        ItemStack original = pending.get(i);
        click.send(i, ContainerInput.QUICK_MOVE);
        if (!at(i).isEmpty() || !ItemStack.matches(original, at(0)) || !at(1).isEmpty()
                || !menu.getCarried().isEmpty()) return false;
        ItemStack result = at(2).copy();
        if (!result.is(original.getItem()) || result.getCount()!=1 || removable(result)
                || result.getDamageValue()!=original.getDamageValue()) return false;
        click.send(2, ContainerInput.PICKUP);
        if (!ItemStack.matches(menu.getCarried(), result) || !at(i).isEmpty()) return false;
        click.send(i, ContainerInput.PICKUP);
        if (!clear() || !ItemStack.matches(result,at(i))) return false;
        pending.remove(i);
        return true;
    }
}
