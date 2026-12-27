---
title: Blocks placed for a while
description: Place, remove or swap blocks and give everything back, light flames, respect protected areas, and show ores or bodies through walls.
classes: [TemporaryBlocks, StillFlames, AkumaProtection, BlockWrites, PropagationHelper, BlockHighlightManager, EntityHighlights, ClientEntityHighlights, BlockScan]
---

# Blocks placed for a while

| You want | Use |
|---|---|
| a wall, a cage, a pit that goes away | [`TemporaryBlocks`](#temporaryblocks) |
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
