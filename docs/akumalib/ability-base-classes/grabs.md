---
title: Hold and carry a body
description: Grab a body in front of you, carry it while you move, pin it where it stands, keep holds fair, and break free. GrabAbility, CarryAbility, Pins, HoldBudget.
classes: [GrabAbility, CarryAbility, Pins, HoldBudget, BrokenHolds]
---

# Hold and carry a body

| You want | Use | The user |
|---|---|---|
| to hold a body in front of you | [`GrabAbility`](#grabability) | stands still |
| to take a body along: over the head, under your claws | [`CarryAbility`](#carryability) | moves, flies, fights |
| to nail a body where it stands | [`Pins`](#pins) | is free |
| to stop several holds in a row from keeping a player helpless | [`HoldBudget`](#hold-budget) | |
| to break free of every hold at once | [`BrokenHolds`](#breaking-free) | is held |

To close a ball of water or mud on a body: [Holding spheres](../entities/tornadoes.md#holding-spheres). To swallow one: [Pull, push and swallow](../utilities/motion.md#swallow).

## Hold: `GrabAbility` { #grabability }

A press reaches out. The first body touched is pulled in front of the user and held. A second press lets go.

<!-- code: ChokeAbility#main title="ChokeAbility.java" -->

| Method | Default | What it does |
|---|---|---|
| `onGrabbed(user, target)` | nothing | the body has just arrived in the hands |
| `getHoldAnimation()` | `null` | a pose for the whole hold |
| `holdsUserStill()` | `true` | `false`: the user drags the body around |
| `requiresEmptyHands()` | `true` | refuses with an item in hand. Return a constant |
| `getWhiffCooldown()` | `10` | the cooldown when nobody was caught |

Somebody caught costs the full cooldown, even when let go early. Nobody caught costs `getWhiffCooldown()`.

**From afar**, with a tongue, a rope, a harpoon: your projectile calls the ability when it touches a body, and the rest is the same.

<!-- code: TongueAbility#ranged title="in the ability" -->

## Carry: `CarryAbility` { #carryability }

![The Nue flies off with a body under its claws](../../mods/missing-missing-no-mi/animations/nue-abduction-900.webp){ .akl-film }

<!-- code: LiftAbility#main title="LiftAbility.java" -->

| Method | Default | What it does |
|---|---|---|
| `getHoldTime()` | `80` | how long at most, in ticks |
| `getCooldown()`, `getMissCooldown()` | `240`, the same | at the end, or when the target got away |
| `getWindup()` | `0` | a moment before the seizing, for the target to step out or guard |
| `getEscape()` | `Escape.anyBlow()` | how the body frees itself: one blow, `afterDamage(total)`, or `none()` |
| `getLostDistance()` | `6` | let go when it is this far from its place |
| `isRefused(user, target)` | `false` | asked at the seizing. `CarryAbility.isGuarding(target)` knows a raised shield |
| `slipsAway(user, target)` | a body that dodges, or turns to its element | *since 7.5.0, on 1.21.1*: such a body is let go. Answer `false` for a hold nothing slips from |
| `getNpcHold()` | `-1` | an NPC lets go after this many ticks. `-1`: holds to the end |

| When | Method |
|---|---|
| the press found somebody | `onReach(user, target)` |
| the body is taken, or got away | `onSeized(user, target)`, `onMissed(user, target, refused)` |
| each tick | `onCarryTick(user, target, ticksHeld)` |
| the end | `onCarryEnd(user, target, end)`: throw it there. `target` is `null` when it is dead or gone |

`end` says why: `TIMED_OUT`, `LET_GO` (a second press), `BROKE_FREE`, `LOST`, `TAKEN` (another ability called `release(user)`), or `CUT_SHORT`.

`carrierLine` and `carriedLine` write a line over the hotbar, with the seconds left, for the one who carries and the one carried.

## Pin: `Pins` { #pins }

*Since 7.4.0, on 1.21.1 only.* The body neither walks, swims nor jumps, but still turns, strikes, guards and uses its other abilities.

<!-- code: HoldExamples#rules title="once, in your ability" -->

<!-- code: HoldExamples#pin -->

- `Pins.pin(...)` is the same, without the way out by a blow.
- `Pins.ticks(user, target)` compares their doriki: 4 seconds for a much weaker body, 2 for an equal, none for one four times as strong. A creature without doriki: 3 seconds.
- `Pins.isPinned(body)` answers on both sides, `Pins.isPinning(user)` on the server only.
- A push still moves a pinned body, and one in the air falls first.

For a body that must do nothing at all, use the base mod's `MOVEMENT_BLOCKED` effect.

## Keep holds fair: `HoldBudget` { #hold-budget }

*Since 7.4.0, on 1.21.1 only.* One hold of 2 seconds is fair. Three in a row are not. `HoldBudget` counts the holds of one user on one body that you take through it or through `Pins`. A `GrabAbility`, a `CarryAbility` or a swallow does not count by itself.

<!-- code: HoldExamples#budget -->

| Rule | Default | What it says |
|---|---|---|
| `withTicks(player, other)` | `40`, `80` | the most, for a player and for a creature |
| `withLink(ticks)` | `20` | a new hold this soon after counts as the same one |
| `withRespite(ticks)` | `100` | then the body is left alone for this long |
| `withMaxSize(times)` | `2` | refuses a body bigger than this many times the user |
| `withSharedRespite(key, ticks)` | none | the respite counts for every user of the same fruit |

It only counts time: holding and drawing stay yours. The end (`why`) comes once, whatever caused it: undo everything there. `HoldBudget.ask(user, target, rules)` answers without holding, `isHeld(body)` whether anybody holds it, and `breakFree(body)` ends every hold that was counted here.

**A body that is held less long**, *since 7.5.0*. Once, in your mod's constructor:

```java
HoldBudget.resist(body -> hasMyPower(body) ? 0.5D : 1.0D);    // half the time, from 0.1 to 1
```

Of several such answers, the smallest counts: they do not multiply.

## Break free of everything: `BrokenHolds` { #breaking-free }

*Since 7.5.0, on 1.21.1 only.* For a user who grows into a giant, or bursts. Grabs, carries, pins, swallows, ice and stuns all let go, whichever mod they come from:

```java
BrokenHolds.breakAll(user, 40);    // and nothing holds them again for 40 ticks
```

- The ability that held them ends as when it loses a body. Its last blow or throw misses them. If it held others too, it goes on for those.
- A poison, a fire and the user's own guard stay.
- To be pressed while held, your technique needs [one line in a list](movement.md#held).
- A hold of your own, made without AkumaLib, asks `BrokenHolds.isFree(body)` before it takes somebody.

## Traps

!!! warning "Damage during a hold"
    `onHoldTick` and `onCarryTick` run every tick: strike with an `Interval` and `hurtTarget`. Keep `hurtBurst` for the single blow at the end. [Which call to use](../core-concepts/damage.md#which-call-to-use)

!!! warning "Never `static`"
    Each player has their own copy of the ability. A `static` counter would be shared by everyone who has the fruit.

!!! note "Big bodies"
    Nobody lifts a body more than twice their size: a grab finds nothing, a carry is refused (`onMissed`, and its cooldown). Ask `AkumaSize.canLift(user, target)` in a hold of your own.

## See also

- [Pull, push and swallow](../utilities/motion.md)
- [Find a target](../utilities/targeting.md)
