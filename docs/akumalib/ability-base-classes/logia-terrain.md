# Logia terrain: `LogiaTerrainSpread`

The land round a Logia's user turning to its element while the technique is on: a forest, a swamp, a field of ice or of lava. It spreads column by column, in tiers, follows its user, and either stays for good or comes back at the end, as the server says ([`LogiaTerrain`](../core-concepts/awakenings.md#a-logia-awakening-that-reshapes-the-land)).

It is the engine of Missing Missing no Mi's Daishinrin (the Mori Mori no Mi's awakening), taken out so that every land-shaping Logia shares it. A logia gives four things: its ground, its blocks, its biome and its reach. The zone, the tiers, the wave, the biome, the saving, what it leaves and every way it ends are the class's.

## What to implement

`LogiaTerrainSpread` is not an ability. Your ability owns one and drives it, so the cast, the cooldown and what the land does to bodies stay yours.

```java
public class MySwampAbility extends Ability {

    private final Swamp swamp = new Swamp();

    private final ContinuousComponent continuousComponent = new ContinuousComponent(this, true)
            .addStartEvent((e, a) -> {
                if (e.level() instanceof ServerLevel level) {
                    this.swamp.start(e, level, LogiaTerrain.of(MyItems.NUMA_NUMA_NO_MI.get()) != LogiaTerrain.PERMANENT);
                }
            })
            .addTickEvent((e, a) -> {
                if (e.level().isClientSide()) {
                    return;
                }
                if (!this.swamp.standing(e)) {
                    // ended another way: its user's death, his leaving the world
                    this.continuousComponent.stopContinuity(e);
                } else if (this.swamp.tick(e)) {
                    // once a game tick: what the land does to the bodies on it, from this.swamp.land().tier(body)
                }
            })
            .addEndEvent((e, a) -> {
                if (!e.level().isClientSide()) {
                    this.swamp.end(e);
                }
            });

    private final class Swamp extends LogiaTerrainSpread {

        Swamp() {
            this.waits = new int[]{60, 200};
        }

        @Override
        protected LogiaTerrainLand land(LivingEntity user, ServerLevel level, boolean temporary) {
            LogiaTerrainTiers saved = temporary ? null : LogiaTerrainTiers.saved(level, "mymod_swamp");
            return new LogiaTerrainLand(user, level, temporary, saved, LogiaTerrainTiers.over(saved), this.down, this.up);
        }

        @Override
        public double radius(LivingEntity user) {
            // sized with its user, as every reach
            return AkumaSize.reachOf(user, MySwampAbility.INSTANCE.get(), 48.0D);
        }

        @Override
        protected boolean isGround(LivingEntity user, ServerLevel level, BlockPos ground, BlockState state) {
            return state.is(BlockTags.DIRT);
        }

        @Override
        protected void grow(LivingEntity user, ServerLevel level, int x, int z, BlockPos ground, int tier) {
            if (tier == 1) {
                this.place(user, ground, Blocks.MUD.defaultBlockState());
            }
        }

        @Override
        protected Holder<Biome> biome() {
            return MY_SWAMP_BIOME;
        }
    }
}
```

`grow` places through `place(user, at, state)`: a temporary land's blocks go into a `TemporaryBlocks` group and come back, a permanent one's are set for good. Both go through the base mod's placer with no bypass: protected areas and the griefing rule are kept. For a block that must be swapped and given back (grass to dirt under a tree), use `group(user).swap(user, at, state, RULE)` when `isTemporary()`.

## The shell: a land that really replaces the ground

*Since 7.1.0.* By default a land changes its columns' top block, which leaves dirt in sight on every slope. Set `shell = true` in the constructor and the land takes the **shell** of each column: every block of ground with a face on air, water, a plant or leaves, and the block under it. A cliff turns over its whole height, an overhang on its underside too. `isGround` is then asked only for a top block that is no ground at all (a pool's water), and the logia answers block by block:

```java
private final class Swamp extends LogiaTerrainSpread {

    Swamp() {
        this.shell = true;
    }

    @Override
    protected boolean owns(BlockState state) {
        return state.is(Blocks.MUD) || state.is(Blocks.PACKED_MUD);
    }

    @Override
    protected BlockState turns(LivingEntity user, ServerLevel level, BlockPos at, BlockState now, int tier, Face face) {
        // what the block is to be AT this tier, the tiers under it included: it is asked again at every tier
        return (face == Face.TOP ? Blocks.MUD : Blocks.PACKED_MUD).defaultBlockState();
    }

    @Override
    protected void tree(LivingEntity user, ServerLevel level, NaturalTrees.Tree tree) {
        tree.leaves().forEach(leaf -> this.turnTo(user, leaf, Blocks.AIR.defaultBlockState()));
    }
}
```

| Hook | Asked |
|---|---|
| `turns(user, level, at, now, tier, face)` | for every block of the shell: `Face.TOP` (open above), `Face.SIDE` (a wall or a ceiling), `Face.UNDER` (the layer under them). Null leaves the block |
| `owns(state)` | whether a block is one this land lays, ground or decor. A saved column whose ground is no longer the land's falls back to 0, so a later cast takes it again |
| `tree(user, level, tree)` | once a cast for each tree (`util/NaturalTrees`) on a column taking `treeTier` (the top tier by default). `plantedTrees = true` also takes the trees whose leaves never decay |
| `turnTo(user, at, state)` | yours to call: turns a block, or takes it out with air. Over another temporary land for a temporary one (`TemporaryBlocks.Group.cover`), for good for a permanent one |

What the shell takes and leaves:

- **The ground** is what the tags say, so a pack can tune it: `akumalib:logia_terrain` (the relief: soil, stone, sandstone, terracotta, ice, ores), `akumalib:logia_land_ground` (the ground the lands lay) and the land's own blocks. The column's ground is looked for under leaves, plants, a tree's wood, a mangrove's roots (they arch over the ground, and stay) and the other lands' decor.
- **What somebody built is left**: the walk stops at the first full block that is no ground, so a roof keeps what it covers (from a user in the open: see below), and a log that is no tree's keeps its column. `shellDepth` (2) is how deep under an open face it turns, `shellQuiet` (4) how many hidden blocks it passes before it stops.
- **The user's height counts block by block**: only the blocks within `down` and `up` of him turn. A column cut short is looked at again in place once he has walked or climbed.
- **Another land is ground**: a land turns the other lands' ground as the relief and takes their decor out first (`akumalib:logia_land_decor`). Temporary over temporary, the lands pile (see [`TemporaryBlocks`](../utilities/blocks.md#one-groups-block-over-anothers)): whichever ends first, each block comes back as it should. A permanent land's block set over a temporary one stays.
- **Structures**: those of `akumalib:logia_land_open` (a structure tag; the base mod's by default) have their ground taken - the soil with an open top and the layer under it - and nothing else: no wall, no rock, no tree. Every other structure is left whole.

## The driving

| Method | When |
|---|---|
| `start(user, level, temporary)` | the technique starts: a new land, which ends one the user still had |
| `standing(user)` | false once the land ended another way: stop the technique then |
| `tick(user)` | each tick; true when it grew, at most once a game tick |
| `end(user)` | the technique ends: a temporary land comes back, a group a tick, or at once if the user is dead |
| `land()` | this cast's `LogiaTerrainLand`: its `tier(body)`, `tiers()`, `blocks()` |
| `ticks()` | the ticks this cast has grown, for what the ability does every N ticks |

## How it spreads

- **The zone** is a disc of `radius(user)` round the user, which follows him, 127 blocks at most (`MAX_RADIUS`). The radius and the seed are the logia's to size with its user. The columns within `seed` blocks take tier 1 at once (`seedRadius(user, radius)`, to scale it with the user's size); farther out tier 1 runs from column to column, as a wave: a column takes it only beside one that holds it.
- **The wave's speed**: `speed` blocks a second, `speed` more for each `speedPer` columns of land already round the user, `speedMost` at most.
- **The tiers**: a column takes tier n+1 `waits[n - 1]` ticks after tier n, and only once its four neighbours hold tier n. The edge therefore stays a slope, one block a tier.
- **The cost**: the nearest columns first, `budget` a tick at most, within `budgetNanos`. The tiers are one byte a column and never touch the world.
- **The ground** is asked again at every tier, so what a player built since is left alone: the column's top block within `down` / `up` blocks of the user's height, your `isGround`, and blocks he may change there. A column that may not grow takes its tiers all the same, for this cast only, and changes nothing: the wave goes over it.
- **Under a roof** (a cave, a house, an overhang; *since 7.4.0*), while the user has one over him, each column's floor nearest his height is ground too, on top of what the land takes from the top of the world. The same rules hold for it: a floor of planks stays. It takes every tier the column holds as he comes under the roof, and the floors round him are looked at again once he has walked or climbed. `tier(body)` counts a body over such a floor with nothing between them, and not one on top of the hill. For what you read of your land yourself (a saved column in `fallsBackTo`, smoke, flames), ask `top(level, x, z)` instead of the height map.
- **The biome**: a column taking `biomeTier` turns its biome cells to `biome()`, from `biomeDown` under its ground to `biomeUp` over it. The chunks are sent again once a second. A permanent land cast again also paints over the biome another land gave its saved columns since: a land that lays no block (the smoke) has nothing else that tells.

## What it leaves

| `LogiaTerrain` | Blocks | Biome | Tiers |
|---|---|---|---|
| `PERMANENT` | stay | stays | saved with the world, where it grew only |
| `TEMPORARY` | come back | comes back | gone with the cast |
| `OFF` | the ability refuses the cast itself | | |

A **temporary** land comes back by every way it can end: the technique's end (a group a tick, within 3 ms), the user's death, logout and change of world (at once), a chunk that unloads (its own blocks and biome first, before it is saved), the server's stop. The biome ledger is shared by every land of every logia, so a second land over the first never takes the first for the place's own biome.

A **permanent** land writes its tiers in the world's saved ones (`LogiaTerrainTiers.saved(level, name)`, the file `data/<name>.dat`), only on the columns where it grew: a column it only went over may still grow at a later cast. A later cast goes on from there. Override `fallsBackTo(level, x, z, tier)` to grow again what is gone: Daishinrin drops a column whose tree was cut or burnt to the tier under that tree. It is asked at the cast, then each time the user has walked `walkEvery` blocks; `walked(user, level, reach)` is called at the same moment, for what your logia reads round him (Daishinrin reads the structures' footprints there).

## Settings

| Field | Default | Meaning |
|---|---|---|
| `topTier` | `3` | the tiers a column climbs |
| `waits` | `{100, 200}` | ticks on tier n before n+1, at `waits[n - 1]`: `topTier - 1` of them |
| `seed` | `8` | blocks round the user that take tier 1 at once |
| `speed`, `speedMost`, `speedPer` | `2`, `6`, `1000` | the wave, in blocks a second |
| `budget`, `budgetNanos` | `96`, 3 ms | columns changed a tick at most |
| `down`, `up` | `16`, `24` | the ground's reach under and over the user; a body's on the land |
| `biomeTier`, `biomeDown`, `biomeUp` | `2`, `8`, `24` | the tier that turns the biome, and how deep and high |
| `walkEvery` | `16` | blocks walked before `walked` and `fallsBackTo` are asked again |
| `shownMost` | `6` | particle bursts or sounds a tick, through `show()` |

## An addon's own land and tiers

`LogiaTerrainLand` works as it is. Extend it for what your clients must be told when the user steps in or out of his land (`onInside(boolean)`): Missing's `MoriForest.Forest` sends a packet there, for Edayari's branches. `LogiaTerrainTiers` may be extended too, to keep a type of your own over a save file you already have: Missing's `MoriTiers` reads its file through `LogiaTerrainTiers.read(tag, new MoriTiers())`.

## The library's lands: blocks and biomes

Five lands come with the library, for any logia that wants them (Missing's Ame Ame no Mi and Pasa Pasa no Mi; the scorched land, for a fire or magma logia; the darkness land and the smoke land). They hold no fruit's logic: what a land does to bodies stays its ability's, read from `land().tier(body)`.

| Land | Biome (`AkumaBiomes`) | Blocks (`AkumaBlocks`) |
|---|---|---|
| Green candy | `akumalib:green_candy_land` | `hardened_syrup`, `dark_hardened_syrup` (clear, as honey), `liquid_syrup` (sunk into to half its height and waded through slowly, as powder snow; never flows; no swimming, drowning or suffocating; a body marked `AkumaEffects.LIQUID_SYRUP_SPARED`, which the land lays on its user and allies, wades at full speed), `crystal_sugar`, `candy_cane` (a pillar on three axes), `sugar_crystals`, `syrup_pad` (lies on water as a lily pad: what this land makes of another land's lily pads) |
| Paper | `akumalib:paper_land` | `paper_block`, `written_paper`, `crumpled_paper`, `paper_stack`, `paper_sheets` (a carpet), `book_cover` |
| Scorched | `akumalib:scorched_land` (ash-grey grass and leaves, a smoky orange sky, no rain, ash and embers in the air: the particle `AkumaParticles.SCORCHED_ASH`) | `charred_ground`, `ash`, `embers` (a faint light), `charred_log` (a pillar on three axes, for the trees); none of them burns. Its small flames are the library's `still_flame` (`StillFlames`, see [blocks](../utilities/blocks.md)), decor to the other lands |
| Darkness (*since 7.3.0*) | `akumalib:darkness_land` (near-black grass and leaves, a black sky and a black fog that ends at 16 blocks ([`BiomeFog`](../utilities/effects.md#shortsight)), no rain, black smoke with a purple fringe in the air: the particle `AkumaParticles.DARKNESS_SMOKE`, which never glows) | `darkness_ground`, `deep_darkness`, `swallowing_darkness` (a black ground that ripples, deeper at each tier; the last one a whirl), `blackened_log` (a pillar on three axes, for the trees); none of them burns |
| Smoke (*since 7.3.0*) | `akumalib:smoke_land` (ash-grey grass and leaves through the biome's colours, a washed-out sky, a white-grey fog that ends at 24 blocks ([`BiomeFog`](../utilities/effects.md#shortsight)), the white ash of the basalt deltas in the air, a low wind and the hiss of fumaroles, no rain) | none: smoke smothers the land, it does not turn it. The land works through the biome (`biomeTier = 1`) and the `tree` hook (its leaves taken at `treeTier = 2`, bare trunks left); `turns` answers null. Its fumaroles are the addon's particles. Its `owns` answers the relief (`LogiaTerrainSpread.TERRAIN`), so that a permanent land's saved columns stay its own. A bare trunk is no tree to `NaturalTrees`: at a later cast its column is left as a build's |

<figure markdown>
![The darkness land](../../assets/akumalib/lands/darkness-land.png){ loading="lazy" }
<figcaption>The darkness land: the plains before, the land after (blackened trees, black smoke with a purple fringe), the darkness ground close.</figcaption>
</figure>

<figure markdown>
![The smoke land](../../assets/akumalib/lands/smoke-land.png){ loading="lazy" }
<figcaption>The smoke land: the plains before, the land after, its fog ending at 24 blocks (the stands are 2, 6 and 12 blocks away). No block is turned but the leaves.</figcaption>
</figure>

<figure markdown>
![The darkness land's blocks beside vanilla's](../../assets/akumalib/lands/land-blocks.png){ loading="lazy" }
<figcaption>The new blocks beside vanilla's. Logs, left to right: mangrove, crimson stem, the charred log, dark oak, the blackened log (new). Back row (vanilla): mud, deepslate, sculk, coal block, blackstone, obsidian. Front row: the charred ground, then the swallowing darkness, the deep darkness and the darkness ground (new).</figcaption>
</figure>

<figure markdown>
![The three darkness grounds rippling](../../assets/akumalib/lands/darkness-grounds-ripple.gif){ loading="lazy" }
<figcaption>The darkness grounds ripple slowly, deeper at each tier; the swallowing darkness whirls.</figcaption>
</figure>

- The biomes are data files (`data/akumalib/worldgen/biome/`) with the plains' creatures and no features: no world generation places them, only an ability does. `AkumaBiomes.holder(level, key)` gives the holder for `biome()`.
- Every paper block burns as planks do (`BurningBlock`): fire spreads over a paper land and burns it, permanent or not. A temporary land still comes back whole: `TemporaryBlocks` gives a burnt swapped block its old block back at the end, though the game's fire tells no event.
- Each block drops itself and is in the library's creative tab. Textures: 16 px, drawn in the style of the vanilla textures since 1.14 (a short palette a texture, no noise); no tool in this repository writes them.

## Tests

`LogiaTerrainShellGameTests` drives two lands with a shell: a mountain higher than the land reaches, with a cliff and an overhang (no block of the old land left in sight, counted from the world), a hut and a post left alone, a tree given to the logia, a structure left or its ground taken, the floor of a cave, of a cave found again and under a roof of planks, and the two lands over one another, temporary and for good, in both orders. Its ticks and its end are timed in the log (`[PERF-logia-shell]`).

`DarknessSmokeLandsGameTests` drives a darkness land and a smoke land as an addon would write them, temporary then permanent: the darkness ground deeper at each tier, a tree blackened, the biome turned; the smoke land changing no block but the leaves; everything back, or kept. `logiaTerrainShellTakesADarknessLand` has another land take a darkness land.

`LogiaTerrainSpreadGameTests` drives a logia of its own, frost (snow at tier 1, the snowy plains at tier 2, ice at tier 3), by hand: the wave and the slope, the waits, nothing grown over stone, everything given back when temporary, and when permanent the blocks and biome kept, the saved tiers only where it grew, and the ice grown again at a second cast. Daishinrin's own tests (`DaishinrinGameTests`, Missing) cover the rest at full size: the death, the logout, the size of the user, the cost of a tick at radius 64.
