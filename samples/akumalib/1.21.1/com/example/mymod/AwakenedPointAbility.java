package com.example.mymod;

import com.inovactio.akumalib.api.abilities.AwakenZoanAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

// --8<-- [start:main]
public class AwakenedPointAbility extends AwakenZoanAbility {

    public AwakenedPointAbility(AbilityCore<AwakenedPointAbility> core) {
        super(core);
    }

    @Override
    public MorphInfo getTransformation() {
        return MyMorphs.BEAST.get();
    }
}
// --8<-- [end:main]
