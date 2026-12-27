---
title: "NPCs: goals"
description: Make an NPC walk its rounds, strike and step back, keep its fists still during a technique, and stay in a form long enough.
classes: [WalkOntoGoal, HitAndRunGoal, HeldMelee, FormHold]
---

# NPCs: goals

!!! note "Minecraft 1.21.1 only"
    These four classes are not in AkumaLib 7.1.0, for 1.20.1.

| You want | Use |
|---|---|
| walk onto a block, then onto another | [`WalkOntoGoal`](#walkontogoal) |
| strike, go away, come back | [`HitAndRunGoal`](#hitandrungoal) |
| no punch in the middle of a technique | [`HeldMelee`](#heldmelee) |
| keep a form for a while | [`FormHold`](#formhold) |

For the goal that uses an ability, see [NPCs with a Devil Fruit](../utilities/npc-fruits.md#ability-goals-that-hold-on-an-npc).

## Walk onto a block: WalkOntoGoal { #walkontogoal }

A guard on his rounds, a waiter, a prisoner on his way out.

<!-- code: RoundsGoal#main title="RoundsGoal.java, 1.21.1 only" -->

It stops **on** the block. The game's own `moveTo` stops on the one beside it, and an NPC that waits to have arrived then waits for ever.

When there is no way, it waits, and searches again.

| Override | Usual answer | For |
|---|---|---|
| `on(target)` | its feet are in that block | a wider arrival, for a crowd |
| `fellShort(target, times)` | nothing | give up, or break a wall |
| `widens()` | false | a longer search when the first one fails: answer true, and override `path(target, wide)`, which makes it when `wide` is true |
| `maySearch()` | true | fewer searches at once, with many walkers |

## Strike and go away: HitAndRunGoal { #hitandrungoal }

<!-- code: FightGoals#away title="where you build the ability, 1.21.1 only" -->

| Setting | If you say nothing | What |
|---|---|---|
| `setNear(blocks)` | 3 | how close it fights |
| `setStay(ticks)` | 50 | how long, before it goes |
| `setFar(blocks)` | 10 | how far it goes |
| `setSpeed(share)` | 1.2 | how fast, against its walk |
| `setGiveUp(ticks)` | 60 | the longest it walks away |
| `setRest(ticks)` | 60 | the time before it may go again |

In a corner, with nowhere to go, it stays and fights. For an NPC that flies, see [`NpcFlight`](../utilities/npc-fruits.md#how-npc-fruit-users-fly).

## No punch during a technique: HeldMelee { #heldmelee }

An NPC goes on punching while it charges or gallops. Say when it must not:

<!-- code: FightGoals#held title="1.21.1 only" -->

It still walks and looks at its target. Only the punch waits.

## Keep a form: FormHold { #formhold }

An NPC that changes its form after each blow looks broken. Say how long it keeps each one:

<!-- code: FightGoals#form title="1.21.1 only" -->

| Constant | Seconds | For |
|---|---|---|
| `HEART`, `HEART_LONG` | 30, 40 | the form the fruit is about |
| `MAIN` | 20 | a form to fight in. The time of a form you did not declare |
| `SHORT`, `BURST` | 15, 10 | a charge, a way to move |

Then ask before you take it off:

<!-- code: FightGoals#leave title="1.21.1 only" -->

`usable` says whether a technique of that form can still be used. The answer is yes when the time is over and none can. `FormHold.foe(mob, last)` gives its target, or the last one while it lives, within 64 blocks: when it answers `null`, drop the form at once. A player is never held.

## See also

- [NPCs with a Devil Fruit](../utilities/npc-fruits.md)
- [Forms and their techniques](../core-concepts/morph-gates-and-stats.md)
