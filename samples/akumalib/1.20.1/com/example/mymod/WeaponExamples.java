package com.example.mymod;

import com.inovactio.akumalib.api.abilities.weapons.WeaponTechniques;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Mob;

public class WeaponExamples {

    static void arm(Mob npc, RandomSource random) {
        // --8<-- [start:arm]
        // two baton techniques drawn at random
        WeaponTechniques.draw(npc, WeaponTechniques.Weapon.BATON, 2, random, false);
        // or the four of the spear, with a player's cooldowns, for a boss
        WeaponTechniques.giveAll(npc, WeaponTechniques.Weapon.SPEAR, true);
        // --8<-- [end:arm]
    }
}
