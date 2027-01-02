---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "akainu"
  - "sakazuki"
  - "admiral"
  - "fleet admiral"
  - "magma"
  - "lava"
  - "volcano"
  - "logia"
  - "dai funka"
  - "ryusei kazan"
  - "meigo"
  - "inugami guren"
  - "bakuretsu kazan"
  - "funka tobi"
  - "shakunetsu jigoku"
  - "awakening"
  - "awakened"
---

# Magu Magu no Mi

![](../fruit-icons/magu-magu-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Logia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Magu Magu no Mi (`mineminenomi:magu_magu_no_mi`) |
| **Abilities** | 13: 10 active, 3 passive, of which 1 unlocks once awakened |

The magma Logia of Akainu (Sakazuki), made again from scratch. It is slow and heavy, and it fights on the ground. Its blows go through half the armor, burn whoever they touch ([Molten](#molten)), and leave **[puddles of magma](#puddles)** behind them.

The puddles are the heart of the fruit: they burn and slow the foes who stand on them, and **[Bakuretsu Kazan](#bakuretsu-kazan)** makes them all burst at once. The user crosses the sea on foot, swims in lava, and travels under the ground. Awakened, **[Shakunetsu Jigoku](#shakunetsu-jigoku)** melts the land around them and raises three volcanoes, and the other techniques grow (figures in gold under **Awakened**).

Found in the base mod's **golden Devil Fruit box**, in place of the original. A player who already ate the original gets this one when they log in: see [From the original fruit](#from-the-original).

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **From afar**: [Dai Funka](#dai-funka), a giant fist that goes through bodies; [Ryusei Kazan](#ryusei-kazan), a volley of fists or a rain of them; [Inugami Guren](#inugami-guren), a hound that runs to its prey.
- **Up close**: [Meigo](#meigo), the claw that goes through one body; [You're Next!](#youre-next), an uppercut then a straight; [Magma Coating](#magma-coating), fists of magma.
- **From the ground**: [Kazan Bakuhatsu](#kazan-bakuhatsu), an eruption where the user looks, or all their puddles at once; [Lava Flow](#lava-flow), a stream of lava, or a bridge over water.
- **Moving**: [Yogan Moguri](#yogan-moguri), under the ground or through the air; on water with the [Magma Body](#magma-body); in lava with [Lava Travel](#lava-travel).
- **Awakened**: [Shakunetsu Jigoku](#shakunetsu-jigoku), a molten land 32 blocks around that follows the user.

**Rules the whole kit shares**

- **Half the armor is ignored** by every blow of magma, except those of Shakunetsu Jigoku, whose figures are its own.
- **Haki**: Meigo, You're Next! and the bare hands of Magma Coating are blows of the body. With Busoshoku Haki: Hardening on, they touch a Logia.
- **Under water, the magma hardens**: no technique can be used ("Your magma hardens under water").
- **Under the ground**, during Yogan Moguri, no other technique can be used.
- **Allies and their animals are spared**, by the blows as by the lava.
- **Ice melts**: a blow of magma frees a frozen body from its ice.
- **Cooldowns start when a technique is over.** A cast cut short costs a share of the cooldown.
- **Giants**: a puddle is never wider than 8 blocks around its middle, a fist never wider than 16 blocks. Past 48 blocks, the awakening adds no more reach.
- **On nobody**, You're Next! costs only [3 s](../index.md#miss). Meigo costs its whole cooldown.

### Molten { #molten }

[Molten](../effects.md#molten) is the magma that sticks to a body: **1 health point a second for 3 s**, and armor does nothing against it.

- Put on again, it starts its time over. It never adds up, even from two users. The awakened x1.5 does not apply to it.
- **What puts it on**: the puddles, the bare hands of Magma Coating, and a blow struck without Haki through the [Magma Body](#magma-body).
- **What takes it off**: water or milk.
- **Who does not burn**: bodies immune to fire, and anyone else who has this fruit.
- It lasts half as long, 1.5 s, on a user of the [Hie Hie no Mi](hie-hie-no-mi.md).

### Puddles of magma { #puddles }

Many techniques leave a puddle of magma on the ground.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Duration | 8 s, then 4 s of black rock |
| Puddles | 6 at most |
| Speed of a foe on it | -20 % |
| Damage | Molten, as long as they stand on it, then 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Duration | <span class="awk-v">12 s</span>, then 4 s of black rock |
| Puddles | <span class="awk-v">9</span> at most |
| Speed of a foe on it | -20 % |
| Damage | Molten, as long as they stand on it, then 3 s |

</div>

- **One puddle too many** cools the oldest. Two that overlap by more than half become one, new again.
- **The black rock is harmless.** Water or ice over a quarter of a puddle turns it to rock at once.
- **On water**, magma makes a bridge of black rock instead, which does not burn: 12 s (16 s awakened).
- **Real lava**: Dai Funka, Kazan Bakuhatsu and Lava Flow dig the ground and fill it with lava, one block deep. While it lasts as a puddle, a foe in it is Molten, no more; the lava itself holds them back. The ground comes back afterwards, except for [Dai Funka's crater](#dai-funka).
- **Where blocks may not be changed** (the base mod's ability griefing turned off, a protected area), these three leave a puddle that is only drawn: same burn, same time.
- The puddles go if the user dies, leaves or changes world.

### Against ice { #against-ice }

This fruit and the [Hie Hie no Mi](hie-hie-no-mi.md) have rules of their own against each other.

- **Each touches the other without Haki.** The plain blow of a magma-coated fist counts.
- **[Molten](../effects.md#molten) and [Frozen](../effects.md#frozen) last half as long** between the two.
- **When a shot of magma crosses a shot of ice**, the shot of the user with the higher doriki goes on, with half its damage. If the lower doriki is within 10 % of the higher, neither goes on. An awakened fruit's shot always wins over one that is not awakened. The hound of Inugami Guren and the head of Lava Flow count as shots. Server option: `shotClashes` in `config/akumalib-server.toml`.
- **When the two awakened lands meet**, each keeps its side, with a strip of black rock 5 blocks wide under a wall of steam between them. Nobody burns or freezes on it. Every 6 s a gust, seen coming 1 s before, carries whoever stands there 5 blocks along it, both users included. Server option: `logiaLandBorders` in `config/akumalib-server.toml`.
- **The ice that user laid on the ground melts** where the magma falls. The world's own ice stays, and cools the magma.

## Dai Funka { #dai-funka }

![](../abilities/dai-funka.png){ .ability-icon } *Active · Shot*

The user's arm becomes a giant fist of magma. It flies slowly, goes through every foe on its way, and leaves a crater of lava where it stops.

Awakened, the fist is more than twice as wide, and bursts into 5 rocks where it stops. They fall around the crater, and each leaves a puddle.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.8 s |
| Damage | 30 |
| Range | 24 blocks |
| Width | 3 blocks |
| Speed | 16 blocks a second |
| Crater | radius 3 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.8 s |
| Damage | <span class="awk-v">30 (+15)</span> |
| Range | <span class="awk-v">32 blocks</span> |
| Width | <span class="awk-v">7 blocks</span> |
| Speed | 16 blocks a second |
| Crater | radius 3 blocks |
| Armor ignored | 50 % |
| Rocks | <span class="awk-v">5</span>, about 5 blocks around the crater, 0.85 s later |
| Each rock | <span class="awk-v">6 (+3)</span>, radius 1.5 blocks, and a puddle as wide |

</div>

- **The fist or a rock, never both**: a foe struck by the fist takes no rock, and nobody takes two rocks.
- **The crater stays**: it is a [puddle](#puddles) first. When its time is up, the lava within 2 blocks of its middle stays for good, ringed with black rock. It never flows, spares the user and their allies, and burns everybody else like any lava.
- **No lava stays** where blocks may not be changed, where the ground cannot hold a crater (a cliff edge, a narrow bridge), nor after an NPC's fist, unless the server option `npcAbilityGriefing` in `config/akumalib-server.toml` is on (off by default).
- **A wall of fire does not stop it**: [Kyokaen](mera-mera-no-mi.md) lets the fist through.

## Ryusei Kazan { #ryusei-kazan }

![](../abilities/ryusei-kazan.png){ .ability-icon } *Active · Shot · ALT modes*

Fists of magma, two ways. The ALT key changes between the volley, straight ahead, and the rain.

### Ryusei Kazan { #ryusei-kazan-volley }

![](../abilities/ryusei-kazan.png){ .ability-icon } A volley of fists straight ahead, one every 0.1 s. The user can turn while it goes: each fist leaves where they look at that moment.

Awakened, 4 more fists fan out on the sides.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s |
| Damage | 20 (8 fists of 2.5) |
| Hits | 8 fists |
| Range | 10 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">20 (+10)</span> (8 fists of 2.5) |
| Hits | <span class="awk-v">12 fists</span>, 8 at most on the same foe |
| Range | 10 blocks |
| Armor ignored | 50 % |

</div>

- These fists leave no puddle.

### Ryusei Kazan: Rain { #ryusei-kazan-rain }

![](../abilities/ryusei-kazan-rain.png){ .ability-icon } Fists go up, then rain around the point the user looks at, one every 0.2 s. A circle on the ground shows each place before its fist lands. Every other fist falls on a foe, if one is there.

Awakened, the fists fall from a red disc in the sky, over a wider place. The disc is lit as the user presses, so the rain falls where they looked at that moment.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 1 s |
| Damage | 5 a fist |
| Hits | 10 fists, 4 at most on the same foe (20) |
| Range | 24 blocks |
| Radius | 8 blocks around the point, 2 around each fist |
| Puddles | 1 fist in 3, radius 1.5 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 1 s |
| Damage | <span class="awk-v">5 (+2.5)</span> a fist |
| Hits | <span class="awk-v">14 fists</span>, 4 at most on the same foe (<span class="awk-v">20 (+10)</span>) |
| Range | 24 blocks |
| Radius | <span class="awk-v">11 blocks</span> around the point, 2 around each fist |
| Puddles | 1 fist in 3, radius 1.5 blocks |
| Armor ignored | 50 % |

</div>

- **Press again to stop it.** The fists already in the air still fall. A press in the first half second of the rain does nothing.
- **Under a roof**, the fists come out of the ceiling.
- A giant's rain is never wider than 16 blocks around the point.

## Inugami Guren { #inugami-guren }

![](../abilities/inugami-guren.png){ .ability-icon } *Active · Hound*

A hound's head of magma runs along the ground. It turns toward the nearest foe it sees, bites the first one it reaches, and melts into a puddle.

Awakened, 3 heads leave together, each on its own prey: a foe alone is bitten once.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s |
| Damage | 18 |
| Hounds | 1 |
| Range | 14 blocks |
| Speed | 14 blocks a second |
| Puddle | radius 1.5 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.5 s |
| Damage | <span class="awk-v">18 (+9)</span> a bite |
| Hounds | <span class="awk-v">3</span> |
| Range | 14 blocks |
| Speed | 14 blocks a second |
| Puddle | radius 1.5 blocks, one for each head |
| Armor ignored | 50 % |

</div>

- It climbs one block and goes down three. A higher wall or a deeper drop ends its run.
- It melts into its puddle even when it bites nobody.

## Meigo { #meigo }

![](../abilities/meigo.png){ .ability-icon } *Active · Melee*

The user raises an arm that becomes a claw of magma, and walks slowly for a second. Then the claw goes through the first body in front of them, and leaves a [Magma Wound](../effects.md#magma-wound): **all healing of that foe is halved**.

The claw hurts more the more health its prey has in full, but it never takes more than three quarters of it: a foe at full health does not die of it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1 s, at 60 % of the walking speed |
| Damage | 24, plus 14 % of the foe's Max Health |
| At most | 75 % of the foe's Max Health; 100 on a creature or an NPC |
| Range | 4 blocks |
| Armor ignored | 50 % |
| Magma Wound | 8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Charge | 1 s, at 60 % of the walking speed |
| Damage | <span class="awk-v">24 (+12)</span>, plus <span class="awk-v">14 (+7) %</span> of the foe's Max Health |
| At most | 75 % of the foe's Max Health; 100 on a creature or an NPC |
| Range | <span class="awk-v">6 blocks</span> |
| Armor ignored | 50 % |
| Magma Wound | <span class="awk-v">12 s</span> |

</div>

- **A guard stops it**: a foe turned toward the user, a sword in hand with Busoshoku Haki: Imbuing on, and on guard (crouched, a shield raised, or a guard technique on).
- **A blow breaks it**: a melee blow struck with Busoshoku Haki on, Hardening or Imbuing, while the arm is raised. The whole cooldown starts.
- **The most it takes holds whatever strengthens the blow**: the awakening, Haki or doriki.
- **Size**: a giant's claw reaches farther, but does not hurt more.
- With Busoshoku Haki: Hardening on, it touches a Logia.
- It does not push its prey.

## Kazan Bakuhatsu { #kazan-bakuhatsu }

![](../abilities/kazan-bakuhatsu.png){ .ability-icon } *Active · Zone · ALT modes*

The ground erupts. The ALT key changes between one eruption where the user looks, and all their puddles at once.

### Kazan Bakuhatsu { #kazan-bakuhatsu-eruption }

![](../abilities/kazan-bakuhatsu.png){ .ability-icon } The ground glows where the user looks, then erupts 0.8 s later. It lifts who stands there 3 blocks up, and leaves a pit of lava, which is a [puddle](#puddles).

Awakened, 3 eruptions follow each other in a line, away from the user, 3.8 blocks apart and each higher than the one before.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s, then 0.8 s of glow |
| Damage | 16 |
| Eruptions | 1, 3 blocks high |
| Range | 20 blocks |
| Radius | 2 blocks |
| Puddle | radius 2 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s, then 0.8 s of glow |
| Damage | <span class="awk-v">16 (+8)</span> |
| Eruptions | <span class="awk-v">3</span>, 0.2 s apart, <span class="awk-v">4, 5 and 6 blocks</span> high |
| Range | 20 blocks |
| Radius | 2 blocks each |
| Puddle | radius 2 blocks, one for each |
| Armor ignored | 50 % |

</div>

- A foe takes only one of the three eruptions.
- The user can use the rest of the kit while the ground glows.
- On ground much higher or lower than the first, the next eruptions do not come.

### Bakuretsu Kazan { #bakuretsu-kazan }

![](../abilities/bakuretsu-kazan.png){ .ability-icon } The user puts a hand to the ground, and **all their puddles nearby burst at once**, then cool to black rock. The puddles crack before they burst: that is the warning.

With no puddle near, the ground erupts all around the user instead. On the land of [Shakunetsu Jigoku](#shakunetsu-jigoku), the vein the user looks at bursts too.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.8 s |
| Damage | 10 a puddle, 20 at most on the same foe |
| Range | puddles within 24 blocks |
| Radius | each puddle and 0.5 blocks around it |
| With no puddle | 10, within 4 blocks of the user |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s |
| Charge | 0.8 s |
| Damage | <span class="awk-v">10 (+5)</span> a puddle, <span class="awk-v">20 (+10)</span> at most on the same foe |
| Range | puddles within <span class="awk-v">36 blocks</span> |
| Radius | each puddle and 0.5 blocks around it |
| With no puddle | <span class="awk-v">10 (+5)</span>, within 4 blocks of the user |
| On a vein | <span class="awk-v">10 (+5)</span>, radius 3.5 blocks, up to 32 blocks away |
| Armor ignored | 50 % |

</div>

- A foe standing on two puddles takes both blows at once. A whole [Lava Flow](#lava-flow) is one puddle.
- A vein that burst is black rock for 4 s, then burns again.

## Lava Flow { #lava-flow }

![](../abilities/lava-flow.png){ .ability-icon } *Active · Zone*

The user stamps, and lava runs along the ground in front of them in 2 s. It strikes each foe it reaches once, and stays there as a [puddle](#puddles). Over water, it is a bridge of black rock.

Awakened, it is a river, its head a wave 3 blocks high.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | 4, then [Molten](../effects.md#molten) |
| Range | 10 blocks |
| Width | 3 blocks |
| Height | 1.5 blocks |
| Duration | 8 s, once it has run its way |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">4 (+2)</span>, then [Molten](../effects.md#molten) |
| Range | <span class="awk-v">16 blocks</span> |
| Width | <span class="awk-v">5 blocks</span> |
| Height | <span class="awk-v">3 blocks</span> |
| Duration | <span class="awk-v">12 s</span>, once it has run its way |
| Armor ignored | 50 % |

</div>

- **It counts as one puddle**, however long it is.
- It climbs one block and goes down three. A higher wall or a deeper drop stops it.
- The user can use the rest of the kit while it runs.

## Magma Coating { #magma-coating }

![](../abilities/magma-coating.png){ .ability-icon } *Active · Toggle*

The user's arms and legs turn to magma. Their bare hands hit harder and leave the foe [Molten](../effects.md#molten). Press again to end it.

Awakened, the whole body turns to magma, for as long as the user wants.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s, once it ends |
| Duration | 20 s, or until pressed again |
| Punch Damage | +4 with bare hands |
| Molten | 3 s, at each blow |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s, once it ends |
| Duration | <span class="awk-v">no limit</span>, until pressed again |
| Punch Damage | <span class="awk-v">+4 (+2)</span> with bare hands |
| Molten | 3 s, at each blow |

</div>

- **Bare hands only**: with anything in the main hand, it adds nothing to a blow. Only the part of the blow that is magma ignores half the armor.
- **Arrows melt** before they reach a user on guard (crouched, a shield raised, or a guard technique on). A thrown weapon, such as a trident, does not.
- With Busoshoku Haki: Hardening on, the blow touches a Logia.
- The rest of the kit is used with it on.
- Going under water ends it. So does losing the fruit's power (sea-prism stone).

## You're Next! { #youre-next }

![](../abilities/youre-next.png){ .ability-icon } *Active · Melee*

An uppercut of magma lifts the foe in front of the user, then a straight, half a second later, sends them flying.

Awakened, the fist of the straight is 4 blocks wide, and a puddle stays under the foe it strikes.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s |
| Damage | 16 (uppercut 6, straight 10) |
| Range | 3.5 blocks, 4.5 for the straight |
| Knockback | 6 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">16 (+8)</span> (uppercut 6, straight 10) |
| Range | 3.5 blocks, 4.5 for the straight |
| Width | <span class="awk-v">4 blocks</span>, the straight |
| Knockback | 6 blocks |
| Puddle | <span class="awk-v">radius 3 blocks</span> |
| Armor ignored | 50 % |

</div>

- **One foe at a time**, even awakened. If the uppercut met nobody, the straight can still strike whoever is in front.
- With Busoshoku Haki: Hardening on, both blows touch a Logia.

## Yogan Moguri { #yogan-moguri }

![](../abilities/yogan-moguri.png){ .ability-icon } *Active · Movement · ALT modes*

Two ways to move. The ALT key changes between the dive under the ground and Funka Tobi, the leap.

### Yogan Moguri { #yogan-moguri-dive }

![](../abilities/yogan-moguri.png){ .ability-icon } The user melts into the ground and moves under it, out of sight and out of reach. A red furrow on the surface shows where they are. Press again, or wait, and they burst out: a blow all around, and a puddle.

Awakened, they stay under longer, longer still on their own land, and a small volcano throws them out.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s, once out |
| Duration | 4 s at most |
| Speed | 5.6 blocks a second |
| Damage | 12 as they come out |
| Radius | 2 blocks |
| Puddle | radius 2 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 18 s, once out |
| Duration | <span class="awk-v">6 s</span> at most, <span class="awk-v">8 s</span> on the user's own molten land |
| Speed | 5.6 blocks a second |
| Damage | <span class="awk-v">12 (+6)</span> as they come out |
| Radius | <span class="awk-v">3 blocks</span> |
| Puddle | radius 2 blocks |
| Armor ignored | 50 % |

</div>

- **Where it works**: earth, sand, gravel, rock, ores and magma. Not a floor of planks, not obsidian nor bedrock, and not by water ("No ground to melt into here: stand on earth or rock, away from water").
- **It breaks no block.**
- **A hit before the user is all under** ends the dive.
- A wall they cannot pass brings them out.
- A second press does nothing in the first half second.

### Funka Tobi { #funka-tobi }

![](../abilities/funka-tobi.png){ .ability-icon } A jet of magma throws the user where they look. They land with a blow all around them, and the fall does not hurt them. A circle on the ground shows where they will land.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.1 s |
| Damage | 10 as they land |
| Range | 14 blocks |
| Radius | 3 blocks |
| Armor ignored | 50 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Charge | 0.1 s |
| Damage | <span class="awk-v">10 (+5)</span> as they land |
| Range | <span class="awk-v">20 blocks</span> |
| Radius | 3 blocks |
| Armor ignored | 50 % |

</div>

- It may end on water: the water hardens under the user, from any height.
- The cooldown starts as they leave the ground.
- It leaves no puddle.

<div class="awk-only" markdown>

## Shakunetsu Jigoku { #shakunetsu-jigoku }

![](../abilities/shakunetsu-jigoku.png){ .ability-icon } *Active · Zone · Awakening*

Awakened. After 2 s standing still on the ground, the land around the user melts, in three tiers, and follows them. It lasts 2 minutes, or until they press again. The rest of the kit can be used on it meanwhile.

**Tier 1**, at once: black rock cut by veins of magma. The rock is safe; a foe on a vein burns, 2 health points a second.

**Tier 2**, 3 seconds later: the veins widen, and slow the foes on them by 20 %. The air halves the healing of every foe on the land, rock included. The trees are charred, their leaves gone.

**Tier 3**, 3 seconds after tier 2: three volcanoes rise, one of them taller. Every 5 seconds they throw a rock at up to 3 foes. A circle on the ground shows where each rock lands **0.75 s** before. There are never more than three volcanoes: they follow the user, the farthest one sinking as a new one rises.

**At its end**, by a second press or when its time is up, the veins swell for **0.75 s**, then the whole land bursts, the black rock too: 10 health points to every foe on it.

| Stat | Value |
|---|---|
| Cooldown | 300 s, once it ends |
| Charge | 2 s |
| Duration | 120 s, or until pressed again |
| Radius | 32 blocks (server option `maguLandRadius`) |
| On a vein (tier 1) | 2 a second |
| Speed of foes on a vein (tier 2) | -20 % |
| Healing of foes (tier 2) | halved |
| Volcano's rock (tier 3) | 6, radius 2.5 blocks, up to 3 foes every 5 s, shown 0.75 s before |
| Burst at the end | 10 to every foe on the land, 0.75 s after its warning |

- **The damage is the awakening's own**: the awakened x1.5 does not apply to it.
- **With the rest of the kit**: the land counts as a puddle. [Bakuretsu Kazan](#bakuretsu-kazan) bursts the vein the user looks at, and [Yogan Moguri](#yogan-moguri-dive) lasts 8 s.
- **Pools of lava**: up to four open around the user, one block deep, and the volcanoes' mouths hold lava too. They spare the user and their allies. Each pool smokes for 1 s before it opens.
- **Only one burn at a time**: on a vein, a foe takes the 2 a second of the vein, not [Molten](../effects.md#molten) as well. Bodies immune to fire, and anyone else who has this fruit, do not burn on it.
- **Two rocks never strike the same foe** in one throw. Under a roof, a rock falls from the ceiling.
- **Halved once**: the air and the [Magma Wound](../effects.md#magma-wound) do not add up.
- **How it spreads**: the ground within 8 blocks takes tier 1 at once, then the magma runs out as a wave. As the user moves, new ground is taken. Ground they left far behind does nothing.
- **What turns**: the whole relief and the trees, never what somebody built. Under a roof or in a cave, the ground nearest the user's height is taken too.
- **Ended another way** (sea-prism stone, a net, the fruit lost, death), there is no burst.

**The server options**

- **Radius**: `maguLandRadius` in `config/inorework-server.toml`, 8 to 64 blocks, 32 by default. A giant's land is larger, up to 48 blocks (or the option's own figure if it is higher); a smaller user's is smaller.
- **What stays**: AkumaLib's `logiaAwakeningTerrain` in `config/akumalib-server.toml`. `PERMANENT` (default): the land stays molten, its lava, its volcanoes and its biome included. `TEMPORARY`: everything comes back when it ends. `OFF`: the technique is refused ("Shakunetsu Jigoku is turned off on this server").
- **For this fruit alone**: a line in `logiaAwakeningTerrainFruits`, for example `"inorework:magu_magu_no_mi=TEMPORARY"`.
- The fruit must be awakened ("The fruit must be awakened." otherwise).
- **An NPC's land never stays**, whatever the server lets a player leave.

</div>

## Magma Body { #magma-body }

![](../abilities/magma-body.png){ .ability-icon } *Passive · Logia*

The user's body is magma: ordinary blows go through it, and fire and lava do nothing to it. It is always on.

| Stat | Value |
|---|---|
| Whoever strikes through the body | [Molten](../effects.md#molten), 3 s |
| Water under the steps | hardens, and holds 4 s after the user leaves it |
| Falls that end on the water | 3 blocks at most |

- **Blows go through**: the base mod's Logia body. Haki, sea-prism stone and shockwaves still hit, by the base mod's rules. So does ice: see [Against ice](#against-ice).
- **Whoever strikes it pays**: a melee blow without Haki that goes through the body leaves its striker Molten. A shot does not.
- **Fire and lava do nothing**: no flame, no burn, no harm from magma blocks.
- **Walking on water**: the water hardens under the user's steps, a red crust first, then stone. 4 s after they leave it, it cracks, breaks, and is water again. Crouch to go into the water instead.
- **Falling on water**: it hardens only if the user steps on it, jumps on it, or falls from 3 blocks at most (more for a giant, 1.5 for the smallest). From higher they go in, and must stand somewhere again first. [Funka Tobi](#funka-tobi) may end on it from any height.

## Lava Travel { #lava-travel }

![](../abilities/lava-travel.png){ .ability-icon } *Passive · Movement*

The user swims in lava, in the direction they look, and sees through it. Jump goes up, sneak goes down. At the edge, jump to climb out.

| Stat | Value |
|---|---|
| Speed | 6.5 blocks a second |
| Speed in combat | 4 blocks a second |

- **If their power is cut in the lava** (sea-prism stone, a net, the fruit lost), the lava throws them out onto the nearest free ground, up to 8 blocks away. With none that near, they burn like anyone.

## Magu Immunities { #magu-immunities }

*Passive · Hidden*

The heat of the body, always on. The ability menu does not show it.

- **No effect on the user**: frostbite, candy, candle wax, and the [Molten](../effects.md#molten) of another user.
- **Shorter on the user**: being frozen and being stuck.

## From the original fruit { #from-the-original }

A player or an NPC who ate the base mod's Magu Magu no Mi gets this fruit when they join the world.

- **Same slots**: Dai Funka, Ryusei Kazan, Meigo, Lava Flow and Magma Coating are replaced by the new ones where they were. Bakuretsu Kazan becomes [Kazan Bakuhatsu](#kazan-bakuhatsu), which starts in its Bakuretsu Kazan mode.
- **New**: Inugami Guren, You're Next!, Yogan Moguri, Lava Travel, and Shakunetsu Jigoku once the fruit is awakened.

## NPCs with this fruit

NPCs use the whole kit, one technique at a time. They come into contact and do not keep their distance. Lava does not stop them, and they follow their target over the sea on the hardened water.

- **Hurt and in danger**: under half their health and struck less than 2 s ago, they dive (Yogan Moguri), stay under at least 1.5 s, and come out about 3 blocks from their target.
- **Against a target under half its health**, within 4 blocks (6 awakened): Meigo. An NPC holds its arm up for **1.5 s**, not 1 s: that is the moment to step back or to guard.
- **Bakuretsu Kazan**: when two foes stand on their puddles, or one under half its health. On their molten land, when their target stands on a vein under half its health.
- **A target that flees**, 6 to 14 blocks away: Inugami Guren.
- **A target out of reach on foot**, up high or across a gap, from 4 to 14 blocks (20 awakened): Funka Tobi.
- **Water in the way, or two foes in line**, within 10 blocks: Lava Flow.
- **Within 6 blocks, with bare hands**: Magma Coating.
- **Within 3 blocks**: You're Next!
- **A target that is slowed or stands on a puddle**, within 20 blocks: Kazan Bakuhatsu.
- **Within 10 blocks**: the volley of Ryusei Kazan.
- **From 8 blocks**: the rain on a target that stands still, up to 24 blocks; otherwise Dai Funka, up to 24 blocks (32 awakened).

**Shakunetsu Jigoku**, for an awakened NPC:

- **When**: after 8 s of fight at least, its target in sight within 24 blocks and not running away. It also needs a reason: two foes or more where the land will be, its own health under 60 %, or 20 s of fight.
- **Never** when another NPC within 64 blocks is using its own awakening, nor where creatures may not change blocks.
- It stands still for the 2 s of the cast.
- The land ends 3 s after the last foe has left it.
