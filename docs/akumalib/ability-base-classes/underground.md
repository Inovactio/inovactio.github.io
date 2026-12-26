---
title: Under the ground
description: Dive into the ground, travel hidden, burst out under a body, or dig a real tunnel. BurrowAbility of AkumaLib, on 1.21.1.
classes: [BurrowAbility]
---

# Under the ground

The user dives into the ground, travels through it, then bursts out. *Since 7.3.0, on 1.21.1 only.*

![A burrow in game: a body sinks, only clods show, it bursts out under its target; then a tunnel dug down and ahead](../../assets/akumalib/underground/burrow-pass-and-dig.png){ .akl-picture }

| Mode | What it does |
|---|---|
| `Mode.PASS` | goes through the ground and breaks nothing. All under, the user is hidden and takes no blow |
| `Mode.DIG` | digs a real tunnel, straight ahead. The blocks drop, the user is seen and can be hit |

## Example

<!-- code: MoleDiveAbility#main title="MoleDiveAbility.java" -->

`startBurrow` returns `false` when the user does not stand on the right ground: tell them, and start no cooldown.

## Settings

| Method | Default | What it does |
|---|---|---|
| `pace(user)` | yours to write | blocks a tick. 0.22 is a walk. A player's keys add to it: for the exact pace, return `exactly(user, 0.22)` |
| `ground()` | dirt, sand, gravel, clay, snow | the block tag it goes through: `akumalib:underground/soft` |
| `hardGround(user)` | `false` | `true` while it also goes through `akumalib:underground/hard`: with Haki, or awakened. Asked on both sides |
| `perception(user)` | `0` | `PASS`: creatures this close are outlined for the user |
| `tunnel(user)` | `1` | `DIG`: how wide, in blocks |
| `tool(user)` | a netherite pickaxe | `DIG`: what the blocks are broken with, for their drops |
| `endsAgainstWall()` | `true` | `PASS`: with `false`, waits in front of a wall instead of ending |
| `npcSurfacesUnderTarget()` | `true` | an NPC comes up under its target by itself |

| When | Method |
|---|---|
| each tick, on the server | `onBurrowTick(level, user)` |
| out of the ground, in `PASS` | `onBurst(level, user, under)` |
| it is over, on both sides | `onBurrowEnd(user)`: start the cooldown there |

## Where it goes { #what-the-ground-is }

- Never through a liquid, a chest, bedrock or obsidian, nor into a protected area that forbids the ability.
- Never through a wall or a floor somebody built.
- In `PASS`, a rock or a root beside the user does not stop them, and they find a way in up to 0.75 block away.
- A bigger body needs deeper ground: half its height.
- It ends when its time is over, against what it cannot pass, in a cave, or on a blow that lands before the user is all under.
- At the end the body is put in the nearest room, never in a wall.

## From your other abilities { #from-the-fruits-other-techniques }

| Call | What it does |
|---|---|
| `BurrowAbility.running(entity)` | the burrow of that body, or `null` |
| `BurrowAbility.isUnder(entity)` | is it all under? Server side only |
| `BurrowAbility.aimedFromBelow(user, reach, accepts)` | the body the user looks at, from under the ground |
| `surfaceUnder(user, body)` | ends it now, and comes up under that body |
| `reaches(user, body)` | can it come up there? |
| `BurrowAbility.carryOver(user, held)` | drags a body along the surface |
| `BurrowAbility.dig(user, pos, tool)` | breaks one block with every rule and drop. For any ability |

??? note "Good to know"
    - The camera sits just above the ground, so the player sees what they will strike.
    - While a `PASS` runs, the player breaks, places and strikes nothing by hand.
    - A body left under the ground by a crash is put out when it comes back.
    - Do not list the ability in `akumalib:size_moves`: its pace grows with the user already.
    - `digSound(user, state)` changes the sound of the digging, `null` for none.

## See also

- [Dashes, stomps, flights](movement.md#blockpassageability): `BlockPassageAbility`, through any block
- [Blocks placed for a while](../utilities/blocks.md): a pit that opens and closes
