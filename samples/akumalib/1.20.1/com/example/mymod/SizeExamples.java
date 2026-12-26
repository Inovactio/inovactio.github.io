package com.example.mymod;

import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.AkumaSize;
import com.inovactio.akumalib.util.SizeScale;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class SizeExamples extends Ability {

    private static final float DAMAGE = 8.0F;

    public SizeExamples(AbilityCore<SizeExamples> core) {
        super(core);
    }

    private void written(LivingEntity user, LivingEntity target, DamageSource source) {
        // --8<-- [start:hand]
        // a hit you deal yourself, without the component
        AkumaSize.hurt(user, this, target, source, AkumaAbilityHelper.scaledDamage(DAMAGE));
        // a distance you measure yourself
        double reach = AkumaSize.reach(user, this, 5.0);
        // --8<-- [end:hand]
        // --8<-- [start:factor]
        float reachFactor = AkumaSize.factor(user, this, AkumaSize.Family.REACH);  // 2 for a body x4
        float damageFactor = AkumaSize.factor(user, this, AkumaSize.Family.DAMAGE);  // 3 at most
        // --8<-- [end:factor]
        // --8<-- [start:read]
        float size = SizeScale.get(user);                            // 1 for a normal body
        float withForm = AkumaSize.size(user);    // the height of a whole form counted
        boolean twice = AkumaSize.sizeRatio(target, user) >= 2.0F;   // twice as big as the user
        // --8<-- [end:read]
    }
}
