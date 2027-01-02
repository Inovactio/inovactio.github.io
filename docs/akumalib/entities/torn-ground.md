---
title: Torn ground and marks
description: Tear a rock or a slab out of the ground, carry it and throw it, and lay a mark or a puddle on the ground.
classes: [TornGroundEntity, TornColumns, MovedGround, GroundClods, GroundMarkEntity, GroundLooks, GroundPatch, GroundSides, SideFaces, LayerSides]
---

# Torn ground and marks

![A giant tears a boulder out of the ground and throws it](../../mods/race-race-no-mi/animations/giant-boulder-throw.webp){ .akl-film }

*The giants' Boulder Throw, from Race Race no Mi: a `TornGroundEntity`.*

| You want | Use |
|---|---|
| lift a rock and throw it | [`TornGroundEntity`](#tearing-the-ground) |
| tear a disc, a slope, a big slab | [`TornColumns`](#columns), 1.21.1 only |
| bring the ground down elsewhere, for good | [`MovedGround`](#moved-for-good), 1.21.1 only |
| a circle on the ground: a blow to come, a puddle | [`GroundMarkEntity`](#ground-marks), 1.21.1 only |

AkumaLib registers and draws these entities: nothing to do in your addon.

## Lift a rock and throw it { #tearing-the-ground }

<!-- code: RockThrowAbility#main title="in the ability" -->

It flies, falls, and bursts on the first block or body.

| Setting | If you say nothing | What it does |
|---|---|---|
| `blow(core, damage, radius)` | no damage | the damage, as the tooltip shows it, to the enemies within the radius |
| `carrying(ticks)` | no limit | how long it may be carried |
| `pushing(push, lift)` | 1.4, 0.6 | how hard the bodies are thrown away and up |
| `falling(gravity)` | 0.02 | how fast it falls |
| `flying(ticks)` | 100 | after that, it bursts where it is |

- *Since 7.5.0, on 1.21.1:* `reaching((centre, body) -> …)` says whom the burst reaches, for a blow that [stops at walls](../utilities/targeting.md#walls). `shattering()` breaks the rock into clods that tumble and lie on the ground, instead of vanishing. It is only drawn.
- The damage and the radius of the burst grow with the user. The rock is as big as what you tear: for a big user, tear more, with [`AkumaSize.reach`](../size/index.md).
- `new TornGroundEntity(level, user, pieces, half, high, at)` lies at `at` instead of being carried: `hurl` it at once.
- It is not kept in a save.

!!! warning "Give the ground back"
    The hole is a [`TemporaryBlocks`](../utilities/blocks.md#temporaryblocks) group, and it is yours: remove it, whether the rock flew or not.

## A disc, a slope, a slab: TornColumns { #columns }

`tear` cuts a flat square. `TornColumns` takes each column from its own surface, with the flowers and the snow on it, and spreads the work over several ticks.

<!-- code: SlabExamples#columns title="1.21.1 only" -->

- Read first, then cut: `size()` tells how much ground there is before anything moves.
- What stands on the ground stays: a tree, a wall, a chest, water.
- The surface goes last, all at once.
- `closeAll()` gives it all back at once. If the user dies or leaves, the ground comes back by itself.
- *Since 7.5.0*, `giveBackUnder(user)`, each tick while the slab is carried, closes the hole under whoever carries it: they no longer fall in.

### A slab dropped on a place { #lifted-then-smashed-on-a-place }

Too wide to be thrown: it rises onto the hands of the user, with whoever stands on it, and falls upside down on the place you give.

<!-- code: SlabExamples#slab title="1.21.1 only" -->

`resting(1.07)` carries it at 1.07 times the user's height. Those who stand on it cannot act until it bursts. Aim at a place **on the ground**: nothing stops it on the way. `smashAt(place, ticks, arc)`, *since 7.5.0*, sets how high the way bends: 5 blocks by default, 0 for a straight line.

On 1.21.1, `floatAt(place)`, each tick, holds a rock in the air away from its owner. `drawn(2)` draws it twice as big.

### Moved for good: MovedGround { #moved-for-good }

The ground of `TornColumns` always comes back. `MovedGround` brings it down somewhere else, and it stays there. No block is lost.

<!-- code: SlabExamples#moved title="1.21.1 only" -->

- Until `land`, the hole is a temporary one: if something goes wrong, the ground comes back.
- A block that finds no place to land goes home.
- An NPC may not move ground for good, unless the server allows it.

## A mark on the ground: GroundMarkEntity { #ground-marks }

<!-- code: MarkExamples#mark title="1.21.1 only, on the server" -->

It follows the ground, step by step. What you see is what is touched.

| Setting | What it does |
|---|---|
| `circle` | a mark that does nothing: a blow to come |
| `zone` | acts on the enemies whose feet are in it. It spreads like a liquid, and does not go through walls |
| `growing(in, out)` | it spreads, then shrinks |
| `bright()` | seen in the dark |
| `following(body)` | stays under that body |
| `whilst(test)` | gone as soon as the user fails the test |

- The radius is final: make it grow with the user yourself, once, with `AkumaSize.reachOf`.
- `MARK` and `PUDDLE` are textures, named in full: `mymod:textures/entity/mark.png`. A square seen from above.
- Keep the entity to `discard()` it sooner. It is not kept in a save.

To draw more than a texture, a rim or bubbles:

<!-- code: MarkExamples#own title="1.21.1 only, client setup" -->

**On a slope**, *since 7.5.0*, the drawing goes down the sides of the steps too. A look that draws its own pieces takes them from `mark.sides(patch)`, and `SideFaces.draw(...)` lays each one. Elsewhere, `GroundSides.of(level, pieces)` finds them: once, not at every frame. For a thin layer of blocks, `LayerSides.cover(event, MY_BLOCK)` in `ModelEvent.ModifyBakingResult` does it all. Only the look changes: who is touched stays the same.

## See also

- [Blocks placed for a while](../utilities/blocks.md)
- [Waves and walls](../ability-base-classes/terrain.md)
- [Zones drawn](../utilities/zone-effects.md)
