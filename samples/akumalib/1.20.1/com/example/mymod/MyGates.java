package com.example.mymod;

import com.inovactio.akumalib.util.MorphGates;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;

// --8<-- [start:main]
public class MyGates {

    public static final Ability.ICanUseEvent IN_BEAST =
            MorphGates.requiring(MyMorphs.BEAST);

    /** In one form or in the other. */
    public static final Ability.ICanUseEvent IN_ANY_FORM =
            MorphGates.requiring(MyMorphs.BEAST, MyMorphs.HYBRID);
}
// --8<-- [end:main]
