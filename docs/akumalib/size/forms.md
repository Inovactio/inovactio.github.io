---
title: Forms that grow
description: A form bigger or smaller than a man, giants of stone, mechs in several sizes, and the short transformation between two sizes.
classes: [FormSizes, KeptForms, MatterGiantAbility, TimedSizeFormAbility, MorphTransitions, FormLife]
---

# Forms that grow

| You want | Use |
|---|---|
| a form bigger or smaller than a man | [`FormSizes`](#formsizes) |
| a big body whose techniques stay as written | [`KeptForms`](#keptforms) |
| a giant of stone or gold that breaks | [`MatterGiantAbility`](#mattergiantability) |
| a form with a time limit, in several sizes | [`TimedSizeFormAbility`](#timedsizeformability) |
| to change how long a transformation lasts | [a data file](#transformations) |

## Declare its size: `FormSizes` { #formsizes }

<!-- code: GrowExamples#declare -->

While the form is on, everything follows its size: reach, damage, areas, cooldowns, walk, jump, falls and health. Do not multiply any of them yourself. The box, the eyes and the model stay the ones you wrote for a man, and AkumaLib grows them for a giant.

**On somebody who is not a man's size**, choose how the two sizes meet:

| Mode | For | A form of 2.5 on a giant of 4 |
|---|---|---|
| `ADD`, the default | a body of its own: a golem, a dragon, a full Zoan | 5.5 |
| `MULTIPLY_BASE` | an ability that grows or shrinks its user | 10 |
| `MULTIPLY_TOTAL` | a form that must keep its user's proportions | 10 |

`MULTIPLY_BASE` adds to the other bonuses of its kind, `MULTIPLY_TOTAL` multiplies the whole. A form half a man's size:

<!-- code: GrowExamples#mode -->

- `declare(id, 1)` takes a declaration back.
- `FormSizes.declareHeight(id, 9.0F)`, *since 7.5.0, on 1.21.1*, is for a form over 7.2 blocks: past 4 times a man, `declare` stands a little lower than you wrote, and this gives the height itself. Write the box, the eyes and the model at 9 blocks. About 14 is the most.
- A hybrid, `partial()`, always counts as a man. For one that really grows, see [below](#a-hybrid-that-makes-its-user-bigger-declarehybrid).
- An undeclared full form counts by its height for reach and damage, and its body does not follow. `FormSizes.asMan(id)` makes it count as a man. *1.21.1 only.*
- Do not declare a form of Mine Mine no Mi: it already gives its own speed and health.
- A small or giant NPC in a declared form is as tall as a player of its size in it, *since 7.5.0, on 1.21.1*. Its reach, damage and health stay as written, unless it is in the tag `akumalib:size_followers`.

To read a size in your code: [Follow the user's size](index.md#reading).

### A big body, techniques as written: `KeptForms` { #keptforms }

A full Zoan is a bigger body, not a stronger technique. Declare its size, then name it once:

<!-- code: GrowExamples#kept -->

The body is big, and a technique hits and reaches as you wrote it. On a giant, it grows by the giant's own size alone. Explosions and the blows of summons are left out: they still grow with the form.

### A hybrid that really grows { #a-hybrid-that-makes-its-user-bigger-declarehybrid }

*Since 7.4.0, on 1.21.1 only.* A hybrid 4.5 blocks high, with the player's own head and arms drawn bigger:

<!-- code: GrowingHybrid#hybrid -->

`FormSizes.worn(entity)` gives the form that counts for the size. Read it instead of `getCurrentMorph()` where a size matters.

## A giant of stone: `MatterGiantAbility` { #mattergiantability }

A body of matter around the user, in several sizes. The blows break the matter, not the user. When none is left the body falls apart, and what is left of the last blow goes through.

The player chooses the size with the mode key, before raising it. The sizes, smallest first:

<!-- code: StoneSize#main title="StoneSize.java" -->

<!-- code: StoneGiantAbility#main title="StoneGiantAbility.java" -->

`punch` and `speed` are the only bonuses of a size: the reach and the step come from the size of its body. For the look of each size, use [`MatterBodyMorphInfo`](../core-concepts/morph-gates-and-stats.md#matterbodymorphinfo), with the number of `scale()`: `scale()` alone changes nothing.

| Method | Default | What it does |
|---|---|---|
| `canRaise(user, size)` | yes | what the size costs. Ask here, not in `addCanUseCheck`: the player could not change the size any more |
| `onRaised(user, size)` | nothing | pay for it |
| `mustFall(user)` | `false` | something else that brings it down |
| `hpPerUnit()` | `1` | the damage a unit of matter takes |
| `wholeUnits()` | `false` | a blow costs at least one whole unit |
| `regrowTicks()` | `10` | how often it grows back |

`MatterGiantAbility.passesShell(source)` tells what no shell stops: the void, hunger, drowning, poison, wither. Ask it for any shell of your own.

## A form with a time limit: `TimedSizeFormAbility` { #timedsizeformability }

![A man becomes a giant of chains](../../mods/missing-missing-no-mi/animations/gigantea-900.webp){ .akl-film }

Each size has its own time and its own cooldown:

<!-- code: MechSize#main title="MechSize.java" -->

<!-- code: MechAbility#main title="MechAbility.java" -->

- The cooldown is paid for the time the form was held, a fifth of it at least (`leastCooldownShare()`). `spend(user)` ends the form on the whole cooldown: for a form that is broken, not let go.
- `giantBonuses` also adds 4 blocks of reach, a step 1.5 blocks higher, falls 14 blocks safer, and nobody pushes the body easily. To choose each one, use `bonus(...)` in `onTaken` instead. All of them go when the form ends.
- `canTake(user, size)` is `canRaise` above. `onLeft(user, size)` runs at the end.
- The tooltip only shows the stats of the form: write the times and cooldowns of your sizes yourself. [Tooltips](../utilities/tooltips.md)

## The transformation { #transformations }

Every form of every mod grows and shrinks over a short moment, with a puff of its colour. The body can move, and neither strike nor use an ability. The form itself is on at once: `isMorphed()` and its stats do not wait.

A file changes the time and the colour of yours:

```json title="data/mymod/akumalib/morph_transitions/forms.json"
{
  "forms": { "mymod:venom_beast": 40, "mymod:instant_form": 0 },
  "colours": { "mymod:venom_beast": "#7a2aa8" }
}
```

In ticks: 15 for a full form and 5 for a hybrid when nothing is written. `0` is instant. The colour is else the one of the fruit's type.

*Since 7.5.0, on 1.21.1 only:*

- `"keeps_drawing": ["mymod:on_stilts"]`, in the same file, names the forms whose box grows while the drawn body does not. Without it, such a body shrinks for a moment, then grows back.
- Every slot of the ability bar is grey meanwhile. An ability that does something with a press made then implements `AnswersWhileChanging`, and its slot stays lit.

A server turns it all off with `morphTransitions = false` in [`akumalib-server.toml`](../core-concepts/index.md#server-file). It is off in game tests.

??? note "A red flash when your form takes its health back"
    *Since 7.4.0, on 1.21.1 only.* The player's game shows any health lost as a blow. The end of a form, a change of size and the end of an awakening are covered. If your code takes health back at another moment, call `FormLife.changes(player)` in the same tick, on the server.

## See also

- [Forms: stats and locks](../core-concepts/morph-gates-and-stats.md)
- [Follow the user's size](index.md)
- [What size changes](body.md)
