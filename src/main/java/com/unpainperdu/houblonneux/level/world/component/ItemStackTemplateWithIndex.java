package com.unpainperdu.houblonneux.level.world.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;

public record ItemStackTemplateWithIndex(Integer index, ItemStackTemplate itemStackTemplate)
{
    public static final Codec<ItemStackTemplateWithIndex> CODEC = RecordCodecBuilder.create(
            (instance) -> instance.group(
                            Codec.INT.fieldOf("index").forGetter((dispenserTradeEntry) -> dispenserTradeEntry.index),
                            ItemStackTemplate.CODEC.fieldOf("itemStackTemplate").forGetter((dispenserTradeEntry) -> dispenserTradeEntry.itemStackTemplate)
                    )
                    .apply(instance, ItemStackTemplateWithIndex::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ItemStackTemplateWithIndex> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, ItemStackTemplateWithIndex::index,
            ItemStackTemplate.STREAM_CODEC, ItemStackTemplateWithIndex::itemStackTemplate,
            ItemStackTemplateWithIndex::new
    );
}