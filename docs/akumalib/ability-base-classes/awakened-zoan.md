# Awakened Zoan

The base mod gives an awakened Zoan form a scarf of animated smoke. AkumaLib awakens every Zoan form automatically, and draws that smoke for any addon's forms, with no client wiring.

## Automatic awakened forms

Once a **body's** Zoan fruit is awakened (a player's, or an NPC's; no base command awakens an NPC, an addon's code does) (and the base mod's "Enable Awakenings" server option is on), the forms of that fruit's **Point abilities** become their awakened selves, from every mod: the base mod's, Missing's, InoFruits'. Nothing to write in the addon. `AutoAwakenedForms` does it.

A Point ability is one of the fruit's own abilities whose id ends with `_point` and that is a plain `MorphAbility` (`AutoAwakenedForms.pointForms(fruit)` lists their forms). A form a technique puts on (a passing transformation, an object the user turns into) is never awakened.

- **It is the same form.** No new ability, no new `MorphInfo`, so every check the base mod or an addon makes on the form (`requiresMorph`, `MorphInfo.isActive`, an equipped Point ability) still passes in the awakened form.
- **The smoke** is drawn on it (see [Placing the smoke](#placing-the-smoke)).
- **Its own stats are raised**, by one rule for every fruit, whatever its tier. The raise scales the form's own modifiers, the ones its Point ability puts on with the base mod's `AttributeHelper.MORPH_*` ids (`MorphStats` uses them too):

| Strength, armour, toughness, health | Armour floor | Toughness floor | Regeneration |
|---|---|---|---|
| x1.5 of the form's own (+50 %, same operation; a health percentage stacks a second percentage) | +4 at least | +2 at least | +0.5 |

A **malus** of the form (a negative modifier of its own) is **halved**, never made worse: strength -2 becomes -1, health -20 % becomes -10 %. For armour and toughness the half comes first, then the floor when it is bigger: armour -2 gets +4, +2 in all.

The raise is a set of transient modifiers with ids of its own, checked on the server every 10 ticks: a form change, a reload or the awakening switch is caught by the next check. The body keeps its share of health, as the base mod's forms do.

**The Point's tooltip shows the awakened stats** once the fruit is awakened, and its "Stats" line says "(Awakened)": the same numbers as the raise (`AutoAwakenedForms.showAwakened`), read on the client from the awakened flag the base mod syncs. A raised stat is shown as the form's own modifier and the raise together.

Who is **never** awakened automatically:

- a SMILE eater (their fruit is the SMILE item, not the Zoan);
- a Paramecia or Logia form (Gear Fourth, ...): Zoan, Ancient Zoan and Mythical Zoan fruits only;
- a form no Point ability of the fruit puts on (Missing's Tama Tama egg and yolk, the Bake Danuki's umbrella and brush);
- a body in the form of a continuous `AwakenZoanAbility`: a hand-made awakening always wins. Awaken's awakened human form of the Hito Hito no Mi stays hand-made: the base fruit has no form, so nothing is awakened automatically for it;
- a form an addon skips, for an exception the rules above do not catch:

```java
// common setup
AutoAwakenedForms.skip(MyMorphs.SOME_POINT_FORM);
```

The other way round, a fruit whose animal forms come from another ability than a Point (Missing's Tama Tama chick and rooster, put on by its lives) names them:

```java
// common setup
AutoAwakenedForms.awakenAsPoints(MyItems.TAMA_TAMA_NO_MI, MyMorphs.CHICK, MyMorphs.ROOSTER);
```

The entity reach is not raised on every form. A form that strikes with something the awakening lengthens (the giraffe's neck) asks for it: its own entity reach bonus is raised x1.5 with the other stats, and the Point's tooltip shows it.

```java
// common setup
AutoAwakenedForms.raiseReach(MyMorphs.HYBRID, MyMorphs.WHOLE);
```

*Since 7.4.0, on 1.21.1 only.* A form whose own figures are already the awakened ones (Rework's Monster Point, which only an awakened fruit has) keeps them: it is awakened, smoke included, with no raise on the body nor in the tooltip. `skip` would take the smoke away too.

```java
// common setup
AutoAwakenedForms.keepStats(MyMorphs.GIANT);
```

`AutoAwakenedForms.autoForm(entity)` gives the form a body is in when it is auto-awakened, null otherwise, on both sides (the base mod already syncs the awakened flag to every player who sees the body).

### A renderer that draws no layers

A form whose renderer overrides `render` and never calls its layers (Missing's Anaconda, King Cobra and Seiryu dragon) draws the smoke itself, where it draws the body's model, in the same pose:

```java
// in render(), after the model: the head part for the anchor and the automatic size, or null for the pose's origin
AwakenZoanSmokeLayer.drawHere(stack, buffer, packedLight, entity, null);
```

It draws nothing when the body is not in an awakened form, and reads the form's `AwakenSmoke` placement as the layer does.

### A part the awakening changes

A form whose awakened self has one exaggerated trait (Missing's rhinoceros beetle and its oversized horn) carries two parts in its own layer, and shows one or the other:

```java
// in the model's setupAnim, for every body: the model is shared
AwakenedParts.swap(entity, this.horn, this.greatHorn);
```

`greatHorn` is drawn in place of `horn` while `autoForm(entity)` is not null. Only a look: the box, the eyes and the reach stay the form's own, so a longer reach is the technique's, read from the awakened fruit and tested there.

## `AwakenZoanAbility`

For a hand-made awakened form (its own model, size or kit), extend `AwakenZoanAbility` instead of the base mod's `MorphAbility`. It is a `MorphAbility` in every other respect.

```java
public class MyAwakenedPointAbility extends AwakenZoanAbility {

    public MyAwakenedPointAbility(AbilityCore<MyAwakenedPointAbility> core) {
        super(core);
    }

    @Override
    public MorphInfo getTransformation() {
        return MyMorphs.AWAKENED_POINT.get();
    }
}
```

!!! info "The smoke appears on its own"
    The library attaches its smoke layer to every living entity renderer, every player skin and every `MorphRenderer` (`MorphRendererAutoSmokeMixin`, once per renderer). While an equipped `AwakenZoanAbility` is **continuous**, the smoke is drawn around the entity; otherwise it is drawn when the player's form is auto-awakened.

## Placing the smoke

One table, `AwakenSmoke`, says where each form wears the smoke and in what colour. It holds the base mod's Zoan forms, with the values Awaken Awaken no Mi tuned on the same models; an addon adds its own:

```java
// any time before the form is drawn, both sides is fine
AwakenSmoke.place(MyMorphs.WOLF_WALK, AwakenSmoke.Placement.head(-0.07F, 0.0F, 0.6F));
AwakenSmoke.color(MyMorphs.WOLF_WALK, 0xE8E8F0);
```

| `Placement` | Effect |
|---|---|
| `head(y, z, scale)` | moves the smoke to the pivot of the model's head first, then the offsets and the scale |
| `origin(y, z, scale)` | the offsets and the scale from the model's origin |

The steps are applied in this order: head anchor, the layer's own scale (1.3), Z offset, Y offset (both in blocks), your scale.

A form with no entry is placed automatically when it is auto-awakened: a whole form from its head's pivot, the collar as wide as the head (`autoWidth`) and the ribbons only as long as there is room under the neck, ending no lower than about half way to the feet (`autoSize`); a hybrid at the player's neck. A form with an entry gets no automatic sizing.

The automatic placement reads the head's own pivot, as if the head were a root part. A model whose `getHead()` is an empty root, a head hidden under a carapace or a frill, or a skull at the end of a neck chain needs an entry: Missing's `MissingSmoke` holds its own, tuned in game.

The colour is `0xRRGGBB`. It multiplies the white frames like any entity tint, so the world's light still falls on the smoke. Without one it is `AwakenSmoke.DEFAULT_COLOR` (`0x050505`), the near-black of the base mod's awakened Zoans.

A pose that lowers the body under a smoke placed from the origin (a guard folding a hybrid into a block) can take the smoke down with it. `AwakenSmoke.drop` gives, per body and per frame, how many model pixels it sinks, before any scale. Register it on the client, since it reads the pose:

```java
AwakenSmoke.drop(MyMorphs.WOLF_HEAVY, (entity, partialTick) -> 8.0F * MyPoses.folded(entity, partialTick));
```

### The old markers

The `IAwakenZoanSmokeLayer*` interfaces on a `MorphInfo` are still read, for the addons already published; a table entry wins over them. `HeadAnchor`, `YOffset`, `ZOffset` and `ScaleSize` make a `Placement`, `Color` a colour. `IAwakenZoanSmokeLayerYRotate` is deprecated (no form uses it). Write new forms with the table: it also works for forms you cannot subclass.

!!! tip "Anchor quadrupeds on the head"
    A four-legged model's neck is low and far ahead of the player origin, so placing the smoke with offsets alone means large numbers computed by hand, which break the moment the model moves its head. With a head anchor, the offsets become small corrections around the neck.

!!! warning "The head anchor follows position, not rotation"
    Only the pivot's height and depth are followed, never its sideways position, and the head's rotation is not applied: the smoke stays on the body's midline and does not turn with where the player looks. A model that is not a `HeadedModel` ignores the anchor.

!!! warning "Not on a partial morph that moves the head in `postRenderCallback`"
    A partial morph renders through the player model. If its `postRenderCallback` moves that model's head, the move comes too late for the smoke: the anchor still reads the player's own pivot, and the scarf lands where the head would have been. On Mine Mine no Mi's Mammoth Heavy Point, that is the animal's rear. Place such a form with `Placement.origin`, measured against where the callback puts the head. A partial morph that leaves the head alone needs no entry at all: the player's neck is already its neck.

## `AwakenZoanMorphRenderer`

A morph renderer with armour layers, for a hand-made awakened form whose armour models the addon keeps itself (every addon keeps its morph armours in a registry of its own shape, so the library does not look them up). The smoke comes from the base `MorphRenderer` like any form's.

```java
new AwakenZoanMorphRenderer<>(ctx, morphInfo, model, innerArmor, outerArmor);   // null, null: no armour
```
