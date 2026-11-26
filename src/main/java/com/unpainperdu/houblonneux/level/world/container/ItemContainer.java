package com.unpainperdu.houblonneux.level.world.container;

import com.unpainperdu.houblonneux.level.world.component.ItemContents;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class ItemContainer<T extends ItemContents> implements Container
{
    private final DataComponentType<T> compHoldingItemStack;
    private final T defaultInstance;
    private final ItemStack owner;
    private final int containerSize;

    public ItemContainer(DataComponentType<T> compHoldingItemStack, T defaultInstance, ItemStack owner, int containerSize)
    {
        verifyIfOwnerIsNotEmpty(owner);
        this.compHoldingItemStack = compHoldingItemStack;
        this.defaultInstance = defaultInstance;
        this.owner = owner;
        this.containerSize = containerSize;
    }

    private void verifyIfOwnerIsNotEmpty(ItemStack owner)
    {
        if (owner.isEmpty())
        {
            throw new IllegalStateException("Owner can never be empty");
        }
    }

    public ItemStack getOwner()
    {
        return this.owner;
    }

    @Override
    public int getContainerSize()
    {
        return this.containerSize;
    }

    @Override
    public boolean isEmpty()
    {
        return this.getItemStacks().stream().anyMatch(itemStack -> !itemStack.isEmpty());
    }

    @Override
    public ItemStack getItem(int slot)
    {
        return this.getDataCompHoldingItemStack().getItemStack(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int count)
    {
        ItemStack result;
        ItemStack originalStack = this.getItem(slot);
        int resultCount = originalStack.getCount() - count;
        result = originalStack.copy();
        if (resultCount > 0)
        {
            result.setCount(count);
            originalStack.setCount(resultCount);
            this.setItem(slot, originalStack);
        }
        else
        {
            this.setItem(slot, ItemStack.EMPTY);
        }
        if (!result.isEmpty())
        {
            this.setChanged();
        }

        return result;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot)
    {
        ItemStack originalStack = this.getItem(slot);
        ItemStack result = originalStack.copy();
        this.setItem(slot, ItemStack.EMPTY);
        return result;
    }

    @Override
    public void setItem(int slot, ItemStack itemStack)
    {
        List<ItemStack> itemStacks = this.getItemStacks();
        itemStacks.set(slot, itemStack.copy());
        ((PatchedDataComponentMap) this.getOwner().getComponents()).set(this.compHoldingItemStack, (T) this.defaultInstance.buildWithItemStacks(itemStacks));
    }

    @Override
    public void setChanged()
    {
        //not used for items
    }

    @Override
    public boolean stillValid(Player player)
    {
        return player.getInventory().contains(this.getOwner());
    }

    @Override
    public void clearContent()
    {
        ((PatchedDataComponentMap) this.getOwner().getComponents()).set(this.compHoldingItemStack, this.defaultInstance);
    }

    private T getDataCompHoldingItemStack()
    {
        return this.getOwner().getComponents().getOrDefault(this.compHoldingItemStack, this.defaultInstance);
    }

    private List<ItemStack> getItemStacks()
    {
        return this.getDataCompHoldingItemStack().getAllItemStack();
    }
}
