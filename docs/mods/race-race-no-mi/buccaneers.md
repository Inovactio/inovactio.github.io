---
tags:
  - buccaneer
  - buccaneers
  - bust
---

# Buccaneers

![](icons/buccaneer.png){ .mod-icon }

*Big folk, twice a man's height, with a broad chest: they stand in front of their friends and take the blows.*

| | |
|---|---|
| **Size** | 2: about 3.6 blocks high (slider 1.875 to 2.125) |
| **Busts** | Broad, Stout or Great Buccaneer, only a look |
| **Passive** | Buccaneer Blood |
| **Techniques** | 6 |
| **In the abilities menu** | ![](icons/buccaneer-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Buccaneers count as humans |

A Buccaneer is the player's own skin on a bigger body, with a broad chest: reach, blows, health, strides and techniques all grow with the size, through [AkumaLib](../../akumalib/index.md)'s size system. Armour and jackets follow the chest.

<!-- bodies -->
<div class="mob-gallery" markdown>

<figure markdown>
![A Broad Buccaneer: broad shoulders and chest over a narrower waist](models/broad-buccaneer.png)
<figcaption>Broad Buccaneer</figcaption>
</figure>

<figure markdown>
![A Stout Buccaneer: a belly and hips under a smaller chest](models/stout-buccaneer.png)
<figcaption>Stout Buccaneer</figcaption>
</figure>

<figure markdown>
![A Great Buccaneer: broad all the way down](models/great-buccaneer.png)
<figcaption>Great Buccaneer</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons switch between the three busts.

<div class="model-viewer" data-models="../models/" data-ids="buccaneers"></div>

<div class="mob-gallery small" markdown>

<figure markdown>
![The Broad Buccaneer's face in the book](icons/broad-buccaneer.png)
<figcaption>Broad, in the book</figcaption>
</figure>

<figure markdown>
![The Stout Buccaneer's face in the book](icons/stout-buccaneer.png)
<figcaption>Stout, in the book</figcaption>
</figure>

<figure markdown>
![The Great Buccaneer's face in the book](icons/great-buccaneer.png)
<figcaption>Great, in the book</figcaption>
</figure>

</div>
<!-- /bodies -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Broad Buccaneer beside a villager, in game](ingame/body-buccaneer-broad-buccaneer.webp){ loading=lazy }
      <figcaption>Broad Buccaneer</figcaption>
    </figure>
    <figure markdown="span">
      ![Great Buccaneer beside a villager, in game](ingame/body-buccaneer-great-buccaneer.webp){ loading=lazy }
      <figcaption>Great Buccaneer</figcaption>
    </figure>
    <figure markdown="span">
      ![Stout Buccaneer beside a villager, in game](ingame/body-buccaneer-stout-buccaneer.webp){ loading=lazy }
      <figcaption>Stout Buccaneer</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Buccaneer race](ingame/book-buccaneer.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Buccaneer](ingame/sheet-buccaneer.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## Three busts { #busts }

In the character creator a Buccaneer picks one of three busts. They change the look only: the same size, the same passive, the same techniques. Each has its own face in the creator's book.

| | Bust | Shape |
|---|---|---|
| ![](icons/broad-buccaneer.png){ .fruit-icon } | **Broad Buccaneer** | broad shoulders and chest over a narrower waist |
| ![](icons/stout-buccaneer.png){ .fruit-icon } | **Stout Buccaneer** | a belly and hips under a smaller chest |
| ![](icons/great-buccaneer.png){ .fruit-icon } | **Great Buccaneer** | broad all the way down |

## In a man's house

A Buccaneer is too tall for a door. **Hold sneak** to bend: they hunch to a man's height with narrow shoulders, 0.625 wide since 1.0.0 (0.98 before), and get through a 1 x 2 door and down the middle of an open door, as the Oni do. A roof too low for them keeps the hunch on. The crawl is the game's own, with the same narrow shoulders; with [Auto-Crawl](giants.md#auto-crawl) OFF in Options > Controls, a Buccaneer steps up to 1 block aside to stand or hunch rather than crawl, and crawls only while holding Sneak.

Hunched, a Buccaneer walks at half their speed, and their techniques reach and hit only as much as a man's.

## Under a Devil Fruit form { #forms }

*Since 1.1.0, on Minecraft 1.21.1.* In a hybrid that is a man with additions (wings, a flower, a shell, horns: the base mod's Hana Wings, Hana Calendula, Kame Walk, Punk Corna Dio), a Buccaneer keeps his broad chest (his bust's shape), and the form's additions sit on the real body. A size form such as Deka makes the same body bigger: a Buccaneer in Deka is a big one. A whole beast, or a hybrid that remakes the body, keeps its own model on a man's body, as on Minecraft 1.20.1, where every form gives back a man's body. More: [Under a Devil Fruit form](race-and-style.md#forms).

## Buccaneer Blood { #buccaneer-blood }

![](abilities/buccaneer-blood.png){ .ability-icon } *Passive, Buccaneers*

The user hits hard with bare hands and their body takes a lot. A blow that would kill them leaves them standing with 1 health instead; then their will needs time to come back.

| Stat | Value |
|---|---|
| Bare hand damage | +2 |
| Toughness | +2 |
| Left at 1 health | once every 5 minutes |

## Techniques

In the abilities tree, a branch only Buccaneers see: Buccaneer Charge first, then Living Wall and Crushing Hold, then Ground Breaker and Rock Hurl, then Answering Fist.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1: a Buccaneer's grow with their size. Cooldowns and times are in seconds. Sizes and slider: [Your size](index.md#your-size).

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/buccaneer-charge.png){ .fruit-icon } [Buccaneer Charge](#buccaneer-charge) | 500 Doriki, 2 martial arts points | |
| ![](abilities/living-wall.png){ .fruit-icon } [Living Wall](#living-wall) | 1,500 Doriki, 3 martial arts points | Buccaneer Charge |
| ![](abilities/crushing-hold.png){ .fruit-icon } [Crushing Hold](#crushing-hold) | 3,000 Doriki, 5 martial arts points | Buccaneer Charge |
| ![](abilities/ground-breaker.png){ .fruit-icon } [Ground Breaker](#ground-breaker) | 2,000 Doriki, 3 martial arts points | Living Wall |
| ![](abilities/rock-hurl.png){ .fruit-icon } [Rock Hurl](#rock-hurl) | 3,500 Doriki, 5 martial arts points | Crushing Hold |
| ![](abilities/answering-fist.png){ .fruit-icon } [Answering Fist](#answering-fist) | 5,000 Doriki, 8 martial arts points | Ground Breaker and Rock Hurl |

### Buccaneer Charge { #buccaneer-charge }

![](abilities/buccaneer-charge.png){ .ability-icon } *Active, Buccaneers*

The user rushes a few blocks ahead shoulder first: every enemy on the way is hit and thrown off the path. Blocks are not broken, and a wall stops the rush. Only standing up.

With the **Alt key** it is ![](abilities/buccaneer-palm.png){ .fruit-icon } the **Buccaneer Palm**: a huge open palm thrust ahead on the spot, no run needed. The enemy before it is hit and thrown far back.

| Stat | Charge | Palm |
|---|---|---|
| Cooldown | 10 s | 8 s |
| Damage | 7 | 10 |
| Range | 6 blocks (line) | in front |

### Living Wall { #living-wall }

![](abilities/living-wall.png){ .ability-icon } *Active, Buccaneers*

For a few seconds the user stands as a wall of flesh. A blow from the front at an ally behind them lands on the user instead; blows from the front hurt the user half as much and do not push them back. Allies are players who are not their enemies, the creatures on their side and their own tamed animals.

*Since 1.2.0, on Minecraft 1.21.1*:

- **Arrows and shots** that come from the front at an ally behind are stopped too, techniques' shots included. The user takes half of them, as of a blow. From behind, they reach the ally.
- **One shot strikes the wall once every half second** at most, even one that goes through bodies. Its explosion is another blow.
- **An NPC's wall** also covers the NPCs of its side behind it.

Press again to stop it early: the cooldown is then the share of the time used, never under a quarter.

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | 5 s |
| Damage taken from the front | -50 % |
| Covers | allies up to 4 blocks behind |

### Crushing Hold { #crushing-hold }

![](abilities/crushing-hold.png){ .ability-icon } *Active, Buccaneers*

The user seizes a body up to 0.6 of their own height against their chest and crushes it: hurt at once, then each second, and dropped at their feet at the end. 8 damage on the user sets it free. Press again to let go early, for a shorter cooldown.

*Since 1.2.0, on Minecraft 1.21.1*, a held body that starts to dodge or turns to its element gets free, and the full cooldown follows. With Hardening Haki active, the user keeps hold of a Logia.

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Hold | 4 s (an NPC drops it after 3 s) |
| Damage | 3 at once, then 3 each second |

### Ground Breaker { #ground-breaker }

![](abilities/ground-breaker.png){ .ability-icon } *Active, Buccaneers*

After a short cast, the user brings both fists down on the ground: the shock hurts every enemy around them and throws them up.

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Cast | 1 s |
| Damage | 12 |
| Range | 5 blocks around |

### Rock Hurl { #rock-hurl }

![](abilities/rock-hurl.png){ .ability-icon } *Active, Buccaneers*

The user tears a rock out of the ground in front of them and throws it where they look. It bursts on what it hits and knocks enemies over. The hole closes after 20 s.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 9 |
| Burst | 2.5 blocks around |

### Answering Fist { #answering-fist }

![](abilities/answering-fist.png){ .ability-icon } *Active, Buccaneers*

The user punches the nearest enemy in front of them and throws it far. The more health they lost in the last 5 seconds, the harder it hits: up to twice as hard, at half their health lost.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 10, up to 20 |
| Blows remembered | 5 s |

- **What counts** is the health the user really lost, after their armor and protections, whatever took it: a quarter of their maximum health lost makes the punch deal 15, half of it or more makes it deal 20. A punch that lands uses up what was remembered.
- *Since 1.1.1* the health lost in a fight counts: before, the punch stayed at 10 whoever struck the user.

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Buccaneer Charge](animations/buccaneer-charge.webp){ loading=lazy }
      <figcaption>Buccaneer Charge</figcaption>
    </figure>
    <figure markdown="span">
      ![Buccaneer Palm](animations/buccaneer-palm.webp){ loading=lazy }
      <figcaption>Buccaneer Palm</figcaption>
    </figure>
    <figure markdown="span">
      ![Living Wall](animations/buccaneer-living-wall.webp){ loading=lazy }
      <figcaption>Living Wall</figcaption>
    </figure>
    <figure markdown="span">
      ![Crushing Hold](animations/buccaneer-crushing-hold.webp){ loading=lazy }
      <figcaption>Crushing Hold</figcaption>
    </figure>
    <figure markdown="span">
      ![Ground Breaker](animations/buccaneer-ground-breaker.webp){ loading=lazy }
      <figcaption>Ground Breaker</figcaption>
    </figure>
    <figure markdown="span">
      ![Rock Hurl](animations/buccaneer-rock-hurl.webp){ loading=lazy }
      <figcaption>Rock Hurl</figcaption>
    </figure>
    <figure markdown="span">
      ![Answering Fist](animations/buccaneer-answering-fist.webp){ loading=lazy }
      <figcaption>Answering Fist</figcaption>
    </figure>
    <figure markdown="span">
      ![Buccaneer Blood](animations/buccaneer-blood.webp){ loading=lazy }
      <figcaption>Buccaneer Blood</figcaption>
    </figure>
    </div>
<!-- /animations -->

## What follows the size

- **Damage and reach** of every technique grow with the Buccaneer's size, and shrink back to a man's when they hunch.
- **Cooldowns** are a little longer for a bigger body. See [Race size and slider](../../akumalib/utilities/races.md#size) and [Abilities that follow the size](../../akumalib/size/index.md).
