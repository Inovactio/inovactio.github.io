---
title: Play a pose
description: Play a pose of Mine Mine no Mi from an ability, choose the right one, and know which can be held while the player walks.
classes: [AkumaAnimations]
---

# Play a pose

A pose is a class, not a file: no Blockbench, no JSON. Mine Mine no Mi has 79 of them in `ModAnimations`, and an ability says when one plays.

<!-- code: PointAbility#play title="in your ability" -->

`start(user, pose, ticks)` ends by itself.

!!! danger "One pose at a time"
    While a pose plays, another one is ignored. Call `animation.stop(user)` just before you start it. A held pose followed by another without `stop` stays on the player for ever.

**A pose held** for as long as a state lasts has no number, and must be stopped:

<!-- code: GuardStanceAbility#hold title="in your ability" -->

## Which one? { #choosing }

Choose by what it does, not by its name.

| You want to show | Pose |
|---|---|
| one arm pointed at a target | `POINT_RIGHT_ARM` |
| both arms forward: a cone, a beam | `POINT_ARMS` |
| arms up: something rises | `RAISE_ARMS` |
| arms spread, the body turns: a blow all around | `BODY_ROTATION_WIDE_ARMS` |
| arms low, that sway: pouring, sweeping | `LOW_SWING_ARMS` |
| a throw, flat or overhead | `THROW_CHAKRAM`, `THROW_SPEAR` |
| a raised arm that comes down | `LOWERING_RIGHT_ARM`: up for 15 ticks, then down. Give it 20 ticks |
| a fist pulled back, then blows | `CHARGE_PUNCH`, then `PUNCH_RUSH` |
| arms crossed | `CROSSED_ARMS` |
| a cry, a surge of power | `SCREAM`, `POWERUP` |
| a slam while falling from more than 4 blocks | `WEAPON_SLAM`: arms up, then down |
| the whole body in a spin | `SPIN_TO_WIN`, `YAW_SPIN` |
| a side step | `DODGE` |
| a body lying down | `PLAY_DEAD` |

AkumaLib adds two, in `AkumaAnimations`: `RIGHT_ARM_FORWARD`, and `KNEEL_PUNCH_GROUND`, a knee on the ground and a blow into it. `BLACK_HOLE` moves nothing.

Most poses are still, or move at their own speed: fewer ticks only cut them short. `SCREAM`, `DODGE` and `GEPPO` fit themselves to the ticks you give.

### Can the player walk in it? { #what-a-pose-assigns-decides-whether-it-can-be-held }

| The pose moves | Held, or during a charge |
|---|---|
| the arms only: `POINT_RIGHT_ARM`, `POINT_ARMS`, `RAISE_ARMS`, `CROSSED_ARMS`, `CHARGE_PUNCH` | yes: the legs still walk |
| the legs too: `SCREAM`, `GEPPO`, `WEAPON_SLAM`, `SPIN_TO_WIN` | no: the player slides, the legs frozen |

A charge does not stop the player from walking, unless the ability does: `ZoneAbility`, `SpreadingBlockAbility`, `OceanAbility`, and `StompAbility` when `isStuckWhileCharging()`.

## Do you need one? { #does-this-technique-want-a-pose }

Often not:

- the user is fighting in that state: a held pose hides their blows. Play it once, at the start;
- the cooldown is very short: the arms tremble;
- the effect is far away, or the user cannot be seen;
- something else already shows it: an item in the hand, a line, a projectile.

Two techniques of one fruit with the same pose look like one technique.

**These classes already play one**, so yours would be ignored: `ZoneAbility` and `SpreadingBlockAbility` (off with `allowAnimation = false`), `StompAbility` when `isStuckWhileCharging()`, `OceanAbility`, `WallAbility`, `SquadAbility`, `TransmutationAbility` (`getShootAnimation()`), and most [weapon techniques](../ability-base-classes/weapon-techniques.md). `GrabAbility` plays the one you give in `getHoldAnimation()`.

## See also

- [Write a pose](writing-an-animation.md)
- [Poses on forms](morphs.md): a pose for a man does nothing on a wolf
- [Forms that fly](flight.md): a winged body that leans into its turns
- [First person](first-person-limbs.md): the player hardly sees their own pose
