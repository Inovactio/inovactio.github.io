---
title: Test your addon
description: Players for your game tests, a real challenge, a player far from the server, and a test that finds the sizes you forgot.
classes: [TestPlayers, TestChallenge, LateGame, SizeAreaCheck, SizeGuard, MoverCheck, OwnPoseCheck, GameTestFilter]
---

# Test your addon

For the game tests of your addon. To run only a few of them: [Work beside the library](../development.md#running-some-of-an-addons-game-tests).

## A player { #a-player }

*Since 7.2.0, on 1.21.1 only.* A real `ServerPlayer`, whose packets go nowhere. Abilities, advancements and events take it as any player. On 1.20.1, use the game's own `helper.makeMockServerPlayerInLevel()`.

<!-- code: TestExamples#holder title="on the class of your tests" -->

<!-- code: TestExamples#player title="1.21.1 only" -->

| Method | What it gives |
|---|---|
| `silent(level, name, at)`, `silent(level, profile, at)` | a player standing there |
| `recording(level, name, at, sent)` | the same, and each packet sent to them goes to `sent` |
| `sized(helper, name, size)` | a player of that `SIZE` |
| `hurtable(player)` | without the three seconds when a new player takes no blow |
| `among(player)`, `leave(player)` | in the world for `getNearestPlayer`, then out of it |
| `reborn(old, death)` | their next body, after a death or not |
| `mocked(connection)` | a connection to log a player in yourself |

Nothing ticks such a player, and they are in no player list. For a check that makes thousands of them, give `silent` the same profile each time.

## A real challenge { #a-real-challenge }

*Since 7.4.0, on 1.21.1 only.* Mine Mine no Mi builds the arena, keeps the bag and gives it back:

<!-- code: TestExamples#challenge title="1.21.1 only" -->

`win()` kills every enemy. `rejoin(i)` logs a player out and in again. `outlast()` leaves the owner out until the challenge is over. `TestChallenge.caching(false)`, in a `@BeforeBatch`, plays without the bag being given back. `caching(true)`, in an `@AfterBatch`, goes back to what the config says.

## A player far from the server { #a-player-whose-game-is-far }

*Since 7.4.0, on 1.21.1 only.* The server never moves a player: their own game does, and it is late. `LateGame` plays that game:

<!-- code: TestExamples#late title="1.21.1 only" -->

`freeze(ticks)` stops their game, then plays it all at once. `stumble()` loses one step. The player walks on a flat floor, and knows no wall.

*Since 7.5.0:* `stopsAtWalls()` makes the blocks in the way stop them. `holdBack(ticks)` keeps their steps on the way, then hands them all over at once, as after a server that stopped for a moment. `steeredBy(at -> speed)` is for an ability that their own game flies.

## Abilities that move their user { #movers }

*Since 7.5.0, on 1.21.1 only.* `MoverCheck.faults("mymod", player, "my_rush", "my_leap")` lists what is wrong with [these abilities](../ability-base-classes/movement.md#held): a name that does not exist, one that still goes off while its user is held. `OwnPoseCheck.play(...)` plays your guards and your charges, and gives those taken for a hold by mistake.

## Sizes you forgot { #sizes }

*On both versions.* Two checks for [what does not grow](../size/written-sizes.md) with a giant.

<!-- code: TestExamples#area title="in a game test of its own, with a long timeout" -->

It writes `size-areas.txt` in the run folder: every ability that searches or changes blocks no farther for a big body, and those it could not run. `run(helper, "mymod", 1, 4)` does a quarter of them.

At each blow of any test, `SizeGuard` looks whether the damage went through the size. It lists the others in `size-guard.txt`. To make a test fail on them, add `-Dakumalib.sizeGuard.strict=mymod` to the run.
