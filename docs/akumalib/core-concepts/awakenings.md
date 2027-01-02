---
title: Awakenings
description: Abilities a fruit only has once awakened, the damage bonus every awakened fruit gets, and Zoan forms that awaken by themselves, smoke included.
classes: [Awakenings, AwakenedLines, AwakeningWords, LogiaTerrain, AwakeningTerrain, OncePerPlace, AutoAwakenedForms, AwakenSmoke, AwakenZoanAbility, AwakenedParts, AwakenZoanSmokeLayer, AwakenZoanMorphRenderer]
---

# Awakenings

No fruit is ever awakened until the server turns on "Enable Awakenings", an option of Mine Mine no Mi that is off by default.

| You want | Use |
|---|---|
| an ability only the awakened fruit has | [`Awakenings`](#mark) |
| the awakened numbers in the tooltip | [`AwakenedLines`](#tooltips) |
| Zoan forms that awaken | [nothing to write](#automatic-awakened-forms) |
| the smoke at the right place, in another shape | [`AwakenSmoke`](#placing-the-smoke) |
| an awakened form of your own | [`AwakenZoanAbility`](#awakenzoanability) |
| a Logia that changes the land | [`LogiaTerrain`](#a-logia-awakening-that-reshapes-the-land) |
| another fruit that changes the ground | [`AwakeningTerrain`](#awakeningterrain) |

## An awakening ability { #mark }

Two things. Its unlock check:

<!-- code: AwakeningExamples#core -->

And a mark, so that it gets its own tab in the abilities screen, and leaves the fruit's tooltip:

<!-- code: AwakeningExamples#mark -->

!!! danger "Keep the category `DEVIL_FRUITS`"
    `Awakenings.CATEGORY` is only for the screen. An ability of another category ignores seastone, and stays when its user loses the fruit.

!!! warning "Not in `ModifyDevilFruitEvent`"
    That event only runs on the server: the player would have no tab.

## An awakened fruit hits harder

The damage of its abilities is multiplied by 1.5, in every mod: nothing to write. The server's `awakenedDamage` changes the number, `1` turns it off.

- It counts for the fruit's own abilities. Not for Haki, a weapon, a race, nor for an ability you marked: that one is already made for the awakened fruit.
- It is in `hurtTarget`, in `AkumaSize.damage` and `hurt`, in shots, explosions and punches. Do not multiply again.
- The tooltip shows it in green: `Damage: 8 (+4)`. For a total you compute yourself, write the line with [`SizeTooltips.damageLine`](../utilities/tooltips.md).

Only for a blow you deal in a way of your own:

<!-- code: AwakeningExamples#factor -->

An ability that becomes an awakening for a while, in another mode: `Awakenings.markWhile(ability, instance -> …)`. The bonus then leaves it alone while the condition is true.

## The awakened numbers in the tooltip { #tooltips }

*Since 7.4.0, on 1.21.1 only.* The plain number, then the awakened one, shown in gold to a player whose fruit is awakened:

<!-- code: AwakenedTooltip#lines -->

Times are in ticks, damage in health points. Give `damage` two numbers only when the technique itself changes: the bonus of 1.5 is already shown. `AwakenedLines.awakenedOnly(line)` is a line that the awakening alone brings.

### What the awakening adds, in words { #awakeningsection }

*Since 7.5.0, on 1.21.1 only.* A player who has not awakened the fruit should not read about it. This part of the tooltip is for those who have: the title "Awakening", then your sentences, in gold.

```java
.addDescriptionLine(AwakenedLines.awakeningSection(MyMod.MODID, "my_ability", "Your arms hold §e2§r enemies."))
```

- The keys of your lang file are `ability.mymod.my_ability.awakened.description.0`, then `.1`.
- With ALT modes, give each mode's section to [`ModeTooltips.pages`](../utilities/tooltips.md#modetooltips), under an id of its own.
- `AwakeningWords.told("mymod", Set.of(), "en_us")`, in a game test, lists the texts that still speak of the awakening to everybody.

## Zoan forms awaken by themselves { #automatic-awakened-forms }

Once a Zoan is awakened, its forms get the smoke and better stats. It is the same form, so every check on it still works.

It takes two things from you, which you likely do already:

- the id of the ability that puts the form on ends with `_point`, and it is a plain `MorphAbility`;
- its stats are written with [`MorphStats`](morph-gates-and-stats.md#morphstats).

| Stat of the form | Awakened |
|---|---|
| strength, armour, toughness, health | half of the form's bonus more |
| armour, toughness | 4 and 2 more at least |
| regeneration | + 0.5 |
| strength or health below zero | half as bad |

Speed, jump and the rest do not change. The tooltip of the ability shows the awakened numbers. A SMILE, an artificial Zoan, a Paramecia and a Logia never awaken this way. NPCs do, on 1.21.1 only.

**For the exceptions**, once, in your mod's constructor:

| Call | What it does |
|---|---|
| `AutoAwakenedForms.skip(forms…)` | these never awaken |
| `AutoAwakenedForms.awakenAsPoints(fruit, forms…)` | these do, though another ability puts them on |
| `AutoAwakenedForms.raiseReach(forms…)` | the reach too, half more: a form that strikes with a long neck. *1.21.1 only* |
| `AutoAwakenedForms.keepStats(forms…)` | the smoke, and the stats as written. *Since 7.4.0, on 1.21.1 only* |

`AutoAwakenedForms.autoForm(entity)` gives the form when it is awakened, `null` otherwise, on both sides.

**A part that changes**, a bigger horn: put both in the model, and choose in `setupAnim`:

<!-- code: AwakeningExamples#part -->

## Where the smoke goes: `AwakenSmoke` { #placing-the-smoke }

The smoke finds the head by itself. When it lands wrong, or for another colour:

<!-- code: AwakeningExamples#smoke -->

| Placement | From |
|---|---|
| `head(y, z, scale)` | the joint of the model's head. The best choice for a beast on four legs |
| `origin(y, z, scale)` | the model's own origin |

In blocks, or nearly: `1` is 1.3 blocks. A negative `y` goes **up**. Without a colour the smoke is nearly black, as in Mine Mine no Mi. A form you place gets no automatic size.

- The automatic place is wrong when `getHead()` is an empty part, or when the head sits at the end of a neck made of several parts: place those yourself.
- A hybrid whose `postRenderCallback` moves the head must use `origin`.
- `AwakenSmoke.drop(form, (entity, partialTick) -> pixels)`, on the client, lowers the smoke with a body that crouches or folds. *1.21.1 only.*
- A renderer that overrides `render` and draws no layer calls `AwakenZoanSmokeLayer.drawHere(stack, buffer, light, entity, head)` after its model.
- One colour for a form, never one that changes: *since 7.5.0*, each colour is painted once into a texture, and kept. A scale of 0 draws nothing.

### Another shape of smoke { #smoke-styles }

*Since 7.5.0, on 1.21.1 only.* A form that says nothing wears a dark scarf that flows round the neck. To choose another one:

```java
AwakenSmoke.style(MyMorphs.WOLF_WALK, AwakenSmoke.Style.FLAME_ROPE);
AwakenSmoke.style(MyMorphs.WOLF_HEAVY, AwakenSmoke.Style.INK_ARCH, AwakenSmoke.Fit.scale(0.9F));
AwakenSmoke.styleAll("mymod", AwakenSmoke.Style.CLASSIC);   // all your forms that have none of their own
```

| `Style` | What is seen |
|---|---|
| `SCARF`, the default | round the neck, both ends hanging in front |
| `TWIN_ARCHES` | two arches over the shoulders, their edge alight even at night |
| `CLOUD_SCARF` | round the neck, its cloth floating behind: for a pale colour |
| `FLAME_ROPE` | a rope of flames round the whole body |
| `FLAME_WINGS` | a collar of flames, and two wings of them down the sides |
| `INK_ARCH` | a horseshoe of ink behind the head |
| `COTTON` | a ring of cotton behind the head: for white |
| `CLASSIC` | the thin scarf of before 7.5.0 |

The placement holds for every style. A `Fit(scale, tilt, y, z)` adjusts one style on one form.

A player who prefers the old smoke sets `classicSmoke = true`, section `[awakeningSmoke]` of `config/akumalib-client.toml`: every form then wears `CLASSIC`, on their screen only.

## An awakened form of your own: `AwakenZoanAbility` { #awakenzoanability }

For a form with its own model, size or kit:

<!-- code: AwakenedPointAbility#main title="AwakenedPointAbility.java" -->

It is a `MorphAbility`, and the smoke comes with it. While it is on, no form awakens by itself. `AwakenZoanMorphRenderer` draws a form that wears armour.

!!! warning "It does not check the awakening"
    Without the unlock check and the mark of [an awakening ability](#mark), everybody who eats the fruit has it.

## A Logia that changes the land { #a-logia-awakening-that-reshapes-the-land }

A forest, a swamp, a desert: servers have one setting for all of them. Ask it at each cast:

<!-- code: AwakeningExamples#land -->

| `logiaAwakeningTerrain` | The land |
|---|---|
| `PERMANENT`, the default | stays |
| `TEMPORARY` | comes back at the end |
| `OFF` | your ability must refuse to start: the engine does not do it for you |

`logiaAwakeningTerrainFruits = ["mymod:my_my_no_mi=TEMPORARY"]` gives one fruit its own answer. The rest of the work: [Logia lands](../ability-base-classes/logia-terrain.md).

## Another fruit that changes the ground: `AwakeningTerrain` { #awakeningterrain }

*Since 7.5.0, on 1.21.1 only.* A fruit that is no Logia has a setting of its own, `awakeningTerrain`, in the section `[awakenedFruits]` of [`akumalib-server.toml`](index.md#server-file):

| `awakeningTerrain` | The ground |
|---|---|
| `FRUIT`, the default | as the fruit's mod says, part by part |
| `KEEP` | stays changed |
| `GIVE_BACK` | all comes back at the end |
| `NONE` | never changes. **The technique is still used**, and only draws its ground |

`awakeningTerrainFruits = ["mymod:my_my_no_mi=GIVE_BACK"]` gives one fruit its own answer. An NPC never changes the ground for good. Say once what your fruit does, then ask at each cast:

```java
// in common setup: the cracks stay, the rest comes back. Say nothing, and all comes back
AwakeningTerrain.declare(MY_FRUIT, part -> CRACKS.equals(part) ? AwakeningTerrain.KEEP : AwakeningTerrain.GIVE_BACK);

// at the cast. Keep the answer until its end
AwakeningTerrain cracks = AwakeningTerrain.of(user, MY_FRUIT, CRACKS);
```

`MY_FRUIT` is the id of the fruit's item, `CRACKS` a `ResourceLocation` of yours.

**A mark that stays** must not be dug deeper at each use. `OncePerPlace` remembers where it was done, with the world:

```java
OncePerPlace done = OncePerPlace.saved(level, "mymod_cracks");
if (done.claim(middle, radius) && !this.dig(middle, radius)) {
    done.release(middle);    // nothing changed, a protected area for example: the place stays free
}
```

## See also

- [Forms: stats and locks](morph-gates-and-stats.md)
- [Poses on forms](../animations/morphs.md)
