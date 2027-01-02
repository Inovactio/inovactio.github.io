---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "bakotsu"
  - "uma uma"
  - "horse"
  - "skeleton horse"
  - "bone horse"
  - "Five Elders"
  - "Gorosei"
  - "ice"
  - "frozen"
  - "freeze"
  - "ice sword"
  - "sword"
  - "flash charge"
  - "ice blade"
  - "flying ice slash"
  - "back kick"
  - "bone bite"
  - "frozen gallop"
  - "mythical zoan"
  - "zoan"
  - "awakening"
  - "awakened"
---

# Uma Uma no Mi, Model: Bakotsu

![](../fruit-icons/uma-uma-no-mi-model-bakotsu.png){ .mod-icon }

| | |
|---|---|
| **Type** | Mythical Zoan |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 7: 7 active, 0 passive |
| **Transformations** | [Bakotsu Heavy Point](#bakotsu-heavy-point), [Bakotsu Walk Point](#bakotsu-walk-point) |

In 3D, each form as it is and awakened, and the ice of Flying Ice Slash and of Frozen Gallop: drag to turn, pinch or click then scroll to zoom. The hybrid is shown on the default skin: in the game it keeps the player's own bust. The size shown on a model is the whole drawing's, tail included.

<div class="model-viewer" data-models="../../" data-ids="forms/bakotsu-heavy-point forms/bakotsu-walk-point objects/bakotsu-flying-ice-slash objects/bakotsu-ice-burst"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, as the whole horse at size 1, at real speed.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Walk](../animations/bakotsu-walk.webp){ loading=lazy }
      <figcaption>Walk</figcaption>
    </figure>
    <figure markdown="span">
      ![Gallop](../animations/bakotsu-gallop.webp){ loading=lazy }
      <figcaption>Gallop</figcaption>
    </figure>
    <figure markdown="span">
      ![Flash Charge](../animations/bakotsu-flash-charge.webp){ loading=lazy }
      <figcaption>Flash Charge</figcaption>
    </figure>
    <figure markdown="span">
      ![Ice Blade](../animations/bakotsu-ice-blade.webp){ loading=lazy }
      <figcaption>Ice Blade</figcaption>
    </figure>
    <figure markdown="span">
      ![Ice Blade: Flying Ice Slash](../animations/bakotsu-flying-ice-slash.webp){ loading=lazy }
      <figcaption>Ice Blade: Flying Ice Slash</figcaption>
    </figure>
    <figure markdown="span">
      ![Back Kick](../animations/bakotsu-back-kick.webp){ loading=lazy }
      <figcaption>Back Kick</figcaption>
    </figure>
    <figure markdown="span">
      ![Bone Bite, on a frozen foe](../animations/bakotsu-bone-bite.webp){ loading=lazy }
      <figcaption>Bone Bite, on a frozen foe</figcaption>
    </figure>
    <figure markdown="span">
      ![Frozen Gallop](../animations/bakotsu-frozen-gallop.webp){ loading=lazy }
      <figcaption>Frozen Gallop</figcaption>
    </figure>
    </div>
<!-- /animations -->

One of the fruits of the Five Elders: the Bakotsu, a giant skeleton horse. The hybrid sets the user's own bust on the skeleton of a horse. The whole horse, in a torn hide, is faster, has more health and hits harder. Both climb a block and a half without jumping.

It fights with its speed, a sword and the ice. **Flash Charge** cuts everyone on its way, **Ice Blade** freezes those in front, **Back Kick** throws them far away and **Bone Bite** hurts a frozen foe the most. **Frozen Gallop** charges several times in a row, then bursts the ice under everyone it cut. The user cuts with the sword they hold; without one, the fruit makes a blade of ice.

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit. Awakened, it gives no new technique: the forms and the techniques it has grow stronger.

!!! note "About the values"
    The values are those of the fruit's tooltip and ability screen in game, with the default settings, for a user of a man's size. A user whose own body is bigger reaches farther and hits harder; the size the two forms give does not change the figures of the techniques. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): in gold, the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of this fruit: `awakenedDamage` in `config/akumalib-server.toml`).

## The whole kit at a glance

- **Forms**: Bakotsu Heavy Point (the hybrid), Bakotsu Walk Point (the whole horse). Every technique needs one of them.
- **In either form**: Flash Charge, Ice Blade (and Flying Ice Slash), Back Kick, Frozen Gallop. The whole horse hits harder with them.
- **Whole horse only**: Bone Bite.
- **The sword**: Flash Charge, Ice Blade, Flying Ice Slash and the cuts of Frozen Gallop count the sword in the main hand, up to 6 more damage. [How it counts](#the-sword).
- **The ice**: Ice Blade and the first cut of Frozen Gallop freeze, for 3 s at most. [Who is frozen, for how long, and how to get out](#the-ice).
- **For whoever meets it**: step out of the line of its charges, and stay out of the wide cut in front of it. Whoever is frozen is the one it bites hardest.
- **One technique at a time**: the user cannot start one of the five techniques while another is running.
- **Haki**: with the user's Busoshoku Haki: Imbuing on, the blade and the ice hit a Logia. With Hardening on, Back Kick and Bone Bite do.

## The sword { #the-sword }

The user cuts with the sword they hold, covered in ice for the blow. The whole horse holds it between its teeth.

- **Bare hands**, or an item that is not a sword: the fruit makes a blade of ice for the time of the blow. It adds 6 damage, as much as a diamond sword. The values of this page are those of the blade of ice.
- **A better sword** adds its own damage instead, its enchantments counted, up to 12. That is 6 more damage at most on each cut.
- **A poor sword** costs nothing: it counts for 6 too.
- What the sword adds is part of the damage that the awakening multiplies.
- Back Kick, Bone Bite and the burst of ice of Frozen Gallop do not count the sword.

## The ice { #the-ice }

A frozen foe is under the base mod's **Frozen** effect: they cannot walk, swim, jump, turn or strike. The ice takes 10 health every 2 s, and that bite goes through armour, enchantments, Resistance, shields and the body of a Logia. The awakening does not change it.

**How long it holds** depends on doriki, the user's and the foe's. Each counts for at least 800.

| The foe, next to the user | Frozen | By an awakened user |
|---|---|---|
| 2 times weaker, or more | 3 s | 3 s |
| 1.5 times weaker | 2.6 s | 3 s |
| As strong | 2 s | 2.5 s |
| 1.5 times stronger | 1.35 s | 1.85 s |
| 2 times stronger | 1 s | 1.5 s |
| 3 times stronger | 0.65 s | 1.15 s |
| 4 times stronger, or more | not frozen: Slowness II for 2 s | not frozen: Slowness II for 2 s |
| A creature without doriki | 3 s | 3 s |

- **What the ice takes in all**: 10 health for 1 to 2 s of ice, 20 beyond 2 s.
- **Respite**: once out of the ice, a foe cannot be frozen again for 8 s, by this Bakotsu or another. The cuts still hurt them, and Flying Ice Slash still slows them down.
- **Size and rank do not help**: giants and bosses are frozen by the same rule. Only doriki count.
- **A blow does not break the ice**, and milk does not cure it. A frozen foe takes a little less from the blows, since the ice hardens them.
- **What ends it sooner**: fire, lava and lightning each cut the time left by half. Haoshoku Haki, while it is on, ends its user's ice within a second. Bone Bite and the burst of Frozen Gallop break it too, with their damage.
- **Who the ice does not hold**: the users of the Hie Hie no Mi, of the Gura Gura no Mi and of the fruits of heat (Mera Mera, Magu Magu, Goro Goro, Netsu Netsu), and the user of the [Risu Risu no Mi, Model: Ratatoskr](risu-risu-no-mi-model-ratatoskr.md) in either form. They still take the cut.
- **Who thaws in half the time**: the sea otter forms of the [Rako Rako no Mi](rako-rako-no-mi.md) and whoever wears the Warm Clothes of the [Fuku Fuku no Mi](fuku-fuku-no-mi.md). The user of the Yomi Yomi no Mi too, and what would leave them 1 s or less does not freeze them at all.
- **Water makes it worse**: a foe who stands in water, or is soaked, stays frozen 2 s longer.

## Bakotsu Heavy Point { #bakotsu-heavy-point }

![](../abilities/bakotsu-heavy-point.png){ .ability-icon } *Active · Transformation*

Press to take the hybrid form: the user's own bust on the skeleton of a horse. Press again to go back. The user keeps their hands, and what their race gives them.

The hybrid stands 4 blocks tall and 1.4 wide (3 tall crouching).

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +71 % |
| Max Health | +20, then +10 % of the total |
| Armor | +16 |
| Toughness | +5 |
| Punch Damage | +13 |
| Knockback Resistance | +30 % |
| Jump Height | +1.3 |
| Step Height | +0.9 |
| Fall Resistance | +6 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | <span class="awk-v">+97 %</span> |
| Max Health | <span class="awk-v">+30</span>, then +10 % of the total |
| Armor | <span class="awk-v">+24</span> |
| Toughness | <span class="awk-v">+7.5</span> |
| Punch Damage | <span class="awk-v">+19.5</span> |
| Knockback Resistance | +30 % |
| Jump Height | +1.3 |
| Step Height | +0.9 |
| Fall Resistance | +6 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **Health, worked out**: a user of 20 max health has 44 as the hybrid: 20 + 20 = 40, then +10 %. Awakened, 55: 20 + 30 = 50, then +10 %.
- The share of health is kept at each change of form: a user at half their health is still at half after it.
- It climbs a block and a half without jumping.
- **What a body this tall adds**: the plain blows of a man in this form reach about 5.8 blocks. A big body also walks a little slower, so the +71 % of the hybrid make it 60 % faster than a man: about 9 blocks per second at a run, where a man does 5.6. Awakened, 84 % faster, 10.3 blocks per second.
- **It needs room**: where the body does not fit, the form is refused. Beside a wall the user is moved a step aside. It goes through a passage 2 blocks wide and, crouching, 3 blocks high. Going back to a man always works.
- In this form the user cannot get on a horse, a boat or a minecart.
- The user can go straight from one form to the other.
- Awakened, both forms wear an arch of black ink behind the head.

## Bakotsu Walk Point { #bakotsu-walk-point }

![](../abilities/bakotsu-walk-point.png){ .ability-icon } *Active · Transformation*

Press to become the whole horse, a giant skeleton in a torn hide. Press again to go back. It is the faster of the two forms, with more health and armour and harder blows. It has no hands: it holds the item of the main hand between its teeth. Bone Bite works only in it.

The horse is 4 blocks high to the top of its skull. The part that can be hit is smaller: 3.4 blocks tall and 1.4 wide (2.5 tall crouching).

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +129 % |
| Max Health | +30, then +20 % of the total |
| Armor | +18 |
| Toughness | +6 |
| Punch Damage | +16 |
| Knockback Resistance | +50 % |
| Jump Height | +1.8 |
| Step Height | +0.9 |
| Fall Resistance | +10 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | <span class="awk-v">+163 %</span> |
| Max Health | <span class="awk-v">+45</span>, then +20 % of the total |
| Armor | <span class="awk-v">+27</span> |
| Toughness | <span class="awk-v">+9</span> |
| Punch Damage | <span class="awk-v">+24</span> |
| Knockback Resistance | +50 % |
| Jump Height | +1.8 |
| Step Height | +0.9 |
| Fall Resistance | +10 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **Health, worked out**: a user of 20 max health has 60 as the whole horse: 20 + 30 = 50, then +20 %. Awakened, 78: 20 + 45 = 65, then +20 %.
- The share of health is kept at each change of form.
- It climbs a block and a half without jumping.
- **What a body this big adds**: the plain blows of a man in this form reach about 5.5 blocks, and are slower than a man's. A big body also walks a little slower, so the +129 % of the horse make it a little over twice as fast as a man: 12 blocks per second at a run. Awakened, 13.8.
- It needs room as the hybrid does, goes through the same passages, and cannot get on a horse, a boat or a minecart.

## Flash Charge { #flash-charge }

![](../abilities/flash-charge.png){ .ability-icon } *Active · Dash*

The user scrapes the ground with a hoof, then charges straight ahead and cuts every foe on the way with their blade. The charge follows the user's look a little. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 18 as the hybrid, 20 as the whole horse |
| With a better sword | up to 6 more |
| Range | 14 blocks as the hybrid, 18 as the whole horse |
| Width | 2.5 blocks |
| Speed | 28 blocks per second as the hybrid, 36 as the whole horse |
| Charge | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">18 (+9)</span> as the hybrid, <span class="awk-v">20 (+10)</span> as the whole horse |
| With a better sword | up to <span class="awk-v">6 (+3)</span> more |
| Range | <span class="awk-v">18 blocks</span> as the hybrid, <span class="awk-v">22</span> as the whole horse |
| Width | 2.5 blocks |
| Speed | 28 blocks per second as the hybrid, 36 as the whole horse |
| Charge | 0.4 s |

</div>

- Each foe is cut once. The charge does not push or freeze them, and it spares the user's allies.
- **What it crosses**: a hole up to 5 blocks wide.
- **What stops it**: a wall, which does not hurt the user, water, and the edge of a drop of more than 6 blocks.
- It cannot be stopped by a second press. Leaving the form ends it.
- The cooldown starts at the end of the charge. The user then slides for 0.3 s, and cannot start another technique meanwhile.
- **How to avoid it**: the scrape of the hoof is the warning. Step aside, or put a wall or water between you and the user: the charge turns only slowly.
- Busoshoku Haki: Imbuing on: hits Logia.

## Ice Blade { #ice-blade }

![](../abilities/ice-blade.png){ .ability-icon } *Active · Melee · two modes*

The user covers their sword in ice and strikes: a wide cut that freezes, or a crescent of ice that flies far. Two modes in one slot, and the mode key switches between them (the icon and the name follow), but not in the middle of a blow. They share one cooldown, that of the mode used. Either form.

### Ice Blade { #ice-blade-cut }

![](../abilities/ice-blade.png){ .ability-icon } The default mode. The user cuts every foe in front of them, and the ice freezes those it cuts.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 20 as the hybrid, 22 as the whole horse |
| With a better sword | up to 6 more |
| Range | 5.5 blocks as the hybrid, 5 as the whole horse |
| Arc | 100° |
| Charge | 0.4 s |
| Frozen | 2 s with the same doriki, 3 s at most |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">20 (+10)</span> as the hybrid, <span class="awk-v">22 (+11)</span> as the whole horse |
| With a better sword | up to <span class="awk-v">6 (+3)</span> more |
| Range | 5.5 blocks as the hybrid, 5 as the whole horse |
| Arc | 100° |
| Charge | 0.4 s |
| Frozen | <span class="awk-v">2.5 s</span> with the same doriki, 3 s at most |

</div>

- The cut follows the user's look, up to 45° up or down.
- The bites of the ice come on top of the damage above: 10 health every 2 s. [All about the ice](#the-ice).
- **How to avoid it**: step back out of its reach or go round to the user's back while the ice covers the blade.
- Busoshoku Haki: Imbuing on: hits Logia.

### Flying Ice Slash { #flying-ice-slash }

![](../abilities/flying-ice-slash.png){ .ability-icon } The user swings their blade upwards and sends a crescent of ice straight ahead. It goes through every foe on the way and slows them down. It never freezes.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 15 as the hybrid, 17 as the whole horse |
| With a better sword | up to 6 more |
| Range | 18 blocks |
| Width | 3 blocks |
| Speed | 28 blocks per second |
| Charge | 0.5 s |
| Slowness II | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">15 (+7.5)</span> as the hybrid, <span class="awk-v">17 (+8.5)</span> as the whole horse |
| With a better sword | up to <span class="awk-v">6 (+3)</span> more |
| Range | 18 blocks |
| Width | <span class="awk-v">4.5 blocks</span> |
| Speed | 28 blocks per second |
| Charge | 0.5 s |
| Slowness II | 3 s |

</div>

- Each foe is cut once.
- It breaks on the first block it meets: a wall is a good shelter. When it meets another shot, the weaker of the two gives way.
- Busoshoku Haki: Imbuing on: hits Logia.

## Back Kick { #back-kick }

![](../abilities/back-kick.png){ .ability-icon } *Active · Melee*

The horse body wheels round and kicks with both hind hooves where the user looks. Every foe in front of the user is hurt and sent flying, a frozen one too. The user's own view does not turn. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 16 as the hybrid, 18 as the whole horse |
| Range | 4.5 blocks |
| Arc | 70° |
| Pushed back | 9 blocks |
| Charge | 0.35 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">16 (+8)</span> as the hybrid, <span class="awk-v">18 (+9)</span> as the whole horse |
| Range | 4.5 blocks |
| Arc | 70° |
| Pushed back | <span class="awk-v">12 blocks</span> |
| Charge | 0.35 s |

</div>

- A frozen foe flies as far and stays in the ice. A wall stops whoever is thrown.
- A giant four times a man's size is thrown half as far.
- The sword does not count.
- **How to avoid it**: it strikes where the user looks, not behind them. Their back is the safe side.
- Busoshoku Haki: Hardening on: hits Logia.

## Bone Bite { #bone-bite }

![](../abilities/bone-bite.png){ .ability-icon } *Active · Melee*

The horse's long neck shoots out and its jaws snap shut on one foe: the one the user looks at, or else the nearest in front. A frozen foe takes half as much again, whoever froze them, and the ice around them breaks. Whole horse only.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 20 |
| Damage to a frozen foe | 30 |
| Range | 5 blocks |
| Charge | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Damage to a frozen foe | <span class="awk-v">30 (+15)</span> |
| Range | 5 blocks |
| Charge | 0.4 s |

</div>

- The sword does not count.
- The bite frees its victim from the ice, and their respite of 8 s starts there.
- **How to avoid it**: move out of its reach, or to the user's side. The jaws shut 0.4 s after they open.
- Busoshoku Haki: Hardening on: hits Logia.

## Frozen Gallop { #frozen-gallop }

![](../abilities/frozen-gallop.png){ .ability-icon } *Active · Dash*

The user rears up, then charges four times in a row (five awakened), each time where they look, and cuts every foe on the way. The first cut freezes as Ice Blade does. At the end a hoof strikes the ground and the ice bursts under everyone who was cut. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Charges | 4 |
| Damage of a cut | 12 as the hybrid, 14 as the whole horse |
| With a better sword | up to 6 more on each cut |
| Cuts per foe | 2 at most in all |
| Damage of the burst | 14 as the hybrid, 16 as the whole horse |
| Range | 12 blocks for each charge as the hybrid, 14 as the whole horse |
| Width | 2.5 blocks |
| Charge | 0.6 s |
| Frozen | 2 s with the same doriki, 3 s at most |
| Band of frost | 20 % slower on it, for 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Charges | <span class="awk-v">5</span> |
| Damage of a cut | <span class="awk-v">12 (+6)</span> as the hybrid, <span class="awk-v">14 (+7)</span> as the whole horse |
| With a better sword | up to <span class="awk-v">6 (+3)</span> more on each cut |
| Cuts per foe | 2 at most in all |
| Damage of the burst | <span class="awk-v">14 (+7)</span> as the hybrid, <span class="awk-v">16 (+8)</span> as the whole horse |
| Range | 12 blocks for each charge as the hybrid, 14 as the whole horse |
| Width | 2.5 blocks |
| Charge | 0.6 s |
| Frozen | <span class="awk-v">2.5 s</span> with the same doriki, 3 s at most |
| Band of frost | 20 % slower on it, for 3 s |

</div>

- **On one foe**: 38 at most as the hybrid, 44 as the whole horse (two cuts and the burst), without a better sword. Awakened, 57 and 66. The bites of the ice come on top.
- **Each charge** goes straight and lasts 0.45 s: about 27 blocks per second as the hybrid, 31 as the whole horse. The user has 0.3 s to turn before the next one.
- **The burst** comes 0.5 s after the last charge. It strikes everyone who was cut, wherever they are by then, frozen or not, and frees them from the ice. The user cannot start another technique until 0.8 s after the last charge.
- **What stops a charge**: a wall, water, or the edge of a drop of more than 6 blocks. The next one starts all the same. A hole up to 5 blocks wide is crossed.
- **Stopping sooner**: press again once the user has stopped rearing. The ice bursts under those already cut, and the whole cooldown runs.
- **The band of frost** stays 3 s where the horse went, about 2 blocks wide. Foes standing on it are 20 % slower, until 0.5 s after they leave it. It changes no block, and allies are spared.
- If the user dies or leaves the form before the burst, there is no burst.
- **How to avoid it**: the user rears up first, for 0.6 s. Leave the line they look along, and move again between two charges. Whoever was never cut takes nothing from the burst.
- Busoshoku Haki: Imbuing on: hits Logia.

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it:

- **The forms**: the NPC takes the hybrid first, however far its target is. Under 60 % of its health it becomes the whole horse, and stays it to the end of that fight, even if it heals. Where the horse does not fit, it stays the hybrid. It never changes in the middle of a technique.
- **It fights by charges**: after about 2.5 s beside its target it runs off to about 10 blocks, then comes back. It does not leave again for 3 s, and stays if it has nowhere to go.
- **Flash Charge**: on a target 7 to 14 blocks away as the hybrid, 7 to 16 as the whole horse or once awakened. The target must be at about the same height, with clear, dry ground all the way.
- **Ice Blade**: the cut within 5 blocks, Flying Ice Slash from 6 to 16 blocks. The crescent leaves for where the target was 0.2 s before: a step aside avoids it.
- **Back Kick**: within 4 blocks, when the NPC is under half its health or its other close techniques are not ready. Never on a frozen target.
- **Bone Bite**: as the whole horse, within 4.5 blocks, on a frozen target, or when Ice Blade is not ready.
- **Frozen Gallop**: against at least two targets within 12 blocks, or once it is under half its health, on a target 2 to 12 blocks away with clear, dry ground all the way.
- It gives no plain blow while one of its techniques runs.
- Its forms are slower than a player's: Speed +45 % as the hybrid and +85 % as the whole horse, awakened too.
- Its cooldowns are 1.5 times a player's (`npcCooldownMultiplier`), and at least 2 s pass between the starts of two techniques (`npcAbilityGapTicks`). Both options are in the `[npcPacing]` section of `config/akumalib-server.toml`.
