---
title: Zones that change the ground
description: Ice, sand or lava that spreads round the user, acts on whoever stands on it, and is given back at the end. SpreadingBlockAbility.
classes: [SpreadingBlockAbility]
---

# Zones that change the ground

Ice, sand, lava: the ground turns into a block of yours as the zone grows, acts on whoever stands on it, and **every block comes back** when the zone closes.

## Example

<!-- code: IceFieldAbility#main title="IceFieldAbility.java" -->

The player uses it as a [zone](zones.md#lifecycle): press to grow, press again to open it early, press again to close it.

## Settings

| Field | Default | What it does |
|---|---|---|
| `maxRadius` | `15` | radius at a full charge, in blocks |
| `chargeTime`, `minChargeTime` | `240`, `60` | time to reach it, and the soonest a second press opens it |
| `zoneTime` | `600` | how long it stays open, in ticks |
| `minCooldown`, `maxCooldown` | `2400` | the cooldown, by the size reached. To shorten it, lower **both** |
| `setEffectsTickInterval(ticks)` | `20` | time between two calls on each body |
| `blocksPerTick` | `3` | how many blocks change each tick |
| `surfaceLayers` | `1` | how deep, in blocks |

Raise `blocksPerTick` with the radius, or the zone never gets as wide as you wrote.

??? note "Settings for a big zone"

    | Field | Default | What it does |
    |---|---|---|
    | `burstMultiplier` | `3` | one tick never changes more than this many times `blocksPerTick` |
    | `hardenTicks` | `30` | time to lay the second block, if you have one, 200 blocks a tick at most |
    | `restoreTicks` | `30` | time to give everything back |
    | `surfaceScanUp`, `surfaceScanDown` | `4`, `8` | how far up and down it looks for the ground |

    - `blocksPerTick` counts blocks, not columns: three layers go three times slower.
    - Past 40 blocks of radius, hills and valleys are missed: try `8` up and `32` down.
    - An example for a radius of 110 with three layers, about 114,000 blocks: `chargeTime` 110, `blocksPerTick` 520, `burstMultiplier` 2, `restoreTicks` 160.

## What you write

| Method | What for |
|---|---|
| `getSpreadBlock()` | the block it lays |
| `applyEffectToLivingEntityInZone(owner, target, ticks)` | for **every** body on it but the user, friends too: ask `AkumaAim.mayFight`, as above |
| `onSpreadTick(owner, ticks)` | each tick while it is open |
| `getHardenedBlock()` | a second block that replaces the first once the zone is full. `null`: none |
| `getEffectsToClearOnEnd()` | the effects to take off everybody at the end |
| `canReplaceBlock`, `canReplaceSubSurfaceBlock` | which blocks may change, on top and below |
| `onChargeEndTransition(owner)`, `onZoneEndBlocks(level)` | when it opens, when it closes |

From another ability: `getCenterPos()`, `getCurrentRadius()`, `getPlacedBlocks()`. To eat some of the zone, call `consumePlacedBlocks(user, positions)`: removed by hand, those blocks would leave holes for good.

## Traps

!!! danger "Add to `canReplaceBlock`, never replace it"
    Say no to what you want to spare, then `return super.canReplaceBlock(...)`. Without `super`, chests come back empty, and bedrock and protected areas are changed too.

!!! warning "Refuse the blocks of your other abilities"
    The zone would take a block your own fruit has placed for the real ground, and put it back for good. Refuse it in both `canReplaceBlock`, for the top, and `canReplaceSubSurfaceBlock`, for what is below.

!!! warning "Take down what you build yourself"
    The zone gives back only what **it** changed. A wall you raise in `onChargeEndTransition` must go in `onZoneEndBlocks`, which may run twice.

??? note "Good to know"
    - A user who logs out, changes world, or a server that stops: AkumaLib gives the ground back by itself.
    - The edge is ragged on purpose. Holes near it mean `surfaceScanDown` is too small.
    - Flowers, torches and snow lying on the ground break and do not come back.
    - `SpreadingBlockAbility.restoreZonesOf(user, level)` closes somebody's zones at once, `restoreAllZones()` everybody's: for an arena, a command.

## See also

- [Zones](zones.md): a sphere that leaves the ground alone
- [Logia lands](logia-terrain.md): a land that grows with a Logia, and may stay
- [Blocks placed for a while](../utilities/blocks.md)
