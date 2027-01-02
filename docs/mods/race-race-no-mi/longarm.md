---
tags:
  - longarm
  - tribe
  - long arms
  - brawler
---

# Longarm Tribe

![](icons/longarm.png){ .mod-icon }

*Folk of a man's size whose long arms have two elbows each: they hit, grab and throw from afar, harder with a Brawler's fists.*

| | |
|---|---|
| **Size** | 1: a man's 1.8 blocks high and 0.6 wide (slider about 0.94 to 1.06) |
| **Passive** | Longarm Blood |
| **Techniques** | 5 |
| **In the abilities menu** | ![](icons/longarm-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Longarms count as humans |

*Since 1.0.0.* A Longarm is a main race of the character creator. The body is the player's own skin at a man's size, but the arms are long: 20 pixels where a man's are 12, with **two elbows each**, so the hands hang down near the ankles. The elbows bend when the user swings, and every technique below moves the long arms (the main arm, or both for Arm Vault), in third person and in first person. A Longarm counts as a human for the base mod (its race checks, and the human price in the abilities tree).

There is no hunch: the body is a man's and goes through a man's door.

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Longarm beside a villager, in game](ingame/body-longarm.webp){ loading=lazy }
      <figcaption>Longarm</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Longarm race](ingame/book-longarm.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Longarm](ingame/sheet-longarm.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## Under a Devil Fruit form { #forms }

*Since 1.1.0, on Minecraft 1.21.1.* In a hybrid that is a man with additions (wings, a flower, a shell, horns: the base mod's Hana Wings, Hana Calendula, Kame Walk, Punk Corna Dio), a Longarm keeps his long arms with their two elbows, and the form's additions sit on the real body. A size form such as Deka makes the same body bigger: a Longarm in Deka is a big one. A whole beast, or a hybrid that remakes the body, keeps its own model on a man's body, as on Minecraft 1.20.1, where every form gives back a man's body. More: [Under a Devil Fruit form](race-and-style.md#forms).

## Longarm Blood { #longarm-blood }

![](abilities/longarm-blood.png){ .ability-icon } *Passive, Longarm Tribe*

The user's long arms hit and reach blocks from further away. A Brawler's fists make the tribe's techniques stronger.

| Stat | Value |
|---|---|
| Reach to hit | +1.5 blocks (a man's 3 becomes 4.5) |
| Block reach | +1 block (a man's 4.5 becomes 5.5) |
| Tribe techniques' damage as a Brawler | +25 % |

- The reach is a bonus of the passive: a bigger body (a Devil Fruit form, a size potion) grows it with the rest of its reach, as any reach a passive gives.
- **Brawler**: with the base mod's Brawler fighting style, Reaching Fist, Long Grab, Arm Sling and Wide Sweep hit 25 % harder, Arm Sling throws farther and Arm Vault reaches and springs 25 % farther. The base mod's own Brawler techniques are not touched.

## Lineage Factor { #lineage }

![](abilities/longarm-lineage.png){ .ability-icon } *Trait, Longarm Lineage*

The tribe's [Lineage Factor](index.md#lineage-factor): a body grafted with it grows the long arms, two elbows each, and gets **+1.5 reach to hit** and **+1 block reach**. Never the Brawler bonus, which stays the tribe's.

## Techniques

In the abilities tree, a branch only Longarms see: Reaching Fist first, then Long Grab and Arm Sling, then Arm Vault (after Long Grab) and Wide Sweep (after Long Grab and Arm Sling).

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1, a Longarm's own. A Brawler adds 25 % to the damage of the four techniques that hit. Cooldowns and times are in seconds. Reaching Fist, Long Grab and Arm Sling, with nobody in sight, cost only a short wait of 0.5 s.

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/reaching-fist.png){ .fruit-icon } [Reaching Fist](#reaching-fist) | 500 Doriki, 2 martial arts points | |
| ![](abilities/long-grab.png){ .fruit-icon } [Long Grab](#long-grab) | 1,500 Doriki, 3 martial arts points | Reaching Fist |
| ![](abilities/arm-sling.png){ .fruit-icon } [Arm Sling](#arm-sling) | 3,000 Doriki, 5 martial arts points | Reaching Fist |
| ![](abilities/arm-vault.png){ .fruit-icon } [Arm Vault](#arm-vault) | 2,500 Doriki, 4 martial arts points | Long Grab |
| ![](abilities/wide-sweep.png){ .fruit-icon } [Wide Sweep](#wide-sweep) | 5,000 Doriki, 8 martial arts points | Long Grab and Arm Sling |

### Reaching Fist { #reaching-fist }

![](abilities/reaching-fist.png){ .ability-icon } *Active, Longarm Tribe*

The user's long arm shoots out at the enemy they look at, far off, and the fist hits it and pushes it on a little. One body only. With nobody in sight it does not go, and only the short wait is paid.

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 10 (12.5 as a Brawler) |
| Range | 7 blocks (line) |

### Long Grab { #long-grab }

![](abilities/long-grab.png){ .ability-icon } *Active, Longarm Tribe*

The user's long arm takes hold of the enemy they look at, far off, and brings it back before them (about 1.5 blocks away), slowed for a moment. A body more than 1.5 times the user's height is too heavy to bring: it is only hit and slowed. The base mod's grab rules hold: a body that blocks with a shield, guards or dodges is not taken (a shield's sound, and the full cooldown).

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 4 (5 as a Brawler) |
| Range | 10 blocks (line) |
| Slowed | Slowness II for 1.5 s |
| Brings back | a body up to 1.5 times the user's height (2.7 blocks for a Longarm) |

### Arm Sling { #arm-sling }

![](abilities/arm-sling.png){ .ability-icon } *Active, Longarm Tribe*

The user's long arm seizes the enemy they look at, far off, and holds it up at arm's length before them, just over the line of their look, so it swings round as they turn and they aim with it. Used again, or when the time runs out, it is hurled where they look and is hurt once when it slams into a wall or lands. Aimed down, it is driven into the ground.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Hold | up to 1.5 s |
| Damage | 4 at the catch, 10 at the slam (5 and 12.5 as a Brawler) |
| Range | 10 blocks (line) |
| Thrown | about 12 blocks on flat ground (about 15 as a Brawler) |

- **Too heavy**: a body more than 1.5 times the user's height (bosses included) is not taken: it takes the catch's blow where it stands, and the full cooldown follows.
- **Refused**: a body that blocks with a shield, guards or dodges is not taken, and the full cooldown follows. With nobody in sight, only the short wait.
- **Breaking free**: one blow of the held body that lands on the user sets it free. A held player sees how many seconds are left. *Since 1.2.0, on Minecraft 1.21.1*, a held body that starts to dodge or turns to its element gets free without being thrown, and the full cooldown follows. With Hardening Haki active, the user keeps hold of a Logia.
- **Water**: a body that lands in water is not slammed; it only took the catch's blow. The slam's damage grows with the thrower's size, and is not dealt inside an area that forbids the technique.

### Arm Vault { #arm-vault }

![](abilities/arm-vault.png){ .ability-icon } *Active, Longarm Tribe*

The user's long arms grip the solid block they look at, far off (ground, wall or ceiling), and fling them to it, fast. At the grip they let go with a push forward and a small hop, so the body flies on about 5 blocks instead of stopping dead (at a wall, the hop carries it up the wall). With nothing in reach, or a grip right at their feet, the arms push on the ground they stand on and **spring** them straight ahead instead. No blow: it is a move. The landing does not hurt them.

| Stat | Value |
|---|---|
| Cooldown | 8 s, from the let-go |
| Range | 20 blocks to the grip (25 as a Brawler) |
| Pull | 2.5 blocks a tick (50 blocks a second) |
| Flies on past the grip | about 5 blocks |
| Spring off the ground | about 10 blocks ahead (about 12.5 as a Brawler) |
| Landing | unhurt for 5 s after the press |

- It starts at the press: no wind-up. **Pressed again** during the pull, the arms let go there.
- The spring needs the ground under the user (1.5 blocks at most below the feet): in the air with nothing to grip, it is refused for the short wait.
- The reach and the spring grow with a big body, as its other moves do; the pull's speed stays 2.5 blocks a tick.

### Wide Sweep { #wide-sweep }

![](abilities/wide-sweep.png){ .ability-icon } *Active, Longarm Tribe*

The user swings a long arm flat all the way round, turning on the spot: every enemy around is hit and thrown away.

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | 8 (10 as a Brawler) |
| Range | 5 blocks around |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Arm Vault](animations/longarm-arm-vault.webp){ loading=lazy }
      <figcaption>Arm Vault</figcaption>
    </figure>
    <figure markdown="span">
      ![Long Grab](animations/longarm-long-grab.webp){ loading=lazy }
      <figcaption>Long Grab</figcaption>
    </figure>
    <figure markdown="span">
      ![Reaching Fist](animations/longarm-reaching-fist.webp){ loading=lazy }
      <figcaption>Reaching Fist</figcaption>
    </figure>
    <figure markdown="span">
      ![Wide Sweep](animations/longarm-wide-sweep.webp){ loading=lazy }
      <figcaption>Wide Sweep</figcaption>
    </figure>
    </div>
<!-- /animations -->

## NPCs { #npcs }

The base mod's generic fighters may be born Longarms ([chances and settings](configuration.md#npcs)): 0.5 % of the pirates (and of the factions with no file of their own), 0.05 % of the Marines, of the bandits and bounty hunters and of the Revolutionary Army, times `npcRaceScale`. A Longarm NPC has Longarm Blood and uses all five techniques:

| Technique | When an NPC uses it |
|---|---|
| Reaching Fist | its target 2 to 7 blocks away |
| Long Grab | its target 4 to 10 blocks away |
| Arm Sling | its target 4 to 10 blocks away; it throws after 1 s |
| Wide Sweep | 2 enemies or more within 5 blocks |
| Arm Vault | to leap at its target, 4 to 15 blocks away |

By command, `/ability unlock_group` gives the whole kit with the group `racenomi:longarm`.
