---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - config
  - configuration
  - settings
  - server
  - command
  - commands
  - operator
---

# Configuration

Impel Down's settings are **per world**, in **`<world>/serverconfig/inoimpel-server.toml`**, created the first time the world is loaded with the mod.

!!! warning "Edit it with the world closed"
    NeoForge (Forge on 1.20.1) rewrites a world's server config when the world unloads: a change made while the game is running is lost.

## `gates`

Where the prisons are.

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` | Whether new prisons are built in the overworld. Off: no new prison, the doors of those already built do nothing, and **nobody is arrested**. |
| `newGates` | `true` | Whether new prisons are built in chunks generated from now on. Off: no new prison or Gate of Justice in new land, but those already built keep working and arrests go on. Off whenever `enabled` is. A change fully applies after a restart. *Since 0.3.0.* |
| `cellSize` | `3072` | The size of the grid's squares, in blocks: at most one prison per square. From `512` to `16384`. |
| `activeChance` | `0.5` | The share of the squares that hold a prison. |

!!! note "Fixed when the world is made"
    A world keeps the grid it was started with (`cellSize`, `activeChance`): changing them later does nothing but write a warning in the log, so that prisons already built stay where they are.

!!! tip "A map generated before the mod"
    A prison stands in the overworld only in chunks generated with the mod; on a map generated before (with Chunky, for instance), its tower is in the Impel Down dimension but nobody can walk in. An arrest **skips those prisons** and takes the nearest one whose Gate of Justice was built, or will be, in chunks not generated yet; with none in reach, the nearest still. To send everyone to one prison, set `arrest.fixedPrison`. To stop new prisons without stopping arrests, set `gates.newGates` to `false`: which prisons will get a gate is read again when the server restarts.

## `tower`

| Setting | Default | What it does |
|---|---|---|
| `mendAfterMinutes` | `30` | Minutes with no player in a tower before it [mends](the-tower.md#the-tower-mends-itself). |
| `mendIdleMinutes` | `10` | A player who has not moved for this long no longer holds the mending off. |
| `mendCapHours` | `3` | Hours players inside can hold the mending off; then it comes anyway. |
| `postRadius` | `48` | A guards' post puts its people down when a player is this close. |
| `fruitBoxes` | `1.0` | The chances of a Devil Fruit box in the tower's chests, times this. `0` means no box at all, not even level 6's, and an empty [vault](the-vault.md). From `0` to `10`. |
| `vaultRefillEvery` | `3` | [The Devil Fruit vault](the-vault.md) is filled again at one mending of its tower in this many, at random. `1`: at every mending. From `1` to `100`. |
| `treasureRefillEvery` | `3` | A level's [treasure in its depots](blocks-and-items.md#loot) comes back at one mending of its tower in this many, at random, each level on its own. `1`: at every mending. From `1` to `100`. The rest of a depot fills at every mending. *Since 0.3.0.* |
| `prisonerFruitChances` | `0.003, 0.015, 0.05, 0.08, 0.15, 0.40` | The chance that a prisoner holds a Devil Fruit, by level 1 to 6. Level 6's default was `0.25` before 0.3.0: a config that already lists this setting keeps its own values. |
| `prisonerFruitTiers` | levels 1–2 tier 1; 3–4 mostly tier 2; 5–6 mostly tier 3 | The weights of the three fruit tiers, one row per level. |
| `escapeBounty` | `10000, 25000, 50000, 75000, 150000, 300000` | The bounty an escaped player gains, by the level of his cell, once a Minecraft day. Also what a break-in out alive pays for the deepest level reached, a fifth of it what a freed prisoner who gets out pays his liberator, and the least bounty of a Marine who [loots the prison](jailed.md#marines-and-bounty-hunters-who-loot). See [bounty and titles](renown.md). |
| `jailers` | [the table on the staff page](staff.md#jailers-riflemen-and-hooded-guards) | One row per level, 0 to 6: the jailers' Doriki (from, to), blow, armour, haki and share of hoods. |
| `hoodDoriki` | `0.3` | How much more Doriki a hooded guard has: 30 %. |
| `chiefHealth` | `3.5, 3.0, 8.0` | The health of the head jailers, the chief of the guard and the warden, as times Doriki / 40. Whole numbers work too (`3` as well as `3.0`). |
| `jailerHaki` | from none on level 0 to 50 % / 60 % on level 6 | The share of jailers using Busoshoku Haki, uniform and hood, per level. |
| `bosses` | one row per level | Each level's boss: Doriki, blow, armour, haki. Used by the Sphinx (level 2), the chief of the guard (row 5) and the warden (row 6). |
| `beasts` | one row per level | Each level's great beast. Used by the Basilisk (level 2) and the demon guards (level 4). |

## `hardships`

| Setting | Default | What it does |
|---|---|---|
| `starvingHunger` | `2.0` | How much faster hunger drains on level 3. |
| `freezingCold` | `1` | How fast the cold of level 5 freezes a player. `0` turns the cold off. |

## `alarm`

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` | Whether the surveillance snails see anything at all. |
| `sight` | `12` | How far a snail sees, in blocks. |
| `seconds` | `30` | How long a level's alarm lasts after the intruder was last seen. |

## `arrest`

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` | Whether a beaten pirate is jailed here. Off: beaten players die, and AkumaLib's own Marine prison takes those who give themselves up. |
| `pvp` | `true` | Whether players of the Marines and bounty hunters arrest too, not only the Marines NPCs. |
| `fixedPrison` | `false` | Whether every arrest, every [send by an operator](jailed.md#sent-by-an-operator) and every surrender at a Marines' desk goes to the one prison at `fixedPrisonX`, `fixedPrisonZ` instead of the nearest, whether its Gate of Justice stands or not. A player beaten by a guard inside a tower still stays in that tower. |
| `fixedPrisonX`, `fixedPrisonZ` | `0`, `0` | Any place of the overworld in that prison's tower, its prison and Gate of Justice included. Where there is no prison, or past the world border, the log says so as the server starts and arrests take the nearest prison. |
| `confiscate` | `ALL` | What the arrest takes to the depot: `ALL`, `ARMOUR_AND_HOTBAR` or `NONE`. |
| `sentence` | `true` | Whether a jailed player is let out when his time is done. Off: only an escape gets him out. |
| `roundMinutes` | `3` | About how many minutes between two rounds of a jailer past a jailed player's bars. |
| `riotMinutes` | `20` | About how many minutes of a jailed player's time between two riots. With a sentence to serve, a riot comes at 40 to 80 % of it at the latest. `0`: no riots. |
| `hiddenToolChance` | `0.1` | The chance that a jailed player finds a hidden hook in his cell; 2.5 times as much on levels 4 to 6 (25 % with the default). |
| `toolSeconds` | `90` | Seconds the hook takes to force a door. From `5` to `3600`. *Since 0.3.0*, in place of `toolMinutes`: an old `toolMinutes` value is dropped, and the default applies. |

!!! note "A bad value in a list"
    In a per-level list (`escapeBounty`, `jailers`, `prisonerFruitChances`...), a value that cannot be read takes its own level's default; the levels after it keep theirs (before 0.3.0 they shifted onto the next level's value). A config reload no longer resets how long a tower has been kept from its mending.

## Data

A datapack can replace:

- `data/inoimpel/tags/worldgen/biome/gate_biomes.json`: where prisons may stand (deep oceans);
- `data/inoimpel/arrest/level_bounties.json`: the bounties that send a prisoner to levels 2 to 6 (`15000, 50000, 75000, 100000, 250000`);
- `data/inoimpel/prison_races/level1.json` to `level6.json`: the [prisoners' races](prisoners.md#races-and-giants) per level, in percent down to a hundredth, and the races only a woman draws (`women_only`);
- `data/inoimpel/freed_tempers/plain.json` and `fruit.json`: the shares of [freed prisoners](prisoners.md#follow-fight-or-flee) who follow, fight or flee, without and with a Devil Fruit (`1, 2, 1` and `3, 4, 1`).

## The `/impel` command

For operators (permission level 2), standing in a tower:

| Command | What it does |
|---|---|
| `/impel goto <level>` | To that level's lift landing, 0 to 6. |
| `/impel key cell <level>` | A cell key of that level, for this prison. |
| `/impel key master` | The Master Key, for this prison. |
| `/impel key lift` | The Lift Key, for this prison. |
| `/impel mend` | Mends the tower now. |
| `/impel info` | The prison, the level and its posts, freed prisoners, the alarm, and when the tower last mended. |

A key given this way works until the tower's next mending. To jail a player, see [`/akumalib faction prison send`](jailed.md#sent-by-an-operator).
