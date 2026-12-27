---
title: Register an entity
description: The four things every entity of an addon needs on Minecraft 1.21.1 and 1.20.1, and the entities AkumaLib has ready for you.
classes: []
---

# Register an entity

A projectile, a tornado, a creature, an NPC: each needs the same four things. Forget one, and it fails in its own way.

| You want | Use |
|---|---|
| an NPC that fights, from start to end | [Your first NPC](first-npc.md) |
| throw something that comes back, or that cuts again and again | [Projectiles](projectiles.md) |
| a tornado, a ball of water closed on somebody | [Tornadoes and spheres](tornadoes.md) |
| a rock torn from the ground, a mark on the ground | [Torn ground and marks](torn-ground.md) |
| a copy of the player, a squad | [Decoys and squads](decoys.md) |
| a small creature to catch, a trap | [Creatures to catch, traps](creatures.md) |
| a beast that is ready, on 1.21.1 | [Ready-made beasts](beasts.md) |
| an NPC with a face, clothes, a name | [NPCs: looks, clothes, names](npc-looks.md) |

## 1. Its type { #1-the-entity-type }

<!-- code: MyEntities#bone title="MyEntities.java" -->

Write the class between `<` and `>`, before the name of the method: without it, some compilers refuse the line.

| Builder | Size, unless you call `sized` | For |
|---|---|---|
| `createProjectileType(factory)` | 0.75 × 0.75 | what a technique throws |
| `createEntityType(factory)` | 0.6 × 1.8 | a tornado, a sphere |
| `createMobType(factory, category)` | 0.6 × 1.8 | a creature, an NPC |

## 2. Its register on the bus { #2-the-deferred-register-on-the-bus }

Once for all your entities:

<!-- code: EntityMod#main title="in your mod's constructor" -->

`init()` is an empty static method of `MyEntities`. Calling it loads the class in time.

!!! warning "The first entity of an addon"
    Without this line there is no error in the code: the game stops, or the entity does not exist, when you ask for it.

## 3. Its constructors { #3-two-constructors }

<!-- code: BoneProjectile#main title="BoneProjectile.java" -->

A creature or an NPC needs its health and speed too, or the game stops as it appears:

<!-- code: EntityEvents#attributes title="your listener, on the mod's bus" -->

[Where a listener goes](../core-concepts/index.md#where).

## 4. Its renderer { #4-a-renderer-and-a-layer-definition-for-a-custom-model }

<!-- code: EntityClient#main title="EntityClient.java, on the client" -->

`BoneModel` is a model made in Blockbench. One of the game's own needs no second method: `new SilverfishModel<>(context.bakeLayer(ModelLayers.SILVERFISH))`.

!!! danger "An entity without a renderer, a model without its layer"
    Both crash the game: the first when the entity comes into view, the second as the game starts.

## Give it a spawn egg

<!-- code: MyCreatures#egg title="MyCreatures.java" -->

It needs the items' register on the bus, and its model, `assets/mymod/models/item/hercules_beetle_spawn_egg.json`: `{"parent": "minecraft:item/template_spawn_egg"}`. The two colours are those of the egg.

## See also

- [The registry](../core-concepts/registry.md): the names, and all the registers
- [Your first technique](../getting-started.md)
