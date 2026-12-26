---
title: Terrain of your own
description: Place islands or towers far from each other, the same for every reader, keep them clear of another addon's, and register your terrain's types.
classes: [AkumaCells, AkumaFootprints]
---

# Terrain of your own

| You want | Use |
|---|---|
| an island here, then nothing for a long way | [`AkumaCells`](#cells) |
| my towers away from another addon's islands | [`AkumaFootprints`](#footprints), 1.21.1 only |
| what the overworld looks like at that place | [`OverworldLookup`](../utilities/dimension-travel.md#overworld-lookup) |
| register a biome source, a structure, a feature | [the registers](#the-registers) |

## Islands far from each other: AkumaCells { #cells }

The world is cut into squares. Some of them have a round feature, at a place and of a size drawn from the seed.

<!-- code: IslandGrid#grid title="IslandGrid.java" -->

It is a pure calculation: no world, no chunk. The terrain, the structure on it and a map all ask the same grid, and always agree.

| Method | What it gives |
|---|---|
| `mask(seed, x, z, filter)` | from 1 in the middle to 0 outside |
| `cellAt(seed, x, z)` | the square: `centerX()`, `centerZ()`, `radius()`, `active()` |
| `featureAt(seed, x, z, filter)` | the feature that covers this place, or `null` |
| `cell.random(number)` | draws of your own for this feature. Another number, another draw |

### Different sizes { #features-of-different-sizes }

<!-- code: IslandGrid#sizes title="IslandGrid.java" -->

!!! warning "Filters and rules answer from the place alone"
    No block, no chunk, no setting that may change: the same place must always get the same answer, or an island is cut in two.

!!! warning "Not too big"
    A feature may cross into the next square, not further. Keep the biggest radius under three quarters of a square.

## Away from another addon's: AkumaFootprints { #footprints }

<!-- code: FootprintExample#main title="1.21.1 only" -->

Two addons that register their features avoid each other without knowing each other. Where two are too close, the one with the higher priority stays. At the same priority, the one whose name after the `:` comes first in the alphabet.

- Ask `yields` for your own features only.
- A feature that is not in the middle of its square says where it is with `locatedBy(locator, farthest)`.
- A world made before you added this keeps all its features: nothing moves in a world already explored.

??? note "Test it"
    In a test world that was already played, nothing gives way. Use the pure form, `AkumaFootprints.rival(footprints, founders, id, seed, x, z)`.

## The registers { #the-registers }

Your [`AkumaRegistry`](../core-concepts/registry.md) has one for each of these. Put the ones you use on the bus.

| Register | For |
|---|---|
| `FLUIDS`, `FLUID_TYPES` | a fluid, and how it behaves |
| `BIOME_SOURCES`, `CHUNK_GENERATORS`, `DENSITY_FUNCTION_TYPES` | a terrain |
| `FEATURES`, `PLACEMENT_MODIFIER_TYPES` | what grows on it |
| `STRUCTURE_TYPES`, `STRUCTURE_PLACEMENT_TYPES`, `STRUCTURE_PIECE_TYPES` | structures |

A type of structure piece that is not registered loses the structure when the world is loaded again.

## See also

- [Between dimensions](../utilities/dimension-travel.md)
- [Pocket worlds and mending](../utilities/pocket-worlds.md)
- [Blade trees](../utilities/blade-trees.md)
