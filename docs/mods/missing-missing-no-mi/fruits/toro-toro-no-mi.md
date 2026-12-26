---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
---

# Toro Toro no Mi

![](../fruit-icons/toro-toro-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Theme** | Liquid |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 7: 6 active, 1 passive |
| **Transformations** | [Flow](#flow) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="forms/flow objects/liquid-blast objects/great-wave objects/liquid-sphere"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Pressure Jet (ALT)](../animations/toro-pressure-jet-720.webp){ loading=lazy }
      <figcaption>Pressure Jet (ALT)</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Logia Invulnerability Toro { #logia-invulnerability-toro }

![](../abilities/logia-invulnerability-toro.png){ .ability-icon } *Passive*

Allows the user to avoid attacks by instinctively transforming parts of their body into their specific element

Where an attack goes through, the body opens to show its liquid, then closes: a hole for a fist or an arrow, a cut for a blade. An arrow or a trident that goes through flies on and may hit who stands behind. A server can turn this off with `logiaDodge` in `akumalib-server.toml`, arrows then bounce off.

Powder snow and freezing lock the user's liquid body in place, and it then lets every hit through.

As a pool, an empty bucket or bottle used on the user shuts the user in a jar, no moving, no ability and no taking shape again.

| Stat | Value |
|---|---|
| Frozen After the Cold | 2 s |
| Shut in a Jar | 5 s |

## Flow { #flow }

![](../abilities/flow.png){ .ability-icon } *Active · Transformation*

![Flow](../forms/flow.png){ .form-picture }

The user becomes a pool of liquid that slides fast along the ground, under low ceilings and through one-block openings.

Pressed against bars, a fence or a gate, the pool flows through it. The user takes shape again only where the body fits.

As a pool the user cannot attack, only Geyser and Slick are used as a pool.

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Speed as a Pool | +60 % |
| Hold | ∞ s |

**Stats while active**

| Stat | Value |
|---|---|
| Speed | x1.6 |

## Liquid Blast { #liquid-blast }

![](../abilities/liquid-blast.png){ .ability-icon } *Active*

![Liquid Blast](../objects/liquid-blast.png){ .form-picture }

The user shoots a jet of liquid where the user is looking, which hits the first enemy in its way and pushes it far back.

![](../abilities/pressure-jet.png){ .effect-mini }With the **Alt key** it is **Pressure Jet**: the user shoots a thin jet of liquid under pressure that follows where the user is looking. It goes through enemies and keeps hitting all those on its line, without pushing them. Use the ability again to stop the jet.

<div class="awk-n" markdown>

| Stat | Liquid Blast | Pressure Jet |
|---|---|---|
| Damage type | Blunt, Projectile | Blunt, Projectile |
| Haki | Special | Special |
| Cooldown | 4 s | 14 s |
| Damage | 12 | 6 |
| Duration | — | 2 s |
| Range | — | 14 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Liquid Blast | Pressure Jet |
|---|---|---|
| Damage type | Blunt, Projectile | Blunt, Projectile |
| Haki | Special | Special |
| Cooldown | 4 s | 14 s |
| Damage | <span class="awk-v">12 (+6)</span> | <span class="awk-v">6 (+3)</span> |
| Duration | — | 2 s |
| Range | — | 14 blocks (line) |

</div>

## Great Wave { #great-wave }

![](../abilities/great-wave.png){ .ability-icon } *Active*

![Great Wave](../objects/great-wave.png){ .form-picture }

The user sends a great wave of liquid in front of them, which hits all enemies in its path and sweeps them far away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 15 s |
| Damage | 18 |
| Range | 12 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 15 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Range | 12 blocks (line) |

</div>

## Liquid Sphere { #liquid-sphere }

![](../abilities/liquid-sphere.png){ .ability-icon } *Active*

![Liquid Sphere](../objects/liquid-sphere.png){ .form-picture }

Traps the enemy the user is looking at inside a sphere of liquid, which holds it and drowns it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 18 s |
| Damage | 14 |
| Duration | 4.4 s |
| Range | 12 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 18 s |
| Damage | <span class="awk-v">14 (+7)</span> |
| Duration | 4.4 s |
| Range | 12 blocks (line) |

</div>

## Geyser { #geyser }

![](../abilities/geyser.png){ .ability-icon } *Active*

Only as a pool. The pool bursts up in a column of liquid that hits all enemies standing over it and throws them high in the air, and the user takes shape again.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Damage | 16 |
| Range | 2.5 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Damage | <span class="awk-v">16 (+8)</span> |
| Range | 2.5 blocks (area) |

</div>

## Slick { #slick }

![](../abilities/slick.png){ .ability-icon } *Active*

Only as a pool. The pool leaves a trail of liquid on the ground it slides over, everyone else slips on it as on ice.

The trail stays until the ability ends, even after the user takes shape again. Use the ability again to remove it.

The ground is covered with **Liquid Trail**.

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | 10 s |
