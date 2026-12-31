package com.unpainperdu.houblonneux.level.menu.slot;

import com.unpainperdu.houblonneux.level.world.component.BeerCanonModifier;
import com.unpainperdu.houblonneux.register.ModDataComponentRegister;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class BeerCanonSlot extends Slot
{
    private final BeerCanonModifier.Part wantedPart;

    public BeerCanonSlot(BeerCanonModifier.Part wantedPart, Container container, int slot, int x, int y)
    {
        super(container, slot, x, y);
        this.wantedPart = wantedPart;
    }

    @Override
    public boolean mayPlace(ItemStack stack)
    {
        return stack.getComponents().has(ModDataComponentRegister.BEER_CANON_MODIFIER) && stack.getComponents().get(ModDataComponentRegister.BEER_CANON_MODIFIER).part() == this.wantedPart;
    }
}
