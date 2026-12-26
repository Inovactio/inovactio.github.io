package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ProduceItemAbility;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class SpareBoneAbility extends ProduceItemAbility {

    public SpareBoneAbility(AbilityCore<SpareBoneAbility> core) {
        super(core);
        this.cooldown = 10.0F;
    }

    @Override
    protected ItemStack getProducedItem(LivingEntity user) {
        return new ItemStack(Items.BONE);
    }

    @Override
    protected SoundEvent getProduceSound() {
        return SoundEvents.BONE_BLOCK_BREAK;
    }
}
// --8<-- [end:main]
