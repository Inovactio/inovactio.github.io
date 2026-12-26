---
title: Dives, leaps and gusts
description: Dive on a target, rush through a crowd, leap and strike, blow bodies back. DiveStrikeAbility, RushThroughAbility, LeapStrikeAbility, GustAbility.
classes: [DiveStrikeAbility, RushThroughAbility, LeapStrikeAbility, GustAbility, ServerAim]
---

# Dives, leaps and gusts

| You want | Class |
|---|---|
| to dive on a target and end in one blow | [`DiveStrikeAbility`](#divestrikeability) |
| to rush through everybody on the way, until a wall | [`RushThroughAbility`](#rushthroughability) |
| to leap at a target from the ground, then strike | [`LeapStrikeAbility`](#leapstrikeability) |
| to blow bodies back, and shots too | [`GustAbility`](#gustability) |

`mayStrike` says whom the blow may land on. Damage is in **real health**: no `scaledDamage` here, except for blows you deal yourself.

## A dive: `DiveStrikeAbility` { #divestrikeability }

The user flies at the enemy they look at, or at the spot, strikes the first body they reach, and pulls up.

<!-- code: SwoopAbility#main title="SwoopAbility.java" -->

| Method | What for |
|---|---|
| `findQuarry(user)` | whom to dive at. The body in sight, unless you change it |
| `onDiveStart(user)`, `onStrike(level, user, hit)` | sounds and particles, on the server |
| `pullOut(user, hit)` | what the user does after the blow: up and away |
| `isDiving()` | on both sides, for a pose |

The fall during the dive is forgotten. For the one after a blow high in the air, call `SparedFalls.spare(user, ticks)` in `pullOut`.

## A rush through a crowd: `RushThroughAbility` { #rushthroughability }

*Since 7.4.0, on 1.21.1 only.* It goes straight on, strikes each body once, and stops at a wall.

<!-- code: SkewerAbility#main title="SkewerAbility.java" -->

| Method | What for |
|---|---|
| `flies()` | `true`: through the air, up or down with the look. `false`: along the ground |
| `turn()` | how many degrees a tick it may turn. 0: a straight line |
| `rushes()`, `betweenTicks()` | several rushes in a row, and the rest between two (6 ticks) |
| `onWindUp(user)`, `onRush(level, user)`, `onStrike(level, user, hit)` | sounds and particles, on the server |
| `strike(level, user, other)` | the blow itself, for one of your own. `true` when it landed |
| `leaveWith(user, heading)` | the speed the user keeps at the end |
| `onRushEnd(user)` | on both sides, however it ended |
| `isWindingUp()`, `isRushing()` | on both sides, for a pose |

??? note "For a big beast, or a rush on the ground"

    | Method | What for |
    |---|---|
    | `rushFront(user)` | how far ahead its horns or tusks strike |
    | `strikesOnOne()`, `strikeAgainTicks()` | how many blows on one body when it turns back on it (1), and how far apart (20 ticks) |
    | `breaks(user, state, pos)` | the blocks that give way. Asked on both sides: answer from what the player's game knows too |
    | `onWall(level, user)`, `stunnedByWalls()` | a wall stopped it; and hold the user there |
    | `leap()`, `mostDrop()`, `swims()` | on the ground: how wide a hole it crosses, how deep a drop stops it, whether water stops it |
    | `keepsFooting()` | climbs steps even just after a step down |
    | `onWay(level, user, from)` | each stretch of the way, on the server |
    | `rushSpeed(user)`, `aim(user)`, `heading()` | a speed for that user, where they want to go, and where it goes now |
    | `onPressedAgain(user)` | a second press. Nothing by default; `stop(user)` ends it |
    | `rush()`, `isBetweenRushes()` | which rush of the row this is, from 0; the user is turning |

    Never list it in `akumalib:size_moves`: its way and speed grow with the user already.

## A leap: `LeapStrikeAbility` { #leapstrikeability }

*Since 7.3.0, on 1.21.1 only.* From the ground: the user is thrown so that they land where you say, then strikes.

![An oni leaps at its target and comes down on it](../../mods/race-race-no-mi/animations/oni-demon-leap.webp){ .akl-film }

<!-- code: PounceAbility#main title="PounceAbility.java" -->

| Method | What for |
|---|---|
| `findQuarry(user)` | whom it leaps at: the body in sight |
| `leapTo(user, quarry)` | where it lands, **counted from the user's feet**: `place.subtract(user.position())`. The quarry's feet unless you change it; `null`, and the press fails |
| `strike(level, user, target, way)` | the blow on the way, when the leap strikes in flight |
| `onLeap(user)`, `onFlight(level, user, airborne)`, `onLeapEnd(user)` | its look and its sound |

In `Leap(distance, up, longest, steer, inFlight)`, `steer` guides the fall onto the target. With `inFlight`, the first enemy met on the way is struck, and the leap ends there: `land` is not called.

`land` strikes whom you choose: it does not ask `mayStrike`.

## A gust: `GustAbility` { #gustability }

A beat of wings, a breath, a fan: every body in a cone in front of the user is hurt and thrown back.

![Two wings blow a zombie back](../../mods/missing-missing-no-mi/animations/eagle-hybrid-wing-gust-810.webp){ .akl-film }

<!-- code: GaleAbility#main title="GaleAbility.java" -->

- `gustPush()` and `gustLift()` say how hard it throws. A body the blow did not hurt is not thrown.
- `turnsBack(user, projectile)` chooses the shots it sends back: none by default. Leave out pearls and hooks.
- `onGustHit(user, target)` and `onGust(level, user)`: an effect on each body, a sound, a look.

## Good to know

- **The player's own game flies the player.** These classes do it for you, and the server checks the blows. On 1.21.1, a late connection loses nothing of them.
- **A technique of your own that flies to a spot the server chose:** `ServerAim.write` and `read` keep the spot in the ability's data, `ServerAim.tell(user, ability)` sends it to the player before the start. `AkumaMotion.launch(to, up)` gives the speed of a throw that lands `to` away from the body's feet (*1.21.1*).
- They grow with a big user by themselves.

## See also

- [Dashes, stomps, flights](movement.md)
- [Find a target](../utilities/targeting.md)
- [Hold and carry a body](grabs.md): dive, then carry off
