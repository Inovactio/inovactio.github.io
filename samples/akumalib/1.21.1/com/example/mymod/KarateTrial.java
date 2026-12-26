package com.example.mymod;

import com.inovactio.akumalib.api.arts.ArtTrialQuest;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.registries.DeferredHolder;
import xyz.pixelatedw.mineminenomi.api.quests.QuestId;
import xyz.pixelatedw.mineminenomi.quests.objectives.HitEntityObjective;

// --8<-- [start:main]
public class KarateTrial extends ArtTrialQuest {

    public static final DeferredHolder<QuestId<?>, QuestId<KarateTrial>> ID =
            MyContent.REGISTRY.registerQuest("karate_trial", "Karate Initiation",
                    () -> new QuestId.Builder<>(KarateTrial::new).build());

    public KarateTrial(QuestId<KarateTrial> id) {
        super(id, () -> MyArts.KARATE);
        this.addObjectives(new HitEntityObjective(this,
                Component.literal("Land 20 blows with your fists"), 20,
                HitEntityObjective.MELEE_CHECK));
    }
}
// --8<-- [end:main]
