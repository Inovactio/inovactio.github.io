---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - reputation
  - standing
  - hero
  - friend
  - sworn enemy
  - fine
  - errand
  - exclamation mark
  - parcel
  - remarkable catch
  - notice board
  - orders
  - wanted notice
  - bounty
  - wish
  - cure
  - sick villager
  - lost villager
  - castaway
  - stolen goods
  - lootr
---

# Errands and reputation

!!! abstract "In short"
    - Each village keeps its own opinion of you, in seven steps from **Sworn Enemy** to **Hero**. A pirate starts at Distrusted, everyone else at Liked.
    - **To raise it**: do the [errands](#errands) of the villagers with an exclamation mark (+10), deliver the [notice board](#the-notice-board)'s orders (+5), grant [a wish a day](#winning-a-village-over) (+3).
    - **What it gives**: from Liked up, cheaper stalls and loans; from Friend, better paid errands; at Hero, 15 % off and a title.
    - **What lowers it**: taking from a chest (-20), striking a villager (-15), killing one (-60). A village that hates you takes a fine at its town hall.

## Your name in a village

Since 0.6.0 every village and town keeps a **reputation** for each player, in seven steps:

| Step | Points | What it means |
|---|---|---|
| **Sworn Enemy** | -300 and below | no errands, the hall is shut to you |
| **Hated** | -299 to -200 | no errands, the hall is shut to you, stalls 25 % dearer |
| **Distrusted** | -199 to -100 | stalls 10 % dearer |
| **Unknown** | -99 to 99 | |
| **Liked** | 100 to 199 | stalls 5 % cheaper, a loan at the [bank](towns.md#the-bank) |
| **Friend** | 200 to 299 | stalls 10 % cheaper, errands pay 10 % more, a larger loan, the [Bounty Clerk](civilians-and-factions.md#becoming-a-bounty-hunter) and the barkeeper's secrets |
| **Hero** | 300 and above | stalls 15 % cheaper, errands pay 20 % more, the largest loan |

- **Where you start.** A civilian, a Marine, a Bounty Hunter or a Revolutionary starts every village at **Liked** (100); a pirate at **Distrusted** (-100).
- **What raises it.** An errand +10, an order +5, a [warehouse](towns.md#the-warehouse) order +15 (shared by the pieces each player brought), a [wanted notice](#the-notice-board)'s captain brought down +40, a raid beaten off +40, your first plot bought in a town +15, each man of a bounty hunt +10, and +1 for every 1,000 Belly you sell there. Since 0.8.0 there are many more ways: see [Winning a village over](#winning-a-village-over).
- **What lowers it.** Taking from a chest -20, a blow on one of its people -15, a death -60, a guard's death -100.
- **Hero** of a village earns the title **Village Hero**.
- **Modified humans** (since 0.9.0) win reputation at half the pace and never pass 299 points, the top of Friend: see [The people](village-people.md#the-people).
- **It spreads.** Your crew gets a quarter of each good deed, but none of your wrongs: since 0.7.0 each player answers for their own. The villages within 1,000 blocks get a tenth of either. A bad name fades by one step every 30 days.
- **You are told** (since 0.7.0): a line on your screen says "Reputation +10 at" the village, and the chat tells you when you become Liked, Hated and so on. Since 0.8.0 the line also says what earned it, and a chat line tells you when you reach a cap.
- **Liked pirates** (since 0.8.0). A pirate whose village likes him, Liked or above, is no longer shunned there for his bounty: its people talk to him and give him errands, the nobles too.
- **A way back for the hated** (since 0.7.0). A village that hates you, or calls you its sworn enemy, takes a **fine** at its town hall: **100 Belly for each point** that brings you back to Unknown. Its errands stay open to you too, and each one done raises you as usual. A Sworn Enemy with empty hands can walk to the town hall: the guards let them come. Draw a weapon or strike, and they come for you again.
- **Your plot stays yours.** Whatever the town thinks of you, even while it is closed to you for a crime, its head still talks to you about your plot and your fine.

## Winning a village over

Since 0.8.0 a village thanks you for much more than errands and orders. Each of these raises your [name](#your-name-in-a-village) there, most of them its [prosperity](village-growth.md#prosperity-a-village-grows) too, and each counts only so many times: the chat tells you when it is enough.

| What you do | Reputation | How often |
|---|---|---|
| **Belly given** at its town hall | +1 for each 1,000 Belly | up to +20 a week in each village |
| **A wish a day**: talk to a villager to hear the one thing he would like today, by his trade, and give it to him with a right click | +3 | once a villager a day, up to +15 a day in each village |
| **A cure**: give a Chemist's remedy or a Cook's dish to a villager sick with the [fever](village-events.md#a-fever-in-the-village), or to a guard an enemy hurt, and he is cured at once | +8 | once a villager a day, up to +40 a day in each village |
| **Repairs**: put back by hand the blocks a raid or an assault broke, before the village mends them itself | +1 a block | up to +20 a raid |
| **The night watch**: kill the monsters that come into the village at night | +2 each | up to +20 a night; a point of prosperity once you have killed five |
| **A feast**: on a [feast day](village-events.md#a-feast-day), a dish for the feast's chef, or a tune on its stage | +5; +10 for a Fine dish or a better score; +20 for a Superb dish or the best score | once each a feast, up to +40 |
| **A lost villager** brought home | +25 | see [below](#lost-villagers-and-castaways) |
| **A castaway** brought to any village | +10 each | see [below](#lost-villagers-and-castaways) |
| **Stolen goods** brought back | up to +30 | see [below](#stolen-goods) |
| **A sick villager** cured in his bed | Belly, Chemist XP and reputation | see [below](#sick-in-bed) |
| **A lesson** at the [school](village-growth.md#the-school) | +5 | once a day in each village |

A wound from a fall, from fire or from a player earns nothing: only one a monster or an enemy gave.

### Lost villagers and castaways

- **Lost villagers.** Every 6 to 9 days, one of a village's people gets lost a few hundred blocks from it. The news on the [notice board](#the-notice-board) and the barkeepers say which way and how far. Find him and right click: he follows you, on foot or into your boat. Bring him home within the day for **+25 reputation** and some prosperity. After a day he walks back alone. See [Configuration](configuration.md#lost-villagers).
- **Castaways.** A [ship in distress](events-at-sea.md#a-ship-in-distress) now carries two or three castaways. Right click and they follow you, onto your boat too. Bring them to **any village** for **+10 reputation each** there. One who follows you stays with you: another player cannot take him while you are near.

#### How do I make them stop following me?

There is **no way to dismiss them** or send them away yourself: right clicking again does nothing new, and there is no command for it. One who follows you stops in three cases:

- **You bring him where he was going.** A castaway in **any village**, a lost villager in **his own village**: he thanks you, you earn the reputation, and he leaves at once.
- **His time is up.** A castaway nobody brought within **one game day** (24 000 ticks, about 20 minutes) of the ship in distress appearing goes his own way and disappears. A lost villager whose day is over walks home alone and disappears.
- **Another player takes him.** Once you are more than **64 blocks** away from him, another player can right click him and he follows that player instead.

While he still follows you, he stands still when you are not there for him: logged out, dead, in spectator mode or in another dimension. When you come back he follows you again, and a world saved with him following keeps him. Left far behind in a loaded area, he is brought to your side, as a tamed wolf is.

### Stolen goods

![](icons/stolen_goods.png){ .item-icon } The chests of pirate ships now hold **Stolen Goods**, taken from the nearest village. The crate says which one, and about what it is worth. Bring it back to the head of that village **within 7 days** for up to **+30 reputation** and some prosperity: the more it is worth, the more it thanks you. Too late, and the village has given it up. Another village does not take it. With **Lootr** (since 0.9.0), where each player opens their own pirate chest, the crate goes to the first player who opens it only: a chest holds one crate of stolen goods, as without Lootr.

### Sick in bed

Now and then a villager falls ill and stays in bed, with the **Chemist's icon** beside the mark over his head. Speak to him to hear the one remedy of the [Chemist](trades/chemist.md) he needs, then right click him with it. He pays you in Belly, it gives Chemist XP, and the village counts it as a cure. If nobody comes, he gets up by himself within two days.

## The notice board

On the market square, a board has two notes: the day's orders, and the news.

**The orders.** The board shows **five small orders every morning**, one for each supplying trade: fishing, hunting, mining, farming and cooking.

- An order asks for one to three of an everyday good of that trade.
- It pays **1.3 to 1.5 times** what the goods are worth to their merchant, in Belly, with a Merchant's sales bonus on top.
- It pays **XP in the trade** too, if you practise it: half of what producing the goods gave.
- One order in four adds a small gift.
- The first player to deliver takes the order.
- Each order is one of the village's people's: the pointer on it says who asks.
- An order delivered is a good turn done to the village: after twenty good turns it will take [your flag](village-flags.md#by-trust).

The bigger orders are the merchants' [contracts](merchants-and-contracts.md), and a town's [warehouse](towns.md#the-warehouse) buys in bulk.

**The news.** The second note tells every event running within 2,000 blocks, as a barkeeper would tell it, with how long it still lasts. A ship at anchor gives its coordinates; a school of fish, a fallen star, a migration, a storm or the fog give a way and a distance. It costs nothing: you only have to come and read. The events themselves are told in [Village events](village-events.md) and [Events at sea](events-at-sea.md).

**Wanted notices** (since 0.4.2). At the head of its news a board may post one man: the captain who leads the Marines or the pirates **holding a village nearby**, by his name and rank, with the village he holds and where it lies.

- A village the Marines keep, or nobody, posts a pirate captain; one a pirate crew or the Revolutionaries keep posts a Marine officer. It is the nearest such leader within 3,000 blocks.
- Whoever strikes the last blow is paid **5,000 Belly by every village that posted him**, and has done each of them a good turn.
- Nothing is paid for a man of your own side: a Marine who beats a Marine captain gets nothing, and the notice comes down.
- A notice stays **a week**, or until its man falls or is relieved. The board is then bare for three days before the next.

![A wanted notice at the head of a board's news: Barlo, Pirate Captain, 5 000 Belly](pictures/wanted-notice.png)

## Errands

Since 0.4.2 the people ask things for themselves. Now and then **one inhabitant of a village, two in a town**, has an **exclamation mark** over his head, seen from 24 blocks. Speak to him: he says what he wants, what he gives for it and how long he waits, and a button hands it over once you carry it all.

![A villager with the exclamation mark over his head](pictures/errand-mark.png)

![Spoken to, he says what he wants, what he gives and how long he waits](pictures/errand-asked.png)

He waits **3 days**, then somebody else asks. The first player to bring it has it. Guards, children and the keepers of the inn, the warehouse and the hall ask nothing, and a village with nobody at its head has no errands.

| What he asks | Who asks | What it pays |
|---|---|---|
| **Goods of a trade** | a fisherman: fish, now and then Bait or a Scent Lure; a farmer: crops; a craftsman: ores; the women: a Cook's dishes; an old man: a Hunter's catches | 1.5 to 1.7 times what the goods are worth (the board pays 1.3 to 1.5), XP in the trade, a Merchant's bonus |
| **A parcel to carry** (one time in four) | anyone who asks, for somebody he names in another living village within 4,000 blocks | paid on arrival by the one it is for: 200 Belly and 1 more for every 2 blocks of the way, 2,000 at most |
| **A remarkable catch** (one time in four) | a fisherman: one fish of a given size, bigger than most of its kind; an old man: one creature of the rarer half of the Hunter's | 1.8 to 2 times what such a catch is worth, XP in the trade |

- **The Parcel** is an item: whom it is for, where he lives and what he pays are written on it. The one who waits for it shows the mark too, for 7 days; if he is not about, the one at his village's head takes it for him. He pays however late it comes.

![The Parcel's tooltip: whom it is for, his village and what he pays](pictures/parcel.png)

- A fish too small is not taken. Of several big enough, the smallest goes.
- Every errand done is **a good turn** for the village that asked: after twenty it will take [your flag](village-flags.md#by-trust). For a parcel, it is the village that sent it.
- Since 0.8.0 the **icon of the trade** the errand is for shows beside the mark over his head.

## What they ask for

Since 0.8.0 a village mostly asks, on its notice board and in its errands, for **what its own land gives**: its fish, its creatures, its ores, its crops and its dishes. Now and then it asks for something **rare or from another land**. That pays more Belly, brings the village more prosperity and you more reputation.

## Where you stand

The window of the one at a village's head has a part named **Your standing** (since 0.4.2):

- the **good turns** you did the village, and how many are left before it would take your flag;
- what its **stalls take off** for you, and why: a Merchant's bargain, a fever you helped with, your flag or your side;
- for one of the group that holds it, its **loyalty**.

![The part named Your standing in the head's window](pictures/your-standing.png)

A village closed to you does not open that window: its head says **for how long** it stays closed, in hours under a day, in days from there.
