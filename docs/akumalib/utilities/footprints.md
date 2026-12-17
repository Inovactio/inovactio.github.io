# Features that avoid each other

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`AkumaFootprints` keeps one list of the overworld features that several addons place on their own [cell grids](cells.md), so that they avoid each other: one addon's ocean prison and another's geyser never on the same stretch of sea, though neither addon knows the other.

An addon **registers a footprint**: an id, a priority, its grid, its filter and the radius each feature takes on the surface. Then, wherever it decides that a cell holds a feature, it asks whether that feature **gives way**:

```java
public static final ResourceLocation FOOTPRINT = ResourceLocation.fromNamespaceAndPath(MODID, "towers");

// as the mod is built, before any world starts
AkumaFootprints.register(AkumaFootprints.Footprint.of(FOOTPRINT, 10, MyCells::grid, MyCells.FILTER, 64));

// in the grid's own filter: a tower that meets a feature of higher precedence is not there
static final AkumaCells.Filter FILTER = (x, z) -> isOcean(x, z)
        && !AkumaFootprints.yields(FOOTPRINT, OverworldLookup.seed(), x, z);
```

`yields` is a pure computation from the seed, safe on any worldgen thread, like the grids themselves.

## Precedence

Two features meet when they are closer than their two radii (exactly that far apart, they touch and both stand). Of the two:

- the one of the **higher priority** stands, the other gives way;
- at equal priority, the **smaller id** stands.

It is a total order on what each footprint declares, never the order mods registered in: mod loading order is not stable, and both sides must give the same answer. `yields` only looks at footprints that outrank the one asking, so the footprint at the top pays nothing for the check.

What "giving way" means is the addon's own. A feature can drop its cell, as in the filter above, or move: Sky Island's geyser takes another way round its island when its first spot meets a prison, so that the island keeps its way up.

## Features off their cell's centre

A feature is at its cell's centre unless a `Locator` puts it elsewhere. Declare how far it can land from the centre, the **reach**: the scan widens by it, and a feature put past it is not found.

```java
AkumaFootprints.register(AkumaFootprints.Footprint.of(FOOTPRINT, 0, Islands::grid, Islands.FILTER, 5)
        .locatedBy(Islands::geyserSpot, Islands.GEYSER_MAX_DISTANCE));
```

⚠️ Like a filter, a locator is a pure function of the seed and the cell.

## Register the feature as it finally stands

Register the filter and the locator **with** their own call to `yields`: a feature then gives way only to features that are really there, and not to one that gave way itself. The chain cannot loop, because each call only asks footprints of strictly higher precedence.

⚠️ This is also why an addon must never ask `yields` about a footprint other than its own from inside a filter: only its own footprint's question is ordered.

## Worlds played before

A world never loses a feature it may already have. Features avoid each other only between the footprints the world was **founded** with: those registered the first time it started, when no chunk of its overworld had been generated yet.

- A world made before an addon registered its footprint (one with region files at its first start under this library) founds none, and keeps every feature where it always was.
- An addon added to a world later is not a founder: its features avoid nothing there, and nothing gives way to them.

The founders are kept in the world's `data/akumalib_footprints.dat`, and `AkumaFootprints.founders()` reads them. A footprint registered after a world started is not among its founders.

⚠️ A test world kept from run to run was played before: it founds nothing. Test the precedence with the pure form, every input handed in:

```java
AkumaFootprints.Rival rival = AkumaFootprints.rival(List.of(mine, standIn), Set.of(MINE, STAND_IN), MINE, seed, x, z);
```

and give the addon's own search a way to take the rule from the test, as Sky Island's `searchGeyserSpot(seed, cell, clear)` does.

## Cost

A call costs about a microsecond when the footprints above hold rare features (measured with a wide grid of 1,024 blocks and one of 704 with a reach of 300). It reads every cell of the higher footprint within its radius plus its reach of the place, rejects the far ones by their centre first, and only then runs that footprint's filter and locator.
