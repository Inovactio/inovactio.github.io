---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - install
  - installation
  - how to install
  - download
  - setup
  - mods folder
  - forge
  - neoforge
  - java
  - modpack
  - server
  - allow-flight
  - getting started
---

# Install the mods

Every mod of this site is an addon for [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod). You need three things: Mine Mine no Mi, [AkumaLib](../akumalib/index.md), and the addons you want.

## Which Minecraft version? { #which-version }

Choose the version first: a world cannot move from one to the other, and the files are not the same.

| | Minecraft 1.20.1 | Minecraft 1.21.1 |
|---|---|---|
| On both | Missing Missing no Mi, InoFruits, Race Race no Mi, Sky Island, Impel Down, Awaken Path | the same six; InoFruits and Awaken Path are still betas there |
| Only there | [Cruise Cruise no Mi](../mods/cruise/index.md), [Awaken Awaken no Mi](../mods/awaken-awaken-no-mi/index.md) | [Rework Rework no Mi](../mods/rework-rework-no-mi/index.md), and the latest content of Missing, Race, Sky Island and Impel Down |

[Moving to 1.21.1](../moving-to-1.21.1.md) has every difference between the two.

## What to download { #what-to-download }

| | Minecraft 1.20.1 | Minecraft 1.21.1 |
|---|---|---|
| Mod loader | **Forge** 47.4.2 or later | **NeoForge** 21.1.208 or later |
| Java | 17 | 21 |
| Mine Mine no Mi | **0.11.6** | **1.21.1-0.11.1** |
| AkumaLib | **7.1.1** | **7.5.0 for 1.21.1** |
| The addons | their file for 1.20.1 | their file for 1.21.1 |

The mods are on **CurseForge**, one page each. A mod made for both Minecraft versions has its two files on the same page: take the one for yours.

| Mod | What it adds | Download |
|---|---|---|
| **Mine Mine no Mi** | the base mod, needed by all | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) |
| **[AkumaLib](../akumalib/index.md)** | the library, needed by all | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/akumalib) |
| [Missing Missing no Mi](../mods/missing-missing-no-mi/index.md) | 129 Devil Fruits of *One Piece* | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi) |
| [InoFruits](../mods/inofruits/index.md) | 36 brand-new Devil Fruits | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/inofruits) |
| [Rework Rework no Mi](../mods/rework-rework-no-mi/index.md) | 15 of the base mod's own fruits made again | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi) |
| [Awaken Path](../mods/awaken-path/index.md) | awakening a fruit in survival | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-awaken-path) |
| [Awaken Awaken no Mi](../mods/awaken-awaken-no-mi/index.md) | awakened abilities for the base mod's fruits | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/awaken-awaken-no-mi) |
| [Race Race no Mi](../mods/race-race-no-mi/index.md) | the races and their techniques | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi) |
| [Sky Island](../mods/sky-island/index.md) | Skypiea | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island) |
| [Impel Down](../mods/impel-down/index.md) | the great prison | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down) |
| [Cruise Cruise no Mi](../mods/cruise/index.md) | trades, villages, boats, treasure hunts | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/cruise-cruise-no-mi) |

The exact file of each mod, and the oldest versions each one accepts, are in [Moving to 1.21.1](../moving-to-1.21.1.md#files).

## Put them in the game { #in-the-game }

1. Install the mod loader for your Minecraft version: Forge for 1.20.1, NeoForge for 1.21.1.
2. Put the files of Mine Mine no Mi, AkumaLib and your addons in the `mods` folder of the game.
3. Start the game and create a **new world**.
4. Press **R** in the world. The first time, Mine Mine no Mi asks for your race, your faction and your fighting style. After that, **R** opens your character sheet.

Next: [get a Devil Fruit](get-a-devil-fruit.md).

## On a server { #server }

- **Every mod goes on the server and in every player's game**, in the same versions, AkumaLib included. With different versions, the player cannot join. On 1.21.1, update AkumaLib, Rework Rework no Mi, Missing Missing no Mi and Race Race no Mi **together**: the latest versions of the three addons do not start with an AkumaLib older than 7.5.0.
- **`allow-flight=true`** in the server's `server.properties`: Missing Missing no Mi and Rework Rework no Mi need it. Without it, Minecraft kicks a player who stays in the air.
- **The options of Mine Mine no Mi** (Devil Fruits, awakenings, what a player keeps after death) are in `mineminenomi-server.toml`. On 1.20.1 it is in the world's `serverconfig` folder; on 1.21.1, in the server's `config` folder. A single-player world has the same file: in `saves/<world>/serverconfig` on 1.20.1, in the game's `config` folder on 1.21.1.
- **Update everything together**, on the server and in every game.
