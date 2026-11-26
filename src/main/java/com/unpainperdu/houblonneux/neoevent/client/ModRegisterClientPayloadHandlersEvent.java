package com.unpainperdu.houblonneux.neoevent.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class ModRegisterClientPayloadHandlersEvent
{
    @SubscribeEvent
    public static void register(RegisterClientPayloadHandlersEvent event)
    {
        /* kept as example
        event.register(
                BeerCanonOpenPayload.TYPE,
                (beerCanonOpenPayload, context) ->
                {
                    System.out.println(beerCanonOpenPayload);

                    if (context.player() instanceof LocalPlayer)
                    {
                        System.out.println("local player here");
                    }
                    else
                    {
                        System.out.println("server player here");
                    }
                }
        );
         */
    }
}
