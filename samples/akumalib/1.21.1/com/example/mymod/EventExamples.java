package com.example.mymod;

import com.inovactio.akumalib.api.events.world.AkumaWorldEvents;
import com.inovactio.akumalib.api.events.world.Whereabouts;
import com.inovactio.akumalib.api.events.world.WorldEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class EventExamples {

    static void register() {
        // --8<-- [start:register]
        // once, in the common setup
        AkumaWorldEvents.register(FallenStarEvent.INSTANCE);
        // --8<-- [end:register]
    }

    static Component where(Player player, WorldEvent event) {
        // --8<-- [start:where]
        double x = event.pos().getX() - player.getX();
        double z = event.pos().getZ() - player.getZ();
        // "north-east" in the language of the player, then 400
        return Component.translatable("mymod.star.where",
                Whereabouts.wind(Whereabouts.way(x, z)),
                Whereabouts.about(Math.sqrt(x * x + z * z)));
        // --8<-- [end:where]
    }

    static void sailor(Entity sailor, int eventId) {
        // --8<-- [start:ended]
        // in the tick of what the event put down. Its number is saved with it
        if (AkumaWorldEvents.hasEnded(sailor, eventId)) {
            sailor.discard();
        }
        // --8<-- [end:ended]
    }
}
