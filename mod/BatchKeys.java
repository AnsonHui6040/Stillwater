package hk.anson.grind;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

/** One category instance for the whole client. Key IDs are also options.txt keys. */
final class BatchKeys {
    static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("batch_grindstone", "stillwater"));
    private static final String PREFIX = "key.batch_grindstone.";

    private BatchKeys() {}

    // An explicit order keeps the three entries together in the same order in every locale.
    static KeyMapping create(String action, int code, int order) {
        return new KeyMapping(PREFIX + action, InputConstants.Type.KEYBOARD, code, CATEGORY, order);
    }

    static KeyMapping register(String action, int code, int order) {
        return KeyMappingHelper.registerKeyMapping(create(action, code, order));
    }

    static String plannerLabel() {
        KeyMapping key = KeyMapping.get(PREFIX + "library");
        // Do not cache this. Both language reloads and remapping change the display label.
        return key == null ? "Y" : key.getTranslatedKeyMessage().getString();
    }
}
