---
tags:
  - tontatta
  - dwarf
  - small
---

# Tontatta

![](icons/tontatta.png){ .mod-icon }

*Tiny folk with a big furry tail, not much taller than a hand: they hit as hard as a man and go under everything.*

| | |
|---|---|
| **Size** | 0.25: about 0.45 blocks high and 0.15 wide, no slider |
| **Passives** | Tontatta Strength, and Tontatta Lance to buy in the tree |
| **Techniques** | 9 |
| **In the abilities menu** | ![](icons/tontatta-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Tontatta do not count as humans |

A Tontatta is the player's own body at a quarter of the size, with a bushy tail and a nose drawn over their skin: the tail takes the colour of the player's hair, and its shape and the nose are picked from the player's identity and the world, so they never change in that world. Since 1.0.0 there are **seven tails** (a ball, a cloud of three, a ball whose tip curls up, and the new two balls side by side, a snowman, a plume up the back, a bunch of five) and **seven noses**, each as likely (Leo's pointed one, none as Gancho, Rampo's long one, Nubon's round one, Bomba's big one, Daikon's drop, Chao's turned-up one; before, one Tontatta in two had the pointed nose and the others none). With the new shapes, most Tontatta got another tail or nose, once. Everything else is what [AkumaLib](../../akumalib/index.md)'s size system gives a body this small: a short reach, and a body that goes where a man cannot.

**Under a Devil Fruit form** (*since 1.1.0, on Minecraft 1.21.1*): the tail and the nose stay under a hybrid that is a man with additions (the base mod's Hana Wings, Hana Calendula, Kame Walk, Punk Corna Dio) and under a size form, unless the form's own model takes that spot (a muzzle or a beak for the nose, a tail of its own). More: [Under a Devil Fruit form](race-and-style.md#forms).

<!-- models -->
<div class="mob-gallery" markdown>

<figure markdown>
![A Tontatta on Steve's skin: a ball of a tail](models/tontatta.png)
<figcaption>a ball of a tail</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin: a cloud of three](models/tontatta-t2.png)
<figcaption>a cloud of three</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin: a ball that curls up](models/tontatta-t3.png)
<figcaption>a ball that curls up</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin: two balls side by side](models/tontatta-t4.png)
<figcaption>two balls side by side</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin: a snowman](models/tontatta-t5.png)
<figcaption>a snowman</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin: a plume up the back](models/tontatta-t6.png)
<figcaption>a plume up the back</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin: a bunch of five](models/tontatta-t7.png)
<figcaption>a bunch of five</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin, with a ball of a tail: Leo's pointed nose](models/tontatta-n1.png)
<figcaption>Leo's pointed nose</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin, with a ball of a tail: Rampo's long nose](models/tontatta-n3.png)
<figcaption>Rampo's long nose</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin, with a ball of a tail: Nubon's round nose](models/tontatta-n4.png)
<figcaption>Nubon's round nose</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin, with a ball of a tail: Bomba's big nose](models/tontatta-n5.png)
<figcaption>Bomba's big nose</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin, with a ball of a tail: Daikon's drop](models/tontatta-n6.png)
<figcaption>Daikon's drop</figcaption>
</figure>

<figure markdown>
![A Tontatta on Steve's skin, with a ball of a tail: Chao's turned-up nose](models/tontatta-n7.png)
<figcaption>Chao's turned-up nose</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons pick the tail, in the colour of the skin's hair, and the nose; all from the player's identity. The pictures show the seven tails with no nose, then the six noses with a ball of a tail.

<div class="model-viewer" data-models="../models/" data-ids="tontatta"></div>
<!-- /models -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Tontatta beside a villager, in game](ingame/body-tontatta.webp){ loading=lazy }
      <figcaption>Tontatta</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Tontatta race](ingame/book-tontatta.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Tontatta](ingame/sheet-tontatta.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## Tontatta Strength { #tontatta-strength }

![](abilities/tontatta-strength.png){ .ability-icon } *Passive, Tontatta*

The user is tiny, but their blows push as hard as a man's, and they reach blocks further than their size. They are a little quicker than a man, in the air too, jump up to three blocks higher the longer the jump is held, and fall from higher unhurt.

| Stat | Value |
|---|---|
| Block reach | 3 blocks |
| Speed | +15 % |
| Jump | up to 4.25 blocks with the key held, lower when let go sooner, a man's 1.25 for a tap; a sprint jump pushes forward as a man's |
| Fall without harm | 6 blocks |
| Fall damage past that | a quarter of a man's a block: about 46 blocks kill a Tontatta, not 23 |

A body this small would push almost nothing: Tontatta Strength takes the size's loss of knockback back out of the user's blows. Their damage and the speed of their swing already are a man's. They keep their short reach to hit.

Since 0.4.0 a jump no longer slows a Tontatta: they keep their extra speed in the air. And **they fly as high as a man**: Moku and the other flights of the base mod and the addons once climbed only to about 15 blocks over the ground for so small a body; they now climb to a man's ceiling, at a man's speed ([AkumaLib](../../akumalib/index.md) 6.5.0).

## Techniques

In the abilities tree, a branch only Tontatta see: Tonta Uppercut first, then Tonta Barrage and Underfoot Dash, then Ant Burden, Tail Hammer and Tonta Whirl, then Head Climb, Tontatta Swing (after Ant Burden) and Weapon Snatch (after Tonta Whirl), then the passive Tontatta Lance (after Head Climb). Since 1.0.0 every technique has its own icon and pose (a run bent low, a cartwheel round the enemy, a spin and a fall tail first, a climb...), and Tontatta NPCs use them in a fight.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart). The figures are those of a Tontatta at their own size 0.25, ranges and cooldowns included: their reach is half a man's, and their cooldowns shorter than a man's. Cooldowns and times are in seconds. Sizes: [Your size](index.md#your-size).

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/tonta-uppercut.png){ .fruit-icon } [Tonta Uppercut](#tonta-uppercut) | 500 Doriki, 2 martial arts points | |
| ![](abilities/tonta-barrage.png){ .fruit-icon } [Tonta Barrage](#tonta-barrage) | 2,000 Doriki, 3 martial arts points | Tonta Uppercut |
| ![](abilities/underfoot-dash.png){ .fruit-icon } [Underfoot Dash](#underfoot-dash) | 1,000 Doriki, 2 martial arts points | Tonta Uppercut |
| ![](abilities/ant-burden.png){ .fruit-icon } [Ant Burden](#ant-burden) | 3,000 Doriki, 5 martial arts points | Tonta Barrage |
| ![](abilities/tail-hammer.png){ .fruit-icon } [Tail Hammer](#tail-hammer) | 3,000 Doriki, 5 martial arts points | Tonta Uppercut and Underfoot Dash |
| ![](abilities/tonta-whirl.png){ .fruit-icon } [Tonta Whirl](#tonta-whirl) | 2,000 Doriki, 3 martial arts points | Underfoot Dash |
| ![](abilities/head-climb.png){ .fruit-icon } [Head Climb](#head-climb) | 5,000 Doriki, 8 martial arts points | Tail Hammer |
| ![](abilities/tontatta-swing.png){ .fruit-icon } [Tontatta Swing](#tontatta-swing) | 4,000 Doriki, 6 martial arts points | Ant Burden |
| ![](abilities/weapon-snatch.png){ .fruit-icon } [Weapon Snatch](#weapon-snatch) | 3,000 Doriki, 5 martial arts points | Tonta Whirl |
| ![](abilities/tontatta-lance.png){ .fruit-icon } [Tontatta Lance](#tontatta-lance), a passive | 2,500 Doriki, 4 martial arts points | Head Climb |

### Tonta Uppercut { #tonta-uppercut }

![](abilities/tonta-uppercut.png){ .ability-icon } *Active, Tontatta*

A blow from below that throws the nearest enemy up, however much bigger. A man goes about 5 blocks up, a giant of size 4 about 2.5: the sturdier the body, the lower it flies. With nobody in reach it does not go.

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 10 |
| Range | about 1.5 blocks (line) |

### Tonta Barrage { #tonta-barrage }

![](abilities/tonta-barrage.png){ .ability-icon } *Active, Tontatta*

A flurry of very fast blows on the nearest enemy in front: 12 blows in 1.2 s. A blow does not push, so the series stays on its target. If nobody is left in reach, the series ends.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Blows | 12, one every 0.1 s |
| Damage | 1.25 a blow, 15 in all |
| Range | about 1.5 blocks (line) |

### Underfoot Dash { #underfoot-dash }

![](abilities/underfoot-dash.png){ .ability-icon } *Active, Tontatta*

A lightning run straight ahead, between the legs and under the bodies on the way. Each body passed is hit once and stumbles for a second. It does not push: the run goes on under it. A wall stops the run.

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Damage | 5, to each body passed |
| Distance | 6 blocks, in 0.3 s |
| Stumble | Slowness II for 1 s |

### Tail Hammer { #tail-hammer }

![](abilities/tail-hammer.png){ .ability-icon } *Active, Tontatta*

The user jumps high over the enemy in sight and comes down on them tail first. Only that enemy is hit, and no block breaks. It needs the ground under the user's feet, and with nobody in sight it does not go. In the air it is refused with "You must be on the ground to use this ability." (on Minecraft 1.21.1, since 1.1.0, the message every mod shares; "You need solid ground for that" on 1.20.1). A body that has moved away is missed: only the wait is paid.

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 14 |
| Range | about 16 blocks (line to the target): the aim is a man's, not shortened for so small a body |
| Flight | up to 4 s |

### Head Climb { #head-climb }

![](abilities/head-climb.png){ .ability-icon } *Active, Tontatta*

The small against the big: the user goes up the body of an enemy in 0.75 s, hits it at the head, slows it and jumps off. No fall hurts. It works only on a body at least 1.5 times the user's height: on anything smaller it is refused with a message, and no real wait follows.

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Damage | 18 |
| Range | about 1.5 blocks (line) |
| Climb | 0.75 s |
| Slowed | Slowness III for 1 s |

The climb ends early if the enemy dies, changes level, or is moved too far in one tick to be a walk (a teleport).

### Ant Burden { #ant-burden }

![](abilities/ant-burden.png){ .ability-icon } *Active, Tontatta*

The user lifts the nearest enemy over their head, even one much bigger, and throws it ahead. It is hurt where it lands.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 8, on landing |
| Range | about 1.5 blocks (line) |

### Tonta Whirl { #tonta-whirl }

![](abilities/tonta-whirl.png){ .ability-icon } *Active, Tontatta*

The user runs twice round the nearest enemy in 1 s, so fast they hit it 4 times, and leave it dizzy and blind.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 4 blows of 1 |
| Range | about 2 blocks (line) |
| Nausea and blindness | 3 s |

### Tontatta Swing { #tontatta-swing }

![](abilities/tontatta-swing.png){ .ability-icon } *Active, Tontatta, since 1.0.0*

After Chao. The user grabs the nearest enemy ahead, even a body much bigger, swings it round twice in a second at arm's length, and throws it ahead. Every other enemy the swung body passes is struck once. The thrown body flies as Ant Burden's does (the sturdier, the shorter) and is hurt where it lands, or after 2 seconds of flight at most. With nobody in reach it does not go (a 0.5 s wait).

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 8 where it lands; 6 to each other enemy the swung body passes |
| Range | about 1.5 blocks (line); the swung body strikes about 1 block round it |
| Swing | 2 turns in 1 s |

### Weapon Snatch { #weapon-snatch }

![](abilities/weapon-snatch.png){ .ability-icon } *Active, Tontatta, since 1.0.0*

The Tontatta take Usopp's things. The user flashes to the front of the enemy they look at and knocks what it holds in its main hand out of it: the item falls 2 blocks behind the enemy, and anyone may pick it up 2 seconds later; it never goes into the user's pack. Players and NPCs alike.

- It works only on an enemy not too much stronger: the user's Doriki must be **at least 75 %** of the target's (a body with no Doriki counts 0). Against a stronger one the dash still goes, nothing falls ("This enemy is too strong to be disarmed"), and the full cooldown follows.
- An enemy with an empty hand: "This enemy holds nothing", a 0.5 s wait.
- No dash into a wall: then nothing happens, a 0.5 s wait.
- Where the place behind the enemy is unsafe (a wall between, no room, no ground within 3 blocks under it, or lava), the item falls at the enemy's feet.

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Range | 6 blocks (line), a man's: the aim is not shortened for so small a body |
| Needs | the user's Doriki at least 75 % of the target's |
| Item | 2 blocks behind the target, picked up after 2 s |

### Tontatta Lance { #tontatta-lance }

![](abilities/tontatta-lance.png){ .ability-icon } *Passive, Tontatta, since 1.0.0, bought in the tree*

The Tontatta warriors' spears: once bought, the user's blows and every Tontatta technique that deals damage hit harder with a polearm or a trident in the main hand. Nothing until it is bought.

| Stat | Value |
|---|---|
| Damage with a polearm | +20 % (x1.2) |

- **Polearms** are the base mod's `mineminenomi:polearms` item tag as it stands (the spear, the pipe, Nonosama's trident and staff, the Clima-Tacts and the named polearms), and any trident (`forge:tools/tridents`, the game's trident).
- It counts on a hand blow and on Tonta Uppercut, Tonta Barrage, Underfoot Dash, Ant Burden, Tail Hammer, Tonta Whirl, Head Climb and Tontatta Swing.

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Ant Burden](animations/tontatta-ant-burden.webp){ loading=lazy }
      <figcaption>Ant Burden</figcaption>
    </figure>
    <figure markdown="span">
      ![Tonta Barrage](animations/tontatta-tonta-barrage.webp){ loading=lazy }
      <figcaption>Tonta Barrage</figcaption>
    </figure>
    <figure markdown="span">
      ![Tonta Uppercut](animations/tontatta-tonta-uppercut.webp){ loading=lazy }
      <figcaption>Tonta Uppercut</figcaption>
    </figure>
    <figure markdown="span">
      ![Weapon Snatch](animations/tontatta-weapon-snatch.webp){ loading=lazy }
      <figcaption>Weapon Snatch</figcaption>
    </figure>
    </div>
<!-- /animations -->

## What follows the size

- **Reach and moves** of every technique are half a man's at size 0.25 (the dash covers 6 blocks, the swing strikes 1 block round the body swung). The aim of Tail Hammer and Weapon Snatch, which take the enemy in sight, is a man's: 16 and 6 blocks.
- **Cooldowns** are about three quarters of a man's (x0.74).
- **Damage** is a man's: a body under size 1 loses none.
- **Tonta Uppercut** lifts a body by what it holds firm: the heavier it stands, the lower it flies.
- **Head Climb** works only on a body at least 1.5 times the user's height.
- In a bigger form (a Devil Fruit's), the techniques grow with the form.

See [Race size and slider](../../akumalib/utilities/races.md#size) and [Abilities that follow the size](../../akumalib/size/index.md).
