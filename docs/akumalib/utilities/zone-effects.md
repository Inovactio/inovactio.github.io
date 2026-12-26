# Zone effects

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

Drawn pieces for a technique's zone: its lit edge, and what stands on it (flames, spikes, frost). They are **faces, not
particles**: they show from afar, at night and with particles set to minimal. Client side only, no entity, no packet of
their own: your technique's client code draws them while it lasts.

A blow to come or a puddle needs none of this: that is a [ground mark](../entities/ground-marks.md). A line between two
bodies is an [`AkumaLines`](lines.md).

```java
// each tick while the edge moves, every 10 ticks once it stays
this.trace = GroundTrace.circle(level, centre, radius, 48, 4.0D);

// each frame, in RenderLevelStageEvent at AFTER_TRANSLUCENT_BLOCKS
if (EffectCanvas.inShadows()) {
    return;                                                        // a shader mod draws the level twice
}
MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
EffectCanvas canvas = EffectCanvas.of(event, buffers);
EffectBudget.Detail detail = canvas.detail(centre, radius);        // once for each effect
ZoneEffects.rim(canvas, trace, 0.0625F * size, 0xFF8090A8, LightTexture.FULL_BRIGHT);
ZoneEffects.plates(canvas, trace, FLAMES, age, grown, detail, 0xFFFFFFFF, LightTexture.FULL_BRIGHT);
if (detail.smoke()) { ... }
buffers.endBatch();
```

| Call | What it gives |
|---|---|
| `GroundTrace.circle(level, centre, radius, pieces, reach)` | the edge of a circle, each point on its floor, `reach` blocks higher or lower than the centre at most |
| `GroundTrace.side(level, middle, aside, reach)` | a side of a road given by the points of its middle: `aside` to its right, negative to its left |
| `ZoneEffects.rim(...)` | the edge, a thin line of pixels, one face a piece. It leans inward, so it reads from above and from the side; outward with a negative pixel, for a dome that stands on the zone |
| `ZoneEffects.band(...)` | the ground between two edges, in a block's texture: a layer of blocks stops short of a round edge, this fills it to the line |
| `ZoneEffects.plates(...)` | plates standing just inside the edge, each with its own height, image and sway; `grown` 0 to 1 raises them |
| `Plates.stand` | `ALONG` the edge, one face; `CROSSED`, two; `FACING` the eyes, one, for a close row |
| `Plates.heart` | the same images without their outline: where plates overlap, only the outline of them all is left. One more face a plate |
| `ZoneEffects.plate(...)` | one plate, on a body or anywhere |
| `EffectCanvas.keepClear(eyes, blocks)` | no plate nearer than that to these eyes: the user's own, for his own effect |
| `EffectBudget.lastFaces()` | faces drawn on the last frame, for a probe |

## In the air

`AirEffects`, on the same canvas:

| Call | What it draws |
|---|---|
| `ball(...)` | a ball, `sides * rings` faces: a plain colour (`Skin.PLAIN`) or a texture. `shell` draws a part of it, as one that bursts |
| `halo(...)` | the light round that ball, one face, a bright line on its edge. At full light always |
| `ring(...)` | a ring that turns about an axis, thinner behind its heads |
| `cords(...)` | cords twisted together between two points. For one line tied to bodies, `AkumaLines` needs no code of yours |
| `ribbon(...)` | a ribbon through any points, as wide from every side, one width or one at each point. It hides what is behind: the dark heart of a light, with a shader pack too |
| `column(...)` | a column of smoke that climbs, seen from as far as the place is: particles stop at 32 blocks |

A black ball with its light:

```java
AirEffects.ball(canvas, at, r, AirEffects.Skin.PLAIN, 20, 12, 0xFF050609, LightTexture.FULL_BRIGHT);
AirEffects.halo(canvas, at, r, 0xFFD6DCE8);
AirEffects.ring(canvas, at, r * 1.7D, 0.12D * r, tilted, age * 0.09D, 2, 24, 0xFFD6DCE8, LightTexture.FULL_BRIGHT);
```

## Light

`LightEffects`, on the same canvas: strokes of light, lightnings, the wall of a dome. Always at full light, laid over what is
behind, and **no depth written**: rain, particles and another light seen through it are still drawn. What must hide what is
behind goes to `AirEffects`.

| Call | What it draws |
|---|---|
| `lightning(...)` | a broken trunk that thins out and its forks, `2 * pieces + 8 * forks` faces. Another seed, another lightning: change it every 2 ticks and it crackles |
| `stroke(...)` | a line with a white heart in a tinted edge, through any points, a width at each |
| `ribbon(...)`, `soft(...)` | one plain ribbon, a width and a colour at each point; the second is gone at its sides: smoke, a halo, a beam |
| `glow(...)`, `ring(...)` | a soft round glow turned to the eye; a flat crown, a colour at each edge |
| `dome(...)` | the wall of a dome, thin, its outline a bright true circle: `7 * sides + 72` faces. It stands on uneven ground, fades for an eye inside, and `Fade` opens holes in it or lets it fall |
| `face(...)` | one face of your own, a colour at each corner |

`EffectShapes` (both sides) gives the points of the first and of the dome, for a check or a drawing of your own.

```java
LightEffects.Light blue = new LightEffects.Light(0xFFFFFFFF, 0xFF54A4FF);
LightEffects.lightning(canvas, hand, target, 0.12D, 10, 3, 0.07D, (int) (age / 2.0F), blue.over(0.12D), 1.0F);

// where the wall meets the ground, on each of 28 sides; look for it now and then, not each frame
feet[side] = EffectShapes.elevation(centre, radius, groundHeight);
LightEffects.dome(canvas, centre, radius, feet, WALL, age, LightEffects.Fade.falling(closing));
```

`over` draws a stroke that much nearer to the eye: over the body it comes out of.

## Rules

- **Give the zone's real radius**: what is drawn is what is touched. Grow it with the user's size yourself, once
  (`AkumaSize.reachOf`).
- **Never let a count follow the radius or the size**: 48 pieces for 14 blocks as for 56. Sizes grow, numbers stay.
- **Dark matter at night**: draw it at full light with a texture whose heart is nearly black and whose fringe is lighter. Only
  the fringe reads. No second drawing.
- **Several at once**: `detail` drops the smoke past 4 effects on screen or 48 blocks, the threads past 8 or 96 blocks,
  one plate in two past 16. The rim always stays.
