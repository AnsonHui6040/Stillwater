package hk.anson.grind;

import static hk.anson.grind.BatchText.tr;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import static hk.anson.grind.BatchStorage.*;

/** Attach take, store and sort controls to supported screens and advance one storage job at a time. */
final class BatchStoragePanel {
    static void attach(Minecraft mc,Screen screen,int w,int h) {
        if (BatchFetch.busy()) return;
        if (screen instanceof ContainerScreen chest)
            new BatchStoragePanel(mc,screen,chest.getMenu(),w,h);
        else if (screen instanceof ShulkerBoxScreen box)
            new BatchStoragePanel(mc,screen,box.getMenu(),w,h);
    }
    private final Minecraft mc;
    private final Screen screen;
    private final AbstractContainerMenu menu;
    private final int x,y,width,size;
    private final List<Button> home=new ArrayList<>(), categories=new ArrayList<>();
    private final Button stop;
    private BatchStorage job;
    private boolean choosing;
    private int delay,notice;
    private String status="", detail="";

    private BatchStoragePanel(Minecraft mc,Screen screen,AbstractContainerMenu menu,int w,int h) {
        this.mc=mc; this.screen=screen; this.menu=menu;
        size=menu.slots.size()-36;
        x=(w-176)/2+180;
        width=Math.min(94,w-x-2);
        y=(h-166)/2+10;
        if (width<60 || y<12 || size<=0) { stop=null; return; }
        home.add(button(0,tr("chest.take"),tr("chest.take_tip"),()->start(Mode.TAKE,Group.ALL)));
        home.add(button(1,tr("chest.sort"),tr("chest.sort_tip"),()->start(Mode.SORT,Group.ALL)));
        home.add(button(2,tr("chest.store"),tr("chest.store_tip"),()->{
            choosing=true; notice=0; update();
        }));
        for (Group group: Group.values()) {
            String tip=switch(group) {
                case FISH -> tr("tip.fish");
                case TREASURE -> tr("tip.treasure");
                case GEAR -> tr("tip.gear");
                case JUNK -> tr("tip.junk");
                case ALL -> tr("tip.all");
            };
            categories.add(button(group.ordinal(),"",tip+tr("tip.skip"),()->start(Mode.STORE,group)));
        }
        categories.add(button(5,tr("back"),tr("chest.back_tip"),()->{choosing=false;update();}));
        stop=button(0,tr("stop"),tr("chest.stop_tip"),()->finish(tr("stopped"),progress()));
        update();
        ScreenEvents.afterTick(screen).register(s->tick());
        ScreenEvents.afterForeground(screen).register((s,g)->{
            int cx=x+width/2;
            g.centeredText(mc.font,choosing?tr("chest.choose"):tr("chest.title"),cx,y-12,0xFFFFD486);
            if (job!=null || notice>0) {
                int pos=y+(job!=null ? 26 : 71);
                g.centeredText(mc.font,job!=null ? progress():status,cx,pos,0xFFE0FFFF);
                if (job==null) g.centeredText(mc.font,detail,cx,pos+12,0xFFFFFFFF);
                else if (job.waiting()) g.centeredText(mc.font,tr("chest.wait"),cx,pos+12,0xFFFFD486);
            }
        });
        ScreenMouseEvents.allowMouseClick(screen).register((s,e)->{
            if (e.x()>=x && e.x()<x+width && e.y()>=y && e.y()<y+132)
                return menu.getCarried().isEmpty();
            return job==null;
        });
    }
    private Button button(int row,String label,String tip,Runnable onPress) {
        var b=Button.builder(Component.literal(label),unused->onPress.run())
            .bounds(x,y+22*row,width,20).tooltip(Component.literal(tip)).build();
        Screens.getWidgets(screen).add(b);
        return b;
    }
    private void update() {
        home.forEach(b->b.setVisible(job==null && !choosing));
        categories.forEach(b->b.setVisible(job==null && choosing));
        stop.setVisible(job!=null);
        if (choosing) counts();
    }
    private void counts() {
        for (Group group:Group.values()) {
            int n=0;
            for (int i=size;i<size+27;i++) {
                var stack=menu.getSlot(i).getItem();
                if (group.accepts(stack)) n+=stack.getCount();
            }
            var b=categories.get(group.ordinal());
            b.active=n>0;
            b.setMessage(Component.literal(tr(group.title)+" "+n));
        }
    }
    private void start(Mode mode,Group group) {
        if (job!=null || !menu.getCarried().isEmpty()) return;
        job=new BatchStorage(menu,mode,group);
        delay=1; choosing=false; notice=0; update();
    }
    private String progress() {
        return switch(job.mode) {
            case TAKE -> tr("progress.take",job.moved);
            case STORE -> tr("progress.store",job.moved);
            case SORT -> tr("chest.sorting");
        };
    }
    private void finish(String title,String text) {
        job=null; status=title; detail=text; notice=90; update();
    }
    private void tick() {
        if (notice>0) notice--;
        if (choosing && (++delay%5)==0) counts();
        if (job==null) return;
        if (mc.gui.screen()!=screen || mc.player==null || mc.gameMode==null ||
                mc.player.containerMenu!=menu || !mc.player.isAlive()) {
            finish(tr("stopped"),""); return;
        }
        if (--delay>0) return;
        delay=STEP_TICKS;
        Result result=job.step((slot,kind)->mc.gameMode.handleContainerInput(menu.containerId,slot,0,kind,mc.player));
        switch(result) {
            case MORE -> {}
            case CHANGED -> finish(tr("chest.changed"),tr("stopped"));
            case FULL -> finish(job.mode==Mode.TAKE?tr("chest.full"):tr("chest.no_room"),progress());
            case DONE -> {
                if (job.mode==Mode.SORT) finish(tr("chest.sorted"),"");
                else finish(tr("done"),progress());
            }
        }
    }
}
