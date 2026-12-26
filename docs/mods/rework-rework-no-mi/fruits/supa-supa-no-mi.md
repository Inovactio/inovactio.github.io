---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "Mr. 1"
  - "Mr 1"
  - "Daz Bonez"
  - "Daz Bones"
  - "Baroque Works"
  - "dice-dice fruit"
  - "supa"
  - "blade"
  - "blades"
  - "steel"
  - "steel body"
  - "black steel"
  - "spar claw"
  - "spider"
  - "sparkling daisy"
  - "atomic spurt"
  - "hamono sekai"
  - "paramecia"
  - "awakening"
  - "awakened"
---

# Supa Supa no Mi

![](../fruit-icons/supa-supa-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Replaces** | the base mod's Supa Supa no Mi (`mineminenomi:supa_supa_no_mi`) |
| **Abilities** | 11: 11 active, of which 1 unlocks once awakened |

The fruit of Mr. 1, made again from scratch: every part of the body turns into a blade. Fingers, forearms, legs and feet cut, and while any blade is out the whole body is of steel: cuts, blows and pushes do less to it.

It is a fighter's fruit, played with empty hands. **Spar Claw** makes the bare hands a sword that stays out as long as the user wants; the heavy cuts go on past the first foe they meet; **Sparkling Daisy** and **Atomic Spar** go through walls of wood and stone; **Spider** gives up all movement for a body that hardly anything gets through. Awakened, **Hamono Sekai** covers the ground around the user with blades.

Found in the base mod's **iron Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit. A player who ate the original fruit gets this one when they log in: Spar Claw, Spider, Sparkling Daisy, Spiral Hollow and Atomic Spurt take the slots of the original's abilities of the same name.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Blades that stay out**: Spar Claw (the hands), Spiral Hollow (saws around the forearms, 6 s), Atomic Spurt (skates under the feet). All three can be out together.
- **Cuts**: Sparkling Daisy (a rush through everyone), Atomic Spar (a great X), Spar Break (a volley), Spar Kick (one far cut).
- **Defence**: the [body of steel](#steel-body) while a blade is out, Spider (a full guard), Counter Cut (a parry that cuts back).
- **Moving**: Atomic Spurt's glide, and Blade Climb up a wall.
- **Walls**: wood, leaves and glass give way to most of the cuts, stone to Sparkling Daisy and Atomic Spar only: see [what the blades cut in the world](#cut-blocks).
- **Awakened**: Hamono Sekai, the land of blades.

## The body of steel { #steel-body }

Every ability of the fruit puts a blade out. From that moment until 2 s after the last blade is back in, the user has [Steel Body](../effects.md#steel-body): **cuts**, **blows** and **pushes** do less. A single Spar Kick is enough to bring it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| A cut deals | x0.3 |
| A heavy cut, which lands whole | 12 damage or more |
| A fist, a foot or a blunt weapon deals | x0.85 |
| Knockback | half |
| Lightning and rust deal | +25 % |
| Stays once the last blade is in | 2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| A cut deals | <span class="awk-v">x0.2</span> |
| A heavy cut, which lands whole | <span class="awk-v">16 damage or more</span> |
| A fist, a foot or a blunt weapon deals | x0.85 |
| Knockback | half |
| Lightning and rust deal | +25 % |
| Stays once the last blade is in | 2 s |

</div>

- **What counts as a cut**: a slashing technique, a blow with a sword or an axe in hand, and a blow of bare hands turned into blades. An arrow is no cut, even shot by a swordsman.
- **What counts as a blunt blow**: one of an empty hand or a blunt weapon, and a technique struck with the fists.
- **What gets through whole**: a cut that carries **Armament Haki**, and a **heavy cut**. Its weight is the damage it leaves the attacker with, before any armour.
- **What the steel does not stop**: all that is neither a cut nor a blunt blow, such as fire, explosions, arrows and falls, lands whole.
- **It is metal** only while a blade is out: lightning and rust bite then, and not once the blades are in.
- [Spider](#spider) has its own, much stronger shares.
- **Thrown by a blow** against a soft wall (wood, leaves, glass...) with the blades out, the user cuts through it instead of stopping there.

### Black Steel { #black-steel }

Once **Busoshoku Haki: Hardening** is learnt, keep it on with a blade out (its full-body form counts too): the blades turn black and the user has [Black Steel](../effects.md#black-steel) in place of Steel Body.

- **Only Haki cuts it**: no cut is heavy enough any more, only one that carries Armament Haki gets through. The shares stay those of the steel: x0.3, x0.2 awakened, nothing at all under Spider.
- **It costs Haki**: each cut it stops takes **40** off the Haki gauge, once every 0.5 s at most, on top of what Hardening drains. For scale, a full gauge holds 140 for each point of Haki. An ally's blow costs nothing.
- With the gauge empty, the user is back to Steel Body.
- **Haki on the attack**: with Hardening on, every cut of the fruit hits a Logia and takes the Haki's own bonus to damage.

### Blades and bare hands { #hands }

- Spar Claw and Spiral Hollow work with an **empty main hand** only. An item held puts them out of use, not away. What the user picks up meanwhile goes to the bag, not to the hand.
- A **sword in hand adds nothing** to the fruit's techniques: they cut as hard with or without it.
- With Spar Claw out and the hand empty, the hands **count as a sword** for the techniques that need one.
- With either out, the hands strike at an **iron sword's pace**, 1.6 blows a second. The strength of the user's bare hands (Punch Damage) is added to the blow.
- A **full blow** is one struck with at least 90 % of the attack bar back.

## What the blades cut in the world { #cut-blocks }

| Matter | Blocks | Cut by |
|---|---|---|
| Soft | wood (logs and planks, and the doors, trapdoors, fences, gates, stairs, slabs, pressure plates and buttons made of it), ladders, scaffolding, bookshelves, leaves, wool, carpets, glass, webs, bamboo, plants, crops, cactus, melons, pumpkins, hay, mushrooms, candles | Sparkling Daisy, Atomic Spar, Spar Break, Spar Kick, the cut Spar Claw sends on, Atomic Spurt's strike |
| Stone | stone, cobblestone, granite, diorite, andesite, tuff, sandstone, bricks, stone and mud bricks, terracotta, calcite, dripstone, quartz, netherrack, and the stairs, slabs and walls of stone, cobblestone, bricks and stone bricks | Sparkling Daisy and Atomic Spar only |

- Anything else stops a cut: earth, sand, ores, deepslate, obsidian, metal. Only the part of the edge that meets it stops; the rest goes on.
- A block that holds something (a chest, a furnace) and the ground under the user's feet are never cut. One flying cut (each edge of an X) opens 64 blocks at most.
- A cut aimed a little down at a foe skims the ground instead of digging into it.
- The base mod's griefing options and the protected areas hold. With the server option `supaCutsBlocks` off (`serverconfig/inorework-server.toml`, on by default), the blades open no block at all: the cuts and the rushes stop at the walls.

## Spar Claw { #spar-claw }

![](../abilities/spar-claw.png){ .ability-icon } *Active · Toggle · Punch*

Press: the fingers turn into blades, until the ability is pressed again. Each bare-handed blow cuts, at an iron sword's pace. With a full blow the cut goes on past the foe it hits, for half its damage, through every body on its way and through soft blocks. Awakened, every blow sends its cut on, full or not.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s, once put away |
| Damage | 7 a full blow |
| Attack Speed | 1.6 blows a second |
| Cut carries on | 4 blocks, for 3.5 |
| Width | 2 blocks (the cut sent on) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s, once put away |
| Damage | <span class="awk-v">7 (+3.5)</span> a full blow |
| Attack Speed | 1.6 blows a second |
| Cut carries on | <span class="awk-v">6 blocks</span>, for <span class="awk-v">3.5 (+1.75)</span> |
| Width | 2 blocks (the cut sent on) |

</div>

- The user has [Steel Body](../effects.md#steel-body) the whole time.
- A blow struck before the attack bar is back is weaker, as with a sword: down to a fifth of its damage.
- **The hands are tools**: they work wood as fast as an iron axe, and leaves, webs and wool as fast as shears. Leaves, webs, vines and glow lichen drop whole, as with shears.
- While Spiral Hollow's saws turn, the saws strike in place of the claws.
- [Blade Climb](#blade-climb) needs the claws out.

## Spider { #spider }

![](../abilities/spider.png){ .ability-icon } *Active · Guard*

Press: arms crossed, the user hardens the whole body into steel and cannot move. Cuts do nothing, everything else does very little, nothing pushes, and whoever strikes with bare hands is cut. Press again to let go.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s, plus the time it was held (9 s at most) |
| Duration | 5 s at most |
| A cut deals | nothing |
| A heavy cut, which lands by half | 18 damage or more |
| Everything else deals | x0.3 |
| Knockback | none |
| Bare hands cut | 3 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s, plus the time it was held (<span class="awk-v">11 s</span> at most) |
| Duration | <span class="awk-v">7 s at most</span> |
| A cut deals | nothing |
| A heavy cut, which lands by half | 18 damage or more |
| Everything else deals | x0.3 |
| Knockback | none |
| Bare hands cut | <span class="awk-v">6 (+3)</span> |

</div>

- **Haki gets through by half**: a cut with Armament Haki, or one of 18 damage or more, deals x0.5. In [Black Steel](#black-steel), the Haki cut only.
- **Everything else** is really everything: fists, arrows, fire, explosions, falls, lightning (still +25 % on what is left). Only the void and commands go through.
- **Bare hands**: a player or a creature that strikes close with an empty hand is cut at each blow. Hands turned into blades are not.
- It is a guard: a technique that breaks guards breaks it, and that blow lands.

## Sparkling Daisy { #sparkling-daisy }

![](../abilities/sparkling-daisy.png){ .ability-icon } *Active · Charge · Dash*

Press: wrists joined, the user rushes ahead through everyone and through every wall of wood or stone in the way. Each body is cut once. If the rush cut someone, the cut goes on past the place where the user stops, for half the damage.

**Hold the key** to go farther, up to 1.5 s more. Held to the end, the rush leaves by itself fully charged, and edges fan out where it stops.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 18 |
| Range | 8 blocks |
| Fully charged range | 12 blocks |
| Charge | 0.6 s, then up to 1.5 s with the key held |
| Cut carries on | 4 blocks, for 9 |
| Edges, fully charged | 3 of 7 damage, 4 blocks far |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Range | <span class="awk-v">12 blocks</span> |
| Fully charged range | 12 blocks |
| Charge | 0.6 s, then up to 1.5 s with the key held |
| Cut carries on | <span class="awk-v">6 blocks</span>, for <span class="awk-v">9 (+4.5)</span> |
| Edges, fully charged | <span class="awk-v">5</span> of <span class="awk-v">7 (+3.5)</span> damage, 4 blocks far |

</div>

- Between a short press and a full charge, the range grows with the time held. Awakened, the rush goes 12 blocks from a short press: holding the key only brings the edges.
- **Walls**: the rush and the cut that goes on open wood and stone; the edges open soft blocks only. A wall the blades cannot cut stops the user there. The [rules for blocks](#cut-blocks) hold.
- The rush also strikes who is within 0.8 blocks of its way, never through a wall that still stands.
- The edges go through everybody. A body met by several of them is cut by each, and one the rush already cut can be cut again.
- On the ground the rush follows the ground, or climbs a little if the user looks up; in the air it goes where they look. The fall before and during it is forgotten.
- A charge cut short costs part of the cooldown.

## Atomic Spar { #atomic-spar }

![](../abilities/atomic-spar.png){ .ability-icon } *Active · Melee and shot*

Press: arms crossed, then torn down. A great X cuts everyone close in front of the user, then flies on through all it meets, walls of wood and stone included. Awakened, the X flies farther and a second one follows it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | 20 |
| Range | 3.5 blocks (area ahead) |
| Charge | 0.4 s |
| The flying X | 10 damage, 8 blocks far |
| X in a row | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Range | 3.5 blocks (area ahead) |
| Charge | 0.4 s |
| The flying X | <span class="awk-v">10 (+5)</span> damage, <span class="awk-v">14 blocks</span> far |
| X in a row | <span class="awk-v">2</span>, 0.5 s apart |

</div>

- Whoever took the close blow is not cut again by the first X. The awakened second X cuts everybody on its way, the same foes included.
- Each X cuts a body once and never weakens. Its two edges are 3.2 blocks long. See the [rules for blocks](#cut-blocks).
- The second X goes where the user looks as it leaves.
- A charge cut short costs part of the cooldown.

## Spar Break { #spar-break }

![](../abilities/spar-break.png){ .ability-icon } *Active · Shot*

Press: the arms cross again and again, and each time a wide level cut flies ahead where the user looks at that moment. Each cut lands on its own: one foe can take them all.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 24 (4 cuts of 6) |
| Hits | 4, 0.3 s apart |
| Range | 10 blocks |
| Width | 3 blocks |
| Charge | 0.15 s |
| Cut carries on | 4 blocks, for 3 a cut |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">36 (+18)</span> (6 cuts of 6) |
| Hits | <span class="awk-v">6</span>, 0.3 s apart |
| Range | 10 blocks |
| Width | 3 blocks |
| Charge | 0.15 s |
| Cut carries on | <span class="awk-v">6 blocks</span>, for <span class="awk-v">3 (+1.5)</span> a cut |

</div>

- Past the first foe it meets, each cut goes on for half its damage, and never farther than its 10 blocks in all.
- The cuts open soft blocks; stone stops them.

## Spiral Hollow { #spiral-hollow }

![](../abilities/spiral-hollow.png){ .ability-icon } *Active · Punch*

Press: saws spin around the forearms. Each bare-handed blow cuts three times in place of once, and a full blow makes the foe bleed, deeper as the blows go on. Hold the attack key on a block to drill it. Press again to put the saws away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s, once they are in |
| Damage | 9 a blow (3 cuts of 3) |
| Hits | 3 a blow |
| Duration | 6 s |
| Bleeding | 4 s, up to level II |
| Charge | 0.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s, once they are in |
| Damage | <span class="awk-v">9 (+4.5)</span> a blow |
| Hits | 3 a blow |
| Duration | <span class="awk-v">9 s</span> |
| Bleeding | 4 s, up to <span class="awk-v">level III</span> on a creature |
| Charge | 0.2 s |

</div>

- **Bleeding**: each full blow starts its 4 s over. Full blows on the same foe, each within 2 s of the last, deepen it: level II at the third, and, awakened, level III at the fifth, never on a player. Levels I and II take 2 health a second, level III takes 4.
- A blow struck before the attack bar is back is weaker, and does not bleed.
- **The saws are tools**: they work what an iron pickaxe or an iron axe works, as fast, iron ore included.
- The saws strike in place of Spar Claw's fingers: no cut goes on past the foe meanwhile.
- A press in the first half second does not put them away.

## Atomic Spurt { #atomic-spurt }

![](../abilities/atomic-spurt.png){ .ability-icon } *Active · Toggle · Dash*

Press: blades under the feet turn into skates, until the ability is pressed again. The user is faster and glides as on ice. Gliding straight ahead gathers momentum. Once sparks fly all around the feet, **press the attack key**: the user rushes ahead and strikes, and the cut goes on past its target for half the damage. The skates stay on.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s once put away, or what is left of the strike's 15 s |
| Damage | 20 |
| Range | 10 blocks |
| Speed | +40 % |
| Momentum fills in | 1.5 s |
| Cut carries on | 4 blocks, for 10 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s once put away, or what is left of the strike's 15 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Range | 10 blocks |
| Speed | <span class="awk-v">+60 %</span> |
| Momentum fills in | <span class="awk-v">1 s</span> |
| Cut carries on | <span class="awk-v">6 blocks</span>, for <span class="awk-v">10 (+5)</span> |

</div>

- **Momentum** fills on the ground, straight on and at speed. A wide turn or a stop empties it in half a second; a jump neither fills nor empties it.
- The rush stops at the first foe it meets. The strike cuts everyone in front within 3 blocks, in sight. The rush and the cut that goes on open soft blocks.
- **The strike has its own wait** of 15 s, during which the skates still work but gather no momentum. Put away before it is over, the ability is on cooldown for what is left of it; otherwise for 1 s.

## Spar Kick { #spar-kick }

![](../abilities/spar-kick.png){ .ability-icon } *Active · Shot*

Press: a leg turned into a blade kicks up, and a tall cut flies straight ahead to the first foe it meets, where it stops. Awakened, both legs kick, one after the other.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 12 |
| Hits | 1 |
| Range | 12 blocks |
| Charge | 0.3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | <span class="awk-v">24 (+12)</span> (2 cuts of 12) |
| Hits | <span class="awk-v">2</span>, 0.35 s apart |
| Range | 12 blocks |
| Charge | 0.3 s |

</div>

- The cut is upright, 2.8 blocks tall. It opens soft blocks; stone stops it.
- The second kick goes where the user looks as it leaves.
- A charge cut short costs part of the cooldown.

## Counter Cut { #counter-cut }

![](../abilities/counter-cut.png){ .ability-icon } *Active · Counter*

Press: an arm turned into a blade goes up for an instant. The first melee blow that comes is stopped whole, and its striker is cut back. If nothing came, the cooldown is short.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (4 s if nothing came) |
| Damage | 12 |
| Parry | 0.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (4 s if nothing came) |
| Damage | <span class="awk-v">12 (+6)</span> |
| Parry | <span class="awk-v">0.8 s</span> |

</div>

- It stops one blow, struck by the foe's own body within 5 blocks (farther for a foe bigger than a man). Arrows, projectiles, explosions and cuts sent flying are not stopped.
- A blow that carries Haki is stopped too. An ally's stray blow sets nothing off.

## Blade Climb { #blade-climb }

![](../abilities/blade-climb.png){ .ability-icon } *Active · Movement*

With [Spar Claw](#spar-claw) out, against a wall: press to plant the blades in it. **Hold the jump key** to climb; let it go to hang there. Press again to let go of the wall.

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Duration | 4 s |
| Speed | 4 blocks a second |

- With the jump key held all along, it climbs about 16 blocks.
- It works on any wall within a quarter of a block of the user, whatever it is made of, and harms no block.
- It ends early once the user has been off the wall for 0.3 s, has climbed and stands on the ground again, or puts Spar Claw away.
- The fall is forgotten while the user holds on: hanging from a wall in the middle of a fall saves them.
- Without the claws ("Spar Claw must be out") or without a wall ("No wall to climb"), nothing happens and the ability waits 0.5 s.
- A press in the first half second does not let go.

<div class="awk-only" markdown>

## Hamono Sekai { #hamono-sekai }

![](../abilities/hamono-sekai.png){ .ability-icon } *Active · Area · Awakening*

Awakened. The world of blades: the user puts both hands on the ground, and blades rise from it all around. Every 2 s a wave of sabres runs from the user toward the foe they look at, and whoever runs on the blades is cut. The rest of the kit can be used meanwhile. Press again to end it.

| Stat | Value |
|---|---|
| Cooldown | 90 s |
| Charge | 1.5 s |
| Duration | 15 s |
| Radius | 24 blocks |
| Damage | 14 a wave |
| Hits | 7 waves, one every 2 s |
| Range | 18 blocks (each wave) |
| Width | 1.9 blocks (each wave) |
| Running on the blades | 2 damage for each second of running |

- Its figures are made for the awakened fruit: the awakening's x1.5 does not apply to it.
- **The land** stays where the user put it up and does not follow them. It reaches 12 blocks over its middle and 8 under it. The blocks themselves never change, and no blade stands under water.
- **The waves** go toward the foe nearest to where the user looks (within 35 degrees and 18 blocks), or straight ahead without one. A line of light shows the way half a second before, and the wave does not turn any more. It cuts every body on its line once, climbs a step of one block, runs down up to three, and stops at a wall of two blocks or at water.
- The waves leave from the user's feet while they stand on the land, from its middle otherwise.
- **Underfoot**: only running is cut. Walking or sneaking on the blades does nothing. A creature counts as running above 4 blocks a second.
- **The user and their allies glide** over it: +40 % speed, as on ice. A user with Atomic Spurt's skates on keeps the skates' own speed.
- The user has [Steel Body](../effects.md#steel-body) as long as it lasts. In [Black Steel](../effects.md#black-steel), the blades of the land are black too.
- **Size**: a bigger user's land is wider, 48 blocks of radius at most.
- It ends if the user dies, loses the fruit or leaves. A press in its first half second does not end it. A cast cut short costs part of the cooldown.
- NPCs never use it.

</div>

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it. The distances are for an NPC of a man's size, and grow with it.

- **Spar Claw** out within 5 blocks of its target if its hand is empty, put away past 10.
- **Atomic Spurt** toward a target 9 to 26 blocks away: it strikes by itself once its momentum is full and the target is within 10 blocks and in sight. It puts the skates away within 3 blocks.
- **Sparkling Daisy** to come in, from 4 to 8 blocks. It never holds the key, so no fully charged rush.
- **Atomic Spar** within 3 blocks, **Spar Break** from 4 to 9, **Spar Kick** from 5 to 11.
- **Spiral Hollow** within 4 blocks, with an empty hand, on a target that holds up a shield or a guard.
- **Counter Cut** in time with the foe: once it has felt two melee blows of the same foe at a steady pace (less than 2 s apart), it raises its arm just before the next one is due. Break the rhythm to get past it.
- **Spider** after a heavy cut (12 or more), or against a foe with a sword or an axe who has cut it twice in a row. It lets go after 1.5 s without a cut.
- It never uses Blade Climb nor Hamono Sekai.
- It has **Black Steel** too, with its Hardening on and at least 50 of Busoshoku Haki.
