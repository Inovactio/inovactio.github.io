---
title: Talent webs
description: A web of nodes for a profession, where each player spends the points of their levels, written in a data file.
classes: [AkumaTalents, TalentWeb, TalentEvent]
---

# Talent webs

A [profession](index.md) may have a web of nodes. A player gets one point every 5 levels and spends it on a node next to those he has: two masters of a trade are then not alike.

## Draw the web { #a-web-is-a-data-file }

The name of the file is that of the profession:

```json title="data/mymod/talent_webs/fisher.json"
{
  "starts": ["size_1", "bites_1"],
  "nodes": {
    "size_1": { "bonus": "bigger_catch", "value": 0.03, "x": -20, "y": -14 },
    "size_2": { "bonus": "bigger_catch", "value": 0.03, "x": -40, "y": -28 },
    "bites_1": { "bonus": "bites", "value": 0.04, "x": 20, "y": -14 },
    "hook_shot": {
      "kind": "ability", "ability": "mymod:hook_shot",
      "x": 0, "y": -56, "icon": "minecraft:fishing_rod"
    }
  },
  "links": [["size_1", "size_2"], ["size_2", "hook_shot"], ["bites_1", "hook_shot"]]
}
```

| Key of a node | If absent | What |
|---|---|---|
| `kind` | `small` | how it is drawn: `small`, `major` or `ability` |
| `bonus` | its own name | what it gives. Several nodes may give the same |
| `value` | 1 | how much: `0.03` for 3 % |
| `x`, `y` | needed | its place, in pixels from the middle. `y` goes down |
| `icon` | none | an item, for a `major` or an `ability` |
| `ability` | none | the ability shown on the node |

`starts` are the nodes open from the beginning. One name that does not exist in `links` or in `starts`, and the whole file is refused, with a line in the log.

Its texts: `talent.mymod.fisher.bigger_catch`, and the same with `.desc`, where `%s` is the value.

## Give what it promises { #reading-a-players-talents }

The file draws. **What a bonus does is your code**, where it counts:

<!-- code: TalentExamples#read title="on both sides" -->

`has(player, profession, bonus)` tells whether a node is taken, `pointsLeft(player, profession)` what is left.

For an ability, two parts. The rule, on the ability:

<!-- code: TalentExamples#rule title="where you build the ability" -->

Then ask it again each time the nodes change:

<!-- code: TalentExamples#event title="your listener of two events" -->

## Change one's mind { #events }

A point stays spent until you give them all back, with a potion for example:

<!-- code: TalentExamples#reset title="on the server" -->

When the web changes, a node that is gone, or no longer linked, gives its point back by itself.

??? note "The trade existed before its web"
    `"legacy": [{ "level": 10, "nodes": ["size_1", "size_2"] }]` spends the points of the players who already have level 10, the first time they meet the web.

## The screen

The **Talents** button on the page of the profession, or the **J** key.

## See also

- [Professions](index.md)
