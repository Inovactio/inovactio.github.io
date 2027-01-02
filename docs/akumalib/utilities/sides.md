---
title: Friends, enemies, owners
description: Sides of your own in Mine Mine no Mi's factions, guards that remember a blow, creatures that serve a master.
classes: [FactionRules, MistakenEnemies, StrikeMarks, Masters, AllyCalls]
---

# Friends, enemies, owners

Mine Mine no Mi decides who is an enemy from the factions. These classes add your own rules to it, for every ability and every NPC at once.

## A side of your own { #factionrules }

One rule for your whole addon, registered once, in your mod's constructor:

<!-- code: TargetingExamples#rules title="in your mod's constructor" -->

When one addon says enemies and another says friends, they are enemies.

!!! warning "Asked thousands of times"
    Read a field or a map, nothing slower, and never call `isEnemy` from a rule: it would ask itself.

## Friends taken for enemies { #mistakenenemies }

`MistakenEnemies.register((attacker, target) -> ...)` only adds enemies. For a disguise or a madness: the NPCs then turn on their friends by themselves, and their blows land.

## Guards that remember a blow { #strikemarks }

`StrikeMarks` remembers when a player last struck one of yours, even through a pet, and after a death.

| Call | What it does |
|---|---|
| `StrikeMarks.watch(id, phase, (player, struck) -> key)` | once: which blows leave a mark. `null` for none |
| `StrikeMarks.last(player, id, key)` | the game time of the last one, `-1` if none |
| `StrikeMarks.mark(player, id, key)` | marks something else than a blow: a theft |
| `StrikeMarks.forget(player, id, key)`, `clear(player, id)` | forgives |

The phase is `TRIED` for every blow tried, or `LANDED` for those that hurt. Server side only.

## Creatures that serve a master { #masters }

Two powers must not fight over one creature. Say which ones yours holds:

<!-- code: TargetingExamples#claim title="in your mod's constructor" -->

and ask before you take one:

<!-- code: TargetingExamples#taken -->

| Call | Answer |
|---|---|
| `Masters.of(mob)` | its master's id, or `null` |
| `Masters.isTaken(mob, user)` | somebody else holds it |
| `Masters.serves(mob, user)` | it serves `user` |

Wolves, cats, horses and the creatures tamed by Mine Mine no Mi are known already. For a power that holds players: `claimPlayer`, `holderOf`, `isHeld`.

## Whom an ally goes for: `AllyCalls` { #allycalls }

*Since 7.5.0, on 1.21.1 only.* Tamed animals and summons go for whoever their master's abilities wound, [not only his fists](base-mod-fixes.md#technique-allies). The game's own `OwnerHurtTargetGoal` knows it already. In a goal of your own:

| Call | Instead of |
|---|---|
| `AllyCalls.lastStruck(master)` | `getLastHurtMob()` |
| `AllyCalls.lastStruckTimestamp(master)` | `getLastHurtMobTimestamp()` |

`AllyCalls.struck(user, body, core)` says it for an ability that harms without a wound.

## See also

- [Find a target](targeting.md)
- [Decoys and squads](../entities/decoys.md)
