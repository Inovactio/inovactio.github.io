---
title: Grafted traits
description: Give a body something of another race, a steel skin or wings, with its stats, its size and its look, kept in its save.
classes: [AkumaTraits, TraitAbility, AkumaRacialLooks]
---

# Grafted traits

A trait comes on top of a race: Germa's steel skin, the horns of an Oni on a human. AkumaLib keeps the list of each body, applies the stats, saves them and tells the clients. Your ability does the grafting.

## Declare a trait

<!-- code: TraitExamples#register title="common setup" -->

Its name is the text `trait.mymod.steel_skin`.

| Call | What it does |
|---|---|
| `stat(attribute, amount, operation)` | a stat, as long as the trait is there |
| `size(factor)` | multiplies the size of the body |
| `tier(1 to 3)` | how hard to graft: for your ability to read |
| `source(test)` | the bodies whose blood carries it. `AkumaTraits.sources(body)` lists what a body can give |
| `nativeTo(races)` | those who have it already: never grafted on them |
| `excludes(traits)` | never together with these |
| `shown(ability)` | a passive ability that comes and goes with it |
| `fromRaces(races)`, `fromSubRaces(races)` | the trait **is** what this race is: its people carry it, and it is not grafted on them. The stats go to those who are grafted: its people have theirs from [a passive of the race](races.md#own-techniques) |

A bonus that only counts at some moments, on 1.21.1:

<!-- code: MomentExample#main title="1.21.1 only" -->

## Graft it

<!-- code: TraitExamples#graft title="on the server" -->

| Refusal | Why |
|---|---|
| `UNKNOWN` | nobody declared this trait |
| `ALREADY` | the body has it |
| `EXCLUDED` | it has another one that forbids it |
| `NATIVE` | it is in its blood |

`has` answers on both sides, for a drawing for example.

## Too many traits { #stability }

A body bears three traits. Each one more takes 10 % of its health, and weakens all of them by 15 %. If your trait does more than stats, follow that too:

<!-- code: TraitExamples#strength title="on both sides" -->

The server sets it in [`akumalib-server.toml`](../core-concepts/index.md#server-file), under `[traits]`: `stableTraits`, `unstableHealthLoss`, `unstableWeakening`, and `traitsKeptOnDeath`.

## Its look { #races-own-traits }

The looks of a race also take the id of a trait: `AkumaHorns.declare(trait)` gives horns to whoever has it. It is true of [all of them](races.md#looks). For the ears and the tail of Mine Mine no Mi's own minks, `AkumaRacialLooks.declare(trait, body -> race)`.

Two traits are ready, in `BaseRaceTraits`: Human Lineage, and Mink Lineage.

`TraitAbility.entry(...)` makes the passive ability of a trait, with its text and its icon, to give to `shown`.

## See also

- [Register a race](races.md)
- [Passives](../ability-base-classes/passives.md)
