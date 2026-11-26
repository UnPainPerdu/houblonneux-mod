package com.unpainperdu.houblonneux.level.menu.slot;

import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class SingleItemTagSlot extends Slot
{
    private final TagKey<Item> onlyItemTag;

    public SingleItemTagSlot(Container container, int slot, int x, int y, TagKey<Item> onlyItemTag)
    {
        super(container, slot, x, y);
        this.onlyItemTag = onlyItemTag;
    }

    @Override
    public boolean mayPlace(ItemStack stack)
    {
        return stack.is(this.onlyItemTag);
    }
}
