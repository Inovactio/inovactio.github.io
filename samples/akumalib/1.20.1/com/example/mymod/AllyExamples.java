package com.example.mymod;

import com.inovactio.akumalib.util.SummonedAllies;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

public class AllyExamples {

    // --8<-- [start:main]
    /** In your summon, on the server: once, as it appears. */
    static void born(Mob summon) {
        SummonedAllies.prepare(summon);    // its blows keep the damage you gave it
    }

    /** Every tick, with the time it has left. */
    static void tick(Mob summon, LivingEntity owner, int left) {
        if (SummonedAllies.shouldLeave(owner, left)) {
            SummonedAllies.leave(summon);
        }
    }
    // --8<-- [end:main]
}
