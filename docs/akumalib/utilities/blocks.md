---
title: Blocks placed for a while
description: Place, remove or swap blocks and give everything back, light flames, respect protected areas, and show ores or bodies through walls.
classes: [TemporaryBlocks, RisingColumns, MountLift, SparingGround, StillFlames, AkumaProtection, BlockWrites, PropagationHelper, BlockHighlightManager, EntityHighlights, ClientEntityHighlights, BlockScan]
---

# Blocks placed for a while

| You want | Use |
|---|---|
| a wall, a cage, a pit that goes away | [`TemporaryBlocks`](#temporaryblocks) |
| ground that rises, with whoever stands on it | [`RisingColumns`](#risingcolumns), 1.21.1 only |
| magma or lava that spares its user's side | [`sparing()`](#hot-ground), 1.21.1 only |
| flames that spread nowhere | [`StillFlames`](#stillflames), 1.21.1 only |
| know whether an ability may act there | [`AkumaProtection`](#protection) |
| change hundreds of blocks in a wave | [`PropagationHelper`](#propagationhelper) |
| show ores through the ground | [`BlockHighlightManager`](#blockhighlightmanager) |
| show a body through walls | [`EntityHighlights`](#entityhighlights) |
| a layer of cream or mud on the ground | [`GroundLayers`](ability-helpers.md#others), with a `GroundLayerBlock` of yours. A `SparedEffect` lets the user's friends through |
| blocks ready to lay | `StillFlameBlock`, `BurningBlock`, `BurningSheetsBlock`, `LiquidSyrupBlock`, `SugarCrystalsBlock` |
| leave villages and camps alone | `StructureFootprints.around(level, centre, radius, which, …)` |
| count the trees around | [`BlockScan`](#counting-and-finding-blocks-of-a-kind), or `NaturalTrees` for a whole tree |
| be told of every change in a dimension | [`BlockWrites`](#blockwrites) |

## Place, and give back: TemporaryBlocks { #temporaryblocks }

<!-- code: CageAbility#main title="in the ability" -->

A group is given back when you call `remove()`, and also when its owner dies, leaves, or when the server stops. You cannot forget a wall in a world. Only a crash of the server, on 1.20.1, gives nothing back.

| Method | What it does |
|---|---|
| `place` | a block into air or plants. Never on a body: it would suffocate |
| `lay` | the same for a thin layer or a web: under bodies too |
| `cut` | <span id="taking-blocks-out-for-a-while"></span>takes a block out |
| `swap` | <span id="swapping-blocks-for-a-while"></span>puts another block in its place |
| `cover` | <span id="one-groups-block-over-anothers"></span>the same, even over the block of another group |

<!-- code: BlockExamples#cut title="on the server" -->

- Each answers true when it did something. `cut` and `swap` do nothing where ability griefing is off: plan your technique without them.
- Nothing falls and nothing drops. A temporary block broken by hand gives no item.
- What somebody built meanwhile stays.
- A chest is never touched.
- `TemporaryBlocks.isTemporary(level, pos)` tells one.

**The rule** says what may be replaced: `DefaultProtectionRules.AIR`, `AIR_FOLIAGE`, `CORE_FOLIAGE`, `CORE_FOLIAGE_ORE`, or your own with `BlockProtectionRule.Builder`. To raise a wall even when griefing is off, `setBypassGriefFlag()`, for blocks into air only.

### Break instead of vanishing { #crumble }

*Since 7.5.0, on 1.21.1 only.* `remove()` takes everything away at once. `crumble()`, **in its place**, cracks the blocks, then breaks them with their sound:

```java
this.floor.crumble();                       // 1.5 seconds of cracks
this.path.crumble(List.of(pos), 30);        // some of its blocks only, in 30 ticks
this.path.mend(List.of(pos));               // no more cracks: it stands
```

Whoever has just stepped on a block has a second to see the cracks. It never breaks under the group's owner. To give some blocks back at once, and keep the rest: `giveBack(positions)`.

### Magma and lava that spare a side { #hot-ground }

*Since 7.5.0, on 1.21.1 only.* A magma block burns whoever laid it too. Say it once, as you open the group:

```java
this.zone = TemporaryBlocks.open(user).sparing();       // spares the user, their friends and their animals
this.trap = TemporaryBlocks.open(user).harmless();      // burns nobody: your ability deals its own damage
```

- **Lava in a group stays where it is laid.** It does not flow, lights nothing and fills no bucket.
- **Lava laid for good** is declared source by source, just after you place it: `SparingGround.declareLava(level, pos, user)`. It flows as any lava. With `declareStillLava`, it never leaves its place.
- A body that also touches another lava burns.

### Dig round another group { #away }

*Since 7.5.0, on 1.21.1 only.* A hole you dig for good round somebody's gap leaves the ground that comes back hanging in the air. `TemporaryBlocks.away(level, pos)` tells which block is to come back there, and `takeAway(level, pos, () -> this.dig(pos))` takes that one too.

## Ground that rises: RisingColumns { #risingcolumns }

*Since 7.5.0, on 1.21.1 only.* Real blocks that go up in columns, and carry whoever stands on them: a cone that grows, a slab that tilts.

```java
List<RisingColumns.Column> columns = …;       // x, z, the height of its first block, the height over its last
RisingColumns ground = RisingColumns.open(user, columns, RULE, (column, height, last) -> last ? GRASS : DIRT);

ground.raise(column -> this.heightNow(column));   // in blocks over the ground. Up only
if (ground.isRefused()) { … }                     // nothing may stand there: draw it instead
ground.lower(column -> 0);                        // down again
ground.remove();                                  // or gone at once
```

- It is a group of `TemporaryBlocks`, with all its rules.
- **Raise it by waves of several blocks**, not one block a tick: each change is drawn again by every player's game.
- With a roof over somebody, the columns under them wait.
- `leaving(body -> …)` names the bodies it does not carry. `throwOut(way, high)` throws off whoever is on it, unhurt.

To lift a mount in a way of your own, without pulling its rider back: `MountLift.lift(mount, up)`.

## Flames that stay where they are: StillFlames { #stillflames }

<!-- code: FlameRing#main title="1.21.1 only" -->

They burn whoever stands in them, except the one who lit them. They spread nowhere and burn no block. The answer is a group: `remove()` puts them out.

## May I act there? AkumaProtection { #protection }

Mine Mine no Mi checks where the user stands, and the blocks placed with `NuWorld` or `TemporaryBlocks`. The rest is for you:

<!-- code: BlockExamples#protection title="on the server" -->

| Method | Ask it for |
|---|---|
| `canUseAbilityAt(target, core)` | the place of a target |
| `canBreakBlocksAt(user, pos)` | a change that lasts |
| `canAlterBlocksAt(user, pos)` | a change that you give back, or that breaks nothing |

On a client, the answer is always true.

### May this body go there? { #mayenter }

*Since 7.5.0, on 1.21.1 only.* Before you take somebody through a wall, or behind something. It asks the protected areas **and the mods that protect claimed land**:

```java
if (AkumaProtection.mayEnter(user, level, arrival, INSTANCE.get()).refused()) return;
```

It answers `ALLOWED`, `PROTECTED_AREA`, `CLAIMED`, or `UNKNOWN` for a body that is no player: no such mod can tell, and `refused()` is then false.

!!! warning "Twice for a passage, never every tick"
    It asks by pretending to break or place a block. Ask for the first block of the wall and for the arrival. A listener of yours that gives something when a block is broken starts with `if (ClaimEvents.isOnlyAsking()) return;`.

## In a wave: PropagationHelper { #propagationhelper }

Thousands of blocks in one tick stop the server for a moment. Spread them:

<!-- code: WaveOfBlocks#main title="in the ability" -->

For ice or fire that spreads, [`SpreadingBlockAbility`](../ability-base-classes/spreading-blocks.md) does it all.

## Show through walls { #blockhighlightmanager }

<!-- code: BlockExamples#show title="on the server" -->

- Blocks: 512 at most in a group. Send the group again, and it takes the place of the first.
- <span id="entityhighlights"></span>A body: only that player sees it. Vanilla's glowing would show it to all.

For what a power sees at each moment, on the client: `ClientEntityHighlights.addProvider(player -> bodies)`, once.

## Count and find { #counting-and-finding-blocks-of-a-kind }

<!-- code: BlockExamples#scan title="BlockScan" -->

## Every change in a dimension: BlockWrites { #blockwrites }

<!-- code: BlockExamples#watch title="your mod's constructor" -->

Whoever changed it: a hand, a blast, a command. You are called in the middle of the change: **write no block there**. On 1.20.1, a dimension has one watcher only, the last one, and [`WorldMending`](pocket-worlds.md) is that watcher: do not use both on the same dimension.

## See also

- [Waves, blasts, floods, walls](../ability-base-classes/terrain.md): walls, waves, craters
- [Zones](../ability-base-classes/zones.md)
- [Pocket worlds and mending](pocket-worlds.md)
