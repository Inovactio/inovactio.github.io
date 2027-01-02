---
tags:
  - lunarian
  - flame
  - wings
---

# Lunarians

![](icons/lunarian.png){ .mod-icon }

*Tall folk with brown skin, white hair and big black wings. They light the flame on their back to use their techniques; while it burns they are very tough, and when it is out they are quick fighters.*

| | |
|---|---|
| **Size** | 1.5: about 2.7 blocks high and 0.9 wide (slider 1.41 to 1.59) |
| **Passive** | Lunarian Blood |
| **Techniques** | 7, two of them given with the race |
| **In the abilities menu** | ![](icons/lunarian-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Lunarians do not count as humans |

A Lunarian is the player's own body at one and a half times the size: reach, blows, health, strides and techniques all grow with it, through [AkumaLib](../../akumalib/index.md)'s size system. Their brown skin and white hair are laid over any skin, with black wings and a flame on the back.

**Hold sneak** and they hunch to a man's height (1.8 blocks), which takes them through a door: at 0.9 wide they need no narrowing of the shoulders. Hunched, a Lunarian walks at half their speed, and their techniques reach and hit only as much as a man's. With [Auto-Crawl](giants.md#auto-crawl) OFF in Options > Controls, a Lunarian steps up to 1 block aside to stand or hunch rather than crawl, and crawls only while holding Sneak.

<!-- models -->
<div class="mob-gallery" markdown>

<figure markdown>
![A Lunarian on Steve's skin, black wings and white hair](models/race-lunarian.png)
<figcaption>Lunarian, size 1.5</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../models/" data-ids="lunarians"></div>
<!-- /models -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Lunarian beside a villager, in game](ingame/body-lunarian.webp){ loading=lazy }
      <figcaption>Lunarian</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Lunarian race](ingame/book-lunarian.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Lunarian](ingame/sheet-lunarian.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## The flame

The flame on a Lunarian's back is **lit** or **out**. It starts **out** at every login and in every new life, and goes out in water. Since 1.0.0 it also goes out for a moment after a fire technique or a heavy blow ([King's way](#doused)). Lunarian Blood holds the figures:

| | Lit | Out |
|---|---|---|
| Damage taken | -50 % | |
| Techniques | all of them but Flameless Rush | only [Flame Switch](#flame-switch), [Wing Gust](#wing-gust) and [Flameless Rush](#flameless-rush) |
| Speed | <span class="stat-malus">-15 %</span> | +40 % |
| Attack speed | | +25 % |
| Bare hand damage | | +2 |
| Jump height | | +0.5 block |

A technique that needs the flame is greyed out in the slots while it is out. [Flame Switch](#flame-switch) lights it and puts it out. Under water the flame goes out by itself, and cannot be lit again until the Lunarian is out of the water.

### Put out for a moment { #doused }

Since 1.0.0, King's way: the flame that makes them so tough also has its gaps (the window Zoro struck in).

- A **fire technique** of their own puts the flame out: [Flame Blast](#flame-blast) and [Flaming Blow](#flaming-blow) as they strike, [Flame Shroud](#flame-shroud) once it is over. [Wing Gust](#wing-gust) does not.
- A **heavy blow** puts it out: one that takes **25 % of their maximum health or more**, counted by the health it really takes, after the lit flame's -50 % and their armor. *Since 1.1.1* a blow struck by anybody does it: before, none did.
- The flame then stays out **4 seconds** and lights again by itself (not under water: then it simply stays out). Meanwhile Flame Switch cannot light it ("The flame is out for a moment: it will light again by itself").
- For those 4 seconds they have the flame-out figures: no -50 %, but the speed, the swing, the blows and the jump, and [Flameless Rush](#flameless-rush) can be used.
- Putting the flame out ends a [Black Wings](#black-wings) flight (the body falls) and a [Flame Shroud](#flame-shroud): a Flame Blast or a heavy blow in flight ends the flight.

Since 1.0.0, in the base mod's combat mode, a gauge on the screen says whether the flame is **Lit** or **Out** (the flame on the back is hidden to the Lunarian in first person). The **Race Gauges** button in Options > Controls hides it.

## Lunarian Blood { #lunarian-blood }

![](abilities/lunarian-blood.png){ .ability-icon } *Passive, Lunarians*

Fire does not burn the user: fire and lava do them no harm. With the flame lit they take much less damage and can use their techniques, but it slows them; a fire technique of theirs or a heavy blow puts it out for a moment. With it out they run, hit and jump faster and harder.

| Stat | Value |
|---|---|
| Bare hand damage | +1, always |
| Damage taken, flame lit | -50 % |
| Speed, flame lit | <span class="stat-malus">-15 %</span> |
| Seconds out after a fire technique or a big blow | 4 |
| Speed, flame out | +40 % |
| Attack speed, flame out | +25 % |
| Bare hand damage, flame out | +2, on top of the +1 |
| Jump height, flame out | +0.5 block |

Damage that goes through everything (the void, `/kill`) is not halved.

## Techniques

Two techniques come with the race and need no points: **Black Wings** and **Flame Switch**. The other three sit in a branch only Lunarians see in the abilities tree: Flame Blast first, then Flaming Blow, then Flame Shroud.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), for a Lunarian of their own size 1.5: the figures are what the race does, ranges included. Cooldowns and times are in seconds. Sizes and slider: [Your size](index.md#your-size).

| Technique | Cost | Comes after | Flame |
|---|---|---|---|
| ![](abilities/black-wings.png){ .fruit-icon } [Black Wings](#black-wings) | given with the race | | lit |
| ![](abilities/flame-switch.png){ .fruit-icon } [Flame Switch](#flame-switch) | given with the race | | either |
| ![](abilities/flame-blast.png){ .fruit-icon } [Flame Blast](#flame-blast) | 500 Doriki, 2 martial arts points | | lit |
| ![](abilities/flaming-blow.png){ .fruit-icon } [Flaming Blow](#flaming-blow) | 1,000 Doriki, 2 martial arts points | Flame Blast | lit |
| ![](abilities/wing-gust.png){ .fruit-icon } [Wing Gust](#wing-gust) | 1,500 Doriki, 3 martial arts points | Flame Blast | either, burns when lit |
| ![](abilities/flame-shroud.png){ .fruit-icon } [Flame Shroud](#flame-shroud) | 3,000 Doriki, 5 martial arts points | Flaming Blow and Flame Blast | lit |
| ![](abilities/flameless-rush.png){ .fruit-icon } [Flameless Rush](#flameless-rush) | 2,000 Doriki, 3 martial arts points | Flaming Blow | out |

### Black Wings { #black-wings }

![](abilities/black-wings.png){ .ability-icon } *Active, Lunarians*

The user takes off at once and flies for a few seconds. Then the wings stop and the body falls as any body does, so the landing is theirs to choose. Putting the flame out ends the flight.

| Stat | Value |
|---|---|
| Cooldown | 15 s, from the end of the flight |
| Flight | 8 s |
| Ceiling | 20 blocks over the ground |

They fly at the base mod's Pteranodon's top speed, and reach it in about 3 seconds. Sprinting flies faster than cruising. The wings give way to another flight the body can use (a Devil Fruit's) and in a whole form, which hides them: the technique is then refused. The double jump does nothing here. Black Wings does not grow with the size.

**How the body flies** (*since 1.2.0, on Minecraft 1.21.1*):

- In place, the user stands upright in the air.
- The faster they fly, the more they lie along the flight, arms along the body.
- In a dive they go head down, and in a turn they lean to the side.
- Before the ground they rear up, legs forward, to land.
- Techniques used in flight show their gestures, [Wing Gust](#wing-gust)'s beat included.

An NPC Lunarian flies the same way. It is only the look: the camera, the aim and the body's hitbox do not move with it. On Minecraft 1.20.1 the body only leans forward.

### Flame Switch { #flame-switch }

![](abilities/flame-switch.png){ .ability-icon } *Active, Lunarians*

The user lights the flame on their back or puts it out. It cannot be lit under water.

| Stat | Value |
|---|---|
| Cooldown | 10 s |

Flame Switch does not grow with the size.

### Flame Blast { #flame-blast }

![](abilities/flame-blast.png){ .ability-icon } *Active, Lunarians*

A jet of flame straight ahead that goes through everything it meets and sets it on fire. With nobody in the way the jet still goes. No block catches fire. It puts the user's flame out for 4 seconds ([why](#doused)).

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 12, and 3 s of burning |
| Range | 8 blocks (line) |

### Flaming Blow { #flaming-blow }

![](abilities/flaming-blow.png){ .ability-icon } *Active, Lunarians*

A burning blow on the nearest enemy ahead. With nobody in reach it does not go. It puts the user's flame out for 4 seconds ([why](#doused)).

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 14, and 3 s of burning |
| Range | 3 blocks (line) |

### Flame Shroud { #flame-shroud }

![](abilities/flame-shroud.png){ .ability-icon } *Active, Lunarians*

A shape of flame wraps round the user and burns everyone close, once a second. Putting the flame out ends it (a heavy blow does), and once it is over the user's flame goes out for 4 seconds ([why](#doused)).

| Stat | Value |
|---|---|
| Cooldown | 25 s, from the end |
| Duration | 5 s |
| Damage | 3 a second |
| Range | 4 blocks around |

### Wing Gust { #wing-gust }

![](abilities/wing-gust.png){ .ability-icon } *Active, Lunarians*

The user beats their wings once: the wind throws back everything ahead, and burns it 2 s if the flame is lit. Not with the wings hidden. *Since 1.2.0, on Minecraft 1.21.1*, the black wings themselves strike with the arms, on the ground and in flight.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 4 |
| Range | 6 blocks ahead |

### Flameless Rush { #flameless-rush }

![](abilities/flameless-rush.png){ .ability-icon } *Active, Lunarians, flame out*

The flame out, the user rushes straight ahead very fast: the first enemy met is hit and stops the rush.

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 10 |
| Range | 8 blocks (line) |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Flame Blast](animations/lunarian-flame-blast.webp){ loading=lazy }
      <figcaption>Flame Blast</figcaption>
    </figure>
    <figure markdown="span">
      ![Flameless Rush](animations/lunarian-flameless-rush.webp){ loading=lazy }
      <figcaption>Flameless Rush</figcaption>
    </figure>
    <figure markdown="span">
      ![Flaming Blow](animations/lunarian-flaming-blow.webp){ loading=lazy }
      <figcaption>Flaming Blow</figcaption>
    </figure>
    <figure markdown="span">
      ![Wing Gust](animations/lunarian-wing-gust.webp){ loading=lazy }
      <figcaption>Wing Gust</figcaption>
    </figure>
    </div>
<!-- /animations -->

## What follows the size

- **Flame Blast, Flaming Blow, Flame Shroud, Wing Gust and Flameless Rush** are written so that the figures above are what a Lunarian of size 1.5 does: damage and reach by the size's curves (about x1.22), cooldowns about x1.09 longer than at size 1. In a bigger form (a Devil Fruit's), they grow on from there.
- **Black Wings and Flame Switch** do not grow (`akumalib:size_exempt`): a Lunarian of any size flies and lights the flame the same.
- **Hunched**, the techniques reach and hit only as much as a man's.
- **The flame put out** (4 s, a blow of 25 % of the maximum health) does not depend on the size: the figures are a time and a share.

See [Race size and slider](../../akumalib/utilities/races.md#size) and [Abilities that follow the size](../../akumalib/size/index.md).
