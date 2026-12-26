package com.example.mymod;

import com.inovactio.akumalib.api.abilities.LogiaBodyAbility;
import net.minecraft.resources.ResourceLocation;
import xyz.pixelatedw.mineminenomi.abilities.SourceImmunityAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.init.ModParticleEffects;

// --8<-- [start:main]
public class FireBodyAbility extends LogiaBodyAbility {

    public static final ResourceLocation MATTER =
            ResourceLocation.fromNamespaceAndPath("mymod", "fire");

    public FireBodyAbility(AbilityCore<FireBodyAbility> core) {
        super(core, SourceImmunityAbility.FIRE_IMMUNITY,
                ModParticleEffects.MERA_LOGIA, MATTER);
    }
}
// --8<-- [end:main]
