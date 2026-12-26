package com.example.mymod;

import com.inovactio.akumalib.api.abilities.LogiaTerrain;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
import xyz.pixelatedw.mineminenomi.api.util.Result;

// --8<-- [start:main]
public class SwampAbility extends Ability {

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<SwampAbility>> INSTANCE =
            MyContent.REGISTRY.registerAbility("swamp", "Swamp", (id, name) ->
                    new AbilityCore.Builder<>(id, name,
                            AbilityCategory.DEVIL_FRUITS, SwampAbility::new)
                            .build(MyMod.MODID));

    private static final Component TURNED_OFF =
            Component.translatable("ability.mymod.swamp_off");

    private final Swamp swamp = new Swamp();

    private final ContinuousComponent continuous = new ContinuousComponent(this, true)
            .addStartEvent((user, ability) -> {
                if (user.level() instanceof ServerLevel level) {
                    this.swamp.start(user, level, mode() == LogiaTerrain.TEMPORARY);
                }
            })
            .addTickEvent((user, ability) -> {
                if (user.level().isClientSide()) {
                    return;
                }
                if (!this.swamp.standing(user)) {
                    // the land is gone: another world, for example
                    this.stop(user);
                } else if (this.swamp.tick(user)) {
                    // what the land does to the bodies on it: this.swamp.land().tier(body)
                }
            })
            .addEndEvent((user, ability) -> {
                if (!user.level().isClientSide()) {
                    this.swamp.end(user);
                }
            });

    public SwampAbility(AbilityCore<SwampAbility> core) {
        super(core);
        this.addComponents(this.continuous);
        this.addCanUseCheck((user, ability) ->
                mode() == LogiaTerrain.OFF ? Result.fail(TURNED_OFF) : Result.success());
        this.addUseEvent((user, ability) -> this.continuous.triggerContinuity(user));
    }

    /** What the server says for this fruit. */
    private static LogiaTerrain mode() {
        return LogiaTerrain.of(MyContent.MY_MY_NO_MI.get());
    }

    private void stop(LivingEntity user) {
        this.continuous.stopContinuity(user);
    }
}
// --8<-- [end:main]
