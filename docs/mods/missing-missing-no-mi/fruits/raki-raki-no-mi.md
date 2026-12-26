---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
---

# Raki Raki no Mi

![](../fruit-icons/raki-raki-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Luck |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Chance per opening** | iron **1.18%**, wooden **0.059%** ([how it works](index.md#box-odds)) |
| **Abilities** | 4: 3 active, 1 passive |

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Luck Theft](../animations/raki-luck-theft-900.webp){ loading=lazy }
      <figcaption>Luck Theft</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **iron Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Insolent Luck { #raki-insolent-luck }

![](../abilities/raki-insolent-luck.png){ .ability-icon } *Passive*

The user's stolen luck, up to 100. It slowly goes back to its owners. While some is left, blows and shots aimed at the user may miss, more often the more luck is left. Each miss spends luck, wanted or not. From half the reserve the user gains Minecraft's Luck, better fishing and loot. Under the Luck effect the reserve lasts longer

| Stat | Value |
|---|---|
| Dodge Chance at Full Luck | 85 % |
| Luck per Dodge | 10 |
| Luck at 50% Reserve | +1 |
| Luck at 70% Reserve | +2 |
| Luck at 90% Reserve | +3 |
| Reserve Lasts, Under Luck | x2 |

## Luck Theft { #raki-luck-theft }

![](../abilities/raki-luck-theft.png){ .ability-icon } *Active*

The user touches the one they look at and steals their luck. The victim is unlucky for a while, its blows miss, it trips, drops what it holds, catches fire, or something falls on its head. It also has Minecraft's Bad Luck for that time

With nobody to touch, the press only costs 0.5 s

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 6 s |
| Range | 3 blocks (line) |
| Damage | 2 |
| Luck Stolen | 35 |
| Bad Luck Time | 12 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 6 s |
| Range | 3 blocks (line) |
| Damage | <span class="awk-v">2 (+1)</span> |
| Luck Stolen | 35 |
| Bad Luck Time | 12 s |

</div>

## Thrown Coin { #raki-thrown-coin }

![](../abilities/raki-thrown-coin.png){ .ability-icon } *Active*

The user throws a gold coin, paid with one of their own berries. With enough luck, where it stops a chain of accidents strikes the enemies around, one after the other. Without luck it is only a coin

With no berry to pay, the press does nothing and only costs 0.5 s

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | 6 blocks (area) |
| Berry Cost | 1 |
| Luck Cost | 15 |
| Accidents | 6 |
| Accident Damage | 7 |
| Damage | 3 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | 6 blocks (area) |
| Berry Cost | 1 |
| Luck Cost | 15 |
| Accidents | 6 |
| Accident Damage | <span class="awk-v">7 (+3.5)</span> |
| Damage | <span class="awk-v">3 (+1.5)</span> |

</div>

## Stroke of Luck { #raki-stroke-of-luck }

![](../abilities/raki-stroke-of-luck.png){ .ability-icon } *Active*

The user spends luck on a sure thing, the next creature they kill soon drops its loot twice. Never a Devil Fruit. The user also gains Minecraft's Luck for a few minutes. Press ALT to switch to Sure Critical

With the **Alt key** it is **Sure Critical**: the user spends luck on a sure thing, the next damage they deal soon, any blow or ability, is doubled. The user also gains Minecraft's Luck for a few minutes. Press ALT to switch to Doubled Loot

Without enough luck, the press does nothing and only costs 0.5 s

| Stat | Doubled Loot | Sure Critical |
|---|---|---|
| Cooldown | 12 s | 12 s |
| Luck Cost | 25 | 25 |
| Waits For | 10 s | 8 s |
| Luck Effect | 180 s | 180 s |
| Damage | — | 200 % |
