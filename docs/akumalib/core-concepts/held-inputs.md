---
title: Keys, double jumps, springs
description: Know that a key is held, jump a second time in the air, bounce off walls. HeldInputs, HeldKey, DoubleJumps, Springs.
classes: [HeldInputs, HeldKey, DoubleJumps, Springs, SpringBounceEvent, Surfaces]
---

# Keys, double jumps, springs

| You want | Use |
|---|---|
| an ability that goes on while its key is down | [`HeldKey`](#an-ability-held-by-its-own-slot-key) |
| to know that the right click, left click or jump key is held | [`HeldInputs`](#a-right-click-in-the-open-air-never-reaches-the-server) |
| a second jump in the air | [`DoubleJumps`](#double-jumps) |
| a body that bounces off floors and walls | [`Springs`](#springs) |

!!! warning "A key is a wish, not a fact"
    What the server hears comes from the player's game, which may be modified. Check on the server all that matters: the form, the hand, the ammunition, the delay between two shots. `DoubleJumps` and `Springs` do their own checks.

## Held while the ability's key is down: `HeldKey` { #an-ability-held-by-its-own-slot-key }

*Since 7.4.0, on 1.21.1 only.* Mine Mine no Mi tells the server that a key went down, never that it came up. Implement `HeldKey`, and AkumaLib presses the ability once more as the key comes up:

<!-- code: DrawBowAbility#main title="DrawBowAbility.java" -->

`isHeldByKey()` is asked in the player's game: read only what it knows too. An NPC holds no key: end its use yourself.

## The click and jump keys: `HeldInputs` { #a-right-click-in-the-open-air-never-reaches-the-server }

A right click in the open air with an empty hand tells the server nothing. Ask for it:

<!-- code: KeyExamples#watch -->

<!-- code: KeyExamples#held -->

- Three keys: `USE` (right click), `ATTACK` (left click) and `JUMP`.
- The condition is asked every tick in the player's game. It does not stop the click: make it say no when the player looks at a chest, or your ability fires as the chest opens.
- For an ability that **one press** sets off, compare `HeldInputs.presses(player, input)` with its value of the tick before: a very short click is never seen held. *Since 7.4.0, on 1.21.1.*

## A second jump: `DoubleJumps` { #double-jumps }

<!-- code: KeyExamples#jump -->

In order: its name, who may use it, the jump itself, what the server plays (a sound, particles), and for how many ticks the fall after it does not hurt (`0`: the fall starts again from there).

- One jump until the ground, water, a ladder or a mount. A new press in the air is needed.
- "In the air" is checked for you. Add your own conditions: the form, no creative flight, no elytra.
- The jump **replaces** the speed. To keep some, start from `player.getDeltaMovement()`.
- With two double jumps, the first one registered wins.

## Bounce: `Springs` { #springs }

*Since 7.2.0, on 1.21.1 only.* While a spring is on, the body bounces off the floor, walls and ceilings, keeps its speed, and takes no fall damage.

<!-- code: SpringLegs#spring -->

| Setting | Default | What it does |
|---|---|---|
| `restitution` | `0.85` | how much speed is kept. `perfect`: a jump pressed right at the bounce |
| `maxSpeed` | `2.5` | the most after a bounce, in blocks a tick |
| `minSpeed` | `0.7` | slower than this, no bounce. 0.7 is a fall of about 4 blocks |
| `steer` | `35` | how many degrees the look turns the bounce |
| `perfectWindow` | `3` | how many ticks around the bounce make it perfect |
| `linger` | `0` | goes off by itself this long after the last bounce, or after it was turned on. `0`: never |

- `Springs.chain(entity)` counts the bounces, `Springs.compression(entity, partialTick)` says how pressed the body is, for your drawing.
- `SpringBounceEvent` comes once for each bounce, on the server: sounds, a gauge. A crouched landing sends it too, with `getBounce().bounced()` false.
- Crouching lands without a bounce. An NPC presses with `Springs.press(entity)`.
- `Surfaces.touching(entity, side, margin)` and `Surfaces.blocked(entity, motion, margin)` tell which face a body is against, for a dash of your own.
- `Surfaces.stops(body, way)`, *since 7.5.0, on 1.21.1*, on the server: does a wall stop this body on its way? For the end of a rush. `horizontalCollision` misses it when a player turns their head.
- Whatever `restitution` reads must be known by the player's game too.

## See also

- [Dashes, stomps, flights](../ability-base-classes/movement.md)
- [Casts and charges](charges.md)
