---
title: "Bodies: pieces and matter"
description: Draw a body cut in two, an arm or a head apart, a hole through the chest, or cover bare skin with bark, stone or scales. Drawing only.
classes: [BodyPieces, ClientPieces, RecolouredSkins, SkinTones]
---

# Bodies: pieces and matter

| You want | Use |
|---|---|
| a body cut in pieces | [`BodyPieces`](#bodypieces) |
| a hole through a chest | [a window](#a-window-in-the-chest) |
| bark, stone or scales on the skin | [`RecolouredSkins`](#bare-skin) |

Only what is seen changes. The box, the movement and what the body may do are yours to decide.

## In pieces: `BodyPieces` { #bodypieces }

*Since 7.4.0, on 1.21.1 only.* For a power that cuts others from afar, or splits its own user. Everyone sees it, those who come later too.

<!-- code: CutExamples#cut title="server side" -->

| Part of the look | What it is |
|---|---|
| `with(piece, placement)` | moves `UPPER`, `LOWER`, `LEFT_ARM`, `RIGHT_ARM` or `HEAD`: to the right, up, forward, in blocks. `Placement.turned(…)` turns it, in degrees |
| `withCut(height)` | where the body is cut: `0` the neck, `1` the hips. `0.7` by default |
| `of(colour)`, `withSection(texture)` | the flat face of the cut |
| `withGlow(colour)` | it shines |
| `withEase(ticks)` | how long the pieces take to part. `4` by default |

Several looks can be on one body, each under its own id. It always ends: with its time, `clear`, a death, a logout, another dimension.

`isInPieces(body)` and `isApart(body, piece)` answer on both sides.

**A band of the head that spins**, the eyes alone for example, *since 7.5.0*. Its two heights are in pixels, from the chin (0) to the top (8):

```java
// 60 degrees a tick within a second, for two seconds, then still again
BodyPieces.HeadBand eyes = BodyPieces.HeadBand.at(3.0F, 6.0F).speed(20, 60.0F).speed(40, 60.0F).speed(20, 0.0F);
BodyPieces.set(target, id, BodyPieces.Look.of(0xFFB01818).withBand(eyes), 80);
```

What is worn on the head is cut and turns with it.

Bodies shaped as a man have every piece. Others only have their two halves. The armour, the clothes and what the hands hold follow.

### A window in the chest { #a-window-in-the-chest }

Something was taken out of it:

<!-- code: CutExamples#window title="server side" -->

In pixels of a man's model, from the middle of the chest and from the neck down. It must stay in the chest, 8 wide and 12 high, and 4 deep at most, or the game crashes. Bodies not shaped as a man show none. `Integer.MAX_VALUE` lasts until `clear`, a death or another dimension.

## A matter on the bare skin { #bare-skin }

*Since 7.2.0, on 1.21.1 only.* The player's own skin, with bark on the face and the hands. The clothes, the hair, the eyes and the mouth stay. It finds the skin whatever its colour.

<!-- code: BarkSkin#bark title="on the client" -->

`x` and `y` are the pixel on a 64 px skin. Always give the same colour for the same place, never a random one: every player computes it for themselves.

**It spreads**, in steps. The copy is kept by its name, so each step has its own:

<!-- code: BarkSkin#spread -->

On a skin with a mask and gloves, where no bare skin is found, the matter goes to the usual places of the face and the hands.

**Over the clothes too**: `RecolouredSkins.painted(player, "mymod/fur", (pixels, width) -> …)` gives you the whole skin, and takes the one you return. *Since 7.5.0*, you may return a finer one, for slanted scales: its side is `width` times a whole number, 1024 at most.

## See also

- [Another skin on the body and the arm](../animations/first-person-limbs.md#a-skin-on-the-arm-skinswaps): `SkinSwaps`
- [Forms: a body of stone or gold](../core-concepts/morph-gates-and-stats.md#matterbodymorphinfo)
