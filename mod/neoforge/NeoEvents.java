package hk.anson.grind;

import java.util.*;
import java.util.function.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class NeoEvents {
    interface Init { void attach(Minecraft mc, Screen screen, int width, int height); }
    interface Draw { void draw(Screen screen, GuiGraphicsExtractor graphics); }
    interface Click { boolean allow(Screen screen, Pointer pointer); }
    record Pointer(double x,double y,int button) {
        boolean isLeftMouse(){return button==0;}
    }
    static final List<Init> init=new ArrayList<>();
    static final List<Consumer<Minecraft>> ticks=new ArrayList<>();
    static final List<KeyMapping> keys=new ArrayList<>();
    static Consumer<PlayerInteractEvent.RightClickBlock> use;
    static KeyMapping key(KeyMapping key){keys.add(key);return key;}

    // Callbacks belong to one initialization, including after a resize.
    static final class Panel {
        final Screen screen;
        final List<Consumer<Screen>> tick=new ArrayList<>(), remove=new ArrayList<>();
        final List<Draw> draw=new ArrayList<>();
        final List<Click> click=new ArrayList<>();
        Panel(Screen screen){this.screen=screen;}
    }
    private static Panel panel;
    private static ScreenEvent.Init.Post initializing;
    static Panel panel(Screen screen){
        if(panel==null || panel.screen!=screen) throw new IllegalStateException("Unexpected screen");
        return panel;
    }
    static void add(Button b){initializing.addListener(b);}
    private static void close(Screen screen){
        Panel p=panel;
        if(p==null || p.screen!=screen)return;
        panel=null;
        p.remove.forEach(action->action.accept(screen));
    }
    public static void install(IEventBus modBus){
        new BatchClient().onInitializeClient();
        modBus.addListener((RegisterKeyMappingsEvent event)->keys.forEach(event::register));
        var bus=NeoForge.EVENT_BUS;
        bus.addListener((PlayerInteractEvent.RightClickBlock e)->{
            if(e.getLevel().isClientSide())use.accept(e);
        });
        bus.addListener((ScreenEvent.Init.Post event)->{
            Screen screen=event.getScreen();
            if(panel!=null && panel.screen!=screen)close(panel.screen);
            panel=new Panel(screen);
            initializing=event;
            try {
                for(Init callback:init)callback.attach(Minecraft.getInstance(),screen,screen.width,screen.height);
            } finally {initializing=null;}
        });
        bus.addListener((ScreenEvent.Closing event)->close(event.getScreen()));
        bus.addListener((ScreenEvent.MouseButtonPressed.Pre event)->{
            Panel p=panel;
            if(p==null || p.screen!=event.getScreen())return;
            var pointer=new Pointer(event.getMouseX(),event.getMouseY(),event.getButton());
            for(Click callback:p.click)if(!callback.allow(p.screen,pointer)){event.setCanceled(true);break;}
        });
        bus.addListener((ScreenEvent.Render.Post event)->{
            Panel p=panel;
            if(p!=null && p.screen==event.getScreen())
                for(Draw callback:p.draw)callback.draw(p.screen,event.getGuiGraphics());
        });
        bus.addListener((ClientTickEvent.Post event)->{
            Minecraft mc=Minecraft.getInstance();
            Panel p=panel;
            if(p!=null && p.screen==mc.gui.screen())p.tick.forEach(action->action.accept(p.screen));
            ticks.forEach(action->action.accept(mc));
        });
    }
}
