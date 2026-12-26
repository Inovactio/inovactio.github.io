---
title: Logia bodies
description: A Logia's body that opens where a blow goes through, shows fire, smoke or ice inside, and closes. LogiaBodyAbility, DodgeMatters, LogiaDodge.
classes: [LogiaBodyAbility, LogiaDodge, DodgeMatters, DodgeMatter, LogiaPasses]
---

# Logia bodies

!!! note "Since 7.4.0, on 1.21.1 only"

When a blow goes through a Logia, its body opens where the blow passes, shows its element, and closes. It is only a drawing: who is hurt, Haki and seastone stay Mine Mine no Mi's rules.

| The blow | What is seen |
|---|---|
| a fist, an arrow, a shot | a hole, for half a second |
| a blade | a cut |
| a technique worth a quarter of the body's health | the whole body flies apart and comes back |
| a fall, a cactus | no opening: the fruit's particles |

## A Logia of yours

Extend `LogiaBodyAbility`, and say what the body is made of:

<!-- code: FireBodyAbility#main title="FireBodyAbility.java" -->

Then, on the client, what that matter looks like:

<!-- code: FireBodyClient#matter title="FireBodyClient.java" -->

The family says how the body opens and closes:

| Family | What is seen | For |
|---|---|---|
| `BURNS` | flames that climb | fire, lightning, light, magma |
| `FLOWS` | curls carried away | smoke, gas, snow |
| `GRAINS` | lumps that run down | sand, ash |
| `CRYSTALS`, `SPLINTERS` | breaks at once, grows back in steps | ice, wood |
| `DRIPS` | thick drops | syrup, slime |
| `SWALLOWS` | a pit, nothing on the other side | mud |
| `SHEETS` | sheets that flutter down | paper |

Two colours at least, from the darkest to the brightest.

- `matter(entity)` can answer another matter, for an awakened body.
- `.withChip((motion, size, random) -> particle)` adds five particles that fly off with the blow.
- `.withEdge((frame, opening, detail) -> …)` draws the edge yourself. The library still opens the body.

**You cannot extend it?** `LogiaDodge.declare(MyLogiaAbility.class, id)`, in your mod's constructor, does it for any `LogiaInvulnerabilityAbility`. Name each class: a class that extends it is not counted. The Logias of Mine Mine no Mi are already done.

## Arrows go on { #an-arrow-goes-on-its-way }

An arrow that went through a Logia goes on, and may hit who stands behind. So do tridents and Mine Mine no Mi's spear and chakram. It keeps its speed, its owner and its Haki.

For a body that keeps them, override `arrowsGoOn(entity)` and return `false`: they bounce off, as on anybody else.

## Good to know

- A form drawn by a model that draws a second layer itself, a bark for example, asks for its buffer with `ClientPieces.layer(renderType, true)`. The layer then opens with the body.
- A server turns it all off with `logiaDodge = false`, section `[logiaDodge]` of [`akumalib-server.toml`](../core-concepts/index.md#server-file): particles only, and arrows bounce off.

## See also

- [Logia lands](../ability-base-classes/logia-terrain.md)
- [Bodies: pieces and matter](body-pieces.md)
