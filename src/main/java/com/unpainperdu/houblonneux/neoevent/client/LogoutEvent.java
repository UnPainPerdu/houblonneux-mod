package com.unpainperdu.houblonneux.neoevent.client;

import com.unpainperdu.houblonneux.neoevent.common.recipe.BrewingRecipeCache;
import com.unpainperdu.houblonneux.neoevent.common.recipe.PumpingRecipeCache;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class LogoutEvent
{
    @SubscribeEvent
    public static void logoutEvent(ClientPlayerNetworkEvent.LoggingOut event)
    {
        BrewingRecipeCache.clear();
        PumpingRecipeCache.clear();
    }
}