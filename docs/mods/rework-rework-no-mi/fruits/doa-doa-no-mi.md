---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "blueno"
  - "door"
  - "doors"
  - "door-door"
  - "doa"
  - "CP9"
  - "air door"
  - "back door"
  - "open house"
  - "escort door"
  - "ankle door"
  - "trapdoor"
  - "kaiten door"
  - "door slam"
  - "doa sekai"
  - "invisible"
  - "hide"
  - "teleport"
  - "through walls"
  - "paramecia"
  - "awakening"
  - "awakened"
---

# Doa Doa no Mi

![](../fruit-icons/doa-doa-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Replaces** | the base mod's Doa Doa no Mi (`mineminenomi:doa_doa_no_mi`) |
| **Abilities** | 8: 7 active, 1 passive, of which 1 unlocks once awakened |

Blueno's fruit: whatever the user touches opens like a door. A wall, a floor or a ceiling lets them through; the air itself opens, and behind it nobody outside can touch them.

Every door is seen, and every door shuts. A foe who pays attention can follow the user in, step away from the outline that shows where they will come out, or jump before the ground opens. The kit rewards surprise: pass through a wall, come out behind a foe, hold their ankles, drop them from the sky. Awakened, **[Doa Sekai](#doa-sekai)** covers the whole place in green and slams it shut three times.

Found in the base mod's **iron Devil Fruit box**, in place of the original. A player who ate the original gets this one when they log in: Door Door, Air Door and Kaiten Door take the slots of the original's abilities of the same name, and the others appear in the ability menu.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Through walls**: [Door Door](#door-door), alone and at once; its ALT mode Open House leaves the door open for everybody.
- **Behind the air**: [Air Door](#air-door), out of everyone's reach for as long as the user's breath lasts; its ALT mode Escort Door takes allies along. [Held Air](#held-air) is that breath.
- **Behind a foe**: [Back Door](#back-door), a blow from the back, from up to 24 blocks away.
- **Under a foe**: [Ankle Door](#ankle-door) holds their ankles; its ALT mode Trapdoor drops them from 10 blocks up.
- **Up close**: [Kaiten Door](#kaiten-door) spins a foe's head and turns their steps; [Door Slam](#door-slam) crushes everyone in front.
- **Awakened**: [Doa Sekai](#doa-sekai), three slabs as wide as the whole place, and white doors to walk through.

**Rules the whole kit shares**

- **The legs stay free**: the user walks, runs and jumps while a door opens. Only two things hold them still: the grip of Ankle Door, and the knocks of Doa Sekai.
- **No block is ever broken or moved.** The ground and the walls are left whole.
- **Where doors open**: never in sea-prism stone, in the blocks the base mod protects (bedrock, portals...), in protected areas or on claimed land. The server option `doaWalls` (in `config/inorework-server.toml`) chooses the walls: `ALL`, every wall (default); `NATURE`, only earth, rock and standing trees; `NONE`, no wall at all. A server can add blocks that never open with the block tag `inorework:doa_never`.
- **Behind a door** (Air Door), the user cannot use Door Door, Ankle Door, Door Slam or Doa Sekai. Back Door and Kaiten Door work.
- **Cooldowns start when a technique is over.** A cast cut short costs a share of the cooldown.
- **On nobody**, Kaiten Door costs only [3 s](../index.md#miss).

## Door Door { #door-door }

![](../abilities/door-door.png){ .ability-icon } *Active · Movement · two modes*

The wall, the floor or the ceiling the user looks at opens like a door. The ALT key switches between going through alone and leaving the door open.

### Door Door { #door-door-alone }

![](../abilities/door-door.png){ .ability-icon } The default mode. Press: 0.4 s later the user is on the other side. The door shuts 0.4 s behind them: only someone right on their heels can follow.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Range | 3 blocks |
| Wall thickness | 8 blocks at most |
| Time to go through | 0.4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Range | 3 blocks |
| Wall thickness | <span class="awk-v">16 blocks</span> at most |
| Time to go through | 0.4 s |

</div>

### Open House { #open-house }

![](../abilities/open-house.png){ .ability-icon } A door stays open in the wall, the floor or the ceiling, and anyone may go through, both ways: allies, foes, animals. Press again to shut it, from anywhere. The user can use the rest of the kit meanwhile.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s, once it is shut |
| Charge | 0.4 s |
| Duration | 6 s |
| Range | 3 blocks |
| Wall thickness | 8 blocks at most |
| Opening | 1 block wide, 2.2 high |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s, once it is shut |
| Charge | 0.4 s |
| Duration | <span class="awk-v">12 s</span> |
| Range | 3 blocks |
| Wall thickness | <span class="awk-v">16 blocks</span> at most |
| Opening | <span class="awk-v">1.5 blocks wide, 3.3 high</span>, where there is room |

</div>

- **There must be room on the other side** for the user's body. The door opens on the first free place behind the wall.
- **Not under water**: no door opens while the user is under water, nor onto a place under water.
- **Who goes through**: whoever fits in the opening. Bosses never do. A rider gets off and goes through alone.
- **It shuts early** if a block is placed in front of it, if the wall is dug away, or if the user dies, logs out or changes world.
- A second press shuts Open House only from 0.5 s after it opens.
- Held, rooted or frozen by somebody else, the user cannot go through Door Door: the press is refused and costs nothing. Open House still opens.

## Air Door { #air-door }

![](../abilities/air-door.png){ .ability-icon } *Active · Hiding · two modes*

The user opens the air and goes behind it. Nobody outside can see or touch them, and they can touch nobody outside. They walk 20 % faster and see the world around them in green. Press again to come out where they stand. The ALT key switches between going alone and taking allies.

It lasts as long as the user's [breath](#held-air).

### Air Door { #air-door-alone }

![](../abilities/air-door.png){ .ability-icon } The default mode, for the user alone.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, once out |
| Charge | 0.7 s |
| Duration | 24 s at most, with a full breath |
| Speed | +20 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, once out |
| Charge | 0.7 s |
| Duration | <span class="awk-v">48 s</span> at most, with a full breath |
| Speed | +20 % |

</div>

### Escort Door { #escort-door }

![](../abilities/escort-door.png){ .ability-icon } A wider door, for the user and the allies who crouch next to them. The breath goes twice as fast.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, once out |
| Charge | 1.1 s |
| Duration | 12 s at most, with a full breath |
| Allies | 3 at most, crouching within 3 blocks |
| Speed | +20 %, for the user only |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 3 s, once out |
| Charge | 1.1 s |
| Duration | <span class="awk-v">24 s</span> at most, with a full breath |
| Allies | <span class="awk-v">6</span> at most, crouching within 3 blocks |
| Speed | +20 %, for the user only |

</div>

- **A foe can follow**: the door stays open for 1 s after the user goes in, and whoever walks into it is in there too. Those behind one door see each other and fight as usual. Bosses, riders and bodies larger than the door cannot enter.
- **Coming out is seen**: the outline of a door shows behind each person 0.5 s before they come out, and follows them as they walk. It shows 1 s before if a foe with Observation Haki on is within 16 blocks, or when the breath runs out.
- **Observation Haki**: a player whose aura is on feels those behind a door within 16 blocks. They still cannot touch them.
- **Guests can leave first**: stand up, then crouch again, and the guest comes out alone 0.5 s later. When the user comes out, everybody does.
- **What throws them out at once**: water, lava, or a burst of Conqueror's Haki clearly stronger than their own. The user's death brings everybody out.
- **Everyone behind the door is [Behind the Door](../effects.md#behind-the-door)**: their cooldowns stand still. They break, place, open and pick up nothing. They still fall and burn, and a poison or a fire caught before goes on.
- **Mobs** that were after them lose them.
- **Carried bodies**: a friend the user carries comes along; a foe is dropped in front of the door.
- It cannot be used in water, nor from behind a door.
- Held, rooted or frozen by somebody else, the user cannot use Air Door nor Escort Door: the press is refused and costs nothing.

## Back Door { #back-door }

![](../abilities/back-door.png){ .ability-icon } *Active · Teleport · Melee*

Press while looking at a foe: the user goes into a door in the air and strikes out of another behind them. The farther the foe, the longer the way, and nobody can touch the user meanwhile. The outline of the second door shows 0.8 s before the blow and no longer moves: a foe who is 2 blocks away from where they stood is missed.

Awakened, the user travels twice as fast, and a second, false outline shows in front of the foe. It never opens.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 11 s |
| Damage | 12 |
| Range | 24 blocks |
| From the press to the blow | 1.1 s up to 8 blocks away, then 1 s more every 10 blocks (2.7 s at 24) |
| Warning | 0.8 s |
| Knockback | 1.6 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 11 s |
| Damage | <span class="awk-v">16 (+8)</span> |
| Range | <span class="awk-v">40 blocks</span> |
| From the press to the blow | 1.1 s up to <span class="awk-v">16 blocks</span> away, then 1 s more every <span class="awk-v">20 blocks</span> (<span class="awk-v">2.3 s at 40</span>) |
| Warning | 0.8 s, with a <span class="awk-v">false outline</span> in front of the foe |
| Knockback | 1.6 blocks |

</div>

- **Through walls**: the foe may be behind a wall, as long as it is one a door could open. With `doaWalls` on `NONE`, the user must see them.
- **Where the user comes out**: behind the foe, or at their side if there is no room behind. The user must have room to stand there, with no wall between the two. They stay there after the blow.
- **Observation Haki**: a foe whose aura is on sees the outline 1 s before the blow instead of 0.8 s. The blow then takes at least 1.3 s.
- **A foe who runs is followed** up to 1.5 times the range. If they are gone for good, the user comes out at the last place behind them, or back where they went in.
- **From behind a door**, the user has no first door to open and strikes sooner: 0.8 s at least. This ends their Air Door, and those who were in there with them come out where they stand.
- **Busoshoku Haki: Hardening** on: it hits a Logia.
- **Giants**: the range grows with the user's size up to 48 blocks (64 awakened).
- It cannot be used under water.
- Held, rooted or frozen by somebody else, the user cannot use Back Door: the press is refused and costs nothing.

## Ankle Door { #ankle-door }

![](../abilities/ankle-door.png){ .ability-icon } *Active · Hold · two modes*

A door opens in the ground under the foe the user looks at. The ALT key switches between holding their ankles and dropping them from the sky. Both modes share the cooldown, and both need the foe to **stand on the ground**: one who jumps during the 0.4 s of the cast is not caught.

### Ankle Door { #ankle-door-grip }

![](../abilities/ankle-door.png){ .ability-icon } The default mode. Two small doors open at the foe's feet, and the user's hands come out and hold their ankles. The user cannot move either. Any blow that hurts the user makes them let go.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.4 s |
| Damage | 10 |
| Range | 12 blocks |
| Hold | 1.5 s |
| Foes | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">10 (+5)</span> |
| Range | 12 blocks |
| Hold | <span class="awk-v">2 s</span> |
| Foes | <span class="awk-v">the foe and every other within 3 blocks of them</span> |

</div>

- **Holds have a limit**: one user can hold the same body 2 s in all if it is a player, 4 s if it is a creature or an NPC. Then come 5 s of respite: the grip still hurts, but does not hold.
- **Haki**: a foe whose Armament Haki is on, and whose Haki is stronger than the user's, is held half as long.
- **Big bodies**: a body more than twice the user's size is not held, but gets Slowness II for the same time.
- **Busoshoku Haki: Hardening** on: the grip hits a Logia.

### Trapdoor { #trapdoor }

![](../abilities/trapdoor.png){ .ability-icon } The slab under the foe opens. They fall in, and 0.3 s later they fall out of a door in the sky. The landing hurts, whatever the height; the game's own fall damage is not added.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.4 s |
| Damage | 20, on landing |
| Range | 12 blocks |
| Falls from | 10 blocks up, or just under the ceiling |
| Foes | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.4 s |
| Damage | <span class="awk-v">20 (+10)</span>, on landing |
| Range | 12 blocks |
| Falls from | 10 blocks up, or just under the ceiling |
| Foes | <span class="awk-v">everyone on the slab, 3 blocks wide</span> |

</div>

- **No damage** for a foe who flies, glides, lands in water or is caught by a mount.
- **Too big for the door**: bosses, and bodies more than twice the user's height.
- **Both modes**: the user must see the foe, and cannot use them from behind a door.
- **Giants**: the range of both modes grows with the user's size up to 36 blocks.

## Kaiten Door { #kaiten-door }

![](../abilities/kaiten-door.png){ .ability-icon } *Active · Melee*

The user's hand spins the head of the foe in front of them like a revolving door. The foe has [Turned Steps](../effects.md#turned-steps): when they walk, they drift to one side, then to the other, up to a right angle. Their aim stays true.

Awakened, the whole body spins, and the steps stay turned longer.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.3 s |
| Damage | 12 |
| Range | 3 blocks |
| Turned steps | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.3 s |
| Damage | <span class="awk-v">12 (+6)</span> |
| Range | 3 blocks |
| Turned steps | <span class="awk-v">4.5 s</span> |

</div>

- **Haki**: a foe whose Armament Haki is on, and whose Haki is stronger than the user's, has their steps turned for 1 s only.
- **Busoshoku Haki: Hardening** on: it hits a Logia.
- **Milk** puts the steps right.
- **Creatures and NPCs** wander too, but the turned steps never lead them into lava, fire or a deep hole.

## Door Slam { #door-slam }

![](../abilities/door-slam.png){ .ability-icon } *Active · Zone*

A slab of ground stands up in front of the user and slams back down on everyone there. They are crushed and thrown off. The ground is left whole.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.6 s from the press to the blow |
| Damage | 24 |
| Width | 5 blocks, around a spot 3 blocks ahead |
| Knockback | 2 blocks |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s |
| Charge | 0.6 s from the press to the blow |
| Damage | <span class="awk-v">24 (+12)</span> |
| Width | <span class="awk-v">8 blocks</span>, around a spot <span class="awk-v">4 blocks</span> ahead |
| Knockback | 2 blocks |

</div>

- **The place is set at the press**: turning or walking afterwards does not move the slab.
- It needs ground in front of the user, 2 blocks lower at most.
- It strikes bodies up to 2 blocks above or below the slab. A wall between the user and a foe protects them.
- It cannot be used from behind a door.

## Held Air { #held-air }

![](../abilities/air-door.png){ .ability-icon } *Passive*

There is no fresh air behind a door: the user holds their breath there. A gauge shows what is left, and disappears once it is full again.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Breath | 24 s behind a door, 12 s with Escort Door |
| Comes back in | 30 s for the whole of it, once out |
| Needed to go in | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Breath | <span class="awk-v">48 s</span> behind a door, <span class="awk-v">24 s</span> with Escort Door |
| Comes back in | <span class="awk-v">10 s</span> for the whole of it, once out |
| Needed to go in | 3 s |

</div>

- With no breath left, the user and their guests come out. The outline of their way out shows 1 s before.
- The way through Back Door costs no breath.
- Logging out from behind a door empties the breath.

<div class="awk-only" markdown>

## Doa Sekai { #doa-sekai }

![](../abilities/doa-sekai.png){ .ability-icon } *Active · Zone · Awakening*

On one knee, the user knocks twice on the ground, and a green world spreads over the whole place. Three times, a slab as wide as the place stands up and slams down on every foe in it, wherever they are. The slab has holes in the shape of a man. They light up on the ground 2 s before it falls: whoever stands in one is spared.

White doors stand in the green. Look at one and press again: the user comes out of it about 1.3 s later. Anyone may also walk into a white door, and comes out of the next one 1 s later. Crouch and press again to end it all.

Its figures are made for the awakened fruit: the awakening's x1.5 does not apply to it.

| Stat | Value |
|---|---|
| Cooldown | 120 s, once it is over |
| Charge | 1.5 s, standing still on the ground |
| Radius | 32 blocks |
| Duration | 20 s from the press |
| First slab | 30, falls 6 s after the press |
| Second slab | 30, falls 12 s after the press |
| Last slab | 50, falls 18 s after the press |
| Warning | 2 s before each slab |
| Holes | 6 blocks long, one every 10 blocks |
| White doors | 12 at most, from 3 s after the press |

- **Nothing else shelters**: neither a roof, a wall nor flight. The slab strikes as high as it is long (64 blocks) and down to 16 blocks below. Allies are spared, and so is whoever is behind a door as it falls.
- **Foes are free to run**: when a slab stands up, [Turned Steps](../effects.md#turned-steps) end and Ankle Door lets go. Until it has fallen, Ankle Door, Trapdoor and Kaiten Door cannot be used on a foe in the green.
- **The user keeps the rest of the kit** while it lasts. The slabs fall even if the user is behind a door.
- **White doors**: each body can take one every 1.5 s. Bosses, riders and bodies larger than the door cannot. They stand only where there is room, never in a protected place. No one can take one in the last moments (1.3 s before the end).
- **Anyone in the green sees as in daylight.**
- **Ended early**, no slab falls any more. It also ends if the user dies, leaves the world or loses their power (water, sea-prism stone...).
- **Two of them cannot overlap**: none can start within 64 blocks of the middle of another.
- **Size**: the radius grows with the user, from 16 to 48 blocks. The damage does not change.

</div>

## NPCs with this fruit

NPCs with this fruit use one technique at a time. They never use Open House nor Escort Door.

- **Badly hurt** (under 40 % of their health), they hide behind an Air Door, once a fight. They walk away from their foe and come out after 5 s at most.
- **Up close** (3 blocks), they use Kaiten Door, or Door Slam on two foes or more, or when Kaiten Door is not ready.
- **On a foe who has not moved for 1 s**, within 12 blocks: Trapdoor. **On one who runs away**: Ankle Door.
- **From 5 blocks away**, Back Door, if there is room behind the foe.
- **When a wall hides their foe**, they go through it with Door Door if it brings them closer. NPCs open only earth, rock and trees, whatever the server option: a house keeps them out.
- **Awakened**, they use Doa Sekai in a fight that has lasted 8 s, on a foe within 24 blocks in sight who is not running away. They also need a reason: under 60 % of their health, two foes or more, or 20 s of fight. They come out of a white door near their foe's back every 4 to 6 s, never while the holes are lit. With no foe left in the green for 3 s, it ends.
