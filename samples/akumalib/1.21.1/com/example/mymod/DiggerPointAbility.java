package com.example.mymod;

import com.inovactio.akumalib.util.MorphStats;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.MorphAbility;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

public class DiggerPointAbility extends MorphAbility {

    private boolean isDigging(LivingEntity entity) { return false; }

    public DiggerPointAbility(AbilityCore<DiggerPointAbility> core) {
        super(core);
        // --8<-- [start:while]
        MorphStats.on(this.statsComponent, MyPoints.HYBRID, "Digger Point")
                .armor(3)
                // what follows only counts in the form, and while digging
                .onlyWhile(user ->
                        this.continuousComponent.isContinuous() && this.isDigging(user))
                .movementSpeed(1.5)
                .jump(3);
        // --8<-- [end:while]
    }

    @Override
    public MorphInfo getTransformation() {
        return MyMorphs.HYBRID.get();
    }
}
