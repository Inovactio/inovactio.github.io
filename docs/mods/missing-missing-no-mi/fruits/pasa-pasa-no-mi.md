---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Paper Land"
---

# Pasa Pasa no Mi

![](../fruit-icons/pasa-pasa-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Theme** | Paper |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 14: 11 active, 3 passive (1 hidden, not in the ability menu) |
| **Effects applied** | ![](../effect-icons/buried.png){ .effect-mini }[Buried](../effects.md#effect-buried), ![](../effect-icons/scattered.png){ .effect-mini }[Scattered](../effects.md#effect-scattered), ![](../effect-icons/warded.png){ .effect-mini }[Warded](../effects.md#effect-warded) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/paper-blades objects/paper-mummy objects/paper-wall"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Sefer Ha-Zohar (ALT)](../animations/pasa-sefer-ha-zohar-720.webp){ loading=lazy }
      <figcaption>Sefer Ha-Zohar (ALT)</figcaption>
    </figure>
    <figure markdown="span">
      ![Sefer Assiah (ALT)](../animations/pasa-sefer-assiah-720.webp){ loading=lazy }
      <figcaption>Sefer Assiah (ALT)</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Logia Invulnerability Pasa { #logia-invulnerability-pasa }

![](../abilities/logia-invulnerability-pasa.png){ .ability-icon } *Passive*

Allows the user to avoid attacks by instinctively transforming parts of their body into their specific element

Where an attack goes through, the body opens to show its sheets of paper, then closes: a hole for a fist or an arrow, a cut for a blade. An arrow or a trident that goes through flies on and may hit who stands behind. A server can turn this off with `logiaDodge` in `akumalib-server.toml`, arrows then bounce off.

The user's body is made of sheets of paper, fire always hurts them and deals 50% more damage.

A dye or an ink sac used on the user smudges their pages for a while, no Sefer and no Warding Page, and fire is deadly again.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Haki | Special |
| Smudged | 10 s |
| Smudge Immunity | 20 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Haki | Special |
| Smudged | <span class="awk-v">5 s</span> |
| Smudge Immunity | <span class="awk-v">30 s</span> |

</div>

- Smudge Immunity counts from the moment the pages are smudged: the same pages cannot be smudged again before it is over.

## Paper Dive { #pasa-travel }

![](../abilities/pasa-travel.png){ .ability-icon } *Passive*

The user slips into paper: crouch on paper, a pile of sheets or a book to enter it, then move freely through it.

- The blocks: paper (plain, written or crumpled), paper piles, loose sheets and book covers: the blocks of [Paper Land](#paper-land).
- Crouch on one of them to slip in; once inside, the user moves through a row of them freely and is not hurt by being inside.
- If the blocks around the user turn into blocks they cannot pass (a temporary land given back, for example) and there is no room left, the user is set in the first open space above.

## Paper Swarm { #paper-swarm }

![](../abilities/paper-swarm.png){ .ability-icon } *Active*

The user scatters into a swarm of sheets of paper allowing them to fly, and the sheets cut the enemies the swarm goes through. Fire burns the sheets and stops the flight. The swarm ends when they land with no stamina left.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |
| Damage | 4 |
| Range | 0.5 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |
| Damage | <span class="awk-v">4 (+2)</span> |
| Range | <span class="awk-v">1.5 blocks (area)</span> |

</div>

## Paper Flight { #paper-flight }

![](../abilities/paper-flight.png){ .ability-icon } *Passive*

!!! info "Hidden ability"
    It does not appear in the ability menu.

<div class="awk-n" markdown>

While scattered into a swarm of sheets with Paper Swarm the user can fly, until they have no more stamina.

</div>

<div class="awk-a" markdown>

While scattered into a swarm of sheets with Paper Swarm the user can fly <span class="awk-v">about a quarter faster</span>, until they have no more stamina.

</div>

## Paper Blades { #paper-blades }

![](../abilities/paper-blades.png){ .ability-icon } *Active*

![Paper Blades](../objects/paper-blades.png){ .form-picture }

The user throws a volley of sheets of paper as sharp as blades where they are looking.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Projectile |
| Haki | Special |
| Cooldown | 10 s |
| Sheets | 12 |
| Damage | 3 |
| Repeater | 12 projectiles |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Projectile |
| Haki | Special |
| Cooldown | 10 s |
| Sheets | <span class="awk-v">18</span> |
| Damage | <span class="awk-v">3 (+1.5)</span> |
| Repeater | <span class="awk-v">18 projectiles</span> |

</div>

## Paper Storm { #paper-storm }

![](../abilities/paper-storm.png){ .ability-icon } *Active*

Sheets of paper whirl around the user and keep cutting all the enemies close to them. Fire on the user burns the sheets and ends it.

Use the ability again to stop the storm.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Slash, Indirect |
| Haki | Special |
| Cooldown | 16 s |
| Duration | 5 s |
| Damage | 4 |
| Range | 3.5 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Slash, Indirect |
| Haki | Special |
| Cooldown | 16 s |
| Duration | <span class="awk-v">8 s</span> |
| Damage | <span class="awk-v">4 (+2)</span> |
| Range | <span class="awk-v">5 blocks (area)</span> |

</div>

## Paper Mummy { #paper-mummy }

![](../abilities/paper-mummy.png){ .ability-icon } *Active*

![Paper Mummy](../objects/paper-mummy.png){ .form-picture }

Applies ![](../effect-icons/buried.png){ .effect-mini }[Buried](../effects.md#effect-buried)

Sheets of paper wrap the enemy the user is looking at like a mummy, they can't move, attack or use abilities and are damaged every second. A player or a boss is held for a shorter time. Fire on the enemy burns the sheets away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 20 s |
| Duration | 4 s |
| Damage | 2.5–5 |
| Range | 14 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 20 s |
| Duration | <span class="awk-v">6 s</span> |
| Damage | <span class="awk-v">2.5–5 (+1.25–+2.5)</span> |
| Range | <span class="awk-v">20 blocks (line)</span> |

- A player or a boss is held <span class="awk-v">3</span> seconds.

</div>

## Paper Wall { #paper-wall }

![](../abilities/paper-wall.png){ .ability-icon } *Active*

![Paper Wall](../objects/paper-wall.png){ .form-picture }

Sheets of paper gather into a wall in front of the user that stops enemies and projectiles for a while. Fire burns the wall. Using the ability again brings the wall down.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | 10 s |
| Panels | 7 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | <span class="awk-v">15 s</span> |
| Panels | <span class="awk-v">11</span> |

</div>

## Sefer Ha-Bahir { #sefer-ha-bahir }

![](../abilities/sefer-ha-bahir.png){ .ability-icon } *Active*

The user throws a page marked with the symbol of brightness at the enemy in front of them. It explodes where it lands, hurting the enemies around, and sets its target on fire.

Using it puts the other Sefer on a 10 seconds cooldown.

![](../abilities/sefer-ha-zohar.png){ .effect-mini }With the **Alt key** it is **Sefer Ha-Zohar**: the user throws pages marked with the symbol of splendor at the enemies in front of them. Each one explodes under a lightning strike, hurting the enemies around it.

<div class="awk-n" markdown>

| Stat | Sefer Ha-Bahir | Sefer Ha-Zohar |
|---|---|---|
| Damage type | Projectile | Projectile |
| Element | Fire | Fire |
| Haki | Special | Special |
| Cooldown | 12 s | 16 s |
| Damage | 8–18 | 6–12 |
| Blast Radius | 3  blocks | 2  blocks |
| Burn | 5 s | — |
| Range | 20 blocks (line) | 20 blocks (line) |
| Pages | — | 4 |

</div>

<div class="awk-a" markdown>

| Stat | Sefer Ha-Bahir | Sefer Ha-Zohar |
|---|---|---|
| Damage type | Projectile | Projectile |
| Element | Fire | Fire |
| Haki | Special | Special |
| Cooldown | 12 s | 16 s |
| Damage | <span class="awk-v">8–18 (+4–+9)</span> | <span class="awk-v">6–12 (+3–+6)</span> |
| Blast Radius | <span class="awk-v">4.5  blocks</span> | 2  blocks |
| Burn | <span class="awk-v">8 s</span> | — |
| Range | <span class="awk-v">28 blocks (line)</span> | <span class="awk-v">28 blocks (line)</span> |
| Pages | — | <span class="awk-v">6</span> |

</div>

## Sefer Atziluth { #sefer-atziluth }

![](../abilities/sefer-atziluth.png){ .ability-icon } *Active*

The user throws pages marked with the symbol of emanation at the enemies in front of them, poisoning each one.

Using it puts the other Sefer on a 10 seconds cooldown.

![](../abilities/sefer-assiah.png){ .effect-mini }With the **Alt key** it is **Sefer Assiah**: the user throws pages marked with the symbol of action at the enemies in front of them, paralysing each one for a few seconds.

<div class="awk-n" markdown>

| Stat | Sefer Atziluth | Sefer Assiah |
|---|---|---|
| Damage type | Projectile | Projectile |
| Element | Poison | Poison |
| Haki | Special | Special |
| Cooldown | 16 s | 20 s |
| Pages | 5 | 5 |
| Poison | 8 s | — |
| Damage | 4 | 3 |
| Range | 20 blocks (line) | 20 blocks (line) |
| Paralysis | — | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Sefer Atziluth | Sefer Assiah |
|---|---|---|
| Damage type | Projectile | Projectile |
| Element | Poison | Poison |
| Haki | Special | Special |
| Cooldown | 16 s | 20 s |
| Pages | <span class="awk-v">7</span> | <span class="awk-v">7</span> |
| Poison | 8 s | — |
| Damage | <span class="awk-v">4 (+2)</span> | <span class="awk-v">3 (+1.5)</span> |
| Range | <span class="awk-v">28 blocks (line)</span> | <span class="awk-v">28 blocks (line)</span> |
| Paralysis | — | 3 s |

</div>

## Sefer Briah { #sefer-briah }

![](../abilities/sefer-briah.png){ .ability-icon } *Active*

The user marks a page with the symbol of creation that heals them, and keeps healing them for a few seconds.

Using it puts the other Sefer on a 10 seconds cooldown.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Heal | +12 |
| Regeneration | +4 |
| Duration | 5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">30 s</span> |
| Heal | <span class="awk-v">+18</span> |
| Regeneration | <span class="awk-v">+6</span> |
| Duration | 5 s |

</div>

## Sefer Yetzirah { #sefer-yetzirah }

![](../abilities/sefer-yetzirah.png){ .ability-icon } *Active*

Applies ![](../effect-icons/scattered.png){ .effect-mini }[Scattered](../effects.md#effect-scattered)

The user marks a page with the symbol of formation and scatters into loose sheets, dodging every attack for a short time, even those imbued with Haki.

Using it puts the other Sefer on a 10 seconds cooldown.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Duration | 2.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Duration | <span class="awk-v">4 s</span> |

</div>

## Warding Page { #warding-page }

![](../abilities/warding-page.png){ .ability-icon } *Active*

Applies ![](../effect-icons/warded.png){ .effect-mini }[Warded](../effects.md#effect-warded)

The user marks a page that protects their paper from fire for a while, fire deals its normal damage and doesn't stop the flight anymore.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Duration | 20 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Duration | <span class="awk-v">40 s</span> |

</div>

<div class="awk-only" markdown>

## Paper Land { #paper-land }

![](../abilities/paper-land.png){ .ability-icon } *Active · Awakening*

Awakened. Cast on the ground, standing still. While it lasts, the land around the user turns to a world of paper that follows them, column by column, in three tiers. Depending on the server, it stays for good or goes away at the end.

**Tier 1**, at once: the ground turns to paper.

**Tier 2**, 3 seconds later: loose sheets on the ground, and the biome turns to paper. Every 4 seconds the sheets cut every enemy on it.

**Tier 3**, 5 seconds later: piles and towers of paper and giant open books. Every 5 seconds the sheets wrap up to 3 enemies on it and hold them 1 second; as it ends, a last whirl of sheets strikes every enemy on it. Paper on fire or burnt does nothing.

| Stat | Value |
|---|---|
| Cooldown | 300 s |
| Charge | 2 s |
| Hold | 120 s |
| Range | 24 blocks (area) |
| Damage | 1–6 |
| Tier 2 Cuts Every | 4 s |
| Tier 3 Wraps Every | 5 s |

- The damage above is what it really deals: 1 for each cut, 3 for a wrap, 6 to each enemy at the end.
- **The land**: a disc of 24 blocks round the user (the server's `pasaLandRadius` in `inomissing-server.toml`, 8 to 64). It follows the user: as they move, new ground in the disc turns, and what already turned stays as it is. It turns ground from 16 blocks under the user's feet to 24 blocks over them; a cliff higher than that turns once the user has climbed.
- **Under a roof** (a cave, a house, an overhang): while the user has one over them, the floor nearest their height turns in every column too, as well as the ground in the open above. A built floor (planks, bricks...) stays as it is.
- **The wave**: the ground within 8 blocks of the user takes tier 1 at once. Farther out tier 1 runs from column to column at 2 blocks a second, faster the more land is already turned (up to 6 blocks a second): the whole land of radius 24 in about 12 seconds.
- **The tiers**: a column takes tier 2 three seconds after it took tier 1, and tier 3 five seconds after tier 2, each time only once the four columns beside it hold the tier under. So the rim of the land stays at tier 1 and the next ring at tier 2: the land rises in steps from its edge.
- **Tier 1, the ground**: every block of the natural relief with an open face (the floor, the side of a cliff, the underside of an overhang: dirt, grass, sand, gravel, rock, snow, ice, ores) and the block under it turn to paper: plain (about half), written or crumpled, mixed by place. A plant that cannot stand on paper goes.
- **Tier 2**: loose sheets lie on about 40% of the floor. The biome turns to the paper land, from 8 blocks under the ground to 24 over it.
- **Tier 3**: piles of paper 1 or 2 blocks high, towers of paper 5 to 8 blocks tall (one in most 6 by 6 squares), and one in three of them a giant open book instead, 3 by 2 blocks, lying flat on level paper. Sheets fly over the land. Piles, towers and books are placed whole or not at all: never into a block or a body.
- **Trees** become, at tier 3, paper trees of the same shape: the trunk of book covers, the crown of paper piles. The other lands' decor turns too: mangrove roots to book covers, bushes of leaves to paper piles, lily pads to loose sheets. Water stays water.
- **On the bodies**: every 4 seconds, every enemy on tier 2 or 3 is cut for 1 damage. Every 5 seconds, up to 3 enemies on tier 3, picked at random, are wrapped: 3 damage, then bound for 1 s (0.5 s for a boss) as by Paper Mummy ([Buried](../effects.md#effect-buried): no moving, striking or techniques) and thrown off their mount. When the land ends at its time, or because the user uses it again, every enemy on tier 3 takes 6 damage. Cut short by anything else (Seastone, a net, the loss of the fruit), it gives no last blow. A body more than 16 blocks under or 24 blocks over the ground is not on the land.
- **Fire**: paper burns. An enemy standing on a column whose paper is on fire, or burnt away, takes nothing from the land. Paper that burns is not laid again during the same cast; with a land that stays, a later cast grows it again.
- **What it never changes**: what somebody built, structures (in the base mod's structures, only their floors of soil), places where the user may not change blocks (protected areas, or the base mod's ability griefing rule off: the land then holds its tiers and changes nothing).
- **Another awakening's land** (Syrup Land, Dai Numachi, Daishinrin...) is ground like any other: its ground turns to paper and its decor (candy canes, crystals...) is taken out. If both lands are temporary, whichever ends first, the right blocks come back.
- **What it leaves** is the AkumaLib server setting `logiaAwakeningTerrain` in `akumalib-server.toml` (section `awakenedFruits`), read at each cast; a fruit can have its own mode in `logiaAwakeningTerrainFruits` (`"inomissing:pasa_pasa_no_mi=TEMPORARY"`):
    - `PERMANENT` (default): the land stays paper for good, biome included. A later cast goes on from the tiers the land already holds; a column whose paper is gone or burning starts again from tier 1.
    - `TEMPORARY`: every block and the biome come back when it ends (the grass under burnt paper too), also when the user dies, logs out or changes world, and when the server stops.
    - `OFF`: the technique cannot be used ("Paper Land is turned off on this server.").
- **The cast**: 2 seconds with the feet on the ground. The user can look around but not walk or jump, and a blow still pushes them. In the air or on a mount the slot is grey, and a press costs nothing. A technique that moves the user waits for the end of the cast, and the cast for the end of that technique.
- **Ends** after 120 s, when used again (from anywhere, in the air too), or when the user dies or leaves the world. The cooldown of 300 s starts when it ends; a cast cut short gives a share of it. The other techniques can be used while it lasts.
- Size: a smaller user's land is smaller; a giant's is not bigger than the setting. NPCs never use it.

</div>
