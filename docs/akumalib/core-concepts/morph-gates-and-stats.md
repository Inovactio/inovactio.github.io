# Morph gates and stats

Two small classes for Zoan fruits, and any fruit with a morph: `MorphGates` locks a technique to a form, and `MorphStats` declares a form's attributes.

## Locking a technique to a form: `MorphGates`

A technique that only makes sense in one form needs a use condition. `MorphGates.requiring` builds it as a constant, next to the morphs it names:

```java title="MyGates.java"
public class MyGates {

    public static final Ability.ICanUseEvent WALK_POINT =
            MorphGates.requiring(MyMorphs.WALK_POINT);

    public static final Ability.ICanUseEvent EITHER_POINT =
            MorphGates.requiring(MyMorphs.HEAVY_POINT, MyMorphs.WALK_POINT);
}
```

Then, in the ability's constructor:

```java
this.addCanUseCheck(MyGates.WALK_POINT);
this.addContinueUseCheck(MyGates.WALK_POINT);
```

The gate passes while the user is in **any one** of the morphs given. Pass the registry objects themselves: `RegistryObject` is a `Supplier`, and the morphs are only resolved when the check runs.

!!! warning "Add the gate on continue as well as on use"
    `addCanUseCheck` only gates the key press. `addContinueUseCheck` is what ends a held, charged or continuous technique when the user **drops out of the form** mid-use. Without it, a player who leaves the form keeps holding a grab or keeps a bonus that belongs to a body they no longer have.

!!! tip "Gates compose"
    `Ability.ICanUseEvent` carries the base mod's `and`, `or` and `not`, so a gate combines with any other condition:

    ```java
    this.addCanUseCheck(MyGates.WALK_POINT.and(MyHelper::requiresDaylight));
    ```

`requiring()` with no morph, or with a `null` one, throws immediately. An empty gate would otherwise only surface as an ability nobody can use.

### Greyed on the bar

A technique given a form gate is greyed on the ability bar while its form is not on. There is nothing to write: `addCanUseCheck` sees the gate.

For any other condition (another technique that must be on, a summoned creature that must be out), hand the same check to `GreyedSlots`:

```java
Ability.ICanUseEvent needsGiant = (entity, ability) -> isGiant(entity) ? Result.success() : Result.fail(MESSAGE);
this.addCanUseCheck(needsGiant);
GreyedSlots.unless(this, needsGiant);
```

The check is asked on the client, every frame the bar is drawn. It must answer from what the client knows (a morph, an effect, a synced ability, an entity it can see) and change nothing. A cooldown or a disabling is still drawn over the grey.

A gate combined with `.and(...)` or `.or(...)` is a new check and is not greyed by itself: hand the combined check to `GreyedSlots.unless`.

**Feet on the ground** needs no check of its own: `AkumaUseChecks.ON_GROUND` asks the game's `onGround()` (the bed of a lake passes, swimming does not) and says AkumaLib's "You must be on the ground" message.

**The grey instead of the message** (*since 6.7.0*): `GreyedSlots.silentlyUnless(this, check)` adds `check` as a use check of its own, asked before the technique's others, and greys the slot while it refuses. A press then fails in silence, for a failed press's cooldown. The check fails with a null message; do not also add it with `addCanUseCheck`.

```java
GreyedSlots.silentlyUnless(this, (entity, ability) -> isLit(entity) ? Result.success() : Result.fail(null));
```

**Rain or a storm cloud near** (*since 6.9.0*): `TechniqueClouds.rainOrCloudNear(entity, ability, range)` is true when rain falls on the user (open sky, as the game's own "in rain") or when a technique cloud's centre is within `range` blocks across (grown with the user's size), at any height up to twice the range. A cloud is an entity whose type is in the tag `akumalib:technique_clouds` (the base mod's Weather Cloud and Mirage Cloud; an addon adds its own, with `"required": false` entries so one wrong id does not empty the whole tag), or a body an addon declares with `TechniqueClouds.addCarrier(predicate)` (a storm dragon). It reads only what the client sees, so it greys a slot:

```java
Ability.ICanUseEvent stormy = (entity, ability) -> TechniqueClouds.rainOrCloudNear(entity, ability, 24.0D)
        ? Result.success() : Result.fail(Component.translatable("ability.mymod.needs_storm"));
this.addCanUseCheck(stormy);
GreyedSlots.unless(this, stormy);
```

## Declaring a form's attributes: `MorphStats`

A morph ability's stats used to take three declarations per attribute: a field, a line wiring it into the `ChangeStatsComponent`, and the modifier itself. `MorphStats` knows the UUID, attribute and default operation of each stat, so only the number is left:

```java title="MyWalkPointAbility.java"
public MyWalkPointAbility(AbilityCore<MyWalkPointAbility> core) {
    super(core);
    MorphStats.on(this.statsComponent, INSTANCE, "My Walk Point")
            .movementSpeed(0.55)
            .punch(4.0)
            .armor(3.0)
            .jump(1.8)
            .fallResistance(2.5);
}
```

Call it from the constructor. Each method applies its modifier immediately, so there is no final call to forget.

### Available stats

`health`, `healthPercent` (below), `movementSpeed`, `armor`, `armorToughness`, `punch`, `attackSpeed`, `blockReach`, `entityReach`, `stepHeight`, `knockbackResistance`, `fallResistance`, `toughness`, `jump`, `regenRate`, `swimSpeed`, `miningSpeed`, `friction`, `gravity`, and `custom(...)` for any other attribute, including one from your own registry.

### Operations

Each stat has a default operation, chosen from how existing forms use it:

| Stat | Default operation |
|---|---|
| `health` | `MULTIPLY_TOTAL` |
| `movementSpeed` | `MULTIPLY_BASE` |
| every other stat | `ADDITION` |

Every stat also has a two-argument form taking the operation explicitly:

```java
.movementSpeed(0.3, Operation.MULTIPLY_TOTAL)
```

!!! warning "Check the operation when migrating an existing form"
    The defaults match the common case, not every case. Several stats are used with more than one operation across existing addons. When you move a hand-written stat block to `MorphStats`, compare the **operation** as well as the number: a silently changed operation is a balance change.

### Stats that only apply some of the time

`onlyWhile` makes every stat set **after it** conditional:

```java
MorphStats.on(this.statsComponent, INSTANCE, "My Heavy Point")
        .armor(3.0)                       // always
        .onlyWhile(this::isDigging)
        .movementSpeed(1.5)               // only while digging
        .jump(3.0);                       // only while digging
```

Pass `null` to go back to unconditional stats.

### Fixed and percent health on one form

`healthPercent` adds a percent of max health on top of `health`:

```java
MorphStats.on(this.statsComponent, INSTANCE, "My Dragon Point")
        .health(30, Operation.ADDITION)
        .healthPercent(0.5);   // (base + Doriki + 30) x 1.5
```

The base mod's component keeps one modifier per attribute, so this one is held by the form's continuity instead: on when the form starts, off when it ends (a lost fruit, a removed ability and a death end it too), put back by the form's tick after a reload. It follows `onlyWhile` like the other stats, keeps the share of current health at each change, and has its own "Max Health x1.5" line in the tooltip. The ability needs a continuity, as every `MorphAbility` has.

!!! note "One modifier per attribute"
    A `ChangeStatsComponent` holds a single modifier per attribute. Two techniques that want different bonuses on the same attribute at the same time need separate components or separate forms, not two `movementSpeed` calls.

## A form given as data: `DataMorphInfo`

Most forms are only data: a texture, a box, eyes, a shadow. `DataMorphInfo` holds that data and answers the base mod's `MorphInfo` methods with it. Its name is its ability's (`new DataMorphInfo(MyAbility.INSTANCE)`) or a translation key's (`new DataMorphInfo("morph.mymod.gold_gauntlet")`). Whatever is not given keeps the base mod's default.

```java
// Measured on the animated envelope: the gauntlet swings out of the box as the arm does.
private static final EntityDimensions STANDING = EntityDimensions.scalable(0.6F, 1.8F);
private static final EntityDimensions CROUCHING = EntityDimensions.scalable(0.6F, 1.5F);

public static final RegistryObject<MorphInfo> GOLD_GAUNTLET = registerMorph("gold_gauntlet",
        () -> new DataMorphInfo(GonBombaAbility.INSTANCE)
                .texture(new ResourceLocation(MODID, "textures/models/morphs/gold_gauntlet.png"))
                .box(STANDING, CROUCHING)
                .shadow(0.5F)
                .partial());
```

| Setter | Base mod method | Not given |
|---|---|---|
| `texture(rl)` | `getTexture` | `null` |
| `box(standing, crouching)`, `box(both)` | `getSizes` | `null`: the body's own box |
| `eyes(standing, crouching)` | `getEyeHeight`, through `MorphEyes.of` | `MorphEyes.OWN` |
| `shadow(f)` | `getShadowSize` | `-1` |
| `zoom(d)` | `getCameraZoom` | `0` |
| `cameraRise(d)` | none: AkumaLib's own, see [below](#a-beast-whose-back-hides-what-it-aims-at) | `0`: the game's camera |
| `scale(f)` | `preRenderCallback`: the model drawn `f` times as big (the box does not follow) | none |
| `hidesArm(side)`, `hidesArms()`, `hidesLeg(side)`, `hidesLegs()` | `preRenderCallback`: the player's limb and its sleeve are not drawn | none |
| `partial()` | `isPartial` | `false` |
| `noMount()` | `canMount` is false | `true` |

A form with real logic (a rider's seat, armour fitted to its parts, a pose of its own) keeps its class and extends `DataMorphInfo`: it gives its data in its constructor and overrides only the logic. An override of `preRenderCallback` calls `super` first to keep the scale and the hidden limbs.

```java
public class EagleFlyMorphInfo extends DataMorphInfo {
    public EagleFlyMorphInfo() {
        super(EagleFlyPointAbility.INSTANCE);
        this.texture(TEXTURE).box(STANDING, CROUCHING).eyes(1.1F, 0.9F).shadow(0.8F).zoom(4.0D).scale(1.3F).noMount();
    }

    @Override
    public void positionRider(LivingEntity entity, Entity passenger) {
        // its own logic
    }
}
```

!!! note "The box and the eyes are the form at SIZE 1"
    `FormSizes`, `KeptForms` and AkumaLib's size code read `getSizes` and `getEyeHeight`. Copy a form's numbers onto `DataMorphInfo` as they are, never worked out again.

!!! tip "A box that depends on the wearer"
    A form with another box on some bodies (an awakened one, slimmer) overrides `getSize(LivingEntity, Pose)`, for the poses `getSizes` names. Never change it in `EntityEvent.Size` alone: the game asks `getDimensions(pose)` whether the body fits, and a box wider there than in the world makes it crawl against every block, and `BigFormsStand` lift it over.

## A beast whose back hides what it aims at

*Since 7.4.0, on 1.21.1 only.* From behind, the game puts the camera in line with the eyes: a man's head hides little, a beast's back hides everything in front of it. `cameraRise(d)` puts the camera `d` blocks over the eyes, for a man in the form (his size is counted over it, as for `zoom`).

- **The middle of the screen stays on what a technique meets.** The game draws no crosshair in the third person, and techniques leave from the eyes: the camera leans down to the block or the body the eyes look at, near or far. It does so at a held-back speed (40 degrees a second, 90 toward a body), so a tree or a foe that only crosses the look does not swing the view. A body that is not visible is not given away. The beast's own boxes are looked through.
- **Ceilings and walls.** The camera goes up with the game's own eight rays, then back from there, and never into a block. Under a ceiling it goes up only as far as leaves it three quarters of its place behind the body; with a wall close behind, it comes down with it.
- **Untouched**: the first person, the view from the front, a body burrowing through the ground, a player looked through, every form that does not ask.

The base mod's `getCameraHeight` looks like the same thing but does nothing in 0.11.1: the offset it adds is thrown away.

## A body in another matter

A full morph that is the user's own model in a skin worked out from his own, bigger or not: a giant of stone, a coat of metal. `MatterBodyMorphInfo` carries the one scale to the render, the box, the eyes, the shadow and the camera, and takes its name from the ability it belongs to.

```java
public static final RegistryObject<MorphInfo> STONE_GIANT = registerMorph("stone_giant",
        () -> new MatterBodyMorphInfo(2.5F, entity -> StoneSkins.of(entity), StoneGiantAbility.INSTANCE));
```

- Give the skin as a lambda, not as `StoneSkins::of`: the skin class is a client class, and a method reference is resolved where the morph is registered, on a dedicated server too.
- A body bigger than a man takes no seat. `.mountsAtAnySize()` lets it.
- Register it with `MatterMorphRenderer(context, morph, model, slim, overlay)`: the base mod's `PlayerMorphRenderer` draws the first-person arm in the player's own skin, this one draws it in the morph's texture and its overlay (null for none).

### Eyes of a form with its own box

The base mod gives a form's eye height for every pose while the box follows the pose: eyes named for standing end up in the ceiling for a body that sleeps, swims or glides. `MorphEyes.of(entity, standing, crouching)` answers the form's eyes for those two poses and `MorphEyes.OWN` for the others. Use it in every `getEyeHeight` of a form that names its own sizes.

