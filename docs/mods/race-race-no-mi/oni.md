---
tags:
  - oni
  - horns
  - blunt
---

# Oni

![](icons/oni.png){ .mod-icon }

*Big horned folk, nearly twice a man's height: they hit hard with bare hands, harder with a blunt weapon, and drink makes them stronger.*

| | |
|---|---|
| **Size** | 1.75: about 3.15 blocks high and 1.05 wide (slider 1.64 to 1.86) |
| **Passive** | Oni Blood |
| **Techniques** | 9 |
| **In the abilities menu** | ![](icons/oni-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Oni count as humans |

An Oni is the player's own body at 1.75 times the size: reach, blows, health, strides and techniques all grow with it, through [AkumaLib](../../akumalib/index.md)'s size system. The horns are drawn over the player's own skin, and their shape and colour are picked from the player's identity and the world, so they never change in that world and every player sees the same horns (the same player may wear others in another world). There are **ten shapes** since 1.0.0: the five of before (Kaido's, Yamato's, the young Kaido's, Harald's, long and almost straight, and Oars', from the temples) and five new ones, Onigashima's masks' cones, a ram's, a young oni's nubs, horns swept back along the skull, and Kaido's with the left one broken. With twice as many shapes, most Oni who already had horns got another shape, once; the colour stays (eight colours, from the root to the tip). The Ancient giants keep the five classic shapes.

<!-- models -->
<div class="mob-gallery" markdown>

<figure markdown>
![An Oni on Steve's skin, with Kaido's horns](models/oni.png)
<figcaption>Kaido's horns</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with Yamato's horns](models/oni-2.png)
<figcaption>Yamato's horns</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with the young Kaido's horns](models/oni-3.png)
<figcaption>the young Kaido's horns</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with Harald's horns](models/oni-4.png)
<figcaption>Harald's horns</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with Oars' horns](models/oni-5.png)
<figcaption>Oars' horns</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with the masks' cones](models/oni-6.png)
<figcaption>the masks' cones</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with a ram's horns](models/oni-7.png)
<figcaption>a ram's horns</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with a young oni's nubs](models/oni-8.png)
<figcaption>a young oni's nubs</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with horns swept back](models/oni-9.png)
<figcaption>horns swept back</figcaption>
</figure>

<figure markdown>
![An Oni on Steve's skin, with Kaido's, the left one broken](models/oni-10.png)
<figcaption>Kaido's, the left one broken</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons pick the horns' shape, the swatches their colour, from the root to the tip: one shape and one of the eight colours for each player, from their identity. The pictures show the ten shapes, each in another of the eight colours.

<div class="model-viewer" data-models="../models/" data-ids="oni"></div>
<!-- /models -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Oni beside a villager, in game](ingame/body-oni.webp){ loading=lazy }
      <figcaption>Oni</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Oni race](ingame/book-oni.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Oni](ingame/sheet-oni.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## In a man's house

An Oni is too wide and too tall for a door a block wide. **Hold sneak** and they hunch, with narrow shoulders: 0.625 wide since 1.0.0 (0.98 before) and a man's height (1.8 blocks, 1.91 at the top of the slider), which fits a 1 x 2 door and goes down the middle of an open door as a man does. A roof too low for them keeps the hunch on. The crawl is the game's own, with the same narrow shoulders; with [Auto-Crawl](giants.md#auto-crawl) OFF in Options > Controls, an Oni steps up to 1 block aside to stand or hunch rather than crawl, and crawls only while holding Sneak.

Hunched, an Oni walks at half their speed, and their techniques reach and hit only as much as a man's.

## Oni Blood { #oni-blood }

![](abilities/oni-blood.png){ .ability-icon } *Passive, Oni*

The user hits hard with bare hands and harder with a blunt weapon. Drink makes them stronger, up to level 5 of Drunk, and does not turn their head.

| Stat | Value |
|---|---|
| Bare hand damage | +2 |
| Toughness | +1 |
| Damage with a blunt weapon | +20 % |
| Damage for each level of Drunk | +10 %, up to level 5 (+50 %) |

- **Blunt weapons** are the base mod's own `mineminenomi:blunts` item tag, as it stands: a weapon added to the tag counts. With one in the main hand, a blow and the techniques below that hit do 20 % more damage.
- **Drunk** stays with its slowness, but the nausea it brings is refused.
- Since 1.0.0 Drunk no longer gives an Oni resistance (it was 5 % a level): a drunkard hits harder, he guards no better. The +10 % a level counts on every blow and technique of the Oni, once the blow is whole.
- Drunk also opens [Drunken Moods](#drunken-moods).

## Techniques

In the abilities tree, a branch only Oni see: Guard Breaker first, then Horn Toss and Shock Fist, then Demon Skin and Demon Sweep, then Demon Leap, Drunken Moods (after Demon Skin) and Thunder Club (after Demon Sweep), then Demon Quake. Since 1.0.0 every technique has its own icon and pose (Horn Toss a goring upthrust, Thunder Club a weapon raised then slammed down, Demon Leap a leap and a landing), and Oni NPCs use them in a fight.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1: an Oni's grow with their size (damage and reach about x1.3, cooldowns about x1.13 at size 1.75). Cooldowns and times are in seconds. Sizes and slider: [Your size](index.md#your-size).

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/guard-breaker.png){ .fruit-icon } [Guard Breaker](#guard-breaker) | 500 Doriki, 2 martial arts points | |
| ![](abilities/horn-toss.png){ .fruit-icon } [Horn Toss](#horn-toss) | 1,000 Doriki, 2 martial arts points | Guard Breaker |
| ![](abilities/shock-fist.png){ .fruit-icon } [Shock Fist](#shock-fist) | 1,500 Doriki, 3 martial arts points | Guard Breaker |
| ![](abilities/demon-skin.png){ .fruit-icon } [Demon Skin](#demon-skin) | 2,000 Doriki, 3 martial arts points | Horn Toss |
| ![](abilities/demon-sweep.png){ .fruit-icon } [Demon Sweep](#demon-sweep) | 2,000 Doriki, 3 martial arts points | Shock Fist |
| ![](abilities/demon-leap.png){ .fruit-icon } [Demon Leap](#demon-leap) | 3,000 Doriki, 5 martial arts points | Demon Skin and Shock Fist |
| ![](abilities/drunken-moods.png){ .fruit-icon } [Drunken Moods](#drunken-moods) | 4,000 Doriki, 6 martial arts points | Demon Skin |
| ![](abilities/thunder-club.png){ .fruit-icon } [Thunder Club](#thunder-club) | 4,000 Doriki, 6 martial arts points | Demon Sweep |
| ![](abilities/demon-quake.png){ .fruit-icon } [Demon Quake](#demon-quake) | 4,000 Doriki, 6 martial arts points | Demon Leap |

### Guard Breaker { #guard-breaker }

![](abilities/guard-breaker.png){ .ability-icon } *Active, Oni*

The next blow of the user comes down from above. It goes through part of the armour and breaks a guard: a raised shield is put out for its cooldown, and a guard ability of the target stops. With bare hands or a blunt weapon.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Ready for the blow | up to 10 s, one blow |
| Damage | 10 |
| Through armour | +30 % |

### Horn Toss { #horn-toss }

![](abilities/horn-toss.png){ .ability-icon } *Active, Oni*

At arm's length, the user gores the nearest enemy and throws it up and over, behind them. A body bigger than the Oni is hurt but not lifted. With nobody within reach it does not go.

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 8 |
| Range | 2 blocks (line) |

### Shock Fist { #shock-fist }

![](abilities/shock-fist.png){ .ability-icon } *Active, Oni*

The user punches the air and a shock goes straight ahead: every enemy on the line is hit and pushed on. The Oni's one technique at range. The line runs level along the body, at the height it stands.

| Stat | Value |
|---|---|
| Cooldown | 9 s |
| Damage | 7 |
| Range | 10 blocks (line) |

### Demon Skin { #demon-skin }

![](abilities/demon-skin.png){ .ability-icon } *Active, Oni*

For a few seconds the user hardens: they take less damage, and their blows push enemies further. A shove a technique does by itself is not made greater.

| Stat | Value |
|---|---|
| Cooldown | 30 s, from the end |
| Duration | 6 s |
| Damage taken | -30 % |
| Knockback of the blows | +50 % |

### Demon Sweep { #demon-sweep }

![](abilities/demon-sweep.png){ .ability-icon } *Active, Oni*

The user swings all the way round: every enemy close is hit and thrown away. Stronger with a blunt weapon.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 9, x1.2 with a blunt weapon |
| Range | 3 blocks around |

### Demon Leap { #demon-leap }

![](abilities/demon-leap.png){ .ability-icon } *Active, Oni*

A great jump onto the enemy in sight. Landing, the Oni hits whoever is under them, and a wave throws those around. No block breaks. It needs the ground under the user's feet, and with nobody in sight it does not go. In the air it is refused with "You must be on the ground to use this ability." (on Minecraft 1.21.1, since 1.1.0, the message every mod shares; "You need solid ground for that" on 1.20.1).

*Since 1.2.0, on Minecraft 1.21.1*, a player comes down on the target whatever movement key they hold: the keys answer again at the landing. A target that moves away meanwhile may only meet the wave.

| Stat | Value |
|---|---|
| Cooldown | 16 s, from the landing |
| Damage | 12 to the one landed on, 6 to the others in the wave |
| Range | 20 blocks (line to the target), wave 5 blocks around |
| Flight | up to 6 s |

### Drunken Moods { #drunken-moods }

![](abilities/drunken-moods.png){ .ability-icon } *Active, Oni, since 1.0.0*

After Kaido's drunken fighting. Only while Drunk (any level of the base mod's Drunk): the user falls into a mood for 15 seconds, drawn at random among four, each as likely. Without Drunk it is refused ("You need to be drunk for that"). Oni Blood's own bonus for each level of Drunk stays apart and adds to it.

| Stat | Value |
|---|---|
| Cooldown | 60 s, from the end of the mood |
| Mood | 15 s |
| Laughing | their blows push +50 % further, and throw sparks |
| Crying | 25 % of the health their blows take heals them |
| Angry | +25 % damage, on every blow and technique |
| Depressed | -25 % damage taken, and Slowness I for the 15 s |

*Since 1.1.1* a crying Oni really heals in a fight: before, their blows gave nothing back. It counts what a blow really took from the foe, after its armor.

The mood shows over the head (notes, tears, angry clouds or smoke), and the race gauge (see below) gives its name and the seconds left.

### Thunder Club { #thunder-club }

![](abilities/thunder-club.png){ .ability-icon } *Active, Oni, since 1.0.0*

After Kaido's and Yamato's Raimei Hakke. With a blunt weapon in the main hand, the user raises it for a second, then brings it down on the enemy before them like thunder: it is thrown far back (about 9 blocks on open ground), and a shock wave hurts everyone around where it stood. Without a blunt weapon it is refused ("You need a blunt weapon in hand for that"). The raise is the base mod's charge: Sea Prism stone, water or a net cut it. With nobody before the user when the blow comes down, it still goes, and the cooldown follows.

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Cast | 1 s |
| Damage | 20 to the one struck, 6 to the others in the wave; x1.2 with the blunt weapon it needs: 24 and 7.2 |
| Range | 3.5 blocks (line), wave 3 blocks around the one struck |

The weapon counts only as the +20 % of [Oni Blood](#oni-blood): its own damage is not added on top.

### Demon Quake { #demon-quake }

![](abilities/demon-quake.png){ .ability-icon } *Active, Oni*

The user strikes the ground: everything around them is hit and thrown up. From the ground only. In the air it is refused with "You must be on the ground to use this ability." (on Minecraft 1.21.1, since 1.1.0, the message every mod shares; "You need solid ground for that" on 1.20.1).

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | 8 |
| Range | 4 blocks around |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Demon Leap](animations/oni-demon-leap.webp){ loading=lazy }
      <figcaption>Demon Leap</figcaption>
    </figure>
    <figure markdown="span">
      ![Demon Quake](animations/oni-demon-quake.webp){ loading=lazy }
      <figcaption>Demon Quake</figcaption>
    </figure>
    <figure markdown="span">
      ![Shock Fist](animations/oni-shock-fist.webp){ loading=lazy }
      <figcaption>Shock Fist</figcaption>
    </figure>
    <figure markdown="span">
      ![Thunder Club](animations/oni-thunder-club.webp){ loading=lazy }
      <figcaption>Thunder Club</figcaption>
    </figure>
    </div>
<!-- /animations -->

## The mood gauge { #gauge }

Since 1.0.0, in the base mod's combat mode, a gauge under Drunken Moods' icon on the screen shows the mood drawn and its seconds left (for instance "Angry 12s"), in the mood's colour. The **Race Gauges** button in Options > Controls hides it.

## What follows the size

- **Damage and reach** of every technique grow with the Oni's size, and shrink back to a man's when they hunch.
- **Cooldowns** are a little longer for a bigger body.
- **Guard Breaker** is on AkumaLib's list of techniques that follow the size of a blow (`akumalib:size_melee`); **Horn Toss** lifts only bodies no bigger than the Oni.
- **Thunder Club**'s reach and the room of its wave grow with the Oni's size too.
- **Drunken Moods** does not depend on the size: its figures are shares.
- **Shock Fist** and **Demon Leap** cover distance by the Oni's size: the leap is thrown further, the shock line is longer. See [Race size and slider](../../akumalib/utilities/races.md#size) and [Abilities that follow the size](../../akumalib/size/index.md).
