---
tags:
  - modified human
  - germa
  - raid suit
  - vinsmoke
---

# Modified Humans

![](icons/modified-human.png){ .mod-icon }

*The Vinsmoke's bodies: changed before birth, tough and fast, with no emotions, and the five Raid Suits of Germa 66.*

| | |
|---|---|
| **Size** | 1, a man's (slider 0.75 to 1.25) |
| **Passives** | Modified Body, Raid Suit, and a flaw: Unsociable |
| **Raid Suit** | one a player: its colour is chosen once, kept while they stay a modified human |
| **Techniques** | 7 a suit, given while it is worn, each from its Doriki (500 to 8,000) |
| **In the abilities menu** | ![](icons/modified-human-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | modified humans count as humans, for Rokushiki and the styles |

A modified human has no Human Will: their growth is a man's.

<!-- bodies -->
<div class="mob-gallery" markdown>

<figure markdown>
![A modified human in the Sparking Red suit](models/suit-sparking-red.png)
<figcaption>Sparking Red</figcaption>
</figure>

<figure markdown>
![A modified human in the Dengeki Blue suit](models/suit-dengeki-blue.png)
<figcaption>Dengeki Blue</figcaption>
</figure>

<figure markdown>
![A modified human in the Winch Green suit](models/suit-winch-green.png)
<figcaption>Winch Green</figcaption>
</figure>

<figure markdown>
![A modified human in the Stealth Black suit](models/suit-stealth-black.png)
<figcaption>Stealth Black</figcaption>
</figure>

<figure markdown>
![A modified human in the Poison Pink suit, its cape a pair of butterfly wings](models/suit-poison-pink.png)
<figcaption>Poison Pink</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons switch between the five suits.

<div class="model-viewer" data-models="../models/" data-ids="raid-suits"></div>

<div class="mob-gallery small" markdown>

<figure markdown>
![The modified human's face in the book](icons/modified-human.png)
<figcaption>In the book</figcaption>
</figure>

</div>
<!-- /bodies -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Modified Human beside a villager, in game](ingame/body-modified-human.webp){ loading=lazy }
      <figcaption>Modified Human</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Modified Human race](ingame/book-modified-human.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Modified Human](ingame/sheet-modified-human.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## The hidden modified human { #hidden-modified-human }

*Since 0.5.0.* A Human who finds out late, as Sanji: the body was changed, the heart was not.

- **The draw.** The first time a player is a Human, 1 in 100 is secretly a hidden modified human. It is drawn once and kept, over death and race changes. Nothing shows it.
- **The awakening.** Once they have **5,000 Doriki** and **20 hours of play** since the draw, both, a message and a sound tell them, and within a few seconds they get Modified Body, the Raid Suit passive and the suits' techniques (each from its Doriki, [below](#suits)). The ration box opens for them and its recipe works; their first use of a box chooses their colour.
- **Still a Human.** They keep Human Will, are never Unsociable, and have no mental resistance: love, gloom and Conqueror's Haki hit them as any man. No ration box is given: they craft or buy one.
- **Servers** choose in the [configuration](configuration.md): `DRAW` (the default, at `hiddenModifiedChance`), `CHOICE` (the character creator shows two pages, "Human" and "Hidden Modified Human", the second with the kit to come) or `OFF`.

## Modified Body { #modified-body }

![](abilities/modified-body.png){ .ability-icon } *Passive, modified humans*

The body of the user was changed before birth: a skin hard as a shell against bullets and blades, wounds that close fast, and more strength and speed than a man. With no emotions, nothing plays on their mind.

| Stat | Value |
|---|---|
| Projectile and cutting damage taken | -25 % |
| Health back | 1 every 2 s |
| Bare hand damage | +2 |
| Speed | +10 % |

Lovestruck and Negative never take hold, and the Conqueror's Haki knocks them out half as long.

## Unsociable { #unsociable }

![](abilities/unsociable.png){ .ability-icon } *Passive, a flaw always on*

Nobody warms to the user: traders fear them, they do not refuse them. A modified human **pays x1.25** (rounded up) and **gets 25 % less** for what they sell. The tooltip says it: "Pays x1.25 at traders, sells for 25 % less".

| Trader | Buying from it | Selling to it |
|---|---|---|
| Minecraft's villagers and wandering traders | x1.25 the emeralds (rounded up) | a third more goods asked for the same emeralds (rounded up): 25 % less a good |
| The base mod's traders (pirate, Marine...) | x1.25 the Belly (rounded up) | |
| The base mod's Skypiean trader, buying gold | | 25 % less extol |

The prices are set while the modified human trades and put back when they stop, so the next customer pays the usual. A born modified human only: the [hidden modified human](#hidden-modified-human) is never Unsociable. The flaw cannot be switched off.

With [Cruise Cruise no Mi](../cruise/index.md) (its own rules): its market stalls charge them x1.25 and pay them 25 % less, a village thinks better of them at half the pace and never past Friend (their losses count in full), and a village head deals with them but never grants them trust.

## The Germa 66 ration box { #ration-box }

![](icons/ration-box-sparking-red.png){ .fruit-icon .pixelated } ![](icons/ration-box-dengeki-blue.png){ .fruit-icon .pixelated } ![](icons/ration-box-winch-green.png){ .fruit-icon .pixelated } ![](icons/ration-box-stealth-black.png){ .fruit-icon .pixelated } ![](icons/ration-box-poison-pink.png){ .fruit-icon .pixelated }

The box is given once, the first time the player is a born modified human. Only a modified human can use it.

**One suit a player**, as each Vinsmoke has their own:

- **The first use** opens a screen with the five suits: the player in each one (drag to turn them), its name and its seven techniques. The one clicked is put on and becomes **the player's colour for good**: kept over death, and never chosen again. Only a change of race forgets it, with the box given: back as a modified human, the player gets a new box and chooses again.
- **After that, a use** puts the suit on, or takes it off. **Any box** the player uses, given, crafted, bought or picked up, gives their own colour, and shows it in its tooltip from then on.
- **Old saves**: a player who wore a suit before 1.0.0 keeps that colour as their own. One who wore none chooses at the next use.
- **A lost box** can be crafted by a modified human: 4 iron ingots, 4 redstone and a diamond. With Cruise Cruise no Mi it is made at the Inventor's workstation instead. The base mod's pirate and marine traders sell one for 5,000 to 7,500 Belly (6,250 to 9,375 for a modified human, see [Unsociable](#unsociable)).
- The suit comes off when the player dies. It stays on when they leave the End, and the techniques it gives come back to their hotbar slots after a death, once the suit is on again.

The suits are worn on the body: belt, collar, gauntlets, boots and a cape with the number on its back. Poison Pink's cape is a pair of butterfly wings that beat. Nobody sees anything of the player under Stealth.

## Raid Suit { #raid-suit }

![](abilities/raid-suit.png){ .ability-icon } *Passive, while a suit is worn*

The cloth bears fire, the boots land any fall and make the blows hit harder.

| Stat | Value |
|---|---|
| Fire damage taken | -50 % |
| Fall damage | none |
| Bare hand damage | up to +4: +0.05 for each 100 Doriki, the whole +4 from 8,000 Doriki |

The bare hand bonus grows with a player's Doriki (2,000 Doriki: +1; 4,000: +2); an NPC in a suit has the whole +4. Modified Body's own +2 is there from the start, suit or not.

## The suits and their techniques { #suits }

Each suit gives seven techniques while it is worn: the two of every suit, and five of its own, **each once the player reaches its Doriki**, at no price. They are not bought in the abilities tree. They go when the suit comes off, and a technique on the bar comes back to its slot, with the cooldown it had left (taking the suit off and on again does not make them ready). Every one has its own icon, pose and effects.

| Doriki | Every suit | Sparking Red | Dengeki Blue | Winch Green | Stealth Black | Poison Pink |
|---|---|---|---|---|---|---|
| 500 | Germa Boots | | | | | |
| 1,000 | Cape Shield | | | | | |
| 2,000 | | Sparking Figure | Dengeki Kick | Winch Arm | Stealth | Pink Hornet |
| 3,500 | | Sparking Valkyrie | Henry Blazer | Winch Punch | Silent Steps | Poison Draw |
| 5,000 | | Sparking Blast | Henry Needle | Winch Danton | Stealth Rescue | Poison Touch |
| 6,500 | | Sparking Flash | Henry Cracker | Winch Bomber | Stealth Ambush | Pink Rasen |
| 8,000 | | Black Bug | Black Bug | Black Bug | Stealth Decoy | Poison Mist |

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1. Cooldowns and times are in seconds.

### Every suit

| Technique | |
|---|---|
| ![](abilities/germa-boots.png){ .fruit-icon } [Germa Boots](#germa-boots) | the jets hold the user up, then throw them in a big leap |
| ![](abilities/cape-shield.png){ .fruit-icon } [Cape Shield](#cape-shield) | the cape stops every attack from the front |

#### Germa Boots { #germa-boots }

![](abilities/germa-boots.png){ .ability-icon } *Active, every suit*

The jets in the boots hold the user up in the air where they are. Used again, or when the time runs out, the jets throw them in a big leap where they look.

| Stat | Value |
|---|---|
| Opens at | 500 Doriki |
| Cooldown | 6 s |
| Hold | up to 8 s |

The hover never gets a player kicked from a server where flying is not allowed ("Flying is not enabled"), however long it lasts. An NPC rises for 0.5 s, hangs until 1.5 s, then leaps at its target.

#### Cape Shield { #cape-shield }

![](abilities/cape-shield.png){ .ability-icon } *Active, every suit*

The cape spreads into a shield in front of the user and stops every attack from the front. Press again to fold it early, for a shorter cooldown.

| Stat | Value |
|---|---|
| Opens at | 1,000 Doriki |
| Cooldown | 12 s |
| Hold | 3 s |

#### Black Bug { #black-bug }

![](abilities/black-bug.png){ .ability-icon } *Active, red, blue and green suits*

After a 1 s crouch, the user rushes 8 blocks ahead through every enemy on the way. Each is hit harder for each other colour of suit that struck it in the last 2 s.

| Stat | Value |
|---|---|
| Opens at | 8,000 Doriki |
| Cooldown | 15 s |
| Cast | 1 s |
| Damage | 18, +50 % for each other colour |

### Sparking Red { #sparking-red }

| Technique | Cooldown | |
|---|---|---|
| ![](abilities/sparking-figure.png){ .fruit-icon } **Sparking Figure** | 10 s (Double 20 s) | a 6-block rush that bursts on the first body: 16 damage, and 10 around. **Alt:** ![](abilities/double-sparking-figure.png){ .fruit-icon } **Double Sparking Figure**, a longer cast, 26 damage and 16 within 5 blocks, costs the user 4 health |
| ![](abilities/sparking-valkyrie.png){ .fruit-icon } **Sparking Valkyrie** | 12 s | five beams of light from the eyes, one after the other, through everything: 25 blocks, 6 damage each |
| ![](abilities/sparking-blast.png){ .fruit-icon } **Sparking Blast** | 20 s | after a 1.5 s cast, a ball of light flies 30 blocks and bursts for 22 within 4 blocks |
| ![](abilities/sparking-flash.png){ .fruit-icon } **Sparking Flash** | 15 s | those within 8 blocks who look at the user are blinded and slowed for 4 s |
| ![](abilities/black-bug.png){ .fruit-icon } [Black Bug](#black-bug) | 15 s | |

### Dengeki Blue { #dengeki-blue }

| Technique | Cooldown | |
|---|---|---|
| ![](abilities/dengeki-kick.png){ .fruit-icon } **Dengeki Kick** | 8 s | a lightning leap onto the enemy looked at (10 blocks): 14 damage, paralysed 1.5 s and thrown |
| ![](abilities/henry-blazer.png){ .fruit-icon } **Henry Blazer** | 12 s | a 16-block zigzag through every enemy passed: 12 damage, 18 with a sword in hand |
| ![](abilities/henry-needle.png){ .fruit-icon } **Henry Needle** | 10 s | an electric needle, 30 blocks: 14 damage, paralysed 2 s |
| ![](abilities/henry-cracker.png){ .fruit-icon } **Henry Cracker** | 25 s | the user rises into a storm that strikes 6 times for 6 within 5 blocks, each strike paralysing 0.5 s |
| ![](abilities/black-bug.png){ .fruit-icon } [Black Bug](#black-bug) | 15 s | |

**Dengeki Kick's lightning path** (*since 1.1.0, on Minecraft 1.21.1*): the gold discharges drawn along the leap are spaced by the body's reach, as a mink's lightning is (x2 at size 4), instead of by its height (x4 at size 4). A big Dengeki Blue's path is a little denser than before: over 8 blocks at size 4, 4 discharges instead of 3. At size 1 nothing changes, and the kick's damage, reach and cooldown stay the same.

### Winch Green { #winch-green }

| Technique | Cooldown | |
|---|---|---|
| ![](abilities/winch-arm.png){ .fruit-icon } **Winch Arm** | 6 s | the gauntlet flies out on its steel cable (15 blocks), grabs the enemy and pulls it to the user. **Alt:** ![](abilities/winch-grapple.png){ .fruit-icon } **Winch Grapple**, the hand grabs the block or body looked at (20 blocks) and pulls the user there |
| ![](abilities/winch-punch.png){ .fruit-icon } **Winch Punch** | 8 s | the fist on its cable, 16 blocks: 14 damage to the first enemy, thrown far |
| ![](abilities/winch-danton.png){ .fruit-icon } **Winch Danton** | 18 s | grabs an enemy by the head and swings it round for 3 s: 12 damage to each body it hits, then thrown where the user looks. Hits on the user make them let go. *Since 1.2.0, on Minecraft 1.21.1*, a held body that starts to dodge or turns to its element gets free without being thrown, and the full cooldown follows. With Hardening Haki active, the user keeps hold of a Logia |
| ![](abilities/winch-bomber.png){ .fruit-icon } **Winch Bomber** | 18 s | after a 0.5 s wind-up, a series of jabs (3 damage each, one every 0.15 s for 1.5 s, within 3 blocks), then a wave along a 10-block line: 20 damage. The arms come down after it |
| ![](abilities/black-bug.png){ .fruit-icon } [Black Bug](#black-bug) | 15 s | |

### Stealth Black { #stealth-black }

| Technique | Cooldown | |
|---|---|---|
| ![](abilities/stealth.png){ .fruit-icon } **Stealth** | 20 s | the user vanishes, with all they hold, up to 30 s; their first blow does double damage and shows them again |
| ![](abilities/silent-steps.png){ .fruit-icon } **Silent Steps** | passive | while hidden, no step is heard and mobs lose the user (within 24 blocks) |
| ![](abilities/stealth-rescue.png){ .fruit-icon } **Stealth Rescue** | 20 s | under Stealth, the one beside the user (3 blocks) vanishes too, for as long as they stay within 5 blocks, without ending the user's Stealth |
| ![](abilities/stealth-ambush.png){ .fruit-icon } **Stealth Ambush** | 12 s | under Stealth, the user appears behind the enemy looked at (12 blocks) and kicks: 18 damage, doubled by Stealth to 36 |
| ![](abilities/stealth-decoy.png){ .fruit-icon } **Stealth Decoy** | 25 s | an image of the user stands where they were and mobs within 16 blocks go after it for 6 s, while the user is hidden as by Stealth (Stealth must be on the bar; its cooldown is not touched) |

**The Stealth rules:**

- **The first blow shows the user.** Hidden by Stealth or by a Decoy, the first blow they deal, by hand, with a weapon, a shot or a technique, deals **x2** and ends the hiding. Stealth also ends when pressed again, at 30 s, or when the suit comes off.
- **Stealth Ambush** and **Stealth Rescue** need the user hidden ("Stealth has to hide the user first"); Rescue also needs someone near enough ("There is nobody near enough to hide"). Ambush lands the user behind the enemy, or in front of it on the side they came from when a wall is behind it; with no room on either side, the press fails (a 0.5 s wait, not the full cooldown). Being the first blow, its kick is doubled and shows them.
- **Silent Steps** works only while the user is hidden and the passive is not paused; pausing it gives their sound back at once.
- Stealth's own invisibility is short and renewed while it lasts: a potion's or a beacon's invisibility is left as it is when Stealth ends.

### Poison Pink { #poison-pink }

| Technique | Cooldown | |
|---|---|---|
| ![](abilities/pink-hornet.png){ .fruit-icon } **Pink Hornet** | 8 s (Kosen 14 s) | a ball of poison: 12 damage and Poison II for 3 s on the body hit; it bursts into a cloud (3 blocks, 5 s) that gives Poison II for 3 s, renewed while an enemy stays in it. **Alt:** ![](abilities/pink-kosen.png){ .fruit-icon } **Pink Kosen**, after a 1 s cast, a ray of poison from the palm, 24 blocks: 20 damage and Poison III for 6 s |
| ![](abilities/pink-rasen.png){ .fruit-icon } **Pink Rasen** | 18 s | a poison tornado around the user for 3 s draws enemies in (4 blocks), strikes 4 times for 6 with Poison II for 4 s, then throws them up |
| ![](abilities/poison-mist.png){ .fruit-icon } **Poison Mist** | 25 s | a mist of 6 blocks for 6 s: enemies in it get Poison II for 3 s and Slowness, renewed while they stay; the user heals 1 a second |
| ![](abilities/poison-draw.png){ .fruit-icon } **Poison Draw** | 15 s | draws every poison and bad effect out of the one the user touches (3 blocks) and heals them 8; looking at no one, on the user. An NPC uses it on itself when it has a bad effect |
| ![](abilities/poison-touch.png){ .fruit-icon } **Poison Touch** | passive | bare-handed blows give Poison II for 3 s |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Walking in a suit](animations/modified-walk.webp){ loading=lazy }
      <figcaption>The suits</figcaption>
    </figure>
    <figure markdown="span">
      ![Germa Boots](animations/suit-germa-boots.webp){ loading=lazy }
      <figcaption>Germa Boots</figcaption>
    </figure>
    <figure markdown="span">
      ![Cape Shield](animations/suit-cape-shield.webp){ loading=lazy }
      <figcaption>Cape Shield</figcaption>
    </figure>
    <figure markdown="span">
      ![Black Bug](animations/suit-black-bug.webp){ loading=lazy }
      <figcaption>Black Bug</figcaption>
    </figure>
    <figure markdown="span">
      ![Sparking Figure](animations/red-sparking-figure.webp){ loading=lazy }
      <figcaption>Sparking Figure</figcaption>
    </figure>
    <figure markdown="span">
      ![Double Sparking Figure](animations/red-double-sparking-figure.webp){ loading=lazy }
      <figcaption>Double Sparking Figure</figcaption>
    </figure>
    <figure markdown="span">
      ![Sparking Valkyrie](animations/red-sparking-valkyrie.webp){ loading=lazy }
      <figcaption>Sparking Valkyrie</figcaption>
    </figure>
    <figure markdown="span">
      ![Sparking Blast](animations/red-sparking-blast.webp){ loading=lazy }
      <figcaption>Sparking Blast</figcaption>
    </figure>
    <figure markdown="span">
      ![Sparking Flash](animations/red-sparking-flash.webp){ loading=lazy }
      <figcaption>Sparking Flash</figcaption>
    </figure>
    <figure markdown="span">
      ![Dengeki Kick](animations/blue-dengeki-kick.webp){ loading=lazy }
      <figcaption>Dengeki Kick</figcaption>
    </figure>
    <figure markdown="span">
      ![Henry Blazer](animations/blue-henry-blazer.webp){ loading=lazy }
      <figcaption>Henry Blazer</figcaption>
    </figure>
    <figure markdown="span">
      ![Henry Needle](animations/blue-henry-needle.webp){ loading=lazy }
      <figcaption>Henry Needle</figcaption>
    </figure>
    <figure markdown="span">
      ![Henry Cracker](animations/blue-henry-cracker.webp){ loading=lazy }
      <figcaption>Henry Cracker</figcaption>
    </figure>
    <figure markdown="span">
      ![Winch Arm](animations/green-winch-arm.webp){ loading=lazy }
      <figcaption>Winch Arm</figcaption>
    </figure>
    <figure markdown="span">
      ![Winch Grapple](animations/green-winch-grapple.webp){ loading=lazy }
      <figcaption>Winch Grapple</figcaption>
    </figure>
    <figure markdown="span">
      ![Winch Punch](animations/green-winch-punch.webp){ loading=lazy }
      <figcaption>Winch Punch</figcaption>
    </figure>
    <figure markdown="span">
      ![Winch Danton](animations/green-winch-danton.webp){ loading=lazy }
      <figcaption>Winch Danton</figcaption>
    </figure>
    <figure markdown="span">
      ![Winch Bomber](animations/green-winch-bomber.webp){ loading=lazy }
      <figcaption>Winch Bomber</figcaption>
    </figure>
    <figure markdown="span">
      ![Stealth](animations/black-stealth.webp){ loading=lazy }
      <figcaption>Stealth</figcaption>
    </figure>
    <figure markdown="span">
      ![Silent Steps](animations/black-silent-steps.webp){ loading=lazy }
      <figcaption>Silent Steps</figcaption>
    </figure>
    <figure markdown="span">
      ![Stealth Rescue](animations/black-stealth-rescue.webp){ loading=lazy }
      <figcaption>Stealth Rescue</figcaption>
    </figure>
    <figure markdown="span">
      ![Stealth Ambush](animations/black-stealth-ambush.webp){ loading=lazy }
      <figcaption>Stealth Ambush</figcaption>
    </figure>
    <figure markdown="span">
      ![Stealth Decoy](animations/black-stealth-decoy.webp){ loading=lazy }
      <figcaption>Stealth Decoy</figcaption>
    </figure>
    <figure markdown="span">
      ![Pink Hornet](animations/pink-hornet.webp){ loading=lazy }
      <figcaption>Pink Hornet</figcaption>
    </figure>
    <figure markdown="span">
      ![Pink Kosen](animations/pink-kosen.webp){ loading=lazy }
      <figcaption>Pink Kosen</figcaption>
    </figure>
    <figure markdown="span">
      ![Pink Rasen](animations/pink-rasen.webp){ loading=lazy }
      <figcaption>Pink Rasen</figcaption>
    </figure>
    <figure markdown="span">
      ![Poison Mist](animations/pink-poison-mist.webp){ loading=lazy }
      <figcaption>Poison Mist</figcaption>
    </figure>
    <figure markdown="span">
      ![Poison Draw](animations/pink-poison-draw.webp){ loading=lazy }
      <figcaption>Poison Draw</figcaption>
    </figure>
    <figure markdown="span">
      ![Poison Touch](animations/pink-poison-touch.webp){ loading=lazy }
      <figcaption>Poison Touch</figcaption>
    </figure>
    </div>
<!-- /animations -->
