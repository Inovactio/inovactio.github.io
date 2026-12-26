---
title: Civilians and prisons
description: How a civilian becomes a pirate and a pirate a civilian again, how your chests, arenas and NPCs fit in, and how to bring a prison of your own.
classes: [CivilianFaction, MarineRecruiter, CivilianReturn, Prisons, MarinePrison, Arrests]
---

# Civilians and prisons

AkumaLib lets players choose Mine Mine no Mi's Civilian faction, and adds the way out of it, and back.

| You want | Use |
|---|---|
| a theft in a chest of mine to count | [`CivilianFaction.stole`](#reporting-a-theft-from-an-addon) |
| an arena where blows are allowed | [`CivilianFaction.exempt`](#a-sanctioned-fight) |
| a new choice at the recruiter's desk | [`MarineRecruiter`](#adding-to-a-pirates-window) |
| a prison of my own | [`Prisons`](#registering-a-prison) |
| beaten players to go to prison | [`Arrests`](#arrests-on-defeat) |

## The rules of the game { #three-strikes-in-a-game-day }

**From civilian to pirate**: three strikes in the same day. A strike is one more Marine or World Government agent struck, or something taken from a chest in a Marine building. A weapon or a Devil Fruit box taken there makes a pirate at once: the list is the item tag `akumalib:turns_civilian_pirate`.

**At the Marines' desk**{ #the-marine-recruiter }, a recruiter in each of their bases offers:

| To | What |
|---|---|
| a civilian, a bounty hunter | become a Marine, without a bounty or a crew |
| a Marine | leave, and be a civilian |
| a pirate who never had more than 500,000 of bounty, and has no crew | <span id="back-to-civilian-life"></span>an amnesty for half his bounty in Belly, or a stay in prison: 2 minutes, plus 1 for each 5,000, 30 at most |

A pirate who gets no new bounty for 3 days in the game loses a fifth of it every day after.

## A theft in your chests { #reporting-a-theft-from-an-addon }

<!-- code: CivilianExamples#theft title="on the server" -->

Call it once for each weapon, and once for all the rest taken from the same chest. It does nothing to a player who is not a civilian. `CivilianFaction.isCivilian(body)` answers for a player or an NPC.

## A fight that is allowed { #a-sanctioned-fight }

<!-- code: CivilianExamples#exempt title="common setup" -->

## A choice at the desk { #adding-to-a-pirates-window }

<!-- code: CivilianExamples#desk title="common setup" -->

It is asked each time a pirate opens the window: return only what fits him now. What the last part returns is the answer of the recruiter.

For a desk of your own, call `CivilianReturn` on the server: `refusal(player)`, `price(player)`, `pardon(player)`, `sentence(player)`.

## A prison of your own { #registering-a-prison }

Without one, a pirate goes to AkumaLib's own, in a dimension of its own. Register yours, and they all go there, the operator's `/akumalib faction prison send` too.

<!-- code: MyPrison#main title="MyPrison.java" -->

<!-- code: CivilianExamples#prison title="common setup" -->

- `Left`, in `extra`, is the time that is left, in ticks. AkumaLib shows it to the prisoner.
- Your prison protects itself: broken blocks, a player who teleports out, a world border over the cells.
- Whether a cell is still shut: [`AkumaRoom.getsOut`](../utilities/bodies-and-places.md#getting-out).
- With two mods, the last prison registered wins. Whoever was in AkumaLib's own finishes his time there. The prisoners of a mod's prison that was replaced are not let out by themselves.

## Beaten, then arrested { #arrests-on-defeat }

Nobody is arrested unless a mod says so. Then a player who would have died is healed, and wakes up in prison:

<!-- code: CivilianExamples#arrest title="common setup" -->

The third one is an entity type tag: the NPCs that arrest. A totem, or any other power that saves from death, comes first.

## See also

- [Pocket worlds and mending](../utilities/pocket-worlds.md): `PocketGuests`, the record of who is inside
- [Character creator](../utilities/character-creator.md#forcing-a-tab): start everybody as a civilian
