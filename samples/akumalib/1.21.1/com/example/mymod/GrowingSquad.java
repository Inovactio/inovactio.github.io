package com.example.mymod;

import com.inovactio.akumalib.api.abilities.Awakenings;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class GrowingSquad extends ClaySquadAbility {

    public GrowingSquad(AbilityCore<ClaySquadAbility> core) {
        super(core);
    }

    // --8<-- [start:main]
    @Override
    protected int size(LivingEntity owner) {
        return Awakenings.canUnlock(owner, MyContent.MY_MY_NO_MI) ? 5 : super.size(owner);
    }
    // --8<-- [end:main]
}
