package hk.anson.stillwater;
import java.util.*;
import java.lang.reflect.*;
public final class Target {
    public static String variant(){
        try {
            Class<?> fml=Class.forName("net.neoforged.fml.loading.FMLLoader");
            Object info;
            try {info=fml.getMethod("versionInfo").invoke(null);}
            catch(NoSuchMethodException newer){
                Object loader=fml.getMethod("getCurrent").invoke(null);
                info=fml.getMethod("getVersionInfo").invoke(loader);
            }
            String game=(String)info.getClass().getMethod("mcVersion").invoke(info);
            if(!Set.of(TARGETS).contains(game))throw new IllegalStateException("Unsupported Minecraft "+game);
            return "v"+game.replace('.','_');
        } catch(ReflectiveOperationException ex){throw new IllegalStateException("Cannot read NeoForge game version",ex);}
    }
}
