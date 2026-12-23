---
tags:
  - cyborg
  - franky
  - cola
  - parts
---

# Cyborgs

<script>
// Links to the sections that left this page when it was split.
(function () {
  var moved = {
    'cyborg-parts': 'parts zone-stats fire-jaw nail-jaw steel-hair striking-arms armed-arm connector-arms vegapunk-arms super-fridge armored-chest green-blood-heart cannon-shoulders rocket-shoulders coup-de-boo-thruster kentauros-legs tank-legs',
    'cyborg-accessories': 'accessories',
    'cyborg-crafting': 'crafting plans'
  };
  var id = location.hash.slice(1);
  for (var page in moved) if (id && moved[page].split(' ').indexOf(id) >= 0) location.replace('../' + page + '/#' + id);
})();
</script>

![](abilities/body.png){ .mod-icon }

*Franky's way: a bare body built part by part. Crafted parts give their techniques, from iron to netherite, all running on cola.*

| | |
|---|---|
| **Size** | 1, a man's |
| **Body** | nothing bare; each part gives its zone's stats and its techniques |
| **Parts** | 14 (2 of them from plans), 3 tiers each, and the [Green Blood Heart](cyborg-parts.md#green-blood-heart) (from a plan, no tier) |
| **Accessories** | 8, and 3 modules (workbench, storage, furnace); no tier |
| **Techniques** | 29 from the parts, 5 from the accessories and modules; none bought in the tree |
| **Fighting style** | a **Sniper** cyborg's shots deal +25 % ([below](#sniper)) |
| **Since** | 0.5.0: the Cyborg is the base mod's race, rebuilt by this mod |

The Cyborg is the base mod's race (its NPCs, its cola and its weakness to magnets stay). Since 0.5.0 a cyborg starts **bare**: the base mod's Cyborg Passive Bonuses and its cyborg techniques are gone, and everything comes from the parts the player crafts and fits.

!!! abstract "In short"
    - A cyborg starts **bare**: the parts you craft and fit give the armour, the strength and the techniques.
    - The **[Body](#body)** technique opens the screen where you fit them. Some slots open later, with Doriki: the left arm at 5,000.
    - A part goes from **iron** to **diamond** (4 diamonds) to **netherite** (1 ingot): stronger, with less cola and shorter cooldowns. See [Tiers](#tiers).
    - Most techniques burn **[cola](#cola)**.
    - The parts stay in the body at death.

| To know more about... | Read |
|---|---|
| each part, its stats and its techniques | [Cyborg parts](cyborg-parts.md) |
| a second Devil Fruit | [Green Blood Heart](cyborg-parts.md#green-blood-heart) |
| the accessories, the workbench, storage and furnace modules | [Accessories and modules](cyborg-accessories.md) |
| the recipes, and where the plans are found | [Crafting a cyborg's parts](cyborg-crafting.md) |

<!-- models:0 -->
<div class="mob-gallery" markdown>

<figure markdown>
![A cyborg on Steve's skin with a full set of iron parts](models/cyborg-full-iron.png)
<figcaption>Iron parts</figcaption>
</figure>

<figure markdown>
![A cyborg on Steve's skin with a full set of diamond parts](models/cyborg-full-diamond.png)
<figcaption>Diamond parts</figcaption>
</figure>

<figure markdown>
![A cyborg on Steve's skin with a full set of netherite parts](models/cyborg-full-netherite.png)
<figcaption>Netherite parts</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. A full set at each tier (Fire Jaw, Striking Arms and Armed Arm, Armored Chest, Cannon Shoulders, Tank Legs, five accessories), Franky Tank, and the bare body.

<div class="model-viewer" data-models="../models/" data-ids="cyborgs"></div>

<!-- /models:0 -->

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Cyborg beside a villager, in game](ingame/body-cyborg.webp){ loading=lazy }
      <figcaption>Cyborg</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Cyborg race](ingame/book-cyborg.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Cyborg](ingame/sheet-cyborg.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## The body { #body }

![](abilities/body.png){ .ability-icon } *Body, every cyborg*

Every cyborg has the **Body** technique: it opens the body screen, where parts are fitted and taken off. It cannot be opened within **5 s** of being hit ("You can't open your body right after being hit"). Cooldown 1 s.

| Slot | Opens at (Doriki) |
|---|---|
| Head | from the start |
| Right arm | from the start |
| Chest | from the start |
| Shoulders | from the start |
| Legs | from the start |
| Accessory 1 | from the start |
| Accessory 2 | 2,000 |
| Accessory 3 | 4,000 |
| **Left arm** | 5,000 |
| Accessory 4 | 6,000 |
| Accessory 5 | 8,000 |

The Doriki needed is a share of the server's Doriki limit (10,000 by default): a fifth for each accessory past the first, half for the left arm. A closed slot is greyed with "Opens at N Doriki"; nothing goes in. A part already in a slot whose Doriki falls back stays there but does nothing (no stats, no techniques, not drawn).

- Each slot takes only a part of its zone, and **never the same part twice**: no two identical accessories, no same part on both arms. Shift-click sends a part to the first free slot that takes it. A [Green Blood Heart](cyborg-parts.md#green-blood-heart) that holds a fruit cannot be taken out.
- **Kept over death**: the parts stay in the body. The hotbar slot of each part's technique is remembered.
- A player who **stops being a cyborg** gets every part back in the inventory (at the feet if it is full), and loses the Green Blood Heart's fruit.
- The parts are drawn on the body, tinted by tier (steel grey, diamond blue, netherite black); the jaws, forearms and legs that imitate the body are in the skin's own colour, as Franky's. In first person the arm shows the part fitted on that side, and the Black Leg leg its leg part.
- **Armament Haki over an arm part** (*since 1.1.0, on Minecraft 1.21.1*): the base mod's Haki aura on the arms is drawn over the cyborg arm part again, in the part's own shape, in first and third person (before, the part hid it). Which arm wears it is the base mod's rule: the main arm for an arm aura (and for a limb aura, unless the user is a Black Leg, whose aura goes on the leg), both arms for a whole-body aura. Without an arm part, or without an aura, nothing changes.

## Tiers { #tiers }

| Tier | Damage | Cola | Cooldown | Reach and radius | Durations |
|---|---|---|---|---|---|
| Iron | x1.0 | x0.8 | x0.8 | x1.15 | x1 |
| Diamond | x1.3 | x0.55 | x0.65 | x1.3 | x1.35 |
| Netherite | x1.6 | x0.35 | x0.5 | x1.45 | x1.7 |

The tables of [the parts](cyborg-parts.md) already apply them. A part goes up a tier at a crafting table, shapeless: **iron part + 4 diamonds = diamond part**, **diamond part + 1 netherite ingot = netherite part**; the part keeps its name and the rest of its data. Cast times, pushes and speeds stay the same at every tier. Accessories, modules and the Green Blood Heart have no tier.

Each part is **one item**, its tier written on the stack: "Iron Fire Jaw", "Diamond Fire Jaw" and "Netherite Fire Jaw" are the same item at three tiers, with their own name, icon and rarity (iron common, diamond uncommon, netherite rare). A part made at the crafting table, or given by a command or a loot table without a tier, is iron. A **netherite part** neither burns in fire nor in lava when it lies on the ground. Parts from before 1.0.0 (one item a tier) turn into the new item as they load, tier kept.

## Cola { #cola }

- The base mod's cola gauge and drinks stay. **Cola Fuel** (the base mod's) is given to every cyborg.
- **Max cola**: the base mod's, plus the Super Fridge (+150 / +250 / +400) and the Cola Tank (+150), never past the base mod's cap of 1,000.

### Super Vega Cola { #super-vega-cola }

![](items/super-vega-cola.png){ .fruit-icon } Drunk by a cyborg, it fills the cola and gives **Super Vega** for 60 s: bare-hand blows deal +4 more, growing with the body's size. Under it, the Vegapunk Arms' Super Strong Dexter can be used. A non-cyborg gets nothing. The empty bottle comes back. Stacks to 16.

## Sniper cyborgs { #sniper }

A cyborg whose fighting style is **Sniper** deals **+25 %** with the five shots built into the body: **Weapons Left** (hit and burst), **Coup de Vent**, **Franky Radical Beam**, **Franky Rocket Launcher** and **Franky Cannon** (hit and burst). The other techniques do not change. The Body technique's page in the character creator book shows this bonus.

## Cyborg NPCs { #npcs }

The base mod's cyborg NPCs wear parts by their strength, drawn once when they appear: a grunt 1 or 2 iron parts, a captain 3 (a third of them diamond), a notorious pirate 4 (10 % netherite, 50 % diamond). Their parts follow the same Doriki slots, never a plan part (so never the Green Blood Heart), a module or the same part twice. They use the parts' techniques that NPCs can use, and pay no cola. Among them:

- **Coup de Boo** is their way out: down to half their health or less, with a foe within the blast (4 blocks), they charge 1 s, turn their back to the foe and let go, blowing it back.
- **Franky Skywalk** climbs to a foe at least 3 blocks above and within 8 blocks across: each jump leaves a plank under them.
- **Franky Airbag** and **Hoshi Shield** are raised while the foe is within 3 and 4 blocks.

## Cyborgs from before 0.5.0 { #takeover }

- The base mod's cyborg techniques (Strong Right, Fresh Fire, Coup de Vent, Coup de Boo, Radical Beam, Cola Overdrive, Southland Suplex) leave the tree: whoever bought them gets the points back, and the same techniques now come from the parts. One given by a command is kept.
- The base mod's Cyborg Passive Bonuses is taken away; a bare body gives nothing. Craft your first parts and fit them with Body.

## In the character creator { #creator }

The Cyborg page shows Strong Right, Fresh Fire, Coup de Vent, Coup de Boo, Radical Beam, Cola Overdrive and Weapons Left, then Body, with the Sniper's +25 % on its shots.
