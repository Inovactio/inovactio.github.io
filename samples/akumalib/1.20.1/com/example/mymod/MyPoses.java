package com.example.mymod;

import com.inovactio.akumalib.api.animations.PoseAnimation;
import com.inovactio.akumalib.api.animations.PoseTracks;
import com.inovactio.akumalib.api.morph.PlayerPoses;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.util.Mth;

/** On the client only. */
public class MyPoses {

    // --8<-- [start:tracks]
    private static final float[] TIMES = {0.0F, 0.4F, 1.0F};

    /** The arm goes up, the body leans, and all comes back. */
    public static void wave(HumanoidModel<?> model, float t) {
        float lean = PoseTracks.track(t, TIMES, 0.0F, 8.0F, 0.0F);
        PoseTracks.lean(model, lean * Mth.DEG_TO_RAD, 0.0F);
        model.rightArm.xRot = PoseTracks.track(t, TIMES, 0.0F, -90.0F, 0.0F) * Mth.DEG_TO_RAD;
        PoseTracks.copyLayers(model);    // the sleeves and the hat follow
    }

    static final Map<String, PoseAnimation.Pose> ALL =
            Map.of("wave", PoseAnimation.Pose.ofT(MyPoses::wave));
    // --8<-- [end:tracks]

    static void held() {
        // --8<-- [start:held]
        // in your client setup
        PlayerPoses.register((entity, model) -> {
            if (model instanceof HumanoidModel<?> body
                    && MyMorphs.HYBRID.get().isActive(entity)) {
                body.head.y = body.crouching ? 0.2F : -4.0F;    // the neck is longer: 4 pixels up
                body.hat.copyFrom(body.head);
            }
        });
        // --8<-- [end:held]
    }
}
