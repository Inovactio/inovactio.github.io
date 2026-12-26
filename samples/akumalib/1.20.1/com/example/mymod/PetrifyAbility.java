package com.example.mymod;

import com.inovactio.akumalib.api.abilities.BlockUseAbility;
import com.inovactio.akumalib.util.AkumaProtection;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class PetrifyAbility extends BlockUseAbility {

    public PetrifyAbility(AbilityCore<PetrifyAbility> core) {
        super(core);
    }

    /** For each block the user clicks. */
    @Override
    public boolean onBlockUsed(LivingEntity user, BlockPos pos, Level level) {
        return AkumaProtection.canAlterBlocksAt(user, pos)
                && level.setBlock(pos, Blocks.STONE.defaultBlockState(), 3);
    }

    @Override public int getUseLimit() { return 3; }    // three blocks, then it ends
    @Override public float getPunchCooldown() { return 100.0F; }
    @Override public Predicate<LivingEntity> canActivate() { return user -> true; }
    @Override public boolean GetAllowBlockActivation() { return false; }
}
// --8<-- [end:main]
