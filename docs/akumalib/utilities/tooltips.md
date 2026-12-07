# Tooltips

Ready-made advanced description lines for the ability screen, built on the base mod's `AbilityStat`.

## Explosion stats: `ToolTipHelper`

```java
.addAdvancedDescriptionLine(ToolTipHelper.getExplosionTooltips(power, size, damage))
```

Adds an "Explosion" heading followed by power, size and damage lines. Each line is skipped when its value is `0` or less.

!!! warning "The damage shown is the number you pass"
    An `AbilityExplosion` with `setStaticDamage` deals its value without the `x0.4` factor, so pass the real value here, not a scaled one. See [Damage](../core-concepts/damage.md#sources-the-factor-does-not-touch).

## Figures at the user's size: `SizeTooltips`

```java
.addAdvancedDescriptionLine(SizeTooltips.damageLine(name, 12.0F))     // or (name, min, max)
```

- `damageLine(name, min, max)` and `damageLine(name, damage)`: a kit's own damage line (a burst, a blow, a shot written by hand rather than by `DealDamageComponent`) with the real figure at the user's size, and an awakened fruit's x1.5 as a green bonus, as the base mod's damage line reads. Only for a hit dealt through `hurtTarget`, `AkumaSize.damage` / `hurt` / `damageOf` / `hurtOf`, a projectile or an `AbilityExplosion`: those carry both factors. A summon's blows, an attribute bonus or a fixed figure keep a plain `AbilityStat` line.
- `rangeLine(entity, ability, min, max, type)`: the range line at the user's size, or `null` when the size changes nothing (the base mod's own line is then the right one).

## Projectile damage after the factor: `AkumaAbilityHelper.getProjectileTooltipsScaled()`

`ProjectileComponent.getProjectileTooltips()` shows the raw damage of a projectile that uses `ModDamageSources.ability()`, 200 say, while the base mod's `x0.4` makes it 80. `getProjectileTooltipsScaled()` shows 80.

## One page a mode: `ModeTooltips`

The tooltip of an ability with ALT modes, as the base mod writes it (`GomuGomuNoPistolAbility.appendDescription`): one page per mode, opened on the mode in use, each page the mode's name, its text, then its own figures. The base mod's footer "(1/2) Press [key] to cycle between pages" and key turn the pages.

- `ModeTooltips.text(modId, id, lines...)`: the ability's description lines `lines` as texts, from the lang keys `registerDescriptionText` made.
- `ModeTooltips.pages(ability, player, tip, modes, title, text, lines)`: from the ability's `appendDescription`, with a function from each mode to its title, its text and its figures (the same lines the core's advanced description takes).

## Zone stats: `AwakenTooltipHelper`

```java
.addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
        AwakenTooltipHelper.getZoneRadiusTooltip(MAX_ZONE_SIZE),
        AwakenTooltipHelper.getEffectTickTooltip(EFFECTS_TICK_INTERVAL))
```

| Method | Shows |
|---|---|
| `getZoneRadiusTooltip(maxRadius)` | the largest radius the zone reaches, in blocks; since 6.1.0, at the size of the body reading it (a giant sees the 128 a written 64 becomes), a man's line untouched |
| `getEffectTickTooltip(ticks)` | how often the zone applies its effect, in seconds |

Both lines are skipped for a value of `0` or less.

## Library translation keys: `AkumaI18n`

The translation keys the library's own base classes and tooltip helpers use:

| Constant | Used by |
|---|---|
| `ABILITY_DESCRIPTION_STAT_NAME_EXPLOSION`, `_SIZE`, `_POWER` | `ToolTipHelper` |
| `ABILITY_DESCRIPTION_STAT_NAME_ZONE_RADIUS`, `_EFFECT_PULSE` | `AwakenTooltipHelper` |
| `MESSAGE_GROUND_ONLY` | `ensureOnGroundOrNotify`, when a ground-only technique is used in mid-air |
| `MESSAGE_MISSING_MATERIALS` | `CraftingAbility`'s default `message`, when the materials are missing |

The library ships their English text. Keys for your own fruits and abilities belong in your addon's lang file.

!!! warning "A key missing from the lang file shows raw"
    Registering a name supplies a default, but the client renders from the lang file: a key with no entry appears as the raw key in the tooltip, and nothing fails at build time.

## Damage source metadata the icons cannot show: `AkumaSourceTooltip`

*Since 2.9.0.* The base mod shows an ability's haki nature, source types and element (`setSourceHakiNature`, `setSourceType`, `setSourceElement` on the builder) as a row of small icons after its name, and nothing else. A value with no texture is **not drawn**: the elements `SLIME`, `RUBBER`, `RUST`, `GRAVITY` and the type `INDIRECT` (and `AIR` before 2.11.0, which now has its icon: see [Fixes to the base mod](base-mod-fixes.md#the-wind-element-icon)). They still change the fight, so say it in words:

```java
.addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE,
        CooldownComponent.getTooltip(COOLDOWN),
        DealDamageComponent.getTooltip(DAMAGE),
        AkumaSourceTooltip.iconless(),                  // "Source Indirect", read from the core
        AkumaSourceTooltip.pierces(true, true))         // "Pierces Armour, Logia"
```

| Method | Shows |
|---|---|
| `iconless()` | the core's icon-less element and types, read when the tooltip is drawn; skipped when every value has an icon |
| `pierces(armour, logia)` | flags applied at hit time (`addGlobalPiercing`, `bypassLogia`), which the metadata cannot carry |
| `describe(core)` | the `iconless()` text for a core, or `null` |

`SourceType.LOGIA_BYPASS` is read nowhere in the base mod and has no icon: declare the hit-time `bypassLogia()` and show it with `pierces(false, true)`.
