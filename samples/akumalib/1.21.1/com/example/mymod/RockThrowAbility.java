package com.example.mymod;

import com.inovactio.akumalib.api.common.TemporaryBlocks;
import com.inovactio.akumalib.api.entities.TornGroundEntity;
import com.inovactio.akumalib.util.AkumaTargeting;
import com.inovactio.akumalib.util.AkumaTickQueue;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class RockThrowAbility extends Ability {

    public static Supplier<AbilityCore<RockThrowAbility>> CORE;

    // --8<-- [start:main]
    private TornGroundEntity rock;

    /** The first press: the rock is over his head. */
    private void lift(ServerLevel level, LivingEntity user) {
        TemporaryBlocks.Group hole = TemporaryBlocks.open(user);
        // 3 blocks ahead, at the height of his feet
        BlockPos top = BlockPos.containing(
                user.position().add(user.getLookAngle().multiply(3.0D, 0.0D, 3.0D)));
        // 3 blocks wide (1 on each side of the middle), 3 deep, nothing harder than stone
        List<TornGroundEntity.Piece> pieces =
                TornGroundEntity.tear(level, user, hole, top, 1, 3,
                (pos, state) -> state.getDestroySpeed(level, pos) <= 2.0F);
        if (pieces.isEmpty()) {
            return;    // no ground there, too hard, or the place is protected
        }
        this.rock = new TornGroundEntity(level, user, pieces, 1, 3)
                .blow(CORE, 14.0F, 3.0D)    // the ability, its damage, its radius
                .carrying(200);             // ten seconds at most
        level.addFreshEntity(this.rock);
        AkumaTickQueue.runIn(400, hole::remove);    // the ground comes back
    }

    /** The second press. */
    private void hurl(LivingEntity user) {
        Vec3 from = this.rock.position();
        Vec3 way = AkumaTargeting.aimPoint(user, 48.0D).subtract(from).normalize();
        this.rock.hurl(way.scale(1.6D));
        this.rock = null;
    }
    // --8<-- [end:main]

    public RockThrowAbility(AbilityCore<RockThrowAbility> core) {
        super(core);
        this.addUseEvent((user, ability) -> {
            if (this.rock != null && this.rock.isAlive()) {
                this.hurl(user);
            } else if (user.level() instanceof ServerLevel level) {
                this.lift(level, user);
            }
        });
    }
}
