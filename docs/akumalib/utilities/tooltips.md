---
title: Tooltips
description: The lines players read under an ability - cooldown, damage, zones, explosions, one page for each ALT mode.
classes: [AkumaSourceTooltip, SizeTooltips, ToolTipHelper, AwakenTooltipHelper, ModeTooltips, AkumaI18n]
---

# Tooltips

The lines under an ability's description come from its core's builder. The base mod's components have theirs, and AkumaLib adds some.

<!-- code: TooltipExamples#lines title="on the core's builder" -->

| Line | Shows |
|---|---|
| `CooldownComponent.getTooltip(ticks)` | the cooldown |
| `ChargeComponent.getTooltip(ticks)` | the cast |
| `RangeComponent.getTooltip(blocks, type)` | the reach |
| `DealDamageComponent.getTooltip(scaledDamage(hp))` | the damage |
| `AkumaAbilityHelper.getProjectileTooltipsScaled()` | a projectile's damage, after the 0.4 |
| `SizeTooltips.damageLine(name, hp)` | a damage of your own, at the user's size and awakened |
| `AkumaSourceTooltip.iconless()` | the element or type that the base mod has no icon for |
| `AkumaSourceTooltip.pierces(armour, logia)` | "Pierces Armour, Logia" |

The figures of the components already follow the user's size.

## A zone, an explosion

<!-- code: TooltipExamples#zone -->

<!-- code: TooltipExamples#explosion -->

`getExplosionTooltips(power, size, damage)` leaves out a line whose value is 0. Give it the real damage: see [what the factor does not touch](../core-concepts/damage.md#sources-the-factor-does-not-touch).

## One page for each ALT mode { #modetooltips }

An ability with ALT modes shows one page for each, opened on the one in use. In the ability's `appendDescription`, `ModeTooltips.pages(ability, player, tip, modes, title, text, lines)` asks you, for each mode, its title, its text and its lines. `ModeTooltips.text(modId, id, lines...)` reads the texts from the lang file. *Since 7.5.0, on 1.21.1*, a longer form of `pages` also takes each mode's [part for the awakened fruit](../core-concepts/awakenings.md#awakeningsection), and `ModeTooltips.expand(ability, player, tip, lines...)` adds such lines to a tooltip that you write by hand.

## The texts { #library-translation-keys-akumai18n }

Each name you register has a key in your lang file: `ability.mymod.ground_slam`, `ability.mymod.ground_slam.description.0`.

!!! warning "A missing key shows as it is"
    The player then reads `ability.mymod.ground_slam`. Nothing warns you when you build.

`AkumaI18n` holds the keys of AkumaLib's own messages: "only on the ground", "you do not have the materials".

## See also

- [Damage](../core-concepts/damage.md)
- [Your first technique](../getting-started.md#5-names-and-pictures)
