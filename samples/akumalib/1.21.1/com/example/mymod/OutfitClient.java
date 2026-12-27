package com.example.mymod;

import com.inovactio.akumalib.api.renderers.OutfitModels;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/** Your listeners, on the mod's bus, on the client only. */
public class OutfitClient {

    // --8<-- [start:main]
    static void models(EntityRenderersEvent.RegisterLayerDefinitions event) {
        OutfitModels.registerLayers(event, "mymod", Map.of("sky_shirt", OutfitClient::shirt));
    }

    static void colours(RegisterColorHandlersEvent.Item event) {
        OutfitModels.registerColours(event, List.of(MyOutfits.SHIRT.get()));
    }

    /** Start from the game's own body: all its parts are needed. */
    private static LayerDefinition shirt() {
        MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(0.3F), 0.0F);
        return LayerDefinition.create(mesh, 128, 64);
    }
    // --8<-- [end:main]
}
