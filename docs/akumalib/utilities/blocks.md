# Blocks

## `TemporaryBlocks`

*Since 3.1.0.* Blocks an ability puts in the world for a while and takes back: a wall raised from the ground, a dome, a cage. Each cast opens a group, places through it and removes it at its end.

```java
private TemporaryBlocks.Group wall;

private void onStart(LivingEntity entity, IAbility ability) {
    this.wall = TemporaryBlocks.open(entity);
    for (BlockPos pos : shape) {
        this.wall.place(entity, pos, Blocks.DIRT.defaultBlockState(), WALL_RULE);
    }
}

private void onEnd(LivingEntity entity, IAbility ability) {
    if (this.wall != null) {
        this.wall.remove();
        this.wall = null;
    }
}
```

What it takes care of, each rule paid for once in an addon:

- **placed through the base mod's own placer** (`NuWorld.setBlockState` with your `BlockProtectionRule`): protected areas per block, griefing rules, restricted blocks;
- **never over a body**: a block raised through somebody suffocates them, so an occupied square is skipped. A block a body can stand in - a layer on the ground, a web - is laid with `lay` instead of `place`, and goes under bodies too: a pool poured with `place` had a hole under everybody it was poured on. `lay` still refuses, where a body stands, a block that has a collision shape;
- **nothing drops**: a block broken by hand or blown up goes without a drop, and no piston moves one. A temporary wall every few seconds would otherwise be a quarry;
- **only what is still ours comes down**: a block mined and replaced by somebody is theirs; within the dirt family a change still counts as ours (grass spreads, covered grass turns back to dirt);
- **plants come back**: what a block replaced (grass, flowers) is put back when the group comes down;
- **never left behind**: a group whose owner dies comes down (the base mod ends no ability on death), so does one whose owner leaves the world or the game, and every group comes down as the server stops;
- **never saved**: *since 7.0.0*, a chunk that unloads gets back at once what the groups had in it (air under placed blocks, the old blocks of swaps, the blocks of gaps), written into the chunk before it is saved.
- **a killed server too**: *since 7.4.0*, a chunk saved while a group holds blocks in it carries what it is owed. A server killed on the way (a power cut, a process ended by force) gives nothing back, but the chunk gets its blocks the next time it is read: the rules above hold, somebody's block stays, whoever is in the pit is set on top. Nothing to call.

`TemporaryBlocks.isTemporary(level, pos)` tells whether a block is one of them.

### Taking blocks out for a while

A group also takes blocks **out** and gives them back: a pit that opens under somebody, a gap in a wall.

```java
this.pit = TemporaryBlocks.open(entity);
for (BlockPos pos : hole) {
    this.pit.cut(entity, pos, PIT_RULE);
}
// later
this.pit.remove();
```

- **quietly**: no neighbour is told, going or coming back. Sand over the gap does not fall, a torch on the block does not pop off, water beside it does not run in;
- **back as it was** when the group is removed, with everything a group comes down by: its owner's death, his leaving the world or the game, the server's stop;
- **never over a body**: whoever or whatever is in the gap as it closes is set in the first room straight above it ([`AkumaRoom.firstRoomAbove`](bodies-and-places.md#akumaroom));
- **never over somebody's block**: a block set in the gap meanwhile stays; water, fire or a plant gives way;
- **never a chest**: a block with something inside it (a block entity) is refused, and so is a temporary block. No temporary block is raised in a gap either;
- `TemporaryBlocks.isGap(level, pos)` (*since 7.4.0*) tells whether a place is one of them, still empty and to be filled;
- `cutSize()` counts the blocks still out; `isEmpty()` is true once nothing is placed and nothing is out.

!!! warning "No gap when ability griefing is off"
    `cut` goes through the base mod's placer, which refuses to remove any block when the server has turned ability griefing off: it then returns false everywhere. Give the technique something to do without its gap.

!!! warning "Your rule decides what may be replaced"
    The group replaces whatever your `BlockProtectionRule` allows. `DefaultProtectionRules.AIR` builds into air only; add foliage to it for a wall that stands in grass and flowers, which then come back.

### Swapping blocks for a while

*Since 7.0.0.* A group also **swaps** blocks and gives the old ones back: dirt turned to stone, a floor given another look.

```java
this.zone = TemporaryBlocks.open(entity);
for (BlockPos pos : ground) {
    this.zone.swap(entity, pos, Blocks.STONE.defaultBlockState(), ZONE_RULE);
}
// later
this.zone.remove();
```

- **quietly**, both ways: no neighbour is told;
- **what can no longer stand goes with it**: a flower on grass turned to stone, both halves of a tall plant, is taken out as by `cut` and comes back after the block. Left there, the first change around would pop it, and every plant beside it after it;
- **a temporary block while swapped**: broken by hand or blown up it drops nothing and leaves a gap, which the old block fills at the end;
- **back as it was** when the group is removed, by every way a group comes down, and as its chunk unloads;
- **never a chest**: air (use `place`), a block with a block entity, a temporary block, a gap or a body's place are refused. `swapSize()` counts the blocks still swapped.

!!! warning "No swap when ability griefing is off"
    As for `cut`, the base mod's placer refuses to replace a block when the server has turned ability griefing off.

### One group's block over another's

*Since 7.1.0.* `swap` and `place` never touch a block another group holds. `cover` does: a land laid over another land (`LogiaTerrainSpread`'s shell).

```java
group.cover(entity, pos, Blocks.MUD.defaultBlockState(), RULE);   // a block, air, or another group's block
group.cover(entity, log, Blocks.AIR.defaultBlockState(), RULE);   // a block taken out, and held: nobody places there
```

The place becomes a **pile**, this group on top:

- **the top group leaves**: the block under it shows again and is that group's again;
- **the plant that stood on a covered block**: its place is air the group holds, so a later tier may `cover` it with something of the land's own (a candy cane where grass grew); it comes back whole with its ground, nothing dropped;
- **a lower group leaves**: nothing moves; the group just over it now gives back what that one was to give back. A plant it had taken out, whose ground is still another group's, comes back with that group;
- **the top block is broken, blown up or burnt**: the pile is the top group's gap alone, which the first block of all fills at its end;
- **the chunk unloads**: the first block of all is written into it, whichever group is asked first.

`cover` is refused for a block entity, a gap, a place the group holds already, and a body standing in a place that held no block for it (a body on mud or a slab is set on top of the new block). `TemporaryBlocks.release(level, pos)` gives a place up, pile and all: call it after a block set **for good** over a temporary one, which then stays.

## `StillFlames`

*Since 7.1.0.* Flames a power leaves on the ground for a while: a cross, a ring, the trail of a blow. They are
`akumalib:still_flame` blocks: they burn what stands in them as fire does, and nothing else.

```java
List<BlockPos> places = new ArrayList<>();
for (BlockPos near : ring) {
    StillFlames.onFloor(level, near, 2).ifPresent(places::add);
}
TemporaryBlocks.Group flames = StillFlames.light(user, places, 160);
// to put them out early
flames.remove();
```

- **never spread, never burn a block, never age**: no block round them is lit, none is eaten, and no portal is lit by one;
- **spare their owner**: the body that lit a flame walks through it unhurt (`StillFlames.owner(level, pos)` tells who);
- **never stay**: each call is one [`TemporaryBlocks`](#temporaryblocks) group, so the flames go out after their time,
  and before that with everything a group comes down by (the owner's death or leaving, the chunk unloading, the server stopping);
- **into air and plants only**, whatever the griefing setting (`StillFlames.RULE`: a flame takes nothing and leaves nothing);
  protected areas still refuse it, and a solid floor must hold it. A place where somebody stands is lit too: a flame shuts nobody in.
  `light(owner, places, ticks, rule)` takes another rule;
- `onFloor(level, near, reach)` gives the flame's place nearest to `near` within `reach` blocks up or down, so a ring follows a slope.

A still flame set any other way (a command, a structure) burns until it is put out.

## `BlockWrites`

*Since 4.6.0.* A mod watches a dimension and is told of every block that changes there, whoever changed it: a hand, a blast, a command, a creature, an ability of any mod.

```java
// once, at mod construction
BlockWrites.Watcher mine = (level, pos, before, now) -> changed.add(pos);
BlockWrites.watch(MY_WORLD, mine);
// and to stop: BlockWrites.unwatch(MY_WORLD, mine);
```

Forge has no event for a block written without a neighbour update, and the base mod only knows the blocks its own abilities write. Here the word comes from the place where every change of a block in a loaded chunk ends, on the server, once the change is made.

- *Since 7.2.0:* a dimension has as many watchers as mods ask for, each told of every change in the order they asked: a [mended world](pocket-worlds.md#worldmending-a-world-that-comes-back-as-it-was) and a prison in it that frees whoever's cell is opened. Before, a dimension had one watcher, the last one set, and the mending held it.
- A watcher given twice is told once. `unwatch(dimension, watcher)` stops it; the others go on.
- A dimension nobody watches costs one look in an empty map per write.

!!! warning "Note the place, act later"
    The watcher is called in the middle of the write. It writes no block itself: it notes the position and does its work on a later tick.

[`WorldMending`](pocket-worlds.md#worldmending-a-world-that-comes-back-as-it-was) is built on it.

## `PropagationHelper`

Spreads a block operation over several ticks, outward from a centre, instead of doing it all in one tick.

It computes, once, the list of positions within a radius **in propagation order** (a breadth-first walk from the centre), and assigns each one the tick at which it should be processed, through an easing curve:

```java
private List<PropagationHelper.PropagationEntry> pending;
private int elapsed;

public void start(BlockPos center) {
    this.pending = PropagationHelper.computeWithPowerEase(center, 12, 30, 1.5);
    this.elapsed = 0;
}

// in a tick event
private void onTick(LivingEntity entity, IAbility ability) {
    if (entity.level().isClientSide() || this.pending == null) return;
    this.elapsed++;
    for (PropagationHelper.PropagationEntry entry : this.pending) {
        if (entry.tickToApply == this.elapsed) {
            // process entry.pos
        }
    }
    if (this.elapsed >= 30) this.pending = null;
}
```

| Method | Shape | Easing |
|---|---|---|
| `computeWithPowerEase(center, radius, totalTicks, power)` | sphere | `fraction ^ power`: above `1` starts slow and speeds up |
| `computeWithPowerEase(..., innerSafeRadiusSq)` | sphere, with a hole at the centre | same |
| `computePropagationEntries(center, radius, totalTicks, easing, useSphere, neighbours[, innerSafeRadiusSq])` | sphere or cube | any function from `[0, 1]` to `[0, 1]` |

- Ticks run from `1` to `totalTicks`, never `0`.
- `innerSafeRadiusSq` is a **squared** radius left untouched around the centre: `-1` includes the centre, `0` excludes only the centre block.
- `PropagationHelper.NEI_6` (the six face neighbours) is the default neighbourhood.

!!! tip "Use it to stay under the tick budget"
    Converting or destroying thousands of blocks in one tick stalls the server. Spreading the same work over 20 to 30 ticks is invisible to players and reads as a wave.

## `BlockPlacingHelper`

*Deprecated since 7.1.0, to go in a major version, with `StompAbility`'s field: nothing adds to it.* A plain list of positions: `addBlockPos`, `getBlockList`, `clear`.

## `BlockHighlightManager`

Outlines a set of block positions **through terrain**, for **one player**, for a while. Made for detection techniques: ores, containers, hidden things.

```java
UUID group = UUID.nameUUIDFromBytes(("my_scan:" + player.getUUID()).getBytes());
BlockHighlightManager.show(player, group, positions, 0xA0FFD700, 160);   // 8 seconds
```

- Positions are sent as a **group** keyed by a UUID you choose, with one colour (ARGB, alpha honoured). Several colours means several groups.
- Sending the same group again **replaces** it, so a re-scan needs no clear first.
- A group **expires on its own** on the client after its duration. `BlockHighlightManager.clear(player, group)` ends it early.
- At most `MAX_POSITIONS` (512) positions per group; extra ones are dropped. Sort by what matters and send the best.
- Highlights live on the client only, are never saved, and are cleared by the library when the world unloads.

!!! info "Why not particles or glowing entities"
    Particles are hidden by terrain, which defeats a detection technique. Glowing marker entities show through walls, but a scan of any useful radius would mean hundreds of real entities per player to clean up.

## `BlockOverlayManager`

The client-side store behind `ZoneAbility`'s block overlay, which shades the blocks inside a zone. You do not normally call it: set `enableBlockOverlay = true` and `overlayArgb` on a [zone](../ability-base-classes/zones.md), and the library sends, renders and clears the overlay, including on disconnect and on a change of dimension; a player who logs in or arrives while the zone stands is told of it. Players can turn the overlay off with `overlayEnabled` in `akumalib-client.toml`.

It also exposes `isSolidForOverlay` and `isFullSolidForCulling`, the block tests the overlay renderer uses.

## `EntityHighlights`

*Since 3.1.0.* An entity outlined through walls for one player only - a mind read, a scent followed - where vanilla's glowing effect shows it to everybody.

From the server, for a while:

```java
EntityHighlights.mark(user, target, 600);   // 30 seconds, for the user only
```

*Since 6.7.0.* In a colour of your own, ARGB (an alpha of 0 is read as opaque, so `0xFF40BE` is pink); without one the outline keeps its usual colour, its team's or white. The last mark on an entity sets its colour:

```java
EntityHighlights.mark(user, target, 600, 0xFF40BE);   // the same, in pink
```

On the client, for whatever a vision sees right now: a provider asked every tick, registered once (a static block in a client class does):

```java
ClientEntityHighlights.addProvider(player -> visionIsOn(player)
        ? player.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(40), e -> e != player)
        : List.of());
```

Marks and providers add up; only what AkumaLib lit is ever put out. It is vanilla's outline, set on this client's copy of the entity every tick through `Entity#setSharedFlag` (glowing is flag 6) - `setGlowingTag` does nothing on a client.

!!! warning "Both sides need 3.1.0"
    `mark` is a packet: the network protocol went to 5 with it. A colour needs 6.7.0 on both sides: the protocol went to 19.

## Counting and finding blocks of a kind

For a power that feeds on what is under its user (stone, gold, plants):

- `BlockScan.countAround(entity, tag, radius, enough)` counts the blocks of a tag round and under his feet and stops at `enough`.
- `BlockScan.nearest(level, point, radius, tag)` gives the centre of the nearest one, or null.

