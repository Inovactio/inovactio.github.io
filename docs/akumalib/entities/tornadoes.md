# Tornadoes

`TornadoEntity` is a funnel: it pulls everything around it inward and upward, tears blocks loose, and can be walked across the battlefield towards a point.

## What to implement

```java title="MyTornadoEntity.java"
public class MyTornadoEntity extends TornadoEntity {

    public MyTornadoEntity(Level level, LivingEntity owner) {
        super(level, owner, MyEntities.TORNADO.get());
    }

    public MyTornadoEntity(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    public void spawnParticles() {
        // called every 40 ticks, server side
    }
}
```

Register its entity type and a renderer of your own. The library has a model, [below](#the-model), but no texture. See [Entities](index.md#registering-an-entity).

## Spawning and steering it

```java
MyTornadoEntity funnel = new MyTornadoEntity(entity.level(), entity);
funnel.setMaxLife(200);
funnel.setSize(8.0F);
funnel.setSpeed(-2.0F);
funnel.setPos(x, y, z);
entity.level().addFreshEntity(funnel);

// each tick of the ability, walk it towards where the user is looking
funnel.setVector(aim.add(0.0, 10.0, 0.0));
```

| Setting | Default | Meaning |
|---|---|---|
| `setMaxLife(ticks)` | `120` | lifetime; `0` or less for no limit |
| `setSize(size)` | `1.0` | width and height of the funnel's area of effect. The hitbox is the size declared on the entity type multiplied by `size / 2`, so a type declared `1 x 1` is four blocks across at size 8 |
| `setSpeed(speed)` | `1.0` | synced to the client for your renderer, typically the spin speed. It does not move the entity |
| `setVector(point)` | none | the point the funnel walks towards, easing along rather than teleporting |

Let the ability own the lifetime: discard the funnel from the ability when its channel ends, and keep `setMaxLife` as a backstop longer than the channel, for the case where the ability stops ticking without reaching its end event.

## What it does each tick

| Effect | Details |
|---|---|
| **pull** | every entity within its box except the owner, spectators and flying creative players is drawn towards its centre and upward |
| **contact damage** | a living entity within 2 blocks takes `size / 3` from a vanilla "fly into wall" source; items, XP orbs, frames and paintings are not hurt |
| **blocks torn loose** | when ability griefing is enabled and the owner is not an NPC, a very small random share of exposed blocks (air above) are lifted as falling blocks, with no item drop. Never a block in a protected area (checked block by block), one that cannot be broken (`getDestroySpeed < 0`: bedrock, end portal frames, barriers, command blocks), one with a block entity (chests, shulker boxes, spawners, signs) or one in an unloaded chunk |
| **steering** | moves **horizontally** towards `setVector`'s point, by about a twentieth of the remaining distance each tick, with no collision. Its height never changes, so spawn it at the height it should travel at |
| **quench** | checked every 20 ticks: see below |

The block states of falling blocks inside the funnel are collected in `getBlocksUsed()`, for a renderer that draws debris.

!!! danger "The contact damage does not touch Logias"
    "Fly into wall" is one of the damage types every Logia is immune to by default. A technique whose funnel must hurt Logias has to deal its damage from the **ability**, through its `DealDamageComponent`, on a pulse of its own. Remember that it is a pulse: `hurtTarget`, not `hurtBurst`. See [Damage](../core-concepts/damage.md#which-call-to-use).

    Then **turn the contact damage off** (*since 2.9.0*): override `hurtsOnContact()` to return `false`. Left on, it still lands on every non-Logia target, which takes the vanilla hit on top of the ability's.

!!! warning "The pull ignores factions"
    Allies, items and loose arrows are pulled like enemies. If the ability deals damage, filter its targets itself, for instance through a `RangeComponent`.

!!! tip "A funnel that is only drawn (*since 7.0.0*)"
    When the ability pulls and hurts by itself, override `stirsSurroundings()` to return `false`: the pull, the contact damage and the blocks torn loose all stop, and their searches are not made. The lifetime, the steering and the quench stay.

## Water and rain

| Hook | Default | Meaning |
|---|---|---|
| `isQuenchedByWater()` | `true` | the funnel disappears when it stands in water |
| `isQuenchedByRain()` | `false` | the funnel disappears when it stands in rain |

Water putting a funnel out is the universal Devil Fruit weakness, and returning `false` from `isQuenchedByWater` should be a deliberate choice. Rain is off by default because a funnel is not made of anything rain washes away; a funnel of sand, dust or ash should override `isQuenchedByRain` to return `true`.

??? note "Why the rain default changed"
    The class began as a copy of the base mod's sandstorm, which rain puts out. A subclass written against that behaviour must now opt back in with `isQuenchedByRain()`.

## The model

`TornadoModel` (`com.inovactio.akumalib.client.models`, *since 7.0.0*) is five stacked boxes widening upwards, each spinning against the one below it at the entity's `getSpeed()`. Its layer, `TornadoModel.LAYER_LOCATION` (`akumalib:tornado#main`), is registered by AkumaLib. Your renderer bakes it, gives it a texture (a 64 x 64 sheet, or a multiple) and sizes it:

```java
float wide = radius * 2.0F * 16.0F / TornadoModel.WIDTH_PX;
float tall = height * 16.0F / TornadoModel.HEIGHT_PX;
pose.scale(-wide, -tall, wide);
// the ground is at y = 24, and the axis is off the middle
pose.translate(-TornadoModel.AXIS_PX / 16.0F, -24.0F / 16.0F, -TornadoModel.AXIS_PX / 16.0F);
model.setupAnim(funnel, 0.0F, 0.0F, funnel.tickCount + partialTick, 0.0F, 0.0F);
model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucent(TEXTURE)), light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 0.6F);
```

A second, smaller draw of the same model with its age run backwards gives the funnel depth.

## Traps

!!! warning "A funnel loaded from a save disappears at once"
    The owner is not saved. A funnel with no owner discards itself on its next tick, so a funnel never survives a chunk reload or a restart. That is usually what a technique wants; do not rely on one outliving its caster's session.
