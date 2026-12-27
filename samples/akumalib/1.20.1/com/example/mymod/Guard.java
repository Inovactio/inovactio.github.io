package com.example.mymod;

import com.inovactio.akumalib.api.entities.NpcNames;
import com.inovactio.akumalib.api.entities.NpcStrength;
import com.inovactio.akumalib.api.entities.looks.Look;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;

public class Guard extends OPEntity {

    public Guard(EntityType<? extends Guard> type, Level level) {
        super(type, level);
    }

    // --8<-- [start:spawn]
    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor level, DifficultyInstance difficulty,
            MobSpawnType reason, SpawnGroupData data, CompoundTag tag) {
        data = super.finalizeSpawn(level, difficulty, reason, data, tag);
        Look look = NpcLooks.GUARD.draw(this.random);
        this.setTexture(look.texture());    // kept in the save
        // kind 1 of the set: the women
        NpcNames.give(this, "marine", this.random,
                NpcNames.Options.DEFAULT.woman(look.kind() == 1));
        return data;
    }
    // --8<-- [end:spawn]

    // --8<-- [start:strength]
    /** 1500 to 2500 Doriki, no Busoshoku Haki, 30 to 40 of Kenbunshoku. */
    private static final NpcStrength STRENGTH = new NpcStrength(1500, 2500, 0, 0, 30, 40);
    private boolean enlisted;    // save it with the entity

    /** From finalizeSpawn and from the first tick on the server. */
    private void enlist() {
        if (!this.enlisted && STRENGTH.draw(this) >= 0.0D) {
            this.enlisted = true;
        }
    }
    // --8<-- [end:strength]

    BlockPos post() { return null; }
    void nextPost() { }
}
