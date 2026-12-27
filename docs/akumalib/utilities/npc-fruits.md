---
title: NPCs with a Devil Fruit
description: Make NPCs use your fruit's abilities, give a fruit to an NPC, and set how often pirates, troops and animals have one.
classes: [NpcStyles, NpcAbilityGoals, NpcFlight, ApproachFlightGoal, MobFruitUsers, NpcSmiles, NpcFruitAura, NpcFruitRewards, FruitUserWater, NpcRokushiki, NpcPacing, NpcGriefing]
---

# NPCs with a Devil Fruit

Mine Mine no Mi can give fruits to its captains: raise its setting "Open World Fruit Users Chance", which is 0 at first. For your fruits to be among them, tell how an NPC uses each ability.

| You want | Use |
|---|---|
| an NPC to use my ability | [a goal](#ability-goals-that-hold-on-an-npc) |
| test it | [`/akumalib npcfruit`](#akumalib-npcfruit) |
| give a fruit by code | [`NpcStyles.giveFruit`](#akumalib-npcfruit) |
| an NPC that flies | [`NpcFlight`](#how-npc-fruit-users-fly) |
| more fruit users in the world | [the settings](#settings) |

## Tell how an NPC uses it { #ability-goals-that-hold-on-an-npc }

<!-- code: NpcFruitExamples#goal title="where you build the ability" -->

An ability without a goal is never used by an NPC, and a fruit without one goal is never given to it.

| `NpcAbilityGoals.` | For an ability that |
|---|---|
| `CloseMelee` | strikes someone near |
| `Shot` | throws one thing |
| `Repeater` | throws several |
| `Area` | hits all around |
| `Dash`, `Jump` | rushes, leaps |
| `ActiveGuard`, `AntiProjectile` | guards, stops a shot. `GuardWrapperGoal`, a class of its own: guards once it has just been struck |
| `ActiveBuff` | helps its user for a while |
| `Morph` | is a form |

- How far from its target: `setActivationDistance` for `CloseMelee`, `setMinDistance` and `setMaxDistance` for `Shot`, `Area`, `ActiveGuard` and `Morph`. The others have their own distances: a dash from 15 blocks, a leap from 4 to 15.
- Each one does what the goal of the same name does in Mine Mine no Mi, and ends when the ability does. `limit(ticks)` sets the longest it may hold: 600 if you say nothing. `Shot` and `AntiProjectile` have none. Call it before the distances.
- `NpcAbilityGoals.offGlobalCooldown(goal)`: for an ability that never gets its turn.

In the ability itself, an NPC does not look where it aims as a player does. For an ability that both may use, take `NpcAbilityGoals.inSight` in place of [`AkumaAim.inSight`](targeting.md#firstinsight): for a player it is the same.

<!-- code: NpcFruitExamples#aim title="in the ability" -->

## Try it: the command { #akumalib-npcfruit }

```text
/akumalib npcfruit <targets> <fruit>    gives it, and lists the abilities it will use
/akumalib npcfruit <targets> clear      takes it off
```

The same by code:

<!-- code: NpcFruitExamples#give title="on the server" -->

The fruit and its goals are kept after a restart: give it once, in `finalizeSpawn`, as [Your first NPC](../entities/first-npc.md) does.

!!! note "Try it on yourself, in survival"
    Against a zombie or another monster, an NPC uses no ability.

!!! note "A Zoan on a cow"
    A creeper or a cow has no human body for a hybrid. It can only take a Zoan as the whole animal, and only if an addon says how, with `NpcStyles.registerBeastFruits`. The entities that count as human are in the tag `akumalib:humanoid_fruit_users`.

## An NPC that flies { #how-npc-fruit-users-fly }

On 1.21.1, on the passive that makes your fruit fly:

<!-- code: NpcFlightExamples#goal title="1.21.1 only" -->

It fights on the ground. It takes off only for a target it cannot reach on foot, or that stays too far, and lands beside it.

To circle over its target instead:

<!-- code: NpcFlightExamples#orbit title="1.21.1 only" -->

`APPROACH` and `ORBIT` work. The other behaviours are not written yet, and fly as `APPROACH`. To change its distances, return an `ApproachFlightGoal` yourself: `setRange`, `setLandWithin`, `setPatience`, `setSpeed`, `setGiveUp`, `setRest`.

On 1.20.1, give it `FlightAbilityWrapperGoal::new`.

## The settings of a server { #settings }

All in [`akumalib-server.toml`](../core-concepts/index.md#server-file). Your fruits follow them with nothing to write.

### Who has a fruit { #troops-with-devil-fruits }

| Setting | Default | Who |
|---|---|---|
| `troopFruitGruntChance` | 0 % | grunts: fruits of tier 1, the wooden box. Tier 2 is the iron one, 3 the golden one |
| `troopFruitBruteSniperChance` | 0 % | brutes and snipers: tiers 1 and 2 |
| `mobFruitChance` | 0.01 % | any animal or monster that spawns by itself: tier 1. Not in water, not a boss |
| `npcSmileChance` | 0 % | pirates, with a failed [SMILE](smiles.md) |

- There are many more troops than captains: start low, 0.5 % for grunts and 2 % for the others.
- A Logia comes 4 times less often than another fruit.
- With one fruit per world, a taken fruit is skipped, and an NPC takes no fruit away from the players.
- No fruit is dropped.

By code: `MobFruitUsers.draw(mob)`, `NpcSmiles.draw(mob)`.

### What it gives { #a-fruit-user-is-worth-the-fight }

| Setting | Default |
|---|---|
| `npcFruitAura` | true: a few specks around it, red for a Paramecia, yellow for a Logia, green for a Zoan |
| `npcFruitDorikiTier1`, `2`, `3` | 2, 3, 4 times the Doriki of the kill |
| `npcFruitBellyTier1`, `2`, `3` | the same for the Belly |
| `npcFruitBountyTier1`, `2`, `3` | the same for the bounty |

### How it fights { #readable-fights-against-npcs }

| Setting | Default | What |
|---|---|---|
| `npcCooldownMultiplier` | 1.5 | its cooldowns, against a player's |
| `npcWindUpTicks` | 10 | it stops and warns before a leap, a dive or a blow all around |
| `npcAbilityGapTicks` | 40 | the time between two abilities |
| `npcAbilityGriefing` | false | whether it may break blocks |
| `npcRokushiki` | true | a captain knows 0 to 3 Rokushiki, a notorious NPC 0 to 2, instead of 3 and more. The weights are beside it |

Three lists for your abilities, in `data/akumalib/tags/abilities/`. The folder is `akumalib`, not the id of your mod: `npc_wind_up.json` and `npc_no_wind_up.json` force the warning or spare it, `npc_no_gap.json` skips the wait. They are written like any tag.

!!! note "An addon that breaks blocks by itself"
    `AkumaProtection.canBreakBlocksAt(entity, pos)` answers for an NPC too. A change you give back goes in `NpcGriefing.temporarily(() -> ...)`, which must return whether it was made.

### Water { #npc-fruit-users-keep-out-of-water }

A fruit user cannot swim: such an NPC goes round the water, does not leap into it, and gets out of it at once. There is nothing to set.

## See also

- [NPCs: goals](../entities/walking-onto-blocks.md)
- [Spawn posts](spawn-posts.md)
- [SMILEs](smiles.md)
