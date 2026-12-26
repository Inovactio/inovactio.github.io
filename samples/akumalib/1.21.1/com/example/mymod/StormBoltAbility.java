package com.example.mymod;

import com.inovactio.akumalib.util.GreyedSlots;
import com.inovactio.akumalib.util.TechniqueClouds;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.util.Result;

public class StormBoltAbility extends Ability {

    static final Component NEEDS_STORM = Component.translatable("ability.mymod.needs_storm");

    static boolean isLit(LivingEntity entity) { return true; }

    // --8<-- [start:grey]
    public StormBoltAbility(AbilityCore<StormBoltAbility> core) {
        super(core);
        Ability.ICanUseEvent storm = (entity, ability) ->
                TechniqueClouds.rainOrCloudNear(entity, ability, 24.0)
                        ? Result.success() : Result.fail(NEEDS_STORM);
        this.addCanUseCheck(storm);
        GreyedSlots.unless(this, storm);
    }
    // --8<-- [end:grey]

    void silent() {
        // --8<-- [start:silent]
        GreyedSlots.silentlyUnless(this,
                (entity, ability) -> isLit(entity) ? Result.success() : Result.fail(null));
        // --8<-- [end:silent]
    }
}
