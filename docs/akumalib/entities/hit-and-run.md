# Strike, leave, come back

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`HitAndRunGoal` (`com.inovactio.akumalib.api.entities.ai`) is for an NPC that fights on the ground and does not stay in the fray: it strikes for a moment beside its target, goes some blocks off on foot, and its other goals bring it back - the melee walk, or a charge that asks for some way to go.

```java
.addGoalWrapper((mob, core) -> {
    HitAndRunGoal.give(mob, walker -> new HitAndRunGoal(walker, w -> MyFruit.isInForm(w) && !MyFruit.isBusy(w)).setStay(60).setFar(9.0D));
    return new MyChargeGoal(mob, core);
})
```

| Setting | Default | |
|---|---|---|
| the condition | | whether it fights that way now: in the right form, in the middle of no technique. When it stops holding on the way, the goal lets go at once |
| `setNear(blocks)` | 3 | beside its target: from one body's side to the other's |
| `setStay(ticks)` | 50 | how long it fights there first. The time of a technique counts, and the technique is ended before it leaves |
| `setFar(blocks)` | 10 | how far off it goes, side to side |
| `setSpeed(share)` | 1.2 | how fast, a share of its walk |
| `setGiveUp(ticks)` | 60 | the longest it goes |
| `setRest(ticks)` | 60 | before it may leave again |

- **With nowhere to go** (a corner, a pen, no place reached on foot at six tenths of the way), it stays and fights, and asks again a second later.
- It is a goal of the game, not an `AbilityWrapperGoal`: one of those uses its ability as it starts and stops it as it ends. `give` adds it once, at priority 0, and takes off the one the NPC had: call it where the technique makes its own goal.
- It takes the `MOVE` flag, over the melee walk (priority 1). A technique's goal, with no flag, may start on the way.
- For a flier, see [`NpcFlight`](../utilities/npc-fruits.md#how-npc-fruit-users-fly).
