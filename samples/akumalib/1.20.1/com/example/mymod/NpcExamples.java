package com.example.mymod;

import com.inovactio.akumalib.api.entities.NpcBack;
import com.inovactio.akumalib.api.entities.NpcNames;
import com.inovactio.akumalib.api.outfits.Outfits;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import xyz.pixelatedw.mineminenomi.init.ModArmors;

public class NpcExamples {

    static void name(Entity npc, RandomSource random) {
        // --8<-- [start:name]
        String name = NpcNames.draw("pirate", random);

        // a woman, with a "D." one time in ten
        NpcNames.draw("pirate", random, NpcNames.Options.DEFAULT.woman(true).dChance(0.1F));

        // drawn, and written over its head
        NpcNames.give(npc, "pirate", random, NpcNames.Options.DEFAULT);
        // --8<-- [end:name]
    }

    static void dress(Mob npc) {
        // --8<-- [start:back]
        npc.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ModArmors.VICE_ADMIRAL_CHEST.get()));
        // false: Curios is not installed, or this NPC has no back slot
        NpcBack.wear(npc, new ItemStack(ModArmors.MARINE_CAPTAIN_CAPE.get()));
        // --8<-- [end:back]
    }

    static void outfit(Mob npc) {
        // --8<-- [start:outfit]
        if (Outfits.once(npc, "mymod:dressed")) {
            // a pink, a little different on each
            int pink = Outfits.shifted(0xF2A7B8, npc.getRandom(), 0.035F, 0.12F);
            Outfits.wear(npc, MyOutfits.SHIRT.get(), pink);
        }
        // --8<-- [end:outfit]
    }
}
