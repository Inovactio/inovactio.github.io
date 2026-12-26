package com.example.mymod;

import com.inovactio.akumalib.api.secondfruit.SecondFruits;
import java.util.Optional;
import net.minecraft.world.entity.player.Player;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;

public class SecondFruitExamples {

    static boolean hasModule(Player player) { return true; }

    static void register() {
        // --8<-- [start:holder]
        SecondFruits.registerHolder(player -> hasModule(player));
        // --8<-- [end:holder]
    }

    static void use(Player player, AbilityCore<?> core) {
        // --8<-- [start:use]
        Optional<AkumaNoMiItem> second = SecondFruits.of(player);

        // true for an ability the player only has through the second fruit
        boolean fromSecond = SecondFruits.isSecondFruitAbility(player, core);

        // taken away. true: the world may grow this fruit again
        SecondFruits.take(player, true, "Module removed");
        // --8<-- [end:use]
    }
}
