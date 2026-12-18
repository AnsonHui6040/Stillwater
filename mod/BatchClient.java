package hk.anson.grind;

import static hk.anson.grind.BatchText.tr;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.GrindstoneScreen;
import net.minecraft.network.chat.Component;

/** Fabric client entry point. Attach per-screen controls and keep the grindstone preview tied to its menu. */
public final class BatchClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        BatchFishing.register();
        BatchLibrary.register();
        ScreenEvents.AFTER_INIT.register((mc, screen, width, height) -> {
            if (screen instanceof GrindstoneScreen grind) new Panel(mc,grind,width,height);
            else BatchStoragePanel.attach(mc,screen,width,height);
        });
    }

    private static final class Panel {
        final Minecraft mc;
        final GrindstoneScreen screen;
        final Batch batch;
        final Button bar, names, action, cancel;
        boolean hotbar, named, preview, running;
        int delay, total, messageTicks;
        String message="";
        Panel(Minecraft client, GrindstoneScreen grind, int w, int h) {
            mc=client;
            screen=grind;
            batch=new Batch(screen.getMenu());
            int x=(w-176)/2, y=(h-166)/2;
            bar=button(x,y-24,85,tr("grind.bar_tip"), () -> { hotbar=!hotbar; update(); });
            names=button(x+89,y-24,87,tr("grind.name_tip"), () -> { named=!named; update(); });
            action=button(x,y+170,176,tr("grind.preview_tip"),this::press);
            cancel=button(x+120,y+170,56,tr("grind.stop_tip"),this::reset);
            update();
            ScreenEvents.afterTick(screen).register(s -> tick());
            ScreenEvents.afterForeground(screen).register((s,g) -> {
                String line = running ? tr("grind.running") :
                    preview ? tr("grind.warning") :
                    messageTicks>0 ? message : "";
                if (!line.isEmpty()) g.centeredText(mc.font,line,w/2,y-35,0xFFFFD486);
                if (!preview) return;
                for (int i : batch.pending.keySet()) {
                    var slot=batch.menu.getSlot(i);
                    g.outline(x+slot.x-1,y+slot.y-1,18,18,0xFFFFBE47);
                }
            });
            ScreenMouseEvents.allowMouseClick(screen).register((s,e) -> {
                double mx=e.x(), my=e.y();
                boolean controls=mx>=x && mx<x+176 && ((my>=y-24 && my<y-4) || (my>=y+170 && my<y+190));
                if (controls) return batch.menu.getCarried().isEmpty();
                if (!preview) return true;
                if (!running && e.isLeftMouse()) {
                    for (int i : batch.pending.keySet()) {
                        var slot=batch.menu.getSlot(i);
                        double dx=mx-x-slot.x, dy=my-y-slot.y;
                        if (dx>=-1 && dx<17 && dy>=-1 && dy<17) {
                            batch.pending.remove(i);
                            if (batch.pending.isEmpty()) reset();
                            else { delay=12; update(); }
                            break;
                        }
                    }
                }
                return false;
            });
        }
        Button button(int x,int y,int width,String tip,Runnable task) {
            Button b=Button.builder(Component.empty(), unused -> task.run())
                .bounds(x,y,width,20).tooltip(Component.literal(tip)).build();
            Screens.getWidgets(screen).add(b);
            return b;
        }
        void update() {
            bar.setMessage(Component.literal(tr("grind.hotbar",tr(hotbar?"on":"off"))));
            names.setMessage(Component.literal(tr("grind.named",tr(named?"on":"off"))));
            bar.active=names.active=!preview;
            cancel.setVisible(preview);
            cancel.setMessage(Component.literal(running?tr("stop"):tr("cancel")));
            action.setWidth(preview ? 116 : 176);
            action.active=!running && delay==0;
            int n=batch.pending.size();
            action.setMessage(Component.literal(running ? tr("grind.progress",total-n,total) :
                preview ? tr("grind.confirm",n) : tr("grind.preview")));
            action.setTooltip(Tooltip.create(Component.literal(preview ?
                tr("grind.preview_help") :
                tr("grind.help"))));
        }
        void reset() {
            preview=running=hotbar=named=false;
            batch.pending.clear();
            delay=0;
            update();
        }
        void tell(String text) { message=text; messageTicks=75; }
        void press() {
            if (running || delay>0) return;
            if (!batch.clear()) { tell(tr("grind.clear")); return; }
            if (!preview) {
                batch.scan(hotbar,named);
                if (batch.pending.isEmpty()) { tell(tr("grind.none")); return; }
                preview=true;
                delay=18;
                messageTicks=0;
            } else {
                if (!batch.valid()) { reset(); tell(tr("grind.again")); return; }
                total=batch.pending.size();
                running=true;
                delay=3;
            }
            update();
        }
        void tick() {
            if (messageTicks>0) messageTicks--;
            if (!preview) return;
            if (mc.gui.screen()!=screen || mc.player==null || mc.gameMode==null
                    || mc.player.containerMenu!=batch.menu || !mc.player.isAlive()) { reset(); return; }
            if (!batch.valid()) { reset(); tell(tr("grind.changed")); return; }
            if (delay>0 && --delay>0) return;
            if (!running) { if (!action.active) update(); return; }
            if (!batch.step((slot,kind) -> mc.gameMode.handleContainerInput(
                    batch.menu.containerId,slot,0,kind,mc.player))) {
                reset(); tell(tr("grind.check")); return;
            }
            if (batch.pending.isEmpty()) {
                tell(tr("grind.done",total));
                reset();
            } else { delay=6; update(); }
        }
    }
}
