# Utilities

Small helpers that encode a decision easy to get wrong once per fruit.

## Targeting and protection

| Page | Helpers |
|---|---|
| [Targeting](targeting.md) | `AkumaTargeting`: the nearest target in a line, what the user is looking at, the point they aim at, a cone test, a range grown to the caster's morph, the enemy check; `FactionRules`: an addon's sides in the enemy check; `StrikeMarks`: who struck one of ours |
| [Protected areas](protection.md) | `AkumaProtection`: the base mod's protection and griefing rules for a target or a world change it does not check itself |

## Effects

| Page | Helpers |
|---|---|
| [Effects](effects.md) | `MarkerEffect`, `OverlayEffect`, `EffectsHelper`, `AkumaEffectGroups`, the `akumalib:makes_drunk` tag |
| [Effect owners](effect-owners.md) | `EffectOwners`: who applied an effect to whom, which a `MobEffectInstance` cannot say |
| [Short sight and fog](sight-and-fog.md) | `ShortSight`: a body sees only N blocks for a while, Observation Haki piercing it or not; `BiomeFog`: a thick fog per biome, by data pack |
| [Haki techniques](haki-cost.md) | `HakiCost`: a technique made with Armament Haki that pays the Haki gauge instead of needing the Haki on, and lands on a Logia |

## Bodies and movement

| Page | Helpers |
|---|---|
| [Attribute bonuses](attribute-bonuses.md) | `AttributeBonusHelper`: a bonus on any attribute, held safely |
| [The size system](../size/index.md) | `SizeScale`, `AkumaSize`, `FormSizes`: a section of its own |
| [Pulls and pushes](motion.md) | `AkumaMotion`, `PullProfile`: moving a body toward a point with a tunable speed curve, or along a direction |
| [Sweeps and late steps](late-rushes.md) | `AkumaSweep`, `LateSteps`: whom a rush goes through between two places of its user, and the last steps of a player whose game is far |
| [Suction](suction.md) | `Suction`: a breath drawn in, bodies, items and shots dragged to a mouth; walls, dashes and a blow in the face stop it |
| [Form transformations](morph-transitions.md) | `MorphTransitions`: taking or leaving any form is a short transformation, box and model eased, abilities and blows locked; durations by data pack |

## Blocks and visuals

| Page | Helpers |
|---|---|
| [Blocks](blocks.md) | `TemporaryBlocks`, `StillFlames`, `PropagationHelper`, `BlockPlacingHelper`, `BlockHighlightManager`, `BlockOverlayManager`, `EntityHighlights`, `BlockWrites` |
| [Drawn ground](drawn-ground.md) | `DrawnGround`: the ground of an area read to be drawn over in another matter, every floor of it, no block touched |
| [Zone effects](zone-effects.md) | `ZoneEffects`, `AirEffects`, `LightEffects`, `EffectBudget`: a zone's lit edge, what stands on it, a ball and its halo, a column of smoke, cords, lightnings, the wall of a dome, all drawn in faces: read at night and from afar |
| [Drawn fire](drawn-fire.md) | `FireBrush`, `SheetBrush`, `GroundLight`: balls, tongues, streams and blasts of fire in faces, its light on the ground, and the same for a sheet of your own |
| [Lines](lines.md) | `AkumaLines`, `LineAnchor`, `LineStyle`: a rope or thread between two anchors, rendered on the client |
| [Shared particles](particles.md) | `AkumaParticles`: a drop, a puff, a glint, a ring and a metal spark, white and tinted at sending, the glint and the ring also at full light, vanilla's flames at full light; `AkumaParticleProviders`: gravity, pull, growth and full light for a mod's own particles |
| [Form tints](form-tints.md) | `/akumalib tint`, `FormTints`: a colour laid on a player's form or some of its parts, saved, seen by everyone |
| [A matter on the bare skin](bare-skin-matter.md) | `RecolouredSkins.onBareSkin`: an addon's matter laid on a player's bare skin only, clothes and hair kept |
| [A body in pieces](body-pieces.md) | `BodyPieces`: a living body drawn in pieces for a time, cut in two, arms or head apart, not wounded; skin, armour, clothes and held items kept |
| [A blow going through a Logia](logia-dodge.md) | `LogiaDodge`: a hole, a cut or the whole body carried off, in the matter of the fruit; the base mod's Logias too, no rule changed |
| [Tooltips](tooltips.md) | `ToolTipHelper`, `AwakenTooltipHelper`, `AkumaSourceTooltip`, `AkumaI18n` |
| [Mixins and new versions of the base mod](mixin-report.md) | `MixinReport`, `@Protection`, `checkMixinTargets`: what to do so a newer Mine Mine no Mi does not stop the game |

## Player data

| Page | Helpers |
|---|---|
| [Currency](currency.md) | `AkumaCurrency`: read, give and take Belly and Extol, synced, never below zero |
| [Doriki and Cola](doriki.md) | `AkumaStats`: read and grant Doriki, refill a cyborg's Cola; `DorikiGainEffect`: more Doriki from fights; `NpcStrength`: an NPC's Doriki, health and haki drawn once |
| [Devil Fruits](devil-fruits.md) | `AkumaDevilFruits`: a living entity's Devil Fruit as the base mod keeps it |
| [Devil Fruits on NPCs](npc-fruits.md) | `/akumalib npcfruit`, troops and any mob with a Devil Fruit, fewer Rokushiki, NPCs that break no terrain |
| [SMILEs](smiles.md) | `Smiles`, `SmileData`: artificial Zoan fruits, a copy or a failure, outside the One Fruit per World rule |
| [Second fruits](second-fruits.md) | `SecondFruits`: a second Devil Fruit beside the main one, for a holder an addon names; two powers at most |
| [Swallowed bodies](swallowed-bodies.md) | `SwallowedBodies`: a living body swallowed, carried, hidden, crushed and always given back, its fruit cut if asked; players and NPCs |
| [Hold budget](hold-budget.md) | `HoldBudget`: how long one body may be held by another, all its holds together, then a respite |
| [Pinned bodies](pins.md) | `Pins`: a body nailed where it stands that still strikes and uses its techniques, for a time read from the doriki |
| [Taught arts](taught-arts.md) | `Arts`, `ArtTeacherEntity`, `ArtTrialQuest`, `ArtTeachers`: a fighting style taught by a teacher after a trial, one mark per art that opens its techniques in the tree, and counted uses for a mastery |
| [Prisons](prisons.md) | `Prisons`: the game's prison, `MarinePrison` unless an addon registers its own; `Arrests`: a player beaten by a faction handed to it |
| [Does a body get out?](getting-out.md) | `AkumaRoom.getsOut`, `room`, `count`: the places a man fits in from where he stands, up to a bound; for any prison, cage or pocket |
| [Titles](titles.md) | `AkumaTitles`: titles players earn and wear after their name, from code, professions or data packs |

## The world

| Page | Helpers |
|---|---|
| [World events](world-events.md) | `AkumaWorldEvents`, `WorldEventType`: events that come near players now and then, announced in the chat and told by the base mod's barkeepers |
| [Features that avoid each other](footprints.md) | `AkumaFootprints`: addons register their grids' overworld features, and one of two that meet gives way |
| [Blade trees](blade-trees.md) | `BladeForest`, `akumalib:blade_tree`: Impel Down's forest of blade trees, its blocks, its spacing and glades as settings, for a plan of your own or a world |
| [Screens in the base mod's look](screens.md) | `BookScreen`, `NoteScreen`, `ParchmentNote`, `MmnmGui`: the base mod's open book and its parchment note as bases for a screen |
| [Fixes to the base mod](base-mod-fixes.md) | what AkumaLib corrects in Mine Mine no Mi itself, and the server config to turn each fix off |
| [Size defects register](size-defects.md) | every size defect found so far, its cause and the shared fix to reuse |

## Timing and the rest

| Page | Helpers |
|---|---|
| [Deferred work](tick-queue.md) | `AkumaTickQueue`: run something at the end of this server tick, or N ticks from now; `ServerScopedMap`: static state emptied when the server stops; `AbilityLifecycle`: abilities stopped on death, zero gravity and soft landings that clean up after themselves; `TimeMarks`: a continuity's moments passed once under 20 TPS |
| [Test players](test-players.md) | `TestPlayers`: silent players for an addon's game tests, among the level's players or not; `LateGame`: one whose game is far |
| [Other helpers](other-helpers.md) | four short pages: [for abilities](ability-helpers.md), [bodies, seats and places](bodies-and-places.md), [ammunition, stores, amounts and markers](ammo-stores-and-markers.md), [long rays and heavy work](rays-and-heavy-work.md): `FruitInjectionHelper`, `RandomTeleportHelper`, `InoHelper`, `AkumaAmounts`, `UnseenSeat`, `AkumaRoom`, `LoadedRay`, `SpreadWork`, `FruitRegister` and more |

## Documented elsewhere

- The worldgen tools, `AkumaCells`, `OverworldLookup`, `AkumaDimensionTravel`, `AkumaJigsaw`, `WorldMending.Zones` and `SpawnPost`, have their own section: [Worldgen and dimensions](../worldgen/index.md).
- The damage helpers, `AkumaAbilityHelper.scaledDamage` and `hurtBurst`, have their own page in [Core concepts](../core-concepts/damage.md).
- `AkumaCharges.interrupt`, cutting a charge short without firing it or leaking what it started, is documented with [Charges](../core-concepts/charges.md#a-charge-stopped-from-outside).
