package com.unpainperdu.houblonneux.neoevent.server;

import com.unpainperdu.houblonneux.level.world.item.BeerCanonItem;
import com.unpainperdu.houblonneux.network.BeerCanonOpenPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber()
public class ModRegisterPayloadHandlersEvent
{
    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event)
    {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                BeerCanonOpenPayload.TYPE,
                BeerCanonOpenPayload.STREAM_CODEC,
                (_, context) ->
                {
                    if (context.player() instanceof ServerPlayer serverPlayer)
                    {
                        BeerCanonItem.tryOpenMenu(serverPlayer);
                    }
                }
        );
    }
}
