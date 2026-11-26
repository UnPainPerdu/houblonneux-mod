package com.unpainperdu.houblonneux.level.world.item;

import com.unpainperdu.houblonneux.level.menu.item.BeerCanonMenu;
import com.unpainperdu.houblonneux.level.world.component.BeerCanonContents;
import com.unpainperdu.houblonneux.level.world.container.ItemContainer;
import com.unpainperdu.houblonneux.register.ModDataComponentRegister;
import com.unpainperdu.houblonneux.register.item.ModItemRegister;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BeerCanonItem extends Item
{
    public static final int SLOT_NUMBER = 6;
    public static final int[] BOTTLE_SLOT = {0, 1, 2};
    public static final int CAPACITOR_UPGRADE_SLOT = 3;
    public static final int LONG_BARREL_UPGRADE_SLOT = 4;
    public static final int SHAKER_UPGRADE_SLOT = 5;

    public static final String MENU_KEY = "menu.title.houblonneux.beer_canon_menu";

    public BeerCanonItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand)
    {
        if (this.tryToShoot())
        {
            return InteractionResult.SUCCESS;
        }
        else if (tryToFastReload())
        {
            return InteractionResult.SUCCESS;
        }

        return super.use(level, player, hand);
    }

    public boolean tryToShoot()
    {
        return true;
    }

    public boolean tryToFastReload()
    {
        return true;
    }

    public static void tryOpenMenu(ServerPlayer serverPlayer)
    {
        ItemStack mainHandItemStack = serverPlayer.getMainHandItem();
        if (mainHandItemStack.is(ModItemRegister.BEER_CANON))
        {
            serverPlayer.openMenu(
                    new SimpleMenuProvider((containerId, playerInventory, player) -> new BeerCanonMenu(containerId, playerInventory, new ItemContainer<>(ModDataComponentRegister.BEER_CANON_CONTENTS.get(), BeerCanonContents.DEFAULT, mainHandItemStack, SLOT_NUMBER)),
                            Component.translatable(MENU_KEY))
            );
        }
    }

    public Projectile createProjectile()
    {
        return null;
    }
}