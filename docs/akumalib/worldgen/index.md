# Worldgen and dimensions

What an addon needs to shape terrain of its own, or a whole dimension: the registers for its codecs and types, and four tools for the questions worldgen code keeps running into.

The world events and the loot injection are in this section too: [World events](../utilities/world-events.md), [Loot injection](../loot-injection/devil-fruit-boxes.md).

## The registers

Your `AkumaRegistry` carries a deferred register for each of these, like every other kind of entry. Put every one you fill on the mod event bus, as in [Your first technique](../getting-started.md#3-attach-the-deferred-registers-to-the-event-bus).

| Register | For |
|---|---|
| `FLUIDS`, `FLUID_TYPES` | fluids, and the type that says how one behaves (swimming, boats, fog) |
| `DENSITY_FUNCTION_TYPES`, `BIOME_SOURCES`, `CHUNK_GENERATORS`, `FEATURES`, `PLACEMENT_MODIFIER_TYPES` | terrain of your own: their codecs and types, the instances coming from datagen |
| `STRUCTURE_TYPES`, `STRUCTURE_PLACEMENT_TYPES`, `STRUCTURE_PIECE_TYPES` | structures; a piece type left unregistered loses its structure on reload |

## The tools

<div class="grid cards" markdown>

-   :material-grid:{ .lg .middle } **[Cell grids](../utilities/cells.md)**

    ---

    `AkumaCells`: a deterministic grid of jittered cells, so several readers agree on where a feature is.

-   :material-earth-arrow-right:{ .lg .middle } **[Asking the overworld](../utilities/overworld-lookup.md)**

    ---

    `OverworldLookup`: the overworld's biome and seed from another dimension's worldgen thread, without loading a chunk.

-   :material-rocket-launch-outline:{ .lg .middle } **[Dimension travel](../utilities/dimension-travel.md)**

    ---

    `AkumaDimensionTravel`: send a body, its vehicle and its riders to another dimension with a velocity that survives.

-   :material-door-open:{ .lg .middle } **[Pocket worlds](../utilities/pocket-worlds.md)**

    ---

    `PocketGuests`, `AkumaDimensionTravel.place`, `WorldMending`: a power's own world, its guests and their way back.

-   :material-map-clock-outline:{ .lg .middle } **[Mending zones](../utilities/mending-zones.md)**

    ---

    `WorldMending.Zones`: a mended dimension cut into zones, each with its clock, that wait while a player is inside.

-   :material-flag-outline:{ .lg .middle } **[Spawn posts](../utilities/spawn-posts.md)**

    ---

    `SpawnPost`, `SpawnPostBlockEntity`: a marker that keeps its entities standing only while a player is near, as new after each mending.

-   :material-puzzle-outline:{ .lg .middle } **[Jigsaw pools](../utilities/jigsaw.md)**

    ---

    `AkumaJigsaw`: add pieces (features, templates) to another mod's jigsaw pools.

-   :material-pine-tree:{ .lg .middle } **[Blade trees](../utilities/blade-trees.md)**

    ---

    `BladeForest`, `akumalib:blade_tree`: a forest of blade trees from a seed, for a plan of your own or a world. On 1.21.1 only (7.3.0).

</div>
