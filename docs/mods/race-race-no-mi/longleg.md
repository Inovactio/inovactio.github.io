---
tags:
  - longleg
  - tribe
  - long legs
  - black leg
---

# Longleg Tribe

![](icons/longleg.png){ .mod-icon }

*Tall folk, a man's head and body on very long legs: they run fast, leap high and kick hard, harder with Black Leg.*

| | |
|---|---|
| **Size** | 1.35: about 2.43 blocks high and 0.81 wide (slider about 1.27 to 1.43) |
| **Passive** | Longleg Blood |
| **Techniques** | 4 |
| **In the abilities menu** | ![](icons/longleg-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Longlegs count as humans |

*Since 1.0.0.* A Longleg is a main race of the character creator, at 1.35 times a man's size: reach, blows, health, strides and techniques grow with it, through [AkumaLib](../../akumalib/index.md)'s size system. Only the legs are longer: 22 pixels where a man's are 12, with **knees** that bend (in the techniques' poses, on the ground and in the air), while the head and the body stay a man's, drawn in the player's own skin. A Longleg counts as a human for the base mod (its race checks, and the human price in the abilities tree).

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Longleg beside a villager, in game](ingame/body-longleg.webp){ loading=lazy }
      <figcaption>Longleg</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Longleg race](ingame/book-longleg.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Longleg](ingame/sheet-longleg.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## In a man's house

A Longleg is too tall for a door 2 blocks high. **Hold sneak** and they hunch to a man's height (1.8 blocks), which fits a 1 x 2 door; their 0.81 blocks of width already go through it. A roof too low for them keeps the hunch on.

Hunched, a Longleg walks at half their speed, and their techniques reach and hit only as much as a man's.

## Under a Devil Fruit form { #forms }

*Since 1.1.0, on Minecraft 1.21.1.* In a hybrid that is a man with additions (wings, a flower, a shell, horns: the base mod's Hana Wings, Hana Calendula, Kame Walk, Punk Corna Dio), a Longleg keeps his long legs, knees and all, and the form's additions sit on the real body. A size form such as Deka makes the same body bigger: a Longleg in Deka is a big one. A whole beast, or a hybrid that remakes the body, keeps its own model on a man's body, as on Minecraft 1.20.1, where every form gives back a man's body. More: [Under a Devil Fruit form](race-and-style.md#forms).

## Longleg Blood { #longleg-blood }

![](abilities/longleg-blood.png){ .ability-icon } *Passive, Longleg Tribe*

The user's long legs run faster, jump higher, land unhurt from higher and walk up a whole block. Black Leg makes the tribe's kicks stronger and its leaps longer.

| Stat | Value |
|---|---|
| Speed | +15 % |
| Jump height | +0.5 |
| Fall resistance | +3 (falls 3 blocks higher unhurt) |
| Step height | +1 block: a Longleg walks up 1.6 blocks (a block and a slab) without jumping |
| Kicks' damage and leaps' distance with Black Leg | +25 % |

- These bonuses come on top of what the size already gives (a body of 1.35 jumps higher and falls from higher unhurt than a man), and the size does not count them twice.
- **Black Leg**: with the base mod's Black Leg fighting style, Low Sweep and Falling Heel hit 25 % harder, and Long Stride and Great Leap carry 25 % further. The base mod's own Black Leg techniques are not touched.

## Lineage Factor { #lineage }

![](abilities/longleg-lineage.png){ .ability-icon } *Trait, Longleg Lineage*

The tribe's [Lineage Factor](index.md#lineage-factor): a body grafted with it grows the long legs in its own box (the head and body drawn at three quarters to make room), and gets **+15 % speed**, **+0.5 jump height** and **+3 fall resistance**. Not the extra step, which stays the tribe's, nor the Black Leg bonus.

## Techniques

In the abilities tree, a branch only Longlegs see: Long Stride first, then Great Leap and Low Sweep, then Falling Heel.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1: a Longleg's grow with their size (damage, reach and the distance of the stride and the leap about x1.16, cooldowns about x1.07 at size 1.35). A Black Leg adds 25 %. Cooldowns and times are in seconds. Sizes and slider: [Your size](index.md#your-size).

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/long-stride.png){ .fruit-icon } [Long Stride](#long-stride) | 500 Doriki, 2 martial arts points | |
| ![](abilities/great-leap.png){ .fruit-icon } [Great Leap](#great-leap) | 1,500 Doriki, 3 martial arts points | Long Stride |
| ![](abilities/low-sweep.png){ .fruit-icon } [Low Sweep](#low-sweep) | 3,000 Doriki, 5 martial arts points | Long Stride |
| ![](abilities/falling-heel.png){ .fruit-icon } [Falling Heel](#falling-heel) | 5,000 Doriki, 8 martial arts points | Great Leap and Low Sweep |

### Long Stride { #long-stride }

![](abilities/long-stride.png){ .ability-icon } *Active, Longleg Tribe*

The user takes one great stride straight ahead, where they face, over anything up to 2 blocks high; a higher wall stops them. The stride ends where it lands, with no slide after it. A move, no blow.

| Stat | Value |
|---|---|
| Cooldown | 6 s, from the end of the stride |
| Range | 8 blocks in 0.4 s (10 with Black Leg) |
| Steps over | up to 2 blocks high during the stride |

### Great Leap { #great-leap }

![](abilities/great-leap.png){ .ability-icon } *Active, Longleg Tribe*

The user's long legs throw them high up and forward, where they face. The landing that follows does not hurt them.

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Leap | about 10 blocks high and 6 ahead (12.5 and 7.5 with Black Leg) |
| Landing | unhurt for 5 s after the leap (the arc lasts about 1.7 s) |

A Great Leap of 10 blocks sets up a Falling Heel of 16.

### Low Sweep { #low-sweep }

![](abilities/low-sweep.png){ .ability-icon } *Active, Longleg Tribe*

Down on one knee, the user sweeps a long leg along the ground across their front: every enemy hit in the half circle before them is knocked off their feet, thrown out a little and cannot move while they get up. Those behind the user's shoulders are not hit.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 8 (10 with Black Leg) |
| Range | 5 blocks, the half circle in front |
| Knocked down | cannot move for 1.5 s |

### Falling Heel { #falling-heel }

![](abilities/falling-heel.png){ .ability-icon } *Active, Longleg Tribe*

High in the air, the user raises a leg over their head and drops straight down, heel first; the landing's shock hits and throws away everyone around. The higher the fall, the harder. The fall does not hurt them.

| Stat | Value |
|---|---|
| Cooldown | 14 s, from the landing |
| Needs | 4 blocks of air or more under the feet (not in water, not riding) |
| Damage | 10, one more for each block fallen past 4, up to 20 (12.5 to 25 with Black Leg) |
| Range | 4 blocks around the landing |
| Drop | 1.5 blocks a tick (30 blocks a second), 5 s at most |

- Lower than 4 blocks, or on the ground, it is refused for a short wait of 0.5 s.
- Landing in water ends the drop there.

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Falling Heel](animations/longleg-falling-heel.webp){ loading=lazy }
      <figcaption>Falling Heel</figcaption>
    </figure>
    <figure markdown="span">
      ![Great Leap](animations/longleg-great-leap.webp){ loading=lazy }
      <figcaption>Great Leap</figcaption>
    </figure>
    <figure markdown="span">
      ![Long Stride](animations/longleg-long-stride.webp){ loading=lazy }
      <figcaption>Long Stride</figcaption>
    </figure>
    <figure markdown="span">
      ![Low Sweep](animations/longleg-low-sweep.webp){ loading=lazy }
      <figcaption>Low Sweep</figcaption>
    </figure>
    </div>
<!-- /animations -->

## NPCs { #npcs }

The base mod's generic fighters may be born Longlegs ([chances and settings](configuration.md#npcs)): 0.5 % of the pirates (and of the factions with no file of their own), 0.05 % of the Marines, of the bandits and bounty hunters and of the Revolutionary Army, times `npcRaceScale`. A Longleg NPC has Longleg Blood and uses all four techniques:

| Technique | When an NPC uses it |
|---|---|
| Long Stride | its target 3 to 8 blocks away |
| Great Leap | to leap at its target, 4 to 15 blocks away |
| Low Sweep | an enemy within 5 blocks |
| Falling Heel | in the air with 4 blocks or more under its feet, during a fight |

By command, `/ability unlock_group` gives the whole kit with the group `racenomi:longleg`.
