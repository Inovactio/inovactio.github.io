package com.example.mymod;

import com.inovactio.akumalib.api.morph.FormSizes;
import com.inovactio.akumalib.util.KeptForms;

public class GrowingHybrid {

    static void declare() {
        // --8<-- [start:hybrid]
        FormSizes.declareHybrid(MyMorphs.HYBRID.getId(), 2.5F);
        // its blows and health stay as written
        KeptForms.keep(form -> form == MyMorphs.HYBRID.get());
        // --8<-- [end:hybrid]
    }
}
