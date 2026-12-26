# A body in pieces

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`BodyPieces` draws a living body in pieces, **not wounded**: cut in two at the waist, its arms or its head apart. For a
power that cuts others from afar, or one that splits its own user. Set on the server; the body and everyone who sees it
are told, those who come later too.

```java
// the lower half slid half a block to the right for 2 s, closed by a blue section
BodyPieces.Look legs = BodyPieces.Look.of(0xFF5FC8FF)
        .with(BodyPieces.Piece.LOWER, BodyPieces.Placement.at(0.5F, 0.0F, 0.0F));
BodyPieces.set(target, id("cut_legs"), legs, 40);

BodyPieces.clear(target, id("cut_legs")); // earlier
```

**Drawing only**: the box, the movement and what the body may still do are the caller's.

## A look

| | |
|---|---|
| `Piece` | `UPPER`, `LOWER`, `LEFT_ARM`, `RIGHT_ARM`, `HEAD`; an arm or the head is placed from the upper half that carries it |
| `Placement` | right, up and forward from the piece's normal place, in blocks for a man (a bigger body moves its pieces further), then a turn around the cut or the joint |
| `withCut` | where the halves part: 0 the neck, 1 the hips (default 0.7) |
| `of(colour)`, `withSection` | the flat face that closes the cut: a colour, or a texture it tints |
| `withGlow(colour)` | the flat face shines by itself, day and night, edged with that light |
| `withEase` | ticks the pieces take to part, and to join again (default 4) |

## A window in the chest

```java
// something was taken out of its chest: 4 x 4 pixels, a little to its left, 3 deep, blue inside, edged with light
BodyPieces.Window hole = new BodyPieces.Window(-1.0F, 2.0F, 4.0F, 4.0F, 3.0F, 0xFF5FC8FF, 0xC0AADCFF);
BodyPieces.set(target, id("chest"), BodyPieces.Look.of(hole), Integer.MAX_VALUE);
```

A square hole through the front of the torso: skin, second layer, armour and clothes are open there, and the walls and the
back show behind. In pixels of a man's model, from the middle of the chest toward the body's left and from the neck down.
Alone, or on a look that also moves pieces (`withWindow`). `Integer.MAX_VALUE` ticks: until `clear`, or until the body dies
or leaves its level; set it again when it comes back if it should last longer than that.

It goes with the torso, or with its upper half when the body is cut in two. Keep the cut out of the window's own height: one that
passes through it leaves the whole box with the upper half.

## Several at once

Several looks may be on one body, each under its own id with its own time; when two move the same piece, the last set wins.

It always ends: its time, `clear`, a death, a logout, another dimension, an unloaded chunk. Nothing is saved. Both sides
can ask `isInPieces`, `isApart`, `has`, `look` and `looks`.

## How it is drawn

The body is drawn once, by its own renderer and all its layers; each face they send is given to its piece, cut where the
halves part, and moved (`client.pieces.PiecesDrawing`). Skin, second layer, armour, clothes, capes and held items follow
without knowing it, a layer another addon adds too.

- **Players and player-shaped bodies** (both arm models, NPCs, zombies): every piece.
- **Any other body**, a baby too: its upper and lower halves only, cut in the middle of its box. An arm or a head apart
  shows nothing on it, nor a window.
- **First person**: the player's own arm that is away is not drawn, nor what it holds.
