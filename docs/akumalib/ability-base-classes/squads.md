# Squads

!!! note "The size and the return of each user: AkumaLib 7.4.0, on 1.21.1 only"
    `SquadAbility` itself has been there since 5.0.0. `size(owner)`, `returnTicks(owner)` and the fan that closes up are new in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without them.

`SquadAbility` is a squad that fights for its user while the ability is on, until a second press: biscuit soldiers, clay golems. The members are tamed animals (`TamableAnimal`) owned by the user, who may be a player or an NPC.

## What the class handles

- **The rising:** the whole squad at the press, in a fan before the user, on the ground the ability finds for each. A big user's members rise from the side of the body, not inside it.
- **The return:** a broken member forms again after a while, each on its own clock, for as long as the ability is on. Its entity says so with `SquadAbility.lost(owner, core, ticks)`.
- **The count:** every second the squad is counted again. One lost far away or taken by the world comes back too, and one found again past the size comes apart, the farthest first.
- **The end:** they all come apart when the ability ends, at the user's death or departure too, then the cooldown starts.

## What to implement

| Method | For |
|---|---|
| `create(level)` | a new member, not placed yet |
| `form(member, owner, foot, place)` | makes it the owner's, standing at `foot`; `place` goes from 0 to the size less one |
| `dismiss(member)` | breaks it up |
| `groundAt(level, at)` | the ground it would stand on near `at`, or `NaN` |
| `onRaised(level, member, foot)` | its look and its sound as it rises (nothing by default) |
| `counts(member)` | whether it still counts as standing (yes by default); one breaking up does not |
| `weight(member)` | how many of the squad it is (1 by default); a giant made of three is 3 |

## A squad that grows with its user

*Since 7.4.0.* The size and the return given to the constructor are only defaults. Override `size(owner)` and `returnTicks(owner)` when they depend on the user, an awakened fruit for example:

```java
@Override
protected int size(LivingEntity owner) {
    return Awakenings.canUnlock(owner, MyItems.MY_FRUIT) ? 5 : super.size(owner);
}

@Override
protected int returnTicks(LivingEntity owner) {
    return Awakenings.canUnlock(owner, MyItems.MY_FRUIT) ? 120 : super.returnTicks(owner);
}
```

Both are read at each use, so a squad already standing follows. When the size goes up the missing members are noticed one a second and each takes the return's time. When it goes down the farthest come apart at the next count. A clock already running keeps the time it was given. `lost` still takes its ticks from the caller: an entity that calls it passes the return its owner has now.

The fan follows the size (`SquadAbility.angleOf(place, size)`): 55 degrees between two neighbours up to three members, then closer together so that the whole squad stays within 70 degrees to each side. Five stand 35 degrees apart.
