package com.unpainperdu.houblonneux.client;

import com.unpainperdu.houblonneux.Houblonneux;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;

@EventBusSubscriber(modid = Houblonneux.MOD_ID, value = {Dist.CLIENT})
public class ModStandaloneModelRegister
{
    public static final StandaloneModelKey<BlockStateModelPart> DEFAULT_BEER_DISPENSER_MODEL = createBlockStateModelPartKey("default_beer_dispenser");
    //beer_canon
    public static final StandaloneModelKey<BlockStateModelPart> BASE_GRIP_MODEL = createBlockStateModelPartKey("base_grip");
    public static final StandaloneModelKey<BlockStateModelPart> BASE_BARREL_MODEL = createBlockStateModelPartKey("base_barrel");
    public static final StandaloneModelKey<BlockStateModelPart> BASE_INJECTOR_MODEL = createBlockStateModelPartKey("base_injector");
    public static final StandaloneModelKey<BlockStateModelPart> BASE_PRESSURIZER_MODEL = createBlockStateModelPartKey("base_pressurizer");


    @SubscribeEvent
    public static void registerAdditional(ModelEvent.RegisterStandalone event)
    {
        event.register(
                DEFAULT_BEER_DISPENSER_MODEL,
                SimpleUnbakedStandaloneModel.simpleModelWrapper(
                        Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "block/entity/default_beer_dispenser")
                )
        );

        event.register(
                BASE_GRIP_MODEL,
                SimpleUnbakedStandaloneModel.simpleModelWrapper(
                        Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "item/part/beer_canon/base_grip")
                )
        );

        event.register(
                BASE_BARREL_MODEL,
                SimpleUnbakedStandaloneModel.simpleModelWrapper(
                        Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "item/part/beer_canon/base_barrel")
                )
        );

        event.register(
                BASE_INJECTOR_MODEL,
                SimpleUnbakedStandaloneModel.simpleModelWrapper(
                        Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "item/part/beer_canon/base_injector")
                )
        );

        event.register(
                BASE_PRESSURIZER_MODEL,
                SimpleUnbakedStandaloneModel.simpleModelWrapper(
                        Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "item/part/beer_canon/base_pressurizer")
                )
        );
    }

    private static StandaloneModelKey<BlockStateModelPart> createBlockStateModelPartKey(String id)
    {
        return new StandaloneModelKey<>(
                () -> Houblonneux.MOD_ID + ":" + id
        );
    }

    private static StandaloneModelKey<QuadCollection> createQuadCollectionKey(String id)
    {
        return new StandaloneModelKey<>(
                () -> Houblonneux.MOD_ID + ":" + id
        );
    }
}
