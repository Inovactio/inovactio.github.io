package com.example.mymod;

import com.inovactio.akumalib.init.AkumaParticles;
import com.inovactio.akumalib.util.ParticleBursts;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.particles.data.SimpleParticleData;

public class ParticleExamples {

    static void drops(ServerLevel level, Vec3 at) {
        // --8<-- [start:drops]
        SimpleParticleData blood = new SimpleParticleData(AkumaParticles.DROP.get());
        blood.setColor(0.9F, 0.15F, 0.15F).setSize(1.2F).setLife(12).setMotion(0.0, -0.1, 0.0);
        blood.setAnimationSpeed(3);    // its 4 images, once: the life divided by 4
        level.sendParticles(blood, at.x, at.y, at.z, 6, 0.2, 0.2, 0.2, 0.0);
        // --8<-- [end:drops]
    }

    static void bursts(ServerLevel level, LivingEntity user, IAbility ability, Vec3 at) {
        // --8<-- [start:bursts]
        // 20 puffs thrown out all round, in their own drawing
        ParticleBursts.burst(
                level, AkumaParticles.PUFF, at.x, at.y, at.z, 20, 0.3, 0.3, 0.3, 0.2);

        // one single particle, its motion and its colour, bigger for a giant
        // to the side, ahead, up: as on a man
        Vec3 fist = ParticleBursts.onBody(user, 0.4, 0.8, 1.2);
        ParticleBursts.one(
                level, user, ability, AkumaParticles.GLINT, fist, user.getLookAngle().scale(0.2),
                1.0F, 12, new float[] {1.0F, 0.9F, 0.4F});
        // --8<-- [end:bursts]
    }
}
