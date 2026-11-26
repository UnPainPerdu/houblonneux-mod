package com.unpainperdu.houblonneux.level.menu.slot;

import net.minecraft.core.Holder;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class SingleItemSlot extends Slot
{
    private final Item onlyItem;

    public SingleItemSlot(Container container, int slot, int x, int y, Holder<Item> onlyItem)
    {
        this(container, slot, x, y, onlyItem.value());
    }

    public SingleItemSlot(Container container, int slot, int x, int y, Item onlyItem)
    {
        super(container, slot, x, y);
        this.onlyItem = onlyItem;
    }

    @Override
    public boolean mayPlace(ItemStack stack)
    {
        return stack.is(this.onlyItem);
    }
}
