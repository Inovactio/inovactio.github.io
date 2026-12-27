---
title: Logia lands
description: Turn the land around a Logia into its element - a swamp, a forest, a field of ice - in a wave that follows its user and can come back at the end.
classes: [LogiaTerrainSpread, LogiaTerrainLand, LogiaTerrainTiers, AkumaBiomes]
---

# Logia lands

![The plains before, the darkness land after, and its ground close](../../assets/akumalib/lands/darkness-land.png){ .akl-picture }

`LogiaTerrainSpread` turns the land around its user: the ground, the trees, the biome. The land grows as a wave, in three steps called **tiers**, follows its user, and stays or comes back as the [server decides](../core-concepts/awakenings.md#a-logia-awakening-that-reshapes-the-land).

It is not an ability. Your ability owns one, starts it, ticks it and ends it.

## The land

<!-- code: Swamp#main title="Swamp.java" -->

`shell = true` is what makes the land turn slopes, cliffs and trees, and asks `turns`, `owns` and `tree`. `turns` is asked again at each tier: answer what the block is at that tier, not what the tier adds. Every block goes through Mine Mine no Mi's rules: a protected area stays as it is, and so does everything when abilities may not change the ground.

## The ability

<!-- code: SwampAbility#main title="SwampAbility.java" -->

`tier(body)` is the tier under a body, 0 outside the land. [Hurt](../core-concepts/damage.md), slow or heal from there. `ticks()` counts the ticks of this cast.

## Settings

Set them in the land's constructor.

| Field | Default | What it is |
|---|---|---|
| `shell` | `false` | `true`: the ground turns by itself, slopes and cliffs too. `false`: [you place each block](#without-shell) |
| `topTier`, `waits` | `3`, `{100, 200}` | the number of tiers, and the ticks between them: always one number less than there are tiers, or the game crashes |
| `seed` | `8` | the blocks around the user that turn at once |
| `speed`, `speedMost` | `2`, `6` | the wave, in blocks a second, at its start and at most |
| `down`, `up` | `16`, `24` | how far under and over the user the ground may be |
| `shellDepth` | `2` | how thick the turned layer is |
| `treeTier` | the last tier | when the trees are given to `tree(...)` |
| `biomeTier` | `2` | when the biome turns |
| `budget`, `budgetNanos` | `96`, 3 ms | the most columns a tick may change |
| `shownMost` | `6` | the bursts of particles or sounds in one tick: ask `show()` before each |

The radius is 127 blocks at most.

### Without `shell` { #without-shell }

For a land that only adds things on the ground, snow or plants. `turns`, `owns` and `tree` are never asked. Answer `isGround(...)`, `false` by default, and place the blocks in `grow(...)`: `place(user, pos, state)` puts one down, and the land gives it back if it must.

## What it takes, what it leaves

- **Taken**: soil, stone, sand, terracotta, ice, ores, and the ground of other lands. The block tag `akumalib:logia_terrain` lists them, and a pack can change it.
- **Left**: what players built. A roof keeps what it covers, and a floor of planks stays a floor.
- **Structures** are left whole. Those of the structure tag `akumalib:logia_land_open`, Mine Mine no Mi's own by default, lose their soil only.
- **In a cave or a house**, the floors around the user turn too. *Since 7.4.0, on 1.21.1.* Ask `top(level, x, z)` for the height of the ground, not the game's height map.

A **temporary** land comes back whatever ends it: the technique, a death, a logout, a chunk that unloads, the server's stop. When two lands overlap, each block comes back as it should.

A **permanent** land remembers its tiers with the world, under the name given to `saved(level, name)`: a later cast goes on from there. Override `fallsBackTo(level, x, z, tier)` to grow again what a player cut.

## Lands ready to use { #the-librarys-lands-blocks-and-biomes }

AkumaLib has blocks and biomes for five lands. The biome goes in `biome()`, the ground blocks in `turns(...)`. The things that stand on the ground, canes, crystals, stacks, sheets, go in `grow(...)` with `place`. The two logs go in `tree(...)` with `turnTo`.

| Land | Biome | Blocks |
|---|---|---|
| Green candy | `GREEN_CANDY_LAND` | `HARDENED_SYRUP`, `DARK_HARDENED_SYRUP`, `LIQUID_SYRUP`, `CRYSTAL_SUGAR`, `CANDY_CANE`, `SUGAR_CRYSTALS`, `SYRUP_PAD` |
| Paper | `PAPER_LAND` | `PAPER_BLOCK`, `WRITTEN_PAPER`, `CRUMPLED_PAPER`, `PAPER_STACK`, `PAPER_SHEETS`, `BOOK_COVER`. They burn |
| Scorched, *1.21.1* | `SCORCHED_LAND` | `CHARRED_GROUND`, `ASH`, `EMBERS`, `CHARRED_LOG` |
| Darkness, *1.21.1* | `DARKNESS_LAND` | `DARKNESS_GROUND`, `DEEP_DARKNESS`, `SWALLOWING_DARKNESS`, `BLACKENED_LOG` |
| Smoke, *1.21.1* | `SMOKE_LAND` | none: the biome does it all, with `biomeTier = 1` |

The biomes are in `AkumaBiomes`, the blocks in `AkumaBlocks`. `AkumaBiomes.holder(level, key)` gives what `biome()` wants, for any biome of the game too. No world generates them.

A body sinks in `LIQUID_SYRUP` and wades slowly. Give `AkumaEffects.LIQUID_SYRUP_SPARED` to those who should not.

![The darkness grounds, deeper at each tier](../../assets/akumalib/lands/darkness-grounds-ripple.gif){ .akl-film }

![The plains before, the smoke land after](../../assets/akumalib/lands/smoke-land.png){ .akl-picture }

??? note "The blocks beside vanilla's"
    ![The blocks of the scorched and darkness lands beside vanilla's](../../assets/akumalib/lands/land-blocks.png){ .akl-picture }

## See also

- [Blocks placed for a while](../utilities/blocks.md): `TemporaryBlocks`, for a smaller change
- [Zones that change the ground](spreading-blocks.md)
- [Fog of a biome](../utilities/effects.md#shortsight)
