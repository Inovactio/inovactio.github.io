package com.example.mymod;

import com.inovactio.akumalib.api.abilities.OceanAbility;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class FloodAbility extends OceanAbility {

    public FloodAbility(AbilityCore<FloodAbility> core) {
        super(core);
    }

    @Override protected Block getOceanBlock(LivingEntity user) { return Blocks.WATER; }
    @Override protected SoundEvent getChargeEndSound() { return SoundEvents.GENERIC_SPLASH; }
    @Override protected int getRadius() { return 12; }
    @Override protected float getChargeTime() { return 40.0F; }
    @Override protected int getCooldown() { return 600; }
}
// --8<-- [end:main]
