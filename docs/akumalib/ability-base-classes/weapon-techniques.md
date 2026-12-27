---
title: Weapon techniques
description: Eight ready-made techniques with a baton or a spear, for your NPCs and your players, and a check that a weapon is in hand.
classes: [WeaponTechniques]
---

# Weapon techniques

Eight techniques with a baton or a spear, ready to use. AkumaLib gives them to nobody: you arm your NPCs with them, or unlock them for a player.

## Arm an NPC { #arming-an-npc }

<!-- code: WeaponExamples#arm title="when your NPC spawns" -->

`draw` gives some at random, `giveAll` the four of the weapon. The last word is `true` for a player's cooldowns, `false` for longer ones.

!!! warning "Do it again when the NPC is loaded"
    What an NPC knows this way is not saved. Arm it again as it comes back, with the same random seed, to give it the same techniques.

## The techniques

| Weapon | Technique | What it does |
|---|---|---|
| Baton | Knockout Blow, `KnockoutBlowAbility` | after a cast of 0.75 s, a heavy blow ahead that stuns for about a second |
| Baton | Flurry, `FlurryAbility` | three quick blows ahead |
| Baton | Sweep, `SweepAbility` | a blow all round that knocks down |
| Baton | Parry, `ParryAbility` | a guard of 1.5 s: the first close blow from the front is stopped and answered. Arrows go through |
| Spear | Thrust, `ThrustAbility` | after a cast of 0.5 s, a thrust 4 blocks out |
| Spear | Spear Charge, `SpearChargeAbility` | a rush that hits and throws back |
| Spear | Spear Whirl, `SpearWhirlAbility` | one turn, hitting all round |
| Spear | Spear Throw, `SpearThrowAbility` | the spear is thrown, then comes back to the hand |

- The weapon must be in the main hand. The item tags `akumalib:batons` and `akumalib:spears` say what counts: a data pack adds its own.
- The damage is the technique's: the weapon adds nothing.
- `WeaponTechnique` is the parent of all eight, for one of yours.

## An ability that needs a weapon { #any-other-weapon-in-hand }

*Since 7.3.0, on 1.21.1 only.* For any ability of yours, with any item tags:

<!-- code: NeedsBladeAbility#needs title="in your constructor" -->

Without a sword or an axe in the main hand, the player reads "You need a sword or an axe in hand!". `WeaponTechniques.handsHolding(user, tags...)` counts the hands that hold one: 0, 1 or 2.

## See also

- [NPCs with a Devil Fruit](../utilities/npc-fruits.md): fights against NPCs that a player can read
- [Small helpers](../utilities/ability-helpers.md): bare hands that count as a blade, and claws that ignore the sword in hand
