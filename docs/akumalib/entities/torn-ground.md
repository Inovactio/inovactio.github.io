# Torn ground

*Since 6.0.0.* `TornGroundEntity` is a mass of the world's own blocks torn out of the ground: carried over its owner's head, then thrown; or thrown at once from where it lies. It flies and falls, and bursts on the first block or body it meets, hurting its owner's enemies round it. Missing's Mountain Throw, Rock Volley and Move! and Race's Boulder Throw are all this one entity.

Unlike the other entities of this section, the library **registers it and draws it** (`akumalib:torn_ground`, `TornGroundRenderer`: each block by the game's own block renderer, without the sides and the blocks another full block of the mass hides, so a mass of thousands of blocks costs its shell). Nothing to register in your addon.

## Tearing the ground

`TornGroundEntity.tear` cuts the blocks into a [`TemporaryBlocks`](../utilities/blocks.md) group and returns them as the pieces of a mass. The blocks are not lost: they come back when the group is removed, so the hole closes.

```java
TemporaryBlocks.Group hole = TemporaryBlocks.open(entity);
// 2 x half + 1 wide, high deep, from the block under `top` down
List<TornGroundEntity.Piece> pieces = TornGroundEntity.tear(level, entity, hole, top, half, high,
        (pos, state) -> state.getDestroySpeed(level, pos) <= 10.0F);
if (pieces.size() < LEAST) {
    hole.remove();
    // tell him why
    return;
}
```

- A block is taken when it is neither air nor fluid, your predicate accepts it, and the zones' rule (`CORE_FOLIAGE_ORE`) lets him cut it there.
- A piece sits from the mass's middle bottom: `x` and `z` from `-half` to `half`, `y` from 0 (the deepest layer) to `high - 1`.

## Tearing a slope, or a shape

*Since 7.4.0, on 1.21.1 only.* `tear` cuts a flat square, all in one tick: right for a rock of a few dozen blocks. `TornColumns` tears column by column, **each from its own surface**, in any shape, with what grows on it, and spreads the work:

```java
// the places each layer takes, from the surface down, counted from the middle column
List<List<TornColumns.Column>> layers = ...;
TornColumns ground = TornColumns.read(level, home, layers, 2, (pos, state) -> isGround(state));
if (ground.size() < LEAST) {
    // nothing was taken: tell him why
    return;
}
// each tick, until it says true: 400 blocks at most, the surface last
if (ground.cut(entity, 400)) {
    TornGroundEntity mass = new TornGroundEntity(level, entity, ground.pieces(), half, ground.high(), ground.bottom());
}
// at the end, a layer a call from the deepest, until it says true
ground.close();
```

- **What stands on the ground stays**: a column is left whole under a tree, a wall, a chest or water, and where its surface is more than `step` blocks over or under the middle's.
- **What grows on it goes with it**: flowers, tall grass, snow layers, up to 4 blocks high. They are pieces of the mass too; `size()` does not count them.
- **Never the same ground twice**: a hole that will close and what stands on a temporary block are left out, so a second tear beside the first takes only untouched ground.
- **The deepest layer goes first and the surface last, whole in one call** whatever its size: until then nothing is seen from above, and who stands there still does.
- **Shown before it tears**: `surface()` gives the surface blocks it will take, to crack them or raise dust there.
- **It comes back by itself** when its owner dies or leaves, as a chunk unloads and as the server stops, as every group does; `isUndone()` then says so. At any other end of your technique call `closeAll()`.

## Moved for good

*Since 7.4.0, on 1.21.1 only.* Ground torn by `TornColumns` always comes back to its place. `MovedGround` brings it down **somewhere else, for good**: swallowed then spat out in a ring, thrown on a heap. No block is lost and none is doubled.

```java
if (MovedGround.allowed(entity, home)) {
    ground = TornColumns.read(level, home, layers, 2, (pos, state) -> MovedGround.isLoose(level, pos, state));
    ground.cut(entity, 200);
}   // else: the same technique, with debris that is only drawn
// ... the blocks are in the air: draw them as you like ...
// at the end: where each block starts to fall from, given its old place; null sends it home
List<BlockPos> landed = MovedGround.land(entity, ground, from -> above(from));
```

- **Until `land`, nothing has moved**: the hole is a temporary one and closes by itself when its owner dies or leaves, as a chunk unloads, as the server stops, and on a killed server when the chunk is read again. `land` makes the whole change in one tick.
- **`allowed` first**: with ability griefing off, in a zone that keeps its blocks, or for an NPC without `npcAbilityGriefing`, it is false. An NPC may still `cut` a hole that closes, so `cut` alone does not tell.
- **`isLoose`** is the ground that may go: as hard as stone at most, with a shape, nothing inside, no water. Never a chest, obsidian or bedrock.
- A block **falls straight down** from the place you give, onto the first block under it or on those that landed before; the surface lands last. Grass and snow layers give way under it. What grew on it lands with it, or drops as an item where it cannot stand.
- A block **goes home** where it cannot come down: a body in the way, water, nothing under it within 24 blocks, a temporary block, a place of its own hole, a zone or a claim that refuses it.

!!! warning "A server killed right after the landing"
    The game saves chunks one by one. A server killed in the seconds after `land`, between the save of the chunk a block left and the save of the one it reached, may lose that block or have it twice, as with a vanilla piston.

## Carried, then thrown

```java
this.mass = new TornGroundEntity(level, entity, pieces, half, high)
        .blow(INSTANCE, DAMAGE, RADIUS)
        .carrying(HOLD);
level.addFreshEntity(this.mass);

// later: the second press, or the time running out
Vec3 from = this.mass.position().add(0.0D, this.mass.high() * 0.5D, 0.0D);
this.mass.hurl(AkumaTargeting.aimPoint(entity, 48.0D).subtract(from).normalize().scale(1.6D));
AkumaTickQueue.runIn(400, hole::remove);
```

A mass made with the second constructor, `new TornGroundEntity(level, entity, pieces, half, high, at)`, lies at `at` (its middle bottom) and is never carried: `hurl` it at once.

*Since 7.4.0*, `floatAt(spot)` holds it in the air, its middle bottom at `spot`, instead of over his head: ground a power lifts from afar. Call it each tick to move it, then `hurl` it. It passes through what it meets while it floats, and goes when its owner dies or its `carrying` time is over.

`drawn(scale)`, new in 7.4.0 too, draws it that many times bigger or smaller round its middle, for a giant's throw. Only its look: what it meets, its blow and its dust stay those of its blocks.

## Lifted, then smashed on a place

*Since 7.4.0, on 1.21.1 only.* For a slab too wide to be thrown like a rock: its box would burst on the first slope or tree beside its owner. It is lifted with who stands on it, rests on his hands, and falls on the place he looks at, turned over.

```java
// as the last blocks come out (see TornColumns)
this.mass = new TornGroundEntity(level, entity, ground.pieces(), half, ground.high())
        .blow(INSTANCE, 30.0F, 8.0D)
        .resting(1.92D / 1.8D).clearing(0.7D).dusting(40)
        .landing((torn, at) -> this.heaps(torn.pieces(), at))
        .lifted(ground.bottom(), 14, ground.standing());
level.addFreshEntity(this.mass);

// the second press: a wind-up of 6 ticks, then its way of 15
this.mass.swing(6);
// 6 ticks later
this.mass.smashAt(point, 15);
```

- `lifted(from, ticks, bodies)`: it rises from `from` onto his hands, up first, then over him. It **holds the bodies** given: each stays at its column through the lift, the carry and the smash, unable to act (`GRABBED`), and is set down in the first room of its place as the mass bursts, its fall spared. One that dies, that another power takes or that a ceiling keeps away is let go; all are when the mass goes, whatever ends it.
- `swing(ticks)`: the wind-up, in his hands still. It tips back, then forward.
- `smashAt(point, ticks)`: an arc onto `point`, a place **on the ground**, half a turn on the way: its top lands against the ground. Neither block nor body stops it, so aim it with a ray. It bursts there once, round `point` and not round its middle; whom it held is hurt with the others wherever they stood on it, if he may fight them. Where the zones forbid the technique at `point`, it hurts nobody.
- `place(partialTicks)` tells where it is and how it tips at any moment of this, on both sides.
- Each client sets the bodies it holds on it itself, where it draws it: told by the server alone, they trailed it by some blocks in a leap. A held player sees himself where the server puts him.

| Call | What it sets | Default |
|---|---|---|
| `blow(core, damage, radius)` | the burst: `damage` as the tooltip shows it (`scaledDamage` applied by the entity) to his enemies within `radius` blocks, a hit of `core`'s | none: without it the burst hurts nobody |
| `carrying(ticks)` | the longest it is carried: a mass nobody threw by then (and one second for the throw's swing) goes | no limit |
| `pushing(push, lift)` | how hard the burst throws a body away and up | 1.4, 0.6 |
| `falling(gravity)` | what it falls by each tick in flight | 0.02 |
| `flying(ticks)` | the longest it flies before it bursts where it is | 100 |
| `resting(share)` | carried with its middle bottom at `share` times his height over his feet, swaying a little (a man's hands: 1.05) | 0.4 block over his head, still |
| `clearing(blocks)` | in his own first-person view only, never drawn less than that over his eyes while carried | where it is |
| `dusting(most)` | the most of its blocks that go to dust in the burst, a packet each | all |
| `landing(then)` | called once in the tick it bursts, after its blow, with the place it burst at, on the server | nothing |

What the entity takes care of:

- **carried**, it follows its owner, drawn from his own place each frame; it goes when he dies or leaves;
- **thrown**, it bursts on the first body along the whole way it went in the tick (a fast chunk never flies through one), on the first block its box meets, or at the end of its flight;
- **the burst grows with its owner's size**, in the tick it bursts (`AkumaSize.reachOf` for the radius, the damage factor for the hit), and touches only the bodies `AkumaAim.mayFight` allows;
- a mass of one block (`half` 0) is a chunk of a volley: measured to a body's box, a puff and a stone sound instead of an explosion;
- **it is never saved**, and its type sits in `akumalib:size_exempt`: its size is the blocks it took. A bigger user tears more of them: size `half` and `high` yourself, `AkumaSize.reach(user, ability, base)` rounded.

!!! warning "Close the hole yourself"
    The entity does not own the group. Remove it when you want the ground back (`AkumaTickQueue.runIn(ticks, hole::remove)`), whether the mass flew or not.
