package hk.anson.grind;
import java.util.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.*;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.*;
import static org.mockito.Mockito.*;
import static hk.anson.grind.BatchLibrary.*;
import static hk.anson.grind.FishingSmoke.field;

/** Exercise book collection, path selection and interrupted fetches. */
final class FetchSmoke {
    static void run(Holder<Enchantment> power) throws Exception {
        var zero=BlockPos.ZERO;
        var detour=BatchRoute.find(zero,zero,p->!p.equals(zero.east()),p->p.equals(zero.east(2)));
        assert detour.size()==5 && !detour.contains(zero.east());
        assert BatchRoute.find(zero,zero,p->p.getX()!=1,p->p.getX()==2)==null;
        assert BatchRoute.find(zero,zero,p->true,p->p.getX()>10)==null;
        System.out.println("PASS: walk detour, blocked path and ten-block search limit");
        var old=Minecraft.getInstance();
        var mc=mock(Minecraft.class);
        var p=mock(LocalPlayer.class);
        var world=mock(ClientLevel.class);
        mc.player=p; mc.level=world; mc.gameMode=mock(MultiPlayerGameMode.class);
        var opt=mock(Options.class);
        field(Minecraft.class,mc,"options",opt);
        field(Minecraft.class,mc,"gui",mock(Gui.class));
        field(Options.class,opt,"keyAttack",mock(KeyMapping.class));
        field(Options.class,opt,"keyUse",mock(KeyMapping.class));
        var inv=new Inventory(p,new EntityEquipment());
        var menu=mock(InventoryMenu.class);
        field(Player.class,p,"inventoryMenu",menu);p.containerMenu=menu;
        when(menu.getCarried()).thenReturn(ItemStack.EMPTY);
        when(mc.isWindowActive()).thenReturn(true);
        when(p.getInventory()).thenReturn(inv);
        when(p.isAlive()).thenReturn(true); when(p.onGround()).thenReturn(true);
        when(p.blockInteractionRange()).thenReturn(4.5);
        when(p.getEyeHeight()).thenReturn(1.62f);
        when(p.getMainHandItem()).thenReturn(ItemStack.EMPTY);
        when(p.getOffhandItem()).thenReturn(ItemStack.EMPTY);
        when(p.level()).thenReturn(world);
        var border=mock(WorldBorder.class);
        when(world.getWorldBorder()).thenReturn(border);
        when(border.isWithinBounds(any(BlockPos.class))).thenReturn(true);
        var lib=new BatchLibrary();lib.world(world);
        BlockPos a=new BlockPos(2,71,0), b=new BlockPos(9,71,0);
        var one=new Box(a,null,Blocks.BARREL);var two=new Box(b,null,Blocks.BARREL);
        var first=ChestMenu.threeRows(11,inv);var second=ChestMenu.threeRows(12,inv);
        var stack=LibrarySmoke.book(power,1,0).stack();
        first.getSlot(0).set(stack.copy()); first.getSlot(3).set(stack.copy());
        first.getSlot(1).set(LibrarySmoke.book(power,3,1).stack());
        second.getSlot(26).set(stack.copy());
        first.incrementStateId();second.incrementStateId();
        lib.remember(one,first);lib.remember(two,second);
        var books=List.of(new Source(stack,a,0),new Source(stack,a,3),new Source(stack,b,26));
        inv.setItem(3,stack.copy());
        assert BatchFetch.needed(inv,books).size()==2;
        inv.setItem(3,ItemStack.EMPTY);
        assert !BatchFetch.matchesSlot(first,one,new Source(stack,a,1));
        assert !BatchFetch.matchesSlot(first,one,new Source(stack,b,0));
        var start=new Vec3(.5,70,.5);
        Vec3[] pos={start},v={Vec3.ZERO};
        float[] yaw={0};
        when(p.position()).thenAnswer(c->pos[0]);
        when(p.blockPosition()).thenAnswer(c->BlockPos.containing(pos[0]));
        when(p.getEyePosition()).thenAnswer(c->pos[0].add(0,1.62,0));
        when(p.getDeltaMovement()).thenAnswer(c->v[0]);
        doAnswer(c->{yaw[0]=c.getArgument(0);return null;}).when(p).setYRot(anyFloat());
        when(world.getBlockState(any(BlockPos.class))).thenAnswer(c->{
            BlockPos x=c.getArgument(0);
            if (x.equals(a)||x.equals(b)) return Blocks.BARREL.defaultBlockState();
            return x.getY()==69 ? Blocks.STONE.defaultBlockState() : Blocks.AIR.defaultBlockState();
        });
        when(world.clip(any(ClipContext.class))).thenAnswer(c->{
            var aim=((ClipContext)c.getArgument(0)).getTo();
            return new BlockHitResult(aim,Direction.WEST,BlockPos.containing(aim),false);
        });
        var screen=mock(Screen.class);
        when(mc.gui.screen()).thenAnswer(c->p.containerMenu==menu?null:screen);
        var visits=new ArrayList<BlockPos>();
        when(mc.gameMode.useItemOn(eq(p),eq(InteractionHand.MAIN_HAND),any())).thenAnswer(c->{
            var hit=(BlockHitResult)c.getArgument(2);
            assert hit.getLocation().distanceTo(pos[0].add(0,1.62,0))<=4.5;
            var box=a.equals(hit.getBlockPos())?one:two;
            visits.add(box.first());
            p.containerMenu=box==one?first:second;
            field(BatchLibrary.class,lib,"opened",box);
            field(BatchLibrary.class,lib,"menu",p.containerMenu);
            return InteractionResult.SUCCESS;
        });
        doAnswer(c->{p.containerMenu=menu;return null;}).when(p).closeContainer();
        doAnswer(c->{
            assert p.containerMenu.containerId==(int)c.getArgument(0);
            assert c.getArgument(3)==ContainerInput.QUICK_MOVE;
            p.containerMenu.clicked(c.getArgument(1),0,ContainerInput.QUICK_MOVE,p);
            return null;
        }).when(mc.gameMode).handleContainerInput(anyInt(),anyInt(),anyInt(),any(),eq(p));
        field(Minecraft.class,null,"instance",mc);
        try {
            for(int i=0;i<36;i++) inv.setItem(i,new ItemStack(Items.DIRT));
            assert "fetch.full".equals(BatchFetch.begin(mc,lib,books));
            inv.clearContent();
            assert BatchFetch.begin(mc,lib,books)==null;
            BatchFetch.tick(mc,true);
            assert !BatchFetch.busy() && visits.isEmpty();
            assert BatchFetch.begin(mc,lib,books)==null;
            for(int tick=0;tick<550 && BatchFetch.busy();tick++) {
                BatchFetch.tick(mc,false);
                var speed=BatchFetch.forward(Input.EMPTY)*.098;
                double r=Math.toRadians(yaw[0]);
                v[0]=v[0].scale(.546).add(-Math.sin(r)*speed,0,Math.cos(r)*speed);
                pos[0]=pos[0].add(v[0]);
            }
            assert !BatchFetch.busy();
            assert visits.equals(List.of(a,b)):visits;
            assert BatchFetch.count(inv,stack)==3;
            assert BatchFetch.horizontal(pos[0],start)<.25:pos[0];
            assert first.getSlot(1).hasItem() && menu==p.containerMenu && p.experienceLevel==0;
            System.out.println("PASS: cancel, full bag, two boxes, walking, three identical books, unrelated book preserved, return to start");
        } finally { BatchFetch.tick(mc,true);field(Minecraft.class,null,"instance",old); }
    }
}
