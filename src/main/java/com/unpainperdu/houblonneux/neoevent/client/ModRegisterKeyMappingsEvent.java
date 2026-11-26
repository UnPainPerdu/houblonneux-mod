package com.unpainperdu.houblonneux.neoevent.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.unpainperdu.houblonneux.Houblonneux;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.util.Lazy;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(value = Dist.CLIENT)
public class ModRegisterKeyMappingsEvent
{
    public static final KeyMapping.Category HOUBLONNEUX_CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "houblonneux"));
    public static final String BEER_CANON_MENU_MAPPING_TRANSLATION_KEY = "key.houblonneux.beer_canon_menu";
    public static final Lazy<KeyMapping> BEER_CANON_MENU_MAPPING = Lazy.of(() -> new KeyMapping(
            BEER_CANON_MENU_MAPPING_TRANSLATION_KEY, // translation key
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            HOUBLONNEUX_CATEGORY
    ));

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerBindings(RegisterKeyMappingsEvent event)
    {
        event.registerCategory(HOUBLONNEUX_CATEGORY);

        event.register(BEER_CANON_MENU_MAPPING.get());
    }
}
