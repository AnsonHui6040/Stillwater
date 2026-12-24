package hk.anson.grind;

import java.util.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import static hk.anson.grind.BatchText.tr;
import static hk.anson.grind.BatchLibrary.*;
import static hk.anson.grind.BatchPlan.*;

/** Render the three planner stages. Keep selected goals distinct from the snapshot used to plan a run. */
final class BatchPlannerScreen extends Screen {
    static final class Prefs {
        int slot=-2;
        final Map<Holder<Enchantment>,Integer> goals=new LinkedHashMap<>();
        ItemStack selected=ItemStack.EMPTY;
        List<Source> guide=List.of();
        BatchPlan recipe;
        void forgetPlan() { guide=List.of(); recipe=null; }
        void clear() { slot=-2; goals.clear(); selected=ItemStack.EMPTY; forgetPlan(); }
    }
    private final Prefs prefs;
    private final BatchLibrary library;
    private final ItemStack bookIcon=new ItemStack(Items.ENCHANTED_BOOK);
    private final Snapshot snapshot;
    private final List<Source> gear=new ArrayList<>();
    private final List<Holder<Enchantment>> all=new ArrayList<>(), options=new ArrayList<>();
    private final List<RunnableRow> visible=new ArrayList<>();
    private final Object world;
    private BatchPlan plan;
    private Source target;
    private int tab,page,per,top,x,w;
    private String summary="", hint="";
    private int accent;
    private static final int GOLD=0xffffd489, ICE=0xffa4f1e2, RED=0xffffa794, DIM=0xffadc3cf;
    interface RunnableRow { void draw(GuiGraphicsExtractor g,int y); }
    private static final Item[] EXAMPLES={Items.DIAMOND_SWORD,Items.DIAMOND_PICKAXE,Items.DIAMOND_AXE,
        Items.DIAMOND_SHOVEL,Items.DIAMOND_HOE,Items.DIAMOND_HELMET,Items.DIAMOND_CHESTPLATE,
        Items.DIAMOND_LEGGINGS,Items.DIAMOND_BOOTS,Items.BOW,Items.CROSSBOW,Items.TRIDENT,
        Items.MACE,Items.DIAMOND_SPEAR,Items.FISHING_ROD,Items.ELYTRA,Items.SHIELD,Items.SHEARS};
    private static final Source BOOKS=new Source(ItemStack.EMPTY,null,-1);
    BatchPlannerScreen(Minecraft mc,Snapshot snapshot,Prefs prefs,BatchLibrary library) {
        super(Component.literal(tr("lib.title")));
        this.library=library; this.prefs=prefs; this.snapshot=snapshot; world=mc.level;
        mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).listElements()
            .filter(e->!e.is(EnchantmentTags.CURSE)).forEach(all::add);
        var inv=mc.player.getInventory();
        gear.add(BOOKS);
        for (int i=0;i<=40;i++) {
            var s=inv.getItem(i);
            if (!s.isEmpty() && !s.is(Items.ENCHANTED_BOOK) && all.stream().anyMatch(e->e.value().canEnchant(s)))
                gear.add(new Source(s.copy(),null,i));
        }
        for (int i=0;i<EXAMPLES.length;i++) gear.add(new Source(new ItemStack(EXAMPLES[i]),null,-10-i));
        target=gear.stream().filter(s->s.slot()==prefs.slot).findFirst().orElse(null);
        if (target==null) target=gear.stream().filter(s->s.slot()==inv.getSelectedSlot()).findFirst().orElse(BOOKS);
        prefs.slot=target.slot();
        configure();
    }
    private void configure() {
        prefs.selected=target.stack().copy();
        prefs.forgetPlan();
        options.clear();
        all.stream().filter(e->target==BOOKS || e.value().canEnchant(target.stack()))
            .sorted(Comparator.comparing((Holder<Enchantment> e)->!recommended(e,target.stack()))
                .thenComparing(e->name(e))).forEach(options::add);
        prefs.goals.keySet().removeIf(e->!options.contains(e) || !compatible(e,ench(target.stack()).keySet()));
        plan=null;
    }
    private void recommend() {
        prefs.goals.clear();
        for (var e:options) if (recommended(e,target.stack()) && allowed(e))
            prefs.goals.put(e,e.value().getMaxLevel());
        prefs.forgetPlan(); plan=null; show(0);
    }
    private boolean allowed(Holder<Enchantment> e) {
        return compatible(e,ench(target.stack()).keySet()) && compatible(e,prefs.goals.keySet());
    }
    private void show(int n) { tab=n; page=0; rebuildWidgets(); }
    private String fit(String s,int width) {
        return font.width(s)<=width ? s : font.plainSubstrByWidth(s,Math.max(0,width-font.width("…")))+"…";
    }
    private Button button(int xx,int yy,int wide,String label,String tip,Runnable action) {
        var b=Button.builder(Component.literal(fit(label,wide-7)),v->action.run()).bounds(xx,yy,wide,18).build();
        if (tip!=null || font.width(label)>wide-7)
            b.setTooltip(Tooltip.create(Component.literal(tip==null?label:tip)));
        return addRenderableWidget(b);
    }
    static String name(Holder<Enchantment> e) { return e.value().description().getString(); }
    private String title(Source s) {
        if (s==BOOKS) return tr("lib.only");
        return s.stack().getHoverName().getString()+" · "+(s.slot()<0?tr("lib.example"):s.label());
    }
    static String describe(ItemStack item) {
        StringJoiner list=new StringJoiner(", ");
        if (!item.is(Items.ENCHANTED_BOOK)) list.add(item.getHoverName().getString());
        var set=ench(item);
        for (var e:set.keySet()) list.add(name(e)+" "+set.getLevel(e));
        return list.toString();
    }
    private void change(Holder<Enchantment> e,int n) {
        if (n<=0) prefs.goals.remove(e);
        else if (allowed(e)) prefs.goals.put(e,Math.min(n,e.value().getMaxLevel()));
        prefs.forgetPlan(); plan=null; rebuildWidgets();
    }
    static String bookSources(Holder<Enchantment> e) {
        var sources=new StringJoiner("\n");
        if (e.is(EnchantmentTags.IN_ENCHANTING_TABLE)) sources.add(tr("wiki.table"));
        if (e.is(EnchantmentTags.TRADEABLE)) sources.add(tr("wiki.trade"));
        if (e.is(EnchantmentTags.ON_RANDOM_LOOT)) sources.add(tr("wiki.loot"));
        if (e.is(Enchantments.SOUL_SPEED)) sources.add(tr("wiki.soul"));
        if (e.is(Enchantments.SWIFT_SNEAK)) sources.add(tr("wiki.swift"));
        if (e.is(Enchantments.WIND_BURST)) sources.add(tr("wiki.wind"));
        if (sources.length()==0) sources.add(tr("wiki.custom"));
        return "\n\n"+tr("wiki.title")+"\n"+sources;
    }
    private void option(Holder<Enchantment> e,int y) {
        int max=e.value().getMaxLevel(), lv=prefs.goals.getOrDefault(e,0), owned=level(target.stack(),e);
        boolean ok=allowed(e);
        int n=0;
        for (var s:snapshot.books()) if (level(s.stack(),e)>0 && safe(s.stack())) n++;
        final int count=n;
        boolean pick=recommended(e,target.stack());
        String en=(lv>0?"[x] ":"[ ] ")+(pick?"★ ":"")+name(e);
        String tip=name(e)+" · "+tr("lib.max",max)+"\n"+tr("lib.have",owned,n);
        if (!ok) tip+="\n"+tr("lib.conflict");
        tip+=bookSources(e);
        button(x,y,w-128,en,tip,()->change(e,lv>0?0:max)).active=ok;
        button(x+w-125,y,20,"−",null,()->change(e,(lv==0?max:lv)-1)).active=ok && max>1 && lv!=1;
        button(x+w-103,y,40,tr("lib.level",lv>0?lv:max),tip,()->change(e,lv>0?lv%max+1:max)).active=ok;
        button(x+w-61,y,20,"+",null,()->change(e,lv+1)).active=ok && lv<max;
        visible.add((g,yy)->{
            g.item(bookIcon,x+w-39,yy+1);
            g.text(font,ok?Integer.toString(count):"×",x+w-21,yy+5,ok?(count>0?ICE:DIM):RED);
        });
    }
    private interface Entry { void add(int y); }
    private final List<Entry> entries=new ArrayList<>();
    private void line(ItemStack icon,String text,int color,String detail) {
        entries.add(y->{
            var hover=button(x,y,w,"",detail,()->{});
            hover.setAlpha(0.32f);
            visible.add((g,yy)->{
                if (!icon.isEmpty()) g.item(icon,x+2,yy+1);
                g.text(font,fit(text,w-26),x+22,yy+5,color);
            });
        });
    }
    private String ref(Node n) {
        if (n.source()==null) return tr("lib.step",plan.steps.indexOf(n)+1);
        return n.book() ? tr("lib.book",plan.used.indexOf(n.source())+1) : target.stack().getHoverName().getString();
    }
    private String details(Node n) {
        return ref(n)+"  "+describe(n.item())+(n.source()!=null && n.book()?"\n"+n.source().label():"");
    }
    private void gather() {
        if (plan!=null) return;
        var inv=minecraft.player.getInventory();
        Source gear=target==BOOKS?null:target;
        // Use a complete carried plan when possible, matching what the anvil can actually access.
        var carried=snapshot.books().stream().filter(s->s.box()==null && s.slot()<36).toList();
        plan=new BatchPlan(inv,gear,carried,prefs.goals);
        if ((plan.blocked || !plan.missing.isEmpty()) && snapshot.books().size()>carried.size())
            plan=new BatchPlan(inv,gear,snapshot.books(),prefs.goals);
        if (!plan.blocked && plan.missing.isEmpty() && !plan.steps.isEmpty()) prefs.recipe=plan;
    }
    private void materials() {
        gather();
        int count=0;
        for (var s:snapshot.books()) if (prefs.goals.isEmpty() || ench(s.stack()).keySet().stream().anyMatch(prefs.goals::containsKey)) {
            boolean ok=safe(s.stack());
            int index=plan.used.indexOf(s);
            String prefix=index>=0 ? tr("lib.book",index+1)+"  " : ok ? "" : tr("lib.curse")+"  ";
            String label=prefix+s.label()+"  ·  "+describe(s.stack());
            line(s.stack(),label,!ok?RED:index>=0?GOLD:ICE,label+"\n"+tr("lib.penalty",work(s.stack())));
            count++;
        }
        summary=tr("lib.matches",count,plan.used.size());
        hint=tr("lib.cache");
        if (count==0) summary=tr("lib.empty");
    }
    private void pickup() {
        gather();
        hint=tr("pickup.tip");
        if (prefs.goals.isEmpty()) { summary=tr("lib.select"); return; }
        if (plan.blocked) { summary=tr(plan.expensive?"lib.expensive":"lib.blocked"); accent=RED; return; }
        prefs.guide=List.copyOf(plan.used);
        int ready=0,number=0;
        var groups=new LinkedHashMap<net.minecraft.core.BlockPos,List<Source>>();
        for (var s:plan.used) {
            if (s.box()!=null) groups.computeIfAbsent(s.box(),k->new ArrayList<>()).add(s);
            else if (s.slot()<36) ready++;
        }
        for (var group:groups.entrySet()) {
            var pos=group.getKey();
            String label=tr("pickup.open",++number,pos.getX(),pos.getY(),pos.getZ());
            line(new ItemStack(Items.CHEST),label,GOLD,label+"\n"+tr("lib.cache"));
            group.getValue().sort(Comparator.comparingInt(Source::slot));
            for (var s:group.getValue()) {
                String where=tr("pickup.slot",s.slot()+1,s.slot()/9+1,s.slot()%9+1);
                String desc=tr("lib.book",plan.used.indexOf(s)+1)+" · "+describe(s.stack());
                line(s.stack(),where+"  "+desc,ICE,label+"\n"+where+"\n"+desc);
            }
        }
        for (var s:plan.used) if (s.box()==null) {
            String label=tr(s.slot()<36?"pickup.have":"pickup.move",s.label())+" · "+
                tr("lib.book",plan.used.indexOf(s)+1)+"  "+describe(s.stack());
            line(s.stack(),label,s.slot()<36?DIM:GOLD,label);
        }
        summary=tr("pickup.progress",ready,plan.used.size(),groups.size());
        if (!plan.missing.isEmpty()) {
            summary=tr("pickup.partial"); accent=RED;
            for (var gap:plan.missing) {
                String msg=tr("lib.missing",name(gap.enchant()),gap.goal(),gap.units());
                line(bookIcon,msg,RED,msg+bookSources(gap.enchant()));
            }
        } else if (ready==plan.used.size()) {
            summary=tr(plan.steps.isEmpty()?"lib.ready":"pickup.ready");
            hint=tr("auto.hint");
        }
    }
    // Always reserve the same footer position. Opening the guide must not move the player.
    private void fetchButton(int left,int y,int width) {
        if (tab!=2) {
            if (prefs.goals.isEmpty()) {
                button(left,y,width,tr(tab==1?"lib.enchants":"lib.books"),tr("lib.cache"),()->show(tab==1?0:1));
            } else {
                button(left,y,width,tr("pickup.tab"),tr("fetch.open"),()->show(2));
            }
            return;
        }
        String reason=null;
        if (prefs.goals.isEmpty()) reason=tr("lib.select");
        else if (plan.blocked) reason=tr(plan.expensive?"lib.expensive":"lib.blocked");
        else if (!plan.missing.isEmpty())
            reason=tr(snapshot.boxes()==0?"fetch.scan":"fetch.shortage");
        else if (plan.used.stream().anyMatch(s->s.box()==null && s.slot()>=36)) reason=tr("fetch.hand");
        else if (plan.used.stream().noneMatch(s->s.box()!=null)) {
            if (!plan.steps.isEmpty()) {
                button(left,y,width,tr("lib.anvil"),tr("auto.hint"),()->show(3));
                return;
            }
            reason=tr("lib.ready");
        }
        int count=(int)plan.used.stream().filter(s->s.box()!=null).count();
        if (reason==null && BatchFetch.free(minecraft.player.getInventory())<count) reason=tr("fetch.full");
        if (reason!=null) {
            if (!summary.equals(reason)) hint=reason;
            else if (prefs.goals.isEmpty()) hint=tr("lib.star");
            else if (plan.blocked) hint=tr("lib.adjust");
            button(left,y,width,tr("fetch.label"),reason,()->{}).active=false;
            return;
        }
        button(left,y,width,tr("fetch.start",count),tr("fetch.tip"),()->{
            if (minecraft.player==null || minecraft.level!=world) { onClose(); return; }
            String error=BatchFetch.begin(minecraft,library,plan.used);
            if (error==null) onClose();
            else { summary=tr(error); accent=RED; }
        });
    }
    private void steps() {
        gather();
        int cost=plan.result==null?0:plan.result.total();
        int xp=minecraft.player.experienceLevel;
        summary=tr("lib.cost",cost,xp,Math.max(0,cost-xp));
        if (cost>xp) accent=GOLD;
        hint=tr("auto.hint");
        if (prefs.goals.isEmpty()) { summary=tr("lib.select"); return; }
        if (plan.blocked) {
            summary=tr(plan.expensive?"lib.expensive":"lib.blocked"); accent=RED; hint=tr("lib.adjust"); return;
        }
        for (Gap gap:plan.missing) {
            String msg=tr("lib.missing",name(gap.enchant()),gap.goal(),gap.units());
            line(new ItemStack(Items.ENCHANTED_BOOK),msg,RED,msg+bookSources(gap.enchant()));
        }
        if (!plan.missing.isEmpty()) { hint=tr("lib.partial"); accent=RED; }
        if (plan.steps.isEmpty()) for (var s:plan.used) {
            String msg=tr("lib.book",plan.used.indexOf(s)+1)+"  "+s.label()+"  ·  "+describe(s.stack());
            line(s.stack(),msg,ICE,msg);
        }
        for (int i=0;i<plan.steps.size();i++) {
            var step=plan.steps.get(i);
            String head=tr("lib.step",i+1)+"  ·  "+tr("lib.level",step.cost());
            String msg=head+"   "+ref(step.left())+" + "+ref(step.right())+" → "+describe(step.item());
            String help=head+"\n"+tr("lib.left")+"  "+details(step.left())+"\n"+tr("lib.right")+"  "+details(step.right())+
                "\n→ "+describe(step.item());
            line(step.item(),msg,GOLD,help);
        }
        if (plan.steps.isEmpty() && plan.missing.isEmpty()) summary=tr("lib.ready");
    }
    @Override protected void init() {
        w=Math.min(440,width-20); x=(width-w)/2;
        per=Math.max(1,Math.min(11,(height-134)/21));
        top=(height-(per*21+128))/2;
        entries.clear(); visible.clear();
        accent=ICE;
        int third=(w-6)/3;
        int books=prefs.goals.isEmpty()?1:2;
        int[] stages={0,books,3};
        String[] tabs={tr("lib.enchants"),tr("pickup.tab"),tr("lib.anvil")};
        for (int i=0;i<stages.length;i++) {
            final int n=stages[i];
            button(x+(third+3)*i,top+17,third,(i+1)+"  "+tabs[i],null,()->show(n))
                .active=tab!=n && !(i==1 && tab==1);
        }
        String label=title(target);
        button(x,top+39,w-143,"▼ "+label,tr("lib.pick")+"\n"+label,()->show(4));
        if (tab==2 || tab==1 && !prefs.goals.isEmpty())
            button(x+w-140,top+39,90,tr(tab==2?"lib.books":"pickup.tab"),null,()->show(tab==2?1:2));
        else button(x+w-140,top+39,90,tr("lib.recommend"),tr("lib.picktip"),this::recommend).active=target!=BOOKS;
        button(x+w-47,top+39,47,tr("lib.reset"),null,()->{ prefs.goals.clear(); prefs.forgetPlan(); plan=null; show(0); });
        summary=tr("lib.chosen",prefs.goals.size(),snapshot.books().size(),snapshot.boxes());
        hint=tr("lib.star");
        if (tab==0) for (var e:options) entries.add(y->option(e,y));
        if (tab==1) materials();
        if (tab==2) pickup();
        if (tab==3) steps();
        if (tab==4) {
            summary=tr("lib.pick"); hint=tr("lib.exampletip");
            for (var item:gear) entries.add(y->{
                String desc=title(item);
                button(x+21,y,w-21,desc,item==BOOKS?desc:desc+"\n"+describe(item.stack()),()->{
                    if (target!=item) { prefs.goals.clear(); target=item; prefs.slot=item.slot(); configure(); }
                    show(0);
                });
                visible.add((g,yy)->g.item(item==BOOKS?bookIcon:item.stack(),x+2,yy+1));
            });
        }
        int pages=Math.max(1,(entries.size()+per-1)/per);
        page=Math.min(page,pages-1);
        for (int i=0;i<per && page*per+i<entries.size();i++) entries.get(page*per+i).add(top+78+i*21);
        int bottom=top+80+per*21;
        button(x,bottom+15,34,"<",null,()->{page--;rebuildWidgets();}).active=page>0;
        button(x+85,bottom+15,34,">",null,()->{page++;rebuildWidgets();}).active=page+1<pages;
        fetchButton(x+123,bottom+15,w-190);
        button(x+w-63,bottom+15,63,tr("lib.close"),null,this::onClose);
    }
    @Override public void extractRenderState(GuiGraphicsExtractor g) {
        int bottom=top+80+per*21;
        g.fill(x-6,top-4,x+w+6,bottom+39,0xf3111e2a);
        g.fill(x-6,top-4,x+w+6,top-2,ICE);
        g.centeredText(font,fit("Stillwater 1.7.4   ·   "+tr("lib.title"),w),width/2,top+3,GOLD);
        g.text(font,fit(summary,w),x,top+63,accent);
        g.text(font,fit(hint,w),x,bottom,DIM);
        g.centeredText(font,(page+1)+" / "+Math.max(1,(entries.size()+per-1)/per),x+59,bottom+20,ICE);
        super.extractRenderState(g);
        g.nextStratum();
        for (int i=0;i<visible.size();i++) visible.get(i).draw(g,top+78+i*21);
    }
    @Override public void tick() {
        if (minecraft.player==null || minecraft.level!=world || !minecraft.player.isAlive()) onClose();
    }
    @Override public boolean isPauseScreen() { return false; }
}
