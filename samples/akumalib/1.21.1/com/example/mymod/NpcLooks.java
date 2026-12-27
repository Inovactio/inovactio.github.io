package com.example.mymod;

import com.inovactio.akumalib.api.entities.looks.AkumaLooks;
import com.inovactio.akumalib.api.entities.looks.LookSet;
import net.minecraft.resources.ResourceLocation;

public class NpcLooks {

    // --8<-- [start:set]
    /** Four men for one woman, each with his own face, hair and clothes. */
    public static final LookSet GUARD = LookSet.builder(
                    ResourceLocation.fromNamespaceAndPath("mymod", "guard"))
            .weight(4)
            .slot("body", AkumaLooks.BODY)
            .slot("face", AkumaLooks.MEN_FACES)
            .slot("iris", AkumaLooks.IRIS)
            .slot("outfit", AkumaLooks.OUTFITS)
            .slot("beard", AkumaLooks.BEARDS)
            .slot("hair", AkumaLooks.MEN_HAIR)
            .colours("skin", 0.04F, AkumaLooks.SKIN_TONES, AkumaLooks.SKIN_WEIGHTS)
            .colours("hair", 0.04F, AkumaLooks.HAIR_COLOURS, AkumaLooks.HAIR_WEIGHTS)
            .colours("iris", 0.0F, AkumaLooks.IRIS_COLOURS, AkumaLooks.IRIS_WEIGHTS)
            .colourSets(0.03F, new String[] {"cloth", "trim", "gear"},
                    AkumaLooks.VILLAGER_CLOTHES)
            .kind("woman", 1, woman -> woman
                    .slot("face", AkumaLooks.WOMAN_FACES)
                    .slot("beard")    // none
                    .slot("hair", AkumaLooks.WOMEN_HAIR))
            .build();
    // --8<-- [end:set]
}
