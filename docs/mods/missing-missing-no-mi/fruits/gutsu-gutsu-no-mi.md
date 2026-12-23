---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
---

# Gutsu Gutsu no Mi

![](../fruit-icons/gutsu-gutsu-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Furnace |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Chance per opening** | iron **1.18%**, wooden **0.059%** ([how it works](index.md#box-odds)) |
| **Abilities** | 10: 9 active, 1 passive |
| **Transformations** | [Metal Coat](#metal-coat), [Overfed](#overfed) |
| **Effects applied** | ![](../effect-icons/cased-in-metal.png){ .effect-mini }[Cased in Metal](../effects.md#effect-cased-in-metal) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/molten-shot objects/molten-stream objects/molten-sphere forms/metal-coat forms/overfed"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Molten Shot](../animations/gutsu-molten-shot-720.webp){ loading=lazy }
      <figcaption>Molten Shot</figcaption>
    </figure>
    <figure markdown="span">
      ![Molten Sphere (ALT)](../animations/gutsu-molten-sphere-720.webp){ loading=lazy }
      <figcaption>Molten Sphere (ALT)</figcaption>
    </figure>
    <figure markdown="span">
      ![Heat Metal (ALT): an enemy in iron](../animations/gutsu-heat-metal-720.webp){ loading=lazy }
      <figcaption>Heat Metal (ALT): an enemy in iron</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **iron Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Furnace { #furnace }

![](../abilities/furnace.png){ .ability-icon } *Passive*

The user's body is a furnace. The metal they eat is stored inside them, up to 64 ingots, and every ability of the fruit spends it. The best metal eaten decides what their metal is made of.

The user is immune to fire and lava.

## Smelt { #smelt }

![](../abilities/smelt.png){ .ability-icon } *Active*

The user eats up to 8 pieces of metal from their inventory, the one in their hand first. It can be ore, raw metal, ingots, nuggets or blocks of iron, gold, copper or black metal. It fills their furnace.

| Stat | Value |
|---|---|
| Cooldown | 1 s |

## Belly Oven { #belly-oven }

![](../abilities/belly-oven.png){ .ability-icon } *Active*

The user opens the oven in their belly. Anything a furnace can smelt cooks in it with no fuel and it never runs out of heat. It keeps cooking when closed.

What is inside stays with the user, but it drops when they die like the inventory does.

| Stat | Value |
|---|---|
| Cooldown | 1 s |

## Forge { #forge }

![](../abilities/forge.png){ .ability-icon } *Active*

The user pulls a glowing weapon out of their body.

The weapon is a blade.

Forged weapons are made of the best metal in the furnace. They set what they strike on fire, and melt after 90 seconds or when dropped. Arm the Crew hands out the weapon chosen here.

The weapon is a **Forged Blade**, a **Forged Maul**, a **Forged Spear** or a **Forged Gun**, in the metal the furnace holds (iron, gold or copper). What it strikes burns. It takes no wear and no enchantment, melts after 90 seconds, and at once if it is dropped. The gun fires 6 balls of molten metal, then it is spent.

![](../abilities/forged-maul.png){ .effect-mini }With the **Alt key** it is **Forged Maul**: the weapon is a heavy maul.

![](../abilities/forged-spear.png){ .effect-mini }With the **Alt key** it is **Forged Spear**: the weapon is a spear.

![](../abilities/forged-gun.png){ .effect-mini }With the **Alt key** it is **Forged Gun**: the weapon is a gun that fires molten metal.

| Stat | Forged Blade | Forged Maul | Forged Spear | Forged Gun |
|---|---|---|---|---|
| Cooldown | 10 s | 10 s | 10 s | 10 s |
| Metal Spent | <span class="stat-malus">3</span> | <span class="stat-malus">3</span> | <span class="stat-malus">3</span> | <span class="stat-malus">3</span> |

## Arm the Crew { #arm-the-crew }

![](../abilities/arm-the-crew.png){ .ability-icon } *Active*

The user forges a weapon for each ally around them who has no forged weapon yet, as long as the furnace has metal for it. It is the weapon chosen in Forge, but a creature that can't shoot gets a blade instead of a gun. These weapons melt as the user's own do.

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Metal Spent | <span class="stat-malus">2</span> |
| Range | 10 blocks (area) |

## Molten Shot { #molten-shot }

![](../abilities/molten-shot.png){ .ability-icon } *Active*

![Molten Sphere](../objects/molten-sphere.png){ .form-picture }

![Molten Shot](../objects/molten-shot.png){ .form-picture }

The user spits a ball of molten metal. It damages what it hits and sets it on fire.

![](../abilities/molten-sphere.png){ .effect-mini }With the **Alt key** it is **Molten Sphere**: the user spits a big, slow sphere of molten metal. It bursts where it lands, and every enemy around takes damage and catches fire.

<div class="awk-n" markdown>

| Stat | Molten Shot | Molten Sphere |
|---|---|---|
| Damage type | Projectile | Projectile |
| Haki | Special | Special |
| Cooldown | 4 s | 12 s |
| Damage | 14 | 26 |
| Metal Spent | <span class="stat-malus">1</span> | <span class="stat-malus">4</span> |
| Range | — | 3 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Molten Shot | Molten Sphere |
|---|---|---|
| Damage type | Projectile | Projectile |
| Haki | Special | Special |
| Cooldown | 4 s | 12 s |
| Damage | <span class="awk-v">14 (+7)</span> | <span class="awk-v">26 (+13)</span> |
| Metal Spent | <span class="stat-malus">1</span> | <span class="stat-malus">4</span> |
| Range | — | 3 blocks (area) |

</div>

## Molten Stream { #molten-stream }

![](../abilities/molten-stream.png){ .ability-icon } *Active*

![Molten Stream](../objects/molten-stream.png){ .form-picture }

The user pours a wide stream of molten metal where they are looking. Enemies in it are burned and set on fire. It spends metal for as long as it flows.

Use the ability again to stop it.

While Overfed, the stream is a torrent, half again as wide and as strong.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Hold | 5 s |
| Damage | 57 |
| Range | 10 blocks (line) |
| Metal Spent | <span class="stat-malus">9.5</span> |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Special |
| Cooldown | 12 s |
| Hold | 5 s |
| Damage | <span class="awk-v">57 (+28.5)</span> |
| Range | 10 blocks (line) |
| Metal Spent | <span class="stat-malus">9.5</span> |

</div>

## Metal Casing { #metal-casing }

![](../abilities/metal-casing.png){ .ability-icon } *Active*

Applies ![](../effect-icons/cased-in-metal.png){ .effect-mini }[Cased in Metal](../effects.md#effect-cased-in-metal)

The user pours molten metal over the enemy they are looking at. It burns them and sets around them, and they can't move or attack. The casing lasts less on players and bosses, and breaks if it takes enough damage.

![](../abilities/heat-metal.png){ .effect-mini }With the **Alt key** it is **Heat Metal**: the metal armour of the enemy the user is looking at heats up. Each piece of iron, chain, gold or netherite burns them every second, and the steam blinds them for a moment.

<div class="awk-n" markdown>

| Stat | Metal Casing | Heat Metal |
|---|---|---|
| Damage type | Indirect | Indirect |
| Haki | Special | Special |
| Cooldown | 25 s | 15 s |
| Damage | 8 | 20 |
| Duration | 3–8 s | 5 s |
| Range | 12 blocks (line) | 12 blocks (line) |
| Casing Health | 25 | — |
| Metal Spent | <span class="stat-malus">4</span> | <span class="stat-malus">2</span> |

</div>

<div class="awk-a" markdown>

| Stat | Metal Casing | Heat Metal |
|---|---|---|
| Damage type | Indirect | Indirect |
| Haki | Special | Special |
| Cooldown | 25 s | 15 s |
| Damage | <span class="awk-v">8 (+4)</span> | <span class="awk-v">20 (+10)</span> |
| Duration | 3–8 s | 5 s |
| Range | 12 blocks (line) | 12 blocks (line) |
| Casing Health | 25 | — |
| Metal Spent | <span class="stat-malus">4</span> | <span class="stat-malus">2</span> |

</div>

## Metal Coat { #metal-coat }

![](../abilities/metal-coat.png){ .ability-icon } *Active · Transformation*

![Metal Coat](../forms/metal-coat.png){ .form-picture }

The user covers their whole body with the metal of their furnace. They become much tougher and harder to push, but heavier and slower.

| Stat | Value |
|---|---|
| Metal Spent | <span class="stat-malus">6</span> |
| Cooldown | 20 s |
| Hold | ∞ s |

**Stats while active**

| Stat | Value |
|---|---|
| Knockback Resistance | +0.5 |
| Armor | +12 |
| Punch Damage | +3 |
| Armor Toughness | +4 |
| Speed | <span class="stat-malus">x0.8</span> |

## Overfed { #overfed }

![](../abilities/overfed.png){ .ability-icon } *Active · Transformation*

![Overfed](../forms/overfed.png){ .form-picture }

With at least 32 ingots in the furnace, the user's body swells. They are bigger, much stronger and harder to push. They are so hot that enemies close to them are burned, ice and snow melt and what can burn catches fire. The fuller the furnace, the hotter and the further.

The furnace burns its metal for as long as the form lasts, and the form ends when it is empty. Molten Stream becomes a torrent.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Haki | Special |
| Metal Needed | <span class="stat-malus">32</span> |
| Metal Burned per Second | <span class="stat-malus">0.5</span> |
| Heat Damage per Second | 2–4 |
| Heat Range | 3.5–5 blocks |
| Cooldown | 40 s |
| Hold | ∞ s |

**Stats while active**

| Stat | Value |
|---|---|
| Knockback Resistance | +0.5 |
| Max Health | x1.5 |
| Armor | +6 |
| Punch Damage | +6 |
| Speed | <span class="stat-malus">x0.9</span> |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Haki | Special |
| Metal Needed | <span class="stat-malus">32</span> |
| Metal Burned per Second | <span class="stat-malus">0.5</span> |
| Heat Damage per Second | <span class="awk-v">2–4 (+1–+2)</span> |
| Heat Range | 3.5–5 blocks |
| Cooldown | 40 s |
| Hold | ∞ s |

**Stats while active**

| Stat | Value |
|---|---|
| Knockback Resistance | +0.5 |
| Max Health | x1.5 |
| Armor | +6 |
| Punch Damage | +6 |
| Speed | <span class="stat-malus">x0.9</span> |

</div>
