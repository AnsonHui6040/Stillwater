package hk.anson.grind;

import java.util.*;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import static net.minecraft.world.item.enchantment.Enchantments.*;
import static hk.anson.grind.BatchLibrary.Source;

// All previews use a detached vanilla anvil. No clicks, packets, output pickup or XP changes.
/** Build a merge tree and cost estimate from selected goals and available item stacks. */
final class BatchPlan {
    static final List<net.minecraft.resources.ResourceKey<Enchantment>> PICKS=List.of(
        PROTECTION, FEATHER_FALLING, DEPTH_STRIDER, SOUL_SPEED, SWIFT_SNEAK, RESPIRATION, AQUA_AFFINITY,
        SHARPNESS, LOOTING, SWEEPING_EDGE, LUNGE, POWER, FLAME, QUICK_CHARGE, MULTISHOT,
        LOYALTY, CHANNELING, IMPALING, DENSITY, WIND_BURST, LURE, LUCK_OF_THE_SEA,
        EFFICIENCY, FORTUNE, UNBREAKING, MENDING);
    static boolean recommended(Holder<Enchantment> e,ItemStack target) {
        return !target.isEmpty() && e.value().canEnchant(target) && PICKS.stream().anyMatch(k->e.is(k));
    }
    static ItemEnchantments ench(ItemStack s) { return EnchantmentHelper.getEnchantmentsForCrafting(s); }
    static int level(ItemStack s,Holder<Enchantment> e) { return ench(s).getLevel(e); }
    static boolean compatible(Holder<Enchantment> e,Collection<Holder<Enchantment>> others) {
        for (var o:others) if (!e.equals(o) && !Enchantment.areCompatible(e,o)) return false;
        return true;
    }
    static boolean safe(ItemStack book) {
        return ench(book).keySet().stream().noneMatch(h->h.is(EnchantmentTags.CURSE));
    }
    static int work(ItemStack s) { return s.getOrDefault(DataComponents.REPAIR_COST,0); }
    record Node(ItemStack item,Source source,Node left,Node right,int cost,int total) {
        Node(Source s) { this(s.stack(),s,null,null,0,0); }
        boolean book() { return item.is(Items.ENCHANTED_BOOK); }
        void collect(List<Node> steps,List<Source> used) {
            if (source!=null) { if (book()) used.add(source); return; }
            left.collect(steps,used);
            right.collect(steps,used);
            steps.add(this);
        }
    }
    record Gap(Holder<Enchantment> enchant,int goal,int units) {}
    final List<Node> steps=new ArrayList<>();
    final List<Source> used=new ArrayList<>();
    final List<Gap> missing=new ArrayList<>();
    final Map<Holder<Enchantment>,Integer> wanted;
    final List<Source> available;
    final ItemStack target;
    final AnvilMenu preview;
    boolean blocked,expensive;
    Node result;
    BatchPlan(Inventory inventory,Source gear,List<Source> books,Map<Holder<Enchantment>,Integer> goals) {
        preview=new AnvilMenu(-1,inventory) {
            @Override public void broadcastChanges() {} // No listeners or inventory sync in a preview.
        };
        wanted=new LinkedHashMap<>(goals);
        target=gear==null ? ItemStack.EMPTY : gear.stack();
        available=new ArrayList<>();
        for (var s:books) if (safe(s.stack()) && ench(s.stack()).keySet().stream().anyMatch(wanted::containsKey))
            available.add(s);
        List<Node> parts=new ArrayList<>();
        if (gear!=null) parts.add(new Node(gear));
        for (var e:wanted.keySet()) {
            if (!compatible(e,wanted.keySet()) || !compatible(e,ench(target).keySet()) ||
                (!target.isEmpty() && !e.value().canEnchant(target))) { blocked=true; return; }
        }
        // Use multi-enchantment books only once. A previous choice can already cover a later goal.
        for (var e:wanted.keySet()) {
            int goal=wanted.get(e);
            int have=parts.stream().mapToInt(n->level(n.item,e)).max().orElse(0);
            if (have>=goal) continue;
            var pool=new ArrayList<Source>();
            for (var s:available) if (level(s.stack(),e)>0 && suitable(s.stack())) pool.add(s);
            pool.sort(Comparator.comparingInt((Source s)->work(s.stack()))
                .thenComparingInt(s->-useful(s.stack())).thenComparingInt(s->ench(s.stack()).keySet().size()));
            int units=units(have);
            for (var s:pool) units+=units(level(s.stack(),e));
            if (units<units(goal)) { missing.add(new Gap(e,goal,units(goal)-units)); continue; }
            // First try the requested level, then a higher book. Equal lower tiers can be combined.
            Node chosen=null;
            for (var s:pool) {
                int l=level(s.stack(),e);
                if (l>=goal && (chosen==null || l<level(chosen.item,e))) chosen=new Node(s);
            }
            if (chosen!=null) {
                available.remove(chosen.source);
                parts.add(chosen);
                continue;
            }
            // Existing equipment IV + book IV can reach V without building another V.
            int top=pool.stream().mapToInt(s->level(s.stack(),e)).max().orElse(0);
            int start=(have>0 && have>=top) ? have : goal;
            if (have>0 && have<top) {
                int lower=units(have);
                for (var s:pool) if (level(s.stack(),e)<=have) lower+=units(level(s.stack(),e));
                if (lower>=units(have+1) && units-units(have)<units(goal)) start=have;
            }
            var before=new ArrayList<>(pool);
            var selected=new ArrayList<Node>();
            for (int tier=start;tier<=Math.max(start,goal-1);tier++) {
                var book=make(pool,e,tier);
                if (book==null) { blocked=true; return; }
                selected.add(book);
            }
            before.removeAll(pool);
            available.removeAll(before);
            parts.addAll(selected);
        }
        if (parts.isEmpty()) return;
        result=assemble(parts);
        if (result==null) { blocked=true; return; }
        for (var e:wanted.keySet()) if (level(result.item,e)<wanted.get(e) &&
            missing.stream().noneMatch(g->g.enchant.equals(e))) { blocked=true; return; }
        result.collect(steps,used);
    }
    static int units(int lv) { return lv<=0 ? 0 : 1<<Math.min(20,lv-1); }
    private int useful(ItemStack s) {
        int n=0;
        for (var e:wanted.keySet()) if (level(s,e)>=wanted.get(e)) n++;
        return n;
    }
    private boolean suitable(ItemStack book) {
        for (var e:ench(book).keySet()) {
            if (!target.isEmpty() && !e.value().canEnchant(target)) continue;
            if (!compatible(e,wanted.keySet()) || !compatible(e,ench(target).keySet())) return false;
        }
        return true;
    }
    private Node make(List<Source> pool,Holder<Enchantment> e,int tier) {
        for (int i=0;i<pool.size();i++) if (level(pool.get(i).stack(),e)==tier) return new Node(pool.remove(i));
        if (tier<=1 || tier>16) return null;
        var a=make(pool,e,tier-1);
        if (a==null) return null;
        var b=make(pool,e,tier-1);
        if (b==null) return null;
        var out=better(join(a,b),join(b,a));
        return out!=null && level(out.item,e)>=tier ? out : null;
    }
    private Node join(Node a,Node b) {
        if (a==null || b==null || !b.book()) return null;
        preview.getSlot(0).set(a.item.copy());
        preview.setItemName(a.item.has(DataComponents.CUSTOM_NAME) ? a.item.getHoverName().getString() : "");
        preview.getSlot(1).set(b.item.copy());
        int cost=preview.getCost();
        if (cost>=40) { expensive=true; return null; }
        var out=preview.getSlot(2).getItem();
        if (cost<=0 || out.isEmpty()) return null;
        for (var e:wanted.keySet()) if (level(out,e)<Math.max(level(a.item,e),level(b.item,e))) return null;
        return new Node(out.copy(),null,a,b,cost,a.total+b.total+cost);
    }
    static Node better(Node a,Node b) {
        if (b==null) return a;
        if (a==null) return b;
        return b.total<a.total || (b.total==a.total && work(b.item)<work(a.item)) ? b : a;
    }
    private Node assemble(List<Node> parts) {
        // Bound the search for very large lists. Retain the order of upgrades to the same enchantment.
        while (parts.size()>7) {
            int last=parts.size()-1;
            var a=parts.remove(last); var b=parts.remove(last-1);
            var pair=better(join(a,b),join(b,a));
            if (pair==null) return null;
            parts.add(1,pair);
        }
        Node[] best=new Node[1<<parts.size()];
        for (int i=0;i<parts.size();i++) best[1<<i]=parts.get(i);
        for (int mask=1;mask<best.length;mask++) {
            if (Integer.bitCount(mask)<2) continue;
            for (int left=(mask-1)&mask;left>0;left=(left-1)&mask) {
                Node a=best[left], b=best[mask^left];
                if (a==null || b==null || !b.book()) continue;
                if (best[mask]!=null && a.total+b.total+work(a.item)+work(b.item)>=best[mask].total) continue;
                Node option=join(a,b);
                if (option==null) continue;
                // A higher intermediate tier must take priority over a cheaper incomplete upgrade.
                Node old=best[mask];
                int diff=0;
                if (old!=null) for (var e:wanted.keySet())
                    diff+=Math.min(wanted.get(e),level(option.item,e))-Math.min(wanted.get(e),level(old.item,e));
                best[mask]=diff>0 ? option : diff<0 ? old : better(old,option);
            }
        }
        return best[best.length-1];
    }
}
