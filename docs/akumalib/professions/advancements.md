---
title: Advancements
description: Three triggers for the advancements of an addon - a level in a profession, something made at a workstation, a creature caught - on 1.21.1 and 1.20.1.
classes: [AkumaCriteria]
---

# Advancements

Three triggers that AkumaLib fires by itself: you write the advancement, and nothing else. The first one is shown whole. Every condition may be left out.

## A level in a profession { #akumalibprofession_level }

=== "1.21.1"

    ```json title="data/mymod/advancement/fisher_5.json"
    {
      "parent": "minecraft:adventure/root",
      "display": {
        "icon": { "id": "minecraft:cod" },
        "title": "Fisher",
        "description": "Reach level 5 as a fisher"
      },
      "criteria": {
        "fisher_5": {
          "trigger": "akumalib:profession_level",
          "conditions": { "profession": "mymod:fisher", "level": { "min": 5 } }
        }
      }
    }
    ```

=== "1.20.1"

    ```json title="data/mymod/advancements/fisher_5.json"
    {
      "parent": "minecraft:adventure/root",
      "display": {
        "icon": { "item": "minecraft:cod" },
        "title": "Fisher",
        "description": "Reach level 5 as a fisher"
      },
      "criteria": {
        "fisher_5": {
          "trigger": "akumalib:profession_level",
          "conditions": { "profession": "mymod:fisher", "level": { "min": 5 } }
        }
      }
    }
    ```

It is asked at each gain and at each login: a player who already has the level gets it as they come.

## Something made at a workstation { #akumalibprofession_craft }

=== "1.21.1"

    ```json title="in the criteria of your advancement"
    "soup": {
      "trigger": "akumalib:profession_craft",
      "conditions": {
        "profession": "mymod:cook",
        "recipe": "mymod:fish_soup",
        "item": { "items": "minecraft:rabbit_stew" }
      }
    }
    ```

=== "1.20.1"

    ```json title="in the criteria of your advancement"
    "soup": {
      "trigger": "akumalib:profession_craft",
      "conditions": {
        "profession": "mymod:cook",
        "recipe": "mymod:fish_soup",
        "item": { "items": ["minecraft:rabbit_stew"] }
      }
    }
    ```

`item` looks at what the player really gets, after your `ProfessionCraftEvent`.

## A creature caught { #akumalibcreature_capture }

```json title="in the criteria of your advancement"
"golden": {
  "trigger": "akumalib:creature_capture",
  "conditions": {
    "creature": { "type": "mymod:hercules_beetle" },
    "variant": 1,
    "released": false
  }
}
```

`tool` is the item that caught it, written as `item` above. `released` is true for a creature that a player had [let go](../entities/creatures.md#released-creatures).

## See also

- [Professions](index.md)
- [Creatures to catch, traps](../entities/creatures.md)
