package hk.anson.stillwater;
import java.util.Set;
import net.minecraftforge.fml.loading.FMLLoader;

public final class Target {
    public static String variant(){
        String game=FMLLoader.versionInfo().mcVersion();
        if(!Set.of(TARGETS).contains(game))throw new IllegalStateException("Unsupported Minecraft "+game);
        return "v"+game.replace('.','_');
    }
}
