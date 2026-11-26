package com.unpainperdu.houblonneux.client.renderer.item.beer_canon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import com.unpainperdu.houblonneux.client.ModStandaloneModelRegister;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonContents;
import com.unpainperdu.houblonneux.level.world.item.BeerCanonItem;
import com.unpainperdu.houblonneux.register.ModDataComponentRegister;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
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
        Map<Part, BlockStateModelPart> part = new HashMap<>(4);
        //default entry
        BlockStateModelPart defaultGrip = modelManager.getStandaloneModel(ModStandaloneModelRegister.BASE_GRIP_MODEL);
        BlockStateModelPart defaultBarrel = modelManager.getStandaloneModel(ModStandaloneModelRegister.BASE_BARREL_MODEL);
        BlockStateModelPart defaultInjector = modelManager.getStandaloneModel(ModStandaloneModelRegister.BASE_INJECTOR_MODEL);
        BlockStateModelPart defaultPressurizer = modelManager.getStandaloneModel(ModStandaloneModelRegister.BASE_PRESSURIZER_MODEL);
        part.put(Part.GRIP, defaultGrip);
        part.put(Part.BARREL, defaultBarrel);
        part.put(Part.INJECTOR, defaultInjector);
        part.put(Part.PRESSURIZER, defaultPressurizer);

        if (argument != null && argument.getAllItemStack().stream().anyMatch(i -> !i.isEmpty()))
        {
            if (!argument.getItemStack(BeerCanonItem.CAPACITOR_UPGRADE_SLOT).isEmpty())
            {

            }
            if (!argument.getItemStack(BeerCanonItem.LONG_BARREL_UPGRADE_SLOT).isEmpty())
            {

            }
            if (!argument.getItemStack(BeerCanonItem.SHAKER_UPGRADE_SLOT).isEmpty())
            {

            }
            //TODO handle upgrade display

            //bottle display
            /*
            collector.submitItem(
                    poseStack,
                    ItemDisplayContext.GROUND,
                    lightCoords,
                    overlayCoords,
                    outlineColor,
                    new int[0],
                    Arrays.stream(BeerCanonItem.BOTTLE_SLOT).mapToObj(i -> modelManager.getItemModel(argument.getItemStack(i).get(DataComponents.ITEM_MODEL))),
                    ItemStackRenderState.FoilType.NONE
            );
            
             */
        }
        collector.submitBlockModel(
                poseStack,
                RenderTypes.cutoutMovingBlock(),
                part.values().stream().toList(),
                new int[]{},
                lightCoords,
                overlayCoords,
                outlineColor
        );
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

    public enum Part
    {
        GRIP,
        PRESSURIZER,
        INJECTOR,
        BARREL
    }

}