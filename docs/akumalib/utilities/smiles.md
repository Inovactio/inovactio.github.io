---
title: SMILEs
description: Make artificial Zoan fruits from a Zoan user, declare the form a failed one gives, and choose the colours of the ones that work.
classes: [Smiles, SmileData, SmileForms, SmileForm, SmileColours, ZoanColours]
---

# SMILEs

A SMILE copies a Zoan. It works, and gives the whole kit in another colour, or it fails, and locks its eater in a strange form. AkumaLib has the item and the rules. Your addon makes them, and says what a failure gives.

## Make one

<!-- code: SmileExamples#make title="server side" -->

The outcome is drawn when the SMILE is made. The better the Zoan, the lower the odds:

| Zoan's tier | Works | Setting, in [`akumalib-server.toml`](../core-concepts/index.md#server-file) |
|---|---|---|
| 1 | 50 % | `smileSuccessChanceTier1` |
| 2 | 35 % | `smileSuccessChanceTier2` |
| 3 | 15 % | `smileSuccessChanceTier3` |

The outcome stays on the server: a player only learns it by eating. The item says which Zoan it copies, once identified with `Smiles.identify(stack)`. A SMILE from the creative tab, or from another world, is blank: nobody can eat it.

| What happened | The eater |
|---|---|
| it worked | has the Zoan, its kit and its awakening, in another colour |
| it failed, and the Zoan has failure forms | keeps one for good, with two techniques |
| it failed, and it has none | gets nothing |

In every case they cannot swim any more, and die of a second fruit. SMILEs do not count in the rule of one fruit per world: ten copies may live beside the real one.

`Smiles.of(player)` reads what a player ate, on both sides. `Smiles.give(entity, data)` gives one by code, to an NPC for example.

## The form of a failure { #declaring-failure-forms }

For your Zoans, or those of Mine Mine no Mi. Several forms may be declared for one Zoan.

<!-- code: SmileExamples#failure title="once, in your mod's constructor" -->

- The form is any [`DataMorphInfo`](../core-concepts/morph-gates-and-stats.md#datamorphinfo). Give it a name with `new DataMorphInfo("morph.mymod.bison_horns")`, since no ability puts it on.
- Two techniques, made for this form and not taken from the Zoan's kit, of the category `DEVIL_FRUITS`.
- Make this form for the SMILE alone. AkumaLib takes it off everybody who has no such SMILE, even when an ability has put it on.
- Never change the id of the form later: SMILEs already in a world remember it.

`SmileForms.current(entity)` gives the form a body is locked in.

## The other colour of a success { #the-other-colour-of-a-success }

There is nothing to do: the texture of the form is turned to another hue. For a better result, split it in layers, one for each part that must keep its own colour:

```json title="assets/mymod/textures/zoan_colours/bison_walk.json"
{
  "texture": "mineminenomi:textures/models/morphs/bison_walk.png",
  "fixed": "mymod:textures/zoan_colours/bison_walk/fixed.png",
  "channels": {
    "fur": { "layer": "mymod:textures/zoan_colours/bison_walk/fur.png", "colour": "#6f5228" }
  }
}
```

`fixed` holds what never changes: eyes, teeth, horns. Each other layer is in greys, and `colour` is its usual colour. In its usual colours the result must be the texture you started from. In a game test, `ZoanColours.check(id).same()` tells: `id` is the JSON file, `mymod:textures/zoan_colours/bison_walk.json`. The script `tools/zoan_channels.py` of AkumaLib's repository makes the layers from a texture.

!!! warning "A form with a renderer of its own"
    A dragon or a snake drawn in several pieces must ask for its texture: `SmileColours.texture(entity, TEXTURE, model)`, on the client. Otherwise a success, or a [tint](form-tints.md), keeps the usual colours.

## Test it

```text
/akumalib smile give <targets> <zoan> success
/akumalib smile give <targets> <zoan> failure <form>
/akumalib smile info        what the SMILE in your hand will do
```

## See also

- [Second fruit](replaced-fruits.md#secondfruits): a SMILE may be one
- [NPCs with a Devil Fruit](npc-fruits.md): pirates born with a failed SMILE
- [Form tints](form-tints.md)
