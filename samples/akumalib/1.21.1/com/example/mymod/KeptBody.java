package com.example.mymod;

import com.inovactio.akumalib.api.races.AkumaBody;

public class KeptBody {

    static void declare() {
        // --8<-- [start:main]
        // a hybrid that is the player, with wings on: he keeps the body of his race
        AkumaBody.keptUnder(MyMorphs.HYBRID);
        // its wings take the place of the wings of a race
        AkumaBody.covers(MyMorphs.HYBRID, AkumaBody.Cover.BACK);
        // --8<-- [end:main]
    }
}
