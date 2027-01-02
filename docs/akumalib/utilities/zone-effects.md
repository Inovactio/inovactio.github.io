---
title: Zones, fire and ground drawn
description: Draw the edge of a zone, flames, a blast, a black ball, lightning, or a ground turned to gold - without particles, seen from afar and at night.
classes: [ZoneEffects, GroundTrace, GroundBand, EffectCanvas, EffectBudget, FrameLayers, AirEffects, LightEffects, LightClock, EffectShapes, CloudPuffs, CloudMass, FireBrush, SheetBrush, GroundLight, DrawnGround, DrawnGrounds, SkinnedGroundRenderer]
---

# Zones, fire and ground drawn

!!! note "Since 7.4.0, on 1.21.1 only"

Particles cannot be seen from afar, and a player may turn them off. These drawings can always be seen. Your code draws them on the client, at each frame, for as long as the technique lasts. There is no entity and no packet: tell the players' games yourself that the technique started, with a packet or a synced state.

| You want | Use |
|---|---|
| the edge of a zone, flames or spikes on it | [`ZoneEffects`](#zoneeffects) |
| a ball, its light, a ring, smoke | [`AirEffects`](#in-the-air) |
| lightning, a beam, a dome of light | [`LightEffects`](#light) |
| a big fire, a blast | [`FireBrush`](#drawn-fire) |
| a storm sky, a wall of dust, thick smoke | [`CloudMass`](#clouds) |
| the ground turned to gold, without touching it | [`DrawnGround`](#drawn-ground) |

A warning before a blow, or a puddle, is simpler: [ground marks](../entities/torn-ground.md#ground-marks). A rope between two bodies: [Lines](lines.md).

## The edge of a zone: `ZoneEffects` { #zoneeffects }

A ring of fire on the ground:

<!-- code: ZoneDrawing#main title="ZoneDrawing.java" -->

`GroundTrace` follows the ground, up and down the steps. Its last number is how high or low it looks: beyond, that piece is not drawn. `grown`, from 0 to 1, raises the flames. In the texture, the images are one under the other, the foot of the flame at the bottom.

| Call | What it draws |
|---|---|
| `rim(...)` | the edge, a thin line |
| `plates(...)` | drawings standing on the edge: flames, spikes, frost |
| `plate(...)` | one of them, anywhere |
| `band(...)` | the ground between two edges, in the texture of a block |
| `GroundTrace.side(...)` | the edge of a road, instead of a circle |

Plates stand `ALONG` the edge, `CROSSED`, or `FACING` the player.

On a slope, *since 7.5.0*, give `band` a `GroundBand.of(level, outer, inner, reach)`: it follows each step and its sides. Keep the `GroundBand`, do not make it again at each frame.

## In the air: `AirEffects` { #in-the-air }

<!-- code: BallDrawing#ball -->

| Call | What it draws |
|---|---|
| `ball`, `shell` | a ball, or a part of it |
| `halo` | the light around it |
| `ring` | a ring that turns around it |
| `cords` | cords twisted together |
| `ribbon` | a ribbon through any points |
| `column` | a tall column of smoke |

## Light: `LightEffects` { #light }

Always bright, and laid over what is behind without hiding it.

<!-- code: BallDrawing#bolt -->

The number before `blue` draws the shape: change it every two ticks and the lightning crackles.

| Call | What it draws |
|---|---|
| `lightning` | a bolt and its branches |
| `stroke` | a line with a white heart, through any points |
| `soft`, `ribbon` | a beam with soft edges, or sharp ones |
| `glow`, `ring` | a round glow, a flat crown |
| `dome` | the wall of a dome |

**A flash that fills the view** tires the eyes when several follow each other. *Since 7.5.0*, ask `LightEffects.mayLightUp()` once, as yours lights up, and keep the answer: every mod shares one clock, of two great lights in 30 ticks. Refused, draw it all the same, at `LightClock.DIM`. A spark asks nothing.

## Clouds, smoke and dust: `CloudMass` { #clouds }

*Since 7.5.0.* Solid masses that roll on themselves. `CloudPuffs` places them, `CloudMass` draws them:

```java
// dark, middle, bright, and the light from inside
private static final CloudPuffs.Tones DUST = new CloudPuffs.Tones(0x6E5F48, 0xA8936F, 0xD8C7A6, 0xFFB060);

List<CloudPuffs.Puff> puffs = new ArrayList<>();
CloudPuffs.ring(puffs, centre, radius, 2.0D, 0.8D, 24, 1.0D, 0.0D, 1.0D, DUST, seed);
CloudMass.draw(canvas, puffs, new CloudMass.Style(1.0D, LevelRenderer.getLightColor(level, pos), 8000),
        level.getGameTime() + partialTick);
```

| Call | What it makes |
|---|---|
| `ring` | dust in a circle on the ground: grow the radius and it runs out |
| `wall` | a wall all round, open in the middle |
| `column` | a column that climbs |
| `sheet` | a low sky |
| `new CloudPuffs.Puff(…)` | one ball |

- Keep the same `seed` from one frame to the next: another seed is another cloud.
- Right before the eye, a puff fills the screen: multiply its size by `CloudPuffs.clear(eye, at, half)`.
- Change its light once a tick, not at every frame.

## Fire: `FireBrush` { #drawn-fire }

A blast that grows in 4 ticks and dies in 18:

<!-- code: FireDrawing#blast -->

`globe`, `crown`, `ring`, `along`, `tongue`, `flake` and `arch` draw a ball of fire, tongues on a ball or on an edge, a stream, one tongue, one torn off, an arch. `awakened(true)` draws them all in white with a red edge.

The light it throws on the ground, 30 blocks away at most:

<!-- code: FireDrawing#light title="FireDrawing.java" -->

`SheetBrush` does the same with a texture of your own: wind, blades, ice. Its `tube`, `pipe`, `ball`, `globe` and `along` take a `Tile`, a place in your texture. `box` takes the corners of the image, from 0 to 1.

## The ground in another matter: `DrawnGround` { #drawn-ground }

It reads the floors around a point, and you draw over them. No block changes, so it works in a protected area, and there is nothing to put back.

<!-- code: GoldGround#ground title="in an entity's renderer" -->

`disc` is round, `square` is square. The numbers after the radius: how far down, how far up, and how deep the sides go. `reach` is how far the matter has run: cells come 8 blocks wide, hence the question to `far`. The places in `Top` and `Side` are counted from the middle block, not from the world. `DrawnGrounds.plants(...)` colours the grass.

**A whole area in another skin**, a field of toys: *since 7.5.0*, extend `SkinnedGroundRenderer` for the renderer of its entity. You give its size, its pictures, and the colour of each block. It draws over every block that shows, and touches none.

## Rules

- **Draw the real radius.** What is drawn is what is hit. For a giant, grow it once, with [`AkumaSize.reachOf`](../size/index.md).
- **Never more pieces for a bigger zone.** 48 for 14 blocks, 48 for 56: the sizes grow, the numbers stay.
- **Ask `detail`.** `if (detail.smoke())`, `if (detail.threads())`: when many effects are on screen, the small things go first.
- **Leave the user's eyes free.** `canvas.keepClear(eyes, 3.0)` does it for `plates` only: for the rest, draw nothing within a few blocks of them.
- **Many lightnings at once:** *since 7.5.0*, give `EffectCanvas.of(event, LAYERS)` one `FrameLayers` for your whole mod, and call `LAYERS.end()` once a frame, in a `finally`. The game then draws them in a few goes instead of hundreds. For light only: its faces are not sorted.
- **Fewer faces when the screen is full:** `EffectBudget.fineness()`, *since 7.5.0*, goes from 1 down to about a third.
- **Skip the shadows.** `EffectCanvas.inShadows()` is true when a shader mod draws the world a second time.
- **A solid image or an empty one.** In a sheet, a half-clear pixel is drawn solid.

## See also

- [Zones](../ability-base-classes/zones.md): the ability itself
- [Particles](particles.md)
