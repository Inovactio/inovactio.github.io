package com.example.mymod;

import com.inovactio.akumalib.api.abilities.CraftingAbility;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class ForgeAbility extends CraftingAbility {

    public ForgeAbility(AbilityCore<ForgeAbility> core) {
        super(core);
        this.cooldown = 40.0F;
        this.chargeable = true;     // made at the end of a cast
        this.chargeTime = 60.0F;
    }

    @Override
    protected boolean isCraftable(LivingEntity user) {
        return user instanceof Player player
                && player.getInventory().countItem(Items.IRON_INGOT) >= 3;
    }

    /** Spelled with two m. */
    @Override
    protected boolean consummeMaterials(LivingEntity user) {
        return user instanceof Player player
                && player.getInventory().clearOrCountMatchingItems(
                        stack -> stack.is(Items.IRON_INGOT),
                        3, player.inventoryMenu.getCraftSlots()) == 3;
    }

    @Override
    protected void craftItem(LivingEntity user) {
        ItemStack bucket = new ItemStack(Items.BUCKET);
        if (user instanceof Player player && !player.getInventory().add(bucket)) {
            player.drop(bucket, false);
        }
    }
}
// --8<-- [end:main]
