package com.example.mymod;

import com.inovactio.akumalib.api.abilities.StompAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.apache.commons.lang3.tuple.ImmutablePair;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
import xyz.pixelatedw.mineminenomi.api.abilities.components.RangeComponent;
import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;

public class GroundSlamAbility extends StompAbility {

    private static final int RADIUS = 5;          // blocks
    private static final float DAMAGE = 8.0F;     // health points: 8 = 4 hearts
    private static final float CAST = 15.0F;      // ticks: 20 = 1 second
    private static final float COOLDOWN = 100.0F; // ticks

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<GroundSlamAbility>> INSTANCE =
            MyContent.REGISTRY.registerAbility("ground_slam", "Ground Slam", (id, name) -> {
                Component[] description = AbilityHelper.registerDescriptionText(MyMod.MODID, id,
                        ImmutablePair.of(
                                "Slams the ground and throws every enemy nearby into the air", null));
                return new AbilityCore.Builder<>(id, name, AbilityCategory.DEVIL_FRUITS, GroundSlamAbility::new)
                        .addDescriptionLine(description)
                        .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
                                CooldownComponent.getTooltip(COOLDOWN),
                                ChargeComponent.getTooltip(CAST),
                                DealDamageComponent.getTooltip(AkumaAbilityHelper.scaledDamage(DAMAGE)),
                                RangeComponent.getTooltip(RADIUS, RangeComponent.RangeType.AOE))
                        .setIcon(ResourceLocation.fromNamespaceAndPath(MyMod.MODID,
                                "textures/abilities/ground_slam.png"))
                        .build(MyMod.MODID);
            });

    public GroundSlamAbility(AbilityCore<GroundSlamAbility> core) {
        super(core);
    }

    @Override
    public int getRadius() {
        return RADIUS;
    }

    @Override
    public int getDamage() {
        return Math.round(AkumaAbilityHelper.scaledDamage(DAMAGE));
    }

    @Override
    public float getChargeTime() {
        return CAST;
    }

    @Override
    public double getCooldown() {
        return COOLDOWN;
    }

    /** For each enemy the slam has hurt. */
    @Override
    protected void applyEffectToTarget(LivingEntity user, LivingEntity target, IAbility ability) {
        AbilityHelper.setDeltaMovement(target, 0.0, 0.8, 0.0);
    }

    /** Once, right after the blow. */
    @Override
    protected void afterStomp(LivingEntity user, IAbility ability) {
        if (user.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.EXPLOSION,
                    user.getX(), user.getY(), user.getZ(), 12, 2.5, 0.2, 2.5, 0.0);
            level.playSound(null, user.blockPosition(), SoundEvents.ANVIL_LAND,
                    SoundSource.PLAYERS, 1.0F, 0.6F);
        }
    }
}
