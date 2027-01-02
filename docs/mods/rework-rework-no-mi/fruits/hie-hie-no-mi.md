---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "aokiji"
  - "kuzan"
  - "blue pheasant"
  - "admiral"
  - "ice"
  - "cold"
  - "freeze"
  - "frozen"
  - "logia"
  - "ice age"
  - "ice time"
  - "partisan"
  - "pheasant beak"
  - "ice saber"
  - "ice travel"
  - "walk on water"
  - "awakening"
  - "awakened"
---

# Hie Hie no Mi

![](../fruit-icons/hie-hie-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Hie Hie no Mi (`mineminenomi:hie_hie_no_mi`) |
| **Abilities** | 15: 12 active, 3 passive, of which 1 unlocks once awakened and 1 needs Busoshoku Haki |

The ice Logia of Kuzan, Admiral Aokiji, made again from scratch. Its blows lay **notches of [cold](#cold)** on a foe, who gets slower with each. The fourth notch turns them into a **[statue of ice](#frozen)**, and the first blow that breaks the statue hurts much more.

So the kit plays in two steps: fill the notches with quick or wide techniques, then strike the statue with the heaviest blow at hand. The user also walks on the sea, and hides inside the ice. Awakened, **[Eikyu Todo](#eikyu-todo)** freezes the land around the user, and every other technique grows (figures in gold under **Awakened**).

Found in the base mod's **golden Devil Fruit box**, in place of the original. A player who already ate the original gets this one when they log in: see [From the original fruit](#from-the-original).

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **From afar**: [Ice Pick](#ice-pick), a quick dart, or the six lances of Partisan; [Ice Block: Pheasant Beak](#ice-block-pheasant-beak), a great bird that goes through everyone.
- **Filling the notches**: [Ice Ball](#ice-ball), three at once; [Ice Time Capsule](#ice-time-capsule), a wave along the ground that holds the feet.
- **Freezing at once**: Ice Time, the other mode of [Ice Time Capsule](#ice-time), by touch.
- **All around**: [Ice Age](#ice-age), the ground and the sea frozen 48 blocks around; [Ice Star](#ice-star), a rain of lances.
- **Breaking the statue**: Avalanche, the other mode of [Ice Block: Phalanx](#avalanche), a great block that falls; [Ice Glove](#ice-glove), a fist hardened with Haki.
- **Up close**: [Ice Saber](#ice-saber), a sword of ice.
- **Defending**: [Ice Block: Phalanx](#ice-block-phalanx), a wall; [Kudakegōri](#kudakegori), a statue that breaks in the user's place.
- **Moving**: [Hyōro](#hyoro), a road of ice; [Ice Travel](#ice-travel), inside the ice.
- **Always there**: the [Ice Body](#ice-body) and the hidden [Hie Immunities](#hie-immunities).
- **Awakened**: [Eikyu Todo](#eikyu-todo), a frozen land 32 blocks around that follows the user.

**Rules the whole kit shares**

- **Every blow lands**, even on a body still flinching from the one before. A notch comes only with a blow that hurt.
- **Cooldowns start when a technique is over**, but for [Ice Age: Lasting](#ice-age-lasting). A cast cut short costs a share of the cooldown.
- **A second press** ends a technique that lasts only from 0.5 s after it began.
- **On nobody**, Ice Glove costs only [3 s](../index.md#miss). Ice Time costs its whole cooldown.

### Cold { #cold }

Each notch of [Cold](../effects.md#cold) slows a foe a little more.

| Notches | Speed | Jump | Blows |
|---|---|---|---|
| 1 | -10 % | as usual | as usual |
| 2 | -20 % | a little lower (still one block) | as usual |
| 3 | -30 % | a little lower | 15 % slower |
| 4 | [Frozen](#frozen) | | |

- **How it goes**: after 6 s without cold, one notch falls, then one every 3 s. Fire, lava and magma take them all at once.
- **Wet foes** (in water, in bubbles, or soaked by a technique) take **one notch more** from a blow, once every 3 s.
- **No cold takes on**: another user of this fruit, a user of the [Gura Gura no Mi](gura-gura-no-mi.md), a player in creative mode, or a foe who was a statue less than 6 s ago.
- **A user of the base mod's Yuki Yuki no Mi** never goes past the first notch, and is never frozen.

### Frozen { #frozen }

A [Frozen](../effects.md#frozen) foe is a statue of ice: they cannot move, strike, use an item or a technique, and nothing pushes them.

| Who | Time as a statue |
|---|---|
| A creature or an NPC | 3 s |
| A player | 1.5 s |
| A player whose feet were held by the ice in the last 6 s | 1 s |
| Anyone with Armament Haki on | 0.75 s |
| A user of the [Magu Magu no Mi](magu-magu-no-mi.md) | half of these times |

- **The first blow breaks the statue** and deals more: **+50 %** of the blow (10 at most), **and 4 %** of the foe's max health (40 at most). Every foe of the statue gets this bonus, not only the user.
- **An ally's blow** frees the foe with no bonus. Fire and magma free them with no bonus too. A fall or a poison breaks nothing.
- **Becoming a statue** takes the foe off their mount, and ends the technique they were charging: it waits 2 s before it can be used again. What already lasted goes on.
- **Afterwards**, no cold at all takes on them for **6 s**, whichever user it comes from.
- **Too big**: a body more than twice the user's size never turns to a statue, and its feet are never held. It stays at three notches. Bosses have no other protection.
- **A statue under water** does not drown.
- One technique can still be used from inside: Bison Colossus, of the [Ushi Ushi no Mi, Model: Bison](ushi-ushi-no-mi-model-bison.md). It breaks the ice.

### Feet in Ice { #feet-in-ice }

[Ice Time Capsule](#ice-time-capsule) and [Ice Age](#ice-age) hold the feet of a foe for **1 s** ([Feet in Ice](../effects.md#feet-in-ice)): they cannot walk, swim or jump, but still turn, strike and use their techniques, except those that move them. Then their feet cannot be held again for 6 s.

### The ice on the ground { #laid-ice }

- **It takes the place of the top block**, or of the surface of the water, and gives everything back when it melts, plants included. Only the ice of [Ice Age: Lasting](#ice-age-lasting) stays.
- **It is packed ice**, and blue ice once the fruit is awakened: [Ice Travel](#ice-travel) works in both.
- **Techniques of fire and magma melt it** where they reach it, by squares of 4 blocks.
- **If the user dies, leaves or changes world**, the ice that was to melt goes at once.
- **Where blocks may not be changed** (the base mod's ability griefing turned off, a protected area), the ice of Ice Age is only drawn on the ground, and strikes all the same.

### Against magma { #against-magma }

Between this fruit and the [Magu Magu no Mi](magu-magu-no-mi.md), some rules are their own.

- **Each touches the other without Haki**: magma goes through no body of ice, nor ice through a body of magma.
- **Frozen and Molten** last half as long between the two.
- **When two shots cross**, that of the higher doriki goes on, with half its damage. Within 10 % of each other, both are gone. If only one of the two fruits is awakened, its shot wins, whatever the doriki. The waves of Ice Time Capsule, the wall of Phalanx and the block of Avalanche count as shots here.
- **When two awakened lands meet**, a wall of steam 5 blocks wide stands between them: nobody burns or freezes in it. Every 6 s a gust, seen 1 s before, carries whoever stands there 5 blocks along it, the two users too.

## Ice Pick { #ice-pick }

![](../abilities/ice-pick.png){ .ability-icon } *Active · Shot · ALT: Partisan*

Darts and lances of ice. Two modes, switched with the base mod's ALT mode key.

### Ice Pick { #ice-pick-dart }

![](../abilities/ice-pick.png){ .ability-icon } A dart of ice flies straight ahead. It is the quickest way to lay a notch of [Cold](../effects.md#cold).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s |
| Charge | 0.2 s |
| Damage | 4 |
| Darts | 1 |
| Notches of cold | 1 |
| Range | 20 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s |
| Charge | 0.2 s |
| Damage | <span class="awk-v">4 (+2)</span> |
| Darts | <span class="awk-v">3</span>, in a fan |
| Notches of cold | 1 |
| Range | 20 blocks |

</div>

- Awakened, the three darts are one blow: a foe takes one of them, never more.

### Ice Block: Partisan { #ice-block-partisan }

![](../abilities/ice-block-partisan.png){ .ability-icon } Lances of ice freeze at the user's sides and fly one after the other, in 0.8 s, to where the user looks. The user can turn to another foe between two lances.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.4 s |
| Damage | 3 a lance (18 in all) |
| Lances | 6 |
| Notches of cold | 2 on a foe: with the first lance, then with the third |
| Range | 24 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">1.8 (+0.9)</span> a lance (<span class="awk-v">18 (+9)</span> in all) |
| Lances | <span class="awk-v">10</span>, from a wheel behind the user |
| Notches of cold | 2 on a foe: with the first lance, then with the third |
| Range | 24 blocks |

</div>

- The lances go through the walls of hardened snow of the base mod's Yuki Yuki no Mi.

## Ice Block: Pheasant Beak { #ice-block-pheasant-beak }

![](../abilities/ice-block-pheasant.png){ .ability-icon } *Active · Shot*

A great pheasant of ice leaves the user's arm and flies straight ahead, through every foe on its way. Each takes its blow once, and two notches of [Cold](../effects.md#cold).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.8 s |
| Damage | 20 |
| Notches of cold | 2 |
| Range | 28 blocks |
| Width | 3 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.8 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Notches of cold | 2 |
| Range | <span class="awk-v">40 blocks</span> |
| Width | <span class="awk-v">5 blocks</span> |

</div>

- It breaks on the first wall it meets.

## Ice Ball { #ice-ball }

![](../abilities/ice-ball.png){ .ability-icon } *Active · Zone*

Two shells of ice shut on the foe the user looks at. The ball stays where the foe stood as the user pressed, and shuts half a second later: whoever is still in it takes the blow and three notches of [Cold](../effects.md#cold). On a foe who already has one notch, that is a [statue](#frozen).

Awakened, the ball opens again 0.7 s after it shut, and strikes the foes around it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.5 s, the time to get out |
| Damage | 8 |
| Notches of cold | 3 |
| Range | 20 blocks |
| Radius | 1.35 blocks |
| As it opens | nothing |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.5 s, the time to get out |
| Damage | <span class="awk-v">8 (+4)</span> |
| Notches of cold | 3 |
| Range | <span class="awk-v">28 blocks</span> |
| Radius | 1.35 blocks |
| As it opens | <span class="awk-v">8 (+4)</span> and 1 notch to the foes within <span class="awk-v">3 blocks</span> of the ball |

</div>

- **The opening spares** the foes the ball had shut on: it would break their ice.
- **A taller foe** is taken in a bigger ball, 8 blocks in radius at most.
- **On the user's own [Eikyu Todo](#eikyu-todo) land**, it takes a foe who stands on it up to 40 blocks away.

## Ice Time Capsule { #ice-time-capsule }

![](../abilities/ice-time-capsule.png){ .ability-icon } *Active · Wave · ALT: Ice Time*

The same freeze, from afar along the ground or by the hand. Two modes, switched with the base mod's ALT mode key.

### Ice Time Capsule { #ice-time-capsule-wave }

![](../abilities/ice-time-capsule.png){ .ability-icon } A wave of ice runs along the ground. The first foe it reaches takes the blow and two notches of [Cold](../effects.md#cold), and their feet are held ([Feet in Ice](../effects.md#feet-in-ice)). The wave stops there.

Awakened, three waves leave on the same line, 0.3 s apart, each higher and wider than the last. Each one takes a foe the others have not had.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | 8 |
| Notches of cold | 2 |
| Hold | 1 s, by the feet |
| Range | 18 blocks |
| Waves | 1 |
| Width | 2.3 blocks |
| Height | 0.85 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">8 (+4)</span> |
| Notches of cold | 2 |
| Hold | 1 s, by the feet |
| Range | 18 blocks |
| Waves | <span class="awk-v">3</span>, for up to 3 foes |
| Width | <span class="awk-v">2.2, 2.9, then 3.6 blocks</span> |
| Height | <span class="awk-v">1, 2, then 3 blocks</span> |

</div>

- **The wave follows the ground**: it climbs a step of one block, goes down 3, and runs over water. A wall or a deeper drop stops it.
- **Jump over it**: a foe whose feet are higher than the wave is not taken.
- The rest of the kit can be used while it runs.
- **On the user's own [Eikyu Todo](#eikyu-todo) land**, the waves rise 3 blocks in front of the place the user looks at, up to 40 blocks away.

### Ice Time { #ice-time }

![](../abilities/ice-time.png){ .ability-icon } A hand laid on a foe freezes them at once: after the blow, they are [Frozen](../effects.md#frozen), whatever their notches.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 24 s |
| Charge | 0.5 s |
| Damage | 4 |
| Notches of cold | 4: a statue at once |
| Range | 3 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 24 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">4 (+2)</span> |
| Notches of cold | 4: a statue at once |
| Range | <span class="awk-v">5 blocks</span> |

</div>

- With the user's Busoshoku Haki: Hardening on, the hand touches a Logia.
- On a foe too big to be frozen, it lays three notches instead.

## Ice Age { #ice-age }

![](../abilities/ice-age.png){ .ability-icon } *Active · Zone · ALT: the ice stays*

A hand to the ground, and everything freezes around the user, the sea too. The foes near the user take the blow, two notches of [Cold](../effects.md#cold), and their feet are held ([Feet in Ice](../effects.md#feet-in-ice)). The ice runs twice as far as the blow. Two modes, switched with the base mod's ALT mode key.

Awakened, the front of ice stands up like a breaker as it runs out, and reaches foes in the air.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1.5 s (Ice Circle: none) |
| Damage | 8 |
| Notches of cold | 2 |
| Hold | 1 s, by the feet (Ice Circle: none) |
| Radius of the blow | 24 blocks, crossed in 0.8 s |
| Radius of the ice | 48 blocks |
| Height of the front | on the ground: a jump does not save |
| Duration | 20 s, or until pressed again |
| Ice Circle | radius 6 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1.5 s (Ice Circle: none) |
| Damage | <span class="awk-v">8 (+4)</span> |
| Notches of cold | 2 |
| Hold | 1 s, by the feet (Ice Circle: none) |
| Radius of the blow | <span class="awk-v">32 blocks</span>, crossed in <span class="awk-v">1.6 s</span> |
| Radius of the ice | <span class="awk-v">64 blocks</span> |
| Height of the front | from 0.5 block near the user to <span class="awk-v">5 blocks</span> where its blow ends |
| Duration | 20 s, or until pressed again |
| Ice Circle | radius 6 blocks |

</div>

### Ice Age: the ice melts { #ice-age-melting }

![](../abilities/ice-age.png){ .ability-icon } The ice stays 20 s. Press again and it all melts. The cooldown starts when the ice is gone; the rest of the kit can be used on it meanwhile.

### Ice Age: Lasting { #ice-age-lasting }

![](../abilities/ice-age-lasting.png){ .ability-icon } The same, but the ice **stays for good**, and the cooldown starts as soon as the cold leaves the user's hand.

- **Only on the world's own ground and water.** What somebody built, structures, ores, containers and every place the user may not change for good only freeze for 20 s.
- **The wild plants** on that ground are gone, with nothing to pick up. Saplings and crops are spared: the ground under them only freezes for 20 s.
- **Fire and magma techniques melt it**, even much later: water comes back on water, earth on earth.

### Ice Circle { #ice-circle }

**Pressed in the air**, in either mode, the user dives straight to the ground or the water and freezes a circle of 6 blocks. Every foe in it takes the blow and the two notches, but their feet are not held. The dive does the user no harm.

- **Where it goes**: the cold follows the ground, up and down hills, and runs around trees and pillars. It does not enter a closed house, a cellar or the floor above.
- **The edge of the ice is ragged**: in places it stops a few blocks short of its radius.
- **Giants**: the ice never goes past 64 blocks (80 awakened), and the blow past half of that.

## Ice Saber { #ice-saber }

![](../abilities/ice-saber.png){ .ability-icon } *Active · Weapon*

A breath on a handful of grass, and a sword of ice is in the user's hand. Every second blow lays a notch of [Cold](../effects.md#cold). Press again to let it melt.

Awakened, each swing also sends a blade of frost ahead of the user.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s, from when the sword is gone |
| Damage | 8 a blow |
| Notches of cold | 1 every 2 blows |
| Duration | 20 s, or until pressed again |
| Blade of frost | none |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s, from when the sword is gone |
| Damage | <span class="awk-v">8 (+4)</span> a blow |
| Notches of cold | 1 every 2 blows |
| Duration | <span class="awk-v">30 s</span>, or until pressed again |
| Blade of frost | <span class="awk-v">8 (+4)</span>, up to <span class="awk-v">8 blocks</span> away |

</div>

- **The sword and its frost are one blow**: a foe takes one of the two for a swing, never both. A swing that touches several foes counts once toward the notch.
- **The blade of frost** leaves only when the sword is ready to strike again, and a wall stops it.
- **The weapon in hand** goes into the bag, and comes back to its place when the sword melts, if nobody moved it. With the hand and the bag both full, the press is refused ("Your hand and your bag are full: no place for the sword.").
- With Armament Haki on, the blade is imbued.

## Ice Block: Phalanx { #ice-block-phalanx }

![](../abilities/ice-block-phalanx.png){ .ability-icon } *Active · Wall · ALT: Avalanche*

One mass of ice, raised as a wall or let fall on a foe. Two modes, switched with the base mod's ALT mode key.

### Ice Block: Phalanx { #ice-block-phalanx-wall }

![](../abilities/ice-block-phalanx.png){ .ability-icon } A wall of real ice rises 2.5 blocks in front of the user and stops shots. The foe who breaks a block of it takes a lance of ice, with a notch of [Cold](../effects.md#cold).

Awakened, the wall is a rampart, one column in two a block lower, and three lances leave it: one for whoever broke it, two for the nearest other foes within 24 blocks.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.3 s |
| Duration | 8 s |
| Width | 5 blocks |
| Height | 3 blocks |
| Damage | 8 (the lance) |
| Lances | 1 a wall |
| Notches of cold | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.3 s |
| Duration | 8 s |
| Width | <span class="awk-v">9 blocks</span> |
| Height | <span class="awk-v">4 blocks</span> |
| Damage | <span class="awk-v">8 (+4)</span> (each lance) |
| Lances | <span class="awk-v">3</span> a wall, one blow a foe |
| Notches of cold | 1 |

</div>

- **The lances leave once**: breaking more of the same wall brings no other.
- **A blow made to break any guard** makes the whole wall burst, with no lance. An awakened user's wall holds against it.
- **Where blocks may not be placed**, a panel of ice stands there instead and stops the shots of the user's foes.
- **On the user's own [Eikyu Todo](#eikyu-todo) land**, the wall rises at the place the user looks at, up to 40 blocks away.
- **Giants**: 24 blocks wide and 16 high at most.

### Ice Block: Avalanche { #avalanche }

![](../abilities/ice-block-avalanche.png){ .ability-icon } A shadow fills on the ground the user looks at, then a great block of ice falls on it, 1.5 s after the press. The place does not change once the shadow is there. It is the heaviest blow of the kit, and it lays two notches of [Cold](../effects.md#cold).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 24 s |
| Charge | 1.5 s |
| Damage | 30 |
| Notches of cold | 2 |
| Range | 24 blocks |
| Width | 6 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 24 s |
| Charge | 1.5 s |
| Damage | <span class="awk-v">30 (+15)</span> |
| Notches of cold | 2 |
| Range | 24 blocks |
| Width | <span class="awk-v">9 blocks</span> |

</div>

- Under a roof, the block forms just below it. It breaks no block.
- **A player's statue** lasts at most as long as the block takes to fall: press before the last notch comes, not after. A creature or an NPC stays frozen long enough.

## Ice Star { #ice-star }

![](../abilities/ice-star.png){ .ability-icon } *Active · Zone*

The user leaps 6 blocks up and hangs there while a blizzard blows around the place they left. Then lances of ice rain on it: every foe inside takes one, and two notches of [Cold](../effects.md#cold).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 22 s |
| Charge | 0.5 s, the leap |
| Damage | 16 |
| Notches of cold | 2 |
| Radius | 8 blocks |
| Lances land | from 0.85 s to 1.8 s after the leap, the middle first |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 22 s |
| Charge | 0.5 s, the leap |
| Damage | <span class="awk-v">16 (+8)</span> |
| Notches of cold | 2 |
| Radius | <span class="awk-v">12 blocks</span> |
| Lances land | from 0.85 s to 1.8 s after the leap, the middle first |

</div>

- The user takes no fall damage from it, and may come down on the sea from any height: the water freezes under them.
- Under a ceiling, the lances form just below it. None falls into a closed house.
- **Giants**: the radius stops at 24 blocks (36 awakened).

## Hyōro { #hyoro }

![](../abilities/hyoro.png){ .ability-icon } *Active · Movement*

A road of ice forms before the user's feet, and they glide along it: over land, over water, up slopes of whole blocks, and across gaps of up to 6 blocks. Press again to stop.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s, from the end of the glide |
| Duration | 8 s, or until pressed again |
| Speed | x1.5 |
| Step Height | +0.5 block |
| Width | 2 blocks |
| The road melts | 5 s after it was laid |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s, from the end of the glide |
| Duration | <span class="awk-v">16 s</span>, or until pressed again |
| Speed | <span class="awk-v">x1.8</span> |
| Step Height | +0.5 block |
| Width | 2 blocks |
| The road melts | 5 s after it was laid |

</div>

- The rest of the kit can be used on the road.
- Going into the ice ([Ice Travel](#ice-travel)) or being frozen ends it.
- **Started on the user's own [Eikyu Todo](#eikyu-todo) land**, it does not stop by itself as long as the land stands.

## Kudakegōri { #kudakegori }

![](../abilities/kudakegori.png){ .ability-icon } *Active · Counter*

For three quarters of a second, the blow that comes breaks only a statue of the user: it does nothing at all, Haki or not. The user forms again 5 blocks behind whoever struck, facing them, and lays two notches of [Cold](../effects.md#cold) on them.

Awakened, a second statue takes the next blow, if it comes within 0.75 s of the first.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | 0.75 s |
| Blows stopped | 1 |
| Notches of cold | 2 |
| Forms again | 5 blocks behind the attacker |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Duration | 0.75 s, <span class="awk-v">then 0.75 s more after the first blow</span> |
| Blows stopped | <span class="awk-v">2</span> |
| Notches of cold | 2 a blow |
| Forms again | 5 blocks behind the attacker |

</div>

- It answers a blow, a shot or a technique that somebody gives. A fall or a fire that is nobody's hurts as usual.
- **An attacker more than 24 blocks away** takes the notches all the same, but the user forms again where they stood. It is the same when there is no free place behind the attacker.

## Ice Glove { #ice-glove }

![](../abilities/ice-glove.png){ .ability-icon } *Active · Fist · Busoshoku Haki*

The user's fist hardens, the ice closes on it, and it strikes the foe in front. It breaks their guard first, so the blow lands whole, it touches a Logia, and it lays a notch of [Cold](../effects.md#cold). Made to break a [statue](#frozen) from up close.

Awakened, the fist is 4 blocks wide and strikes everyone in it. The ice then breaks out behind the foe struck: the ground freezes in a fan for 5 s, and whoever stands there takes a notch.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | 16 |
| Notches of cold | 1 |
| Range | 3 blocks |
| Width | one foe |
| Guard broken | locked for 2 s |
| Ice behind the foe | none |
| Needs | Busoshoku Haki: Hardening mastered |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">16 (+8)</span> |
| Notches of cold | 1 |
| Range | 3 blocks |
| Width | <span class="awk-v">4 blocks</span>, every foe in it |
| Guard broken | locked for 2 s |
| Ice behind the foe | <span class="awk-v">6 blocks</span>, 1 notch, no damage |
| Needs | Busoshoku Haki: Hardening mastered |

</div>

- It stays out of the ability menu until the user has mastered Busoshoku Haki: Hardening.
- It costs nothing from the Haki gauge, and touches a Logia even with the user's own Haki off.

<div class="awk-only" markdown>

## Eikyu Todo { #eikyu-todo }

![](../abilities/eikyu-todo.png){ .ability-icon } *Active · Land · Awakening*

Awakened. Hands to the ground for 2 s, then the land around the user freezes, the sea too, in three tiers, and follows them. It lasts 2 minutes, or until they press again; the rest of the kit can be used on it meanwhile.

**Tier 1**, at once: snow and ice. Foes on the land slip as on ice, and their first notch of [Cold](../effects.md#cold) does not fall while they stay there.

**Tier 2**, 3 seconds later: the blizzard. Every 6 seconds a gust crosses the land in one direction, seen **1 s** before. It carries every foe in the open 4 blocks and lays a notch. The leaves of the trees turn to ice, and frozen waves stand on the water.

**Tier 3**, 5 seconds after tier 2: needles of ice rise, four clusters at most, and follow the user: the farthest sinks as a new one comes up. They shelter from the wind, foes too. Every 5 seconds a spike comes out of the ground under up to 3 foes: 5 health points and a notch. Rime shows under each of them **0.75 s** before.

**At its end**, by a second press or when its time is up, the wind drops for **0.75 s**, then every foe on the land takes 10 health points and is [Frozen](../effects.md#frozen) for 1 s at most.

| Stat | Value |
|---|---|
| Cooldown | 300 s, from the end of the land |
| Charge | 2 s |
| Duration | 120 s, or until pressed again |
| Radius | 32 blocks (server option `hieLandRadius`) |
| Gust (tier 2) | every 6 s, carries foes 4 blocks, 1 notch, warned 1 s before |
| Spikes (tier 3) | 5 and 1 notch, under up to 3 foes every 5 s, warned 0.75 s before |
| Damage at the end | 10 to every foe on the land, 0.75 s after its warning |
| Hold at the end | frozen 1 s at most |
| Techniques from the land | up to 40 blocks away |

- **The damage is the awakening's own**: the awakened x1.5 does not apply to it.
- **The land is the user's ice**: [Ice Time Capsule](#ice-time-capsule), [Phalanx](#ice-block-phalanx) and [Ice Ball](#ice-ball) start from the place of the land the user looks at, up to 40 blocks away. [Hyōro](#hyoro) no longer stops by itself.
- **Hiding from the gust**: a solid block at half the foe's height or more, within 2 blocks of them on the side the wind comes from. Statues are not moved.
- **Dodging the spike**: it follows its foe, but spares one who leaves the land or is more than 1.8 blocks over the ground when it comes out. It never comes under a statue.
- **How it spreads**: the ground within 8 blocks takes tier 1 at once, then the cold runs out as a wave. Each spot counts its own time from tier to tier. As the user moves, new ground freezes. Its edge has coves, up to 6 blocks deep.
- **What freezes**: the whole relief, the surface of the water and the trees; the biome turns too. Never what somebody built. Where somebody swims near the surface, the water stays open until they have gone.
- **Where blocks may not be changed** (the base mod's ability griefing turned off, a protected area), the ground stays as it is, but foes on it still slip and are still struck.
- **How it is cast**: standing still, on the ground. The press is refused in the air or on a mount.
- **Ended another way** (sea-prism stone, a net, the fruit lost), the last blow does not come.

**The server options**

- **Radius**: `hieLandRadius` in `config/inorework-server.toml`, 8 to 64 blocks, 32 by default. A giant's land is never larger; a smaller user's is smaller.
- **What stays**: AkumaLib's `logiaAwakeningTerrain` in `config/akumalib-server.toml`. `PERMANENT` (default): the frozen land stays for good, its needles and its biome included. `TEMPORARY`: everything comes back when it ends. `OFF`: the technique is refused ("This server does not let the land freeze.").
- **For this fruit alone**: a line in `logiaAwakeningTerrainFruits`, for example `"inorework:hie_hie_no_mi=TEMPORARY"`.
- **An NPC's land** never stays, whatever these options say.
- The fruit must be awakened ("The fruit must be awakened." otherwise).

</div>

## Ice Body { #ice-body }

![](../abilities/ice-body.png){ .ability-icon } *Passive · Logia*

The user's body is ice. Ordinary blows go through it, cold does nothing to it, and water freezes under its steps.

- **Blows go through**: the base mod's Logia body. Haki, sea-prism stone (kairoseki) and shockwaves still hit, by the base mod's rules. So does [magma](#against-magma), without Haki.
- **Arrows go on**: an arrow the body lets through goes on its way, and may strike whoever stands behind (server option `logiaDodge` in `config/akumalib-server.toml`, on by default; off, the arrow bounces off).
- **A bare fist that goes through it** takes a notch of [Cold](../effects.md#cold). A weapon or a shot brings nothing back. It needs no server option: it works even with the base mod's Logia return effect off.
- **Cold does nothing**: powder snow and every technique of ice.

**Walking on water**

- The water turns to packed ice under the user's steps, unless they crouch. The ice cracks, then breaks, **4 s** after they leave it.
- **How high they may fall on it**: 3 blocks at most, more for a giant, 1.5 for the smallest. From higher they go into the water, and must stand somewhere again before it freezes under them. [Ice Star](#ice-star) may end on it from any height.
- It stops while the user's power is cut, or near sea-prism stone.

## Ice Travel { #ice-travel }

![](../abilities/ice-travel.png){ .ability-icon } *Passive · Movement*

Crouch against any ice to go in. The user moves in it every way, sees through it and does not smother. Any ice will do: the world's, or what [Ice Age](#ice-age) and [Eikyu Todo](#eikyu-todo) laid.

| Stat | Value |
|---|---|
| Speed out of combat | 6.5 blocks a second |
| Speed in combat | 4 blocks a second |
| Reached through the ice | within 1.5 blocks |
| Set out | up to 8 blocks away |

- **From inside, the user can neither strike nor use a technique.** What already lasts may still be ended, but [Partisan](#ice-block-partisan), [Ice Saber](#ice-saber) and [Hyōro](#hyoro) stop as they go in.
- **A blow on the ice within 1.5 blocks of the user** still reaches them, and opens the ice up to them. Deeper, nobody reaches them without digging.
- **If the ice melts or their power is cut**, they are set in the nearest free place, up to 8 blocks away. Deeper than that, with their power cut, they smother.
- **Not allowed** on a mount, while frozen, or while charging a technique.
- NPCs do not do it.

## Hie Immunities { #hie-immunities }

*Passive · Hidden*

The resistances of a body of ice. They work by themselves and do not show in the ability menu.

- Immune to [Cold](../effects.md#cold), [Frozen](../effects.md#frozen) and [Feet in Ice](../effects.md#feet-in-ice): another user of the fruit cannot freeze them.
- Immune to the base mod's **Frozen** and **Frostbite** effects.
- The resistances the base mod gives to every Logia.

## From the original fruit { #from-the-original }

A player or an NPC who ate the base mod's Hie Hie no Mi gets this fruit when they join the world.

- **Same slots**: Ice Age, Ice Ball, Ice Saber and Ice Block: Pheasant Beak are replaced by the new ones where they were. So are three that are now a second mode: Ice Block: Partisan (in [Ice Pick](#ice-pick)), Ice Time (in [Ice Time Capsule](#ice-time-capsule)) and Ice Block: Avalanche (in [Ice Block: Phalanx](#ice-block-phalanx)). Those three start in the mode the player knew.
- **New**: Ice Star, Hyōro, Kudakegōri, Ice Glove once Busoshoku Haki: Hardening is mastered, and Eikyu Todo once the fruit is awakened. They are unlocked but not on the combat bar: put them there from the ability menu.
- **The original's ice sword** disappears from inventories: the new one lives only while [Ice Saber](#ice-saber) lasts.

## NPCs with this fruit

NPCs use the whole kit but Ice Age: Lasting and Ice Travel. They come to contact, and keep their heaviest blows for a statue.

- **From 8 to 20 blocks**: Ice Pick and Partisan, in turn.
- **A target that comes at them**, from 3 to 10 blocks: Ice Time Capsule.
- **A target with 2 notches or more**, within 20 blocks: Ice Ball.
- **A target with 3 notches**, within 3 blocks: Ice Time.
- **A statue**: Ice Glove within about 3 blocks, if their Haki hardening is on; Pheasant Beak from 6 to 28 blocks. They use no other shot on it.
- **A target that stands still for 1 s**, from 8 to 24 blocks: Avalanche. Keep moving.
- **2 foes or more within 8 blocks**: Ice Star. **3 or more within 10 blocks**: Ice Age. Theirs freezes only 24 blocks around, all of which strikes, awakened or not.
- **Within 4 blocks**: Ice Saber, put away once the target is more than 10 blocks off.
- **Shot at**: Phalanx.
- **Just struck, with less than half their health**: Kudakegōri. Wait for it to end before striking again.
- **Water or a void in the way**, from 6 to 24 blocks: Hyōro, straight to the target.

**Awakened, they raise [Eikyu Todo](#eikyu-todo)** too, once a fight has lasted 8 s, if their target is within 24 blocks, in sight, not frozen and not running away. They also need a reason: 2 foes or more where the land will be, less than 60 % of their health, or 20 s of fight. Never with another NPC's awakening within 64 blocks, nor where they may not change the ground. They stand still for the 2 s of the cast. The land ends 3 s after the last foe has left it, and everything comes back.
