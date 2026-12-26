package com.example.mymod;

import com.inovactio.akumalib.api.entities.NpcCurios;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import xyz.pixelatedw.mineminenomi.init.ModItems;

public class CigarExample {

    static void smoke(LivingEntity npc) {
        // --8<-- [start:main]
        NpcCurios.wear(npc, "face", new ItemStack(ModItems.CIGAR.get()));
        // --8<-- [end:main]
    }
}
