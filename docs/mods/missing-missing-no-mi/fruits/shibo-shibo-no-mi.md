---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
---

# Shibo Shibo no Mi

![](../fruit-icons/shibo-shibo-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Wringing |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Chance per opening** | iron **1.18%**, wooden **0.059%** ([how it works](index.md#box-odds)) |
| **Abilities** | 5: 4 active, 1 passive |
| **Effects applied** | ![](../effect-icons/dried-out.png){ .effect-mini }[Dried Out](../effects.md#effect-dried-out), [Juicy Giant](../effects.md#effect-juicy-giant) |

Found in the base mod's **iron Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Wringing Blade { #shibo-wringing-blade }

![](../abilities/shibo-wringing-blade.png){ .ability-icon } *Passive*

The weapon held by the user wrings whoever it hits. Each hit dries them out a little and gives the user some juice

Shows the juice reserve the user filled by wringing people. Juicy Giant uses it and water never fills it

| Stat | Value |
|---|---|
| Max Health Dried per Hit | 3 % |
| Juice per Hit | +2 |
| Juice Reserve | 100 |

## Wring { #shibo-wring }

![](../abilities/shibo-wring.png){ .ability-icon } *Active*

The user grabs the one in front of them and wrings the life juice out of them. It hurts through armour, dries them out so their max health goes down for a while and heals the user. Each wring fills the juice reserve and the good effects of the one wrung pass to the user. Water gives a dried body its health back

The one wrung is held 3 seconds, then dropped.

With the **Alt key** it is **Twisting Throw**: the one wrung is held 1 second, then thrown where the user looks, the drier the farther. They get hurt with whoever they hit.

With the **Alt key** it is **Press**: the one wrung is held 1 second, then crushed to the ground, stunned. Their juice splashes and slows the enemies around.

<div class="awk-n" markdown>

| Stat | Wring | Twisting Throw | Press |
|---|---|---|---|
| Damage type | Internal | Internal | Internal |
| Haki | Special | Special | Special |
| Cooldown | 12 s | 8 s | 14 s |
| Wrung For | 3 s | 1 s | 1 s |
| Damage per Second, Through Armour | 2 | 2 | 2 |
| Max Health Dried per Second | 10 % | 10 % | 10 % |
| Juice per Second | +10 | +10 | +10 |
| Throw Speed, +0.5 per 20% Dried | — | 1.5 | — |
| Impact Damage | — | 6 | — |
| Crush Damage | — | — | 8 |
| Stunned For | — | — | 2 s |
| Splash Damage Around | — | — | 3 |
| Splash Radius | — | — | 4 |
| Slowness II For | — | — | 4 s |

</div>

<div class="awk-a" markdown>

| Stat | Wring | Twisting Throw | Press |
|---|---|---|---|
| Damage type | Internal | Internal | Internal |
| Haki | Special | Special | Special |
| Cooldown | 12 s | 8 s | 14 s |
| Wrung For | 3 s | 1 s | 1 s |
| Damage per Second, Through Armour | <span class="awk-v">2 (+1)</span> | <span class="awk-v">2 (+1)</span> | <span class="awk-v">2 (+1)</span> |
| Max Health Dried per Second | 10 % | 10 % | 10 % |
| Juice per Second | +10 | +10 | +10 |
| Throw Speed, +0.5 per 20% Dried | — | 1.5 | — |
| Impact Damage | — | <span class="awk-v">6 (+3)</span> | — |
| Crush Damage | — | — | <span class="awk-v">8 (+4)</span> |
| Stunned For | — | — | 2 s |
| Splash Damage Around | — | — | <span class="awk-v">3 (+1.5)</span> |
| Splash Radius | — | — | 4 |
| Slowness II For | — | — | 4 s |

</div>

## Self Wring { #shibo-self-wring }

![](../abilities/shibo-self-wring.png){ .ability-icon } *Active*

The user wrings themself and the poison and every bad effect comes out of their body with a bit of their health

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Health Cost | 4 |

## Juice Drain { #shibo-juice-drain }

![](../abilities/shibo-juice-drain.png){ .ability-icon } *Active*

Applies ![](../effect-icons/dried-out.png){ .effect-mini }[Dried Out](../effects.md#effect-dried-out)

The user drains the life juice of every enemy around while charging. They get dried out and slowed down and the juice goes in the reserve

Use it again to stop early, the juice already taken is kept

A dried out body gets its max health back little by little, or at once in water, in the rain or with a water bottle. Milk and a totem of undying do not help

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Charge | 3 s |
| Drain Radius | 10 |
| Max Health Dried per Second | 10 % |
| Juice per Second per Enemy | +5 |

## Juicy Giant { #shibo-juicy-giant }

![](../abilities/shibo-juicy-giant.png){ .ability-icon } *Active*

Applies [Juicy Giant](../effects.md#effect-juicy-giant)

The user grows into a giant as big as their juice reserve. The reserve empties little by little and the user gets smaller with it until they are back to normal. Their punches, reach and wrings grow with them

Use it again to stop being a giant

| Stat | Value |
|---|---|
| Cooldown | 10–60 s |
| Cooldown per Second as a Giant | 1 s |
| Juice Needed | 20 |
| Size, From the Juice | 1.5–3 x |
| Punch Damage, From the Size | +4–12 |
| Juice Lost per Second | 2 |
