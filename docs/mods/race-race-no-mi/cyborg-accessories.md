---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - cyborg
  - accessory
  - accessories
  - module
  - modules
  - cola tank
  - workbench
  - storage
  - furnace
---

# Accessories and modules

The small pieces a [cyborg](cyborgs.md) fits beside the parts: 8 accessories and 3 modules.

## What each one does { #accessories }

One item each, no tier, one accessory slot each.

| Accessory | What it does |
|---|---|
| ![](items/cola-tank.png){ .fruit-icon } Cola Tank | +150 max cola |
| ![](items/back-plating.png){ .fruit-icon } Back Plating | +4 armour, and no weak back under the Armored Chest |
| ![](items/magnet-insulator.png){ .fruit-icon } Magnet Insulator | -40 % lightning damage; Jiki Jiki's Repel no longer throws the cyborg (unless iron armour covers half the body or more) |
| ![](items/shock-absorbers.png){ .fruit-icon } Shock Absorbers | -75 % fall damage |
| ![](items/head-lamp.png){ .fruit-icon } Head Lamp | night vision, always |
| ![](items/skywalk-kit.png){ .fruit-icon } Skywalk Kit | Franky Skywalk |
| ![](items/airbag.png){ .fruit-icon } Airbag | Franky Airbag |
| ![](items/heel-boosters.png){ .fruit-icon } Heel Boosters | Heel Boost |
| ![](items/workbench-module.png){ .fruit-icon } Workbench Module | Workbench |
| ![](items/storage-module.png){ .fruit-icon } Storage Module | Storage |
| ![](items/furnace-module.png){ .fruit-icon } Furnace Module | Furnace |

<!-- models:18 -->
<div class="mob-gallery" markdown>

<figure markdown>
![The Cola Tank on a cyborg, front and back](models/cyborg-part-cola-tank.png)
<figcaption>Cola Tank</figcaption>
</figure>

<figure markdown>
![The Back Plating on a cyborg, front and back](models/cyborg-part-back-plating.png)
<figcaption>Back Plating</figcaption>
</figure>

<figure markdown>
![The Magnet Insulator on a cyborg, front and back](models/cyborg-part-magnet-insulator.png)
<figcaption>Magnet Insulator</figcaption>
</figure>

<figure markdown>
![The Shock Absorbers on a cyborg, front and back](models/cyborg-part-shock-absorbers.png)
<figcaption>Shock Absorbers</figcaption>
</figure>

<figure markdown>
![The Head Lamp on a cyborg, front and back](models/cyborg-part-head-lamp.png)
<figcaption>Head Lamp</figcaption>
</figure>

<figure markdown>
![The Skywalk Kit on a cyborg, front and back](models/cyborg-part-skywalk-kit.png)
<figcaption>Skywalk Kit</figcaption>
</figure>

<figure markdown>
![The Airbag on a cyborg, front and back](models/cyborg-part-airbag.png)
<figcaption>Airbag</figcaption>
</figure>

<figure markdown>
![The Heel Boosters on a cyborg, front and back](models/cyborg-part-heel-boosters.png)
<figcaption>Heel Boosters</figcaption>
</figure>

<figure markdown>
![The Workbench Module on a cyborg, front and back](models/cyborg-part-workbench-module.png)
<figcaption>Workbench Module</figcaption>
</figure>

<figure markdown>
![The Storage Module on a cyborg, front and back](models/cyborg-part-storage-module.png)
<figcaption>Storage Module</figcaption>
</figure>

<figure markdown>
![The Furnace Module on a cyborg, front and back](models/cyborg-part-furnace-module.png)
<figcaption>Furnace Module</figcaption>
</figure>

</div>

<!-- /models:18 -->

## Their techniques { #accessory-techniques }

**Franky Skywalk** ![](abilities/franky-skywalk.png){ .fruit-icon }: for 12 s, oak planks lay themselves under the cyborg's feet wherever they step over the void (only into air, nothing replaced or dropped); jump to climb, look steeply down to drop. Every plank goes at the end. Cola 6. Cooldown 8 s.

**Franky Airbag** ![](abilities/franky-airbag.png){ .fruit-icon }: for 6 s, no fall damage and no knockback. Cola 3. Cooldown 15 s.

**Heel Boost** ![](abilities/franky-heel-boost.png){ .fruit-icon } *Passive*: a second jump in the air, 1 block high (it grows with the body), once until the feet touch the ground, water, a ladder or a mount. A new press of jump in the air; not while gliding or in lava. The fall after it is spared. No cola. The same double jump as the Seiryu hybrid's of Missing Missing no Mi.

**Workbench** ![](abilities/cyborg-workbench.png){ .fruit-icon }: the game's 3x3 crafting grid, anywhere. What is left in the grid comes back to the inventory on closing. Cooldown 1 s.

**Storage** ![](abilities/cyborg-storage.png){ .fruit-icon }: nine slots carried in the body, kept over a logout. They fall at the cyborg's feet at death (kept under `keepInventory`), when the module is taken off, or when its slot locks. Cooldown 1 s.

**Furnace** ![](abilities/cyborg-furnace.png){ .fruit-icon }: the game's furnace screen, cooking any smelting recipe at its own speed, with its screen open or closed. It burns **1 cola for each item cooked** and waits when there is none; the flame shows the cola left. Its contents fall at the feet if the module comes off, its slot locks, or at death (kept under `keepInventory`). Cooldown 1 s.
