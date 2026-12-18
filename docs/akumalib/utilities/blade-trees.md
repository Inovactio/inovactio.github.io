# Blade trees

!!! note "AkumaLib 7.3.0, on 1.21.1 only"
    New in AkumaLib 7.3.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

*Since 7.3.0 (#1342).* The blade trees of Impel Down's level 1, the Crimson Hell, shared: red conifers of steel whose needles cut what moves through them. Spaced apart, with glades and a ragged edge, their needles starting two or three blocks up so that one walks under them.

<figure markdown>
[![The blade forest of Impel Down's level 1](../../mods/impel-down/places/level-1.webp){ loading="lazy" }](../../mods/impel-down/places/level-1.webp){ target="_blank" title="Open the picture full size" }
<figcaption>The blade forest of Impel Down's level 1, grown by <code>BladeForest.KENJU</code>.</figcaption>
</figure>

## The blocks

- `akumalib:blade_log`: a black trunk, a pillar on three axes (axe, `minecraft:logs`).
- `akumalib:blade_leaves` (`BladeLeavesBlock`): needles of steel. No collision; a body inside is slowed and cut while it moves, as in a sweet berry bush. Persistent from the start and never recounts its distance to a trunk, so a forest written without updates stays as it was written. Dropped only to shears (hoe, `minecraft:leaves`).

Both are in vanilla's Natural Blocks tab. Impel Down remaps its old ids, `inoimpel:blade_log` and `inoimpel:blade_leaves`, to them.

## A forest: `BladeForest`

A forest is drawn by the place and a seed alone, never by a random draw: the same trees at every generation. It holds no game type: the trees are written through a `BladeForest.Ground` you give, a world or a plan of your own.

```java
BladeForest.KENJU.grow(-13, 13, -13, 13, seed, new BladeForest.Ground() {
    @Override
    public int floor(int x, int z) {
        // where a trunk stands from (the block over its soil), or NO_TREE
        return inMyForest(x, z) ? groundY(x, z) : BladeForest.NO_TREE;
    }

    @Override
    public boolean roomy(int x, int z) {
        // a crown may spread over this column (asked round each trunk, its radius and one more)
        return inMyForest(x, z);
    }

    @Override
    public boolean empty(int x, int y, int z) {
        return isAir(x, y, z);
    }

    @Override
    public boolean needle(int x, int y, int z) {
        // optional: keep a way bare under the crowns
        return !onMyTrail(x, z);
    }

    @Override
    public void set(int x, int y, int z, BladeForest.Part part) {
        // SOIL under the trunk, LOG, NEEDLES
        write(x, y, z, part);
    }
});
```

`grow(gx0, gx1, gz0, gz1, seed, ground)` tries one tree on each square from `gx0` to `gx1` and `gz0` to `gz1`, the square `g` round `g * cell`. The settings are the record's own fields:

| Setting | Kenju | What it does |
|---|---|---|
| `kinds` | three, below | the kinds of tree, drawn by their weights |
| `cell` | 7 | the side of the square each tree is tried on |
| `jitter` | 3 | how many places across a trunk may stand in its square's middle |
| `emptyPercent` | 10 | the squares in a hundred left without a tree |
| `glade` | 12 | the side of a glade's square |
| `gladePercent` | 20 | the glade squares in a hundred left bare |
| `clearance` | 2 | the gap between two crowns' discs, spikes aside |

Each `BladeForest.Kind(weight, minHeight, maxHeight, minRadius, maxRadius, crownBase)`; Kenju's are a tall narrow spire (8, 18-25 high, radius 2, needles from 3), a fir in tiers (7, 11-15, radius 3, from 2) and a young one (5, 6-9, radius 1-2, from 2). A crown is a cone in tiers up to two blocks over its trunk, a spike out along each axis on a tier's first layer, a narrower layer every third; it is narrowed until it fits where `roomy` allows and keeps its clearance from the crowns already grown, and a needle never touches another tree's wood.

The ragged edge is the host's: Impel Down's `floor` refuses a trunk near the forest's edge by a depth that wobbles every three blocks. `BladeForest.KENJU` must keep giving Impel Down the very forest it had: `BladeForestGameTests.kenjuIsTheForestItWas` holds its checksum.

## One tree in a world: `akumalib:blade_tree`

`BladeTreeFeature` is a registered feature: one blade tree at the origin, its kind, height and radius drawn by the feature's random, on a floor whose top face is sturdy, its needles only where the place is air or something a tree replaces. Its configuration:

```json
{
  "type": "akumalib:blade_tree",
  "config": {
    "log": { "type": "minecraft:simple_state_provider", "state": { "Name": "akumalib:blade_log", "Properties": { "axis": "y" } } },
    "needles": { "type": "minecraft:simple_state_provider", "state": { "Name": "akumalib:blade_leaves" } },
    "soil": { "type": "minecraft:simple_state_provider", "state": { "Name": "minecraft:netherrack" } },
    "kinds": [ { "weight": 5, "min_height": 6, "max_height": 9, "min_radius": 1, "max_radius": 2, "crown_base": 2 } ]
  }
}
```

`soil` is optional (none keeps the ground). AkumaLib ships `akumalib:blade_tree` as a configured feature with Kenju's three kinds: `/place feature akumalib:blade_tree` grows one. The forest's spacing is `BladeForest.grow`'s, for a host that writes its own plan; a biome of blade trees is planned (#1342).
