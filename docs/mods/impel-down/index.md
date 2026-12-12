---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - impel down
  - prison
  - jail
  - dimension
---

# Impel Down

![](../../assets/icons/impel-down.png){ .mod-icon }

**Mine Mine no Mi: Impel Down** adds **the great underwater prison of the World Government** to [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod). Its prisons stand in the deep oceans, each behind a Gate of Justice. Walk in through the door and go down the seven levels of its tower, from the offices of level 0 to the Eternal Hell. Or lose a fight to the Marines as a pirate, and wake up in a cell.

| | |
|---|---|
| Version documented | **0.2.0** (beta) |
| Mod id | `inoimpel` |
| Minecraft | 1.20.1 (Forge) and 1.21.1 (NeoForge, beta, `inoimpel-1.21.1-0.2.0.jar`): see [Moving to 1.21.1](../../moving-to-1.21.1.md#impel-down) |
| Download | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down) · [0.2.0](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down/files/10138251) · [0.2.0 for 1.21.1](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down/files/10216392) · [changelog](changelog.md) |
| Languages | English |

!!! warning "Beta"
    This is still a beta. Things may still change and bugs are likely: please report them.

## Requirements

| Mod | On 1.20.1 | On 1.21.1 (beta) |
|---|---|---|
| Minecraft | 1.20.1 | 1.21.1 |
| Loader | Forge **47.4.2** or later | NeoForge **21.1.208** or later, Java 21 |
| [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) | **0.11.6** or later | **`1.21.1-0.11.0`** or later |
| [AkumaLib](../../akumalib/index.md) | **7.1.0** or later | **7.1.0 for 1.21.1** or later |
| [Race Race no Mi](../race-race-no-mi/index.md) | optional: prisoners of other races, giants included | optional (1.0.0 for 1.21.1), the same |

Client **and** server. On 1.21.1, a 1.20.1 world is not converted: start a new world. What plays differently there: [Moving to 1.21.1](../../moving-to-1.21.1.md#impel-down).

## The prison

| | |
|---|---|
| **[Getting there](getting-there.md)** | the prisons in the deep ocean, the Gate of Justice, the door, the way back out |
| **[The tower](the-tower.md)** | the seven levels, from the offices of level 0 to the Eternal Hell; the ways down, the lift, the hardships of each level, the alarm |
| **[The staff](staff.md)** | jailers, riflemen, hooded guards, head jailers, the chief of the guard and the warden: their strength, their weapons and techniques, their uniforms |
| **[The beasts](beasts.md)** | the Blugori, the venomous spiders, the Basilisk, the Manticores, the puzzle scorpions, the Sphinx, the four demon guards, the white wolves |
| **[The prisoners](prisoners.md)** | life in the cells, breakouts, their Devil Fruits, their races and the giants |
| **[Keys, lifts and desks](keys.md)** | the cell keys of each level, the master key and the control desk, the lift key and the staff lift |
| **[Jailed](jailed.md)** | the arrest, giving yourself up, your sentence, your gear in the depot, and the ways to escape |
| **[Bounty and titles](renown.md)** | what an escape, a break-in and a freed prisoner who gets out pay; the titles Impel Down Escapee and Impel Down Raider; Impel Down Beaten |
| **[The Devil Fruit vault](the-vault.md)** | under level 6, behind the warden's post: the Vault Key, the seastone door, the three fruit boxes |
| **[Blocks and items](blocks-and-items.md)** | the tower's blocks, the uniforms, the hidden hook; the loot |
| **[Advancements](advancements.md)** | the Impel Down tab, from the gate to the warden |
| **[Configuration](configuration.md)** | how many prisons, the tower's mending, the guards' strength, the alarm, the arrest; the `/impel` command |

## The tower mends itself

A tower does not stay broken. **30 minutes** after the last player leaves it, it is set back as it was built: walls, doors, chests, guards and prisoners. What you placed in it **drops as items**; what you broke comes back. Keys taken before stop working: the locks were changed. Details on [the tower's page](the-tower.md#the-tower-mends-itself).

## Compatibility

- **[Race Race no Mi](../race-race-no-mi/index.md)** (optional): with it, prisoners are of other races as the story has it (fishmen everywhere, sky people and Tontattas on levels 1 and 2, Kuja women on 3 and 4, Oni from 4, Buccaneers from 5, Lunarians on 6, traces of the rest), and the **giants' cells** of level 6 hold giants. Without it every prisoner is human and the giants' cells stay empty. See [the prisoners](prisoners.md#races-and-giants).
- **[Missing Missing no Mi](../missing-missing-no-mi/index.md)**: Impel Bricks count as stone for the Ishi Ishi no Mi.
- **Fruits that go through blocks** (Nuke Nuke, the Dachshund, Shima Shima...): a player found outside a tower's walls is put back inside.
- **The base mod's Marines** fight on the jailers' side, and its Marines, Pacifistas and bounty hunters can [arrest](jailed.md) a pirate instead of killing him.
- **Other mods' structures** (the base mod's ships, vanilla's ruins, a worldgen mod's buildings) never generate inside a prison or its Gate of Justice.
- **Datapacks**: where prisons may stand (the biome tag `inoimpel:gate_biomes`, deep oceans by default), the bounties that send a prisoner to each level (`data/inoimpel/arrest/level_bounties.json`), the prisoners' races per level (`data/inoimpel/prison_races/`) and how freed prisoners behave (follow, fight or flee: `data/inoimpel/freed_tempers/`) can all be replaced.
