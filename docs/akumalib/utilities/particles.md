---
title: Particles
description: Four particles to colour as you like, their glowing twins, bursts, single particles with their own motion, and lightning in the colours of your fruit.
classes: [AkumaParticles, ParticleBursts, AkumaParticleProviders]
---

# Particles

Before you draw one for your fruit, look here, then at Mine Mine no Mi's, then at the game's.

| In `AkumaParticles` | What it is | For |
|---|---|---|
| `DROP` | a drop, in four images: it falls, bounces and splashes | blood, venom, water |
| `PUFF` | a puff that swells and breaks up | smoke, steam, dust |
| `GLINT` | a small star | a spark, a charged blade |
| `RING` | a ring that opens | a wave of air |

You choose the colour, the size, the life and the motion:

<!-- code: ParticleExamples#drops title="server side" -->

They are drawn in white and light grey, so the colour you give is the one seen. None of them falls by itself: give a motion.

## Bursts, and one at a time { #particlebursts }

All the particles of one `sendParticles` go the same way. `burst` throws them all round, `one` sends a single one with its own motion:

<!-- code: ParticleExamples#bursts title="server side" -->

## In the dark { #glowing }

*Since 7.4.0, on 1.21.1 only.* These four are as dark as the place they are in: right for dust, wrong for a power. Twins that always shine:

| Use | Instead of |
|---|---|
| `GLOWING_GLINT`, `GLOWING_RING` | `GLINT`, `RING` |
| `GLOWING_FLAME`, `GLOWING_SMALL_FLAME`, `GLOWING_SOUL_FIRE_FLAME` | the game's flames |
| `METAL_SPARK` | a white streak from struck metal, that falls and cools down. Send it with `ParticleBursts.one` and a motion |

The three flames are the game's own kind: no colour, and `level.sendParticles(AkumaParticles.GLOWING_FLAME.get(), …)`, not `ParticleBursts`.

## Lightning { #lightning }

*Since 7.3.0, on 1.21.1 only.*

<!-- code: LightningExample#lightning title="server side" -->

![The same lightning on a man and on a giant four times as tall](../../assets/akumalib/particles/discharges-by-size.png){ .akl-picture }

Take deep colours: they are added to what is behind, and a pale one comes out white.

## Your own particle { #motions-for-your-own-particles }

When nothing here fits, `AkumaParticleProviders` gives your drawing a motion. In `RegisterParticleProvidersEvent`, on the client:

```java
event.registerSpecial(MyParticles.CHIP.get(), AkumaParticleProviders.pulled(texture, 0.04));
```

| Method | The particle |
|---|---|
| `falling(factory, gravity)` | falls at an even speed. Below zero it rises |
| `growing(texture, frames, grow)` | grows |
| `thrown(texture, pull)` | thrown out, falls back sooner when it goes faster |
| `pulled(texture, pull)` | hops and falls back |
| `glowing(texture, frames)` | always shines. *1.21.1 only* |

## See also

- [Lines](lines.md): do not make a rope out of particles
- [Zones, fire and ground drawn](zone-effects.md): what must be seen from afar
