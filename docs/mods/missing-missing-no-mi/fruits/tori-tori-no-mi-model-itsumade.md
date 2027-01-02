---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "itsumade"
  - "tori tori"
  - "bird"
  - "giant bird"
  - "snake tail"
  - "Five Elders"
  - "Gorosei"
  - "fire"
  - "fire breath"
  - "fireball"
  - "flight"
  - "piercing ray"
  - "sweeping ray"
  - "fire spit"
  - "skewer dive"
  - "saw bite"
  - "serpent lash"
  - "until when"
  - "mythical zoan"
  - "zoan"
  - "awakening"
  - "awakened"
---

# Tori Tori no Mi, Model: Itsumade

![](../fruit-icons/tori-tori-no-mi-model-itsumade.png){ .mod-icon }

| | |
|---|---|
| **Type** | Mythical Zoan |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 8: 7 active, 1 passive (1 hidden, not in the ability menu) |
| **Transformations** | [Itsumade Heavy Point](#itsumade-heavy-point), [Itsumade Fly Point](#itsumade-fly-point) |

In 3D, each form as it is and awakened, and a ball of Fire Spit: drag to turn, pinch or click then scroll to zoom. The hybrid is shown on the default skin: in the game it keeps the player's own body. The size shown on a model is that of the form on the ground, tail included.

<div class="model-viewer" data-models="../../" data-ids="forms/itsumade-heavy-point forms/itsumade-fly-point objects/itsumade-fire-ball"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, as the whole bird at size 1, at real speed.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Piercing Ray](../animations/itsumade-piercing-ray.webp){ loading=lazy }
      <figcaption>Piercing Ray</figcaption>
    </figure>
    <figure markdown="span">
      ![Piercing Ray: Sweeping Ray](../animations/itsumade-sweeping-ray.webp){ loading=lazy }
      <figcaption>Piercing Ray: Sweeping Ray</figcaption>
    </figure>
    <figure markdown="span">
      ![Piercing Ray: Fire Spit](../animations/itsumade-fire-spit.webp){ loading=lazy }
      <figcaption>Piercing Ray: Fire Spit</figcaption>
    </figure>
    <figure markdown="span">
      ![Skewer Dive](../animations/itsumade-skewer-dive.webp){ loading=lazy }
      <figcaption>Skewer Dive</figcaption>
    </figure>
    <figure markdown="span">
      ![Saw Bite](../animations/itsumade-saw-bite.webp){ loading=lazy }
      <figcaption>Saw Bite</figcaption>
    </figure>
    <figure markdown="span">
      ![Serpent Lash](../animations/itsumade-serpent-lash.webp){ loading=lazy }
      <figcaption>Serpent Lash</figcaption>
    </figure>
    <figure markdown="span">
      ![Until When?](../animations/itsumade-until-when.webp){ loading=lazy }
      <figcaption>Until When?</figcaption>
    </figure>
    </div>
<!-- /animations -->

One of the fruits of the Five Elders: the Itsumade, a giant bird with a snake's body and a saw-toothed beak. The hybrid keeps the user's own body, four blocks tall, with two great wings and a long tail. The whole bird has more health, flies faster and hits harder, but its long tail can be struck.

It fights from the sky and with its fire. **Piercing Ray** shoots a thin ray through everyone in its line, sweeps the ground or spits fireballs. **Skewer Dive** throws the user beak first through their foes, and **Serpent Lash** drives away whoever comes close. With **Until When?** the user stops, cries out, then breathes a great ray that melts the ground: one second later its whole line bursts and leaves a trench.

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit. Awakened, it gives no new technique: the forms and the techniques it has grow stronger.

!!! note "About the values"
    The values are those of the fruit's tooltip and ability screen in game, with the default settings, for a user of a man's size. A user whose own body is bigger reaches farther and hits harder; the size the two forms give does not change the figures of the techniques. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): in gold, the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of this fruit: `awakenedDamage` in `config/akumalib-server.toml`).

## The whole kit at a glance

- **Forms**: Itsumade Heavy Point (the hybrid), Itsumade Fly Point (the whole bird). Every technique needs one of them.
- **In either form**: Itsumade Flight, Piercing Ray (and Sweeping Ray, Fire Spit), Skewer Dive, Serpent Lash, Until When?. The whole bird hits harder, and reaches farther with most of them.
- **Whole bird only**: Saw Bite.
- **On the ground or in flight**: every technique works in both.
- **The fire**: every breath sets the foes it hurts on fire for 4 s. It is ordinary fire. No breath breaks a block or leaves a fire block behind.
- **Water puts the breath out**: Piercing Ray, its two other modes and Until When? cannot start in water, and end there.
- **For whoever meets it**: put a wall between, strike the bird's tail, and step aside when the beak glows or the wings fold.
- **One technique at a time**: the user cannot start one of the five techniques while another is running.

## Itsumade Heavy Point { #itsumade-heavy-point }

![](../abilities/itsumade-heavy-point.png){ .ability-icon } *Active · Transformation*

Press to take the hybrid form: the user's own body, much taller, with two great wings and the long tail of the itsumade. Press again to go back. The user keeps their hands, and what their race gives them. In this form they can [fly](#itsumade-flight).

The hybrid stands 4 blocks tall and about 1 wide (3 tall crouching). The wings and the tail are only drawn: nothing strikes them.

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +15 % |
| Max Health | +20, then +10 % of the total |
| Armor | +16 |
| Toughness | +5 |
| Punch Damage | +13 |
| Knockback Resistance | +30 % |
| Step Height | +0.5 |
| Fall Resistance | +500 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +15 % |
| Max Health | <span class="awk-v">+30</span>, then +10 % of the total |
| Armor | <span class="awk-v">+24</span> |
| Toughness | <span class="awk-v">+7.5</span> |
| Punch Damage | <span class="awk-v">+19.5</span> |
| Knockback Resistance | +30 % |
| Step Height | +0.5 |
| Fall Resistance | +500 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **Health, worked out**: a user of 20 max health has 44 as the hybrid: 20 + 20 = 40, then +10 %. Awakened, 55: 20 + 30 = 50, then +10 %.
- The share of health is kept at each change of form: a user at half their health is still at half after it.
- It never takes fall damage, and climbs one block without jumping.
- **What a body this tall adds**: the plain blows reach farther than a man's, and fall as fast as his. A big body also walks a little slower, so the hybrid goes about 8 % faster than a man on foot, not 15 %.
- **It needs room**: where the body does not fit, the form is refused. Beside a wall the user is moved aside, by 2 blocks at most. Going back to a man always works.
- The user can go straight from one form to the other.
- In this form the user cannot get on a horse, a boat or a minecart.
- Awakened, both forms wear an arch of black ink behind the head.

## Itsumade Fly Point { #itsumade-fly-point }

![](../abilities/itsumade-fly-point.png){ .ability-icon } *Active · Transformation*

Press to become the whole bird, 5 blocks high to the top of its head, with a snake's tail about 9 blocks long. Press again to go back. It has more health and armour than the hybrid, [flies](#itsumade-flight) faster and hits harder. It has no hands: it holds the item in its beak. Saw Bite works only in this form.

The part of the body that can be hit is 4.4 blocks tall and 1.6 wide. It is 2.6 tall crouching, and 2.6 tall in flight.

<div class="awk-n" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +20 % |
| Max Health | +30, then +20 % of the total |
| Armor | +18 |
| Toughness | +6 |
| Punch Damage | +16 |
| Knockback Resistance | +40 % |
| Step Height | +1.5 |
| Fall Resistance | +500 |

</div>

<div class="awk-a" markdown>

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +20 % |
| Max Health | <span class="awk-v">+45</span>, then +20 % of the total |
| Armor | <span class="awk-v">+27</span> |
| Toughness | <span class="awk-v">+9</span> |
| Punch Damage | <span class="awk-v">+24</span> |
| Knockback Resistance | +40 % |
| Step Height | +1.5 |
| Fall Resistance | +500 |
| Regen Rate | <span class="awk-v">+0.5</span> |

</div>

- **Its tail can be struck**: four places along it take the blows, the last one 8.8 blocks behind the bird. A blow there hurts as much as one on the body. An area that covers several of them, or the body too, counts once.
- The tail follows the way the bird went, and hangs under it when it hovers. The user's own techniques never hurt it.
- **Health, worked out**: a user of 20 max health has 60 as the whole bird: 20 + 30 = 50, then +20 %. Awakened, 78: 20 + 45 = 65, then +20 %.
- The share of health is kept at each change of form.
- It never takes fall damage, and climbs walls two blocks high without jumping.
- **What a body this big adds**: the plain blows reach farther than a man's, and are slower than his. A big body also walks a little slower, so the bird goes about 10 % faster than a man on foot, not 20 %.
- It needs room as the hybrid does, and cannot get on a horse, a boat or a minecart.

## Itsumade Flight { #itsumade-flight }

*Passive*

!!! info "Hidden ability"
    It does not appear in the ability menu.

Requires Itsumade Heavy Point or Itsumade Fly Point to be active.

Jump twice to take off, jump twice again to land. In the air the user goes where they look with the forward key, and hovers when no key is held. The awakening does not change it.

| Stat | Value |
|---|---|
| Speed when sprinting | 17 blocks per second as the hybrid, 22 as the whole bird |
| Speed without sprinting | 12 blocks per second as the hybrid, 16 as the whole bird |

- It does not leave at full speed: it gathers it little by little.
- **Breathing fire slows it**: the user flies half as fast from the press of [Piercing Ray](#piercing-ray), whatever its mode, to its last shot. [Until When?](#until-when) makes them hover.
- **How to bring it down**: whatever holds the user in place ends the flight. So does leaving the form.
- The landing never hurts.

## Piercing Ray { #piercing-ray }

![](../abilities/piercing-ray.png){ .ability-icon } *Active · Ray · three modes*

Three ways to breathe fire in one slot; the mode key switches between them (the icon and the name follow). They share one cooldown of 10 s. The mode cannot be changed during a breath, and a second press does nothing. Either form.

- The cooldown starts at the end of the gesture, and is whole even if the breath was cut short.
- **Water**: the breath is refused in water and stops if the user enters it. The message is "The water puts the fire out".
- A block stops the fire, and so does the surface of the water. No block is broken.
- Allies are spared.
- It is refused during another of the fruit's attacks.

### Piercing Ray { #piercing-ray-line }

![](../abilities/piercing-ray.png){ .ability-icon } The default mode. The fire glows in the beak, then leaves it as a thin ray. It goes through every foe in its line up to the first block, and sets them on fire.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 22 as the hybrid, 28 as the whole bird |
| Range | 40 blocks as the hybrid, 56 as the whole bird (line) |
| Width | 0.6 blocks |
| On fire | 4 s |
| Charge | 0.6 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">22 (+11)</span> as the hybrid, <span class="awk-v">28 (+14)</span> as the whole bird |
| Range | <span class="awk-v">52 blocks</span> as the hybrid, <span class="awk-v">72</span> as the whole bird (line) |
| Width | <span class="awk-v">1.2 blocks</span> |
| On fire | 4 s |
| Charge | 0.6 s |

</div>

- **To avoid it**: the beak glows for 0.6 s first. The ray is thin and leaves all at once: step aside, or put a wall between.
- The range is counted from the user's eyes.
- Busoshoku Haki: Hardening or Imbuing on: hits Logia.

### Sweeping Ray { #sweeping-ray }

![](../abilities/sweeping-ray.png){ .ability-icon } The user sweeps a ray of fire from left to right ahead of them. It hurts every foe it goes over, one behind the other too, and leaves embers where it touches the ground.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 18 as the hybrid, 24 as the whole bird |
| Range | 24 blocks as the hybrid, 32 as the whole bird |
| Arc | 60 degrees |
| Width | 0.75 blocks |
| On fire | 4 s |
| Embers | 3 s, 1 block of radius |
| Charge | 0.5 s, then a sweep of 0.7 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">18 (+9)</span> as the hybrid, <span class="awk-v">24 (+12)</span> as the whole bird |
| Range | 24 blocks as the hybrid, 32 as the whole bird |
| Arc | <span class="awk-v">100 degrees</span> |
| Width | 0.75 blocks |
| On fire | 4 s |
| Embers | 3 s, 1 block of radius |
| Charge | 0.5 s, then a sweep of 0.7 s |

</div>

- Each foe is hurt once in a sweep.
- **The embers** deal no damage of their own: they set every foe who stands in them on fire for 4 s. Allies and those in the air above them are spared.
- There are no embers on water. They vanish if the user dies, leaves the world or loses the fruit.
- **To avoid it**: the ray always starts on the user's left. Get out of the arc or behind a wall, then keep off the embers for 3 s.
- Busoshoku Haki: Hardening or Imbuing on: hits Logia.

### Fire Spit { #fire-spit }

![](../abilities/fire-spit.png){ .ability-icon } The user spits three fireballs one after the other. Each one bursts on the first foe or block it meets, hurts those around and sets them on fire.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 6 a fireball as the hybrid, 8 as the whole bird |
| Fireballs | 3, one every 0.25 s |
| Hits | 3 at most on the same foe: 18 as the hybrid, 24 as the whole bird |
| Range | 40 blocks |
| Radius | 1.5 blocks for each burst |
| Speed | 32 blocks per second |
| On fire | 4 s |
| Charge | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">6 (+3)</span> a fireball as the hybrid, <span class="awk-v">8 (+4)</span> as the whole bird |
| Fireballs | <span class="awk-v">5: three at once, then two more</span>, one every 0.25 s |
| Hits | 3 at most on the same foe: <span class="awk-v">18 (+9)</span> as the hybrid, <span class="awk-v">24 (+12)</span> as the whole bird |
| Range | 40 blocks |
| Radius | 1.5 blocks for each burst |
| Speed | 32 blocks per second |
| On fire | 4 s |
| Charge | 0.4 s |

</div>

- The fireballs fly straight. Awakened, the two extra ones leave with the first, 12 degrees to each side of it.
- The bursts do not go through walls, do not push and break no block.
- **To send one back**: whatever turns shots around works on them. A fireball sent back hurts the one who spat it.
- When it meets another shot, the weaker of the two gives way.
- Busoshoku Haki: Imbuing, Emission or Internal Destruction on when the fireballs leave: they hit Logia. Hardening alone is not enough for this mode.

## Skewer Dive { #skewer-dive }

![](../abilities/skewer-dive.png){ .ability-icon } *Active · Dash*

The user folds their wings and dives straight where they look, beak first, through every foe on the way. Each one is struck once. Pressed on the ground, it takes off first and the user flies from there. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | 20 as the hybrid, 26 as the whole bird |
| Range | 16 blocks as the hybrid, 20 as the whole bird |
| Width | 3 blocks |
| Speed | 40 blocks per second |
| Charge | 0.3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 12 s |
| Damage | <span class="awk-v">20 (+10)</span> as the hybrid, <span class="awk-v">26 (+13)</span> as the whole bird |
| Range | <span class="awk-v">22 blocks</span> as the hybrid, <span class="awk-v">28</span> as the whole bird |
| Width | 3 blocks |
| Speed | 40 blocks per second |
| Charge | 0.3 s |

</div>

- **To avoid it**: the wings fold for 0.3 s first, and the dive goes straight. Step out of its line, or stand behind a wall.
- A wall or the ground stops it. Neither hurts the user, and no block is broken.
- From the ground, a user who looks down dives level.
- The cooldown starts at the end of the dive. A second press does nothing.
- It is refused while the user is held in place, and during another of the fruit's attacks. It takes the user off a mount.
- Busoshoku Haki: Hardening on: hits Logia.

## Saw Bite { #saw-bite }

![](../abilities/saw-bite.png){ .ability-icon } *Active · Melee*

Press: the long neck shoots out and the saw-toothed beak snaps shut on one foe ahead. Awakened, it bites every foe ahead. Whole bird (Itsumade Fly Point) only.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | 20 |
| Range | 6 blocks from the middle of the bird (cone of 60 degrees) |
| Targets | 1 |
| Charge | 0.35 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | <span class="awk-v">20 (+10)</span> |
| Range | 6 blocks from the middle of the bird (cone of 60 degrees) |
| Targets | <span class="awk-v">every foe in the cone</span> |
| Charge | 0.35 s |

</div>

- It bites the foe the user looks at if they are in reach, else the nearest. The neck follows the look up and down, to 75 degrees.
- **To avoid it**: the beak shuts 0.35 s after the press. A step back out of the 6 blocks, or to the side of the head, is enough. It does not bite through walls.
- The foe's armour counts in full.
- It also works in flight, and does not end it.
- Busoshoku Haki: Hardening on: hits Logia.

## Serpent Lash { #serpent-lash }

![](../abilities/serpent-lash.png){ .ability-icon } *Active · Area*

The user spins around and their snake tail lashes every foe around them, once each, and pushes them away. Either form, on the ground or in flight.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | 12 as the hybrid, 16 as the whole bird |
| Radius | 4.5 blocks as the hybrid, 7 as the whole bird |
| Pushed back | 6 blocks |
| Charge | 0.35 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Damage | <span class="awk-v">12 (+6)</span> as the hybrid, <span class="awk-v">16 (+8)</span> as the whole bird |
| Radius | 4.5 blocks as the hybrid, 7 as the whole bird |
| Pushed back | <span class="awk-v">9 blocks</span> |
| Charge | 0.35 s |

</div>

- The radius is counted from the middle of the user's body.
- The tail strikes for 0.25 s: a foe who comes in before the end takes it too.
- **To avoid it**: step out of the radius, get above the user's head or more than half a block under their feet, or stand behind a wall.
- A blow that deals no damage, on a guard for instance, does not push.
- The user's view does not turn with the tail.
- Busoshoku Haki: Hardening on: hits Logia.

## Until When? { #until-when }

![](../abilities/until-when.png){ .ability-icon } *Active · Ray*

The user stops where they are, spreads their wings and cries out. Then they breathe a great ray of fire that follows where they look. The ground melts and glows where it goes, and one second later the whole line bursts and leaves a trench. Either form.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Damage of the ray | 6 a hit as the hybrid, 7 as the whole bird |
| Hits | 4 at most on the same foe, 0.5 s apart |
| Damage of the bursts | 22 as the hybrid, 24 as the whole bird, once on each foe |
| Damage in all, on one foe | 46 at most as the hybrid, 52 as the whole bird |
| Range | 48 blocks |
| Width | 2.4 blocks |
| Radius | 2.5 blocks for each burst |
| Trench | 5 blocks wide, 3 deep |
| Turning speed | 80 degrees per second |
| On fire | 4 s |
| Charge | 1.5 s |
| Duration | 2 s of ray |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 40 s |
| Damage of the ray | <span class="awk-v">6 (+3)</span> a hit as the hybrid, <span class="awk-v">7 (+3.5)</span> as the whole bird |
| Hits | 4 at most on the same foe, 0.5 s apart |
| Damage of the bursts | <span class="awk-v">22 (+11)</span> as the hybrid, <span class="awk-v">24 (+12)</span> as the whole bird, once on each foe |
| Damage in all, on one foe | <span class="awk-v">46 (+23)</span> at most as the hybrid, <span class="awk-v">52 (+26)</span> as the whole bird |
| Range | 48 blocks |
| Width | <span class="awk-v">3.6 blocks</span> |
| Radius | <span class="awk-v">4.5 blocks</span> for each burst |
| Trench | <span class="awk-v">9 blocks wide, 5 deep</span> |
| Turning speed | 80 degrees per second |
| On fire | 4 s |
| Charge | 1.5 s |
| Duration | <span class="awk-v">3 s</span> of ray |

</div>

- **The user cannot move** from the press to the end of the ray. On the ground they stay put, in flight they hover. The wings then take 0.5 s to fold, and the user can move again.
- **To avoid it**: the 1.5 s of the cry are the time to get behind a wall. The ray goes through foes, but a wall or the surface of the water stops it. The bursts do not go through walls either.
- **The line on the ground**: get more than 2.5 blocks away from it (4.5 awakened) within the second it glows. The ray may have missed a foe that the bursts still catch.
- **To stop it early**: a second press ends the ray. During the cry it does nothing. The cooldown starts at the end and is always whole.
- What the ray drew before it was stopped still bursts, even if the user leaves the form. Nothing bursts if the user dies, leaves the world or loses the fruit.
- It cannot start in water, and entering it ends the ray. The ray draws no line on water.
- Allies are spared.
- **The trench stays**: the broken blocks do not come back, and drop nothing. Chests and whatever else holds items, very hard blocks (obsidian, ancient debris, a block of netherite) and water are left as they are. Trees in the way burn whole.
- **Over a pit another technique has opened**, the ground that was to fill it again is burnt away with the rest. The trench is no deeper there, and nothing is left hanging in the air.
- **A high wall** stops the ray for that second, then bursts too, with the same damage to whoever stands beside it.
- **Where nothing may be broken** (the base mod's ability griefing off, a protected area), there is no trench: the ray and the bursts look the same and hurt as much. An NPC digs only if the server lets NPC abilities break blocks (`npcAbilityGriefing` in `akumalib-server.toml`, off by default).
- It is refused during another of the fruit's attacks.
- Busoshoku Haki: Hardening or Imbuing on: hits Logia.

## NPCs with this fruit

Captains, notorious NPCs and other fruit users of the base mod can draw this fruit and fight with it:

- **The forms**: the NPC takes the hybrid first, however far its target is. Under 60 % of its health it becomes the whole bird, and stays it to the end of that fight, even if it heals. Where the bird does not fit, it stays the hybrid. It never changes in the middle of a technique.
- **Itsumade Flight**: it takes off to breathe fire, on a target it sees within 32 blocks and with 8 blocks of free air above it. It circles about 14 blocks away, breathes, may dive, then comes down. A flight to attack lasts 10 s at most, and it then stays on the ground for 10 s: that is the time to strike it.
- It also flies to a target it cannot reach on foot, or has chased for 5 s without getting within 6 blocks.
- **Piercing Ray**: Sweeping Ray when at least two foes stand in the arc within its range, Fire Spit on a target 8 to 24 blocks away, Piercing Ray farther, as far as the ray reaches. On a lone target less than 8 blocks away it does not breathe. It aims the thin ray 0.2 s before it leaves: a step aside avoids it. If it cannot take off, it breathes from the ground.
- **Skewer Dive**: in flight, once it has breathed, on a target from 6 blocks away to 16 as the hybrid or 18 as the whole bird, with nothing in the way.
- **Saw Bite**: as the whole bird, on a target within 5.5 blocks.
- **Serpent Lash**: on the ground, before anything else, on a target within 5 blocks. The hybrid lashes only at a target its tail reaches.
- **Until When?**: against at least two foes within 32 blocks, or once it is under half its health, on a target it sees within 32 blocks and with 6 blocks of free air above it.
- It gives no plain blow while one of its techniques runs.
- Its cooldowns are 1.5 times a player's (`npcCooldownMultiplier`, in the `[npcPacing]` section of `config/akumalib-server.toml`).
