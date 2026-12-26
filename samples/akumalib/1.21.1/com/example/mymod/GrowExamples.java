package com.example.mymod;

import com.inovactio.akumalib.api.morph.FormSizes;
import com.inovactio.akumalib.util.KeptForms;

public class GrowExamples {

    static void declare() {
        // --8<-- [start:declare]
        // in your mod's constructor. The height of its box, 2.6 blocks, divided by a man's, 1.8
        FormSizes.declare(MyMorphs.BEAST.getId(), 1.44F);
        // --8<-- [end:declare]
    }

    static void mode() {
        // --8<-- [start:mode]
        FormSizes.declare(MyMorphs.BEAST.getId(), 0.5F, FormSizes.Mode.MULTIPLY_BASE);
        // --8<-- [end:mode]
    }

    static void kept() {
        // --8<-- [start:kept]
        KeptForms.keep(form -> form == MyMorphs.BEAST.get());
        // --8<-- [end:kept]
    }
}
