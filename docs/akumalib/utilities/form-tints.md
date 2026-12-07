# Form tints

A colour laid on a player's Zoan form or morph by a command: the whole form, or some of its parts only, seen by every
player, kept through logouts and deaths until it is cleared. It is drawn the way a successful
[SMILE](smiles.md#the-other-colour-of-a-success)'s colours are, over them.

```
/akumalib tint set <targets> #RRGGBB [opacity] [multiply|overlay] [parts]
/akumalib tint set <targets> #DARK #LIGHT [opacity] [gradient] [parts]
/akumalib tint set <targets> <named colour> [opacity] [mode] [parts]
/akumalib tint clear <targets> [parts]
/akumalib tint show <target>
```

```
/akumalib tint set @a[team=red] #FF66CC 0.6                the whole form, pink, multiplied, 60 %
/akumalib tint set Steve #FF2020 1 overlay head,horns      his head and horns laid over in red
/akumalib tint set Steve #0C0C0E #DCDCDC                   a black form with a light belly (a gradient)
/akumalib tint set Steve light_blue                        a named colour, as a dye (its spots kept)
/akumalib tint set Steve red 0.5 overlay head              a named colour, its opacity and mode replaced
/akumalib tint clear Steve head                            his head back to its colours, the rest kept
/akumalib tint show Steve
```

| Setting | Holds | If left out |
|---|---|---|
| colour | `#RRGGBB` (the `#` may be left out), or a named colour (below) | required |
| opacity | 0 (nothing) to 1 (full) | 1 |
| second colour | the light end of a gradient (the first colour is its dark end) | none |
| mode | `multiply`: the texture times the colour, its shading kept (as a SMILE keeps it); `overlay`: the colour laid over the texture at the opacity; `gradient`: each texel takes a colour between the dark and the light one by its brightness; `dye`: one colour, the darkest texels nearly black in it, the middle ones the colour, the lightest paler | `gradient` with two colours, `dye` for a named colour, else `multiply` |
| parts | a comma list, no spaces: `head`, `horns`, `ears`, `neck`, `body`, `arms`, `legs`, `tail`, `wings` | the whole form |

After the colour, the other settings may come in any order.

**Named colours** (the maintainer's list, 2026-11-28), offered by the command's completion, each a `dye` at its own
opacity (`FormTints.Preset`), tuned on the awakened Leopard, hybrid and whole, so the fur takes the colour and the
spots stay:

| Name | Colour | Opacity |
|---|---|---|
| `white`, `light_gray`, `gray`, `black` | `#FFFFFF`, `#C8C8C8`, `#8A8A8A`, `#3C3C3C` | 0.9 |
| `brown`, `red`, `orange`, `yellow` | `#9A6A3E`, `#E0403A`, `#F7962B`, `#FFD83A` | 0.9 |
| `lime`, `green`, `cyan`, `light_blue` | `#9BE04A`, `#5E9C2E`, `#3FC6C6`, `#7EC8F5` | 0.9 |
| `blue`, `purple`, `magenta`, `pink` | `#4565D8`, `#A050D8`, `#E05CD8`, `#F7A8C8` | 0.9 |
| `momonosuke` (his pink SMILE dragon), `kaido` (azure dragon), `marco` (phoenix flames) | `#FF8CC6`, `#5AA0F0`, `#6FF0FF` | 0.9 |
| `haki` (Armament's black sheen), `gear5` (Nika's white), `lucci` (golden leopard) | `#4A4060`, `#F4F0E8`, `#F0C040` | 0.95, 0.9, 0.9 |

A mode after the name replaces the dye (`red overlay`: the colour laid over), a second colour makes a gradient from it.

**Gradient** (the maintainer's ask, 2026-11-28: a black form with a light belly, from the same texture). Multiplying
can only darken: a light belly under black turns dark grey. A gradient spreads the texture's own brightnesses over
the two colours: its darkest texel takes the dark one, its lightest the light one (the range is the texture's, so a
grey wolf gets the whole gradient too), its shading kept in between. On a form with a SMILE palette, the palette's
fixed layer (eyes, teeth, horns) keeps its colours. **One tint per part**: a `set` on some parts keeps the
tint already on the others; `clear` with no part clears them all. `show` lists each tinted part.

## Who may use it

In `akumalib-server.toml`, section `formTint`:

| Setting | Default | Does |
|---|---|---|
| `formTintPermission` | 2 (operators) | the permission level asked for, 0 to 4: on any player |
| `formTintSelf` | false | true: a player below that level may use it on himself alone |

Below level 2 Minecraft allows no selector (`@s`, `@a`): such a player names himself, `/akumalib tint set Steve #FF66CC`.
The other `/akumalib` commands keep asking for level 2 each (the shared `akumalib` root asks for none, so that
`tint` may be opened).

## Parts

A form's model is made of named parts; each texel of the form's texture belongs to the part whose cubes draw it
(`client/FormTintMasks`, read from the cubes' UVs once per model). A part is given one of the nine names by its own
name (`FormTints.partOf`), else it takes its parent's:

| Part | Model parts whose name holds |
|---|---|
| `horns` | horn, antler, tusk |
| `ears` | ear (`earL`, `left_ear`; not `rear`, `beard`) |
| `neck` | neck, throat |
| `head` | head, skull, jaw, snout, muzzle, nose, mouth, beak, face, eye, teeth, tongue, trunk, whisker, brow, cheek, mane |
| `wings` | wing |
| `tail` | tail |
| `arms` | arm, hand, finger, thumb, shoulder, elbow, wrist; a **front** or **fore** leg (a four-legged form's front legs) |
| `legs` | leg, foot, thigh, knee, shin, hoof, paw, toe, hind |
| `body` | body, torso, chest, belly, waist, hip, pelvis, spine; and every part with no name of its own at the top |

A model part's name is its key among its parent's children, or for a part the model keeps in a field, the field's
name. Minecraft's own model classes give their parts by hand: `HumanoidModel` (head, body, arms, legs, and the
player's sleeves and trousers), `QuadrupedModel` (head, body, front and hind legs), `AgeableListModel` (head and body
parts), `HierarchicalModel` (its root). A texel no cube draws counts as `body`.

`FormTintGameTests.modelPartsAreNamedParts` holds names of the base mod's, Missing's and Awaken's forms: add a case
when a form's part lands in the wrong one.

## What is tinted

- **A full form**, and its arm in first person (`MorphRendererSmileMixin`).
- **A hybrid**: the form's own pieces drawn over the player (`PartialMorphFeaturesLayerSmileMixin`, and
  `MorphsHandlerSmileMixin` for its arm in first person). The player's own skin under it is not. A hybrid arm an
  addon lays in first person (a `HandGraft`) is drawn in the same texture: `HandGrafts` swaps the form's texture in
  the buffers it hands the graft.
- **A form that is the player's own body** drawn by the player's renderer ([#651](../size/body.md): Deka, Awaken's
  Titan and Human...): the skin he is drawn in (his own, or a race's [skin swap](../animations/first-person-limbs.md#a-skin-on-the-arm-skinswaps)) in that form,
  his arm in first person too (`SkinSwaps.of`), read from the graphics card when it is a downloaded skin.
- **A form drawn by a renderer of its own**, or pieces of a form an addon draws itself (a dragon, a snake's body, a
  first-person gesture), asks for its texture with the model(s) that draw it: `SmileColours.texture(entity, TEXTURE,
  model)`, where the model may be a `List` of models the renderer keeps (a dragon's head, body, legs and tail in one
  texture) or a `ModelPart` baked on its own. With no model (`SmileColours.texture(entity, TEXTURE)`) only a `body`
  tint shows, over the whole texture. Missing's Seiryu dragon, King Cobra, Anaconda, Caterpillar and first-person
  pieces pass theirs (Missing PR linked to AkumaLib #1060).
- A player with no form on keeps his skin: the tint waits, kept, for his next form.

## Saving and syncing

`FormTints` keeps the tint in the player's persisted data (`PlayerPersisted.akumalib_form_tint`, one compound per part:
`colour`, `opacity`, `mode`), which Forge carries to the body a death or the End gives back. It is sent
(`SyncFormTintPacket`, network protocol 24) to the player and to every client that sees him: when it changes, at login,
respawn and change of dimension, and to a player who starts seeing him.

```java
Map<FormTints.Part, FormTints.Layer> tint = FormTints.of(player);       // both sides
FormTints.set(player, new FormTints.Layer(0xFF66CC, 0.6F, FormTints.Mode.OVERLAY), EnumSet.of(FormTints.Part.HEAD));
FormTints.clear(player, EnumSet.allOf(FormTints.Part.class));           // server side, synced
```

## Drawing

The tinted texture is made once per (texture, SMILE hue, tint, model) on the client and kept with the SMILE colours'
textures (`client/SmileColours`, 256 at most), never painted per frame: a successful SMILE's colours first, then each
texel under its part's layer (`FormTints.paint`, `ZoanColours.tint`). Transparent texels and alpha stay as they are.

## What it adds

| Piece | Does |
|---|---|
| `SyncFormTintPacket` | the tint, to the clients that see the player (network protocol 23 → 24) |
| `SkinSwaps.of` | a body form's skin tinted, through the hooks the skin swaps already have |
| `ModelPartAccessor`, `QuadrupedModelAccessor`, `AgeableListModelAccessor` (client) | a model's cubes and named parts, read for the mask |
| the three SMILE colour mixins | now hand the model that draws the texture |
