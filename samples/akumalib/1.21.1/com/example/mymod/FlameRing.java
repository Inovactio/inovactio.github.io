package com.example.mymod;

import com.inovactio.akumalib.api.common.StillFlames;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class FlameRing {

    static void light(LivingEntity user) {
        // --8<-- [start:main]
        List<BlockPos> places = new ArrayList<>();
        for (int i = 0; i < 24; i++) {
            Vec3 at =
                    user.position().add(new Vec3(5.0D, 0.0D, 0.0D).yRot(i * Mth.TWO_PI / 24.0F));
            // on the ground there, up to 2 blocks higher or lower
            StillFlames.onFloor(user.level(), BlockPos.containing(at), 2).ifPresent(places::add);
        }
        StillFlames.light(user, places, 160);    // they go out after 8 seconds
        // --8<-- [end:main]
    }
}
