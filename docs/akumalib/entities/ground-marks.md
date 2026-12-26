# Ground marks

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`GroundMarkEntity` is a circle lying on the ground for a while: the mark of a blow to come, a zone that acts on whoever
stands in it (a puddle, ice, fire), a shadow under one body. The library **registers it and draws it**
(`akumalib:ground_mark`). It follows the ground: on a slope it lies on each step.

**What is drawn is what is touched**: both read the same `GroundPatch` at the same radius, also while it grows and closes.

```java
// a blow lands here in 30 ticks
GroundMarkEntity mark = GroundMarkEntity.circle(level, user, at, radius, 30, texture("orb_mark"));
level.addFreshEntity(mark);

// a puddle for 6 s: every 10 ticks, each enemy standing in it
GroundMarkEntity puddle = GroundMarkEntity.zone(level, user, CORE.get(), at, radius, 120, PUDDLE, 10, (owner, body) -> venom(owner, body))
        .growing(6, 10)
        .bright()
        .whilst(MyFruit::has);
level.addFreshEntity(puddle);
```

| Call | What it does |
|---|---|
| `circle(level, owner, at, radius, ticks, look)` | over every floor of the circle, as high or low as its radius; it acts on nobody |
| `zone(level, owner, core, at, radius, ticks, look, every, pulse)` | spreads from `at` as a liquid: up one block and down three from a column to the next, through no wall, not under water. `pulse` gets the owner and each body he may fight standing in it, at once then every `every` ticks |
| `growing(growth, closing)` | it spreads for its first ticks and shrinks in its last |
| `bright()` | drawn in full light, to be read at night |
| `following(body)` | under that body's feet, and gone with it |
| `whilst(test)` | gone as soon as the owner fails `test`: his fruit, his form |

- **`radius` is final**: grow it with the user's size yourself (`AkumaSize.reachOf`), once. The library never grows it again.
- A zone spares its owner, his allies, his animals and who serves him.
- A body is in a zone by its feet, up to 0.6 block over the ground: who jumps or flies over is not.
- It ends with its time, or when its owner dies, leaves or changes level. Nothing is saved. Keep the entity to `discard()`
  it sooner: one puddle at a time, a blow sent back.

## Its look

`look` is a texture: a square seen from above, its edge on the circle's. For more (a rim, bubbles, flames), register a
look under the id you gave, at client setup:

```java
GroundLooks.register(PUDDLE, (mark, patch, centre, radius, age, stack, buffers) -> {
    GroundLooks.sheet(mark, patch, centre, radius, TEXTURE, 1.0F, stack, buffers);
    // then your own parts, the pose at the circle's centre, one unit a block
});
```
