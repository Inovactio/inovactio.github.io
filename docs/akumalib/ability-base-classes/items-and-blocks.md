---
title: Items and blocks
description: Give an item, craft one, click blocks to change them, keep items on a player, feed guns from elsewhere, mark places on the screen.
classes: [ProduceItemAbility, CraftingAbility, BlockUseAbility, TransmutationAbility, BlockTriggerComponent, AkumaAbilityKeys, PlayerStore, PersonalFurnace, AmmoSources, ChallengeBag, ScreenMarkers, AkumaAmounts, InoHelper]
---

# Items and blocks

| You want | Use |
|---|---|
| to give an item the fruit makes, for nothing | [`ProduceItemAbility`](#produceitemability) |
| to turn materials into an item | [`CraftingAbility`](#craftingability) |
| the next blocks the user clicks to change | [`BlockUseAbility`](#blockuseability) |
| to throw a projectile that transmutes | [`TransmutationAbility`](#transmutationability) |
| to keep items on a player: a swamp, a scroll | [`PlayerStore`](#playerstore) |
| a furnace the player carries | [`PersonalFurnace`](#personalfurnace) |
| bows and guns to take ammunition from elsewhere | [`AmmoSources`](#ammosources) |
| to show places on a player's screen | [`ScreenMarkers`](#screenmarkers) |

## Give an item: `ProduceItemAbility` { #produceitemability }

<!-- code: SpareBoneAbility#main title="SpareBoneAbility.java" -->

With a full inventory, the item falls at the user's feet. `ItemStack.EMPTY` gives nothing, but the cooldown still starts: tell the player why.

## Craft an item: `CraftingAbility` { #craftingability }

<!-- code: ForgeAbility#main title="ForgeAbility.java" -->

Without the materials, the player reads "You do not have the materials to use this ability." Set `this.message` in the constructor to say what is missing.

## Change the blocks you click: `BlockUseAbility` { #blockuseability }

A press starts it. Then each block clicked calls `onBlockUsed`, until the limit or a second press.

<!-- code: PetrifyAbility#main title="PetrifyAbility.java" -->

A click is a right click with the main hand. *Since 7.5.0, on 1.21.1*, AkumaLib listens to them for you.

!!! danger "Coming from 7.4.0? Take your listener out"
    With your own listener and AkumaLib's, each click counts twice.

??? note "On 1.20.1, and up to 7.4.0, the clicks are yours to send"
    Without this listener in your mod, nothing happens:

    <!-- code: PetrifyEvents#clicks title="in a class of events" -->

| Method | What for |
|---|---|
| `getUseLimit()` | how many blocks. 0: no limit |
| `getPunchHoldTime()` | how long it lasts, in ticks. `-1`: until a second press |
| `canActivate()` | when `false`, the click does nothing |
| `isActive()` | is it on? |
| `GetAllowBlockActivation()` | when `false`, a click that counts, made with an empty hand, opens no chest |

## Throw a transmutation: `TransmutationAbility` { #transmutationability }

It fires your projectile and holds a pose until the projectile is gone. You write three methods: `createProjectile(user)`, `getShootSound()` and `getShootAnimation()`. The projectile extends [`TransmutationProjectile`](../entities/projectiles.md#transmutationprojectile).

## Keep items on a player: `PlayerStore` { #playerstore }

<!-- code: StoreExamples#store title="with your other constants" -->

- On the server only.
- Ask `SWAMP.of(player)` each time: a player gets a new body at death, and an old container is lost.
- `keeps(player)` says whether anything is in it, `spill(player)` drops it all.
- The name (`mymod:swamp`) is where it is saved: never change it once published.

!!! warning "Refuse Devil Fruits"
    Mine Mine no Mi follows where each fruit is. One hidden in a store counts as lost.

## A furnace to carry: `PersonalFurnace` { #personalfurnace }

<!-- code: StoreExamples#furnace title="with your other constants" -->

The game's own furnace screen, no block placed. It cooks even when closed, needs no fuel, and drops its items at death.

??? note "Change that"
    - `cooksWhenClosed(false)`, `keptAtDeath(true)`.
    - `fuel(...)` takes a `PersonalFurnace.Fuel`: `canPay(player)` is asked every tick, `pay(player)` once for each item, `flame(player)` draws the flame, from 0 to 1. A creative player never pays.
    - When the condition of the constructor becomes false (the fruit is lost), it spills by itself. `spill(player)` does it at any time.

## Ammunition from elsewhere: `AmmoSources` { #ammosources }

When the inventory has none, bows, crossbows, and the base mod's guns and cannons look here:

<!-- code: StoreExamples#ammo -->

Give the **live** stacks, not copies: the weapon takes from them. The player's game asks too, before a bow can be drawn, and knows nothing of a `PlayerStore`: send it the stacks when they change, and answer with those.

## Places on the screen: `ScreenMarkers` { #screenmarkers }

<!-- code: StoreExamples#markers -->

A name, a place, a colour, and how long, in ticks. Each marker sits at the top of the screen, in its direction, with the distance. A new call with the same id replaces the last one.

## Small ones

- **Items kept in an attachment of your own**, on 1.21.1: `ChallengeBag.keep(MyAttachments.ABYSS, Abyss.CODEC)`, once. A challenge of the base mod puts the bag back at its end: without this, your items are doubled or lost. `PlayerStore` and `PersonalFurnace` are kept already. *Since 7.4.0.*
- `AkumaAmounts.grouped(12500)` writes `12 500`.
- `InoHelper.calculateEffectDuration(user, target, min, max, threshold)` gives an effect a length from the difference of doriki. `InoHelper.colorToHex(colour)` writes a colour as `#RRGGBB`.

## See also

- [Blocks placed for a while](../utilities/blocks.md)
- [Protected areas](../utilities/blocks.md#protection)
