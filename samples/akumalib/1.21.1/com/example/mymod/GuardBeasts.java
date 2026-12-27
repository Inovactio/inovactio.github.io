package com.example.mymod;

import com.inovactio.akumalib.api.entities.beasts.BeastKeeper;
import com.inovactio.akumalib.api.entities.beasts.WildBeast;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public class GuardBeasts implements BeastKeeper {

    // --8<-- [start:main]
    /** Written in the save of each beast you keep: never change it. */
    @Override
    public ResourceLocation id() {
        return ResourceLocation.fromNamespaceAndPath("mymod", "guards");
    }

    /** Asked once, as a beast appears. `saved`: `null` for a new one. */
    @Override
    public boolean claims(WildBeast beast, CompoundTag saved) {
        return beast.level().dimension() == MyDungeon.LEVEL;
    }

    /** Whom it goes for. Its own goals of this kind are taken off first. */
    @Override
    public void hunt(WildBeast beast, Class<?>... spared) {
        beast.targetSelector.addGoal(1, new HurtByTargetGoal(beast, spared));
        beast.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
                beast, Player.class, 10, true, false, beast::inReach));
    }

    /** Whom its blows may hurt. */
    @Override
    public boolean foe(WildBeast beast, LivingEntity one) {
        return one instanceof Player;
    }

    /** Once: its health, its side. */
    @Override
    public void enlist(WildBeast beast) {
        beast.getAttribute(Attributes.MAX_HEALTH).setBaseValue(400.0D);
        beast.setHealth(400.0F);
    }
    // --8<-- [end:main]

    static void register() {
        // --8<-- [start:register]
        // in your mod's constructor
        BeastKeeper.register(new GuardBeasts());
        // --8<-- [end:register]
    }
}
