package com.example.mymod;

import com.inovactio.akumalib.api.abilities.SquadAbility;
import com.inovactio.akumalib.util.SummonedAllies;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class ClaySquadAbility extends SquadAbility<ClaySoldier> {

    public static Supplier<AbilityCore<ClaySquadAbility>> CORE;

    // --8<-- [start:main]
    public ClaySquadAbility(AbilityCore<ClaySquadAbility> core) {
        // 3 soldiers; one that breaks is back after 200 ticks; a cooldown of 600;
        // one that strays 64 blocks away is lost; they rise 2.5 blocks before the user
        super(core, ClaySoldier.class, 3, 200, 600.0F, 64.0D, 2.5D);
    }

    @Override
    protected ClaySoldier create(ServerLevel level) {
        return MyEntities.CLAY_SOLDIER.get().create(level);
    }

    /** `place`: 0, 1 or 2 here. */
    @Override
    protected void form(ClaySoldier soldier, LivingEntity owner, Vec3 foot, int place) {
        soldier.setOwnerUUID(owner.getUUID());
        soldier.setTame(true, false);
        soldier.setPos(foot);
        SummonedAllies.prepare(soldier);
    }

    @Override
    protected void dismiss(ClaySoldier soldier) {
        SummonedAllies.leave(soldier);
    }

    /** The ground one would stand on near `at`, or `NaN` for nowhere. */
    @Override
    protected double groundAt(ServerLevel level, Vec3 at) {
        BlockPos near = BlockPos.containing(at);
        for (int y = 3; y >= -4; y--) {
            BlockPos foot = near.above(y);
            BlockPos floor = foot.below();
            if (level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP)
                    && level.getBlockState(foot).getCollisionShape(level, foot).isEmpty()) {
                return foot.getY();
            }
        }
        return Double.NaN;
    }
    // --8<-- [end:main]
}
