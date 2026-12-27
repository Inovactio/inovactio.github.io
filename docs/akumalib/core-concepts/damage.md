---
title: Damage
description: Why 10 deals 4, why a blow sometimes deals nothing, and which call to use. AkumaAbilityHelper of AkumaLib.
classes: [AkumaAbilityHelper, HealthLost, LivingAttackEvent]
---

# Damage

Two things change the damage you write, and neither says so: Mine Mine no Mi's factor of 0.4, and the half second when a body just hit takes nothing.

## Example

<!-- code: DamageExamples#real title="in your ability" -->

- `scaledDamage` turns real health points into the number Mine Mine no Mi expects.
- `hurtBurst` lands the blow even on a body that was just hit, and says whether it landed.

## The component that strikes { #components }

`dealDamageComponent` is a field of **your** class. Declare it, and give it to the ability in its constructor:

<!-- code: DamageExamples#fields title="in the same ability" -->

It is the same for every component you see on these pages: `chargeComponent`, `rangeComponent`, `animationComponent`. Only `cooldownComponent` is there already.

!!! danger "Forget `addComponents`, and the blow never lands"
    Nothing says so.

## The 0.4 factor { #the-x04-factor }

Mine Mine no Mi multiplies the damage of **every ability** by 0.4, before armour: a 10 deals 4. So keep your figures in real health, and call `scaledDamage` where you use them, in the tooltip too:

<!-- code: DamageExamples#tooltip -->

For a projectile, give `setDamage` the scaled number, and show it with `AkumaAbilityHelper.getProjectileTooltipsScaled()`.

!!! warning "Health read in the world is real too"
    A body's health, a gauge filled by blows, an item's health: scale them like your own figures, or a pool of 100 deals 40.

### What the factor does not touch { #sources-the-factor-does-not-touch }

A blow that belongs to no ability. Its number is already real health:

| Blow | |
|---|---|
| `target.hurt(level.damageSources().magic(), 8)` | one of the game's own sources |
| a base mod projectile made without its ability | the ability brings the factor |
| `AbilityExplosion.setStaticDamage(8)` | the game's explosion |

Do not show these with `DealDamageComponent.getTooltip`, which applies the factor: use the base mod's `AbilityStat.Builder`.

## A body just hit { #invulnerability-frames }

After each blow, the game ignores any weaker one for 10 ticks. If anybody struck your target just before you, your big blow deals **zero**, and its cooldown starts all the same. `hurtBurst` opens the way, then strikes. It refuses the user, a dead body, and a body made invulnerable by an ability.

### Which call to use

| Your damage comes | Call | An effect after the blow |
|---|---|---|
| once: on a press, at the end of a cast, at a landing | `hurtBurst` | only if it returns `true` |
| once for each body: a dash that remembers whom it hit | `hurtBurst` | only if it returns `true` |
| again and again: each tick of an aura, a zone, a stance | `hurtTarget` | always |
| slower than every 10 ticks | `hurtTarget` | always |
| from a projectile or a creature, with no component | `hurtBurst(target, source, damage)` | only if it returns `true` |

!!! danger "Never `hurtBurst` in a tick"
    Those 10 ticks are what slows repeated damage down. Without them, a zone that deals 18 goes from about 36 health points a second to about 360.

### Without a component

A projectile, a creature you summoned, an event. Check yourself that the target is not the one who shot:

<!-- code: DamageExamples#source -->

For a blow dealt by something else just after, a creature's own bite for example, `openFrames` only opens the way:

<!-- code: DamageExamples#open -->

## Read a blow in an event { #the-health-a-blow-really-took }

On 1.21.1, two events do not say what you expect. AkumaLib gives the right figures.

**How much health was lost.** In `LivingDamageEvent.Post`, `getNewDamage()` is 0 for nearly every blow of a fight: the base mod has dealt it itself. *Since 7.4.0:*

<!-- code: DamageEvents#lost -->

It never says more than the health the body had. Listen at any priority but `LOWEST`.

**A blow on a player, as it was struck.** The game changes a blow by the difficulty before `LivingIncomingDamageEvent`: a 10 from a creature is read there as 6 on Easy, 15 on Hard, and not at all in Peaceful. AkumaLib's `LivingAttackEvent` comes before:

<!-- code: DamageEvents#struck -->

It is sent for players only. A blow you do not cancel then reaches `LivingIncomingDamageEvent` as well: do not count it twice.

!!! warning "Test with a real attacker"
    `body.hurt(level.damageSources().magic(), 6)` has no attacker, and does not go the same way as a fight. Strike with `mobAttack(mob)` or `playerAttack(player)`.

## See also

- [Find a target](../utilities/targeting.md)
- [Tooltips](../utilities/tooltips.md)
- [Follow the user's size](../size/index.md): a giant's blows
