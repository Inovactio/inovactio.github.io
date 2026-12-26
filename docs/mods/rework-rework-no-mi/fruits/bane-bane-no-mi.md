---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "bellamy"
  - "spring"
  - "springs"
  - "bounce"
  - "bounce chain"
  - "awakening"
  - "awakened"
---

# Bane Bane no Mi

![](../fruit-icons/bane-bane-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Replaces** | the base mod's Bane Bane no Mi (`mineminenomi:bane_bane_no_mi`) |
| **Abilities** | 13: 12 active, 1 passive, of which 1 unlocks once awakened |

The Spring-Spring Fruit of Bellamy the Hyena: the user's legs and arms are springs. The whole kit turns on the **bounce chain**: every bounce on a floor, a wall or a ceiling and every technique adds to it, and the higher it climbs the harder and farther the user strikes, until [Spring Pinball](#spring-pinball) spends it all in one blow. The leg techniques throw the user around (Spring Hopper, Snipe, Step, Somersault); the arm techniques strike from afar or up close (Death Knock, Gatling, Catch, Launcher, Death Hammer).

The base mod's fruit sat in the wooden box; this one is a tier higher. Its **No Fall Damage** passive is gone: the springs themselves take the falls.

Found in the base mod's **iron Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit. A player who had eaten the original gets Spring Hopper, Spring Snipe and Spring Death Knock in the slots of the base ones.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## Spring Chain { #spring-chain }

![](../abilities/spring-hopper.png){ .ability-icon } *Passive · Bounce chain*

The bounce chain, shown as a gauge beside the ability bar: the chain over its cap (for example `7/10`), coloured by tier, with a star once Spring Pinball is open. The icon is dim while no chain runs. The passive does nothing by itself: it shows and explains the chain, which belongs to the springs.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Chain cap | 10 |
| Chain 3 | +20 % damage, Spring Stomp |
| Chain 5 | Spring Pinball can be used |
| Chain 6 | blows knock back |
| Chain 9 | +40 % damage, +50 % reach |
| Chain falls to 0 | 1.5 s after the last bounce, once down |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Chain cap | <span class="awk-v">15</span> |
| Chain 3 | +20 % damage, Spring Stomp |
| Chain 5 | Spring Pinball can be used |
| Chain 6 | blows knock back |
| Chain 9 | +40 % damage, +50 % reach |
| Chain 12 | <span class="awk-v">+60 % damage</span>, +50 % reach |
| Chain falls to 0 | 1.5 s after the last bounce, once down |

</div>

**The springs.** Any technique of the fruit turns the user's legs into springs. While they are on:

- A floor, a wall or a ceiling hit hard enough throws the user back: a hit at 0.7 blocks a tick or more bounces (a fall of about four blocks; walking and small hops never do). Each bounce keeps **85 %** of the speed, up to **2.5 blocks a tick** at most, and the look steers the way out by up to 35°.
- **Perfect bounce**: the jump key pressed within 0.15 s before or after a bounce keeps the whole speed (100 %).
- **Armament Haki** hardening on: +15 % kept at each bounce (a perfect bounce then speeds the user up), and a Spring Hopper flight or a Spring Snipe dash breaks the fragile blocks it hits (glass and panes, planks, logs, leaves, wooden doors, fences, slabs, stairs and trapdoors), in a 3 x 3 x 3 block round the contact. Protected areas and claims are respected.
- A run between walls keeps its speed from wall to wall (only each bounce's 85 % is lost): about seven walls from a fast launch before it is too slow to bounce, more with perfect bounces or Haki.
- **No fall damage** on the springs.
- **Leggings and boots** are not drawn while the legs are springs; they still protect.
- The springs go off **1.5 s** after the last bounce, once the user is down, and the chain falls back to 0 with them.

**The chain** (0 to 10, 15 awakened) adds 1:

- at each bounce on a floor, a wall or a ceiling;
- at each technique of the fruit used (every technique starts with a bounce), but not at a [Spring Launcher](#spring-launcher) or a [Spring Death Hammer](#spring-death-hammer) that finds nobody;
- for the first enemy a [Spring Hopper](#spring-hopper) launch goes through.

Its tiers are never spent, only lost when the springs go off, or emptied by Spring Pinball. The damage and reach bonuses apply to the blows of Spring Hopper, Snipe, Somersault, Gatling, Death Knock, Catch, Launcher and Death Hammer (Pinball counts the chain its own way). From chain 6 those blows also throw their target back.

**Controls on the springs:**

- **Space held** during a chain: every landing bounces at least about 4 blocks high, even one too soft to bounce. On a floor it keeps the chain going but does not add to it; a wall or a ceiling still adds.
- **Shift held** until the ground is touched: the user lands without bouncing, even with Space held, and takes no fall damage.
- **Passive bounce**: a fall of more than 3 blocks lands on the springs and bounces, chain or not. Crouch to land. The player can turn it off with `passiveBounce` in the `[bane_bane_no_mi]` section of the client config, `inorework-client.toml`.
- **Waiting techniques**: in the air during a chain, the leg techniques (Spring Hopper, Snipe, Step, Somersault, Pinball) do not leave at once. They wait for the next bounce, however long, with their slot shown yellow, and leave from it without their cast time and with its speed. The arm techniques (Death Knock, Gatling, Catch, Coil Guard, Launcher, Death Hammer) always leave at once.
- **Awakened, bounce on the air**: the jump key pressed in the air during a chain bounces the user up off nothing (at least as fast as a 4-block bounce), once until the next contact, and adds 1 to the chain. It needs at least 3 blocks of air under the user.
- **Kenbunshoku Haki** aura mastered: in the air during a chain, the player sees dotted sparks along the arc they are flying, ending where they will hit a block.

**Spring Stomp** (no slot): at chain 3 or more, a bounce on the floor sends a shock round the spot where the user hit it, at most once every 2 s. Its strength grows with the speed the user came down at:

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Radius | 2 to 4 blocks |
| Damage | 2.4 to 6 |
| Cooldown | 2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Radius | 2 to 4 blocks |
| Damage | <span class="awk-v">2.4 to 6 (+1.2 to +3)</span> |
| Cooldown | 2 s |

</div>

Those hit are pushed away.

## Spring Hopper { #spring-hopper }

![](../abilities/spring-hopper.png){ .ability-icon } *Active · Movement*

The user's legs become springs and throw them where they are looking, at once (no cast). Every floor, wall or ceiling they hit throws them back faster, and every enemy their body goes through is struck, harder the faster they go. It starts the bounce chain or adds to it; during a chain, in the air, it waits for the next bounce and leaves from it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |
| Damage | 1.6 to 4.8, by speed |
| Launch speed | 1.5 blocks a tick, +0.04 per bounce of the chain, up to 2.5 |
| Flight | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 2 s |
| Damage | <span class="awk-v">1.6 to 4.8 (+0.8 to +2.4)</span>, by speed |
| Launch speed | 1.5 blocks a tick, +0.04 per bounce of the chain, up to 2.5 |
| Flight | 3 s |

</div>

- **The launch**: 1.5 blocks a tick, plus 0.04 for each bounce of the chain, plus half the speed of the bounce it leaves from (when it waited for one), up to 2.5 blocks a tick. Launched from the ground, it leaves at the full speed whatever the block's friction.
- **The flight** (3 s from the launch): the bounces keep more of the speed: 103 % at the first bounce, then 98.5 %, 94 %, 89.5 %, and the usual 85 % from the fifth on (more with a perfect bounce or Armament Haki). Every wall stops the user and throws them back; nothing goes through a wall.
- **The blow**: every enemy the user's body goes through while faster than 0.4 blocks a tick is struck once per launch, for 1.6 damage at low speed up to 4.8 at 2.5 blocks a tick, times the chain's tier. The **first** enemy struck adds 1 to the chain.
- A new launch during a flight starts a new flight (the bounce count and the enemies struck start again).
- Its bounces stay a man's at any size: a bigger user is not thrown farther.

## Spring Snipe { #spring-snipe }

![](../abilities/spring-snipe.png){ .ability-icon } *Active · Charge · Dash*

The user presses their spring legs, then throws themselves in a straight line, fist first. The first enemy they meet is struck and thrown; a wall throws them back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.5 s |
| Damage | 20 |
| Range | 16 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Range | <span class="awk-v">32</span> blocks (line) |

</div>

- **The cast**: 0.5 s, the legs pressed; the user is not frozen in the air. Waiting for a bounce during a chain, it leaves from the bounce **with no cast**.
- **The dash**: 2 blocks a tick along the look, for 16 blocks (32 awakened), +50 % at chain 9. Left from the ground and aimed a little down, it slides along the floor.
- **The blow**: the first enemy in the way takes 20 damage times the chain's tier (28 at chain 9), and is thrown along the dash. The user stops and springs back a little.
- **From a bounce**: left from a bounce, the dash's damage and length are multiplied by 1 to 1.25, by the speed of that bounce.
- **A wall** ends the dash: the springs throw the user back off it (+1 on the chain).
- With the **Kenbunshoku Haki aura** mastered, the dash aims where the enemy in sight (within 32 blocks) will be when the user gets there.
- With **Armament Haki** hardening on, the blow pierces 25 % of the target's protection and reaches a Logia, and the dash breaks fragile blocks (see [Spring Chain](#spring-chain)).

## Spring Death Knock { #spring-death-knock }

![](../abilities/spring-death-knock.png){ .ability-icon } *Active · Charge · Punch*

The user compresses their spring arm, then lets it go: the fist flies far ahead and strikes the first enemy in its line, then comes back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.5 to 1.5 s |
| Damage | 6 to 11.2 |
| Range | 8 to 16 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.5 to 1.5 s |
| Damage | <span class="awk-v">6 to 11.2 (+3 to +5.6)</span> |
| Range | 8 to <span class="awk-v">24</span> blocks (line) |

</div>

- Press once to compress the arm. **Press again** from 0.5 s on to let it go; at 1.5 s it leaves on its own.
- The longer it was compressed, the farther and harder: from 8 blocks and 6 damage at 0.5 s, to 16 blocks (24 awakened) and 11.2 damage at 1.5 s. Damage times the chain's tier; reach +50 % at chain 9.
- The fist is out 0.2 s after the release and strikes the first enemy in sight along the line; the arm is back 0.3 s later.

## Spring Step { #spring-step }

![](../abilities/spring-step.png){ .ability-icon } *Active · Dodge*

A quick spring dodge of about four blocks: to the side the user is moving to, or backwards when they are not moving sideways.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s |
| Two steps | <span class="awk-v">two in a row within 3 s</span> |

</div>

- The push: 0.75 blocks a tick sideways or backwards, and a small lift.
- During a chain, in the air, it waits for the next bounce and leaves from it.
- **Awakened**: a first step has a cooldown of only 0.25 s; a second one within 3 s then starts the full 3 s cooldown.

## Spring Catch { #spring-catch }

![](../abilities/spring-catch.png){ .ability-icon } *Active · Grab · Two modes*

The user's spring arm shoots out. The **ability mode key** switches between its two modes, **Spring Catch** and **Spring Grapple**, which share one cooldown.

### Spring Catch (first mode)

The arm takes the enemy in its line, strikes it and pulls it before the user, stunned.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (6 s when it catches no one) |
| Damage | 4 |
| Range | 10 blocks (line) |
| Stun | 1.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (6 s when it catches no one) |
| Damage | <span class="awk-v">4 (+2)</span> |
| Range | 10 blocks (line) |
| Stun | 1.5 s |
| Targets | <span class="awk-v">two enemies</span> |

</div>

- The enemy in sight within 10 blocks (+50 % at chain 9) is struck for 4 times the chain's tier, brought right before the user (if there is room there), its motion stopped, and paralysed for 1.5 s.
- A body more than twice the user's size is struck and paralysed, but not moved.
- **Awakened**: it also takes a second enemy, the one nearest the first along the look.
- A catch that takes no one has half the cooldown.

### Spring Grapple (second mode) { #spring-grapple }

![](../abilities/spring-catch-grapple.png){ .ability-icon }

The arm takes hold of the block the user looks at and pulls them to it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (0.5 s with no block in reach) |
| Range | 20 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s (0.5 s with no block in reach) |
| Range | <span class="awk-v">28</span> blocks (line) |

</div>

- The pull: 1.2 blocks a tick, slowing at the end, for as long as the way needs (1 s at least). The user stops just short of the block, without bouncing off it, and takes no fall damage on the way.
- **Pressed again**, from 0.5 s on, the user lets go of the block and flies on, at the full cooldown.
- No block within reach: "Nothing to take hold of", nothing happens and the cooldown is only 0.5 s.
- The reach grows with the user's size.

## Spring Somersault { #spring-somersault }

![](../abilities/spring-somersault.png){ .ability-icon } *Active · Leap · Area*

The user leaps in an arc to where they are looking and lands in a shock that throws the enemies around up.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 10 |
| Range | 12 blocks (line) |
| Shock radius | 3 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">10 (+5)</span> |
| Range | 12 blocks (line) |
| Shock radius | <span class="awk-v">5</span> blocks |

</div>

- **The landing point**: the block the user looks at within 12 blocks, or else the ground under the point 12 blocks ahead. The leap takes 0.5 to 1 s in the air.
- **The shock** at the landing: every enemy within 3 blocks (5 awakened, +50 % at chain 9) takes 10 times the chain's tier and is thrown up.
- During a chain, in the air, it waits for the next bounce and leaves from it.
- The leap's length grows with the user's size.

## Spring Gatling { #spring-gatling }

![](../abilities/spring-gatling.png){ .ability-icon } *Active · Barrage*

For 2 seconds the user's spring arms hammer the enemy they look at from afar, again and again, holding it in place.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Duration | 2 s |
| Damage | 1.2 per blow |
| Blows | 12 |
| Range | 8 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Duration | 2 s |
| Damage | <span class="awk-v">1.2 (+0.6)</span> per blow |
| Blows | <span class="awk-v">18</span> |
| Range | <span class="awk-v">12</span> blocks (line) |

</div>

- The blows are spread evenly over the 2 seconds; each strikes the enemy in sight at that moment, so the user can turn to another target. Every blow lands (the target's short immunity after a hit does not stop them).
- Each blow deals 1.2 times the chain's tier (14.4 for the 12 blows before the tier; awakened, 18 blows of 1.2 (+0.6), 21.6 (+10.8) in all), with reach +50 % at chain 9.
- Each blow **holds the target in place**, unless the chain is at 6 or more: then each blow throws it back.
- **Pressed again**, from 0.5 s on, the arms come back at once, at the full cooldown.

## Spring Pinball { #spring-pinball }

![](../abilities/spring-pinball.png){ .ability-icon } *Active · Finisher*

The finisher: the user bounces round an enemy, then throws themselves into it with the whole bounce chain. The chain is spent.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s (0.5 s with no enemy in reach) |
| Damage per bounce of the chain | 2.4 |
| Range | 8 blocks (area) |
| Needs | a bounce chain of 5 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s (0.5 s with no enemy in reach) |
| Damage per bounce of the chain | <span class="awk-v">2.4 (+1.2)</span> |
| Range | 8 blocks (area) |
| Needs | a bounce chain of 5 |
| Targets | <span class="awk-v">ricochets between three enemies, up to 12 blocks away</span> |

</div>

- **Needs a chain of 5**: under it the slot is grey and the press says "Needs a bounce chain of 5". With no enemy in reach it says "No enemy in reach" and the cooldown is only 0.5 s; the chain is kept.
- **The target**: the enemy the user looks at within 8 blocks, or else the nearest one they can see.
- **The run**: the user hops three times round the target, a third of a turn each, every 0.2 s (only to spots the target can see, never behind a wall), then throws themselves into it.
- **The blow**: 2.4 damage for each bounce of the chain, counted as the user presses (the press itself adds 1). Chain 5 gives 14.4, a full chain of 10 gives 24, a full awakened chain of 15 gives 36 (+18). The chain's damage tiers do not add to it. The target is knocked back.
- **Splash**: the other enemies within 3 blocks of the target take half the blow.
- **Awakened**: the user ricochets between up to three enemies (the first, then up to two more within 12 blocks, the nearest to the first), three hops round each, and each one takes the whole blow (no splash then).
- A target more than 10 blocks away (14 awakened) or behind a block at the blow is missed.
- At the end the chain is **emptied** (the springs stay on: the next bounce starts again at 1).
- During a chain, in the air, it waits for the next bounce and leaves from it.

## Coil Guard { #coil-guard }

![](../abilities/coil-guard.png){ .ability-icon } *Active · Guard*

The user coils into a spring: the projectiles that reach them spring back at whoever threw them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Duration | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Duration | <span class="awk-v">2 s</span> |
| Techniques | <span class="awk-v">throws back the techniques' projectiles too</span> |

</div>

- Every projectile but the user's own and their allies' that comes within 1.5 blocks of the user's body (grown with their size), or strikes them, is sent back towards its thrower at the speed it came, and belongs to the user from then on. With no thrower to aim at, it goes straight back.
- Arrows, tridents and other ordinary projectiles. The projectiles of Devil Fruit and other techniques are thrown back only once awakened.
- Each projectile is thrown back once per guard.
- **Pressed again**, from 0.5 s on, the user uncoils, at the full cooldown.

## Spring Launcher { #spring-launcher }

![](../abilities/spring-launcher.png){ .ability-icon } *Active · Melee*

A spring uppercut that throws the enemy high in the air; the user springs up after it, to carry on in the air.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s (0.5 s when it finds nobody) |
| Damage | 6 |
| Reach | 3 blocks |
| Thrown up | about 5 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s (0.5 s when it finds nobody) |
| Damage | <span class="awk-v">6 (+3)</span> |
| Reach | 3 blocks |
| Thrown up | <span class="awk-v">about 8 blocks</span> |
| Targets | <span class="awk-v">two enemies</span> |

</div>

- It strikes the nearest enemy in front of the user within 3 blocks (+50 % at chain 9), two awakened, for 6 times the chain's tier, and throws it straight up.
- When it hits, the user springs up after it, a little short of it. When it finds nobody, the user stays where they are, the cooldown is only 0.5 s and the chain does not climb.

## Spring Death Hammer { #spring-death-hammer }

![](../abilities/spring-death-hammer.png){ .ability-icon } *Active · Charge · Armament Haki*

The user hardens and compresses their spring arm, then brings it down like a hammer: the blow breaks the target's guard and stuns it. **Unlocked once Armament Haki hardening is mastered.**

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s (0.5 s when it finds nobody) |
| Charge | 0.75 s |
| Damage | 18 |
| Reach | 3 blocks (line) |
| Haki cost | 60 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s (0.5 s when it finds nobody) |
| Charge | 0.75 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Reach | <span class="awk-v">5</span> blocks (line) |
| Haki cost | 60 |
| Shock | <span class="awk-v">a shock behind the target, half the blow</span> |

</div>

- After the 0.75 s cast, the enemy in sight within 3 blocks (5 awakened, +50 % at chain 9) takes 18 times the chain's tier.
- The blow is always **hardened**, Armament Haki on or not: it pierces 25 % of the target's protection, reaches a Logia, and knocks the target back.
- It **breaks the target's guard** (locked for 1 s) and **paralyses** it for 1 s.
- It costs **60 of the Haki gauge**, paid when the blow finds an enemy; it cannot be used without 60 to spend. A cast cut short costs nothing.
- **On nobody**: no Haki spent, only 0.5 s of cooldown, and the chain does not climb.
- **Awakened**: a shock 2 blocks behind the target strikes the other enemies there (2 blocks round) for half the blow.

<div class="awk-only" markdown>

## Spring Field { #spring-field }

![](../abilities/spring-field.png){ .ability-icon } *Active · Awakening · Area*

Awakened. The ground around the user turns to springs: everyone on it bounces, the user, their allies and their enemies alike. With Shift held, one lands.

| Stat | Value |
|---|---|
| Cooldown | 60 s |
| Duration | 20 s, or until pressed again |
| Radius (blocks) | 24 (48 at most for a big user) |
| Bounce height (blocks) | 3.5 |

- **The field**: a round of 24 blocks round where the user stood (grown with their size, 48 at most), from a third of the radius under that point to half the radius over it. Springs show on the tops of the blocks there, spreading from the middle to the edge in 1 s. The world's blocks are never changed.
- **Everyone on it bounces**: a body standing on the field's ground is thrown up about 3.5 blocks, again and again, and keeps the speed of its bounces. The user bounces on their own springs, so every bounce there adds to their chain; anyone else gets the field's own springs, which go off once they leave the field.
- **Shift held**: one lands and stays down. Riders, spectators and flying players are left alone.
- **No fall damage** inside the field, Shift held or not.
- **Pressed again**, from 0.5 s on, the field ends at once: its springs vanish and everyone on it lands. It also ends when the user dies, leaves the game, changes world or loses the fruit. Ended early or after its 20 s, it costs the full 60 s cooldown, from when it ends. It is never saved with the world.
- It unlocks once the fruit is awakened.

</div>

## NPCs with this fruit { #npcs }

A Bane Bane NPC in a fight runs in three phases, then starts again:

1. **Bounces**, 6 to 8 s: it bounces everywhere round its target (floors, walls, ceilings, 2.5 to 6 blocks from it), its chain climbing, and uses its leg techniques: Spring Hopper, Snipe, Step, Somersault, Pinball, and an awakened one its Spring Field. After its Spring Pinball, once 3 s of bounces went by, the bounces end early.
2. **Winded**, 1 s at least: no new launch, it lands at the next floor, puffing and panting, so the pause is seen coming.
3. **Pause**, 3 s: down, crouched, springs off (a fall does not bring them back) and still. It has no knockback resistance and cannot use Tekkai, Soru or Future Sight. It uses its arm techniques: Spring Death Knock, Gatling, Catch and its grapple, Coil Guard, Launcher and Death Hammer, stunning at most once a pause.

The phases run on the clock: no hit, stun or trap lengthens a pause or brings one. Out of a fight, all of this is off and every technique is allowed. An NPC uses Spring Death Hammer only if it has Armament hardening, and Spring Field only with an awakened fruit and its target within 14 blocks. After a Spring Launcher or a Spring Death Hammer on nobody, an NPC waits the whole cooldown. Players are never touched by these rules.
