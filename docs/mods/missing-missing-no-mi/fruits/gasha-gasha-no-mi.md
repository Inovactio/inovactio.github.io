---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Desmontaje Total"
---

# Gasha Gasha no Mi

![](../fruit-icons/gasha-gasha-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Assembly |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 12: 11 active, 1 passive |
| **Transformations** | [Unión Armado](#union-armado), [Blindado](#blindado) |

**On the fruit's tooltip** (since 9.2.0): the fruit's tooltip in the inventory lists its own kit only. Blindado, Det Sterkeste Strike and Ultimate Faust, unlocked by Armament Haki mastery, stay off it, even once unlocked. Their own tooltip, the abilities screen and how they are unlocked do not change.

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="forms/canon-armado objects/torreta objects/soldado forms/union-armado forms/blindado objects/muralla"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Soldado](../animations/gasha-gasha-gasha-s1-soldado-3p-700.webp){ loading=lazy }
      <figcaption>Soldado</figcaption>
    </figure>
    <figure markdown="span">
      ![Torreta](../animations/gasha-gasha-gasha-s1-torreta-3p-700.webp){ loading=lazy }
      <figcaption>Torreta</figcaption>
    </figure>
    <figure markdown="span">
      ![Muralla](../animations/gasha-gasha-gasha-s1-muralla-3p-700.webp){ loading=lazy }
      <figcaption>Muralla</figcaption>
    </figure>
    <figure markdown="span">
      ![Blindado](../animations/gasha-gasha-gasha-s1-blindado-f5-700.webp){ loading=lazy }
      <figcaption>Blindado</figcaption>
    </figure>
    <figure markdown="span">
      ![Union Armado](../animations/gasha-gasha-gasha-s1-union-f5-700.webp){ loading=lazy }
      <figcaption>Union Armado</figcaption>
    </figure>
    <figure markdown="span">
      ![Sterkste](../animations/gasha-gasha-gasha-s1-sterkeste-f5-700.webp){ loading=lazy }
      <figcaption>Sterkste</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Desmontar { #desmontar }

![](../abilities/desmontar.png){ .ability-icon } *Active*

Breaks the crafted block or the dropped item the user is looking at into half the ingredients of its recipe (all of them once the fruit is awakened), rounded down. A damaged item gives fewer ingredients.

A thing that can be made in more than one way does not come apart.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |
| Range | 5 blocks (line) |
| Given Back | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |
| Range | <span class="awk-v">10 blocks (line)</span> |
| Given Back | <span class="awk-v">100 %</span> |

- A crafting table taken apart gives its 4 planks, not 2.

</div>

## Taller { #taller }

![](../abilities/taller.png){ .ability-icon } *Active*

Opens a crafting table anywhere.

If used while crouching, repairs the item in the user's hand with its material from the inventory, with no anvil or experience needed.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |
| Repair a Unit | 25 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |
| Repair a Unit | <span class="awk-v">50 %</span> |

</div>

- Each unit of material used gives back that share of the item's full durability, rounded up.

## Muralla { #muralla }

![](../abilities/muralla.png){ .ability-icon } *Active*

![Muralla](../objects/muralla.png){ .form-picture }

The user creates a big wall where they are looking, made from the ground blocks, which sends the enemies near it flying. The wall stops enemies and projectiles and disappears after 10 seconds (bigger and for 20 seconds once the fruit is awakened). Using the ability again brings the wall down.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Hold | 10 s |
| Range | 8 blocks (line) |
| Wall Width | 11 blocks |
| Wall Height | 6 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Hold | <span class="awk-v">20 s</span> |
| Range | 8 blocks (line) |
| Wall Width | <span class="awk-v">17 blocks</span> |
| Wall Height | <span class="awk-v">9 blocks</span> |

</div>

- The size and the time are set each time a wall rises: a wall raised once the fruit is no longer awakened is back to 11 × 6 blocks for 10 s.

## Cañón Armado { #canon-armado }

![](../abilities/canon-armado.png){ .ability-icon } *Active*

![Cañón Armado](../forms/canon-armado.png){ .form-picture }

Transforms the user's arm into a cannon. While active, holding right click with an empty hand shoots the first ammo found in the inventory (TNT, gunpowder, bullets, cannon balls or arrows).

Use the ability again to remove the cannon.

Making the cannon takes metal blocks near the user, or 2 iron ingots from the inventory.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Projectile |
| Cooldown | 2 s |
| Reload | 1 s |
| Shell Reload | 2 s |
| TNT Shell Damage | 20 |
| Gunpowder Shell Damage | 12 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Projectile |
| Cooldown | 2 s |
| Reload | <span class="awk-v">0.5 s</span> |
| Shell Reload | <span class="awk-v">1 s</span> |
| TNT Shell Damage | <span class="awk-v">20 (+10)</span> |
| Gunpowder Shell Damage | <span class="awk-v">12 (+6)</span> |
| Parts | <span class="awk-v">Free</span> |

</div>

- Reload is the wait after a bullet, a cannon ball or an arrow; Shell Reload the wait after a TNT or gunpowder shell.

## Torreta { #torreta }

![](../abilities/torreta.png){ .ability-icon } *Active*

![Torreta](../objects/torreta.png){ .form-picture }

Creates a turret where the user is looking and loads it with up to 32 bullets from the inventory. The turret shoots the closest enemy every second, for 1 minute or until it has no more bullets or is destroyed.

The unused bullets are given back to the user. Only one turret can be active, two once the fruit is awakened.

Building the turret takes metal blocks near the user, or 4 iron ingots and 2 gunpowder from the inventory.

It leaves animals, villagers, golems and the creatures that only fight back alone, except one that attacks the user or the turret, or the last one the user struck, by hand or with a technique.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Range | 8 blocks (line) |
| Hold | 60 s |
| Turrets | 1 |

- The turret has 40 health.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Range | 8 blocks (line) |
| Hold | <span class="awk-v">120 s</span> |
| Turrets | <span class="awk-v">2</span> |
| Parts | <span class="awk-v">Free</span> |

- Each turret has 60 health and stands for 2 minutes. Its bullets deal the same damage as before.
- With two turrets up, a new one takes the oldest down. Once the fruit is no longer awakened, the next turret leaves only itself.

</div>

## Soldado { #soldado }

![](../abilities/soldado.png){ .ability-icon } *Active*

![Soldado](../objects/soldado.png){ .form-picture }

Creates a soldier made of scrap in front of the user, which follows them and attacks their enemies for 90 seconds. A broken soldier comes back after 10 seconds as long as the ability is active.

Only one soldier can be active, three once the fruit is awakened.

Building the soldier takes metal blocks near the user, or 6 iron ingots and 2 copper ingots from the inventory, also each time it comes back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 60 s |
| Hold | 90 s |
| Soldiers | 1 |

- The soldier has 60 health.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 60 s |
| Hold | 90 s |
| Soldiers | <span class="awk-v">3</span> |
| Parts | <span class="awk-v">Free</span> |

- Each soldier has 90 health. Their blows deal the same damage as before.

</div>

## Unión Armado { #union-armado }

![](../abilities/union-armado.png){ .ability-icon } *Active · Transformation*

![Unión Armado](../forms/union-armado.png){ .form-picture }

The user creates a giant mech around them, increasing the damage and the range of their punches and their armor, but making them slower.

The size can be changed before using it. The colossus looks like the ground it was made on, lasts less and has a longer cooldown.

Building the mech takes metal blocks near the user, or 8 iron ingots and 2 copper ingots from the inventory.

The colossus walks through leaves and bamboo without breaking them, and vines, cobwebs and bushes do not hold it. It wades on the bottom of water that leaves its eyes above it, and climbs steps up to a third of its height without jumping, the step height below included.

<div class="awk-n" markdown>

**Unión Armado**

| Stat | Value |
|---|---|
| Cooldown | 6–30 s |
| Hold | 60 s |
| Size | x3 |
| Fist Damage | +10 |
| Armor | +8 |

**Unión Armado: Coloso**

| Stat | Value |
|---|---|
| Cooldown | 18–90 s |
| Hold | 30 s |
| Size | x8 |
| Fist Damage | +22 |
| Armor | +14 |
| Colossus Extra Reach | +4 |
| Colossus Extra Step Height | +2.1 |
| Colossus Extra Knockback Resistance | +0.5 |
| Colossus Extra Fall Resistance | +14 |
| Colossus Attack Speed | <span class="stat-malus">-18 %</span> |
| Colossus Walk Speed | <span class="stat-malus">-20 %</span> |

</div>

<div class="awk-a" markdown>

Parts: <span class="awk-v">Free</span>

**Unión Armado**

| Stat | Value |
|---|---|
| Cooldown | 6–30 s |
| Hold | <span class="awk-v">120 s</span> |
| Size | x3 |
| Fist Damage | <span class="awk-v">+15</span> |
| Armor | +8 |

**Unión Armado: Coloso**

| Stat | Value |
|---|---|
| Cooldown | 18–90 s |
| Hold | <span class="awk-v">60 s</span> |
| Size | x8 |
| Fist Damage | <span class="awk-v">+33</span> |
| Armor | +14 |
| Colossus Extra Reach | +4 |
| Colossus Extra Step Height | +2.1 |
| Colossus Extra Knockback Resistance | +0.5 |
| Colossus Extra Fall Resistance | +14 |
| Colossus Attack Speed | <span class="stat-malus">-18 %</span> |
| Colossus Walk Speed | <span class="stat-malus">-20 %</span> |

- Each size lasts twice as long and its fists strike half again as hard; the armor stays the same. The hold and the fists are set as the mech is built: an awakening lost meanwhile does not change them.

</div>

- The cooldown goes with the time spent in the form: the share of its hold used, a fifth of the full cooldown at least.
- The mech of size x3 and [Blindado](#blindado) put each other away. The colossus holds together with Blindado: see [Blindado](#blindado).

**Stats while active**

| Stat | Value |
|---|---|
| Knockback Resistance | +0.5 |
| Block Reach | +2 |
| Entity Reach | +2 |
| Fall Resistance | +6 |
| Attack Speed | <span class="stat-malus">x0.85</span> |
| Armor | +8 |
| Punch Damage | +10 |
| Step Height | +1 |

## Ultimate Faust { #ultimate-faust }

![](../abilities/ultimate-faust.png){ .ability-icon } *Active*

While in the colossus form, the user pulls back their fist and then smashes it where they are looking, damaging all enemies around the impact and sending them flying.

Deals more damage while Busoshoku Haki is active.

Needs Armament Haki mastery

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 40 s |
| Haki Cost | 400 |
| Charge | 2 s |
| Range | 20 blocks (line) |
| Range | 6 blocks (area) |
| Damage | 80 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | <span class="awk-v">30 s</span> |
| Haki Cost | 400 |
| Charge | 2 s |
| Range | 20 blocks (line) |
| Range | <span class="awk-v">9 blocks (area)</span> |
| Damage | <span class="awk-v">80 (+40)</span> |

</div>

## Blindado { #blindado }

![](../abilities/blindado.png){ .ability-icon } *Active · Transformation*

![Blindado](../forms/blindado.png){ .form-picture }

The user's arms get bigger with scrap and Busoshoku Haki, increasing their punch damage, armor and speed.

Growing the arms takes metal blocks near the user, or 3 iron ingots from the inventory.

It can also harden the whole Unión Armado colossus.

Needs Armament Haki mastery

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Haki Cost | 20 per second |
| Cooldown | 60 s |
| Hold | 40 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Haki Cost | <span class="awk-v">10 per second</span> |
| Cooldown | 60 s |
| Hold | <span class="awk-v">80 s</span> |
| Awakened Punch Damage | <span class="awk-v">+18</span> |
| Parts | <span class="awk-v">Free</span> |

- The fists get +18 in place of the +12 below; the armor and the speed stay the same. The hold and the fists are set as the arms grow.

</div>

**Stats while active**

| Stat | Value |
|---|---|
| Armor | +8 |
| Punch Damage | +12 |
| Speed | x1.2 |

- With the Unión Armado colossus, Blindado holds together, used before the colossus or inside it. Its fists, armor and speed are added to the colossus's (+34 fists and +22 armor together, not awakened), and the colossus takes the blue of Busoshoku Haki in place of the ground's look.
- Letting Blindado go leaves the colossus as it was. The colossus coming apart leaves Blindado on, with its arms back on the user.
- The mech of size x3 does not hold with it: building the mech puts Blindado away, and Blindado puts the mech away.

## Det Sterkeste Strike { #det-sterkeste-strike }

![](../abilities/det-sterkeste-strike.png){ .ability-icon } *Active*

The user launches 8 fast punches in 2 seconds hitting all enemies in front of them, the last punch sends them flying.

Requires Blindado to be active.

Needs Armament Haki mastery

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | 20 s |
| Haki Cost | 200 |
| Range | 4 blocks (cone) |
| Damage | 80 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Hardening |
| Cooldown | <span class="awk-v">15 s</span> |
| Haki Cost | 200 |
| Range | <span class="awk-v">6 blocks (cone)</span> |
| Damage | <span class="awk-v">80 (+40)</span> |

</div>

- Used from inside the Unión Armado colossus (with Blindado on in it), its reach grows with the colossus's size.

## Scrap Parts { #gasha-parts }

![](../abilities/gasha-parts.png){ .ability-icon } *Passive*

Shows the iron ingots, copper ingots and gunpowder the user carries, in green when there are enough metal blocks around them to build for free.

Soldado costs 6 iron and 2 copper, Torreta 4 iron and 2 gunpowder, Cañón Armado 2 iron, Blindado 3 iron, and Unión Armado (the mech or the colossus) 8 iron and 2 copper. Muralla is free.

<div class="awk-a" markdown>

<span class="awk-v">Awakened, every construction is free.</span>

- The gauge reads "Free", in gold: no metal blocks and no ingots are needed anywhere.

</div>

<div class="awk-only" markdown>

## Desmontaje Total { #desmontaje-total }

![](../abilities/desmontaje-total.png){ .ability-icon } *Active · Awakening*

Awakened. A wave around the user takes apart the weapons and armor of nearby enemies for a few seconds, then gives them back. The pieces fuse into a cage around the strongest enemy.

| Stat | Value |
|---|---|
| Damage type | Blunt |
| Haki | Special |
| Cooldown | 120 s |
| Charge | 1 s |
| Range | 24 blocks (area) |
| Damage | 6 |
| Equipment Away For | 10 s |

- After the 1 s cast, the wave reaches 24 blocks out from the side of the user's body, and 12 blocks up and down. It hits every enemy there once, whether it has gear to take or not.
- It takes what each enemy holds in both hands and the four armor pieces it wears, for 10 s; a boss (the Ender Dragon, the Wither, and the base mod's bosses such as Morgan, Buggy, Kuro, Don Krieg, Arlong or Mr. 0) gets them back after 5 s. Never taken: a piece with the Curse of Binding, a weapon an ability made, an elytra while its wearer is gliding.
- The pieces are never lost: they come back at their time, at the owner's death before anything drops (the game's own rules then apply), when a player leaves the game, and after a save or a server restart. A player sees "Equipment taken apart: back in … s".
- An item put in an emptied slot meanwhile goes to the player's inventory when the piece comes back (an NPC drops it). With a full inventory, the piece waits until there is room ("make room in your inventory to get it back").
- The cage: around the enemy with the most max health among those that lost a piece (never a boss, never a body wider than 5 blocks), a box of iron blocks, iron bars, iron trapdoors and chains, with a floor of iron where it would stand on nothing. It stands 10 s, and breaking one of its blocks brings it all down, dropping nothing. It is built only where the blocks are free, and not at all in a protected area or with the ability griefing rule off. No enemy lost a piece: no cage.
- Players in creative or spectator mode are left alone, and so are the user's allies.
- A cast cut short gives a share of the cooldown. A bigger body sends the wave further, up to 48 blocks.
- NPCs never use it.

</div>
