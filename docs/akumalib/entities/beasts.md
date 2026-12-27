---
title: Ready-made beasts
description: Six wild beasts and a dragon model that AkumaLib already has, how to put them in the world, make them guards, or write your own.
classes: [WildBeast, BeastKeeper, BeastMove, BeastBar, BeastLeash, DragonThirteenModel]
---

# Ready-made beasts

Six beasts, with their model, their moves and their egg, on **1.21.1 only**. And [a dragon to draw](#dragon-thirteen), on both versions.

| Sphinx | Basilisk | Manticore |
|---|---|---|
| ![The Sphinx](../../mods/impel-down/mobs/sphinx.png){ width="240" loading="lazy" } | ![The Basilisk](../../mods/impel-down/mobs/basilisk.png){ width="240" loading="lazy" } | ![A Manticore](../../mods/impel-down/mobs/manticore.png){ width="240" loading="lazy" } |
| **Venomous spider** | **Puzzle scorpion** | **White wolf** |
| ![A venomous spider](../../mods/impel-down/mobs/venomous-spider.png){ width="240" loading="lazy" } | ![A puzzle scorpion](../../mods/impel-down/mobs/puzzle-scorpion.png){ width="240" loading="lazy" } | ![A white wolf](../../mods/impel-down/mobs/white-wolf.png){ width="240" loading="lazy" } |

| Id | What it does |
|---|---|
| `akumalib:sphinx` | a boss that lies still until disturbed: claw, charge, a slam that breaks the floor |
| `akumalib:basilisk` | a boss, half rooster, half snake: bite, tail, cry |
| `akumalib:manticore` | hunts in packs: claw, pounce |
| `akumalib:venomous_spider` | bite, leap, and its poison |
| `akumalib:puzzle_scorpion` | two or three after the same prey join into a centipede |
| `akumalib:white_wolf` | hunts in packs: bite, leap |

They are [Impel Down's beasts](../../mods/impel-down/beasts.md). In code, their types are in `AkumaBeasts`.

## Put them in the world { #wild }

No biome has them. Use a file, as for [any creature](creatures.md#spawning), or a [spawn post](../utilities/spawn-posts.md):

```json title="data/mymod/creature_spawns/white_wolves.json"
{
  "entity": "akumalib:white_wolf",
  "biomes": ["#minecraft:is_taiga"],
  "chance": 0.2,
  "group": { "min": 2, "max": 4 }
}
```

The place where a beast appears is its home, and it hunts around it. It attacks players in survival, and whoever strikes it.

## Make them your guards { #kept }

Say which ones are yours, whom they attack, and how strong they are:

<!-- code: GuardBeasts#main title="GuardBeasts.java, 1.21.1 only" -->

<!-- code: GuardBeasts#register title="1.21.1 only" -->

Three more, if you need them: `navigation(beast)` for another way to walk, `seenBy(beast, player)` for who sees it, `mends(beast, pos)` when the blocks it breaks must come back.

## Write your own { #your-own-beast }

1. Extend `WildBeast`. Its constructor takes how far it goes from its home. Call `hunt(MyBeast.class)` in yours: it then spares its own kind.
2. For each move, extend `BeastMove`, and register it with `BeastMove.register(registry, id, name, factory)`. `strike(beast)` is the blow.
3. In its constructor, on the server, give each move its goal: `this.goalSelector.addGoal(2, this.closeMove(MY_MOVE.get(), 2.5F, MY_MOVE_ID))`, within 2.5 blocks. `this.chase(1.3D)` makes it run at its prey.
4. `act(move, ticks)` starts the pose of a move, for your model. In `serverTick()`, call `countMove()`, or the first move never ends.

It leaps by itself at a prey it cannot walk to. `BeastLeash.arm(this)` adds a roar, `BeastBar` the health bar of a boss.

??? note "Your mod had one of these beasts before AkumaLib"
    Keep the worlds of your players: give the old ids to the new ones with `addAlias` on your registers, for the entity, its egg and its abilities. Give the old names of the saved values with `WildBeast.renameSavedKey(old, WildBeast.PLACE)`. And claim the old ones in `claims`: it receives what was saved.

## The dragon of Punk Hazard { #dragon-thirteen }

A model and its texture, without an entity: draw it on yours. It is on both versions.

<!-- code: DragonRenderer#main title="in the renderer of your entity" -->

| Value of `animate` | At 1 |
|---|---|
| `roar` | reared up, jaw open, wings spread |
| `strike` | head and neck down in front |

Make them go up and down yourself. The last number of `renderToBuffer` is the opacity: lower, it is a ghost. On 1.21.1 it is the first two digits of the colour.

## See also

- [Creatures to catch](creatures.md)
- [NPCs: goals](walking-onto-blocks.md)
