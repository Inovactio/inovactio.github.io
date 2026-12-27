package com.example.mymod;

import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
import xyz.pixelatedw.mineminenomi.init.ModDamageSources;
import xyz.pixelatedw.mineminenomi.init.ModEffects;

public class DamageExamples extends Ability {

    // --8<-- [start:real]
    /** In health points: 8 is four hearts. */
    private static final float DAMAGE = 8.0F;

    private void strike(LivingEntity user, LivingEntity target) {
        if (AkumaAbilityHelper.hurtBurst(this.dealDamageComponent, user, target,
                AkumaAbilityHelper.scaledDamage(DAMAGE))) {
            // the blow landed: only now does the target bleed
            target.addEffect(new MobEffectInstance(ModEffects.BLEEDING, 100, 0));
        }
    }
    // --8<-- [end:real]

    // --8<-- [start:fields]
    private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);

    public DamageExamples(AbilityCore<DamageExamples> core) {
        super(core);
        this.addComponents(this.dealDamageComponent);
    }
    // --8<-- [end:fields]

    static void tooltip(AbilityCore.Builder<DamageExamples> builder) {
        // --8<-- [start:tooltip]
        builder.addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
                DealDamageComponent.getTooltip(AkumaAbilityHelper.scaledDamage(DAMAGE)));
        // --8<-- [end:tooltip]
    }

    static void withoutComponent(LivingEntity owner, LivingEntity target, AbilityCore<?> core, Entity shot) {
        // --8<-- [start:source]
        DamageSource source = ModDamageSources.getInstance(target.level()).ability(shot, owner, core);
        AkumaAbilityHelper.hurtBurst(target, source, AkumaAbilityHelper.scaledDamage(DAMAGE));
        // --8<-- [end:source]
    }

    static class Biter extends Zombie {
        Biter(Level level) { super(level); }

        // --8<-- [start:open]
        @Override
        public boolean doHurtTarget(Entity target) {
            if (target instanceof LivingEntity body && !AkumaAbilityHelper.openFrames(body)) {
                return false;    // made invulnerable by an ability
            }
            return super.doHurtTarget(target);
        }
        // --8<-- [end:open]
    }
}
