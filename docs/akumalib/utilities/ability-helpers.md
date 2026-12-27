---
title: Small helpers
description: Later ticks, moments passed once, cooldowns shared, abilities stopped at death, guards broken, claws that count as blades.
classes: [AkumaTickQueue, TimeMarks, ServerScopedMap, AbilityLifecycle, SharedCooldowns, CooldownFamily, GatedUnlocks, SixPowersTechniques, AbilityProgress, GuardBreaks, CutResistantBody, BodyCutEvent, GuardBreakEvent, BareHand, IBladedHandsAbility, AbilityIdList, VisualBolts, TechniqueSource, Techniques, Smash, Holds, SparedFalls, GroundLayers]
---

# Small helpers

## Time

### Later { #tick-queue }

<!-- code: HelperExamples#queue -->

For a second blow after a first one: dealt inside the event of the first, the game would ignore it. On the server only.

### At a moment, once { #timemarks }

On a slow server, an ability's time jumps: `time == 5` may never be true. `TimeMarks` passes each moment once:

<!-- code: HelperExamples#marks title="in your ability" -->

### Things to remember while the server runs { #serverscopedmap }

<!-- code: HelperExamples#map -->

A plain `static` map keeps the entries of one world when the player opens another. `ServerScopedMap.create()` is the same without the players.

## The life of an ability { #life }

<!-- code: HelperExamples#setup title="in your mod's constructor" -->

| Line | What it does |
|---|---|
| `AbilityLifecycle.stopOnDeath` | ends your running abilities when their user dies. The base mod does not, and what they put in the world stays |
| `SharedCooldowns.link` | two abilities share one cooldown, even with one of the base mod |
| `GatedUnlocks.recheck` | asks again, every 5 seconds, whether these abilities are unlocked, for the players you name |

- `CooldownFamily.of(...)`: abilities that share a cooldown **and** cannot run together. `free` in `addCanUseCheck`, `spend(user, this, cooldown)` at the cast.
- `AbilityLifecycle.noGravity(entity)` and `endNoGravity(entity)`: a float that does not last forever when the server stops in the middle.
- `AbilityLifecycle.grantSoftLanding(entity, key)`: the next fall of the next 20 seconds is free. Spend it with `useSoftLanding` in your fall event. Shorter: `SparedFalls.spare(entity, ticks)`.

### For a pose { #abilityprogress }

How far an ability is, on either side:

<!-- code: HelperExamples#progress -->

### A fruit's own Six Powers { #sixpowerstechniques }

*Since 7.2.0, on 1.21.1 only.* A Zoan's version of Shigan or Soru, for whoever learnt the real one:

- `SixPowersTechniques.afterSixPowers(hasFruit, ShiganAbility.INSTANCE)` is its unlock check;
- `SixPowersTechniques.knowsSixPowers(...)`, in `addCanUseCheck`, stops the NPCs who did not learn it;
- `SixPowersTechniques.recheck(hasFruit, MyVariant.INSTANCE)`, once, gives it soon after the lesson, and takes it back.

## Guards and blades { #guards }

### Bare hands that count as a sword { #ibladedhandsability }

Claws, sickle nails: while they are out, techniques that need a sword work with an empty hand.

<!-- code: ClawsAbility#main title="ClawsAbility.java" -->

`IBladedHandsAbility.isActive(entity)` tells whether anybody's hands are blades now.

### Claws that ignore the sword in hand { #barehand }

*Since 7.4.0, on 1.21.1 only.* The base mod adds the damage of a held sword to every cut. For claws, needles or a blade of the fruit:

<!-- code: GuardExamples#bare -->

### Break a guard { #guardbreaks }

*On 1.21.1 only.* The target's guard stops, and stays locked for the time you give. A player's shield goes on its cooldown too.

<!-- code: GuardExamples#break -->

It returns whether there was a guard, and posts a `GuardBreakEvent`.

### A body hard to cut { #cutresistantbody }

*Since 7.3.0, on 1.21.1 only.*

<!-- code: GuardExamples#hard -->

- `heavyAt(18F)`: a cut of 18 real health points or more goes through. 12 unless you change it. `through(0.5F)`: how much of it.
- `hakiOnly()`: only Armament Haki goes through.
- Fists, arrows and fire are not concerned. The item tag `akumalib:blades` says what a blade is.
- `BodyCutEvent` comes at each cut: a spark, a sound.

## Others

| Class | What it does |
|---|---|
| `VisualBolts.strike(level, at)` | a lightning bolt for the eyes and ears: no fire, no harm |
| `AbilityIdList` | a list of abilities in a data file, that data packs can change. *Since 7.4.0, on 1.21.1* |
| `TechniqueSource` | a blow to which the base mod adds neither the fist nor the held weapon |
| `Techniques` | `isRunning(entity, core)`, `endDash` |
| `Smash` | breaks through blocks with every rule of the base mod |
| `Holds` | carries a held body beside its holder, never into blocks |
| `GroundLayers` | lays a thin layer on the ground, column by column, for a while |
| `MatterSource` | a technique made of a matter: taken from the ground around, or from the bag |
| `BaseModAccess` | three private fields of the base mod: the pose of a flight, the thrower of a projectile, the wait of a volley |
| `AkumaCrafting.crafter()` | who is crafting, in a recipe that depends on it. *On 1.21.1* |
| `EffectKinds.is(effect, SomeEffect.class)` | whether an effect is of that class: `instanceof` is never true for it *on 1.21.1* |

## See also

- [Every class](../classes.md)
- [Rays and heavy work](rays-and-heavy-work.md): spread a long job over several ticks
