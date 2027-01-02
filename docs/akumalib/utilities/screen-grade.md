---
title: The world in another light
description: Recolour the whole picture for one player - another world around them, bodies as shadows, a mist, muffled sounds. ScreenGrade and Grade.
classes: [ScreenGrade, Grade, GradeRules]
---

# The world in another light

!!! note "Since 7.5.0, on 1.21.1 only"

For a sense that shows things otherwise, or a place beside the real one. `ScreenGrade` recolours the finished picture for one player: nothing is sent, and nothing changes in the world. Call it on the client only.

```java
static final Grade DEEP = Grade.of(0x021411, 0x073E32, 0x1A8466, 0x80F0C4)   // from the darkest to the brightest
        .edges(0x8AF6CC, 0.62F)         // lines along what juts out
        .bodies(0x07221B, 0xBEFFE2)     // a flat body, and its edge
        .mist(0.45F, 0.95F)             // from there to there, in shares of the view distance
        .lit()                          // as bright as with night vision
        .muffled(0.35F, 0.8F);          // what is heard around: volume, pitch

ScreenGrade.show(ID, DEEP, body -> isWithMe(body) ? GradeRules.Shade.NATURAL : GradeRules.Shade.FLAT, 8);
ScreenGrade.hide(ID, 8);                // the last number: the ticks it takes to come or to go
```

One at a time: the last one shown wins. A death, a logout and another dimension end it. The hand, the bars and the screens keep their colours.

## The bodies { #bodies }

You are asked about each living body, at every frame: answer fast.

| `Shade` | The body |
|---|---|
| `NATURAL` | keeps its own colours |
| `FLAT` | one tone with a bright edge, and no name. Walls hide it |
| `HIDDEN` | is not drawn |

30 bodies at most are drawn apart, the `NATURAL` ones first, then the nearest. The others take the colours of the rest.

## More { #more }

- `rings`, `clouds`, `wisps` and `footMist`, each with a colour and a strength: rings on the ground, shapes in the sky and far away, a low mist.
- **A door open on the real world:** `ScreenGrade.openings(ID, …)` takes its faces at each frame. What is seen through them keeps its colours. Draw the door itself in `RenderLevelStageEvent`, at the stage `AFTER_LEVEL`, with a priority below normal.

!!! note "The player has the last word"
    `screenGrade`, section `[screen]` of `config/akumalib-client.toml`, is `AUTO`, `FULL` or `SIMPLE`. `SIMPLE` is a plain fog in your second colour, for a slow computer, and `AUTO` turns to it by itself when the picture costs too much. Try your grade in both.

## See also

- [Shorten the view](effects.md#shortsight): `ShortSight`, a rule of the game and not only a picture
- [Zones, fire and ground drawn](zone-effects.md)
