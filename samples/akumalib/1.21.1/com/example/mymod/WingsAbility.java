package com.example.mymod;

import com.inovactio.akumalib.api.abilities.TwoFormFlightAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class WingsAbility extends TwoFormFlightAbility {

    // the form's ability, the form, then: sprint speed, cruise speed, how fast it gets there
    private static final Form BEAST = new Form(MyPoints.BEAST, MyMorphs.BEAST,
            0.74F, 0.50F, 0.0052F, 0.0035F);
    private static final Form HYBRID = new Form(MyPoints.HYBRID, MyMorphs.HYBRID,
            0.60F, 0.41F, 0.0042F, 0.0028F);

    public WingsAbility(AbilityCore<WingsAbility> core) {
        super(core, 96, BEAST, HYBRID);    // 96 blocks above the ground at most
    }
}
// --8<-- [end:main]
