package hk.anson.grind;
import java.util.*;
import net.minecraft.core.*;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Blocks;
import static hk.anson.grind.BatchLibrary.*;
import static hk.anson.grind.LibrarySmoke.book;
import static org.mockito.Mockito.*;

/** Check merge execution, server prices and failure handling. */
final class AnvilSmoke {
    static class TestMenu extends AnvilMenu implements BatchCostSync {
        long revision;
        int server;
        TestMenu(Inventory inv) { super(10,inv); }
        public long stillwater$revision() {return revision;}
        public int stillwater$serverCost() {return server;}
        void ack(int value) { setData(0,value); server=value; revision++; }
    }
    static void run(Player p,Holder<Enchantment> power) {
        var inv=new Inventory(p,new EntityEquipment());
        when(p.getInventory()).thenReturn(inv);
        var box=new Box(new BlockPos(4,71,8),null,Blocks.BARREL);
        var chest=ChestMenu.threeRows(4,inv);
        var s=new Source(book(power,1,0).stack(),box.first(),19);
        var route=List.of(s);
        chest.getSlot(19).set(s.stack().copy());
        assert marked(s,box,route,chest);
        chest.getSlot(19).set(book(power,2,0).stack());
        assert !marked(s,box,route,chest);
        chest.getSlot(19).set(s.stack().copy());
        inv.setItem(8,s.stack().copy());
        assert !marked(s,box,route,chest);
        assert !marked(s,new Box(BlockPos.ZERO,null,Blocks.BARREL),route,chest);
        System.out.println("PASS: pickup highlights exact box + slot + item and clears collected books");
        var prefs=new BatchPlannerScreen.Prefs();
        var menu=new TestMenu(inv);
        var clicks=new ArrayList<Integer>();
        Batch.Click send=(slot,kind)->{
            clicks.add(slot);
            menu.clicked(slot,0,kind,p);
        };
        prefs.slot=-1; prefs.goals.put(power,3);
        assert BatchAnvil.preview(menu,p,prefs).issue().equals("auto.missing");
        for(int i:new int[]{0,9,35}) inv.setItem(i,s.stack().copy());
        var saved=new ArrayList<Source>();
        for(int i=0;i<4;i++) saved.add(new Source(s.stack().copy(),box.first(),3+i));
        prefs.recipe=new BatchPlan(inv,null,saved,prefs.goals);
        inv.setItem(3,book(power,3,3).stack());
        var pinned=BatchAnvil.preview(menu,p,prefs).job();
        assert pinned.plan==prefs.recipe && pinned.plan.steps.size()==3;
        inv.setItem(3,ItemStack.EMPTY);
        prefs.recipe=null;
        System.out.println("PASS: displayed steps retained when chest books move and an extra higher book appears");
        p.experienceLevel=8;
        var job=BatchAnvil.preview(menu,p,prefs).job();
        assert job.remaining==9 && !job.enough() && clicks.isEmpty();
        assert job.advance(send).equals("auto.xp") && clicks.isEmpty();
        p.experienceLevel=20;
        doAnswer(c->{p.experienceLevel+=(int)c.getArgument(0);return null;}).when(p).giveExperienceLevels(anyInt());
        inv.setItem(0,new ItemStack(Items.APPLE));
        assert job.advance(send).equals("auto.changed") && clicks.isEmpty();
        inv.setItem(0,s.stack().copy());
        for(int n=0;n<3;n++) {
            assert job.advance(send)==null;
            assert job.advance(send)==null;
            int price=menu.getCost();
            assert price==(n<2?2:5);
            for(int i=0;i<8;i++) assert job.advance(send)==null;
            assert clicks.size()==n*4+2;
            menu.ack(price);
            assert job.advance(send)==null;
            assert BatchAnvil.clear(menu) && clicks.size()==n*4+4;
            assert job.advance(send)==null;
            menu.ack(0);
            assert Objects.equals(job.advance(send),n==2?"auto.done":null);
        }
        assert p.experienceLevel==11 && job.remaining==0;
        assert menu.getItems().stream().filter(a->!a.isEmpty()).count()==1;
        assert menu.getItems().stream().anyMatch(a->BatchPlan.level(a,power)==3);
        System.out.println("PASS: anvil 4 books to III in 3 steps, exact 9 levels, delayed sync, XP & item changes");
        prefs.slot=1; prefs.selected=new ItemStack(Items.BOW);
        assert BatchAnvil.preview(menu,p,prefs).issue().equals("auto.gear");
        inv.setItem(1,prefs.selected.copy());
        job=BatchAnvil.preview(menu,p,prefs).job();
        assert job.advance(send)==null && job.advance(send)==null;
        menu.ack(menu.getCost());
        assert job.advance(send)==null;
        menu.ack(0);
        assert job.advance(send).equals("auto.done");
        assert BatchPlan.level(inv.getItem(1),power)==3 && BatchAnvil.clear(menu);
        prefs.slot=-1; prefs.goals.put(power,2);
        inv.setItem(0,s.stack().copy()); inv.setItem(19,s.stack().copy());
        p.experienceLevel=40;
        job=BatchAnvil.preview(menu,p,prefs).job();
        assert job.advance(send)==null && job.advance(send)==null;
        menu.ack(23);
        assert job.advance(send).equals("auto.price") && p.experienceLevel==40;
        assert menu.getSlot(0).hasItem() && menu.getSlot(1).hasItem();
        menu.ack(0);
        for(int i=0;i<59;i++) assert job.advance(send)==null;
        assert job.advance(send).equals("auto.sync") && p.experienceLevel==40;
        System.out.println("PASS: apply to selected bow, return to same slot, cost mismatch & timeout stop");
    }
}
