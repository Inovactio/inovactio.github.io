# Clothes worn by NPCs

A humanoid NPC wears armour and clothes as a player does: on the player's inner and outer armour models. Class: `api.renderers.NpcArmour`: `leaveAlone` may be called from common code (a dedicated server loads the class); `layer` is client only.

## What AkumaLib does by itself

Mine Mine no Mi's `OPHumanoidRenderer` draws an NPC's armour on the NPC's own body model. A 2D piece (every cloth piece of the base mod: uniforms, jackets, trousers, boots, flat hats and glasses) then lies flat on the skin and is read with half its texture: it vanishes or shows bits. Pieces with a model of their own (hats, masks, capes, Pearl's and Wootz's armour) were drawn right.

AkumaLib replaces that layer, at the same place, on **every entity type whose renderer is an `OPHumanoidRenderer`**, the base mod's and every addon's. An NPC registered with `OPHumanoidRenderer.Factory` has nothing to do: put the pieces in its armour slots.

- The size of the NPC (its `SIZE`, the factory's scale) grows its clothes with it.
- 3D pieces and dye layers are drawn as before.
- Client switch: `fixNpcArmour` in `akumalib-client.toml`, `[baseModFixes]`; off, the base mod's layer draws.

## A cape over a jacket

An NPC has one chest slot. A captain's cape (or the fluffy cape) over a uniform goes in **Curios's back slot** (#954). Curios must be installed; without it there is no back slot and the cape can only replace the jacket.

1. Give your NPC types the back slot with a Curios entities file in your mod, `data/<modid>/curios/entities/npc_back.json`
   (the slot `back` is the base mod's; an entity tag is written `#<modid>:<tag>`):

    ```json
    { "entities": ["impeldown:head_jailer"], "slots": ["back"] }
    ```

2. Dress the NPC on the server: the jacket in its chest slot, the cape with `NpcBack`:

    ```java
    npc.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ModArmors.VICE_ADMIRAL_CHEST.get()));
    NpcBack.wear(npc, new ItemStack(ModArmors.MARINE_CAPTAIN_CAPE.get()));   // false: no back slot (no Curios, or not in the tag)
    ```

The piece is saved with the NPC, and drawn over the jacket by every renderer of the base mod's kind (AkumaLib adds Curios's layer to them; Curios draws on players only). `NpcBack.worn(npc)` reads it back. Class: `api.entities.NpcBack` (both sides).

## Any other Curios slot: a cigar at the mouth

`NpcCurios` does the same for any slot (#983). The base mod's `cigar`, `cigarette` and `smoking_pipe` are in the Curios `face` tag: in that slot they leave the hat in its place. The base mod gives `face` to players and armour stands only, so give it to your NPC types, `data/<modid>/curios/entities/npc_face.json` (one file may list both slots):

```json
{ "entities": ["cruise:sailor"], "slots": ["face"] }
```

```java
NpcCurios.wear(npc, "face", new ItemStack(ModItems.CIGAR.get()));   // server side; false: no such slot (no Curios, or not in the file)
ItemStack smoke = NpcCurios.worn(npc, "face");                       // empty stack if none
```

An empty stack takes the piece off. Class: `api.entities.NpcCurios` (both sides); `NpcBack` is its `back` slot.

## An NPC with a renderer of its own

Add the same layer:

```java
public MyNpcRenderer(EntityRendererProvider.Context context) {
    super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5F);
    this.addLayer(NpcArmour.layer(this, context));
}
```

## A renderer that draws its armour another way

- An `OPHumanoidRenderer` that holds an armour layer of its own beside the base mod's (added by a subclass or in `AddLayers`) is left as it is, and named in the log.
- To keep the base mod's layer on a type, call `NpcArmour.leaveAlone(MyEntities.MY_NPC.get())` from your mod's constructor or client setup.

## With generated skins

A [generated skin](npc-looks.md) paints the outfit on the skin's own layers (jacket at 0.25, hair on the hat layer at 0.5). Worn pieces sit above: the inner armour at 0.5 (trousers), the outer at 1.0 (top, boots, head). A worn top covers a painted outfit; hair stays under a worn hat (since #956 the band of `wizard_hat` no longer sinks into it).

## Outfit pieces of your own (dyeable 3D clothes)

An addon's clothes for its NPCs and players: worn 3D pieces, cloth (no armour, never wear out), dyed layer by layer like the base mod's clothes (its `IMultiChannelColorItem`, its `multi_channel_dye` recipe and dye screen). Classes: `api.outfits.OutfitPiece`, `OutfitItem`, `Outfits` (both sides), `api.renderers.OutfitModels` (client).

1. Describe each piece and register it under its name:

    ```java
    OutfitPiece shirt = new OutfitPiece("skypiean_shirt", ArmorItem.Type.CHESTPLATE, new int[] {0xEDE3C8}, true, false);
    RegistryObject<OutfitItem> SHIRT = ITEMS.register(shirt.name(), () -> new OutfitItem(MyMod.MODID, shirt));
    ```

    `defaults` gives one colour per dye layer. `dyeable` false: a uniform; a player cannot dye it, its NPC still shows the colours it was given. `tails` true: a chest piece whose boxes hang on the legs (coat, apron, robe).

2. Textures, 128 x 64 UV space at any resolution (4 texels per pixel is the house rule): `assets/<modid>/textures/models/armor/<name>_<layer>.png`, light greys the dye multiplies, and `<name>.png`, the fixed details drawn untinted on top (optional). Pieces modelled together may share one sheet (*since 7.3.0*): give `OutfitPiece` a sixth argument, the texture name (`new OutfitPiece("mymod_guard_boots", ArmorItem.Type.BOOTS, new int[0], false, false, "mymod_guard_outfit")` is drawn from `mymod_guard_outfit.png`).

3. The model: a `LayerDefinition` per piece on the humanoid armour parts (`head`, `hat`, `body`, `right_arm`, `left_arm`, `right_leg`, `left_leg`), registered from a client mod-bus listener:

    ```java
    OutfitModels.registerLayers(event, MyMod.MODID, Map.of("skypiean_shirt", MyOutfitLayers::createShirt));   // RegisterLayerDefinitions
    OutfitModels.registerColours(event, myOutfitItems);                                                     // RegisterColorHandlersEvent.Item
    ```

    The icon's tint index i takes dye layer i; a higher index (a fixed-detail layer) stays as drawn.

4. Dress an NPC, server side:

    ```java
    if (Outfits.once(npc, MyMod.MODID + ":dressed")) {                       // once: a stripped NPC is not dressed again
        int colour = Outfits.shifted(0xF2A7B8, npc.getRandom(), 0.035F, 0.12F); // a colour set, turned a little
        Outfits.wear(npc, SHIRT.get(), colour);                                // its empty slot only, never drops
    }
    ```

The same pieces are drawn on an NPC (by the layer above) and on a player.
