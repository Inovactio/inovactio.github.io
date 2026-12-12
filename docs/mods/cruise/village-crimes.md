---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - crime
  - theft
  - bounty
  - closed village
  - village guard
  - village killer
  - vice admiral
  - bounty hunters
  - marine
---

# Crimes and punishment

!!! abstract "In short"
    - **Strike a villager**: +100 Belly of bounty, and the village is closed to you for a day. **Kill one**: +1,000 Belly, and three days. Double for a child or a town's guard.
    - **Break its blocks by hand**: two warnings a day, then each one costs what a blow costs.
    - **Kill near the Marines**: if they have a post or a base within 1,000 blocks, a captain and 4 soldiers land 30 seconds later.
    - **Wipe out a village**: a very large bounty, every village within 1,000 blocks closed for 30 days, and hunters after you from the second one on.

## Hands off the villagers

| What you do | What it costs |
|---|---|
| Strike a civilian | your bounty rises by 100 Belly, and the village is **closed to you for a day** |
| Kill a civilian | your bounty rises by 1,000 Belly, and the village is closed to you for **three days** |
| The same to a child, or to a [town's guard](towns.md#the-guards) | double |
| Row a moored boat away from the port | a theft: it costs what a blow costs |
| Break the village's blocks by hand | the first two in a day are warnings; each one after that costs what a blow costs |

A player whose faction has no bounty, a Marine, loses loyalty instead. The civilians around run home, and the village's Marines come for you; in a town its guards come too.

- The one at the village's head is a villager like the others: the same costs.
- **Killing one of a village's people earns nothing**, whoever it is.
- A death that follows your blow by a moment (a fall, a fire, your own animals) is counted as yours.
- A crime in a village that flies your own group's flag also costs it some of its [loyalty](village-flags.md#loyalty).

**A crime tells what it cost** (since 0.7.0): striking or killing a villager says how much your bounty went up, or your Marine loyalty went down, and how much reputation you lost.

**Fighting back is no crime** (since 0.7.0). When a mob of any mod attacks you first in a village, the blocks your fruit's attacks break while you fight it, and the villagers and guards they catch, cost you nothing for half a minute after its last blow. The village rebuilds the blocks as usual. Blocks you break by hand and villagers you punch still count.

While a village is **closed** to you, its people refuse to talk, its merchants do not trade with you and its notice board will not deal with you. A closed town also has no room for you at its inn, takes nothing from you at its warehouse and closes the stall you rent in its market hall, and its guards go for you on sight. Sitting in a moored boat at the pier costs nothing; rowing it away does.

## A village defends itself

Since 0.7.0:

- **Guards of its own.** Every village has **2 guards**, and a town 2 more beside its barracks' own, posted round the square. One who dies is back three days later, like any villager. In a world played with 0.6.1, each village gets its two guards the first time a player comes near it.
- **The Marines come to help.** When a player kills a villager and a Marine post or base stands within **1,000 blocks**, **4 soldiers and a captain** land at the edge of the village **30 seconds** later and go for the killer. Once a day per village. Nobody comes in a peaceful world.
- **Villagers run.** A frightened villager far from home runs away from the attacker, out of the village, and comes back when the fright is over.

See [Configuration](configuration.md#defence) to change or turn this off.

## Village killers are hunted

Since 0.7.0 wiping out villages is punished harder.

- **A bounty that climbs.** Each village you help wipe out within **30 days** of the last one doubles your part of its bounty again: x1, x2, x4... After 30 days with none, the count falls back to zero. The whole server is told. The bounty stops at the highest Mine Mine no Mi allows.
- **Banned from the towns.** Every living village within **1,000 blocks** of the dead one closes to you for **30 days**.
- **Someone comes for you**, from your **second** village on, at the next dusk, out of any village: either the Marines' **vice admiral** with his squad, or **bounty hunters**, drawn each time.
    - The hunters come 3 times in 10, and 1 time in 10 more for each 10 million Belly of your bounty, up to 8 in 10. A Marine player always gets the hunters.
    - Under 10 million Belly, two hunters come; up to 50 million, three hunters and a seasoned one; above that, a veteran with Haki and two seasoned hunters.
    - The vice admiral's squad grows with each village after that, up to twelve men; past that it gets stronger ranks instead: brutes, snipers, then captains.
    - They follow you for a day, and come back when you log in again. When the hunt ends while you are far away or in another dimension, the whole squad leaves.
    - Beaten by a player or a crewmate, each hunter leaves Belly, and sometimes his weapon.
- **No hiding behind your side.** A Marine or a civilian who wiped out villages is fought for real by those sent after them. A Marine who kills the hunters or the Marines sent after them loses no Marine loyalty for it.
- **A Bounty Hunter player** sees at the [bounty office](towns.md#the-bounty-office) who is hunted.

See [Configuration](configuration.md#punishment).
