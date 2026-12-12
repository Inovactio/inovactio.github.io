---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - missing
  - inomissing
  - canon
  - non-canon
  - devil fruit
  - devil fruits
---

# Missing Missing no Mi

![](../../assets/icons/missing-missing-no-mi.png){ .mod-icon }

**Missing Missing no Mi** adds to [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) the **Devil Fruits of *One Piece* the base mod does not have yet**: canon fruits from the manga, and non-canon fruits from the anime, the films, the video games and the novels. Every fruit keeps its name and its techniques from the work.

| | |
|---|---|
| Version documented | **9.1.0** |
| Mod id | `inomissing` |
| Minecraft | 1.20.1 (Forge) and 1.21.1 (NeoForge, beta, `inomissing-1.21.1-9.1.0.jar`): see [Moving to 1.21.1](../../moving-to-1.21.1.md#missing) |
| Download | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi) · [9.1.0](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10137857) · [9.1.0 for 1.21.1](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10216398) · [changelog](changelog.md) |

## What it adds

**124 Devil Fruits**: 74 Paramecia, 6 Logia and 44 Zoan (5 of them ancient, 14 mythical), with their abilities, transformations, summoned creatures and status effects.

The fruits behave like the base mod's own:

- they **drop from the base mod's Devil Fruit boxes**, each in the box matching its tier, and are drawn as often as a base mod fruit;
- the base mod's **one-fruit-per-world rule** applies to them unchanged;
- they appear in the base mod's **Devil Fruits** creative tab.

Nothing here replaces or rebalances the base mod, and a fruit Mine Mine no Mi has itself is never added twice.

## Awakenings { #awakenings }

With the base mod's **Enable Awakenings** server option on (off by default), an awakened fruit gets more out of its kit. As a rule its Devil Fruit techniques hit half again as hard (AkumaLib's `awakenedDamage`, x1.5); each fruit page shows the awakened figures. Many fruits also get **awakening techniques** of their own, or base techniques and forms that grow stronger. The Zoans get an awakened look, with smoke and one exaggerated trait.

On a fruit page, the **Normal / Awakened** switch under the title shows the values of the awakened fruit and its awakening techniques. The choice is kept from page to page. The [all abilities](all-abilities.md) table lists what the awakening changes in its **When awakened** column.

**Logia lands** (since 9.1.0): four Logia awakenings, [Daishinrin](fruits/mori-mori-no-mi.md#daishinrin), [Dai Numachi](fruits/numa-numa-no-mi.md#numa-great-swamp), [Syrup Land](fruits/ame-ame-no-mi.md#syrup-flood) and [Paper Land](fruits/pasa-pasa-no-mi.md#paper-land), turn the land round the user into forest, swamp, candy or paper, in three tiers, relief and trees included. By default the land stays for good: AkumaLib's `logiaAwakeningTerrain` in `akumalib-server.toml` can make it come back at the end (`TEMPORARY`) or refuse the technique (`OFF`), for every fruit or one fruit at a time (`logiaAwakeningTerrainFruits`; see [Awakenings](../../akumalib/core-concepts/awakenings.md)). Each land has its radius in `inomissing-server.toml`: `moriForestRadius` (64), `numaSwampRadius`, `ameFloodRadius` and `pasaLandRadius` (24 each), from 8 to 64 blocks.

## NPCs with these fruits

Mine Mine no Mi's **captains, notorious NPCs and troops** can draw every fruit of this addon and fight with most of their techniques, as they do with the base mod's own fruits.

- The weakest troops get the wooden box fruits.
- A Zoan takes its fighting form up close and its other form further off, and switches form when a technique of the other form is ready. The flying fruits fly on an NPC: it circles over you, dives on you and comes down to rest. The other flights are a short hop for an attack from the air.
- An Uta Uta NPC sings players into its dream, where its double fights them on the stage. A Hobi Hobi NPC makes toys that are free again after 2 minutes at most, or when it dies or leaves.
- An NPC's summons fight for it, and what it leaves behind (servants, caught shots, a borrowed look) is let go when it dies or leaves.
- Nothing of an NPC's fruit can be farmed: its gold, metal and turret bullets never run out, and its turret drops nothing.
- NPCs with these fruits break no blocks, unless the server turns on `npcAbilityGriefing` in `akumalib-server.toml` (off by default). Players are not affected.

## SMILEs and Zoan weapons

- **SMILEs.** The [Nomi Nomi no Mi](fruits/nomi-nomi-no-mi.md) samples Zoan users and makes SMILEs, artificial fruits that copy a Zoan. A success and a failure look the same until the fruit is eaten. A failed SMILE gives a body of its own, with its Zoan's hybrid stats and two techniques, for 29 of this addon's 44 Zoans and many of Mine Mine no Mi's; the 15 Zoans added in 9.0.0 [have none](#which-zoans-have-no-failed-smile-form). The Kibi Kibi's dango tames SMILE users, never real Zoans.
- **Pirate NPCs with SMILEs.** Captains, notorious pirates, grunts, brutes and snipers may spawn in a failed SMILE form and use its techniques. Off by default: set AkumaLib's server option [`npcSmileChance`](../../akumalib/utilities/npc-fruits.md) above 0. The Kibi Kibi's dango tames them, captains included.
- **Zoan weapons.** The Nomi Nomi makes a weapon or a tool eat a Zoan fruit, as Funkfreed did. Whoever holds it calls out the Zoan's beast, rides it when the Zoan can be ridden, and gets a bonus of that animal while the item is in hand. One Fruit per World holds.
- **Infusion no Mi** (Minecraft 1.20.1 only). With that addon installed, its own infusion applies and the Nomi Nomi's steps aside (a server option keeps both). Infusion no Mi has no 1.21.1 version: on 1.21.1 the Nomi Nomi's infusion is the only one.

### Which Zoans have no failed SMILE form?

The **15 Zoans added in 9.0.0**: [Batto Batto](fruits/batto-batto-no-mi.md), [Inu Inu, Model: Cerberus](fruits/inu-inu-no-mi-model-cerberus.md), [Inu Inu, Model: Chihuahua](fruits/inu-inu-no-mi-model-chihuahua.md), [Inu Inu, Model: Hound](fruits/inu-inu-no-mi-model-hound.md), [Kumo Kumo, Model: Onigumo](fruits/kumo-kumo-no-mi-model-onigumo.md), [Mushi Mushi, Model: Caterpillar](fruits/mushi-mushi-no-mi-model-caterpillar.md), [Rako Rako](fruits/rako-rako-no-mi.md), [Risu Risu, Model: Ratatoskr](fruits/risu-risu-no-mi-model-ratatoskr.md), [Ryu Ryu, Model: Kirin](fruits/ryu-ryu-no-mi-model-kirin.md), [Ryu Ryu, Model: Nidhoggr](fruits/ryu-ryu-no-mi-model-nidhoggr.md), [Saru Saru, Model: Shojo](fruits/saru-saru-no-mi-model-shojo.md), [Tori Tori, Model: Nue](fruits/tori-tori-no-mi-model-nue.md), [Uma Uma, Model: Zebra](fruits/uma-uma-no-mi-model-zebra.md), [Ushi Ushi, Model: Bull](fruits/ushi-ushi-no-mi-model-bull.md), [Yutai Yutai, Model: Koala](fruits/yutai-yutai-no-mi-model-koala.md).

A SMILE of one of them can still be made, at the usual odds:

- **A success** works as any other: the whole Zoan, in another colour.
- **A failure gives nothing**: no strange body, no technique, no bonus. Whoever ate it is a Devil Fruit user all the same: they cannot swim, and a second fruit kills them.
- **To know before eating**: hold the SMILE and use the Nomi Nomi's [Analysis](fruits/nomi-nomi-no-mi.md#nomi-analysis). Its tooltip then names its Zoan and says when that Zoan has no failure form. It never says whether the SMILE is a success.

## Requirements

| Mod | On 1.20.1 | On 1.21.1 (beta) |
|---|---|---|
| Minecraft | 1.20.1 | 1.21.1 |
| Loader | Forge 47.4.2 or later (an older Forge crashes when a chest is opened) | NeoForge 21.1.208 or later, Java 21 |
| [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) | 0.11.6 | 0.11 of its 1.21.1 line: `1.21.1-0.11.0` or a later 0.11 |
| [AkumaLib](../../akumalib/index.md) | **7.1.0 or later** | **7.1.0 for 1.21.1** or later |
| Curios | optional (5.2.0 or later) | optional |

The same AkumaLib on the server and on every client. A server needs `allow-flight=true`, on both lines. On 1.21.1, a 1.20.1 world is not converted: start a new world. What plays differently there: [Moving to 1.21.1](../../moving-to-1.21.1.md#missing).

## Getting started

1. Install Forge for Minecraft 1.20.1 (or NeoForge for Minecraft 1.21.1), then put **Mine Mine no Mi**, **AkumaLib** and **Missing Missing no Mi** for that Minecraft version in your `mods` folder.
2. Find a fruit in a Devil Fruit box. Wooden, iron and golden boxes each hold the fruits of their tier, listed in [Fruits](fruits/index.md).
3. Eat it. Its abilities appear in the base mod's ability menu, grouped under the fruit.

## Explore the wiki

| Page | What you'll find |
|---|---|
| **[Fruits](fruits/index.md)** | the 124 fruits, one page each, with every ability's description and values, and the odds of each box |
| **[All abilities](all-abilities.md)** | every ability in one table you can sort and filter: cooldown, charge, hold, damage, range |
| **[Status effects](effects.md)** | the effects the fruits inflict or grant, and what applies each one |
| **[For addon developers](developers.md)** | make another addon's creatures fight as this addon's Zoans |
| **[Changelog](changelog.md)** | what each release brought |
