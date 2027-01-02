---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Dai Numachi"
---

# Numa Numa no Mi

![](../fruit-icons/numa-numa-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Theme** | Swamp |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 13: 11 active, 2 passive |
| **Effects applied** | [In the Swamp](../effects.md#effect-in-the-swamp) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/numa-numa-no-gatling-gun objects/numachi objects/numa-kyu objects/doro-nami objects/numa-no-te objects/sokonashi-numa"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Numa Sensui: down](../animations/numa-numa-plongee-s1-descente-700.webp){ loading=lazy }
      <figcaption>Numa Sensui: down</figcaption>
    </figure>
    <figure markdown="span">
      ![Numa Sensui: the wake](../animations/numa-numa-plongee-s1-sillage-700.webp){ loading=lazy }
      <figcaption>Numa Sensui: the wake</figcaption>
    </figure>
    <figure markdown="span">
      ![Numa Sensui: out](../animations/numa-numa-plongee-s1-sortie-700.webp){ loading=lazy }
      <figcaption>Numa Sensui: out</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Logia Invulnerability Numa { #logia-invulnerability-numa }

![](../abilities/logia-invulnerability-numa.png){ .ability-icon } *Passive*

Allows the user to avoid attacks by instinctively transforming parts of their body into their specific element

Arrows and thrown items that hit the user's swamp body are absorbed and stored inside it.

Where an attack goes through, the body opens to show its mud, then closes: a hole for a fist or an arrow, a cut for a blade. An arrow the swamp does not keep, such as a monster's, bounces off. A server can turn the look off with `logiaDodge` in `akumalib-server.toml`.

<div class="awk-n" markdown>

- With the base mod's Logia return effect on (a server option, off by default), a bare fist that goes through the swamp body sinks in: the attacker gets Slowness III for 2 s.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| <span class="awk-v">Return Slowness III</span> | <span class="awk-v">4 s</span> |

- With the base mod's Logia return effect on (a server option, off by default), a bare fist that goes through the swamp body sinks in: the attacker gets Slowness III for 4 s.

</div>

## Numa Tsutai { #numa-travel }

![](../abilities/numa-travel.png){ .ability-icon } *Passive*

The user melts into mud: crouch on mud, clay or a swamp to sink in, then move freely through it.

- The blocks the user passes through: mud, muddy mangrove roots, clay, and Numa Swamp, whichever technique laid it. Not water.
- The user only sinks in while crouching on one of these blocks; once inside, they move freely through them and do not choke.
- When a block the user is inside turns into one they cannot pass (the mud of a [Dai Numachi](#numa-great-swamp) cast for a time goes back to grass at its end) and they no longer fit there, they are set in the first free space above.

## Numa Numa no Gatling Gun { #numa-numa-no-gatling-gun }

![](../abilities/numa-numa-no-gatling-gun.png){ .ability-icon } *Active*

![Numa Numa no Gatling Gun](../objects/numa-numa-no-gatling-gun.png){ .form-picture }

Shoots a burst of the things stored inside the swamp, first the arrows and then mud balls

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Projectile |
| Haki | Special |
| Cooldown | 10 s |
| Hold | 2 s |
| Damage | 24 |
| Repeater | 16 projectiles |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Projectile |
| Haki | Special |
| Cooldown | 10 s |
| Hold | <span class="awk-v">3 s</span> |
| Damage | <span class="awk-v">36 (+18)</span> |
| Repeater | <span class="awk-v">24 projectiles</span> |

- The arrows shot out of the store hit half again as hard too (x1.5), as the mud balls do.

</div>

## Numachi { #numachi }

![](../abilities/numachi.png){ .ability-icon } *Active*

![Numachi](../objects/numachi.png){ .form-picture }

Turns the ground around the user into a swamp for a while, everyone else sinks in it and is slowed.

The ground becomes **Numa Swamp**, a block nothing breaks: everyone but a Numa Numa user sinks in it to the waist and wades, slowed. Only plain ground turns (soil, sand, gravel, clay, the common stones), never a chest or a slab. Each block puts back what it replaced when its time is up, and waits while someone still stands in it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Hold | 15 s |
| Range | 6 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Hold | <span class="awk-v">30 s</span> |
| Range | <span class="awk-v">9 blocks (area)</span> |

</div>

- Numachi never turns a block that a land laid for a time (the mud of a temporary [Dai Numachi](#numa-great-swamp), for one).

## Numa Kyu { #numa-kyu }

![](../abilities/numa-kyu.png){ .ability-icon } *Active*

![Numa Kyu](../objects/numa-kyu.png){ .form-picture }

Traps the enemy the user is looking at inside a sphere of mud, which holds it, blinds it and suffocates it

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 15 s |
| Damage | 9 |
| Hold | 3 s |
| Range | 16 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 15 s |
| Damage | <span class="awk-v">13 (+6.5)</span> |
| Hold | <span class="awk-v">5 s</span> |
| Range | <span class="awk-v">24 blocks (line)</span> |

</div>

## Hikizuri Komi { #hikizuri-komi }

![](../abilities/hikizuri-komi.png){ .ability-icon } *Active*

Applies [In the Swamp](../effects.md#effect-in-the-swamp)

Pulls a nearby enemy inside the user's swamp body, where it is held and suffocates, and then spits it out. The range is bigger if the enemy is standing in the swamp. An ally can be hidden inside the same way, without harm, and comes out by crouching.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 18 s |
| Damage | 14 |
| Hold | 5 s |
| Range | 5 blocks (line) |
| Reach in the Swamp | 12 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 18 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Hold | <span class="awk-v">7 s</span> |
| Range | 5 blocks (line) |
| Reach in the Swamp | <span class="awk-v">16 blocks</span> |

- While [Dai Numachi](#numa-great-swamp) is on, every enemy on the great swamp counts as standing in the user's swamp, and the reach in the swamp is the great swamp's radius: 24 blocks.

</div>

## Numa Sensui { #numa-sensui }

![](../abilities/numa-sensui.png){ .ability-icon } *Active*

Applies [In the Swamp](../effects.md#effect-in-the-swamp)

The user sinks into the ground and moves under it while hidden, then comes back up

It waits while [Dai Numachi](#numa-great-swamp) is being cast: the slot is grey and a press costs nothing. Dai Numachi can't be cast either until the user is back up.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5–9 s |
| Hold | 8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">5–13 s</span> |
| Hold | <span class="awk-v">16 s</span> |

- Under the ground the user moves half again as fast.

</div>

## Numa Kura { #numa-kura }

![](../abilities/numa-kura.png){ .ability-icon } *Active*

Opens the storage of the swamp. Everything the swamp absorbs is kept here, the arrows are used by the Gatling Gun.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |

<span class="awk-v">Items lying on the user's swamp are swallowed into the store</span>

- An item lying on Numa Swamp (whichever technique laid it), or on the user's [Dai Numachi](#numa-great-swamp) while it is on (looked at every half second), goes into the store, as much of it as fits. Never a Devil Fruit: the store gives it back.

</div>

## Doro Nami { #doro-nami }

![](../abilities/doro-nami.png){ .ability-icon } *Active*

![Doro Nami](../objects/doro-nami.png){ .form-picture }

The user sends a wave of mud in front of them, damaging all enemies in its path, pushing them back and slowing them. The wave leaves a swamp behind it for a while

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Damage | 14 |
| Range | 10 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Damage | <span class="awk-v">14 (+7)</span> |
| Range | <span class="awk-v">15 blocks (line)</span> |

- The wave is 7 blocks wide instead of 5, and the swamp it leaves lasts 12 s instead of 6 s.

</div>

## Numa no Te { #numa-no-te }

![](../abilities/numa-no-te.png){ .ability-icon } *Active*

![Numa no Te](../objects/numa-no-te.png){ .form-picture }

Hands of mud come out of the ground and grab the enemy the user is looking at and all enemies standing in the swamp, damaging them and holding them in place

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 15 s |
| Damage | 18 |
| Hold | 3 s |
| Range | 12 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 15 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Hold | <span class="awk-v">5 s</span> |
| Range | 12 blocks (line) |

- While [Dai Numachi](#numa-great-swamp) is on, the hands also grab every enemy on the great swamp, up to its radius away: 24 blocks.

</div>

## Haki Dashi { #haki-dashi }

![](../abilities/haki-dashi.png){ .ability-icon } *Active*

The swamp spits big volleys of the things stored inside it in front of the user, first the arrows and then mud balls

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Projectile |
| Haki | Special |
| Cooldown | 14 s |
| Damage | 18 |
| Hold | 1 s |
| Volleys | 3 |
| Shots a Volley | 7 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Projectile |
| Haki | Special |
| Cooldown | 14 s |
| Damage | <span class="awk-v">24 (+12)</span> |
| Hold | <span class="awk-v">2 s</span> |
| Volleys | <span class="awk-v">4</span> |
| Shots a Volley | <span class="awk-v">9</span> |

- The arrows spat out of the store hit half again as hard too (x1.5), as the mud balls do.

</div>

## Sokonashi Numa { #sokonashi-numa }

![](../abilities/sokonashi-numa.png){ .ability-icon } *Active*

![Sokonashi Numa](../objects/sokonashi-numa.png){ .form-picture }

Applies [In the Swamp](../effects.md#effect-in-the-swamp)

Turns the ground around the user into a bottomless swamp, all enemies standing in it are swallowed and suffocate for a few seconds, then the swamp spits them out with heavy damage

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 45 s |
| Damage | 40 |
| Hold | 4 s |
| Range | 7 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | <span class="awk-v">30 s</span> |
| Damage | <span class="awk-v">46 (+23)</span> |
| Hold | <span class="awk-v">6 s</span> |
| Range | <span class="awk-v">10 blocks (area)</span> |

- While [Dai Numachi](#numa-great-swamp) is on, an enemy on the great swamp within the 10 blocks counts as standing in the swamp and is swallowed too.

</div>

<div class="awk-only" markdown>

## Dai Numachi { #numa-great-swamp }

![](../abilities/numa-great-swamp.png){ .ability-icon } *Active · Awakening*

Applies [In the Swamp](../effects.md#effect-in-the-swamp)

Awakened. Cast on the ground, standing still. While it lasts, the land around the user turns to a bottomless swamp that follows them, column by column, in three tiers. Depending on the server, it stays for good or goes away at the end.

**Tier 1**, at once: wet ground and mud. On it the whole swamp is the user's body: Hikizuri Komi and Numa no Te reach every enemy on it, and Numa Kura swallows what lies on it.

**Tier 2**, 3 seconds later: all the ground turns to mud, pools open (one block deep, never within 6 blocks of the user), and the biome turns to a swamp. Enemies on it are slowed.

**Tier 3**, 5 seconds later: the deep swamp and its mangrove trees. Every 5 seconds it swallows each enemy on it for 1 second; a boss is only slowed.

| Stat | Value |
|---|---|
| Cooldown | 300 s |
| Charge | 2 s |
| Hold | 120 s |
| Range | 24 blocks (area) |
| Tier 3 Swallow Every | 5 s |

- **The swamp**: a disc of 24 blocks round the user (the server's `numaSwampRadius` in `inomissing-server.toml`, 8 to 64). It follows the user: as they move, new ground in the disc turns, and what already turned stays as it is. It turns ground from 16 blocks under the user's feet to 24 blocks over them; a cliff higher than that turns once the user has climbed.
- **Under a roof** (a cave, a house, an overhang): while the user has one over them, the floor nearest their height turns in every column too, as well as the ground in the open above. A built floor (planks, bricks...) stays as it is.
- **The wave**: the ground within 8 blocks of the user takes tier 1 at once. Farther out tier 1 runs from column to column at 2 blocks a second, 2 blocks a second faster for each 1,000 columns of swamp already round the user, up to 6 blocks a second. At most 96 columns change in one tick, the nearest first.
- **The tiers**: a column takes tier 2 three seconds after it took tier 1, and tier 3 five seconds after tier 2, each time only once the four columns beside it hold the tier under. So the rim of the swamp stays at tier 1 and the next ring at tier 2: the swamp deepens in steps from its edge.
- **Tier 1, the ground**: every block of the natural relief with an open face (the floor, the side of a cliff, the underside of an overhang: dirt, grass, sand, gravel, rock, snow, ice, ores) and the block under it turn to mud, the rim included: no old ground shows on a slope.
- **Tier 2**: on about 7% of the dry columns the mud is tangled with mangrove roots, and the wettest places flood into pools. The biome turns to a swamp, or a mangrove swamp where the climate is hot (a jungle, a savanna, any hot place), from 8 blocks under the ground to 24 over it.
- **The pools**: still water one block deep, poured only where its bed and its four sides hold water (never over water, never where it could run out), and never within 6 blocks of the user as it is poured; where it cannot, the column stays mud. The wettest spots flood at tier 2, the pools widen and join at tier 3, and they open at the same places at every cast. A pool is real water.
- **Tier 3**: lily pads on about 30% of the pools, mangrove roots on about 6% of the mud, and mangrove trees at a set spot in about 85% of the 6 by 6 squares, never on a pool, never in a square that has a tree already: roots arching down on every side, a trunk of 4 to 6 logs raised on them, a crown of mangrove leaves that never decay, a few vines. A tree grows whole or not at all: only into air, never into a wall or a roof, never where a body stands. Its roots are dry (no water runs out of them).
- **Trees already there**: at tier 3 every natural tree turns into a mangrove of the same shape: its logs and wood to mangrove logs and wood, the same way round, its leaves to mangrove leaves that decay as the old ones did. A tree whose leaves never decay (one built from placed leaves, or another land's, such as Daishinrin's) is left as it is.
- **On the bodies**, while the technique is on only, for bodies within its radius round the user:
    - tier 1 or more: it counts as the user's swamp for the kit. [Hikizuri Komi](#hikizuri-komi) and [Numa no Te](#numa-no-te) reach every enemy on it, out to 24 blocks; [Numa Kura](#numa-kura) takes every item lying on it, every half second; [Sokonashi Numa](#sokonashi-numa) swallows the enemies on it within its own range.
    - tier 2 or more: enemies get Slowness II, renewed every second (the effect's icon, no particles).
    - tier 3: every 5 seconds each enemy standing on it is swallowed for 1 s: held where it went under, blinded, thrown off its mount, no damage; then it comes up in the first free space above. A boss is only slowed.
    - Never the user, never their allies. A body more than 16 blocks under or 24 blocks over the ground is not on the swamp.
- **What it never changes**: what somebody built, structures (in the base mod's structures, only their floors of soil), places where the user may not change blocks (protected areas, claims when AkumaLib's `abilityBlockEvents` is on, or the base mod's ability griefing rule off: the swamp then holds its tiers and changes nothing; the wave goes over them).
- **Another awakening's land** (Daishinrin, Syrup Land, Paper Land) is ground like any other: its grass, syrup or paper turns to mud and its decor (canes, piles of paper, books) is taken out; Daishinrin's trees are left standing. If both lands are temporary, whichever ends first, the right blocks come back.
- **What it leaves** is the AkumaLib server setting `logiaAwakeningTerrain` in `akumalib-server.toml` (section `awakenedFruits`), read at each cast; a fruit can have its own mode in `logiaAwakeningTerrainFruits` (`"inomissing:numa_numa_no_mi=TEMPORARY"`):
    - `PERMANENT` (default): the mud, the pools, the mangroves and the biome stay for good, and the tiers are saved with the world; what it does to bodies stops with the technique. A later cast goes on from the tiers it already holds; a column whose mud is gone turns again from tier 1.
    - `TEMPORARY`: every block and the biome come back when it ends, a little each tick, the last turned first; all at once when the user dies, logs out or changes world, and when the server stops.
    - `OFF`: the technique cannot be used ("Dai Numachi is turned off on this server.").
- **The cast**: 2 seconds with the feet on the ground. The user can look around but not walk or jump, and a blow still pushes them. In the air or on a mount the slot is grey, and a press costs nothing. A technique that moves the user (Numa Sensui) waits for the end of the cast, and the cast for the end of that technique.
- **Ends** after 120 s, when used again (from anywhere, in the air too), or when the user dies or leaves the world; the enemies still swallowed come up. The cooldown of 300 s starts when it ends; a cast cut short gives a share of it. The other techniques can be used while it lasts.
- Size: a smaller user's swamp is smaller; a giant's is not bigger than the setting. NPCs never use it.

</div>
