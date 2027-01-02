# Configuration

Race Race no Mi has two settings files:

- **`racenomi-server.toml`**: the server's settings, or yours in single player. On Minecraft 1.21.1 it is in `config/`, and a copy in the world's `serverconfig/` replaces it for that world. On 1.20.1 it is in the world's `serverconfig/`, written the first time the world starts. The server sends its values to each player who joins, so the character creator shows what the server allows.
- **`config/racenomi-client.toml`**: each player's own settings, in their game folder. Both are also buttons in **Options > Controls**.

## Server settings { #server }

| Setting | Default | What it does |
|---|---|---|
| `giants.giantAreaBlocks` | `true` | A giant breaks and places blocks 3x3x3 (5x5x5 for an Ancient Giant). At `false`, one block at a time, as in precision mode. The zone also follows the base mod's ability griefing setting and protected areas. |
| `giants.giantCouch` | `true` | A giant sleeps on a 3x3 of hay bales or wool. At `false` the couch does nothing, and a giant can sleep in a normal bed. |
| `npcs.npcRaceScale` | `1.0` (0 to 10) | How often the base mod's generic fighters are born of one of this mod's races: each race's chance in the [tables below](#npcs) is multiplied by it, and so is each [crew of one race](#crews)'s chance. 2 doubles them, 0 turns both off. Addons that give their NPCs a race (Sky Island, Impel Down) use their own chances. |
| `humans.hiddenModifiedHuman` | `DRAW` | The [hidden modified human](modified-humans.md), a Human who finds out late: with 5000 Doriki and 20 hours played, they get the modified humans' body, Raid Suit and techniques, and keep their emotions. `DRAW`: the first time a player is a Human, a secret draw makes them one. `CHOICE`: the player picks it in the character creator, as a sub-race of the Human. `OFF`: nobody is one (those already awakened stay so). |
| `humans.hiddenModifiedChance` | `0.01` (0 to 1) | The chance of the `DRAW`: 0.01 is 1 Human in 100. |
| <span id="masters-fee"></span>`arts.mastersFee` | `5000` (0 to 1,000,000,000) | *Since 1.2.0, on Minecraft 1.21.1.* What a master asks, in belly, as his trial begins: the [Rokushiki instructor](rokushiki.md#instructor)'s and the [Fishman Karate Master](fishman-karate.md#master)'s. 0 is free. A player who teaches never asks for anything. |
| `cyborgs.greenBloodHeart` | `true` | *Since 1.0.0.* Whether a cyborg wearing the [Green Blood Heart](cyborg-parts.md#green-blood-heart) may eat a second Devil Fruit (two powers at most, the Yami included). At `false`, the module takes no new fruit; a fruit it already holds stays, with its cola cost. |

## Client settings { #client }

*Since 1.0.0.* In `config/racenomi-client.toml`, or as two buttons in **Options > Controls**, under Auto-Jump. They change only the player's own game.

| Setting | Button | Default | What it does |
|---|---|---|---|
| `autoCrawl` | **Auto-Crawl: ON/OFF** | `true` | ON: where neither standing nor hunching fits, a race taller than a man crawls. OFF: the body steps up to 1 block aside to stand or hunch instead, and crawls only while Sneak is held or where there is nowhere else to go. The server is told the choice when the player joins and at each change. |
| `raceGauges` | **Race Gauges: ON/OFF** | `true` | ON: in combat mode, the HUD shows the sky peoples' altitude bonus, the Lunarian flame and the Oni's mood under their passive's icon. OFF: hidden. |

More on both, and on the creator book's lines: [Race and style](race-and-style.md#hud).

## Taking a race out of the character creator { #creator }

This is AkumaLib's races data pack, for every race of every mod. A player who already has the race keeps it. For example, `data/myserver/akumalib/races/creator.json` in a data pack:

```json
{ "remove": ["racenomi:giant", "racenomi:wotan", "racenomi:sky_people"] }
```

Race Race no Mi ships one such file of its own, `data/racenomi/akumalib/races/hidden.json`: it takes **Cart's Addons' Sky Folk** (`cartaddon:sky_folk`) out of the creator, as an optional entry, so nothing is logged without Cart's Addons. A data pack that replaces this file brings the Sky Folk back. More in AkumaLib's [Races by data pack](../../akumalib/utilities/races-by-datapack.md).

## Data packs { #data-packs }

Everything Race Race no Mi reads from data packs, besides its recipes and loot:

| Folder or tag | What it holds |
|---|---|
| `data/<namespace>/racenomi/npc_races/*.json` | The chances of the base mod's NPCs to be born of each race, by faction, the women-only races and the crews of one race: [below](#npcs). |
| `data/<namespace>/akumalib/races/*.json` | AkumaLib's races data pack: [above](#creator). |
| Block tag `racenomi:giant_bedding` | What a giant's couch is made of: hay bales and every wool. |
| Block tag `racenomi:giant_passes_through` | What a giant (and a Half Giant) walks through without breaking it: every leaves block and bamboo. |
| Block tag `racenomi:giant_does_not_climb` | What does not hold a giant up: vines, weeping, twisting and cave vines. |
| Block tag `racenomi:giant_not_stuck_in` | What does not slow a giant down: cobweb and sweet berry bush (the bush does not hurt him either). |
| Entity type tag `racenomi:race_drawn` | *Since 1.0.0.* Another mod's NPCs whose own look already shows their race: Race Race no Mi draws no wings nor antennae of its own on them, nor a fishman skin colour. Race Race no Mi lists the base mod's Arlong, Kuroobi and Chew ([Challenge NPCs](npcs.md#challenges)); Sky Island adds its people ([Other mods](other-mods.md#sky-island)). |

Race Race no Mi also fills AkumaLib's tags: the size tags of the abilities (`akumalib:size_exempt`, `size_melee`, `size_moves`, `size_pushes`) and the `akumalib:unsociable` state, worn by the [modified humans](modified-humans.md).

## NPCs of our races { #npcs }

The base mod's generic fighters (grunts, brutes, snipers, captains and notorious pirates; never a boss nor a named character) may be born of one of this mod's races, once, when they first appear. They get the race's size, look, passives and techniques. What they do with them: [NPCs](npcs.md).

**The files.** `data/<namespace>/racenomi/npc_races/*.json`, each race with its chance in percent of the faction's NPCs, down to 0.01 %:

```json
{
  "factions": ["mineminenomi:marine"],
  "chances": { "racenomi:oni": 0.5, "racenomi:elbaf_giant": 0.2 },
  "women_only": ["racenomi:kuja"]
}
```

- A file **without `factions`** is for every NPC. The files for every NPC are read first, then the faction files, each group in the order of their ids: a faction file always wins over the general one, whatever its name. A race a later file names takes that file's chance; **0 takes it out**. A file that cannot be read is left out, with a line in the log.
- What is left of 100 % stays a man. All of a faction's races past 100 % share it by their chances. Each chance is multiplied by `npcRaceScale`.
- A big body needs room where it stands: an NPC whose body would not fit there at the race's size stays a man.
- `women_only`, in any file: races that only a woman of the base mod's NPCs draws (AkumaLib draws a man or a woman for each NPC, by faction). The race's chance stays a share of **all** the faction's NPCs: a woman draws it at that chance x 100 / the faction's share of women, a man never (his share stays a man). With AkumaLib's 20 % of women among the pirates, the Kuja's 0.25 % of all pirates is 1.25 % of the pirate women.

**Race Race no Mi's own files**, from the lore: `default.json` for every NPC, then one a faction, `pirate.json`, `marine.json`, `revolutionary_army.json`, and `bandit.json` for both bandits and bounty hunters. An NPC of another faction, or of none, takes `default.json`'s chances.

| Race | Others (`default`) | Pirates | Marines | Revolutionary Army | Bandits and bounty hunters |
|---|---|---|---|---|---|
| Fishmen: Octopus, Whale Shark, Pufferfish, Hammerhead | 1.5 % each | 1.5 % each | 0.02 % each | 0.5 % each | 0.02 % each |
| Skypiean | 1.25 % | 1.25 % | none | none | none |
| Shandia | 0.75 % | 0.75 % | none | none | none |
| Birkan | 0.5 % | 0.5 % | none | none | none |
| Oni | 0.5 % | 0.5 % | none | none | none |
| Longarm, Longleg, Snakeneck Tribes | 0.5 % each | 0.5 % each | 0.05 % each | 0.05 % each | 0.05 % each |
| Half Giant | 0.5 % | 0.05 % | 0.05 % | 0.05 % | 0.05 % |
| Elbaf Giant | 0.5 % | 0.2 % | 0.2 % | 0.1 % | 0.05 % |
| Buccaneer | 0.25 % | 0.04 % | none | 0.02 % | none |
| Broad Buccaneer | 0.15 % | 0.03 % | none | 0.01 % | none |
| Stout Buccaneer | 0.15 % | 0.02 % | none | 0.01 % | none |
| Great Buccaneer | 0.1 % | 0.01 % | none | 0.01 % | none |
| Tontatta | 0.25 % | 0.25 % | none | none | none |
| Mermaid | 0.2 % | 0.2 % | 0.05 % | 0.05 % | none |
| Great Merfolk | 0.1 % | 0.1 % | none | none | none |
| Wotan, each of the seven species | 0.02 % each | 0.02 % each | none | none | none |
| Minks: Cat, Jaguar, Polar Bear, Bull | 0.5 % each | 0.5 % each | 0.02 % each | 0.25 % each | 0.02 % each |
| Lunarian | 0.05 % | 0.05 % | none | none | none |
| Ancient Giant | 0.02 % | 0.02 % | none | none | none |
| Kuja (women only) | none | 0.25 % | none | none | none |
| Three-Eye Tribe | none | 0.05 % | none | none | none |
| **In all** | **14.91 %** | **13.91 %** | **0.61 %** | **3.4 %** | **0.41 %** |

The races that are not in these tables (Humans, the other fishmen and minks, the modified humans, the cyborgs) are never drawn this way. The base mod already makes some of its pirate grunts, brutes and snipers fishmen: those keep the base mod's fishman, unless their group is a crew of another race (below).

## Crews of one race { #crews }

*Since 1.0.0.* Some groups of a faction's NPCs are **a crew of one race**: every member, the captain included, draws its own sub-race among the crew's races. A file names its crews under `crews`, merged by name the same way as the chances (a `chance` of 0 takes one out):

```json
"crews": {
  "minks": { "chance": 2, "races": { "racenomi:mink_cat": 1, "racenomi:mink_jaguar": 1 } },
  "giants": { "chance": 1, "outside_structures": true, "races": { "racenomi:elbaf_giant": 1 } },
  "kuja": { "chance": 1, "women": true, "races": { "racenomi:kuja": 1 } }
}
```

- `chance`: in percent of the faction's groups, times `npcRaceScale`. `races`: each race's weight inside the crew. `outside_structures`: never drawn in a structure. `women`: every member is made a woman first (one AkumaLib cannot dress as a woman stays a man, and stays human in a crew of women-only races).
- **A group**: in a structure (a ship, a base), every NPC that stands in that structure; its crew is drawn from the world's seed and the structure's place, so a ship keeps its crew from one visit to the next though its spawners make the men again. Elsewhere, the NPCs of one faction that appear within 24 blocks and 3 seconds of the group's last one (the base mod's events, Cruise's raids...).
- A member whose body has no room where it stands stays a man. The base mod's fishmen in the group take the crew's race, in a pirate's skin, unless it is a fishman crew. A notorious pirate the world keeps track of (news, wanted posters) keeps its own draw.

Race Race no Mi's crews are the **pirates'** (`pirate.json`), 11 % of their groups in all:

| Crew | Chance | Races, equal weights |
|---|---|---|
| Fishmen | 6 % | Octopus, Whale Shark, Pufferfish, Hammerhead |
| Minks | 2 % | Cat, Jaguar, Polar Bear, Bull |
| Tontatta | 1 % | Tontatta |
| Elbaf giants | 1 %, never in a structure (there, no crew) | Elbaf Giant |
| Kuja | 1 %, all women | Kuja |

The size of each race, the creator's size slider and how far the size reaches (damage, knockback in PvP...) are AkumaLib's settings: section `sizeSystem` of `akumalib-server.toml`.
