# Short sight and fog

!!! note "AkumaLib 7.3.0, on 1.21.1 only"
    New in AkumaLib 7.3.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

Two ways to close a body's view without blinding it: a **short sight** laid on a body for a while (a dome of darkness, a
cloud of smoke), and a **thick fog per biome** (a land of smoke). Both end the fog at a distance and leave sprinting,
critical hits, the light and the screen alone, unlike vanilla's blindness and darkness. The shorter of the two is shown.

## `ShortSight`: a body sees only N blocks

```java
ShortSight.apply(target, 3, 60);          // 3 blocks for 3 seconds
ShortSight.apply(target, 8, 200, true);   // 8 blocks, pierced by Observation Haki
```

<figure markdown>
![Short sight at 8, 4 and 3 blocks](../../assets/akumalib/sight/short-sight.png){ loading="lazy" }
<figcaption>No effect, then a short sight of 8, 4 and 3 blocks. The stand in front is 2 blocks away; the body 6 blocks away is gone under a sight of 4.</figcaption>
</figure>

- **What the body sees**: its fog ends at N blocks; no living body farther than that is drawn, nor its name tag (the
  nearest point of its box counts). Blocks and other entities beyond are lost in the fog.
- **A mob** under it does not take a target beyond N blocks (`LivingChangeTargetEvent` refused) and drops one it had at
  its next tick: a monster loses the player who walked out of the cloud.
- **The shorter sight wins**, laid first or last. A longer sight that lasts longer comes back when the shorter ends, and
  a longer one that ends sooner is dropped. Re-lay it while your zone holds: the shorter one's own hidden sight is not kept.
- **Observation Haki**: with `observationPierces`, the sight does not count while the body's Kenbunshoku aura is on (the
  base mod's `KenbunshokuHakiAuraAbility`, continuous). A plain sight laid on the same body still counts.
- **Size**: the distance grows with the viewer's size (`AkumaSize.size`, players): a giant at `SIZE` 4 sees four times as
  far. A creature sees N blocks.
- **Effects**: `akumalib:short_sight` and `akumalib:pierceable_short_sight` (`AkumaEffects`), the amplifier being the
  blocks less one (0 = 1 block, 7 = 8). Both show as "Short Sight". Milk does not take them off. Lay them with
  `ShortSight.apply` only: `addEffect` would keep the higher amplifier, which is the longer sight.

| Method | Gives |
|---|---|
| `apply(target, blocks, ticks[, observationPierces])` | lays it, server side; 1 to 256 blocks |
| `apply(target, blocks, ticks, observationPierces, shown)` | the same, with your own effect `shown` in the HUD and the inventory in place of the sight's icon (*since 7.4.0*) |
| `blocks(viewer)` | the shortest sight now, in blocks, the size left out; 0 when none |
| `distance(viewer)` | the same with the size counted; -1 when none |
| `sees(viewer, seen)` | whether `seen`'s box is within that distance of the viewer's eyes |
| `observing(body)` | whether its Kenbunshoku aura is on |

## `BiomeFog`: a thick fog per biome

A biome file carries its fog's colour, never its distance: vanilla thickens fog in the Nether, under water, in lava and
powder snow and under blindness or darkness, never per biome. `BiomeFog` is a data map on the biome registry, sent to the
players with the registries, so a datapack may add or tune a line:

```json
// data/<namespace>/data_maps/worldgen/biome/fog.json
{
  "values": {
    "akumalib:darkness_land": { "end": 16 },
    "akumalib:smoke_land": { "end": 24 }
  }
}
```

<figure markdown>
![The smoke land's fog](../../assets/akumalib/lands/smoke-land.png){ loading="lazy" }
<figcaption>The plains, then the smoke land, whose fog ends at 24 blocks.</figcaption>
</figure>

- The fog ends at `end` blocks (1 to 1024) while the **camera** is in the biome, for everyone.
- It starts at `start`, a share of `end` (0 to 1, optional): `{ "end": 48, "start": 0.25 }` is clear for 12 blocks and
  thickens to 48; `0` is thick from the eye. Without it, `BiomeFog.DEFAULT_START` (0.1, the Nether's). Under a short
  sight shorter than the biome's fog, the default is used.
- It thickens over a second (`BiomeFog.EASE_TICKS`) as the camera comes in and lifts as long as it leaves, so a land has
  no hard wall. A short sight eases the same way.
- It belongs to the biome, so to the place: a Logia land that keeps its biome keeps its fog (`PERMANENT`), one that
  gives its biome back takes its fog with it (`TEMPORARY`).
- The game's own fog wins where it is thicker: under water, in lava, under blindness.
- A fog that ends past the view distance ends at the view, and still starts at its share: at a 3-chunk view, a
  `{ "end": 56, "start": 0 }` fog is thick from the eye to 48 blocks.
- `BiomeFog.end(holder)` reads a biome's line, -1 for none; `BiomeFog.start(holder)` its start, the default for none.

Known limit: vanilla draws no volume of fog, so a player outside the biome sees into it.

## Under a shader pack

*Since 7.4.0, on 1.21.1 only.* Iris hands the game's fog to the shader pack, and most packs leave it out: they draw their own air. With a pack in use,
`SightVeil` (client) therefore lays the same fog over the finished picture, from the depth of the scene. Nothing to call:
both the short sight and the biome fogs have it, and nothing is drawn without a pack.

- **Same fog**: the start, the end, the curve and the colour are those the game ended with after every listener. A mod that
  lifts the fog for one player, or colours it, through `ViewportEvent.RenderFog` or `ComputeFogColor` does so under a pack too.
- **Only ours**: a fog another mod sets by itself in `ViewportEvent.RenderFog` is not drawn again, and a thicker one of the
  game's own (water, lava, blindness) is left to the pack.
- **What is seen through** (a stained pane, the water, the wall of a dome) has a depth of its own, so the veil stops on it. A
  wall of the fog's colour, all round the eyes where the fog ends, hides from the pack what lies beyond. What stands between the
  two is shown clear, not faded.
- **What leaves no depth** (a glow added to the picture, a name tag) is covered as much as what is behind it.

## Tests

`ShortSightGameTests`: the effect laid and read back, the shorter kept and the longer back after it, Observation Haki
piercing only the sight laid so, a giant's sight grown by its size, a zombie and a marine dropping and refusing a target
beyond their sight; the fog table's lines for the smoke and darkness lands, none for the plains, and the second's ease; a line's `start` read, its default, and one past 1 refused. What the client
draws is checked in game (fog at 3, 4, 8 and 24 blocks, a body beyond hidden).
