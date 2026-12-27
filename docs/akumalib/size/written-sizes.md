---
title: Sizes you write by hand
description: Blows, radii, rounds of blocks, spawned entities and searches that you write yourself, and how each one grows with a giant. AkumaShapes, AkumaSpawnSize, AbilityContext.
classes: [AkumaShapes, AkumaSpawnSize, SizeGrabs, AbilityContext]
---

# Sizes you write by hand

Most of an ability [grows by itself](index.md#free). This page is for the rest. Write the figure of a man: he keeps it exactly.

| You write | Do |
|---|---|
| a blow without `DealDamageComponent` | [`AkumaSize.hurt`](#direct-hits) |
| a radius, a distance | `AkumaSize.reach(user, this, 5.0)` |
| a round of blocks | [`AkumaShapes`](#blocks) |
| bodies around a spot: a tentacle, a crater | [`AkumaTargeting.around`](#around) |
| an entity you spawn | [nothing, or one line](#spawns) |
| a search of your own with `getEntitiesOfClass` | [nothing, while your ability runs](#searches) |
| a grab of your own | [`SizeGrabs`](#grabs) |

The classes of these pages (zones, waves, gusts, stomps, dives…) and any `RangeComponent` have done it already: do not do it twice.

## A blow { #direct-hits }

`AkumaSize.hurt(user, this, target, source, damage)`, as in [Follow the user's size](index.md#hand). Never for a blow that goes through `DealDamageComponent.hurtTarget`: it would grow twice.

<!-- code: WrittenSizes#core title="where there is no ability" -->

## A round of blocks { #blocks }

<!-- code: WrittenSizes#blocks title="in your ability" -->

`group` is a [`TemporaryBlocks`](../utilities/blocks.md#temporaryblocks) group, `cream` the block of your layer. `ball` and `strip` work as `disc`. They stop at 48 blocks. A shape of Mine Mine no Mi's placers (`SimpleBlockPlacer`, `RandomBlockPlacer`) grows by itself.

A dome or a cage closed on its user follows the whole body, not the reach. Put the ability in the tag [`size_body_shapes`](../reference/data-packs.md#tags-abilities).

## Bodies around a spot { #around }

<!-- code: WrittenSizes#around title="in your ability" -->

For a ray of your own, `AkumaTargeting.aimRange(user, range)`: [Find a target](../utilities/targeting.md#a-big-bodys-aim).

## What you spawn { #spawns }

An entity grows with the player who made it as it joins the world: its box and its drawing, for everybody, and in its save. A thing grows as the reach does: twice as big for a body four times a man's. AkumaLib finds that player when the entity is a projectile, an `OwnableEntity` or a `TraceableEntity`. The game's own pets and mounts never grow.

Otherwise, tell it. Before it joins:

<!-- code: WrittenSizes#spawn title="in your ability" -->

Or after:

<!-- code: SpawnReach#inherit title="in the entity" -->

Its own figures, a pull or a search, need one line each:

<!-- code: SpawnReach#reach title="in the entity" -->

- A **living** summon is as big as its master, and so are its health, its blows and its walk.
- A wall is as wide as the body that raises it: `AkumaSpawnSize.bodySized(entity, user, this)`.
- What must never grow, a marker for example, goes in the tag [`size_exempt`](../reference/data-packs.md#tags-entity-type) of the entities.
- `/akumalib spawnsize <targets>` tells how much an entity grew, and why.

## A search { #searches }

While an ability runs, and while something it spawned ticks, `getEntitiesOfClass` grows with the user, and so do the distances its filter measures. `box.inflate(4)` with `distanceTo(user) <= 4` reaches farther for a giant, with nothing to write. The rays of Mine Mine no Mi (`WyHelper.rayTraceBlocksAndEntities` and the others) and `Entity.pick` do the same.

These stay as you wrote them:

- a box that only touches the body, 1.5 blocks around it at most;
- a box or a ray of 48 blocks and more;
- a radius that `AkumaSize.reach` gave you: it has grown already;
- a test you make **after** the search, in your own loop. Use `AkumaSize.reach` there;
- an ability in the tag [`size_search_exempt`](../reference/data-packs.md#tags-abilities) or `size_exempt`.

To keep one search as it is:

<!-- code: WrittenSizes#fixed title="in your ability" -->

`/akumalib searchsize <player>` lists the last searches of a player: what grew, and what did not.

## A grab { #grabs }

A giant holds several bodies: as many as its reach factor, rounded. `GrabAbility`, `CarryAbility` and `HoldingSphereEntity` do it. For a grab of your own:

<!-- code: GrabSize#main title="where the grab begins" -->

`SizeGrabs.Held` keeps them for you: `take`, `tick`, `release`. `SizeGrabs.heldOutward(user)` is how far out to hold them, so that they are not inside the giant.

## See also

- [Test your addon](../utilities/test-players.md#sizes): find the figures you forgot
- [What size changes](body.md)
