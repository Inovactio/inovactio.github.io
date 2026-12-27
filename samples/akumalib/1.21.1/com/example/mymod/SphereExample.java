package com.example.mymod;

import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class SphereExample {

    static void close(LivingEntity user, LivingEntity target, AbilityCore<?> core) {
        // --8<-- [start:close]
        user.level().addFreshEntity(new MudSphere(user.level(), target, user, core));
        // --8<-- [end:close]
    }
}
