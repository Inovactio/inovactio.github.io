---
title: Effects on a body
description: Effects of your own that mark, tint, blind or feed a body, who gave them, and what fire does to an oiled one. MarkerEffect, AkumaStates and more.
classes: [MarkerEffect, OverlayEffect, SatietyEffect, EffectsHelper, AkumaEffectGroups, EffectOwners, ShortSight, BiomeFog, AkumaStates, AkumaReactions, Winds, MakesDrunk]
---

# Effects on a body

| You want | Use |
|---|---|
| an effect that marks a body | [`MarkerEffect`](#markereffect) |
| the same, and the body changes colour | [`OverlayEffect`](#overlayeffect) |
| effects that replace each other, like meals | [`AkumaEffectGroups`](#exclusive-groups) |
| to know who gave an effect | [`EffectOwners`](#effect-owners) |
| to shorten what a body sees | [`ShortSight`](#shortsight) |
| to know that a body is wet, silenced, of metal | [`AkumaStates`](#shared-states-akumastates) |
| fire or lightning that hurts more, or less, on such a body | [`AkumaReactions`](#reactions) |

## Mark a body: `MarkerEffect` { #markereffect }

<!-- code: SaltedEffect#main title="SaltedEffect.java" -->

<!-- code: EffectExamples#register title="with your other registrations" -->

Then `target.addEffect(...)` as for any effect, and read it from your abilities. Put `EFFECTS` on the mod's bus too: [Your first technique](../getting-started.md#3-attach-the-deferred-registers-to-the-event-bus).

!!! warning "Not from the base mod's `BaseEffect`"
    By default it does not tell the player's game: the body is marked, and the player sees no icon. `MarkerEffect` does.

## Tint a body: `OverlayEffect` { #overlayeffect }

<!-- code: PaintedEffect#main title="PaintedEffect.java" -->

The fourth number matters: without it the body is one flat colour. About 100 lets the skin show, 150 is hard to miss. `getViewOverlayColor` tints the player's whole view.

## Effects that replace each other { #exclusive-groups }

One meal at a time: the new one takes the old one off.

<!-- code: EffectExamples#group title="once" -->

```json title="data/mymod/tags/mob_effect/meal.json"
{ "values": [ "mymod:fish_soup", "mymod:grilled_lizard" ] }
```

!!! danger "`mob_effect`, without an s"
    In a folder with an s, the list is empty and nothing says so.

## Who gave it: `EffectOwners` { #effect-owners }

The game does not remember who gave an effect. For a charm that protects the charmer, or poison that pays the poisoner:

<!-- code: EffectExamples#owners -->

`get(target, effect)` gives the owner, or `null` when they are not in the same world. `clear` forgets it. It is forgotten after 10 minutes, or when the server restarts.

## Shorten the view: `ShortSight` { #shortsight }

*Since 7.3.0, on 1.21.1 only.*

<!-- code: SightExamples#sight -->

![No effect, then a sight of 8, 4 and 3 blocks](../../assets/akumalib/sight/short-sight.png){ .akl-picture }

- Bodies farther than that are not drawn at all, nor their names.
- A creature loses whoever is beyond its sight.
- The shortest sight wins. Milk does not take it off, and a giant sees farther.
- `ShortSight.sees(viewer, body)` answers for your own rules.
- It works under shader packs too, *since 7.4.0*.

**A land of fog** is the same for a whole biome, with a file:

```json title="data/akumalib/data_maps/worldgen/biome/fog.json"
{ "values": { "mymod:smoke_land": { "end": 24, "start": 0.1 } } }
```

`end` is where the fog is full, in blocks. `start` is where it begins, as a share of `end`.

## Wet, silenced, of metal: `AkumaStates` { #shared-states-akumastates }

Some powers answer to what another did: a silence stops a song. Neither needs to know the other. One asks the question, the other lists its effect.

<!-- code: EffectExamples#states -->

```json title="data/akumalib/tags/mob_effect/silenced.json"
{ "replace": false, "values": [ "mymod:deaf" ] }
```

| Question | True for |
|---|---|
| `silenced(body)` | a body in a silence. `AkumaStates::canBeHeard`, in `addCanUseCheck`, refuses a song to a silenced user |
| `soaked(body)` | a body in water, in bubbles, or wet. Not in the rain |
| `metal(body)`, `rusts(body)` | a body of steel or gold; of a metal that rusts |
| `powerCut(body)` | a body whose powers are cut: seastone, sea water, handcuffs. *1.21.1* |
| `unsociable(body)` | somebody traders fear |

- A power that turns its user to metal says so each tick: `AkumaStates.hold(user, AkumaEffects.METAL_BODY, 10)` (`METAL_BODY.get()` on 1.20.1).
- `AkumaStates.cutPower(target, ticks)` cuts a body's fruit for a while. *Since 7.3.0, on 1.21.1.*
- `AkumaStates.state(id)` makes a state of your own.

## Fire on an oiled body: `AkumaReactions` { #reactions }

What the element of a blow does to a body in such a state. AkumaLib has these, for every ability of every mod:

| Element | On a body | What happens |
|---|---|---|
| lightning | soaked, or of metal | 25 % more for each |
| ice | soaked | frozen 40 ticks longer |
| rust | of a metal that rusts | 25 % more |
| fire, magma | soaked | 20 % less, and the body is dry |

Add yours:

<!-- code: EffectExamples#reactions title="in your mod's constructor" -->

- `AkumaReactions.by(MyAbility.INSTANCE)`, in place of the element, names one ability.
- `AkumaReactions.spare(SourceElement.FIRE, MySteam.INSTANCE)` leaves one out: steam does not dry.
- `AkumaReactions.show(target, particle, sound, pitch)` shows it on the body.

## Small ones

- **Less hunger:** `SatietyEffect` slows the player's hunger. Several add up, to 90 % at most.

    <!-- code: EffectExamples#hunger -->

- **Invulnerable:** `EffectsHelper.isInvulnerable(target)` knows a body made invulnerable by an ability. `hurtBurst` asks it already.
- **Drinks that make drunk:** list your items in the item tag `akumalib:makes_drunk`. *Since 7.3.0, on 1.21.1.*
- **Wind blows clouds away:** every ability of the air element takes away the clouds ahead of its user. List yours in the entity type tag `akumalib:blown_away`, and implement `Winds.Blown` too if it has an end of its own. `Winds.blow(user)` does it for another ability.

## See also

- [Passives](../ability-base-classes/passives.md): bonuses on attributes
- [Zones](../ability-base-classes/zones.md): an effect on everybody inside
