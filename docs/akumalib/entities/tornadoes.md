---
title: Tornadoes and spheres
description: Call a tornado that pulls bodies in and can be steered, hold a pillar of fire where your ability wants it, or close a ball of water, mud or sand on somebody.
classes: [TornadoEntity, TornadoModel, HeldTornadoEntity, HoldingSphereEntity]
---

# Tornadoes and spheres

| You want | Use |
|---|---|
| a funnel that pulls, lifts, tears blocks loose, and goes where you look | [`TornadoEntity`](#tornado) |
| a column that your ability holds: a pillar of fire | [`HeldTornadoEntity`](#heldtornado) |
| a ball that closes on a body and takes its air | [`HoldingSphereEntity`](#holding-spheres) |

All are entities of yours: [register them](index.md), and draw them.

## A tornado: TornadoEntity { #tornado }

<!-- code: SandFunnel#main title="SandFunnel.java" -->

The ability calls it, steers it, and ends it:

<!-- code: SandFunnelAbility#main title="in the ability" -->

| Setting | If you say nothing | What it does |
|---|---|---|
| `setSize(size)` | 1 | its width and height. With a type declared 1 × 1, a size of 8 makes a box of 4 blocks |
| `setMaxLife(ticks)` | 120 | how long it lives. 0: for ever |
| `setVector(point)` | stays | where it goes, sideways only: it keeps its height |
| `setSpeed(speed)` | 1 | how fast it turns, for your drawing |

Set its size and its speed before `addFreshEntity`: players do not see a later change. This one hurts nobody yet: deal the damage in `steer`.

What it does by itself, each tick:

- pulls everything to its middle and up, except its owner: within half its size to each side, and its size up and down. **Friends and items too**;
- hurts a body less than 2 blocks away, by a third of its size;
- lifts a few blocks, when ability griefing is on and its owner is a player. Never a chest, bedrock, or a block of a protected area.

| Override | Usual answer | Answer the other to |
|---|---|---|
| `hurtsOnContact()` | true | let the ability do the damage. The contact does nothing to a Logia |
| `stirsSurroundings()` | true | only draw it: no pull, no damage, no block |
| `isQuenchedByWater()` | true | let it stand in water |
| `isQuenchedByRain()` | false | end it in the rain: sand, ash |

!!! note "Not kept in a save"
    A tornado loaded from a save has no owner, and disappears.

### Its model { #the-model }

AkumaLib has a model of five rings that turn, without a texture: draw yours on 64 × 64 pixels. Its layer is registered: in the constructor of your renderer, `this.model = new TornadoModel<>(context.bakeLayer(TornadoModel.LAYER_LOCATION))`.

<!-- code: SandFunnelRenderer#render title="in its renderer" -->

Draw it a second time, smaller and with its age backwards, to give it depth.

## A column your ability holds: HeldTornadoEntity { #heldtornado }

*Since 7.5.0, on 1.21.1 only.* It stands where the ability says, as wide and as high as it says, and does nothing by itself: no pull, no damage, no block.

```java
public class MyPillar extends HeldTornadoEntity {

    public MyPillar(EntityType<? extends MyPillar> type, Level level) {
        super(type, level);
    }

    public MyPillar(Level level, LivingEntity owner, Vec3 base, int life, boolean awakened) {
        super(MyEntities.PILLAR.get(), level, owner, base, life, awakened);
    }

    /** Each tick, on the client: hand it to what draws it, with radius() and height(). */
    @Override
    protected void stands() {
    }
}
```

Each tick, in the ability, `pillar.keep(centre, radius, height)`. It goes 4 ticks after you stop, and with its user. Register its type with `noSave()`.

## A ball that holds: HoldingSphereEntity { #holding-spheres }

It rises around the target in 6 ticks, shuts with a first blow, then holds it for 3 seconds. The body cannot move, but it can still strike. Its air runs out, and it is hurt every second.

<!-- code: MudSphere#main title="MudSphere.java" -->

<!-- code: SphereExample#close title="in the ability, on the server" -->

| Override | Usual answer | What |
|---|---|---|
| `closeTicks()` | 6 | the time to close |
| `holdTicks()` | 60 | the time it holds |
| `smotherInterval()` | 20 | the ticks between two blows |
| `holds(target)` | true | false: this one can move, and is hurt all the same |

- The two damages are in health points: no `scaledDamage` here.
- It follows its target, and goes with it. It is not kept in a save.
- For a big user, it also closes on the bodies next to the target. On 1.21.1, answer false to `spreads()` to stop that.

Draw it yourself: `getTarget()` is the body, `getClose(partialTicks)` goes from 0, open, to 1, shut.

## See also

- [Hold and carry a body](../ability-base-classes/grabs.md): hold a body in the hand
- [Pull](../utilities/motion.md)
- [Damage](../core-concepts/damage.md#which-call-to-use): the blow of a zone, several times
