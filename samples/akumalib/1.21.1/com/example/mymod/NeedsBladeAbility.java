package com.example.mymod;

import com.inovactio.akumalib.api.abilities.weapons.WeaponTechniques;
import net.minecraft.tags.ItemTags;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class NeedsBladeAbility extends Ability {

    public NeedsBladeAbility(AbilityCore<NeedsBladeAbility> core) {
        super(core);
        // --8<-- [start:needs]
        this.addCanUseCheck((user, ability) -> WeaponTechniques.requires(user,
                WeaponTechniques.NEED_BLADE, ItemTags.SWORDS, ItemTags.AXES));
        // --8<-- [end:needs]
    }
}
