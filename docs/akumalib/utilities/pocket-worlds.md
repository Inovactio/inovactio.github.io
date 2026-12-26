---
title: Pocket worlds and mending
description: A power's own world, who was taken into it and the way back, and a dimension whose blocks come back by themselves.
classes: [PocketGuests, WorldMending]
---

# Pocket worlds and mending

A prison in the mirrors, an arena, a dream: a power with a world of its own. You bring the dimension, with its JSON files. AkumaLib brings:

| You want | Use |
|---|---|
| remember who was taken in, and bring them back | [`PocketGuests`](#pocketguests-who-is-inside-and-the-way-back) |
| set a body down there | [`AkumaDimensionTravel.place`](dimension-travel.md#dimension-travel) |
| blocks that come back after a fight | [`WorldMending`](#worldmending-a-world-that-comes-back-as-it-was) |
| towers that come back one by one, once empty | [zones](#mending-zones) |

## In, and back out: PocketGuests { #pocketguests-who-is-inside-and-the-way-back }

<!-- code: TravelExamples#guests title="on the server" -->

The list is saved with the world, under the name you give.

- `take` answers `null` for a body that is a guest already.
- Its last value, for a creature: `true` takes it out of the world and keeps it whole in the list. With `false` you move it yourself, and its place must be loaded when you bring it back, or it stays there. A player is always moved by you.
- `bringBack(server, guest)` for one guest, `guests.of(host)` for those of one user.
- `guest.extra` is a tag of your own. After you change it, call `guests.setDirty()`, or it is not saved.

A player who left the game cannot be brought back: his place is kept. Do it when he returns:

<!-- code: TravelExamples#back title="PlayerLoggedInEvent" -->

## Blocks that come back: WorldMending { #worldmending-a-world-that-comes-back-as-it-was }

Players and abilities may break and build anything in that dimension. Later, it is as it was.

<!-- code: MendingExamples#simple title="your mod's constructor" -->

You say what stood there at first: your generator knows. The name is that of the save: do not change it.

- No block comes back on somebody: the place waits until they move.
- What was in a chest or a shulker box falls on the ground.
- What is left to mend is saved, and goes on after a restart.

For an ability that only borrows some blocks, use [`TemporaryBlocks`](blocks.md#temporaryblocks).

## Towers that wait to be empty { #mending-zones }

A dimension with several places, each with its own clock: a tower comes back whole once nobody has been in it for a while.

<!-- code: MendingExamples#zones title="your mod's constructor" -->

| Method | What |
|---|---|
| `holds(level, zone, inside)` | override it to hold a zone for another reason: `return inside \|\| aFightRuns(zone)` |
| `WorldMending.mended(level, pos)` | when this place was last mended, in game time. 0: never |
| `WorldMending.mend(level, zone)` | mends it now, even with somebody in it |

What stands in a tower comes back with it: a [spawn post](spawn-posts.md) fills up again by itself.

## See also

- [Between dimensions](dimension-travel.md)
- [Is the cell still shut?](bodies-and-places.md#getting-out)
- [A prison of your own](../core-concepts/civilian-faction.md#registering-a-prison)
