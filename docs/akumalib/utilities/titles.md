---
title: Titles
description: Give players titles to earn and wear after their name, from a mod, a profession or a data pack.
classes: [AkumaTitles, Title, TitleCondition]
---

# Titles

A title is earned, then worn after the name in the list of players: `Name - King of the Sky`. Players choose theirs on the **Titles** screen, from Mine Mine no Mi's character screen.

## In a data pack { #data-pack-titles }

```json title="data/mypack/titles/storm_chaser.json"
{
  "name": { "text": "Storm Chaser" },
  "description": { "text": "Sail through a storm" },
  "category": "mypack:events",
  "icon": "minecraft:trident",
  "condition": { "type": "advancement", "advancement": "mypack:storm/chaser" }
}
```

Only `name` is needed. The other conditions: `{"type": "profession", "profession": "mymod:fisher", "level": 25}`, and `{"type": "granted"}` for a title that only a mod gives. `order` places it, lowest first. `"hidden": true` lists it only once earned.

## In a mod { #a-mods-titles }

<!-- code: TitleExamples#register title="common setup" -->

<!-- code: TitleExamples#grant title="on the server" -->

A title with a condition is held for as long as the condition is met. `TitleCondition.advancement(id)` and `TitleCondition.professionLevel(profession, level)` are ready; `player -> ...` is yours.

- The conditions are checked on an advancement, a profession's progress, a login and a reload. For anything else, call `AkumaTitles.refresh(player)`.
- `AkumaTitles.getWorn(player)`, `held(player)` and `revoke(player, id)` do the rest.
- The name of a category is the text `title_category.mymod.exploration`.

## In a profession { #profession-titles }

`withTitle(25, "mymod.title.fisher.25")`, on [the profession](../professions/index.md): held from that level on.

## See also

- [Professions](../professions/index.md)
