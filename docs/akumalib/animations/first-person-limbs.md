---
title: First person
description: What the player sees of their own arms - a gesture that goes with a pose, a form's claws, a skin, nails on the hand - and hiding the hand or the armour.
classes: [ArmGestures, ArmGesture, ArmKeys, LongArmGestures, FirstPersonLimbs, TakenLegs, HandGraft, ArmCoating, SkinSwaps, OwnCoatings, IHandAnimation, AnimationRenderTracker, HiddenArmour]
---

# First person

The player hardly sees the pose of their own body: the game draws their arm nearly at rest. This page is about what they see. All of it is for the client.

| You want | Use |
|---|---|
| the player to see the blow they give | [`ArmGestures`](#gestures-in-first-person-armgestures) |
| the arms of your form, fur or claws | [`FirstPersonLimbs`](#firstpersonlimbs) |
| a part that follows the hand: nails, scissors | [`HandGraft`](#handgraft) |
| another skin, on the body and the arm | [`SkinSwaps`](#a-skin-on-the-arm-skinswaps) |
| no hand, or no armour, during a technique | [Hide them](#hide) |

## A gesture: `ArmGestures` { #gestures-in-first-person-armgestures }

A gesture is a table of keys, and it starts with a [pose](writing-an-animation.md) of the body.

<!-- code: MyGesture#main title="MyGesture.java" -->

<!-- code: FirstPersonClient#gestures -->

Between two keys the arm moves smoothly. Turns are in radians. `loops()` plays it again and again, `held()` keeps the last key: both end with the pose. Left-handed players see it mirrored.

The arm has the right skin, a race's or a form's. *Since 7.4.0, on 1.21.1*, it also has the Haki and what your form puts on the hand. On 1.20.1, override `dress` and call `HandGrafts.dress(arm.player(), arm.part(), arm.side(), arm.stack(), arm.buffers(), arm.light(), true)`. To change something, extend `ArmGestures` and override:

| Method | For |
|---|---|
| `gestureFor(animation)` | another gesture, by the form or by the length of the pose |
| `time(player, gesture, t)` | a key held as long as something lasts |
| `pose(gesture, mainHand, t)` | keys computed by your code: a recoil |
| `skin`, `model`, `armLength` | another arm |
| `dress(arm)` | something on the arm. On 1.21.1, call `super.dress(arm)` first |
| `drawMore(gesture, view)` | something after the arms: a raised leg, a cannon |
| `afterimages(player, gesture)` | the same arms, faint, behind |

`play`, `hold` and `stop` drive a gesture by hand.

*Since 7.5.0, on 1.21.1 only:*

- `ArmKeys` keeps a gesture as plain data: an enum that implements `ArmKeys.Holder` returns one from `arms()`, and that is all. `ArmKeys.at(tick, hand)` writes a key from a place of the right hand, `ArmKeys.off(tick, hand)` the same for the other hand.
- For a form that gives its user [long arms](../utilities/races.md#body-shape), extend `LongArmGestures` instead. The keys stay written for a man's arm. In `drawMore`, call `super.drawMore` last.

## The arm of a form: `FirstPersonLimbs` { #firstpersonlimbs }

In your form's model. Without it, the claws sit beside the arm, and the Haki is missing.

<!-- code: ClawsModel#arm title="in your HumanoidMorphModel" -->

| Method | For a form that |
|---|---|
| `keptArm(...)` | keeps the player's arm and puts something on it |
| `render(...)`, then `return true` | has an arm of its own |
| `leg(...)` | the leg a Black Leg fighter sees. `false` when the form has legs of its own |
| `graftedLeg(...)` | the same, with a part that sits on the player's leg |

The game may call your method twice for one hand, the second time for the Haki: answer the same.

For a kick, `ownLeg(...)` draws the player's own leg, raised: call it from `drawMore`. *1.21.1 only.*

**A hybrid with legs of its own** hides the player's: the coat of a Black Leg fighter's leg then shows nowhere. *Since 7.5.0, on 1.21.1 only*, its model implements `TakenLegs`:

| Method | Draws |
|---|---|
| `coatLeg(...)` | on the body: your leg again, a little larger, in the coat it is given |
| `renderRestingLeg(...)` | in first person: your leg at rest |
| `coatRestingLeg(...)` | the same, coated |

For first person, return `FirstPersonLimbs.takenLeg(this, side, stack, light)` from `renderFirstPersonArm`.

## A part on the hand: `HandGraft` { #handgraft }

Nails, scissors, a rotor: they must follow the arm exactly as the game has just drawn it. Your model implements `HandGraft`, and answers `false` in `renderFirstPersonArm`.

<!-- code: ScissorsModel#graft title="in your HumanoidMorphModel" -->

`graftOnHands(entity)` answers whether it is on the hands now. For a hybrid only: a full form has no such hand.

## Another skin: `SkinSwaps` { #a-skin-on-the-arm-skinswaps }

Scales, fur, a colour: the whole body and the first-person arm are drawn in the skin you give.

<!-- code: FirstPersonClient#skin -->

- It is a whole player skin, and it **replaces** the player's. Never draw the same faces a second time: they flicker.
- `SkinSwaps.FORM` comes before `SkinSwaps.RACE`.
- To make one from the player's own skin: [a matter on the bare skin](../utilities/body-pieces.md#bare-skin).
- When the skin already shows the Haki, `OwnCoatings.register((entity, ability) -> …)` leaves Mine Mine no Mi's coat out. *Since 7.4.0, on 1.21.1 only.*

## Hide the hand or the armour { #hide }

| To hide | Do |
|---|---|
| the hand | your ability implements `IHandAnimation`, and `DisableHandOfPlayer()` returns `true`. While its continuity lasts |
| all the armour | `AnimationRenderTracker.markNoArmor(entity.getUUID())` in your pose, at each frame |
| one piece | a rule, once, in your client setup: |

<!-- code: FirstPersonClient#armour -->

## See also

- [Play a pose](index.md)
- [Poses on forms](morphs.md)
