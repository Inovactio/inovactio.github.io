---
title: Projectiles
description: Throw something that comes back, something that sticks and cuts again, or something that changes a body, make two shots clash, and the rules of any projectile of Mine Mine no Mi.
classes: [BoomerangProjectile, LatchingProjectile, LatchingProjectileRenderer, TransmutationProjectile, RealDamageProjectile, ShotClashes]
---

# Projectiles

| You want | Use |
|---|---|
| it flies out, turns, and comes back | [`BoomerangProjectile`](#boomerangprojectile) |
| it stops on the first body and hits it several times | [`LatchingProjectile`](#latchingprojectile) |
| it puts an effect on a body, longer on a weaker one | [`TransmutationProjectile`](#transmutationprojectile) |
| it strikes the first body, for real health points, even in a volley | [`RealDamageProjectile`](#realdamageprojectile) |
| two shots that meet in the air settle it between them | [`ShotClashes`](#shotclashes) |
| anything else | `NuProjectileEntity`, of Mine Mine no Mi, with [the rules below](#rules) |

Each one is registered like [any entity](index.md).

For a shot that ends on the first body, and never touches a friend, call `SpentShot` in yours.

## Throw it

<!-- code: BoneThrowAbility#main title="BoneThrowAbility.java" -->

`ProjectileComponent` shoots it from the user, where they look.

## Comes back: BoomerangProjectile { #boomerangprojectile }

<!-- code: BoneProjectile#main title="BoneProjectile.java" -->

- It flies straight, goes through bodies, and hits each of them once on the way out and once on the way back.
- It turns after `setOutboundTicks` ticks (20 if you say nothing), or on the first block. On the way back, a block ends it.
- The thrower catches it 2 blocks away. If they die or leave, it disappears. *Since 7.5.0, on 1.21.1*, those 2 blocks count from any part of the thrower's body, and it also disappears when they change dimension.
- `turnBack()` turns it now. `isReturning()` tells which way it goes.

## Sticks and hits again: LatchingProjectile { #latchingprojectile }

A saw, a drill: it stops on the first body and hits it several times.

<!-- code: BladeProjectile#main title="BladeProjectile.java" -->

- `setLatchHits(blows, ticks)`: the first contact counts as a blow. Never less than 10 ticks between two: sooner, the game ignores the blow.
- Once it has stopped on a body, it follows it and hits nobody else.
- `isLatched()` and `getLatchedTarget()` tell where it is.

Hide it while it is on the body, or it looks planted there:

<!-- code: EntityClient#blade title="your listener of RegisterRenderers, on the client" -->

## Changes a body: TransmutationProjectile { #transmutationprojectile }

<!-- code: TransmutingShot#main title="TransmutingShot.java" -->

15 damage, a flight of 32 ticks, then the effect. It lasts 7.5 seconds on a body as strong as the thrower or stronger, up to 1 minute when the thrower has 10,000 Doriki more. For your own rule, override `calculateEffectDuration(target)`. The ability that goes with it is [`TransmutationAbility`](../ability-base-classes/items-and-blocks.md#transmutationability).

## A volley whose every shot counts: RealDamageProjectile { #realdamageprojectile }

*Since 7.5.0, on 1.21.1 only.* The game ignores a second blow that comes too soon after the first: most of a volley is lost. Here every shot lands, its damage is in **real health points**, and it never touches a friend.

```java
public class MyBullet extends RealDamageProjectile {

    public MyBullet(EntityType<? extends MyBullet> type, Level level) {
        super(type, level);
    }

    public MyBullet(EntityType<? extends MyBullet> type, Level level, LivingEntity thrower, IAbility ability, float health) {
        super(type, level, thrower, ability, health);
        this.setMaxLife(25);
        this.addEntityHitEvent(100, hit -> {
            LivingEntity target = this.firstBody(hit);      // or newBody(hit): each body once, and it goes on
            if (target != null && this.getOwner() != null) {
                this.strike(this.getOwner(), target);
                this.discard();
            }
        });
    }
}
```

## Two shots that meet: ShotClashes { #shotclashes }

*Since 7.5.0, on 1.21.1 only.* Mine Mine no Mi has its own rule: of two enemies' shots that touch, the bigger damage undoes the other. You may give a pair of elements another one, for every shot of these elements, in any mod:

```java
// in common setup
ShotClashes.declare(SourceElement.LIGHTNING, SourceElement.RUBBER,
        ShotClashes.Rule.strongest().keeps(0.5F).told(clash -> MyEffects.sparks(clash.level(), clash.at())));
```

- `strongest()`: an awakened fruit beats one that is not, then the higher Doriki wins. Within 10 %, both are gone. `Rule.of(judge)` is a rule of your own.
- `keeps(0.5F)`: the winner goes on with half of its blow. A blast that you deal yourself reads `ShotClashes.share(shot)`.
- `told` is where you draw it: AkumaLib shows nothing.
- A beam takes no part. A wall or a wave does through `ShotClashes.enter(...)`, with a `Shot` of yours.
- `shotClashes = false`, section `[shotClashes]` of [`akumalib-server.toml`](../core-concepts/index.md#server-file), gives the base mod's rule back.

## The rules of any projectile { #rules }

They hold for a class of yours that extends `NuProjectileEntity`, and for those above.

### Damage { #pass-the-ability-and-scale-the-damage }

- Give the ability to the constructor. Without it the blow has no Haki and no element, and a Logia may ignore it.
- `setDamage(AkumaAbilityHelper.scaledDamage(6.0F))` for 6 health points: [Damage](../core-concepts/damage.md).
- In the tooltip, show it with `AkumaAbilityHelper.getProjectileTooltipsScaled()`.

### Something more on a hit { #onhitentity-is-the-classs-own-method-not-a-hook }

<!-- code: OwnProjectile#hit title="in your projectile" -->

!!! danger "Keep the line `super.onHitEntity(hit)`"
    It deals the damage, pushes the body, respects the protected areas and ends the projectile. Without it, the projectile shows a damage it never deals.

- A projectile that goes through bodies touches the same one **every tick**. Remember whom you have hit.
- A hit on a body also calls your `onHitBlock`, at the place of the body.
- Do not write `addEntityHitEvent(100, this::onHitEntity)`: it would call itself for ever.

### On a block { #block-hits-remove-the-projectile-for-you }

The projectile ends by itself after `onHitBlock`, unless `setPassThroughBlocks()` was called. To keep it alive, override `onHit`.

### An explosion { #an-explosion-needs-the-component-on-the-parent-ability }

The **ability** must have an `ExplosionComponent` among its components. Without it nothing explodes, and the error is only in the console.

## See also

- [Register an entity](index.md)
- [Torn ground and marks](torn-ground.md): throw a piece of the ground
- [`WeaponTechniques`](../ability-base-classes/weapon-techniques.md)
