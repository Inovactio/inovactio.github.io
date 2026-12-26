package com.example.mymod;

import com.inovactio.akumalib.api.races.AkumaRaces;
import com.inovactio.akumalib.client.RecolouredSkins;
import com.inovactio.akumalib.client.SkinSwaps;

/** On the client only. */
public class RaceClient {

    static void skins() {
        // --8<-- [start:main]
        // client setup: a green skin. The hair and the clothes stay as they are
        SkinSwaps.registerLiving(SkinSwaps.RACE, body ->
                AkumaRaces.is(body, MyRaces.LONGLEG.get())
                ? RecolouredSkins.tinted(body, "mymod/longleg",
                        RecolouredSkins.SkinTint.skin(0x8CBAA2))
                : null);
        // --8<-- [end:main]
    }
}
