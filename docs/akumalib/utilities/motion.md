---
title: Pull, push and swallow
description: Reel a body in, throw it, breathe everything in, swallow somebody and give them back, or take bodies out of everybody's reach. AkumaMotion, Suction, SwallowedBodies, SetApart.
classes: [AkumaMotion, PullProfile, BlowPushes, Suction, SwallowedBodies, SetApart]
---

# Pull, push and swallow

| You want | Use |
|---|---|
| to pull a body to you, or yourself to a wall | [`AkumaMotion.pullToward`](#pull) |
| to push or throw a body | [`AkumaMotion.shoveAlong`, `shoveAway`](#push) |
| to breathe everything in, tick after tick | [`Suction`](#suction) |
| to swallow a body and give it back later | [`SwallowedBodies`](#swallow) |
| bodies that nobody outside sees or touches, where they stand | [`SetApart`](#set-apart) |

!!! warning "Never set a player's speed on the server alone"
    `player.setDeltaMovement(...)` is lost: the player's own game moves the player. `AkumaMotion` tells it. For a speed of your own, use the base mod's `AbilityHelper.setDeltaMovement`.

## Pull { #pull }

<!-- code: PullExamples#pull title="in your ability" -->

It returns `false`, and moves nothing, when the body is already there.

| Setting | What it does |
|---|---|
| `base`, `perBlock`, `max` | the speed: a start, more for each block of distance, up to a most |
| `lift` | a hop added to it |
| `boost` | multiplies it all, for a stronger pull with the same settings |
| `vertical` | `ADD_LIFT`: toward the point, plus `lift`. `FORCE_UP`: always a hop. `REPLACE`: level, with `lift` alone |
| `mode` | `REPLACE`: the body stops fleeing. `ADD`: added to its own motion, and piles up if called each tick |
| `minDistance` | closer than this, nothing |

!!! warning "Faster from afar"
    With a flat speed, a far body falls short and your pull looks broken. Keep `perBlock`, and a `max`: a server sends back a player who goes too fast.

## Push { #push }

<!-- code: PullExamples#push -->

The two numbers are the push along the ground and the lift, in blocks a tick. The direction is made level for you.

- **A passive that throws further:** `BlowPushes.mark(target, 1.5F)`, in the event of the blow, makes every knockback of that tick half as strong again.
- **A long leap:** a server without flying kicks a player after 80 ticks in the air. Call `AkumaMotion.restartFloatingCount(player)` each tick of your flight, and stop at the landing, in water, at death.

## Breathe in: `Suction` { #suction }

*Since 7.4.0, on 1.21.1 only.* Everything before a mouth is dragged into it: bodies, items, shots. It deals no damage: what happens at the mouth is yours.

<!-- code: InhaleAbility#suction title="in your ability" -->

| Where a body stands | What happens |
|---|---|
| at the edge | it walks away |
| halfway | it loses ground slowly, even running |
| in the last third | it is taken |

- `cone(degrees)`: without it, it pulls from all round. `pull(edge, middle, grip)`: how hard. `mouth(blocks)`: how close is caught.
- A wall stops it. A dash gets out, except in the last third.
- A boss, or a body four times as strong, is pulled half as hard. One more than twice as tall does not move.
- `choke(hp)`: only blows in the face count.

## Swallow: `SwallowedBodies` { #swallow }

*Since 7.3.0, on 1.21.1 only.* A body goes inside, hidden, cannot act, and always comes back out.

<!-- code: InhaleAbility#swallow title="in your ability" -->

| Setting | What it does |
|---|---|
| `of(player, creature, npc)` | how long at most, in ticks, for each |
| `crush(hp)`, `blind()` | hurts each second, blinds |
| `cutFruit(ticks)`, `cutting(which)` | cuts the abilities of its fruit, and for this long after. Which ones |
| `spit(damage, push, lift)` | the blow and the throw as it comes out |
| `maxSize(times)`, `respite(ticks)` | who is too big, and how long before the same user takes them again |
| `hidden(false)`, `carry(where)` | shows the body, and where it is carried |
| `struggle(ticks, share)` | *since 7.4.0*: mashing the jump key shortens it. With this share done, the body comes out unharmed |
| `freedBy(ability)` | an ability of its own frees it |
| `ability(MyAbility.INSTANCE.get())` | the blows of `crush` and `spit` are this ability's: its element, its rules |
| `onSwallow`, `onTick`, `onSpit` | your looks, sounds and effects |

`swallow` answers `SWALLOWED`, `TOO_BIG`, `RESPITE` or `REFUSED`. `spit`, `spitAll` and `free` end it. `isSwallowed`, `ownerOf` and `bodiesOf` answer questions, and `ticksLeft` *since 7.4.0*.

??? note "Every way out"
    - Its time is over, or the user spits: out, with the blow of the spit.
    - `free`, or a struggle won: set down unharmed.
    - The user dies, logs out or changes world, or the server stops: set down unharmed.
    - The game crashed with a body inside: it comes back out where it fits.

    A body is never set down in a wall. While it is hidden, nothing hurts it but its user.

*Since 7.5.0*, a hidden body is nobody's target: a search for the nearest enemy made from inside finds the one who swallowed it. A search of your own asks `SwallowedBodies.isHidden(body)`.

## Set apart: `SetApart` { #set-apart }

*Since 7.5.0, on 1.21.1 only.* For a few seconds, some bodies are out of everybody else's reach. They stay where they are, in the same world, and fight among themselves as usual.

```java
SetApart.Group group = SetApart.open(user, SetApart.Spec.of(240)        // in ticks, at most
        .warns(20, (g, body) -> this.outline(body))                     // a second before each one comes out
        .onOut((g, body, why) -> this.creak(body)));
if (group != null) group.join(target);

group.leave(target);        // out, after the warning. The user: everybody
SetApart.expel(target);     // out at once
```

- Between the two sides, blows, shots, effects and pushes do nothing. Searches for bodies find one's own side. From outside, nothing is seen or heard; from inside, those outside are seen.
- Inside, nobody breaks, places, opens or picks up anything.
- It ends by itself, at the user's death too, and nobody comes out in a wall.
- `SetApart.apartFrom(a, b)` is the question to ask, on both sides.
- **AkumaLib draws nothing.** The particles your ability sends still show outside: send them to `group.members()` only.
- A boss whose target is set apart loses it: `SetApart.lostTarget(mob)` says who it was, before you let it go home.

## See also

- [Hold and carry a body](../ability-base-classes/grabs.md)
- [Dives, leaps and gusts](../ability-base-classes/dives-and-gusts.md): `GustAbility` blows a whole crowd back
- [Protected areas](blocks.md#protection): before you move somebody out of one
