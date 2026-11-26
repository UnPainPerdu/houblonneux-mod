package com.unpainperdu.houblonneux.level.world.component;

import com.mojang.serialization.Codec;
import com.unpainperdu.houblonneux.Houblonneux;
import com.unpainperdu.houblonneux.level.world.item.BeerCanonItem;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public record BeerCanonContents(List<ItemStackTemplateWithIndex> contents) implements ItemContents
{
    public static final Codec<BeerCanonContents> CODEC = ItemStackTemplateWithIndex.CODEC.listOf().xmap(BeerCanonContents::new, BeerCanonContents::contents);

    public static final StreamCodec<RegistryFriendlyByteBuf, BeerCanonContents> STREAM_CODEC =
            ItemStackTemplateWithIndex.STREAM_CODEC
                    .apply(ByteBufCodecs.list())
                    .map(BeerCanonContents::new, BeerCanonContents::contents);

    public static final BeerCanonContents DEFAULT = new BeerCanonContents(List.of());

    public List<ItemStack> getAllItemStack()
    {
        List<ItemStack> result = new ArrayList<>(Collections.nCopies(BeerCanonItem.SLOT_NUMBER, ItemStack.EMPTY));
        List<Integer> usedIndex = new ArrayList<>();
        for (ItemStackTemplateWithIndex itemStackTemplateWithIndex : contents)
        {
            int index = itemStackTemplateWithIndex.index();
            ItemStack itemStack = itemStackTemplateWithIndex.itemStackTemplate().create();
            result.set(index, itemStack);

            if (usedIndex.contains(index))
            {
                Houblonneux.LOGGER.warn("BeerCanonContents should not store itemStackTemplateWithIndex with same index, {} overridden previous value at index {}", itemStack, index);
            }
            else
            {
                usedIndex.add(index);
            }
        }
        return result;
    }

    /**
     * @return the itemstack for the wanted index, if index not found, empty itemstack
     */
    public ItemStack getItemStack(int index)
    {
        return contents.stream().filter(i -> i.index().equals(index)).map(i -> i.itemStackTemplate().create()).findFirst().orElse(ItemStack.EMPTY);
    }

    @Override
    public ItemContents buildWithItemStacks(List<ItemStack> itemStacks)
    {
        return getBuilder().setItemStackTemplatesFromItemStack(itemStacks).build();
    }

    public static Builder getBuilder()
    {
        return new Builder();
    }

    public static class Builder
    {
        private final List<ItemStackTemplateWithIndex> itemStackTemplates = new ArrayList<>();

        public Builder setItemStackTemplatesFromItemStack(List<ItemStack> itemStacks)
        {
            int i = 0;
            for (ItemStack itemStack : itemStacks)
            {
                if (!itemStack.isEmpty())
                {
                    this.addItemStackTemplate(i, itemStack);
                }
                i++;
            }
            return this;
        }

        public void addItemStackTemplate(int index, ItemStack itemStack)
        {
            this.addItemStackTemplate(index, ItemStackTemplate.fromNonEmptyStack(itemStack));
        }

        public void addItemStackTemplate(int index, ItemStackTemplate template)
        {
            this.addOrReplace(index, template);
        }

        private void addOrReplace(int index, ItemStackTemplate template)
        {
            Optional<ItemStackTemplateWithIndex> o = itemStackTemplates.stream().filter(i -> i.index().equals(index)).findFirst();
            o.ifPresent(itemStackTemplates::remove);
            this.itemStackTemplates.add(new ItemStackTemplateWithIndex(index, template));
        }

        public BeerCanonContents build()
        {
            return new BeerCanonContents(this.itemStackTemplates);
        }
    }
}