package hk.anson.grind;

import java.util.*;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.Vec3;
import static hk.anson.grind.BatchText.tr;

// In-memory snapshots from opened containers, scoped to the current world.
/** Associate opened containers with world positions and cache copied stacks for the current world. */
final class BatchLibrary {
    record Source(ItemStack stack, BlockPos box, int slot) {
        String label() {
            if (box != null) return box.getX()+", "+box.getY()+", "+box.getZ()+"  #"+(slot+1);
            if (slot<9) return tr("lib.bar",slot+1);
            if (slot<36) return tr("lib.bag",slot-8);
            return slot==40 ? tr("lib.hand") : tr("lib.armor",slot-35);
        }
    }
    record Box(BlockPos first,BlockPos second,Block type) {
        boolean near(Vec3 p) {
            return p.distanceToSqr(Vec3.atCenterOf(first))<=100 ||
                (second!=null && p.distanceToSqr(Vec3.atCenterOf(second))<=100);
        }
        boolean ender() { return type==Blocks.ENDER_CHEST; }
        boolean contains(BlockPos p) { return first.equals(p) || (second!=null && second.equals(p)); }
    }
    record Snapshot(List<Source> books,int boxes) {}
    private final Map<Box,List<Source>> cache=new LinkedHashMap<>();
    private Level world;
    private Box pending,opened;
    private AbstractContainerMenu menu;
    private long expiry;
    private final BatchPlannerScreen.Prefs prefs=new BatchPlannerScreen.Prefs();

    static void register() {
        var lib=new BatchLibrary();
        var key=BatchKeys.register("library",InputConstants.KEY_Y,2);
        UseBlockCallback.EVENT.register((player,level,hand,hit)->{
            if (level.isClientSide() && player==Minecraft.getInstance().player) {
                lib.world(level);
                lib.expect(locate(level,hit.getBlockPos()));
            }
            return InteractionResult.PASS;
        });
        ScreenEvents.AFTER_INIT.register((mc,screen,w,h)->{
            if (screen instanceof AnvilScreen anvil && mc.level!=null && mc.player!=null) {
                lib.world(mc.level);
                new BatchAnvilPanel(mc,anvil,lib.prefs,w,h);
                return;
            }
            AbstractContainerMenu menu=screen instanceof ContainerScreen c ? c.getMenu() :
                screen instanceof ShulkerBoxScreen b ? b.getMenu() : null;
            if (menu==null || mc.level==null) return;
            if (menu!=lib.menu) {
                var box=lib.pending;
                lib.pending=null;
                if (box==null || lib.world!=mc.level || mc.level.getGameTime()>lib.expiry ||
                    !box.equals(locate(mc.level,box.first)) ||
                    (box.type instanceof ShulkerBoxBlock)!=(screen instanceof ShulkerBoxScreen) ||
                    menu.slots.size()!=36+(box.second==null ? 27 : 54)) return;
                lib.opened=box;
                lib.menu=menu;
            }
            if (BatchFetch.busy()) ScreenMouseEvents.allowMouseClick(screen).register((s,e)->BatchFetch.manualClick());
            // Highlight exact matches, independently of the opt-in fetch job.
            var guide=lib.prefs.guide;
            var box=lib.opened;
            if (guide.stream().anyMatch(b->box.first.equals(b.box()))) {
                int x=(w-176)/2;
                int y=(h-(screen instanceof ShulkerBoxScreen ? 167 : 114+2*(menu.slots.size()-36)))/2;
                ScreenEvents.afterForeground(screen).register((s,g)->{
                    if (lib.menu!=menu || mc.player==null || lib.prefs.guide!=guide) return;
                    for (var b:guide) if (marked(b,box,guide,menu)) {
                        var slot=menu.getSlot(b.slot());
                        g.outline(x+slot.x-1,y+slot.y-1,18,18,0xffffce4a);
                    }
                });
            }
            // Contents arrive after the menu opens. Capture once at close, including hopper changes.
            ScreenEvents.remove(screen).register(s->{
                if (lib.menu==menu && lib.world==mc.level && lib.opened!=null) {
                    lib.remember(lib.opened,menu);
                    lib.menu=null;
                    lib.opened=null;
                }
            });
        });
        ClientTickEvents.END_CLIENT_TICK.register(mc->{
            lib.world(mc.level);
            if (BatchFetch.busy()) {
                boolean stop=false;
                while (key.consumeClick()) stop=true;
                BatchFetch.tick(mc,stop);
                return;
            }
            while (key.consumeClick()) {
                if (mc.level!=null && mc.player!=null && mc.player.isAlive() && mc.gui.screen()==null &&
                    mc.player.containerMenu==mc.player.inventoryMenu) {
                    mc.gui.setScreen(new BatchPlannerScreen(mc,lib.snapshot(mc),lib.prefs,lib));
                }
            }
        });
    }
    void expect(Box box) {
        pending=box;
        expiry=world.getGameTime()+60;
    }
    Box cached(BlockPos first) {
        for (var b:cache.keySet()) if (b.first.equals(first)) return b;
        return null;
    }
    boolean matches(AbstractContainerMenu screenMenu,Box box) {
        return menu==screenMenu && box!=null && box.equals(opened);
    }
    static boolean marked(Source b,Box box,List<Source> guide,AbstractContainerMenu menu) {
        int first=menu.slots.size()-36;
        if (!box.first.equals(b.box()) || b.slot()<0 || b.slot()>=first ||
                !ItemStack.matches(menu.getSlot(b.slot()).getItem(),b.stack())) return false;
        int need=0;
        for (var s:guide) if (ItemStack.matches(s.stack(),b.stack())) need++;
        for (int i=first;i<menu.slots.size();i++)
            if (ItemStack.matches(menu.getSlot(i).getItem(),b.stack())) need--;
        return need>0;
    }
    void world(Level next) {
        if (next==world) return;
        world=next; pending=opened=null; menu=null; cache.clear(); prefs.clear();
    }
    static Box locate(Level level,BlockPos p) {
        var state=level.getBlockState(p);
        Block block=state.getBlock();
        if (block instanceof ChestBlock) {
            var side=state.getValue(ChestBlock.TYPE);
            if (side!=ChestType.SINGLE) {
                var other=p.relative(ChestBlock.getConnectedDirection(state));
                return side==ChestType.RIGHT ? new Box(p.immutable(),other,block) : new Box(other,p.immutable(),block);
            }
        } else if (!(block instanceof BarrelBlock || block instanceof ShulkerBoxBlock || block==Blocks.ENDER_CHEST)) return null;
        return new Box(p.immutable(),null,block);
    }
    void remember(Box box,AbstractContainerMenu openedMenu) {
        List<Source> found=new ArrayList<>();
        for (int i=0;i<openedMenu.slots.size()-36;i++) {
            var item=openedMenu.getSlot(i).getItem();
            if (item.is(Items.ENCHANTED_BOOK)) found.add(new Source(item.copy(),box.first,i));
        }
        cache.keySet().removeIf(b->b.contains(box.first) || (box.second!=null && b.contains(box.second)) ||
            (b.ender() && box.ender()));
        cache.put(box,found);
        if (cache.size()>256) cache.remove(cache.keySet().iterator().next());
    }
    Snapshot nearby(Vec3 pos) {
        int count=0;
        List<Source> list=new ArrayList<>();
        for (var e:cache.entrySet()) {
            Box b=e.getKey();
            if (!b.near(pos) || !b.equals(locate(world,b.first))) continue;
            count++;
            list.addAll(e.getValue());
        }
        list.sort(Comparator.comparingDouble(s->pos.distanceToSqr(Vec3.atCenterOf(s.box))));
        return new Snapshot(list,count);
    }
    Snapshot snapshot(Minecraft mc) {
        var inv=mc.player.getInventory();
        List<Source> books=new ArrayList<>();
        for (int i=0;i<=40;i++) {
            var item=inv.getItem(i);
            if (item.is(Items.ENCHANTED_BOOK)) books.add(new Source(item.copy(),null,i));
        }
        var around=nearby(mc.player.position());
        books.addAll(around.books);
        return new Snapshot(books,around.boxes);
    }
}
