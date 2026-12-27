package com.example.mymod;

import com.inovactio.akumalib.util.SizeGrabs;
import java.util.List;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class GrabSize {

    static void grab(LivingEntity user, AbilityCore<?> core) {
        // --8<-- [start:main]
        LivingEntity first = SizeGrabs.inSight(user, 4.0F, core);
        if (first != null) {
            // 1 for a man, 2 for a body x4, 3 at most
            int hands = SizeGrabs.count(user, core);
            List<LivingEntity> others = SizeGrabs.more(user, core, first, LivingEntity::isAlive);
        }
        // --8<-- [end:main]
    }
}
