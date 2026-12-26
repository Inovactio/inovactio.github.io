---
title: Blade trees
description: Red trees of steel whose needles cut, one by one or as a whole forest from a seed. On Minecraft 1.21.1 only.
classes: [BladeForest, BladeTreeFeature]
---

# Blade trees

!!! note "Minecraft 1.21.1 only"
    They are not in AkumaLib 7.1.0, for 1.20.1.

<figure markdown>
[![The blade forest of Impel Down's level 1](../../mods/impel-down/places/level-1.webp){ loading="lazy" }](../../mods/impel-down/places/level-1.webp){ target="_blank" title="Open the picture full size" }
<figcaption>Impel Down's first level, grown by <code>BladeForest.KENJU</code>.</figcaption>
</figure>

Two blocks: `akumalib:blade_log`, and `akumalib:blade_leaves`, which slows and cuts whoever moves through it.

| You want | Use |
|---|---|
| one tree, now | `/place feature akumalib:blade_tree` |
| trees of my own blocks | [the feature](#one-tree-in-a-world-akumalibblade_tree) |
| a whole forest, in my terrain | [`BladeForest`](#a-forest-bladeforest) |

## One tree: the feature { #one-tree-in-a-world-akumalibblade_tree }

```json title="data/mymod/worldgen/configured_feature/blade_tree.json"
{
  "type": "akumalib:blade_tree",
  "config": {
    "log": {
      "type": "minecraft:simple_state_provider",
      "state": { "Name": "akumalib:blade_log", "Properties": { "axis": "y" } }
    },
    "needles": {
      "type": "minecraft:simple_state_provider",
      "state": { "Name": "akumalib:blade_leaves" }
    },
    "kinds": [
      { "weight": 5, "min_height": 6, "max_height": 9,
        "min_radius": 1, "max_radius": 2, "crown_base": 2 }
    ]
  }
}
```

Any block can be the log or the needles. `soil`, optional, changes the ground under the trunk.

`/place feature mymod:blade_tree` tries it. To make it grow in a biome, add a placed feature and a biome modifier that names it, as for any tree.

## A forest: BladeForest { #a-forest-bladeforest }

The same seed gives the same forest, tree by tree. You say where the ground is, and you write the blocks: in a world, or in a plan of yours.

<!-- code: BladeWood#main title="1.21.1 only" -->

One tree is tried on each square, here from −3 to 3 on both sides, 7 blocks each. `needle(x, y, z)`, if you override it, keeps a path clear.

`KENJU` is Impel Down's forest. For another one, `new BladeForest(kinds, cell, jitter, emptyPercent, glade, gladePercent, clearance)`:

| Value | Kenju's | What |
|---|---|---|
| `kinds` | three | the trees: weight, heights, radii, where the needles begin |
| `cell` | 7 | the side of a square |
| `jitter` | 3 | how wide the place for the trunk is, in blocks: with 3, one block to each side of the middle |
| `emptyPercent` | 10 | squares without a tree |
| `glade`, `gladePercent` | 12, 20 | the side of a glade, and how many are left bare |
| `clearance` | 2 | the gap between two crowns |

## See also

- [Terrain of your own](../worldgen/index.md)
