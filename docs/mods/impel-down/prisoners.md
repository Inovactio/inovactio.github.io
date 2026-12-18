---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - prisoners
  - cells
  - breakout
  - jailbreak
  - riot
  - giants
  - races
  - devil fruit
  - names
  - follow
  - kuja
  - rumours
  - stoop
  - crawl
---

# The prisoners

Every level from 1 to 6 is full of prisoners in their cells, more of them than guards. Each wears the stripes — a short-sleeved shirt and calf-length trousers, or a long-sleeved shirt and long trousers — and slip-ons, and kairoseki cuffs on his wrists. **Six in thirty are women**, the rest men.

Since 0.2.0 **every prisoner has a name**, then his number: the level's letter (E on level 1, then D, C, B, A, and S on level 6) and four digits, as in *Rudo (E0421)*. Names come from [AkumaLib](../../akumalib/index.md)'s prisoners' names (647 given names for men, 315 for women): a woman's for a woman, a family name more than half the time (55 %), a nickname in quotes before it nearly one time in three (30 %), and one in two hundred a "D.". A prisoner's face, name and number come from his place in the cell: after each [mending](the-tower.md#the-tower-mends-itself) the same person is back in the same place.

<div class="model-viewer" data-models="../models/" data-ids="prisoner prisoner-frozen giant-prisoner"></div>

## Life in the cells

[![A solitary cell of level 1, its prisoner at the door](places/level-1-cell.webp)](places/level-1-cell.webp){ target="_blank" title="Open the picture full size" }

They **wander** slowly about their cell, sit, lie down; half of them **sleep** at night, on the pallet when there is one free. Two in three **come to the bars** when a player walks by and follow him with their eyes. And they **talk**, a line over the head now and then:

| Mood | When | For example |
|---|---|---|
| begging | at the bars | *"Hey! You! Got a key?"*, *"Take me with you!"* |
| rumours | near a jailed player, one line in two (since 0.3.0) | *"Cells rattle every night now... a riot's coming, I tell ya."*: five rumours, [the clues to an escape](jailed.md#clues) |
| gloomy | anywhere | *"I counted the bricks. Twice."*, *"This bucket stinks."* |
| hungry | level 3 | *"I'd eat a boot right now."* |
| hot | level 4 | *"My feet are cooking!"* |
| cold | level 5 | *"Can't feel my toes!"* |
| sleepy | asleep | *"Five more minutes..."* |

On level 5 the prisoners are white with frost, and some are frozen whole in blocks of ice.

## Breakouts

Open a cell, by any means — a [cell key](keys.md#cell-keys), the [control desk](keys.md#the-master-key-and-the-control-desk), or by breaking its door or bars — and its prisoners are **freed**, on the next tick; a blast that opens several cells frees them all at once. Their **liberator** is the player who opened the cell, with a key or a hook; the nearest player only when nobody opened it (a riot, a broken bar). He gets the advancement **Jailbreak**. A freed prisoner:

- loses his cuffs and gets a jailer's strength for his level ([the table](staff.md#jailers-riflemen-and-hooded-guards));
- **makes for the great gate** of level 0, walking the tower's way up, and is gone once through it. A body a little too big for the doors (a fishman of Race Race no Mi, an oni, any body made bigger) **stoops or crawls** through each door and stands up again, all the way to the gate (since 0.3.0);
- **never strikes a player** nor another prisoner, nor a pet or a crew's NPC;
- picks up a weapon of his style on his way (a jailer's he beat, one from a guards' table, one from an armory): a sword, a pistol or a rifle; he drops it now and then when a player kills him.

### Follow, fight or flee { #follow-fight-or-flee }

Since 0.2.0, as he is freed, each prisoner takes **a temper**:

| Temper | What he does | Without a fruit | With a fruit |
|---|---|---|---|
| **Follows** | keeps by his liberator while that one is in the tower and within **32 blocks**; goes for whatever goes for his liberator, and for what his liberator struck in the last **10 seconds**. Once his liberator is gone, out or far, he makes for the gate from where he stands. | 1 in 4 | 3 in 8 |
| **Fights** | goes for the guards and beasts within **12 blocks** of him that he can reach, then walks on to the gate | 1 in 2 | 1 in 2 |
| **Flees** | runs straight for the gate and strikes nobody, not even those who go for him | 1 in 4 | 1 in 8 |

Whatever his temper (but a fleer), he fights whoever goes for him. A prisoner freed while dying does not stand up again. **A giant never follows** (the stairs are a man's): he fights. A freed prisoner standing in [the staff lift](keys.md#the-lift-key)'s cabin with his liberator rides along. The shares are data: `data/inoimpel/freed_tempers/plain.json` (no fruit) and `fruit.json`, `{"follow": 1, "fight": 2, "flee": 1}` (read on any system language since 0.3.0: on a Turkish system, freed prisoners had no temper before).

The jailers go after freed prisoners. Freeing a prisoner pays nothing by itself, but **one who gets out pays his liberator** a fifth of his level's escape bounty ([bounty and titles](renown.md#freed-prisoners-who-get-out)). [The tower's mending](the-tower.md#the-tower-mends-itself) puts new prisoners in the empty cells.

## Devil Fruits

Some prisoners hold a Devil Fruit, more often the deeper. They cannot use it while cuffed; freed, they use it against those chasing them. A prisoner's fruit is never dropped.

| Level | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Chance of a fruit | 0.3 % | 1.5 % | 5 % | 8 % | 15 % | 40 % |
| Its tier | 1 | 1 | 2 (sometimes 1) | 2 (sometimes 1) | 3 (sometimes 2) | 3 (sometimes 2) |

Level 6 was 25 % before 0.3.0. Only the default changed: a server whose config already lists `tower.prisonerFruitChances` keeps its own values, and prisoners already in their cells keep what they drew.

## Races and giants

With **[Race Race no Mi](../race-race-no-mi/index.md)** installed, some prisoners are of other races. Since 0.2.0 the mix follows the story: fishmen everywhere, a few rarer peoples by level, and **traces** (0.05 %) of most others.

Each race has its own chance, in percent of the level's prisoners; humans are the rest:

| Race | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Fishman (the base mod's) | 3 | 4 | 5 | 6 | 7 | 8 |
| Fishman Octopus, Whale Shark, Pufferfish, Hammerhead | 0.5 each | 0.5 each | 0.5 each | 0.5 each | 0.5 each | 0.5 each |
| Mink | 0.05 | 0.05 | 0.05 | 0.05 | 0.05 | 0.05 |
| Mink Cat, Jaguar, Polar Bear, Bull | 0.02 each | 0.02 each | 0.02 each | 0.02 each | 0.02 each | 0.02 each |
| Longarm, Longleg and Snakeneck Tribes, Half Giant | 0.05 each | 0.05 each | 0.05 each | 0.05 each | 0.05 each | 0.05 each |
| Tontatta, Skypiean, Shandia, Birkan | 0.05 each | 0.05 each | — | — | — | — |
| Cyborg | — | 0.05 | 0.05 | 0.05 | 0.05 | 0.05 |
| Modified Human | — | — | 0.05 | 0.05 | 0.05 | 0.05 |
| Kuja (women only) | — | — | 0.02 | 0.02 | — | — |
| Oni | — | — | — | 0.05 | 0.05 | 0.05 |
| Buccaneer | — | — | — | — | 0.02 | 0.02 |
| Lunarian | — | — | — | — | — | 0.01 |
| Wotan | — | — | — | — | — | 0.05 |
| Elbaf Giant | — | — | — | — | — | 4 |
| Ancient Giant | — | — | — | — | — | 1 |
| *Human* | *94.47* | *93.42* | *92.55* | *91.50* | *90.50* | *84.44* |

Never drawn: the three-eyes and the merfolk.

**The Kuja are women only**: a man never draws one (his share stays a human), and a woman draws her at five times her weight, since women are a fifth of the prisoners (0.1 % of the women of levels 3 and 4).

**Every body goes where it fits.** A body is put in a cell only if it has room there:

- **The giants** (a Wotan or bigger) are jailed only in a cell tall enough for them: since 0.3.0, the **four giants' cells** of level 6, one at the end of each avenue, 35 blocks across, 14 deep and 16 high. Each holds **0 to 5 giants** of every kind (Elbaf giants, Wotans, ancient giants), drawn anew at the mendings. Levels 3 to 5 have no giants' cells, so they draw no giants and no Wotans.
- **The bigger races** on level 6: the last cell of each row (8 in all) holds the races bigger than a man but smaller than a giant: lunarians, whale shark fishmen, polar bear minks, oni, buccaneers, half giants. It is a man's cell with a man's door: freed, they leave it **bent over or crawling**. With none to draw, it holds men.
- **Bigger men** elsewhere (an Oni, a Buccaneer, a Half Giant on levels 1 to 5) count as men but are put only in a man's cell with room for their body; where there is none, that prisoner is a human instead. Nobody is drawn inside a wall.

Freed, a giant walks to his level's hall and is gone in a cloud of dust: giants still break out at the hall.

<figure markdown>
![An ancient giant prisoner beside a man](mobs/giant-prisoner.png)
<figcaption>An ancient giant of level 6, beside a man</figcaption>
</figure>

**Without Race Race no Mi**, every prisoner is human, and the giants' cells stay empty.

A whole datapack can change who is jailed where: `data/inoimpel/prison_races/level1.json` to `level6.json`, each race (or sub-race) with its chance in percent, down to a hundredth (`0.05`); humans have the rest. A file's `"women_only": ["racenomi:kuja"]` names the races only a woman draws.

## Brought in by a Marine

Since 0.3.0 a Marine player can [escort](jailed.md#a-marines-escort) a pirate or revolutionary NPC, or a loose prisoner, down to a free cell: an NPC becomes one of the tower's prisoners there, in stripes.
