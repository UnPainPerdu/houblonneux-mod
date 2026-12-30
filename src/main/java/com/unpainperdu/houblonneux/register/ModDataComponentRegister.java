package com.unpainperdu.houblonneux.register;

import com.mojang.serialization.Codec;
import com.unpainperdu.houblonneux.Houblonneux;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonContents;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonModifier;
import com.unpainperdu.houblonneux.level.world.component.ImmediateRollTable;
import com.unpainperdu.houblonneux.level.world.component.WrappedDispenserTradeTableKey;
import com.unpainperdu.houblonneux.level.world.item.crafting.brewing_barrel.brewing.BrewingRecipe;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class ModDataComponentRegister
{
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPE = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Houblonneux.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<WrappedDispenserTradeTableKey>> WRAPPED_DISPENSER_TRADE_TABLE_KEY = register(
            "wrapped_dispenser_trade_table_key",
            b -> b.persistent(WrappedDispenserTradeTableKey.CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ImmediateRollTable>> IMMEDIATE_ROLL_TABLE = register(
            "immediate_roll_table",
            b -> b.persistent(ImmediateRollTable.CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<SimpleFluidContent>> FLUIDSTACK = register(
            "fluidstack",
            b -> b.persistent(SimpleFluidContent.CODEC)
                    .networkSynchronized(SimpleFluidContent.STREAM_CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> BREWING_TIME = register(
            "brewing_time",
            b -> b.persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BrewingRecipe>> BREWING_RECIPE = register(
            "brewing_recipe",
            b -> b.persistent(BrewingRecipe.CODEC.codec())
                    .networkSynchronized(BrewingRecipe.STREAM_CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> IS_ITEM_STANDALONE_MODEL_HACK = register(
            "is_item_standalone_model_hack",
            b -> b.persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BeerCanonContents>> BEER_CANON_CONTENTS = register(
            "beer_canon_contents",
            b -> b.persistent(BeerCanonContents.CODEC)
                    .networkSynchronized(BeerCanonContents.STREAM_CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BeerCanonModifier>> BEER_CANON_MODIFIER = register(
            "beer_canon_modifier",
            b -> b.persistent(BeerCanonModifier.CODEC)
                    .networkSynchronized(BeerCanonModifier.STREAM_CODEC)
    );

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String id, UnaryOperator<DataComponentType.Builder<T>> builder)
    {
        return DATA_COMPONENT_TYPE.register(id, () -> builder.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus event)
    {
        DATA_COMPONENT_TYPE.register(event);
    }
}