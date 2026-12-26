package com.example.mymod;

import com.inovactio.akumalib.api.abilities.Awakenings;
import com.inovactio.akumalib.api.abilities.LogiaTerrain;
import com.inovactio.akumalib.api.morph.AutoAwakenedForms;
import com.inovactio.akumalib.api.morph.AwakenSmoke;
import com.inovactio.akumalib.client.AwakenedParts;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;

public class AwakeningExamples {

    static void mark() {
        // --8<-- [start:mark]
        // in your mod's constructor: the player's own game needs it too
        Awakenings.mark(MyAbilities.CLAW_STRIKE, MyAbilities.CLAW_FLURRY);
        // --8<-- [end:mark]
    }

    static AbilityCore<GroundSlamAbility> core() {
        // --8<-- [start:core]
        return new AbilityCore.Builder<>(
                "great_slam", "Great Slam", AbilityCategory.DEVIL_FRUITS, GroundSlamAbility::new)
                .setUnlockCheck(user -> Awakenings.canUnlock(user, MyContent.MY_MY_NO_MI))
                .build(MyMod.MODID);
        // --8<-- [end:core]
    }

    static void factor(LivingEntity user, AbilityCore<?> ability) {
        // --8<-- [start:factor]
        float factor = Awakenings.damageFactor(user, ability);    // 1.5, or 1
        // --8<-- [end:factor]
    }

    static void smoke() {
        // --8<-- [start:smoke]
        AwakenSmoke.place(MyMorphs.BEAST, AwakenSmoke.Placement.head(-0.07F, 0.0F, 0.6F));
        AwakenSmoke.color(MyMorphs.BEAST, 0xE8E8F0);
        // --8<-- [end:smoke]
    }

    static void skip() {
        // --8<-- [start:skip]
        AutoAwakenedForms.skip(MyMorphs.HYBRID);
        // --8<-- [end:skip]
        // --8<-- [start:points]
        AutoAwakenedForms.awakenAsPoints(MyContent.MY_MY_NO_MI, MyMorphs.BEAST, MyMorphs.HYBRID);
        // --8<-- [end:points]
    }

    static void part(LivingEntity entity, ModelPart horn, ModelPart greatHorn) {
        // --8<-- [start:part]
        AwakenedParts.swap(entity, horn, greatHorn);
        // --8<-- [end:part]
    }

    static boolean land(Item fruit) {
        // --8<-- [start:land]
        LogiaTerrain mode = LogiaTerrain.of(fruit);
        boolean allowed = mode != LogiaTerrain.OFF;
        // --8<-- [end:land]
        return allowed;
    }
}
