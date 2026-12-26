package com.example.mymod;

import com.inovactio.akumalib.api.abilities.ZoneAbility;
import com.inovactio.akumalib.api.abilities.ZoneSoundSet;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.RegistryObject;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class ZoneSounds {

    static class MySounds {
        static final RegistryObject<SoundEvent> FROST_START = MyContent.REGISTRY.registerSound("Frost Start");
        static final RegistryObject<SoundEvent> FROST_GROW = MyContent.REGISTRY.registerSound("Frost Grow");
        static final RegistryObject<SoundEvent> FROST_OPEN = MyContent.REGISTRY.registerSound("Frost Open");
        static final RegistryObject<SoundEvent> FROST_CLOSE = MyContent.REGISTRY.registerSound("Frost Close");
    }

    static class Example extends ZoneAbility {
        Example(AbilityCore<Example> core) {
            super(core);
            // --8<-- [start:sounds]
            this.setZoneSounds(ZoneSoundSet.of(MySounds.FROST_START, MySounds.FROST_GROW,
                            MySounds.FROST_OPEN, MySounds.FROST_CLOSE)
                    .pitches(1.0F, 0.8F, 1.0F, 1.0F)
                    .jitters(0.0F, 0.2F, 0.0F, 0.0F)
                    .intervalClip(3.0F));    // FROST_GROW lasts 3 seconds
            // --8<-- [end:sounds]
        }
    }
}
