package com.example.mymod;

import com.inovactio.akumalib.api.common.TemporaryBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
import xyz.pixelatedw.mineminenomi.api.protection.DefaultProtectionRules;

public class CageAbility extends Ability {

    // --8<-- [start:main]
    private TemporaryBlocks.Group cage;

    private void raise(LivingEntity user) {
        this.cage = TemporaryBlocks.open(user);
        BlockPos middle = user.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(
                middle.offset(-3, 0, -3), middle.offset(3, 3, 3))) {
            boolean side = Math.abs(pos.getX() - middle.getX()) == 3
                    || Math.abs(pos.getZ() - middle.getZ()) == 3;
            if (side) {
                this.cage.place(user, pos.immutable(), Blocks.IRON_BARS.defaultBlockState(),
                        DefaultProtectionRules.AIR_FOLIAGE);
            }
        }
    }

    private void end(LivingEntity user) {
        if (this.cage != null) {
            this.cage.remove();
            this.cage = null;
        }
    }
    // --8<-- [end:main]

    private final ContinuousComponent continuous = new ContinuousComponent(this)
            .addStartEvent((user, ability) -> this.raise(user))
            .addEndEvent((user, ability) -> this.end(user));

    public CageAbility(AbilityCore<CageAbility> core) {
        super(core);
        this.addComponents(this.continuous);
        this.addUseEvent((user, ability) -> this.continuous.triggerContinuity(user, 200.0F));
    }
}
