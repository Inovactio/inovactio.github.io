---
tags:
  - giant
  - elbaf
  - ancient-giant
  - hakoku
---

# Giants

![](icons/giant.png){ .mod-icon }

*The people of Elbaf, many times a man's height: their reach, their blows and their strides are a giant's.*

| | |
|---|---|
| **Size** | 4 for an Elbaf giant: about 7.2 blocks high and 2.4 wide (slider 3.75 to 4.25). Ancient giants 6: see [the two peoples](#sub-races) |
| **Passive** | Pride of Elbaf, and one more for the Ancient giants |
| **Techniques** | 6, and a 7th for the Ancient giants; Shoulder Carry for all |
| **In the abilities menu** | ![](icons/giant-abilities.png){ .fruit-icon } their own category |
| **Rokushiki** | giants do not count as humans |

<!-- models -->
<div class="mob-gallery" markdown>

<figure markdown>
![An Elbaf Giant on Steve's skin](models/race-elbaf-giant.png)
<figcaption>Elbaf Giant, size 4</figcaption>
</figure>

<figure markdown>
![An Ancient Giant on Steve's skin, horned](models/race-ancient-giant.png)
<figcaption>Ancient Giant, size 6</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons switch between the two peoples.

<div class="model-viewer" data-models="../models/" data-ids="giants"></div>
<!-- /models -->

<!-- models2 -->
<div class="mob-gallery" markdown>

<figure markdown>
![An Ancient Giant with red skin](models/ancient-giants.png)
<figcaption>Ancient Giant, red</figcaption>
</figure>

<figure markdown>
![An Ancient Giant with green skin](models/ancient-giants-2.png)
<figcaption>Ancient Giant, green</figcaption>
</figure>

<figure markdown>
![An Ancient Giant in the player's own skin](models/ancient-giants-3.png)
<figcaption>Ancient Giant, own skin</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons pick the Ancient Giant's skin (red, green or the player's own, a third each) and the horns' shape, the swatches their colour, from the root to the tip.

<div class="model-viewer" data-models="../models/" data-ids="ancient-giants"></div>
<!-- /models2 -->

A giant is the player's own body at four times the size: reach, blows, health, strides and techniques all grow with it, through [AkumaLib](../../akumalib/index.md)'s size system. He steps over relief up to about a quarter of his height. Server owners can take the giants out of the character creator ([configuration](configuration.md)).

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Ancient Giant beside a villager, in game](ingame/body-giant-ancient-giant.webp){ loading=lazy }
      <figcaption>Ancient Giant</figcaption>
    </figure>
    <figure markdown="span">
      ![Elbaf Giant beside a villager, in game](ingame/body-giant-elbaf-giant.webp){ loading=lazy }
      <figcaption>Elbaf Giant</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Giant race](ingame/book-giant.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Giant](ingame/sheet-giant.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## The two peoples { #sub-races }

The character creator offers the giants in two peoples. Both are giants: they keep the postures, the terrain rules, the hands and the techniques below. A player who was a giant before the peoples existed has none, and stays a giant of size 4.

| | Elbaf Giant | Ancient Giant |
|---|---|---|
| Size | 4 | 6 |
| Height and width | 7.2 x 2.4 blocks | 10.8 x 3.6 blocks |
| Slider | 3.75 to 4.25 | 5.63 to 6.38 |
| Passives | Pride of Elbaf | Pride of Elbaf, [Ancient Blood](#ancient-blood) |
| Techniques | the 6 below | the 6 below and [Continent Puller](#continent-puller) |

- **Elbaf Giant**: the giant as he was, proud warriors who never give way.
- **Ancient Giant**: Oars's bloodline, horned, far bigger than any other giant. His skin is red, green or the player's own, a third each (since 0.3.0, some players changed colour once). The horns' shape and colour are picked from the player's identity, so they never change; there are five shapes since 0.3.0, and some players who already had horns got another one, once.

Since 0.4.0 the **[Wotan](wotan.md)**, half giant and half fishman, is a race of its own: he has a giant's body and these techniques too. A Wotan of 0.3.0 becomes a Saw-shark Wotan.

The slider is the same for both: 6.25 % either way, by steps of 3.125 %. The figures below are for an Elbaf giant at size 4 unless they say otherwise: reach, damage and cooldowns follow each body's size.

## A giant in a human world

### Low roofs: hunched and on all fours

- Under a roof too low for him, he **hunches**: half his height (3.6 blocks), walking at 0.6 of his speed, and his techniques reach and hit only as much as a man's (half as much, for a giant of size 4). **Shift** hunches him too.
- Lower still, he goes **on all fours**: a third of his height (2.4 blocks), at 0.3 of his speed, and he uses **no technique** (his passive goes on).
- In a hybrid form of a Devil Fruit, the form bends with his hunched body, and tails lie as they do when he stands.
- A giant who lets go of **Shift** beside a block, where he only fits bent, stands up a step aside instead of staying bent, hands on the ground.

### Auto-Crawl { #auto-crawl }

Since 1.0.0, **Options > Controls** has an **Auto-Crawl** button (ON or OFF, under Auto-Jump; each player's own choice, kept by their game and told to the server).

- **ON** (the default): where neither standing nor hunching fits, he goes on all fours, as before.
- **OFF**: where only all fours would fit, he first steps aside, up to 1 block, to a place where he can stand or hunch (never through bars or a pane). He goes on all fours only while he holds **Sneak**, or when there is no such place within the block.

The same button works for every race taller than a man that hunches ([Oni](oni.md), [Buccaneers](buccaneers.md), [Lunarians](lunarians.md), the [Wotan](wotan.md)...). Beside it, the **Race Gauges** button shows or hides the race gauges on the screen (giants have none).

### Blocks: zones and precision (G)

- By default he **breaks a 3x3x3** (an Ancient giant a **5x5x5**, so he fits the hole he digs): the 3x3 of the face he aims at and the two layers behind it. The zone breaks in the time of its hardest block, the tool wears once per block, and every block drops what it would.
- He **places a 3x3x3** the same way (an Ancient giant a 5x5x5), growing out of the face toward him, **one item per block placed**, as long as he holds some.
- Blocks with something inside (chests, furnaces...) are never taken in a zone, only the one he aims at. Water and lava are never taken either, and do not slow the zone.
- The **G** key (Controls: "Giant: zones / precision") switches to **precision mode**: one block at a time, with his long reach (about 12.7 blocks at size 4). The mode is shown on screen.
- Zones follow the base mod's ability griefing setting and its protected areas: where they forbid it, he works block by block. Since 1.0.0 a block of the zone that he may not work (a protected area, the spawn protection, beyond the world border) is left alone, and it no longer slows the rest of the zone. A server can turn zones off for everyone (`giantAreaBlocks`).
- Since 1.0.0 the Half Giant has the same hands: a 2x2x2 below size 2.5, a 3x3x3 from it.

### Plants

He walks through **leaves** and **bamboo** without breaking them. **Vines** (all kinds) do not hold him up. **Cobwebs** and **sweet berry bushes** do not slow him, and the bushes do not hurt him. Each list is a block tag (`racenomi:giant_passes_through`, `giant_does_not_climb`, `giant_not_stuck_in`), for packs and other mods.

### Water and portals

- In water that leaves his eyes above it, he **wades**: he walks on the bottom at his land speed. With his eyes under, he swims as anyone.
- A nether portal takes him as soon as he **touches** it (within half a block of his body), even one made for a man; the game's usual wait follows. On arrival he is given room for his body.

### Sleep: the couch

A man's bed is too small for him. A giant sleeps on a **couch**: a 3x3 of **hay bales** or **wool** (tag `racenomi:giant_bedding`), clicked with an empty hand. The bed's rules stay: at night, no monster near, and room to lie down (9 blocks long, 3 wide, 2 high above the couch). The couch becomes his respawn point. If the couch is broken, his next death lets the respawn point go, as a broken bed does, with the game's message ("You have no home bed or charged respawn anchor, or it was obstructed"). A server can turn the couch off (`giantCouch`): he then sleeps in a normal bed.

### Chests and other blocks

His long arm reaches chests and other blocks from where he stands, so a man's house stays usable from outside.

## Pride of Elbaf { #elbaf-pride }

![](abilities/elbaf-pride.png){ .ability-icon } *Passive, giants*

The user never gives way: weakness and despair do not take hold of them, and they hit harder when near defeat.

| Stat | Value |
|---|---|
| Refuses | Weakness, and the base mod's Negative |
| Damage under 30 % health | +25 % |

## Ancient Blood { #ancient-blood }

![](abilities/ancient-blood.png){ .ability-icon } *Passive, Ancient giants*

The blood of the first conquerors of the New World: the user keeps going, but is slow, and an easy target for projectiles and explosions (Oars Jr. was cut down by the Marines' cannons).

| Stat | Value |
|---|---|
| Toughness | +3 |
| Movement speed | <span class="stat-malus">-10 %</span> |
| Attack speed | <span class="stat-malus">-10 %</span> |
| Damage taken from projectiles and explosions | <span class="stat-malus">+15 %</span> (an arrow of 10 hurts 11.5) |

Nothing is added to the damage: the size gives it. Since 1.0.0 an Ancient giant is no longer immune to knockback: his size pushes him as little as any giant's (the old immunity is taken off old saves as they load). The +15 % counts every blow tagged as a projectile or an explosion, and any blow dealt by a thrown or shot body, once the blow is whole.

## Shoulder Carry { #shoulder-carry }

![](abilities/shoulder-carry.png){ .ability-icon } *Passive, giants*

Right-click with an empty hand on a crouching player at least twice smaller than the giant to take them on his shoulder, one at a time. They can hit and use their techniques from there, but not on him, and he does not hurt them. They get down by crouching again, their fall spared; a crouching giant sets them down with an empty right-click. They are set down on the ground beside his shoulder, or, where there is no room, by his other shoulder, then before him, then behind him, and at his feet when nowhere else fits. The giant's right hand steadies them as they climb on and lowers them as he sets them down, with a sound each time.

## Higher steps and water { #steps }

A giant steps a third of his height: the Elbaf giant 2.4 blocks, the Ancient giant 3.6, the [Wotan](wotan.md) 2.1. A giant wading in water can jump, and climbs out onto a bank no higher than his step.

## Techniques

In the abilities tree, a branch only giants see: Stomp first, then Giant's Grip, Boulder Throw and Elbaf Charge, then Hakoku, then Roar of Elbaf. Continent Puller sits after Boulder Throw and only the Ancient giants see it. Since 1.0.0 Stomp and Giant's Grip are the Half Giant's too, on the same nodes (the tree says "Giant or Half Giant").

Each technique has its own pose since 1.0.0 (the charge bent shoulder first, the body held before the chest then thrown, the foot raised and stamped), and the giants' NPCs use them in a fight.

### Giants and the Swordsman style { #swordsman }

Dorry fights with a sword and Brogy with an axe: since 1.0.0 a giant whose fighting style is **Swordsman** deals **x1.25 damage** (+25 %) with Stomp, Giant's Grip, Boulder Throw, Hakoku, Elbaf Charge and Continent Puller. Roar of Elbaf deals no damage. Hakoku's tooltip shows it, as "Giant techniques' damage as a Swordsman". It counts for anyone who uses these techniques, the [Wotan](wotan.md) and the Half Giant included.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), and ranges are in blocks, for a body of size 1: a giant's grow with his size. Cooldowns and times are in seconds.

| Technique | Cost | Comes after |
|---|---|---|
| ![](abilities/giant-stomp.png){ .fruit-icon } [Stomp](#stomp) | 500 Doriki, 2 martial arts points | |
| ![](abilities/giant-grip.png){ .fruit-icon } [Giant's Grip](#giants-grip) | 1,500 Doriki, 3 martial arts points | Stomp |
| ![](abilities/boulder-throw.png){ .fruit-icon } [Boulder Throw](#boulder-throw) | 2,500 Doriki, 4 martial arts points | Stomp |
| ![](abilities/hakoku.png){ .fruit-icon } [Hakoku](#hakoku) | 4,000 Doriki, 6 martial arts points | Giant's Grip |
| ![](abilities/elbaf-charge.png){ .fruit-icon } [Elbaf Charge](#elbaf-charge) | 1,000 Doriki, 2 martial arts points | Stomp |
| ![](abilities/elbaf-roar.png){ .fruit-icon } [Roar of Elbaf](#elbaf-roar) | 5,000 Doriki, 8 martial arts points | Hakoku |
| ![](abilities/continent-puller.png){ .fruit-icon } [Continent Puller](#continent-puller), Ancient giants only | 4,000 Doriki, 6 martial arts points | Boulder Throw |

### Stomp { #stomp }

![](abilities/giant-stomp.png){ .ability-icon } *Active, giants*

The user brings their foot down: the ground shakes around them, and those at their feet are hurt and thrown up and back. The area grows with his size.

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 10 (x1.25 as a Swordsman) |
| Range | 4 blocks around |

Since 1.0.0 Stomp deals 10 real health points to a body of size 1 (20 for a giant of size 4); it was 4 (8 for a giant), weaker than a punch.

### Giant's Grip { #giants-grip }

![](abilities/giant-grip.png){ .ability-icon } *Active, giants*

The user takes a body in their fist and holds it before their chest. Used again, it is thrown where they look and is hurt when it slams into a wall, the ground or another body. Any body of a man's size (up to 2 blocks tall: a player, a zombie, a villager) can be held; a taller one only if it is no more than half the user's height. One that blocks, guards or dodges cannot be taken. An NPC giant throws what it holds after 1 second.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | up to 5 s |
| Reach | 3 blocks |
| Damage | 10, when the thrown body slams into something (x1.25 as a Swordsman) |
| Lets go | once he takes 8 damage |

*Since 1.2.0, on Minecraft 1.21.1*, a held body that starts to dodge or turns to its element gets free without being thrown, and the full cooldown follows. With Hardening Haki active, the user keeps hold of a Logia.

### Boulder Throw { #boulder-throw }

![](abilities/boulder-throw.png){ .ability-icon } *Active, giants*

The user tears a boulder of real ground out in front of them and lifts it over their head. Used again (or when the time runs out), it is thrown where they look and bursts on the first block or body it hits.

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Hold | up to 5 s |
| Damage | 14, to enemies around where it bursts (x1.25 as a Swordsman) |
| Range | 3 blocks around the burst |
| Boulder | 3 x 3 x 2 blocks for a man, 5 x 5 x 4 for a giant at size 4 |

The world is not damaged: the hole closes 20 seconds after the throw. Very hard blocks (obsidian and the like) and blocks with something inside stay in the ground, and the ability griefing setting and protected areas are followed.

### Hakoku { #hakoku }

![](abilities/hakoku.png){ .ability-icon } *Active, giants*

The strike of Elbaf's warriors: with a weapon in hand, the user swings a cut that flies on and goes through every body on its way.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 20 (x1.25 as a Swordsman: 25) |
| Range | 32 blocks (line) |
| Needs | a weapon in the main hand |

### Elbaf Charge { #elbaf-charge }

![](abilities/elbaf-charge.png){ .ability-icon } *Active, giants*

The user charges straight ahead, along the way they faced when they started, whatever they look at after, and stops at a wall. Every enemy met is hit once, and those half his size or less are thrown aside; a body as big as his takes the blow without moving. Blocks are not broken. It works only standing up, not hunched.

| Stat | Value |
|---|---|
| Cooldown | 12 s, at size 4 |
| Damage | 8 (x1.25 as a Swordsman) |
| Range | 16 blocks in 0.8 s at size 4 (a man's body would run 8) |

### Roar of Elbaf { #elbaf-roar }

![](abilities/elbaf-roar.png){ .ability-icon } *Active, giants*

The user roars. Enemies half his size or less around them are slowed and weakened, and the user and their allies (players of their team, or of their faction and not enemies) hit harder for a while.

| Stat | Value |
|---|---|
| Cooldown | 30 s, at size 4 |
| Range | 6 blocks around for a man, 12 at size 4 |
| Enemies | Slowness II and Weakness for 4 s |
| User and allies | Strength I for 10 s |

### Continent Puller { #continent-puller }

![](abilities/continent-puller.png){ .ability-icon } *Active, Ancient giants*

After Oars's epithet. The user sinks their hands into the ground and hauls it toward them: every enemy on a wide line ahead is hit and dragged to their feet. It breaks no block.

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 24, the strongest giant technique (x1.25 as a Swordsman: 30) |
| Range | 12 blocks (a wide line) |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Boulder Throw](animations/giant-boulder-throw.webp){ loading=lazy }
      <figcaption>Boulder Throw</figcaption>
    </figure>
    <figure markdown="span">
      ![Continent Puller](animations/giant-continent-puller.webp){ loading=lazy }
      <figcaption>Continent Puller</figcaption>
    </figure>
    <figure markdown="span">
      ![Elbaf Charge](animations/giant-elbaf-charge.webp){ loading=lazy }
      <figcaption>Elbaf Charge</figcaption>
    </figure>
    <figure markdown="span">
      ![Hakoku](animations/giant-hakoku.webp){ loading=lazy }
      <figcaption>Hakoku</figcaption>
    </figure>
    <figure markdown="span">
      ![Roar of Elbaf](animations/giant-roar-of-elbaf.webp){ loading=lazy }
      <figcaption>Roar of Elbaf</figcaption>
    </figure>
    <figure markdown="span">
      ![Stomp](animations/giant-stomp.webp){ loading=lazy }
      <figcaption>Stomp</figcaption>
    </figure>
    </div>
<!-- /animations -->

