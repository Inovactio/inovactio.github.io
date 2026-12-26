# Hold budget

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`HoldBudget` answers one question for every ability that holds a body (a grab, a lift, a pin, a bind): how long in
total, and when may it be held again? One ability with a 2 s limit is fair; three of them in a row from the same user
keep a player helpless. It counts time only: it does not hold, draw or break anything. Players and NPCs, as holders and
as held. Server side.

```java
// once, a constant of the kit
static final HoldBudget.Rules HOLDS = HoldBudget.Rules.DEFAULT;

HoldBudget.Hold hold = HoldBudget.hold(user, target, HOLDS, 40, why -> letGo(target));
if (hold == null && HoldBudget.ask(user, target, HOLDS) == HoldBudget.Answer.TOO_BIG) {
    slow(target); // a giant is slowed, not held
}

// the technique ends early
hold.release();
```

## The rules

| `Rules` | Default | What it says |
|---|---|---|
| `playerTicks` | 40 | the longest one holder holds a player, all his holds together |
| `otherTicks` | 80 | the same for a creature or an NPC |
| `link` | 20 | how long the body may be free before the chain closes: a second hold inside it gets what is left |
| `respite` | 100 | the chain closed or spent, that holder may not hold the body for so long |
| `maxSize` | 2 | a body more than this many times his size (`AkumaSize.sizeRatio`) is refused |

`withTicks`, `withLink`, `withRespite`, `withMaxSize` and `withSharedRespite` give a changed copy. Two holds at once count once; the time the
body is free is not counted. The size is read when the chain opens.

**One budget per holder**: two holders on the same body each have their own.

**A respite against all of them**, off by default: `withSharedRespite(key, ticks)`. While a hold with that key lasts, and
for `ticks` after it ends, no holder of the same key may hold the body again: ten users of one fruit do not take turns on
one player. It is counted from the release, and is the body's: the holder's death does not lift it.

A refused hold refuses the hold only: the ability's damage and push still apply.

## Asking, holding, letting go

- `ask(holder, body, rules)`: `ALLOWED`, `TOO_BIG`, `RESPITE` or `REFUSED`; `left(...)`: the ticks he may still hold it, 0
  when refused.
- `hold(holder, body, rules, wanted, onEnd)`: the `Hold` granted, for `wanted` ticks or what is left, or `null`.
- `Hold.release()`, `release(holder, body)`, `releaseAll(holder)` (he was struck), `breakFree(body)` (it freed itself).
- `isHeldBy`, `heldBy`, `inRespite` (of a holder, or of a key).

`onEnd` runs once for each hold, whatever ends it: `TIME`, `RELEASED` or `GONE`. Undo there what the hold did to the body,
and nowhere else.

## What forgets it

The death of either side, or either leaving its level (logout, another dimension, an unloaded chunk): the holds end with
`GONE`, and no chain or respite is left, but for the shared respite of a body whose holder left. Nothing is saved.
