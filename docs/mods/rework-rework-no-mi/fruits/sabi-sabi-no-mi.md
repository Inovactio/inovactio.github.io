---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "shu"
  - "rust"
  - "rust-rust"
  - "sabi"
  - "marine captain"
  - "iron"
  - "rusted"
  - "rust touch"
  - "blade catch"
  - "sabi sekai"
  - "disarm"
  - "awakening"
  - "awakened"
---

# Sabi Sabi no Mi

![](../fruit-icons/sabi-sabi-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Wooden box](../../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden |
| **Replaces** | the base mod's Sabi Sabi no Mi (`mineminenomi:sabi_sabi_no_mi`) |
| **Abilities** | 7: 6 active, 1 passive, of which 1 unlocks once awakened |

The Rust-Rust Fruit of Shu, the Marine captain: whatever his palm touches rusts. Iron weapons strike half as hard and iron armour protects half as much; a foe with no iron on them rusts themselves, and turns slow and weak.

It is a fruit of close combat, made against armed foes. Bullets, cannonballs and iron blades do nothing to the user. They touch a foe to rust them, hold them in their hand while the rust bites through any armour, rush at those who keep away, and turn a sword to dust between their palms. Awakened, the rust leaves the hand and runs along the ground, up to a wave that turns the land itself to dust.

Found in the base mod's **wooden Devil Fruit box**, in place of the original. A player who ate the original has this fruit instead, and the Rust Touch, Rust Break and Rust Skin they had become the new ones.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **To rust a foe**: Rust Touch, a strike of the palm, and Rust Rush, the same palm at the end of a 10-block rush, under a crust that stops a shot.
- **To hold**: Rust Grip, 2 s in the user's hand and four bites that no armour stops.
- **To defend**: Blade Catch stops a melee blow and turns the iron weapon to dust for 4 s; Rust Skin, the passive, makes bullets, cannonballs and iron weapons harmless.
- **To pass**: Rust Break turns iron doors, bars and blocks to dust.
- **Once awakened**: Rust Touch and Rust Grip run along the ground, Rust Break and Rust Rush go farther, Blade Catch stops two blows from any side, and Sabi Sekai sends a wave of rust all around or straight ahead.
- **On nobody**, Rust Touch and Rust Grip cost only [3 s](../index.md#miss); so does a Rust Grip the foe gets out of before it closes.

## The rust { #rust }

Rust Touch, Rust Rush and Sabi Sekai rust whoever they strike. What rusts depends on what the foe has on them.

| | With iron worn or held | With no iron |
|---|---|---|
| Effect | [Rusted Iron](../effects.md#rusted-iron) | [Rusted Body](../effects.md#rusted-body) |
| What it does | The rusted weapon strikes **half as hard**; the rusted armour gives **half** its armor and toughness | **20 %** slower, and their blows are **25 %** weaker |
| Duration | 10 s, and a new touch starts it again | 5 s, then 5 s during which their body cannot rust again |
| Wear | Each piece loses **5 %** of its durability | none |

- **What counts as iron**: weapons, tools and armour that are repaired with iron, and the base mod's iron weapons. Gear of gold, diamond or netherite does not rust, nor do sea-prism stone weapons, weapons made by an ability, Yoru, Shusui, the Jitte, the Nonosama Staff and the Nonosama Trident.
- **One or the other**: a single piece of iron that can rust is enough for the iron to rust instead of the body. Under full diamond, the body rusts.
- **Armament Haki on the weapon** (imbuing) keeps it from rusting. It does not protect the armour.
- **Wear never breaks anything**: a piece loses durability once every 10 s at most, and never its last 10 %. Nothing wears in creative mode.
- **It stays with its owner**: a rusted sword put back in the bag and taken out again is still rusted. Given away or dropped, it is itself again.
- **Slowness does not add up**: of all that slows the body, only the strongest counts.
- **A body of metal** that can rust, such as the [body of steel](supa-supa-no-mi.md#steel-body), takes 25 % more damage from every technique of this fruit.
- Milk does not wash the rust off.
- **Server option**: `sabiIronWear` in `config/inorework-server.toml` sets the wear, from 0 to 20 %. At 0, nothing wears.

## Rules the whole kit shares { #kit-rules }

- **Logia users.** Rust Touch, the bites of Rust Grip and Rust Rush strike a Logia only while the user's Busoshoku Haki: Hardening is on. Sabi Sekai does not strike through a Logia's body.
- **Cooldowns start when a technique is over.** One cut short before it goes off costs a share of its cooldown.
- **A second press** ends Rust Grip and Blade Catch. In the first 0.5 s it is ignored.
- **Big bodies.** Reach grows with the user's size, up to a limit: 10 blocks for the hand, 32 for Rust Rush and for the awakened Rust Touch, 16 for Rust Break. Damage follows the size too, three times a man's at most (`damageCeiling` in `config/akumalib-server.toml`).

## Rust Touch { #rust-touch }

![](../abilities/rust-touch.png){ .ability-icon } *Active · Strike*

Press: the user's open palm strikes the foe they look at, or the nearest one in front of them, and that foe [rusts](#rust): [Rusted Iron](../effects.md#rusted-iron) if they have iron on them, [Rusted Body](../effects.md#rusted-body) if not. Awakened, when nobody is within the hand's reach, the rust runs along the ground to the foe the user looks at.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 10 |
| Range | 3 blocks |
| Charge | 0.25 s |
| Iron stays rusted | 10 s |
| Body stays rusted | 5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | <span class="awk-v">10 (+5)</span> |
| Range | 3 blocks by hand, <span class="awk-v">24 blocks along the ground</span> |
| Charge | 0.25 s |
| Iron stays rusted | 10 s |
| Body stays rusted | 5 s |

</div>

- The blow throws nobody back.
- **Awakened**: the rust runs 40 blocks a second toward where the foe will be if they keep going. It misses a foe who is in the air as it arrives, or who has moved more than 2 blocks away from that place.

## Rust Grip { #rust-grip }

![](../abilities/rust-grip.png){ .ability-icon } *Active · Hold*

Press: the user grabs a foe, whose joints rust. As long as the hand holds, the foe cannot move nor strike, and the rust bites them four times through any armour. The user cannot move nor strike either. Awakened, the rust runs along the ground and holds a foe a few blocks away.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Damage | 3 a bite |
| Hits | 4, one every 0.65 s |
| Range | 3 blocks |
| Hold | 2 s |
| Armor ignored | 100 % |
| Charge | 0.25 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Damage | <span class="awk-v">3 (+1.5) a bite</span> |
| Hits | 4, one every 0.65 s |
| Range | <span class="awk-v">8 blocks</span> |
| Hold | 2 s |
| Armor ignored | 100 % |
| Charge | 0.25 s |

</div>

- **What makes the user let go**: a blow that hurts them, fire that hurts them, a second press, the foe pulled more than 2 blocks farther away, or their power cut (water, sea-prism stone).
- A foe seized by the hand is drawn to arm's length; one seized by the rust along the ground stays where they are.
- **The held foe** is stopped from walking and from plain blows only: their techniques still work.
- **The user's hand is taken**: no walk, no jump, no punch, no digging, no item and no other technique while it holds. One that was already running goes on and can still be ended.
- **Holds have a limit**: 2 s in all on one foe, player or creature, then 5 s during which this user cannot hold them again. Grabbed during that time, they are bitten but not held.
- **A body more than twice the user's size** is bitten four times but not held.
- **A boss** is bitten four times too, but neither held nor drawn.
- The grip does not put Rusted Iron nor Rusted Body on the foe.
- **Awakened**, past the hand's reach, the rust misses a foe who is in the air as it arrives, or who has moved more than 2 blocks away from where it was sent.

## Rust Break { #rust-break }

![](../abilities/rust-break.png){ .ability-icon } *Active · Utility*

Press: the iron doors, trapdoors, bars and blocks in front of the user rust, then crumble to dust. They drop nothing and are gone for good.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | 4 blocks |
| Width | 5 blocks |
| Height | 4 blocks, the floor included |
| Charge | 0.25 s, then 0.3 s to crumble |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | <span class="awk-v">12 blocks</span> |
| Width | 5 blocks |
| Height | 4 blocks, the floor included |
| Charge | 0.25 s, then 0.3 s to crumble |

</div>

- **What it breaks**: iron blocks, bars, doors and trapdoors, and anvils. Ores stay, awakened or not. Hoppers stay, and so does anything else that holds something.
- It reaches iron behind other blocks, 400 blocks at once at most, the nearest first. It never leaves half a door.
- It deals no damage.
- Protected areas, land claimed through another mod and the base mod's griefing options are respected.
- **Server option**: `sabiBreaksIron` in `config/inorework-server.toml`. `KEEP` (default): gone for good. `GIVE_BACK`: the iron comes back after 30 s. `NONE`: no iron breaks. What an NPC breaks always comes back after 30 s.

## Rust Rush { #rust-rush }

![](../abilities/rust-rush.png){ .ability-icon } *Active · Movement · Strike*

Press: a crust of rust grows on the user, and they rush straight ahead with their open hand in front. The first foe on the way is struck, pushed back a block and [rusted](#rust) ([Rusted Iron](../effects.md#rusted-iron) or [Rusted Body](../effects.md#rusted-body)).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 12 |
| Range | 10 blocks |
| Charge | 0.4 s |
| Duration | 0.4 s |
| Shots stopped | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">12 (+6)</span> |
| Range | <span class="awk-v">16 blocks</span> |
| Charge | 0.4 s |
| Duration | <span class="awk-v">0.65 s</span> |
| Shots stopped | <span class="awk-v">2</span> |

</div>

- **The crust** is there from the press to the end of the rush. It stops any projectile, not only iron, Haki or not. A thrown weapon it stops falls to the ground and can be picked up.
- The way is set at the press: turning during the charge does not change it.
- The rush climbs steps of one block and ends on the first foe it meets or against a wall.

## Blade Catch { #blade-catch }

![](../abilities/blade-catch.png){ .ability-icon } *Active · Guard*

Press: the user raises their open hands and stops the first melee blow that comes from in front of them. If it was struck with an iron weapon, that weapon goes to dust in its owner's hand, and is back 4 s later.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s, whether a blow was caught or not |
| Duration | 1.2 s |
| Blows stopped | 1, from in front |
| Weapon is dust for | 4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s, whether a blow was caught or not |
| Duration | 1.2 s |
| Blows stopped | <span class="awk-v">2, from any side</span> |
| Weapon is dust for | 4 s |

</div>

- **No charge**: the hands are up at once, and the ability does not wait for the short pause other techniques leave behind them.
- **What it stops**: a blow given from arm's length, by hand or with any weapon. A shot, a wave or a technique that strikes from afar is not caught.
- **Armament Haki goes through**: neither a blow that carries it nor a weapon covered in it is caught.
- **What goes to dust** is only iron that [can rust](#rust). A diamond sword is stopped, and stays whole.
- **A weapon that is dust** deals nothing, breaks no block and cannot be used. It stays in its owner's bag and is never lost nor damaged. Another weapon works as usual.
- It hurts nobody.

## Sabi Sekai { #sabi-sekai }

<div class="awk-only" markdown>

![](../abilities/sabi-sekai.png){ .ability-icon } *Active · Area · Hold · Awakening*

The user kneels and puts their palm on the ground, and a wave of rust runs out. It strikes every foe standing on the ground as it passes and [rusts](#rust) them ([Rusted Iron](../effects.md#rusted-iron) or [Rusted Body](../effects.md#rusted-body)). Half a second behind it, the ground and what stands on it go to dust.

- **Tap the key**: the wave runs all around the user.
- **Hold the key** until the palm is down (0.4 s): the wave runs in a line where the user looks, farther, and strikes harder.

| Stat | All around | In a line |
|---|---|---|
| Cooldown | 90 s, for both together | 90 s, for both together |
| Damage | 45 | 60 |
| Range | 32 blocks around the user | 64 blocks long |
| Width | all around | 12 blocks |
| Speed | 20 blocks a second | 32 blocks a second |
| Charge | 1.2 s | 1.2 s |

- **Jump over it**: whoever is in the air as the wave passes under them is not struck. Each foe is struck once at most.
- It reaches foes on a roof or a wall too, a little later, as the rust climbs.
- **The user must stand on the ground** to use it, and cannot walk nor jump during the charge. The line goes where they look when the palm comes down.
- **The ground** goes down about 6 blocks, less near the edge, so that one can climb out. Trees and houses go with it, up to 12 blocks over the ground, and nothing drops. The user keeps the ground under their feet.
- **What stays**: chests and everything else that holds something, water and lava, sea-prism stone, obsidian and blocks as hard as it.
- **The hole hurts nobody**: whoever the ground gives way under pays nothing for that fall.
- Protected areas, land claimed through another mod and the base mod's griefing options are respected. Where nothing may break, the wave strikes the same and the ground only looks cracked for a moment.
- The awakened damage does not apply: 45 and 60 are the whole blow. Armour counts.
- For a big user, the wave goes 40 blocks around at most, or 80 blocks ahead and 24 wide.
- It stops if the user dies or loses the fruit.
- **Server option**: `awakeningTerrain` in `config/akumalib-server.toml` decides what becomes of the ground. `FRUIT` (default) and `KEEP`: it is gone for good. `GIVE_BACK`: it comes back, from 8 s after the hole is whole. `NONE`: nothing breaks. `awakeningTerrainFruits` sets it for this fruit alone: `inorework:sabi_sabi_no_mi=GIVE_BACK`.

</div>

## Rust Skin { #rust-skin }

![](../abilities/rust-skin.png){ .ability-icon } *Passive*

Iron does nothing to the user: bullets, cannonballs and iron weapons rust as they touch their skin.

- **An iron weapon** that strikes the user deals nothing and gets [Rusted Iron](../effects.md#rusted-iron) for 10 s, with its [wear](#rust).
- **Bullets and cannonballs** deal nothing, the blast of the cannonball included.
- **The blades of a [body of steel](supa-supa-no-mi.md#steel-body)** do nothing either.
- **Haki goes through**: a weapon, a blade or a shot covered in the striker's Haki hurts the user as it would anybody.
- **What still hurts**: fists, arrows, weapons that [do not rust](#rust), and every technique that is not iron.
- The iron bindings of Punk Cross and Genocide Raid do not hold on the user.
- It stops working while the user's power is cut (water, sea-prism stone).

## NPCs with this fruit

NPCs of the base mod who have this fruit fight with it:

- **Rust first, then hold**: they use **Rust Touch** on a foe who is not rusted yet, within 3 blocks (24 awakened). Once all the foe's iron is rusted, or their body, they use **Rust Grip** on them within reach. Strike the NPC to make it let go.
- **Rust Rush**, with a clear way ahead, on a foe 5 to 10 blocks away (16 awakened), or nearer if that foe is shooting at them.
- **Rust Break** when iron it can break stands between them and their foe. It comes back after 30 s.
- **Blade Catch**: one blow of a weapon in three finds their hands raised, if they are doing nothing else. Fists do not trigger it.
- **Awakened, Sabi Sekai**: only after 8 s of fight, on a foe in sight within 24 blocks who is not running away, and if they are under 60 % health, or have fought for 20 s, or face at least two foes in the wave's reach. They send it all around with two foes or more within 16 blocks, in a line otherwise. They never cast it with another NPC's awakening going on within 64 blocks. It strikes the same, and the ground stays whole.
