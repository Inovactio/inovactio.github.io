package com.example.mymod;

import com.inovactio.akumalib.util.MorphStats;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.MorphAbility;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

// --8<-- [start:main]
public class BeastPointAbility extends MorphAbility {

    public BeastPointAbility(AbilityCore<BeastPointAbility> core) {
        super(core);
        MorphStats.on(this.statsComponent, MyPoints.BEAST, "Beast Point")
                .health(30, AttributeModifier.Operation.ADD_VALUE)
                .movementSpeed(0.55)
                .punch(4)
                .armor(3)
                .jump(1.8)
                .fallResistance(2.5);
    }

    @Override
    public MorphInfo getTransformation() {
        return MyMorphs.BEAST.get();
    }
}
// --8<-- [end:main]
