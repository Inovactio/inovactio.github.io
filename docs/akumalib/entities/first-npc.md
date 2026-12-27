---
title: Your first NPC
description: A whole fighter for Mine Mine no Mi on 1.21.1 and 1.20.1 - its class, its faction, its blows, its renderer, and how it comes into the world.
classes: []
---

# Your first NPC

A fighter of the Marine, from its class to the world: it strolls, goes for the enemies of its faction, and strikes them with a sword. All the code is here.

## 1. Its class

`OPEntity` is the base of Mine Mine no Mi's own fighters. It has a faction, a Doriki and a skin drawn from a list.

<!-- code: Sentry#main title="Sentry.java" -->

- `ModFactions` has the factions: `MARINE`, `PIRATE`, `BANDIT`, `BOUNTY_HUNTER`, `REVOLUTIONARY_ARMY`, `WORLD_GOVERNMENT`, `CIVILIAN`.
- A small number is a goal that comes first: a flight or a guard at 0, blows at 1, a stroll at 2.
- It uses a fruit only if the abilities of that fruit [say how](../utilities/npc-fruits.md#ability-goals-that-hold-on-an-npc).

!!! danger "The goals go behind `!level.isClientSide`"
    The client makes this class too, without a faction or goals.

## 2. Its type

<!-- code: MyNpcs#type title="MyNpcs.java" -->

In your mod's constructor, `MyNpcs.init()`, then `MyContent.REGISTRY.ENTITY_TYPES.register(modEventBus)`: once for all your entities.

## 3. Its health, and where it may stand

<!-- code: MyNpcEvents#main title="your listeners, on the mod's bus" -->

Without the first one, the game stops as the NPC appears. How to attach these two: [where the code of a page goes](../core-concepts/index.md#where).

## 4. Its renderer

<!-- code: MyNpcClient#main title="on the client" -->

The pictures go in `assets/mymod/textures/entity/`. For a wider or taller body, `new OPHumanoidRenderer.Factory<Sentry>(context, 1.2F)`, and the same `sized(0.72F, 2.16F)` on its type.

## 5. In the world

To try it: `/summon mymod:sentry`, beside a pirate: `/summon mineminenomi:pirate_grunt`.

!!! note "Whom it attacks"
    A Marine leaves marines, bounty hunters, the World Government and civilians alone. It goes for the others, and for you as long as you have not chosen a faction.

Then choose how players meet it:

| You want | Use |
|---|---|
| it appears by itself, outside | a file, below |
| it stands in your building, and comes back | [a spawn post](../utilities/spawn-posts.md) |
| an egg in the creative inventory | [a spawn egg](index.md#give-it-a-spawn-egg) |

```json title="data/mymod/creature_spawns/sentry.json"
{
  "entity": "mymod:sentry",
  "biomes": ["#minecraft:is_beach", "minecraft:plains"],
  "chance": 0.05,
  "group": { "min": 1, "max": 3 },
  "max_nearby": 3
}
```

[Every key of this file](creatures.md#spawning).

## Next

- [A face, clothes and a name for each](npc-looks.md)
- [Its Doriki, its health and its Haki, drawn between two figures](npc-looks.md#strength)
- [A Devil Fruit, or your own abilities](../utilities/npc-fruits.md)
- [Rounds, and blows from which it steps back](walking-onto-blocks.md)
