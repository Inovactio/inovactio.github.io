---
title: Rules to know first
description: Six mistakes that compile, run, and quietly do the wrong thing, and where the code of a page goes in your mod.
classes: []
---

# Rules to know first

Six mistakes that compile, run, and quietly do the wrong thing. Read them before your second ability.

## 1. Write damage in real health { #damage }

Mine Mine no Mi multiplies the damage of every ability by 0.4: a 10 deals 4. Write the health points you want, and pass them through `AkumaAbilityHelper.scaledDamage(...)`, in the blow and in the tooltip. [Damage](damage.md)

## 2. A body just hit takes nothing { #frames }

For half a second after a blow, the game ignores any weaker one. A big technique can then deal zero, and still start its cooldown. For a single blow, use `hurtBurst`: `StompAbility` does it for you. For damage that comes back every tick, never: use `hurtTarget`. [Which call to use](damage.md#which-call-to-use)

## 3. Register everything on time { #register }

An ability, an item or a sound whose class is loaded too late crashes the game. One whose `register` line is missing never appears, and nothing says so. [Your first technique](../getting-started.md#3-attach-the-deferred-registers-to-the-event-bus)

## 4. A cut charge must give everything back { #charges }

Water, seastone or handcuffs stop a charge without calling its end. What its start did (a body rooted, blocks placed) stays, unless your ability says how to take it back. [Casts and charges](charges.md)

## 5. The player's own game moves the player { #movement }

A speed set by the server alone is lost. Use `AkumaMotion`, or Mine Mine no Mi's `AbilityHelper.setDeltaMovement`: they tell the player's game too. For a dash, a dive or a rush, start from a class that already does it. [Dashes, stomps, flights](../ability-base-classes/movement.md)

## 6. Think of the giants { #size }

A player can be four times the size of a man. Most of what you write grows by itself, as long as you search and strike through AkumaLib or the base mod's components. [Follow the user's size](../size/index.md)

## Where the code of a page goes { #where }

The line above a block of code says where to put it. Most often, it is a method for the game to call: you have to tell the game about it.

<!-- code: MyListeners#main title="MyListeners.java" -->

<!-- code: MyClientListeners#main title="MyClientListeners.java" -->

| Above the code | Where |
|---|---|
| in your mod's constructor | in `MyMod`, after the `register` lines |
| your listeners, on the mod's bus | a method, and its `modEventBus.addListener` line |
| your listener, on the game's bus | the same, on `EVENT_BUS` |
| common setup | in the `enqueueWork` of `FMLCommonSetupEvent` |
| on the client, client setup | in a class that only the client loads, as `MyClientListeners` |
| on the server | anywhere, once you have checked `!level.isClientSide` |
| in your ability | in the class of the ability, [with its components](damage.md#components) |

!!! danger "Forget the line, and nothing happens"
    A listener that is not attached is never called, and nothing says so.

## Where the server's settings are { #server-file }

Some pages name a setting of `akumalib-server.toml`.

| Version | The file |
|---|---|
| 1.21.1 | `config/akumalib-server.toml`. A copy in the world's `serverconfig` folder replaces it for this world |
| 1.20.1 | `serverconfig/akumalib-server.toml`, in the world's folder |

## The boxes on these pages

| Box | Means |
|---|---|
| :material-lightning-bolt:{ style="color: #ff1744" } **Danger** | it breaks, often without an error |
| :material-alert:{ style="color: #ff9100" } **Warning** | a trap: it works, but not as you expect |
| :material-pencil:{ style="color: #448aff" } **Note** | closed: more settings, or the reason behind a rule |
