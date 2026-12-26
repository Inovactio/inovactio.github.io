package com.example.mymod;

import com.inovactio.akumalib.util.AkumaMotion;
import com.inovactio.akumalib.util.PullProfile;
import net.minecraft.world.entity.LivingEntity;

public class PullExamples {

    // --8<-- [start:pull]
    private static final PullProfile REEL = PullProfile.builder()
            .base(0.9).perBlock(0.05).max(3.4)    // blocks a tick: faster from afar, up to 3.4
            .lift(0.35)                           // a little hop
            .build();

    static void reelIn(LivingEntity user, LivingEntity target) {
        AkumaMotion.pullToward(target, user.position(), REEL);
    }
    // --8<-- [end:pull]

    static void push(LivingEntity user, LivingEntity target) {
        // --8<-- [start:push]
        AkumaMotion.shoveAlong(target, user.getLookAngle(), 1.2, 0.4);    // where the user looks
        AkumaMotion.shoveAway(user, target, 0.8, 0.35);                   // away from the user
        AkumaMotion.nudgeAlong(target, user.getLookAngle(), 0.6, 0.3);    // added to its own motion
        // --8<-- [end:push]
    }
}
