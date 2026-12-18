---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - bounty
  - wanted poster
  - title
  - titles
  - escapee
  - raider
  - great escape
  - impel down beaten
  - break-in
  - freed prisoners
---

# Bounty and titles

Since 0.2.0, what you do in Impel Down is worth something outside: bounty, a new wanted poster, two titles and two advancements. Every amount below is the `escapeBounty` row of the [configuration](configuration.md#tower), by level:

| Level | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Escape bounty | 10,000 | 25,000 | 50,000 | 75,000 | 150,000 | 300,000 |

**Bounty is paid only to a player who may gain bounty**: a pirate or a revolutionary, never a Marine, a bounty hunter or a civilian. The titles and advancements come to everyone.

## Escaping your cell

Jailed, then out **through the great gate** of level 0 ([escaping](jailed.md#escaping)):

- your bounty grows by **your cell's level's escape bounty**, at most once a Minecraft day, and a **new wanted poster** is issued;
- you earn the title **Impel Down Escapee** (*"Escape from Impel Down through the great gate"*) and the advancement **Great Escape**, every time, paid or not.

Out of the prison some other way, or let out at the end of your sentence: nothing. Taken out by a Marine's [escort](jailed.md#a-marines-escort), through the great gate or not: no escape either, unless the escort breaks off outside.

## Breaking in

A player who was **not jailed on this trip** — he walked in through the door — and who gets **out of the prison alive**, by any way (the great gate or any other), is paid for the deepest level he reached:

- his bounty grows by **the escape bounty of the deepest level he set foot on** (*"You got out of Impel Down alive from level N! Your bounty grows by ฿..."*), at most once a Minecraft day, with a **new wanted poster**;
- from **level 4** down he earns the title **Impel Down Raider** (*"Break into Impel Down, go down to level 4 or deeper, and get out alive"*).

A trip starts when you come into the prison and ends when you leave it. **A death ends it**: a player who dies in the prison gets nothing for that trip. A visit that stays on level 0 pays nothing.

## Freed prisoners who get out

A prisoner you [freed](prisoners.md#breakouts) who reaches the great gate (a giant, the hall of his level) pays you **a fifth of his level's escape bounty** (*"A prisoner you freed got out of Impel Down! Your bounty grows by ฿..."*):

| Level of his cell | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Bounty for his liberator | 2,000 | 5,000 | 10,000 | 15,000 | 30,000 | 60,000 |

At most **five a Minecraft day**. A liberator who has logged off when he gets out is paid **at his next login**, by the same rule (five a day). Freeing him pays nothing by itself: only his getting out does.

## Impel Down Beaten

The challenge **Impel Down Beaten** (*"Get to level 6, kill the warden and get out alive, all in one trip"*), under [Rock Bottom](advancements.md): in one trip, reach level 6, kill [the warden](staff.md#the-warden) (you, or your pet or summon, in the prison), and leave the prison alive. Two half trips do not count, and neither does a death on the way: the trip starts again. No reward, as for every advancement of the tab.

## The titles

Titles are [AkumaLib](../../akumalib/index.md)'s: once earned, wear one in the **Titles** screen, from Mine Mine no Mi's character screen; it shows after your name in the player list.

| Title | How |
|---|---|
| **Impel Down Escapee** | Escape from your cell through the great gate. |
| **Impel Down Raider** | Break in, go down to level 4 or deeper, and get out alive. |
