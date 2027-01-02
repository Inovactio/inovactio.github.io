---
title: Places and seats
description: Find room for a body, teleport it far away, hurt whoever is thrown on a wall, keep a summon in line, and seat a player.
classes: [AkumaRoom, RandomTeleportHelper, ThrownBodies, SummonedAllies, SummonedAlly, StrongBodies, Shots, StoppedShots, UnseenSeat, LookWinding]
---

# Places and seats

| You want | Use |
|---|---|
| a body that ends in no wall | [`AkumaRoom`](#akumaroom) |
| know whether a cell is still shut | [`AkumaRoom.getsOut`](#getting-out), 1.21.1 only |
| send somebody far away, at random | [`RandomTeleportHelper`](#randomteleporthelper) |
| hurt a body thrown on a wall | [`ThrownBodies`](#thrownbodies) |
| a summon that fights for its owner, then leaves | [`SummonedAllies`](#summonedallies) |
| turn an arrow back, or stop it | [`Shots`, `StoppedShots`](#shots) |
| a chair | [`UnseenSeat`](#unseenseat) |

## Room for a body: AkumaRoom { #akumaroom }

At the end of a dive, a swap, a dash:

<!-- code: BodyExamples#room title="on the server" -->

`nearest` prefers a place with a floor and no fire, and never goes through a wall. When there is none, it gives back the place you asked for: that is why the example checks it.

- `fits(level, body, place)`: is the body in no block there?
- `firstRoomAbove(level, body, place)`: straight up, however far. For somebody in a pit that closes.
- *Since 7.5.0, on 1.21.1:* `isClear(...)` tells whether a whole body can go straight from one place to another, `hasFloor(...)` whether there is ground under it.

### Is the cell still shut? { #getting-out }

Broken bars, a door opened by redstone, a wall blown up: it counts the places a man can walk to.

<!-- code: CellExample#main title="1.21.1 only" -->

The number is yours: more than the cell has when it is shut. An open door counts as a way out.

It reads a few hundred blocks: ask it when something has changed, with [`BlockWrites`](blocks.md#blockwrites), not every tick.

## Far away, at random: RandomTeleportHelper { #randomteleporthelper }

<!-- code: BodyExamples#teleport title="on the server" -->

It takes about a second, without stopping the server. The place is on dry land, and **only where somebody has already been**: in a new world, try more places. When there is none, nothing happens, and the last part is called all the same.

## Thrown on a wall: ThrownBodies { #thrownbodies }

<!-- code: BodyExamples#thrown title="on the server" -->

It hurts when the body is stopped at full speed, by a wall, the ground or another body. It must still go faster than 0.8 block a tick, and have flown for 3 ticks: a wall just beside it does not count. On 1.21.1, `trackToWalls` leaves the ground out.

## A summon that fights for you: SummonedAllies { #summonedallies }

<!-- code: AllyExamples#main title="on the server" -->

`wantsToAttack(owner, target, sameOwner)` answers for its goals: the enemies of its owner, never the owner nor another of his summons.

A summon that extends an animal should also implement `SummonedAlly`. Without it, a server set without animals removes it as it appears.

For several at once, see [Squads](../entities/decoys.md#squads).

## Shots and bosses { #shots }

<!-- code: BodyExamples#shot title="on the server" -->

A pearl, a fishing hook and a thrown weapon go back too, but stay their owner's.

**Stop a shot**, with a wall or a guard, *since 7.5.0, on 1.21.1*: `StoppedShots.stop(shot)`. An arrow is gone. A trident or another weapon falls, strikes nobody, and its owner picks it up. It answers `false` the second time: call it every tick without a second sound. In a search of your own, leave alone those for which `StoppedShots.isDown(shot)` is true.

`StrongBodies.is(body)`: a player, a boss, and the entities of the tag `akumalib:bosses`. Hold them for less time, rather than not at all.

## A chair: UnseenSeat { #unseenseat }

<!-- code: ChairSeat#main title="ChairSeat.java" -->

[Register it](../entities/index.md) with a very small size, `.sized(0.1F, 0.1F)`, and a renderer that draws nothing. Put it **inside** the block of the chair, add it with `level.addFreshEntity(seat)`, then `player.startRiding(seat)`. It is saved while somebody sits on it, and only then.

??? note "A head that stays turned to one side"
    A player who turned round twice has an angle of 720 degrees. A model with a neck shares it, and the head stays turned. AkumaLib corrects it for every player. For a creature whose look you set yourself, call `LookWinding.unwind(entity)`, and in a model wrap what you receive: `Mth.wrapDegrees(netHeadYaw)`.

## See also

- [Pull and swallow](motion.md)
- [Between dimensions](dimension-travel.md)
- [Friends and enemies](sides.md)
