package com.example.mymod;

import com.inovactio.akumalib.api.abilities.TimedSizeFormAbility;
import com.inovactio.akumalib.util.MorphStats;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

// --8<-- [start:main]
public class MechAbility extends TimedSizeFormAbility<MechSize> {

    public MechAbility(AbilityCore<MechAbility> core) {
        super(core, MechSize.class);
        MorphStats.on(this.statsComponent, MyPoints.BEAST, "Mech").punch(8).armor(6);
    }

    @Override
    protected MorphInfo morphOf(MechSize size) {
        return (size == MechSize.FIGHTER ? MyMorphs.MECH : MyMorphs.MECH_COLOSSUS).get();
    }

    /**
     * What the big size has more: 12 strength, 6 armour, blows 40 % and a walk 20 % slower.
     * Longer arms, a higher step and safer falls come with it.
     */
    @Override
    protected void onTaken(LivingEntity entity, MechSize size) {
        if (size == MechSize.COLOSSUS) {
            this.giantBonuses(entity, 12.0, 6.0, -0.4, -0.2);
        }
    }

    @Override
    protected ResourceLocation sizeBonusId() {
        return ResourceLocation.fromNamespaceAndPath("mymod", "mech_size");
    }

    @Override
    protected String sizeBonusName() {
        return "Mech size";
    }
}
// --8<-- [end:main]
