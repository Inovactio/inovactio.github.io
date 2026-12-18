---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - arrest
  - arrested
  - jail
  - surrender
  - sentence
  - escape
  - riot
  - hook
  - depot
  - confiscation
  - bounty
  - nearest prison
  - distance
  - escort
  - handcuffs
  - rumours
  - clues
  - release
  - boat
---

# Jailed

## The arrest

A player of the **pirates** or of the **Revolutionary Army** beaten by the Marines is not killed: **the killing blow is stopped**, he is healed, and he is taken **to a cell** of the nearest prison.

- **Who arrests**: the base mod's Marines (grunts, brutes, snipers, captains, vice admirals), Pacifistas, the tower's own guards, and **players of the Marines or bounty hunters** (that last one can be turned off: `arrest.pvp`).
- **No arrest** for a death in the void, by `/kill`, or by your own hand; a totem saves you first as usual. Nobody is arrested again in the **10 minutes** after getting out.
- Beaten by a guard **inside a tower**: jailed in that tower, on the level you fell on, at once.
- No prison [near enough](#how-far-is-the-nearest-prison): you die as usual.
- **Beaten outside** a tower, you are not thrown into your cell on the spot (since 1.0.0): **cuffed**, with **Slowness X** and **Resistance V**, you wait where you were beaten, under *"Arrested!"* and *"You are being taken to Impel Down..."*, until your cell is ready: **30 seconds at most**. Your gear is already safe in your prison record meanwhile, even if you log out.
- A Marine player may also [take you down himself](#a-marines-escort), cuffed and on a leash.

A civilian, a Marine or a bounty hunter beaten in the tower is not arrested: he simply dies.

### How far is the nearest prison?

It can be far: the mod looks for a prison up to **about 25,000 blocks** from where you were beaten, in every direction, and takes the nearest. When there is none that close, you die as usual.

- **It follows the config.** The distance is a little over **8 times `cellSize`**, the size of the squares prisons are placed on (3,072 blocks by default, see [Configuration](configuration.md#gates)). With `cellSize` at 1,024 it is about 8,400 blocks. A world keeps the `cellSize` it was started with.
- **The prison need not be found first**: one nobody has ever visited counts.
- **Only prisons standing fully inside the world border** count (since 1.0.0). With none, a defeat by the Marines is a normal death.
- **Sent from the Nether**, you go to the prison of your overworld place (your Nether coordinates times 8), not to the one nearest your raw Nether coordinates.
- **Its Gate of Justice must stand**, or be due in chunks not generated yet: on a map generated before the mod, a prison nobody can walk into is skipped, unless none in reach has its gate (see [Configuration](configuration.md#gates)).
- **A server can choose one prison** for everyone: `arrest.fixedPrison` in the [configuration](configuration.md#arrest).
- **The way back**: when your time is done, you come out **before that prison's Gate of Justice**, however far it is, [with an oak boat](#your-sentence). If you escape by the great gate, you come out at that prison too.

### Which level

By your bounty:

| Bounty | Level |
|---|---|
| under 15,000 | 1 |
| 15,000 | 2 |
| 50,000 | 3 |
| 75,000 | 4 |
| 100,000 | 5 |
| 250,000 or more | 6 |

**A giant** goes to a [giants' cell](prisoners.md#races-and-giants) of level 6, whatever his bounty. A datapack can change the thresholds: `data/inoimpel/arrest/level_bounties.json`.

## Giving yourself up

A pirate can surrender to the **Marine recruiter** of [AkumaLib](../../akumalib/index.md) (talk to him): **"Give yourself up"** sends you to a cell for your sentence, without your weapons. A surrendered pirate gets no riot, and he cannot force his door with a hidden hook, but when his time is done **he walks out a civilian**. (The recruiter also offers an amnesty for half your bounty.) The Marines refuse a pirate who ever had a bounty over 500,000, and one still in a crew.

## Sent by an operator

```
/akumalib faction prison send <player> [minutes] [level]
```

jails a pirate for the given minutes, on the given level (1 to 6; by his bounty if not given). `/akumalib faction prison end <player>` lets him out as if his time were done, `/akumalib faction prison lift <player>` lets him out still a pirate.

## In the cell

On arrival the chat says: *"Arrested! Jailed on level N of Impel Down for M minutes. Keep an ear on the other prisoners..."* (with no sentence: *"...only an escape gets you out. Keep an ear on the other prisoners..."*).

- **Your gear** goes to **the depot of your level**: only you, or an operator, can open its chest. Where it is, the chat tells you **when your cell opens**, as a reminder to fetch it on your way out: *"Your gear is in the level's depot, (way) of your cell: only you can open its chest"*. It cannot be broken, blown up or emptied by a hopper. The server may take only your armour and hotbar, or nothing (`arrest.confiscate`).
- **Kairoseki cuffs** hold you while your cell is shut: **no abilities**, and if you get out of the cell some other way you are put back.
- Shut in your cell, the guards leave you alone, and you neither starve faster on level 3 nor freeze on level 5.
- **Always a real cell**: since 1.0.0 a player is never set down in level 4's pens of hung prisoners or in level 5's blocks of ice, where he used to be put in the bricks and suffocate. A player jailed in such a place by 0.2.0 is moved to a real cell of his level.
- **A cell left open** is shut for its next prisoner.
- **Die in the tower while jailed** and what you drop is kept with your gear in your record, given back at your release.

## Your sentence

**2 minutes, plus 1 minute for every 5,000 of bounty, 30 minutes at most**, counted only while you are online. The action bar shows what is left.

When your time is done (or an operator lifts your sentence), you come out **in front of your prison's Gate of Justice**, on the landing before its door, **your gear back in its own slots**, your armour on, and **an oak boat** to sail away with (dropped at your feet if your inventory is full). The door's sound plays for you too. With no prison standing there any more (a map generated before the mod), you go back where you were taken, or to the world's spawn. You stay a pirate (a surrendered one comes out a civilian). A hidden hook you found is taken off you. The server may turn sentences off (`arrest.sentence`): then only an escape gets you out.

## Escaping

| Way | How |
|---|---|
| **Snatch a key** | Every few minutes (about 3) a jailer of your level comes to your bars on his round, for about 10 seconds; he steps right up to the bars. **Hit the cell door** (your hands are cuffed): the blow reaches the jailer behind it and you snatch his **cell key**: *"You snatched the jailer's key!"*. A blow at a jailer who is not on his round does nothing. |
| **A riot** | About every 20 minutes of your time, the prisoners riot: every cell around yours opens, yours too, and the level's alarm goes off. Since 1.0.0 a riot comes **at 40 to 80 % of your sentence at the latest**. |
| **The hidden hook** | Searching your cell, you may find a **hook** under a flagstone: one time in ten on levels 1 to 3, **one in four on levels 4 to 6** (one in ten everywhere before 1.0.0). Hold it by your door for **90 seconds** (3 minutes before 1.0.0) and the lock gives way (*"Forcing the lock... N%"*). Only an arrested prisoner can, not one who gave himself up. |
| **A friend** | Someone opens your cell from outside: a cell key, the control desk, a pickaxe. |

Once your cell is open, your cuffs come off and your abilities come back; the chat says *"Your cell is open: get out of the prison to escape!"* — and from then on **the guards hunt you** like any intruder. Your gear is still in the depot, and the chat now says which way: go and take it on your way. Newkama Land, [the hidden refuge](newkama-land.md) between levels 5 and 6, is a place the guards leave you alone.

**Out through the great gate** of level 0 and you have escaped: your bounty grows, a **new wanted poster** is issued with it, and you earn the title **Impel Down Escapee** and the advancement **Great Escape** ([bounty and titles](renown.md)).

| Level of your cell | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Bounty for the escape | 10,000 | 25,000 | 50,000 | 75,000 | 150,000 | 300,000 |

At most **one escape bounty a day** (a Minecraft day): after that, *"No more bounty for an escape today"* (the title and the advancement come all the same). Only a player who may gain bounty is paid: a pirate or a revolutionary, never a Marine, a bounty hunter or a civilian.

- **Back in your shut cell** (or killed, or beaten again while loose): you are a prisoner again, and your time goes on. A loose prisoner who dies has his door shut again: back in his cell, he stays a prisoner.
- Leaving the tower **some other way** than the great gate: you are free, but with no bounty for it.

### Clues { #clues }

Since 1.0.0 a jailed player hears how to get out:

- **The jailer at your bars** jingles his keys and says a line over his head for 3.5 seconds, seen even through level 2's solid doors: *"Keys, keys... all here. Nobody's going anywhere."*, *"Back from the bars, scum!"*, *"Lights out in there!"*, *"Nobody gets out on my watch."*
- **The other prisoners whisper rumours** to a jailed player near them (one line in two, when the nearest player is jailed):
    - *"Psst... the guard on his round, the key hangs on his belt. Hit him through the door!"*
    - *"Cells rattle every night now... a riot's coming, I tell ya."*
    - *"Old Gerry scraped a hook out from under a flagstone once. Search your cell!"*
    - *"They say there's a paradise under level 5... Ivankov's."* ([Newkama Land](newkama-land.md))
    - *"Only way out is the great gate on level 0. Shiki flew out... we can't fly."*

## A Marine's escort { #a-marines-escort }

*Since 1.0.0.* A player on the **World Government's side** (a Marine, the base mod's World Government, or a faction allied with it; not a bounty hunter) can take a prisoner down to a cell himself.

1. **Cuff him.** Beat him down and put the base mod's **handcuffs** on him, normal or kairoseki (explosive ones do not count). Who can be taken: a freed or escaped player, a pirate or revolutionary player (when `arrest.pvp` is on), a loose prisoner of the tower, or a pirate or revolutionary NPC. The Marine reads *"You escort (name): take them to a free cell of Impel Down and use its door"*, the prisoner *"Cuffed: (name) takes you to Impel Down"*.
2. **Take him down.** The prisoner is cuffed in kairoseki and **pulled on a leash**; if he falls behind he is caught up. He goes along through the prison's door and in [the staff lift](keys.md#the-lift-key). The guards let the pair pass.
3. **Lock him up.** Click the door or grille of **any free cell, on any level**: no key needed. A player is jailed there **as if arrested** (his time, his depot, his cuffs); an escaped player is put back and locked in; an NPC becomes one of the tower's prisoners, in stripes. *"(name) is in their cell, level N"*.

If a player cannot be taken (the arrest of players is off, or he just got out), the Marine reads *"Cuffed, but no player is arrested now"*. Refused at the cell, with a message: a prisoner the prison will not take (*"This prisoner cannot be jailed here"*), a cell a jailed player holds (*"A prisoner already holds this cell"*), a cell of the wrong size (*"A giant goes in a giants' cell, anyone else in a man's cell"*), a prisoner too far from the door (*"Bring your prisoner to the door first"*).

**The escort breaks off**, the prisoner freed and uncuffed (*"The escort is broken: you are free"*), if the Marine goes **more than 16 blocks** away, **strikes a guard**, logs out or dies; the Marine reads *"The escort of (name) is broken: they are free"*. If the prisoner himself is gone (dead, logged out), *"Your prisoner is gone: the escort is over"*. A loose prisoner taken out of the tower this way is **no escapee**: no escape bounty, and his time is not lifted, unless the escort breaks off outside. The Marine's plain handcuffs do not stay on the prisoner on the way, after his release or after a death.

## The World Government's side, who loot { #marines-and-bounty-hunters-who-loot }

The Marines, the whole World Government's side (since 1.0.0: the base mod's World Government and any faction allied with it) and the bounty hunters may not loot the prison. Taking from a tower chest, breaking one, freeing prisoners, or striking a jailer counts. The first time, a warning; **the second time, you turn pirate**, with a bounty of at least that level's escape bounty (10,000 on level 1 to 300,000 on level 6). Taking back your own gear from a depot does not count.
