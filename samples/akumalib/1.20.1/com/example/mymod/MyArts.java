package com.example.mymod;

import com.inovactio.akumalib.api.arts.Art;
import com.inovactio.akumalib.api.arts.ArtTeachers;
import com.inovactio.akumalib.api.arts.Arts;
import com.inovactio.akumalib.api.races.AkumaRaces;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BiomeTags;
import xyz.pixelatedw.mineminenomi.init.ModRaces;

public class MyArts {

    // --8<-- [start:main]
    public static final Art KARATE = Arts.register(
            Art.builder(new ResourceLocation("mymod", "karate"))
                    // who knows it by birth. Leave it out if everybody must learn it
                    .born(body -> AkumaRaces.is(body, ModRaces.FISHMAN.get()))
                    .teachable(MyAbilities.CLAW_STRIKE)
                    .minDoriki(1000).belly(5000)
                    .trial(KarateTrial.ID)
                    // this one opens after 100 uses of the first
                    .mastery(MyAbilities.PETRIFY, 100, MyAbilities.CLAW_STRIKE)
                    .build());
    // --8<-- [end:main]

    static void visit() {
        // --8<-- [start:visit]
        // once, in the common setup: he comes to the beaches
        // every 30 seconds, 1 chance in 4, with no other master within 96 blocks
        ArtTeachers.visit(KarateMaster.TYPE, ArtTeachers.inBiome(BiomeTags.IS_BEACH), 0.25F, 96);
        // --8<-- [end:visit]
    }

    static void ask(ServerPlayer player) {
        // --8<-- [start:ask]
        boolean knows = Arts.knows(player, KARATE);    // born to it, or taught
        Arts.teach(player, KARATE);                    // without a trial
        int uses = Arts.uses(player, MyAbilities.CLAW_STRIKE.get());
        // --8<-- [end:ask]
    }
}
