---
title: Between dimensions
description: Send a player, his boat and those in it to another dimension, and ask what the overworld is like from any dimension.
classes: [AkumaDimensionTravel, OverworldLookup, SteadyBiomes]
---

# Between dimensions

## Send somebody: AkumaDimensionTravel { #dimension-travel }

<!-- code: TravelExamples#send title="on the server" -->

| Method | What it does |
|---|---|
| `preload(level, pos)` | loads the place. It makes the server wait: call it early, not as he leaves |
| `send(body, level, pos, speed)` | he arrives in movement: thrown, lifted, falling |
| `place(body, level, pos, yaw)` | he arrives standing still, there or one block beside |
| `launch(body, speed)` | a push that a boat with a player in it obeys. Give it the boat, not the player |

- `send` takes the boat and everybody in it. `place` takes him out of it.
- Both give back the body **in the new dimension**, or `null` when it could not go. For a creature, it is another object: use that one from then on.
- His fall is forgotten: he does not die of it as he arrives.
- You choose the place: `send` does not look for the ground, and `place` puts him in a wall when all is full.

<!-- code: TravelExamples#place title="on the server" -->

To bring him back later where he was, see [Pocket worlds and mending](pocket-worlds.md).

## Ask the overworld: OverworldLookup { #overworld-lookup }

Islands in the sky only over the sea, a world that follows the coasts: your terrain must know what the overworld is like below.

<!-- code: WorldLookups#main title="OverworldLookup" -->

- No chunk is read or loaded, so it is safe while terrain is made, and follows any mod that changes the biomes.
- `coverage` gives a slope at the coast. A plain yes or no gives a cliff.
- `coverage` costs twenty-five times more than `is`: keep its answer for a column.
- `overworld()` and `biomeAt(x, z)` give `null` when no server runs. Never ask them in a constructor.

### The same biome every time: SteadyBiomes { #the-same-answer-on-every-thread }

On the exact line between two biomes, the game may answer one, then the other. When your code searches a biome and something else checks it later, ask through this:

<!-- code: WorldLookups#steady title="on the server" -->

`OverworldLookup` does it already.

## See also

- [Terrain of your own](../worldgen/index.md)
- [Pocket worlds and mending](pocket-worlds.md)
- [Places and seats](bodies-and-places.md)
