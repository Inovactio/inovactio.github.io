package com.example.mymod;

import com.inovactio.akumalib.api.abilities.RunningSmashAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

// --8<-- [start:main]
public class HornRunAbility extends RunningSmashAbility {

    public HornRunAbility(AbilityCore<HornRunAbility> core) {
        super(core, 2.0F, AkumaAbilityHelper.scaledDamage(4.0F));    // width, damage
    }

    /** Only in the beast form. */
    @Override
    public boolean canSmash(LivingEntity entity) {
        return MyMorphs.BEAST.get().isActive(entity);
    }
}
// --8<-- [end:main]
