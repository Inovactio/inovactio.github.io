# Does a body get out of here?

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

*Since 7.2.0 (#904).* `AkumaRoom.getsOut` answers it for any prison, cage or pocket, whatever shut it and whatever opened it: a bar broken by a pick, a wall blown up, a door opened by redstone, a block a fruit took away. It counts the places a man fits in from where he stands; a shut place holds a known number of them, an open one leads on to the world.

```java
// a man's cell holds about 200 places: 600 or more and it is open
if (AkumaRoom.getsOut(level, prisoner.blockPosition(), 600)) {
    free(prisoner);
}
```

| Method | What it gives |
|---|---|
| `getsOut(level, feet, max)` | whether the places a man fits in, from `feet`, are `max` or more |
| `room(level, feet, max)` | those places, as packed `BlockPos` longs, up to `max` of them: the whole place while it is shut |
| `count(level, feet, max, seen)` | how many, each noted in `seen`: to look at the places afterwards (a free floor block, the door) |
| `fits(level, feet)` | whether a man fits with his feet there: that block and the one over it are passable |
| `passable(level, pos)` | nothing to bump into, or an open door |

- **The bound** is yours: more places than the place holds shut, fewer than the world gives in a moment. A man's cell holds about two hundred; a giants' cell of 35 by 14, about fifteen hundred. The count stops there, so an open cell costs `max` places and no more.
- **Places** are counted face to face (no diagonals), from the feet, never more than 2 blocks over them: a jump, and the head over it. A high cell is no more room than its floor gives: a body does not fly.
- **A door** counts by its `OPEN` state, whatever its shape: an open door is a way out, a shut one a wall.
- `feet` itself is always counted, whether a man fits there or not.

## Knowing when to ask

A count of a cell is a few hundred block reads: cheap now and then, not for every prisoner every tick. To ask only when something changed, watch the dimension with [`BlockWrites`](blocks.md#blockwrites): note the chunk of each change and its game time, and count again only for a place whose chunks changed since its last count. The watcher is called in the middle of the write: it notes, it never counts there.

## Not the same as

- `AkumaRoom.fits(level, body, at)` and `nearest`: whether one body, as it is, stands in no block, and the nearest place where it does. For a technique that leaves a body somewhere the world may have filled.
- `AkumaDimensionTravel.room`: where a body arriving in a world has room to stand, there or a step aside.
- The Marines' prison (`MarinePrison`) keeps its cells by a box and protects their blocks: nothing there can open a cell.
