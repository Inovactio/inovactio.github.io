package com.example.mymod;

import com.inovactio.akumalib.util.AkumaAbilityHelper;
import com.inovactio.akumalib.util.BareHand;
import com.inovactio.akumalib.util.CutResistantBody;
import com.inovactio.akumalib.util.GuardBreaks;
import net.minecraft.world.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;

public class GuardExamples extends Ability {

    private static final float DAMAGE = 8.0F;
    private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);

    public GuardExamples(AbilityCore<GuardExamples> core) {
        super(core);
        this.addComponents(this.dealDamageComponent);
    }

    private void strike(LivingEntity user, LivingEntity target) {
        // --8<-- [start:break]
        GuardBreaks.breakGuard(user, target, 80);    // before the blow: it then lands whole
        // --8<-- [end:break]
        // --8<-- [start:hard]
        // each tick: cuts deal 30 % to this body
        CutResistantBody.hold(user, CutResistantBody.Guard.of(0.3F), 2);
        // --8<-- [end:hard]
        // --8<-- [start:bare]
        // claws of the fruit: the sword in hand adds nothing
        BareHand.strike(user, () -> this.dealDamageComponent.hurtTarget(user, target,
                AkumaAbilityHelper.scaledDamage(DAMAGE)));
        // --8<-- [end:bare]
    }
}
