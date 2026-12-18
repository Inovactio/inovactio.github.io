# Shared beasts

!!! note "AkumaLib 7.3.0, on 1.21.1 only"
    New in AkumaLib 7.3.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

*Since 7.3.0.* Six wild creatures are registered, drawn and animated by the library, ready to spawn as they are:

| Id | Creature | Moves |
|---|---|---|
| `akumalib:sphinx` | a giant lion with a man's face and wings, lying at its place until disturbed; boss bar, eight hitboxes | claw, charge, ground slam (breaks through the floor on the third blow on one spot) |
| `akumalib:basilisk` | a rooster before, a twenty-metre snake behind, brooding at its post; boss bar | bite, tail whip, cry |
| `akumalib:manticore` | a man-faced lion hunting in packs, repeating words over its head | claw, pounce |
| `akumalib:venomous_spider` | vanilla's spider, venomous | bite, leap (Poison I) |
| `akumalib:puzzle_scorpion` | a big round scorpion; two or three after one quarry join into a centipede | pincers, sting (Poison II), legs |
| `akumalib:white_wolf` | a white wolf in packs of `WhiteWolfEntity.PACK_SIZE` | bite, leap |

| Sphinx | Basilisk | Manticore |
|---|---|---|
| ![The Sphinx](../../mods/impel-down/mobs/sphinx.png){ width="240" loading="lazy" } | ![The Basilisk](../../mods/impel-down/mobs/basilisk.png){ width="240" loading="lazy" } | ![A Manticore](../../mods/impel-down/mobs/manticore.png){ width="240" loading="lazy" } |
| **Venomous spider** | **Puzzle scorpion** | **White wolf** |
| ![A venomous spider](../../mods/impel-down/mobs/venomous-spider.png){ width="240" loading="lazy" } | ![A puzzle scorpion](../../mods/impel-down/mobs/puzzle-scorpion.png){ width="240" loading="lazy" } | ![A white wolf](../../mods/impel-down/mobs/white-wolf.png){ width="240" loading="lazy" } |

The pictures are Impel Down's, whose beasts these are ([Impel Down's beasts](../../mods/impel-down/beasts.md)).

Each has its spawn egg (`akumalib:<id>_spawn_egg`, in the Spawn Eggs tab), its attributes and its spawn placement (on the ground, `Mob::checkMobSpawnRules`). Their moves are hidden base-mod abilities (`ability.akumalib.<move>`), each a cast of the charge component, so they scale with `SIZE` like any ability. A beast also roars at one out of its reach, heals slowly with nobody to fight, and leaps at a quarry up where no path leads (`BeastLeash`).

**No biome spawns them.** To put them in the world, use a [`creature_spawns`](writing-a-creature.md#spawning) file, a biome modifier, a structure's `SpawnPost`, or spawn them from code:

```json title="data/mymod/creature_spawns/white_wolves.json"
{
  "entity": "akumalib:white_wolf",
  "biomes": ["#minecraft:is_taiga"],
  "chance": 0.2,
  "group": { "min": 2, "max": 4 },
  "max_nearby": 8
}
```

## Wild

A beast is set down once, at its first spawn or first tick: where it stands becomes its home (`place()`), and it hunts within `leash()` blocks of it. Wild, it goes for whoever strikes it and for the players in survival or adventure within that reach (never on Peaceful), and its blows land on those only, never on its own kind. Its numbers are its type's attributes. It is saved with `BeastEnlisted`, `BeastPlace` and, kept, `BeastKeeper`.

## Kept

An addon that puts the beasts to work (guards of a building, pets) registers a `BeastKeeper` at mod construction. Each beast asks the keepers in turn as it is set down, and again as it is read from a save that names no keeper; the first that claims it keeps it from then on and is saved with it.

```java
public final class GuardBeasts implements BeastKeeper {
    public static final GuardBeasts INSTANCE = new GuardBeasts();

    @Override public ResourceLocation id() { return ResourceLocation.fromNamespaceAndPath("mymod", "guards"); }

    // set down in my dimension, or read back from my old saves
    @Override public boolean claims(WildBeast beast, @Nullable CompoundTag saved) {
        return saved == null ? beast.level().dimension() == MY_DIMENSION : saved.contains("MyOldKey");
    }

    // its target goals, in place of the wild ones (cleared first)
    @Override public void hunt(WildBeast beast, Class<?>... spared) {
        beast.targetSelector.addGoal(1, new HurtByTargetGoal(beast, spared));
        beast.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(beast, Player.class, 10, true, false, beast::inReach));
    }

    @Override public boolean foe(WildBeast beast, LivingEntity one) { return one instanceof Player; }

    // once, as it is set down: its side and numbers
    @Override public void enlist(WildBeast beast) {
        beast.getAttribute(Attributes.MAX_HEALTH).setBaseValue(400.0D);
        beast.setHealth(400.0F);
    }
}

// in your mod's constructor
BeastKeeper.register(GuardBeasts.INSTANCE);
```

A keeper may also give the beast its own `navigation`, choose which players are sent it (`seenBy`), and say the blocks its blows break come back by themselves (`mends`: there the Sphinx's slam breaks the floor as a temporary change, let through `NpcGriefing`; the `mobGriefing` rule still holds).

## Moving your own beasts here

An addon that had its own copy of one of these creatures keeps its worlds:

- Alias the old ids to the new ones on your `DeferredRegister`s before registration: the entity type, the spawn egg item and each move's ability (`register.addAlias(old, new)`).
- Rename the old saved keys: `WildBeast.renameSavedKey("MyOldPlace", WildBeast.PLACE)`.
- Claim the old saves in your keeper (`claims` gets the whole tag, before any key is renamed).

## Your own beast

Extend `WildBeast` for a beast of your own: call `hunt(MyBeast.class)` from the constructor, give each move a `BeastMove` registered with `BeastMove.register(yourRegistry, id, name, factory)`, and set its pose with `act(move, ticks)`. `BeastBar` gives a boss its bar, `BeastLeash.arm(mob)` its roar.
