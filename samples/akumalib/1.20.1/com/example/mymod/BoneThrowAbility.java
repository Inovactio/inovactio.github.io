package com.example.mymod;

import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.ProjectileComponent;

// --8<-- [start:main]
public class BoneThrowAbility extends Ability {

    private final ProjectileComponent projectiles = new ProjectileComponent(this,
            user -> new BoneProjectile(user.level(), user, this));

    public BoneThrowAbility(AbilityCore<BoneThrowAbility> core) {
        super(core);
        this.addComponents(this.projectiles);
        this.addUseEvent((user, ability) -> {
            this.projectiles.shoot(user, 1.6F, 0.0F);    // its speed, then its spread
            super.cooldownComponent.startCooldown(user, 100.0F);
        });
    }
}
// --8<-- [end:main]
