---
title: Haki and secret techniques
description: A technique that pays with the Haki gauge, and one that the fruit does not announce. HakiCost and SecretAbilities.
classes: [HakiCost, SecretAbilities]
---

# Haki and secret techniques

## Pay with Haki: `HakiCost` { #haki }

A technique made with Armament Haki: it comes with the mastery of that Haki, pays the player's Haki gauge, and touches a Logia. The player does not need to switch the Haki on first.

<!-- code: HakiExamples#pay title="in your ability" -->

<!-- code: HakiExamples#core title="on its core's builder" -->

| Call | What it does |
|---|---|
| `perUse(this, cost)` | each use costs that much |
| `perTick(this, cost)` | a form or a stance costs that much a tick, and **ends** when the gauge is empty. Call it **after** `addComponents(...)`: it needs the `ContinuousComponent` |
| `afterMastery(haki)` | unlocked with that Haki ability |
| `MASTERY`, `tooltip(cost)`, `tooltipPerTick(cost)` | the lines of the tooltip |
| `canPay(user, ability)`, `pay(user, cost)` | for a technique that pays at another moment, for each blow for example |
| `carriesHaki(source)` | does this blow come from such a technique? |

**What a price means:** the base mod's Hardening costs 1 a tick, Imbuing and Emission 2. So 200 is ten seconds of Hardening.

- Only players pay. An NPC uses it for free.
- Nothing is paid while the player's own Armament Haki is on: it drains the gauge already.
- An empty gauge refuses the technique until it is back under 90 % of its wear.
- An ability of yours that drains the gauge its own way calls `HakiCost.pauseRestWhile(player -> ...)`, once, so that the gauge does not refill meanwhile.

!!! warning "The base mod counts the other way"
    `getHakiOveruse()` goes **up** as Haki is used. The gauge is empty when it reaches `getMaxOveruse()`.

!!! warning "A Haki nature alone does not touch a Logia"
    `setSourceHakiNature(HARDENING)` works only while the user's Haki is on. `HakiCost` marks the blow itself.

## Keep a technique secret: `SecretAbilities` { #secret }

*Since 7.3.0, on 1.21.1 only.* A fruit's tooltip lists its techniques. Take off those that need Rokushiki or Haki:

<!-- code: SecretExamples#secret title="in your common setup, on both sides" -->

Nothing hints that something is hidden, even once the player has it. The technique keeps its own tooltip and its place in the abilities screen. An [awakening](../core-concepts/awakenings.md) is left out already.

## See also

- [Damage](../core-concepts/damage.md)
- [Small helpers](ability-helpers.md): a fruit's own versions of the Six Powers
