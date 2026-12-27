---
title: Dashes, stomps, flights
description: Dash, teleport, stomp, fly in two forms, walk through walls. MoveAbility, InstantDashAbility, StompAbility, TwoFormFlightAbility and more.
classes: [MoveAbility, DashAbility, InstantDashAbility, StompAbility, GroundAbility, TwoFormFlightAbility, AkumaFlight, FlightAbilityWrapperGoal, BlockPassageAbility, AkumaSweep, LateSteps]
---

# Dashes, stomps, flights

| You want | Class |
|---|---|
| a rush along the look that hurts whoever is on the way | [`MoveAbility`](#moveability) |
| Mine Mine no Mi's dash, with something at its start and its end | [`DashAbility`](#dashability) |
| a teleport that hits what is on the way | [`InstantDashAbility`](#instantdashability) |
| a blow on the ground, on everybody around | [`StompAbility`](#stompability) |
| wings, in a beast form and in a hybrid | [`TwoFormFlightAbility`](#twoformflightability) |
| to walk through walls | [`BlockPassageAbility`](#blockpassageability) |

A dive, a leap or a rush through a crowd: [Dives, leaps and gusts](dives-and-gusts.md). Under the ground: [Under the ground](underground.md).

## A rush: `MoveAbility` { #moveability }

<!-- code: RamAbility#main title="RamAbility.java" -->

- A press starts it, for `getHoldTime()` ticks. A second press stops it. The cooldown comes at its end.
- The user goes where they look, and still falls: call `setNoGravity()` in your constructor for a straight line.
- Each body is struck at most once every 10 ticks.
- `isParallel()`: `true` to run beside other lasting abilities.

## The base mod's dash: `DashAbility` { #dashability }

The same dash as Mine Mine no Mi's: one push ahead, not a rush that lasts. For your first dash, take [`MoveAbility`](#moveability).

| Method | |
|---|---|
| `float getSpeed()` | the push. To write |
| `float getDamage()` | before the 0.4: pass it through `scaledDamage`. To write |
| `float getDashCooldown()` | the cooldown. To write |
| `onTargetHit(user, target, damage, source)` | for each body it hurt. To write |
| `float getRange()` | 0: only the bodies it touches |
| `int getHoldTime()` | 10: how long it strikes, in ticks |
| `startContinuityEvent(user, ability)` | right after the user has moved |
| `endContinuityEvent(user, ability)` | right after the stop |

## A teleport: `InstantDashAbility` { #instantdashability }

![A sky dweller vanishes and appears behind a villager](../../mods/race-race-no-mi/animations/sky-divine-stride.webp){ .akl-film }

<!-- code: BlinkAbility#main title="BlinkAbility.java" -->

- The user stands still during the cast, and a player cannot turn more than 45 degrees away.
- **A second press cancels it**: no teleport, no cooldown.
- It stops at the first block, and hits everybody on the way once, over `GetWidth()` blocks (2.5).
- `PlaySound(user)` changes its sound, `SpawnParticles(target)` shows a hit.

??? note "A pose at the arrival"
    The start of the cooldown stops the ability's pose. To show one as the user arrives, start it after that:

    ```java
    @Override
    public void startCooldownEvent(LivingEntity user, IAbility ability) {
        super.startCooldownEvent(user, ability);
        this.animationComponent.start(user, MyAnimations.ARRIVE, 8);
    }
    ```

## A stomp: `StompAbility` { #stompability }

A whole example: [Your first technique](../getting-started.md#4-the-ability).

| Method | Default | What it does |
|---|---|---|
| `getRadius()` | `8` | how far around, in blocks |
| `getDamage()` | `20` | the damage, before the 0.4: pass it through `scaledDamage`. 20 is 8 health points |
| `getChargeTime()` | `20` | the cast |
| `isChargeable()` | `true` | `false`: no cast |
| `isStuckWhileCharging()` | `true` | the user cannot move during the cast |
| `getCooldown()` | `200` | the cooldown |
| `applyEffectToTarget(user, target, ability)` | nothing | for each body it hurt |
| `hasEffectOnBlock()`, `applyEffectOnBlock(user, pos, ability)` | `false` | for each block around: return `true` from the first |
| `afterStomp(user, ability)` | nothing | once, right after |

## Wings: `TwoFormFlightAbility` { #twoformflightability }

A flight for a fruit with two flying forms, each with its speed. The player takes off with a double jump and flies where they look.

<!-- code: WingsAbility#main title="WingsAbility.java" -->

Turn it on and off with the forms, in each form's ability:

<!-- code: WingedPoint#switch title="in the ability that takes the form" -->

- `speedMultiplier(user)` makes the flier faster for a while.
- `AkumaFlight.isFlying(entity)` says whether a body flies. `AkumaFlight.pose(entity, animationComponent)`, each tick of the form, plays the flying pose in the air and stops it on the ground.

!!! warning "It is not the game's own flight"
    `player.getAbilities().flying` stays false: the flight turns gravity off. Never turn a paused flight back on yourself: seastone and protected areas pause it on purpose.

### NPCs that fly { #npcs-that-fly }

The base mod's flight is for players only. One line on your passive makes NPCs fly too:

<!-- code: WingedPoint#npc title="the flight's core" -->

The NPC circles its target, makes a low pass every 5 seconds, and rests on the ground 10 seconds out of 30, which gives a player without a bow a chance.

??? note "Change how it flies"
    - `setHeight(8)` and `setRadius(6)`: the circle, in blocks. `setPassEvery(100, 30)`: a pass every 100 ticks, for 30.
    - `setFlyTicks(400)` and `setRestTicks(200)`: in the air, then on the ground.
    - `setSpeed(0.5F)`: for a flight that has no speed of its own.
    - `yieldTo(MyDiveAbility.INSTANCE)`: lets that ability move the body. Dives and rushes are known already.
    - An ability used from right above the target goes on `AboveTargetAbilityWrapperGoal`.

## Through walls: `BlockPassageAbility` { #blockpassageability }

The user passes through blocks and breaks nothing.

<!-- code: PhaseAbility#main title="PhaseAbility.java" -->

- At the end, the body is put in the first room above it. `wayOut(level, user)` changes the place.
- `onPassageTick(level, user)` runs each tick, on the server.
- Bedrock and portals are never entered: such a passage ends. `isRestricted(level, pos)` tells you beforehand.

!!! warning "`steer` runs in the player's game too"
    Read only what both sides know: the keys, the look, the blocks. Not a field that only the server sets.

## A rush of your own { #late-rushes }

*Since 7.4.0, on 1.21.1 only.* The server hears of a player by steps, sometimes long, sometimes late: a search round the last one misses whom they went through. `MoveAbility` and the rushes of the next page handle it. For a rush you write yourself, two classes do.

<!-- code: RushExamples#sweep title="AkumaSweep: whom the user went through" -->

<!-- code: RushExamples#late title="LateSteps: the last steps, heard late" -->

??? note "Good to know"
    - Size the width you give `AkumaSweep` (1.5 here) yourself for a big user: `AkumaSize.reach(user, this, 1.5)`. It is never less than half their body. Walls stop the blow.
    - Call `steps.forget()` when something stopped the rush: a wall, a second press, its first blow.
    - For an NPC, or a player close to the server, `finish` does nothing.
    - A subclass of `MoveAbility` with a tick of its own calls `lateSteps.heard` and `lateSteps.sent` in it.
    - To test it as a player far from the server: [Test your addon](../utilities/test-players.md#a-player-whose-game-is-far).

## Traps

!!! warning "The damage is before the 0.4"
    `getDamage()` of a `MoveAbility`, `GetDamage()` of an `InstantDashAbility` and `getDamage()` of a stomp go as they are to the base mod: return `AkumaAbilityHelper.scaledDamage(...)`, inside `Math.round(...)` for a stomp, whose damage is a whole number.

!!! tip "Only on the ground"
    `AkumaAbilityHelper.ensureOnGroundOrNotify(user)` returns `false` in the air and tells the player why. `GroundAbility` is a base class that has it.

## See also

- [Dives, leaps and gusts](dives-and-gusts.md)
- [Pull, push and swallow](../utilities/motion.md): move other bodies
- [Forms: stats and locks](../core-concepts/morph-gates-and-stats.md)
