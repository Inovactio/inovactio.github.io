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
| strike after a charge, with a pose | [`ChargeGuard`](core-concepts/charges.md#whole) |
| keep the user still during a cast | [`StillCast`](core-concepts/charges.md#stillcast) |
| slam the ground after a cast | [`StompAbility`](ability-base-classes/movement.md#stompability) |
| dive on a target from the air | [`DiveStrikeAbility`](ability-base-classes/dives-and-gusts.md#divestrikeability) |
| leap at a target from the ground | [`LeapStrikeAbility`](ability-base-classes/dives-and-gusts.md#leapstrikeability) |
| run through everybody in the way | [`RushThroughAbility`](ability-base-classes/dives-and-gusts.md#rushthroughability) |
| blow bodies back, and turn shots back | [`GustAbility`](ability-base-classes/dives-and-gusts.md#gustability) |
| blow a storm over a whole place | [`ZoneGust`](ability-base-classes/dives-and-gusts.md#zonegust) |
| stop an area at the walls | [`AkumaWalls`](utilities/targeting.md#walls) |
| use a baton or a spear | [`WeaponTechniques`](ability-base-classes/weapon-techniques.md) |
| throw something that comes back | [`BoomerangProjectile`](entities/projectiles.md#boomerangprojectile) |
| throw something that sticks and hits again | [`LatchingProjectile`](entities/projectiles.md#latchingprojectile) |
| fire a volley whose every shot counts | [`RealDamageProjectile`](entities/projectiles.md#realdamageprojectile) |
| make two shots clash in the air | [`ShotClashes`](entities/projectiles.md#shotclashes) |
| stop an arrow in flight | [`StoppedShots`](utilities/bodies-and-places.md#shots) |
| tear a piece of ground out and throw it | [`TornGroundEntity`](entities/torn-ground.md) |
| call a tornado | [`TornadoEntity`](entities/tornadoes.md) |
| raise a pillar of fire | [`HeldTornadoEntity`](entities/tornadoes.md#heldtornado) |

## Hold, pull, swallow { #hold }

| I want to… | Use |
|---|---|
| grab a body and stand still with it | [`GrabAbility`](ability-base-classes/grabs.md) |
| break a guard | [`GuardBreaks`](utilities/ability-helpers.md#guardbreaks) |
| carry a body while moving or flying | [`CarryAbility`](ability-base-classes/grabs.md#carryability) |
| nail a body where it stands | [`Pins`](ability-base-classes/grabs.md#pins) |
| close a ball of water or mud on a body | [`HoldingSphereEntity`](entities/tornadoes.md#holding-spheres) |
| pull a body to me, or pull me to a wall | [`AkumaMotion`](utilities/motion.md) |
| breathe everything in | [`Suction`](utilities/motion.md#suction) |
| swallow a body and give it back later | [`SwallowedBodies`](utilities/motion.md#swallow) |
| keep holds fair when several are used in a row | [`HoldBudget`](ability-base-classes/grabs.md#hold-budget) |
| break free of every hold | [`BrokenHolds`](ability-base-classes/grabs.md#breaking-free) |
| take bodies out of everybody's reach for a while | [`SetApart`](utilities/motion.md#set-apart) |

## Move { #move }

| I want to… | Use |
|---|---|
| dash, and hurt what is on the way | [`MoveAbility`](ability-base-classes/movement.md#moveability) |
| make Mine Mine no Mi's own short dash | [`DashAbility`](ability-base-classes/movement.md#dashability) |
| teleport, and hit what is on the way | [`InstantDashAbility`](ability-base-classes/movement.md#instantdashability) |
| fly in one form and in another | [`TwoFormFlightAbility`](ability-base-classes/movement.md#twoformflightability) |
| walk through walls | [`BlockPassageAbility`](ability-base-classes/movement.md#blockpassageability) |
| open a door in a wall, for me or for everybody | [`WallPassages`](ability-base-classes/movement.md#wallpassages) |
| travel through the matter of my Logia | [`MatterTravelAbility`](utilities/logia-dodge.md#mattertravelability) |
| refuse my dash to a user who is held | [`UserMovers`](ability-base-classes/movement.md#held) |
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
| make the ground rise, with whoever stands on it | [`RisingColumns`](utilities/blocks.md#risingcolumns) |
| lay lava that spares my side | [`SparingGround`](utilities/blocks.md#hot-ground) |
| place blocks, a dome, a cage, then take them back | [`TemporaryBlocks`](utilities/blocks.md#temporaryblocks) |
| mark the ground: a puddle, a circle, a shadow | [`GroundMarkEntity`](entities/torn-ground.md#ground-marks) |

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
| survive a deadly blow a few times | [`ExtraLivesAbility`](ability-base-classes/passives.md#extralivesability) |
| close wounds over time | [`ClosingWoundsAbility`](ability-base-classes/passives.md#closingwoundsability) |
| heal friends over a few seconds, or in a zone | [`HealOverTime`](utilities/effects.md#healovertime) |
| make a body hard to hurt | [`ResistantBody`](utilities/ability-helpers.md#resistantbody) |
| take the blows aimed at my friends | [`LivingWalls`](utilities/ability-helpers.md#livingwalls) |
| turn the steps of a body aside | [`TurnedSteps`](utilities/effects.md#turnedsteps) |
| make a song fail in a silence | [`AkumaVoice`](utilities/effects.md#akumavoice) |
| make fire or lightning hurt more on a wet body | [`AkumaReactions`](utilities/effects.md#reactions) |
| know who gave an effect to whom | [`EffectOwners`](utilities/effects.md#effect-owners) |
| shorten what a body sees | [`ShortSight`](utilities/effects.md#shortsight) |
| pay a technique with Haki | [`HakiCost`](utilities/haki-cost.md) |
| make a creature lose its target | [`Quarry`](utilities/targeting.md#quarry-making-a-creature-lose-the-one-it-is-after) |

## Make a fruit and its forms { #fruits }

| I want to… | Use |
|---|---|
| register a fruit | [`AkumaRegistry`](getting-started.md#2-create-your-registry) |
| let players find it | [a box file](loot-injection/devil-fruit-boxes.md) |
| know which fruit somebody ate | [`AkumaDevilFruits`](utilities/devil-fruits.md) |
| replace a fruit of Mine Mine no Mi with mine | [`FruitReplacements`](utilities/replaced-fruits.md#fruitreplacements) |
| let a player hold a second fruit | [`SecondFruits`](utilities/replaced-fruits.md#secondfruits) |
| give a form its texture, its box, its eyes | [`DataMorphInfo`](core-concepts/morph-gates-and-stats.md#datamorphinfo) |
| give a form its health, speed and strength | [`MorphStats`](core-concepts/morph-gates-and-stats.md#morphstats) |
| lock an ability to a form | [`MorphGates`](core-concepts/morph-gates-and-stats.md#morphgates) |
| grey a slot while an ability cannot be used | [`GreyedSlots`](core-concepts/morph-gates-and-stats.md#greyedslots) |
| make the kit stronger in a form | [`AmplificationBus`](core-concepts/morph-gates-and-stats.md#amplification) |
| make a form that is bigger than a man | [`FormSizes`](size/forms.md#formsizes) |
| make a giant of stone, gold or wood | [`MatterGiantAbility`](size/forms.md#mattergiantability) |
| make a form with a time limit, in several sizes | [`TimedSizeFormAbility`](size/forms.md#timedsizeformability) |
| turn somebody into something | [`ExternalMorphs`](utilities/devil-fruits.md#externalmorphs) |
| give an ability to the awakened fruit only | [`Awakenings`](core-concepts/awakenings.md#mark) |
| wake a Zoan form up, with its smoke | [`AwakenZoanAbility`](core-concepts/awakenings.md#awakenzoanability) |
| choose the shape of that smoke | [`AwakenSmoke.style`](core-concepts/awakenings.md#smoke-styles) |
| write the whole awakening of a Logia | [`LogiaLandAbility`](ability-base-classes/logia-terrain.md#logialandability) |
| let the server say whether my awakening keeps the ground | [`AwakeningTerrain`](core-concepts/awakenings.md#awakeningterrain) |
| bend a tall form under a low roof | [`lowersUnderRoofs`](core-concepts/morph-gates-and-stats.md#lowersunderroofs) |
| spread a Logia's land round its user | [`LogiaTerrainSpread`](ability-base-classes/logia-terrain.md) |
| open a Logia's body where a blow goes through | [`LogiaBodyAbility`](utilities/logia-dodge.md) |
| make artificial fruits | [`Smiles`](utilities/smiles.md) |
| colour a player's form | [`FormTints`](utilities/form-tints.md) |

## Draw it { #draw }

| I want to… | Use |
|---|---|
| play a pose | [a pose of the base mod](animations/index.md) |
| write a pose of my own | [`PoseTracks`](animations/writing-an-animation.md) |
| make a wolf or a dragon move | [a pose on a form](animations/morphs.md) |
| lean a winged form into its turns | [`FlightDrawing`](animations/flight.md) |
| keep a pose for as long as a form lasts | [`PlayerPoses`](animations/morphs.md#a-pose-held-for-the-whole-form-playerposes) |
| show the blow in first person | [`ArmGestures`](animations/first-person-limbs.md#gestures-in-first-person-armgestures) |
| show the claws of a form in first person | [`FirstPersonLimbs`](animations/first-person-limbs.md#firstpersonlimbs) |
| change the skin of a player | [`SkinSwaps`](animations/first-person-limbs.md#a-skin-on-the-arm-skinswaps) |
| hide the hand or the armour | [`HiddenArmour`](animations/first-person-limbs.md#hide) |
| throw drops, puffs or sparks | [`AkumaParticles`](utilities/particles.md) |
| draw lightning in my colours | [`ParticleBursts`](utilities/particles.md#lightning) |
| throw up clods of the ground | [`GroundBursts`](utilities/particles.md#groundbursts) |
| play a rumble of the earth | [`AkumaSounds`](utilities/particles.md#sounds) |
| draw a storm sky or a wall of dust | [`CloudMass`](utilities/zone-effects.md#clouds) |
| show one player the world in another light | [`ScreenGrade`](utilities/screen-grade.md) |
| draw a rope or a thread between two points | [`AkumaLines`](utilities/lines.md) |
| draw flames or spikes on the edge of a zone | [`ZoneEffects`](utilities/zone-effects.md#zoneeffects) |
| draw a ball, a dome or a beam of light | [`LightEffects`](utilities/zone-effects.md#light) |
| draw fire that can be seen from afar | [`FireBrush`](utilities/zone-effects.md#drawn-fire) |
| cover the ground with gold, without touching a block | [`DrawnGround`](utilities/zone-effects.md#drawn-ground) |
| cut a body in two, without hurting it | [`BodyPieces`](utilities/body-pieces.md) |
| lay bark or stone on a player's skin | [`RecolouredSkins`](utilities/body-pieces.md#bare-skin) |
| let a player pick between a few things | [`ChoiceScreens`](utilities/screens.md#a-choice-screen-choicescreens) |
| make a screen that looks like Mine Mine no Mi | [`BookScreen`](utilities/screens.md#bookscreen) |

## Add creatures and NPCs { #creatures }

| I want to… | Use |
|---|---|
| register an entity | [`AkumaRegistry`](entities/index.md) |
| add an NPC that fights, from start to end | [Your first NPC](entities/first-npc.md) |
| fight with a squad | [`SquadAbility`](entities/decoys.md#squads) |
| leave a copy that monsters attack | [`DecoyEntity`](entities/decoys.md#a-copy) |
| add a small creature to catch | [`CatchableCreature`](entities/creatures.md) |
| make a creature appear in the world | [a spawn file](entities/creatures.md#spawning) |
| set a trap for it | [`TrapBlock`](entities/creatures.md#declaring-a-trap) |
| put wolves, a basilisk or a sphinx in the world, on 1.21.1 | [the ready-made beasts](entities/beasts.md) |
| give NPCs a face and clothes | [`LookSet`](entities/npc-looks.md) |
| give an NPC a cape or a cigar | [`NpcBack`, `NpcCurios`](entities/npc-looks.md#clothes) |
| name NPCs | [`NpcNames`](entities/npc-looks.md#names) |
| set the Doriki of an NPC | [`NpcStrength`](entities/npc-looks.md#strength) |
| make an NPC use my ability | [`NpcAbilityGoals`](utilities/npc-fruits.md) |
| make an NPC fly | [`NpcFlight`](utilities/npc-fruits.md#how-npc-fruit-users-fly) |
| make an NPC walk its rounds | [`WalkOntoGoal`](entities/walking-onto-blocks.md#walkontogoal) |
| make an NPC strike and step back | [`HitAndRunGoal`](entities/walking-onto-blocks.md#hitandrungoal) |
| keep guards standing in a building | [`SpawnPost`](utilities/spawn-posts.md) |
| know whose a tamed creature is | [`Masters`](utilities/sides.md#masters) |

## Add to players and to the world { #world }

| I want to… | Use |
|---|---|
| add a race | [`AkumaRaces`](utilities/races.md) |
| give a race a technique or a bonus | [`setUnlockCheck`](utilities/races.md#own-techniques) |
| give a race horns, ears or a tail | [the looks](utilities/races.md#looks) |
| give a race long legs or a broad chest | [`AkumaBody`](utilities/races.md#body-shape) |
| let giants walk through leaves | [`GiantRules`](size/body.md#giant-rules) |
| choose the races on offer, without code | [a data pack](utilities/races-by-datapack.md) |
| graft something of a race on a body | [`AkumaTraits`](utilities/traits.md) |
| describe or lock a choice of the character creator | [`AkumaCreator`](utilities/character-creator.md) |
| teach a fighting style through a master | [`Arts`](utilities/taught-arts.md) |
| give or read Doriki | [`AkumaStats`](utilities/doriki.md) |
| give or take Belly | [`AkumaCurrency`](utilities/doriki.md#currency) |
| add titles | [`AkumaTitles`](utilities/titles.md) |
| make a theft count for a civilian | [`CivilianFaction`](core-concepts/civilian-faction.md) |
| add a trade with levels | [`Profession`](professions/index.md) |
| give a school or a rank a web of talents | [`OwnedTalents`](professions/talent-webs.md#owned-talents) |
| add a kitchen with its recipes | [`WorkstationBlock`](professions/workstations.md) |
| add a fruit on a tree, a crop | [`HangingFruitBlock`](professions/workstations.md#gathering) |
| place islands far from each other | [`AkumaCells`](worldgen/index.md#cells) |
| send someone to another dimension | [`AkumaDimensionTravel`](utilities/dimension-travel.md) |
| take somebody into a world of mine, and back | [`PocketGuests`](utilities/pocket-worlds.md) |
| make a world mend itself | [`WorldMending`](utilities/pocket-worlds.md#worldmending-a-world-that-comes-back-as-it-was) |
| put my item in the chests of dungeons | [three JSON files](loot-injection/chests.md) |
| put my house in another mod's village | [`AkumaJigsaw`](loot-injection/chests.md#jigsaw) |
| add an event that comes to players | [`AkumaWorldEvents`](utilities/world-events.md) |
| find room for a body, send it far away | [`AkumaRoom`, `RandomTeleportHelper`](utilities/bodies-and-places.md) |

Not in the list? [Every class](classes.md) has them all.
