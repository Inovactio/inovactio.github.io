---
title: Devil Fruit boxes
description: Put your fruit in the wooden, iron or golden box with one data file, make a fruit rarer, or take one out. How AkumaLib finds and checks the files.
---

# Devil Fruit boxes

A registered fruit is in no box: players cannot find it. One data file puts it there, no Java needed.

```json title="data/mymod/akumalib/dfboxes/wooden_box.json"
{
  "target": "mineminenomi:dfboxes/wooden_box",
  "pools": [
    {
      "name": "mineminenomi:fruits",
      "inject": "add",
      "entries": [
        { "name": "mymod:my_my_no_mi" },
        { "name": "mymod:rare_rare_no_mi", "weight": 40 }
      ]
    }
  ]
}
```

| Setting | What it is |
|---|---|
| the file's name | yours to choose |
| `target` | the box: `mineminenomi:dfboxes/wooden_box`, `iron_box` or `golden_box`. Take the box of the tier you gave `AkumaNoMiItem`: 1, 2 or 3 |
| `weight` | how often it comes out. `100` when left out, as every fruit of Mine Mine no Mi |

The rule of one fruit per world is added for you. An entry for a fruit the box already holds **replaces** it: that is how you make any fruit rarer or more common.

## Take a fruit out { #a-removed-fruit-stays-out }

```json title="another pool, in the same file or in one of its own"
{
  "name": "mineminenomi:fruits",
  "inject": "remove",
  "entries": [ { "name": "mineminenomi:kame_kame_no_mi" } ]
}
```

- Removals always come after additions, whatever the mod or the data pack. So a server can take any fruit out.
- The fruit stays out even when another mod adds it to what the box gives.
- Only that box is concerned. A better box may still give it, and a wooden box sometimes opens as a better one. To keep it out everywhere, remove it from the three.

**To put it back**, a data pack overrides the file that removes it, with an empty one at the same path. Adding the fruit again does nothing. So keep your removals in files of their own.

```json
{ "target": "mineminenomi:dfboxes/golden_box", "pools": [] }
```

## Did it work? { #checking-that-it-worked }

Each start of a world and each `/reload` writes one line in the log. No line: no file was found, look at the folder.

```text
Devil Fruit boxes: 18 fruit(s) added or re-weighed, 0 removed, from 3 file(s)
```

| In the log | What it means |
|---|---|
| `no item mymod:typo_no_mi` | the name is wrong. The other lines of the file still count |
| `mymod:my_my_no_mi is in no Devil Fruit box` | a fruit you registered with `registerFruitItem` and forgot. Ignore it when you kept it out on purpose, or when it [replaces](../utilities/replaced-fruits.md#fruitreplacements) another one |

A fruit of a mod that is not installed is skipped in silence: a file may list another addon's fruits.

## What a server can change { #boxes-that-share-their-fruits }

In [`akumalib-server.toml`](../core-concepts/index.md#server-file), section `[devilFruitBoxes]`:

| Setting | Default | What it does |
|---|---|---|
| `fruitBoxMode` | `NORMAL` | `MIXED`: every fruit is in every box |
| `fruitBoxKeepWeights` | `false` | with `MIXED`, `true` keeps each fruit's own weight |

An operator changes them in game, at once: `/akumalib fruitboxes mode mixed`, `/akumalib fruitboxes weights kept`. There is nothing to do in your addon.

`/fruits` opens a book of every fruit installed: free, on the ground, carried or eaten. It needs Mine Mine no Mi's rule of one fruit per world, and is for operators unless the server opens `/check_fruits` to everyone.

??? note "Why not a loot modifier"
    A box keeps the first free fruit of what it rolled. A loot modifier adds after the roll, so its fruit would always come last, or always first. Here your fruit is drawn with the others, by its weight.

## Traps

!!! note "An empty box"
    When every fruit a box could give is already taken in the world, the box is used up and gives nothing. That is Mine Mine no Mi's rule.

## See also

- [Your first technique](../getting-started.md#2-create-your-registry): register a fruit
- [Chests and village pools](chests.md): your items in chests
