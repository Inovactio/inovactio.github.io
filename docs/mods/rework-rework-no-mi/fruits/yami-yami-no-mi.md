---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "blackbeard"
  - "teach"
  - "marshall d. teach"
  - "kurohige"
  - "darkness"
  - "gravity"
  - "logia"
  - "kurouzu"
  - "black hole"
  - "yami power"
  - "two fruits"
  - "awakening"
  - "awakened"
---

# Yami Yami no Mi

![](../fruit-icons/yami-yami-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Yami Yami no Mi (`mineminenomi:yami_yami_no_mi`) |
| **Abilities** | 11: 9 active, 2 passive, of which 1 unlocks once awakened |

The darkness Logia of Marshall D. Teach, Blackbeard, made again from scratch. It is a Logia that dodges nothing: every blow lands on its user, and hurts **1.5 times** as much. In return its darkness slows foes, swallows them whole, and cuts the Devil Fruit of whoever it holds.

What the darkness swallows goes into the user's **[Abyss](#abyss)**: foes, items, shots, blocks of ground. **[Liberation](#liberation)** throws it all back. Awakened, **[Mugen Ankoku](#mugen-ankoku)** turns the land around the user to darkness, and every other technique grows (figures in gold under **Awakened**).

Found in the base mod's **golden Devil Fruit box**, in place of the original. A player who already ate the original gets this one when they log in: see [From the original fruit](#from-the-original).

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Taking hold of a foe**: [Kurouzu](#kurouzu) draws them into the user's hand; [Yamiagari](#yamiagari) drags everyone in front into a pool.
- **Darkness on the ground**: [Black Hole](#black-hole) all around the user, [Black Road](#black-road) in a straight line. Foes who stay on it are swallowed.
- **Giving it back**: [Liberation](#liberation), all around (Ring) or at one spot (Torrent).
- **From afar**: [Dark Matter](#dark-matter), a ball that knocks foes far away and leaves a pool.
- **Blinding**: [Black World](#black-world), a dome where foes see only 3 blocks.
- **Defending**: [Yami Kyushu](#yami-kyushu) swallows shots and halves melee blows from the front.
- **Always there**: the [Body of Darkness](#dark-body), its price and its gifts, and the [Abyss](#abyss), what the user holds.
- **Awakened**: [Mugen Ankoku](#mugen-ankoku), a land of darkness 24 blocks around that follows the user.

**Rules the whole kit shares**

- **Logias are hit**: every blow of the kit touches a Logia's body, with no need of Haki.
- **Every blow lands**, even on a body still flinching from the one before.
- **Cooldowns start when a technique is over.** A press that finds nothing to take (Kurouzu, Yamiagari) costs only 0.5 s. A cast cut short costs a share of the cooldown.
- **Used together**: while Black Hole, Black Road or Black World lasts, the user walks and uses the rest of the kit. Pressing one of them again ends it.

### The darkness on the ground { #dark-ground }

Black Hole, Black Road and the pools of Yamiagari and Dark Matter spread the same darkness on the ground. The land of [Mugen Ankoku](#mugen-ankoku) has rules of its own.

- **Foes standing on it are [Sinking](../effects.md#sinking)**: 70 % slower, and they cannot jump. The user and their allies walk on it freely.
- **Only those who stand on the ground are taken**, or whose mount does: not a foe who jumps, flies or swims over it.
- **It breaks no block.** On natural ground (dirt, sand, gravel, snow, stone, ice, ores...) it is a thin black layer that goes with the technique. Small plants come back, and nothing drops. On a floor somebody built there is only black smoke, but the darkness works all the same, as it does with the base mod's ability griefing turned off.
- **It passes under walls** and follows the ground up and down.
- **It also takes in things**: items lying on it, foes' shots and falling blocks that come down into it go to the [Abyss](#abyss).

### Swallowed { #swallowed }

- **A swallowed foe is out of the world for a moment**: hidden, blind, unable to move, strike or use an item. Nobody but the user can hurt them.
- **How long**: 3 s at most for a player, 8 s for a creature or an NPC. Yamiagari and Mugen Ankoku keep them for less.
- **When their time is up**, they come out in front of the user, thrown away with a blow (no blow after Black Road).
- **Breaking out**: a swallowed foe who uses a technique that is not of a Devil Fruit (Haki, a fighting style, a race's technique) is out at once, in front of the user and unharmed. An NPC tries it after 3 s.
- **Too big**: a body more than twice the user's size is slowed, never swallowed. Bosses have no other protection.
- **Never taken**: players in creative or spectator mode, and the user's allies.
- If the user dies, leaves or changes world, the foes inside are set down unharmed.

### The Devil Fruit cut { #fruit-cut }

- A foe held by Kurouzu or swallowed is [Nullified](../effects.md#nullified): their Devil Fruit is cut. It stays cut **3 s** after they are let go (**4 s** if the user is awakened).
- What the cut ended (a form, a technique they were holding) waits at most 5 s more once the fruit is back.
- Kurouzu also ends an awakening technique that is running, which then keeps its whole cooldown. A swallow does not end it.
- The same user cannot hold or swallow the same foe again for **8 s**.
- The other techniques, and the user's bare hands, never cut a fruit.

## Kurouzu { #kurouzu }

![](../abilities/kurouzu.png){ .ability-icon } *Active · Grab*

The user holds out an arm: the first foe on the line is drawn into their hand within a second, then held for 3 s. Press again, or wait, and a punch throws the foe away. If no foe stands on the line, an item lying there is drawn in and picked up instead.

The held foe is [Nullified](../effects.md#nullified): no Devil Fruit, and a running awakening ends.

Awakened, the arm goes out again after the punch and draws a second foe, if one stands on the line.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s |
| Damage | 24 (the punch) |
| Range | 24 blocks |
| Hold | 3 s at most |
| Foes | 1 |
| Knockback | 6 blocks |
| Fruit cut | while held, then 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">24 (+12)</span> (the punch) |
| Range | <span class="awk-v">36 blocks</span> |
| Hold | 3 s at most |
| Foes | <span class="awk-v">2</span>, one after the other |
| Knockback | 6 blocks |
| Fruit cut | while held, then <span class="awk-v">4 s</span> |

</div>

- **What stops it**: a wall or a barrier between the two. A foe the user let go or threw out less than 8 s ago is not taken.
- **The held foe keeps their arms**: they can strike, and use what is not of their fruit.
- **The grip can slip**: a blow that takes 8 health points or more from the user while they hold (the x1.5 of their body counted) gives the foe their fruit back for 1 s. The hold goes on.
- **Giants**: if the foe is more than 3 times the user's size, the user is drawn to them instead. Held or frozen by somebody else, the user stays where they are, and the giant is not taken. The punch still lands, but does not throw them.
- A foe on a mount or in a boat is taken off it.
- Held over the user's own Black Hole, a foe is not swallowed out of their hand.

## Black Hole { #black-hole }

![](../abilities/black-hole.png){ .ability-icon } *Active · Zone*

Hands to the ground, the user charges, and [darkness](#dark-ground) covers the ground all around. The longer the charge, the wider it is; press again to let go sooner. Foes on it are [Sinking](../effects.md#sinking); one who stays on it is [swallowed](#swallowed), [Nullified](../effects.md#nullified) and crushed, then thrown out.

It also takes copies of the ground it covers into the [Abyss](#abyss), as ammunition for [Liberation](#liberation). The real ground is not touched.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | up to 2 s |
| Radius | 6 to 14 blocks, with the charge |
| Duration | 10 s, or until pressed again |
| Swallows after | 1.5 s on it |
| Time inside | 3 s at most (creature or NPC: 8 s) |
| Damage | 2 a second inside |
| Thrown out | 16, plus 8 % of the foe's max health |
| At most, in all | 75 % of the foe's max health, and 100 on a creature or an NPC |
| Ground taken | 1 block for 8 columns covered, up to 24 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | up to 2 s |
| Radius | <span class="awk-v">6 to 28 blocks</span>, with the charge |
| Duration | 10 s, or until pressed again |
| Swallows after | <span class="awk-v">1 s</span> on it |
| Time inside | 3 s at most (creature or NPC: 8 s) |
| Damage | <span class="awk-v">2 (+1)</span> a second inside |
| Thrown out | <span class="awk-v">16 (+8)</span>, plus <span class="awk-v">12 %</span> of the foe's max health |
| At most, in all | 75 % of the foe's max health, and 100 on a creature or an NPC |
| Ground taken | 1 block for 8 columns covered, up to <span class="awk-v">32</span> |

</div>

- **Stepping off in time saves the foe**: the count starts over once they leave the darkness.
- **When it ends**, the foes still inside stay up to 1 s more: use Liberation, or they come out all around the user, with the same blow.
- Water, grass, slabs and other blocks that are not whole are taken as dirt.

## Yamiagari { #yamiagari }

![](../abilities/yamiagari.png){ .ability-icon } *Active · Cone*

One sweep of the arm opens a pool of darkness on the ground in front of the user. Every foe in the cone is dragged into it, [swallowed](#swallowed) for about a second, [Nullified](../effects.md#nullified), then thrown out, away from the user.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.5 s |
| Damage | 10 as they are thrown out |
| Range | 8 blocks |
| Width | a cone of about 100° |
| Pool | radius 2.5 blocks, 3 blocks in front |
| Time inside | about 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">10 (+5)</span> as they are thrown out |
| Range | <span class="awk-v">18 blocks</span> |
| Width | a cone of about 100° |
| Pool | radius 2.5 blocks, 3 blocks in front |
| Time inside | about 1 s |

</div>

- The user must see the foe: one behind a wall is not dragged.
- With nobody to take in the cone, the press costs only 0.5 s.

## Liberation { #liberation }

![](../abilities/liberation.png){ .ability-icon } *Active · Zone · ALT modes*

Everything in the [Abyss](#abyss) bursts out at once: swallowed foes, items, shots and blocks of ground. The ALT key changes where it goes: all around (Ring) or at the spot the user looks at (Torrent).

- **It only gives back what was swallowed**: with nothing in the abyss, its slot is grey and the press is refused ("Your abyss is empty.").
- **Foes** come out with the blow of what swallowed them: 16 plus 8 % of their max health after Black Hole (16 (+8) plus 12 % awakened, with Black Hole's limits), 10 after Yamiagari (10 (+5) awakened), 8 after the land of Mugen Ankoku, none after Black Road.
- **Shots** are now the user's, and strike as they would have.
- **Items** fall whole, to be picked up.
- **Blocks** turn toward the foes in flight, burst on the first foe or block they meet, and lay nothing on the ground.
- It also clears the darkness blocks the original fruit left in the world, within 16 blocks of the user.

### Liberation: Ring { #liberation-ring }

![](../abilities/liberation.png){ .ability-icon } All around the user. Items fall around them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.1 s |
| Radius | 8 blocks |
| Damage | 4 a block |
| Hits | 4 blocks at most on one foe (16) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.1 s |
| Radius | <span class="awk-v">16 blocks</span> |
| Damage | <span class="awk-v">4 (+2)</span> a block |
| Hits | <span class="awk-v">5 blocks</span> at most on one foe (<span class="awk-v">20 (+10)</span>) |

</div>

### Liberation: Torrent { #liberation-torrent }

![](../abilities/liberation-torrent.png){ .ability-icon } At the spot the user looks at. The blocks rain on it, foes are thrown toward it (14 blocks at most), and the items land there.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.15 s |
| Range | 24 blocks |
| Radius | 3.5 blocks around the spot |
| Damage | 4 a block |
| Hits | 6 blocks at most on one foe (24) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 6 s |
| Charge | 0.15 s |
| Range | <span class="awk-v">36 blocks</span> |
| Radius | <span class="awk-v">6 blocks</span> around the spot |
| Damage | <span class="awk-v">4 (+2)</span> a block |
| Hits | <span class="awk-v">8 blocks</span> at most on one foe (<span class="awk-v">32 (+16)</span>) |

</div>

- The blocks aimed at foes land 0.45 s after they leave. Under a roof, they fall from just below it.

## Dark Matter { #dark-matter }

![](../abilities/dark-matter.png){ .ability-icon } *Active · Shot*

The user gathers a ball of darkness over their head, then throws it where they look. It bursts on the first foe or block it meets, throws foes far away, and leaves a pool of [darkness](#dark-ground) on the ground: foes on it are [Sinking](../effects.md#sinking).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s, from the throw |
| Charge | 1.5 s |
| Damage | 24 |
| Range | 40 blocks |
| Burst radius | 2.2 blocks |
| Knockback | 10 blocks |
| Pool | radius 3 blocks, for 5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s, from the throw |
| Charge | 1.5 s |
| Damage | <span class="awk-v">24 (+12)</span> |
| Range | 40 blocks |
| Burst radius | 2.2 blocks |
| Knockback | 10 blocks |
| Pool | radius <span class="awk-v">8 blocks</span>, for <span class="awk-v">8 s</span> |

</div>

- **The pool only slows.** On the land of the user's own [Mugen Ankoku](#mugen-ankoku) it swallows too, after 1 s on it, 2 (+1) a second inside, 8 (+4) thrown out.
- A ball that bursts more than 5 blocks above the ground leaves no pool.
- It works under a ceiling: the ball is held lower.

## Black Road { #black-road }

![](../abilities/black-road.png){ .ability-icon } *Active · Zone*

A road of [darkness](#dark-ground) runs straight from the user's feet to where they aim, over the ground and its steps. Foes on it are [Sinking](../effects.md#sinking); one who stays on it 1 s is [swallowed](#swallowed), [Nullified](../effects.md#nullified) and crushed.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Charge | 1 s |
| Range | 24 blocks |
| Width | 3 blocks |
| Duration | 5 s, or until pressed again |
| Swallows after | 1 s on it |
| Damage | 4 as it takes a foe, then 2 a second inside |
| Time inside | 3 s at most for a player; a creature or an NPC, until the road ends |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Charge | 1 s |
| Range | <span class="awk-v">40 blocks</span> |
| Width | <span class="awk-v">8 blocks</span> |
| Duration | 5 s, or until pressed again |
| Swallows after | 1 s on it |
| Damage | <span class="awk-v">4 (+2)</span> as it takes a foe, then <span class="awk-v">2 (+1)</span> a second inside |
| Time inside | 3 s at most for a player; a creature or an NPC, until the road ends |

</div>

- It reaches its full length in 1 s.
- It climbs steps of about 2 blocks, runs down drops of up to 12, and goes over water. A higher wall or the void stops it.
- Foes come out of it with no other blow, at the latest when the road ends.

## Black World { #black-world }

![](../abilities/black-world.png){ .ability-icon } *Active · Zone*

A dome of darkness falls where the user looks. Foes inside are in [Darkness](../effects.md#darkness): they see only 3 blocks around them. The user and their allies see through it. It deals no damage.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1 s |
| Range | 20 blocks |
| Radius | 10 blocks |
| Duration | 8 s, or until pressed again |
| Sight inside | 3 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1 s |
| Range | <span class="awk-v">30 blocks</span> |
| Radius | <span class="awk-v">20 blocks</span> |
| Duration | <span class="awk-v">12 s</span>, or until pressed again |
| Sight inside | 3 blocks |

</div>

- **Observation Haki sees through it**, while its aura is on.
- **Creatures and NPCs are blinded too**: they lose a target that is farther than they can see.
- Walls inside the dome give no shelter from it.
- A foe who walks out sees again after 0.5 s.
- Once the dome is over, those it blinded cannot be blinded by another for 10 s.

## Yami Kyushu { #yami-kyushu }

![](../abilities/yami-kyushu.png){ .ability-icon } *Active · Guard*

Palms out, the user lets the darkness drink what comes from the front. Shots go into the [Abyss](#abyss), to be thrown back with [Liberation](#liberation); beams of light are swallowed and gone. Melee blows from the front do only half their damage.

Awakened, when the guard comes down, the shots in the abyss fly back at once to whoever threw them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Hold | 4 s at most, or until pressed again |
| Range | shots are taken within 3 blocks |
| Melee from the front | half the damage |
| Knockback taken | none |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Hold | <span class="awk-v">6 s</span> at most, or until pressed again |
| Range | shots are taken within 3 blocks |
| Melee from the front | half the damage |
| Knockback taken | none |

</div>

- **Half, not x1.5**: for a guarded melee blow, the half takes the place of the x1.5 of the [Body of Darkness](#dark-body).
- **What still hurts in full, x1.5 included**: blows from behind and explosions.
- **What goes past**: ender pearls and fishing hooks are not swallowed.
- **A player's thrown weapon** is kept as the item it is; Liberation drops it.
- **With the abyss full** (16 shots), a shot is stopped all the same but lost. A thrown weapon with no room falls to the ground.
- Awakened, a shot whose thrower is gone stays in the abyss.

<div class="awk-only" markdown>

## Mugen Ankoku { #mugen-ankoku }

![](../abilities/mugen-ankoku.png){ .ability-icon } *Active · Zone · Awakening*

Awakened. Hands to the ground for 2 s, then darkness falls over the land around the user, in three tiers, and follows them. It lasts 2 minutes, or until they press again; the rest of the kit can be used on it meanwhile. It is cast **on the ground, standing still**: in the air the slot is grey and the press costs nothing, and during the 2 s the user cannot walk, only look around. A second press ends the land from anywhere, once the first half second is over.

**Tier 1**, at once: the sky goes black, and a dark fog hides what is more than 16 blocks away. It does not trouble the user, nor anyone else who has this fruit. Foes on the land are [Wading](../effects.md#wading): 40 % slower, and they cannot jump.

**Tier 2**, 3 seconds later: an enemy Logia on it can be hit by anyone, with no Haki. Their fruit is not cut. The trees lose their leaves; the trunks stay.

**Tier 3**, 5 seconds after tier 2: every 5 seconds the land [swallows](#swallowed) up to 3 foes for 2 s, wherever they stand on it, crushes them and throws them up in the air. Swallowed foes are [Nullified](../effects.md#nullified). A dark patch opens under each of them **1 s** before: a foe who leaves the land in time, or is in the air at that moment, is spared.

**At its end**, by a second press or when its time is up, the land heaves for **0.75 s**, then the whole abyss bursts out around the user, and every foe on the land takes 10 health points.

| Stat | Value |
|---|---|
| Cooldown | 300 s |
| Charge | 2 s |
| Duration | 120 s, or until pressed again |
| Radius | 24 blocks (server option `yamiLandRadius`) |
| Speed of foes (tier 1) | -40 %, no jump |
| Logias (tier 2) | hit by anyone |
| Swallowed (tier 3) | up to 3 foes every 5 s, for 2 s, warned 1 s before |
| Damage inside | 2 a second |
| Thrown out | 8 |
| Blast at the end | 10 to every foe on the land, 0.75 s after its warning |

- **The damage is the awakening's own**: the awakened x1.5 does not apply to it.
- **How it spreads**: the ground within 8 blocks takes tier 1 at once, then the darkness runs out as a wave. Each spot counts its own time from tier to tier. As the user moves, new ground is taken.
- **What it does to blocks**: the ground stays as it is, but for dark patches 3 to 7 blocks wide that grow with each tier, always at the same places. It never changes what somebody built, and leaves structures whole (in some open ones of the base mod, only the soil is taken). Under a roof or in a cave, the ground nearest the user's height is taken too.
- **Where blocks may not be changed** (the base mod's ability griefing turned off, a protected area), no patch, no black sky, no bare tree: foes on it are still slowed, swallowed and struck.
- **With the rest of the kit**: on this land, the pool of [Dark Matter](#dark-matter) swallows too. In the blast at the end, the blocks of the abyss are only for show.
- **Ended another way** (sea-prism stone, a net, the fruit lost, death), there is no blast, and the foes inside are set down unharmed.

**The server options**

- **Radius**: `yamiLandRadius` in `inorework-server.toml`, 8 to 64 blocks, 24 by default. A giant's land is never larger; a smaller user's is smaller.
- **What stays**: AkumaLib's `logiaAwakeningTerrain` in `akumalib-server.toml`. `PERMANENT` (default): the dark patches, the bare trees, the black sky and the fog stay for good, and a later Mugen Ankoku there goes on from the tier it had reached. `TEMPORARY`: everything comes back when it ends. `OFF`: the technique is refused ("This server does not let the land turn to darkness.").
- **For this fruit alone**: a line in `logiaAwakeningTerrainFruits`, for example `"inorework:yami_yami_no_mi=TEMPORARY"`.
- The fruit must be awakened ("The fruit must be awakened." otherwise). NPCs never use it.

</div>

## Body of Darkness { #dark-body }

![](../abilities/dark-body.png){ .ability-icon } *Passive · Logia*

The user's body draws everything in, pain too. It is always on and cannot be switched off.

| Stat | Value |
|---|---|
| Damage taken from attackers | x1.5 |
| Knockback taken | half |

- **It dodges nothing**: unlike other Logias, no blow ever goes through.
- **Every attack hurts x1.5**: blows, shots, techniques, explosions, and the fire a foe lit. It is counted after armor and everything else that lowers a blow. Only [Yami Kyushu](#yami-kyushu) spares the user, against melee blows from the front.
- **Not concerned**: falls, drowning, hunger, the void and commands.
- **Bare hands hit Logias**: with an empty main hand, the user's blows touch a Logia's body. They do not cut its fruit.
- **Blindness and Darkness**, the game's own effects, do nothing to the user. The [Darkness](../effects.md#darkness) of another user's Black World still does.
- **Water and sea-prism stone** cut the techniques, not this price: the blows still hurt x1.5.

## Abyss { #abyss }

![](../abilities/abyss.png){ .ability-icon } *Passive*

What the user's darkness holds, shown by a gauge. It fills with what the [darkness on the ground](#dark-ground), [Yami Kyushu](#yami-kyushu) and [Mugen Ankoku](#mugen-ankoku) swallow, and [Liberation](#liberation) empties it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Foes | no limit, each for their own time |
| Items | 16 stacks at most |
| Shots | 16 at most |
| Blocks of ground | 24 at most |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Foes | no limit, each for their own time |
| Items | 16 stacks at most |
| Shots | 16 at most |
| Blocks of ground | <span class="awk-v">32</span> at most |

</div>

- **What each gives back**: foes come out with a blow, items as they were, shots as the user's own, blocks as ammunition worth 4 health points each (4 (+2) awakened).
- **If the user dies, logs out or the server stops**, the items fall where they were and the rest is lost. Swallowed foes are set down unharmed.
- A shot swallowed in another world is lost when it is thrown back.

## With a second Devil Fruit { #second-fruit }

The base mod's **Yami Power** server option (off by default) works with this fruit as it did with the original.

- **Off**: a second Devil Fruit kills, as for everyone.
- **On**: the user may eat one more fruit, which becomes the main one, and keeps this kit beside it. Someone who already has another fruit may eat this one too. Eating this fruit twice, or a third fruit, kills.
- **Beside another fruit**, its techniques and its price stay: every attack hurts x1.5. If the other fruit is a Logia, its body no longer lets blows through.
- **Beside another fruit it is never awakened**: no figures in gold, no Mugen Ankoku.
- The character screen names both fruits. The base mod's **One Fruit per World** rule counts this one, and its `/removedf` command takes it away with the main fruit.

## From the original fruit { #from-the-original }

A player or an NPC who ate the base mod's Yami Yami no Mi gets this fruit when they join the world.

- **Same slots**: Kurouzu, Black Hole, Liberation, Dark Matter, Black Road and Black World are replaced by the new ones where they were; the Absorbed Blocks passive becomes the [Abyss](#abyss).
- **New**: Yamiagari, Yami Kyushu, the Body of Darkness, and Mugen Ankoku once the fruit is awakened.
- **The blocks already absorbed** go into the abyss, as many as fit (24, or 32 awakened). The rest is gone.

## NPCs with this fruit

NPCs use the whole kit but Mugen Ankoku.

- **Shot at**, they hold out their palms (Yami Kyushu), and lower them 1.5 s after the last shot.
- **With 3 foes or more within 10 blocks**: Black Hole, always fully charged but smaller than a player's (radius 10 blocks, 20 awakened). Once somebody has been inside for 1 s, they throw it all out with Liberation: Ring, and the darkness closes.
- **Alone against 2 foes or more within 16 blocks**: Black World. An ally of their faction nearby, and they leave it.
- **Kurouzu**, within about 20 blocks: they stand still, arm out, for 0.75 s before it goes. They choose the nearest foe who has a Devil Fruit, or else their target, and punch after 1.5 s.
- **A target that runs away**: Black Road, within about 17 blocks (28 awakened).
- **Up close**: Yamiagari, within about 5.6 blocks (12.6 awakened).
- **From 6 to 24 blocks**: Dark Matter.
- **When nothing else is ready** and their abyss holds 8 things or more: Liberation: Torrent.
- **The opening**: after each technique but Black World, Black Road and Yami Kyushu, they stand still for **1.5 s**. That is the moment to strike.
- When the fight is over or their target is lost for 2 s, all their darkness goes.
