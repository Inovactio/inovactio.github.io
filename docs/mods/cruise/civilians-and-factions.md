---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - faction
  - factions
  - join
  - civilian
  - civilian start
  - marine
  - pirate
  - bounty hunter
  - bounty clerk
  - revolutionary
  - hooded stranger
  - world government
---

# Civilians and factions

Everyone starts as a civilian, and earns a side by what they do.

## How do I join each faction?

With the default settings everyone starts as a civilian, and the side comes later:

| Faction | How to join |
|---|---|
| **Civilian** | You start as one. A Marine goes back to it at the Marine recruiter, a Bounty Hunter at any Bounty Clerk, a Revolutionary with no bounty through a contact, and a pirate by [amnesty or a sentence](../../akumalib/core-concepts/civilian-faction.md#back-to-civilian-life). |
| **Marine** | Speak to the [Marine recruiter](../../akumalib/core-concepts/civilian-faction.md#the-marine-recruiter) at the front desk of a small or large Marine base. He takes a civilian or a Bounty Hunter with no bounty and no crew. |
| **Bounty Hunter** | Sign up with the [Bounty Clerk](#becoming-a-bounty-hunter) of a town that counts you as a Friend, as a civilian with no bounty. |
| **Revolutionary Army** | Find the [Hooded Stranger](#joining-the-revolutionary-army) of a town's black market and do his task, as a civilian with no bounty. |
| **Pirate** | Break the law, or join a pirate's crew: see just below. |
| **World Government** | You cannot: it has no recruiter and the character creator does not offer it. Its people are NPCs. The Marines are the side of the law a player can join. |

**How do I become a pirate on purpose?** As a civilian, any one of these does it:

- **Take a weapon or a Devil Fruit box** from a chest in a Marine base or a village: a pirate at once. Arrows, bullets and cannonballs count as weapons.
- **Strike three different Marines** (or men of the World Government) in one game day. Hitting the same one again does not count twice. A theft of anything else counts as one of the three.
- **Join a pirate crew**: hold an empty Sake Cup, let its captain pour from a Sake Bottle (right click on you), then drink.

Only a pirate can found a crew, so the first pirate of a crew takes one of the first two ways.

**Choosing a side from the start**: with `civilianStart = false` (see [Configuration](configuration.md#inocruise-servertoml)) the character creator offers Pirate, Marine, Bounty Hunter, Revolutionary Army and Civilian. An operator can also change anyone's side with `/change_character faction <player> <faction>`.

## Becoming a Bounty Hunter

A town's notice board has a **Bounty Clerk** beside it (in towns made since 0.6.0). A civilian with no bounty, whom the town counts as a **Friend**, can sign up with him. A [modified human](village-people.md#the-people) needs only to be **Liked** (since 0.9.0): they never rise past Friend.

- He names the hunt: the nearest pirate den or pirate ship within 3,000 blocks that no player holds.
- He pays for each of its men you bring down: **500 Belly** for a grunt, **1,500** for a brute, **5,000** for a captain, and each one raises your name in the town that gave the hunt.
- You leave the Bounty Hunters at any clerk, for nothing.

## Joining the Revolutionary Army

A **Hooded Stranger** hides in the cache of a town's [black market](towns.md#the-black-market). The barkeeper tells a civilian of him once the town counts them as a **Friend**; never a Marine, a man of the World Government, a Bounty Hunter or a pirate.

- He takes only a civilian with no bounty, a Friend of the town, and gives a task first: help beat off a [raid](village-flags.md#raids), or bring down the man of a [wanted notice](village-reputation.md#the-notice-board).
- You can leave through any contact: with no bounty you are a civilian again, with one a pirate.

## Playing a civilian

**Everyone starts as a civilian** (since 0.6.0). The character creator's book no longer offers a side: you earn one by what you do. A player who already had a side keeps it. A server can give the choice back with `civilianStart = false`, under `factions` in `serverconfig/inocruise-server.toml` (see [Configuration](configuration.md#inocruise-servertoml)).

The Civilian has its own flag, wood brown.

- **No bounty, no loyalty.** The Marines, the World Government, the Bounty Hunters and the Revolutionaries leave you alone. Pirates and bandits do not.
- **Striking the law.** The first and the second Marine or man of the World Government you strike in one game day are warned of: "You struck a man of the law". Strike a **third** that day and you are a **pirate**. The count starts again each new day.
- **They strike back.** A Bounty Hunter or a Revolutionary you strike may strike you back for **30 seconds** after your last blow.
- **Raids.** A civilian holds no village, but he can help one. When a [raid](village-flags.md#raids) is beaten off, the village pays each civilian who fought it **50 Belly for every raider he beat**, from its coffer as far as it holds, and counts **a good turn** for each raider.
- **Taking from a village's chests** is a civilian's crime (since 0.6.0), as it is in a Marine base. A weapon or a Devil Fruit box makes you a **pirate** at once; anything else counts as one strike. It also costs the village's [reputation](village-reputation.md#your-name-in-a-village).
