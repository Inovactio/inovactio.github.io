---
title: Creatures to catch, traps
description: Add an insect, a lizard or a frog that flees players and is caught with a net, make it spawn, and add the trap that catches it.
classes: [CatchableCreature, CatchableFlyingCreature, CreatureReaction, CreaturePerch, CatchableCreatureRenderer, CreatureCaptureEvent, TrapBlock, TrapCatches]
---

# Creatures to catch, traps

A small creature that players catch rather than kill. You bring the model, the textures and the numbers.

| You want | Use |
|---|---|
| a creature that walks: a lizard, a frog | `CatchableCreature` |
| a creature that flies: a beetle, a bird | `CatchableFlyingCreature` |
| make it appear in the world | [a JSON file](#spawning) |
| a net | [`capture`](#capturing-it) |
| a trap | [`TrapBlock`](#declaring-a-trap) |

## Write one { #writing-one }

<!-- code: HerculesBeetle#main title="HerculesBeetle.java" -->

One that walks extends `CatchableCreature`, and its `createAttributes()` returns `createCatchableAttributes()`.

It sees players come, unless they sneak or are in creative: try it in survival. How it reacts:

| `getReaction()` | What it does |
|---|---|
| `FLEE` | keeps its distance, and calms down |
| `TAKE_OFF` | runs for 2 or 3 seconds, rises, and vanishes for good. A net can still catch it on the way |
| `ATTACK` | comes and strikes 3 times, then goes as `TAKE_OFF` |

| Override | If you say nothing | What |
|---|---|---|
| `float getFleeDistance()` | 6 blocks | how near a player may come |
| `getEscapeSpeed()` | 1.8 | how fast a `TAKE_OFF` runs |
| `getRareVariantChance()` | 0 | how often it is the rare one, variant 1 |
| `pickVariant(random)` | 0 or 1 | more than two variants |
| `getPerch()` | none | where it waits, still: `onSide(tag)` on a trunk, `onTop(tag, height)` on a flower |
| `getMaxAttacks()`, `getAttackDamage()`, `onAttackHit(target)` | 3, 1, nothing | for an `ATTACK` |
| `canLand()` | false | for a flying one: it comes down to rest |
| `canBeCapturedWith(tool)` | true | only with a certain tool |

!!! warning "Return a constant from `getReaction()`, `canLand()` and `getFleeDistance()`"
    The game asks before the fields of your class are set.

A creature on its perch leaves it when a player comes, when it is hurt, or when the block is broken. One creature to a block.

## Register it { #registering-it }

Its type, its health, its renderer, and where it may stand:

<!-- code: MyCreatures#type title="MyCreatures.java" -->

<!-- code: CreatureEvents#bus title="your listeners, on the mod's bus" -->

<!-- code: CreatureClient#main title="on the client" -->

The model needs [its layer](index.md#4-a-renderer-and-a-layer-definition-for-a-custom-model). However small it is, players see it from 48 blocks.

## Make it appear { #spawning }

This file works for any creature or NPC, not only for those to catch:

```json title="data/mymod/creature_spawns/hercules_beetle.json"
{
  "entity": "mymod:hercules_beetle",
  "biomes": ["#minecraft:is_jungle", "minecraft:forest"],
  "chance": 0.7,
  "group": { "min": 1, "max": 2 }
}
```

Every 5 seconds, for each player and each file, `chance` is drawn. Then a place is looked for on the surface, 16 to 48 blocks away.

| Key | If absent | What |
|---|---|---|
| `biomes` | everywhere | ids, or tags with `#` |
| `chance` | 0.5 | from 0 to 1 |
| `group` | 1 | how many together |
| `max_nearby` | 6 | never more than this around a player |
| `requires_sky` | true | outside: leaves are allowed over it |
| `altitude` | on the ground | `{"min": 6, "max": 12}`: that high, for a bird. Its placement must then ask for no ground: `NO_RESTRICTIONS`, and a rule of yours |
| `min_y`, `max_y` | none | the lowest and highest height |
| `time` | `any` | `day` or `night` |
| `underground` | false | in a cave, between `min_y` and `max_y`. Write `"requires_sky": false` too, or nothing appears |
| `dimensions` | the Overworld | a list of dimensions. Empty: all of them |

The rule `doMobSpawning` still holds. The usual biome modifiers work too, but they look for a place at any height: our beetle, which wants a trunk, is refused most of the time.

## Catch it { #capturing-it }

<!-- code: NetItem#main title="in your net" -->

What it gives is a loot table, `capture/<name>.json`: in `data/mymod/loot_table/` on 1.21.1, in `data/mymod/loot_tables/` on 1.20.1.

```json title="hercules_beetle.json"
{
  "type": "minecraft:gift",
  "pools": [
    {
      "rolls": 1,
      "entries": [{ "type": "minecraft:item", "name": "minecraft:honeycomb" }]
    }
  ]
}
```

Without the file, the creature is caught, and the player gets nothing.

To add to it, to refuse it, or to give experience to a [profession](../professions/index.md):

<!-- code: CreatureEvents#captured title="CreatureCaptureEvent" -->

### Let it go { #released-creatures }

<!-- code: CreatureEvents#release title="on the server" -->

A creature let go does not fear players and never disappears. Check `isReleased()` if it must not pay twice.

### A hunter's light step { #a-players-quiet-step }

<!-- code: CreatureEvents#quiet title="your mod's constructor" -->

## A trap { #declaring-a-trap }

A block that waits, then closes on a creature. The player comes back and takes it.

<!-- code: MyCreatures#trap title="MyCreatures.java" -->

A fifth argument, a [profession](../professions/index.md), keeps it for that trade. In your mod's constructor, register `BLOCKS`, and `ITEMS` for the block in hand.

The block turns with `facing` and changes with `caught`: two models, open and closed, and this file.

<!-- code: trap.json title="assets/mymod/blockstates/trap.json" -->

What it may catch:

```json title="data/mymod/trapping/hercules_beetle.json"
{
  "entity": "mymod:hercules_beetle",
  "weight": 10,
  "biomes": ["#minecraft:is_jungle"],
  "requires_sky": true,
  "traps": ["mymod:trap"]
}
```

`traps` and `biomes` may be left out: any trap, any biome of the Overworld. `dimensions` works as above, and `requires_sky` is false if absent. The catch goes through `capture`, with the same loot and the same event.

## See also

- [Ready-made beasts](beasts.md)
- [Register an entity](index.md)
- [Command and saved data](../professions/command-and-saves.md): the advancement of a capture
