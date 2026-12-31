package com.unpainperdu.houblonneux.level.menu.item;

import com.unpainperdu.houblonneux.datagen.data.tag.ModItemTags;
import com.unpainperdu.houblonneux.level.menu.slot.BeerCanonSlot;
import com.unpainperdu.houblonneux.level.menu.slot.SingleItemTagSlot;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonModifier;
import com.unpainperdu.houblonneux.level.world.item.BeerCanonItem;
import com.unpainperdu.houblonneux.register.ModMenuTypeRegister;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class BeerCanonMenu extends AbstractContainerMenu
{
    private final Container container;

    public BeerCanonMenu(int containerId, Inventory inventory)
    {
        this(containerId, inventory, new SimpleContainer(BeerCanonItem.SLOT_NUMBER));
    }

    public BeerCanonMenu(int containerId, Inventory inventory, Container container)
    {
        super(ModMenuTypeRegister.BEER_CANON.get(), containerId);
        checkContainerSize(container, BeerCanonItem.SLOT_NUMBER);
        this.container = container;
        this.container.startOpen(inventory.player);

        this.addSlot(new SingleItemTagSlot(this.container, BeerCanonItem.BOTTLE_SLOT[0], 152, 73, ModItemTags.BEER_BOTTLE));
        this.addSlot(new SingleItemTagSlot(this.container, BeerCanonItem.BOTTLE_SLOT[1], 152, 55, ModItemTags.BEER_BOTTLE));
        this.addSlot(new SingleItemTagSlot(this.container, BeerCanonItem.BOTTLE_SLOT[2], 152, 37, ModItemTags.BEER_BOTTLE));
        this.addSlot(new BeerCanonSlot(BeerCanonModifier.Part.PRESSURIZER, this.container, BeerCanonItem.PRESSURIZER_UPGRADE_SLOT, 18, 73));
        this.addSlot(new BeerCanonSlot(BeerCanonModifier.Part.INJECTOR, this.container, BeerCanonItem.INJECTOR_UPGRADE_SLOT, 53, 73));
        this.addSlot(new BeerCanonSlot(BeerCanonModifier.Part.BARREL, this.container, BeerCanonItem.BARREL_UPGRADE_SLOT, 107, 73));

        this.addStandardInventorySlots(inventory, 8, 102);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index)
    {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem())
        {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < BeerCanonItem.SLOT_NUMBER) // in container
            {
                if (!this.moveItemStackTo(itemstack1, BeerCanonItem.SLOT_NUMBER, this.slots.size(), true))
                {
                    return ItemStack.EMPTY;
                }
            }
            else if (index < 32) // 32 = last inventory slot, after it's hotbar
            {
                if (!this.moveItemStackTo(itemstack1, 0, BeerCanonItem.SLOT_NUMBER, false))
                {
                    if (!this.moveItemStackTo(itemstack1, 32, this.slots.size(), false))
                    {
                        return ItemStack.EMPTY;
                    }
                }
            }
            else
            {
                if (!this.moveItemStackTo(itemstack1, 0, 32, false))
                {
                    return ItemStack.EMPTY;
                }
            }

            if (itemstack1.isEmpty())
            {
                slot.setByPlayer(ItemStack.EMPTY);
            }
            else
            {
                slot.setChanged();
            }
        }
        return itemstack;
    }

    @Override
    public boolean stillValid(Player pPlayer)
    {
        return this.container.stillValid(pPlayer);
    }

    @Override
    public void removed(Player pPlayer)
    {
        super.removed(pPlayer);
        this.container.stopOpen(pPlayer);
    }
}
