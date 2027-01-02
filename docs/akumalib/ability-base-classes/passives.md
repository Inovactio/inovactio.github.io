---
title: Passives
description: Bonuses under a condition, an aura, blows by sprinting, a gauge on the screen, lives to spare, wounds that close, and AttributeBonusHelper.
classes: [ConditionalStatPassiveAbility, AuraAbility, RunningSmashAbility, GaugePassiveAbility, ExtraLivesAbility, SuspendedDeaths, ClosingWoundsAbility, FightClock, AttributeBonusHelper, AkumaGauge]
---

# Passives

A passive is registered as any ability, with `AbilityType.PASSIVE`: see `INSTANCE` in the first example. It then goes in the list of its fruit, with a `load` line. For a race, it is [a line in the passive](../utilities/races.md#own-techniques) that says who has it.

| You want | Use |
|---|---|
| a bonus while a condition holds: on sand, at night, in the rain | [`ConditionalStatPassiveAbility`](#conditionalstatpassiveability) |
| to act on whoever stands near | [`AuraAbility`](#auraability) |
| to hurt what the user sprints into | [`RunningSmashAbility`](#runningsmashability) |
| a number that fills and empties, shown on the screen | [`GaugePassiveAbility`](#gaugepassiveability) |
| a user who survives a deadly blow a few times | [`ExtraLivesAbility`](#extralivesability) |
| wounds that close by themselves | [`ClosingWoundsAbility`](#closingwoundsability) |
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

## Lives to spare: `ExtraLivesAbility` { #extralivesability }

A gauge of lives. A deadly blow takes one instead of killing, except the last one, the void and `/kill`.

```java
public class SpareLives extends ExtraLivesAbility {

    public SpareLives(AbilityCore<SpareLives> core) {
        // 3 lives, two names for the save, and how long "just lost" lasts
        super(core, 3, "lives", "lostAt", 30);
    }

    @Override
    protected void onLifeLost(LivingEntity user, long now) {
        // its look, its sound
    }
}
```

In your `LivingDeathEvent` at the priority `HIGHEST`, call `ExtraLivesAbility.savesFromDeath(event, lives, 1.0F)`: the last number is the health left. At `LOWEST`, call `lives.reset(user)`, for a death that was real.

**A moment before the return**, *since 7.5.0, on 1.21.1 only*. The body stays down, and its enemies may still finish it:

| Override | Default | What it does |
|---|---|---|
| `waitTicks()` | `0` | how long it stays down. It acts no more, keeps its items, and creatures leave it alone |
| `endsWait(user, source, waited)` | `false` | the blows that kill it for good meanwhile, however small |
| `onWaitOver(user, back)` | nothing | it is back, or dead |

A player who leaves the game while down dies of it. `isWaiting()` and `waitLeft(now)` answer on every client, for your drawing. `SuspendedDeaths.isWaiting(body)` asks it of anybody.

## Wounds that close: `ClosingWoundsAbility` { #closingwoundsability }

*Since 7.5.0, on 1.21.1 only.* Part of each blow comes back over three seconds. The gauge pays one point for each hundredth of the whole health, so it plays the same at 20 health points and at 2,500. A blow above the health left still kills.

```java
public class MyRegeneration extends ClosingWoundsAbility {

    public MyRegeneration(AbilityCore<MyRegeneration> core) {
        // 100 points: one whole life. A fight is over after 600 ticks without a blow
        super(core, 100.0F, "points", 600);
    }

    @Override
    protected float share(LivingEntity user) {
        return 0.3F;
    }
}
```

Your listeners tell it of the blows: `ClosingWoundsAbility.onBlow(event, body -> …)` in `LivingDamageEvent.Post`, `ClosingWoundsAbility.onDeath(event, body -> …)` in `LivingDeathEvent` at `LOWEST`. The second part gives the ability of that body, or `null`. They run at every blow of the game: look at the fruit first.

| Override | Default | What it does |
|---|---|---|
| `closingTicks()`, `mostWounds()` | `60`, `6` | how long a wound takes, and how many at once |
| `sealedFor(user, source)` | `0` | a blow that does not come back, and closes every wound for so many ticks |
| `refillTicks()` | `0`: never | out of a fight, the ticks for one point to come back |
| `onWoundOpened`, `onWoundClosed`, `onSealed`, `onEmptied` | nothing | its looks, on the server |

`heal(user, health)` gives health back and makes the gauge pay. `fight()` is a `FightClock`: how long since the last blow given or taken, and `spend("mark")` for what is done once in a fight. Any ability may hold one: call `tick()` each tick and `fought()` at each blow.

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
