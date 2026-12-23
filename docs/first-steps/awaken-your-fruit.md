---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - how to awaken
  - awaken
  - awakening
  - awaken a fruit
  - awakened
  - unlock awakening
  - enable awakenings
# Under Awaken Path's own page for its name.
search:
  boost: 4
---

# Awaken your fruit

An awakened Devil Fruit hits harder and has new techniques. In survival you need one mod for it, [Awaken Path](../mods/awaken-path/index.md): it decides **when** a fruit awakens. What the fruit gains comes from the other mods.

## How do I awaken my fruit? { #how }

**With Awaken Path**, a fruit awakens by itself once both conditions hold:

| Condition | By default |
|---|---|
| **Doriki** | the maximum, 10,000 |
| **Time with the fruit** | one real day (24 hours) online with it |

1. **Eat the fruit you want to keep.** The time starts from zero with every new fruit.
2. **Win Doriki** by killing other fighters: the stronger they are, the more you get.
3. **Follow your progress** with the command `/awakenpath`. A message also tells you at 50%, 75% and 90%.

The time stops when you have not moved for five minutes. A server can change both conditions: [Awaken Path's settings](../mods/awaken-path/configuration.md).

**With a command**, an operator awakens a fruit at once:

- `/awakenpath awaken <player>` with Awaken Path;
- `/ability awaken <player>` without it. The option **Enable Awakenings** must be on, and the same command on an awakened fruit takes the awakening back.

## Nothing awakens: what is missing? { #enable-awakenings }

Awakenings are **off by default** in Mine Mine no Mi. Awaken Path turns them on for you. Without it, set **Enable Awakenings** to `true` in `mineminenomi-server.toml` ([where is it?](install.md#server)).

## What does my fruit gain? { #what-you-gain }

**Its own techniques deal 1.5 times their damage**, whatever mod the fruit comes from. Then, depending on the fruit:

| Your fruit comes from | Its awakening | Minecraft |
|---|---|---|
| [Missing Missing no Mi](../mods/missing-missing-no-mi/index.md#awakenings) | awakening techniques for many fruits | 1.20.1, 1.21.1 |
| [Rework Rework no Mi](../mods/rework-rework-no-mi/index.md#awakenings) | awakening techniques for each fruit | 1.21.1 |
| Mine Mine no Mi, with [Awaken Awaken no Mi](../mods/awaken-awaken-no-mi/fruits/index.md) | awakened abilities for 71 fruits | 1.20.1 only |
| [InoFruits](../mods/inofruits/fruits/index.md) | the damage only | 1.20.1, 1.21.1 |

The new techniques are in a tab of their own, **Awakening**, in the abilities screen (**R**, then **Abilities**). Put them in your ability bar like the others.

On this site, the **Normal / Awakened** switch at the top of a fruit's page shows what changes.

## Do I lose the awakening when I die? { #death }

**Only if you lose the fruit**, which is the default: see [Do I keep my fruit when I die?](get-a-devil-fruit.md#death) You also lose part of your Doriki.

## The land changed around an awakened Logia { #logia-land }

Some awakened Logias turn the land round them into their element, for good by default. A server can have the land come back, or refuse these techniques: `logiaAwakeningTerrain` in `akumalib-server.toml`, set to `TEMPORARY` or `OFF`. See [Logia lands](../mods/missing-missing-no-mi/index.md#awakenings).
