package com.unpainperdu.houblonneux.network;

import com.unpainperdu.houblonneux.Houblonneux;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record BeerCanonOpenPayload() implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<BeerCanonOpenPayload> TYPE = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(Houblonneux.MOD_ID, "beer_canon_open_payload"));

    public static final StreamCodec<ByteBuf, BeerCanonOpenPayload> STREAM_CODEC = StreamCodec.unit(new BeerCanonOpenPayload());

    @Override
    public Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }
}
