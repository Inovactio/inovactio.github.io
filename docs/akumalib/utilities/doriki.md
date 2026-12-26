---
title: Doriki, Cola, Belly
description: Read, give and take Doriki, Cola, Belly and Extol so that the player sees the change at once, and make a meal that gives more Doriki.
classes: [AkumaStats, DorikiGainEffect, AkumaCurrency]
---

# Doriki, Cola, Belly

They are figures on the player. Changed through Mine Mine no Mi alone, the player does not see it until later. These two classes tell the client at once.

## Doriki and Cola: AkumaStats { #reading-and-granting }

<!-- code: MoneyExamples#doriki title="on the server" -->

- A negative amount takes Doriki away.
- It never goes over the limit of the server, and still answers true there. It answers false when another mod refuses.
- `runsOnCola(player)` tells a cyborg, `getCola(player)` how much is left. `getDoriki` and these two answer on both sides.

### More Doriki from fights: DorikiGainEffect { #more-doriki-from-fights }

<!-- code: MoneyExamples#effect title="for a meal, for example" -->

It counts for the Doriki of a kill, not for that of a quest. Several such effects add up. Your class of effects must be loaded in your mod's constructor, and `EFFECTS` put on the bus.

## Belly and Extol: AkumaCurrency { #currency }

<!-- code: MoneyExamples#belly title="on the server" -->

| Method | Side | What |
|---|---|---|
| `get(player, currency)` | both | what they have |
| `canAfford(player, currency, amount)` | both | whether they can pay |
| `getRoom(player, currency)` | both | how much more they can hold: 999,999,999 at most |
| `give`, `take` | server | true when it is done |
| `sync(player)` | server | after a change you made another way |

`take` takes nothing from a player who cannot pay it all. With an amount of 0 it answers false: do not call it for a free thing. The currencies are `Currency.BELLY` and `Currency.EXTOL`.

## See also

- [The strength of an NPC](../entities/npc-looks.md#strength)
- [Professions](../professions/index.md)
