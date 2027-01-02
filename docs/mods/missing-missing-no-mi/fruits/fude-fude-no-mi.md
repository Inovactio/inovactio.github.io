---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Ukiyo-e no Kuni"
---

# Fude Fude no Mi

![](../fruit-icons/fude-fude-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Brush |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Chance per opening** | iron **1.18%**, wooden **0.059%** ([how it works](index.md#box-odds)) |
| **Abilities** | 11: 10 active, 1 passive |
| **Transformations** | [Flat Hiding](#flat-hiding) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/nuke-suzume objects/nobori-ryu objects/kazenbo objects/ink-snakes objects/ink-double objects/sumigumo forms/flat-hiding objects/ukiyo-e-no-kuni"></div>

Found in the base mod's **iron Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.

!!! info "You need a brush to draw"
    Hold the game's brush in either hand, or the ability refuses, with a message. The off hand is the good one: it leaves your main hand free for the Ink Weapon, which asks you to change hands when the brush is in the main hand. Dissolving a creature or putting the weapon away needs no brush, and NPCs draw without one. A server can turn the rule off with `fudeFudeNeedsBrush` in `inomissing-server.toml`, and each tooltip says how your server is set.

    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Ink { #ink }

![](../abilities/ink.png){ .ability-icon } *Passive*

The user's body makes ink, and what they draw with it becomes real. Every drawing is first traced flat on the ground, then comes to life after a short moment.

A living drawing holds a part of the user's ink until it dissolves. Drawings dissolve in water

Needs a brush in one hand

The dragon runs on a long body: its ten segments follow the head down the path it took. Up a wall the body hangs down it, then comes over the top by itself. Each segment can be struck, and a blow on one is a blow on the dragon.

<div class="awk-n" markdown>

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Maximum Ink | <span class="awk-v">200</span> |
| Ink Made Again Per Second | <span class="awk-v">4</span> |

</div>

## Nuke Suzume { #nuke-suzume }

![](../abilities/nuke-suzume.png){ .ability-icon } *Active*

![Nuke Suzume](../objects/nuke-suzume.png){ .form-picture }

The user draws a great crane of ink on the ground in front of them. After a short moment it comes to life with the user on its back and flies where they look, for 60 seconds at most.

Using the ability again dissolves the crane. It also dissolves in water

Needs a brush in one hand

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Hold | 60 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Hold | 60 s |
| Passengers | <span class="awk-v">1</span> |

</div>

## Nobori Ryu { #nobori-ryu }

![](../abilities/nobori-ryu.png){ .ability-icon } *Active*

![Nobori Ryu](../objects/nobori-ryu.png){ .form-picture }

The user draws a long dragon of ink on the ground in front of them. After a short moment it comes to life with the user on its back, for 60 seconds at most. It can't fly, but it climbs any wall it is ridden against.

Using the ability again dissolves the dragon. It also dissolves in water

Needs a brush in one hand

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Hold | 60 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Hold | 60 s |
| Passengers | <span class="awk-v">1</span> |

</div>

## Kazenbo { #kazenbo }

![](../abilities/kazenbo.png){ .ability-icon } *Active*

![Kazenbo](../objects/kazenbo.png){ .form-picture }

<div class="awk-n" markdown>

The user draws a huge ghost of ink wreathed in flames on the ground in front of them. After a short moment it comes to life, for 40 seconds at most, it floats to the user's enemies through walls, damages every second the ones it touches and sets them on fire.

Using the ability again dissolves the ghost. It also dissolves in water

It leaves animals, villagers and golems alone, except one that fights the user or the ghost, or the last one the user struck, by hand or with a technique.

Needs a brush in one hand

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Element | Fire |
| Haki | Special |
| Cooldown | 45 s |
| Hold | 40 s |
| Damage | 7 |

</div>

<div class="awk-a" markdown>

The user draws a huge ghost of ink wreathed in flames on the ground in front of them. After a short moment it comes to life, for 60 seconds at most, it floats to the user's enemies through walls, damages every second the ones it touches and sets them on fire.

Using the ability again dissolves the ghost. It also dissolves in water

It leaves animals, villagers and golems alone, except one that fights the user or the ghost, or the last one the user struck, by hand or with a technique.

Needs a brush in one hand

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Element | Fire |
| Haki | Special |
| Cooldown | 45 s |
| Hold | <span class="awk-v">60 s</span> |
| Damage | <span class="awk-v">7 (+3.5)</span> |

</div>

## Ink Double { #ink-double }

![](../abilities/ink-double.png){ .ability-icon } *Active*

![Ink Double](../objects/ink-double.png){ .form-picture }

The user draws a copy of themselves in ink on the ground in front of them. After a short moment it comes to life and stands there under their name, for 30 seconds at most, the monsters that see it attack it instead of the user. When it is destroyed it bursts into ink and blinds everyone near it.

Using the ability again dissolves the copy. It also dissolves in water

Needs a brush in one hand

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Hold | 30 s |

## Sumigumo { #sumigumo }

![](../abilities/sumigumo.png){ .ability-icon } *Active*

![Sumigumo](../objects/sumigumo.png){ .form-picture }

The user draws a cloud of ink on the ground where they are looking. After a short moment it rises and spreads above that place for 15 seconds, the enemies under it are blinded and monsters lose track of their targets.

Using the ability again is Ukiyo Yudachi Ezu, for 3 seconds the cloud rains arrows of ink on every enemy under it, then it dissolves

Needs a brush in one hand

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 25 s |
| Hold | 15 s |
| Damage | 2.6–26 |
| Range | 5 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 25 s |
| Hold | 15 s |
| Damage | <span class="awk-v">2.6–26 (+1.3–+13)</span> |
| Range | 5 blocks (area) |

</div>

## Flat Hiding { #flat-hiding }

![](../abilities/flat-hiding.png){ .ability-icon } *Active · Transformation*

![Flat Hiding](../forms/flat-hiding.png){ .form-picture }

The user flattens against the wall beside them and becomes a drawing on it, for 30 seconds at most. Monsters lose track of them and their name can't be seen.

Moving, attacking, being hit or using another ability ends it

Needs a brush in one hand

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | 30 s |

## Ink Weapon { #ink-weapon }

![](../abilities/ink-weapon.png){ .ability-icon } *Active*

The user draws a weapon of ink in their hand, for 60 seconds at most.

The sabre is the quick weapon.

The weapon dissolves if it leaves the user's hands, or in water

Needs a brush in one hand

The weapon is an **Ink Sabre** or an **Ink Spear**, chosen with the mode key before it is drawn. It stays for 60 seconds at most and is gone as soon as it leaves the user's hand.

![](../abilities/ink-spear.png){ .effect-mini }With the **Alt key** it is **Ink Spear**: the spear is slower and reaches further.

| Stat | Ink Sabre | Ink Spear |
|---|---|---|
| Damage type | Slash | Slash |
| Haki | Imbuing | Imbuing |
| Cooldown | 10 s | 10 s |
| Hold | 60 s | 60 s |

## Ink Food { #ink-food }

![](../abilities/ink-food.png){ .ability-icon } *Active*

The user draws 3 dango of ink. They feed whoever eats them but taste bad, and dissolve after 3 minutes.

Needs a brush in one hand

Gives 3 **Ink Dango**: each feeds like bread and gives a short nausea, anybody can eat them, and they are gone after 3 minutes if not eaten.

| Stat | Value |
|---|---|
| Cooldown | 30 s |

## Ink Snakes { #ink-snakes }

![](../abilities/ink-snakes.png){ .ability-icon } *Active*

![Ink Snakes](../objects/ink-snakes.png){ .form-picture }

<div class="awk-n" markdown>

The user draws 2 snakes of ink on the ground under the enemy they are looking at. After a short moment the snakes come to life and coil around the nearest enemy, it can't move and is squeezed 4 times.

The snakes let go in water

They slither to their prey and wind up round it on long bodies, squeeze the coils in, then turn their heads to its face and lunge.

Needs a brush in one hand

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 16 s |
| Damage | 5 |
| Range | 14 blocks (line) |

</div>

<div class="awk-a" markdown>

The user draws 4 snakes of ink on the ground under the enemy they are looking at. After a short moment 2 of them come to life and coil around the nearest enemy, the 2 others around the enemy nearest to it. They can't move and are squeezed 4 times.

The snakes let go in water

Needs a brush in one hand

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 16 s |
| Damage | <span class="awk-v">5 (+2.5)</span> |
| Range | 14 blocks (line) |

</div>

<div class="awk-only" markdown>

## Ukiyo-e no Kuni { #ukiyo-e-no-kuni }

![](../abilities/ukiyo-e-no-kuni.png){ .ability-icon } *Active · Awakening*

![Ukiyo-e no Kuni](../objects/ukiyo-e-no-kuni.png){ .form-picture }

Awakened. The ground and the walls around where the user stands become a canvas. The drawings they make on it come to life at once, on any block they look at, and hold no ink as long as the canvas is there. At the end, or when used again, a great wave of ink crosses the canvas where the user is looking, all the enemies on it are hurt and carried away.

Needs a brush in one hand

| Stat | Value |
|---|---|
| Haki | Special |
| Cooldown | 60 s |
| Charge | 0.5 s |
| Hold | 15 s |
| Range | 24 blocks (area) |
| Great Wave | 40 |

- The area grows with the user's size, up to 48 blocks.

</div>
