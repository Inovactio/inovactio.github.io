---
title: Form tints
description: Colour a player's form with a command or by code - all of it, or its head, horns or wings only - in a flat tint, a gradient or a dye.
classes: [FormTints]
---

# Form tints

A command colours a player's form, whole or by parts. Everybody sees it, and it stays until it is cleared.

```text
/akumalib tint set Steve light_blue                       a named colour
/akumalib tint set Steve #FF66CC 0.6                      pink, at 60 %
/akumalib tint set Steve #0C0C0E #DCDCDC                  black, with a light belly
/akumalib tint set Steve #FF2020 1 overlay head,horns     the head and the horns only
/akumalib tint clear Steve head
/akumalib tint show Steve
```

After the colour, the rest comes in any order.

| Setting | What it is | Left out |
|---|---|---|
| colour | `#RRGGBB`, or a name: the sixteen dyes, `momonosuke`, `kaido`, `marco`, `haki`, `gear5`, `lucci` | needed |
| a second colour | makes a gradient: the first for the dark places, this one for the light ones | none |
| opacity | from 0 to 1 | `1`, or the name's own |
| mode | see below | `multiply`, `gradient` with two colours, `dye` with a name |
| parts | `head`, `horns`, `ears`, `neck`, `body`, `arms`, `legs`, `tail`, `wings`, with commas and no space | the whole form |

| Mode | What it does |
|---|---|
| `multiply` | the texture times the colour: it can only get darker |
| `overlay` | the colour laid over the texture |
| `gradient` | dark places take the first colour, light ones the second |
| `dye` | one colour, darker and paler as the texture is: spots stay |

Each part keeps one tint: a new one on the head leaves the rest alone. The tint waits when the player is in no form.

## By code

<!-- code: TintExamples#tint title="server side" -->

`FormTints.of(player)` gives the tint of each part, on both sides.

## Who may use it

In [`akumalib-server.toml`](../core-concepts/index.md#server-file), section `[formTint]`:

| Setting | Default | What it does |
|---|---|---|
| `formTintPermission` | `2` | the operator level asked for, from 0 to 4 |
| `formTintSelf` | `false` | `true`: any player may colour themselves, by their own name |

## Name the parts of your model { #parts }

A part of a model is found by its name: `left_horn` is a horn, `jaw` is the head, `front_leg` an arm, `hoof` a leg. A part with another name goes with the part that holds it, and with the body at the top. So name the parts of your model in English.

!!! warning "A form with a renderer of its own"
    It must ask for its texture and give its model: `SmileColours.texture(entity, TEXTURE, model)`. Without the model, only a tint of the body shows.

## See also

- [SMILEs](smiles.md#the-other-colour-of-a-success): the colours of a success
- [Forms: stats and locks](../core-concepts/morph-gates-and-stats.md)
