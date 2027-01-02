---
title: Logia lands
description: Turn the land around a Logia into its element - a swamp, a forest, a field of ice - in a wave that follows its user and can come back at the end.
classes: [LogiaTerrainSpread, LogiaTerrainLand, LogiaTerrainTiers, LogiaLandAbility, MoltenLand, FrozenLand, LandPeaks, LogiaBorder, LogiaBorderLine, LogiaBorders, LogiaBordersClient, AkumaBiomes, SkyAurora]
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

### The whole awakening, ready made: `LogiaLandAbility` { #logialandability }

*Since 7.5.0, on 1.21.1 only.* The cast on the ground, the land, a second press, the end and its cooldown. You write what is your fruit's own:

```java
public class SwampAwakening extends LogiaLandAbility {

    /** The fruit, who has it awakened, the ability, how far the land goes, how far at once. */
    public static final Lands<SwampAwakening> LANDS = new Lands<>(
            () -> BuiltInRegistries.ITEM.getKey(MyItems.SWAMP_FRUIT.get()), MyFruit::isAwakened,
            () -> INSTANCE.get(), () -> 48, 8.0D);

    private final Swamp swamp = new Swamp();

    public SwampAwakening(AbilityCore<SwampAwakening> core) {
        // in ticks: the cast, the longest it stands, the cooldown. Then the two messages of a refused press
        super(core, LANDS, 40, 2400, 6000.0F, NOT_AWAKENED, TURNED_OFF);
    }

    @Override
    protected LogiaTerrainSpread spread() {
        return this.swamp;
    }

    @Override
    protected void pressedAgain(LivingEntity user) {
        this.finish(user);
    }

    @Override
    protected void landTick(LivingEntity user, ServerLevel level, int ticks) {
        if (ticks % 80 == 0) {
            this.enemies(user, 2).forEach(body -> this.bog(user, body));   // those on tier 2 and more
        }
    }

    @Override
    protected void landEnds(LivingEntity user, ServerLevel level, boolean due) {
        // due: its time is over, or the user ended it. False: it was taken from them
    }
}
```

- The user [stands still](../core-concepts/charges.md#stillcast) during the cast. Cut short, it brings no land.
- It asks the awakening and the server's setting by itself. NPCs never use it, unless `isForNpcs()`.
- `finish(user)` ends it with its last blow, `stop(user)` without.
- The rest of your kit asks the `Lands`, on the server: `LANDS.of(user)`, `LANDS.isOnAFoes(body, tier, near)`.
- For the land, extend `LogiaLandAbility.Spread`, or give any `LogiaTerrainSpread`.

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
| `ragged` | `0` | *since 7.5.0, on 1.21.1*: [an edge with coves](#ragged), up to this many blocks deep |
| `sparesItsOwn` | `false` | *since 7.5.0, on 1.21.1*: its magma and its lava burn neither the user nor their friends |

The radius is 127 blocks at most.

### Without `shell` { #without-shell }

For a land that only adds things on the ground, snow or plants. `turns`, `owns` and `tree` are never asked. Answer `isGround(...)`, `false` by default, and place the blocks in `grow(...)`: `place(user, pos, state)` puts one down, and the land gives it back if it must.

### An edge that is no circle { #ragged }

*Since 7.5.0, on 1.21.1 only.* With `ragged = 6.0D`, the land comes in by up to 6 blocks in places, always the same ones. A body in a cove is not on the land: ask `land().tier(body)`, never a distance. For a low relief along the edge, set `edgeWidth` too and override `onEdge(user, level, ground, in)`.

## What it takes, what it leaves

- **Taken**: soil, stone, sand, terracotta, ice, ores, and the ground of other lands. The block tag `akumalib:logia_terrain` lists them, and a pack can change it.
- **Left**: what players built. A roof keeps what it covers, and a floor of planks stays a floor.
- **Structures** are left whole. Those of the structure tag `akumalib:logia_land_open`, Mine Mine no Mi's own by default, lose their soil only.
- **In a cave or a house**, the floors around the user turn too. *Since 7.4.0, on 1.21.1.* Ask `top(level, x, z)` for the height of the ground, not the game's height map.

A **temporary** land comes back whatever ends it: the technique, a death, a logout, a chunk that unloads, the server's stop. When two lands overlap, each block comes back as it should.

A **permanent** land remembers its tiers with the world, under the name given to `saved(level, name)`: a later cast goes on from there. Override `fallsBackTo(level, x, z, tier)` to grow again what a player cut.

## Lands ready to use { #the-librarys-lands-blocks-and-biomes }

AkumaLib has blocks and biomes for five lands, and two more [that come whole](#whole-lands). The biome goes in `biome()`, the ground blocks in `turns(...)`. The things that stand on the ground, canes, crystals, stacks, sheets, go in `grow(...)` with `place`. The two logs go in `tree(...)` with `turnTo`.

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

## Two lands that come whole { #whole-lands }

*Since 7.5.0, on 1.21.1 only.* `MoltenLand` and `FrozenLand` choose their blocks themselves. You give `land(...)` and `radius(...)`, as for the swamp above, and keep what the land does to bodies.

| Tier | `MoltenLand`, biome `MOLTEN_LAND` | `FrozenLand`, biome `FROZEN_LAND` |
|---|---|---|
| 1 | a dark crust, thin veins of magma | plates of ice, snow between them, water frozen on top |
| 2 | wider veins, trees charred | trees caught in ice, waves frozen where they stood |
| 3 | up to three volcanoes | three or four clusters of ice needles |

- **Nobody is caught**: nothing rises close to a body, and water stays open over a swimmer.
- `volcanoes()` and `needles()` list what stands, `onVolcano` and `onNeedles` are called as one is done.
- `volcanoes.follow = true`, in the constructor: three in the world at most, and they follow the user.
- `lava = true`, for the molten land: real lava in the mouths and in up to four pools, which smoke for a second before they open. It never flows, lights nothing, and spares the user's side.
- `drifts`, for the frozen land with a [ragged edge](#ragged) and an `edgeWidth` of 8 or more: layers of snow gathered along the edge, low enough to walk over. 0, the default, for none.

**A shape of your own** on the top tier, a pillar, a crystal: `LandPeaks` finds its place, raises it and takes it back. Give it a `LandPeaks.Shape`.

!!! note "Blocks that builders use too"
    A land that lays blackstone, basalt or another common block lists it in the block tag `akumalib:logia_land_laid`. It then only owns those it laid, and leaves a keep of blackstone alone.

### An aurora in the sky { #skyaurora }

*Since 7.5.0, on 1.21.1 only.* A biome of the tag `akumalib:aurora` has one every night, as the frozen land does. For a technique, by day too, on the client:

```java
// its strength, from 0 to 1; how far it is unfolded; from its colours to white
SkyAurora.add((level, eye, partialTick) -> new SkyAurora.Show(strength, open, white));
```

## Two lands that meet: `LogiaBorders` { #borders }

*Since 7.5.0, on 1.21.1 only.* Two lands cover each other, the last one over the first. To make a pair stop face to face instead, with a strip of ground between them:

```java
public final class ReedBank extends LogiaBorder {
    public ReedBank() {
        super(ResourceLocation.fromNamespaceAndPath("mymod", "reed_bank"));
    }

    @Override
    protected BlockState ground(LogiaBorderLine line, ServerLevel level, BlockPos at, BlockState now, LogiaTerrainSpread.Face face) {
        return face == LogiaTerrainSpread.Face.TOP ? Blocks.GRAVEL.defaultBlockState() : null;   // null: the world's own block
    }
}

LogiaBorders.declare(DuneLand.class, Swamp.class, new ReedBank());   // once, in common setup
```

- The line is straight, halfway between the two users, and never moves. Past it, a land does not grow and counts for nothing.
- It goes when a land ends, or ten seconds after one of the users went too far from it.
- `width` is 5 blocks. `tick(line)` runs each tick: a wind along it, a sound. To draw it: `LogiaBordersClient.of(id)`.
- A pair nobody declared is as before. A server turns all borders off with `logiaLandBorders = false`.

## See also

- [Blocks placed for a while](../utilities/blocks.md): `TemporaryBlocks`, for a smaller change
- [Zones that change the ground](spreading-blocks.md)
- [Fog of a biome](../utilities/effects.md#shortsight)
- [Lava that spares its side](../utilities/blocks.md#hot-ground), without a land
- [Logia bodies](../utilities/logia-dodge.md#mattertravelability): travel through your own matter
