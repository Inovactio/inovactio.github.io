package com.example.mymod;

import com.inovactio.akumalib.api.entities.GroundMarkEntity;
import com.inovactio.akumalib.api.renderers.GroundLooks;
import com.inovactio.akumalib.util.AkumaSize;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class MarkExamples {

    private static final ResourceLocation MARK =
            ResourceLocation.fromNamespaceAndPath("mymod", "textures/entity/mark.png");
    private static final ResourceLocation PUDDLE =
            ResourceLocation.fromNamespaceAndPath("mymod", "textures/entity/puddle.png");

    static void mark(ServerLevel level, LivingEntity user, Vec3 at, AbilityCore<?> core) {
        // --8<-- [start:mark]
        // a blow lands here in 30 ticks, 4 blocks around
        double blow = AkumaSize.reachOf(user, core, 4.0D);
        level.addFreshEntity(GroundMarkEntity.circle(level, user, at, blow, 30, MARK));

        // a puddle for 6 seconds: every 10 ticks, each enemy whose feet are in it
        double radius = AkumaSize.reachOf(user, core, 3.0D);
        level.addFreshEntity(GroundMarkEntity.zone(level, user, core, at, radius, 120, PUDDLE, 10,
                        (owner, body) ->
                                body.addEffect(new MobEffectInstance(MobEffects.POISON, 60)))
                .growing(6, 10)       // spreads in 6 ticks, shrinks in its last 10
                .whilst(MySupport::hasFruit));
        // --8<-- [end:mark]
    }

    /** On the client only. */
    static void looks() {
        // --8<-- [start:own]
        GroundLooks.register(PUDDLE, (mark, patch, centre, radius, age, stack, buffers) -> {
            GroundLooks.sheet(mark, patch, centre, radius, PUDDLE, 0.8F, stack, buffers);
            // your own parts here: the pose is at the middle of the circle, in blocks
        });
        // --8<-- [end:own]
    }
}
