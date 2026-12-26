package hk.anson.stillwater;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;

@Mod(value="batch_grindstone",dist=Dist.CLIENT)
public final class Stillwater {
    public Stillwater(IEventBus bus) throws ReflectiveOperationException {
        String variant=Target.variant();
        Class.forName("hk.anson.grind."+variant+".NeoEvents").getMethod("install",IEventBus.class).invoke(null,bus);
        System.out.println("Stillwater NeoForge @VERSION@ loaded "+variant);
    }
}
