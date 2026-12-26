package com.example.mymod;

import com.inovactio.akumalib.api.abilities.AmplifiedPresentation;
import com.inovactio.akumalib.api.abilities.IAmplifiableAbility;
import com.inovactio.akumalib.util.AkumaAbilityHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;

// --8<-- [start:main]
public class ThrowAbility extends Ability implements IAmplifiableAbility {

    public static final DeferredHolder<AbilityCore<?>, AbilityCore<ThrowAbility>> INSTANCE =
            MyContent.REGISTRY.registerAbility("throw", "Throw", (id, name) ->
                    new AbilityCore.Builder<>(id, name,
                            AbilityCategory.DEVIL_FRUITS, ThrowAbility::new)
                            .build(MyMod.MODID));

    enum Mode { NORMAL, AMPLIFIED }

    private static final ResourceLocation ICON = icon("throw");
    private static final ResourceLocation GREAT_ICON = icon("great_throw");
    private static final Component GREAT_NAME = Component.translatable(
            MyContent.REGISTRY.registerAbilityName("great_throw", "Great Throw"));

    private final DealDamageComponent damage = new DealDamageComponent(this);
    private final AmplifiedPresentation<Mode> amplified = AmplifiedPresentation.of(
            this, INSTANCE, Mode.class, Mode.NORMAL, Mode.AMPLIFIED,
            ICON, GREAT_ICON, GREAT_NAME);

    public ThrowAbility(AbilityCore<ThrowAbility> core) {
        super(core);
        // forgotten: nothing is ever renamed
        this.addComponents(this.damage, this.amplified.component());
    }

    /** The name and the picture: pushed by the form. */
    @Override
    public void setAmplified(LivingEntity entity, boolean amplified) {
        this.amplified.setAmplified(entity, amplified);
    }

    /** The numbers: read from the form when the blow lands. */
    private void strike(LivingEntity user, LivingEntity target) {
        float amount = MyMorphs.BEAST.get().isActive(user) ? 14.0F : 8.0F;
        this.damage.hurtTarget(user, target, AkumaAbilityHelper.scaledDamage(amount));
    }

    private static ResourceLocation icon(String name) {
        return ResourceLocation.fromNamespaceAndPath(
                "mymod", "textures/abilities/" + name + ".png");
    }
}
// --8<-- [end:main]
