# Helpers for abilities

## `IBladedHandsAbility`

*Since 2.11.0.* An ability that, while active, makes the user's bare hands count as a sword for the techniques that need
one (`AbilityUseConditions.requiresSword`, and `requiresMeleeWeapon` through it): sickle nails, scissor hands, blade
arms.

```java
public class MyClawsAbility extends PunchAbility implements IBladedHandsAbility {

    @Override
    public boolean hasBladedHands(LivingEntity entity) {
        return this.continuousComponent.isContinuous();   // the claws are out
    }
}
```

- The base mod does this for one ability only, Spar Claw, written into `requiresSword` by name; AkumaLib opens the same
  door to any **equipped** ability implementing the interface.
- As for Spar Claw, it holds **only with an empty main hand**. The hand stays empty, so everything a bare hand gets
  (`PUNCH_DAMAGE` above all) is kept.
- `IBladedHandsAbility.isActive(entity)` tells whether any equipped ability makes the entity's hands blades right now.

## `AbilityProgress`

*Since 3.1.0.* How far along an equipped continuous ability is, for a pose or a model that follows it. Either side.

```java
float t = AbilityProgress.fraction(entity, HornTossAbility.INSTANCE.get(), HornTossAbility.HOLD, partialTick);
float lift = AbilityProgress.riseFall(t, 0.4F);   // up over the first 40%, back down over the rest
```

`continueTime` gives the ticks (plus the partial tick), `fraction` the 0-1 share of a total, both -1 when the ability is not running; `riseFall` turns that into a 0-1-0 curve.

## `SharedCooldowns`

*Since 3.1.0.* Two abilities that share one cooldown, whoever registered them - an addon technique and a base mod one included, which an `AbilityPool` cannot bind:

```java
SharedCooldowns.link(JusshiganAbility.INSTANCE, ShiganAbility.INSTANCE);   // at mod construction
```

Every tick, for a player with both equipped, when one is cooling down and the other is idle, the other starts a cooldown for what the first has left. A held stance counts as busy: its own cooldown comes when it ends.

## `GatedUnlocks`

*Since 3.1.0.* The base mod asks a fruit's gated abilities (`setUnlockCheck`) only at a few moments, so a technique unlocked by learning something else waits for the next one. This asks again every 100 ticks for the players you name:

```java
GatedUnlocks.recheck(player -> MyHelper.hasFruit(player), MyTechniqueAbility.INSTANCE);
```

## `SixPowersTechniques`

*Since 7.2.0.* A fruit's own versions of the Six Powers: a Zoan's technique made out of a Rokushiki one with the animal body. It comes with the fruit only to a user who has learnt the Rokushiki technique it is built on (learnt from an instructor, see [taught arts](taught-arts.md)), goes when either is lost, and shares that technique's cooldown:

```java
// the variant's core
new AbilityCore.Builder<>(id, name, AbilityCategory.DEVIL_FRUITS, MyVariantAbility::new)
        .setUnlockCheck(SixPowersTechniques.afterSixPowers(MyFruit::hasFruit, ShiganAbility.INSTANCE))
// one family per Rokushiki technique of the kit: the variants made from it, and itself
public static final CooldownFamily SHIGAN = CooldownFamily.of(MyVariantAbility.INSTANCE, ShiganAbility.INSTANCE);
// in the variant's constructor
this.addCanUseCheck(MyEvents.SHIGAN::free);
this.addCanUseCheck(SixPowersTechniques.knowsSixPowers(ShiganAbility.INSTANCE));
// at its cast, with the cooldown it starts
MyEvents.SHIGAN.spend(entity, this, cooldown);
// once, at mod construction
SixPowersTechniques.recheck(MyFruit::hasFruit, MyVariantAbility.INSTANCE);
```

- `afterSixPowers(hasFruit, base)` (or `(hasFruit, first, second)` for a technique built on two) is the unlock check: the fruit, and the base technique unlocked. The base mod gives the variant when it passes and takes back what it gave when it no longer does.
- `recheck` asks it again every 100 ticks (`GatedUnlocks`), for the fruit's users and for whoever still holds a variant: learning the base technique gives the variant within 5 s, losing the fruit or the base technique takes it.
- `knowsSixPowers(base)` is for NPCs: the base mod hands a fruit's NPC every technique of the fruit, so the variant is used only by an NPC that knows the base technique (drawn by the captains' and notorious NPCs' Rokushiki draw, or given by its kit).
- The family (`CooldownFamily`) is the kit's: `free` refuses the variant while the base technique or another variant runs or cools down, `spend` puts the others on cooldown at the cast, and `SharedCooldowns` copies a player's running cooldown to the others every tick. An NPC has `free` and `spend` only.

## `FruitInjectionHelper`

*Deprecated since 7.1.0, to go in a major version: no addon uses it.*

Adds abilities to, or removes them from, a Devil Fruit's list of ability cores, including a fruit the base mod owns:

```java
FruitInjectionHelper.appendAbilities(fruit, MyExtraAbility.INSTANCE.get());
FruitInjectionHelper.removeAbilities(fruit, SomeAbility.INSTANCE.get());
```

- `appendAbilities` skips a core already on the fruit and ignores `null` entries.
- Both change the fruit item's own list in place and print what they changed to the console.

!!! warning "Call it once the fruit exists, and test it in game"
    The fruit is an item instance, so it has to be registered before you can pass it, and the abilities you add have to be registered too. Neither addon built on AkumaLib uses this helper today, so check in game how players who already ate the fruit are affected before relying on it.

## `VisualBolts` (*since 6.9.0*)

`VisualBolts.strike(level, at)` drops the game's lightning bolt on `at` for the eyes and ears only: its flash and its
thunder, no fire, no harm, and no block changed. The game's own visual bolt (`setVisualOnly(true)`) still powered the
lightning rod under it and scraped the copper it fell on, past any protected area; `LightningBoltVisualMixin` holds
both back for every visual bolt. For a technique that strikes with its own damage and wants the bolt drawn over it.
Returns false when no bolt could be made.

## `GuardBreaks`

The base mod has no guard break: in `GuardAbility.onHurtEvent` a "break" only means one hit is not reduced, and the
guard keeps running. `GuardBreaks.breakGuard(breaker, target, lockTicks)` (server side) breaks it for a blow that must:

- a running `GuardAbility` (Tekkai, Soap Defense, ...) is stopped, and every guard ability the target holds is locked
  for `lockTicks` (`AbilityHelper.disableAbilities`), on players and NPCs alike;
- a player's raised vanilla shield goes on vanilla's own shield cooldown (5 s, as an axe does).

```java
// Before the hit: a guard only reduces a blow while it runs, so the blow then lands whole.
boolean broke = GuardBreaks.breakGuard(user, target, 80);   // 4 s
this.dealDamageComponent.hurtTarget(user, target, DAMAGE);
```

It returns whether a guard was broken; a target that was not guarding is untouched. Each break posts a
`GuardBreakEvent` (`com.inovactio.akumalib.api.events.combat`, not cancellable) with the target, the breaker (may be
null) and the lock time, for a kit that reacts to it.

- Only `GuardAbility` guards: the base mod's Guard Point forms and Sables Guard are other classes, left alone.
- A guard whose break limit is 0 (Tekkai's heavy guard, every simple `GuardValue`) is broken too: that limit resists
  being out-damaged, and this interrupts rather than out-damages.
- The guard is detected silently: the base mod's `isGuardBlocking` and `isShieldBlocking` play the guard sound.
- A second break while the lock still has more than half its time left does not lengthen it.
- No reach and no damage: the size of the user plays no part.

## `CutResistantBody`

*Since 7.3.0.* One rule for a body that is hard to cut, and for what cuts through it, so that every addon's hard bodies
and every addon's blades meet the same way. The power declares the body while it holds, every tick or every few:

```java
CutResistantBody.hold(user, CutResistantBody.Guard.of(0.3F), 2);                              // cuts deal x0.3
CutResistantBody.hold(user, CutResistantBody.Guard.of(0.0F).heavyAt(18F).through(0.5F), 2);  // a full guard
CutResistantBody.hold(user, CutResistantBody.Guard.of(0.3F).hakiOnly(), 2);                   // only Haki cuts it
```

- **A cut** (`isCut`): a blow of the base mod's slash type, a blade in the main hand of the one who strikes (item tag
  `akumalib:blades`: swords and axes; a pack adds its own), or bare hands made blades (`IBladedHandsAbility`). The hand
  is read off the direct attacker: an arrow shot by a swordsman is no cut.
- **A cut gets through** when it carries Armament Haki (`carriesArmament`: hardening, imbuing or advanced Armament on,
  and a blow the base mod gives that Haki's bonus to), or when it is **heavy**: at least `heavyCut` real HP as it leaves
  the attacker (12 by default: a great sword technique of the base mod, a netherite sword's critical), measured before
  the body's share and before armour, a player's weak swing counted as weak. A cut that gets through deals `through`
  (whole by default).
  `realDamage(body, source, amount)` (*since 7.4.0*) is that figure, for any blow: what a body with no armour would lose to it, the
  strength of a bare hand and the Haki bonus counted, whether or not the base mod has already written on the source.
  One figure comes later: a `PunchAbility`'s own (Spar Claw), which the base mod writes in its own
  `LivingIncomingDamageEvent` listener (NORMAL) in place of the plain hit's. The body waits for it: a hit of the hand by
  someone with a technique running that acts on hits is decided at LOW, every other cut at HIGH. Asked before NORMAL,
  `realDamage`, `cutsThrough` and `factor` read such a blow as the plain hit.
- **Other blows** (fists, blunt weapons, arrows, fire, falls) are not touched.
- A full guard (x0) stops the blow before the base mod deals anything. A guard broken by `GuardBreaks` drops the
  declaration: the breaking blow lands.
- Questions: `guard(body)`, `factor(body, source, amount)` (the share a blow would deal), `cutsThrough(...)`. Each cut
  that meets such a body posts a `BodyCutEvent` (`api.events.combat`, not cancellable) with its share and whether it got
  through: a spark on a stopped cut, another sound on one that passes.
- Players and NPCs alike, as attacker and as defender. The threshold is in real HP: the size of neither side plays a part.
- Not a state of matter: a body of steel also holds `AkumaStates.METAL`. The base mod's `SlashDamageImmunityAbility`
  is left as it is.

## `BareHand`: a held sword adds nothing to a cut of the body or of the fruit

*Since 7.4.0, on 1.21.1 only.* The base mod adds the damage of a held sword to every cut of a technique, for a player and an NPC alike; the `INDIRECT`
type does not prevent it. A technique that cuts with claws, needles or blades of its fruit deals its blow through
`BareHand`:

```java
if (BareHand.strike(user, () -> this.dealDamageComponent.hurtTarget(user, target, damage))) {
    // it landed
}
// a projectile, whose source the base mod makes anew at each hit
BareHand.strike(this.getOwner(), () -> super.onHitEntity(hit));
```

- The hand is empty for the length of the blow, and holds the same stack again before anything else runs.
- The blow stays a cut: `CutResistantBody` and the base mod's `SlashDamageImmunityAbility` still answer it.
  `TechniqueSource` leaves the sword out too, but it takes the cut type away.
- What the blow puts in that hand meanwhile (a kill's reward straight into the bag) finds another place, or the ground.
  A player killed by a blow sent back at that moment drops the sword with the rest.
- Only a sword leaves the hand. A technique made with the weapon does not use this.

## Small helpers moved from Missing Missing no Mi (4.4.0)

| Class | What it is for |
|---|---|
| `TechniqueSource` | a damage source of an ability that leaves out the fist, cut and blunt types, so the base mod adds neither the punch nor the held weapon to it |
| `Techniques` | `isRunning(entity, core)` and `endDash` |
| `Smash` | breaking through blocks by the base mod's own pipeline; `mayGive` tells on either side whether it would take that block |
| `Holds` | carrying a held body beside its holder, never into blocks |
| `SparedFalls` | `spare(entity, ticks)`: the next fall within that time does not hurt |
| `PanelWalls` | raising a wall of panel entities in front of a body (the ability around it: `WallAbility`); a body of another size raises a man's wall grown by its size around its feet, 48 blocks wide at most |
| `GroundLayers` | laying a temporary layer on the ground of each column of an area |
| `CooldownFamily` | abilities that share one cooldown and cannot run together |

## `AbilityIdList`: a list of abilities a data pack can change

*Since 7.4.0, on 1.21.1 only.* An addon's rule that spares or picks some techniques keeps their ids in a data file, as AkumaLib's own `size_exempt` does:

```java
private static final ResourceLocation SPARED_FILE = ResourceLocation.fromNamespaceAndPath("mymod", "tags/abilities/spared.json");
private static volatile Set<ResourceLocation> spared = Set.of();

@SubscribeEvent
public static void addReloadListeners(AddReloadListenerEvent event) {
    event.addListener(new AbilityIdList(SPARED_FILE, ids -> spared = ids));
}
```

The file is written as a tag (`{"values": ["mymod:my_ability"]}`) and read as one, every data pack's in order, at each data
reload. Server side only: tell the clients yourself if they need it.
