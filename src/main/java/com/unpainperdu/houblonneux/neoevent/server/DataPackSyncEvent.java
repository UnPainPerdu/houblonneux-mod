package com.unpainperdu.houblonneux.neoevent.server;

import com.unpainperdu.houblonneux.neoevent.common.recipe.BrewingRecipeCache;
import com.unpainperdu.houblonneux.neoevent.common.recipe.PumpingRecipeCache;
import com.unpainperdu.houblonneux.register.recipe.ModRecipeTypeRegister;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;

@EventBusSubscriber
public class DataPackSyncEvent
{
    @SubscribeEvent
    public static void sync(OnDatapackSyncEvent event)
    {
        BrewingRecipeCache.rebuildFromServer(event.getPlayerList().getServer());
        event.sendRecipes(ModRecipeTypeRegister.BREWING_RECIPE.get());
        PumpingRecipeCache.rebuildFromServer(event.getPlayerList().getServer());
        event.sendRecipes(ModRecipeTypeRegister.PUMPING_RECIPE.get());
    }
}
