---
title: Dives, leaps and gusts
description: Dive on a target, rush through a crowd, leap and strike, blow bodies back. DiveStrikeAbility, RushThroughAbility, LeapStrikeAbility, GustAbility.
classes: [DiveStrikeAbility, RushThroughAbility, LeapStrikeAbility, GustAbility, ServerAim, ZoneGust, ZoneGustsClient]
---

# Dives, leaps and gusts

| You want | Class |
|---|---|
| to dive on a target and end in one blow | [`DiveStrikeAbility`](#divestrikeability) |
| to rush through everybody on the way, until a wall | [`RushThroughAbility`](#rushthroughability) |
| to leap at a target from the ground, then strike | [`LeapStrikeAbility`](#leapstrikeability) |
| to blow bodies back, and shots too | [`GustAbility`](#gustability) |
| a gust over a whole place, that a wall shelters from | [`ZoneGust`](#zonegust) |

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

### Keys held, leaps from the air, leaps to a friend { #leap-from-air }

*Since 7.5.0, on 1.21.1 only.* A thrown player who holds forward comes down blocks past the target. Two options of the `Leap`, both off unless you ask:

```java
// a high leap: the movement keys do nothing until the landing
private static final Leap HIGH = new Leap(20.0F, 1.25D, 120, false, false).holdCourse();
// this one may leave from the air too, straight, at 1.2 blocks a tick
private static final Leap ANYWHERE = new Leap(12.0F, 0.6D, 60, false, false).fromAir(1.2D);
```

- `holdCourse()` only counts for a leap thrown at a target.
- With `fromAir`, a leap from the air goes straight and ends at its point. From the ground it goes straight too when the throw cannot get there. With a wall in between, the press fails and costs nothing. `isStraight()` tells your pose which one it is.
- **To stand before a friend in danger**: find them with `AkumaAim.allyInSight(user, distance)` in `findQuarry`, and answer `this.beforeAlly(user, ally, 1.0D, 10.0D)` in `leapTo`: one block from the friend, on the side of the nearest threat within 10 blocks.

## A gust: `GustAbility` { #gustability }

A beat of wings, a breath, a fan: every body in a cone in front of the user is hurt and thrown back.

![Two wings blow a zombie back](../../mods/missing-missing-no-mi/animations/eagle-hybrid-wing-gust-810.webp){ .akl-film }

<!-- code: GaleAbility#main title="GaleAbility.java" -->

- `gustPush()` and `gustLift()` say how hard it throws. A body the blow did not hurt is not thrown.
- `turnsBack(user, projectile)` chooses the shots it sends back: none by default. Leave out pearls and hooks.
- `onGustHit(user, target)` and `onGust(level, user)`: an effect on each body, a sound, a look.

## A gust over a whole place: `ZoneGust` { #zonegust }

*Since 7.5.0, on 1.21.1 only.* A storm, a blast that crosses a field. It is announced, blows once, all in one direction, and carries everybody. **Whoever has a solid block close by, on the side the wind comes from, does not move.**

```java
private static final ResourceLocation STORM = ResourceLocation.fromNamespaceAndPath("mymod", "storm");

// 24 blocks around the centre, 5 blocks of way, after a warning of 20 ticks
ZoneGust.announce(user, this, new ZoneGust.Plan(STORM, centre, 24.0D, heading, 5.0D, 20), new ZoneGust.Blow() {
    @Override
    public boolean takes(LivingEntity user, LivingEntity body) {
        return AkumaTargeting.isEnemy(user, body);
    }
});
```

- `onAnnounced`, `onBlow`, `onTaken`, `onSheltered` and `onCalledOff` are for its sounds and its looks. `callOff()` cancels it.
- One block shelters a man, a slab does not. A taller body needs more: `ZoneGust.isSheltered(body, heading)` answers on both sides.
- The radius and the distance grow with the user. Never list the ability in `size_pushes`: it would grow twice.
- AkumaLib draws nothing. On the client, `ZoneGustsClient.of(STORM)` gives the gusts of that kind, with `ticksLeft()`, then `blownFor()`.

## Good to know

- **The player's own game flies the player.** These classes do it for you, and the server checks the blows. On 1.21.1, a late connection loses nothing of them.
- **A technique of your own that flies to a spot the server chose:** `ServerAim.write` and `read` keep the spot in the ability's data, `ServerAim.tell(user, ability)` sends it to the player before the start. `AkumaMotion.launch(to, up)` gives the speed of a throw that lands `to` away from the body's feet (*1.21.1*).
- They grow with a big user by themselves.

## See also

- [Dashes, stomps, flights](movement.md)
- [Find a target](../utilities/targeting.md)
- [Hold and carry a body](grabs.md): dive, then carry off
