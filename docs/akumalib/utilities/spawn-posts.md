---
title: Spawn posts
description: A block that keeps guards, prisoners or a boss standing at its place while a player is near, and costs nothing otherwise.
classes: [SpawnPost, SpawnPostBlockEntity]
---

# Spawn posts

Guards at a door, prisoners in a cell, a boss in its hall: a post puts them there when a player comes near, and replaces the missing ones. While nobody is near, it does nothing.

## On a block of yours { #a-post-on-your-own-block }

<!-- code: GuardPost#main title="GuardPost.java" -->

<!-- code: GuardPostBlock#main title="in your block" -->

You register the block and its block entity yourself: AkumaLib has none. Make the block without collision, with `noCollission()`: they appear in it. If it hangs over the floor, override `drop()`: how many blocks down the floor is looked for.

## What it keeps { #what-a-post-is }

| Value | If you say nothing | What |
|---|---|---|
| `kind` | nobody | the entity, as text |
| `max` | 1 | how many |
| `delay` | 600 | the ticks before a missing one is replaced |
| `persistent` | false | true: the same ones for ever. A dead one is not replaced |
| `stock` | −1 | how many it may replace, before it is renewed. −1: no limit |

Three ways to give them:

- `fallback`, as above, for a block with nothing written in it. Best for a structure you generate: change the code, and the posts already in the worlds follow;
- `set(kind, max, delay, persistent)`, by code;
- `/data merge block ~ ~ ~ {kind:"mymod:guard",max:2}`, by hand.

## What happens { #what-a-post-does }

| When | What |
|---|---|
| a player comes within `radius()` for the first time | they all appear |
| some are missing | they come back one at a time, each after `delay` |
| no player within 128 blocks | they go, and come back one at a time too. The `persistent` ones sleep: the same ones wake together, where they stood |
| the post is renewed | it fills up at once, as new |

To renew a post, override `renewed(level)`: it returns the time of the last renewal. In a [dimension that mends itself](pocket-worlds.md#mending-zones), there is nothing to write.

- For a tower, override `reaches(player, y)`: only the players of that floor wake it.
- One that must go away on its own, a freed prisoner, implements `SpawnPost.Roaming`: the post lets it be.

!!! warning "Save what a persistent one must keep"
    It is taken out of the world and put back: only its saved values survive.

## Without a block { #spawnpost-alone }

<!-- code: PostExamples#alone title="in what holds the post" -->

`save(tag)` and `load(tag)` go with yours. `people()` gives the ids of those who are there.

## See also

- [Pocket worlds and mending](pocket-worlds.md)
- [NPCs: looks, clothes, names](../entities/npc-looks.md)
