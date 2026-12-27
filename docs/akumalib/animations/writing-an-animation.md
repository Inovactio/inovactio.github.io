---
title: Write a pose
description: A pose of your own in about twenty lines - a class that turns the arms and the legs over time, or a table of keys - and how to register it.
classes: [Animation, ForwardRollAnimation, BarrelRollAnimation, PoseAnimation, PoseTracks]
---

# Write a pose

Two ways: a class that turns the parts itself, or a table of keys. The second moves more smoothly.

## With a class { #with-a-class }

An arm that reaches forward:

<!-- code: ReachOutAnimation#main title="ReachOutAnimation.java" -->

Make it move from one place to another over `getAnimationCompletion()`. A still pose does not look like an action. That number only counts when the pose is started with ticks: for a pose that is held, use `getTime()`.

| In the constructor | To move |
|---|---|
| `setAnimationAngles` | the parts of the model: arms, legs, head, body |
| `setAnimationPostAngles` | the whole body: turn it, stretch it, lift it |
| `setAnimationHeldItem` | the item in hand |

Then give it a name:

<!-- code: MyAnimations#main title="MyAnimations.java" -->

!!! danger "Call `MyAnimations.init()` from your mod's constructor"
    Forget it, and the pose plays in single player but not on a server. On 1.21.1 the player's log says `Missing animation with id`, on 1.20.1 nothing does.

It plays as any other: `animation.start(user, MyAnimations.REACH_OUT, 12)`.

`BodyStretchAnimation` is [on the next page](morphs.md#level-1-whole-body-transforms). `DEATH_ROLL` is ready made: `BarrelRollAnimation` rolls any body on its side, `ForwardRollAnimation` makes a man tumble forward. Both take degrees per tick.

## With keys { #a-techniques-pose-posetracks }

For several moves in one pose. `t` goes from 0 to 1, and `track` goes smoothly from one value to the next:

<!-- code: MyPoses#tracks title="MyPoses.java" -->

<!-- code: MyPoseIds#id title="with your other poses" -->

By its name, and not directly: `MyPoses` is a client class, and a dedicated server must not load it.

| `PoseTracks` | What it does |
|---|---|
| `track(t, times, values…)` | the value at `t` |
| `lean(model, angle, drop)` | bends the upper body at the hips, in radians, and lowers the whole body |
| `neck(model, pitch, yaw, roll)`, `knee(model, right, left)` | bends the long neck, or the long legs, that some races have. Nothing on anybody else |
| `scale(part, size)` | makes a part bigger |
| `copyLayers(model)` | the hat, the sleeves and the trousers follow |

`Pose.ofTicks` and `Pose.ofAge` also give the ticks played, or the age of the body: use one of them for a held pose. `PoseAnimation` can forget that the arms hold something (`armsEmpty()`, the item is still drawn) and turn the whole body (`turn((t, ticks) -> degrees)`). `Pose.handed(pose)` mirrors it for a left-handed player: *1.21.1 only.*

## Traps

!!! warning "Which way?"
    On a hanging arm or leg, a **positive** `xRot` goes backward. In a class that extends `Animation`, `GetRotValue(degrees)` turns the sign round: use `Math.toRadians` everywhere instead.

!!! warning "The sleeve stays behind"
    It follows the arm by itself after `setAnimationAngles`. After parts moved in `setAnimationPostAngles`, call `PoseTracks.copyLayers(model)`.

!!! warning "The hand is crooked in first person"
    The game plays your pose on the first-person arm too, and only puts its up and down turn back. In your class, do nothing when `PoseAnimation.isHand(ageInTicks)`. A `PoseAnimation` found by its name does it already.

!!! warning "Two poses with `? :`"
    Java cannot mix two kinds of `AnimationId` there. Write an `if` with one `start` in each branch.

## See also

- [Play a pose](index.md)
- [Poses on forms](morphs.md)
- [First person](first-person-limbs.md)
