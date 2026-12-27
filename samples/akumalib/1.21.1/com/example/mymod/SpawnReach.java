package com.example.mymod;

import com.inovactio.akumalib.util.AkumaSize;
import com.inovactio.akumalib.util.AkumaSpawnSize;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class SpawnReach extends Entity {

    public SpawnReach(EntityType<? extends SpawnReach> type, Level level) { super(type, level); }

    void owned(LivingEntity owner) {
        // --8<-- [start:inherit]
        // as soon as it has its owner, when it keeps them in a field of its own
        AkumaSpawnSize.inherit(this, owner);
        // --8<-- [end:inherit]
    }

    @Override
    public void tick() {
        // --8<-- [start:reach]
        // in the entity: 3 blocks for a man's, more for a giant's
        double reach = AkumaSpawnSize.reach(this, 3.0);
        float damage = 6.0F * AkumaSpawnSize.factor(this, AkumaSize.Family.DAMAGE);
        // --8<-- [end:reach]
    }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { }
    @Override protected void readAdditionalSaveData(CompoundTag tag) { }
    @Override protected void addAdditionalSaveData(CompoundTag tag) { }
}
