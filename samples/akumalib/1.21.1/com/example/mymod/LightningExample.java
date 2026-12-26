package com.example.mymod;

import com.inovactio.akumalib.util.ParticleBursts;
import java.awt.Color;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;

public class LightningExample {

    static void lightning(ServerLevel level, LivingEntity user, IAbility ability, Vec3 from, Vec3 to) {
        // --8<-- [start:lightning]
        Color core = new Color(40, 120, 220);
        Color glow = new Color(20, 70, 200, 150);

        // 8 bolts of 2 blocks round a point, for 6 ticks
        ParticleBursts.discharge(level, user, ability, from, 2.0F, 8, 6, core, glow);
        // along a path: one discharge every block
        ParticleBursts.dischargePath(level, user, ability, from, to, 1.0, 0.8F, 6, core, glow);
        // --8<-- [end:lightning]
    }
}
