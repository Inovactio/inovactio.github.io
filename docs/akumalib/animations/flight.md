---
title: Forms that fly
description: A winged form that leans into its turns, lies down with its speed, dives, rears up before the ground and lands. FlightMotion, FlightLean, FlightDrawing.
classes: [FlightDrawing, FlightMotion, FlightLean]
---

# Forms that fly

!!! note "Since 7.5.0, on 1.21.1 only"

AkumaLib follows what a flying body does, and leans the whole drawing with it: into a turn, forward with speed, down in a dive, back before the ground. You give the numbers of your form, and your model beats its wings.

Only the drawing leans. The box, the eyes, the aim and the camera stay as they are. For the flight itself: [`TwoFormFlightAbility`](../ability-base-classes/movement.md#twoformflightability).

## Lean the form { #lean }

In your `MorphInfo`, before its own scale:

```java
private static final FlightMotion.Rules RULES = FlightMotion.Rules.DEFAULT.brakes(3.5F);
private static final FlightLean LEAN = FlightLean.rolls(1.1F, 60.0F).lies(-15.0F, 15.0F, 40.0F).brakes(-35.0F);

@Override
@OnlyIn(Dist.CLIENT)
public void preRenderCallback(LivingEntity entity, LivingEntityRenderer<?, ?> renderer, PoseStack stack, float partialTick) {
    FlightDrawing.lean(entity, stack, partialTick, RULES, LEAN);
}
```

| In `FlightLean` | In degrees, except the first |
|---|---|
| `rolls(middle, roll)` | the point it turns about, in blocks over its feet, then the roll in the tightest turn |
| `lies(hover, fast, dive)` | how far it leans forward in place, then what speed adds, then a dive. Below 0, it rears up |
| `brakes(degrees)` | the lean just before the ground. It needs `Rules.brakes(blocks)`: from how high |
| `headUp(share)` | how much of it the head takes back: `LEAN.headTurn(motion)`, in your model |
| `carrying(share)` | what is left of it all with a rider on its back. Half by default |

## Beat the wings { #wings }

In your model's `setupAnim`:

```java
FlightMotion.Motion m = FlightMotion.motion(entity, partialTick);
float beat = Math.max(0.5F, Math.max(1.0F - m.fast(), m.rise())) * (1.0F - m.dive());
this.rightWing.zRot = Mth.lerp(m.fly(), FOLDED, beat * Mth.sin(m.wings() * 0.45F));
```

- `fly()` goes from 0 to 1 in 8 ticks: mix the pose of the ground and that of the flight with it, and the wings open and fold by themselves.
- `wings()` is a clock for the beats, faster as the body climbs or brakes.
- `takenOff()` and `landed()` count the ticks since, for a single stroke.

## A flier without a form { #onbodies }

A race or an NPC with wings. In your client setup:

```java
FlightDrawing.onBodies((entity, stack, partialTick) -> {
    if (MyRace.flies(entity)) {
        FlightDrawing.lean(entity, stack, partialTick, RULES, LEAN);
    }
});
```

It is asked for every living body drawn: test the cheapest thing first.

## Good to know

- **One lean, not two.** Do not play the base mod's flying pose (`AkumaFlight.pose`) on a form that leans this way. A model that already lies down by itself keeps the numbers of `lies` at 0.
- **The player's own body, under the wings:** `FlightDrawing.trail(entity, model, fly)` holds the arms and lets the legs trail, `trailLegs` the legs alone.
- **A rider** leans with the body. When your model moves its back, say where it is, at the end of `setupAnim`: `FlightDrawing.seat(entity, this.body, 1.3F)`, the last number being how many times bigger the form draws its model.
- **A box that changes in flight:** call `FlightMotion.tick(entity, RULES)` each tick, on both sides, and `FlightMotion.forget(entity)` as the form ends. Only for a body that you follow.

## See also

- [Poses on forms](morphs.md)
- [NPCs that fly](../ability-base-classes/movement.md#npcs-that-fly)
