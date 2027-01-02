---
title: Fixes to the base mod
description: What AkumaLib corrects in Mine Mine no Mi, what it changes for an addon, and how a server turns a correction off.
classes: []
---

# Fixes to the base mod

AkumaLib corrects some seventy-five faults of Mine Mine no Mi, for every mod and for a game with no addon at all: crashes, things lost when a player logs in again, blows that miss, needless work.

**Most have a switch: [those of the server](../reference/settings.md#server-basemodfixes)**, and [those of the client](../reference/settings.md#client-basemodfixes). `false` gives Mine Mine no Mi's own behaviour back.

On 1.21.1, some are gone since 7.3.0: Mine Mine no Mi 0.11.1 makes them itself.

## What it changes for your addon { #addons }

| Before | With AkumaLib |
|---|---|
| <span id="partial-morphs-drawn-at-their-scale-squared"></span>a hybrid that scales itself by 1.35 was drawn at 1.82 | it is drawn at 1.35: the scale you write |
| <span id="a-partial-morphs-box-on-the-client"></span>a hybrid's box stayed a man's on every screen | it is the one of your `MorphInfo` |
| <span id="combat-bar-slots-after-an-ability-sync"></span>after you changed a player's fruit, one sync left empty slots | one `SSyncAbilityDataPacket` is enough |
| <span id="the-mode-key-is-a-choice-for-later"></span>the mode key was refused during a cooldown, and stopped a form | it only changes the mode. Check the mode in `addCanUseCheck`, not as it changes |
| <span id="the-wind-element-icon"></span>a wind technique had no icon of its element | it has one |
| <span id="art-of-weather-techniques-with-a-data-pack-weapon"></span>only three weapons could use the Art of Weather | any item of the tag `mineminenomi:clima_tacts` can |
| <span id="structure-spawner-mobs-in-walls"></span>the spawner of a building put mobs in its walls | each one stands where it fits |
| <span id="registrations-lost-while-mods-load"></span>two mods registering at once could lose an ability, one start in thirty | none is lost |

The hybrid and its box, the sync, the icon, the registers, and the Logia's camera below have no switch.

## What a player may notice { #players }

- <span id="no-devil-fruit-in-an-item-frame-under-the-extended-one-fruit-rule"></span>With the extended rule of one fruit per world, no fruit stays in an item frame: it falls to the ground.
- <span id="lower-npc-bounties"></span>The bounty of an NPC pirate is ten times lower: [`bountyMultiplierNpc`](../reference/settings.md#bountyMultiplierNpc).
- <span id="third-person-camera-inside-a-block"></span>A Logia inside the blocks it travels through sees itself from behind, not from its own neck.
- <span id="large-pirate-ships-and-marine-battleships-never-generate"></span>On 1.20.1, the large pirate ships and the Marine battleships appear at last, in the deep oceans.
- <span id="an-arrow-that-goes-through-a-logia"></span>On 1.21.1, an arrow that a Logia lets through flies on: [Logia bodies](logia-dodge.md), and its setting [`logiaDodge`](../reference/settings.md#logiaDodge).
- <span id="a-big-npc-that-stops-short-of-its-target"></span><span id="a-flight-left-on-in-creative-or-spectator-mode"></span><span id="a-player-kicked-after-a-flight-that-ends-in-the-air"></span><span id="smaller-corrections-of-740"></span>On 1.21.1, a big NPC walks up to its target, a fruit's flight ends when its player goes into creative mode, and a flight that ends in the air no longer has the player kicked.

**Since 7.5.0, on 1.21.1.** Each one has its switch, in the section `[baseModFixes]` of [`akumalib-server.toml`](../core-concepts/index.md#server-file):

| Setting | With it, as by default |
|---|---|
| <span id="stop-loop"></span>`fixStopLoop` | a world you leave while new terrain loads finishes saving, instead of staying on "Saving worlds". The fault is Minecraft 1.21.1's own |
| <span id="technique-allies"></span>`fixTechniqueAllies` | tamed animals and summoned allies attack whoever your abilities wound, not only whoever you strike by hand. Never one of your side, and never for a poison or a burn. One that sits stays |
| <span id="milk-cures"></span>`fixMilkCures` | milk and totems of undying take off Dizzy, Fatigue, Hunger, the hormones and the like, as on 1.20.1. What holds a body stays: Paralysis, Frozen, nets. So do No Hands and Launched |
| <span id="removed-animations"></span>`fixRemovedAnimations` | an ability lost in the middle of its cast takes its pose with it |
| <span id="voices-in-silence"></span>`fixVoicesInSilence` | Don, Bon and Shan spare whoever is in a silence, an addon's too. A user who is in one cannot play them, nor use Todoroki or Dragon's Roar: the press costs nothing |
| <span id="first-jumps"></span>`fixFirstJumps` | Sora no Michi has its twelve jumps from the first press |
| <span id="flight-kick"></span>`fixFlightKick` | the one of 7.4.0, wider: where `allow-flight` is off, chained Skywalk, Geppo, Sora no Michi and Kamisori no longer have the player kicked either |

What each version corrected is in the [changelog](../changelog.md).

## Three settings that are no fix { #other-settings }

*Since 7.5.0, on 1.21.1 only.*

| Setting | Where | What it does |
|---|---|---|
| `holdsStopMoves` | `[holds]`, server | `true`, the default: whoever is held, rooted or frozen by somebody cannot start an ability that moves them. NPCs neither. `false`: only those Mine Mine no Mi refuses itself. [For addons](../ability-base-classes/movement.md#held) |
| `awakeningTerrain`, `awakeningTerrainFruits` | `[awakenedFruits]`, server | whether the awakening of a fruit that is no Logia leaves the ground changed: `FRUIT`, `KEEP`, `GIVE_BACK` or `NONE`, for all or fruit by fruit. [What each one does](../core-concepts/awakenings.md#awakeningterrain) |
| `classicSmoke` | `[awakeningSmoke]`, `config/akumalib-client.toml` | `true`: awakened Zoans wear the thin smoke of before, on your screen only |

## See also

- [Mixins and new versions of the base mod](mixin-report.md)
