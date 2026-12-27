---
title: Passives
description: Bonuses under a condition, an aura, blows by sprinting, a gauge on the screen. Four base classes, and AttributeBonusHelper.
classes: [ConditionalStatPassiveAbility, AuraAbility, RunningSmashAbility, GaugePassiveAbility, AttributeBonusHelper, AkumaGauge]
---

# Passives

A passive is registered as any ability, with `AbilityType.PASSIVE`: see `INSTANCE` in the first example. It then goes in the list of its fruit, with a `load` line. For a race, it is [a line in the passive](../utilities/races.md#own-techniques) that says who has it.

| You want | Use |
|---|---|
| a bonus while a condition holds: on sand, at night, in the rain | [`ConditionalStatPassiveAbility`](#conditionalstatpassiveability) |
| to act on whoever stands near | [`AuraAbility`](#auraability) |
| to hurt what the user sprints into | [`RunningSmashAbility`](#runningsmashability) |
| a number that fills and empties, shown on the screen | [`GaugePassiveAbility`](#gaugepassiveability) |
| a user who survives a deadly blow a few times | `ExtraLivesAbility`: write `onLifeLost` |
| a bonus from an ability that is no passive | [`AttributeBonusHelper`](#a-bonus-from-anywhere) |

## A bonus under a condition { #conditionalstatpassiveability }

Faster on sand, and stronger too on red sand. For a bonus that always holds, `getCurrentTier` returns 1.

<!-- code: SandWalkerPassive#main title="SandWalkerPassive.java" -->

- `getCurrentTier` says how much of the condition holds, from 0 to `getMaxTier()` (1 unless you change it). At tier 1 of 2, a bonus is worth half.
- `fromTier(2)`: only from tier 2. `unscaled()`: whole at once.
- `onActiveTick(entity, tier)` and `onInactiveTick(entity)`: particles, counters.
- `describeState(name, state, colour)` makes a tooltip line.

Water and seastone switch a fruit's passives off: the bonus goes with them, by itself.

!!! warning "Do not ask `entity.onGround()`"
    It blinks while the player sprints or climbs a step, and the bonus with it. Look at the block below, as here.

!!! warning "A tooltip does not know the tier"
    It is drawn by the player's game. Work the condition out again there.

## An aura { #auraability }

<!-- code: ChillAuraAbility#main title="ChillAuraAbility.java" -->

- Allies are left out, unless `canAffectAlly()` returns `true`. `shouldSkipTarget(owner, target)` leaves out others.
- `spawnHitParticles` and `spawnAmbientParticles` draw it, the second every `getParticleTickInterval()` ticks (10).

!!! danger "An aura that hurts"
    Give it a `DealDamageComponent`, and add it with `this.addComponents(...)` in the constructor: without that line the damage never lands, and nothing says so. Strike with `hurtTarget`.

## Blows by sprinting { #runningsmashability }

<!-- code: HornRunAbility#main title="HornRunAbility.java" -->

What the user runs into is hurt and thrown aside, at most twice a second. `setDamage`, `setArea` and `setHasKnockback` change it on the way. A damage of 0 turns it off.

## A gauge { #gaugepassiveability }

<!-- code: RageGauge#main title="RageGauge.java" -->

It is saved, sent to the player and drawn for you.

| Method | What for |
|---|---|
| `getValue()`, `getMax()`, `getFillRatio()` | read it |
| `add(user, amount)`, `setValue`, `fill` | fill it |
| `spend(user, amount)`, `drain(user)` | take some, or all: `drain` returns what there was |
| `gaugeText()`, `gaugeColour()`, `shouldRenderGauge(player)` | how it looks, and when it shows |
| `onValueChanged(user, before, after)` | a sound as it gets full |

`AkumaGauge.draw(...)` draws the same gauge for a number you keep elsewhere.

## A bonus from anywhere { #a-bonus-from-anywhere }

`AttributeBonusHelper` puts a bonus on a body and takes it off, as often as you like:

<!-- code: BonusExamples#kept -->

!!! danger "Every tick, not once at the start and once at the end"
    This bonus is saved with the body. Put on at the start and taken off at the end, it stays for good if the player leaves in between.

For a bonus that changes while an ability runs, one that is never saved:

<!-- code: BonusExamples#transient -->

Give each bonus its own id. With the same id on the same attribute, `add` refuses a second one and never changes the amount; `setTransient` replaces the first.

## See also

- [Forms: stats and locks](../core-concepts/morph-gates-and-stats.md): the bonuses of a form
- [Effects on a body](../utilities/effects.md)
- [Damage](../core-concepts/damage.md)
