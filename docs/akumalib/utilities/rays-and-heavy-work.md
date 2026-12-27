---
title: Rays and heavy work
description: A long ray that never loads a chunk, thousands of blocks or hundreds of entities over a few ticks, and the Devil Fruits already taken in a world.
classes: [LoadedRay, SpreadWork, FruitRegister]
---

# Rays and heavy work

## A long ray { #loadedray }

`Level.clip` reads every block on its way, and loads or makes each chunk it crosses: 64 of them for 1024 blocks. `LoadedRay` stops where the loaded world stops:

<!-- code: HeavyWork#ray title="LoadedRay" -->

Where the loaded world stops, it looks for solid blocks only, whatever your `ClipContext` says.

Mine Mine no Mi's own rays are already corrected, unless the server turned that off: `WyHelper.rayTraceBlocksAndEntities` loads nothing ([`fixAbilityWorldWork`](../reference/settings.md#fixAbilityWorldWork)), and `rayTraceEntities` stops at walls ([`fixHitScan`](../reference/settings.md#fixHitScan)).

## Too much for one tick { #spreadwork }

<!-- code: HeavyWork#spread title="on the server" -->

The result is the same, a few ticks later. Each tick gives 15 ms to the balls of a world.

For a small job that you cut in pieces yourself: [the tick queue](ability-helpers.md#tick-queue).

## The fruits already taken { #fruitregister }

What the book of `/fruits` shows:

<!-- code: HeavyWork#fruits title="on the server" -->

An `Entry` has the fruit, its state (on the ground, held, eaten) and who has it. With `true`, for an operator, also where it lies and since when.

## See also

- [Find a target](targeting.md)
- [Blocks placed for a while](blocks.md)
