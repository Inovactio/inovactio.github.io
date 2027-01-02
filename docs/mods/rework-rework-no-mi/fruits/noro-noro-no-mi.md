---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "foxy"
  - "silver fox"
  - "foxy pirates"
  - "noro"
  - "slow"
  - "slow beam"
  - "slowness"
  - "noroma"
  - "photon"
  - "beam"
  - "beam sword"
  - "mashi mashi"
  - "double beam"
  - "kyubi rush"
  - "megaton"
  - "mirror"
  - "racket"
  - "face bombs"
  - "gunpowder"
  - "senju kannon"
  - "curtain"
  - "rakka"
  - "sekai"
  - "shackle"
  - "paramecia"
  - "awakening"
  - "awakened"
---

# Noro Noro no Mi

![](../fruit-icons/noro-noro-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Wooden box](../../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden |
| **Replaces** | the base mod's Noro Noro no Mi (`mineminenomi:noro_noro_no_mi`) |
| **Abilities** | 9: 9 active, 0 passive, of which 1 unlocks once awakened |

The slow beam of Foxy, the Silver Fox: photons that slow whatever they touch. A foe caught in them walks, strikes and uses techniques slowly, and the blows they take meanwhile do nothing at once. They wait, and land all together when the slowness ends.

The kit turns around that delay. The user slows a foe with a beam, piles up as many blows as they can, then lets time do the rest. The other techniques help the beams land (mirrors that turn them, a dome where they bounce, a mirror ball that shoots by itself), make arrows, fireballs and other shots crawl, or slow the user's own fall. Awakened, the fruit gives **Noroma Sekai**, a wide zone where space itself is slowed.

Found in the base mod's **wooden Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit. A player who ate the original fruit gets this one when they log in: Noro Noro Beam, Noro Noro Beam Sword and Kyubi Rush take the place of the original's abilities of the same names, in the same slots.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Slow a foe**: Noro Noro Beam (held, it becomes Mashi Mashi; its other mode is Double Noro Noro Beam), Senju Kannon Noro Noro Beam.
- **Pile up the blows**: Kyubi Rush and its other mode Megaton Kyubi Rush, or any other blow, the user's or an ally's.
- **Shackle a foe**: Noro Noro Beam Sword, on the legs, on the arms, then on the whole body.
- **Turn the beams**: Mirror Racket, Noro Marble.
- **Make shots crawl**: Noro Noro Beam, Noroma Curtain, Noro Marble; Mirror Racket then sends them back.
- **Lay a trap**: Noro Noro Foxy Face Bombs.
- **Fall safely**: Rakka Noroma.
- **Awakened**: Noroma Sekai, and floating mirrors with Mirror Racket.
- **Press again to stop**: Kyubi Rush, Noro Marble, Noroma Curtain, Rakka Noroma and Noroma Sekai end at a second press, and their whole cooldown starts then. A second press in the first 0.5 s is ignored.

## Noroma { #noroma }

[Noroma](../effects.md#noroma) is the slowness every beam of the fruit lays. The whole kit is built on it.

### Its levels { #noroma-levels }

| Level | Walking, jumping, swimming | Attack speed | Techniques: cooldowns, charges, durations |
|---|---|---|---|
| **I** | x0.5 | x0.5 | x0.75 |
| **II** | x0.25 | x0.25 | x0.5 |
| **III** | x0.1 | x0.1 | x0.25 |

- **A beam adds one level**, Mashi Mashi adds two.
- **A player goes up to level II.** Creatures, NPCs and bosses go up to level III. Only the Mashi Mashi of an awakened user takes a player to level III, and only if they were already slowed.
- The cooldowns of a slowed player's items (a shield, an ender pearl) run as slowly as they walk.
- Noroma multiplies with every other slowness, but a slowed body always keeps at least 5 % of its own pace.

### How long it lasts { #noroma-time }

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| On a player, an NPC or a boss of the base mod | 6 s, from 3 to 9 s with the gap in doriki |
| On a creature | 15 s |
| Rest afterwards | 4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| On a player, an NPC or a boss of the base mod | <span class="awk-v">9 s, from 4.5 to 13.5 s</span> with the gap in doriki |
| On a creature | 15 s |
| Rest afterwards | 4 s |

</div>

- **The first beam sets the time.** The next ones raise the level, but never add time.
- **Doriki**: against a player, an NPC or a boss, the time grows with how much more doriki the user has than the foe, as a share of the server's doriki limit (the base mod's *Doriki Limit* in `mineminenomi-server.toml`, 10,000 by default). With that limit, 5,000 doriki more than the foe make it half as long again, 5,000 less cut it in half. It never goes further either way.
- **Size**: on a body bigger than the user, the time is shorter in proportion, down to half. A smaller body is not slowed for longer.
- **Rest**: once a Noroma laid by a foe is over, the body takes no Noroma from anyone else for 4 s.

### The blows held back { #noroma-blows }

While a body is in Noroma, **every blow of a living attacker is held back**: it shows a purple flash, takes no health and pushes nobody. It does not matter who strikes: the user, an ally, an NPC or a creature. When the Noroma ends, all the blows land together as one, stronger than their sum, and their pushes with them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Blows held back, when they land | x1.25 |
| Most they can deal to a player | 30 % of their max health, or 15 if that is more |
| Most they can deal to anyone else | 60 % of their max health, or 30 if that is more |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Blows held back, when they land | <span class="awk-v">x1.5</span> |
| Most they can deal to a player | <span class="awk-v">45 %</span> of their max health, or <span class="awk-v">22</span> if that is more |
| Most they can deal to anyone else | <span class="awk-v">90 %</span> of their max health, or <span class="awk-v">45</span> if that is more |

</div>

- **At the limit, it lands at once**: as soon as the blows held back reach the most they can deal, the Noroma stops and they land.
- Each blow is counted as it would have hurt: after the foe's armor and protections. The joined blow then ignores armor, enchantments and shields.
- The joined blow is dealt by whoever slowed the foe, even if others struck.
- The pushes held back add up too: together they throw a body standing on the ground about 10 blocks at most.
- **A Logia dodges the joined blow**, unless whoever slowed them has Busoshoku Haki (Hardening or Imbuing) on when it lands.
- Harm that comes from no living attacker (a fall, lava) hurts at once, as usual.
- The awakened values count if the user's fruit was awakened when they slowed the foe.

### What frees from it { #noroma-end }

- Its time runs out, or the blows held back reach their limit. In both cases they land.
- **Milk and other cures do nothing.**
- Death ends it, and the blows held back are lost.
- The Noroma the user lays on themselves with [Rakka Noroma](#rakka-noroma) ends at a second press.

### What the user sees { #noroma-counters }

The user alone sees a ring over everything they slowed, which empties with the time left. Over a foe, it also shows the level and what the blows held back would deal now.

### Shots and other things { #slowed-things }

A beam slows things too: a foe's arrows, tridents, fireballs and technique shots, and also lit TNT, falling blocks, minecarts and boats, whoever they belong to.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Speed of a slowed thing | x0.05 |
| Duration | 15 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Speed of a slowed thing | x0.05 |
| Duration | <span class="awk-v">25 s</span> |

</div>

- **Then it goes on**, the same way and at its own speed. The fuse of TNT and the life of a shot are slowed as well.
- One can stand on a slowed shot at least 0.8 blocks wide.
- The user's own shots and those of allies are never slowed, nor is anything already stopped, such as an arrow stuck in a wall.
- Noroma Curtain, Noro Marble and Noroma Sekai slow only the shots of foes, not TNT, falling blocks, minecarts or boats.

## Noro Noro Beam { #noro-noro-beam }

![](../abilities/noro-noro-beam.png){ .ability-icon } *Active · Beam · ALT modes*

A quick tap: the user makes a fox with their hand and shoots a straight beam of photons. Every foe on its line gets one level of [Noroma](../effects.md#noroma), and every shot on it crawls. The beam itself deals no damage.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s |
| Range | 24 blocks |
| Width | 1 block |
| Charge | 0.25 s |
| Noroma | +1 level |
| Bounces off a block | 0 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s |
| Range | <span class="awk-v">36 blocks</span> |
| Width | 1 block |
| Charge | 0.25 s |
| Noroma | +1 level |
| Bounces off a block | <span class="awk-v">1</span> |

</div>

- The beam goes through bodies and slows each of them once. It passes through allies without slowing them.
- It goes through glass, ice and leaves, and stops at any other solid block. It does not go as far in water.
- **It can be turned back.** Whatever turns a shot back turns the beam: it then belongs to whoever turned it, flies its whole range again, and can slow the one who shot it.
- Awakened, it bounces once off a block and goes on with the range it has left.
- See [Noroma](#noroma) for the levels, the time and the blows held back.

### Mashi Mashi { #mashi-mashi }

**Hold the key for 1 s**: the photons gather on the hand, and a stronger beam leaves by itself. It lays two levels at once. Let go earlier, it is a plain Noro Noro Beam, with its plain cooldown.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Charge | 1 s |
| Range | 24 blocks |
| Noroma | +2 levels |
| Highest level on a player | II |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Charge | 1 s |
| Range | <span class="awk-v">36 blocks</span> |
| Noroma | +2 levels |
| Highest level on a player | <span class="awk-v">III</span> |

</div>

- A body that is not slowed yet goes straight to level II.
- Awakened, a player who was already slowed goes to level III. No other technique of the fruit does that.
- Everything else follows the rules of the plain beam.

### Double Noro Noro Beam (ALT) { #double-noro-noro-beam }

![](../abilities/double-noro-noro-beam.png){ .ability-icon } *Double Noro Noro Beam*

Two beams at once, one from each hand, in a V. Awakened, a third one leaves straight ahead between them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Range | 24 blocks |
| Charge | 0.25 s |
| Beams | 2 |
| Angle between the outer beams | 40° |
| Noroma | +1 level for each beam |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Range | <span class="awk-v">36 blocks</span> |
| Charge | 0.25 s |
| Beams | <span class="awk-v">3</span> |
| Angle between the outer beams | 40° |
| Noroma | +1 level for each beam |

</div>

- A foe close enough to be touched by two beams gets both levels.
- The mode is switched with the base mod's ability mode key (ALT), only while the ability is neither in use nor on cooldown. There is no Mashi Mashi in this mode.

## Noro Noro Beam Sword { #noro-noro-beam-sword }

![](../abilities/noro-noro-beam-sword.png){ .ability-icon } *Active · Weapon*

A wooden guard with a blade of photons that lashes like a whip. Press to take it out, press again to put it away. Each blow of the user shackles the half of the body it lands on.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | None |
| Damage | 6 |
| Range | 4.5 blocks |
| Shackle | 4 s |
| Bound | 1.5 s |
| Bound again after | 10 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | None |
| Damage | 6 |
| Range | <span class="awk-v">6 blocks</span> |
| Shackle | 4 s |
| Bound | <span class="awk-v">2.5 s</span> |
| Bound again after | 10 s |

</div>

- **A blow on the lower half** gives [Shackled Legs](../effects.md#shackled-legs): walking, jumping and swimming x0.5.
- **A blow on the upper half** gives [Shackled Arms](../effects.md#shackled-arms): attack speed x0.5, and the foe's techniques run at x0.75.
- **Both at once**: the shackles fall and the foe is bound. They can neither walk, jump nor strike. The same foe can be bound once every 10 s.
- The shackles are not a Noroma: they hold no blow back. Both can slow the same foe, and then they multiply.
- The sword goes to the main hand if it is empty, to the inventory otherwise. It has no time limit. It is gone if the user drops or loses it.
- It is a held weapon: neither its damage nor its reach grows with the user's size, and the awakening does not raise its damage.
- Busoshoku Haki: Imbuing strengthens it, as any sword.

## Kyubi Rush { #kyubi-rush }

![](../abilities/kyubi-rush.png){ .ability-icon } *Active · Punches · ALT modes*

A rain of quick, light fists right in front of the user. On a foe in [Noroma](../effects.md#noroma), every fist is held back, and they all land together at the end.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 1.5 per fist |
| Duration | 1.5 s |
| Hits | 9 |
| Total Damage | 13.5 |
| Held back on a slowed foe | 16.9 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | <span class="awk-v">1.5 (+0.75) per fist</span> |
| Duration | 1.5 s |
| Hits | <span class="awk-v">12</span> |
| Total Damage | <span class="awk-v">18 (+9)</span> |
| Held back on a slowed foe | <span class="awk-v">40.5</span> |

</div>

- The fists reach about 2 blocks in front of the user, and each one hits every foe there.
- "Held back" is what all the fists deal when they land together, before the [limit of the blows held back](#noroma-blows). On a player without armor and with 50 max health or less, one whole rush is enough to reach that limit.
- A foe who is not slowed takes the fists one by one, and is kept in place by them.
- With an empty main hand, the user's Punch Damage is added to each fist.
- Fists that meet nobody cost only [3 s](../index.md#miss), those of Megaton too.
- Busoshoku Haki: Hardening strengthens the fists and lets them hurt a Logia.
- Press again to stop sooner (not in the first 0.5 s): the whole cooldown starts. Starting another lasting technique, one that cannot be used alongside it, stops the rush too.

### Megaton Kyubi Rush (ALT) { #megaton-kyubi-rush }

![](../abilities/megaton-kyubi-rush.png){ .ability-icon } *Megaton Kyubi Rush*

A longer rain, with twice as many fists. The user marches on as they strike, and carries the foe along.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | 1.3 per fist |
| Duration | 2.5 s |
| Hits | 18 |
| Total Damage | 23.4 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | <span class="awk-v">1.3 (+0.65) per fist</span> |
| Duration | 2.5 s |
| Hits | <span class="awk-v">24</span> |
| Total Damage | <span class="awk-v">31.2 (+15.6)</span> |

</div>

- The user moves forward at about 2.4 blocks a second. In front of a slowed foe, they stand still and pound.
- On a slowed foe the fists are held back like those of Kyubi Rush: x1.25 when they land, x1.5 awakened, within the same limit.
- The reach, the Haki, the Punch Damage and the second press are those of Kyubi Rush.
- The mode is switched with the base mod's ability mode key (ALT), only while the ability is neither in use nor on cooldown.

## Mirror Racket { #mirror-racket }

![](../abilities/mirror-racket.png){ .ability-icon } *Active · Mirror*

A hand mirror of photons comes to the user's off hand. It turns the beams of the fruit, and sends slowed things flying. The user can use the rest of the kit meanwhile.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Duration | 12 s |
| Reach against a beam | 2.2 blocks |
| Reach of a swing | 3.5 blocks |
| Floating mirrors | 0 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Duration | 12 s |
| Reach against a beam | 2.2 blocks |
| Reach of a swing | 3.5 blocks |
| Floating mirrors | <span class="awk-v">2</span> |

</div>

- **Against a beam**: a Noro beam that reaches the mirror, a foe's or the user's own coming back, goes off where the user looks. It is now the user's.
- **A swing (attack key)** sends every slowed thing in front of the user off where they look, still slowed. A shot then becomes the user's, except a thrown weapon such as a trident, which keeps its owner. It works on the user's own crawling Face Bombs too.
- The mirror itself deals no damage. The cooldown starts once it is put away.
- Not awakened, a second press puts the mirror away at once.
- **Awakened, a press sets a floating mirror down** where the user aims, up to 12 blocks away. Each hand mirror can set two, and the press after that puts the hand mirror away.
- A floating mirror stays 20 s, even without the hand mirror. The user has two at most: a new one replaces the oldest. They vanish if the user dies, leaves, or loses the awakened fruit.
- Any Noro beam that passes within 1.2 blocks of a floating mirror becomes the user's and goes on, with its whole range, toward the nearest foe in sight within 16 blocks that it has not struck yet. With no such foe, it goes straight on.

## Noro Noro Foxy Face Bombs { #noro-noro-foxy-face-bombs }

![](../abilities/noro-noro-foxy-face-bombs.png){ .ability-icon } *Active · Bombs*

The user throws bombs with a fox face in a fan. Slowed as they leave the hands, they crawl for 4 s, then fly on and blow up.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | 4 per bomb |
| Bombs | 5 |
| Angle of the fan | 60° |
| Radius | 2 blocks |
| Charge | 0.5 s |
| Crawl | 4 s |
| Cost | 5 gunpowder |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | <span class="awk-v">4 (+2) per bomb</span> |
| Bombs | <span class="awk-v">9</span> |
| Angle of the fan | <span class="awk-v">105°</span> |
| Radius | 2 blocks |
| Charge | 0.5 s |
| Crawl | 4 s |
| Cost | 5 gunpowder |

</div>

- **They cost 5 gunpowder** from the inventory, awakened too, and nothing in creative. Without them the ability is greyed out ("Needs 5 gunpowder").
- They crawl at one block a second, then fly at 20 blocks a second and blow up on the first foe, or 0.4 s later. They go about 12 blocks in all.
- While they crawl, they pass through bodies without blowing up. A block sets them off at any time.
- A foe within reach of several bombs takes the damage of each one. On a foe in [Noroma](../effects.md#noroma) it is held back.
- The blasts break no block, and a wall protects from them.

## Noro Marble { #noro-marble }

![](../abilities/noro-marble.png){ .ability-icon } *Active · Zone · ALT modes*

The user raises a dome of photon mirrors around them. Their own beams bounce off its walls, and the shots of foes crawl inside.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Duration | 6 s |
| Radius | 6 blocks |
| Charge | 1 s |
| Bounces | 4 per beam |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Duration | 6 s |
| Radius | <span class="awk-v">10 blocks</span> |
| Charge | 1 s |
| Bounces | <span class="awk-v">6 per beam</span> |

</div>

- After each bounce, a beam gets its whole range back and can slow the same foes again: one more level of [Noroma](../effects.md#noroma) at each pass.
- The dome stays where it was raised. Everybody walks in and out freely.
- The user can use the rest of the kit meanwhile.
- Press again to stop sooner (not in the first 0.5 s): the whole cooldown starts.

### Senju Kannon Noro Noro Beam (ALT) { #senju-kannon-noro-noro-beam }

![](../abilities/senju-kannon-noro-noro-beam.png){ .ability-icon } *Senju Kannon Noro Noro Beam*

A mirror ball with a fox face rises over the user's head and follows them. Again and again, it shoots a beam at every foe in sight around it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Duration | 5 s |
| Range | 10 blocks |
| Charge | 1 s |
| A beam every | 1.5 s |
| Noroma | +1 level for each beam |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Duration | 5 s |
| Range | <span class="awk-v">16 blocks</span> |
| Charge | 1 s |
| A beam every | <span class="awk-v">1 s</span> |
| Noroma | +1 level for each beam |

</div>

- The first beams leave after the first interval, not at once.
- Both modes share one cooldown. The mode is switched with the base mod's ability mode key (ALT), only while the ability is neither in use nor on cooldown.
- The rest of the kit and the second press work as with Noro Marble.

## Noroma Curtain { #noroma-curtain }

![](../abilities/noroma-curtain.png){ .ability-icon } *Active · Defense*

The user spreads a curtain of photons 2 blocks in front of them. Every shot of a foe that goes through it crawls, then goes on.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Duration | 5 s |
| Width | 4 blocks |
| Height | 3 blocks |
| Shots slowed for | 15 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Duration | <span class="awk-v">8 s</span> |
| Width | <span class="awk-v">6 blocks</span> |
| Height | <span class="awk-v">4 blocks</span> |
| Shots slowed for | <span class="awk-v">25 s</span> |

</div>

- It slows the shots that cross it from either side. The shots of the user and of allies go through untouched.
- **A slowed shot is not gone**: it goes on the same way at its own speed once its time is up. Step out of its line, or send it back with [Mirror Racket](#mirror-racket).
- Bodies walk through it, and it slows none of them.
- It stays where it was laid. The user can use the rest of the kit meanwhile.
- Press again to stop sooner (not in the first 0.5 s): the whole cooldown starts.

## Rakka Noroma { #rakka-noroma }

![](../abilities/rakka-noroma.png){ .ability-icon } *Active · Movement*

In the air, the user shoots a beam at a mirror under their feet and slows themselves. They fall slowly and take no fall damage.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Duration | 4 s |
| Gravity | x0.25 |
| Noroma on the user | Level I |
| Allies slowed with them | None |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Duration | <span class="awk-v">6 s</span> |
| Gravity | x0.25 |
| Noroma on the user | Level I |
| Allies slowed with them | <span class="awk-v">Within 4 blocks</span> |

</div>

- **In the air only**: on the ground, in water or on a mount, nothing happens ("In the air only") and the next press waits 0.5 s.
- **It is a real [Noroma](../effects.md#noroma)**, and the user is not immune. They walk and strike at x0.5, their techniques run at x0.75, and the blows they take are held back. Those land at the end, x1.25 (x1.5 awakened), within the limit of a player, as one blow of the attacker who dealt the most.
- Landing does not end it. No fall damage is taken as long as it lasts, and a fall that goes on afterwards counts only from there.
- A foe's beam can still raise its level. If no foe did, there is no 4 s rest afterwards.
- If a foe had already slowed the user, only their fall is slowed: the foe's Noroma goes on as it was.
- Awakened, allies within 4 blocks get the same slow fall and their own Noroma I, with the blows they take held back.
- The user can use the rest of the kit meanwhile. Press again to stop sooner (not in the first 0.5 s): the blows held back land then, unless a foe raised the Noroma, which then goes on.

<div class="awk-only" markdown>

## Noroma Sekai { #noroma-sekai }

![](../abilities/noroma-sekai.png){ .ability-icon } *Active · Zone · Awakening*

The user covers the ground, walls and ceilings around them in photons: space itself is slowed. Every foe inside is caught in [Noroma](../effects.md#noroma), and every surface becomes a mirror for the user's beams.

| Stat | Value |
|---|---|
| Cooldown | 90 s |
| Duration | 15 s |
| Radius | 24 blocks |
| Charge | 1.5 s |
| Noroma | Level I at once, +1 level every 6 s |
| Bounces | 6 per beam |

- **A foe who stays inside stays slowed**: their Noroma does not run out, and rises to level II on a player, III on anyone else. Once they are out, it lasts 3 s more at least.
- A foe already slowed when the zone catches them gets one level more at once. One already at their highest level is not held: their Noroma runs out as usual, and the zone slows them again after their 4 s of rest.
- **The blows held back** land when they reach their limit, or once the foe is out and their Noroma ends. After that, the foe has their 4 s of rest even inside the zone, then is slowed again.
- **The shots of foes** crawl inside.
- **The user's beams** that meet a surface of the zone go on toward the nearest foe in sight inside it, up to 6 times, never toward a foe they already struck. With nobody left, the beam ends there.
- The zone deals no damage of its own. It stays where the user stood, and they can use the rest of the kit meanwhile.
- A bigger user covers more ground, up to 48 blocks of radius.
- Press again to end it (not in the first 0.5 s): the whole cooldown starts. It also ends if the user dies, changes world or loses the fruit.

</div>

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it:

- **Noro Noro Beam** from up to 24 blocks, on a target in sight who can still be slowed one level more and is not in their 4 s of rest. It uses the Double only when a second foe stands about 40° to the side of its target, within 16 blocks, and aims between the two. It never uses Mashi Mashi.
- **Kyubi Rush** within 3 blocks, only on a target in Noroma. It becomes Megaton Kyubi Rush once the target is at level II or more.
- **Noro Noro Beam Sword** when the target is within 5 blocks, put away once they are more than 10 blocks away. The NPC takes its own weapon back afterwards. Its first blow shackles the legs, the next one the arms, and the foe is bound.
- **Noro Noro Foxy Face Bombs** on a target 6 to 14 blocks away. An NPC needs no gunpowder.
- **Senju Kannon Noro Noro Beam** when at least 3 foes are within 10 blocks. It never raises the dome of Noro Marble.
- **Noroma Curtain** when its target holds a bow, a crossbow or a gun, or when the shot of a foe flies at it from less than 12 blocks.
- **Rakka Noroma** when it has fallen more than 6 blocks.
- It never uses Mirror Racket nor Noroma Sekai.
- An NPC caught in a Noroma strikes and uses its techniques slowly too.
