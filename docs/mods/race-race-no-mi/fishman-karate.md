---
tags:
  - fishman-karate
  - karate
  - fishman
  - merfolk
  - wotan
  - master
  - trial
  - taught
  - jujutsu
---

# Fish-Man Karate

![](icons/fishman-karate.png){ .mod-icon }

*The fishmen's martial art: blows that strike through the water in the air and in the body. Fishmen and merfolk are born to it; anyone else must find a master and pass his trial.*

| | |
|---|---|
| **Born to it** | every [fishman](fishmen.md) (all seven sub-races) and every [merfolk](merfolk.md) |
| **Taught** | every other race, by a **Fishman Karate Master** or by a player who knows the art, after a trial |
| **Trial** | 30 unarmed blows, 10 of them standing in water; at least 1,000 Doriki |
| **Master's fee** | [5,000 belly by default](configuration.md#masters-fee), paid once (a player teaches for free) |
| **Techniques** | 14 a player can buy (12 of the art, Two Fish Engine and Shark on Tooth), and 3 more used by NPCs only |
| **Taught student** | pays 1.5 times the points and gets half the water bonus |

Since 1.0.0, Fish-Man Karate is an **art that is taught**. Before, five of the base mod's techniques (Uchimizu, Kachiage Haisoku, Samehada Shotei, Karakusagawara Seiken and Pack of Sharks) were sold to every race at 1.5 times a fishman's price, Yarinami and Two Fish Engine to fishmen only. Now a race that is not born to the art must first learn it from a master, and Pack of Sharks is kept for those born to it. The mod also adds six techniques of its own: two punches anyone taught can learn (**Senmaigawara Seiken**, **Samegawara Seiken**), and four reserved to those born to the art (**Kairyu Ipponzeoi**, **Uzushio Ipponzeoi**, **Yabusame**, **Buraikan**). Every base mod technique of the art is redone after the canon, with new figures, poses and effects.

## Who has it { #who }

| Who | Learns the art | What they can buy | Price | Water bonus |
|---|---|---|---|---|
| **Fishmen** (any sub-race) and **merfolk** | born to it: no trial | every technique below (merfolk: not Two Fish Engine) | the technique's own | whole |
| **[Wotans](wotan.md)** | taught, like any student | once taught, **every** technique, the reserved ones included | x1.5 points | halved (see [Water bonus](#water-bonus)) |
| **Every other race** (humans, giants, Oni, minks...) | taught | the six **teachable** techniques only | x1.5 points | halved |

- **Teachable** techniques: Uchimizu, Kachiage Haisoku, Samehada Shotei, Karakusagawara Seiken, Senmaigawara Seiken, Samegawara Seiken. Their nodes say "Requires knowing Fish-Man Karate" to anyone who does not know the art yet.
- **Reserved** techniques: Pack of Sharks (Murasame), Yarinami, Yabusame, Kairyu Ipponzeoi, Uzushio Ipponzeoi, Buraikan. Their nodes read "Fishman or Merfolk, or a Wotan taught the art"; the tree shows Kairyu, Uzushio, Yabusame and Buraikan only to those who may buy them.
- **Two Fish Engine** stays the fishmen's (a swimmer's body): fishmen of every sub-race, and Wotans, who count as fishmen. Not the merfolk.
- **Shark on Tooth** is the Saw-shark's own: Saw-shark fishmen and Saw-shark Wotans buy it, art or not.
- A Wotan is **not** born to the art since 1.0.0, though he counts as a fishman everywhere else: he is taught as any student, then may learn the whole of it.
- A player who leaves the race (by the book or a command) loses the reserved techniques the mod adds and Shark on Tooth, points given back.

## The master { #master }

The **Fishman Karate Master** is a fishman in a white gi, open on the chest, with a black belt: pale blue skin, a shock of orange hair and a wide white grin.

**Where.** He comes to the player: every 30 seconds, a player standing in a **beach** biome or inside a village of [Cruise Cruise no Mi](../cruise/villages.md) has a 1 in 5 chance that a master walks up, placed on dry ground 12 to 24 blocks away, unless one is already within 96 blocks. He stays while a player is near (the base mod's rule for its trainers, about 200 blocks), so a trial is not lost by walking off a little, and goes once everyone is far away.

**By an egg** (*since 1.1.1*). In creative mode, the **Fishman Karate Master Spawn Egg** sets one down, from the Race Race no Mi tab or the game's Spawn Eggs tab. A master set down by an egg, by hand or from a dispenser, stays for good.

**In a fight.** He is a civilian and does not attack first. Struck, he fights back, and with the art: the base mod's ten Fish-Man Karate techniques and the mod's six, the reserved ones included (a master is born to it).

| Stat | Value |
|---|---|
| Health | 200 |
| Armour | 12 |
| Toughness | 10 |
| Attack damage | 6 |
| Doriki | 4,000 |
| Faction | Civilian |

## The trial { #trial }

1. **Right-click the master.** His window is the base mod's trainer window. It lists his trial, **Fish-Man Karate Initiation**, only if the player may begin it: they do not know the art yet, have at least **1,000 Doriki**, and can pay the fee, **5,000 belly** by default (or paid already). A born fishman or merfolk sees nothing to take.
2. **Begin it.** The fee is taken as the trial begins, once: a trial dropped and taken again is not paid twice. One who cannot pay is not started. *Since 1.2.0, on Minecraft 1.21.1*, the server sets the amount, 0 for a free trial: [the masters' fee](configuration.md#masters-fee).
3. **Land 30 unarmed blows** on any creature: struck by hand, with nothing in the main hand. Arrows, techniques and weapons do not count.
4. **Land 10 unarmed blows standing in water.**
5. **Turn it in** at a Fishman Karate Master: any master takes it back while it is under way, not only the one who gave it.
6. The player now bears the **mark** of Fish-Man Karate, and can buy the techniques open to them in the abilities tree.

### Learning from a player { #from-a-player }

A player who knows the art, born or taught, can teach it, with no fee:

- **Crouch, empty-handed, and right-click** the student, or type `/akumalib art teach <student> racenomi:fishman_karate`. The two must be within 8 blocks.
- The student has **60 seconds** to accept: click **[Accept]** in the chat, crouch and right-click the teacher back, or type `/akumalib art accept`.
- The student must meet the same terms (does not know the art, 1,000 Doriki, not in the trial already). The trial is the same, and it is **turned in by itself** once both counts are done.

## The mark { #mark }

The mark is what makes a player "taught". It is kept through death, and the player's client is told of it at login, at respawn and on a change of dimension.

- **Worlds that existed.** At their first login under 1.0.0, a player not born to the art who already holds one of the six teachable techniques gets the mark: they plainly learnt it before. Nothing is taken from them.
- **Wotans of older saves.** A Wotan who had bought any of the karate (when Wotans were born to it) is taught at login, free, and keeps every technique he bought, the reserved ones included. From then on he fights as a student (half the water bonus).
- **Operators.** `/akumalib art grant <player> racenomi:fishman_karate` sets the mark, `/akumalib art revoke <player> racenomi:fishman_karate` takes it (not the techniques bought with it). An art one is born to cannot be taken.

## Prices { #prices }

In the abilities tree the nodes of the art sit together. A born fishman or merfolk pays the first price; a taught student (a Wotan included) pays the second, 1.5 times as many points. The Doriki asked is the same for both.

| Technique | Doriki | Born | Taught | Comes after | Who |
|---|---|---|---|---|---|
| ![](abilities/uchimizu.png){ .fruit-icon } [Uchimizu](#uchimizu) | 800 | 1 martial arts, 2 accuracy points | 1.5 martial arts, 3 accuracy points | | teachable |
| ![](abilities/kachiage-haisoku.png){ .fruit-icon } [Kachiage Haisoku](#kachiage-haisoku) | 1,500 | 3 martial arts points | 4.5 | | teachable |
| ![](abilities/samehada-shotei.png){ .fruit-icon } [Samehada Shotei](#samehada-shotei) | 3,000 | 5 martial arts points | 7.5 | Kachiage Haisoku | teachable |
| ![](abilities/karakusagawara-seiken.png){ .fruit-icon } [Karakusagawara Seiken](#karakusagawara-seiken) | 7,500 | 10 martial arts points | 15 | Samehada Shotei | teachable |
| ![](abilities/senmaigawara-seiken.png){ .fruit-icon } [Senmaigawara Seiken](#senmaigawara-seiken) | 4,000 | 6 martial arts points | 9 | Kachiage Haisoku | teachable |
| ![](abilities/samegawara-seiken.png){ .fruit-icon } [Samegawara Seiken](#samegawara-seiken) | 6,000 | 8 martial arts points | 12 | Samehada Shotei | teachable |
| ![](abilities/pack-of-sharks.png){ .fruit-icon } [Pack of Sharks](#pack-of-sharks) | 5,000 | 1 martial arts, 4 accuracy points | 1.5 martial arts, 6 accuracy points | Uchimizu | reserved |
| ![](abilities/yarinami.png){ .fruit-icon } [Yarinami](#yarinami) | 5,500 | 10 accuracy points | 15 accuracy points | Pack of Sharks | reserved |
| ![](abilities/yabusame.png){ .fruit-icon } [Yabusame](#yabusame) | 6,500 | 10 martial arts points | 15 | Pack of Sharks | reserved |
| ![](abilities/kairyu-ipponzeoi.png){ .fruit-icon } [Kairyu Ipponzeoi](#kairyu-ipponzeoi) | 8,000 | 12 martial arts points | 18 | Yarinami | reserved |
| ![](abilities/uzushio-ipponzeoi.png){ .fruit-icon } [Uzushio Ipponzeoi](#uzushio-ipponzeoi) | 8,000 | 12 martial arts points | 18 | Karakusagawara Seiken | reserved |
| ![](abilities/buraikan.png){ .fruit-icon } [Buraikan](#buraikan) | 9,000 | 20 martial arts points | 30 | Kairyu Ipponzeoi and Uzushio Ipponzeoi | reserved |
| ![](abilities/two-fish-engine.png){ .fruit-icon } [Two Fish Engine](#two-fish-engine) | 2,000 | no points | no points | Pack of Sharks and Samehada Shotei | fishmen and Wotans |
| ![](abilities/shark-on-tooth.png){ .fruit-icon } [Shark on Tooth](#shark-on-tooth) | 1,500 | 3 martial arts points | 3 (no art needed) | | Saw-shark fishmen and Wotans |

Mizu Osu, Mizu Shuryudan and Mizu Taiho have no node: [NPCs only](#npc-only).

## Water bonus { #water-bonus }

Some techniques hit harder when the user **stands in water** (their body in water, or swimming through the ground with the Sui Sui no Mi's Free Swimming). Senmaigawara Seiken also counts the **target** standing in water. A taught student gets half the bonus on four of them: x2 becomes x1.5, x2.5 becomes x1.75. Their tooltip shows the bonus the reader gets.

| Technique | Born | Taught (Wotan included) |
|---|---|---|
| Uchimizu | x2 | x1.5 |
| Kachiage Haisoku | x2 | x1.5 |
| Karakusagawara Seiken | x2.5 | x1.75 |
| Senmaigawara Seiken | x2 | x1.5 |
| Pack of Sharks | x1.25 | x1.25 |
| Yarinami | x1.2 | x1.2 |

The other techniques have no water bonus.

## Techniques

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1: a fishman (1.25), a Wotan (3.5) or a giant hits harder and further, and waits a little longer ([What follows the size](#size)). Cooldowns and times are in seconds. A technique that finds nobody in reach (a punch, a kick, a throw) does not go off and cools only 0.5 s.

### Uchimizu { #uchimizu }

![](abilities/uchimizu.png){ .ability-icon } *Active, Fish-Man Karate, teachable*

The user flicks a single heavy drop of water, fast and straight. It goes through the first three bodies on its line, hurting each, and ends in the third. Where it hits a block it splashes, harmless.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 16 to each body; in water 32 (born), 24 (taught) |
| Range | about 32 blocks (line) |
| Bodies pierced | 3 |

- One drop a press (the base mod threw eight small ones with a wide spread, every 4 s).

### Kachiage Haisoku { #kachiage-haisoku }

![](abilities/kachiage-haisoku.png){ .ability-icon } *Active, Fish-Man Karate, teachable*

At once on the press, the user kicks the enemy in front under the chin with the instep and sends them up about 4 blocks, in a ring and a splash of water.

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 12; in water 24 (born), 18 (taught) |
| Range | 3 blocks |

- The base mod held a punch ready for up to 10 s; the kick now goes at once.

### Samehada Shotei { #samehada-shotei }

![](abilities/samehada-shotei.png){ .ability-icon } *Active, Fish-Man Karate, teachable*

The user holds both palms out, a film of water running over them. The first blow that lands in that time is stopped whole, and the guard drops. If it was a blow **by hand** (a punch, a sword held in hand), the palms send it back: the attacker is hurt and thrown back about 3 blocks, and the user is not pushed by the blow they turned aside.

| Stat | Value |
|---|---|
| Palms held out | 1.5 s |
| Damage sent back | half the blow, at least 15 |
| Cooldown | 3 s after a blow by hand turned aside; 8 s otherwise (no blow, or a blow from afar) |

- A blow from afar (an arrow, a shot, a technique) is stopped too, but sends nothing back.

### Karakusagawara Seiken { #karakusagawara-seiken }

![](abilities/karakusagawara-seiken.png){ .ability-icon } *Active, Fish-Man Karate, teachable*

The user draws the fist back to the hip while the air's vapour gathers before the chest, then punches the air: a wave goes through the water in the air and strikes everyone in a cone ahead, throwing them back about 5 blocks. Nobody behind or at the sides is touched.

| Stat | Value |
|---|---|
| Charge | 2 s |
| Cooldown | 15 s |
| Damage | 14 to each; in water 35 (born), 24.5 (taught) |
| Range | 10 blocks, a cone 70 degrees wide |

- The base mod struck all round, behind too, and left the targets weakened; this throws them back instead.

### Senmaigawara Seiken { #senmaigawara-seiken }

![](abilities/senmaigawara-seiken.png){ .ability-icon } *Active, Fish-Man Karate, teachable (new in 1.0.0)*

The thousand-tile fist. The user punches the enemy in front, a karate punch with the other fist pulled back; the shock runs through the water in their body, bursts out of their back in a cone of water, and throws them far back with a wake of splashes behind them.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 30; when the user **or the target** stands in water: 60 (born), 45 (taught) |
| Range | 3 blocks |
| Knockback | about 9 blocks |

### Samegawara Seiken { #samegawara-seiken }

![](abilities/samegawara-seiken.png){ .ability-icon } *Active, Fish-Man Karate, teachable (new in 1.0.0)*

Jinbe's fist. A short, square punch on the enemy in front: the shock passes through the water in their body, rings running along the torso and out of the back, so no dodge turns it aside.

| Stat | Value |
|---|---|
| Cooldown | 13 s |
| Damage | 22, cannot be dodged |
| Range | 3 blocks |

- "Cannot be dodged": the base mod's unavoidable blow, which passes the techniques and fruits that dodge or slip a blow.

### Pack of Sharks (Murasame) { #pack-of-sharks }

![](abilities/pack-of-sharks.png){ .ability-icon } *Active, Fish-Man Karate, reserved*

The game calls it Pack of Sharks. The user sweeps an arm and throws the whole pack at once: five sharks of water, fanned out. Each turns toward the nearest enemy ahead of it, bites the first body it meets and ends there. A shark that hits a block bursts in a small blast that breaks blocks under the base mod's Ability Griefing (an NPC's under AkumaLib's own setting), and hurts nobody.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 8 a shark (40 if all five bite); x1.25 in water |
| Sharks | 5, fanned 12 degrees either side |
| Range | about 35 blocks; each hunts an enemy within 16 blocks and 40 degrees of its heading |

- A bite pushes a quarter of a blow's push: the five together move the bitten about a block.

### Yarinami { #yarinami }

![](abilities/yarinami.png){ .ability-icon } *Active, Fish-Man Karate, reserved*

While the charge fills, water whirls up into a spear over the user's right shoulder; then it is thrown like a javelin. The spear goes through every body on its way and bursts where it hits a block, in a blast that breaks blocks under Ability Griefing and hurts nobody.

| Stat | Value |
|---|---|
| Charge | 3 s |
| Cooldown | 12 s |
| Damage | 24; x1.2 in water |
| Range | about 75 blocks (line) |

### Yabusame { #yabusame }

![](abilities/yabusame.png){ .ability-icon } *Active, Fish-Man Karate, reserved (new in 1.0.0)*

Hody's volley: with a whip of the hand from over the shoulder, the user flicks ten drops of water that fly like arrows in a narrow fan. Each lands on the first body it meets, and ends there.

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 4 a drop (40 if all ten land) |
| Drops | 10, in a fan 6 degrees wide |
| Range | about 24 blocks |

### Kairyu Ipponzeoi { #kairyu-ipponzeoi }

![](abilities/kairyu-ipponzeoi.png){ .ability-icon } *Active, Fish-Man Karate, reserved (new in 1.0.0)*

Fish-man jujutsu. The user feels the water around the enemy in front, seizes it and heaves them up on a column of sea water rising under them; at the top the column bends over away from the user and the enemy is thrown down along it, hurt by the throw and by the fall.

| Stat | Value |
|---|---|
| Rise | 1 s |
| Cooldown | 20 s, from the throw |
| Damage | 40, at the throw (and the fall on top of it) |
| Range | 3 blocks |
| Lift | 6 blocks for a body of size 1; about 8.5 at size 4 |

- No body is too big to be lifted. A body that blocks with a shield, guards, dodges or turns to a Logia's element is not seized.
- The column only carries the body where it fits: under a low ceiling the body stops there, still held.

### Uzushio Ipponzeoi { #uzushio-ipponzeoi }

![](abilities/uzushio-ipponzeoi.png){ .ability-icon } *Active, Fish-Man Karate, reserved (new in 1.0.0)*

The throw over the shoulder that Jinbe lands even on Big Mom. The user seizes the enemy in front, turns their back and hauls them over the shoulder along a wheel of water, and slams them into the ground behind, where the wheel lies down as a whirlpool. With an empty hand only.

| Stat | Value |
|---|---|
| Swing | 0.5 s, the user standing still |
| Cooldown | 17 s |
| Damage | 34 |
| Range | 3 blocks |

- **However big**: no body is too big for this throw. A body that blocks with a shield, guards, dodges or turns to a Logia's element is not seized.

### Buraikan { #buraikan }

![](abilities/buraikan.png){ .ability-icon } *Active, Fish-Man Karate, reserved (new in 1.0.0)*

Jinbe's ogi, the top of the art. The user gathers the water around them: a ball of water grows between the hands at the belly. On release the palm drives it down the line as a drill of water, a wave that pierces everyone in its way, past any dodge; each body pierced bursts in a spray from its back.

| Stat | Value |
|---|---|
| Gathering | 3 s |
| Cooldown | 45 s |
| Damage | 50 to each body in the line, up to five; cannot be dodged |
| Range | 24 blocks (a line 1 block wide); 48 at size 4 |

- **Five bodies**: the wave ends in the fifth body it pierces, at most 250 in all.
- **A wall stops it.** The wave goes no further than the first wall in its way, at chest height, and blows a hole in it, about as big as Rankyaku's: that blast hurts nobody, and breaks blocks under the base mod's Ability Griefing (an NPC's under AkumaLib's own setting). Stopped in its fifth body first, it never reaches the wall.

### Two Fish Engine { #two-fish-engine }

![](abilities/two-fish-engine.png){ .ability-icon } *Active, fishmen and Wotans*

Capote and Monda's pair: the user swims as a torpedo, two small sharks of water at the hips, leaving a wake of bubbles. In water only: refused out of it, and it ends on leaving it.

| Stat | Value |
|---|---|
| Swim speed | +175 % |
| Duration | up to 10 s |
| Cooldown | 5 s plus the time it ran (15 s at most) |

### Shark on Tooth { #shark-on-tooth }

![](abilities/shark-on-tooth.png){ .ability-icon } *Active, Saw-shark fishmen and Wotans*

Arlong's spinning bite. The user dashes ahead spinning like a corkscrew, arms joined in front like a saw-shark's rostrum, a drill of water wound round them. The first body on the way is bitten by a water jaw snapping shut, and the dash ends there.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 16 |
| Dash | about 18 blocks |

- The base mod gave it to NPCs only (Arlong). Since 1.0.0 a Saw-shark buys it in the tree; it needs no art, and a Saw-shark Wotan pays the fishman's price.

### For NPCs only { #npc-only }

Chew's three spat techniques have no node in the tree: no player can buy them. Fishman, merfolk and Wotan NPCs, and the masters, fight with them.

| Technique | What it does | Cooldown | Figures |
|---|---|---|---|
| ![](abilities/mizu-osu.png){ .fruit-icon } **Mizu Osu** | a jet of water spat from the mouth shoves the first body it meets about 6 blocks back, without hurting it | 8 s | jet 6 blocks long, 1.5 wide |
| ![](abilities/mizu-shuryudan.png){ .fruit-icon } **Mizu Shuryudan** | five bubbles spat one after the other hang in the air as water mines, dart at an enemy who comes near and burst on them | 12 s | 2.8 a bubble; each waits up to 20 s and hunts within 8 blocks |
| ![](abilities/mizu-taiho.png){ .fruit-icon } **Mizu Taiho** | the user swells with water drawn in (1.5 s), then spits one great ball that goes through bodies and bursts on the block it hits, breaking blocks under Ability Griefing | 17 s | 20; up to about 60 blocks |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Buraikan](animations/karate-buraikan.webp){ loading=lazy }
      <figcaption>Buraikan</figcaption>
    </figure>
    <figure markdown="span">
      ![Kachiage Haisoku](animations/karate-kachiage-haisoku.webp){ loading=lazy }
      <figcaption>Kachiage Haisoku</figcaption>
    </figure>
    <figure markdown="span">
      ![Kairyu Ipponzeoi](animations/karate-kairyu-ipponzeoi.webp){ loading=lazy }
      <figcaption>Kairyu Ipponzeoi</figcaption>
    </figure>
    <figure markdown="span">
      ![Samegawara Seiken](animations/karate-samegawara-seiken.webp){ loading=lazy }
      <figcaption>Samegawara Seiken</figcaption>
    </figure>
    <figure markdown="span">
      ![Samehada Shotei](animations/karate-samehada-shotei.webp){ loading=lazy }
      <figcaption>Samehada Shotei</figcaption>
    </figure>
    <figure markdown="span">
      ![Senmaigawara Seiken](animations/karate-senmaigawara-seiken.webp){ loading=lazy }
      <figcaption>Senmaigawara Seiken</figcaption>
    </figure>
    <figure markdown="span">
      ![Uchimizu](animations/karate-uchimizu.webp){ loading=lazy }
      <figcaption>Uchimizu</figcaption>
    </figure>
    <figure markdown="span">
      ![Uzushio Ipponzeoi](animations/karate-uzushio-ipponzeoi.webp){ loading=lazy }
      <figcaption>Uzushio Ipponzeoi</figcaption>
    </figure>
    <figure markdown="span">
      ![Yabusame](animations/karate-yabusame.webp){ loading=lazy }
      <figcaption>Yabusame</figcaption>
    </figure>
    <figure markdown="span">
      ![Yarinami](animations/karate-yarinami.webp){ loading=lazy }
      <figcaption>Yarinami</figcaption>
    </figure>
    </div>
<!-- /animations -->

## NPCs { #npcs }

- **Fishman, merfolk and Wotan NPCs** fight with the base mod's ten techniques of the art: Uchimizu, Kachiage Haisoku, Samehada Shotei, Karakusagawara Seiken, Pack of Sharks, Yarinami, Mizu Osu, Mizu Shuryudan, Mizu Taiho and Shark on Tooth. Two Fish Engine is left out.
- **The Fishman Karate Master** has these ten and the mod's six.

- **Arlong**, in his water phase, kicks down the body his Shark on Tooth has just bitten ([Challenge NPCs](npcs.md#challenges)).

## What follows the size { #size }

The figures above are a body of size 1. Through [AkumaLib](../../akumalib/index.md)'s size system, a bigger body's techniques grow, as every race's do:

| Size | Damage and reach | Cooldowns |
|---|---|---|
| 1.25, a fishman | about x1.1 | about x1.05 |
| 1.5, a Whale Shark fishman | about x1.2 | about x1.09 |
| 3.5, a Wotan | about x1.9 | about x1.3 |
| 4, an Elbaf giant | x2 | about x1.35 |

- Every blow and every shot of the art hits harder by the damage factor, and the punches, kicks and throws reach further. A merfolk is size 1 or 1.25 (great merfolk).
- **Kairyu Ipponzeoi** lifts higher for a bigger user, by the square root of the reach's growth: about 8.5 blocks at size 4 against 6. Its column and the carry follow. Neither throw has a size limit on the body seized.
- **Buraikan's** line grows with the size (48 blocks at size 4) and still stops at the first wall.
- **Shark on Tooth's** dash covers more ground for a bigger body.
- See [Race size and slider](../../akumalib/utilities/races.md#size) and [Abilities that follow the size](../../akumalib/size/index.md).
