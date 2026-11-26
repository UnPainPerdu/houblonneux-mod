package com.unpainperdu.houblonneux.client.renderer.block.entity;

import com.unpainperdu.houblonneux.level.world.item.trading.DispenserTrade;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;

public class BeerDispenserBlockEntityRenderState extends BlockEntityRenderState
{
    DispenserTrade trade;
    Direction direction;
    ItemStackRenderState item;
}