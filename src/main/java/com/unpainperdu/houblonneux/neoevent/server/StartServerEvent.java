package com.unpainperdu.houblonneux.neoevent.server;

import com.unpainperdu.houblonneux.neoevent.common.recipe.BrewingRecipeCache;
import com.unpainperdu.houblonneux.neoevent.common.recipe.PumpingRecipeCache;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@EventBusSubscriber(value = Dist.DEDICATED_SERVER)
public class StartServerEvent
{
    @SubscribeEvent
    public static void started(ServerStartedEvent event)
    {
        BrewingRecipeCache.rebuildFromServer(event.getServer());
        PumpingRecipeCache.rebuildFromServer(event.getServer());
    }
}
