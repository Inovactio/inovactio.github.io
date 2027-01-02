---
title: Particles
description: Four particles to colour as you like, their glowing twins, bursts, clods of the real ground, lightning in the colours of your fruit, and three sounds to share.
classes: [AkumaParticles, ParticleBursts, GroundBursts, EffectShare, AkumaSounds, AkumaParticleProviders]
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

*Since 7.5.0, on 1.21.1*, `burst` takes a colour as its last argument, for the whole burst.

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

## The ground thrown up: `GroundBursts` { #groundbursts }

*Since 7.5.0, on 1.21.1 only.* Clods cut out of the very block that is there, and dust in its colour. Nothing is broken.

```java
// 24 clods from a ring of 0.55 blocks: 0.2 outwards, 0.55 up, 5 pixels wide, for 22 ticks
GroundBursts.clods(level, user.position(), 24, 0.55D, 0.2D, 0.55D, 5.0D, 22);
```

`crown(...)` makes dust that runs out along the ground, `sound(...)` is the block's own sound. Every size is final: grow it with the user yourself.

## When several players use it at once { #effectshare }

*Since 7.5.0, on 1.21.1 only.* A power that smokes in many places fills the screen when four players use it. `EffectShare` counts for all of them, on the server:

```java
// 8 places wanted; 16 for all the users together, and at least 2 for each
int places = EffectShare.take(level, MY_SMOKE, 8, 2, 16);
```

`EffectShare.play(...)` does the same for a sound: not again when it was just played close by.

## Three sounds to share { #sounds }

*Since 7.5.0, on 1.21.1 only.* AkumaLib plays none of them itself.

| In `AkumaSounds` | What is heard |
|---|---|
| `EARTH_RUMBLE` | rock and soil that shake, very low |
| `EARTH_SLIDE` | soil and stones that rush past |
| `GLASS_COLLAPSE` | a mass of glass or ice that comes down |

```java
level.playSound(null, pos, AkumaSounds.EARTH_RUMBLE.get(), SoundSource.PLAYERS, 1.0F, 0.9F);
```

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
