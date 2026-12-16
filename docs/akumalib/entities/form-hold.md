# How long a form is held

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

An NPC, a tamed beast or any other `Mob` that takes a form keeps it for a **least time**, set by the form's part in its fruit. A form flipped after every technique reads as a glitch. Class: `api.morph.FormHold`.

| Part in the fruit | Least time | Constant |
| --- | --- | --- |
| The heart of the fruit | 30 to 40 s | `HEART` (600), `HEART_LONG` (800) |
| A main fighting form (the default) | 20 s | `MAIN` (400) |
| A short form, a charge or a way to move | 10 to 15 s | `SHORT` (300), `BURST` (200) |

## Declaring a form's time

```java title="MyFruit.java (common setup)"
FormHold.declare(MyHybridAbility.INSTANCE, FormHold.HEART, FormHold.HEART_LONG); // longer while its fruit is awakened
FormHold.declare(MyWholeAbility.INSTANCE, FormHold.BURST);
```

A form never declared is a main fighting form. A form that ends by itself (a set duration) is never held past its end.

## The rule an AI follows

1. **Held:** `FormHold.held(body, form)` is true while the form was taken less than its least time ago. The time is the form's own continuity: a target lost for a tick does not start it again, from one fight to the next.
2. **Leaving:** once that time is over, the body leaves its form only when nothing of the form's own can be used any more: `FormHold.mayLeave(body, form, ownUsable)`. It then takes the other form if one of that form's own techniques is ready. With nothing to do in either form, its own rule picks, often the distance to its target.
3. **Dropping:** the form drops when the target is lost, even before its least time is over. `FormHold.foe(mob, last)` gives the target, or the last one while it lives (a wall between them drops the target for a tick); null once it is dead, removed, unloaded or farther than 64 blocks (`LOST_PAST`; `foe(mob, last, blocks)` for another distance).
4. **Room:** the room a form needs is checked only when the form is taken, never while it is held.

It is the same for an NPC and for a beast: nothing here assumes a kind of NPC, and the target is the body's own `Mob.getTarget()`. A player is never held.
