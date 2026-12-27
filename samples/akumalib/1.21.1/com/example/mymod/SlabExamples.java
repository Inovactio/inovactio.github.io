package com.example.mymod;

import com.inovactio.akumalib.api.entities.MovedGround;
import com.inovactio.akumalib.api.entities.TornColumns;
import com.inovactio.akumalib.api.entities.TornGroundEntity;
import com.inovactio.akumalib.util.AkumaTickQueue;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class SlabExamples {

    private static final int HALF = 4;
    private TornColumns ground;

    // --8<-- [start:columns]
    /** A disc, three blocks deep: the columns of each layer, from the surface down. */
    static List<List<TornColumns.Column>> disc() {
        List<TornColumns.Column> layer = new ArrayList<>();
        for (int x = -HALF; x <= HALF; x++) {
            for (int z = -HALF; z <= HALF; z++) {
                if (x * x + z * z <= HALF * HALF) {
                    layer.add(new TornColumns.Column(x, z));
                }
            }
        }
        return List.of(layer, layer, layer);
    }

    /** At the press: nothing moves yet. `middle` is the ground, not the air over it. */
    boolean read(ServerLevel level, BlockPos middle) {
        // 2: a column 2 blocks higher or lower than the middle is still taken
        this.ground = TornColumns.read(level, middle, disc(), 2,
                (pos, state) -> state.getDestroySpeed(level, pos) <= 2.0F);
        return this.ground.size() >= 20;    // or tell the user why nothing happens
    }

    /** Then every tick, until it answers true: 400 blocks at a time. */
    boolean cut(LivingEntity user) {
        return this.ground.cut(user, 400);
    }

    TornGroundEntity mass(ServerLevel level, LivingEntity user) {
        return new TornGroundEntity(
                level, user, this.ground.pieces(), HALF, this.ground.high(),
                this.ground.bottom());
    }

    /** At the end, every tick until it answers true: the ground comes back. */
    boolean giveBack() {
        return this.ground.close();
    }
    // --8<-- [end:columns]

    // --8<-- [start:slab]
    /** As the last blocks come out. It rises onto his hands, with whoever stands on it. */
    TornGroundEntity lift(ServerLevel level, LivingEntity user) {
        TornGroundEntity slab = new TornGroundEntity(level, user, this.ground.pieces(), HALF,
                this.ground.high())
                .blow(MyAbilities.CLAW_STRIKE, 30.0F, 8.0D)
                .resting(1.07D)
                .lifted(this.ground.bottom(), 14, this.ground.standing());
        level.addFreshEntity(slab);
        return slab;
    }

    /** The second press: he swings it for 6 ticks, then it falls for 15. */
    void smash(TornGroundEntity slab, Vec3 onTheGround) {
        slab.swing(6);
        AkumaTickQueue.runIn(6, () -> slab.smashAt(onTheGround, 15));
    }
    // --8<-- [end:slab]

    // --8<-- [start:moved]
    /** The ground is swallowed here. Then `cut` it, every tick, as above. */
    boolean swallow(ServerLevel level, LivingEntity user, BlockPos middle) {
        if (!MovedGround.allowed(user, middle)) {
            // griefing is off, or the place is protected: do it without blocks
            return false;
        }
        this.ground = TornColumns.read(level, middle, disc(), 2,
                (pos, state) -> MovedGround.isLoose(level, pos, state));
        return true;
    }

    /** Once it is all cut: it comes down 10 blocks further, for good. */
    void spitOut(LivingEntity user) {
        // from where each block falls: not over its own hole. `null` sends it home
        MovedGround.land(user, this.ground, from -> from.offset(10, 12, 0));
    }
    // --8<-- [end:moved]
}
