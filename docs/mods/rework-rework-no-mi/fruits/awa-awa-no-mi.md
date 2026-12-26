---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "kalifa"
  - "cp9"
  - "soap"
  - "foam"
  - "bubble"
  - "bubbles"
  - "washed"
  - "slippery"
  - "fleece"
  - "golden hour"
  - "relax hour"
  - "tidal wave"
  - "soap sheep"
  - "soap defense"
  - "awa sekai"
  - "awakening"
  - "awakened"
---

# Awa Awa no Mi

![](../fruit-icons/awa-awa-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Wooden box](../../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden |
| **Replaces** | the base mod's Awa Awa no Mi (`mineminenomi:awa_awa_no_mi`) |
| **Abilities** | 11: 10 active, 1 passive, of which 1 unlocks once awakened |

The soap fruit of Kalifa, of CP9, made again from scratch. Its foam hardly hurts: it **washes** a body of its strength. A foe who is [Washed](#washed) walks slower, jumps lower, slips as on ice and strikes softer; from the second level on, whatever they hold slips from their hands; at the third they are as smooth as a doll of soap.

The user washes with the hand (Golden Hour), from afar (Relax Hour, Awa no Ori) or with the ground itself (Awa Jūtan), and gathers foam in a fleece (Soap Sheep) to throw a whole cloud or a tidal wave. Soap Defense, Awa Suberi and Awa Fūsen protect and carry the user. Water is the enemy of all of it. Awakened, **Awa Sekai** turns the ground and the walls around to foam.

Found in the base mod's **wooden Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit. A player who ate the original gets this one when they log in: Golden Hour, Hitsuji Gumo Relax Hour and Soap Defense take the slots of the original's abilities, and the rest of the kit is unlocked.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Washing a foe**: [Golden Hour](#golden-hour) by hand (the only way to level III), [Relax Hour](#relax-hour) and its [Tidal Wave](#tidal-wave), the carpet [Awa Jūtan](#awa-jutan), the bubble cage [Awa no Ori](#awa-no-ori).
- **The fleece**: [Soap Sheep](#soap-sheep) gathers foam, the [Fleece](#awa-fleece) gauge shows it; 40 of it make Relax Hour a cloud, 100 make the Tidal Wave.
- **Defending**: [Soap Defense](#soap-defense), an egg of soap; hardened by Busoshoku Haki.
- **Moving**: [Awa Suberi](#awa-suberi), a fast slide; [Awa Fūsen](#awa-fusen), a bubble that rises and takes the falls.
- **Cleaning**: [Sōji](#soji) takes moss, rust and wax off blocks and rinses allies.
- **Awakened**: [Awa Sekai](#awa-sekai), a land of foam 24 blocks around, and everything else grows.

## Washed { #washed }

The heart of the fruit: the [Washed](../effects.md#washed) effect, in three levels. A foe loses fixed shares of their strength at each level:

| | Washed I | Washed II | Washed III |
|---|---|---|---|
| Walking speed | -25 % | -50 % | -70 % |
| Jump strength | -25 % | -50 % | no jump at all |
| Physical blows | -25 % | -50 % | -75 % |
| Feet | slip as on ice | slip as on ice | slip as on ice |
| Hands | hold | **slip** | **slip** |
| Look | foam on the body | foam, and slippery hands | the smooth, shiny skin of a soap doll |

- **Physical blows** are every blow of the body: the fist, the weapon, a Rokushiki, a fruit that strikes with the body. Shots and the elements (fire, lightning, ice...) keep their whole strength, and a washed foe can still use their techniques.
- **Hands that slip** (from level II): a weapon strikes as a bare fist, with neither its damage nor its enchantments; a tool digs and harvests as a bare hand; no bow is drawn, no shield raised, nothing eaten, drunk, thrown or poured. Nothing falls to the ground. Doors, levers and merchants still answer. NPCs lose their grip too.
- Whatever other slows are added, a washed body keeps at least 5 % of its own walking speed: it can always crawl to water.

### How the touches add up { #washed-levels }

Each technique adds levels up to its own limit; only Golden Hour goes to III.

| Technique | What it adds | Highest level |
|---|---|---|
| [Golden Hour](#golden-hour) | straight to II; to III on a foe already washed, or from behind | III |
| [Relax Hour](#relax-hour), a handful | 1 level, once 2 bubbles have touched the foe | I |
| [Relax Hour](#relax-hour), the cloud | 1 level for each of the first 2 bubbles that touch the foe | II |
| [Tidal Wave](#tidal-wave) | 1 level (2 awakened) | II |
| [Awa Jūtan](#awa-jutan) | 1 level every 1.5 s spent on the carpet | II |
| [Awa no Ori](#awa-no-ori) | 1 level (2 awakened) as the bubble bursts or as its time ends | II |
| [Awa Sekai](#awa-sekai) | 1 level every 2 s spent on the foam, 1 level a wave | II |

### How long it lasts { #washed-time }

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Duration, on a player or an NPC | 6 s |
| Duration, on a creature | 12 s |
| A blow that takes one level off | 8 or more |
| Respite after any end | 4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Duration, on a player or an NPC | <span class="awk-v">8 s</span> |
| Duration, on a creature | 12 s |
| A blow that takes one level off | <span class="awk-v">12 or more</span> |
| Respite after any end | 4 s |

</div>

- **The time runs from the first touch**: a new touch raises the level, never the time.
- **The respite**: once a wash is over, whatever ended it, nothing washes that body for 4 s.
- **A big blow takes one level off**, and ends a level I. It counts what the blow really takes, after the armour, golden hearts included, and it is a fixed figure, not a share of the foe's health. Whoever deals it, the user's own blows included. The time left stays the same.
- The bosses of the base mod count as NPCs.

### What rinses it { #washed-rinse }

- **Water takes all of it at once**: standing in water or under the rain, a water bottle drunk (at level I only: from II on, the hands slip), a splash bottle of water thrown within 4 blocks, a technique of the water element, or the base mod's Wet effect.
- **Fire or magma takes all of it too**, and that blow deals 20 % less. The burn that stays on a body afterwards does not dry it.
- **Neither milk nor wind** does anything to it. It goes with death.
- **A body in water or under the rain cannot be washed**: the foam does not take on it.
- **A washed body is soaked**: lightning hurts it 25 % more, and the ice that freezes it holds 2 s longer (once every 5 s at most).

### The rules of the foam { #foam-rules }

- The user and their allies are never washed, and no foam of the kit makes them slip but their own soles and Awa Sekai, where they glide.
- **A Logia is not washed, carried nor shut in** unless the user's Busoshoku Haki (Hardening or Imbuing) is on.
- **Brought down**: the cloud of Relax Hour lays the foe on their back for about 1 s, and so do the Tidal Wave, Awa Jūtan and Awa Sekai as they raise a foe to level II. It is a look only: they still move and act.
- **Under water** no technique of the foam can be started ("Your foam does not hold under water").
- **Wind**: a technique of the base mod's air element (Rankyaku is one) blows away the foam in front of its user, up to 12 blocks: bubbles burst, the carpet goes, the cage opens, a wave gets a hole. The land of Awa Sekai itself stays.
- The cooldown of a technique that lasts (Soap Sheep, Soap Defense, Sōji, Awa Suberi, Awa Fūsen, Awa Sekai) starts when it ends; the others' starts at once, whatever foam they leave behind. A cast cut short costs part of the cooldown.

## Golden Hour { #golden-hour }

![](../abilities/golden-hour.png){ .ability-icon } *Active · Melee*

Press: the user rubs the foe right in front of them with a palm full of foam. It deals no damage: it gives [Washed](../effects.md#washed) II at once, and Washed III to a foe who was already washed or who turns their back. It is the only technique that reaches level III. Awakened, the bubbles leap from the hand and reach farther.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 9 s |
| On nobody | 3 s |
| Range | 2.5 blocks |
| Charge | 0.3 s |
| Washed | II, or III |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">7 s</span> |
| On nobody | 3 s |
| Range | <span class="awk-v">4 blocks</span> |
| Charge | 0.3 s |
| Washed | II, or III |

</div>

- **From behind** means the user stands more than 120° away from where the foe looks: the third of the circle at their back.
- It takes the foe the user looks at, else the nearest one before the hand. The range runs from body to body.
- **On nobody**, or on a Logia without Busoshoku Haki, the cooldown is only 3 s.
- On a foe who is wet, or in the 4 s of respite, the foam does not take, and the whole cooldown is paid.

## Bubble Master: Soap Sheep { #soap-sheep }

![](../abilities/soap-sheep.png){ .ability-icon } *Active · Toggle*

Press: foam gathers around the user in a sheep's fleece, for as long as they like; press again to take it off. While it is worn, the [Fleece](#awa-fleece) gauge fills, twice as fast near water, and pushes and falls count less. The user is a little slower. The rest of the kit can be used meanwhile.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s, once taken off |
| Charge | 0.6 s |
| Fleece gained | 20 a second |
| Near water or in the rain | 40 a second |
| Pushes | -50 % |
| Fall damage | -50 % |
| Speed | -10 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s, once taken off |
| Charge | 0.6 s |
| Fleece gained | <span class="awk-v">30 a second</span> |
| Near water or in the rain | <span class="awk-v">60 a second</span> |
| Pushes | <span class="awk-v">-70 %</span> |
| Fall damage | -50 % |
| Speed | -10 % |

</div>

- **Near water** means water within 4 blocks of the user, or the user in water or under the rain.
- Taken off, the fleece melts by 10 a second: throw it soon after, or while it is still worn.

## Hitsuji Gumo Relax Hour { #relax-hour }

![](../abilities/relax-hour.png){ .ability-icon } *Active · Projectile · two modes*

The foam gathered, thrown. Two techniques in one slot; the mode key switches between them (the icon and the name follow).

### Hitsuji Gumo Relax Hour { #relax-hour-bubbles }

![](../abilities/relax-hour.png){ .ability-icon } The default mode: slow soap bubbles in a cone, at once. What it throws depends on the [Fleece](#awa-fleece):

- **A handful**, with less than 40 of fleece: two bubbles on a foe give one level of [Washed](../effects.md#washed), I at most.
- **A cloud**, with 40 or more: it spends 40, spreads twice as wide, and each of the first two bubbles on a foe gives one level, II at most. The first one brings the foe down: it pulls a flier towards the ground and breaks a run.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s (cloud: 10 s) |
| Damage | 1 a bubble |
| Hits | 3 at most on one foe |
| Range | 14 blocks |
| Speed | about 8 blocks a second (cloud: about 9) |
| Bubbles, a handful | 6 |
| Bubbles, the cloud | 20 |
| Fleece spent by the cloud | 40 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s (cloud: 10 s) |
| Damage | <span class="awk-v">1 (+0.5)</span> a bubble |
| Hits | 3 at most on one foe |
| Range | 14 blocks |
| Speed | about 8 blocks a second (cloud: about 9) |
| Bubbles, a handful | <span class="awk-v">10</span> |
| Bubbles, the cloud | <span class="awk-v">30</span> |
| Fleece spent by the cloud | 40 |

</div>

- A bubble bursts on the first thing it meets. It does not push.
- The cloud cannot be held back: with 40 of fleece or more, this mode always throws it.
- With Busoshoku Haki on, the foam takes on a Logia; to hurt one, the bubbles and the wave need **Imbuing**: Hardening alone washes without hurting.

### Hitsuji Gumo Tidal Wave { #tidal-wave }

![](../abilities/tidal-wave.png){ .ability-icon } The whole fleece at once: a wave of foam rolls straight ahead along the ground. It strikes each foe it meets once, washes them one level (two awakened, II at most) and carries them along. It needs a **full fleece** (100) and spends all of it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Damage | 6 |
| Range | 18 blocks |
| Width | 7 blocks |
| Height | 3 blocks |
| Speed | 12 blocks a second |
| Carries | 4 blocks |
| Washed | +1 level, II at most |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Damage | <span class="awk-v">6 (+3)</span> |
| Range | <span class="awk-v">24 blocks</span> |
| Width | <span class="awk-v">11 blocks</span> |
| Height | <span class="awk-v">4 blocks</span> |
| Speed | 12 blocks a second |
| Carries | 4 blocks |
| Washed | <span class="awk-v">+2 levels</span>, II at most |

</div>

- **Without a full fleece** the slot is greyed and the press is refused ("Your fleece is not full"): the ability waits 0.5 s.
- It is low as it leaves the user and stands at its full height about 5 blocks on; it strikes no higher than it is seen.
- It climbs a step of one block, rolls over water, and falls before a wall or a drop of more than 4 blocks.
- **A gust of wind** opens a hole about 2 blocks wide in it: who stands there is spared.
- A foe more than twice the user's size is struck and washed, not carried. Knockback resistance shortens the way.

## Soap Defense { #soap-defense }

![](../abilities/soap-defense.png){ .ability-icon } *Active · Guard*

Press: the user shuts themselves in an egg of soap for up to 4 s; press again to leave it. **Lightning slides on it**: none of it comes in. Any other blow, explosions and falls included, loses 70 % of its strength. The egg breaks once it has stopped enough damage. The user cannot move in it; awakened, they roll in it, slowly.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, plus the time held |
| Duration | 4 s at most |
| Damage stopped | 70 %, all of lightning |
| Breaks after | 20 damage stopped |
| Hardened, breaks after | 40 damage stopped |
| Speed in it | cannot move |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, plus the time held |
| Duration | 4 s at most |
| Damage stopped | 70 %, all of lightning |
| Breaks after | <span class="awk-v">30 damage stopped</span> |
| Hardened, breaks after | <span class="awk-v">60 damage stopped</span> |
| Speed in it | <span class="awk-v">-70 %, no jump</span> |

</div>

- **What counts** towards the break is the part it stops, not the part that comes through: a blow of 10 lets 3 in and counts for 7. A blow made with Busoshoku Haki counts double. Lightning counts for nothing.
- **Broken**, it locks every guard technique of the user for 4 s.
- **Hardened**: with Busoshoku Haki: Hardening (or Full Body Hardening) on, the soap turns hard and holds twice as much damage; each blow it stops takes 60 points of the user's Haki gauge. Out of Haki, it is plain soap again, and what it has already stopped still counts.
- **Water and rain dissolve it**: it cannot be raised there ("Water dissolves your soap"), and it goes if they reach it.

## Awa Jūtan { #awa-jutan }

![](../abilities/awa-jutan.png){ .ability-icon } *Active · Trap*

Press: the user lays a square carpet of bubbles on the ground they look at. A foe on it slips as on ice at once, and takes one level of [Washed](../effects.md#washed) for every 1.5 s spent there, II at most.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.5 s |
| Range | 8 blocks |
| Size | 5 x 5 blocks |
| Duration | 20 s |
| Carpets at once | 1 |
| Washed | +1 level every 1.5 s, II at most |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.5 s |
| Range | 8 blocks |
| Size | <span class="awk-v">7 x 7 blocks</span> |
| Duration | 20 s |
| Carpets at once | <span class="awk-v">2</span> |
| Washed | +1 level every 1.5 s, II at most |

</div>

- **Hard to see**: a foe sees only the part within about 3 blocks of them. The user and their allies see all of it, and so does anyone whose Kenbunshoku Haki: Aura is on.
- A new carpet past the limit takes the oldest away. It also goes if the user dies or changes world.
- Stepping off the carpet starts the 1.5 s over.
- **Rain, water that reaches it and wind** take the whole carpet away.
- With no dry ground there, the press is refused ("No dry ground to lay your foam on") and the ability waits 0.5 s.

## Sōji { #soji }

![](../abilities/soji.png){ .ability-icon } *Active · Utility*

Press: a jet of foam sprays before the user for 3 s and cleans what it reaches: moss leaves the stones, copper loses its wax or one degree of rust. Allies in the jet are rinsed. It does nothing to a foe. Press again to stop.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Duration | 3 s |
| Range | 4 blocks |
| Blocks cleaned | 1 every 0.1 s |
| Rinsed, on an ally | 2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Duration | 3 s |
| Range | <span class="awk-v">6 blocks</span> |
| Blocks cleaned | 1 every 0.1 s |
| Rinsed, on an ally | 2 s |

</div>

- **One step a block for each jet**: the wax first, then one degree of rust, or the moss. Use it again for the next one. Mossy blocks of other mods are cleaned too when their plain block exists.
- It changes no block in a place the user may not build in.
- [Rinsed](../effects.md#rinsed) leaves the ally soaked for 2 s, renewed while the jet is on them: lightning hurts a soaked body 25 % more, the ice that freezes it holds 2 s longer, and a blow of fire deals 20 % less and dries it.

## Awa Suberi { #awa-suberi }

![](../abilities/awa-suberi.png){ .ability-icon } *Active · Toggle · Movement*

Press: the user soaps their own soles and glides over the ground, faster, as if it were ice everywhere. Press again to stop; there is no time limit. The rest of the kit can be used meanwhile. Awakened, the user leaves a trail of foam: a foe who steps on it slips.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s, once it ends |
| Speed | +35 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s, once it ends |
| Speed | <span class="awk-v">+50 %</span> |

</div>

- The user is not washed by their own soles.
- **The awakened trail** is 1 block wide and stays 3 s. It makes foes slip but does not wash them. Rain and water take it.

## Awa Fūsen { #awa-fusen }

![](../abilities/awa-fusen.png){ .ability-icon } *Active · Movement*

Press: the user blows a great bubble around themselves. It rises gently for up to 2 s, then hovers down slowly, and the user steers it. No fall hurts in it. Press again to burst it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s |
| Duration | 4 s |
| Rises | 3 blocks |
| Sinks | 0.6 blocks a second |
| Bursts on a blow of | 4 or more |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s |
| Duration | <span class="awk-v">6 s</span> |
| Rises | 3 blocks |
| Sinks | 0.6 blocks a second |
| Bursts on a blow of | <span class="awk-v">8 or more</span> |

</div>

- A ceiling and water burst it too.
- The user cannot strike with the hand or a weapon from inside.
- A fall counts again from where the bubble bursts, not from where it began.

## Awa no Ori { #awa-no-ori }

![](../abilities/awa-no-ori.png){ .ability-icon } *Active · Projectile · Hold*

Press: the user blows a great slow bubble that shuts in the first foe it meets. Inside ([In a Bubble](../effects.md#in-a-bubble)), the foe can neither walk, jump nor strike, but **their techniques still work**. It deals no damage: as the bubble bursts, or when its time is up, its foam gives one level of [Washed](../effects.md#washed) (two awakened), II at most.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Range | 14 blocks |
| Speed | 9 blocks a second |
| Hold, on a player or an NPC | 1.5 s |
| Hold, on a creature | 3 s |
| Washed | +1 level, II at most |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Range | <span class="awk-v">20 blocks</span> |
| Speed | 9 blocks a second |
| Hold, on a player or an NPC | 1.5 s |
| Hold, on a creature | 3 s |
| Washed | <span class="awk-v">+2 levels</span>, II at most |

</div>

- **What bursts it**: three blows of the foe from inside, or one blow from outside that hurts them, the user's own included. The foe's blows hit the bubble, nobody else.
- **Water and wind free the foe without washing them.**
- Once freed, a foe cannot be shut in again by the same user for 6 s. On such a foe, or on one who is wet, the bubble bursts for nothing; so it does on a block.
- A foe more than twice the user's size is not held: they are slowed by half for the same time, then washed.
- It flies through a Logia unless the user's Busoshoku Haki is on.

## Fleece { #awa-fleece }

![](../abilities/soap-sheep.png){ .ability-icon } *Passive*

The foam gathered with [Soap Sheep](#soap-sheep), from 0 to 100, shown as a gauge until it is empty. It fills while Soap Sheep is worn and melts out of it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Most | 100 |
| Gained, Soap Sheep worn | 20 a second |
| Gained, near water or in the rain | 40 a second |
| Lost, Soap Sheep off | 10 a second |
| Relax Hour's cloud | spends 40 |
| Tidal Wave | spends 100 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Most | 100 |
| Gained, Soap Sheep worn | <span class="awk-v">30 a second</span> |
| Gained, near water or in the rain | <span class="awk-v">60 a second</span> |
| Lost, Soap Sheep off | 10 a second |
| Relax Hour's cloud | spends 40 |
| Tidal Wave | spends 100 |

</div>

- From empty, the cloud is ready in 2 s and the wave in 5 s; half that near water.

<div class="awk-only" markdown>

## Awa Sekai { #awa-sekai }

![](../abilities/awa-sekai.png){ .ability-icon } *Active · Area · Awakening*

Awakened. After a 1.5 s cast, the ground and the walls around the user turn to foam, and stay so where they were cast: the land does not follow the user. Foes on it slip as on ice and take one level of [Washed](../effects.md#washed) for every 2 s spent there, II at most. The user and their allies glide on it, faster. Press again to end it, from 0.5 s on.

**The waves**: every 2 s, a surface swells, on the ground before a foe or at the foot of a wall beside them, then a small wave leaves it. It goes for the foe the user looks at, else the one nearest to the user. It does not hurt: it washes one level more, II at most, and carries the foe 3 blocks. Its place and its way are set as it swells, half a second ahead: a foe who steps aside is spared.

| Stat | Value |
|---|---|
| Cooldown | 90 s |
| Charge | 1.5 s |
| Duration | 15 s |
| Radius | 24 blocks |
| Height | 9 blocks up, 6 down |
| Washed | +1 level every 2 s, II at most |
| User's and allies' speed on it | +35 % |
| A wave every | 2 s |
| Size of a wave | 5 wide, 2 high |
| Range of a wave | 6.3 blocks |
| Speed of a wave | 9 blocks a second |
| A wave carries | 3 blocks |
| Warning before a wave | 0.5 s |

- The speed of the foam does not add to Awa Suberi's: a user whose soles are soaped keeps their own.
- **Rain and water make holes in it**: no foam lies under the rain or where there is water, and a water bottle thrown on it, or a blow of water on a body that stands on it, clears 2.5 blocks around for as long as the land lasts (16 holes at most: one more closes the oldest).
- It needs dry ground under the user: else the press is refused ("No dry ground to lay your foam on") and the ability waits 0.5 s.
- It ends if the user dies or changes world. Nothing of the blocks is changed.
- A giant's land stops growing at 48 blocks of radius.

</div>

## NPCs with this fruit { #npcs }

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it. Distances run from body to body:

- **Golden Hour** in contact: at once when its target turns their back, after a second face to face.
- **Soap Sheep** when its target is 4.5 to 11 blocks away: it stands still until it has 40 of fleece (the whole 100 against three foes or more in a line), then comes near enough to throw it. It puts the fleece away when the target is within 2.5 blocks.
- **Relax Hour**: the cloud from up to 6 blocks, a handful from up to 5 blocks on a target not washed yet. It rolls the **Tidal Wave** when three foes or more stand in its way and its fleece is full.
- **Soap Defense** in answer to lightning, or to a blow that takes 8 or more. Its egg is hardened if its Hardening is on and its Busoshoku Haki is at 50 or more, and costs it nothing.
- **Awa Jūtan** once under 60 % of its health, with a target 2 to 7 blocks away: it lays the carpet before them, hops back and waits behind it for up to 2.5 s.
- **Awa no Ori** on a target who rushes it, from 3 to 14 blocks (20 awakened).
- **Awa Suberi** to catch up with a target 11 blocks away or more, until it is within 3.5 blocks.
- **Awa Fūsen** when it falls more than 6 blocks onto hard ground.
- It never uses Sōji nor Awa Sekai, awakened or not. An awakened NPC has the awakened figures of the rest.
- As for every NPC, its cooldowns are x1.5 (`npcCooldownMultiplier`) and it leaves 2 s between the starts of two techniques (`npcAbilityGapTicks`), both in `akumalib-server.toml`; Soap Defense, Awa Suberi and Awa Fūsen do not wait for those 2 s.
