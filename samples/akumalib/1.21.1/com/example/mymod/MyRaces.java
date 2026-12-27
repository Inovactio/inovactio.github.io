package com.example.mymod;

import com.inovactio.akumalib.api.races.AkumaBody;
import com.inovactio.akumalib.api.races.AkumaDwarves;
import com.inovactio.akumalib.api.races.AkumaFishmen;
import com.inovactio.akumalib.api.races.AkumaHorns;
import com.inovactio.akumalib.api.races.AkumaMerfolk;
import com.inovactio.akumalib.api.races.AkumaMinks;
import com.inovactio.akumalib.api.races.AkumaNpcRaces;
import com.inovactio.akumalib.api.races.AkumaRaces;
import com.inovactio.akumalib.api.races.AkumaThirdEyes;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xyz.pixelatedw.mineminenomi.api.WyRegistry;
import xyz.pixelatedw.mineminenomi.api.entities.charactercreator.CharacterCreatorSelectionInfo;
import xyz.pixelatedw.mineminenomi.api.entities.charactercreator.Race;
import xyz.pixelatedw.mineminenomi.init.ModRaces;

public class MyRaces {

    // --8<-- [start:race]
    /** The registry of races is Mine Mine no Mi's own. */
    public static final DeferredRegister<Race> RACES =
            DeferredRegister.create(WyRegistry.Keys.RACES, "mymod");

    public static final DeferredHolder<Race, Race> LONGLEG = RACES.register("longleg", () -> {
        CharacterCreatorSelectionInfo page = new CharacterCreatorSelectionInfo(
                ResourceLocation.fromNamespaceAndPath(
                        "mymod", "textures/gui/icons/longleg.png"),
                100);    // its place in the book: after the others
        page.addTopAbilities(MyAbilities.CLAW_STRIKE);    // the techniques shown on its page
        return new Race().setBookDetails(page);
    });
    // --8<-- [end:race]

    static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("mymod", "longleg");
    static final ResourceLocation GIANT = ResourceLocation.fromNamespaceAndPath("mymod", "giant");

    static void setup() {
        // --8<-- [start:setup]
        // once, in the common setup
        ResourceLocation longleg = ResourceLocation.fromNamespaceAndPath("mymod", "longleg");
        // Mine Mine no Mi treats it as a human: the price of its techniques, its checks
        AkumaRaces.countAs(
                longleg, ResourceLocation.fromNamespaceAndPath("mineminenomi", "human"));
        // half as big again as a man
        AkumaRaces.setSize(longleg, 1.5D);
        // long legs, on a man's body
        AkumaBody.declare(longleg, AkumaBody.Shape.MAN.legs(28.0F));
        // --8<-- [end:setup]

        // --8<-- [start:slider]
        // 4 times a man; the player may add 0, 10 or 20 %
        AkumaRaces.setSize(GIANT, 4.0D, 0.0D, 0.2D, 0.1D);
        // --8<-- [end:slider]
    }

    static void looks(ResourceLocation id, ResourceLocation subRace) {
        // --8<-- [start:looks]
        // ears, muzzle and tail: for a sub-race
        AkumaMinks.declareSubRace(subRace, AkumaMinks.Look.CAT);
        // fins, gills, jaws: for a sub-race. The second line, once, for the players
        AkumaFishmen.declareSubRace(subRace, AkumaFishmen.Look.HAMMERHEAD);
        AkumaFishmen.players();
        // one of all the horns, drawn for each player
        AkumaHorns.declare(id, AkumaHorns.Shape.values());
        // a bushy tail and a pointed nose
        AkumaDwarves.declare(id);
        // a fish tail in the water, legs on land
        AkumaMerfolk.declare(id, 0xF08A8A);
        // an eye on the forehead
        AkumaThirdEyes.declare(id);
        // --8<-- [end:looks]
    }

    static void bodies(ResourceLocation id) {
        // --8<-- [start:bodies]
        AkumaBody.Shape longArms = AkumaBody.Shape.MAN.arms(20.0F, 2);    // two elbows
        AkumaBody.Shape longNeck = AkumaBody.Shape.MAN.neck(6.0F, 3);     // it bends in 3 places
        AkumaBody.Shape broad = AkumaBody.Shape.MAN.chest(3.0F, 1.5F)     // shoulders
                .waist(1.0F, 1.0F);                                       // over a narrower waist
        AkumaBody.declare(id, broad);
        // --8<-- [end:bodies]
    }

    static boolean is(LivingEntity body) {
        // --8<-- [start:is]
        boolean longleg = AkumaRaces.is(body, MyRaces.LONGLEG.get());
        // a human, or a race that you declared with `countAs`
        boolean human = AkumaRaces.is(body, ModRaces.HUMAN.get())
                || AkumaRaces.countsAs(body, ModRaces.HUMAN.get());
        // --8<-- [end:is]
        return longleg || human;
    }

    static void npc(LivingEntity npc, RandomSource random) {
        // --8<-- [start:npc]
        // the race mod, in the common setup: an NPC may be one
        AkumaNpcRaces.register(ID);

        // the mod that places the NPC: 3 times out of 10
        ResourceLocation race =
                AkumaNpcRaces.draw(Map.of(AkumaNpcRaces.HUMAN, 70, ID, 30), random);
        AkumaNpcRaces.apply(npc, race);
        // --8<-- [end:npc]
    }
}
