---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "chopper"
  - "tony tony chopper"
  - "points"
  - "brain point"
  - "walk point"
  - "heavy point"
  - "arm point"
  - "jumping point"
  - "guard point"
  - "horn point"
  - "kung fu point"
  - "monster point"
  - "kokutei"
  - "kokutei roseo"
  - "scope"
  - "zoan"
  - "awakening"
  - "awakened"
---

# Hito Hito no Mi

![](../fruit-icons/hito-hito-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Zoan |
| **Box** | ![Wooden box](../../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden |
| **Replaces** | the base mod's Hito Hito no Mi (`mineminenomi:hito_hito_no_mi`) |
| **Abilities** | 36: 9 Points and 27 techniques, of which 1 Point and 3 techniques unlock once awakened |
| **Transformations** | [Brain Point](#hito-brain-point), [Horn Point](#hito-horn-point), [Walk Point](#hito-walk-point), [Jumping Point](#hito-jumping-point), [Heavy Point](#hito-heavy-point), [Guard Point](#hito-guard-point), [Arm Point](#hito-arm-point), [Kung Fu Point](#hito-kung-fu-point), [Monster Point](#hito-monster-point) |

In 3D, each Point as it is and awakened (Monster Point exists only awakened), and the tornado of Kung Fu Cyclone: drag to turn, pinch or click then scroll to zoom. The Points are shown on the default skin; in the game they keep the player's own skin and clothes. The size shown on a model is the whole drawing's, horns included, without the awakened smoke; the heights in the text below are the body's box, the part that can be hit.

<div class="model-viewer" data-models="../../" data-ids="forms/hito-brain-point forms/hito-horn-point forms/hito-walk-point forms/hito-jumping-point forms/hito-heavy-point forms/hito-guard-point forms/hito-arm-point forms/hito-kung-fu-point forms/hito-monster-point objects/kung-fu-cyclone"></div>

Tony Tony Chopper's fruit, made again from scratch: one body for every need. Eight **Points** reshape the user's own body, from a small one with a big head to huge arms or a round ball, and each Point brings three techniques of its own.

The fruit is played by changing Point. Two Points share a slot, the mode key goes from one to the other, and the three technique slots follow at once. A technique that cools down keeps cooling while another Point fights. Scope finds a foe's weak points in the Brain Point, and every Point then strikes it harder. Awakened, the fruit adds the **Monster Point**, a giant nine blocks high with three techniques.

Found in the base mod's **wooden Devil Fruit box**, in place of the original. Eat it and its slots appear in the ability menu, grouped under the fruit. The original had no technique: a player who ate it gets this fruit and its whole kit when they log in. As with the original, whoever eats it counts as a human from then on, whatever their race.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **To find a weakness and get away**: Brain Point (Scope, Slip Through, Zutsuki).
- **To charge**: Horn Point (Roseo Colonnade, Kakuho: Elf, Horn Toss).
- **To run**: Walk Point, the fastest (Keritobashi, Triple Bound, Full Sprint).
- **To leap**: Jumping Point (Vanishing Leap, Kyukoka, Ricochet).
- **To wrestle**: Heavy Point (Heavy Gong, Heavy Suplex, Heavy Pound), and a crushing fall when the user sneaks in the air.
- **To take blows**: Guard Point (Roulade, Swell, Rampart). It takes less from every blow and sends projectiles back.
- **To hit hard**: Arm Point (Kokutei Roseo, Kokutei Diamond and its Kokutei Cross, Kokutei Roseo Metel).
- **To fight fast**: Kung Fu Point (Kung Fu Rush and its Saru Turtle, Daisenpu and its Kung Fu Cyclone, Kung Fu Counter).
- **Awakened**: Monster Point (Kokutei: Palme, Monster Roar, Washizukami), and higher stats in the eight other Points.
- **Four slots for eight Points, three slots for their techniques**: see [How the slots work](#how-the-slots-work).

## How the slots work { #how-the-slots-work }

The ability menu shows eight entries: four slots of Points, three technique slots, and the Monster Point. The techniques themselves are not in the menu: they come to the technique slots by themselves.

### The four slots of Points { #point-slots }

Each slot holds two Points: Brain and Horn, Walk and Jumping, Heavy and Guard, Arm and Kung Fu. The slot takes the name and the icon of the Point it is set to.

- **Press** a slot to put its Point on, press it again to go back to the human body. In a Point, the slot of another one changes the body directly.
- **Hold the Change Ability Mode key (ALT) and press the slot's key**: in one of the slot's two Points, the other one is put on at once, without going through the human body. Out of them, it only chooses the Point the next press puts on.
- **0.5 s** between two changes, for all the slots together.
- There must be room for the new body. Without it, the Point does not change.
- The user keeps their share of health: at 75 % health they stay at 75 %.
- While the body changes, the user can neither use an ability nor strike, but can move: 0.25 s for the eight Points, 0.75 s for the Monster Point (`morphTransitions` in `config/akumalib-server.toml` turns this off).
- The body is the user's own, its parts resized. The height of the eight Points changes no figure: the user keeps their own size in them. Only the Monster Point counts as a bigger size.

### Point Technique I, II and III { #point-techniques }

![](../abilities/hito-point-technique-1.png){ .ability-icon } ![](../abilities/hito-point-technique-2.png){ .ability-icon } ![](../abilities/hito-point-technique-3.png){ .ability-icon } Put these three slots on the ability bar once: each one becomes the technique of the Point worn, and is greyed out with no Point on.

| Point | Point Technique I | Point Technique II | Point Technique III |
|---|---|---|---|
| [**Brain Point**](#hito-brain-point) | [Scope](#scope) | [Slip Through](#slip-through) | [Zutsuki](#zutsuki) |
| [**Horn Point**](#hito-horn-point) | [Roseo Colonnade](#roseo-colonnade) | [Kakuho: Elf](#kakuho-elf) | [Horn Toss](#horn-toss) |
| [**Walk Point**](#hito-walk-point) | [Keritobashi](#keritobashi) | [Triple Bound](#triple-bound) | [Full Sprint](#full-sprint) |
| [**Jumping Point**](#hito-jumping-point) | [Vanishing Leap](#vanishing-leap) | [Kyukoka](#kyukoka) | [Ricochet](#ricochet) |
| [**Heavy Point**](#hito-heavy-point) | [Heavy Gong](#heavy-gong) | [Heavy Suplex](#heavy-suplex) | [Heavy Pound](#heavy-pound) |
| [**Guard Point**](#hito-guard-point) | [Roulade](#roulade) | [Swell](#swell) | [Rampart](#rampart) |
| [**Arm Point**](#hito-arm-point) | [Kokutei Roseo](#kokutei-roseo) | [Kokutei Diamond](#kokutei-diamond), ALT [Kokutei Cross](#kokutei-cross) | [Kokutei Roseo Metel](#kokutei-roseo-metel) |
| [**Kung Fu Point**](#hito-kung-fu-point) | [Kung Fu Rush](#kung-fu-rush), ALT [Saru Turtle](#saru-turtle) | [Daisenpu](#daisenpu), ALT [Kung Fu Cyclone](#kung-fu-cyclone) | [Kung Fu Counter](#kung-fu-counter) |

<div class="awk-only" markdown>

Once the fruit is awakened:

| Point | Point Technique I | Point Technique II | Point Technique III |
|---|---|---|---|
| [**Monster Point**](#hito-monster-point) | [Kokutei: Palme](#kokutei-palme) | [Monster Roar](#monster-roar) | [Washizukami](#washizukami) |

</div>

- **Cooldowns go on.** A technique off the bar keeps cooling down, and keeps its ALT mode, over a death too.
- **Another Point stops what runs.** A technique under way ends there, its cooldown counted. A wind-up is called off and costs no cooldown.
- **A technique works only in its Point.** An NPC's Scope is the one exception.

### Rules of the techniques { #technique-rules }

- **A second press ends a technique of several blows, or one that lasts**, with its whole cooldown. It does nothing in the first 0.5 s after the first press, nor to a wind-up.
- **A missed press**: a technique that needs a foe in sight and finds none says "No enemy in your sight." and costs only 0.5 s. A blow or a hold that goes off and meets nobody costs [3 s](../index.md#miss) (Triple Bound and Ricochet too, once they have gone). What leaves the user costs its whole cooldown, hit or not.
- **Busoshoku Haki: Hardening**: while it is on, these techniques also hit a Logia user: Zutsuki, Horn Toss, Heavy Gong, Heavy Pound, the four Kokutei of the Arm Point, the five techniques of the Kung Fu Point, and awakened, Kokutei: Palme. The two grabs are apart: Heavy Suplex and Washizukami never seize a Logia who is not solid, Hardening or not.
- **Held bodies**: the user cannot lift a body more than twice their size.
- **Steps**: every charge of the kit climbs one-block steps without slowing.

## Brain Point { #hito-brain-point }

![](../abilities/hito-brain-point.png){ .ability-icon } *Active · Transformation · with the Horn Point*

Press to take a small body with a big head; press again to go back. The user fits through a gap one block high.

| Stat | Value |
|---|---|
| Height | 1 block (also when crouching) |
| Width | 0.6 blocks |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +15 % |
| Armor | +4 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +15 % |
| Armor | <span class="awk-v">+8</span> |
| Toughness | <span class="awk-v">+2</span> |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

## Scope { #scope }

![](../abilities/scope.png){ .ability-icon } *Active · Mark · Brain Point, slot I*

Press, then keep a foe in sight until the wind-up ends: the user finds its weak points. For a while every blow of the user on it, in **every Point**, hits harder and ignores a part of its armour. Only the user sees the mark, whose points go out with the time left.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s (3 s if nobody is found) |
| Range | 24 blocks |
| Charge | 1 s |
| Mark | 15 s |
| Damage on the marked foe | +25 % |
| Armor ignored | 25 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s (3 s if nobody is found) |
| Range | 24 blocks |
| Charge | <span class="awk-v">0.5 s</span> |
| Mark | <span class="awk-v">25 s</span> |
| Damage on the marked foe | <span class="awk-v">+35 %</span> |
| Armor ignored | <span class="awk-v">35 %</span> |

</div>

- One marked foe at a time: a new mark takes the place of the old one.
- Only the foe in sight at the end of the wind-up counts.
- **Kenbunshoku Haki: Aura**: a user who knows it studies at once, with no wind-up, and sees the foe through walls for as long as the mark lasts. It costs 60 Haki, only when a foe is found, and nothing while the aura is already on. Without enough Haki, Scope works as usual.
- The mark goes when the user or the foe dies.

## Slip Through { #slip-through }

![](../abilities/slip-through.png){ .ability-icon } *Active · Dash · Brain Point, slot II*

Press: the user rolls the way they are moving, or straight ahead if they stand still, right through the foes on the way. Nothing hurts them for a moment.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Distance | 5 blocks |
| Nothing hurts the user | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Distance | <span class="awk-v">8 blocks</span> |
| Nothing hurts the user | <span class="awk-v">0.6 s</span> |

</div>

- It deals no damage. Projectiles fly on through the user.
- The void and commands still hurt.

## Zutsuki { #zutsuki }

![](../abilities/zutsuki.png){ .ability-icon } *Active · Dash · Brain Point, slot III*

Press while aiming at a foe: the user leaps at it head first, then bounces back out of its reach. The foe loses the technique it was charging. Awakened, it is also paralysed.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 5 |
| Range | 4 blocks |
| Bounce back | 5 blocks |
| Charge | 0.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">5 (+2.5)</span> |
| Range | 4 blocks |
| Bounce back | 5 blocks |
| Charge | 0.2 s |
| Stun | <span class="awk-v">1 s</span> |

</div>

- The technique the foe loses must wait 2 s. Its transformation and its Haki stay.
- The foe loses nothing if the blow does not hurt it. The user bounces back all the same.
- With nobody in sight, the cooldown is 0.5 s.

## Horn Point { #hito-horn-point }

![](../abilities/hito-horn-point.png){ .ability-icon } *Active · Transformation · with the Brain Point*

Press to grow two smooth bone horns and thick forearms; press again to go back. The Brain Point's slot, switched with ALT.

| Stat | Value |
|---|---|
| Height | 2 blocks (1.67 crouching) |
| Width | 0.9 blocks |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +20 % |
| Armor | +10 |
| Toughness | +3 |
| Punch Damage | +5 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +20 % |
| Armor | <span class="awk-v">+15</span> |
| Toughness | <span class="awk-v">+5</span> |
| Punch Damage | <span class="awk-v">+7.5</span> |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

## Roseo Colonnade { #roseo-colonnade }

![](../abilities/roseo-colonnade.png){ .ability-icon } *Active · Dash · Horn Point, slot I*

Press: the user charges ahead, horns first, turning a little towards the foe they aim at. Each foe met is thrown up and comes down **planted**: it cannot move for a while.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 10 |
| Distance | 10 blocks |
| Planted | 1.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">10 (+5)</span> |
| Distance | <span class="awk-v">16 blocks</span> |
| Planted | <span class="awk-v">2.5 s</span> |

</div>

- The charge goes through every foe on its way, and a wall ends it.
- The turn is enough for a foe who walks aside, not for one who sprints.
- A planted foe is held in place, not stunned: it can still use abilities, but not those that move it.

## Kakuho: Elf { #kakuho-elf }

![](../abilities/kakuho-elf.png){ .ability-icon } *Active · Hold · Horn Point, slot II*

Hold the key, standing on soft ground: the user dives into it, and nothing is broken. Release to burst out, horns first, under the foe aimed at, and throw it up. The user comes out by themselves at the end of the time.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s, once the user is out |
| Damage | 18 |
| Range | 6 blocks |
| Radius | 1.5 blocks round the user as they burst out |
| Under the ground | 3 s |
| Ground | earth, sand, gravel |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s, once the user is out |
| Damage | <span class="awk-v">18 (+9)</span> |
| Range | 6 blocks |
| Radius | 1.5 blocks round the user as they burst out |
| Under the ground | <span class="awk-v">5 s</span> |
| Ground | <span class="awk-v">earth, sand, gravel, and stone</span> |

</div>

- **The ground** must be half the user's height deep, over natural rock, away from water. Elsewhere the dive is refused, with a message, and costs 0.5 s.
- **Under it** the user is hidden and no blow reaches them; clods stir above their head. Creatures within 12 blocks are outlined for them.
- It takes about 0.4 s to go under: a hit taken before that ends the dive. A key released sooner still lets the user go under, then burst out.
- Under the ground a player goes about 8 blocks a second.
- With no foe aimed at within the range, the user comes up where they are, and strikes only those around them.

## Horn Toss { #horn-toss }

![](../abilities/horn-toss.png){ .ability-icon } *Active · Area · Horn Point, slot III*

Press: the horns throw every foe in front of the user into the air, then a second blow drives them back into the ground.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 13 |
| Hits | 2: 5, then 8 |
| Radius | 3.5 blocks, the half circle ahead |
| Charge | 0.25 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">13 (+6.5)</span> |
| Hits | <span class="awk-v">2: 5 (+2.5), then 8 (+4)</span> |
| Radius | <span class="awk-v">5 blocks, the half circle ahead</span> |
| Charge | 0.25 s |

</div>

- The foes fly some 3 blocks high. The second blow comes 0.55 s after the first, on those the first one threw up only.
- A foe that gets away in the air is missed.
- The fall itself costs the foes nothing.

## Walk Point { #hito-walk-point }

![](../abilities/hito-walk-point.png){ .ability-icon } *Active · Transformation · with the Jumping Point*

Press to take a runner's body; press again to go back. The fastest Point.

| Stat | Value |
|---|---|
| Height | 1.9 blocks (1.58 crouching) |
| Width | 0.6 blocks |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +140 % |
| Armor | +6 |
| Toughness | +1 |
| Punch Damage | +2 |
| Jump Height | +2 |
| Step Height | +1 |
| Fall Resistance | +2 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | <span class="awk-v">+175 %</span> |
| Armor | <span class="awk-v">+10</span> |
| Toughness | <span class="awk-v">+3</span> |
| Punch Damage | <span class="awk-v">+3</span> |
| Jump Height | <span class="awk-v">+3</span> |
| Step Height | +1 |
| Fall Resistance | <span class="awk-v">+3</span> |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- It climbs one block without jumping.

## Keritobashi { #keritobashi }

![](../abilities/keritobashi.png){ .ability-icon } *Active · Dash · Walk Point, slot I*

Press: the user leaps straight ahead, both feet first, and sends those they meet flying. The farther they have just run, the harder they strike and the farther the foes fly.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | 6 |
| Damage after a 12-block run | 12 |
| Push | 4 blocks |
| Push after a 12-block run | 10 blocks |
| Distance | 5 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | <span class="awk-v">6 (+3)</span> |
| Damage after a 12-block run | <span class="awk-v">12 (+6)</span> |
| Push | <span class="awk-v">8 blocks</span> |
| Push after a 12-block run | <span class="awk-v">16 blocks</span> |
| Distance | <span class="awk-v">8 blocks</span> |

</div>

- Between the two, the damage and the push grow with the blocks run.
- The run-up counts in the Walk Point only. It is lost 0.5 s after the user stops running, and each kick spends it.
- [Full Sprint](#full-sprint) leaves the whole run-up for 2 s.
- Every foe met at the same moment is struck, then the leap stops.

## Triple Bound { #triple-bound }

![](../abilities/triple-bound.png){ .ability-icon } *Active · Dash · Walk Point, slot II*

Press while aiming at a foe: the user bounds right through it, from one side then the other, and slows it down. Awakened, there is one more bound.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 10 |
| Hits | 3: 3, 3, then 4 |
| Range | 10 blocks |
| Slowed | Slowness II, 2 s |
| Charge | 0.15 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">13 (+6.5)</span> |
| Hits | <span class="awk-v">4: 3 (+1.5) three times, then 4 (+2)</span> |
| Range | 10 blocks |
| Slowed | Slowness II, 2 s |
| Charge | 0.15 s |

</div>

- A blow that does not land, on a raised shield for instance, or a wall behind the foe cuts the bounds short.
- With nobody in sight, the cooldown is 0.5 s.

## Full Sprint { #full-sprint }

![](../abilities/full-sprint.png){ .ability-icon } *Active · Dash · Walk Point, slot III*

Press: the user runs where they look, straight through the crowd, and shoves everyone aside. Press again to stop.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 4, once per foe |
| Duration | 3 s |
| Distance | 40 blocks |
| Shoves aside | 3 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">4 (+2), once per foe</span> |
| Duration | <span class="awk-v">5 s</span> |
| Distance | <span class="awk-v">75 blocks</span> |
| Shoves aside | <span class="awk-v">6 blocks</span> |

</div>

- A wall stops the run, and so does a body three times the user's bulk, friend or foe.
- For 2 s after it, Keritobashi has its whole run-up, even from a standstill.

## Jumping Point { #hito-jumping-point }

![](../abilities/hito-jumping-point.png){ .ability-icon } *Active · Transformation · with the Walk Point*

Press to take long legs and a slim body; press again to go back. The highest jumps, and the user lands them unharmed. The Walk Point's slot, switched with ALT.

| Stat | Value |
|---|---|
| Height | 2.4 blocks (2 crouching) |
| Width | 0.6 blocks |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +35 % |
| Armor | +4 |
| Punch Damage | +1 |
| Jump Height | +7 |
| Fall Resistance | +12 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | <span class="awk-v">+50 %</span> |
| Armor | <span class="awk-v">+8</span> |
| Punch Damage | <span class="awk-v">+1.5</span> |
| Jump Height | <span class="awk-v">+10</span> |
| Fall Resistance | <span class="awk-v">+16</span> |
| Toughness | <span class="awk-v">+2</span> |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

## Vanishing Leap { #vanishing-leap }

![](../abilities/vanishing-leap.png){ .ability-icon } *Active · Movement · Jumping Point, slot I*

Press while aiming at a foe: the user leaps over it and lands behind its back. With nobody in sight, they leap where they look. Monsters lose sight of them for a moment. Awakened, a second press gives a second leap.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Over a foe within | 12 blocks |
| Distance with nobody in sight | 16 blocks |
| Monsters lose the user | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Over a foe within | <span class="awk-v">18 blocks</span> |
| Distance with nobody in sight | <span class="awk-v">26 blocks</span> |
| Monsters lose the user | 1 s |
| Second leap | <span class="awk-v">within 3 s</span> |

</div>

- It deals no damage. The landing hurts nobody.
- The user lands about one block behind the foe.
- With nobody in sight, the higher the user looks, the higher and the shorter the leap.
- The monsters that lose the user are those hunting them within 32 blocks.
- Awakened, the cooldown starts after the second leap, or once its 3 s are over.

## Kyukoka { #kyukoka }

![](../abilities/kyukoka.png){ .ability-icon } *Active · Dash · Jumping Point, slot II*

Press while aiming at a foe: the user dives on it, feet first, then bounds off it into the air. The higher they dive from, the harder they strike. From the ground, they leap first. Awakened, a press during the bound gives a second dive.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s (3 s if the dive misses) |
| Damage | 5, plus 0.5 a block of height |
| Damage at most | 12, from 14 blocks high |
| Range | 20 blocks |
| Bounds up | 5 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s (3 s if the dive misses) |
| Damage | <span class="awk-v">5 (+2.5), plus 0.5 (+0.25) a block of height</span> |
| Damage at most | <span class="awk-v">12 (+6), from 14 blocks high</span> |
| Range | 20 blocks |
| Bounds up | <span class="awk-v">8 blocks</span> |
| Second dive | <span class="awk-v">within 2 s</span> |

</div>

- The height is counted from where the user stood at the press: the leap from the ground, 5 blocks high, adds nothing.
- From the ground, the dive starts 0.4 s after the press.
- The user lands unharmed, on a miss too.
- Awakened, one of the two dives has to land for the cooldown to be 10 s; the second one is lost once the user touches the ground.
- With nobody in sight, the cooldown is 0.5 s.

## Ricochet { #ricochet }

![](../abilities/ricochet.png){ .ability-icon } *Active · Dash · Jumping Point, slot III*

Press while aiming at a foe: the user bounces off its head, then off the nearest ones', never twice the same, and ends high in the air. With one foe alone, they bounce back out of its reach.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 4 to each foe |
| Foes | 4 at most |
| Range | 8 blocks |
| From one foe to the next | 7 blocks |
| Ends | 8 blocks up, or 6 blocks back from one foe alone |
| Charge | 0.1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">4 (+2) to each foe</span> |
| Foes | <span class="awk-v">7 at most</span> |
| Range | 8 blocks |
| From one foe to the next | <span class="awk-v">10 blocks</span> |
| Ends | 8 blocks up, or 6 blocks back from one foe alone |
| Charge | 0.1 s |

</div>

- The next foe must be in sight.
- The user lands unharmed.
- With nobody in sight at the press, the cooldown is 0.5 s.

## Heavy Point { #hito-heavy-point }

![](../abilities/hito-heavy-point.png){ .ability-icon } *Active · Transformation · with the Guard Point*

Press to take a massive body; press again to go back. Sneaking in the air, the user falls fast and crushes the ground where they land.

| Stat | Value |
|---|---|
| Height | 2.4 blocks (2 crouching) |
| Width | 1 block |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +5 % |
| Max Health | +6, then +10 % of the total |
| Armor | +12 |
| Toughness | +4 |
| Punch Damage | +7 |
| Knockback Resistance | +40 % |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +5 % |
| Max Health | <span class="awk-v">+9, then +10 % of the total</span> |
| Armor | <span class="awk-v">+18</span> |
| Toughness | <span class="awk-v">+6</span> |
| Punch Damage | <span class="awk-v">+10.5</span> |
| Knockback Resistance | +40 % |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

### The crushing fall { #crushing-fall }

A player who sneaks in the air in the Heavy Point falls at 36 blocks a second. From 3 blocks or more, the landing strikes every foe around, harder from higher, and pushes them 2 blocks away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage from 3 blocks | 9 |
| Damage at most | 14, from 8 blocks |
| Radius | 3 blocks |
| Between two crushing falls | 6 s |
| Fall without harm while sneaking | 30 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage from 3 blocks | <span class="awk-v">9 (+4.5)</span> |
| Damage at most | <span class="awk-v">14 (+7), from 8 blocks</span> |
| Radius | <span class="awk-v">5 blocks</span> |
| Between two crushing falls | 6 s |
| Fall without harm while sneaking | 30 blocks |

</div>

- The damage is 6, plus 1 a block fallen.
- It does not work while flying, gliding, riding or climbing, in water or in lava, nor during Heavy Suplex.
- NPCs do not use it.

## Heavy Gong { #heavy-gong }

![](../abilities/heavy-gong.png){ .ability-icon } *Active · Melee · Heavy Point, slot I*

Press: a great punch that throws back everything in front of the user. A melee blow they take while they swing is stopped. Awakened, a projectile is stopped too.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | 14 |
| Range | 3 blocks ahead |
| Push | 6 blocks |
| Charge | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | <span class="awk-v">14 (+7)</span> |
| Range | 3 blocks ahead |
| Push | <span class="awk-v">10 blocks</span> |
| Charge | 0.4 s |

</div>

- It strikes every foe ahead, not only the nearest.

## Heavy Suplex { #heavy-suplex }

![](../abilities/heavy-suplex.png){ .ability-icon } *Active · Grab · Heavy Point, slot II*

Press: the user seizes the foe in front of them, jumps with it and crushes it head first on the ground, paralysed. Awakened, the ground shakes round it and strikes the others.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s (3 s when refused) |
| Damage | 16 |
| Range | 2.5 blocks |
| Stun | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s (3 s when refused) |
| Damage | <span class="awk-v">16 (+8)</span> |
| Range | 2.5 blocks |
| Stun | <span class="awk-v">2 s</span> |
| Damage round it | <span class="awk-v">8 (+4)</span> |
| Radius round it | <span class="awk-v">3 blocks</span> |

</div>

- **Who is not taken**: a foe behind a raised shield, guarding or dodging; a Logia who is not solid; a body more than twice the user's size. The cooldown is then 3 s.
- The foe cannot break free. A second press, 0.5 s or more after the first, lets it go without the blow, for the whole cooldown.
- The shaken ground pushes the others 2 blocks away.
- With nobody in reach, the cooldown is 0.5 s.

## Heavy Pound { #heavy-pound }

![](../abilities/heavy-pound.png){ .ability-icon } *Active · Area · Heavy Point, slot III*

Press: the user hammers the ground with one fist after the other. The foes in front of them stumble where they stand, then a great punch throws them back. Press again to stop sooner.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 15 |
| Hits | 4: 3 three times, then 6 |
| Radius | 3.5 blocks, the half circle ahead |
| Push | 4 blocks, by the punch |
| Between two fists | 0.3 s |
| Slowed by each fist | Slowness VI, 0.5 s |
| Charge | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">21 (+10.5)</span> |
| Hits | <span class="awk-v">6: 3 (+1.5) five times, then 6 (+3)</span> |
| Radius | <span class="awk-v">5 blocks, the half circle ahead</span> |
| Push | 4 blocks, by the punch |
| Between two fists | <span class="awk-v">0.2 s</span> |
| Slowed by each fist | <span class="awk-v">Slowness VI, 0.4 s</span> |
| Charge | 0.4 s |

</div>

- The punch comes 0.4 s after the last fist, 0.3 s awakened.
- The foes are slowed, not stunned: they can still strike, guard or shoot.

## Guard Point { #hito-guard-point }

![](../abilities/hito-guard-point.png){ .ability-icon } *Active · Transformation · with the Heavy Point*

Press to become a round ball; press again to go back. The user takes much less damage, nothing pushes them and projectiles are sent back, but they cannot punch. The Heavy Point's slot, switched with ALT.

| Stat | Value |
|---|---|
| Height | 1.8 blocks (1.5 crouching) |
| Width | 1.6 blocks |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | -40 % |
| Armor | +20 |
| Toughness | +8 |
| Knockback Resistance | +100 % |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | -40 % |
| Armor | <span class="awk-v">+30</span> |
| Toughness | <span class="awk-v">+12</span> |
| Knockback Resistance | +100 % |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **What the ball takes of a blow**: 60 %, and 40 % while the user's Busoshoku Haki: Hardening is on. The armour then counts on top. The void and commands are not lowered.
- Every hostile projectile that reaches the ball is sent back.
- The game counts 30 points of armour at most, whatever adds to them.

## Roulade { #roulade }

![](../abilities/roulade.png){ .ability-icon } *Active · Dash · Guard Point, slot I*

Press: the ball rolls straight ahead and knocks over what it meets. Awakened, it bounces off two walls.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 8 |
| Distance | 8 blocks |
| Push | 2.5 blocks |
| Bounces off walls | none |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | <span class="awk-v">8 (+4)</span> |
| Distance | <span class="awk-v">14 blocks</span> |
| Push | 2.5 blocks |
| Bounces off walls | <span class="awk-v">2</span> |

</div>

- Not awakened, a wall ends the roll.
- After a bounce, the ball can strike the same foes again on its way back.
- Not while [Rampart](#rampart) is up.

## Swell { #swell }

![](../abilities/swell.png){ .ability-icon } *Active · Area · Guard Point, slot II*

Press: the ball swells at once, strikes every foe around and drives them away. Each blow the user's Rampart took drives them 1 block farther.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 4 |
| Radius | 4 blocks |
| Push | 6 blocks |
| More push from Rampart | 1 block a blow taken, 6 at most |
| Charge | 0.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">4 (+2)</span> |
| Radius | <span class="awk-v">6 blocks</span> |
| Push | <span class="awk-v">10 blocks</span> |
| More push from Rampart | 1 block a blow taken, 6 at most |
| Charge | 0.2 s |

</div>

- The blows taken on Rampart are kept for 10 s after the last one, and one Swell spends them all.
- Not while Rampart is up.

## Rampart { #rampart }

![](../abilities/rampart.png){ .ability-icon } *Active · Guard · Guard Point, slot III*

Press: the ball plants itself. The user can neither move nor strike, takes even less damage, and half of each blow on an ally nearby goes to them instead. Press again to let go.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s, once it has ended |
| Duration | 4 s |
| Damage taken | 35 %, or 25 % with Hardening on |
| Allies shielded within | 3 blocks |
| Allies keep | 50 % of each blow |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s, once it has ended |
| Duration | <span class="awk-v">6 s</span> |
| Damage taken | 35 %, or 25 % with Hardening on |
| Allies shielded within | <span class="awk-v">5 blocks</span> |
| Allies keep | 50 % of each blow |

</div>

- It takes the place of the ball's own 60 % and 40 %.
- The user takes as much as the ally lost, lowered to the same 35 % or 25 %. The user's own armour does not count on it. Only an attacker's blows are shared, not a fall.
- A body that falls more than a block onto the ball, friend or foe, bounces off unharmed.
- Each blow taken from an attacker makes the next [Swell](#swell) push farther.
- Roulade and Swell wait for its end: "You are planted: press Rampart again to let go."

## Arm Point { #hito-arm-point }

![](../abilities/hito-arm-point.png){ .ability-icon } *Active · Transformation · with the Kung Fu Point*

Press to take huge arms; press again to go back. The hardest punches of the eight Points.

| Stat | Value |
|---|---|
| Height | 2 blocks (1.67 crouching) |
| Width | 1 block |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Max Health | +4, then +5 % of the total |
| Armor | +9 |
| Toughness | +2 |
| Punch Damage | +9 |
| Attack Speed | -0.1 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Max Health | <span class="awk-v">+6, then +5 % of the total</span> |
| Armor | <span class="awk-v">+13.5</span> |
| Toughness | <span class="awk-v">+4</span> |
| Punch Damage | <span class="awk-v">+13.5</span> |
| Attack Speed | -0.1 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

## Kokutei Roseo { #kokutei-roseo }

![](../abilities/kokutei-roseo.png){ .ability-icon } *Active · Melee · Arm Point, slot I*

Press: a huge palm strikes the foe in front of the user and leaves a print like a cherry blossom. Awakened, the print stays for a while, and every blow on it hurts more.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Damage | 12 |
| Range | 3 blocks |
| Charge | 0.25 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Damage | <span class="awk-v">12 (+6)</span> |
| Range | 3 blocks |
| Charge | 0.25 s |
| Print | <span class="awk-v">5 s</span> |
| Damage on the print | <span class="awk-v">+10 %</span> |

</div>

- It strikes one foe, the nearest ahead.
- Awakened, the print serves everybody: the blows of any attacker gain the 10 %. It adds to [Scope](#scope): +45 % for the user on a foe that has both.

## Kokutei Diamond { #kokutei-diamond }

![](../abilities/kokutei-diamond.png){ .ability-icon } *Active · Melee · Arm Point, slot II · ALT modes*

Two strikes in one slot: the mode key (ALT) switches between them, and the name and the icon follow. They share one cooldown.

### Kokutei Diamond { #kokutei-diamond-mode }

![](../abilities/kokutei-diamond.png){ .ability-icon } Both fists joined strike upwards and throw the foe in front of the user into the air. The blow is harder on a foe already in the air. Awakened, it slams that one down.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 14 |
| Damage on a foe in the air | 18.2 |
| Range | 4 blocks |
| Charge | 0.3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">14 (+7)</span> |
| Damage on a foe in the air | <span class="awk-v">18.2 (+9.1)</span> |
| Range | 4 blocks |
| Charge | 0.3 s |

</div>

- It strikes one foe, the nearest ahead.
- In water a foe never counts as in the air.

### Kokutei Cross { #kokutei-cross }

![](../abilities/kokutei-cross.png){ .ability-icon } The user gathers both fists, then strikes: a cross-shaped print and a very great push. Awakened, it goes through two foes and is ready twice as fast.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 18 |
| Range | 4 blocks |
| Foes | 1 |
| Push | 10 blocks |
| Charge | 0.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Range | 4 blocks |
| Foes | <span class="awk-v">2</span> |
| Push | 10 blocks |
| Charge | <span class="awk-v">0.25 s</span> |

</div>

## Kokutei Roseo Metel { #kokutei-roseo-metel }

![](../abilities/kokutei-roseo-metel.png){ .ability-icon } *Active · Melee · Arm Point, slot III*

Press: the user rushes at the foe in sight and covers its whole body with Roseo. Press again to stop sooner.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | 20 |
| Hits | 8 of 2.5 |
| Range | 8 blocks |
| Charge | 0.3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | <span class="awk-v">30 (+15)</span> |
| Hits | <span class="awk-v">12 of 2.5 (+1.25)</span> |
| Range | <span class="awk-v">12 blocks</span> |
| Charge | 0.3 s |

</div>

- The blows come every 0.15 s and hold the foe in place. The last one pushes it 3 blocks away.
- A foe that runs is followed while the user strikes; a blow it has got away from is lost.
- With nobody in sight, the cooldown is 0.5 s.

## Kung Fu Point { #hito-kung-fu-point }

![](../abilities/hito-kung-fu-point.png){ .ability-icon } *Active · Transformation · with the Arm Point*

Press to take a stocky fighter's body; press again to go back. Quick punches and quick feet. The Arm Point's slot, switched with ALT.

| Stat | Value |
|---|---|
| Height | 2.1 blocks (1.75 crouching) |
| Width | 1 block |

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +30 % |
| Armor | +9 |
| Toughness | +2 |
| Punch Damage | +6 |
| Attack Speed | +0.3 |
| Jump Height | +1.5 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | <span class="awk-v">+40 %</span> |
| Armor | <span class="awk-v">+13.5</span> |
| Toughness | <span class="awk-v">+4</span> |
| Punch Damage | <span class="awk-v">+9</span> |
| Attack Speed | <span class="awk-v">+0.45</span> |
| Jump Height | +1.5 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

## Kung Fu Rush { #kung-fu-rush }

![](../abilities/kung-fu-rush.png){ .ability-icon } *Active · Melee · Kung Fu Point, slot I · ALT modes*

Two flurries in one slot: the mode key (ALT) switches between them, and the name and the icon follow. They share one cooldown, and a second press stops either sooner.

### Kung Fu Rush { #kung-fu-rush-mode }

![](../abilities/kung-fu-rush.png){ .ability-icon } The user leaps on the foe in sight, strikes it fast, then finishes with a blow that shakes the ground.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 16 |
| Hits | 5: 2.5 four times, then 6 |
| Range | 8 blocks |
| Radius of the last blow | 4 blocks round the user |
| Push of the last blow | 2.5 blocks |
| Charge | 0.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">21 (+10.5)</span> |
| Hits | <span class="awk-v">7: 2.5 (+1.25) six times, then 6 (+3)</span> |
| Range | 8 blocks |
| Radius of the last blow | 4 blocks round the user |
| Push of the last blow | 2.5 blocks |
| Charge | 0.2 s |

</div>

### Saru Turtle { #saru-turtle }

![](../abilities/saru-turtle.png){ .ability-icon } The user gathers their strength, then kicks all that stands in front of them, again and again. The last kick throws back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 18 |
| Hits | 7: 2 six times, then 6 |
| Range | 4 blocks ahead |
| Push of the last kick | 6 blocks |
| Charge | 0.6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">24 (+12)</span> |
| Hits | <span class="awk-v">10: 2 (+1) nine times, then 6 (+3)</span> |
| Range | 4 blocks ahead |
| Push of the last kick | 6 blocks |
| Charge | 0.6 s |

</div>

- In both modes the blows come every 0.15 s, and keep the foe in place until the last one.
- The last blow of Kung Fu Rush deals its 6 damage to every foe in its radius.
- Kung Fu Rush with nobody in sight costs 0.5 s. Saru Turtle needs nobody in sight, and always costs its whole cooldown.

## Daisenpu { #daisenpu }

![](../abilities/daisenpu.png){ .ability-icon } *Active · Area · Kung Fu Point, slot II · ALT modes*

A whirl on the spot, or a tornado sent ahead: the mode key (ALT) switches between them, and the name and the icon follow. They share one cooldown.

### Daisenpu { #daisenpu-mode }

![](../abilities/daisenpu.png){ .ability-icon } The user whirls on themselves, strikes the foes around, throws them back with the last blow, and sends projectiles back. Press again to stop sooner.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 12 |
| Hits | 3 of 4, 0.75 s apart |
| Radius | 3 blocks |
| Duration | 2 s |
| Push of the last blow | 2.5 blocks |
| Charge | 0.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">16 (+8)</span> |
| Hits | <span class="awk-v">4 of 4 (+2), 0.75 s apart</span> |
| Radius | 3 blocks |
| Duration | <span class="awk-v">3 s</span> |
| Push of the last blow | 2.5 blocks |
| Charge | 0.2 s |

</div>

### Kung Fu Cyclone { #kung-fu-cyclone }

![](../abilities/kung-fu-cyclone.png){ .ability-icon } The user spins, then sends a tornado straight ahead. It goes through the foes, strikes each one once and lifts it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 14 |
| Range | 16 blocks |
| Width | 2.4 blocks |
| Height | 3.6 blocks |
| Speed | 20 blocks a second |
| Charge | 0.8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">14 (+7)</span> |
| Range | <span class="awk-v">24 blocks</span> |
| Width | 2.4 blocks |
| Height | 3.6 blocks |
| Speed | 20 blocks a second |
| Charge | 0.8 s |

</div>

- The tornado follows the ground up and down. A wall stops it.

## Kung Fu Counter { #kung-fu-counter }

![](../abilities/kung-fu-counter.png){ .ability-icon } *Active · Guard · Kung Fu Point, slot III*

Press: the user waits on guard. The first melee blow from in front of them is stopped, and their palm answers it. Awakened, the answer strikes every foe around them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (4 s if nobody struck) |
| Damage | 14 |
| Range | 4 blocks |
| On guard | 1 s |
| Push | 6 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (4 s if nobody struck) |
| Damage | <span class="awk-v">14 (+7)</span> |
| Range | 4 blocks |
| On guard | <span class="awk-v">1.5 s</span> |
| Push | 6 blocks |
| Radius of the answer | <span class="awk-v">3 blocks</span> |

</div>

- The answer comes 0.15 s after the blow. The other blows of the same foe meanwhile are stopped too.
- **What passes**: projectiles, explosions, blows from behind.
- A melee technique counts as a blow, not only a plain punch.
- A foe who has got out of the range is not struck by the answer.
- A second press, 0.5 s or more after the first, ends the guard for the whole cooldown.

<div class="awk-only" markdown>

## Monster Point { #hito-monster-point }

![](../abilities/hito-monster-point.png){ .ability-icon } *Active · Transformation · Awakening*

Awakened. Press to become a giant with the strength of every Point; press again to go back. It has a slot of its own, no time limit and no price: the 0.5 s between two changes is its only wait. Its figures are made for the awakened fruit and get no raise.

| Stat | Value |
|---|---|
| Height | 9 blocks for a man, 3 wide |
| Size | **5** times a man's: its reach follows that size; its damage and its cooldowns are those of a giant **3.33** times a man |
| Step | 3 blocks, without jumping |

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +15 % |
| Max Health | +40, then +50 % of the total |
| Armor | +24 |
| Toughness | +10 |
| Punch Damage | +12 |
| Knockback Resistance | +100 % |

- A user of 20 max health has **90** as a giant: 20 + 40, then +50 %. The size of the form adds no health on top.
- **What the size gives a man in this form**: x1.83 damage, cooldowns about x1.3 as long, and x2.24 reach. Kokutei: Palme reaches farther still, about x2.9. The tables of the three techniques give the figures before that size; a line under each one gives them in this form.
- The growth has a ceiling, however big the user is: at most x3 for damage and reach, at most x1.5 for cooldowns. These curves are in the `[sizeSystem]` section of `config/akumalib-server.toml`.
- A user who is already bigger than a man adds that to the giant's size: 9.95 blocks for one twice a man, 11.3 for one four times a man.
- **It lives as a giant**: it walks through leaves and bamboo, vines, cobwebs and bushes do not hold it, and it wades while its eyes are above the water. Under a roof too low for it, the press is refused and costs nothing.

</div>

<div class="awk-only" markdown>

## Kokutei: Palme { #kokutei-palme }

![](../abilities/kokutei-palme.png){ .ability-icon } *Active · Melee · Monster Point, slot I · Awakening*

Awakened. Press: the open palm of the giant crushes the foe in front of the user, and breaks its guard.

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage | 30 |
| Range | 4 blocks |
| Push | 8 blocks |
| Charge | 0.5 s |

- **In the Monster Point**, a man deals about 54.8 damage, reaches 11.6 blocks and waits about 19.5 s.
- **The guard**: a raised shield goes on cooldown, a guard ability under way is stopped and the foe's guard abilities are locked for 3 s. The blow then lands whole.
- It strikes one foe, the nearest ahead.

</div>

<div class="awk-only" markdown>

## Monster Roar { #monster-roar }

![](../abilities/monster-roar.png){ .ability-icon } *Active · Area · Monster Point, slot II · Awakening*

Awakened. Press: the giant roars. The foes around lose the technique they were charging or keeping up, and are slowed.

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Radius | 8 blocks |
| Slowed | Slowness III, 2 s |
| Charge | 0.4 s |

- **In the Monster Point**, a man's roar reaches 17.9 blocks and waits about 26 s.
- It deals no damage and makes nobody faint.
- Each technique it stops must then wait 2 s. It never takes a transformation off, nor a Haki.

</div>

<div class="awk-only" markdown>

## Washizukami { #washizukami }

![](../abilities/washizukami.png){ .ability-icon } *Active · Grab · Monster Point, slot III · Awakening*

Awakened. Press: the giant's hand closes on the foe in front of the user and holds it up, then throws it where they look. Its body mows down the foes it meets. Press again to throw sooner.

| Stat | Value |
|---|---|
| Cooldown | 16 s (3 s if the foe gets away before the hand closes, or is not taken) |
| Damage | 16, where the foe lands |
| Damage to those it meets | 8, pushed 2.5 blocks |
| Range | 3 blocks |
| Throw | 14 blocks |
| Hold | 2 s at most |
| Charge | 0.25 s |

- **In the Monster Point**, a man deals about 29.2 damage to the foe thrown and 14.6 to those it meets, reaches 6.7 blocks and waits about 20.8 s. The throw stays at 14 blocks and the hold at 2 s. The hand of a man's giant can close on **two** foes at once.
- **Too big to lift**, more than twice the user's size: the foe is struck where it stands, for the same damage and the whole cooldown.
- **Who is not taken**: a foe behind a raised shield, guarding or dodging, or a Logia who is not solid. The cooldown is then 3 s.
- The foe cannot break free. The second press does nothing in the first 0.5 s.
- With nobody in reach when the key is pressed, the cooldown is about 0.5 s.

</div>

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it. They change Point by the fight:

- **To close in**, the Walk Point on a target more than 15 blocks away. It arrives with Keritobashi and changes to the Heavy Point within 6 blocks.
- **Up close**, the Heavy Point: Heavy Pound on two foes or more in front of it, else Heavy Suplex and Heavy Gong.
- **With a Kokutei ready** and the target within 10 blocks, the Arm Point: Kokutei Roseo Metel, Kokutei Cross, Kokutei Roseo. It goes back to the Heavy Point once none is ready.
- **Its big blows are announced.** Before Kokutei Roseo Metel, Kokutei Cross, Kokutei: Palme and Washizukami it stands still and uses Scope, in the Point it wears. After the blow it stays open, still, for 1.5 s. It gives the blow up after 5 s without the target in reach.
- **Under 30 % health**, the Guard Point: a still ball for 3 to 5 s, Swell on a foe within 3 blocks, then Roulade at a target within 8 blocks and an opening of 1.5 s. Not again for 25 s.
- **Awakened, under 40 % health**, the Monster Point, with its three techniques. Monster Roar waits for a target within about 5 blocks, and Washizukami throws after 0.7 s.
- **In the Monster Point its blows keep the figures of the tables**: only a player's grow with the size of the form.
- It never takes the Brain, Horn, Jumping and Kung Fu Points.
- It keeps the Walk Point at least 2 s, the Heavy and the Arm Points at least 8 s, and goes back to its own body once it has lost its target.
- From the study of a big blow to the end of its opening, and as a ball, it uses no other ability: no fighting style, no Six Powers, no Haki.
