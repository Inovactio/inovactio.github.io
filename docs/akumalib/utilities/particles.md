# Shared particles

*Since 6.8.0.* AkumaLib registers four general particles. Look here before drawing one for a fruit; then the base mod's
(`moku`, `mera`, `blue_flame`, `doku`, `awa`, `suna`, `circle`) and vanilla's (`BLOCK`, `SPLASH`, `CRIT`, `POOF`,
`CLOUD`); draw your own only for what is the fruit's identity (a Logia, its matter, a shape a tint cannot make).

| Type | Field | Drawing (4 frames) | For |
|---|---|---|---|
| `akumalib:drop` | `AkumaParticles.DROP` | a round drop, a tear falling, a bounce, a splash | blood, venom, water, syrup |
| `akumalib:puff` | `AkumaParticles.PUFF` | a puff of balls that swells, then breaks up | steam, smoke, round dust |
| `akumalib:glint` | `AkumaParticles.GLINT` | a four-pointed star that opens and closes | a spark, a shine, a charged blade |
| `akumalib:ring` | `AkumaParticles.RING` | a ring that opens | a wave of air, a shock, a spiral |

They are the base mod's `SimpleParticle`: the colour, size, life and motion are given at sending. The drawings are white
and light grey, and the colour **multiplies** them, so the colour you ask for is the one seen.

```java
SimpleParticleData data = new SimpleParticleData(AkumaParticles.DROP.get());
data.setColor(0.9F, 0.15F, 0.15F).setSize(1.2F).setLife(14).setMotion(0.0D, 0.05D, 0.0D);
serverLevel.sendParticles(data, x, y, z, 6, 0.2D, 0.2D, 0.2D, 0.0D);
```

`ParticleBursts.burst(level, AkumaParticles.PUFF, ...)` throws one out all round.

*Since 7.4.0.* These four are lit by the place where they are: a glint sent in a dark cave is drawn black. That is right for
dust and air, not for what shines by itself. Two of them have a twin at full light, the same drawing and the same calls:

| Type | Field | For |
|---|---|---|
| `akumalib:glowing_glint` | `AkumaParticles.GLOWING_GLINT` | a power, a flame, a gleam, a charged blade |
| `akumalib:glowing_ring` | `AkumaParticles.GLOWING_RING` | a ring of light or of power |

Keep `GLINT` for the spark of a plain blow and `RING` for a wave of air or of dust.

*Since 7.4.0.* Vanilla's flames are born as dark as the place where they are, and brighten only as they die. Three twins are at
full light all their life, with the game's own drawing, motion, size and life (`SimpleParticleType`, the same calls):

| Type | Field | Twin of |
|---|---|---|
| `akumalib:glowing_flame` | `AkumaParticles.GLOWING_FLAME` | `ParticleTypes.FLAME` |
| `akumalib:glowing_small_flame` | `AkumaParticles.GLOWING_SMALL_FLAME` | `ParticleTypes.SMALL_FLAME` |
| `akumalib:glowing_soul_fire_flame` | `AkumaParticles.GLOWING_SOUL_FIRE_FLAME` | `ParticleTypes.SOUL_FIRE_FLAME` |

```java
serverLevel.sendParticles(AkumaParticles.GLOWING_FLAME.get(), x, y, z, 12, 0.3D, 0.3D, 0.3D, 0.02D);
```

`LAVA` and `EXPLOSION` need none: the game already draws them at full light.

*Since 7.4.0.* `akumalib:metal_spark` (`AkumaParticles.METAL_SPARK`) is a spark of struck metal: one white streak, stretched
along its own motion (one and a half ticks of its way) and turned to the eye, that falls and bounces once. Born near white, it
cools to the colour given at sending; full light. Send each with a motion of its own (`ParticleBursts.one`, size 1 for a man:
0.045 block wide): a still one is not seen.

```java
ParticleBursts.one(level, user, ability, AkumaParticles.METAL_SPARK, at, motion, 1.0F, 8, new float[]{1.0F, 0.6F, 0.15F});
```

*Since 7.1.0.* `ParticleBursts.one(level, user, ability, type, at, motion, size, life, rgb)` sends a single particle
with a motion of its own (the base mod's particle takes its motion from the packet, so one packet is one motion): its size
grown with the user (`REACH`; a `null` user keeps it as written), its frames run over its life, tinted when `rgb` is not
`null`. `ParticleBursts.onBody(entity, side, ahead, up)` gives a point on a body from a man's numbers, grown with its height
and turned with it.

*Since 7.3.0.* The base mod's lightning (`LightningDischargeEntity`) in a kit's own colours:
`ParticleBursts.discharge(level, user, ability, at, length, bolts, life, core, glow)` sends `bolts` bolts every way round `at`,
`length` blocks long for a man, seen `life` ticks; `ParticleBursts.dischargePath(level, user, ability, from, to, step, length, life, core, glow)`
sends one of three bolts every `step` blocks from `from` to `to`. The user owns them, so a discharge grows with his size, and
the path's step grows with his `REACH` as well: a big body's path has as many discharges a block as a man's has a block of his.
The base mod adds a discharge's colour to what is behind it: a pale colour comes out white, give a deeper one (Race's minks:
core `(40, 120, 220)`, glow `(20, 70, 200, 150)`).

<figure markdown>
![Discharges at SIZE 1 and SIZE 4](../../assets/akumalib/particles/discharges-by-size.png){ loading="lazy" }
<figcaption>The discharges of one of Race's mink techniques: a man (SIZE 1) on top, a SIZE 4 body below; on the left a <code>dischargePath</code>, on the right a <code>discharge</code> round the user.</figcaption>
</figure>

A particle type is never written in a world or a player: it lives in packets and the `/particle` command only, so moving
a mod's particle onto a shared one needs no remap.

## Motions for your own particles

The base mod's `SimpleParticle` has no gravity, growth or light of its own. `AkumaParticleProviders` (client) gives them to a
provider of your own, registered in your `RegisterParticleProvidersEvent`:

| Helper | What it does |
|---|---|
| `falling(factory, gravity)` | the base mod's gravity (a fixed fall speed, `0.04 x gravity` a tick); a negative gravity rises |
| `growing(texture, frames, grow)` | grows by `grow` of its size over its life |
| `thrown(texture, pullPerSpeed)` | one frame, pulled down each tick by `pullPerSpeed` times its sideways speed: a chip thrown out falls back in step with its throw |
| `glowing(texture, frames)` | full light, whatever the light around (*since 7.4.0*) |
| `pulled(texture, pull)` | one frame, pulled down by `pull` a tick: a bit that hops and falls back |

```java
event.registerSpecial(MyParticles.CHIP.get(), AkumaParticleProviders.falling(new SimpleParticle.Factory(texture("chip")), 0.04F));
```

A gravity on a shared particle is the same: register nothing, and send it with a downward motion, or ask for a shared
falling variant if several fruits need one.
