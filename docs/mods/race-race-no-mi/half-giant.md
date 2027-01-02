---
tags:
  - half giant
  - half-giant
  - giant
  - size
---

# Half Giant

![](icons/half-giant.png){ .mod-icon }

*Born of a giant and a man, two to three times a man's height: small enough, they still ride, sail and sleep as men; bigger, they live as giants.*

| | |
|---|---|
| **Size** | 2 to 3, picked on the slider by steps of 0.125: 3.6 to 5.4 blocks high, 1.2 to 1.8 wide |
| **Passive** | Half-Giant Blood, stronger the bigger the body |
| **Techniques** | 2, the giants' Stomp and Giant's Grip |
| **In the abilities menu** | ![](icons/half-giant-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | Half Giants count as humans |

*Since 1.0.0.* A Half Giant is a main race of the character creator: the player's own skin on a man's body made bigger, at the size the player picks, from 2 to 3. Reach, blows, health, strides and techniques grow with it, through [AkumaLib](../../akumalib/index.md)'s size system. A Half Giant counts as a human for the base mod (its race checks, and the human price in the abilities tree).

The size picked decides how they live: **up to 2.125, in a man's world**; **from 2.25, in a giant's**. The size of a Devil Fruit form does not change it: only the size picked counts.

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Half Giant beside a villager, in game](ingame/body-half-giant.webp){ loading=lazy }
      <figcaption>Half Giant</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Half Giant race](ingame/book-half-giant.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Half Giant](ingame/sheet-half-giant.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## Sizes { #sizes }

| Size | Height x width | World | Hunched | Blocks by zones |
|---|---|---|---|---|
| 2 | 3.6 x 1.2 | a man's | 1.8 high, shoulders 0.625 | 2x2x2 |
| 2.125 | 3.83 x 1.28 | a man's | 1.91 high, shoulders 0.625 | 2x2x2 |
| 2.25 | 4.05 x 1.35 | a giant's | 2.03 high; on all fours 1.35 | 2x2x2 |
| 2.375 | 4.28 x 1.43 | a giant's | 2.14 high; on all fours 1.43 | 2x2x2 |
| 2.5 | 4.5 x 1.5 | a giant's | 2.25 high; on all fours 1.5 | 3x3x3 |
| 2.625 to 3 | 4.73 x 1.58 to 5.4 x 1.8 | a giant's | half the height; on all fours a third | 3x3x3 |

## A man's world: size 2 and 2.125 { #man-sized }

- **Doors**: **hold sneak** and they hunch to half their height (1.8 blocks at size 2, 1.91 at 2.125), with shoulders narrowed to 0.625: they go through a 1 x 2 door, down the middle of an open one. A roof too low for them keeps the hunch on. The crawl is the game's own, with the same narrow shoulders.
- Hunched, they walk at half their speed, and their techniques reach and hit only as much as a man's.
- **Mounts**: they ride a horse, a boat, a minecart and every other vanilla mount, as a man.
- **Sleep**: in a man's bed.

## A giant's world: size 2.25 to 3 { #giant-sized }

- **Low roofs**: the giants' posture. Under a roof too low, or with **shift**, they **hunch** to half their height, walking at 0.6 of their speed, and their techniques reach and hit only as much as a man's. Lower still, they go **on all fours**, a third of their height, at 0.3 of their speed, with **no technique** (the passive goes on). Hunched they are still over 2 blocks high: a man's door is too small.
- **Mounts**: no vanilla mount (horse, boat, minecart...): they cannot get on one and get off one they ride. Mods' own mounts and players are not touched. The limit is AkumaLib's `mountMaxSize` setting (2.125).
- **Sleep**: a man's bed is too small. They sleep on a **couch**, as the giants: a 3x3 of **hay bales** or **wool** (tag `racenomi:giant_bedding`), clicked with an empty hand. The bed's rules stay (at night, no monster near), with room to lie down above the couch: 1.25 times their height long (about 5.1 blocks at size 2.25, 6.75 at size 3), 3 wide and 2 high. The couch becomes their respawn point. A server that turns the couch off (`giantCouch`) gives them the man's bed back. See [the giants' couch](giants.md).

## At every size { #every-size }

- **Blocks by zones**: the giants' hands. A Half Giant **breaks a 2x2x2** under size 2.5 and a **3x3x3** from it: the square of the face they aim at (a 2x2 holds the block aimed at and goes down from it on a wall) and the layers behind. They **place** the same zone, growing out of the face toward them, one item per block placed. Blocks with something inside (chests, furnaces...) are never taken in a zone. The **G** key (Controls: "Giant: zones / precision") switches to one block at a time. Zones follow the base mod's ability griefing setting and its protected areas, and a server can turn them off (`giantAreaBlocks`). Details on the [Giants](giants.md) page.
- **Leaves and bamboo** let them through without breaking (tag `racenomi:giant_passes_through`).
- What stays a **man's**: vines hold them up, cobwebs and sweet berry bushes slow them (the bushes hurt), they swim rather than wade, and a nether portal takes them as it takes a man. They carry nobody on their shoulder (Shoulder Carry is the giants').
- **Steps**: as any body taller than a man, they step over a quarter of their height (AkumaLib's `stepHeight` setting): 0.9 blocks at size 2, a whole block from size 2.25, 1.35 at size 3.
- **The body**, by AkumaLib's size settings (defaults): max health x1.41 at size 2 to x1.73 at size 3; a jump of 2.5 to 3.75 blocks; falls of 6 to 9 blocks unhurt; a walk a little slower than a man's (divided by 1.06 to 1.10).

## Half-Giant Blood { #half-giant-blood }

![](abilities/half-giant-blood.png){ .ability-icon } *Passive, Half Giant*

The giant's half of the user's blood: they swing faster, take blows better and hit harder when near defeat, and the bigger their body the more.

| Stat | Size 2 | Size 2.125 | Size 2.5 | Size 3 |
|---|---|---|---|---|
| Toughness | +1 | +1.13 | +1.5 | +2 |
| Knockback resistance | none | +3.1 % | +12.5 % | +25 % |
| Attack speed | +10 % | +10 % | +10 % | +10 % |
| Damage under 30 % health | +10 % | +10.6 % | +12.5 % | +15 % |

- Each step of the slider (0.125) adds an eighth of the way from size 2's figures to size 3's. The tooltip shows the figures at the holder's own size.
- The blow under 30 % health is the giants' Pride of Elbaf blow, at the Half Giant's own share: weakness and despair still take hold of a Half Giant.

## Lineage Factor { #lineage }

![](abilities/half-giant-lineage.png){ .ability-icon } *Trait, Half-Giant Lineage*

The race's [Lineage Factor](index.md#lineage-factor) gives the giant's half of the blood, never the size: size 2's figures, **+1 toughness**, **+10 % attack speed** and **+10 % damage under 30 % health**. No knockback resistance.

## Techniques

A Half Giant has the giants' first two techniques, **Stomp** and **Giant's Grip**: the same nodes of the giants' branch in the abilities tree (Stomp first, then Giant's Grip), shown to giants and Half Giants alike ("Giant or Half Giant"). A Half Giant does not see the rest of the giants' branch.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1: a Half Giant's grow with their size (below). With the base mod's Swordsman style, both techniques hit 25 % harder. Cooldowns and times are in seconds.

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/giant-stomp.png){ .fruit-icon } [Stomp](#stomp) | 500 Doriki, 2 martial arts points | |
| ![](abilities/giant-grip.png){ .fruit-icon } [Giant's Grip](#giants-grip) | 1,500 Doriki, 3 martial arts points | Stomp |

### Stomp { #stomp }

![](abilities/giant-stomp.png){ .ability-icon } *Active, giants and Half Giants*

The user brings their foot down: the ground shakes around them, and those at their feet are hurt and thrown up and back. The area grows with their size.

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 10 (12.5 as a Swordsman) |
| Range | 4 blocks around |

### Giant's Grip { #giants-grip }

![](abilities/giant-grip.png){ .ability-icon } *Active, giants and Half Giants*

The user takes a body in their fist and holds it before their chest. Used again, it is thrown where they look and is hurt when it slams into a wall, the ground or another body. The time running out drops it.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | up to 5 s |
| Reach | 3 blocks |
| Damage | 10 when the thrown body slams into something (12.5 as a Swordsman) |
| Lets go | once the held body has dealt them 8 damage |
| Holds | a body up to 2 blocks high (a man, a zombie, a villager), or up to half the user's height when that is more: 2.7 blocks at size 3 |

- **A man's body at any size**: every Half Giant, even the smallest (3.6 blocks, whose half is 1.8), holds a player, a zombie or a villager.
- **Two bodies**: from size 2.25 the fist takes a second body beside the first (the one nearest the line of sight, no farther than the first), as every big body's grab does.
- *Since 1.2.0, on Minecraft 1.21.1*, a held body that starts to dodge or turns to its element gets free without being thrown, and the full cooldown follows. With Hardening Haki active, the user keeps hold of a Logia.
- A body that blocks with a shield, guards or dodges cannot be taken. The slam is not dealt inside an area that forbids the technique.

### What follows the size { #size }

| Size | Damage and reach | Cooldowns | Stomp | Giant's Grip |
|---|---|---|---|---|
| 2 | x1.41 | x1.16 | 14.1 damage, 5.7 blocks around, 11.6 s | 14.1 at the slam, 17.4 s |
| 2.5 | x1.58 | x1.22 | 15.8 damage, 6.3 blocks around, 12.2 s | 15.8 at the slam, 18.3 s |
| 3 | x1.73 | x1.27 | 17.3 damage, 6.9 blocks around, 12.7 s | 17.3 at the slam, 19 s |

Hunched (or at a man's size, hunched to a door), the techniques reach and hit as a man's: the figures of size 1.

## NPCs { #npcs }

The base mod's generic fighters may be born Half Giants ([chances and settings](configuration.md#npcs)): 0.5 % of the factions with no file of their own, 0.05 % of the pirates, of the Marines, of the bandits and bounty hunters and of the Revolutionary Army, times `npcRaceScale`. A Half Giant NPC draws its size once on the slider, as a player could pick it, then shrinks step by step while its body would not fit where it stands (none is drawn where the server turned AkumaLib's slider off). It has Half-Giant Blood and uses:

| Technique | When an NPC uses it |
|---|---|
| Stomp | an enemy within 4 blocks |
| Giant's Grip | its target within 3 blocks; it throws after 1 s |

By command, `/ability unlock_group` gives the kit with the group `racenomi:half_giant`.
