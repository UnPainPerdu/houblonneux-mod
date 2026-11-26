package com.unpainperdu.houblonneux.neoevent.client;

import com.unpainperdu.houblonneux.network.BeerCanonOpenPayload;
import com.unpainperdu.houblonneux.register.item.ModItemRegister;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

@EventBusSubscriber(value = Dist.CLIENT)
public class ModClientTickEvent
{
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event)
    {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer localPlayer = mc.player;

        while (localPlayer != null &&
                localPlayer.getMainHandItem().is(ModItemRegister.BEER_CANON) &&
                ModRegisterKeyMappingsEvent.BEER_CANON_MENU_MAPPING.get().consumeClick())
        {
            if (!KeyConflictContext.GUI.isActive())
            {
                ClientPacketDistributor.sendToServer(new BeerCanonOpenPayload());
            }
        }
    }
}