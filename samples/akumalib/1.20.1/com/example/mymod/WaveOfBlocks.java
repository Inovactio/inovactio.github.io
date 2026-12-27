package com.example.mymod;

import com.inovactio.akumalib.api.common.TemporaryBlocks;
import com.inovactio.akumalib.util.PropagationHelper;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import xyz.pixelatedw.mineminenomi.api.protection.DefaultProtectionRules;

public class WaveOfBlocks {

    // --8<-- [start:main]
    private List<PropagationHelper.PropagationEntry> places = List.of();
    private int tick;

    /** 12 blocks around, over 30 ticks. 0.5: slow at first, then faster. */
    void start(BlockPos middle) {
        this.places = PropagationHelper.computeWithPowerEase(middle, 12, 30, 0.5D);
        this.tick = 0;
    }

    /** Every tick. */
    void tick(LivingEntity user, TemporaryBlocks.Group group) {
        this.tick++;
        for (PropagationHelper.PropagationEntry place : this.places) {
            if (place.tickToApply == this.tick) {
                group.swap(user, place.pos, Blocks.PACKED_ICE.defaultBlockState(),
                        DefaultProtectionRules.CORE_FOLIAGE);
            }
        }
    }
    // --8<-- [end:main]
}
