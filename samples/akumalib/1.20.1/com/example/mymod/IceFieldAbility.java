package com.example.mymod;

import com.inovactio.akumalib.api.abilities.SpreadingBlockAbility;
import com.inovactio.akumalib.util.AkumaAim;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class IceFieldAbility extends SpreadingBlockAbility {

    public IceFieldAbility(AbilityCore<IceFieldAbility> core) {
        super(core);
        this.maxRadius = 20;       // blocks
        this.chargeTime = 100;
        this.zoneTime = 400;
        this.blocksPerTick = 30;
    }

    @Override
    protected BlockState getSpreadBlock() {
        return Blocks.PACKED_ICE.defaultBlockState();
    }

    @Override
    protected void applyEffectToLivingEntityInZone(LivingEntity owner, LivingEntity target,
                                                   int elapsedTicks) {
        if (AkumaAim.mayFight(owner, target, this.getCore())) {
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
        }
    }

    /** Each tick while the zone is open. */
    @Override
    protected void onSpreadTick(LivingEntity owner, int elapsedTicks) {
    }
}
// --8<-- [end:main]
