---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "smoker"
  - "smoke"
  - "smoked"
  - "logia"
  - "hold"
  - "flight"
  - "white blow"
  - "white out"
  - "white snake"
  - "white launcher"
  - "white strike"
  - "kemuri gakure"
  - "hakuryo"
  - "awakening"
  - "awakened"
---

# Moku Moku no Mi

![](../fruit-icons/moku-moku-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Moku Moku no Mi (`mineminenomi:moku_moku_no_mi`) |
| **Abilities** | 14: 11 active, 3 passive (one of them hidden), of which 1 unlocks once awakened |

In 3D, the smoke of White Snake and White Hound, and the hand of Hakuryo: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/white-snake objects/white-hound objects/hakuryo-hand"></div>

The smoke Logia of Smoker, made again from scratch. Thin, the smoke lets ordinary blows through; dense, it strikes; dense round a body, it holds. The user hunts: their smoke **marks** a foe, who is then seen through walls, and the mark opens the rest of the kit: the foe is pulled in, lifted, sought by the snake. Then the smoke **holds** the foe while the user strikes. The blows are light for a Logia; the holds are the strength of the fruit, and so is the flight.

Awakened, **Hakuryo** smothers the land around the user in smoke, and the great techniques rise from any point of it the user looks at. Every other technique grows too (figures in gold under **Awakened**).

Found in the base mod's **golden Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit. A player who ate the original fruit gets this one when they log in: White Blow, White Blow Rush, White Out, White Snake, White Pull and Smoke Launch keep the slots of the original's. White Vine takes the slot of the old White Strike, which is now the second mode of White Out; White Spark takes the slot of the old White Launcher, which is now its second mode.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Blows that smoke**: White Blow (ALT: White Blow: Fist, which strikes harder and does not smoke), White Blow Rush (ALT: White Impact).
- **Holds**: White Out (ALT: White Strike), White Snake, White Vine and its White Shoot, White Hound.
- **Rushes**: White Spark (ALT: White Launcher, which pins the foe to the ground).
- **Hiding**: Kemuri Gakure, a cloud nothing can aim into.
- **On a Smoked foe only**: White Pull, Smoke Launch. They spend the mark.
- **Always on**: Smoke Flight, Smoke Body, and the hidden Moku Immunities.
- **Awakened**: Hakuryo, the land of smoke.

### The mark: Smoked { #smoke-mark }

Shown as the [Smoked](../effects.md#smoked) effect.

- **What it does**: the user who marked the foe sees its outline through walls. It does no harm: no damage, no slowness.
- **How long**: 6 s, seen within 32 blocks; awakened, 10 s and 48 blocks. The bare fist that goes through the Smoke Body and the land of Hakuryo leave shorter marks (see there).
- **Who leaves it**: White Blow, each jet of White Blow Rush and White Impact, White Out, White Strike, White Hound, the cloud of Kemuri Gakure, Smoke Body, and the land of Hakuryo.
- **What it opens**: [White Pull](#white-pull) and [Smoke Launch](#smoke-launch) work only on foes the user smoked, and take the mark; [White Snake](#white-snake) goes to a Smoked foe first, without spending the mark.
- **How to lose it**: milk, or going into water.

### The hold: Held by Smoke { #smoke-hold }

Shown as the [Held by Smoke](../effects.md#held-by-smoke) effect.

- **What it does**: the foe can neither walk nor jump, is not knocked back, and loses its flight. It **still strikes and uses its techniques**.
- **How long**: the holds of one user that follow each other on one body count together, **2 s at most on a player, 4 s at most on a creature or an NPC**, from the start of the first. A second hold only gets what is left, and must come within 1 s of the end of the one before.
- **The respite**: after that, the same user's smoke cannot hold, pull, lift or pin that body again for 5 s. It can still be struck.
- **Ways out**: the hold breaks when the foe uses a technique that pushes all around it, an air, explosion or shockwave technique, or one that changes its form; when it sets off an explosion; when it grows by more than a tenth; when it lands a blow with Busoshoku Haki: Hardening on; when somebody's air technique blows the smoke away (12 blocks in front of its user, 3 around them); and when a blow gets through to the user, who then lets go of everybody.
- **Datapacks** can add techniques that break a hold, or take some out: `data/inorework/tags/abilities/moku_scatters.json` and `moku_keeps.json`.
- **Big bodies**: a body more than twice the user's size is slowed by half for the same time instead. It is not pulled, lifted or pinned.
- **Hardened hold**: with Busoshoku Haki: Hardening on, the hold of a technique also squeezes: 2 damage a second, 4 at most for all the holds in a row (awakened, 2 (+1) and 4 (+2)). The holds of Smoke Body and Hakuryo do not squeeze.

### Rules the whole kit shares { #kit-rules }

- **The weapon in hand**: the blows the body itself carries strike with what the user holds. A weapon adds **half** of the attack damage it gives over a bare hand, and its enchantments count. They are White Blow: Fist, the last blow of White Impact, White Shoot, White Launcher, the blows of White Hound and the comeback of Kemuri Gakure. The figures below are for a bare hand.
- **Busoshoku Haki: Hardening on**: the ten techniques other than Hakuryo touch a Logia. A sea-prism stone (kairoseki) weapon does the same for the blows that strike with it.
- **Under water** the smoke cannot rise: with the head under water, the ten techniques other than Hakuryo are refused.
- **A missed technique** costs its whole cooldown, except White Pull and Smoke Launch, which cost only 0.5 s with no Smoked foe in sight. A cast cut short costs a share of the cooldown.
- **Cooldowns start when a technique is over.**

## White Blow { #white-blow }

![](../abilities/white-blow.png){ .ability-icon } *Active · Shot · ALT: White Blow: Fist*

Two blows from afar in one slot; the mode key switches between them (the icon and the name follow). A wall stops both.

### White Blow { #white-blow-jet }

![](../abilities/white-blow.png){ .ability-icon } The default mode. Press: a jet of dense smoke shoots from the fist. The first foe it meets is struck, pushed back and [Smoked](../effects.md#smoked).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.3 s |
| Damage | 8 |
| Range | 16 blocks |
| Push | 4 blocks |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">8 (+4)</span> |
| Range | <span class="awk-v">24 blocks</span> |
| Push | 4 blocks |
| Smoked | <span class="awk-v">10 s</span> |

</div>

### White Blow: Fist { #white-blow-fist }

![](../abilities/white-blow-fist.png){ .ability-icon } Press: the arm turns to smoke and the fist flies at the first foe in line, then comes back. It strikes with what the user holds. It does not smoke the foe and does not push it. Awakened, it holds what it strikes ([Held by Smoke](../effects.md#held-by-smoke)).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Charge | 0.3 s |
| Damage | 11, plus half of the weapon's |
| Range | 14 blocks |
| Hold | none |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">11 (+5.5)</span>, plus half of the weapon's (x1.5) |
| Range | <span class="awk-v">20 blocks</span> |
| Hold | <span class="awk-v">1 s</span> |

</div>

## White Blow Rush { #white-blow-rush }

![](../abilities/white-blow-rush.png){ .ability-icon } *Active · Shots · ALT: White Impact*

Two volleys of jets in one slot; the mode key switches between them (the icon and the name follow). The jets leave the hands in turn, one every 0.15 s along the user's look, each straying a little (4° at most). Each jet strikes the first body on its way and leaves it [Smoked](../effects.md#smoked). The jets do not push, and every one of them lands, even on a body still flinching from the one before.

### White Blow Rush { #white-blow-rush-jets }

![](../abilities/white-blow-rush.png){ .ability-icon } The default mode: eight jets in quick succession, twelve awakened.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 16 (8 jets of 2) |
| Hits | 8, 0.15 s apart |
| Range | 16 blocks |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">24 (+12)</span> (12 jets of 2) |
| Hits | <span class="awk-v">12</span>, 0.15 s apart |
| Range | 16 blocks |
| Smoked | <span class="awk-v">10 s</span> |

</div>

### White Impact { #white-impact }

![](../abilities/white-impact.png){ .ability-icon } Six jets, then the user leaps at the last foe the jets struck and strikes it with what they hold. If that foe is out of the leap's reach, the leap goes to the first foe in line within it; with nobody there, the user does not leap.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 20 (6 jets of 2, then 8) |
| Last blow | 8, plus half of the weapon's |
| Range | 16 blocks for the jets |
| Leap | 8 blocks |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">20 (+10)</span> (6 jets of 2, then 8) |
| Last blow | <span class="awk-v">8 (+4)</span>, plus half of the weapon's (x1.5) |
| Range | 16 blocks for the jets |
| Leap | <span class="awk-v">12 blocks</span> |
| Smoked | <span class="awk-v">10 s</span> |

</div>

## White Out { #white-out }

![](../abilities/white-out.png){ .ability-icon } *Active · Hold · ALT: White Strike*

Two holds on a group in one slot; the mode key switches between them (the icon and the name follow). On the user's own [Hakuryo](#hakuryo) land, both rise from the point of it the user looks at.

### White Out { #white-out-cone }

![](../abilities/white-out.png){ .ability-icon } The default mode. Press: clouds of smoke pour from both arms over a cone in front of the user. Every foe in sight in it is held ([Held by Smoke](../effects.md#held-by-smoke)) and [Smoked](../effects.md#smoked). It does no damage.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.5 s |
| Range | 10 blocks, a cone 60° wide |
| Hold | 2 s on a player, 4 s on a creature |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.5 s |
| Range | <span class="awk-v">14 blocks</span>, a cone 60° wide |
| Hold | 2 s on a player, 4 s on a creature |
| Smoked | <span class="awk-v">10 s</span> |

</div>

### White Strike { #white-strike }

![](../abilities/white-strike.png){ .ability-icon } Press: the fist hits the ground. A shockwave strikes every foe in sight around the user, and a ring of smoke holds and smokes them. The hold is shorter than White Out's.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.5 s |
| Damage | 6 |
| Radius | 5 blocks |
| Hold | 1.5 s on a player, 3 s on a creature |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">6 (+3)</span> |
| Radius | <span class="awk-v">7 blocks</span> |
| Hold | 1.5 s on a player, 3 s on a creature |
| Smoked | <span class="awk-v">10 s</span> |

</div>

- Both modes: a foe in its respite is not held again, but it is still smoked, and White Strike still strikes it.

## White Snake { #white-snake }

![](../abilities/white-snake.png){ .ability-icon } *Active · Grab · Two presses*

Press: a long snake of dense smoke flies out. It turns to a foe the user [Smoked](../effects.md#smoked), in sight and ahead, else to the nearest foe within 6 blocks of its head. It seizes the foe ([Held by Smoke](../effects.md#held-by-smoke)) and the user shakes it wherever they look, 6 blocks in front of them.

**Press again** to slam the foe to the ground. Without a second press, the slam comes by itself at the end of the hold. The slam does the damage; the fall adds nothing to it.

Awakened, two snakes fly out, each to its own foe: another Smoked one, else the nearest foe in front of the user. With only one foe there, one snake flies. The two foes are carried side by side, and the second press slams both.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | 10 |
| Range | 30 blocks, flown in 1 s |
| Hold | 2 s on a player, 4 s on a creature |
| Snakes | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">10 (+5)</span> to each foe |
| Range | 30 blocks, flown in 1 s |
| Hold | 2 s on a player, 4 s on a creature |
| Snakes | <span class="awk-v">2</span>, one foe each |

</div>

- A wall stops the snake.
- A foe that breaks out of the hold is not slammed.
- A foe in its respite is struck for the same damage as the snake reaches it, without being seized.
- The slam lets the foe go: its 5 s of respite start at once.

## White Vine { #white-vine }

![](../abilities/white-vine.png){ .ability-icon } *Active · Hold · Two presses*

Press: a spiral column of smoke rises under the foe the user aims at; with no foe in line, on the ground they look at, or around themselves if that ground is too far. The foes in it, those in the air first, take a blow, are brought down to the ground and are held ([Held by Smoke](../effects.md#held-by-smoke)). A flier loses its flight.

**White Shoot**: press again within 2 s and the user rushes at the nearest foe the column holds and kicks it, with what they hold. The kick ends the hold and throws the foe 3 blocks away.

Awakened, two columns rise: the second under another foe in front of the user, else beside the first. White Shoot then bounces once to a second foe the smoke still holds.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.5 s |
| Damage | 4 as the column seizes |
| White Shoot | 8, plus half of the weapon's |
| Range | 20 blocks |
| Radius | 2.5 blocks |
| Height | 10 blocks |
| Columns | 1 |
| Hold | 2 s on a player, 4 s on a creature |
| White Shoot window | 2 s after the column seizes |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">4 (+2)</span> as the column seizes |
| White Shoot | <span class="awk-v">8 (+4)</span>, plus half of the weapon's (x1.5), <span class="awk-v">on up to 2 foes</span> |
| Range | 20 blocks |
| Radius | 2.5 blocks |
| Height | 10 blocks |
| Columns | <span class="awk-v">2</span> |
| Hold | 2 s on a player, 4 s on a creature |
| White Shoot window | 2 s after the column seizes |

</div>

- The column takes 0.3 s to rise, then seizes what stands in it.
- A foe in both columns is seized and struck once.
- A foe in its respite is struck and brought down, but not held.
- White Vine does not smoke the foe.
- On the user's own [Hakuryo](#hakuryo) land, with no foe in line, the column rises at the point of it the user looks at.

## White Spark { #white-spark }

![](../abilities/white-spark.png){ .ability-icon } *Active · Dash · ALT: White Launcher*

Two rushes in one slot; the mode key switches between them (the icon and the name follow). A wall stops both. No fall damage builds up during the rush, and the user does not glide on at its end.

### White Spark { #white-spark-charge }

![](../abilities/white-spark.png){ .ability-icon } The default mode. Press: the whole body turns to a dense cloud and charges through every foe in its way, striking and pushing each of them once. From the ground the charge stays level; in the air it follows the user's look.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s |
| Damage | 8 to each foe on the way |
| Range | 14 blocks |
| Push | 5 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">8 (+4)</span> to each foe on the way |
| Range | <span class="awk-v">20 blocks</span> |
| Push | 5 blocks |

</div>

### White Launcher { #white-launcher }

![](../abilities/white-launcher.png){ .ability-icon } Press: the user turns to smoke and launches themselves along their look. They harden on the first foe, strike it with what they hold and pin it to the ground where it is ([Held by Smoke](../effects.md#held-by-smoke)). A foe caught in the air is brought down first.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.3 s |
| Damage | 12, plus half of the weapon's |
| Range | 18 blocks |
| Hold | 1.5 s on a player, 3 s on a creature |
| Biggest body pinned | 2 times the user's size |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">12 (+6)</span>, plus half of the weapon's (x1.5) |
| Range | <span class="awk-v">24 blocks</span> |
| Hold | 1.5 s on a player, 3 s on a creature |
| Biggest body pinned | <span class="awk-v">3 times</span> the user's size |

</div>

- On a foe the user already holds, the pin does not make the hold longer: it lasts what is left of it.
- A bigger body is struck and pushed 3 blocks away instead.

## White Hound { #white-hound }

![](../abilities/white-hound.png){ .ability-icon } *Active · Grab*

Press: after a long cast, a great ring of dense smoke closes on the user. The foes in sight in it are [Smoked](../effects.md#smoked), pulled to the user in 1 s, then held ([Held by Smoke](../effects.md#held-by-smoke)) while the user strikes them all five times with what they hold. A last blow throws them away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1 s |
| Damage | 21 (5 blows of 3, then 6), each plus half of the weapon's |
| Hits | 5, 0.2 s apart, then the throw |
| Radius | 10 blocks |
| Hold | 1 s of pull, then 1 s held |
| Thrown | 8 blocks |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1 s |
| Damage | <span class="awk-v">21 (+10.5)</span> (5 blows of 3, then 6), each plus half of the weapon's (x1.5) |
| Hits | 5, 0.2 s apart, then the throw |
| Radius | <span class="awk-v">14 blocks</span> |
| Hold | 1 s of pull, then 1 s held |
| Thrown | 8 blocks |
| Smoked | <span class="awk-v">10 s</span> |

</div>

- The pull and the hold are one chain of holds: together they are the whole 2 s a player can be held. A foe already held a while before is held for less, and one with no hold time left after the pull is let go and not struck.
- A foe in its respite is left alone: neither pulled nor struck.
- The throw lets the foes go: their 5 s of respite start at once.
- On the user's own [Hakuryo](#hakuryo) land, the ring closes on the point of it the user looks at. The smoke strikes there by itself, without the weapon in hand, and throws the foes away from that point.

## Kemuri Gakure { #kemuri-gakure }

![](../abilities/kemuri-gakure.png){ .ability-icon } *Active · Stealth · Two presses*

Press: the user spreads into a cloud and is gone from sight; only what they hold is still seen, floating in it. Nothing can take them as a target, and the creatures around that hunted them lose them. They glide at a walk (no sprint) and the cloud follows them. The foes in the cloud see only 4 blocks away and are [Smoked](../effects.md#smoked).

**Press again**: the user comes back behind the nearest foe in the cloud and strikes it with what they hold. With no foe in the cloud, they simply come back. Awakened, two comebacks: after the first blow the user spreads again where they struck, and the next press goes to another foe if there is one.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.5 s |
| Damage | 10, plus half of the weapon's |
| Radius | 6 blocks |
| Duration | up to 5 s |
| Comebacks | 1 |
| Foes' sight | 4 blocks |
| Smoked | 6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">10 (+5)</span> a comeback, plus half of the weapon's (x1.5) |
| Radius | <span class="awk-v">9 blocks</span> |
| Duration | up to <span class="awk-v">8 s</span> |
| Comebacks | <span class="awk-v">2</span> |
| Foes' sight | 4 blocks |
| Smoked | <span class="awk-v">10 s</span> |

</div>

- The user is hidden, not untouchable: what gets through the [Smoke Body](#smoke-body) (Haki, sea-prism stone) still hurts them in the cloud.
- Observation Haki does not let a foe see farther in the cloud.
- On the user's own [Hakuryo](#hakuryo) land, the user spreads at the point of it they look at.

## White Pull { #white-pull }

![](../abilities/white-pull.png){ .ability-icon } *Active · Pull*

Press: every foe the user [Smoked](../effects.md#smoked), in sight and in range, is pulled to them by its smoke, and stops 2 blocks away. The mark is spent: a new one is needed to pull that foe again. No cast.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (0.5 s with no Smoked foe in sight) |
| Range | 24 blocks |
| Pull | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (0.5 s with no Smoked foe in sight) |
| Range | <span class="awk-v">36 blocks</span> |
| Pull | 1 s |

</div>

- The pull counts as a hold ([Held by Smoke](../effects.md#held-by-smoke)): a player pulled for 1 s has at most 1 s of hold left for the technique that follows.
- A foe in its respite is not pulled, and keeps its mark.

## Smoke Launch { #smoke-launch }

![](../abilities/smoke-launch.png){ .ability-icon } *Active · Lift*

Press: every foe the user [Smoked](../effects.md#smoked), in sight and in range, is lifted by its smoke, then falls. The mark is spent. A flier loses its flight while it is lifted. No cast. [White Vine](#white-vine) can then take the foes out of the air.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s (0.5 s with no Smoked foe in sight) |
| Range | 24 blocks |
| Lifted | 5 blocks, in 1.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s (0.5 s with no Smoked foe in sight) |
| Range | <span class="awk-v">36 blocks</span> |
| Lifted | 5 blocks, in 1.5 s |

</div>

- The technique does no damage of its own; the fall is an ordinary one.
- The lift counts as a hold ([Held by Smoke](../effects.md#held-by-smoke)): a player lifted for 1.5 s has at most 0.5 s of hold left for the technique that follows.
- A foe in its respite is not lifted, and keeps its mark.

## Smoke Flight { #smoke-flight }

![](../abilities/smoke-flight.png){ .ability-icon } *Passive · Flight*

Jump twice to fly, the legs turned to smoke; jump twice again, or touch the ground, to stop. The flight has no time limit and no cooldown. It is slower in combat, that is once a foe has struck the user; the user's own blows do not slow it.

**White Cloud**: sprint while flying for a rush of speed. It comes back every 4 s for as long as the user sprints.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Speed out of combat | about 6.5 blocks a second |
| Speed in combat | about 4 blocks a second |
| Over the user's own Hakuryo land | none |
| White Cloud | +50 % speed for 1 s, once every 4 s |
| Highest flight | 30 blocks over the ground |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Speed out of combat | about 6.5 blocks a second |
| Speed in combat | about 4 blocks a second, <span class="awk-v">+30 %</span> |
| Over the user's own Hakuryo land | <span class="awk-v">+30 %</span> of the combat speed more, in combat or out of it |
| White Cloud | +50 % speed for 1 s, once every 4 s |
| Highest flight | 30 blocks over the ground |

</div>

- The [Hakuryo](#hakuryo) land follows the user, so its bonus lasts as long as the land does.
- The base mod's "Remove Y Restriction" server option (off by default) lifts the limit of height.

## Smoke Body { #smoke-body }

![](../abilities/smoke-body.png){ .ability-icon } *Passive · Logia*

The user's body is smoke. Ordinary blows go through it, and arrows fly on behind. A **bare fist** that goes through it comes out [Smoked](../effects.md#smoked); awakened, whoever struck is also held ([Held by Smoke](../effects.md#held-by-smoke)).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Mark on a bare fist | 1 s |
| Hold on a bare fist | none |
| Marks seen through walls | within 32 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Mark on a bare fist | 1 s |
| Hold on a bare fist | <span class="awk-v">1 s</span> |
| Marks seen through walls | within <span class="awk-v">48 blocks</span> |

</div>

- **Blows go through**: the base mod's Logia body. Haki, sea-prism stone (kairoseki) and shockwaves still hit, by the base mod's rules, and so do fire already on the body, drowning, hunger, freezing, wither and magic.
- **A weapon or an arrow** that goes through comes out clean: only a bare hand is smoked.
- The mark and the hold need no server option: they work even with the base mod's Logia return effect off.
- **A blow that gets through** makes the user let go of every foe their smoke holds.
- **A cigar never wears out** in the user's mouth, as with the original fruit.

## Moku Immunities { #moku-immunities }

![](../abilities/moku-immunities.png){ .ability-icon } *Passive · Hidden*

The resistances of a body of smoke. They work by themselves and do not show in the ability menu.

- Immune to the base mod's **Smoke** effect.
- Immune to [Smoked](../effects.md#smoked): another user of the fruit cannot mark them.
- The base mod's **Movement Blocked** effect lasts half as long on them.
- They stop working while water weakens the user.

<div class="awk-only" markdown>

## Hakuryo { #hakuryo }

![](../abilities/hakuryo.png){ .ability-icon } *Active · Land · Awakening*

Awakened. The land of smoke. Press: after a cast of 2 s, smoke smothers the land around the user, in three tiers, and follows them as they move. The grass and the leaves turn ash-grey, and a white fog hides what is far from everybody but the user. The rest of the kit can be used on it meanwhile. It is cast **on the ground, standing still**: in the air the slot is grey and the press costs nothing, and during the 2 s the user cannot walk, only look around. A second press ends the land from anywhere, once the first half second is over.

**Tier 1**, at once: every foe on the land is [Smoked](../effects.md#smoked) for as long as it stays there, so the user sees it through walls, and can pull it or lift it.

**Tier 2**, 3 seconds later: the leaves of the trees fall, and the foes see only 8 blocks away, unless their Observation Haki is on.

**Tier 3**, 5 seconds after tier 2: smoke vents open in the ground. Every 5 seconds a hand of smoke rises under up to 3 foes and holds each of them 1 s ([Held by Smoke](../effects.md#held-by-smoke)). It is seen rising for half a second first.

**The land is the user's smoke**: [White Out](#white-out) and White Strike, [White Vine](#white-vine), [White Hound](#white-hound) and [Kemuri Gakure](#kemuri-gakure) rise from the point of the land the user looks at, up to 32 blocks away, as long as that point is on the land (24 blocks around the user by default). [Smoke Flight](#smoke-flight) is faster too.

**At its end**, or when the user presses again, the smoke gathers for 0.75 s, then a White Out covers the whole land: every foe on it is held 1 s and takes 10 damage.

| Stat | Value |
|---|---|
| Cooldown | 300 s, from the end of the land |
| Charge | 2 s |
| Duration | 120 s, or until pressed again |
| Radius | 24 blocks (server option `mokuLandRadius`) |
| Foes' sight (tier 2) | 8 blocks |
| Hands of smoke (tier 3) | up to 3 foes every 5 s, held 1 s |
| Techniques from the land | on the land, up to 32 blocks away |
| Damage at the end | 10 to every foe on the land |
| Hold at the end | 1 s |

- **The damage is the awakening's own**: the awakened x1.5 does not apply to it.
- **The mark of the land** lasts 1.5 s at most once a foe has left it, unless the foe bears a longer one.
- **The holds of the land** follow the rules of every hold: none on a foe in its respite. The last White Out still does its damage to that foe.
- **Taken away before its time** (sea-prism stone, the fruit lost...), the land ends without the last White Out.
- **Once it is over**, the foes the smoke blinded see 16 blocks away for 10 s, then clearly.
- **The radius**: the server's `mokuLandRadius` in `inorework-server.toml` (8 to 64 blocks, 24 by default). A giant's land is never larger. The ground within 8 blocks of the user takes tier 1 at once, then the smoke runs out as a wave, and it reaches new ground as the user moves.
- **The fog** ends 24 blocks from the eyes, whatever the radius, for everybody in the smoke but the user it belongs to. Another user of the fruit is hindered as anybody. The user sees through a land they left behind too.
- **What changes**: the biome, and the leaves of the trees, those of a tree a player built with placed leaves too. No other block is touched. The trees of structures keep their leaves, and so do those that stand where the user may not change blocks.
- **What stays**: AkumaLib's `logiaAwakeningTerrain` in `akumalib-server.toml`. `PERMANENT` (default): the land stays smothered, its fog included, and the trees stay bare. `TEMPORARY`: the biome and the leaves come back when it ends. `OFF`: the technique is refused ("This server does not let smoke smother the land."). It can be set for this fruit alone with `logiaAwakeningTerrainFruits`, by the line `"inorework:moku_moku_no_mi=TEMPORARY"`.
- The fruit must be awakened ("The fruit must be awakened." otherwise). NPCs never use it.

</div>

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it. They use the whole kit but Hakuryo, and choose by what the foe does:

- **A foe that runs away**: White Snake, which it slams by itself 1.5 s after the catch. If White Snake is not ready and the foe is Smoked, White Pull.
- **A foe in the air**: White Vine, then White Shoot by itself half a second after the seizure; or White Spark.
- **Two foes or more**: White Strike when they stand around it, White Out when they stand in front of it. **Three or more within 8 blocks**: White Hound. **Two Smoked foes or more in sight**: Smoke Launch.
- **Below half of its health**: Kemuri Gakure. It comes back behind a foe in the cloud after 2 s, and once awakened a second time 1 s later.
- **A foe it holds, or one on the ground**: White Launcher.
- **Otherwise, from 4 blocks away or more**: White Blow (its Fist when it holds a weapon) up to 14 blocks, or White Blow Rush up to 16 blocks; White Impact on a foe it already smoked, within 8 blocks.
- **Its flight**: it fights on the ground. It flies only to reach a foe it cannot walk to, or one still out of its range after 5 s of chase, and lands beside the foe.
- It does not try to hold a foe it already holds or one in its respite. Its distances grow with its size.
