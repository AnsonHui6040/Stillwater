package hk.anson.grind;
import static org.mockito.Mockito.*;
import java.util.*;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.client.KeyMapping;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

/** Load all bundled translations, check binding hints and exercise fallback to English. */
final class LanguageSmoke {
    static void run() throws Exception {
        var fish=BatchKeys.create("fish",74,0);
        var eat=BatchKeys.create("eat",75,1);
        var planner=BatchKeys.create("library",89,2);
        assert fish.compareTo(eat)<0 && eat.compareTo(planner)<0;
        for(var mapping:List.of(fish,eat,planner)) assert mapping.getCategory()==BatchKeys.CATEGORY;
        // A literal key name avoids native keyboard access in a headless test.
        new KeyMapping(planner.getName(),89,BatchKeys.CATEGORY) {
            @Override public Component getTranslatedKeyMessage() { return Component.literal("F8"); }
        };
        var original=Language.getInstance();
        var manager=mock(ResourceManager.class);
        String ns="batch_grindstone";
        when(manager.getNamespaces()).thenReturn(Set.of("minecraft",ns));
        var vanilla=mock(Resource.class);
        when(vanilla.open()).thenAnswer(i->LanguageSmoke.class.getResourceAsStream("/assets/minecraft/lang/en_us.json"));
        when(manager.getResourceStack(Identifier.fromNamespaceAndPath("minecraft","lang/en_us.json"))).thenReturn(List.of(vanilla));
        var key=Component.translatable("key.batch_grindstone.fish");
        try {
            for (var code : "en_us zh_tw zh_hk zh_cn th_th ja_jp ko_kr es_es pt_br".split(" ")) {
                String path="lang/"+code+".json";
                String file="/assets/"+ns+"/"+path;
                var resource=mock(Resource.class);
                when(resource.open()).thenAnswer(i->LanguageSmoke.class.getResourceAsStream(file));
                when(manager.getResourceStack(Identifier.fromNamespaceAndPath(ns,path))).thenReturn(List.of(resource));
                var stack=code.equals("en_us")?List.of(code):List.of("en_us",code);
                Language.inject(ClientLanguage.loadFrom(manager,stack,false));
                var values=new HashMap<String,String>();
                try(var input=LanguageSmoke.class.getResourceAsStream(file)) {
                    Language.loadFromJson(input,values::put);
                }
                assert values.size()==165;
                assert BatchKeys.CATEGORY.label().getString().equals("Stillwater");
                assert !key.getString().contains("Stillwater");
                for(String hint:List.of("auto.real","auto.gear","auto.missing","auto.help","fetch.scan"))
                    assert BatchText.tr(hint).contains("F8"):code+" "+hint;
                assert key.getString().equals(values.get("key.batch_grindstone.fish")):code;
                for(var entry:values.entrySet()) {
                    String k=entry.getKey(), value=entry.getValue();
                    Object[] args={"32","45","71","96"};
                    String actual=k.startsWith("stillwater.")?BatchText.tr(k.substring("stillwater.".length()),args):Component.translatable(k,args).getString();
                    assert actual.equals(String.format(Locale.ROOT,value,args)):code+" "+k+" "+actual;
                }
                if (code.equals("zh_tw")) assert BatchText.tr("tip.fish").contains("鮭魚");
                if (code.equals("zh_hk")) assert BatchText.tr("tip.fish").contains("三文魚");
                System.out.println("PASS: "+code+" "+BatchText.tr("lib.title")+" / "+BatchText.tr("fetch.start",4));
            }
            var extra=mock(Resource.class);
            when(extra.open()).thenAnswer(i->new java.io.ByteArrayInputStream("{}".getBytes()));
            when(manager.getResourceStack(Identifier.fromNamespaceAndPath("minecraft","lang/fr_fr.json"))).thenReturn(List.of(extra));
            Language.inject(ClientLanguage.loadFrom(manager,List.of("en_us","fr_fr"),false));
            assert BatchText.tr("fetch.label").equals("Auto fetch");
            System.out.println("PASS: English fallback for locales without a mod translation");
        } finally { Language.inject(original); }
    }
}
