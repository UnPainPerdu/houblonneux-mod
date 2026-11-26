package com.unpainperdu.houblonneux.neoevent.client;

import com.unpainperdu.houblonneux.Houblonneux;
import com.unpainperdu.houblonneux.client.renderer.item.beer_canon.BeerCanonRenderer;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class ModRegisterSpecialModelRendererEvent
{
    @SubscribeEvent
    public static void registerSpecialRenderers(RegisterSpecialModelRendererEvent event)
    {
        event.register(
                Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "beer_canon_model"),
                BeerCanonRenderer.Unbaked.MAP_CODEC
        );
    }
}