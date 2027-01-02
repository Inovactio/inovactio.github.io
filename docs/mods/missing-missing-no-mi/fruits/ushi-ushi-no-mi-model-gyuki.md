---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "gyuki"
  - "ushi ushi"
  - "ushi-oni"
  - "ushi oni"
  - "Five Elders"
  - "Gorosei"
  - "ox"
  - "bull"
  - "spider"
  - "venom"
  - "poison"
  - "gyuki venom"
  - "wall climb"
  - "piercing leg"
  - "leg flurry"
  - "corrosive venom"
  - "ox glare"
  - "spider rotor"
  - "venom orb rain"
  - "venom orb"
  - "mythical zoan"
  - "zoan"
  - "awakening"
  - "awakened"
---

# Ushi Ushi no Mi, Model: Gyuki

![](../fruit-icons/ushi-ushi-no-mi-model-gyuki.png){ .mod-icon }

| | |
|---|---|
| **Type** | Mythical Zoan |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 8: 7 active, 1 passive |
| **Transformations** | [Gyuki Heavy Point](#gyuki-heavy-point), [Gyuki Walk Point](#gyuki-walk-point) |

In 3D, each form as it is and awakened, and an orb of Venom Orb Rain: drag to turn, pinch or click then scroll to zoom. The hybrid is shown on the default skin: in the game it keeps the player's own bust, and both forms take the colours of the player's hair, clothes and skin. The size shown on a model is the whole drawing's, horns, legs and tail included.

<div class="model-viewer" data-models="../../" data-ids="forms/gyuki-heavy-point forms/gyuki-walk-point objects/gyuki-venom-orb"></div>

One of the fruits of the Five Elders: the Gyuki, a giant ox-headed spider full of venom. The hybrid sets the user's own bust, horned like an ox, on the body of a six-legged spider. The whole beast has an ox's head and eight spider legs, more health and harder blows. Both climb walls, and every technique works in either form.

It fights with its legs and its venom. A leg shoots out like a spear, two legs strike the ground and leave a boiling puddle, and orbs of venom rain down far away. The venom goes through armour, wears it down and has no cure but time. **Ox Glare** pushes a foe back and nails them where they stand, and **Spider Rotor** lifts the user off the ground, spinning.

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit. Awakened, it gives no new technique: the forms and the techniques it has grow stronger.

!!! note "About the values"
    The values are those of the fruit's tooltip and ability screen in game, with the default settings, for a user of a man's size. A user whose own body is bigger reaches farther and hits harder; the size the two forms give does not change the figures of the techniques. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): in gold, the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5: `awakenedDamage` in `config/akumalib-server.toml`). The venom has its own x1.5, which that option does not change.

## The whole kit at a glance

- **Forms**: Gyuki Heavy Point (the hybrid), Gyuki Walk Point (the whole beast). Every technique needs one of them and works in both; the beast's blows are harder and most of them reach farther.
- **Moving**: Wall Climb (passive), Spider Rotor (a flight of 8 s).
- **Close**: Piercing Leg (and Leg Flurry), Corrosive Venom.
- **From afar**: Ox Glare (16 blocks), Venom Orb Rain (28 blocks).
- **The venom**: [Gyuki Venom](../effects.md#effect-gyuki-venom) takes 1 health plus 1 % of the victim's max health each second, 10 at most (x1.5 from an awakened user, so 15 at most).
- **The venom and armour**: its bites go through armour, enchantments, Resistance, shields and the body of a Logia. While it lasts it also takes away 20 % of the victim's armour (35 % from an awakened user): 20 armour counts as 16 (13).
- **The venom does not add up**: another contact only keeps the longer of the two times. It does not pass from one body to another. It can kill, and the kill is the user's.
- **What cures the venom**: nothing but time. Milk, honey and the base mod's cures leave it in. The way out is to stop touching it: a leg leaves 2 or 3 s of it, a puddle 4 s once out.
- **Who is immune to the venom**: the undead, spiders, machines (iron golems, Pacifista, Satellites) and anyone the game's own poison cannot touch. They still take the blows.

**What the venom takes**, in health points:

| Victim's max health | Each second | From an awakened user |
|---|---|---|
| 20 | 1.2 | 1.8 |
| 100 | 2 | 3 |
| 250 | 3.5 | 5.25 |
| 900 or more | 10 | 15 |

## Gyuki Heavy Point { #gyuki-heavy-point }

![](../abilities/gyuki-heavy-point.png){ .ability-icon } *Active · Transformation*

Press to take the hybrid form: the user's own bust, with the horns of an ox, on the body of a six-legged spider. Press again to go back. The user keeps their hands, and what they hold.

The hybrid stands 4.5 blocks tall and 2 wide (3 tall crouching). The plain blows of a man in this form reach 6.4 blocks and fall as fast as a man's.

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +25 % |
| Max Health | +20, then +20 % of the total |
| Armor | +16 |
| Toughness | +5 |
| Punch Damage | +13 |
| Knockback Resistance | +50 % |
| Jump Height | +1 |
| Step Height | +0.5 |
| Fall Resistance | +5 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +25 % |
| Max Health | <span class="awk-v">+30</span>, then +20 % of the total |
| Armor | <span class="awk-v">+24</span> |
| Toughness | <span class="awk-v">+7.5</span> |
| Punch Damage | <span class="awk-v">+19.5</span> |
| Knockback Resistance | +50 % |
| Jump Height | +1 |
| Step Height | +0.5 |
| Fall Resistance | +5 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **Health, worked out**: a user of 20 max health has 48 as the hybrid: 20 + 20 = 40, then +20 %. Awakened, 60: 20 + 30 = 50, then +20 %.
- The share of health is kept at each change of form: a user at half their health is still at half after it.
- It climbs one block without jumping. On top of the table, a body this tall jumps higher than a man and falls farther without harm.
- **It needs room**: where the body does not fit, a corridor one block wide for instance, the form is refused. Beside a wall the user is moved a step aside. Going back to a man always works.
- The user can go straight from one form to the other.
- Awakened, both forms wear an arch of black ink behind the head.
- In this form the user cannot get on a horse, a boat or a minecart.

## Gyuki Walk Point { #gyuki-walk-point }

![](../abilities/gyuki-walk-point.png){ .ability-icon } *Active · Transformation*

Press to become the whole beast: an ox's head in its mane, on eight spider legs. Press again to go back. It has more health and armour than the hybrid, runs faster and hits harder. It has no hands: what the user holds is not shown in this form.

The beast is about 9 blocks across, legs included, and 6 high with its horns. The part that can be hit is smaller: 4.5 blocks tall and 3 wide (3.5 tall crouching). The plain blows of a man in this form reach 6.8 blocks, and are slower than a man's.

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +50 % |
| Max Health | +40, then +35 % of the total |
| Armor | +22 |
| Toughness | +8 |
| Punch Damage | +18 |
| Knockback Resistance | +100 % |
| Jump Height | +1.6 |
| Step Height | +1.5 |
| Fall Resistance | +8 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +50 % |
| Max Health | <span class="awk-v">+60</span>, then +35 % of the total |
| Armor | <span class="awk-v">+33</span> |
| Toughness | <span class="awk-v">+12</span> |
| Punch Damage | <span class="awk-v">+27</span> |
| Knockback Resistance | +100 % |
| Jump Height | +1.6 |
| Step Height | +1.5 |
| Fall Resistance | +8 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **Health, worked out**: a user of 20 max health has 81 as the whole beast: 20 + 40 = 60, then +35 %. Awakened, 108: 20 + 60 = 80, then +35 %.
- The share of health is kept at each change of form.
- It needs room, as the hybrid does, and a wider space.
- In this form the user cannot get on a horse, a boat or a minecart.

## Wall Climb { #gyuki-wall-climb }

![](../abilities/gyuki-wall-climb.png){ .ability-icon } *Passive*

In either form the user climbs any wall they walk against. Crouching holds them where they are. Awakened, they climb faster, and hang on to the wall beside them while they strike from it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Climbing speed | 3.6 blocks per second |
| Hangs on while striking | no |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Climbing speed | <span class="awk-v">5 blocks per second</span> |
| Hangs on while striking | <span class="awk-v">yes</span> |

</div>

- The climb wipes out the fall: a user who catches a wall on the way down takes no damage from the height above it.
- It does not climb ceilings, and does nothing in water or during [Spider Rotor](#spider-rotor).
- **Hangs on while striking**: awakened, a user in the air against a wall stays on it for as long as [Piercing Leg](#piercing-leg), Leg Flurry or [Ox Glare](#ox-glare) lasts, wherever they look. They come loose once the gesture is over.

## Piercing Leg { #piercing-leg }

![](../abilities/piercing-leg.png){ .ability-icon } *Active · Melee · two modes*

Two ways to strike with the front legs in one slot; the mode key switches between them (the icon and the name follow). They share one cooldown, as long as that of the mode used, and the mode cannot be changed during a blow. Either form.

### Piercing Leg { #piercing-leg-thrust }

![](../abilities/piercing-leg.png){ .ability-icon } The default mode. The user draws a front leg back, then shoots it straight ahead like a spear. It goes through every foe in its line and part of their armour, and leaves [Gyuki Venom](../effects.md#effect-gyuki-venom) in them.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 22 as the hybrid, 28 as the beast |
| Range | 6 blocks as the hybrid, 8 as the beast (line) |
| Width | 1.2 blocks |
| Armor ignored | 30 % |
| Venom | 3 s |
| Charge | 0.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">22 (+11)</span> as the hybrid, <span class="awk-v">28 (+14)</span> as the beast |
| Range | 6 blocks as the hybrid, 8 as the beast (line) |
| Width | 1.2 blocks |
| Armor ignored | <span class="awk-v">50 %</span> |
| Venom | 3 s |
| Charge | 0.5 s |

</div>

- The leg follows the user's sight, up to 40 degrees up or down, and also reaches a foe at the user's feet.
- **To avoid it**: the leg draws back for half a second first. Its line is narrow: step aside, or put a wall between.
- The cooldown starts at the end of the gesture (0.9 s), and is whole even if it was cut short.
- Busoshoku Haki: Hardening works on it, as on Leg Flurry.

### Leg Flurry { #leg-flurry }

![](../abilities/leg-flurry.png){ .ability-icon } The two front legs stab in turn everything close ahead. Each stab leaves [Gyuki Venom](../effects.md#effect-gyuki-venom), and only the last one pushes back.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 28 as the hybrid, 36 as the beast |
| Hits | 8 of 3.5 (hybrid) or 4.5 (beast) |
| Range | 4.7 blocks as the hybrid, 5.5 as the beast (cone of 60 degrees) |
| Venom | 2 s at each stab |
| Duration | 1.6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">28 (+14)</span> as the hybrid, <span class="awk-v">36 (+18)</span> as the beast |
| Hits | <span class="awk-v">10 of 2.8 (+1.4)</span> (hybrid) or <span class="awk-v">3.6 (+1.8)</span> (beast) |
| Range | 4.7 blocks as the hybrid, 5.5 as the beast (cone of 60 degrees) |
| Venom | 2 s at each stab |
| Duration | 1.6 s |

</div>

- The damage above is that of all the stabs together. Awakened, there are more of them for the same total, before the bonus.
- **To avoid it**: get out of the cone, to the side or behind. Each stab missed is a stab not taken.
- Leaving the form ends it.

## Corrosive Venom { #corrosive-venom }

![](../abilities/corrosive-venom.png){ .ability-icon } *Active · Area*

The user raises both front legs and strikes the ground ahead. The shock hurts every foe standing there and throws them up a little. A puddle of boiling venom stays: it slows every foe in it by 15 % and keeps [Gyuki Venom](../effects.md#effect-gyuki-venom) in them. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | 12 as the hybrid, 16 as the beast |
| Range | lands 3.6 blocks ahead as the hybrid, 5.9 as the beast |
| Radius | 4 blocks as the hybrid, 5.5 as the beast |
| Puddle | 6 s |
| Slowed in the puddle | 15 % |
| Venom once out of the puddle | 4 s |
| Charge | 0.6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Damage | <span class="awk-v">12 (+6)</span> as the hybrid, <span class="awk-v">16 (+8)</span> as the beast |
| Range | lands 3.6 blocks ahead as the hybrid, 5.9 as the beast |
| Radius | <span class="awk-v">5 blocks</span> as the hybrid, <span class="awk-v">7</span> as the beast |
| Puddle | <span class="awk-v">8 s</span> |
| Slowed in the puddle | 15 % |
| Venom once out of the puddle | 4 s |
| Charge | 0.6 s |

</div>

- It must be used from the ground. If the user leaves the ground during the gesture, the blow waits for them to touch it again; if it never falls, the cooldown is only 0.5 s.
- **To avoid it**: the shock and the puddle only touch those on the ground. A foe in the air is spared by both.
- Before a wall it lands short of it.
- A user has one puddle at a time: a new one takes the place of the old. It goes if the user dies, leaves the world or loses the fruit.
- Allies are spared, and no block is broken.

## Ox Glare { #ox-glare }

![](../abilities/ox-glare.png){ .ability-icon } *Active · Hold*

The user lowers their head and their eyes light up. Then the foe they look at is hurt, pushed back six blocks and nailed where they stand: they cannot walk, swim or jump. The weaker the foe is next to the user, the longer it lasts. Awakened, it takes up to five foes ahead. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Cooldown with no blow | 3 s |
| Damage | 6 as the hybrid, 8 as the beast |
| Range | 16 blocks |
| Targets | 1, the one looked at |
| Pushed back | 6 blocks |
| Hold | up to 4 s, see below |
| Respite | 8 s |
| Charge | 0.6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Cooldown with no blow | 3 s |
| Damage | <span class="awk-v">6 (+3)</span> as the hybrid, <span class="awk-v">8 (+4)</span> as the beast |
| Range | 16 blocks |
| Targets | <span class="awk-v">up to 5, in a cone of 60 degrees</span> |
| Pushed back | 6 blocks |
| Hold | up to 4 s, see below |
| Respite | 8 s |
| Charge | 0.6 s |

</div>

**How long it holds**, by the doriki of the two. Each counts for at least 800. The awakening and the user's size do not lengthen it.

| The foe, next to the user | Held for | With a user of 4,000 doriki |
|---|---|---|
| 4 times weaker, or more | 4 s | 1,000 or less |
| 3 times weaker | 3.6 s | 1,333 |
| 2 times weaker | 3 s | 2,000 |
| 1.5 times weaker | 2.6 s | 2,667 |
| As strong | 2 s | 4,000 |
| 2 times stronger | 1 s | 8,000 |
| 3 times stronger | 0.65 s | 12,000 |
| 4 times stronger, or more | not held | 16,000 or more |
| A creature without doriki | 3 s | |

- **What a held foe can still do**: turn, strike, guard and use any technique that does not move them. Dashes and leaps are refused, and so is getting on a mount; a foe who was riding is taken off. A push still moves them.
- **How to get free**: land any hit on the user. A fist, a weapon, an arrow or a technique all count, even if the user guards or dodges it. The damage of Thorns does not count.
- **The respite**: once free, a foe cannot be held again for 8 s, by this Gyuki or by any other. The glare still hurts them and pushes them back.
- **To avoid it**: hide behind a block, or get more than 20 blocks away, before the eyes have been lit for 0.6 s. If nobody is left, no blow falls and the cooldown is 3 s.
- A foe who flies is hurt and pushed, but not held. One caught in the middle of a jump is held. A blow that deals no damage neither pushes nor holds.
- There is no limit of size and no exception for bosses: giants and bosses are held as the table says.
- It needs a foe in sight: with none, it is refused and costs nothing.
- The hold ends if the user dies, leaves the world or loses the fruit.
- It cannot be used while the user's orbs of [Venom Orb Rain](#venom-orb-rain) are falling, and the rain cannot be started while a foe is held.

## Spider Rotor { #spider-rotor }

![](../abilities/spider-rotor.png){ .ability-icon } *Active · Flight*

The user flattens their legs, rises three blocks and flies while spinning. The legs hurt every foe they pass over and push them aside. The user flies where they look, with the movement keys, and hovers when no key is held. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | 6 a pass, 24 in all on one foe |
| Hits | up to 4 passes on each foe, 0.5 s apart |
| Radius | 5.8 blocks as the hybrid, 9 as the beast |
| Venom | none |
| Speed | 6 blocks per second |
| Highest over the ground | 12 blocks |
| Duration | 8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | <span class="awk-v">6 (+3)</span> a pass, <span class="awk-v">24 (+12)</span> in all on one foe |
| Hits | up to 4 passes on each foe, 0.5 s apart |
| Radius | 5.8 blocks as the hybrid, 9 as the beast |
| Venom | <span class="awk-v">2 s at each pass</span> |
| Speed | <span class="awk-v">7 blocks per second</span> |
| Highest over the ground | 12 blocks |
| Duration | <span class="awk-v">10 s</span> |

</div>

- The venom of the awakened flight is [Gyuki Venom](../effects.md#effect-gyuki-venom).
- Over water the height is counted from the surface.
- **The user has no other weapon in flight**: no plain blow, no other technique, no item. They can still end what already runs, their form for instance, and open a door.
- **How to bring it down**: any shot that hurts the user ends the flight, an arrow for instance. A plain blow does not. Water, sea prism stone nearby and whatever holds the user in place end it too.
- Pressing again, or leaving the form, ends it. The cooldown starts at the end of the flight and is always whole.
- The landing never hurts.
- It cannot start in water, nor while the user is held in place.
- The legs push a foe two blocks aside. They do not strike through walls, and spare allies. A pass that deals no damage is not counted among the four.

## Venom Orb Rain { #venom-orb-rain }

![](../abilities/venom-orb-rain.png){ .ability-icon } *Active · Projectile*

The user rears up while venom gathers in the hybrid's hands or in the beast's mouth, then throws orbs of it high around the spot they aim at. A circle on the ground shows where each one will land. The orbs burst, hurt every foe in the circle and leave small puddles of [Gyuki Venom](../effects.md#effect-gyuki-venom). Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Cooldown when cut short before the first orb | 3 s |
| Damage | 16 an orb as the hybrid, 18 as the beast |
| Hits | 3 orbs at most on the same foe: 48 as the hybrid, 54 as the beast |
| Orbs | 5 as the hybrid, 6 as the beast, one every 0.15 s |
| Range | 28 blocks |
| Radius | 3 blocks for each orb |
| Farthest orbs from the spot | 5 blocks |
| Warning | the circle shows 1.5 s before the orb lands |
| Puddles | 5 s, 2 blocks of radius |
| Slowed in a puddle | 15 % |
| Venom once out of a puddle | 4 s |
| Charge | 1.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Cooldown when cut short before the first orb | 3 s |
| Damage | <span class="awk-v">16 (+8)</span> an orb as the hybrid, <span class="awk-v">18 (+9)</span> as the beast |
| Hits | 3 orbs at most on the same foe: <span class="awk-v">48 (+24)</span> as the hybrid, <span class="awk-v">54 (+27)</span> as the beast |
| Orbs | <span class="awk-v">8 in either form</span>, one every 0.15 s |
| Range | 28 blocks |
| Radius | 3 blocks for each orb |
| Farthest orbs from the spot | <span class="awk-v">7 blocks</span> |
| Warning | the circle shows 1.5 s before the orb lands |
| Puddles | 5 s, 2 blocks of radius |
| Slowed in a puddle | 15 % |
| Venom once out of a puddle | 4 s |
| Charge | 1.2 s |

</div>

- The spot is settled when the first orb leaves. The first, third and fifth orbs land close to it (about 2 blocks), the others farther out.
- **To avoid it**: leave the circles, or take cover. The bursts do not go through walls.
- **To send an orb back**: a player the Gyuki could hurt strikes when the orb is about to land.
    - They stand within 4 blocks of the orb and press the attack key in its last half second. Striking at the air is enough.
    - Only a fresh press counts, after half a second without attacking: hammering the key or digging does not work. One blow sends back one orb.
    - The orb flies straight where that player looks, for up to 2 s. It hurts the Gyuki and its side, not that player, and leaves no puddle.
    - An orb is sent back only once. Whatever turns shots around, a mirror for instance, sends it back too.
- Under a ceiling the orbs fly lower. An orb bursts on a block in its way, and in its last moments on a foe it meets.
- When it meets another shot, the weaker of the two gives way.
- Blows do not interrupt the user. Leaving the form before the first orb does.
- The orbs in the air vanish if the user dies, leaves the world or loses the fruit. No block is broken.
- It cannot be started while the user holds a foe with [Ox Glare](#ox-glare), and Ox Glare is refused while the orbs fall.

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it:

- **The forms**: the NPC takes the hybrid first, however far its target is. Under 60 % of its health it becomes the whole beast, and stays it to the end of that fight, even if it heals. Where the beast does not fit, it stays the hybrid. It never changes in the middle of a technique.
- **Piercing Leg**: on a target within 7 blocks. It uses Leg Flurry under 4 blocks and the long leg farther. Its aim no longer moves once the leg has left: a step aside avoids it.
- **Corrosive Venom**: on a target within 5 blocks, or on whoever is at its heels when it flees.
- **Ox Glare**: on a target 6 to 14 blocks away. The same rules hold: doriki, a hit to get free, 8 s of respite.
- **Spider Rotor**: only to join a target it cannot reach on foot, or has chased for 5 s without getting within 9 blocks. It lands beside the target, then stays on the ground for at least 5 s.
- **Venom Orb Rain**: its last resort, under half its health, on a target within 28 blocks. The target must be more than 8 blocks away, or at least two targets must be within those 28 blocks.
- **Wall Climb**: it climbs to a target higher than itself, up to 16 blocks away.
- It gives no plain blow while one of its techniques runs.
- Its cooldowns are 1.5 times a player's (`npcCooldownMultiplier`), and it visibly prepares Ox Glare and Venom Orb Rain for 0.5 s more (`npcWindUpTicks`). Both options are in the `[npcPacing]` section of `config/akumalib-server.toml`.
