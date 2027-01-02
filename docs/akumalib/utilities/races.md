---
title: Register a race
description: Add a race to the character creator, give it its size, its body and its look, from horns to a fish tail, and make NPCs of it.
classes: [AkumaRaces, RaceSizes, AkumaBody, AkumaFishmen, AkumaMinks, AkumaHorns, AkumaDwarves, AkumaMerfolk, AkumaThirdEyes, WingsLayer, LunarianWingsModel, MetalArms, AkumaNpcRaces, NpcRaceRenderers, AkumaRolls]
---

# Register a race

The race itself is registered with Mine Mine no Mi. AkumaLib gives it what the base mod does not: a size, a body, a look, and a way to count as another race.

<!-- code: MyRaces#race title="MyRaces.java" -->

Put `MyRaces.RACES.register(modEventBus)` in your mod's constructor. The race is then in the [character creator](character-creator.md). Its name is the text `race.mymod.longleg`.

<!-- code: MyRaces#setup title="common setup" -->

| You want | Use |
|---|---|
| it pays the price of a human for a technique | [`countAs`](#counts-as) |
| a taller or smaller race | [`setSize`](#size) |
| a technique, a passive or a bonus of its own | [an ability with a condition](#own-techniques) |
| long arms, a long neck, a broad chest | [`AkumaBody`](#body-shape) |
| ears, fins, horns, a tail, wings | [looks](#looks) |
| another colour of skin | [`SkinSwaps`](#a-peoples-skin-and-hair) |
| NPCs of this race | [`AkumaNpcRaces`](#npcs-of-a-race) |

## Its techniques and its bonuses { #own-techniques }

Any ability becomes a race's own with one line, `setUnlockCheck`. Here a passive, faster legs for every Longleg:

<!-- code: LongStridePassive#main title="LongStridePassive.java" -->

- Add `load(LongStridePassive.INSTANCE)` in `MyContent`, and its name in the lang file: `ability.mymod.long_stride`.
- Mine Mine no Mi asks the question as the player enters the world and as the race changes, then gives the ability or takes it back.
- For a technique with a key, leave `AbilityType.PASSIVE` out.
- `addTopAbilities`, above, only **shows** it on the page of the race.
- The bonus is any attribute: `Attributes.MAX_HEALTH`, `ModAttributes.PUNCH_DAMAGE`. More passives: [Passives](../ability-base-classes/passives.md).

## Counts as another race { #counts-as }

Without `countAs`, Mine Mine no Mi knows its own races only: your race pays the full price for every technique, and passes none of its checks.

<!-- code: MyRaces#is title="on both sides" -->

`is` reads the race, `isSub` the sub-race. `countsAs` is true only for a race declared with `countAs`: ask both.

`setCategoryIcon(race, texture)` gives the picture of the race's page of techniques.

## Size { #size }

1 is a man, 1.8 blocks. Around it, the player chooses with a slider: a quarter less to a quarter more.

<!-- code: MyRaces#slider title="common setup" -->

The rest follows: box, eyes, reach, health, damage. See [Follow the user's size](../size/index.md).

- AkumaLib puts the size on the player and keeps it after death. `RaceSizes.set(player, slider)` changes the slider by code.
- For a size that has nothing to do with a race, `AkumaSize.setBodySize`: [Follow the user's size](../size/index.md).
- Two settings of the server turn it off: `sizeSlider` and `raceBaseSizes`.

## Shape of the body: AkumaBody { #body-shape }

Real parts of the model: armour, held items and first person follow.

| Legs | Arms | Neck | Chest |
|---|---|---|---|
| ![A tall body on long legs, beside a villager](../../mods/race-race-no-mi/ingame/body-longleg.webp){ width="170" loading="lazy" } | ![A body whose arms reach its knees](../../mods/race-race-no-mi/ingame/body-longarm.webp){ width="170" loading="lazy" } | ![A body with a long neck](../../mods/race-race-no-mi/ingame/body-snakeneck.webp){ width="170" loading="lazy" } | ![A big body with a broad chest](../../mods/race-race-no-mi/ingame/body-buccaneer-broad-buccaneer.webp){ width="170" loading="lazy" } |

*The Longleg, the Longarm, the Snakeneck and the Buccaneer of [Race Race no Mi](../../mods/race-race-no-mi/index.md).*

<!-- code: MyRaces#bodies title="common setup" -->

| | A man | What |
|---|---|---|
| `neck(length, joints)` | 0 | 0 to 3 joints |
| `arms(length, elbows)` | 12 | |
| `legs(length)` | 12 | over 12, they have knees |
| `chest(wide, deep)` | | how much more on each side, then before and behind |
| `waist(wide, deep)` | as the chest | the bottom of the chest |

Both numbers of the waist go the same way: both smaller than the chest's, or both bigger.

The box does not grow: the whole body is drawn to fit it. **Give the race a bigger size too**, 1.5 for legs of 28, or its head and chest become small.

`AkumaBody.declare` also takes the type of an NPC.

### Under a Zoan's hybrid { #keeps-body }

A hybrid is drawn on a man's body, unless it says that it keeps the player's:

<!-- code: KeptBody#main title="1.21.1 only, on both sides" -->

With a [`DataMorphInfo`](../core-concepts/morph-gates-and-stats.md#datamorphinfo), it is one word: `.keepsBody()`. Say it for a hybrid that is the player with wings, ears or claws. Do not say it for one that hides or reshapes his limbs.

`covers` hides what the race has at the same place: `BACK` its wings and fin, `MUZZLE` its nose and jaws, `SKULL` its ears and antennae, `TAIL` its tail. *Since 7.5.0*, `HAIR` is a lion's mane: it comes out of a hood, not out of a beast's whole head.

**An arm of metal**, *since 7.5.0*: a form that draws its own forearms asks `MetalArms.has(body, arm)`, and leaves such an arm as it is. The mod that fits them says so once: `MetalArms.declare((body, arm) -> …)`.

## Looks { #looks }

One line for each, on both sides. `AkumaMinks` and `AkumaFishmen` take the id of a **sub-race**. The others take a race or a sub-race.

<!-- code: MyRaces#looks title="common setup" -->

| Cat mink | Hammerhead | Oni | Lunarian |
|---|---|---|---|
| ![A body with a cat's ears and fur](../../mods/race-race-no-mi/ingame/body-mink-mink-cat.webp){ width="170" loading="lazy" } | ![A body with a hammerhead's lobes](../../mods/race-race-no-mi/ingame/body-fishman-fishman-hammerhead.webp){ width="170" loading="lazy" } | ![A body with horns](../../mods/race-race-no-mi/ingame/body-oni.webp){ width="170" loading="lazy" } | ![A body with black wings](../../mods/race-race-no-mi/ingame/body-lunarian.webp){ width="170" loading="lazy" } |

| Class | What there is |
|---|---|
| `AkumaMinks.Look` | `DOG`, `LION`, `BUNNY`, `CAT`, `JAGUAR`, `POLAR_BEAR`, `BULL`, in 3 or 4 colours each |
| `AkumaFishmen.Look` | `SAWSHARK`, `RAY`, `GARFISH`, `WOTAN`, `OCTOPUS`, `WHALE_SHARK`, `PUFFERFISH`, `HAMMERHEAD` |
| `AkumaHorns.Shape` | ten shapes. Without a list, the five of Kaido, Yamato, Harald, Loki and Oars |
| `AkumaDwarves` | seven tails, seven noses |
| `AkumaMerfolk` | the tail in the colour you give, in the water only |

- When there is a choice, each player has his own, always the same in a world.
- `AkumaMinks.feral(test)`: white fur and red eyes for whoever passes the test. `AkumaMinks.players()` gives these drawings to Mine Mine no Mi's own minks.
- Without `AkumaFishmen.players()`, no player wears a fishman's look, not even in your sub-race.
- `AkumaThirdEyes.awakeWhen(test)`: the eye turns gold.
- `AkumaSnakes.declare(race)`: a snake worn over the shoulders.
- `AkumaDials.register(bonus)`: your race uses the dials of any addon better. An addon with dials reads `AkumaDials.power(user)`.
- Wings are a layer that you add to the player's renderer: `new WingsLayer<>(renderer, event.getEntityModels(), WingsLayer.Kind.LUNARIAN, test)`.
- *Since 7.5.0, on 1.21.1*, the Lunarian's wings stretch out and beat by themselves as their wearer flies. To lean the body with them: [`FlightDrawing.onBodies`](../animations/flight.md#onbodies), with `LunarianWingsModel.FLIGHT` as its rules.

### A look of your own that differs from one player to another { #looks-rolled-from-the-uuid-akumarolls }

<!-- code: RollExample#main title="AkumaRolls" -->

Nothing to save and nothing to send. Use another word for each thing you draw.

## Colour of the skin { #a-peoples-skin-and-hair }

<!-- code: RaceClient#main title="on the client" -->

`SkinTint.skinAndHair(skin, hair)` colours the hair too. `SkinTint.spotted(skin, mask, spots)` adds spots, through a mask laid out as a skin.

## NPCs of a race { #npcs-of-a-race }

The mod that has the race registers it. Any mod that places NPCs may then draw it, without depending on yours:

<!-- code: MyRaces#npc title="both mods" -->

When the race is not installed, or a [data pack](races-by-datapack.md) removes it, its share goes to the humans. `apply` gives the NPC the race and its size. `AkumaNpcRaces.size(race)` tells how tall it will be: check that there is room.

Its looks are drawn on any NPC with a human model. For a layer of yours, `NpcRaceRenderers.humanoids()` gives all these renderers.

## See also

- [Races by data pack](races-by-datapack.md)
- [Character creator](character-creator.md)
- [Grafted traits](traits.md): the look of a race on another body
