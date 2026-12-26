# Entities

AkumaLib provides five entity base classes a technique can spawn, and one for creatures that live in the world:

| Class | For | Page |
|---|---|---|
| `BoomerangProjectile` | a projectile that flies out, turns and comes back, hitting on both legs | [Projectiles](projectiles.md) |
| `TransmutationProjectile` | a projectile applying a transmutation effect whose duration depends on Doriki | [Projectiles](projectiles.md) |
| `TornadoEntity` | a funnel that pulls things in, tears up blocks, and can be steered | [Tornadoes](tornadoes.md) |
| `DecoyEntity` | a copy of a player that stands in his place and draws the monsters to it | [Decoys](decoys.md) |
| `HoldingSphereEntity` | a sphere that closes over a body and holds it while its air runs out | [Holding spheres](holding-spheres.md) |
| `CatchableCreature`, `CatchableFlyingCreature` | a small creature that flees players and is caught with a tool rather than killed | [Catchable creatures](creatures.md) |

The library ships **no entity type, model or renderer** for them: each addon registers its own subclass and draws it the way its fruit looks.

Two entities are ready to spawn as they are, registered and drawn by the library:

| Class | For | Page |
|---|---|---|
| `TornGroundEntity` | a mass of real ground torn out, carried over its owner's head, thrown, burst on what it meets | [Torn ground](torn-ground.md) |
| `GroundMarkEntity` | a circle on the ground: a blow's mark, a puddle or another zone that acts on who stands in it | [Ground marks](ground-marks.md) |

Six wild beasts are ready to spawn too, registered, drawn and animated by the library, and kept by an addon's `BeastKeeper` if it wants them for its own: the Sphinx, the Basilisk, the Manticore, the venomous spider, the puzzle scorpion and the white wolf ([Shared beasts](beasts.md)).

NPCs of an addon get their look from the library:

| Helper | For | Page |
|---|---|---|
| `LookSet`, `AkumaLooks`, `AkumaNpcRaces` | skins generated from grey layers, an NPC drawn into a race | [NPC looks](npc-looks.md) |
| `NpcArmour`, `NpcBack` | flat clothes drawn whole on an NPC, a cape on its back through Curios | [NPC clothes](npc-armour.md) |

One model is ready to draw from your own renderer, its layer registered and its texture shipped by the library:

| Class | For | Page |
|---|---|---|
| `DragonThirteenModel` | Dragon Number Thirteen of Punk Hazard, animated on its age with roar and strike weights, translucent for a phantom | [Dragon Number Thirteen](dragon-thirteen.md) |

Two goals are ready to use:

| Class | For | Page |
|---|---|---|
| `WalkOntoGoal` | a mob that walks onto one block after another, and waits and tries again when its way is shut | [Walking onto blocks](walking-onto-blocks.md) |
| `HitAndRunGoal` | a fighter on the ground that strikes, goes some blocks off, and comes back | [Strike, leave, come back](hit-and-run.md) |

To keep an NPC from punching in the middle of its techniques: [No punch in the middle of a technique](held-melee.md).

## Registering an entity

Every entity your addon spawns needs four things. Forgetting one fails in a different way each time.

### 1. The entity type

`AkumaRegistry` builds and registers the type:

```java title="MyEntities.java"
public static final RegistryObject<EntityType<MyBoneProjectile>> BONE =
        MyRegistry.REGISTRY.registerEntityType("Bone",
                () -> AkumaRegistry.<MyBoneProjectile>createProjectileType(MyBoneProjectile::new)
                        .build("mymod:bone"));
```

!!! note "Spell out the type witness"
    `AkumaRegistry.<MyBoneProjectile>createProjectileType(...)` names the entity type explicitly, as the addons built on AkumaLib do. It keeps the builder's type from depending on what the compiler can infer through the supplier lambda.

| Builder | Tracking settings | Default size |
|---|---|---|
| `AkumaRegistry.createProjectileType(factory)` | range 64, velocity updates every tick | `0.75 x 0.75` |
| `AkumaRegistry.createEntityType(factory[, category])` | same | `0.6 x 1.8` |
| `AkumaRegistry.createMobType(factory, category)` | same, for a `Mob` | `0.6 x 1.8` |

### 2. The deferred register on the bus

```java
MyRegistry.REGISTRY.ENTITY_TYPES.register(modEventBus);
```

!!! warning "Easy to miss on the first entity"
    An addon with no entity so far may never have attached `ENTITY_TYPES`. The type then never registers, silently.

### 3. Two constructors

```java
// used by the game to load the entity from a save or a packet
public MyBoneProjectile(EntityType type, Level level) {
    super(type, level);
}

// used by your ability to fire it
public MyBoneProjectile(Level level, LivingEntity thrower, IAbility ability) {
    super(MyEntities.BONE.get(), level, thrower, ability);
}
```

The first is mandatory: it is the factory the entity type calls. Use the raw `EntityType` in its signature.

### 4. A renderer, and a layer definition for a custom model

```java
// client-side, on the mod event bus
modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) ->
        event.registerEntityRenderer(MyEntities.BONE.get(), MyBoneRenderer::new));

modEventBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
        event.registerLayerDefinition(MyBoneModel.LAYER_LOCATION, MyBoneModel::createBodyLayer));
```

!!! danger "A model whose layer definition is not registered crashes"
    `bakeLayer` on a layer that never reached `RegisterLayerDefinitions` is a crash when the renderer is built, not a silent fallback. Every custom model needs its layer registered.
