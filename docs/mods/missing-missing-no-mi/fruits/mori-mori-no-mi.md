---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Daishinrin"
---

# Mori Mori no Mi

![](../fruit-icons/mori-mori-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Theme** | Forest |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 15: 10 active, 5 passive |
| **Transformations** | [Kinniku Mori Mori](#kinniku-mori-mori) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/jukon forms/edayari forms/konwan forms/kinniku-mori-mori forms/wakagi forms/hanaguruma objects/senbon-kui objects/jurin-heki"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Jukon](../animations/mori-jukon-720.webp){ loading=lazy }
      <figcaption>Jukon</figcaption>
    </figure>
    <figure markdown="span">
      ![Edayari](../animations/mori-edayari-720.webp){ loading=lazy }
      <figcaption>Edayari</figcaption>
    </figure>
    <figure markdown="span">
      ![Konwan](../animations/mori-konwan-720.webp){ loading=lazy }
      <figcaption>Konwan</figcaption>
    </figure>
    <figure markdown="span">
      ![Hanaguruma](../animations/mori-hanaguruma-720.webp){ loading=lazy }
      <figcaption>Hanaguruma</figcaption>
    </figure>
    <figure markdown="span">
      ![Kinniku Mori Mori](../animations/mori-kinniku-720.webp){ loading=lazy }
      <figcaption>Kinniku Mori Mori</figcaption>
    </figure>
    <figure markdown="span">
      ![Wakagi: the sapling](../animations/mori-wakagi-720.webp){ loading=lazy }
      <figcaption>Wakagi: the sapling</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Logia Invulnerability Mori { #logia-invulnerability-mori }

![](../abilities/logia-invulnerability-mori.png){ .ability-icon } *Passive*

Allows the user to avoid attacks by instinctively transforming parts of their body into their specific element

Where an attack goes through, the body opens to show its wood, then closes: a hole for a fist or an arrow, a cut for a blade. An arrow or a trident that goes through flies on and may hit who stands behind. A server can turn this off with `logiaDodge` in `akumalib-server.toml`, arrows then bounce off.

<div class="awk-n" markdown>

The user's body is made of living wood, fire always hurts them and deals 50% more damage.

</div>

<div class="awk-a" markdown>

The user's body is made of living wood, fire always hurts them and deals 50% more damage.

<span class="awk-v">Awakened, fire deals only 25% more damage.</span>

</div>

## Kodama { #mori-travel }

![](../abilities/mori-travel.png){ .ability-icon } *Passive*

The user melts into wood: crouch on a tree, wood, leaves, roots, bamboo or moss to enter it, then move freely through it. Not as a golem.

- The blocks the user passes through: every log and wood block (stripped ones and the Nether stems too), leaves, planks, wooden doors, mangrove roots, vines (cave, weeping and twisting vines too), bamboo and bamboo blocks, moss blocks and moss carpets. A wooden wall or door lets the user through.
- The user only goes in while crouching on one of these blocks; once inside, they move freely through them and do not choke.
- Not in the golem form of Kinniku Mori Mori: a user who turns into a golem inside a tree is set on top of it.
- When a block the user is inside turns into one they cannot pass (a tree of a [Daishinrin](#daishinrin) cast for a time goes away at its end) and they no longer fit there, they are set in the first free space above.

## Kogosei { #kogosei }

![](../abilities/kogosei.png){ .ability-icon } *Passive*

During the day and under the sky, the user does not get hungry and slowly regenerates health. Does not work during rain, night or under a roof.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Healing Every 5 s | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| <span class="awk-v">Healing Every 2.5 s</span> | 1 |

- While [Daishinrin](#daishinrin) is on and the user stands in their own forest, Kogosei works by day under the leaves too, rain or not.

</div>

## Hosaku { #ryokuka }

![](../abilities/ryokuka.png){ .ability-icon } *Active*

Every plant around the user grows as with bone meal, crops, saplings and flowers, and the dirt turns into grass. Nothing grows in a claim the user can't build in.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | 6 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">5 s</span> |
| Range | <span class="awk-v">10 blocks (area)</span> |

</div>

## Jukon { #jukon }

![](../abilities/jukon.png){ .ability-icon } *Active*

![Jukon](../objects/jukon.png){ .form-picture }

Roots come out of the ground where the user is looking and grab up to 6 enemies. They are stuck in place but can still attack.

Use the ability again for Kyusui, the roots drain the enemies every second, healing the user and weakening them.

![](../abilities/jukai.png){ .effect-mini }With the **Alt key** it is **Jukai**: Jukai sends a wave of roots forward through the ground, it hits every enemy on its way and tangles them for a moment.

<div class="awk-n" markdown>

| Stat | Jukon | Jukai |
|---|---|---|
| Damage type | Blunt, Indirect | Blunt, Indirect |
| Haki | Special | Special |
| Cooldown | 14 s | 15 s |
| Duration | 5.45 s | — |
| Damage | 24 | 32 |
| Range | 5 blocks (area) | — |
| Range | 16 blocks (line) | — |
| Max Targets | 6 | — |
| Kyusui Drain per Second | 5 | — |
| Kyusui Heals | 50 % | — |
| Wave Length | — | 18 blocks |
| Wave Width | — | 3 blocks |
| Tangled | — | 2 s |

- Jukon's roots burst round the enemy in sight, or the spot aimed at, up to 16 blocks away, and take the enemies within 5 blocks of that point. Kyusui gives the user back half of what it drains.

</div>

<div class="awk-a" markdown>

| Stat | Jukon | Jukai |
|---|---|---|
| Damage type | Blunt, Indirect | Blunt, Indirect |
| Haki | Special | Special |
| Cooldown | 14 s | 15 s |
| Duration | 5.45 s | — |
| Damage | <span class="awk-v">24 (+12)</span> | <span class="awk-v">32 (+16)</span> |
| Range | <span class="awk-v">8 blocks (area)</span> | — |
| Range | <span class="awk-v">24 blocks (line)</span> | — |
| Max Targets | <span class="awk-v">10</span> | — |
| Kyusui Drain per Second | <span class="awk-v">5 (+2.5)</span> | — |
| Kyusui Heals | <span class="awk-v">100 %</span> | — |
| Wave Length | — | <span class="awk-v">30 blocks</span> |
| Wave Width | — | <span class="awk-v">6 blocks</span> |
| Tangled | — | 2 s |

- Kyusui gives the user back all it drains.
- In the user's own [Daishinrin](#daishinrin) forest the roots reach 1.5 times as far: Jukon bursts up to 36 blocks away and takes the enemies within 12 blocks of that point, Jukai's wave runs 45 blocks (its width stays 6).

</div>

## Edayari { #edayari }

![](../abilities/edayari.png){ .ability-icon } *Active*

![Edayari](../forms/edayari.png){ .form-picture }

The user's fingers extend into long branches that spread out in a fan and pierce every enemy on them. They are stuck in place but can still attack.

Use the ability again for Kyusui, the branches drain the enemies every second, healing the user and weakening them.

![](../abilities/eda-shigure.png){ .effect-mini }With the **Alt key** it is **Eda Shigure**: Eda Shigure thrusts the branch again and again where the user looks, hitting every enemy on the line each time.

<div class="awk-n" markdown>

| Stat | Edayari | Eda Shigure |
|---|---|---|
| Damage type | Physical | Physical |
| Haki | Hardening | Hardening |
| Cooldown | 8 s | 16 s |
| Duration | 3 s | — |
| Damage | 28 | — |
| Range | 12 blocks (line) | 12 blocks (line) |
| Branches | 5 | — |
| Kyusui Heals | 50 % | — |
| Thrusts | — | 8 |
| Total Damage | — | 40 |

</div>

<div class="awk-a" markdown>

| Stat | Edayari | Eda Shigure |
|---|---|---|
| Damage type | Physical | Physical |
| Haki | Hardening | Hardening |
| Cooldown | 8 s | 16 s |
| Duration | 3 s | — |
| Damage | <span class="awk-v">28 (+14)</span> | — |
| Range | <span class="awk-v">18 blocks (line)</span> | 12 blocks (line) |
| Branches | <span class="awk-v">9</span> | — |
| Kyusui Heals | <span class="awk-v">100 %</span> | — |
| Thrusts | — | 8 |
| Total Damage | — | <span class="awk-v">40 (+20)</span> |

- The 9 branches spread in the same fan as the 5. Eda Shigure's single branch stays as it is.
- In the user's own [Daishinrin](#daishinrin) forest the branches reach 1.5 times as far: 27 blocks (Eda Shigure's stays 12).

</div>

## Senbon Kui { #senbon-kui }

![](../abilities/senbon-kui.png){ .ability-icon } *Active*

![Senbon Kui](../objects/senbon-kui.png){ .form-picture }

Sharp wooden stakes burst out of the user's whole body, hitting every enemy around, making them bleed and throwing them back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 12 s |
| Damage | 28 |
| Range | 4.5 blocks (area) |
| Bleeding | 5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 12 s |
| Damage | <span class="awk-v">28 (+14)</span> |
| Range | <span class="awk-v">7 blocks (area)</span> |
| Bleeding | 5 s |

- The stakes are drawn as much longer. In the user's own [Daishinrin](#daishinrin) forest they reach 1.5 times as far: 10.5 blocks.

</div>

## Konwan { #konwan }

![](../abilities/konwan.png){ .ability-icon } *Active*

![Konwan](../forms/konwan.png){ .form-picture }

Two arms of sharp roots grow out of the user's back. While active, each of their own hits in close combat is followed by a hit of a root arm that makes the enemy bleed.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 20 s |
| Duration | 30 s |
| Root Arm Blow | 8 |
| Bleeding | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 20 s |
| Duration | <span class="awk-v">60 s</span> |
| Root Arm Blow | <span class="awk-v">8 (+4)</span> |
| Bleeding | <span class="awk-v">6 s</span> |

</div>

## Jurin Heki { #jurin-heki }

![](../abilities/jurin-heki.png){ .ability-icon } *Active*

![Jurin Heki](../objects/jurin-heki.png){ .form-picture }

A wall of trees rises out of the ground in front of the user. It stops enemies and projectiles and takes hits until it breaks. Fire burns it unless Bokarin is active. Using the ability again brings the wall down. As a golem, the wall is twice as big and its wood harder.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | 15 s |
| Wall Health | 150 |

- The wall is 6 blocks wide and 5 tall.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | <span class="awk-v">30 s</span> |
| Wall Health | <span class="awk-v">300</span> |

- The wall is 5/3 as big: 10 blocks wide and about 8.3 tall (twice that as a golem).

</div>

## Kinniku Mori Mori { #kinniku-mori-mori }

![](../abilities/kinniku-mori-mori.png){ .ability-icon } *Active · Transformation*

![Kinniku Mori Mori](../forms/kinniku-mori-mori.png){ .form-picture }

While standing on natural ground, the user transforms into a tree golem, increasing the damage and the range of their punches and their armor but making them slower. The other abilities are also stronger and bigger while in this form.

The size can be changed before using it, the giant golem lasts less and has a longer cooldown.

The giant golem walks through leaves and bamboo without breaking them, and vines, cobwebs and bushes do not hold it. It wades on the bottom of water that leaves its eyes above it, and climbs steps up to a third of its height without jumping, the step height below included.

<div class="awk-n" markdown>

**Kinniku Mori Mori**

| Stat | Value |
|---|---|
| Cooldown | 6–30 s |
| Hold | 60 s |
| Size | x3 |
| Fist Damage | +14 |
| Armor | +8 |

**Giant Kinniku Mori Mori**

| Stat | Value |
|---|---|
| Cooldown | 18–90 s |
| Hold | 30 s |
| Size | x8 |
| Fist Damage | +30 |
| Armor | +14 |
| Charge | 0.5 s |

</div>

<div class="awk-a" markdown>

**Kinniku Mori Mori**

| Stat | Value |
|---|---|
| Cooldown | 6–30 s |
| Hold | <span class="awk-v">120 s</span> |
| Size | x3 |
| Fist Damage | <span class="awk-v">+21</span> |
| Armor | +8 |

**Giant Kinniku Mori Mori**

| Stat | Value |
|---|---|
| Cooldown | 18–90 s |
| Hold | <span class="awk-v">60 s</span> |
| Size | x8 |
| Fist Damage | <span class="awk-v">+45</span> |
| Armor | +14 |
| Charge | 0.5 s |

- The fruit is read as the golem rises: a golem that rose awakened keeps these values to its end. The cooldown still grows with the share of the hold spent as a golem, out of the longer hold.
- The fighting golem's punches get +7 on top of the +14 below.

</div>

**Stats while active**

| Stat | Value |
|---|---|
| Knockback Resistance | +0.5 |
| Block Reach | +2 |
| Entity Reach | +2 |
| Fall Resistance | +6 |
| Attack Speed | <span class="stat-malus">x0.85</span> |
| Armor | +8 |
| Punch Damage | +14 |
| Step Height | +1 |

## Wakagi { #wakagi }

![](../abilities/wakagi.png){ .ability-icon } *Passive*

![Wakagi](../forms/wakagi.png){ .form-picture }

If the user would die while in the golem form, the golem falls instead and the user grows back from a sapling a few blocks away with a part of their health. Does not work if killed by a very strong fire attack.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 300 s |
| Health Kept | 30 % |
| As a Sapling | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">150 s</span> |
| Health Kept | 30 % |
| As a Sapling | 3 s |

</div>

## Bokarin { #bokarin }

![](../abilities/bokarin.png){ .ability-icon } *Active*

The user fills their wood with water so fire doesn't deal extra damage to them anymore, except for very strong fire attacks. The user moves and attacks slower while active.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Fire That Burns Through | 20 |

**Stats while active**

| Stat | Value |
|---|---|
| Attack Speed | <span class="stat-malus">x0.8</span> |
| Speed | <span class="stat-malus">x0.8</span> |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Fire That Burns Through | <span class="awk-v">30</span> |

**Stats while active**

| Stat | Value |
|---|---|
| Attack Speed | <span class="awk-v">x0.9</span> |
| Speed | <span class="awk-v">x0.9</span> |

- Only a fire hit of 30 or more burns through the wet wood, and the wood is half as heavy.

</div>

## Hanaguruma { #hanaguruma }

![](../abilities/hanaguruma.png){ .ability-icon } *Active*

![Hanaguruma](../forms/hanaguruma.png){ .form-picture }

A giant flower grows on the user's back and spins like a propeller allowing them to fly. Fire burns the flower and stops the flight. Can't be used in the golem form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |

</div>

<div class="awk-a" markdown>

<span class="awk-v">Awakened, only very strong fire burns the flower.</span>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">1 s</span> |

- Only a fire hit of 30 or more stops the flight, the same that burns through [Bokarin](#bokarin) once awakened.

</div>

## Hisho { #hisho }

![](../abilities/hisho.png){ .ability-icon } *Passive*

<div class="awk-n" markdown>

While the flower is spinning the user can fly, until they have no more stamina.

</div>

<div class="awk-a" markdown>

While the flower is spinning the user can fly, until they have no more stamina.

<span class="awk-v">Awakened, the flight lasts twice as long.</span>

- The flight spends the stamina half as fast.

</div>

<div class="awk-only" markdown>

## Daishinrin { #daishinrin }

![](../abilities/daishinrin.png){ .ability-icon } *Active · Awakening*

Awakened. Cast on the ground, standing still. While it lasts, a forest of the place's own trees spreads around the user and follows them, column by column, in three tiers. Depending on the server, it stays for good or goes away at the end.

**Tier 1**, at once: grass, flowers, ferns and bushes. On it the user's roots reach 1.5 times as far and Kogosei works under the leaves.

**Tier 2**, 5 seconds later: young trees, moss, vines, and the biome turns to the forest of its climate. Enemies on it are slowed.

**Tier 3**, 10 seconds later: great trees and a close canopy. Every 4 seconds roots rise under up to 3 enemies on it and hold them 2 seconds (1 for a boss).

| Stat | Value |
|---|---|
| Cooldown | 300 s |
| Charge | 2 s |
| Hold | 180 s |
| Range | 64 blocks (area) |
| Roots Inside | 1.5 x |
| Tier 3 Root Damage | 4 |

- **The forest**: a disc of 64 blocks round the user (the server's `moriForestRadius` in `inomissing-server.toml`, 8 to 64). It follows the user: as they move, new ground in the disc turns, and what already grew stays as it is. It grows on ground from 16 blocks under the user's feet to 24 blocks over them; a cliff higher than that turns once the user has climbed.
- **Under a roof** (a cave, a house, an overhang): while the user has one over them, the floor nearest their height turns in every column too, as well as the ground in the open above. A built floor (planks, bricks...) stays as it is.
- **The wave**: the ground within 8 blocks of the user takes tier 1 at once. Farther out tier 1 runs from column to column at 2 blocks a second, 2 blocks a second faster for each 1,000 columns of forest already round the user, up to 6 blocks a second. At most 96 columns change in one tick, the nearest first.
- **The tiers**: a column takes tier 2 five seconds after it took tier 1, and tier 3 ten seconds after tier 2, each time only once the four columns beside it hold the tier under. So the rim of the forest stays at tier 1 and the next ring at tier 2: the forest rises in steps from its edge.
- **Tier 1, the ground**: every block of the natural relief with an open face (the floor, the side of a cliff, the underside of an overhang: dirt, sand, gravel, rock, snow, ice, ores) and the block under it turn to forest ground: a grass block on every floor (snowy under snow), dirt under it, a moss block on the cliff sides and under the overhangs. Grass, podzol, moss and mycelium already there stay. On the floor grow the place's own flowers (those its bone meal brings; a dandelion and a poppy where it has none) on about 8% of the columns, grass on about 37% (with ferns among it in a spruce or jungle forest) and bushes of leaves on about 5%. A pool of water one block deep on mud or muddy mangrove roots (as Dai Numachi pours them) is filled: its water turns to grass, its bed to dirt, its lily pad goes.
- **Tier 2**: young trees (two logs and a tuft of leaves, some with a vine) at a set spot in about 60% of the 5 by 5 squares, and moss carpets on about 12% of the columns. The biome turns to the forest of the place, from 8 blocks under the ground to 24 over it: a cherry grove, birch forest, dark forest, mangrove swamp, jungle, taiga, savanna or forest keeps its own; anywhere else it becomes the forest of its climate: a snowy taiga where it snows, a taiga where it is cold, a savanna where it never rains, a sparse jungle where it is hot, a forest otherwise.
- **Tier 3**: great trees of the place's wood (oak, birch, spruce, jungle, acacia, dark oak, cherry or mangrove, by the biome as above) at a set spot in about 70% of the 5 by 5 squares, never in a square that holds a trunk already. Their trunks are 4 to 7 blocks tall (birch 5 to 8, spruce 6 to 10, jungle 7 to 11), their leaves never decay, vines hang from some. A tree grows whole or not at all: its trunk only into air (or a plant, for a temporary forest, which gives it back), its leaves only into air too (they leave plants and other leaves where they are), never into a wall or a roof, never where a body stands. A permanent forest grows that tree at a later cast.
- **Trees already there**: at tier 3 each natural tree is taken out and a great tree of its own wood grows in its place (of the forest's wood for a kind it does not grow). Where the new tree cannot grow whole, or a body stands in the way, the old one stays. A tree whose leaves never decay (one built from placed leaves, or another land's) is left as it is.
- **On the bodies**, while the technique is on only, for bodies standing on the forest's ground within its radius round the user: enemies on tier 2 or 3 get Slowness I, renewed every second (the effect's icon, no particles). Every 4 seconds roots rise under enemies on tier 3, picked at random, 3 held at once at most: 4 damage as each root shuts, then held 2 s (1 s for a boss), thrown off their mount. Never the user, never their allies. A body more than 16 blocks under or 24 blocks over the ground is not in the forest.
- **The user in their own forest** (a column of tier 1 or more, while the technique is on): Jukon, Jukai, Edayari and Senbon Kui reach 1.5 times as far (see their awakened figures above), and Kogosei works by day under the leaves, rain or not.
- **What it never changes**: what somebody built, structures (in the base mod's structures, only their floors of soil), places where the user may not change blocks (protected areas, claims when AkumaLib's `abilityBlockEvents` is on, or the base mod's ability griefing rule off: the forest then holds its tiers and changes nothing; the wave goes over them).
- **Another awakening's land** (Dai Numachi, Syrup Land, Paper Land) is ground like any other: its mud, syrup or paper turns to forest ground and its decor (canes, piles of paper, books) is taken out. Dai Numachi's pools are filled; its own mangroves are left whole, roots and all. If both lands are temporary, whichever ends first, the right blocks come back.
- **What it leaves** is the AkumaLib server setting `logiaAwakeningTerrain` in `akumalib-server.toml` (section `awakenedFruits`), read at each cast; a fruit can have its own mode in `logiaAwakeningTerrainFruits` (`"inomissing:mori_mori_no_mi=TEMPORARY"`):
    - `PERMANENT` (default): the forest stays for good, biome included, and its tiers are saved with the world. A later cast goes on from the tiers it already holds; where one of its trees is gone (cut or burnt, no log left), the column falls back a tier (to 2 under a great tree, to 1 under a young one) and grows the tree again after its wait.
    - `TEMPORARY`: every block, every tree and the biome come back when it ends, a little each tick, the last grown first; all at once when the user dies, logs out or changes world, and when the server stops.
    - `OFF`: the technique cannot be used ("Daishinrin is turned off on this server.").
- **The cast**: 2 seconds with the feet on the ground. The user can look around but not walk or jump, and a blow still pushes them. In the air or on a mount the slot is grey, and a press costs nothing. A technique that moves the user waits for the end of the cast, and the cast for the end of that technique.
- **Ends** after 180 s, when used again (from anywhere, in the air too), or when the user dies or leaves the world. The cooldown of 300 s starts when it ends; a cast cut short gives a share of it. The other techniques can be used while it lasts.
- Size: a smaller user's forest is smaller; a giant's is not bigger than the setting. NPCs never use it. The awakened x1.5 does not apply to its roots.

</div>
