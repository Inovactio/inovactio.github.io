# Drawn ground

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`DrawnGround` reads the ground of an area so that a renderer can draw another matter over it: gold, biscuit, toys. **No
block is touched**, so there is nothing to give back, nothing to mine, and it works in a protected area.

It is not a [ground mark](../entities/ground-marks.md): a mark lies on one floor and acts on who stands in it, this one
takes every floor of its area and only tells what is there.

```java
// in the renderer of an entity that stands at the middle; one per entity, weak keys
private final Map<LandEntity, DrawnGround> grounds = new WeakHashMap<>();

DrawnGround ground = this.grounds.computeIfAbsent(land, l -> DrawnGround.square(l.blockPosition(), 24, 12, 8, 12));
ground.follow(land.level(), waveRadius, land.tickCount);          // once a frame
for (DrawnGround.Cell cell : DrawnGrounds.seen(ground, waveRadius)) {
    for (DrawnGround.Top top : cell.tops()) { ... }               // a quad at top.y(), from top.x() + top.x0()...
    for (DrawnGround.Side side : cell.sides()) { ... }
}
DrawnGrounds.plants(cells, plant -> reached(plant), buffers, stack, 0xEDB86B, 0.0F);
```

| Call | What it gives |
|---|---|
| `disc(middle, radius, down, up, depth)` | round, centred on the middle block |
| `square(middle, half, down, up, depth)` | `2 x half` blocks wide, centred on the north-west corner of the middle block |
| `follow(level, reach, tick)` | reads the cells of 8 columns the matter is coming to, 3 a call at most, then one a tick again in turn: a block broken or placed shows within a few seconds |
| `cells()`, `Cell.tops()`, `sides()`, `plants()` | what was read, nearest the middle first |
| `far(x, z)`, `covers(x, z)` | how far a column is as the matter runs, and whether it is of the area. Columns and heights are counted from the middle block |
| `nearest(x, z)` | the whole top nearest the middle's height in a column, to stand something on; null with none |
| `DrawnGrounds.seen(ground, reach)` | client: the cells read that the camera can see |
| `DrawnGrounds.plants(...)` | client: the grass and ferns over themselves in another colour; flowers keep theirs |

- **Every floor** open to the air from `down` blocks under the middle to `up` over it is read: the open ground, each storey
  of a house and its roof, the floor of a cave.
- **Sides** show under the edge of a top down to the next floor, `depth` blocks at most. The outside of a house is one.
- **Ground** is full blocks, slabs, stairs, paths, farmland, layers of snow and carpets. Trunks, leaves, glass, blocks that
  hold things and all that is under water keep their look.
- `Top.meets(side)` says what an edge meets: more ground at its height, a higher block that hides it, or nothing. Draw the
  thickness of your matter where it meets nothing.
- `light` is the game's packed light. It is read with the block: a torch placed there shows with the cell's next reading.

It keeps no level, so a renderer can hold it by entity without keeping a world it has left in memory.
