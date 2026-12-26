package hk.anson.stillwater;
import java.util.*;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.*;
public final class Selector implements IMixinConfigPlugin {
    public void onLoad(String name){}
    public String getRefMapperConfig(){return null;}
    public boolean shouldApplyMixin(String target,String mixin){return true;}
    public void acceptTargets(Set<String> mine,Set<String> others){}
    public List<String> getMixins(){
        // Early NeoForge also reads the Forge MixinConfigs manifest entry.
        try {
            Class.forName("net.minecraftforge.fml.loading.FMLLoader", false, Selector.class.getClassLoader());
        } catch (ClassNotFoundException otherLoader) {
            return List.of();
        }
        if(!net.minecraftforge.fml.loading.FMLLoader.getDist().isClient())return List.of();
        String prefix=Target.variant()+".";
        return List.of("BatchHookAccessor","BatchWalkMixin","BatchCostMixin","BatchRodUseMixin","BatchXPlusMixin")
                .stream().map(s->prefix+s).toList();
    }
    public void preApply(String target,ClassNode node,String mixin,IMixinInfo info){}
    public void postApply(String target,ClassNode node,String mixin,IMixinInfo info){}
}
