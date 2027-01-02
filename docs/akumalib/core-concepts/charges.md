---
title: Casts and charges
description: What happens when a charge is cut, how to take back what it started, what it should cost, and a cast made standing still. ChargeGuard, IChargeInterruptible, StillCast.
classes: [ChargeGuard, IChargeInterruptible, AkumaCharges, StillCast]
---

# Casts and charges

A cast can be cut: by the user, by water, by seastone, by a blow. Two small tools make sure a cut cast does not strike anyway, and leaves nothing behind.

## A charged blow, whole { #whole }

The user stands still for two seconds, then strikes the enemy in front. The parts are explained below.

??? example "ChargedBlowAbility.java"

    <!-- code: ChargedBlowAbility -->

## Was it a full charge? { #chargeguard }

The end event of Mine Mine no Mi's `ChargeComponent` runs at the end of the charge, **and also when it is stopped halfway**. Without a check, two ticks of charge give the whole effect. `ChargeGuard` tells them apart:

<!-- code: ChargedBlowAbility#guard title="in your ability" -->

| Call | Answer |
|---|---|
| `completed()` | did it go to its end? |
| `servedRatio()` | how far it went, from 0 to 1 |
| `elapsed()` | the same, in ticks |
| `partialCooldown(full)` | the cooldown for the part that was charged, never nothing |

Give `partialCooldown` the cooldown of the **smallest** full use, when yours grows with the charge.

!!! warning "Not for a technique you may release early"
    A blow that is simply weaker when released sooner must not ask `completed()`.

!!! warning "Do not count the ticks yourself"
    Some effects make a charge run faster. `ChargeGuard` reads the component, so it stays right.

## Give back what the start took { #a-charge-stopped-from-outside }

Water, seastone, handcuffs, nets and many abilities stop a charge **without** its end event. A user rooted by your cast would stay rooted. Implement `IChargeInterruptible`:

<!-- code: ChargedBlowAbility#interrupt title="in the same ability" -->

AkumaLib calls it for you, on the server, just before the charge stops. Do not stop the charge there yourself. Without a cooldown of your own, a user stopped by water or seastone waits 40 ticks.

`ZoneAbility`, `SpreadingBlockAbility`, `StompAbility` and `OceanAbility` already do it.

*Since 7.5.0, on 1.21.1*, it is also called when a protected area or a challenge stops the charge, without a cooldown, and when the ability is taken away in the middle of its cast.

## A cast made standing still: `StillCast` { #stillcast }

*Since 7.5.0, on 1.21.1 only.* For a long gesture before something big, which looks wrong on a body that runs or falls:

```java
public class MyLandAbility extends Ability implements StillCast {

    public MyLandAbility(AbilityCore<MyLandAbility> core) {
        super(core);
        this.addComponents(this.chargeComponent);
        StillCast.onGround(this);    // after the components
    }
}
```

- In the air, in the water, on a mount, the slot is grey and the press costs nothing.
- During the charge, the movement keys do nothing and the head is free. A blow still pushes the user.
- The abilities that [move their user](../ability-base-classes/movement.md#held) are grey meanwhile, and one already under way ends first.
- An NPC has no keys: its own goals must keep it still.
- `isCastStill()` changes when it holds. `StillCast.isCasting(entity)` answers for anything else of yours that moves somebody.

## Cut somebody else's charge { #cut }

For a power that breaks a target's focus, call this on each of its abilities:

```java
AkumaCharges.interrupt(target, ability);
```

Then start its cooldown yourself, on the server: without one, the target casts again at once.

Do not choose between `stopCharging`, which fires the technique, and `forceStopCharging`, which leaves its blocks and spheres in the world.

??? note "What calls the end event, and what does not"

    | What stops the charge | End event |
    |---|---|
    | its full time, or `stopCharging` | yes |
    | a second press, when the charge may be cancelled | yes |
    | water, seastone, handcuffs, `AbilityHelper.disableAbilities` | no: `onChargeInterrupted` |
    | a protected area, the base mod's *in event* state | no: `onChargeInterrupted` since 7.5.0. Before, and on 1.20.1, nothing is called |
    | `DisableComponent` | no: the charge waits, frozen |

## See also

- [Zones](../ability-base-classes/zones.md): a charge that grows a sphere
- [Keys, double jumps, springs](held-inputs.md): a charge drawn while the key is down
