package com.example.mymod;

import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.AkumaRoom;
import com.inovactio.akumalib.util.RandomTeleportHelper;
import com.inovactio.akumalib.util.Shots;
import com.inovactio.akumalib.util.ThrownBodies;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BodyExamples {

    static void teleport(ServerLevel level, LivingEntity target) {
        // --8<-- [start:teleport]
        RandomTeleportHelper.findAndTeleportAsync(level, target,
                200, 800,    // between 200 and 800 blocks away
                8,           // 8 places tried
                target.getX(), target.getZ(),
                1,           // one block over the ground
                () -> { });  // when it is over, done or not
        // --8<-- [end:teleport]
    }

    static void hurl(LivingEntity user, LivingEntity body, DamageSource source) {
        // --8<-- [start:thrown]
        // a little upwards: a body that slides on the ground is braked at once
        body.setDeltaMovement(user.getLookAngle().scale(1.8D).add(0.0D, 0.4D, 0.0D));
        body.hurtMarked = true;
        // for 30 ticks: if he is stopped at full speed, it hurts
        ThrownBodies.track(body, 30,
                impact -> AkumaAbilityHelper.hurtBurst(impact.body(), source, 6.0F));
        // --8<-- [end:thrown]
    }

    static void room(Level level, LivingEntity body, Vec3 wanted) {
        // --8<-- [start:room]
        // there, or the nearest place within 3 blocks where he is in no wall
        Vec3 free = AkumaRoom.nearest(level, body, wanted, 3);
        if (AkumaRoom.fits(level, body, free)) {
            body.teleportTo(free.x, free.y, free.z);
        }
        // --8<-- [end:room]
    }

    static void shot(LivingEntity user, Projectile shot) {
        // --8<-- [start:shot]
        // an enemy's, and still flying
        if (Shots.hostile(user, shot)) {
            Shots.turnBack(shot, user);
        }
        // --8<-- [end:shot]
    }
}
