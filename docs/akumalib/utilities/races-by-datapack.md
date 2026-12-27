---
title: Races by data pack
description: Take races and fighting styles out of the character creator, bring others in, and change their sizes, without any Java.
classes: [CreatorEntryData]
---

# Races by data pack

For a server or a modpack: choose which races and fighting styles the character creator offers, and how big the races are. No code. It cannot create a race: that is [a mod's work](races.md).

## Races

Any name, in `data/<your pack>/akumalib/races/`:

```json title="data/mypack/akumalib/races/creator.json"
{
  "remove": ["mineminenomi:cyborg", "mineminenomi:mink_bunny"],
  "add": [
    {
      "id": "mineminenomi:skypiean",
      "icon": "mineminenomi:textures/gui/icons/human.png",
      "order": 50
    }
  ],
  "sizes": {
    "mineminenomi:human": { "min": -0.25, "max": 0.5, "step": 0.25 },
    "mineminenomi:fishman": { "base": 1.25 }
  }
}
```

| Key | What it does |
|---|---|
| `remove` | takes a race or a sub-race out of the creator and of the random choice. **A player who has it keeps it**, and `/change_character race <player> <race>` still gives it |
| `add` | brings in a race that a mod registers but does not show. `icon` and `order` are for a race without a page of its own |
| `sizes` | the size of the race, 1 for a man, and the slider around it. What you leave out keeps its value |

## Fighting styles { #fighting-styles }

The same, without `sizes`, in `data/<your pack>/akumalib/fighting_styles/`:

```json title="data/mypack/akumalib/fighting_styles/creator.json"
{
  "remove": ["mineminenomi:doctor"],
  "add": [{ "id": "mineminenomi:brawler", "order": 100 }]
}
```

## Good to know { #what-follows-a-change }

- The files of all the packs add up. A removal wins over an addition.
- `/reload` is enough. A change of size reaches the players within a second.
- A race that no mod registers is skipped, with a line in the log. When that is normal, write `{ "id": "racemod:wotan", "required": false }` in `add` or `remove`: no line.
- At least one race and one style always stay.

A pack that is ready to copy is in [AkumaLib's repository](https://github.com/Inovactio/AkumaLib/tree/develop/examples/races-datapack).

## In a mod { #for-a-mod }

`AkumaRaces.size(race, subRace)` already gives the size of the files. To list the races on offer, ask `race.isInBook()`, or `AkumaCreator.book(tab)`.

## See also

- [Character creator](character-creator.md)
- [Register a race](races.md)
