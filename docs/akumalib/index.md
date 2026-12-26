---
title: AkumaLib
description: Build Devil Fruits, forms, races and creatures for Mine Mine no Mi on AkumaLib, for Minecraft 1.21.1 and 1.20.1.
hide:
  - navigation
  - toc
---

<div class="akl-hero" markdown>

![](../assets/icons/akumalib.png){ .akl-logo }

# AkumaLib

Build your own Devil Fruits, forms, races and creatures for [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi). AkumaLib gives your addon the parts that are long to write and easy to get wrong.

<label class="akl-open-search" for="__search">Search AkumaLib: zone, grab, form, NPC…</label>

</div>

<div class="akl-doors" markdown>

-   **[Your first technique](getting-started.md)**

    Add AkumaLib to your mod, then make a fruit with one ability. All the code to copy.

-   **[I want to…](i-want-to.md)**

    Start from what you want to make: a dash, a grab, a wall, a form, an NPC.

-   **[Every class](classes.md)**

    The whole list, with a filter, the import line and the page of each class.

</div>

## Made with it { #made-with-it }

Each film is an ability of a published addon, built on the class under it.

<div class="akl-films" markdown>

-   ![A giant stamps and the body before him takes the blow](../mods/race-race-no-mi/animations/giant-stomp.webp)

    A slam: [`StompAbility`](ability-base-classes/movement.md#stompability)

-   ![Biscuit soldiers fight for their user](../mods/missing-missing-no-mi/animations/bisu-hei-810.webp)

    A squad: [`SquadAbility`](ability-base-classes/squads.md)

-   ![The Nue flies off with a body](../mods/missing-missing-no-mi/animations/nue-abduction-900.webp)

    A body carried off: [`CarryAbility`](ability-base-classes/grabs.md#carryability)

-   ![A wall of ice rises between a wolf and three zombies](../mods/missing-missing-no-mi/animations/inu-inu-okuchi-heavy-ice-wall-700.webp)

    A wall: [`WallAbility`](ability-base-classes/terrain.md#wallability)

-   ![A man becomes a giant of chains](../mods/missing-missing-no-mi/animations/gigantea-900.webp)

    A giant form: [`TimedSizeFormAbility`](size/forms.md#mattergiantability)

-   ![A dragon turns and three tornadoes tear the ground up](../mods/missing-missing-no-mi/animations/seiryu-dragon-tatsumaki.webp)

    A tornado: [`TornadoEntity`](entities/tornadoes.md)

</div>

## Which version? { #requirements }

| | Minecraft 1.21.1 | Minecraft 1.20.1 |
|---|---|---|
| AkumaLib | 7.4.0 | 7.1.0 |
| Loader | NeoForge 21.1.208 or newer | Forge 47.4.2 or newer |
| Java | 21 | 17 |
| Mine Mine no Mi | 0.11.1 or newer | 0.11.6 or newer |

Examples come with a tab for each version: choose once, every page follows. A class marked **1.21.1 only** came after 7.1.0. Moving an addon from one to the other: [Moving to 1.21.1](../moving-to-1.21.1.md#addon-developers).

AkumaLib adds no fruit, no ability and no item of its own: alone, it changes nothing a player sees, apart from its [fixes to Mine Mine no Mi](utilities/base-mod-fixes.md).

What each version changed: the [changelog](changelog.md).
