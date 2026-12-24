package hk.anson.grind;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;

import java.util.List;
import static net.minecraft.world.inventory.ContainerInput.*;

/** A job owns one vanilla menu, never spans a close or re-open, and leaves the
 * cursor empty between moves. Each step uses ordinary vanilla menu prediction. */
final class BatchStorage {
    enum Group {
        FISH("group.fish",Items.COD,Items.SALMON,Items.TROPICAL_FISH,Items.PUFFERFISH),
        TREASURE("group.treasure",Items.ENCHANTED_BOOK,Items.NAME_TAG,Items.NAUTILUS_SHELL,Items.SADDLE),
        GEAR("group.gear",Items.BOW,Items.FISHING_ROD),
        JUNK("group.junk",Items.BAMBOO,Items.BONE,Items.BOWL,Items.INK_SAC,Items.LEATHER,Items.LEATHER_BOOTS,
            Items.LILY_PAD,Items.POTION,Items.ROTTEN_FLESH,Items.STICK,Items.STRING,Items.TRIPWIRE_HOOK),
        ALL("group.all");

        final String title;
        final List<Item> types;
        Group(String title,Item... items) { this.title=title; types=List.of(items); }

        boolean accepts(ItemStack s) {
            int key=rank(s);
            return key>=0 && (this==ALL || key/100==ordinal());
        }
    }
    static final Group[] CATEGORIES={Group.FISH,Group.TREASURE,Group.GEAR,Group.JUNK};
    static int rank(ItemStack s) {
        if (s.isEmpty() || s.has(DataComponents.CUSTOM_NAME)) return -1;
        if (s.is(Items.POTION)) {
            var contents=s.get(DataComponents.POTION_CONTENTS);
            if (contents==null || !contents.is(Potions.WATER)) return -1;
        }
        if (s.is(Items.LEATHER_BOOTS) && (!s.getEnchantments().isEmpty() || s.has(DataComponents.DYED_COLOR))) return -1;
        for (var group : CATEGORIES) {
            int sub=group.types.indexOf(s.getItem());
            if (sub>=0) return group.ordinal()*100+sub;
        }
        return -1;
    }

    enum Mode { TAKE, STORE, SORT }
    enum Result { MORE, DONE, FULL, CHANGED }
    final AbstractContainerMenu menu;
    final int size;
    final Mode mode;
    final Group group;
    final ItemStack[] expected;
    static final int STEP_TICKS=4;
    private static final int QUIET_CHECKS=40/STEP_TICKS;
    int moved, steps;
    private int quiet;
    boolean waiting() { return mode==Mode.TAKE && quiet>0; }

    BatchStorage(AbstractContainerMenu menu,Mode mode,Group group) {
        this.menu=menu;
        this.mode=mode;
        this.group=group;
        size=menu instanceof ChestMenu chest ? chest.getRowCount()*9 :
            menu instanceof ShulkerBoxMenu ? 27 : 0;
        if (size==0 || size+36!=menu.slots.size()) throw new IllegalArgumentException("Unsupported storage");
        expected=new ItemStack[menu.slots.size()];
        snapshot();
    }

    ItemStack at(int i) { return menu.getSlot(i).getItem(); }
    private void snapshot() {
        for (int i=0;i<expected.length;i++) expected[i]=at(i).copy();
    }
    private boolean validateAndRefresh() {
        if (!menu.getCarried().isEmpty() || expected.length!=menu.slots.size()) return false;
        // TAKE chooses from live slots on each pass. Refresh only the box
        // side, so move() checks the exact stack just selected. Inventory,
        // sorting and deposits still stop on any unexpected change.
        for (int i=0;i<expected.length;i++) {
            if (ItemStack.matches(expected[i],at(i))) continue;
            if (mode!=Mode.TAKE || i>=size) return false;
            expected[i]=at(i).copy();
            quiet=0;
        }
        return true;
    }
    static boolean enchantedTool(ItemStack s) {
        return Batch.tool(s) && !s.getEnchantments().isEmpty();
    }

    // Pick up a single stack, move/merge/exchange, return any remainder to the
    // exact source. Never send a click outside this menu or use a drop action.
    private boolean move(int from,int to,Batch.Click click) {
        ItemStack a=expected[from], b=expected[to];
        if (from==to || a.isEmpty() || !menu.getSlot(to).mayPlace(a)
                || (!b.isEmpty() && !menu.getSlot(from).mayPlace(b))) return false;
        ItemStack left=b, right=a;
        if (!b.isEmpty() && ItemStack.isSameItemSameComponents(a,b)) {
            int n=Math.min(a.getCount(),menu.getSlot(to).getMaxStackSize(a)-b.getCount());
            if (n<=0) return false;
            left=a.copyWithCount(a.getCount()-n);
            right=b.copyWithCount(b.getCount()+n);
        }
        click.send(from,PICKUP);
        if (!at(from).isEmpty() || !ItemStack.matches(menu.getCarried(),a) || !ItemStack.matches(at(to),b)) return false;
        click.send(to,PICKUP);
        if (!menu.getCarried().isEmpty() && at(from).isEmpty()) click.send(from,PICKUP);
        return menu.getCarried().isEmpty() && ItemStack.matches(at(from),left) && ItemStack.matches(at(to),right);
    }

    private Result take(Batch.Click click) {
        int from=0;
        while (from<size && !enchantedTool(at(from))) from++;
        if (from==size) {
            for (int i=size;i<size+36;i++) if (at(i).isEmpty())
                return ++quiet>=QUIET_CHECKS ? Result.DONE : Result.MORE;
            return Result.DONE;
        }
        quiet=0;
        // Vanilla shift-click fills hotbar first. Prefer the three rows used by
        // the grindstone's default scan, and use empty hotbar slots last.
        for (int i=size;i<size+36;i++) if (at(i).isEmpty()) {
            if (!move(from,i,click)) return Result.CHANGED;
            moved++;
            return Result.MORE;
        }
        return Result.FULL;
    }

    private Result store(Batch.Click click) {
        boolean remaining=false;
        for (int i=size;i<size+27;i++) {
            ItemStack s=at(i);
            if (!group.accepts(s)) continue;
            remaining=true;
            boolean fits=false;
            for (int j=0;j<size;j++) {
                ItemStack dst=at(j);
                if (menu.getSlot(j).mayPlace(s) && (dst.isEmpty() ||
                    (ItemStack.isSameItemSameComponents(s,dst) && dst.getCount()<menu.getSlot(j).getMaxStackSize(s)))) {
                    fits=true;
                    break;
                }
            }
            if (!fits) continue; // A later stack may fit despite no empty slots.
            int before=s.getCount();
            click.send(i,QUICK_MOVE);
            int n=before-at(i).getCount();
            if (n<=0 || !menu.getCarried().isEmpty()) return Result.CHANGED;
            moved+=n;
            return Result.MORE;
        }
        return remaining ? Result.FULL : Result.DONE;
    }

    // Deposits use the fishing whitelist. Sorting operates only inside the
    // box, including renamed stacks and items registered by other mods.
    static int sortKey(ItemStack stack) {
        if (stack.isEmpty()) return Integer.MAX_VALUE;
        for (Group category:CATEGORIES) {
            int sub=category.types.indexOf(stack.getItem());
            if (sub>=0) return category.ordinal()*100+sub;
        }
        return 400+BuiltInRegistries.ITEM.getId(stack.getItem());
    }

    private Result sort(Batch.Click click) {
        for (int i=0;i<size;i++) {
            ItemStack s=at(i);
            if (s.isEmpty() || !s.isStackable() || s.getCount()>=menu.getSlot(i).getMaxStackSize(s)) continue;
            for (int j=i+1;j<size;j++) if (ItemStack.isSameItemSameComponents(s,at(j)))
                return move(j,i,click) ? Result.MORE : Result.CHANGED;
        }
        // A swap can move a partial stack before a full one. Merge again
        // on the next step and keep all empty slots at the end.
        for (int i=0;i<size;i++) {
            int best=i, key=sortKey(at(i));
            for (int j=i+1;j<size;j++) {
                int candidate=sortKey(at(j));
                if (candidate<key) { best=j; key=candidate; }
            }
            if (best!=i) return move(best,i,click) ? Result.MORE : Result.CHANGED;
        }
        return Result.DONE;
    }

    Result step(Batch.Click click) {
        if (!validateAndRefresh()) return Result.CHANGED;
        // TAKE can wait through an arbitrarily long feed. Each successful
        // move consumes an empty inventory slot, so at most 36 can succeed.
        if (mode!=Mode.TAKE && ++steps>size*4+72) return Result.CHANGED;
        Result result=switch(mode) {
            case TAKE -> take(click);
            case STORE -> store(click);
            case SORT -> sort(click);
        };
        if (result==Result.MORE && !waiting()) snapshot();
        return result;
    }
}
