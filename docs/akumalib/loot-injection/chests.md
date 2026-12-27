---
title: Chests and village pools
description: Add your items to the chests of the game or of another mod with JSON files, and your buildings to another mod's villages.
classes: [AkumaJigsaw]
---

# Chests and village pools

| You want | Use |
|---|---|
| my item in the chests of dungeons | [three JSON files](#the-three-files) |
| my tree or my house in another mod's village | [`AkumaJigsaw`](#jigsaw) |
| my fruit in the Devil Fruit boxes | [the box files](devil-fruit-boxes.md), not this |

## In a chest { #the-three-files }

No Java. AkumaLib has the piece that is missing, `akumalib:roll_table`.

### 1. The list { #1-the-index }

=== "Minecraft 1.21.1"

    ```json title="data/neoforge/loot_modifiers/global_loot_modifiers.json"
    {
      "replace": false,
      "entries": ["mymod:simple_dungeon"]
    }
    ```

=== "Minecraft 1.20.1"

    ```json title="data/forge/loot_modifiers/global_loot_modifiers.json"
    {
      "replace": false,
      "entries": ["mymod:simple_dungeon"]
    }
    ```

!!! danger "`replace` stays at `false`"
    With `true`, the chests of all the other mods lose their additions.

### 2. Which chest { #2-the-modifier }

=== "Minecraft 1.21.1"

    ```json title="data/mymod/loot_modifiers/simple_dungeon.json"
    {
      "type": "akumalib:roll_table",
      "conditions": [
        {
          "condition": "neoforge:loot_table_id",
          "loot_table_id": "minecraft:chests/simple_dungeon"
        }
      ],
      "table": "mymod:inject/simple_dungeon"
    }
    ```

=== "Minecraft 1.20.1"

    ```json title="data/mymod/loot_modifiers/simple_dungeon.json"
    {
      "type": "akumalib:roll_table",
      "conditions": [
        {
          "condition": "forge:loot_table_id",
          "loot_table_id": "minecraft:chests/simple_dungeon"
        }
      ],
      "table": "mymod:inject/simple_dungeon"
    }
    ```

Without the condition, your items go in every loot table of the game: the chests, the monsters, the blocks.

### 3. What it adds { #3-the-table-it-rolls }

The folder is `loot_table` on 1.21.1, `loot_tables` on 1.20.1:

```json title="data/mymod/loot_table/inject/simple_dungeon.json"
{
  "type": "minecraft:chest",
  "pools": [
    {
      "rolls": 1,
      "conditions": [{ "condition": "minecraft:random_chance", "chance": 0.2 }],
      "entries": [{ "type": "minecraft:item", "name": "minecraft:diamond" }]
    }
  ]
}
```

One chest out of five has one.

For a Devil Fruit, put `"functions": [{ "function": "mineminenomi:fruit_already_exists" }]` on the entry, as Mine Mine no Mi does. Without it, a world with one fruit of each kind gets a second one.

| Nothing in the chest? | Look at |
|---|---|
| the modifier does nothing | the list of step 1: a file that is not in it is never read |
| the chest has its usual loot only | the name in `table`: a wrong one gives an empty table, without an error |
| the `functions` at the top of the table do nothing | write them in the pool |

`"mode": "compete"` puts your items first instead of last, for a container that keeps only one. In a chest, leave it out.

## In a village: AkumaJigsaw { #jigsaw }

A village is made of pools of pieces. A data pack can only replace the whole pool of another mod. This adds to it:

<!-- code: JigsawExamples#main title="your mod's constructor" -->

The first form places a placed feature, a tree for example: give it one without a biome or a rarity of its own. The number is its weight among the others. A pool that does not exist is skipped, with a line in the log.

## See also

- [Devil Fruit boxes](devil-fruit-boxes.md)
- [Terrain of your own](../worldgen/index.md)
