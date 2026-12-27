package com.example.mymod;

import com.inovactio.akumalib.api.testing.LateGame;
import com.inovactio.akumalib.api.testing.TestChallenge;
import com.inovactio.akumalib.api.testing.TestPlayers;
import com.inovactio.akumalib.util.SizeAreaCheck;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

// --8<-- [start:holder]
// "empty" is then data/mymod/structure/empty.nbt, a building of yours
@GameTestHolder("mymod")
@PrefixGameTestTemplate(false)
public class TestExamples {
// --8<-- [end:holder]

    static Container storeOf(ServerPlayer player) { return player.getInventory(); }

    // --8<-- [start:player]
    @GameTest(template = "empty")
    public static void slams(GameTestHelper helper) {
        ServerPlayer user = TestPlayers.silent(helper.getLevel(), "user",
                helper.absoluteVec(new Vec3(2.5, 2.0, 2.5)));
        TestPlayers.among(user);        // getNearestPlayer now finds the player
        try {
            // ...
            helper.succeed();
        } finally {
            TestPlayers.leave(user);    // or the level keeps the player after the test
        }
    }
    // --8<-- [end:player]

    // --8<-- [start:challenge]
    @GameTest(template = "empty", batch = "my_challenge", timeoutTicks = 4000)
    public static void storeComesBack(GameTestHelper helper) {
        TestChallenge challenge = new TestChallenge(helper, 1);
        storeOf(challenge.player(0)).setItem(0, new ItemStack(Items.DIAMOND));
        challenge.fight(
                // the fight is on. Your code has to end it
                () -> challenge.player(0).kill(),
                // the player is home again
                () -> helper.assertTrue(
                        storeOf(challenge.player(0)).getItem(0).is(Items.DIAMOND), "lost"));
    }
    // --8<-- [end:challenge]

    static void press(ServerPlayer player) { }

    static void late(GameTestHelper helper, Vec3 at) {
        // --8<-- [start:late]
        ServerPlayer player = LateGame.login(helper.getLevel(), "far", at);
        LateGame game = new LateGame(player, 3);    // 3 ticks away: 150 ms
        helper.onEachTick(() -> {
            game.tick();                            // it ticks the player too
            if (helper.getTick() == 20) {
                game.start();
                game.between(() -> press(player));  // the key reaches the server
            }
        });
        // at the end: game.furthest(), how far the player went, then game.leave()
        // --8<-- [end:late]
    }

    static void sizes(GameTestHelper helper) {
        // --8<-- [start:area]
        // every ability of your mod, by a man, then by a body x4
        SizeAreaCheck.run(helper, "mymod");
        // --8<-- [end:area]
    }
}
