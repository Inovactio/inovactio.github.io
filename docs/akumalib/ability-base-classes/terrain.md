---
title: Waves, blasts, floods, walls
description: Change the ground in a wave, send a wave of mud, swell an explosion, flood a place, raise a wall. Five classes of AkumaLib.
classes: [BlockWaveAbility, WaveAbility, SwellingBlastAbility, OceanAbility, WallAbility, PanelWalls, SolidPanelEntity]
---

# Waves, blasts, floods, walls

| You want | Class |
|---|---|
| the ground to change outward, in a ring that spreads | [`BlockWaveAbility`](#blockwaveability) |
| a wave of mud or water that runs ahead and carries bodies | [`WaveAbility`](#waveability) |
| an explosion that swells and digs a crater | [`SwellingBlastAbility`](#swellingblastability) |
| to cover the place with water, lava or a block of yours | [`OceanAbility`](#oceanability) |
| a wall that stands as long as the ability runs | [`WallAbility`](#wallability) |

None of the first four gives the blocks back. For that: [Zones that change the ground](spreading-blocks.md), or [Blocks placed for a while](../utilities/blocks.md).

## The ground changes in a ring: `BlockWaveAbility` { #blockwaveability }

<!-- code: SandWaveAbility#main title="SandWaveAbility.java" -->

You start it (`prepareWave`), move it each tick (`tickWave`) and stop it (`stopWave`), on the server.

| Field | Default | What it does |
|---|---|---|
| `waveRadius` | `80` | how far, in blocks |
| `blocksPerTick` | `20000` | how many blocks it looks at each tick |
| `followTerrain` | `false` | `true`: follows hills and valleys, `crustDepth` blocks deep |
| `crustDepth` | `7` | the depth, with `followTerrain` |
| `surfaceOnly` | `false` | `true`: one block deep, near the user's height |
| `waveDepth` | `34` | without those two: how deep below the user |
| `innerSafeRadiusSq` | `9` | leaves the middle alone: 9 is 3 blocks. `-1`: nothing is spared |

!!! danger "Ask about protected areas yourself"
    The wave changes whatever `canAffectBlock` accepts. Keep `AkumaProtection.canAlterBlocksAt(user, pos)` in it, as in the example.

!!! warning "Use `followTerrain` outdoors"
    The other two modes measure from the user: a valley too far below them is never touched, even close by.

??? note "More calls and hooks"
    - `tickWaveUpToDistance(user, squaredDistance)` ties the wave to a charge: give it the square of how far it should be.
    - `finishWaveInstantly(user)` does all that is left in one tick: only for a small rest.
    - `isWaveActive()`, `isWaveDone()`, `getWaveProgress()`: where it is.
    - `onFrontierTick(user, squaredDistance)`: act on bodies at the front. `onWaveComplete`, `onWaveCleanup`, `spawnFrontierParticles`, `getWaveTickSound`: its end, its look, its sound.
    - `countsTowardsCrust(state)`: `false` for leaves or logs that should change without using up the depth.
    - `SET_BLOCK_FLAGS`, in the example, tells the players without waking every neighbour block: keep it.

## A wave that runs ahead: `WaveAbility` { #waveability }

It leaves from the user's feet, straight on, and strikes each body **once**, carrying it along.

<!-- code: MudWaveAbility#main title="MudWaveAbility.java" -->

- `waveSpeed()` (1 block a tick), `wavePush()` (1.3) and `waveLift()` (0.4) change how it runs and throws.
- `onWaveStart(user, crest, heading)` and `onWaveTick(level, user, crest, side)` are for its look and sound.
- **AkumaLib does not draw it.** Spawn your own entity in `onWaveStart`, on the server, that runs at the same speed for `runTicks()`. For a big user the speed is `waveSpeed() * waveScale()`.

## A blast that swells: `SwellingBlastAbility` { #swellingblastability }

A ball that grows where a beam or a breath ends, digs its crater, and strikes each body once as it reaches it.

![Lightning falls from a black cloud and swells on the ground](../../mods/missing-missing-no-mi/animations/nue-thunder-of-the-nue-900.webp){ .akl-film }

<!-- code: BlastExample#blast title="in your ability" -->

- The radius is the final one: size it like your other areas.
- The crater spares air, liquids, chests and other blocks with something inside, and protected areas. Change `canAffectBlock` or `processBlock` for another ground.
- What is seen of the ball is yours to draw.

## A flood: `OceanAbility` { #oceanability }

<!-- code: FloodAbility#main title="FloodAbility.java" -->

- The user cannot move during the cast. The block then lies on the ground all round, within 10 blocks of their height.
- Everything within `getGuaranteedDistance()` (5) is covered, then less and less: `getBoostFactor()` (1.5) makes it thicker.
- It covers grass, flowers and crops, and respects protected areas.

!!! warning "The blocks stay, and each one works"
    A flood lays hundreds of blocks and never takes them back. A block that does something every tick will slow the server: use one that does not, or that goes away by itself.

## A wall: `WallAbility` { #wallability }

![A wall of ice rises between a wolf and three zombies](../../mods/missing-missing-no-mi/animations/inu-inu-okuchi-heavy-ice-wall-700.webp){ .akl-film }

It stands while the ability runs. A second press, its time, or its last panel broken takes it down, and the cooldown starts.

<!-- code: StoneWallAbility#main title="StoneWallAbility.java" -->

- Hand each entity of the wall to `panel(...)`, so that it falls with the ability. `PanelWalls.raise` sets a row of them on the ground: how many (an odd number), how far ahead, how far up and down it looks for the ground, how high.
- On 1.21.1, `SolidPanelEntity` is a ready base for a panel: bodies cannot pass it, may stand on it, and it stops shots. You give it a look and a box.
- `raise` returns `false` when there is no room: say why to the player.
- On 1.21.1, `life(user)` and `cooldown(user, ticksHeld)` may depend on the user, `withModes(...)` gives it an ALT mode, and `animate(...)` is the gesture: both arms raised, unless you change it.

## See also

- [Zones that change the ground](spreading-blocks.md)
- [Torn ground and marks](../entities/torn-ground.md): throw a piece of the ground
- [Protected areas](../utilities/blocks.md#protection)
