package hk.anson.grind;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.network.chat.Component;
import static hk.anson.grind.BatchText.tr;
import static hk.anson.grind.BatchPlannerScreen.describe;

/** Own the preview, confirmation and tick callbacks for one open anvil. */
final class BatchAnvilPanel {
    private final Minecraft mc;
    private final AnvilScreen screen;
    private final BatchPlannerScreen.Prefs prefs;
    private final Button start,stop;
    private BatchAnvil job;
    private boolean running;
    private int delay,notice;
    private String status="";

    BatchAnvilPanel(Minecraft mc, AnvilScreen screen, BatchPlannerScreen.Prefs prefs,int width,int height) {
        this.mc=mc; this.screen=screen; this.prefs=prefs;
        int x=(width-200)/2,y=(height+166)/2+4;
        start=Button.builder(Component.empty(),b->press()).bounds(x,y,200,20).build();
        stop=Button.builder(Component.empty(),b->finish("stopped")).bounds(x+144,y,56,20).build();
        Screens.getWidgets(screen).add(start);
        Screens.getWidgets(screen).add(stop);
        update();
        ScreenEvents.afterTick(screen).register(s->tick());
        ScreenMouseEvents.allowMouseClick(screen).register((s,e)->{
            if (e.x()>=x && e.x()<x+200 && e.y()>=y && e.y()<y+20)
                return screen.getMenu().getCarried().isEmpty();
            return job==null;
        });
        ScreenEvents.afterForeground(screen).register((s,g)->{
            String line=status;
            if (job!=null) {
                line=running?tr("auto.running",job.done+1,job.plan.steps.size(),job.remaining):
                    tr("auto.review",job.plan.steps.size(),job.remaining,mc.player.experienceLevel);
                for (var entry:job.expected.entrySet()) if (!entry.getValue().isEmpty()) {
                    var slot=job.menu.getSlot(entry.getKey());
                    g.outline((width-176)/2+slot.x-1,(height-166)/2+slot.y-1,18,18,0xffffce4a);
                }
            }
            if (job!=null || notice>0) {
                if (mc.font.width(line)>width-12) line=mc.font.plainSubstrByWidth(line,width-24)+"…";
                g.centeredText(mc.font,line,width/2,(height-166)/2-14,0xffffd489);
            }
        });
    }
    private void update() {
        stop.setVisible(job!=null);
        stop.setMessage(Component.literal(tr(running?"stop":"cancel")));
        start.setWidth(job==null?200:140);
        start.active=!running && delay==0 && (job==null || job.enough());
        start.setMessage(Component.literal(job==null ? tr("auto.start") : running ?
            tr("auto.progress",job.done,job.plan.steps.size()) : job.enough() ?
            tr("auto.confirm",job.remaining) : tr("auto.short",job.remaining-mc.player.experienceLevel)));
        String tip=tr("auto.help");
        if (job!=null) {
            StringBuilder info=new StringBuilder(tr("auto.uses")).append("\n");
            for (var entry:new java.util.TreeMap<>(job.expected).entrySet()) if (!entry.getValue().isEmpty()) {
                int index=job.menu.getSlot(entry.getKey()).getContainerSlot();
                info.append(new BatchLibrary.Source(entry.getValue(),null,index).label()).append(" · ")
                    .append(describe(entry.getValue())).append("\n");
            }
            tip=info+"→ "+describe(job.plan.result.item());
        }
        start.setTooltip(Tooltip.create(Component.literal(tip)));
    }
    private void finish(String key) {
        if (running) prefs.forgetPlan();
        job=null; running=false; delay=0; notice=120; status=tr(key); update();
    }
    private void press() {
        if (delay>0 || running || mc.player==null || mc.player.containerMenu!=screen.getMenu()) return;
        if (job==null) {
            var preview=BatchAnvil.preview(screen.getMenu(),mc.player,prefs);
            if (preview.issue()!=null) { finish(preview.issue()); return; }
            job=preview.job(); delay=10;
        } else {
            if (!job.valid()) { finish("auto.changed"); return; }
            if (!job.enough()) { finish("auto.xp"); return; }
            prefs.forgetPlan(); running=true; delay=2;
        }
        update();
    }
    private void tick() {
        if (notice>0) notice--;
        if (job==null) return;
        if (mc.player==null || !mc.player.isAlive() || mc.gameMode==null || mc.gui.screen()!=screen ||
                mc.player.containerMenu!=job.menu || mc.player.isSpectator()) { finish("stopped"); return; }
        if (delay>0 && --delay>0) return;
        if (!running) {
            if (!job.valid()) finish("auto.changed");
            else if (job.enough()!=start.active) update();
            return;
        }
        delay=3;
        var result=job.advance((slot,kind)->mc.gameMode.handleContainerInput(
            screen.getMenu().containerId,slot,0,kind,mc.player));
        if (result!=null) finish(result);
        else if (job.phase==BatchAnvil.Phase.LEFT) update();
    }
}
