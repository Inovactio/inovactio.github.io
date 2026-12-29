---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - skypiea
  - sky island
  - dimension
---

# Sky Island

![](../../assets/icons/sky-island.png){ .mod-icon }

**Mine Mine no Mi: Sky Island** adds **Skypiea as a dimension of its own** to [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod): the sea of clouds, the Angel Islands and their Skypiean villages, the Upper Yards where the City of Gold was lost and Enel's priests hold their Ordeals, Birka, and Weatheria, the weather scientists' floating island. The way up is a **Knock-Up Stream** erupting from the floor of the deep ocean.

| | |
|---|---|
| Version documented | **1.1.2**, on Minecraft 1.21.1 and on Minecraft 1.20.1 |
| Mod id | `inosky` |
| Minecraft | 1.20.1 (Forge, 1.1.2, `inosky-1.1.2.jar`) and 1.21.1 (NeoForge, 1.1.2, `inosky-1.21.1-1.1.2.jar`, a release since 1.1.1, no longer a beta): see [Moving to 1.21.1](../../moving-to-1.21.1.md#sky-island) |
| Download | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island) · [1.1.2 for 1.20.1](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island/files/10699981) · [1.1.2 for 1.21.1](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island/files/10679952) · [changelog](changelog.md) |
| Languages | English, French |

!!! note "Worlds"
    Worlds are generated from this version's rules. A later version may change what stands in chunks that have not been explored yet; what you have seen stays as it is.

## Requirements

| Mod | On 1.20.1 (Sky Island 1.1.2) | On 1.21.1 (Sky Island 1.1.2) |
|---|---|---|
| Minecraft | 1.20.1 | 1.21.1 |
| Loader | Forge **47.4.2** or later | NeoForge **21.1.208** or later, Java 21 |
| [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) | 0.11.6: an older one is refused at start, with its name | **`1.21.1-0.11.1`** or later: Sky Island 1.1.1 and newer do not start with 0.11.0 |
| [AkumaLib](../../akumalib/index.md) | **7.1.0** or later (7.1.1 is recommended) | **7.3.0 for 1.21.1** or later |
| [Race Race no Mi](../race-race-no-mi/index.md) | optional | optional (1.1.0 for 1.21.1) |
| [Valkyrien Skies 2](https://www.curseforge.com/minecraft/mc-mods/valkyrien-skies) | optional (2.4.11 or later) | none: Valkyrien Skies has no 1.21.1 version |

Client **and** server. On 1.21.1, update Mine Mine no Mi to 0.11.1 and AkumaLib to 7.3.0 or newer (7.4.0 is the latest) **on the server and on every client** together with Sky Island 1.1.2. A 1.20.1 world is not converted: start a new world. What plays differently there: [Moving to 1.21.1](../../moving-to-1.21.1.md#sky-island).

!!! note "The base mod's sky islands"
    Mine Mine no Mi's own sky islands no longer generate in the overworld: Skypiea takes their place. Those already generated in an existing world stay where they are.

## The dimension

| | |
|---|---|
| **[Getting there and back](getting-there.md)** | the Knock-Up Stream, the express shrimp at Heaven's Gate, falling back to the overworld under a balloon octopus |
| **[Getting around](getting-around.md)** | the waver, the Milky Roads between the islands |
| **[Angel Islands](angel-islands.md)** | islands of cloud: Skypiean villages, the White Berets, Angel Beach, Heaven's Gate |
| **[Upper Yards](upper-yards.md)** | the great islands of earth: the Giant Jack and its Golden Bell, Shandora and the golden Shandora, the Shandias and their camps, the altars, the great serpent, the Sanctuary of God, the Ordeals of the four priests and of Enel |
| **[Birka](birka.md)** | Enel's homeland: scorched islands in ruins round their crater, and the few towns the lightning spared |
| **[Weatheria](weatheria.md)** | the weather scientists' floating island: Haredas, the scientists, weather for sale |
| **[Wildlife](wildlife.md)** | the South Bird, two flying mounts, the Cloud Fox and the Giant Dog; the fish of the cloud sea; the three predators of the Upper Yards |
| **[Dials](dials.md)** | the eight dials the base mod does not have, and the Vision Photo |
| **[Clothes](clothes.md)** | the sky peoples' clothes as items: 45 pieces, where to get them, which can be dyed; the people's generated looks |
| **[Blocks](blocks.md)** | the clouds, the village blocks and the weather cloud in 3D, with their recipes; the conch lantern, the Vearth urn and its sherds (on 1.21.1, Minecraft's decorated pot) |
| **[Advancements](advancements.md)** | the Sky Island tab, a thread through Skypiea |
| **[Configuration](configuration.md)** | the geyser's rhythm, the fall back, the dials, the Vision Photo's pictures; the `/geyser` command; the builders' tools |

Skypiea sits **above the overworld's deep oceans** and nowhere else: its islands and its sea of clouds only exist where the overworld below is deep ocean. **The cloud sea** is a sea you swim in and sail on, with a swell; boats float on it. It is **translucent**: you see the fish under you. A **fishing rod** works in it, and an empty bucket takes a block of it away (the **Sea Cloud Bucket**).

## Compatibility

- **Worldgen mods**: Skypiea reads the overworld's own biomes to find the deep oceans (`minecraft:is_deep_ocean`) and changes nothing in the overworld beyond the geyser. Checked with **Terralith** and with **TerraBlender + Biomes O' Plenty**: geysers and islands appear as usual.
- **Fishing mods**: a fishing rod works in the cloud sea, and what is caught is left to the game's own table or to any mod that listens to the fishing event. The cloud sea is still not water: it does not weaken a Devil Fruit user.
- **Biome tags**, for other mods and datapacks: `inosky:is_skypiea`, `inosky:is_cloud_sea`, `inosky:is_angel_island`, `inosky:is_upper_yard`.
- **Item tag `inosky:dials`** (since 1.0.2), for other mods, modpacks and datapacks: every dial, Sky Island's eight and Mine Mine no Mi's eight. Others can add theirs: [Cruise Cruise no Mi](../cruise/index.md) 0.7.0 (on 1.20.1 only) adds its Thunder, Jet and Tone Dials, and its [Dial Tinkerer](../cruise/traits.md#traits-of-the-sky) trait keeps a used dial of the tag one time in five.
- **[Race Race no Mi](../race-race-no-mi/index.md)** (optional, since 1.1.0): the sky's NPCs take their race from it (Skypieans, White Berets, dial merchants and the Waver Dealer are Skypieans; the Shandia are Shandia; Birka's people, the divine soldiers, the four priests, Enel and Haredas are Birkans; Weatheria's scientists stay human), its sky people master the Jet, Ball and Water Dials ([Dials](dials.md#in-the-hands-of-the-sky-people)) and ride the waver better ([Getting around](getting-around.md#the-waver)).
- **[Impel Down](../impel-down/index.md)** (optional, 1.0.0 for 1.21.1; **Sky Island 1.1.1 on 1.21.1**): in a world started with both mods, a geyser whose spot falls on one of Impel Down's prisons or its gate comes up a little further on the sea instead, and the island keeps its way up. A world started before keeps every geyser where it was. See [Getting there](getting-there.md#geysers-and-impel-downs-prisons).
- **Machines of other mods** (block breakers and the like) breaking a block or opening a chest do not raise the alarm in Birka or a Shandia camp.
- **A future Mine Mine no Mi update** that moves what Sky Island hooks into for its Ordeals does not stop the game: that part is skipped and named in the log.
- **[Valkyrien Skies 2](https://www.curseforge.com/minecraft/mc-mods/valkyrien-skies)** (optional, 2.4.11 or later; **Minecraft 1.20.1 only**: Valkyrien Skies has no 1.21.1 version, so on 1.21.1 no ship rises to Skypiea): a ship sailed into an erupting Knock-Up Stream rises to Skypiea **with its crew**, lands on open cloud sea and floats on it. A ship that falls out of Skypiea goes back to the overworld with its crew — and **needs a balloon octopus**, clicked on any block of the ship, just as a boat does: without one it falls at full speed and everyone aboard takes the [hard landing](getting-there.md#the-way-back) (the ship itself stays whole). Anybody seated at the helm arrives standing on the deck. If Valkyrien Skies runs into an error, Sky Island turns its ship support off with one warning instead of breaking. Sky Island never requires Valkyrien Skies.
