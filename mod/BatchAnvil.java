package hk.anson.grind;

import java.util.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.*;
import hk.anson.grind.BatchLibrary.Source;
import hk.anson.grind.BatchPlan.Node;

// A confirmed run is bound to one menu and one inventory snapshot. Only vanilla clicks.
/** Execute one displayed merge tree. Wait for synchronized costs and inventory receipts between clicks. */
final class BatchAnvil {
    enum Phase { LEFT, RIGHT, PRICE, RECEIPT }
    final AnvilMenu menu;
    final Player player;
    final BatchCostSync sync;
    final BatchPlan plan;
    final Map<Node,Integer> positions=new IdentityHashMap<>();
    final Map<Integer,ItemStack> expected=new HashMap<>();
    int done,remaining;
    private int wait;
    private long revision;
    Phase phase=Phase.LEFT;

    record Preview(BatchAnvil job,String issue) {}
    static Preview preview(AnvilMenu menu,Player player,BatchPlannerScreen.Prefs prefs) {
        if (prefs.goals.isEmpty()) return new Preview(null,"lib.select");
        if (!clear(menu)) return new Preview(null,"auto.clear");
        if (prefs.slot < -1 || prefs.slot>=36) return new Preview(null,"auto.real");
        var inv=player.getInventory();
        Source gear=null;
        if (prefs.slot>=0) {
            var item=inv.getItem(prefs.slot);
            if (item.isEmpty() || item.getCount()!=1 || !ItemStack.matches(item,prefs.selected))
                return new Preview(null,"auto.gear");
            gear=new Source(item.copy(),null,prefs.slot);
        }
        var books=new ArrayList<Source>();
        for (int i=0;i<36;i++) {
            var s=inv.getItem(i);
            if (s.is(Items.ENCHANTED_BOOK) && s.getCount()==1) books.add(new Source(s.copy(),null,i));
        }
        // Reuse the exact displayed tree, even if a different book becomes available.
        var plan=prefs.recipe==null ? new BatchPlan(inv,gear,books,prefs.goals) : prefs.recipe;
        if (plan.blocked) return new Preview(null,plan.expensive?"lib.expensive":"lib.blocked");
        if (!plan.missing.isEmpty() || plan.result==null) return new Preview(null,"auto.missing");
        if (plan.steps.isEmpty()) return new Preview(null,"lib.ready");
        if (!(menu instanceof BatchCostSync sync)) return new Preview(null,"auto.sync");
        var inputs=new IdentityHashMap<Node,Integer>();
        for (var step:plan.steps) for (var node:List.of(step.left(),step.right())) {
            if (node.source()==null) continue;
            if (!node.book()) {
                if (gear==null || !ItemStack.matches(gear.stack(),node.item())) return new Preview(null,"auto.gear");
                inputs.put(node,gear.slot());
                continue;
            }
            Source match=null;
            for (var s:books) if (ItemStack.matches(s.stack(),node.item())) {
                if (match==null) match=s;
                if (node.source().box()==null && s.slot()==node.source().slot()) { match=s; break; }
            }
            if (match==null) return new Preview(null,"auto.missing");
            inputs.put(node,match.slot());
            books.remove(match);
        }
        var job=new BatchAnvil(menu,player,plan,sync,inputs);
        return job.valid() ? new Preview(job,null) : new Preview(null,"auto.changed");
    }
    private BatchAnvil(AnvilMenu menu,Player player,BatchPlan plan,BatchCostSync sync,Map<Node,Integer> inputs) {
        this.menu=menu; this.player=player; this.plan=plan; this.sync=sync;
        remaining=plan.result.total();
        // Each result is put back where the left operand was. Never search for a
        // similar book: duplicates and previously combined books retain their identity.
        for (var step:plan.steps) {
            for (var node:List.of(step.left(),step.right())) if (node.source()!=null) {
                int slot=inputs.get(node);
                int id=slot<9 ? 30+slot : slot-6;
                if (slot<0 || slot>=36 ||
                        menu.getSlot(id).getContainerSlot()!=slot || expected.containsKey(id))
                    throw new IllegalArgumentException("Non-unique anvil input");
                positions.put(node,id);
                expected.put(id,node.item().copy());
            }
            positions.put(step,positions.get(step.left()));
        }
    }
    static boolean clear(AnvilMenu menu) {
        return menu.slots.size()==39 && menu.getCarried().isEmpty() && menu.getCost()==0 &&
            !menu.getSlot(0).hasItem() && !menu.getSlot(1).hasItem() && !menu.getSlot(2).hasItem();
    }
    boolean enough() { return player.hasInfiniteMaterials() || player.experienceLevel>=remaining; }
    private boolean at(int i,ItemStack want) { return ItemStack.matches(menu.getSlot(i).getItem(),want); }
    boolean valid() {
        if (!menu.getCarried().isEmpty() || done>=plan.steps.size()) return false;
        for (var entry:expected.entrySet()) if (!at(entry.getKey(),entry.getValue())) return false;
        var step=plan.steps.get(done);
        return switch(phase) {
            case LEFT,RECEIPT -> clear(menu);
            case RIGHT -> at(0,step.left().item()) && !menu.getSlot(1).hasItem();
            case PRICE -> at(0,step.left().item()) && at(1,step.right().item());
        };
    }
    private boolean move(Node node,int input,Batch.Click click) {
        int slot=positions.get(node);
        if (!at(slot,node.item()) || menu.getSlot(input).hasItem()) return false;
        click.send(slot,ContainerInput.QUICK_MOVE);
        expected.put(slot,ItemStack.EMPTY);
        return at(slot,ItemStack.EMPTY) && at(input,node.item()) && menu.getCarried().isEmpty();
    }
    // A non-null message terminates this run. Never retry clicks on a timeout.
    String advance(Batch.Click click) {
        if (!valid()) return "auto.changed";
        if (!enough()) return "auto.xp";
        var step=plan.steps.get(done);
        int dest=positions.get(step);
        switch(phase) {
            case LEFT -> {
                if (!move(step.left(),0,click)) return "auto.changed";
                phase=Phase.RIGHT;
            }
            case RIGHT -> {
                revision=sync.stillwater$revision();
                if (!move(step.right(),1,click)) return "auto.changed";
                phase=Phase.PRICE; wait=0;
            }
            case PRICE -> {
                if (sync.stillwater$revision()==revision || sync.stillwater$serverCost()==0)
                    return ++wait>=60 ? "auto.sync" : null;
                if (sync.stillwater$serverCost()!=step.cost() || menu.getCost()!=step.cost() ||
                        step.cost()<=0 || step.cost()>=40 || !at(2,step.item()) ||
                        !menu.getSlot(2).mayPickup(player) || menu.getSlot(dest).hasItem()) return "auto.price";
                revision=sync.stillwater$revision();
                click.send(2,ContainerInput.PICKUP);
                if (!ItemStack.matches(menu.getCarried(),step.item()) || menu.getSlot(dest).hasItem())
                    return "auto.changed";
                click.send(dest,ContainerInput.PICKUP);
                expected.put(dest,step.item().copy());
                remaining-=step.cost();
                phase=Phase.RECEIPT; wait=0;
                if (!valid()) return "auto.changed";
            }
            case RECEIPT -> {
                if (sync.stillwater$revision()==revision || sync.stillwater$serverCost()!=0)
                    return ++wait>=60 ? "auto.sync" : null;
                done++;
                phase=Phase.LEFT;
                if (done==plan.steps.size()) return "auto.done";
            }
        }
        return null;
    }
}
