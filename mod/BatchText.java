package hk.anson.grind;

import net.minecraft.network.chat.Component;

/** Resolve Minecraft translations at display time, including the current planner binding in hints. */
final class BatchText {
    private BatchText() {}
    static String tr(String key, Object... args) {
        // Planner hints have one implicit argument, the currently assigned key.
        if (args.length == 0 && switch (key) {
            case "auto.real", "auto.gear", "auto.missing", "auto.help", "fetch.scan" -> true;
            default -> false;
        }) args = new Object[] {BatchKeys.plannerLabel()};
        return Component.translatable("stillwater."+key, args).getString();
    }
}
