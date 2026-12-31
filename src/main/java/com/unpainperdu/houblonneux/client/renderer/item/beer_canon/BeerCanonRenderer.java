package com.unpainperdu.houblonneux.client.renderer.item.beer_canon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonContents;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonModifier;
import com.unpainperdu.houblonneux.level.world.item.BeerCanonItem;
import com.unpainperdu.houblonneux.register.ModDataComponentRegister;
import com.unpainperdu.houblonneux.register.item.ModItemRegister;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.function.Consumer;

public record BeerCanonRenderer() implements SpecialModelRenderer<BeerCanonContents>
{
    @Override
    public @Nullable BeerCanonContents extractArgument(ItemStack stack)
    {
        return stack.get(ModDataComponentRegister.BEER_CANON_CONTENTS);
    }

    @Override
    public void submit(@Nullable BeerCanonContents argument, PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor)
    {
        ModelManager modelManager = Minecraft.getInstance().getModelManager();
        displayCanon(modelManager, argument, poseStack, collector, lightCoords, overlayCoords, hasFoil, outlineColor);
        //TODO handle bottle display
    }

    private void displayCanon(ModelManager modelManager, @Nullable BeerCanonContents argument, PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor)
    {
        Map<BeerCanonModifier.Part, ItemStack> part = new HashMap<>(4);
        //default entry
        ItemStack defaultGrip = ModItemRegister.DEFAULT_GRIP.get().getDefaultInstance();
        ItemStack defaultBarrel = ModItemRegister.DEFAULT_BARREL.get().getDefaultInstance();
        ItemStack defaultInjector = ModItemRegister.DEFAULT_INJECTOR.get().getDefaultInstance();
        ItemStack defaultPressurizer = ModItemRegister.DEFAULT_PRESSURIZER.get().getDefaultInstance();
        part.put(BeerCanonModifier.Part.GRIP, defaultGrip);
        part.put(BeerCanonModifier.Part.BARREL, defaultBarrel);
        part.put(BeerCanonModifier.Part.INJECTOR, defaultInjector);
        part.put(BeerCanonModifier.Part.PRESSURIZER, defaultPressurizer);

        if (argument != null && argument.getAllItemStack().stream().anyMatch(i -> !i.isEmpty()))
        {
            this.changePartWithInventoryParts(argument, part);
        }

        List<List<BakedQuad>> quadListList = new ArrayList<>();
        ItemModelResolver resolver = new ItemModelResolver(modelManager);
        part.forEach((_, stack) ->
        {
            ItemStackRenderState itemState = new ItemStackRenderState();
            resolver.appendItemLayers(itemState,
                    stack,
                    ItemDisplayContext.NONE,
                    Minecraft.getInstance().level,
                    null,
                    0
            );
            Arrays.stream(itemState.layers).forEach(l -> quadListList.add(l.prepareQuadList())); // itemState.layers got with access transformer
        });

        collector.submitItem(
                poseStack,
                ItemDisplayContext.NONE,
                lightCoords,
                overlayCoords,
                outlineColor,
                new int[]{},
                quadListList.stream().flatMap(List::stream).toList(),
                ItemStackRenderState.FoilType.NONE
        );
    }

    private void changePartWithInventoryParts(BeerCanonContents argument, Map<BeerCanonModifier.Part, ItemStack> part)
    {
        ItemStack barrel = argument.getItemStack(BeerCanonItem.BARREL_UPGRADE_SLOT);
        ItemStack injector = argument.getItemStack(BeerCanonItem.INJECTOR_UPGRADE_SLOT);
        ItemStack pressurizer = argument.getItemStack(BeerCanonItem.PRESSURIZER_UPGRADE_SLOT);
        if (!barrel.isEmpty())
        {
            part.put(BeerCanonModifier.Part.BARREL, barrel);
        }
        if (!injector.isEmpty())
        {
            part.put(BeerCanonModifier.Part.INJECTOR, injector);
        }
        if (!pressurizer.isEmpty())
        {
            part.put(BeerCanonModifier.Part.PRESSURIZER, pressurizer);
        }
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output)
    {
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<BeerCanonContents>
    {
        public static final MapCodec<BeerCanonRenderer.Unbaked> MAP_CODEC = MapCodec.unit(Unbaked::new);

        @Override
        public MapCodec<? extends SpecialModelRenderer.Unbaked<BeerCanonContents>> type()
        {
            return MAP_CODEC;
        }

        @Override
        public SpecialModelRenderer<BeerCanonContents> bake(BakingContext context)
        {
            return new BeerCanonRenderer();
        }
    }
}