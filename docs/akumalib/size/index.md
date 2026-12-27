---
title: Follow the user's size
description: Giants, tiny races and big forms - what grows by itself, and what to call for the rest. AkumaSize and SizeScale.
classes: [AkumaSize, SizeScale]
---

# Follow the user's size

A player can be a giant, a tiny Tontatta, or a man in a dragon's body. AkumaLib grows their abilities with them. Write your figures for a normal player, and call `AkumaSize` for the few things you do by hand.

## What grows by itself { #free }

As long as you go through these, there is nothing to do:

| What | Through |
|---|---|
| reach and areas | `RangeComponent`, `AkumaAim`, and the classes of these pages |
| damage | `DealDamageComponent`, `hurtBurst` with a component |
| projectiles: their size, reach and damage | the base mod's projectiles |
| explosions | `AbilityExplosion` |
| searches for bodies written by hand (`getEntitiesOfClass`) | your ability, while it runs |
| cooldowns, a little longer | `CooldownComponent` |
| the figures of a tooltip | the components' own lines |

## What you do by hand { #hand }

<!-- code: SizeExamples#hand title="in your ability" -->

- **A list for pushes.** An ability that throws a body with a speed of its own goes in `data/akumalib/tags/abilities/size_pushes.json`. Without it, a giant throws no farther than a man.
- **A list for moves.** One that throws its **user** goes in `size_moves.json`. Not those built on `MoveAbility`, `DiveStrikeAbility` or `RushThroughAbility` (1.21.1).
- **A list for those that must not grow.** Haki, a weapon's technique, a fixed amount, a heal: `size_exempt.json`.

```json title="data/akumalib/tags/abilities/size_pushes.json"
{ "values": [ "mymod:tail_sweep" ] }
```

More, for zones, blocks and grabs written by hand: [Hits and sizes written by hand](written-sizes.md).

## By how much { #factors }

<!-- code: SizeExamples#factor -->

A body four times a man's size reaches and strikes twice as far and as hard: the square root of its size, up to 3. A body shrunk by an effect keeps a man's figures. One made small by its race or by the slider reaches less far, but hits as hard.

| Family | Grows |
|---|---|
| `REACH`, `DAMAGE`, `KNOCKBACK`, `MOVEMENT` | square root of the size, up to 3 |
| `EXPLOSION` | cube root, up to 2 |
| `COOLDOWN` | slowly, up to 1.5 |

A **hybrid** counts as a man, unless its form is [declared bigger](forms.md).

## Read a size { #reading }

<!-- code: SizeExamples#read -->

Never read the attribute itself: past 4 times a man, what forms and effects add counts less and less, and only `SizeScale` knows it.

??? note "Good to know"
    - A size goes from 0.0625 to 16. From 0.05 on 1.20.1.
    - `SizeScale.suspend(entity)` and `resume(entity)`, on both sides, stop AkumaLib from sizing a body that something else sizes. On 1.20.1, set `SizeScale.SUSPEND_FLAG` in its persistent data.
    - `AkumaSize.addFactorScale((entity, family) -> 0.5F)`, once, changes the factors in a state of your own: a giant bent under a low roof.
    - An ability made for one big form, whose figures are already that form's, goes in `size_form_made.json`, so that it does not grow twice.
    - `AkumaSpawnSize.growInFlight(entity, factor)` grows a projectile on its way. `ItemDrawScale.set(stack, 2)` draws an item bigger.

## See also

- [Forms that grow](forms.md): a form bigger than a man
- [Register a race](../utilities/races.md): a race's own size
- [What SIZE does to a body](body.md): the body, its walk, its health, every setting
