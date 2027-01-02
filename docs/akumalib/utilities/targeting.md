---
title: Find a target
description: Whom an ability hits - the body the user looks at, the first in a line, everybody around, a cone, a spot. AkumaAim and AkumaTargeting.
classes: [AkumaAim, AkumaTargeting, Quarry, AkumaWalls, GroundRing]
---

# Find a target

Whom does your ability hit? Two classes answer: `AkumaAim` and `AkumaTargeting`. Pick the shape you want.

<div class="akl-shapes" markdown>

-   ![](../../assets/akumalib/aim/sight.svg)

    **The body the user looks at**{ #firstinsight }

    `AkumaAim.inSight(user, 12.0F, core)`

    One enemy, or `null`.

-   ![](../../assets/akumalib/aim/line.svg)

    **The first one in a line**{ #firstinline }

    `AkumaTargeting.firstInLine(range, user, 8.0F, 1.2F)`

    The nearest, in an `Optional`.

-   ![](../../assets/akumalib/aim/around.svg)

    **Everybody around**{ #akumaaim-whom-an-ability-may-reach-and-the-sweeps-of-a-body }

    `AkumaAim.around(user, 6.0, core)`

    Enemies level with the user, from the edge of their body.

-   ![](../../assets/akumalib/aim/ahead.svg)

    **Everybody just ahead**

    `AkumaAim.ahead(user, 5.0, 1.0, core)`

    Along the ground. For a leap or a dive: `alongLook`.

-   ![](../../assets/akumalib/aim/cone.svg)

    **A cone**{ #incone }

    `AkumaTargeting.inCone(user, target, 45.0F)`

    A test on one body. 45 is half the opening: a quarter turn in all.

-   ![](../../assets/akumalib/aim/point.svg)

    **A spot**{ #aimpoint }

    `AkumaTargeting.aimPoint(user, 40.0)`

    Where the look meets a block or a body.

</div>

`core` is your ability's `getCore()`, `range` its `RangeComponent`. The user is never in the answer.

## Example

A blow on the enemy the user looks at, up to 12 blocks away:

<!-- code: TargetingExamples#minimal title="in your ability" -->

`dealDamageComponent` and `rangeComponent` are fields that [you declare](../core-concepts/damage.md#components).

A press that finds nobody still costs half a second: without it, a key held down searches at every tick.

=== "Line"

    <!-- code: TargetingExamples#line -->

=== "Cone"

    <!-- code: TargetingExamples#cone -->

=== "Spot"

    <!-- code: TargetingExamples#point -->

=== "Your own condition"

    <!-- code: TargetingExamples#filter -->

## Who counts as an enemy { #isenemy }

| Test | Says yes to | For |
|---|---|---|
| `AkumaAim.mayFight(user, other, core)` | an enemy you can hurt, armour stands and other players' pets left out | almost everything. `inSight`, `around` and `ahead` already ask it |
| `AkumaAim.canStrike(user, other, core)` | the same, pets and armour stands included | a plain blow |
| `AkumaTargeting.isEnemy(user, other)` | an enemy by faction, nothing else checked: creative players too | a rule of your own |
| `AkumaAim.isAlly(user, other)` | a friend: a player on their side, their pets, whoever serves them | a heal, a shield |

`firstInLine` and `firstInSight` do not ask `mayFight`: ask it yourself.

*Since 7.5.0, on 1.21.1*, `isAlly` also knows the NPCs of one side: two marines, a marine and a bounty hunter. An NPC who serves a master is on that master's side.

A side of your own, or creatures that serve a master: [Friends, enemies, owners](sides.md).

## Big and small bodies { #a-big-bodys-aim }

Write your figures for a normal player. AkumaLib makes them longer for a giant or a big form.

One case needs care: a box you have already made bigger yourself goes to `AkumaAim.withinSized(user, box, core)`. *Since 7.4.0.*

<span id="sizedrange"></span>

??? note "Rays of your own"
    `AkumaTargeting.aimRange(user, range)` gives the range grown for the user's size, up to 48 blocks. A range already longer stays as it is.

    `AkumaTargeting.sizedRange(user, range)` adds the user's own height and width: a ray starts from the eyes, and those of a big form are far above and behind what stands at its feet. `inSight` already does it, `firstInSight` does not.

## Does a wall stop it? { #walls }

*Since 7.5.0, on 1.21.1 only.* An area goes through walls. For one that should not, ask of each body:

```java
for (LivingEntity body : AkumaAim.around(user, 8.0D, core)) {
    if (AkumaWalls.finds(user, body)) {
        this.dealDamageComponent.hurtTarget(user, body, AkumaAbilityHelper.scaledDamage(6.0F));
    }
}
```

| The blow | Ask |
|---|---|
| comes from the user | `AkumaWalls.finds(user, body)` |
| falls on a place | `AkumaWalls.findsFrom(user, place, body)` |
| shakes the ground: under walls, but to no other floor | `AkumaWalls.shakes(user, place, body)` |
| runs along the ground, by the open doors | `new GroundRing(level, place, radius).reaches(body)`: one ring for all the bodies |

One part of the body in the clear is enough: a low wall, a fence or a corner hides nobody.

## Hide from creatures { #quarry-making-a-creature-lose-the-one-it-is-after }

For a power that hides its user, sends a body away or blinds:

<!-- code: TargetingExamples#hide -->

| Call | What it does |
|---|---|
| `Quarry.dropPursuers(user, range)` | every creature within `range` that is after the user loses them |
| `Quarry.forget(mob, user)` | this one loses them |
| `Quarry.blind(mob, ticks)` | it loses everyone, and takes no target for that time. The Blindness effect alone stops no creature |
| `Quarry.isAfter(mob, user)` | is it after them? |

## Traps

!!! warning "A spot can be in the sky"
    When nothing is in the way, `aimPoint` is a place in the air. To bring it down: `AkumaAim.groundUnder(user, point, drop)`, `null` when there is no ground within `drop` blocks.

!!! warning "Walls stop the look, not the areas"
    `inSight`, `firstInSight` and `aimPoint` stop at the first block. `around`, `ahead` and `inCone` go through walls.

## See also

- [Damage](../core-concepts/damage.md): `scaledDamage` and `hurtBurst`, used above
- [Friends, enemies, owners](sides.md): factions of your own, guards, tamed creatures
- [Protected areas](blocks.md#protection): what a safe zone forbids
