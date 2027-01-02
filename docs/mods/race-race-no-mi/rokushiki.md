---
tags:
  - rokushiki
  - human
  - techniques
  - npc
---

# Rokushiki

![](abilities/rokuogan.png){ .mod-icon }

*The Marines' six martial arts, and the two that crown them: since 1.0.0 nobody knows them by birth, humans included. A Marine instructor teaches them after a trial, and the art's mark opens the whole branch in the abilities tree.*

| | |
|---|---|
| **Who may learn** | everyone, every race |
| **Taught by** | a Rokushiki Instructor (in the base mod's Marine bases), or a player who knows the art |
| **To begin the trial** | 1,000 Doriki and [5,000 belly by default](configuration.md#masters-fee) (no belly when a player teaches) |
| **The trial** | The Rokushiki Initiation: bring down 20 enemies bare-handed, 5 of them while running |
| **Techniques** | 8 (Soru, Tekkai, Geppo, Kamisori, Shigan, Kami-E, Rankyaku, Rokuogan), and 3 variants (Tekkai Gō, Rankyaku Ran, Shigan Ōren) |
| **Price** | the human price for humans and the races that count as humans, x1.5 the training points for the others |
| **Humans** | every Rokushiki cooldown 15 % shorter ([Human Will](humans.md#human-will)) |

Race Race no Mi reworks the base mod's Rokushiki in place: the same eight techniques, under the same names, but taught, with new poses, new icons, some new numbers, and three variants of its own. A player who already had a Rokushiki technique keeps it (see [Old worlds](#old-worlds)).

## Learning the art { #learning }

The Rokushiki is **one art with one mark**. Nobody is born to it: a human has to learn it as much as a fishman or a giant. Once a player bears the mark, every Rokushiki node of the abilities tree is open to them, each at its own price (Doriki and training points, below). Without the mark, the nodes stay closed, and their tooltip says "Requires knowing Rokushiki".

### The instructor { #instructor }

The **Rokushiki Instructor** is a Marine in a Marine's uniform: his skin is one of the base mod's Marine skins, picked at random. He belongs to the Marines' faction and stands a man's size (0.6 wide, 1.95 high).

- **Where he is met**: in the base mod's **Marine bases**, small and large. Every 30 seconds, for each player standing inside such a base, there is a 35 % chance that an instructor arrives: he is placed on the ground 12 to 24 blocks from the player, never in water, and only if no instructor is already within 64 blocks.
- **How long he stays**: like the base mod's own trainers, he is kept while a player is within 200 blocks, and goes when nobody is near.
- **By an egg** (*since 1.1.1*): in creative mode, the **Rokushiki Instructor Spawn Egg** sets one down, from the Race Race no Mi tab or the game's Spawn Eggs tab. An instructor set down by an egg, by hand or from a dispenser, stays for good.
- **Talking to him**: right-click him. He opens the base mod's trainer window, with his one trial, **The Rokushiki Initiation**, if the player may begin it: a player who does not know the art yet, has **1,000 Doriki** or more and can pay the fee, **5,000 belly** by default. A trial under way stays in his list, so that any instructor takes it back.
- **The fee** is taken when the trial begins, once: a trial dropped and taken again is not paid twice. A player who cannot pay is not started. *Since 1.2.0, on Minecraft 1.21.1*, the server sets the amount, 0 for a free trial: [the masters' fee](configuration.md#masters-fee).

| Stat | Value |
|---|---|
| Health | 200 |
| Armor | 12 |
| Toughness | 10 |
| Attack damage | 6 |
| Doriki | 4,000 |
| Speed | 0.3 |
| Follow range | 60 blocks |

He does not attack first: struck, he fights back, with the art (see [The instructor in a fight](#instructor-fight)).

### The trial { #trial }

**The Rokushiki Initiation** asks for two things, both with an **empty hand**:

| Objective | Count |
|---|---|
| Bring down enemies bare-handed | 20 |
| Bring down enemies bare-handed while running | 5 |

Bring the finished trial back to any Rokushiki Instructor: when it is turned in, the player bears the **mark of the Rokushiki**, kept through death.

### A player who teaches { #player-teacher }

Any player who knows the art can teach it to another player, who must agree. The student then takes **the same trial, with no fee**, and the trial turns itself in as soon as it is done: no need to go back to anyone.

- **The gesture**: the teacher crouches and right-clicks the student with an empty hand. The student accepts by crouching and right-clicking back, or with the **[Accept]** link in the chat. The offer lasts one minute.
- **The command**, as a fallback: `/akumalib art teach <student> racenomi:rokushiki`, and `/akumalib art accept` for the student.
- Either way, the student must be within 8 blocks, must not know the art yet, and must have the 1,000 Doriki.
- **Operators** (level 2) skip the trial: `/akumalib art grant <player> racenomi:rokushiki` sets the mark, `/akumalib art revoke <player> racenomi:rokushiki` takes it back. Taking the mark back does not take away the techniques already bought: it only closes the nodes not bought yet.

### Old worlds { #old-worlds }

Before 1.0.0, the Rokushiki was the base mod's, bought in the tree without a teacher. Nothing is taken from a player who already holds a technique. The first time a player logs in with this version, a player who holds **any** Rokushiki technique gets the mark at once: they keep what they had and can buy the rest with no trial. This is looked at **once per player**: a technique given later by a command does not set the mark.

### The race sheet { #race-sheet }

The race sheet (the **Race** plank of the base mod's character screen) lists, under **Arts known**, the Rokushiki and how it was learned ("mark from an instructor"), then the six base techniques (Soru, Tekkai, Geppo, Rankyaku, Shigan, Kami-E), each with the **number of times the player has used it**, kept live.

- A use counts when the technique starts. The press that turns Tekkai off, the release of a charge, or a press the game refuses count nothing.
- Only players are counted.
- The count opens nothing: Rokuogan asks for the six nodes, not for uses (below).

## Techniques { #techniques }

In the abilities tree, the base mod's Rokushiki branch, every node asking for the art's mark on top of its own price:

- **Soru**, **Tekkai**, **Geppo**, **Shigan**, **Kami-E** and **Rankyaku** have no other node before them.
- **Kamisori** comes after Soru and Geppo.
- **Rokuogan** comes after the six: Soru, Tekkai, Geppo, Rankyaku, Shigan and Kami-E. It opens **once the six are bought**: no number of uses is asked.
- The three variants each come after their base technique: **Tekkai Gō** after Tekkai, **Rankyaku Ran** after Rankyaku, **Shigan Ōren** after Shigan.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1. Cooldowns and times are in seconds. A figure marked *base mod* is Mine Mine no Mi's own, unchanged by Race Race no Mi. The prices are those of a human or a race that counts as human: every other race pays **1.5 times the training points** (the same Doriki), as in the base mod.

| Technique | Doriki | Training points | Comes after | Cooldown | Cooldown, human |
|---|---|---|---|---|---|
| ![](abilities/soru.png){ .fruit-icon } [Soru](#soru) | 500 | 2 martial arts | | 0.5 between dashes, 10 after the fifth | 0.425, 8.5 |
| ![](abilities/tekkai.png){ .fruit-icon } [Tekkai](#tekkai) | 1,000 | 3 martial arts | | 3, plus the time held (3 to 13) | 2.55 to 11.05 |
| ![](abilities/geppo.png){ .fruit-icon } [Geppo](#geppo) | 1,250 | 5 martial arts | | 0.5 between jumps, 2.5 for each jump once landed | 0.425, 2.125 a jump |
| ![](abilities/kamisori.png){ .fruit-icon } [Kamisori](#kamisori) | 1,750 | 3 martial arts | Soru and Geppo | 8 | 6.8 |
| ![](abilities/shigan.png){ .fruit-icon } [Shigan](#shigan) | 3,000 | 5 martial arts | | 8 | 6.8 |
| ![](abilities/kami-e.png){ .fruit-icon } [Kami-E](#kami-e) | 3,600 | 10 martial arts | | 5 to 20 | 4.25 to 17 |
| ![](abilities/rankyaku.png){ .fruit-icon } [Rankyaku](#rankyaku) | 5,000 | 1 martial arts, 4 accuracy | | 12 | 10.2 |
| ![](abilities/rokuogan.png){ .fruit-icon } [Rokuogan](#rokuogan) | 9,000 | 10 martial arts | the six | 25 | 21.25 |
| ![](abilities/tekkai-go.png){ .fruit-icon } [Tekkai Gō](#tekkai-go) | 2,000 | 4 martial arts | Tekkai | 6, plus the time held (6 to 10) | 5.1 to 8.5 |
| ![](abilities/rankyaku-ran.png){ .fruit-icon } [Rankyaku Ran](#rankyaku-ran) | 6,500 | 2 martial arts, 5 accuracy | Rankyaku | 12 | 10.2 |
| ![](abilities/shigan-oren.png){ .fruit-icon } [Shigan Ōren](#shigan-oren) | 4,000 | 6 martial arts | Shigan | 16 | 13.6 |

**Humans cool faster.** A human's Rokushiki cooldowns are 15 % shorter (x0.85), on all eleven techniques: the last column. Only the base mod's own humans have it, through [Human Will](humans.md#human-will): the races that count as humans pay the human price but cool as everyone else.

**A variant shares its cooldown with its base technique**: using Tekkai Gō puts Tekkai on the same cooldown, and the other way round. The same for Rankyaku and Rankyaku Ran, and for Shigan and Shigan Ōren.

### Soru { #soru }

![](abilities/soru.png){ .ability-icon } *Active, Rokushiki*

The user moves at very high speed in bursts: up to five dashes in a row, then a longer wait. They vanish for a moment as they go. Leant far forward with the arms swept back, and a ring of air where they leave.

| Stat | Value |
|---|---|
| Dashes in a row | 5 *(base mod)* |
| Cooldown | 0.5 between dashes, 10 after the fifth *(base mod)* |

### Tekkai { #tekkai }

![](abilities/tekkai.png){ .ability-icon } *Active, Rokushiki*

The user hardens their body and takes less from each blow. Two modes (Alt):

- **Heavy** ![](abilities/tekkai.png){ .fruit-icon }: they cannot move, and take the most off each blow. Once the blows taken add up to 40, counted as they come in, the stance gives way: the next blows go through in full.
- **Walk** ![](abilities/tekkai-walk.png){ .fruit-icon }: they can move, take less off each blow, and the stance never gives way.

| Stat | Value |
|---|---|
| Damage taken off each blow | 60 % still / 25 % walking |
| Gives way | after 40 in all / never |
| Held | up to 10 *(base mod)* |
| Cooldown | 3, plus the time held *(base mod)* |

The base mod's Tekkai took 40 % off each blow standing still, and 10 off each blow walking, giving way past 30. Rokuogan goes through it.

### Geppo { #geppo }

![](abilities/geppo.png){ .ability-icon } *Active, Rokushiki*

The user kicks the air beneath them and jumps again in mid-air, up to six times. The fall that follows does no damage.

| Stat | Value |
|---|---|
| Jumps | 6 *(base mod)* |
| Cooldown | 0.5 between jumps; once back on the ground for half a second, 2.5 for each jump used *(base mod)* |

### Kamisori { #kamisori }

![](abilities/kamisori.png){ .ability-icon } *Active, Rokushiki*

Geppo and Soru together: the user zigzags through the air at very high speed for two seconds, a new bound every 0.2 seconds, vanishing as they go.

| Stat | Value |
|---|---|
| Held | 2 *(base mod)* |
| Cooldown | 8 |

The base mod's cooldown was 15 seconds, for a move without a blow; its tooltip gave no line at all, it now shows its cooldown and its time.

### Shigan { #shigan }

![](abilities/shigan.png){ .ability-icon } *Active, Rokushiki*

The user's next blow is a finger thrust that pierces: the technique's damage is added to that blow. Ready until the blow lands. A forefinger driven straight out, the body behind it, and a glint where it strikes. Armament Haki adds to it.

| Stat | Value |
|---|---|
| Damage | 10, added to the blow *(base mod)* |
| Ready | until the blow lands |
| Cooldown | 8 *(base mod)* |

### Kami-E { #kami-e }

![](abilities/kami-e.png){ .ability-icon } *Active, Rokushiki*

The user's body goes as supple as paper, and slips aside from the blows. Held up to three seconds, during which each blow (a fist, a blade, a club, an arrow, a bullet, a projectile) is dodged whole. After each dodge, nothing touches them for half a second. Explosions, shockwaves and unavoidable damage are not dodged.

| Stat | Value |
|---|---|
| Held | up to 3 *(base mod)* |
| Protection after a dodge | 0.5 *(base mod)* |
| Cooldown | 5, plus 5 for each second held and 0.25 for each blow dodged, at most 20 *(base mod)* |

### Rankyaku { #rankyaku }

![](abilities/rankyaku.png){ .ability-icon } *Active, Rokushiki*

The user kicks at very high speed and launches a blade of air that flies straight, cuts through every body on its way, and bursts where it meets a block. The right leg swung up and across, high, the arms out against it. Armament Haki imbues it.

| Stat | Value |
|---|---|
| Damage | 16 *(base mod)* |
| Range | about 130 blocks (line) *(base mod)* |
| Burst on a block | 3 blocks around; the base mod's tooltip shows 15 for its damage |
| Cooldown | 12 *(base mod)* |

### Rokuogan { #rokuogan }

![](abilities/rokuogan.png){ .ability-icon } *Active, Rokushiki*

The ultimate technique: the user sets both fists against the target and sends their whole strength through it. The next blow is Rokuogan, ready until it lands. The one struck takes the blow; a shock wave then goes on through every body behind it, "from the inside": it goes through **all armor**, and through **Tekkai's and Tekkai Gō's guard**.

| Stat | Value |
|---|---|
| Damage of the blow | 40, added to the blow |
| Damage of the wave | 16, to each body behind the one struck, through all armor |
| Wave | 7 blocks ahead of the user, 1.5 blocks on each side |
| Ready | until the blow lands |
| Cooldown | 25 |

The base mod's Rokuogan hit for 24 every 35 seconds, and its wave hurt nobody: the last technique of the tree was the weakest. Opens once the six base techniques are bought (Soru, Tekkai, Geppo, Rankyaku, Shigan, Kami-E), as in the base mod.

### Tekkai Gō { #tekkai-go }

![](abilities/tekkai-go.png){ .ability-icon } *Active, Rokushiki variant*

The hardest Tekkai: the whole body tensed, standing still, braced. No blow moves the user: no knockback at all. Afterwards the body is slow for a while.

| Stat | Value |
|---|---|
| Damage taken off each blow | 90 % |
| Gives way | after 80 in all |
| Held | up to 4 |
| Afterwards | Slowness II, 3 |
| Cooldown | 6, plus the time held |

Shares its cooldown with Tekkai. Rokuogan goes through it.

### Rankyaku Ran { #rankyaku-ran }

![](abilities/rankyaku-ran.png){ .ability-icon } *Active, Rokushiki variant*

The user kicks with both legs in turn, very fast, and sends a volley of six small blades of air, swept from left to right over a fan. Each blade cuts the first body it meets, and all the blades of a volley land (none is lost to the target's moment of invulnerability). Where a blade meets a block, it cuts a small notch about a block deep, under the same rules as Rankyaku's (the base mod's Ability Griefing and protected areas); the notch hurts no one. On the ground or in the air. Armament Haki imbues it.

| Stat | Value |
|---|---|
| Blades | 6, one every 0.1 |
| Fan | 20 degrees |
| Damage | 4.8 a blade (28.8 if all six land) |
| Range | 40 blocks (line) |
| Cooldown | 12 |

Shares its cooldown with Rankyaku.

### Shigan Ōren { #shigan-oren }

![](abilities/shigan-oren.png){ .ability-icon } *Active, Rokushiki variant*

The user thrusts one finger into the nearest enemy in front of them, again and again, very fast. When that enemy falls, the series goes on to the next nearest within reach, and ends with no one left. A thrust does not push, so the series stays on its target. With no enemy within reach, the press does nothing and costs half a second. Armament Haki adds to it, as to Shigan.

| Stat | Value |
|---|---|
| Thrusts | 8, one every 0.15 |
| Damage | 3.2 a thrust (25.6 if all eight land) |
| Reach | 3 blocks (line) |
| Cooldown | 16 |

Shares its cooldown with Shigan.

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Rankyaku](animations/rokushiki-rankyaku.webp){ loading=lazy }
      <figcaption>Rankyaku</figcaption>
    </figure>
    <figure markdown="span">
      ![Rankyaku Ran](animations/rokushiki-rankyaku-ran.webp){ loading=lazy }
      <figcaption>Rankyaku Ran</figcaption>
    </figure>
    <figure markdown="span">
      ![Rokuogan](animations/rokushiki-rokuogan.webp){ loading=lazy }
      <figcaption>Rokuogan</figcaption>
    </figure>
    <figure markdown="span">
      ![Shigan](animations/rokushiki-shigan.webp){ loading=lazy }
      <figcaption>Shigan</figcaption>
    </figure>
    <figure markdown="span">
      ![Shigan Ōren](animations/rokushiki-shigan-oren.webp){ loading=lazy }
      <figcaption>Shigan Ōren</figcaption>
    </figure>
    <figure markdown="span">
      ![Soru](animations/rokushiki-soru.webp){ loading=lazy }
      <figcaption>Soru</figcaption>
    </figure>
    <figure markdown="span">
      ![Tekkai Gō](animations/rokushiki-tekkai-go.webp){ loading=lazy }
      <figcaption>Tekkai Gō</figcaption>
    </figure>
    </div>
<!-- /animations -->

## The instructor in a fight { #instructor-fight }

An art's teacher fights with his art's own techniques: the Rokushiki Instructor does not attack first, but struck, he turns on whoever struck him and uses:

| Technique | When |
|---|---|
| Soru | to dash at his target |
| Shigan, Rokuogan | his target within 2.5 blocks |
| Shigan Ōren | his target within 3 blocks |
| Tekkai | his target within 3 blocks |
| Tekkai Gō | his target within 3 blocks, once he is down to half his health or less (before Tekkai, with which it shares its cooldown) |
| Kami-E | his target within 3 blocks |
| Rankyaku | his target 3 to 16 blocks away |
| Rankyaku Ran | his target 3 to 20 blocks away |

He never uses Geppo nor Kamisori. Like every NPC's, his techniques are paced by AkumaLib: longer cooldowns than a player's, and a pause between two techniques.

## NPCs who use Rokushiki { #npcs }

- **The Rokushiki Instructor**, above: all of the art but Geppo and Kamisori.
- **Captains** (pirate, Marine, bandit leader) and **notorious NPCs** (vice admiral, notorious captain) of the base mod: AkumaLib has each one draw how many Rokushiki it knows, 0 to 3 (a notorious NPC 2 at most), and use them from time to time, with longer cooldowns than a player's. A captain draws from Soru, Shigan, Tekkai, Rankyaku and Kami-E; a notorious NPC from Soru, Shigan, Tekkai, Rankyaku, Geppo and Kami-E. The weights and cooldowns are a server setting: see [Fewer Rokushiki for captains and notorious NPCs](../../akumalib/utilities/npc-fruits.md#readable-fights-against-npcs).
- **The base mod's named bosses** keep the kit and the cooldowns the base mod gives them.

Rokushiki an NPC uses are the same techniques as a player's: Tekkai and Tekkai Gō guard the same, and Rokuogan goes through them the same.
