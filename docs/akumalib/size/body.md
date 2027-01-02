---
title: What size changes
description: What AkumaLib changes on a body bigger or smaller than a man - its walk, its health, its blows, its senses, where it fits, the giants' rules - on 1.21.1 and 1.20.1.
classes: [SizeBodyStats, SizedStep, GiantRules]
---

# What size changes

A body whose `SIZE` is not 1 is drawn bigger or smaller, and lives as such. There is nothing to do for it. For your abilities: [Follow the user's size](index.md).

It is true of players, and of the creatures in the tag [`akumalib:size_followers`](../reference/data-packs.md#tags-entity-type). A server turns most of it off: [the settings `[sizeSystem]`](../reference/settings.md#server-sizesystem).

## The figures { #figures }

| `SIZE` | 1 | 2 | 4 | 6.7 | 10 |
|---|---|---|---|---|---|
| walk, blocks a second | 4.3 | 4.1 | 3.8 | 3.7 | 3.6 |
| jump, blocks | 1.25 | 2.5 | 5 | 8.4 | 10 |
| fall without harm, blocks | 3 | 6 | 12 | 20 | 30 |
| health, natural healing | × 1 | × 1.4 | × 2 | × 2.6 | × 3 |
| each block fallen past that, hunger of a sprint, speed of sinking | × 1 | × 1.4 | × 2 | × 2.6 | × 3 |
| how far a mob sees it | × 1 | × 1.4 | × 2 | × 2.6 | × 3 |
| the pushes it takes | ÷ 1 | ÷ 1.4 | ÷ 2 | ÷ 2.6 | ÷ 3 |

A man made ten times bigger by an effect counts as 6.8: past 4, what an effect or a form adds counts less. A race's own size counts whole.

These follow the `SIZE` attribute alone: a race, an effect, a form [declared bigger](forms.md). Another form keeps the figures it declares itself.

- Health keeps its share when the size changes: 15 out of 20 becomes 30 out of 40.
- The dashes and leaps of an ability have their own curve. Swimming does not change.
- While Mine Mine no Mi's Spring Hopper is on, size adds nothing to the jump. On 1.21.1, the same for your [springs](../core-concepts/held-inputs.md#springs), and for an ability that you name with `SizeBodyStats.ownJumpAbility(id)`, at the start of the game, on both sides.

## Its blows { #melee }

A big form counts here, a hybrid does not.

- **Reach**: to its own feet, plus an arm. The arm of a body four times a man's is 2.5 times longer.
- **Damage**: × 2 at four times a man's size, × 3 at most, weapons included.
- **Pace**: divided by the same figure. It hits harder, less often.

In a big form, the size gives the reach: the form's own bonus of reach is dropped. To keep it, put the ability in the tag [`form_keeps_reach`](../reference/data-packs.md#tags-abilities). The close blows of a kit go in `size_melee`.

A small body hits as hard as a man. One that an effect made small reaches as far too. One small by its race or by the slider reaches less far, and has less health.

## Its box and its senses { #senses }

- Its box grows, crouching and swimming too. Its eyes are at their real height, and the camera stands back as far.
- **Step**: a quarter of its height, 6 blocks at most. A step that your ability or your form adds goes through `SizedStep`:

<!-- code: StepExample#main title="for a technique" -->

- It hears from the middle of its body, and farther. Its abilities sound louder and lower, and their particles are bigger.
- Its shadow and the name over its head follow.

## Where it fits { #fits }

- It is never smothered: AkumaLib moves it to the nearest place where it fits.
- The same after a teleport, a change of dimension or a respawn.
- Over a `SIZE` of 2.125, no horse, no boat, no minecart. The mounts of other mods are left alone.
- A chest or a trader stays open as far as it reaches.
- When a big and a small body push each other, the big one hardly moves.

A giant that stoops under a ceiling is the work of its race, not of AkumaLib.

## A giant in a forest: `GiantRules` { #giant-rules }

*Since 7.5.0, on 1.21.1 only.* A giant who walks through leaves and wades where men swim. **Nobody has these rules by their size**: you say who does, once, on both sides, in common setup.

```java
GiantRules.declare(entity -> MY_FORM.get().isActive(entity), GiantRules.Rule.LEAVES, GiantRules.Rule.WADES);
```

| Rule | What it does |
|---|---|
| `LEAVES` | walks and sees through leaves and bamboo, without breaking them |
| `PLANTS` | vines, webs and berry bushes neither hold nor slow |
| `WADES` | walks on the bottom while the eyes are above the water, and climbs out on a bank |
| `STEPS` | steps over a third of the body's height, in place of a quarter |
| `STEPS_IN_ALL` | the same third, the form's own step counted in it |

The test is asked several times a tick, even of a body still being made: keep it cheap, and `false` when it cannot tell. The paths of NPCs follow. The block tags `akumalib:giant_passes_through`, `giant_does_not_climb` and `giant_not_stuck_in` say which blocks.

## See also

- [Forms that grow](forms.md)
- [Register a race](../utilities/races.md#size): its size and the slider
- [Sizes you write by hand](written-sizes.md)
