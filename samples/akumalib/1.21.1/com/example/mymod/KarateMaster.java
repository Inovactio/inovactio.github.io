package com.example.mymod;

import com.inovactio.akumalib.api.arts.Art;
import com.inovactio.akumalib.api.entities.ArtTeacherEntity;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// --8<-- [start:main]
public class KarateMaster extends ArtTeacherEntity {

    public static Supplier<EntityType<KarateMaster>> TYPE;

    public KarateMaster(EntityType<? extends KarateMaster> type, Level level) {
        super(type, level, new ResourceLocation[] {ResourceLocation.fromNamespaceAndPath(
                "mymod", "textures/entity/karate_master.png")});
    }

    @Override
    public Art art() {
        return MyArts.KARATE;
    }
}
// --8<-- [end:main]
