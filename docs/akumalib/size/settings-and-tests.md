# Size settings and tests

## Settings

| Setting (`[sizeSystem]` in `akumalib-server.toml`) | Default |
|---|---|
| `enabled`, `reach`, `damage` | `true` |
| `reachExponent`, `reachCeiling` | `0.5` (square root), `3.0` |
| `damageExponent`, `damageCeiling` | `0.5` (square root), `3.0` |
| `stepHeight` | `true` |
| `hearing`, `hearingMargin` | `true`, `4.0` |
| `explosion` | `true` |
| `explosionExponent`, `explosionCeiling` | `0.333` (cube root), `2.0` |
| `explosionDamageExponent`, `explosionDamageCeiling` | `0.5` (square root), `3.0` |
| `visuals` | `true` |
| `melee` | `true` |
| `meleeArmPower`, `meleeArmCeiling` | `0.661` (x2.5 at SIZE 4), `10` |
| `meleeDamageExponent`, `meleeDamageCeiling` | `0.5` (square root), `3.0` |
| `meleeAttackSpeedExponent`, `meleeAttackSpeedCeiling` | `0.5` (square root: the swing divided by it), `3.0` |
| `body` | `true` |
| `walkSlowExponent`, `walkSlowCeiling` (what the walk and the air's steering are divided by); `jumpExponent`, `jumpCeiling`; `fallExponent`, `fallCeiling` | `0.0833`, `1.25`; `1.0`, `8.0`; `1.0`, `10.0` |
| `healthExponent`, `healthCeiling` | `0.5` (square root), `3.0` |
| `regenExponent`, `regenCeiling` | `0.5` (square root), `3.0` |
| `sturdinessExponent`, `sturdinessCeiling` | `0.5` (square root: pushes taken divided by it), `3.0` |
| `knockback`, `knockbackExponent`, `knockbackCeiling` | `true`, `0.5` (square root), `3.0` |
| `movement`, `movementExponent`, `movementCeiling` | `true`, `0.5` (square root), `3.0` |
| `spotted`, `spottedExponent`, `spottedCeiling` | `true`, `0.5` (square root), `3.0` |
| `cooldownExponent`, `cooldownCeiling` | `0.2165` (a giant x4 waits x1.35), `1.5` |
| `fallDamageExponent`, `fallDamageCeiling` | `0.5` (square root, past the safe height), `3.0` |
| `sprintExponent`, `sprintCeiling` | `0.5` (square root), `3.0` |
| `sinkExponent`, `sinkCeiling` | `0.5` (square root: the sinking speed in water, idle, x2 at SIZE 4), `3.0` |
| `liftRatio` | `2.0` (no grab of a body more than twice the grabber's size; 0: no limit) |
| `mountMaxSize` | `2.125` (no vanilla mount over SIZE 2.125, the top of a SIZE 2 slider; 0: no limit) |
| `sizeSlider` | `true` (false: no creator slider, its share ignored, each player's setting kept) |
| `raceBaseSizes` | `true` (false: every race at a man's base 1, giants too) |
| `sizeSliderUnderOne` | `true` (false: a body the slider made smaller than a man keeps a man's figures, only its body is smaller) |
| `sizeInPvp` | `true` (false: between two players, damage and knockback as a man's; body, reach and the rest still follow; mobs and NPCs unchanged) |
| `bodyReachMenus` | `true` (false: chests and wandering traders keep a man's 8 and 4 blocks, giants too) |

## Who follows, exemptions and test tools

- **Who follows:** players, and the creatures of the entity type tag `akumalib:size_followers` (empty by default).
- **Exempt abilities:** `data/akumalib/tags/abilities/size_exempt.json`, read like a tag (`replace`, `values` of ability ids). AkumaLib's own file lists the base mod's Haki.
- **A guard for your game tests.** On a GameTest server, `SizeGuard` checks every hit of an ability: it must have gone through the size system in the same tick (`DealDamageComponent.hurtTarget`, `AkumaSize.hurt`, `AkumaSize.damage`, or a sized projectile). The others are logged and listed in `size-guard.txt`, in the run folder. To make your own tests fail on them, give your GameTest run the JVM property `-Dakumalib.sizeGuard.strict=<your mod id>`. Exempt abilities and sources without a living attacker are left out. Nothing listens in play.
- **An area test for your abilities.** `SizeAreaCheck.run(helper, "mymod")`, from a GameTest of yours, uses each of your abilities as a man, then as a body x4, and notes how far it searches for bodies and changes blocks. What is no larger for the big body is a size written by hand: it is listed in `size-areas.txt`, in the run folder, with the abilities that could not run (a charge, a target they need). Give it a long timeout and a batch of its own. `SizeAreaCheck.run(helper, "mymod", part, parts)` splits a long sweep.
