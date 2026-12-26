---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - rework
  - inorework
  - remake
  - devil fruit
  - devil fruits
  - keptFruits
---

# Rework Rework no Mi

![](../../assets/icons/rework-rework-no-mi.png){ .mod-icon }

**Rework Rework no Mi** takes the Devil Fruits of [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) and **makes them again from scratch**, one by one: every technique the user shows in *One Piece*, new mechanics, new models and animations, new ability icons, and a new awakening for each fruit. Each reworked fruit is a fruit of its own that takes the place of the original everywhere.

| | |
|---|---|
| Version documented | **2.0.0** |
| Mod id | `inorework` |
| Minecraft | 1.21.1 (NeoForge) only |
| Download | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi) · [2.0.0](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi/files/FILEID-REWORK) · [changelog](changelog.md) |

## The fruits in 2.0.0 { #the-fruits }

**6 fruits, 80 abilities.** More fruits come with each version.

| Fruit | Type | Box | Abilities | Awakening |
|---|---|---|---|---|
| ![](fruit-icons/mera-mera-no-mi.png){ .fruit-icon } [**Mera Mera no Mi**](fruits/mera-mera-no-mi.md) | Logia | ![Golden box](../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden | 15, and a hidden passive | [Dai Enkai: Shodo](fruits/mera-mera-no-mi.md#dai-enkai-shodo) |
| ![](fruit-icons/wara-wara-no-mi.png){ .fruit-icon } [**Wara Wara no Mi**](fruits/wara-wara-no-mi.md) | Paramecia | ![Golden box](../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden | 10 | [Life Harvest](fruits/wara-wara-no-mi.md#life-harvest) |
| ![](fruit-icons/bane-bane-no-mi.png){ .fruit-icon } [**Bane Bane no Mi**](fruits/bane-bane-no-mi.md) | Paramecia | ![Iron box](../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron | 13 | [Spring Field](fruits/bane-bane-no-mi.md#spring-field) |
| ![](fruit-icons/bari-bari-no-mi.png){ .fruit-icon } [**Bari Bari no Mi**](fruits/bari-bari-no-mi.md) | Paramecia | ![Wooden box](../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden | 10 | [Barrier World](fruits/bari-bari-no-mi.md#barrier-world) |
| ![](fruit-icons/neko-neko-no-mi-model-leopard.png){ .fruit-icon } [**Neko Neko no Mi, Model: Leopard**](fruits/neko-neko-no-mi-model-leopard.md) | Zoan | ![Iron box](../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron | 15 | [Shugan](fruits/neko-neko-no-mi-model-leopard.md#shugan) |
| ![](fruit-icons/ushi-ushi-no-mi-model-giraffe.png){ .fruit-icon } [**Ushi Ushi no Mi, Model: Giraffe**](fruits/ushi-ushi-no-mi-model-giraffe.md) | Zoan | ![Wooden box](../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden | 17 | [Bigan: Kiriman-Gyro](fruits/ushi-ushi-no-mi-model-giraffe.md#bigan-kiriman-gyro) |

- **Mera Mera no Mi**: Ace's fire, from Hiken to Dai Enkai: Entei. Awakened, Dai Enkai: Shodo sets the land around the user on fire.
- **Wara Wara no Mi**: straw men, a straw giant, the Warabide sword, and the straw doll that steals a life. Awakened: Life Harvest.
- **Bane Bane no Mi**: spring legs and arms for hops, rebounds, pinball blows and Spring Death Knock. Awakened, Spring Field turns the ground to springs.
- **Bari Bari no Mi**: barriers to stand behind, to climb, to crush with and to throw. Awakened: Barrier World.
- **Neko Neko no Mi, Model: Leopard**: Lucci's Rokushiki in a leopard's body, up to Rokuogan. Awakened: Shugan.
- **Ushi Ushi no Mi, Model: Giraffe**: Kaku's square giraffe, his Rankyaku and his long neck. A friend can ride the whole giraffe. Awakened: Bigan: Kiriman-Gyro.

Two fruits change box: the Bane Bane no Mi moves from the wooden box, where the base mod puts it, to the iron box, and the Ope Ope no Mi from the iron box to the golden box.

## How it works { #how-it-works }

- **The original goes away.** A reworked fruit takes the original's place in the base mod's Devil Fruit boxes, the chests, the **Devil Fruits** creative tab, the recipe viewers and the NPCs' draws, here and in the other Inovactio addons. The original fruit is hidden.
- **Nothing is lost.** A player who already ate the original gets the new fruit and its abilities when he logs in. An original fruit in a chest or an inventory turns into the new one. The base mod's **One Fruit per World** rule follows the change.
- **Your size counts.** Every ability follows the size of its user, through AkumaLib's size system: a bigger body reaches farther and hits harder, a man's size keeps the numbers given on the fruit pages.
- **NPCs fight with them.** Captains, notorious NPCs and the other fruit users of the base mod draw the reworked fruits and use their techniques.

## Keeping an original fruit { #kept-fruits }

A server can keep any original fruit instead of its rework, one fruit at a time. Put the original's id in `keptFruits`, in the `[replacedFruits]` section of `serverconfig/akumalib-server.toml`:

```toml
[replacedFruits]
	keptFruits = ["mineminenomi:mera_mera_no_mi"]
```

The list is read when the server starts. The reworked fruit is then the one hidden and converted into the original, which stays as the base mod made it. The ids of the fifteen originals: `mineminenomi:mera_mera_no_mi`, `mineminenomi:wara_wara_no_mi`, `mineminenomi:bane_bane_no_mi`, `mineminenomi:bari_bari_no_mi`, `mineminenomi:neko_neko_no_mi_model_leopard`, `mineminenomi:ushi_ushi_no_mi_model_giraffe`.

## Awakenings { #awakenings }

Each fruit's awakened abilities unlock once the fruit is awakened: turn on Mine Mine no Mi's **Enable Awakenings** server option (off by default). [Awaken Path](../awaken-path/index.md) sets the road to it, and awakens the reworked fruits like any other.

Awakened, the damage of the fruit's techniques is also x1.5, as for every fruit (AkumaLib's `awakenedDamage`, see [Awakenings](../../akumalib/core-concepts/awakenings.md)), except the awakening techniques themselves, already made for the awakened fruit. On a fruit page, the **Normal / Awakened** switch under the title shows the values of the awakened fruit and its awakening techniques.

**Dai Enkai: Shodo** (Mera Mera no Mi) sets the land round its user on fire. Its radius is `meraLandRadius` in `serverconfig/inorework-server.toml` (24 blocks by default, 8 to 64). Whether the land stays, comes back at the end or cannot be used is AkumaLib's `logiaAwakeningTerrain` in `akumalib-server.toml`, as for the other Logia lands.

## With the other addons { #other-mods }

- **[Missing Missing no Mi](../missing-missing-no-mi/index.md)**: works beside it. Missing adds the fruits the base mod does not have, Rework remakes the base mod's own, so the two never add the same fruit. Failed SMILEs of the base mod's Zoans follow the reworked ones.
- **[Impel Down](../impel-down/index.md), [Sky Island](../sky-island/index.md), [Awaken Path](../awaken-path/index.md)**: Impel Down's prisoners and Sky Island's chests give the reworked fruits, and Awaken Path awakens them like any other.

## Requirements

| Mod | Version |
|---|---|
| Minecraft | 1.21.1 |
| Loader | NeoForge 21.1.208 or later, Java 21 |
| [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) | `1.21.1-0.11.1` or later |
| [AkumaLib](../../akumalib/index.md) | **7.4.0 for 1.21.1** or later |

!!! warning "Update Rework and AkumaLib together"
    Rework Rework no Mi 2.0.0 does not start with an AkumaLib older than 7.4.0, nor with Mine Mine no Mi `1.21.1-0.11.0`. AkumaLib 7.4.0 does not connect to an older one: update both on the server **and** in every player's game.

Install it on the client **and** on the server: both sides need the mod.

## Getting started

1. Install NeoForge for Minecraft 1.21.1, then put **Mine Mine no Mi**, **AkumaLib** and **Rework Rework no Mi** in your `mods` folder.
2. Find a fruit in a Devil Fruit box: the table above gives each fruit's box.
3. Eat it. Its abilities appear in the base mod's ability menu, grouped under the fruit.

## Explore the wiki

| Page | What you'll find |
|---|---|
| **[Mera Mera no Mi](fruits/mera-mera-no-mi.md)** | Ace's fire, from Hiken to Dai Enkai: Entei |
| **[Wara Wara no Mi](fruits/wara-wara-no-mi.md)** | straw men, a straw giant, the Warabide sword, and the straw doll that steals a life |
| **[Bane Bane no Mi](fruits/bane-bane-no-mi.md)** | spring legs and arms for hops, rebounds, pinball blows and Spring Death Knock |
| **[Bari Bari no Mi](fruits/bari-bari-no-mi.md)** | barriers to stand behind, to climb, to crush with and to throw |
| **[Neko Neko no Mi, Model: Leopard](fruits/neko-neko-no-mi-model-leopard.md)** | Lucci's Rokushiki in a leopard's body, up to Rokuogan |
| **[Ushi Ushi no Mi, Model: Giraffe](fruits/ushi-ushi-no-mi-model-giraffe.md)** | Kaku's square giraffe, his Rankyaku and his long neck. A friend can ride the whole giraffe |
| **[Status effects](effects.md)** | what each effect of the fruits does, how long and how to be rid of it |
| **[Changelog](changelog.md)** | what each release brought |
