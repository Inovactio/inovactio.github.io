package com.example.mymod;

import com.inovactio.akumalib.api.morph.ExternalMorphs;
import com.inovactio.akumalib.util.AkumaDevilFruits;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class FruitReading {

    static void read(Player player) {
        // --8<-- [start:read]
        if (AkumaDevilFruits.isZoan(player) && AkumaDevilFruits.isMorphed(player)) {
            // the player ate a Zoan and is transformed right now
        }
        AkumaDevilFruits.resetCooldowns(player);    // every equipped ability is ready again
        // --8<-- [end:read]
    }

    static boolean isToy(Player player) { return false; }

    static void curse(LivingEntity target) {
        // --8<-- [start:set]
        // server side: the body changes for everyone who sees it, false takes the form off
        ExternalMorphs.set(target, MyMorphs.HYBRID.get(), true);
        // --8<-- [end:set]
    }

    static void keep() {
        // --8<-- [start:keep]
        ExternalMorphs.keep(MyMorphs.HYBRID, player -> isToy(player));
        // --8<-- [end:keep]
    }
}
