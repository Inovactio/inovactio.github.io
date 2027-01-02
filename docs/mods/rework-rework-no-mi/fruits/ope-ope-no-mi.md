---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "law"
  - "trafalgar"
  - "op-op"
  - "ope"
  - "room"
  - "surgeon"
  - "operation"
  - "stamina"
  - "heart"
  - "mes"
  - "shambles"
  - "gamma knife"
  - "cut apart"
  - "personality swap"
  - "kroom"
  - "rroom"
  - "awakening"
  - "awakened"
---

# Ope Ope no Mi

![](../fruit-icons/ope-ope-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Ope Ope no Mi (`mineminenomi:ope_ope_no_mi`) |
| **Abilities** | 17: 16 active, 1 passive, of which 4 unlock once awakened |

The Op-Op Fruit of Trafalgar Law: an operating table as large as a battlefield. The user opens a **ROOM**, a sphere that stays where it was opened, and everything they do happens inside it: they change places with what they look at, lift bodies and ground with a finger, cut people apart without a wound, take a heart out of a chest, swap two minds, heal a friend.

All of it is paid in **[stamina](#ope-stamina)**, a gauge of 100 that only this fruit has. An open ROOM drains it, every technique costs some of it, and at zero the ROOM closes and the user is left exhausted. A large ROOM costs more than a small one, and the more doriki the user has, the less all of it costs. Awakened, the ROOM leaves the user: it sticks to things far away (R-ROOM) or coats their blade (K-ROOM).

Found in the base mod's **golden Devil Fruit box**. The original was in the iron box: it is no longer found there, and this fruit takes its place in the golden one. A player who ate the original has this fruit instead, and the Room, Shambles, Takt, Injection Shot, Counter Shock, Mes and Gamma Knife they had set in their ability bar become the new ones. A heart taken with the original's Mes goes back to its owner.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **The table**: ROOM (hold the key for a larger one), and with a sword in hand, blows that ignore the distance inside it. Stamina pays for everything.
- **Moving things**: Shambles (change places with a body, an item, a shot, a boat or a block; or throw a pebble) and its Two Targets; Takt (lift a body or the ground, send a shot back, raise spikes).
- **With a blade in hand**: Amputate and Radio Knife, which cut bodies apart; Injection Shot, a rush; Sterben, the sword that saws by itself.
- **Bare-handed**: Counter Shock and Gamma Knife, which strike from within and ignore armour; Mes, which takes a heart.
- **To see, guard and heal**: Scan (every body through the walls, and a disarm), Curtain (a veil against shots), Operation (heals and cures).
- **Minds**: Jinkaku Ishoku Shujutsu swaps two minds.
- **The combo**: a body [Cut Apart](#cut-apart) is open. Its guard no longer stops Counter Shock nor Gamma Knife, and two of them can be put back wrongly, onto each other.
- **Once awakened**: R-ROOM (small ROOMs thrown far away) and its Silent mode, K-ROOM (the ROOM on the blade, and the giant blade), Shock Wille and Puncture Wille.

## Rules the whole kit shares { #kit-rules }

- **Inside the ROOM only.** Every technique needs the user to stand in their own ROOM ("You must stand in your ROOM"), except ROOM itself, R-ROOM, K-ROOM and the two Wille. While K-ROOM is on, Amputate, Radio Knife, Sterben and Injection Shot need no ROOM. In a small ROOM thrown with R-ROOM, the user operates from outside.
- **Too strong to be moved.** A boss, or a foe whose Haki is at least **1.5 times** the user's, cannot be moved: neither Shambles, Takt, Scan's disarm, Jinkaku Ishoku Shujutsu nor Puncture Wille's nail acts on them. The user's Haki counts as 20 at least. Trying Shambles, Takt or Jinkaku Ishoku Shujutsu on them costs **half the stamina and the whole cooldown**. Allies always let themselves be moved.
- **Holds have a limit.** Being Cut Apart, lifted by Takt or nailed are holds, and they add up: **2 s** in all on a player, **4 s** on a creature or an NPC, then **5 s of respite** during which this user cannot hold that body again. The respite also starts once the body has been free for 1 s, even if the count is not spent. A body more than **twice the user's size** is not held.
- **Heavy blows.** A blow that really takes **8 health points** or more from the user breaks what they are preparing. A technique cut short costs a share of its cooldown.
- **A press that finds nothing** (nobody in reach, a target that is refused) costs no stamina and 0.5 s of cooldown, unless the ability says otherwise below. Close blows cost [3 s](../index.md#miss).
- **Cooldowns start when a technique is over.** Where a second press ends a technique, it counts only from 0.5 s after the start.
- **Logia users.** Cut Apart, Mes, Counter Shock, Gamma Knife and both Wille reach a Logia only while the user's Armament Haki is on (imbuing or hardening).
- **Big bodies**: reach and damage follow the square root of the user's size (a body four times a man's reaches twice as far and hits twice as hard), three times a man's at most: `reachCeiling` and `damageCeiling` in `akumalib-server.toml`. A bigger user's ROOM is larger too, for the same stamina.
- **A power cut ends it all.** Deep water, sea-prism stone or anything else that cuts the user's Devil Fruit power closes their ROOMs and frees whoever they hold.

## ROOM { #room }

![](../abilities/room.png){ .ability-icon } *Active · Area · Hold*

**Hold the key**: a sphere grows under the user's palm, and opens around them when they let go. The longer the key is held, the larger the ROOM. It stays where it was opened: the user may walk about in it, and anyone may walk in or out. Press again to close it. Whoever is inside sees [Inside a ROOM](../effects.md#inside-a-room).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, once it is closed |
| Radius | 12 to 36 blocks, by how long the key is held |
| Charge | 0.4 s at least, 2 s for the largest (it then opens by itself) |
| Duration | as long as the stamina lasts |
| Stamina | 1 a second at 12 blocks of radius, 2 a second from 24 blocks on |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, once it is closed |
| Radius | 12 to <span class="awk-v">48 blocks</span>, by how long the key is held |
| Charge | 0.4 s at least, 2 s for the largest (it then opens by itself) |
| Duration | as long as the stamina lasts |
| Stamina | 1 a second at 12 blocks of radius, 2 a second from 24 blocks on |

</div>

- **What holding does**: the ROOM starts at 12 blocks after 0.4 s, then grows by 15 blocks a second (22.5 awakened) until 2 s. It passes 24 blocks after 1.2 s (about 0.9 s awakened).
- **Size and price**: the drain is the radius divided by 12, 2 a second at most. Past 24 blocks a larger ROOM costs no more.
- **Doriki changes the price, never the size**: the drain is halved at 5,000 doriki and divided by 3 from 10,000 (0.33 to 0.67 a second).
- **Under 20 stamina** the ROOM pales and crackles, and everyone sees it.
- **At zero stamina** the user has **1 s** to press again. If they do, the ROOM holds **on their life**: 1 health point for 2 stamina, never under 20 % of their max health. If they do not, or if they are already at 20 % of their health or less, it closes and they are [Exhausted](../effects.md#exhausted) for 4 s.
- **After a ROOM held on life**, the user is Exhausted for 8 s (6 s awakened) however it closes.
- It cannot be opened while Exhausted, nor with less than 1 stamina.
- A heavy blow (8 health points or more) while the sphere grows: it is lost.
- It closes if the user goes more than 72 blocks from its centre, dies, changes world, loses the fruit or has their power cut.
- One ROOM at a time.

### The sword without distance { #distant-sword }

Inside the ROOM, distance does not count for a sword. A plain swing with a **sword** in hand and the attack bar full (90 % at least) that meets nobody at arm's reach strikes the first foe in sight, up to the ROOM's wall. Blocks stop the sight.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage | a third of the weapon's blow |
| Range | to the ROOM's wall |
| Stamina | 2 a blow |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage | <span class="awk-v">half of the weapon's blow</span> |
| Range | to the ROOM's wall |
| Stamina | 2 a blow |

</div>

- It is a plain blow of the weapon, with its enchantments: armour and guards count, and the awakened damage does not apply.
- With [K-ROOM](#k-room) on, the blow is whole and free, 8 blocks long, and goes through blocks.

## Shambles { #shambles }

![](../abilities/shambles.png){ .ability-icon } *Active · Movement · ALT modes*

Two modes, switched with the base mod's ability mode key (ALT).

### Shambles { #shambles-swap }

Press: the user changes places with what they look at in their ROOM. It may be a foe or a friend, an item on the ground, a shot in flight, an empty boat or minecart, or a block. With neither a body, a thing nor a block on the look, they throw a **pebble**, and press again within 3 s to take its place.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 4 s |
| Range | to the ROOM's wall, blocks stop the sight |
| Pebble | 24 blocks, never past the ROOM's wall |
| Charge | 0.2 s |
| Off-beat window | 0.3 s after the press |
| Off-beat cooldown | 10 s |
| Stamina | 5 (off-beat: 10 in all) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">2.5 s</span> |
| Range | to the ROOM's wall, blocks stop the sight |
| Pebble | <span class="awk-v">48 blocks</span>, never past the ROOM's wall |
| Charge | 0.2 s |
| Off-beat window | <span class="awk-v">0.5 s</span> after the press |
| Off-beat cooldown | 10 s |
| Stamina | 5 (off-beat: 10 in all) |

</div>

- **Off-beat**: struck within the window by a living attacker who stands in one of the user's ROOMs, the user does not take the blow: the two change places. A shot swapped this way hits its own shooter. It does nothing against explosions, the void or commands, nor when the swap is refused: the user then takes the blow. Players only.
- **A shot** swapped becomes the user's. Thrown weapons and ender pearls stay their thrower's.
- **A block** goes where the user stood. Refused: blocks that hold things, unbreakable blocks, liquids, halves of doors and beds, protected blocks, and those that could not stand there. Players only.
- **The pebble** hurts nobody. Its price is paid at the throw, the second press is free.
- **The same body** cannot be swapped again for 3 s ("It was swapped a moment ago").
- **Arrivals are safe**: only where the body fits (looked for within 2 blocks), over ground, out of lava and fire. Never across the edge of a protected area, a prison, a challenge or the world. A fall starts again from the arrival.
- On a boss or a foe with too much Haki: half the stamina, the whole cooldown.
- Creative players and armour stands are never moved.
- It also reaches what a small ROOM of [R-ROOM](#r-room) holds.

### Shambles: Two Targets { #shambles-two-targets }

![](../abilities/shambles-two-targets.png){ .ability-icon } The first press marks a target, the second swaps it with another: two foes, a friend and a pebble, a shot that leaves from elsewhere and is now the user's.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Range | to the ROOM's wall, blocks stop the sight |
| Charge | 0.2 s |
| Mark | 3 s |
| Badly Put Back | 3 s |
| Stamina | 8, at the second press |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">4 s</span> |
| Range | to the ROOM's wall, blocks stop the sight |
| Charge | 0.2 s |
| Mark | 3 s |
| Badly Put Back | <span class="awk-v">4 s</span> |
| Stamina | 8, at the second press |

</div>

- A mark left unused costs only 0.5 s of cooldown.
- The two targets may be in two different ROOMs of the user.
- **Badly Put Back**: used on two bodies the user has [Cut Apart](../effects.md#cut-apart), it puts them back wrongly, onto each other: both are [Badly Put Back](../effects.md#badly-put-back). They are whole again and can act, but they cannot go more than **2 blocks** apart, and a blow on one gives **half** of what it took to the other, 15 health points at most in all. It ends with its time, a blow with Armament Haki struck by one of them, an [Operation](#operation), or a death. Neither can then be Cut Apart for 5 s.
- Two bodies are not joined when one is a boss, has too much Haki, or is more than twice the size of the other.

## Takt { #takt }

![](../abilities/takt.png){ .ability-icon } *Active · Grab · ALT modes*

Two modes, switched with the ALT key.

### Takt { #takt-lift }

**Press**: what the user points at in their ROOM rises, stays up and follows their finger. **Press again**: it is thrown where they look. Meanwhile the user can neither strike, use an item nor use another ability.

- **A body** is caught and carried, then thrown. It takes its damage as it lands, and no fall damage. Not thrown in time, it falls unhurt.
- **How long a body is held** depends on the doriki of both: 3 s between equals, 6 s for a user with twice as much, 1.5 s with half as much; never under 1 s, nor over 6 s on a player and 8 s on anything else. A creature without doriki counts for 40 times its health, 800 at least.
- **The ground** (earth, sand, stone) comes up in a mass, wider the longer the key is held (2.5 s for the whole of it); an outline shows what will be taken. It shatters where it lands, on everyone around. A wall or a floor protects from it. The ground comes back under the user's steps, so that they never fall in their own hole.
- **A shot** of a foe that flies near, or that the user points at, stops and goes back at its shooter 0.35 s later.
- **Tap** the ground under a foe: spikes of stone rise and throw them up.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage, body thrown | 10 as it lands |
| Damage, mass of ground | 15 to 30, with its width |
| Width of the mass | 11 to 25 blocks |
| Burst | 1.5 blocks past the mass, all around |
| Damage, spikes | 12 to foes within 1.8 blocks |
| Shots stopped | within 4.5 blocks before the user |
| Hold | 1 to 6 s on a player, up to 8 s on anything else; the ground 8 s |
| Bodies lifted | 1 |
| Charge | 0.3 s |
| Stamina | 8 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage, body thrown | <span class="awk-v">10 (+5)</span> as it lands |
| Damage, mass of ground | <span class="awk-v">15 (+7.5) to 30 (+15)</span>, with its width |
| Width of the mass | <span class="awk-v">15 to 35 blocks</span> |
| Burst | 1.5 blocks past the mass, all around |
| Damage, spikes | <span class="awk-v">12 (+6)</span> to foes within 1.8 blocks |
| Shots stopped | within 4.5 blocks before the user |
| Hold | 1 to 6 s on a player, up to 8 s on anything else; the ground 8 s |
| Bodies lifted | <span class="awk-v">2</span> (a second foe within 6 blocks of the first) |
| Charge | 0.3 s |
| Stamina | 8 |

</div>

- A blow that takes 8 health points or more from the user makes them drop what they hold.
- **Haki**: a body with Armament Haki frees itself by striking, unless the user's own Armament is on and their Haki is the stronger.
- A body thrown stops at the ROOM's wall. Over lava or the void it is put back where it stood.
- A body more than twice the user's size is not lifted: it is slowed by half ([Cut Apart](../effects.md#cut-apart)).
- On a boss or a foe with too much Haki: half the stamina, the whole cooldown. The spikes hurt bosses but do not throw them.
- A body in its respite is refused ("You held it a moment ago"): no stamina, 0.5 s.
- The hole closes again after 5 s, and a mass that is dropped goes back at once. No ground is torn in a protected area.
- It also works in a small ROOM of [R-ROOM](#r-room).

### Sterben { #sterben }

![](../abilities/sterben.png){ .ability-icon } With a blade in hand: the sword flies off alone, a saw, out to 16 blocks and back, and cuts each way. Press again to call it back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s, once the blade is back |
| Damage | 7.5 each way, 15 a foe |
| Hits | 2 |
| Range | 16 blocks |
| Duration | 1.9 s |
| Charge | 0.3 s |
| Stamina | 10 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s, once the blade is back |
| Damage | <span class="awk-v">7.5 (+3.75)</span> each way, <span class="awk-v">30 (+15)</span> a foe |
| Hits | <span class="awk-v">4</span> |
| Range | 16 blocks |
| Duration | <span class="awk-v">3.8 s</span> |
| Charge | 0.3 s |
| Stamina | 10 |

</div>

- The user's **hands are empty** meanwhile: no blow, no item ("Your blade has not come back yet").
- Blocks and the ROOM's wall stop the blade. The sword's own damage adds nothing.
- A heavy blow on the user does not stop it.
- With [K-ROOM](#k-room) on, it needs no ROOM. It cannot be used in a small ROOM of R-ROOM.

## Amputate { #amputate }

![](../abilities/amputate.png){ .ability-icon } *Active · Slash · ALT modes*

Two modes, switched with the ALT key. Both need a blade in hand.

### Amputate { #amputate-cut }

Press: one flat cut 5 blocks wide, all the way to the ROOM's wall. The bodies in its way are [Cut Apart](../effects.md#cut-apart), **without a wound**, and the shots of foes are sliced.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | none |
| Range | to the ROOM's wall |
| Width | 5 blocks |
| Bodies at most | 5 |
| Cut Apart | 2 s on a player, 4 s on a creature or an NPC |
| Charge | 0.3 s |
| Stamina | 5 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | none |
| Range | to the ROOM's wall |
| Width | 5 blocks |
| Bodies at most | <span class="awk-v">8</span> |
| Cut Apart | 2 s on a player, 4 s on a creature or an NPC |
| Charge | 0.3 s |
| Stamina | 5 |

</div>

- A cut that meets nobody still costs its stamina and its cooldown.
- With [K-ROOM](#k-room) on it needs no ROOM: it is then 8 blocks long and goes through walls.
- It also works in a small ROOM of [R-ROOM](#r-room).

### Radio Knife { #radio-knife }

![](../abilities/radio-knife.png){ .ability-icon } A single body is Cut Apart and shocked. Nobody puts themselves back after it, not even with the Bara Bara no Mi.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 12 |
| Range | 18 blocks |
| Cut Apart | 2 s on a player, 4 s on a creature or an NPC |
| Charge | 0.5 s |
| Stamina | 10 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">12 (+6)</span> |
| Range | <span class="awk-v">30 blocks</span> |
| Cut Apart | 2 s on a player, 4 s on a creature or an NPC |
| Charge | 0.5 s |
| Stamina | 10 |

</div>

- Nobody there: no stamina, [3 s](../index.md#miss).
- In a small ROOM of R-ROOM, the range above does not apply.

### Cut Apart { #cut-apart }

The height of the crosshair on the body decides what comes off:

- **Through the low half, no legs**: the body crawls at 30 % of its speed and cannot jump. It still strikes and uses its techniques.
- **Through the high half, no arms**: the body walks, but it neither strikes nor uses items, and keeps only the techniques of its fruit, its Haki and its passives.
- **Either way it is open**: the blows from within (Counter Shock, Gamma Knife, both Wille) ignore its guard, and [Mes](#mes) works even if it guards.
- It lasts **2 s** on a player and **4 s** on a creature or an NPC, then the body has 5 s of respite. [Operation](#operation) puts it back at once, and so does the end of the user's power.
- **Haki**: a body with hardening on is not cut, unless the user's own Armament is on and their Haki is the stronger. A Logia is cut only while the user's Armament is on.
- **Size**: a body more than twice the user's size is only slowed, by half.
- A user of the Bara Bara no Mi puts themselves back at once, except after Radio Knife.

## Scan { #scan }

![](../abilities/scan.png){ .ability-icon } *Active · Sight · Disarm*

Press: a sheet of light sweeps the ROOM. Through the walls, the user alone sees every body in it, invisible ones too, with what each holds and its health. **Press again** at one of them: what it held in its main hand falls at its feet. Press again at nobody: the Scan ends.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s, once it is over |
| Duration | 10 s |
| Disarms | 1 a Scan |
| Range | every ROOM of the user, small ones too |
| Charge | 0.5 s |
| Stamina | 6 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s, once it is over |
| Duration | <span class="awk-v">20 s</span> |
| Disarms | 1 a Scan |
| Range | every ROOM of the user, small ones too |
| Charge | 0.5 s |
| Stamina | 6 |

</div>

- **A player disarmed** is the only one who can pick the item up, after 2 s. **An NPC** has it back in hand after 4 s.
- No disarm on a boss, a foe with too much Haki, an ally or empty hands.

## Mes { #mes }

![](../abilities/mes.png){ .ability-icon } *Active · Hold*

**Hold the key**, empty-handed, against a body: with a hand in its chest until the end, the user takes its **heart**, an item in their hand. The owner is told who has it, and is [Heartless](../effects.md#heartless) until it is back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 35 s (15 s if it fails) |
| Range | 3 blocks |
| Hold | 3 s |
| Stamina | 12, paid at the start |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 35 s (15 s if it fails) |
| Range | 3 blocks |
| Hold | <span class="awk-v">2.5 s</span> |
| Stamina | 12, paid at the start |

</div>

- The user walks at 40 % of their speed meanwhile.
- **It fails if** the target moves more than 1 block, guards (unless it is [Cut Apart](../effects.md#cut-apart)), or strikes the user; if any blow takes 8 health points or more from the user; if the key is let go; or if either leaves the ROOM.
- **No heart to take**: the undead, users of the Yomi Yomi no Mi, clones, and whoever has already lost theirs. A user of the Wara Wara no Mi with a straw doll on them is guarded by it. No stamina is paid, 0.5 s.
- A Logia's heart can only be taken while the user's Armament Haki is on.

### The heart { #heart }

The item bears its owner's name ("... 's Heart"), and whoever holds it may use it.

| Stat | Value |
|---|---|
| Damage, squeezed | 5, that nothing reduces or avoids |
| Range | wherever the owner is, in any world, if that place is loaded |
| Cooldown | 2 s for each heart |

- **Use it** to squeeze it: the owner takes the damage, with Slowness II and Nausea II for 2 s. If the owner is away, nothing happens.
- **Destroyed** (burnt, blown up, fallen in the void), it **kills its owner**. A totem in hand is lost with them.
- **Where the owner cannot be harmed** (a protected area, a player with PvP off), squeezing does nothing, and a heart destroyed goes back to them.
- **To get it back**: the owner takes the item and uses it, or kills the bearer, who **always drops it**, even where inventories are kept.
- A heart lost any other way (forgotten on the ground until it vanishes, cleared) goes back to its owner. The owner's death ends the theft too.
- The theft outlives a restart of the server.

## Counter Shock { #counter-shock }

![](../abilities/counter-shock.png){ .ability-icon } *Active · Melee*

Press: both hands on a body, and a shock from within. No armour stops it. The foe is dazed, thrown back, and loses what they were charging.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 18 |
| Range | 3 blocks |
| Armor ignored | 100 % |
| Stun | 0.5 s |
| Knockback | 4 blocks |
| Bodies struck | 1 |
| Charge | 0.15 s |
| Stamina | 5 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">18 (+9)</span> |
| Range | 3 blocks |
| Armor ignored | 100 % |
| Stun | 0.5 s |
| Knockback | 4 blocks |
| Bodies struck | <span class="awk-v">2</span>: the shock leaps to another within 4 blocks |
| Charge | 0.15 s |
| Stamina | 5 |

</div>

- The guard of a body [Cut Apart](../effects.md#cut-apart) does not stop it.
- The technique it interrupts waits 2 s before it can be used again.
- Nobody in reach: no stamina, [3 s](../index.md#miss).

## Injection Shot { #injection-shot }

![](../abilities/injection-shot.png){ .ability-icon } *Active · Dash*

With a blade in hand, press: the user takes aim, then rushes straight ahead. Every body on the way is struck and thrown 5 blocks back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 22 |
| Range | 8 blocks |
| Knockback | 5 blocks |
| Charge | 0.6 s |
| Stamina | 8 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">22 (+11)</span> |
| Range | <span class="awk-v">12 blocks</span> |
| Knockback | 5 blocks |
| Charge | 0.6 s |
| Stamina | 8 |

</div>

- **A raised guard turns it aside**, unless [K-ROOM](#k-room) is on.
- A wall stops the rush.
- It costs its stamina and its cooldown even if it meets nobody.
- With K-ROOM on it needs no ROOM.

## Gamma Knife { #gamma-knife }

![](../abilities/gamma-knife.png){ .ability-icon } *Active · Melee*

Empty-handed, press: a green blade forms in the user's hand and stays 4 s. **Press again, or strike a body**, to drive it in. It burns from within: no armour stops it, and the bigger the foe's life, the deeper it goes.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s (15 s if it was never used) |
| Damage | 25, plus 4 % of the foe's max health |
| Damage at most | 35 on a player, 55 on a creature or an NPC |
| Range | 3 blocks |
| Armor ignored | 100 % |
| Charge | 0.6 s |
| Duration | 4 s |
| Stamina | 18 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s (15 s if it was never used) |
| Damage | <span class="awk-v">25 (+12.5)</span>, plus <span class="awk-v">4 % (+2 %)</span> of the foe's max health |
| Damage at most | <span class="awk-v">35 (+17.5)</span> on a player, <span class="awk-v">55 (+27.5)</span> on a creature or an NPC |
| Range | 3 blocks |
| Armor ignored | 100 % |
| Charge | <span class="awk-v">0.3 s</span> |
| Duration | 4 s |
| Stamina | 18 |

</div>

- The guard of a body [Cut Apart](../effects.md#cut-apart) does not stop it.
- Pressed again with nobody in reach, it is spent: the whole 30 s.
- The user keeps their other techniques while the blade is out.
- An item in the hand, or the ROOM closing, puts it out.

## Curtain { #curtain }

![](../abilities/curtain.png){ .ability-icon } *Active · Guard*

Press: a veil hangs just before the user and turns with their head. The shots of foes stop on it, for the user and for whoever stands behind. Press again to let it go.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s, once it is over |
| Duration | 1.5 s |
| Blows from the front | -50 % |
| Width | 3 blocks, 2.9 high |
| Charge | 0.15 s |
| Stamina | 5 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s, once it is over |
| Duration | <span class="awk-v">2.5 s</span> |
| Blows from the front | -50 % |
| Width | 3 blocks, 2.9 high |
| Charge | 0.15 s |
| Stamina | 5 |

</div>

- The user's back is bare.

## Operation { #operation }

![](../abilities/operation.png){ .ability-icon } *Active · Heal*

Press: on one knee over a friend, or over themselves, the user operates. At the end the patient gets health back and is cured.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Heals a friend | 15 (20 if the user is a Doctor) |
| Heals the user | 10 |
| Range | 3 blocks |
| Charge | 2 s |
| Stamina | 20, paid only at the end |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Heals a friend | <span class="awk-v">25</span> |
| Heals the user | 10 |
| Range | 3 blocks |
| Charge | <span class="awk-v">1.2 s</span> |
| Stamina | 20, paid only at the end |

</div>

- **Who**: the friend the user looks at; else the user, if hurt; else the nearest hurt friend. If nobody needs it, it is refused.
- **Cures**: Poison, Wither, Blindness, Nausea, Hunger and Weakness, and the base mod's Hunger, Bleeding, Doku Poison, Mummy, Ice Oni, Ice Oni Frostbite, Frostbite, Tokudai Candle Poison and Dehydration.
- It puts back a body [Cut Apart](../effects.md#cut-apart) or [Badly Put Back](../effects.md#badly-put-back).
- **Any blow** from an attacker interrupts it. The user moves at 30 % of their speed meanwhile.

## Jinkaku Ishoku Shujutsu { #jinkaku-ishoku-shujutsu }

![](../abilities/jinkaku-ishoku-shujutsu.png){ .ability-icon } *Active · Two presses*

The transplant of minds. The first press takes hold of a mind in the ROOM, the second swaps it with another body's.

- **Two creatures or NPCs** of opposed sides: each fights for the other's side, and looks for its foes within 24 blocks.
- **Two players**: they change places and each is seen as the other. Each keeps their own health and techniques, and at the end each stays where they are.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Duration | 8 s |
| Range | to the ROOM's wall |
| Second press | within 5 s |
| Charge | 0.6 s |
| Stamina | 15 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Duration | <span class="awk-v">12 s</span> |
| Range | to the ROOM's wall |
| Second press | within 5 s |
| Charge | 0.6 s |
| Stamina | 15 |

</div>

- A player's mind only goes into another player, and two creatures of the same side cannot be swapped: refused, no stamina, 0.5 s.
- On a boss or a foe with too much Haki: half the stamina, the whole cooldown.
- It ends early if one of the two, or the user, dies or leaves, or if the user's power is cut.

## Stamina { #ope-stamina }

![](../abilities/room.png){ .ability-icon } *Passive*

The strength of the fruit's user: a gauge only they can see. An open ROOM drains it, and every technique costs some of it. It comes back by itself once every ROOM is gone.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Gauge | 100 |
| Comes back | 5 a second |
| Starts to come back | 2 s after the ROOM, K-ROOM and every small ROOM are gone |
| Exhausted, at zero | 4 s |
| Exhausted, after a ROOM held on life | 8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Gauge | <span class="awk-v">200</span> |
| Comes back | <span class="awk-v">7 a second</span> |
| Starts to come back | 2 s after the ROOM, K-ROOM and every small ROOM are gone |
| Exhausted, at zero | 4 s |
| Exhausted, after a ROOM held on life | <span class="awk-v">6 s</span> |

</div>

- **[Exhausted](../effects.md#exhausted)**: the user walks 20 % slower, their stamina does not come back, and neither ROOM nor K-ROOM can be used.
- **On life**: once the ROOM is held on life (see [ROOM](#room)), everything is paid at 1 health point for 2 stamina, never under 20 % of max health. A technique that would go under is refused ("You have no strength left for this").
- **Doriki lowers every price**, little by little: the full price at 0 doriki, half at 5,000, a third from 10,000 on.
- **The awakening changes no price**: the gauge is twice as large instead.
- In creative nothing is spent. An NPC always pays the full price.

### What everything costs { #stamina-costs }

| Technique | 0 doriki | 5,000 doriki | 10,000 doriki and more |
|---|---|---|---|
| ROOM, 12 blocks of radius | 1 a second | 0.5 a second | 0.33 a second |
| ROOM, 24 blocks of radius and more | 2 a second | 1 a second | 0.67 a second |
| Sword blow without distance | 2 | 1 | 0.67 |
| Shambles | 5 | 2.5 | 1.67 |
| Shambles, off-beat (in all) | 10 | 5 | 3.33 |
| Shambles: Two Targets | 8 | 4 | 2.67 |
| Takt | 8 | 4 | 2.67 |
| Sterben | 10 | 5 | 3.33 |
| Amputate | 5 | 2.5 | 1.67 |
| Radio Knife | 10 | 5 | 3.33 |
| Scan | 6 | 3 | 2 |
| Mes | 12 | 6 | 4 |
| Counter Shock | 5 | 2.5 | 1.67 |
| Injection Shot | 8 | 4 | 2.67 |
| Gamma Knife | 18 | 9 | 6 |
| Curtain | 5 | 2.5 | 1.67 |
| Operation | 20 | 10 | 6.67 |
| Jinkaku Ishoku Shujutsu | 15 | 7.5 | 5 |
| R-ROOM (awakened) | 20 | 10 | 6.67 |
| R-ROOM, each next one | 8 | 4 | 2.67 |
| R-ROOM: Silent (awakened) | 20 | 10 | 6.67 |
| K-ROOM (awakened) | 15, then 2 a second | 7.5, then 1 a second | 5, then 0.67 a second |
| K-ROOM, giant blade | 4 a step, 16 in all | 2 a step, 8 in all | 1.33 a step, 5.33 in all |
| Shock Wille (awakened) | 25 | 12.5 | 8.33 |
| Puncture Wille (awakened) | 40 | 20 | 13.33 |

<div class="awk-only" markdown>

## R-ROOM { #r-room }

![](../abilities/r-room.png){ .ability-icon } *Active · Area · ALT modes · Awakening*

Awakened. Two modes, switched with the ALT key. Neither needs a ROOM.

### R-ROOM { #r-room-small }

Press: the user throws a small ROOM that sticks to the first body it meets, and follows it, or to a block. They then **operate in it from outside**, up to 64 blocks away and through walls. Press again within 4 s to throw another, three in all.

| Stat | Value |
|---|---|
| Cooldown | 20 s, once the throwing is over |
| Range | 48 blocks (thrown), 64 blocks (to operate in it) |
| Radius | 3 blocks |
| Duration | 12 s |
| Small ROOMs at most | 3, thrown within 4 s, 0.3 s apart at least |
| Charge | 0.2 s |
| Stamina | 20 for the first, 8 for each next one |

- **What works in it**: Amputate, Radio Knife, Shambles, Shambles: Two Targets and Takt (not Sterben). Scan sees into it.
- Shambles changes places with what one of them holds. Two Targets swaps what two of them hold.
- It sticks to friends and bosses too. It does not stick to a foe whose Haki is at least 1.5 times the user's: half the stamina is paid.
- Nothing to stick to: no stamina, 0.5 s.
- It goes with its time, with the death or a change of world of the user or of the body, or when the power of either is cut.

### R-ROOM: Silent { #r-room-silent }

![](../abilities/r-room-silent.png){ .ability-icon } A soundproof ROOM: no sound leaves it nor enters it. Whoever is in it, the user too, is [Soundproof](../effects.md#soundproof). Press again to close it.

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Range | 48 blocks |
| Radius | 3 blocks |
| Duration | 8 s |
| Small ROOMs at most | 1 |
| Charge | 0.2 s |
| Stamina | 20 |

- The user does not operate in it.

</div>

<div class="awk-only" markdown>

## K-ROOM { #k-room }

![](../abilities/k-room.png){ .ability-icon } *Active · Weapon · Awakening*

Awakened. With a blade in hand, press: a ROOM coats the blade. It strikes **8 blocks** away and goes through blocks, guards and shields. Amputate, Radio Knife, Sterben and Injection Shot work without a ROOM, and both Wille can be used.

**Hold the key** while it is on: the blade grows to a **giant blade**. Let go: one sweep before the user, through walls and guards. **A short press** (under 0.3 s) puts K-ROOM out.

| Stat | Value |
|---|---|
| Cooldown | 30 s, once it is over |
| Duration | 20 s |
| Range, sword blows | 8 blocks |
| Damage, sword blows | the weapon's whole blow |
| Charge | 0.4 s |
| Stamina | 15, then 2 a second |
| Giant blade, damage | 18, once to each foe |
| Giant blade, range | 15, 22, 29 then 36 blocks |
| Giant blade, hold | 0.3, 0.65, 1 then 1.35 s for each length |
| Giant blade, sweep | 120° before the user, in 0.2 s |
| Giant blade, cooldown | 8 s between two sweeps |
| Giant blade, stamina | 4 for each of the four lengths |

- With the giant blade out, the user walks at half speed. After 5 s it sweeps by itself.
- **No block is harmed.**
- A heavy blow (8 health points or more) on the user makes the giant blade shrink back, and the next one waits 8 s.
- K-ROOM ends if the sword is put away, if the user's power is cut, or at zero stamina: they are then [Exhausted](../effects.md#exhausted) for 4 s.
- It cannot be put out in its first 0.5 s, nor used while Exhausted.

</div>

<div class="awk-only" markdown>

## Shock Wille { #shock-wille }

![](../abilities/shock-wille.png){ .ability-icon } *Active · Melee · Awakening*

Awakened, with [K-ROOM](#k-room) on. Press: a thrust 8 blocks long, through everything. The wave bursts from within the first body it meets. No armour, no guard and no hard skin stops it.

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Damage | 35, plus 4 % of the foe's max health |
| Damage at most | 50 on a player, 80 on a creature or an NPC |
| Range | 8 blocks |
| Armor ignored | 100 % |
| Stun | 0.5 s |
| Charge | 0.2 s |
| Stamina | 25 |

- The foe loses what they were charging.
- Nobody in reach: no stamina, [3 s](../index.md#miss).
- **One Wille at a time**: once one has landed, the other waits **3.5 s**.

</div>

<div class="awk-only" markdown>

## Puncture Wille { #puncture-wille }

![](../abilities/puncture-wille.png){ .ability-icon } *Active · Leap · Awakening*

Awakened, with [K-ROOM](#k-room) on. Press: the user leaps on a foe who stands on the ground, and nails them there: they are [Nailed](../effects.md#nailed), and neither walk, fly, swim nor jump. The blade goes down, and 1.5 s later everything caves in from within. The ground opens in a deep **well**.

| Stat | Value |
|---|---|
| Cooldown | 120 s (30 s if it is lost) |
| Damage | 55, plus 6 % of the foe's max health |
| Damage at most | 75 on a player, 120 on a creature or an NPC |
| Damage around | 25 within 5 blocks |
| Range | 5 blocks |
| Armor ignored | 100 % |
| Hold | 1.5 s |
| Charge | 0.2 s, then a leap of 0.45 s |
| Well | 3 blocks of radius, 12 deep, for 60 s |
| Stamina | 40, paid even if it is lost |

- **It is lost** if the leap does not reach its target, if a blow takes 8 health points or more from the user before the end, if they press again, or if they put the sword away.
- A boss, a foe with too much Haki, or one more than twice the user's size is not nailed: they may walk away.
- A foe in the air or nobody within 5 blocks as the cast ends: the user does not leap. No stamina, [3 s](../index.md#miss).
- **The well** hurts nobody who falls in, and steps climb along its wall. It stops before liquids, and leaves chests, unbreakable blocks and protected areas alone. It fills up again after 60 s, or sooner if the user dies or loses their power.
- Once one Wille has landed, the other waits 3.5 s.

</div>

## NPCs with this fruit

NPCs of the base mod who have this fruit fight with it, but not against monsters:

- **The ROOM**: they open one of **14 blocks** of radius (awakened or not) after 1 s, on a foe within 10 blocks, with 60 stamina or more. They close it once the foe has been out of it for 3 s. They never hold it on their life: step out of the ROOM to rest.
- **Their main combo**: Amputate, from up to 9 blocks, then Gamma Knife at once on a foe within 5 blocks. Once the knife is in, they are **out of breath for 1.5 s**: that is the moment to strike. Without a blade they go straight for Gamma Knife, in contact.
- **Counter Shock** in contact (2 blocks), first of all on a foe who is charging something.
- **Injection Shot** from 3.5 to 7 blocks, on a foe who is not guarding, then out of breath for 1.5 s.
- **Shambles** with a foe who faces them within 9 blocks, to end up behind them, once every 10 s at most. Under half their health, with a foe within 4 blocks, they flee instead: a pebble up to 11 blocks away, and they keep their distance for 3 s.
- **Curtain** when they are shot at.
- **Operation** on a friend under 60 % health within 8 blocks, when their foe is 6 blocks away or more.
- **The sword without distance**, every 1.5 s between two techniques.
- **Mes** on a foe within 10 blocks who has neither moved nor struck them for 2 s: keep moving. They then squeeze the heart every 4 s while they fight its owner. They never destroy it, and drop it when they die.
- **Awakened**, with a blade, under 75 % health and with 100 stamina or more, on a foe within 8 blocks: they close their ROOM and put K-ROOM on. Shock Wille comes from within 6 blocks after 0.8 s of aim, during which they do not turn: step aside. Puncture Wille comes from within 4 blocks after a crouch of 0.4 s, and lands where the foe stood; it opens no well. They are then out of breath for 3 s.
- They never use Two Targets, Takt, Sterben, Radio Knife, Scan, Jinkaku Ishoku Shujutsu, R-ROOM, the giant blade nor the off-beat swap, and never move a block.
