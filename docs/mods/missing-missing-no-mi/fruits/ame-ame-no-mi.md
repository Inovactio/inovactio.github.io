---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Syrup Land"
---

# Ame Ame no Mi

![](../fruit-icons/ame-ame-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Theme** | Candy syrup |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 7: 5 active, 2 passive |
| **Effects applied** | ![](../effect-icons/floured.png){ .effect-mini }[Floured](../effects.md#effect-floured), [Held in the Syrup](../effects.md#effect-held-in-the-syrup) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="forms/syrup-spear forms/spike-burst objects/syrup-pool"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Syrup Grab (ALT)](../animations/ame-syrup-grab-720.webp){ loading=lazy }
      <figcaption>Syrup Grab (ALT)</figcaption>
    </figure>
    <figure markdown="span">
      ![Spiked Charge (ALT)](../animations/ame-spiked-charge-720.webp){ loading=lazy }
      <figcaption>Spiked Charge (ALT)</figcaption>
    </figure>
    <figure markdown="span">
      ![Slingshot](../animations/ame-slingshot-720.webp){ loading=lazy }
      <figcaption>Slingshot</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Logia Invulnerability Ame { #logia-invulnerability-ame }

![](../abilities/logia-invulnerability-ame.png){ .ability-icon } *Passive*

Applies ![](../effect-icons/floured.png){ .effect-mini }[Floured](../effects.md#effect-floured), [Held in the Syrup](../effects.md#effect-held-in-the-syrup)

Allows the user to avoid attacks by instinctively transforming parts of their body into their specific element

Where an attack goes through, the body opens to show its syrup, then closes: a hole for a fist or an arrow, a cut for a blade. An arrow or a trident that goes through flies on and may hit who stands behind. A server can turn this off with `logiaDodge` in `akumalib-server.toml`, arrows then bounce off.

Whoever hits the user's syrup body in close combat without Haki is stuck in place for a moment. The user's punches hit harder on an enemy stuck in the syrup.

A hit with wheat or bread in hand, or one of them thrown at the user, covers the user in flour. For a while every hit lands on the syrup body, and it holds nobody.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Striker Stuck | 2 s |
| Floured | 10 s |
| Punch Damage on a Stuck Enemy | 4 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Striker Stuck | <span class="awk-v">3 s</span> |
| Floured | <span class="awk-v">5 s</span> |
| Punch Damage on a Stuck Enemy | <span class="awk-v">4 (+2)</span> |

</div>

## Syrup Dive { #ame-travel }

![](../abilities/ame-travel.png){ .ability-icon } *Passive*

The user melts into syrup: crouch on syrup, crystal sugar or a candy cane to sink in, then move freely through it.

- The blocks: hardened syrup (both shades), liquid syrup, crystal sugar, candy canes, sugar crystals and syrup pads (the blocks of [Syrup Land](#syrup-flood)), and the syrup of [Syrup Pool](#syrup-pool).
- Crouch on one of them to sink in; once inside, the user moves through a row of them freely and is not hurt by being inside.
- If the blocks around the user turn into blocks they cannot pass (a temporary land given back, for example) and there is no room left, the user is set in the first open space above.

## Syrup Spear { #syrup-spear }

![](../abilities/syrup-spear.png){ .ability-icon } *Active*

![Syrup Spear](../forms/syrup-spear.png){ .form-picture }

Applies [Held in the Syrup](../effects.md#effect-held-in-the-syrup)

The user's arm stretches far ahead into a spear of hardened syrup. It pierces every enemy in a line and leaves them stuck for a moment.

![](../abilities/syrup-grab.png){ .effect-mini }With the **Alt key** it is **Syrup Grab**: the user's arm stretches far ahead and catches the first enemy in its way. The enemy is brought back stuck against the user's syrup body.

<div class="awk-n" markdown>

| Stat | Syrup Spear | Syrup Grab |
|---|---|---|
| Damage type | Slash | Slash |
| Haki | Hardening | Hardening |
| Cooldown | 6 s | 8 s |
| Damage | 18 | 8 |
| Range | 12 blocks (line) | 12 blocks (line) |
| Stuck | 1.5 s | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Syrup Spear | Syrup Grab |
|---|---|---|
| Damage type | Slash | Slash |
| Haki | Hardening | Hardening |
| Cooldown | 6 s | 8 s |
| Damage | <span class="awk-v">18 (+9)</span> | <span class="awk-v">8 (+4)</span> |
| Range | <span class="awk-v">18 blocks (line)</span> | <span class="awk-v">18 blocks (line)</span> |
| Stuck | <span class="awk-v">2.5 s</span> | <span class="awk-v">4 s</span> |

</div>

## Spike Burst { #spike-burst }

![](../abilities/spike-burst.png){ .ability-icon } *Active*

![Spike Burst](../forms/spike-burst.png){ .form-picture }

Spikes of hardened syrup shoot out of the user's whole body. Every enemy around is hit and thrown back.

![](../abilities/spiked-charge.png){ .effect-mini }With the **Alt key** it is **Spiked Charge**: Covered in spikes of hardened syrup, the user dashes forward. Every enemy on the way is hit and thrown aside.

Spiked Charge waits while [Syrup Land](#syrup-flood) is being cast: the slot is grey and a press costs nothing.

<div class="awk-n" markdown>

| Stat | Spike Burst | Spiked Charge |
|---|---|---|
| Damage type | Slash | Slash |
| Haki | Hardening | Hardening |
| Cooldown | 10 s | 9 s |
| Damage | 20 | 18 |
| Dash | — | 0.5 s |
| Range | 4 blocks (area) | 1.5 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Spike Burst | Spiked Charge |
|---|---|---|
| Damage type | Slash | Slash |
| Haki | Hardening | Hardening |
| Cooldown | 10 s | 9 s |
| Damage | <span class="awk-v">20 (+10)</span> | <span class="awk-v">18 (+9)</span> |
| Dash | — | <span class="awk-v">0.75 s</span> |
| Range | <span class="awk-v">6 blocks (area)</span> | <span class="awk-v">2.5 blocks (area)</span> |

</div>

## Slingshot { #slingshot }

![](../abilities/slingshot.png){ .ability-icon } *Active*

Applies [Held in the Syrup](../effects.md#effect-held-in-the-syrup)

While the key is held, the user's syrup body stretches back like a slingshot. When it is let go, the body snaps forward and throws the user where they look. The longer it is held, the farther the leap and the harder the blow.

The first enemy in the way is struck and stuck in the syrup.

It waits while [Syrup Land](#syrup-flood) is being cast: the slot is grey and a press costs nothing.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt |
| Haki | Hardening |
| Cooldown | 8–12 s |
| Charge | 2 s |
| Leap Length | 10–30 blocks |
| Damage | 6–20 |
| Stuck | 1.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt |
| Haki | Hardening |
| Cooldown | <span class="awk-v">6–9 s</span> |
| Charge | 2 s |
| Leap Length | 10–30 blocks |
| Damage | <span class="awk-v">6–20 (+3–+10)</span> |
| Stuck | 1.5 s |

</div>

## Syrup Pool { #syrup-pool }

![](../abilities/syrup-pool.png){ .ability-icon } *Active*

![Syrup Pool](../objects/syrup-pool.png){ .form-picture }

Applies [Held in the Syrup](../effects.md#effect-held-in-the-syrup)

The user spreads a pool of syrup on the ground where the user is looking. Whoever steps in it is stuck.

Using it again hardens the pool into spikes that hit every enemy standing in it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Duration | 8 s |
| Damage | 14 |
| Range | 4 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Duration | <span class="awk-v">12 s</span> |
| Damage | <span class="awk-v">14 (+7)</span> |
| Range | <span class="awk-v">6 blocks (area)</span> |

</div>

<div class="awk-only" markdown>

## Syrup Land { #syrup-flood }

![](../abilities/syrup-flood.png){ .ability-icon } *Active · Awakening*

Awakened. Cast on the ground, standing still. While it lasts, the land around the user turns to a world of green candy that follows them, column by column, in three tiers. Depending on the server, it stays for good or goes away at the end.

**Tier 1**, at once: the ground turns to green syrup, hardened or liquid: enemies sink into the liquid syrup and wade through it slowly, the user and their allies at their full speed.

**Tier 2**, 3 seconds later: crystal sugar and pools of liquid syrup, and the biome turns to candy. Enemies on it are stuck in the syrup.

**Tier 3**, 5 seconds later: candy canes and sugar crystals. Every 4 seconds the syrup hardens on up to 3 enemies on it and holds them 1 second; as it ends, it hardens on every enemy on it. A floured enemy slips out of it.

| Stat | Value |
|---|---|
| Cooldown | 300 s |
| Charge | 2 s |
| Hold | 120 s |
| Range | 24 blocks (area) |
| Damage | 4–8 |
| Tier 3 Hardens Every | 4 s |

- The damage above is what it really deals: 4 as an enemy is hardened, 8 to each enemy at the end.
- **The land**: a disc of 24 blocks round the user (the server's `ameFloodRadius` in `inomissing-server.toml`, 8 to 64). It follows the user: as they move, new ground in the disc turns, and what already turned stays as it is. It turns ground from 16 blocks under the user's feet to 24 blocks over them; a cliff higher than that turns once the user has climbed.
- **Under a roof** (a cave, a house, an overhang): while the user has one over them, the floor nearest their height turns in every column too, as well as the ground in the open above. A built floor (planks, bricks...) stays as it is.
- **The wave**: the ground within 8 blocks of the user takes tier 1 at once. Farther out tier 1 runs from column to column at 2 blocks a second, faster the more land is already turned (up to 6 blocks a second): the whole land of radius 24 in about 12 seconds.
- **The tiers**: a column takes tier 2 three seconds after it took tier 1, and tier 3 five seconds after tier 2, each time only once the four columns beside it hold the tier under. So the rim of the land stays at tier 1 and the next ring at tier 2: the land rises in steps from its edge.
- **Tier 1, the ground**: every block of the natural relief with an open face (the floor, the side of a cliff, the underside of an overhang: dirt, grass, sand, gravel, rock, snow, ice, ores) and the block under it turn to hardened syrup, in two shades. On the floor, 2 by 2 clumps of liquid syrup are mixed in (about 30% of the floor). Liquid syrup never flows: a body sinks into it to half its height and wades through it at about 40% of its speed. A plant that cannot stand on syrup goes.
- **Tier 2**: 2 by 2 clumps of crystal sugar (about 20% of the floor) and round pools of liquid syrup 3 or 5 blocks across (one in most 8 by 8 squares). The biome turns to the green candy land, from 8 blocks under the ground to 24 over it.
- **Tier 3**: candy canes 3 to 5 blocks tall with their crook (one in most 5 by 5 squares), sugar crystals and little heaps of hardened syrup, 1 or 2 blocks high. They are placed whole or not at all: never into a block or a body.
- **Trees** become, at tier 3, a candy cane as tall as their trunk, with its crook; their leaves and the vines hanging from them go. The other lands' decor turns too: mangrove roots to candy cane, bushes of leaves to sugar crystals, lily pads to syrup pads. Water stays water.
- **On the bodies**: enemies standing on tier 2 or 3 get Slowness V, renewed every second: they barely move, and they count as stuck in the syrup for the user's punches (+4, see [Logia Invulnerability Ame](#logia-invulnerability-ame)). Every 4 seconds, up to 3 enemies on tier 3, picked at random, are hardened in: 4 damage, held in place for 1 s (0.5 s for a boss) and thrown off their mount. When the land ends at its time, or because the user uses it again, every enemy on tier 3 takes 8 damage. Cut short by anything else (Seastone, a net, the loss of the fruit), it gives no last blow. A body more than 16 blocks under or 24 blocks over the ground is not on the land.
- An enemy covered in flour (another syrup user, see [Floured](../effects.md#effect-floured)) is neither stuck, held nor hurt by the land. The user and their allies wade through the liquid syrup at their full speed while the land lasts.
- **What it never changes**: what somebody built, structures (in the base mod's structures, only their floors of soil), places where the user may not change blocks (protected areas, or the base mod's ability griefing rule off: the land then holds its tiers and changes nothing).
- **Another awakening's land** (Paper Land, Dai Numachi, Daishinrin...) is ground like any other: its ground turns to syrup and its decor (towers, books, canes...) is taken out. If both lands are temporary, whichever ends first, the right blocks come back.
- **What it leaves** is the AkumaLib server setting `logiaAwakeningTerrain` in `akumalib-server.toml` (section `awakenedFruits`), read at each cast; a fruit can have its own mode in `logiaAwakeningTerrainFruits` (`"inomissing:ame_ame_no_mi=TEMPORARY"`):
    - `PERMANENT` (default): the land stays candy for good, biome included. A later cast goes on from the tiers the land already holds.
    - `TEMPORARY`: every block and the biome come back when it ends, also when the user dies, logs out or changes world, and when the server stops.
    - `OFF`: the technique cannot be used ("Syrup Land is turned off on this server.").
- **The cast**: 2 seconds with the feet on the ground. The user can look around but not walk or jump, and a blow still pushes them. In the air or on a mount the slot is grey, and a press costs nothing. A technique that moves the user (Slingshot, Spiked Charge) waits for the end of the cast, and the cast for the end of that technique.
- **Ends** after 120 s, when used again (from anywhere, in the air too), or when the user dies or leaves the world. The cooldown of 300 s starts when it ends; a cast cut short gives a share of it. The other techniques can be used while it lasts.
- Size: a smaller user's land is smaller; a giant's is not bigger than the setting. NPCs never use it.

</div>
