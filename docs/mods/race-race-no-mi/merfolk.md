---
tags:
  - merfolk
  - mermaid
  - merman
  - tail
---

# Merfolk

![](icons/merfolk.png){ .mod-icon }

*A fish tail in the water, legs on land: the fastest swimmers of the sea, who lose it all to a Devil Fruit.*

| | |
|---|---|
| **Size** | Mermaid 1, Great Merfolk 1.25 |
| **Sub-races** | Mermaid, Great Merfolk |
| **Passive** | Merfolk Body, and one more for each sub-race |
| **Techniques** | 7 |
| **In the abilities menu** | ![](icons/merfolk-abilities.png){ .fruit-icon } their own category |

<!-- bodies -->
<div class="mob-gallery" markdown>

<figure markdown>
![A Mermaid in the water: a coral fish tail in place of the legs](models/mermaid-water.png)
<figcaption>Mermaid, in the water</figcaption>
</figure>

<figure markdown>
![A Great Merfolk in the water: a grey-blue fish tail](models/great-merfolk-water.png)
<figcaption>Great Merfolk, in the water</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons switch between the two sub-races. On land, both have a man's legs.

<div class="model-viewer" data-models="../models/" data-ids="merfolk"></div>

<div class="mob-gallery small" markdown>

<figure markdown>
![The Mermaid's face in the book](icons/mermaid.png)
<figcaption>Mermaid, in the book</figcaption>
</figure>

<figure markdown>
![The Great Merfolk's face in the book](icons/great-merfolk.png)
<figcaption>Great Merfolk, in the book</figcaption>
</figure>

</div>
<!-- /bodies -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Great Merfolk beside a villager, in game](ingame/body-merfolk-great-merfolk.webp){ loading=lazy }
      <figcaption>Great Merfolk</figcaption>
    </figure>
    <figure markdown="span">
      ![Mermaid beside a villager, in game](ingame/body-merfolk-mermaid.webp){ loading=lazy }
      <figcaption>Mermaid</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Merfolk race](ingame/book-merfolk.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Merfolk](ingame/sheet-merfolk.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## The tail { #tail }

The tail comes out when a merfolk swims off the bottom of the water, or under it. Their legs shrink up into the hips as it grows, with a burst of bubbles, and it waves faster as they swim. Standing in a shallow, the legs stay. Back on land the tail goes the same way, drops falling from the hips. Leggings and boots are hidden while the tail is out.

## Two sub-races { #sub-races }

| | Sub-race | Size | Tail | Passive |
|---|---|---|---|---|
| ![](icons/mermaid.png){ .fruit-icon } | **Mermaid** | 1, a man's | coral | [Swift Tail](#swift-tail) |
| ![](icons/great-merfolk.png){ .fruit-icon } | **Great Merfolk** | 1.25, a fishman's | grey-blue | [Great Body](#great-body) |

## Merfolk Body { #merfolk-body }

![](abilities/merfolk-body.png){ .ability-icon } *Passive, merfolk*

The user has a fish tail in the water: they swim faster than anyone in the sea, and breathe and see in the dark under water.

| Stat | Value |
|---|---|
| Swim speed | +350 %: 4.5 times a man's (a fishman 3 times) |

**With a Devil Fruit** the user loses all of it, unless a Bubbly Coral keeps them dry.

**Fish-Man Karate**: since 1.0.0 the merfolk count as fishmen for the whole art: they are **born to** [Fish-Man Karate](fishman-karate.md#who), with no master nor trial. They buy every technique of the art at a fishman's price, get the whole water bonus, and may buy the reserved techniques (Pack of Sharks, Yarinami, Yabusame, Kairyu Ipponzeoi, Uzushio Ipponzeoi, Buraikan). Only **Two Fish Engine** stays the fishmen's (a swimmer's body), and Shark on Tooth the Saw-shark's.

## Swift Tail { #swift-tail }

![](abilities/swift-tail.png){ .ability-icon } *Passive, Mermaid*

The user swims faster still than other merfolk. Not with a Devil Fruit.

| Stat | Value |
|---|---|
| Swim speed | +50 % |

## Great Body { #great-body }

![](abilities/great-merfolk-body.png){ .ability-icon } *Passive, Great Merfolk*

The user is bigger than other merfolk, as big as a fishman, and sturdier.

| Stat | Value |
|---|---|
| Toughness | +2 |

## Techniques

In the abilities tree, a branch only merfolk see: Undertow first, then Tail Sweep and Sea Escort, then Siren Song and Princely Fist, then Trident Assault and Ultramarine. Each one has its own pose and water effects; the trident is drawn as one.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1. Cooldowns and times are in seconds. Sizes: [Your size](index.md#your-size).

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/undertow.png){ .fruit-icon } [Undertow](#undertow) | 500 Doriki, 2 martial arts points | |
| ![](abilities/tail-sweep.png){ .fruit-icon } [Tail Sweep](#tail-sweep) | 1,000 Doriki, 2 martial arts points | Undertow |
| ![](abilities/sea-escort.png){ .fruit-icon } [Sea Escort](#sea-escort) | 1,500 Doriki, 3 martial arts points | Undertow |
| ![](abilities/siren-song.png){ .fruit-icon } [Siren Song](#siren-song) | 3,000 Doriki, 5 martial arts points | Tail Sweep |
| ![](abilities/princely-fist.png){ .fruit-icon } [Princely Fist](#princely-fist) | 2,000 Doriki, 3 martial arts points | Tail Sweep |
| ![](abilities/trident-throw.png){ .fruit-icon } [Trident Assault](#trident-assault) | 3,500 Doriki, 5 martial arts points | Princely Fist |
| ![](abilities/ultramarine.png){ .fruit-icon } [Merman Combat: Ultramarine](#ultramarine) | 3,000 Doriki, 4 martial arts points | Princely Fist |

### Undertow { #undertow }

![](abilities/undertow.png){ .ability-icon } *Active, merfolk*

The user sends a cone of water in front of them that carries enemies away and slows them. Stronger in the water.

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 6 |
| Range | 8 blocks, 12 in the water |
| Slowness | Slowness II for 3 s, 5 s in the water |

### Tail Sweep { #tail-sweep }

![](abilities/tail-sweep.png){ .ability-icon } *Active, merfolk*

The user sweeps everything around them with their tail and throws enemies away. Much stronger in the water.

With the **Alt key** it is ![](abilities/tail-leap.png){ .fruit-icon } **Tail Leap**: the user bounds ahead on their tail, and landing, the tail strikes every enemy around them. Higher and further out of the water.

| Stat | Tail Sweep | Tail Leap |
|---|---|---|
| Cooldown | 12 s | 10 s |
| Damage | 10 on land, 18 in the water | 10 on landing |
| Range | 3.5 blocks around | a bound of 8 blocks, 12 leaping from the water |

### Siren Song { #siren-song }

![](abilities/siren-song.png){ .ability-icon } *Active, merfolk*

The user sings: enemies around them are slowed and weakened as long as they hear it, and creatures forget their target. The user strikes no blow while singing, and a hit does not stop the song. Press again to stop singing, for a shorter cooldown.

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Song | 5 s |
| Range | 8 blocks around |

### Sea Escort { #sea-escort }

![](abilities/sea-escort.png){ .ability-icon } *Active, merfolk*

The user guides their allies around them through the sea: players who are not their enemies and their pets swim like dolphins and breathe under water.

| Stat | Value |
|---|---|
| Cooldown | 25 s |
| Range | 6 blocks around |
| Duration | 30 s |

### Princely Fist { #princely-fist }

![](abilities/princely-fist.png){ .ability-icon } *Active, merfolk*

The user lands a heavy punch on the enemy in front of them, who cannot move nor strike for a moment.

| Stat | Value |
|---|---|
| Cooldown | 11 s |
| Damage | 12 |
| Stunned | 1 s |

### Trident Assault { #trident-assault }

![](abilities/trident-throw.png){ .ability-icon } *Active, merfolk*

**Trident Throw**: the user throws a trident of water far ahead. Stronger with a trident in hand.

With the **Alt key** it is **Trident Thrust**: the user thrusts straight ahead and runs through every enemy on the line.

| Stat | Trident Throw | Trident Thrust |
|---|---|---|
| Cooldown | 12 s | 12 s |
| Damage | 10, 15 with a trident in hand | 14, 21 with a trident in hand |
| Range | up to 30 blocks | 6 blocks (line) |

### Merman Combat: Ultramarine { #ultramarine }

![](abilities/ultramarine.png){ .ability-icon } *Active, merfolk, since 0.4.0*

Fukaboshi's technique. The user takes the water in their hands for half a second, then hurls it ahead in one narrow torrent that throws enemies far away. Further and stronger in the water. It does not slow: that is Undertow's.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Cast | 0.5 s |
| Damage | 14 |
| Range | 14 blocks on land, 21 in the water (a narrow cone) |
| Push | hard, twice as hard in the water |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![The tail](animations/merfolk-tail.webp){ loading=lazy }
      <figcaption>The tail</figcaption>
    </figure>
    <figure markdown="span">
      ![Undertow](animations/merfolk-undertow.webp){ loading=lazy }
      <figcaption>Undertow, in the water</figcaption>
    </figure>
    <figure markdown="span">
      ![Tail Sweep](animations/merfolk-tail-sweep.webp){ loading=lazy }
      <figcaption>Tail Sweep, in the water</figcaption>
    </figure>
    <figure markdown="span">
      ![Tail Leap](animations/merfolk-tail-leap.webp){ loading=lazy }
      <figcaption>Tail Leap, from the water</figcaption>
    </figure>
    <figure markdown="span">
      ![Siren Song](animations/merfolk-siren-song.webp){ loading=lazy }
      <figcaption>Siren Song</figcaption>
    </figure>
    <figure markdown="span">
      ![Sea Escort](animations/merfolk-sea-escort.webp){ loading=lazy }
      <figcaption>Sea Escort</figcaption>
    </figure>
    <figure markdown="span">
      ![Princely Fist](animations/merfolk-princely-fist.webp){ loading=lazy }
      <figcaption>Princely Fist</figcaption>
    </figure>
    <figure markdown="span">
      ![Trident Throw](animations/merfolk-trident-throw.webp){ loading=lazy }
      <figcaption>Trident Throw</figcaption>
    </figure>
    <figure markdown="span">
      ![Trident Thrust](animations/merfolk-trident-thrust.webp){ loading=lazy }
      <figcaption>Trident Thrust</figcaption>
    </figure>
    </div>
<!-- /animations -->
