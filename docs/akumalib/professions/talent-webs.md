---
title: Talent webs
description: A web of nodes for a profession, where each player spends the points of their levels, written in a data file.
classes: [AkumaTalents, TalentWeb, TalentEvent, TalentOwner, OwnedTalents, OwnedTalentEvent, CharacterSheetPlanks]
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

## A web without a profession { #owned-talents }

*Since 7.5.0, on 1.21.1 only.* A school, a rank, a power may have a web too. Its file is `data/mymod/talent_webs/school.json`, written the same way. On both sides, in your mod's constructor:

```java
public static final TalentOwner SCHOOL = new TalentOwner() {
    public ResourceLocation id() { return ResourceLocation.fromNamespaceAndPath("mymod", "school"); }
    public Component name() { return Component.translatable("mymod.school"); }
    public int points(ServerPlayer player) { return MySchool.rank(player) * 2; }    // all those earned, the spent ones too
};

OwnedTalents.register(SCHOOL);
```

- `OwnedTalents` has the methods of `AkumaTalents`, with `SCHOOL` in place of the profession. Its events are `OwnedTalentEvent.Taken` and `OwnedTalentEvent.Reset`.
- **When the points or the rank change, call `OwnedTalents.sync(player)`.** The player's game knows nothing of it otherwise.
- `TalentOwner` may also answer `mayUse(player)`, `cost(player, node)` and `refusal(player, node)`, a reason the screen shows.

Open it from the character sheet, in your client setup:

```java
CharacterSheetPlanks.add(Component.translatable("mymod.school"), player -> true, sheet -> new TalentWebScreen(SCHOOL, sheet));
```

A plank may open any screen of yours.

## See also

- [Professions](index.md)
