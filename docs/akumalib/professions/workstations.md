---
title: Workstations and gathering
description: A block where a trade makes its recipes, fruits and crops that only a trade picks well, and what JEI and EMI show of them.
classes: [WorkstationBlock, ProfessionRecipe, Workstations, ProfessionCraftEvent, RecipeItem, HangingFruitBlock, ProfessionCropBlock, ProfessionBlockItem, ProfessionSeedsItem, ProfessionDrops, LootSummary, CreatureHabitats, BiomeNames]
---

# Workstations and gathering

| You want | Use |
|---|---|
| a kitchen, a forge, with its recipes | [`WorkstationBlock`](#declaring-a-workstation) |
| a recipe to be found first | [`RecipeItem`](#recipes-to-be-learned) |
| a fruit on a tree, a crop | [`HangingFruitBlock`, `ProfessionCropBlock`](#gathering) |
| a sapling that only a farmer plants | [`ProfessionBlockItem`](#professionblockitem) |
| the drops of a trade in JEI and EMI | [`ProfessionDrops`](#what-a-profession-gets-in-jei-and-emi) |

## A workstation { #declaring-a-workstation }

<!-- code: MyKitchen#main title="MyKitchen.java" -->

Load the class in your mod's constructor, and put `RECIPE_TYPES`, `RECIPE_SERIALIZERS`, `BLOCKS` and `ITEMS` on the bus. The screen, the menu and the crafting are AkumaLib's, and JEI and EMI show the recipes.

The player sees every recipe, sorted by level: a dark shape while his level is too low, a shape with no name until he makes it once.

### Its recipes { #writing-recipes }

`data/mymod/recipe/` on 1.21.1, `data/mymod/recipes/` on 1.20.1:

=== "Minecraft 1.21.1"

    ```json title="fish_soup.json"
    {
      "type": "mymod:cooking",
      "level": 5,
      "xp": 20,
      "ingredients": [
        { "item": "minecraft:cod" },
        { "item": "minecraft:cod" },
        { "item": "minecraft:bowl" }
      ],
      "result": { "id": "minecraft:rabbit_stew", "count": 1 }
    }
    ```

=== "Minecraft 1.20.1"

    ```json title="fish_soup.json"
    {
      "type": "mymod:cooking",
      "level": 5,
      "xp": 20,
      "ingredients": [
        { "item": "minecraft:cod" },
        { "item": "minecraft:cod" },
        { "item": "minecraft:bowl" }
      ],
      "result": { "item": "minecraft:rabbit_stew", "count": 1 }
    }
    ```

- 1 to 36 ingredients. One needed twice is written twice.
- A recipe far below the level of the player gives less: 10 % less for each level past the tenth.

### Change what is made { #hooking-the-craft }

<!-- code: MyKitchen#craft title="ProfessionCraftEvent" -->

`event.getIngredients()` gives a copy of what is about to be used. The event can be refused.

### A recipe to find { #recipes-to-be-learned }

With `"learned": true`, the recipe is hidden until the player reads it on an item. Register a `RecipeItem`, then `RecipeItem.of(item, recipeId)` makes the stack that teaches it. `AkumaProfessions.learn(player, recipeId)` teaches it by code.

## Fruits and crops { #gathering }

### A fruit under the leaves: HangingFruitBlock { #hangingfruitblock }

<!-- code: MyFarm#fruit title="MyFarm.java" -->

It grows in four stages (`age`, 0 to 3), is picked with a click, and grows again. Those of the trade always get it, sometimes two, with the experience. The others spoil it half of the time.

To put it on your trees, use `minecraft:attached_to_leaves` in the tree's `decorators`, with a random `age`.

### A crop: ProfessionCropBlock { #professioncropblock }

<!-- code: MyFarm#crop title="MyFarm.java" -->

The same rule when it is harvested ripe. Write its loot table too, `loot_table/blocks/bitter_grass.json` (`loot_tables` on 1.20.1): without it the harvest is empty. `ProfessionSeedsItem` keeps the seeds for the trade; the last number is the level it takes, and may be left out.

### A block for one trade: ProfessionBlockItem { #professionblockitem }

`new ProfessionBlockItem(block, properties, profession, 10)` is a block that only this trade places, from level 10. `.or(other, 20)` lets a second trade place it. Creative players and dispensers always can.

## In JEI and EMI { #what-a-profession-gets-in-jei-and-emi }

What the trade gets, and from what:

<!-- code: MyFarm#drops title="your mod's constructor" -->

| Helper | What it gives |
|---|---|
| `LootSummary.summarize(server, table)` | the outputs of a loot table, with their chances |
| `CreatureHabitats.describe(server, type)` | where a [creature](../entities/creatures.md) lives, in words |
| `BiomeNames.lines(server, ids, tags)` | the names of biomes |

## See also

- [Professions](index.md)
- [Talent webs](talent-webs.md)
