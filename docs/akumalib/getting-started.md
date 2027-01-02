---
title: Your first technique
description: Add AkumaLib to a mod, then make a Devil Fruit with one ability, on Minecraft 1.21.1 or 1.20.1. All the code to copy.
classes: []
---

# Your first technique

From an empty mod to a Devil Fruit whose ability slams the ground. All the code is here, to copy.

![A giant stamps and the body before him takes the blow](../mods/race-race-no-mi/animations/giant-stomp.webp){ .akl-film }

*The giants' Stomp, from Race Race no Mi: it stands on the class you are about to use.*

You need a mod project that starts: the [NeoForge template](https://neoforged.net/mod-generator/) for 1.21.1, the [Forge MDK](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html) for 1.20.1. The code calls it `mymod`: put your own mod id instead.

## 1. Add AkumaLib { #1-add-the-dependencies }

<span id="on-1211-neoforge"></span>AkumaLib works on top of Mine Mine no Mi: your mod needs both.

<!-- code: build.gradle title="build.gradle" -->

Tell the game too, so that a player who forgets one of them gets a clear message. At the end of this file:

<!-- code: mods.toml title="src/main/resources/META-INF/neoforge.mods.toml | src/main/resources/META-INF/mods.toml" -->

With the NeoForge template, the file is in `src/main/templates/META-INF/`.

??? note "Take a newer AkumaLib later"
    The last number of a `curse.maven` line is the file. Open the file on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/akumalib/files): its number ends the address. On that page, the 1.21.1 files have `1.21.1` in their name.

    In the version range, write the version the game shows, `[7.5.0,)`, and leave the end open: your players can then update AkumaLib without waiting for you.

## 2. The mod { #3-attach-the-deferred-registers-to-the-event-bus }

<!-- code: MyMod title="MyMod.java" -->

One `register` line for each kind of thing you add: abilities and items here. For sounds, effects or entities, add `SOUNDS`, `EFFECTS`, `ENTITY_TYPES`: [the whole list](core-concepts/registry.md#registers).

Later, a page may give you *a listener* or a line for the *common setup*: [where the code of a page goes](core-concepts/index.md#where).

## 3. The fruit { #2-create-your-registry }

`AkumaRegistry` is where everything your addon adds is registered. Make one, and keep it.

<!-- code: MyContent title="MyContent.java" -->

<span id="4-touch-your-holder-classes"></span>

!!! danger "A `load` line for every ability"
    Without it the ability is registered too late, and the game crashes with `Cannot register new entries to DeferredRegister`.

## 4. The ability

`StompAbility` does the work: the cast and its bar, the pose, the search for enemies around, the blow, the cooldown. You give it figures, and what happens to the bodies it hits.

<!-- code: GroundSlamAbility title="GroundSlamAbility.java" -->

`scaledDamage` is there because Mine Mine no Mi multiplies the damage of every ability by 0.4. Write your damage in real health points and pass it through `scaledDamage`: [Damage](core-concepts/damage.md).

## 5. Names and pictures

<!-- code: en_us.json title="src/main/resources/assets/mymod/lang/en_us.json" -->

<!-- code: my_my_no_mi.json title="src/main/resources/assets/mymod/models/item/my_my_no_mi.json" -->

What the player reads is the lang file. The names and the description written in the Java code only serve a tool that would generate it: change them in the lang file.

Two pictures to draw, in `src/main/resources/assets/mymod/textures/`:

| File | What |
|---|---|
| `items/my_my_no_mi.png` | the fruit, 128 × 128 pixels in Mine Mine no Mi. The folder is `items`, with an **s** |
| `abilities/ground_slam.png` | the ability's icon, 64 × 64 |

To find the fruit in the wooden Devil Fruit boxes:

<!-- code: wooden_box.json title="src/main/resources/data/mymod/akumalib/dfboxes/wooden_box.json" -->

## 6. Try it

1. Start the game from your project (`runClient`) and open a world with commands on.
2. `/give @s mymod:my_my_no_mi`, then eat the fruit.
3. Press **R**. The first time, make your character and press **Finish**, then press **R** again.
4. Open **Abilities**, and drag Ground Slam to the bar.
5. Press **Left Alt**, stand near a zombie, and press **1**.

| What you see | Why |
|---|---|
| on 1.20.1, the game stops at once with `InvalidInjectionException` | the `minecraft { runs` lines are missing in `build.gradle` |
| the fruit does not exist | its `register` line is missing in `MyMod` |
| `Cannot register new entries to DeferredRegister` | a `load` line is missing in `MyContent` |
| a black and purple square | the picture is missing, or it is in `textures/item` instead of `textures/items` |
| the abilities are not grouped under the fruit | the fruit was registered with `registerItem` instead of `registerFruitItem` |
| `ability.mymod.ground_slam` as a name | the lang file is missing, or not at that path |

## Next

- A second ability on the same fruit: after the first in the fruit's list, with its own `load` line, icon and lines in the lang file. [A blow with a cast, written whole](core-concepts/charges.md#whole)
- Make something else: [I want to…](i-want-to.md)
- Before you publish: [the rules to know first](core-concepts/index.md)
- Work on your addon with AkumaLib's own code open beside it: [Work beside the library](development.md)
