---
title: Replace a fruit, second fruit
description: Remake a fruit of Mine Mine no Mi with your own item and kit, and let some players hold a second Devil Fruit. FruitReplacements and SecondFruits.
classes: [FruitReplacements, SecondFruits]
---

# Replace a fruit, second fruit

| You want | Use |
|---|---|
| your own version of a fruit of Mine Mine no Mi, instead of the original | [`FruitReplacements`](#fruitreplacements) |
| a player who holds two fruits | [`SecondFruits`](#secondfruits) |

## Replace a fruit: `FruitReplacements` { #fruitreplacements }

*Since 7.2.0, on 1.21.1 only.* Register your fruit as any other, then say which one it replaces:

<!-- code: MyReplacements#declare -->

AkumaLib does the rest:

- **The original is hidden**: boxes, creative tabs, JEI, commands, NPCs and the encyclopedia only know yours. In a box, yours takes the original's place and its weight.
- **What players have is converted**: the fruit they ate, the ones in their bags, in the chests they open and on the ground, and the world's record of taken fruits.
- **Mine Mine no Mi's own checks still work**: when its code asks for the original, the owner of yours answers yes.

A server can keep an original. Then yours is hidden and converted, the other way round:

```toml title="akumalib-server.toml"
[replacedFruits]
keptFruits = ["mineminenomi:kame_kame_no_mi"]
```

### The player's bar { #a-recreated-fruits-own-abilities }

`declareAbility`, *since 7.4.0*, is one line for each ability: the original first, yours after. Your ability takes the slot of the original, and the other slots do not move. Without it, the slot is left empty.

What an ability keeps besides its slot, a stock or a mode, is yours to carry over: do it in `EntityJoinLevelEvent` at `EventPriority.HIGHEST`, before the conversion.

### When your code names a fruit

<!-- code: MyReplacements#ask -->

`replacedBy(fruit)` gives the fruit that replaces it, or empty.

Mine Mine no Mi's code asks for one item by its name: the straw doll, when Ope Ope's *Mes* takes a heart. If you remake the doll, declare yours. For any other item, this changes nothing.

<!-- code: MyReplacements#item -->

### What it leaves

- The item tags of your fruit, such as `mineminenomi:logia`, are yours to write.
- `/give` can still make the original: it is converted within a second.
- An id that another mod saved, or a fruit inside a structure file, is read as it is. Pass it to `live`.

## A second fruit: `SecondFruits` { #secondfruits }

A player who eats two fruits dies. Say who may hold a second one, and AkumaLib does the rest. Race's cyborgs use it.

<!-- code: SecondFruitExamples#holder title="once" -->

The next fruit this player eats becomes the second one. It is only asked then: when the player loses the right to it, call `take` yourself.

<!-- code: SecondFruitExamples#use -->

| Rule | |
|---|---|
| two powers at most | the Yami counts, when the server lets it sit beside another fruit |
| the kit | all of it but the [awakening](../core-concepts/awakenings.md). The player's own awakening does not strengthen it |
| never | the Yomi, a fruit already held, a second one without a first |
| a [SMILE](smiles.md) | may be the second fruit too. `SecondFruits.smile(player)` reads it |
| a death | lost, unless Mine Mine no Mi's "Keep Devil Fruit" is on |
| one fruit per world | it is counted as the main one |

`canTake(player, fruit)` answers without giving. `give(player, fruit)` gives it by code, with the same rules, and does not write the world's record: eating does.

### The Yami, remade by an addon { #recreated-fruits }

*Since 7.3.0, on 1.21.1 only.* Mine Mine no Mi's option "Yami power" lets the Yami sit beside another fruit. A fruit that replaces the Yami takes this place too. `SecondFruits.liveYami(ModFruits.YAMI_YAMI_NO_MI)` gives the one that stands.

## See also

- [Read a player's fruit](devil-fruits.md)
- [Devil Fruit boxes](../loot-injection/devil-fruit-boxes.md)
