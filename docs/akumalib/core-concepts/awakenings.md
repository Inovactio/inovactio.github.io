---
title: Awakenings
description: Abilities a fruit only has once awakened, the damage bonus every awakened fruit gets, and Zoan forms that awaken by themselves, smoke included.
classes: [Awakenings, AwakenedLines, LogiaTerrain, AutoAwakenedForms, AwakenSmoke, AwakenZoanAbility, AwakenedParts, AwakenZoanSmokeLayer, AwakenZoanMorphRenderer]
---

# Awakenings

No fruit is ever awakened until the server turns on "Enable Awakenings", an option of Mine Mine no Mi that is off by default.

| You want | Use |
|---|---|
| an ability only the awakened fruit has | [`Awakenings`](#mark) |
| the awakened numbers in the tooltip | [`AwakenedLines`](#tooltips) |
| Zoan forms that awaken | [nothing to write](#automatic-awakened-forms) |
| the smoke at the right place | [`AwakenSmoke`](#placing-the-smoke) |
| an awakened form of your own | [`AwakenZoanAbility`](#awakenzoanability) |
| a Logia that changes the land | [`LogiaTerrain`](#a-logia-awakening-that-reshapes-the-land) |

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

The scarf of smoke finds the head by itself. When it lands wrong, or for another colour:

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

## See also

- [Forms: stats and locks](morph-gates-and-stats.md)
- [Poses on forms](../animations/morphs.md)
