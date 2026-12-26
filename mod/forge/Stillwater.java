package hk.anson.stillwater;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;

@Mod("batch_grindstone")
public final class Stillwater {
    public Stillwater() throws ReflectiveOperationException {
        this((FMLJavaModLoadingContext)FMLJavaModLoadingContext.class.getMethod("get").invoke(null));
    }
    public Stillwater(FMLJavaModLoadingContext context) throws ReflectiveOperationException {
        if(!FMLLoader.getDist().isClient())return;
        String variant=Target.variant();
        Class.forName("hk.anson.grind."+variant+".ForgeEvents").getMethod("install",FMLJavaModLoadingContext.class).invoke(null,context);
        System.out.println("Stillwater Forge @VERSION@ loaded "+variant);
    }
}
