# Sweeps and late steps

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

A player's own game moves him. The server only hears of him, by steps: long ones, several at once after a hiccup, and a round trip late. Two small classes keep a rush's blows right.

## `AkumaSweep`: whom he went through

```java
for (LivingEntity body : AkumaSweep.met(level, user, from, to, across, body -> !this.struck.contains(body.getUUID()) && this.mayStrike(user, body))) {
    // the nearest to `from` first
}
```

- `from` and `to` are two places of his feet; `across` is how far from that way it reaches, already sized, never less than half his own width.
- A body counts by its box: half its width more across, as high as he is and it is, no wall between that way and its middle or its eyes.
- It strikes nobody and remembers nobody. "Once a rush" goes in the filter.

`RushThroughAbility` strikes with it, and so do `MoveAbility` and [Spear Charge](../ability-base-classes/weapon-techniques.md) when several steps are heard at once.

## `LateSteps`: his last steps

For a rush **the server leads** (it sends a velocity each tick). A distant player plays his last steps once the rush is over.

```java
private final LateSteps steps = new LateSteps();

private void start(LivingEntity user, IAbility ability) {
    this.steps.start(user);
}

private void tick(LivingEntity user, IAbility ability) {
    Vec3 from = this.steps.heard(user);     // where he was the tick before
    // ... send him a step ...
    this.steps.sent(blocks);                // how long that step is
    this.strike(user, from);
}

private void end(LivingEntity user, IAbility ability) {
    this.steps.finish(user, from -> this.strike(user, from));
}
```

- `finish` calls `strike` each tick until he was heard going as far as he was sent. For an NPC, and for a player less than 25 ms away, it does nothing.
- What counts is the way he was sent. His latency, an average, only says how long to wait: 500 ms and 4 ticks at most.
- `forget()` when something stopped the rush (its first blow, a wall, a second press): his steps still on their way strike nobody.
- `several()`: he was just heard more than a step and a half at once. A search round him misses whom he stepped over: `AkumaSweep.met(level, user, from, user.position(), ...)`.

`MoveAbility` has one (`lateSteps`), started and finished for you: a subclass that overrides `duringContinuity` without `super` calls `heard` and `sent` in its tick.

A rush his own client leads (`RushThroughAbility`, `DiveStrikeAbility`) waits for him by itself.

To test one, play it for a far player: [`LateGame`](test-players.md#a-player-whose-game-is-far).
