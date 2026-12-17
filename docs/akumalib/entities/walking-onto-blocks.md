# Walking onto blocks

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

*Since 7.2.0 (#904).* `com.inovactio.akumalib.api.entities.ai.WalkOntoGoal` walks a mob ONTO one block after another: a waiter to his posts, a prisoner along his way out, a guard on his rounds. Its subclass says where to stand next and what to do once there; the goal finds the way, waits when there is none, and tries again.

```java
final class RoundsGoal extends WalkOntoGoal {
    RoundsGoal(Waiter waiter) {
        super(waiter, 0.85D, 40, false);   // speed, ticks to wait after a way that stops short, walk it anyway
    }

    @Override
    public boolean canUse() {
        return ((Waiter) this.mob).post() != null;
    }

    @Override
    protected BlockPos target() {          // asked each tick: null, nothing to do
        return ((Waiter) this.mob).post();
    }

    @Override
    protected void arrived(BlockPos post) {
        ((Waiter) this.mob).nextPost();
    }
}
```

## What it does for you

- **Onto the block itself.** The way is searched with a reach of 0 (`createPath(pos, 0)`). The game's `moveTo(x, y, z, speed)` is content with the block beside its target: a mob stopped a block short, never "arrived", and stood there until its patience ran out.
- **A way that stops short** (`!path.canReach()`, or no path at all, as for a mob off the ground) is not walked by default: such a way ended on a chair's top. The mob waits `wait` ticks and searches again. With `walksShort`, it walks it as far as it goes first, then waits: a crowd at a door thins as it comes. `fellShort(target, n)` is told each time, `n` counted since it last arrived: give the target up there, or break out.
- **No search while a path is under way** to the same block: asked again then, `createPath` hands back the path in progress, whatever it reaches, and sets the navigation's target as it does. A new target stops the old path first.
- It is **ticked every tick**, and stands a `target()` that is not there yet: a goal's `tick()` runs in the very tick it starts.

## What you may change

| Method | By default |
|---|---|
| `on(target)` | the feet in that very block, flat, and less than a block from its level (a slab, a carpet). Wider for a crowd or a big body |
| `path(target, wide)` | the mob's navigation, reach 0, whatever `wide` |
| `widens()` | false. True: a search that stops short is followed at once by a wide one, `path(target, true)` (a longer search range), before any wait |
| `maySearch()` | true. A share of searches between many walkers: false, and it searches at a later tick |
| `fellShort(target, n)` | nothing |
| `speed()` | the speed given to the constructor |

The goal takes the `MOVE` flag. `canUse`, `canContinueToUse`, `start` and `stop` are yours.
