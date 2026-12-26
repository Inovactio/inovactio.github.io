package com.example.mymod;

import com.inovactio.akumalib.api.abilities.AmplificationBus;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.MorphAbility;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

public class GreatFormAbility extends MorphAbility {

    // --8<-- [start:push]
    public GreatFormAbility(AbilityCore<GreatFormAbility> core) {
        super(core);
        this.continuousComponent
                .addStartEvent((entity, ability) -> amplify(entity, true))
                .addEndEvent((entity, ability) -> amplify(entity, false));
    }

    private static void amplify(LivingEntity entity, boolean on) {
        // and the others, one after the other
        AmplificationBus.push(entity, on, ThrowAbility.INSTANCE);
    }
    // --8<-- [end:push]

    @Override
    public MorphInfo getTransformation() {
        return MyMorphs.BEAST.get();
    }
}
