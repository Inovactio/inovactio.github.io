---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
---

# Susu Susu no Mi

![](../fruit-icons/susu-susu-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Theme** | Soot |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 8: 6 active, 2 passive |
| **Effects applied** | ![](../effect-icons/murder-of-crows.png){ .effect-mini }[Murder of Crows](../effects.md#effect-murder-of-crows) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/obelisusu objects/karasu-renkon"></div>

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Logia Invulnerability Susu { #logia-invulnerability-susu }

![](../abilities/logia-invulnerability-susu.png){ .ability-icon } *Passive*

Allows the user to avoid attacks by instinctively transforming parts of their body into their specific element

The user's body is made of soot.

Where an attack goes through, the body opens to show its soot, then closes: a hole for a fist or an arrow, a cut for a blade. An arrow or a trident that goes through flies on and may hit who stands behind. A server can turn this off with `logiaDodge` in `akumalib-server.toml`, arrows then bounce off.

| Stat | Value |
|---|---|
| Haki | Special |

## Susu Hiko { #susu-hiko }

![](../abilities/susu-hiko.png){ .ability-icon } *Passive*

The user turns into a cloud of soot allowing them to fly, the speed is higher while not in combat.

## Karasusu { #karasusu }

![](../abilities/karasusu.png){ .ability-icon } *Active*

The user makes 3 crows of soot out of their body, they stay with the user and attack whoever hits the user or gets hit by them. Only Haki, Seastone and water can kill a crow and a killed crow is lost until the next use.

Use the ability again to call the crows back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Special |
| Cooldown | 10 s |
| Cooldown, All Lost | 30 s |
| Crows | 3 |
| Peck Damage | 4 |
| Peck Every | 2 s |
| Crow Health | 20 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Special |
| Cooldown | 10 s |
| Cooldown, All Lost | 30 s |
| Crows | 3 |
| Peck Damage | <span class="awk-v">4 (+2)</span> |
| Peck Every | 2 s |
| Crow Health | 20 |

</div>

## Karasu Renkon { #karasu-renkon }

![](../abilities/karasu-renkon.png){ .ability-icon } *Active*

![Karasu Renkon](../objects/karasu-renkon.png){ .form-picture }

Karasu Renkon, the user sends a murder of soot crows on the target they look at, the crows cover it and peck it again and again.

![](../abilities/rakuro.png){ .effect-mini }With the **Alt key** it is **Rakuro**: Rakuro, soot crows whirl around the user hurting the enemies close to them, then they dive beak first on the target the user looks at. Every hit of Rakuro slows a lot.

<div class="awk-n" markdown>

| Stat | Karasu Renkon | Rakuro |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 15 s | 16 s |
| Pecks | 8 | — |
| Peck Damage | 3 | — |
| Total Damage | 24 | — |
| Range | 24 blocks (line) | 24 blocks (line) |
| Whirl Damage | — | 6 |
| Dive Damage | — | 18 |
| Slowness IV | — | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Karasu Renkon | Rakuro |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 15 s | 16 s |
| Pecks | 8 | — |
| Peck Damage | <span class="awk-v">3 (+1.5)</span> | — |
| Total Damage | <span class="awk-v">24 (+12)</span> | — |
| Range | 24 blocks (line) | 24 blocks (line) |
| Whirl Damage | — | <span class="awk-v">6 (+3)</span> |
| Dive Damage | — | <span class="awk-v">18 (+9)</span> |
| Slowness IV | — | 3 s |

</div>

## Obelisusu { #obelisusu }

![](../abilities/obelisusu.png){ .ability-icon } *Active*

![Obelisusu](../objects/obelisusu.png){ .form-picture }

The user dashes past the enemies as soot leaving soot at their feet, then obelisks of soot shoot up under them, piercing them and throwing them up.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 18 s |
| Damage | 20 |
| Range | 12 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 18 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Range | 12 blocks (line) |

</div>

## Karasu Hiko { #karasu-hiko }

![](../abilities/karasu-hiko.png){ .ability-icon } *Active*

Applies ![](../effect-icons/murder-of-crows.png){ .effect-mini }[Murder of Crows](../effects.md#effect-murder-of-crows)

The user comes apart into a murder of soot crows and flies fast where they look, nothing can hit them until they form again. Water and Seastone make them form again.

Use the ability again to form again sooner.

The crows peck the enemies they go through, once a second, and snatch what they hold in their hand, a crow carries it off and drops it a little further.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 30 s |
| Duration | 6 s |
| Damage | 3 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 30 s |
| Duration | 6 s |
| Damage | <span class="awk-v">3 (+1.5)</span> |

</div>

## Shokuro { #shokuro }

![](../abilities/shokuro.png){ .ability-icon } *Active*

Kokuro, the user sends a swarm of soot crows on a small area in front of them.

The enemies hit are hurt and slowed a lot.

![](../abilities/shokuro-alt.png){ .effect-mini }With the **Alt key** it is **Shokuro**: Shokuro, the user sends a wide rush of soot crows in front of them.

<div class="awk-n" markdown>

| Stat | Kokuro | Shokuro |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 10 s | 16 s |
| Damage | 14 | 16 |
| Range | 2 blocks (area) | 10–5 blocks (cone) |
| Slowness IV | 3 s | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Kokuro | Shokuro |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 10 s | 16 s |
| Damage | <span class="awk-v">14 (+7)</span> | <span class="awk-v">16 (+8)</span> |
| Range | 2 blocks (area) | 10–5 blocks (cone) |
| Slowness IV | 3 s | 3 s |

</div>

## Gokuro { #gokuro }

![](../abilities/gokuro.png){ .ability-icon } *Active*

Hijona Kokuu, the user shoots a dense murder of soot crows in a straight line.

The enemies hit are hurt and slowed a lot.

![](../abilities/gokuro-alt.png){ .effect-mini }With the **Alt key** it is **Gokuro**: Gokuro, soot crows swirl over the user then keep falling on the place the user looks at, use the ability again to stop it.

<div class="awk-n" markdown>

| Stat | Hijona Kokuu | Gokuro |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 12 s | 24 s |
| Damage | 16 | — |
| Range | 16 blocks (line) | 6 blocks (area) |
| Slowness IV | 3 s | 3 s |
| Charge | — | 0.5 s |
| Duration | — | 4.5 s |
| Damage Every 0.5 s | — | 4 |

</div>

<div class="awk-a" markdown>

| Stat | Hijona Kokuu | Gokuro |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 12 s | 24 s |
| Damage | <span class="awk-v">16 (+8)</span> | — |
| Range | 16 blocks (line) | 6 blocks (area) |
| Slowness IV | 3 s | 3 s |
| Charge | — | 0.5 s |
| Duration | — | 4.5 s |
| Damage Every 0.5 s | — | <span class="awk-v">4 (+2)</span> |

</div>
