---
title: I want to…
description: Start from what you want to make - a dash, a grab, a wall, a form, an NPC - and find the AkumaLib class that does it.
---

# I want to…

Find your need, open the class. Every line leads to the page that shows how to use it.

[finder]

## Hit someone { #abilities }

| I want to… | Use |
|---|---|
| hit the enemy the user looks at | [`AkumaAim`](utilities/targeting.md) |
| hit everybody around, ahead, or in a cone | [`AkumaAim`](utilities/targeting.md) |
| write damage in real health points | [`AkumaAbilityHelper`](core-concepts/damage.md) |
| slam the ground after a cast | [`StompAbility`](ability-base-classes/movement.md#stompability) |
| dive on a target from the air | [`DiveStrikeAbility`](ability-base-classes/dives-and-gusts.md#divestrikeability) |
| leap at a target from the ground | [`LeapStrikeAbility`](ability-base-classes/dives-and-gusts.md#leapstrikeability) |
| run through everybody in the way | [`RushThroughAbility`](ability-base-classes/dives-and-gusts.md#rushthroughability) |
| blow bodies back, and turn shots back | [`GustAbility`](ability-base-classes/dives-and-gusts.md#gustability) |
| use a baton or a spear | [`WeaponTechniques`](ability-base-classes/weapon-techniques.md) |
| throw something that comes back | [`BoomerangProjectile`](entities/projectiles.md#boomerangprojectile) |
| throw something that sticks and hits again | [`LatchingProjectile`](entities/projectiles.md#latchingprojectile) |
| tear a piece of ground out and throw it | [`TornGroundEntity`](entities/torn-ground.md) |
| call a tornado | [`TornadoEntity`](entities/tornadoes.md) |

## Hold, pull, swallow { #hold }

| I want to… | Use |
|---|---|
| grab a body and stand still with it | [`GrabAbility`](ability-base-classes/grabs.md) |
| break a guard | [`GuardBreaks`](utilities/ability-helpers.md#guardbreaks) |
| carry a body while moving or flying | [`CarryAbility`](ability-base-classes/grabs.md#carryability) |
| nail a body where it stands | [`Pins`](ability-base-classes/grabs.md#pins) |
| close a ball of water or mud on a body | [`HoldingSphereEntity`](entities/holding-spheres.md) |
| pull a body to me, or pull me to a wall | [`AkumaMotion`](utilities/motion.md) |
| breathe everything in | [`Suction`](utilities/motion.md#suction) |
| swallow a body and give it back later | [`SwallowedBodies`](utilities/motion.md#swallow) |
| keep holds fair when several are used in a row | [`HoldBudget`](ability-base-classes/grabs.md#hold-budget) |

## Move { #move }

| I want to… | Use |
|---|---|
| dash | [`DashAbility`](ability-base-classes/movement.md#dashability) |
| rush for as long as the key is held | [`MoveAbility`](ability-base-classes/movement.md#moveability) |
| teleport, and hit what is on the way | [`InstantDashAbility`](ability-base-classes/movement.md#instantdashability) |
| fly in one form and in another | [`TwoFormFlightAbility`](ability-base-classes/movement.md#twoformflightability) |
| walk through walls | [`BlockPassageAbility`](ability-base-classes/movement.md#blockpassageability) |
| travel under the ground | [`BurrowAbility`](ability-base-classes/underground.md) |
| know that a key is held down | [`HeldInputs`](core-concepts/held-inputs.md) |
| jump a second time in the air | [`DoubleJumps`](core-concepts/held-inputs.md#double-jumps) |
| bounce off walls and floors | [`Springs`](core-concepts/held-inputs.md#springs) |

## Change the place { #place }

| I want to… | Use |
|---|---|
| make a zone that acts on everybody inside | [`ZoneAbility`](ability-base-classes/zones.md) |
| turn the ground to ice for a while | [`SpreadingBlockAbility`](ability-base-classes/spreading-blocks.md) |
| send a wave that changes blocks | [`BlockWaveAbility`](ability-base-classes/terrain.md#blockwaveability) |
| send a wave of mud or water that carries bodies | [`WaveAbility`](ability-base-classes/terrain.md#waveability) |
| make an explosion that swells and digs a crater | [`SwellingBlastAbility`](ability-base-classes/terrain.md#swellingblastability) |
| flood the place | [`OceanAbility`](ability-base-classes/terrain.md#oceanability) |
| spread a Logia's land round its user | [`LogiaTerrainSpread`](ability-base-classes/logia-terrain.md) |
| raise a wall that stands while the ability runs | [`WallAbility`](ability-base-classes/terrain.md#wallability) |
| place blocks, a dome, a cage, then take them back | [`TemporaryBlocks`](utilities/blocks.md#temporaryblocks) |
| mark the ground: a puddle, a circle, a shadow | [`GroundMarkEntity`](entities/ground-marks.md) |

## Items { #items }

| I want to… | Use |
|---|---|
| make an item out of the fruit, for nothing | [`ProduceItemAbility`](ability-base-classes/items-and-blocks.md#produceitemability) |
| turn materials into an item | [`CraftingAbility`](ability-base-classes/items-and-blocks.md#craftingability) |
| change the next blocks I click | [`BlockUseAbility`](ability-base-classes/items-and-blocks.md#blockuseability) |
| keep items on me: a swamp, a scroll | [`PlayerStore`](ability-base-classes/items-and-blocks.md#playerstore) |
| carry a furnace | [`PersonalFurnace`](ability-base-classes/items-and-blocks.md#personalfurnace) |
| feed bows and guns from elsewhere | [`AmmoSources`](ability-base-classes/items-and-blocks.md#ammosources) |

## Change a body { #bodies }

| I want to… | Use |
|---|---|
| give a bonus while a condition holds | [`ConditionalStatPassiveAbility`](ability-base-classes/passives.md#conditionalstatpassiveability) |
| hurt or help whoever stands near | [`AuraAbility`](ability-base-classes/passives.md#auraability) |
| fill a gauge on the screen | [`GaugePassiveAbility`](ability-base-classes/passives.md#gaugepassiveability) |
| mark a body with an effect of mine | [`MarkerEffect`](utilities/effects.md#markereffect) |
| make fire or lightning hurt more on a wet body | [`AkumaReactions`](utilities/effects.md#reactions) |
| know who gave an effect to whom | [`EffectOwners`](utilities/effects.md#effect-owners) |
| shorten what a body sees | [`ShortSight`](utilities/effects.md#shortsight) |
| pay a technique with Haki | [`HakiCost`](utilities/haki-cost.md) |
| make a creature lose its target | [`Quarry`](utilities/targeting.md#quarry-making-a-creature-lose-the-one-it-is-after) |

## Make a fruit and its forms { #fruits }

| I want to… | Use |
|---|---|
| register a fruit | [`AkumaRegistry`](getting-started.md#2-create-your-registry) |
| lock an ability to a form | [`MorphGates`](core-concepts/morph-gates-and-stats.md) |
| give a form its health, speed and strength | [`MorphStats`](core-concepts/morph-gates-and-stats.md) |
| make a form that is bigger than a man | [`FormSizes`](size/forms.md) |
| make a giant of stone, gold or wood | [`MatterGiantAbility`](ability-base-classes/giants.md) |
| wake a Zoan form up, with its smoke | [`AwakenZoanAbility`](ability-base-classes/awakened-zoan.md) |
| open a Logia's body where a blow goes through | [`LogiaBodyAbility`](utilities/logia-dodge.md) |
| replace a fruit of Mine Mine no Mi with mine | [`FruitReplacements`](utilities/replaced-fruits.md) |
| make artificial fruits | [`Smiles`](utilities/smiles.md) |

## Draw it { #draw }

| I want to… | Use |
|---|---|
| play a pose | [`Animation`](animations/index.md) |
| draw flames, spikes or light on a zone | [`ZoneEffects`](utilities/zone-effects.md) |
| draw fire that reads from afar | [`FireBrush`](utilities/drawn-fire.md) |
| cover the ground with gold, without touching a block | [`DrawnGround`](utilities/drawn-ground.md) |
| draw a rope or a thread between two points | [`AkumaLines`](utilities/lines.md) |
| cut a body in two, without hurting it | [`BodyPieces`](utilities/body-pieces.md) |
| lay bark or stone on a player's skin | [`RecolouredSkins`](utilities/bare-skin-matter.md) |
| show the right hand in first person | [`FirstPersonLimbs`](animations/first-person-limbs.md) |
| make a screen that looks like Mine Mine no Mi | [`BookScreen`](utilities/screens.md) |

## Add creatures and NPCs { #creatures }

| I want to… | Use |
|---|---|
| fight with a squad | [`SquadAbility`](ability-base-classes/squads.md) |
| leave a copy that monsters attack | [`DecoyEntity`](entities/decoys.md) |
| add a small creature to catch | [`CatchableCreature`](entities/creatures.md) |
| give NPCs a face and clothes | [`LookSet`](entities/npc-looks.md) |
| name NPCs | [`NpcNames`](entities/npc-names.md) |
| make an NPC strike and step back | [`HitAndRunGoal`](entities/hit-and-run.md) |
| keep guards standing in a building | [`SpawnPost`](utilities/spawn-posts.md) |
| know whose a tamed creature is | [`Masters`](utilities/sides.md#masters) |

## Add to players and to the world { #world }

| I want to… | Use |
|---|---|
| add a race | [`AkumaRaces`](utilities/races.md) |
| teach a fighting style through a master | [`Arts`](utilities/taught-arts.md) |
| give or read Doriki | [`AkumaStats`](utilities/doriki.md) |
| give or take Belly | [`AkumaCurrency`](utilities/currency.md) |
| add titles | [`AkumaTitles`](utilities/titles.md) |
| add a trade with levels | [`Profession`](professions/index.md) |
| place islands far from each other | [`AkumaCells`](utilities/cells.md) |
| send someone to another dimension | [`AkumaDimensionTravel`](utilities/dimension-travel.md) |
| add an event that comes to players | [`AkumaWorldEvents`](utilities/world-events.md) |

Not in the list? [Every class](classes.md) has them all.
