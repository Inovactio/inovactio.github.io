package com.example.mymod;

import com.inovactio.akumalib.api.abilities.BlockWaveAbility;
import com.inovactio.akumalib.util.AkumaProtection;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;

// --8<-- [start:main]
public class SandWaveAbility extends BlockWaveAbility {

    private final ContinuousComponent continuousComponent = new ContinuousComponent(this)
            .addStartEvent(this::onStart)
            .addTickEvent(this::onTick)
            .addEndEvent(this::onEnd);

    public SandWaveAbility(AbilityCore<SandWaveAbility> core) {
        super(core);
        this.waveRadius = 40;
        this.followTerrain = true;    // hills and valleys too
        this.crustDepth = 3;
        this.blocksPerTick = 2000;
        this.addComponents(this.continuousComponent);
        this.addUseEvent((user, ability) -> this.continuousComponent.triggerContinuity(user));
    }

    @Override
    protected boolean canAffectBlock(LivingEntity user, BlockPos pos, BlockState state) {
        return state.is(BlockTags.DIRT) && AkumaProtection.canAlterBlocksAt(user, pos);
    }

    @Override
    protected void processBlock(LivingEntity user, BlockPos pos, BlockState state) {
        user.level().setBlock(pos, Blocks.SAND.defaultBlockState(), SET_BLOCK_FLAGS);
    }

    private void onStart(LivingEntity user, IAbility ability) {
        if (!user.level().isClientSide()) {
            this.prepareWave(user, user.blockPosition());
        }
    }

    private void onTick(LivingEntity user, IAbility ability) {
        if (user.level().isClientSide()) return;
        if (this.isWaveDone()) {
            this.continuousComponent.stopContinuity(user);
        } else {
            this.tickWave(user);
        }
    }

    private void onEnd(LivingEntity user, IAbility ability) {
        if (this.isWaveActive()) this.stopWave(user);
        this.cooldownComponent.startCooldown(user, 400.0F);
    }
}
// --8<-- [end:main]
