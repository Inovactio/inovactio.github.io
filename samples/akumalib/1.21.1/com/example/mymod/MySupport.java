package com.example.mymod;

import java.util.List;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

// --8<-- [start:main]
/** What the other examples lean on, and the pages do not show. */
public class MySupport {

    static boolean hasFruit(LivingEntity entity) { return true; }
    static List<ItemStack> lastToldBy(Player player) { return List.of(); }
}
// --8<-- [end:main]
