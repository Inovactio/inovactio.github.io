package com.example.mymod;

import net.minecraft.world.entity.player.Player;

public class DecoyExamples {

    static void leave(Player player) {
        // --8<-- [start:leave]
        SporeCopy copy = MyEntities.SPORE_COPY.get().create(player.level());
        copy.standFor(player, player.position(), player.getYRot(), 200);    // for 10 seconds
        player.level().addFreshEntity(copy);
        // --8<-- [end:leave]
    }
}
