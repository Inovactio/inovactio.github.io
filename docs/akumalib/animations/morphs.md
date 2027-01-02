---
title: Poses on forms
description: Make a technique show on a wolf or a dragon - whole body poses, parts of your model, the model's own bite - and hold a pose for as long as a form lasts.
classes: [PlayerPoses, WornHead]
---

# Poses on forms

| The form | A pose made for a man |
|---|---|
| a hybrid, drawn over the player | plays |
| a full form whose model extends `HumanoidMorphModel` | plays, on its arms, which may be wings |
| any other full form: a wolf, a crocodile | **does nothing** with the arms and the legs. A turn of the whole body may play |

!!! danger "Nothing tells you"
    A pose that fails on a model fails in silence: no crash, no line in the log. Look at it in game, in each form.

So choose the pose by the form, when the technique starts:

<!-- code: FormPoses#choose -->

Then, from the simplest to the longest:

## The model's own blow { #triggering-the-models-own-attack-gesture }

Many models already bite or strike when their body swings an arm. One line, on the server, and no pose to write:

```java
user.swing(InteractionHand.MAIN_HAND, true);
```

Models often skip it when the user holds an item.

## The whole body { #level-1-whole-body-transforms }

A stretch, a roll: it works on any model, since it touches no part.

<!-- code: BodyStretchAnimation#main title="BodyStretchAnimation.java" -->

Only start it in the form it is for: it stretches a man too.

Stretching sideways and turning on the vertical axis are safe. Any other turn needs a pivot: go to it, turn, come back.

<!-- code: FormPoses#pivot -->

The pivot is the `y` of the part to turn around, in the model, divided by 16. For a crocodile whose body is at `y = 16.8`, that is `1.05`. `BarrelRollAnimation` has it at `0.75`, a man's waist: change it with `setPivotY`.

## The parts of your model { #level-2-animating-parts }

![A pegasus kicks with its hind legs, seen from two sides](../../mods/missing-missing-no-mi/animations/uma-uma-pegasus-noble-ruade.webp){ .akl-film }

A tail, pincers, a kick of the hind legs. Give your model a public method for each part, such as `getRightHindLeg()`. In a pose typed on `EntityModel`, test the model first:

```java
if (model instanceof MyWolfModel<?> wolf) {
    wolf.getRightHindLeg().xRot = kick;
}
```

**Set** the angle, do not add to it: the walk has already moved the leg, and a model that calls `super.setupAnim` plays your pose twice a frame. Such a pose works on one model only: keep it for the techniques that matter.

## A pose for as long as the form lasts { #a-pose-held-for-the-whole-form-playerposes }

An animation is for a technique, one at a time. For a hybrid that changes the player's own body, a longer neck, a bent back:

<!-- code: MyPoses#held -->

It runs after every other pose, for every body: test the model and the form, and set values instead of adding.

## A hybrid with a head of its own: `WornHead` { #a-hybrid-with-a-head-of-its-own-wornhead }

*Since 7.4.0, on 1.21.1 only.* The hybrid hides the player's head and draws its own, at the end of a long neck. The helmet, or the horns of an Oni, would stay on the shoulders. In the form's `postRenderCallback`, after `super`:

```java
// size: a man's head to the hybrid's. Then how far up and forward, in pixels
WornHead.seat(entity, renderer, graft, partialTick, 0.8F, 0.0F, 1.5F, graft::headChain);
```

`graft` is the hybrid's model, and `headChain` gives its parts from the neck to the head. Call it every time the method runs.

## See also

- [Forms: stats and locks](../core-concepts/morph-gates-and-stats.md): `keepsBody()`, for a hybrid that keeps a race's long legs
- [Forms that fly](flight.md)
- [First person](first-person-limbs.md)
