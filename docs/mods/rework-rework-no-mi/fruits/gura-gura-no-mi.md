---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "whitebeard"
  - "edward newgate"
  - "newgate"
  - "gura"
  - "tremor"
  - "quake"
  - "earthquake"
  - "crack"
  - "aftershock"
  - "hakua"
  - "kaishin"
  - "gurash"
  - "jiware"
  - "gekishin"
  - "shingen"
  - "naginata"
  - "kabutowari"
  - "tenchi meido"
  - "shima yurashi"
  - "tenchi hokai"
  - "crater"
  - "guraBreaksNature"
  - "guraBreaksBuildings"
  - "awakening"
  - "awakened"
---

# Gura Gura no Mi

![](../fruit-icons/gura-gura-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Gura Gura no Mi (`mineminenomi:gura_gura_no_mi`) |
| **Abilities** | 11: 10 active, 1 passive, of which 1 unlocks once awakened |

Whitebeard's quakes, made again from scratch. The user's fist breaks the air or the ground, and **what it broke bursts again 1.5 s later** on whoever is still there. Foes are thrown, seized, driven into the ground, and the land itself does not come out whole.

The holes stay: a player's quakes leave craters and rifts **for good**, and trees and houses go with them. Two [server options](#broken-ground) decide that. Awakened, **[Tenchi Hokai](#tenchi-hokai)** cracks the sky over 24 blocks around, for 30 s, then brings it down.

Found in the base mod's **golden Devil Fruit box**, in place of the original. A player who ate the original gets this one: Gekishin, Shingen no Ichigeki, Kabutowari, Tenchi Meido and Shima Yurashi take the slots of the original's abilities of the same names. The original Gekishin was a shot and this one is a punch, so Hakua, the new shot, also goes into the first empty slot of whoever had it set.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **From afar**: [Hakua](#hakua) (a wave through every foe, or two great waves that close on a place) and [Gurash](#gurash) (the ground falls in where the user aims, or a rift runs ahead).
- **Up close**: [Gekishin](#gekishin), the great blow, stronger on a foe with more health; [Kabutowari](#kabutowari), a head driven into the ground; [Shingen no Ichigeki](#shingen-no-ichigeki), a quake in the next punch or on the blade.
- **All around**: [Tenchi Meido](#tenchi-meido) throws everybody up, or dives from the air; [Shima Yurashi](#shima-yurashi) tilts the place three times.
- **To defend**: [Kushin](#kushin), a pane of cracked air.
- **To move**: [Shindo Tobi](#shindo-tobi), a leap that breaks the ground where it lands.
- **Always on**: [Vibrating Body](#vibrating-body), against ice, wax, candy and holds.
- **Two modes, one slot** (the mode key switches): Hakua / Kaishin, Gurash / Jiware, Shingen no Ichigeki / Naginata Rasetsu.
- **Once awakened**: [Tenchi Hokai](#tenchi-hokai), and larger figures almost everywhere.
- **On nobody**, Gekishin and Kabutowari cost only [3 s](../index.md#miss).

## Rules the whole kit shares { #kit-rules }

- **The aftershock.** Hakua, Gurash, Jiware, Tenchi Meido and Shindo Tobi leave cracks that burst again **1.5 s** later, for **30 % of the blow**, on the foes still in them. It pushes nobody. When several burst within a second, a foe only takes the strongest.
- **Allies are shaken too.** They take no damage, but are thrown half as far as a foe. Nothing happens to an ally who crouches or is in the air, and none is thrown off an edge, into lava or, with a Devil Fruit, into water: they only hop in place. The fall that follows does not hurt them.
- **Logias are hit**: a quake always touches a Logia's body, with no need of Haki. Busoshoku Haki: Hardening makes only Gekishin and Kabutowari, the two blows struck with the fist itself, stronger.
- **The hand does not count.** A weapon in hand, or the user's own punch damage, adds nothing to the techniques.
- **The blow is the whole price.** A foe thrown into the hole a blow opens takes no more damage for falling into it.
- **Walls and floors**: a wall shelters from Hakua, Kaishin, Naginata Rasetsu and the burst of Shingen no Ichigeki. The quakes of the ground (Gurash, Jiware, Tenchi Meido, Shima Yurashi, Shindo Tobi) run under walls, but never reach another storey.
- **Cooldowns start when a technique is over.** A cast cut short costs a share of the cooldown.
- **Big bodies**: damage and the long ranges follow the square root of the user's size, three times a man's at most (`reachCeiling` and `damageCeiling` in `config/akumalib-server.toml`). Widths, radii and holes grow as fast as the user does, up to a limit: 8 blocks of radius for Gurash, Shingen no Ichigeki and Shindo Tobi, 16 for the dive of Tenchi Meido, 48 for Tenchi Meido, Shima Yurashi and Tenchi Hokai, 20 for a crater, 50 blocks of length and 12 of width for a rift.

### The broken ground { #broken-ground }

What a **player** breaks is gone for good, awakened or not, and drops nothing. Walls and roofs up to 8 blocks over the ground go with it, and trees fall whole.

- **Left whole**: containers, beds and the ground under them, seastone, and blocks no blast can break, such as obsidian.
- **Protected areas, claimed land and the base mod's griefing options are respected.** Where the ground may not break, the technique strikes just as hard and the hole is only drawn.
- **Striking the same place again widens the hole, and never makes it deeper** than one blow digs.
- **One can always walk out**: craters go down in steps of one block, and rifts have steps at both ends.
- **The user keeps the ground they stand on.**
- **Two server options**, in `config/inorework-server.toml`: `guraBreaksNature` (ground, rock, trees) and `guraBreaksBuildings` (everything somebody built). Each takes `KEEP` (gone for good, the default), `GIVE_BACK` (all comes back after 8 s) or `NONE` (nothing breaks, the holes are drawn).
- **An NPC's holes always close again**, whatever these options say: see [NPCs](#npcs-with-this-fruit).

## Hakua { #hakua }

![](../abilities/hakua.png){ .ability-icon } *Active · Projectile · two modes*

Two ways to break the air in one slot; the mode key switches between them (the icon and the name follow).

### Hakua { #hakua-wave }

![](../abilities/hakua.png){ .ability-icon } The default mode. The fist breaks the air. A wave leaves the crack, goes through every foe on its way and throws them back. A wall stops it, then breaks. Close to the ground, the wave digs a furrow behind it. The crack in front of the fist bursts again 1.5 s later.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.6 s |
| Damage | 22 |
| Aftershock | 6.6, 1.5 s later |
| Range | 20 blocks |
| Width | 3 blocks |
| Crack radius | 3 blocks |
| Knockback | 6 blocks |
| Furrow depth | 1 block |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.6 s |
| Damage | <span class="awk-v">22 (+11)</span> |
| Aftershock | <span class="awk-v">6.6 (+3.3)</span>, 1.5 s later |
| Range | <span class="awk-v">32 blocks</span> |
| Width | <span class="awk-v">5 blocks</span> |
| Crack radius | <span class="awk-v">6 blocks</span> |
| Knockback | <span class="awk-v">9 blocks</span> |
| Furrow depth | <span class="awk-v">2 blocks</span> |

</div>

- The wave strikes each foe once.
- The wall that stops it shelters whoever is behind it, then is broken about 2 blocks deep.
- Aimed at the ground, the wave stops there but the furrow goes on.

### Kaishin { #kaishin }

![](../abilities/kaishin.png){ .ability-icon } Both fists break the air. A line of foam marks two sides of the place the user aims at, and 1 s later two great waves rise there and close on each other. Run out by the open ends, or go over them. With no water within 16 blocks, the waves are of earth: they strike just the same.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Charge | 1.2 s |
| Damage | 14 for each wave, 28 for both |
| Waves | 2 |
| Range | 24 blocks |
| Wave height | 7 blocks |
| Between the waves | 20 blocks |
| Wave length | 12 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Charge | 1.2 s |
| Damage | 14 for each wave (the awakened bonus is counted), <span class="awk-v">42 for the three</span> |
| Waves | <span class="awk-v">3</span>: the third comes from the user's side |
| Range | 24 blocks |
| Wave height | <span class="awk-v">10 blocks</span> |
| Between the waves | <span class="awk-v">26 blocks</span> |
| Wave length | 12 blocks |

</div>

- The place is chosen 0.2 s after the press and follows nobody afterwards.
- The waves close in about a second. Each one strikes a foe once, and throws them about 3 blocks along and 3 blocks up.
- It leaves no aftershock and breaks no ground.

## Gurash { #gurash }

![](../abilities/gurash.png){ .ability-icon } *Active · Area · two modes*

Two ways to open the ground in one slot; the mode key switches between them (the icon and the name follow).

### Gurash { #gurash-collapse }

![](../abilities/gurash.png){ .ability-icon } The default mode. The ground cracks where the user aims, and **falls in 0.6 s later**: whoever still stands there is thrown up, then drops into the hole. The crater is wider than the circle that strikes, and stays. The cracks burst again 1.5 s after the fall.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s, then 0.6 s before the fall |
| Damage | 22 |
| Aftershock | 6.6, 1.5 s later |
| Range | 28 blocks |
| Radius | 4 blocks |
| Thrown up | 3 blocks |
| Crater radius | 7 blocks |
| Crater depth | 5 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s, then 0.6 s before the fall |
| Damage | <span class="awk-v">22 (+11)</span> |
| Aftershock | <span class="awk-v">6.6 (+3.3)</span>, 1.5 s later |
| Range | 28 blocks |
| Radius | <span class="awk-v">6 blocks</span> |
| Thrown up | 3 blocks |
| Crater radius | <span class="awk-v">14 blocks</span> |
| Crater depth | <span class="awk-v">8 blocks</span> |

</div>

- Only bodies standing on the ground are struck: a jump at the moment it falls in is enough.

### Jiware { #jiware }

![](../abilities/jiware.png){ .ability-icon } The fist splits the ground, and a rift runs ahead of the user: foes on its way are struck and fall in. It stays, and is longer than the stretch that strikes. Awakened, three rifts leave as a fan: the middle one is the great one, the two beside it are ordinary ones.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.8 s |
| Damage | 22 |
| Aftershock | 6.6, 1.5 s later |
| Strikes within | 20 blocks |
| Width of the strike | 2 blocks |
| Rifts | 1 |
| Rift length | 30 blocks |
| Rift width | 4 blocks |
| Rift depth | 5 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.8 s |
| Damage | <span class="awk-v">22 (+11)</span> |
| Aftershock | <span class="awk-v">6.6 (+3.3)</span>, 1.5 s later |
| Strikes within | <span class="awk-v">28 blocks</span> |
| Width of the strike | 2 blocks |
| Rifts | <span class="awk-v">3</span> |
| Rift length | <span class="awk-v">50 blocks</span> (30 for the side ones) |
| Rift width | <span class="awk-v">6 blocks</span> (4 for the side ones) |
| Rift depth | <span class="awk-v">8 blocks</span> (5 for the side ones) |

</div>

- A foe is struck once, even where the three rifts meet, and only while standing on the ground.
- The rift climbs hills and crosses holes: only an abyss ends it.
- Where the ground may not open, the foe stumbles instead: Slowness IV for 1 s.
- Allies fall in without damage.

## Gekishin { #gekishin }

![](../abilities/gekishin.png){ .ability-icon } *Active · Melee*

The great blow of the kit. The user draws an arm back, then strikes **one** foe with the whole quake. The more health the foe has, the more it takes: 24, plus 14 % of their max health. It ignores half of the armour and throws them far, and the ground and houses behind them are torn away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 0.8 s |
| Damage | 24, plus 14 % of the target's max health |
| At most | 75 % of the target's max health |
| At most, on a creature | 100 |
| Armor ignored | 50 % |
| Range | 4 blocks |
| Knockback | 10 blocks |
| Rift length | 30 blocks |
| Rift width | 3 blocks, widening to 7 |
| Rift depth | 4 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 0.8 s |
| Damage | <span class="awk-v">24 (+12)</span>, plus 14 % of the target's max health |
| At most | 75 % of the target's max health |
| At most, on a creature | <span class="awk-v">100 (+50)</span> |
| Armor ignored | 50 % |
| Range | <span class="awk-v">6 blocks</span> |
| Knockback | <span class="awk-v">13 blocks</span> |
| Rift length | <span class="awk-v">50 blocks</span> |
| Rift width | <span class="awk-v">4 blocks, widening to 12</span> |
| Rift depth | <span class="awk-v">6 blocks</span> |

</div>

- Before armour, it takes 15 from a foe of 20 max health (the 75 % limit), and 59 (71 awakened) from a foe of 250.
- The awakening makes the fist stronger, not the share of health.
- The creature limit does not apply to players, NPCs or the base mod's bosses.
- Busoshoku Haki: Hardening on: the blow is stronger.
- It strikes the foe the user looks at, or else the nearest one in front. The rift itself strikes nobody.

## Shingen no Ichigeki { #shingen-no-ichigeki }

![](../abilities/shingen-no-ichigeki.png){ .ability-icon } *Active · Melee · two modes*

A quake in the hand or on the blade, in one slot; the mode key switches between them (the icon and the name follow).

### Shingen no Ichigeki { #shingen }

![](../abilities/shingen-no-ichigeki.png){ .ability-icon } The default mode. A quake gathers round the fist and waits 5 s. The next **bare-handed punch** that lands sets it off: 0.3 s later it bursts on the target and every foe around, leaves them [Knocked Flat](../effects.md#knocked-flat) for 1 s, and digs a small crater. Awakened, one quake is good for three punches.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Charge | 0.3 s |
| Waits for the punch | 5 s |
| Damage | 18 |
| Bursts | 1 |
| Radius | 3 blocks |
| Knocked Flat | 1 s |
| Crater radius | 4 blocks |
| Crater depth | 2 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Charge | 0.3 s |
| Waits for the punch | 5 s, for the three |
| Damage | <span class="awk-v">18 (+9)</span> (3 bursts of 6, +3 each) |
| Bursts | <span class="awk-v">3</span>, one a punch |
| Radius | 3 blocks |
| Knocked Flat | 1 s, by the third burst only |
| Crater radius | <span class="awk-v">6 blocks</span>, by the third burst only |
| Crater depth | <span class="awk-v">3 blocks</span> |

</div>

- The punch itself deals its own damage on top.
- The main hand must be empty.
- **Press again to let the quake go**, from 0.5 s after it has gathered; the cooldown starts.
- A body more than twice the user's size takes the blow but is not knocked flat.

### Naginata Rasetsu { #naginata-rasetsu }

![](../abilities/naginata-rasetsu.png){ .ability-icon } With a **sword, an axe or a spear** in hand, the quake takes the blade. The user sweeps a great arc at everybody in front, then a low wave runs ahead of it: **jump over it**. The ground stays cut behind it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.6 s |
| Damage | 24 |
| Arc | 5 blocks |
| Range | 12 blocks (the wave) |
| Width | 4.4 blocks (the wave) |
| Knockback | 3 blocks |
| Cut width | 1 block |
| Cut depth | 2 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.6 s |
| Damage | <span class="awk-v">24 (+12)</span> |
| Arc | <span class="awk-v">8 blocks</span> |
| Range | <span class="awk-v">20 blocks</span> (the wave) |
| Width | <span class="awk-v">6.6 blocks</span> (the wave) |
| Knockback | 3 blocks |
| Cut width | <span class="awk-v">2 blocks</span> |
| Cut depth | <span class="awk-v">4 blocks</span> |

</div>

- A foe takes the arc or the wave, never both.
- The wave is 0.9 block high: feet higher than that, and it passes under.

## Kabutowari { #kabutowari }

![](../abilities/kabutowari.png){ .ability-icon } *Active · Grab*

The user seizes a foe by the head, the quake closes on it for about 1.5 s, then the head is driven into the ground, which gives way for good. The foe is left [Knocked Flat](../effects.md#knocked-flat). A foe **more than twice the user's size** cannot be held: the user leaps up to its head, from up to 8 blocks, and strikes it there for the same damage.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | 26 |
| Range | 3 blocks |
| Hold | 1.5 s |
| Leap to a big foe's head | within 8 blocks |
| Knocked Flat | up to 1 s |
| Crater radius | 6 blocks |
| Crater depth | 4 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Damage | <span class="awk-v">26 (+13)</span> |
| Range | 3 blocks |
| Hold | 1.5 s |
| Leap to a big foe's head | within 8 blocks |
| Knocked Flat | up to 1 s |
| Crater radius | <span class="awk-v">12 blocks</span> |
| Crater depth | <span class="awk-v">7 blocks</span> |
| Lifts other foes | <span class="awk-v">within 4 blocks</span> |

</div>

- **Holds have a limit.** One user's holds on the same foe, Knocked Flat included, add up to **2 s** at most on a player and **4 s** on a creature or an NPC, then **5 s of respite** during which they cannot be seized again. On a player, the time spent flat is therefore shorter.
- A foe who was already held a moment ago is driven down sooner.
- Awakened, the foes standing around are lifted off the ground, without damage.
- The leap to a head digs no crater and knocks nobody flat. The user takes no damage from the fall.
- Busoshoku Haki: Hardening on: the blow is stronger.

## Tenchi Meido { #tenchi-meido }

![](../abilities/tenchi-meido.png){ .ability-icon } *Active · Area*

Both fists strike the ground, and every foe standing around is thrown up. **Whoever is in the air feels nothing.** The cracks burst again 1.5 s later, and the ground stays broken in a ring around the user.

![](../abilities/tenchi-meido-dive.png){ .ability-icon } **In the air**, more than 1.5 blocks over the ground, the icon changes: the user dives straight down with no charge, strikes a smaller circle for the same damage, and leaves a deeper crater. The fall does not hurt them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.8 s (none for the dive) |
| Damage | 17 |
| Aftershock | 5.1, 1.5 s later |
| Radius | 14 blocks |
| Thrown up | 5 blocks |
| Crater radius | 8 blocks |
| Crater depth | 3 blocks |
| Dive: radius | 6 blocks |
| Dive: thrown up | 4 blocks |
| Dive: crater radius | 7 blocks |
| Dive: crater depth | 4 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.8 s (none for the dive) |
| Damage | <span class="awk-v">17 (+8.5)</span> |
| Aftershock | <span class="awk-v">5.1 (+2.55)</span>, 1.5 s later |
| Radius | <span class="awk-v">24 blocks</span> |
| Thrown up | <span class="awk-v">8 blocks</span> |
| Crater radius | <span class="awk-v">15 blocks</span> |
| Crater depth | <span class="awk-v">5 blocks</span> |
| Dive: radius | 6 blocks |
| Dive: thrown up | 4 blocks |
| Dive: crater radius | <span class="awk-v">14 blocks</span> |
| Dive: crater depth | <span class="awk-v">7 blocks</span> |

</div>

- The aftershock also spares whoever jumps at that moment.
- A dive that ends in water strikes nobody.

## Shima Yurashi { #shima-yurashi }

![](../abilities/shima-yurashi.png){ .ability-icon } *Active · Area*

The user takes hold of the air and tilts the whole place, **three times**, one second apart: every foe standing around slides and is hurt. A line of dust runs along the ground before each tilt. Whoever **jumps** then feels nothing, whoever **crouches** takes half. After the third, three rifts open around the user, and stay.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Charge | 2 s |
| Damage | 27 (3 tilts of 9) |
| Crouched | half the damage and half the slide |
| Radius | 20 blocks |
| Slide | 5 blocks a tilt |
| Rift length | 30 blocks |
| Rift width | 3 blocks |
| Rift depth | 4 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Charge | 2 s |
| Damage | <span class="awk-v">27 (+13.5)</span> (3 tilts of 9, +4.5 each) |
| Crouched | half the damage and half the slide |
| Radius | <span class="awk-v">24 blocks</span> |
| Slide | 5 blocks a tilt |
| Rift length | <span class="awk-v">50 blocks</span> |
| Rift width | <span class="awk-v">5 blocks</span> |
| Rift depth | <span class="awk-v">6 blocks</span> |
| Ground lifted | <span class="awk-v">up to 4 blocks high, on the user's left</span> |

</div>

- The warning comes 0.5 s before each tilt. A jump counts only after a short moment on the ground: holding the jump key down does not work. Whoever is flying is not touched.
- The user can walk while it lasts: the quake follows them.
- **Press again to let go early**, from 0.5 s after the first tilt: the whole cooldown starts, and the rifts do not open if the third tilt has not passed.
- The rifts strike nobody. They are seen coming 0.5 s before they open.
- Awakened, the first tilt really lifts the ground on the user's left, in steps, until the user lets go. The server option `guraRisingRadius` in `config/inorework-server.toml` sets how far from the user the ground may rise (48 by default, 0 for never).

## Kushin { #kushin }

![](../abilities/kushin.png){ .ability-icon } *Active · Guard*

The air in front of the user cracks into a pane. Projectiles break on it, and blows from the front are stopped whole. A foe who strikes it from close up is thrown back. It moves with the user and **does not cover their back**. The other techniques can be used behind it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.2 s |
| Duration | 1 s |
| Width | 4 blocks |
| Height | 3 blocks |
| Knockback | 6 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.2 s |
| Duration | <span class="awk-v">2 s</span> |
| Width | <span class="awk-v">8 blocks</span> |
| Height | <span class="awk-v">4 blocks</span> |
| Knockback | 6 blocks |
| Shards sent back | <span class="awk-v">4 (+2)</span> |

</div>

- Shots of allies go through.
- Awakened, the pane breaks by itself at the end and its shards fly at the last one who shot at it, within 48 blocks and with no wall between. Nobody shot: no shards.

## Shindo Tobi { #shindo-tobi }

![](../abilities/shindo-tobi.png){ .ability-icon } *Active · Dash*

The user strikes the ground under them and leaps where they look. Where they land, foes are shaken and hurt, the ground gives way for good, and the cracks burst again 1.5 s later. The fall does not hurt the user. Awakened, a far leap is made in two: halfway, the user strikes the air and leaps again, towards where they look at that moment.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.3 s |
| Damage | 17 |
| Aftershock | 5.1, 1.5 s later |
| Range | 14 blocks |
| Leaps | 1 |
| Radius | 3 blocks |
| Crater radius | 6 blocks |
| Crater depth | 3 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">17 (+8.5)</span> |
| Aftershock | <span class="awk-v">5.1 (+2.55)</span>, 1.5 s later |
| Range | <span class="awk-v">24 blocks</span>, in two leaps |
| Leaps | <span class="awk-v">2</span> |
| Radius | 3 blocks |
| Crater radius | <span class="awk-v">12 blocks</span> |
| Crater depth | <span class="awk-v">5 blocks</span> |

</div>

- Foes are thrown about 1.5 blocks away and 2 blocks up: whoever does not move is still in the cracks when they burst again.
- A leap that ends in water strikes nobody.
- Awakened, a leap of about half the range or less is made in one.

## Vibrating Body { #vibrating-body }

![](../abilities/vibrating-body.png){ .ability-icon } *Passive*

The user's body quakes, all the time. Ice, wax and candy do not set on it, and a foe's hold lasts half as long.

| Stat | Value |
|---|---|
| Cannot be | frozen, frostbitten, stuck in candy, locked in wax |
| Holds | half as long |
| A grab of the base mod | breaks after 1 s when the user is a player, 2 s when it is an NPC |

- The cold of the [Hie Hie no Mi](hie-hie-no-mi.md) does not take on the user either.
- It stops while the user's Devil Fruit power is cut (seastone, water, a net).

<div class="awk-only" markdown>

## Tenchi Hokai { #tenchi-hokai }

![](../abilities/tenchi-hokai.png){ .ability-icon } *Active · Area · Awakening*

Awakened. The user strikes the sky: it cracks from one edge to the other over the place, and stays so for 30 s. Under it the land breaks up by itself, and at the end **the whole sky falls**. The user fights on meanwhile, with the rest of the kit. Its figures are made for the awakened fruit: the awakening's x1.5 does not apply to them.

| Stat | Value |
|---|---|
| Cooldown | 90 s, once it is over |
| Charge | 2 s, standing still on the ground |
| Duration | 30 s |
| Radius | 24 blocks |
| The user's blows under it | +10 %, except Gekishin |
| Aftershocks under it | 2, of 15 % of the blow each |
| Hakua, Gurash and Jiware start | from where the user looks, within 32 blocks |
| Each shard of sky | 8, plus 3 % of the target's max health (20 at most on a creature) |
| Shard radius | 2.5 blocks |
| The sky's fall | 20, plus 20 % of the target's max health |
| The fall, at most | 75 % of the target's max health, and 100 on a creature |

**What happens under it**

| When | What |
|---|---|
| 8 s | Six slabs of ground rise, one a second, in steps up to 5 blocks high. They hurt nobody. |
| 16 s | Six rifts open, one every half second: 14 blocks long, 2 wide, 4 deep. They hurt nobody. Near a shore, the sea rises too, for the eye only. |
| 17 s | Every 3 s, a shard of sky falls on up to 5 foes, and 4 more fall anywhere. A shadow shows the place 0.75 s before: leave it. |
| 30 s | The sky falls, and strikes the ground about a second later. |

- **To survive the fall**, a foe must get out from under it, or stand right against a slab (within 1 block) at least as high as their head, **behind it or beside it**, never on top of it.
- **Press again to bring it down early.** It strikes **3 s** after the press, and nothing new happens under it until then. Right after the sky breaks, it falls at half its strength; this grows steadily, up to its whole strength at **14 s**.
- **The second aftershock** comes 1.2 s after the first.
- It stays where it was broken and does not follow the user.
- **What remains**: the slabs go back down, the rifts stay. `awakeningTerrain` in `config/akumalib-server.toml` changes that (`KEEP`, `GIVE_BACK` or `NONE`), or `awakeningTerrainFruits` for this fruit alone. It opens no second rift where one of an earlier Tenchi Hokai remains.
- **Two more options**, in `config/inorework-server.toml`: `guraSkyHeight`, how high the sky cracks (14 blocks by default, 8 to 64), and `guraRisingRadius`, how far from the user the ground may rise (48 by default, 0 for never). Under a roof, the sky cracks at the ceiling.
- If the user dies, leaves the world or has their power cut, the sky fades and strikes nobody.

</div>

## NPCs with this fruit

NPCs of the base mod who have this fruit come into contact and use one technique at a time. **They break nothing for good**: what they open closes again. One blow of theirs never takes more than **75 %** of a target's max health. They take the first of these that fits and is ready, in this order:

- **Awakened, Tenchi Hokai**: after at least 8 s of fight, on a foe within 24 blocks who is not running away, if they are under 60 % health, or face 2 foes or more, or have fought for 20 s. Never with another NPC's awakening within 64 blocks. They stand still for the whole cast. It ends, and strikes nobody, once no foe has been within 24 blocks of them for 3 s. Its rifts close.
- **4 foes or more within 18 blocks**: Shima Yurashi, or from a single foe once they are under half their health. They take 2.5 s to pull the first tilt instead of 2. **3 or more within 12 blocks**: Tenchi Meido. Neither if more allies than foes stand there.
- **Two foes 10 to 20 blocks apart**, both within 24 blocks: Kaishin, between the two.
- **A foe who is slowed or in the air**, within 4 blocks (6 awakened): Gekishin. They draw their arm for **1.5 s** instead of 0.8: step out of reach.
- **Within 3 blocks**: Kabutowari, then Naginata Rasetsu with a blade in hand, or Shingen no Ichigeki with an empty hand.
- **A foe on a height or across a hole**, 10 to 20 blocks away: Shindo Tobi.
- **A foe who runs away**, 6 to 18 blocks away: Jiware. **A foe who has stood still for a second**, 10 to 28 blocks away: Gurash. Otherwise, from 8 to 20 blocks: Hakua.

Besides:

- **Shot at**, between two techniques: Kushin.
- **Their holes are smaller and close**: Gurash's is 4 blocks of radius and 2 deep (6 and 3 awakened) for 8 s; Jiware's is 20 blocks long (28 awakened), 2 wide and 3 deep, for 4 s. Once awakened, Gekishin, Kabutowari and Naginata Rasetsu open the ground too, for 8 s. Their other techniques, Tenchi Hokai aside, open nothing.
- They never use the dive of Tenchi Meido, nor bring the sky down early.
