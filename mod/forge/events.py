import re


def minor(v):
    return int((v + ".0").split(".")[2]) if v.startswith("1.") else 100


def modern(v):
    return minor(v) >= 6


def adapt(v, f, s):
    if f == "BatchRodUseMixin":
        s = re.sub("import com.llamalad7.*?;\n", "", s)
        s = (
            s.replace(
                "@WrapOperation", "@org.spongepowered.asm.mixin.injection.Redirect"
            )
            .replace(", Operation<InteractionResult> original", "")
            .replace("original.call(mode,player,hand)", "mode.useItem(player,hand)")
        )
    if f == "ForgeEvents" and modern(v):
        keybus = (
            "RegisterKeyMappingsEvent.getBus(context.getModBusGroup())"
            if minor(v) < 9
            else "RegisterKeyMappingsEvent.BUS"
        )
        s = s.replace("context.getModEventBus()", keybus).replace(
            "var bus=MinecraftForge.EVENT_BUS;", ""
        )
        s = re.sub(r"bus.addListener\(\(([\w.]+) ", r"\1.BUS.addListener((\1 ", s)
        s = s.replace("event.setCanceled(true);break;", "return true;").replace(
            "p.screen!=event.getScreen())return;",
            "p.screen!=event.getScreen())return false;",
        )
        s = s.replace(
            "pointer)){return true;}",
            "pointer)){return true;}\n            return false;",
        )
        s = s.replace("use.accept(e);", "use.accept(e);\n            return false;")
    return s
