---
title: Read a player's fruit
description: Which Devil Fruit somebody ate, whether it is a Zoan and transformed, and how to give a form to a body that has no ability for it.
classes: [AkumaDevilFruits, ExternalMorphs]
---

# Read a player's fruit

## What did they eat? { #akumadevilfruits }

<!-- code: FruitReading#read -->

| Call | Answer |
|---|---|
| `fruit(entity)` | the fruit it ate, if any |
| `hasFruit(entity, id)` | did it eat this one? |
| `isZoan(entity)` | is it a Zoan: plain, ancient, mythical or artificial? |
| `isMorphed(entity)` | is it in a form right now, a Zoan's or any other? |
| `resetCooldowns(entity)` | ends the cooldowns of its equipped abilities, and gives how many there were |

A [SMILE](smiles.md) that worked counts as the Zoan it copies. One that failed counts as no fruit.

!!! warning "The main fruit only"
    A [second fruit](replaced-fruits.md#secondfruits) is read with `SecondFruits.of(player)`. And when an addon may have [replaced](replaced-fruits.md#fruitreplacements) the fruit you ask for, ask with `hasFruit(entity, FruitReplacements.live(id))`. *1.21.1*

!!! note "The item tag `mineminenomi:zoan`"
    It leaves the artificial Zoans out. `isZoan` counts them.

## Give a form from outside { #externalmorphs }

A curse that turns a player into a toy, a power that makes somebody a child: the body gets a form, and has no ability for it. `ExternalMorphs` puts it on and shows it to everyone, those who come later too.

<!-- code: FruitReading#set -->

Mine Mine no Mi drops such a form after a death, another dimension or a new login. Say who must keep it, and the player gets it back:

<!-- code: FruitReading#keep title="once, in your mod's constructor" -->

`has(entity, morph)` tells whether it is on.

## See also

- [Forms: stats and locks](../core-concepts/morph-gates-and-stats.md)
- [NPCs with a Devil Fruit](npc-fruits.md)
