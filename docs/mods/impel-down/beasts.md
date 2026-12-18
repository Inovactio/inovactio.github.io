---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - beasts
  - mobs
  - blugori
  - venomous spider
  - basilisk
  - manticore
  - puzzle scorpion
  - sphinx
  - demon guards
  - minotaurus
  - minokoala
  - minozebra
  - minorhinoceros
  - white wolf
  - wolf unit
  - centipede
---

# The beasts

The prison keeps beasts as guards. They hunt intruders and freed prisoners near their post, never the jailers nor the prisoners shut in their cells.

!!! note "AkumaLib's creatures since 1.0.0"
    The Sphinx, the Basilisk, the Manticores, the venomous spiders, the puzzle scorpions and the white wolves are now **[AkumaLib](../../akumalib/index.md)'s creatures**, with their spawn eggs (in AkumaLib's Spawn Eggs tab). In Impel Down they take the jailers' side, with the tower's numbers below, as before; set down elsewhere, they are wild, with their own numbers. Those already in a world from 0.2.0, and their eggs in your inventories, are kept. **The four demon guards and the prison's Blugori stay Impel Down's.**

| Beast | Level | What it is |
|---|---|---|
| **Blugori** | 1 and 2 | the base mod's blue gorilla, on the jailers' side |
| **Venomous Spider** | 1 | a poisonous spider of the blade forest |
| **Basilisk** | 2 | a great serpent with a rooster's front, one per tower |
| **Manticore** | 2 | a lion with a man's face, in packs, and it talks |
| **Puzzle Scorpion** | 2 | scorpions in swarms |
| **Sphinx** | 2 | the boss of level 2, before the great door |
| **Minotaurus**, **Minorhinoceros**, **Minokoala**, **Minozebra** | 4 | the four demon guards |
| **White Wolf** | 5 | the Wolf Unit, in packs, in the fir forest |

Turn a beast round (drag), zoom (scroll or pinch), and pick another with the buttons:

<div class="model-viewer" data-models="../models/" data-ids="blugori venomous-spider basilisk manticore puzzle-scorpion sphinx minotaurus minorhinoceros minokoala minozebra white-wolf"></div>

## What every beast does

- It hunts **only within reach of its post**, and heals slowly when it has nobody to fight.
- A foe it sees but cannot reach (beyond its post's reach, or with no way to him) gets a **Beast Roar**: a wave of sound that hits from afar, every five seconds.
- It leaps at a foe standing above its way.

Their strength follows the level, as the jailers' does: the smaller beasts have the numbers of [a jailer](staff.md#jailers-riflemen-and-hooded-guards) of a given level (Doriki drawn in its range, health = Doriki / 40), the great ones a row of their own in the [configuration](configuration.md#tower) (`beasts`, `bosses`). The blow is the whole hit of a plain strike; each move below says how it compares.

| Beast | Numbers of | Doriki | Health | Blow | Armour |
|---|---|---|---|---|---|
| Venomous Spider | a level 1 jailer | 1,000 – 2,100 | 25 – 52 | 2 | 0 |
| Manticore | a level 2 hooded guard (+30 % Doriki) | 2,340 – 4,160 | 58 – 104 | 3.5 | 1 |
| Puzzle Scorpion | a level 2 jailer | 1,800 – 3,200 | 45 – 80 | 3.5 | 1 |
| White Wolf | a level 4 jailer | 3,800 – 5,400 | 95 – 135 | 6 | 3 |
| Basilisk | level 2's great beast | 8,800 | 220 | 16 | 10 |
| Sphinx | level 2's boss | 24,000 | 600 | 14 | 14 |
| each demon guard | level 4's great beast | 9,800 | 245 | 10 | 14 |

They drop nothing but the Blugori, and the demon guards, who drop [the cell key](keys.md#cell-keys) of level 4 one time in fifty (2 %), as a jailer does.

Since 0.2.0 every beast and demon guard has a **new, simpler look**: big blocks like vanilla's mobs, the roundness and patterns painted on. Their moves and sizes are the same; the venomous spider now has vanilla's spider shape, with the mod's own skin.

## The Blugori

<figure markdown>
![A Blugori](mobs/blugori.png)
<figcaption>Blugori</figcaption>
</figure>

The base mod's blue gorilla with its axe and its moves, here on the jailers' side, with a hooded guard's strength. **One on each side** of level 1's cloister, **six** on level 2 in place of most jailers. It drops the base mod's Blugori loot.

## The venomous spiders

<figure markdown>
![A venomous spider](mobs/venomous-spider.png)
<figcaption>Venomous Spider</figcaption>
</figure>

In the blade forest of level 1, one at each post. **Venomous Spider Bite** poisons for 7 seconds; **Venomous Spider Leap** jumps on a foe 3 to 6 blocks away, hits harder and poisons too.

[![A venomous spider at its post in the blade forest of level 1](places/level-1-venomous-spider.webp)](places/level-1-venomous-spider.webp){ target="_blank" title="Open the picture full size" }

## The Basilisk

<figure markdown>
![The Basilisk](mobs/basilisk.png)
<figcaption>Basilisk</figcaption>
</figure>

One per tower, coiled at its post in the maze of level 2: a rooster's front and a green lizard's head on a snake **about 20 blocks long**, the front standing 6 blocks high. **8,800 Doriki, 220 health, armour 10.** It broods until it sees an intruder or is hit, then stands.

- **Basilisk Bite**, every second and a half.
- **Basilisk Tail Whip** hits those beside or behind it, within 8 blocks.
- **Basilisk Cry** slows everyone within 10 blocks for 4 seconds, once each chase.

A boss bar shows while it fights.

[![The Basilisk at its post in the maze of level 2](places/level-2-basilisk.webp)](places/level-2-basilisk.webp){ target="_blank" title="Open the picture full size" }

## The Manticores

<figure markdown>
![A Manticore](mobs/manticore.png)
<figcaption>Manticore</figcaption>
</figure>

**Packs of three** in the corridors of level 2: a lion with a man's face, each with one of four faces. When one finds a foe, the pack around joins in. **Manticore Claw** at close range, **Manticore Pounce** on a foe 4 to 10 blocks away.

**It talks**: when it spots a foe, and now and then while it sits near a player, it rears up and says something over its head — *"Pants! Pants!"*, *"My bounty was 30 million!"*, sixteen lines in all.

[![A Manticore of a pack on level 2](places/level-2-manticore.webp)](places/level-2-manticore.webp){ target="_blank" title="Open the picture full size" }

## The puzzle scorpions

<figure markdown>
![A puzzle scorpion](mobs/puzzle-scorpion.png)
<figcaption>Puzzle Scorpion</figcaption>
</figure>

**Swarms of three** in the maze of level 2.

- **Puzzle Scorpion Pinch**, on a foe within 2.5 blocks: both pincers snap shut before it, its blow (3.5), every second.
- **Puzzle Scorpion Sting**, on a foe within 2.5 blocks: the tail whips over its head, 1.25 times its blow (about 4.4), and **Poison II for 8 seconds**, every 4 seconds.

[![A swarm of puzzle scorpions in the maze of level 2](places/level-2-puzzle-scorpions.webp)](places/level-2-puzzle-scorpions.webp){ target="_blank" title="Open the picture full size" }

### The centipede { #the-centipede }

Since 0.2.0, **two or three scorpions after the same foe join into a centipede**, nose to tail, behind the one nearest to that foe, the head, when they are within 10 blocks of it. The others walk to their places on the head's path and keep there; each keeps its own health and can be struck on its own.

- **The head** pincers, and runs **1.3 times as fast** as a scorpion.
- **The last** stings over the body, onto the ground before the head.
- **The middle one** kicks with its legs: **Puzzle Scorpion Legs**, half its blow (1.75) to whoever stands within 1.8 blocks of it, every 2 seconds.
- Kill a segment and it drops off: the centipede goes on shorter (the head killed, the next one leads; one left alone is a scorpion again).
- With **no foe for 10 seconds**, the centipede breaks back into scorpions, which walk home.

It drops nothing.

## The Sphinx

<figure markdown>
![The Sphinx](mobs/sphinx.png)
<figcaption>Sphinx</figcaption>
</figure>

The boss of level 2, lying in **its hall before the great door** to the stairs down: a slate lion with mauve wings and a man's grey face, **about 11 blocks tall** standing. **24,000 Doriki, 600 health, armour 14**, and nothing pushes it back. **Hits on its head do half as much again.**

- It lies down until an intruder comes into its hall, and lies down again after 30 seconds with nobody to fight.
- **Sphinx Claw**, every second and a half; **Sphinx Charge** on a foe 8 to 20 blocks away; **Sphinx Slam**, more often below half its health.
- **The third slam on the same spot breaks through the floor** — down to level 3.
- It mutters noodle names over its head (*"Raaamen..."*, *"Udooon..."*), and thanks you for the meal when it kills you.

A boss bar shows to those in its hall.

## The demon guards

<div class="mob-gallery" markdown>

<figure markdown>
![Minotaurus](mobs/minotaurus.png)
<figcaption>Minotaurus</figcaption>
</figure>

<figure markdown>
![Minorhinoceros](mobs/minorhinoceros.png)
<figcaption>Minorhinoceros</figcaption>
</figure>

<figure markdown>
![Minokoala](mobs/minokoala.png)
<figcaption>Minokoala</figcaption>
</figure>

<figure markdown>
![Minozebra](mobs/minozebra.png)
<figcaption>Minozebra</figcaption>
</figure>

</div>

The four jailer beasts of level 4, **one of each per tower**, about 5 blocks tall, spread over the level: **the Minotaurus** in the demon guards' hall by the stairs down to level 5, **the Minorhinoceros** at the west end of the kitchens (since 1.0.0; a tower from 0.2.0 moves him there at its next mending), **the Minokoala** on the woodyard, **the Minozebra** in the warden's office. **9,800 Doriki, 245 health, armour 14**, a blow of 10, hard to push back. Each fights near its place and walks back to it after ten seconds with nobody to fight. A boss bar shows while one fights.

| Demon guard | Its blow | Its other move |
|---|---|---|
| **Minotaurus**, a Holstein bull | **Minotaurus Club** | **Demon Charge**: a run at a foe 6 to 14 blocks away that hits hard and throws back |
| **Minorhinoceros**, a shy teal rhino who hides his face | **Minorhinoceros Clubs**, two clubs | **Demon Charge** |
| **Minokoala**, a yellow koala who eats a leaf | **Minokoala Punch**, quick, with a knuckle-duster | — |
| **Minozebra**, a zebra | **Minozebra Mace**, the heaviest | **Minozebra Push**: a shove that throws a foe far back |

<div class="mob-gallery" markdown>

<figure markdown>
[![The Minotaurus at his place on level 4](places/level-4-minotaurus.webp)](places/level-4-minotaurus.webp){ target="_blank" title="Open the picture full size" }
<figcaption>The Minotaurus on level 4</figcaption>
</figure>

<figure markdown>
[![The Minorhinoceros on level 4](places/level-4-minorhinoceros.webp)](places/level-4-minorhinoceros.webp){ target="_blank" title="Open the picture full size" }
<figcaption>The Minorhinoceros on level 4</figcaption>
</figure>

<figure markdown>
[![The Minokoala at his place in the hall of level 4](places/level-4-minokoala.webp)](places/level-4-minokoala.webp){ target="_blank" title="Open the picture full size" }
<figcaption>The Minokoala</figcaption>
</figure>

<figure markdown>
[![The Minozebra at his place in the hall of level 4, a jailer before him](places/level-4-minozebra.webp)](places/level-4-minozebra.webp){ target="_blank" title="Open the picture full size" }
<figcaption>The Minozebra, a jailer before him</figcaption>
</figure>

</div>

## The white wolves

<figure markdown>
![A white wolf](mobs/white-wolf.png)
<figcaption>White Wolf</figcaption>
</figure>

**The Wolf Unit**: six packs of four in the snowed-in forest of level 5, each following its leader. When one finds a foe, the pack joins in. **White Wolf Bite** at close range, **White Wolf Leap** on a foe 3 to 6 blocks away.

[![A pack of white wolves in the snowed-in forest of level 5](places/level-5-white-wolves.webp)](places/level-5-white-wolves.webp){ target="_blank" title="Open the picture full size" }

## Spawn eggs

In the **Impel Down** creative tab: the four demon guards. Since 1.0.0 the eggs of the Sphinx, the Basilisk, the Manticore, the venomous spider, the puzzle scorpion and the white wolf are AkumaLib's, in its Spawn Eggs tab: a beast from them is wild, not one of the tower's. The Blugori has none of its own (the base mod's egg makes the base mod's Blugori).
