# Drawn fire

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`FireBrush` draws fire in **faces, not particles**: balls, tongues, streams, arches and whole blasts, solid, all cut out of
one sheet, so all the fire on screen is one batch. It reads by day, at night, from afar and under a shader pack.
`SheetBrush`, under it, does the same with a sheet of your own: columns of wind, blades, ice.

Client side only: your technique's client code draws it while it lasts. See [zone effects](zone-effects.md) for the lit edge
of a zone, `EffectCanvas` and `EffectBudget`.

```java
// in RenderLevelStageEvent, at AFTER_TRANSLUCENT_BLOCKS
if (EffectCanvas.inShadows()) {
    return;
}
MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
EffectCanvas canvas = EffectCanvas.of(event, buffers);
EffectBudget.Detail detail = canvas.detail(at, radius);
if (light != null) {
    canvas.light(light, 0x40FF9A28);                                // first: what is solid stands over it
}
for (int pass = 0; pass < SheetBrush.passes(); pass++) {            // two under a shader pack
    FireBrush fire = FireBrush.of(pass, event.getPoseStack().last(), buffers, canvas.camera()).awakened(awakened);
    // whole for 9 ticks, gone after 18
    float t = age + partial;
    fire.blast(at, 0.97D * radius * FireBrush.grown(t, 4.0F), Math.min(1.0D, (18 - t) / 9.0D), edge, t, seed, detail);
    buffers.endBatch();
}
```

| Call | What it draws | Faces |
|---|---|---|
| `blast(at, r, left, edge, now, seed, detail)` | a dome `r` wide now, its outline all tongues, its foot on the zone's edge; it tears from its top as `left` goes from 1 to 0 | about 330, 200 under 6 blocks |
| `globe(...)` | a whole ball, no seam and no pole | `3 * pieces * pieces` |
| `ball(...)` | a part of a ball with a tile: `DOME` whole or torn | `sides * rings` |
| `crown(...)` | tongues on the edge the eye sees of a ball: its outline is fire | `2 * count` |
| `ring(edge, ...)` | tongues standing on a `GroundTrace` | `2 * count` |
| `along(points, wide, tile, image, repeat)` | `ROAD` or `CORD` through any points, as wide from every side; its images 4 to 7 break up | one a piece |
| `tongue(...)`, `flake(...)`, `arch(...)` | one tongue, one torn off, an arch that falls back | 2, 1, `pieces` |
| `awakened(true)` | the same drawings in white with a red edge | |

`GroundLight.of(level, at, radius)` is the light a fire throws on the ground, each piece on its own floor;
`EffectCanvas.light` draws it. Make it again every 5 ticks while the fire moves, not each frame.

## A sheet of your own

```java
private static final SheetBrush.Sheet SHEET = new SheetBrush.Sheet(texture, 256.0F, 512.0F);
private static final SheetBrush.Tile COLUMN = new SheetBrush.Tile(0, 0, 128, 128, 2);   // left, top, size, images in a row

SheetBrush brush = SheetBrush.of(pass, event.getPoseStack().last(), buffers, eye, SHEET);
brush.tube(middles, radii, upTo, 16, COLUMN, image, 2, turn, SheetBrush.Side.OUTSIDE, 0.7F, 0xFFFFFFFF);
brush.light(LevelRenderer.getLightColor(level, pos)).box(...);      // matter: lit by its place, not by itself
```

`face`, `box`, `tube` (upright), `pipe` (a jet, its drawing running along it), `ball`, `globe`, `along`, and `model()`, a `VertexConsumer` for a `ModelPart`. Only the faces that
show the eye their front are sent. `inShade(true)` for what burns under a body or a roof, which a pack darkens by day;
`tint` to deepen a pale sheet, which a pack's sun turns white.

## Rules

- **The solid part stays in what the technique strikes**; tongues, arches, smoke and light may leave it.
- **Never let a count follow the size**: give the grown radius, the numbers stay.
- **Transparent pixels or solid ones, nothing between**: a half-clear texture is cut out, not blended.
- **Leave the user's own eyes free**: draw nothing within a few blocks of them for his own fire.
- **End the batch after each pass.** The second one is light added over the first: drawn in the same batch, a pack tints it.
