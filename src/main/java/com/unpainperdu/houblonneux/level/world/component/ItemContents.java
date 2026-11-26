package com.unpainperdu.houblonneux.level.world.component;

import net.minecraft.world.item.ItemStack;

import java.util.List;

public interface ItemContents
{
    List<ItemStack> getAllItemStack();
    ItemStack getItemStack(int index);
    ItemContents buildWithItemStacks(List<ItemStack> itemStacks);
}