# No punch in the middle of a technique

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`HeldMelee` (`com.inovactio.akumalib.util`) keeps an NPC's fists still while it does something else. Its melee goal goes on beside every technique: a captain that gallops through its target punches it as it goes by, on top of what the gallop deals. A mod may hold those blows back, for its own NPCs.

**Off by default**: nothing changes until a mod says whom to hold and when. Once, at setup:

```java
HeldMelee.whilst(mob -> MyFruit.isInForm(mob) && MyFruit.isBusy(mob));
```

| | |
|---|---|
| held | the blow of Minecraft's `MeleeAttackGoal` and of the base mod's `ImprovedMeleeAttackGoal`, its swing too |
| not held | the walk and the look: it still follows its target; a technique that is a punch; a player |
| after | its next blow falls as soon as it may |

- The condition is asked on the server, only when a blow would fall: it may look at several techniques.
- Several mods may each say theirs: an NPC is held when one of them says so.
- To make an NPC strike and then go away instead, see [Strike, leave, come back](hit-and-run.md).
