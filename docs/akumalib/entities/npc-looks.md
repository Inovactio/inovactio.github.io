# Generated NPC skins

Instead of shipping dozens of full skins for one kind of NPC, an addon declares **greyscale layers** and **palettes**; each NPC draws a **look** (a part per slot, a colour per channel) from a seed, and the client puts its skin together the first time it is drawn. Classes: `api.entities.looks.LookSet`, `Look`; the client side is AkumaLib's own (`client.LookTextures`).

## Declaring a set

```java title="MyLooks.java (common code)"
public static final LookSet PRISONER = LookSet.builder(new ResourceLocation("mymod", "prisoner"))
        .weight(24)                                                   // the set's own kind: the men
        .slot("body", AkumaLooks.BODY)
        .slot("face", AkumaLooks.MEN_FACES)
        .slot("iris", AkumaLooks.IRIS)
        .slot("mark", AkumaLooks.MARKS)
        .slot("outfit", LookSet.part("mymod:outfit/stripes", LookSet.FIXED))
        .slot("beard", AkumaLooks.BEARDS)
        .slot("hair", AkumaLooks.MEN_HAIR)
        .colours("skin", 0.04F, AkumaLooks.SKIN_TONES, AkumaLooks.SKIN_WEIGHTS)     // drawn by weight, varies by up to 4 %
        .colours("hair", 0.04F, AkumaLooks.HAIR_COLOURS, AkumaLooks.HAIR_WEIGHTS)
        .colours("iris", 0.0F, AkumaLooks.IRIS_COLOURS, AkumaLooks.IRIS_WEIGHTS)    // exact
        .together("mark", AkumaLooks.AGE, "hair", AkumaLooks.AGE_CHANCE, AkumaLooks.GREY_HAIR, AkumaLooks.WHITE_HAIR)
        .kind("woman", 6, woman -> woman.slot("face", AkumaLooks.WOMAN_FACES).slot("beard").slot("hair", AkumaLooks.WOMAN_HAIR))
        .build();
```

`AkumaLooks` holds AkumaLib's own layers, in Mine Mine no Mi's manner (the face measured on the base mod's NPC skins; ears; hair on the head, never the hat layer, as the base mod's), and their palettes. An addon adds its own parts beside them (its outfit, a haircut of its own).

- **Hair and beards**: `MEN_HAIR` (shaved, short, curly, long, mohawk), `WOMEN_HAIR` (framed - also `WOMAN_HAIR` alone -, braids, bun, ponytail, loose: long hair down the back), `BEARDS` (none, full, short) and `LONG_BEARD`, down the chest, for the old and the wise. What hangs below the head (braids, a ponytail, loose hair, a long beard) is painted on the body; the mouth stays clear.

- **Weights**: `colours(channel, jitter, colours, weights)` draws each colour by its weight (`AkumaLooks`: natural hair about 90 %, One Piece's vivid colours 10 %; dark eyes most common; light skins more common - a people's addon gives its own). Without weights every colour is as likely.
- **Together**: `together(slot, part, channel, chance, colours...)` makes a part and some colours come together - the age mark and grey or white hair, 60 % of the time when only one was drawn.
- The set must be built **on both sides**: keep the field in a class your mod loads at start (its main class, or the entity class itself), not one only server code reaches, or the client cannot read the looks and draws the missing texture.
- Slots are painted in the order they are declared.
- A part `"ns:path"` with channels `skin`, `hair` reads `ns:textures/look/path_skin.png` and `ns:textures/look/path_hair.png`: **128 x 128, on the humanoid skin's layout** (2 texels to a model pixel, as the base mod's NPCs), transparent where it draws nothing. A resource pack may replace any of them.
- The `brows` channel takes the colours given to it, or else the hair's, a shade darker on light natural hair (blond, ginger, auburn, grey).
- A channel with colours recolours a layer's greys by a gradient: **grey 128 is the colour itself**, darker greys its shades (115 = x0.90 on a light colour, x0.82 on a dark one: the base mod's nose), lighter greys go toward white. `LookSet.FIXED` (or a channel with no colours) draws the image as it is: the eyes' white, ink, an outfit in colour.
- **Lists only grow at their end.** A look is saved as its indices: inserting a part in the middle of a list changes the NPCs already in the worlds.

## Outfits in colour sets

Clothes are coloured from **sets that go together**, never from free colours, and each kind of NPC chooses its own outfits, details and sets (the maintainer, 2026-11-11). AkumaLib draws four outfits at the base mod's level of detail - `AkumaLooks.TUNIC`, `COAT`, `VEST`, `WORK_CLOTHES` - on three channels drawn together, `cloth`, `trim` and `gear` (belt, boots, straps), with brass buttons and buckles `fixed`; and `OUTFIT_DETAILS` (none, a print, a strap with an emblem, knee patches) for a slot of their own, drawn at random over the outfit.

```java
.slot("outfit", AkumaLooks.OUTFITS)
.slot("detail", AkumaLooks.OUTFIT_DETAILS)
.colourSets(0.03F, new String[] {"cloth", "trim", "gear"}, AkumaLooks.VILLAGER_CLOTHES)       // each colour varies by 3 %
```

An outfit that must keep sets of its own takes its own channels with `as`, so it never takes another's colours:

```java
.slot("outfit", AkumaLooks.TUNIC, AkumaLooks.COAT.as("coat_cloth", "coat_trim", "coat_gear", LookSet.FIXED))
.colourSets(0.03F, new String[] {"cloth", "trim", "gear"}, AkumaLooks.VILLAGER_CLOTHES)
.colourSets(0.03F, new String[] {"coat_cloth", "coat_trim", "coat_gear"},
        new int[] {0x23305C, 0xF2F0EA, 0x2A2420}, new int[] {0x5A2A2A, 0xD8C49A, 0x2A2420})
```

An addon's own outfit is drawn the same way: grey on its channels (128 = the colour, lower = folds and shades). One that never changes colour (Impel Down's black and white stripes) stays a `LookSet.FIXED` layer in colour.

## Wearing a look

=== "A base mod OPEntity"

    ```java
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        data = super.finalizeSpawn(level, difficulty, reason, data, tag);
        this.setTexture(MyLooks.PRISONER.draw(this.random).texture());   // saved and sent by the base mod
        return data;
    }
    ```

    Register the base mod's `OPHumanoidRenderer.Factory` **without** `setTexture`: a texture fixed at the factory is drawn instead of the entity's own.

=== "A plain mob"

    Keep the look's name in your own synced data and save:

    ```java
    private static final EntityDataAccessor<String> LOOK = SynchedEntityData.defineId(MyMob.class, EntityDataSerializers.STRING);
    // defineSynchedData: this.entityData.define(LOOK, "");
    // finalizeSpawn:     this.entityData.set(LOOK, MyLooks.PRISONER.draw(this.getUUID()).texture().toString());
    // add/readAdditionalSaveData: the same string under a key of yours

    // its renderer
    public ResourceLocation getTextureLocation(MyMob mob) {
        return ResourceLocation.tryParse(mob.getEntityData().get(LOOK));
    }
    ```

A child (`isBaby()`): `look.withChild(true)` lays what the hat layer holds on the head, since a baby model hides its hat layer.

## A look chosen by hand

`set.look()` is the set's first look; `withPart(slot, index)`, `withColour(channel, rgb)` (any colour) and `withChild(...)` change a copy. `Look.of(texture)` reads one back, `null` for a name that is no look.

## Women among the base mod's NPCs

`api.entities.AkumaNpcKinds` (#1093) makes a share of the base mod's generic fighters women: grunts, brutes, snipers, captains, and a notorious NPC without a wanted poster. Bosses, traders, trainers and the tracked notorious NPCs stay as they are. A woman keeps her skin's body and clothes; only her head is painted again (a woman's face, iris and one of `AkumaLooks.WOMEN_HAIR`, the ponytail and the long hair 2 times in 3: `AkumaNpcKinds.HAIR`), its skin tone taken from her skin so it matches her arms, a fishman's blue or green included. A hat on the head's second layer stays, and so does a headwear painted on the head itself (two bandits' goggles and mask, two pirate captains' and a marine captain's headwear) through a mask of its own. A notorious woman takes a woman's name from the `pirate` or `marine` pool ([NPC names](npc-names.md)).

- **The share** is data, one file per faction: `data/<ns>/npc_kinds/<name>.json`, `{"factions": ["mineminenomi:pirate"], "women": 20}` (percent). AkumaLib ships 20 % for the pirates, the marines, the bandits and the revolutionary army. A faction no file names has no women.
- **Only new NPCs** are drawn, once, when they join the world. One read from a world saved before stays a man, so no NPC changes under a player's eyes. The game test server draws nothing by itself.
- **The same woman for every player**: her look is written in the texture name the base mod already saves and sends (`AkumaNpcKinds.WOMAN`, its base skin a part of the look). No packet of AkumaLib's.
- **An addon** reads `isWoman(npc)`, makes one with `setWoman(npc, true)` (before or after the draw: a man gets his own head back), finds the skin under her head with `skin(npc)`, and calls `dress(npc)` again after it chooses her another base skin. Race's women-only races and Kuja crews use them.

A layer may also be a whole texture of another mod: `LookSet.texture("ns:textures/.../skin.png")` lays the image as it is (the woman's base skin). A part on the `LookSet.BASE` channel is a mask: where it is opaque, the first slot's pixels are put back over what was painted since (a headwear kept over the new head).

## Cost

One texture per look, shared by every NPC wearing it: 64 KiB of graphics memory, the copy in memory let go once sent. The client keeps **256 looks** at most (16 MiB), the least recently drawn let go and made again if seen again; a resource reload lets them all go. The layers read stay in memory (64 KiB each). The server only writes the texture name (about fifty characters) and never reads an image.
