package com.example.mymod;

import com.inovactio.akumalib.util.NpcStyles;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import xyz.pixelatedw.mineminenomi.api.helpers.MobsHelper;
import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
import xyz.pixelatedw.mineminenomi.init.ModFactions;

// --8<-- [start:main]
public class Sentry extends OPEntity {

    /** Its skins, 64 x 64 pixels, laid out as a player's: each sentry draws one. */
    private static final ResourceLocation[] SKINS = {
            new ResourceLocation(
                    "mymod", "textures/entity/sentry_0.png"),
            new ResourceLocation(
                    "mymod", "textures/entity/sentry_1.png")};

    public Sentry(EntityType<? extends Sentry> type, Level level) {
        super(type, level, SKINS);
        if (level != null && !level.isClientSide) {
            this.getEntityStats().setFaction(ModFactions.MARINE.get());
            this.getEntityStats().setDoriki(1500.0);
            // strolls, opens doors, goes for the enemies of its faction
            MobsHelper.addBasicNPCGoals(this);
            // strikes. 1.15: how much faster it runs to its target
            this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15, true));
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return OPEntity.createAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 30.0);
    }

    /** Once, as it appears in the world: what it holds, its fruit. Both are saved. */
    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor level, DifficultyInstance difficulty,
            MobSpawnType reason, SpawnGroupData data, CompoundTag tag) {
        data = super.finalizeSpawn(level, difficulty, reason, data, tag);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
        if (this.random.nextInt(4) == 0) {
            NpcStyles.giveFruit(this, MyContent.MY_MY_NO_MI.get());
        }
        return data;
    }
}
// --8<-- [end:main]
