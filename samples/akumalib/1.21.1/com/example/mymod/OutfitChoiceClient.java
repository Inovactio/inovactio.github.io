package com.example.mymod;

import com.inovactio.akumalib.client.ChoiceScreen;

public class OutfitChoiceClient {

    static void register() {
        // --8<-- [start:dresser]
        // in your client setup: put the look on, and give back what takes it off
        ChoiceScreen.dresser(OutfitChoice.SCREEN, (player, index) -> {
            OutfitChoice.Outfit before = OutfitChoice.worn(player);
            OutfitChoice.wear(player, OutfitChoice.Outfit.values()[index]);
            return () -> OutfitChoice.wear(player, before);
        });
        // --8<-- [end:dresser]
    }
}
