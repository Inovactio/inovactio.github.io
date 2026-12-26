# Pinned bodies

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`Pins` nails a body where it stands and leaves it its fight: it neither walks, swims nor jumps, and the base mod refuses
it the abilities that move it (`canUseMomentumAbilities`); it still turns, strikes, guards and uses everything else. The
base mod's `MOVEMENT_BLOCKED` also stops its blows: use that one for a body that must do nothing. Players and NPCs on both
sides. Server side.

```java
// once, a constant of the kit: 4 s at most, and no user of this fruit pins the same body again for 8 s
static final HoldBudget.Rules PIN = HoldBudget.Rules.DEFAULT.withTicks(80, 80).withLink(0).withRespite(0)
        .withMaxSize(Float.MAX_VALUE).withSharedRespite(ResourceLocation.fromNamespaceAndPath("mymod", "glare"), 160);

HoldBudget.Hold pin = Pins.pinUntilStruck(user, target, PIN, Pins.ticks(user, target), why -> mark.discard());
```

- `pin(holder, body, rules, ticks, onEnd)`: the `Hold` of the [hold budget](hold-budget.md), or `null` when it is
  refused. `onEnd` runs once, the body already free.
- `pinUntilStruck(...)`: the same, and any blow of the body's on the holder frees it: its fist, its weapon, its arrow, its
  technique, even parried, guarded or dodged. Its thorns do not.
- `ticks(holder, body)`: how long, by their doriki, each counted 800 at least.
- `isPinned(body)`, on either side, and `isPinning(holder)`: what a kit greys out meanwhile is its own to say.

| The body's doriki | Pinned for |
|---|---|
| a quarter of the holder's, or less | 4 s |
| half | 3 s |
| the same | 2 s |
| twice | 1 s |
| four times, or more | not pinned |
| a creature without doriki | 3 s |

A push still moves a pinned body. A body in the air falls, then stays: a kit that spares flyers asks first. It leaves its
mount and gets on no other. Its view does not narrow, as it does at a speed of 0.

What a pin does to the body is never written in a save: a logout, a crash, a death or another dimension leaves nothing
behind.
