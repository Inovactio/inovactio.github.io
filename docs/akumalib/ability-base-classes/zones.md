---
title: Zones
description: A sphere that grows around the user, stays, and acts on everybody inside. The class ZoneAbility of AkumaLib.
classes: [ZoneAbility, ZoneSoundSet]
---

# Zones

A sphere that grows around the user while they charge, then stays and acts on everybody inside: slow them, heal them, push them out.

![The zone grows during the charge, holds, then closes](../../assets/akumalib/zone-life.svg){ .akl-picture }

## Example

A field of cold, up to 20 blocks, that slows every enemy inside:

<!-- code: FrostZoneAbility#zone title="FrostZoneAbility.java" -->

Register it like any ability: [Your first technique](../getting-started.md#4-the-ability). `applyOrRefresh` takes the effect, its length in ticks, its level less one, then `ambient` and `showParticles`, as `MobEffectInstance` does.

## What the player does { #lifecycle }

| They press | What happens |
|---|---|
| once, on the ground | the zone starts to grow; they cannot walk |
| again while it grows | it opens now, at the size it has. Not before `minChargeTime` |
| again while it is open | it closes |

A smaller zone has a shorter cooldown: half the size, half of `maxCooldown`, never under `minCooldown`.

## Settings

Set them in your constructor. Times are in ticks: 20 ticks are one second.

| Field | Default | What it does |
|---|---|---|
| `maxZoneSize` | `128` | radius at a full charge, in blocks |
| `chargeTime` | `240` | time to reach it |
| `minChargeTime` | `60` | how long before a second press opens the zone early. With a shorter `chargeTime`, a second press does nothing |
| `zoneTime` | `1200` | how long it stays open |
| `minCooldown`, `maxCooldown` | `2400` | the cooldown, by the size reached. Equal, as they are by default, the size changes nothing. For a shorter one, lower **both** |
| `zoneColor` | white, see-through | the sphere's colour, with its alpha |
| `setEffectsTickInterval(ticks)` | `50` | time between two calls on each body inside |

??? note "Other settings"

    | Field | Default | What it does |
    |---|---|---|
    | `minZoneSize` | `0` | the smallest radius |
    | `onGroundOnly` | `true` | refuses a start in the air |
    | `applyEffectOnUser` | `false` | the zone acts on its user too |
    | `targetsCheck` | enemies | whom it acts on |
    | `allowAnimation` | `true` | plays the charging pose |
    | `cancelCooldown` | `10` | length of the closing |
    | `enableBlockOverlay`, `overlayArgb` | `false`, the zone's | lights up the blocks inside, and their colour |

## What you write { #hooks }

| Method | When it runs |
|---|---|
| `applyEffectToLivingEntityInZone(owner, target)` | for each body inside, at each interval |
| `onEntityLeavesZone(owner, target)` | when a body that was inside leaves, or when the zone closes |
| `getZoneEffectsToClearOnEnd()` | at the end: the effects to take off everybody |
| `endChargeBlocks`, `continuityTickBlocks`, `continuityEndBlocks` | when the zone opens, each tick (return `true`), when it closes: for work on blocks |
| `affectsNonLivingEntities()` and `applyEffectToNonLivingEntityInZone(owner, target)` | for items, arrows, boats: write both, the first one returning `true` |

For a zone that is no sphere, start from `DomainAbility`, its parent. To light the blocks of a place on the screen, `BlockOverlayManager`.

To ask about the zone: `isEntityInZone(entity)`, `isPositionInZone(pos)`, `getZoneSize()`, `getCenterBlock()`.

## Sounds { #zone-sounds-zonesoundset }

Four sounds: the start, one repeated while the zone grows, the opening, the end. Without them, you hear the Ope Ope no Mi's Room.

<!-- code: ZoneSounds#sounds title="in your constructor" -->

`intervalClip` is the length in seconds of the repeated sound: without it, a long one is played over itself.

## Traps

!!! warning "Give the colour its alpha"
    `new Color(80, 160, 255)` paints a solid dome nobody sees through. Add a fourth number: 50 for a bright colour, up to 120 for a dark one.

!!! warning "Damage in a zone"
    Use `hurtTarget`, not `hurtBurst`: the call comes back again and again. [Damage](../core-concepts/damage.md#which-call-to-use) says why.

!!! warning "The user who walks out closes the zone"
    The zone checks from time to time that its user is still inside, and closes if they are not.

<span id="interrupting-a-charge-from-outside"></span>

!!! danger "To stop a charge from your own code"
    Call `AkumaCharges.interrupt(entity, ability)`. The charge component's own calls open the zone (`stopCharging`), or leave the sphere in the world for good (`forceStopCharging`).

## See also

- [Zones that change the ground](spreading-blocks.md): ice, sand or lava under the zone, given back at the end
- [Zones, fire and ground drawn](../utilities/zone-effects.md): flames, spikes and light on its edge
- [Effects on a body](../utilities/effects.md): effects of your own to apply inside
