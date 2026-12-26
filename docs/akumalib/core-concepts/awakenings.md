# Awakening abilities

An awakening ability is a technique a Devil Fruit gives once it is awakened. Mark yours, and the library shows them apart:

- **their own tab** in the abilities screen, "Awakening", right after Devil Fruit. Its picture is the player's fruit outlined in gold light. The tab only appears once the player has one unlocked;
- **off the fruit's tooltip**: hovering a Devil Fruit in the inventory lists its base kit only;
- **a line "Awakening"** under the ability's name in its tooltip.

```java
// your mod's common setup, on both sides
Awakenings.mark(MyAbilities.MY_AWAKENED_ABILITY, MyAbilities.MY_AWAKENED_FORM);

// the ability's core: an ordinary Devil Fruit ability, unlocked by the awakened fruit
new AbilityCore.Builder<>("My Awakened Ability", AbilityCategory.DEVIL_FRUITS, MyAwakenedAbility::new)
        .setUnlockCheck(user -> Awakenings.canUnlock(user, ModFruits.MY_FRUIT))
```

`Awakenings.canUnlock(user, fruit)` is true when the user ate that fruit and his fruit is awakened. The base mod answers no for everybody while its "Enable Awakenings" server option is off, which is its default.

!!! danger "Keep the category `DEVIL_FRUITS`"
    `Awakenings.CATEGORY` exists for the screen's tab only: never build an ability with it. Twelve systems of the base mod read the category `DEVIL_FRUITS`: Seastone and handcuffs, nets, Kairoseki bullets, water, `/remove_df`, one fruit per world, progression. An ability in another category escapes Seastone and outlives the loss of its fruit.

!!! warning "Mark in the common setup, not when adding to the fruit"
    The base mod adds abilities to a fruit (`ModifyDevilFruitEvent`) only when a server starts. A client playing on a dedicated server never sees that event: an ability marked there would have no tab on his screen.

Only the display changes. The gameplay systems see a marked ability exactly as an unmarked one.

## An awakened fruit hits harder

Once a player's fruit is awakened (and "Enable Awakenings" is on), **the damage of his own fruit's Devil Fruit abilities is x1.5**, for every fruit and every mod: the base mod's, Missing's, InoFruits', Awaken's. Nothing to write in the addon.

- **Whose:** an ability of the category `DEVIL_FRUITS` listed in the user's own fruit (`AkumaNoMiItem.getRawRegistryAbilities`). Never a fighting style, Haki, a race's, a weapon's or an item's ability, nor another fruit's ability the user got another way (a Nomi Nomi infusion, a command), nor a **marked awakening ability**: those are already made for the awakened fruit.
- **A mode an awakening turns into a technique**: a fruit's own ability that becomes an awakening technique only for a while - Awaken's Dawn Pistol is the base mod's Pistol in its Gear 5 mode - is marked with `Awakenings.markWhile(ability, instance -> condition)`. While the condition holds for that instance, `damageFactor(user, ability)` leaves the x1.5 out, on every path that reads it (hits, shots, explosions, tooltips). The tabs and the fruit's tooltip keep the ability where it is; `isAwakeningNow(ability)` answers for one instance.
- **What:** every hit through `DealDamageComponent.hurtTarget`, `AkumaSize.damage` / `hurt` / `damageOf` / `hurtOf`, every shot (through `ProjectileComponent`, or grown when it joins the world by `SizeProjectiles`), and the damage of every explosion (`AbilityExplosion`; its radius is the size's only). AkumaLib's `TornGroundEntity` and `HoldingSphereEntity` too. The punch of every `PunchAbility`: what `getPunchDamage()` gives the blow, whichever subclass answers it, and its `Punch Damage` line shows the bonus in green (`4.8 (+2.4)`). A kit no longer multiplies its own `getPunchDamage()` by the factor: it would be x2.25.
- **On top of the size:** the two multiply (a giant x4, awakened: x2 x1.5 = x3). The size's exempt list (`akumalib:size_exempt`) and `sizeInPvp = false` leave the awakening alone: it is not the size.
- **The tooltip** shows it as a green bonus in brackets, as the base mod shows its bonuses: `Damage: 4 (+2)`, the size inside the figure (`Damage: 8 (+4)` for the giant). The bonus is the MUL bonus `SizeBonuses.AWAKENED_ID` ("Awakened") on the ability's `DealDamageComponent` and `ProjectileComponent` damage managers, put on each tick with the size's.
- **Every damage line reads it from the user**, not from the managers: an ability the abilities screen shows unequipped is a fresh instance the tick never reached, and many abilities print `DealDamageComponent.getTooltip` with no `DealDamageComponent` behind it. The base mod's shot line gets the managers filled when the screen builds a tooltip, and its bonus is taken at x0.4 like its figure (it read 2.5 times too big).
- **A kit's own damage stat** (a burst, a total, a blow written by hand) uses `SizeTooltips.damageLine(name, damage)` (or `(name, min, max)`) instead of a bare `AbilityStat.Builder`: the real figure at the user's size, the x1.5 in green. Only for a hit that goes through one of the paths above; a summon's own attack, an attribute bonus (`+X` punch), a multiplier or damage taken keep a plain line.
- **The factor** is the server config's `[awakenedFruits] awakenedDamage` (1.5; 1 turns it off).

```java
float factor = Awakenings.damageFactor(user, ability); // 1.5 for the awakened fruit's own ability, else 1
```

A hit a kit deals by hand with its own factor (`AkumaSize.factorFor(..., Family.DAMAGE)`, `AkumaSize.factorOf`, `AkumaSpawnSize.factor`) does not get it: multiply by `Awakenings.damageFactor(user, core)` too, or go through `AkumaSize.damageOf`.

## Tooltip lines: the awakened number in gold

*Since 7.4.0, on 1.21.1 only.* `AwakenedLines` writes the lines of a kit: a man's number, or the awakened one in gold for a reader whose awakened fruit gives that ability. A number the awakening leaves alone stays plain.

```java
.addAdvancedDescriptionLine(AwakenedLines.cooldown(200), AwakenedLines.damage(12, 18),
        AwakenedLines.range(6, 10, RangeComponent.RangeType.LINE), AwakenedLines.stat(HITS, 3, 5, null))
```

`either(base, awakened)` takes two lines written elsewhere, `awakenedOnly(line)` one that the awakening alone brings. A kit with labels of its own extends the class, its static methods come along. **Times are in ticks**, damage in the HP the blow takes.

AkumaLib already adds the awakened factor to the base mod's damage lines ("+half", in green): `damage(base, awakened)` is for a technique whose own damage changes.

## A Logia awakening that reshapes the land

The awakening of a Logia may change the land for good: a forest, a swamp, a desert. Server owners get **one setting for every such fruit, in every addon**:

```toml
[awakenedFruits]
	logiaAwakeningTerrain = "PERMANENT"
	logiaAwakeningTerrainFruits = ["inomissing:mori_mori_no_mi=TEMPORARY"]
```

| Value | What the technique leaves |
| --- | --- |
| `PERMANENT` (default) | the land stays changed, biome included |
| `TEMPORARY` | every block and the biome come back when it ends |
| `OFF` | it cannot be used |

`logiaAwakeningTerrainFruits` gives a fruit its own answer: its item id, `=`, a mode. The last line for a fruit wins; a line that reads wrong is skipped.

The addon asks at each cast, and refuses the cast when off:

```java
LogiaTerrain mode = LogiaTerrain.of(MyItems.MY_LOGIA_NO_MI.get());
```

The work itself, the land spreading in tiers and kept or given back, is [`LogiaTerrainSpread`](../ability-base-classes/logia-terrain.md). Today it is used by Missing Missing no Mi's Mori Mori no Mi (Daishinrin) only.
