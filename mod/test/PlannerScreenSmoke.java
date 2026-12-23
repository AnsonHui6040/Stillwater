package hk.anson.grind;
import static org.mockito.Mockito.*;
import java.util.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import static hk.anson.grind.FishingSmoke.field;
import static hk.anson.grind.BatchLibrary.*;
/** Check the planner screen and action buttons using test fixtures. */
final class PlannerScreenSmoke {
    static void press(BatchPlannerScreen screen,int index) {
        var b=(Button)screen.children().get(index);
        assert b.active;
        b.onPress(null);
    }
    static Button fetchButton(BatchPlannerScreen ui,boolean enabled) {
        var b=(Button)ui.children().get(ui.children().size()-2);
        assert b.getMessage().getString().matches(".*(fetch[.]|pickup.tab|lib.books|lib.enchants|lib.anvil).*") : b.getMessage();
        assert b.active==enabled;
        assert b.getX()>((Button)ui.children().get(ui.children().size()-3)).getRight();
        assert b.getRight()<((Button)ui.children().getLast()).getX();
        return b;
    }
    @SuppressWarnings("unchecked")
    static void run(HolderLookup.RegistryLookup<Enchantment> reg) throws Exception {
        var old=Minecraft.getInstance();
        var mc=mock(Minecraft.class);
        mc.player=mock(LocalPlayer.class);
        mc.level=mock(ClientLevel.class);
        var inv=new Inventory(mc.player,new EntityEquipment());
        inv.setItem(0,new ItemStack(Items.BOW));
        when(mc.player.getInventory()).thenReturn(inv);
        when(mc.getLastInputType()).thenReturn(InputType.NONE);
        when(mc.getNarrator()).thenReturn(mock(GameNarrator.class));
        field(Minecraft.class,mc,"font",mock(Font.class));
        var access=mock(RegistryAccess.Frozen.class);
        when(mc.level.registryAccess()).thenReturn(access);
        Registry<Enchantment> registry=mock(Registry.class);
        when(access.lookupOrThrow(Registries.ENCHANTMENT)).thenReturn(registry);
        when(registry.listElements()).thenAnswer(c->reg.listElements());
        var state=new BatchPlannerScreen.Prefs();
        var snapshot=new Snapshot(List.of(LibrarySmoke.book(reg.getOrThrow(Enchantments.POWER),4,1)),0);
        field(Minecraft.class,null,"instance",mc);
        try {
            var ui=new BatchPlannerScreen(mc,snapshot,state,new BatchLibrary());
            ui.init(320,240);
            var shortcut=fetchButton(ui,true);
            int fixedX=shortcut.getX(),fixedY=shortcut.getY();
            shortcut.onPress(null);
            assert fetchButton(ui,true).getY()==fixedY;
            assert !BatchFetch.busy();
            press(ui,0);
            press(ui,4);
            assert state.goals.containsKey(reg.getOrThrow(Enchantments.POWER));
            assert !state.goals.containsKey(reg.getOrThrow(Enchantments.SHARPNESS));
            press(ui,1);
            assert fetchButton(ui,false).getX()==fixedX;
            press(ui,4); // browse nearby books inside the middle stage
            assert fetchButton(ui,true).getX()==fixedX;
            press(ui,4);
            assert !fetchButton(ui,false).active;
            press(ui,2);
            assert fetchButton(ui,true).getX()==fixedX;
            press(ui,0); press(ui,5);
            assert state.goals.isEmpty();
            press(ui,3);
            assert fetchButton(ui,true).getX()==fixedX;
            press(ui,6);
            assert state.slot==-1;
            press(ui,6);
            assert state.goals.size()==1;
            press(ui,2);
            for(var child:ui.children()) {
                var button=(Button)child;
                assert button.getX()>=0 && button.getRight()<=320;
                assert button.getY()>=0 && button.getBottom()<=240;
            }
            state.goals.clear();
            state.goals.put(reg.getOrThrow(Enchantments.POWER),4);
            var source=new Source(snapshot.books().getFirst().stack(),new BlockPos(5,70,0),7);
            var lib=new BatchLibrary();
            lib.world(mc.level);
            var fetch=new BatchPlannerScreen(mc,new Snapshot(List.of(source),1),state,lib);
            fetch.init(320,240); press(fetch,1);
            assert state.guide.size()==1 && !BatchFetch.busy();
            var get=(Button)fetch.children().get(fetch.children().size()-2);
            assert get.getMessage().getString().contains("fetch.start") && get.active;
            assert get.getRight()<((Button)fetch.children().getLast()).getX();
            press(fetch,2);
            assert fetch.children().stream().noneMatch(c->((Button)c).getMessage().getString().contains("fetch.start"));
            fetchButton(fetch,true).onPress(null);
            assert !BatchFetch.busy();
            var pos=source.box();
            var barrel=net.minecraft.world.level.block.Blocks.BARREL;
            when(mc.level.getBlockState(pos)).thenReturn(barrel.defaultBlockState());
            var chest=net.minecraft.world.inventory.ChestMenu.threeRows(3,inv);
            chest.getSlot(7).set(source.stack().copy());
            lib.remember(new Box(pos,null,barrel),chest);
            mc.gameMode=mock(net.minecraft.client.multiplayer.MultiPlayerGameMode.class);
            when(mc.player.isAlive()).thenReturn(true);
            when(mc.player.position()).thenReturn(net.minecraft.world.phys.Vec3.atCenterOf(pos));
            when(mc.player.blockPosition()).thenReturn(pos);
            var im=mock(net.minecraft.world.inventory.InventoryMenu.class);
            field(net.minecraft.world.entity.player.Player.class,mc.player,"inventoryMenu",im);
            mc.player.containerMenu=im;
            when(im.getCarried()).thenReturn(ItemStack.EMPTY);
            field(Minecraft.class,mc,"gui",mock(net.minecraft.client.gui.Gui.class));
            fetchButton(fetch,true).onPress(null);
            assert BatchFetch.busy() : "active button must start a fetch";
            BatchFetch.tick(mc,true);
            assert !BatchFetch.busy();
            for (int width:new int[]{320,480,850}) {
                var bowState=new BatchPlannerScreen.Prefs();
                bowState.slot=0;
                bowState.goals.put(reg.getOrThrow(Enchantments.POWER),4);
                var ready=new BatchPlannerScreen(mc,snapshot,bowState,lib);
                ready.init(width,width*3/4);
                press(ready,1);
                var preview=fetchButton(ready,true);
                assert preview.getMessage().getString().endsWith("lib.anvil");
                preview.onPress(null);
                assert !((Button)ready.children().get(2)).active && !BatchFetch.busy();
                var carried=new BatchPlannerScreen(mc,snapshot,state,lib);
                carried.init(width,width*3/4);
                fetchButton(carried,true).onPress(null);
                assert !fetchButton(carried,false).active;
                var incomplete=new BatchPlannerScreen(mc,new Snapshot(List.of(),0),state,lib);
                incomplete.init(width,width*3/4);
                fetchButton(incomplete,true).onPress(null);
                assert !fetchButton(incomplete,false).active;
            }
            System.out.println("PASS: three stages and nested nearby books, no goal, missing books, carried, enabled click starts fetch, 3 screen sizes");
            assert inv.getItem(0).is(Items.BOW);
            System.out.println("PASS: 320x240 planner UI, select bow picks, materials, steps, reset and books only");
        } finally { field(Minecraft.class,null,"instance",old); }
    }
}
