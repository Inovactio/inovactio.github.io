---
title: Professions
description: Add a trade that players level up in, give its experience, set its curve and its perks, and follow the server's choice of one trade or all of them.
classes: [Profession, ProfessionKind, ProfessionCurve, ProfessionProgress, AkumaProfessions, ProfessionXpEvent, ProfessionLevelUpEvent, ProfessionChangeEvent, ProfessionUnlocks, ProfessionXpBoostEffect, AkumaAmounts]
---

# Professions

A cook, a fisher, a hunter: trades with levels, from 1 to 100. AkumaLib keeps the experience, the levels, the screen and the save. You say which trades there are, and what gives experience.

## Declare one { #declaring-a-profession }

<!-- code: MyProfessions#main title="MyProfessions.java" -->

Load the class in your mod's constructor, and put `MyContent.REGISTRY.PROFESSIONS` on the bus. Without that, the profession does not exist, or the game stops as it starts. Its name is the text `profession.mymod.fisher`.

`ProfessionKind.CRAFTING` makes things at a [workstation](workstations.md), `GATHERING` takes them from the world.

## Give experience { #reading-and-granting-xp }

<!-- code: MyProfessions#xp title="server; the level is known on both sides" -->

`getProgress(player, profession)` has what a bar needs. On the client, only the player's own levels are known.

In Crew mode, `addXp` gives nothing for a trade the player does not have: no need to check first. For a tool, a door or a screen, check:

<!-- code: MyProfessions#may title="on both sides" -->

### Change what is given { #events }

<!-- code: MyProfessions#event title="ProfessionXpEvent" -->

`ProfessionLevelUpEvent` comes after a level: one gain may pass several, so compare `getOldLevel()` and `getNewLevel()`.

A dish that gives more experience:

<!-- code: MyProfessions#boost title="for a meal" -->

## The curve { #levels-and-the-xp-curve }

From level L to the next: 50 × L^1.5. So 50 for the first level, 49,252 for the last, and 1,975,061 in all.

| Where | How |
|---|---|
| your code | `new Profession(kind, 100, new ProfessionCurve(40, 1.4))` |
| a data pack | `data/mymod/professions/fisher.json`: `{"base_xp": 40, "exponent": 1.4}` |
| the server | <span id="server-settings-curves-and-xp-multipliers"></span>`curves`, in [`akumalib-server.toml`](../core-concepts/index.md#server-file). It wins over the two others |

Only the experience is saved, through death too. Change the curve, and the levels of everybody follow. Remove the mod of a profession, and its experience waits for it.

In the same file: `xpMultiplier` for all the trades, <span id="what-a-death-costs"></span>`deathXpLoss` for what a death costs (`KEEP`, `PERCENT` or `ALL`).

## All of them, or one? { #solo-and-crew }

`professionMode`, in the same file:

| Mode | What |
|---|---|
| `SOLO` | a player practises them all |
| `CREW` | one per player, chosen in the [character creator](../utilities/character-creator.md) or on the professions screen |
| `AUTO` | Solo when playing alone or on a local network, Crew on a server |

`maxTrades` lets a player have more than one in Crew mode, the next one at level `nextTradeLevel` of the last.

!!! danger "`choose` and `reset` set all the trades back to zero"
    To add a trade, use `takeNext`; to change one, `forget(player, old, new)`. `ProfessionChangeEvent` comes before each of them, and may refuse it.

## Its page { #perks-and-unlocks }

The **K** key opens the list, and a click opens the page of a trade. It shows:

- the **perks**, given by `withPerk(level, text)`. It is only a line: giving the bonus is your work;
- the **titles**, given by [`withTitle`](../utilities/titles.md);
- what each level opens: AkumaLib lists its recipes, seeds and blocks by itself. For anything else:

<!-- code: MyProfessions#unlock title="your mod's constructor" -->

`withIconTexture` gives a picture instead of an item.

## See also

- [Workstations and gathering](workstations.md)
- [Talent webs](talent-webs.md)
- [The command `/profession`](../reference/commands.md#profession)
- [Advancements](advancements.md)
