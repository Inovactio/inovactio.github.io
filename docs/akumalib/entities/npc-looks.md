---
title: "NPCs: looks, clothes, names"
description: Give each NPC its own face, hair and clothes without drawing dozens of skins, dress it in armour and capes, and name it.
classes: [LookSet, Look, AkumaLooks, AkumaNpcKinds, NpcArmour, NpcBack, NpcCurios, OutfitPiece, OutfitItem, Outfits, OutfitModels, NpcNames, NpcStrength]
---

# NPCs: looks, clothes, names

For an NPC that you have already: [Your first NPC](first-npc.md) writes one from start to end.

| You want | Use |
|---|---|
| a different face for each guard | [`LookSet`](#declaring-a-set) |
| armour, a cape, a cigar | [`NpcBack`, `NpcCurios`](#clothes) |
| clothes of your own, that can be dyed | [`OutfitItem`](#outfits) |
| a name | [`NpcNames`](#names) |
| its Doriki, its health, its Haki | [`NpcStrength`](#strength) |

## A face for each: LookSet { #declaring-a-set }

You say what may be drawn, in layers. Each NPC draws its own.

<!-- code: NpcLooks#set title="NpcLooks.java, in both sides' code" -->

<!-- code: Guard#spawn title="in an NPC that extends OPEntity" -->

Give its [renderer](first-npc.md#4-its-renderer) **no** texture: with `setTexture`, all of them wear the same.

!!! danger "The class must be loaded on the client too"
    Here, call `NpcLooks.GUARD.id()` in your mod's constructor. Otherwise only the server loads it, and the client draws the missing texture.

- The layers are painted in the order you write them.
- `colours` takes a channel, how much each NPC may differ from the colour, the colours, and their weights.
- `colourSets` draws several channels together: a coat, its trim and its belt that match.
- `kind` is a variant of the set, with its own weight.
- In a list, add at the end only: a look is saved as numbers, and a part added in the middle changes the NPCs already in a world.

### Your own layers

`LookSet.part("mymod:outfit/stripes", "cloth")` reads `mymod:textures/look/outfit/stripes_cloth.png`: 128 × 128 pixels, laid out as a player's skin, transparent where it draws nothing. Draw it in greys. **Grey 128 is the colour itself**, darker greys are its shades.

With `LookSet.FIXED` in place of a channel, the picture is laid as it is: `stripes_fixed.png`.

### On a mob that is not an `OPEntity`

Keep the name of the look in a synced value and in its save: `NpcLooks.GUARD.draw(this.getUUID()).texture().toString()`. In its renderer, `ResourceLocation.tryParse(name)` is its texture.

`Look.of(texture)` reads a look back, and `withPart(slot, index)` or `withColour(channel, colour)` gives a changed one.

### Women among the pirates and marines { #women-among-the-base-mods-npcs }

AkumaLib makes one in five of Mine Mine no Mi's pirates, marines, bandits and revolutionaries a woman. For another share, `data/mymod/npc_kinds/<name>.json`:

```json
{ "factions": ["mineminenomi:pirate"], "women": 50 }
```

`AkumaNpcKinds.isWoman(npc)` tells, `setWoman(npc, true)` decides. This is for the fighters of Mine Mine no Mi only: for an NPC of yours, use the `kind` of its set.

## Clothes { #clothes }

Put the pieces in its armour slots. AkumaLib corrects Mine Mine no Mi's drawing: a flat jacket or trousers fits any NPC drawn with `OPHumanoidRenderer`.

If your NPC has a renderer of its own, add the layer: `this.addLayer(NpcArmour.layer(this, context))`.

### A cape over the jacket { #a-cape-over-a-jacket }

The cape goes in a Curios slot. Give the slot to your NPC, in `data/mymod/curios/entities/npc_back.json`:

```json
{ "entities": ["mymod:guard"], "slots": ["back"] }
```

<!-- code: NpcExamples#back title="on the server" -->

`NpcCurios` does the same for any slot, on 1.21.1 only. For a cigar, add `"face"` to the `slots` of the file:

<!-- code: CigarExample#main title="1.21.1 only" -->

### Clothes of your own { #outfits }

Clothes with a model, that players can wear and dye:

<!-- code: MyOutfits#main title="MyOutfits.java" -->

The last two values: whether it can be dyed, and whether it hangs over the legs, as a coat does.

| File | What |
|---|---|
| `textures/models/armor/sky_shirt_0.png` | what the dye colours, in light greys. One file for each layer |
| `textures/models/armor/sky_shirt.png` | the fixed details over it, if there are any |
| `models/item/sky_shirt.json` | the model of the item, as for any item |

<!-- code: OutfitClient#main title="your listeners, on the mod's bus, on the client" -->

<!-- code: NpcExamples#outfit title="dress an NPC, on the server" -->

`Outfits.once` keeps an NPC that lost its clothes from being dressed again.

## A name: NpcNames { #names }

<!-- code: NpcExamples#name title="on the server" -->

The kinds are `pirate`, `prisoner`, `marine` and `civilian`. The same random gives the same name.

Add names, or a kind of your own, in `data/mymod/npc_names/<kind>.json`:

```json
{
  "given": ["Rudo", "Garrick"],
  "women": ["Marla", "Rosca"],
  "family": ["Kessel", "Brigante"], "family_chance": 0.6,
  "epithets": ["Sea Wolf", "Iron Jaw"], "epithet_chance": 0.35,
  "d_chance": 0.01
}
```

The names of all the mods add up. A chance that you write replaces AkumaLib's: leave it out for a kind that is not yours.

## Its strength: NpcStrength { #strength }

<!-- code: Guard#strength title="in an NPC that extends OPEntity" -->

Its health is its Doriki divided by 40, never under 20. `draw` answers −1 as long as Mine Mine no Mi has not given the NPC its stats: call it again on the first tick.

## See also

- [NPCs: goals](walking-onto-blocks.md)
- [NPCs with a Devil Fruit](../utilities/npc-fruits.md)
- [An NPC of a race](../utilities/races.md#npcs-of-a-race)
