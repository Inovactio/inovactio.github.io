---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - command
  - commands
  - operator
  - locate
  - reputation
  - prosperity
  - event
---

# Commands for operators

The `/cruise` commands that find a village, and those that change it to test things.

## Find a place: `/cruise locate` { #for-operators-cruise-locate }

| Command | What it finds |
|---|---|
| `/cruise locate village` | the nearest village |
| `/cruise locate town` | the nearest town |
| `/cruise locate town desert`, `/cruise locate village taiga`... | the nearest place of that size in that land's look: `plains`, `desert`, `snowy`, `savanna` or `taiga` |
| `/cruise locate snowy`... | the land alone: the nearest village or town in that look |
| `/cruise locate adam_tree` | the nearest Adam tree |

The answer gives the place's name, where it is and how far; click the coordinates to go there. A rare kind is far: the search may take a minute, and the server goes on meanwhile.

## Test without waiting { #commands-for-operators }

Since 0.7.0 `/cruise` has commands to test things without waiting (operators, permission level 2). A village left out is the one you stand in, and a player left out is you; `<set/add>` means one word or the other.

| Command | What it does |
|---|---|
| `/cruise village info [village] [player]` | a village and a player in it |
| `/cruise village reputation <set/add> <points/step> <value> [village] [player]` | a player's reputation there, in points or in steps |
| `/cruise village keepers respawn [village]` | the keepers put back |
| `/cruise village event <kind> [village]` | an event started now: `raid`, `assault`, `distress`, `feast`, `fever`, `concert`, `swordsmith`, `tournament` or, since 0.8.0, `lost_villager` |
| `/cruise village prosperity show [village]` | its [prosperity](village-growth.md#prosperity-a-village-grows) |
| `/cruise village prosperity <set/add> <points> [village]` | its prosperity changed |
| `/cruise village prosperity step up [village]` | to the start of the next step |
| `/cruise village prosperity build [village]` | the next building its step brings, whole, now |
| `/cruise bank balance set <amount> [player]` | an account's balance |
| `/cruise bank loan set <amount> [player]`, `/cruise bank loan clear [player]` | a loan from the town you stand in |
| `/cruise bank box set <size> [player]`, `/cruise bank box lock [player]` | a deposit box of 9, 18 or 27 squares |
| `/cruise bank week` | the addon's clock a week on, and the bank's turn at once |
| `/cruise prices <show/reset> [village]` | a village's regional prices and gluts |
| `/cruise blackmarket box [village]` | the black market's Devil Fruit box |
| `/cruise trade level set <trade> <level> [player]` | a trade's level |
| `/cruise trade xp add <trade> <amount> [player]` | trade XP, as if earned |
| `/cruise collection fill <kind> [player]` | a [collection](bestiary-and-logbook.md) filled: `herbs`, `minerals`, `woods`, `dishes` or `tunes` |
| `/cruise clock <day/week> advance` | the addon's clock a day or a week on (the hour stays the world's) |
| `/cruise arena tier set <tier> [player]` | a player's tier at the colosseum of the town you stand in (0 clears) |

`/cruise locate` is told [above](#for-operators-cruise-locate).
