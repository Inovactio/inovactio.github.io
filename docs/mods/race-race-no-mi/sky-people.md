---
tags:
  - skypiean
  - birkan
  - shandia
  - wings
  - dial
  - mantra
---

# Sky People

![](icons/skypiean.png){ .mod-icon }

*The peoples of the sky islands: wings on their backs, the dials of Skypiea in their hands, stronger the higher they stand.*

Three sub-races to pick in the character creator: **Skypiean**, **Birkan** and **Shandia**. A fourth, the **Wingless Birkan**, is never offered by the book: an operator makes it with a command. All of them count as humans for Rokushiki (the human price in the abilities tree).

| | |
|---|---|
| **Size** | 1 (slider 0.75 to 1.25) |
| **Passives** | one per sub-race |
| **Techniques** | 3 for all, 2 more per sub-race |
| **In the abilities menu** | ![](icons/sky-people-abilities.png){ .fruit-icon } their own category |

<div class="mob-gallery" markdown>

<figure markdown>
![Skypiean wings and antennae on Steve, from behind](models/skypiean.png)
<figcaption>Skypiean</figcaption>
</figure>

<figure markdown>
![Birkan wings on Steve, from behind](models/birkan.png)
<figcaption>Birkan</figcaption>
</figure>

<figure markdown>
![Shandia wings on Steve, from behind](models/shandia.png)
<figcaption>Shandia</figcaption>
</figure>

</div>

In 3D: drag to turn, pinch or click then scroll to zoom. The buttons switch between the three peoples.

<div class="model-viewer" data-models="../models/" data-ids="sky-people"></div>

<!-- ingame -->
??? example "In game"

    Taken in game: each body beside a villager for the scale, then the creator book and the race sheet.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Birkan beside a villager, in game](ingame/body-sky-people-birkan.webp){ loading=lazy }
      <figcaption>Birkan</figcaption>
    </figure>
    <figure markdown="span">
      ![Shandia beside a villager, in game](ingame/body-sky-people-shandia.webp){ loading=lazy }
      <figcaption>Shandia</figcaption>
    </figure>
    <figure markdown="span">
      ![Skypiean beside a villager, in game](ingame/body-sky-people-skypiean.webp){ loading=lazy }
      <figcaption>Skypiean</figcaption>
    </figure>
    <figure markdown="span">
      ![The creator book on the Sky People race](ingame/book-sky-people.webp){ loading=lazy }
      <figcaption>In the creator book</figcaption>
    </figure>
    <figure markdown="span">
      ![The race sheet of a Sky People](ingame/sheet-sky-people.webp){ loading=lazy }
      <figcaption>The race sheet</figcaption>
    </figure>
    </div>
<!-- /ingame -->

## Wings and looks

Each people has its own wings, drawn on the player's own skin:

- **Skypiean**: small wings straight out at the shoulders, three tiers of round feathers, and two **antennae** of hair on the head, in the colour of the player's hair (read from the top of the skin's head).
- **Birkan**: small wings pointing down from the shoulders.
- **Shandia**: long wings swept back, five long pointed feathers.
- **Wingless Birkan**: no wings.

The wings fold back at rest, open as you walk and run, beat in the air (harder as you fall), sweep back for Divine Stride and beat once for Sky Leap. Every player sees them.

**Under a Devil Fruit form** (*since 1.1.0, on Minecraft 1.21.1*): the wings and the Skypiean's antennae stay under a hybrid that is a man with additions (the base mod's Hana Wings, Hana Calendula, Kame Walk, Punk Corna Dio) and under a size form such as Deka, unless the form's own model takes that spot (its own wings or shell on the back, a muzzle, a hood or animal ears, a tail of its own). More: [Under a Devil Fruit form](race-and-style.md#forms).

## The sub-races

| Sub-race | Passive | Bonus (on the ground) | Mantra | Dials |
|---|---|---|---|---|
| ![](icons/skypiean.png){ .fruit-icon } Skypiean | ![](abilities/skypiean-body.png){ .fruit-icon } Skypiean Body | +20 % speed | x1.25 | +40 % |
| ![](icons/birkan.png){ .fruit-icon } Birkan | ![](abilities/birkan-body.png){ .fruit-icon } Birkan Body | +1 damage, +1 toughness | x1.5 | +25 % |
| ![](icons/shandia.png){ .fruit-icon } Shandia | ![](abilities/shandia-body.png){ .fruit-icon } Shandia Body | +3 damage, +2 toughness | x1.25 | +25 % |
| Wingless Birkan | ![](abilities/wingless-birkan-body.png){ .fruit-icon } Wingless Body | +3 damage, +1 toughness | x2 | +25 % |

### Skypiean Body { #skypiean-body }

![](abilities/skypiean-body.png){ .ability-icon } *Passive, Skypiean*

Light on their feet: **+20 % movement speed** on the ground, up to +30 % high in the sky.

### Birkan Body { #birkan-body }

![](abilities/birkan-body.png){ .ability-icon } *Passive, Birkan*

Strong of body: **+1 attack damage** and **+1 toughness** on the ground, up to +1.5 each high in the sky.

### Shandia Body { #shandia-body }

![](abilities/shandia-body.png){ .ability-icon } *Passive, Shandia*

Born warriors: **+3 attack damage** and **+2 toughness** on the ground, up to +4.5 and +3 high in the sky.

### Wingless Body { #wingless-body }

![](abilities/wingless-birkan-body.png){ .ability-icon } *Passive, Wingless Birkan*

A Birkan who gave up their wings: **+3 attack damage** and **+1 toughness**, the same at any height. The sky no longer lifts them: no altitude bonus at all, but the strongest Mantra (x2, everywhere). They keep Mantra Mark and the common techniques that need no wings; Sky Leap and Divine Stride are closed to them.

Wings come off only by an operator's command:

- `/racenomi wings remove <player>`: a Birkan becomes a Wingless Birkan.
- `/racenomi wings restore <player>`: the wings come back.

## Altitude

The sky makes its people stronger. From **Y 128** up to **Y 256**, in any dimension, the passive's bonuses, the dial bonus and the Mantra grow from x1 to **x1.5**; under Y 128 they are as on the ground. In [Sky Island](../sky-island/index.md)'s Skypiea they are always full. The Wingless Birkan's bonuses do not change with height.

Since 1.0.0, in combat mode, while the altitude raises them (above x1), the passive's icon shows on screen with the factor under it, for example **x1.25**. The **Race Gauges** button in Options > Controls hides it.

## Dials

The base mod's dials work better in their hands, more so high up:

- The **Axe**, **Flame**, **Impact** and **Milky Dials** (used with a right click) and the **Reject Dial** (with a blow) hit **25 % harder** and are ready again **25 % sooner**; **40 %** for a Skypiean. Up to 37.5 % and 60 % high in the sky.
- The Reject Dial's blow is not raised (it already kills), only its cooldown is shortened.
- Breath, Flash and Eisen Dials do nothing when used, so there is nothing to raise.
- With [Sky Island](../sky-island/dials.md), its **Jet**, **Ball** and **Water Dials** grow the same way (since 1.0.0): the Jet Dial throws them farther (speed x1.25, x1.4 for a Skypiean), the Ball Dial's cloud holds them longer (5 s becomes 6.25 s, 7 s for a Skypiean), the Water Dial reaches farther and pushes harder (6 blocks becomes 7.5, 8.4 for a Skypiean), and each is ready again 25 % sooner (40 % for a Skypiean). The altitude grows these too. Its Heat and Vision Dials are not raised.

Several techniques below are **stronger with a real dial carried** anywhere in the inventory: their damage (or range) is raised by the same bonus.

## Mantra

The sky people's Observation Haki grows faster and reaches farther: its experience and the view distance of its aura are multiplied by the Mantra figure in the table above (x1.25, x1.5 for a Birkan, x2 for a Wingless Birkan), grown by the altitude except for the Wingless Birkan.

## Techniques

In the abilities tree: Axe Slash and Impact first, then Sky Leap, then each sub-race's pair. Only the sky people see this branch; a sub-race's pair only that sub-race.

!!! note "About the values"
    Damage is what the target really loses, in health points (2 = one heart), for a body of size 1. Cooldowns and times are in seconds.

| Technique | For | Cost | Comes after |
|---|---|---|---|
| ![](abilities/axe-slash.png){ .fruit-icon } [Axe Slash](#axe-slash) | all | 500 Doriki, 2 technology points | |
| ![](abilities/impact.png){ .fruit-icon } [Impact](#impact) | all | 800 Doriki, 3 martial arts points | |
| ![](abilities/sky-leap.png){ .fruit-icon } [Sky Leap](#sky-leap) | all, with wings | 1,250 Doriki, 5 martial arts points | Axe Slash, Impact |
| ![](abilities/breath-gale.png){ .fruit-icon } [Breath Gale](#breath-gale) | Skypiean | 3,000 Doriki, 5 technology points | Sky Leap |
| ![](abilities/dial-blend.png){ .fruit-icon } [Dial Blend](#dial-blend) | Skypiean | 5,000 Doriki, 10 technology points | Breath Gale |
| ![](abilities/mantra-mark.png){ .fruit-icon } [Mantra Mark](#mantra-mark) | Birkan, Wingless Birkan | 3,000 Doriki, 5 martial arts points | Sky Leap |
| ![](abilities/divine-stride.png){ .fruit-icon } [Divine Stride](#divine-stride) | Birkan, with wings | 5,000 Doriki, 10 martial arts points | Mantra Mark |
| ![](abilities/war-cry.png){ .fruit-icon } [War Cry](#war-cry) | Shandia | 3,000 Doriki, 5 martial arts points | Sky Leap |
| ![](abilities/berserker.png){ .fruit-icon } [Berserker](#berserker) | Shandia | 5,000 Doriki, 10 martial arts points | War Cry |

### Sky people and the Art of Weather { #art-of-weather }

Since 1.0.0, a sky person who fights in the base mod's **Art of Weather** style (a weather wizard) deals **x1.25 damage** with four dial techniques: [Axe Slash](#axe-slash), [Impact](#impact), [Breath Gale](#breath-gale) and both blends of [Dial Blend](#dial-blend). It stacks with the dial carried. Breath Gale's range and push stay as they are.

### Axe Slash { #axe-slash }

![](abilities/axe-slash.png){ .ability-icon } *Active, all the sky people*

The user swings the air of an Axe Dial out in one blade that flies dead straight and cuts the first body it meets.

| Stat | Value |
|---|---|
| Cooldown | 8 s |
| Damage | 8 |
| Range | 24 blocks (line) |
| With an Axe Dial | damage +25 % (+40 % for a Skypiean) |
| With the [Art of Weather](#art-of-weather) | damage x1.25 (10) |

### Impact { #impact }

![](abilities/impact.png){ .ability-icon } *Active, all the sky people*

For a moment the user catches blows in an Impact Dial, taking only half of each. Then it lets everything go in a shockwave around them that throws enemies back.

| Stat | Value |
|---|---|
| Catching | 1.5 s |
| Cooldown | 8 s |
| Damage | 8, plus half of each blow caught (up to 24 more; 48 for a giant-sized body) |
| Range | 4 blocks around |
| With an Impact Dial | damage +25 % (+40 % for a Skypiean) |
| As an Art of Weather user | damage x1.25 |

### Sky Leap { #sky-leap }

![](abilities/sky-leap.png){ .ability-icon } *Active, all the sky people with wings*

The user beats their wings once and bounds forward and up. The landing that follows (within 5 seconds) does not hurt.

| Stat | Value |
|---|---|
| Leaps in a row | 3, 0.5 s apart |
| Recharge | 2 s per leap spent, once back on the ground (or after the last leap) |
| Needs | wings |

### Breath Gale { #breath-gale }

![](abilities/breath-gale.png){ .ability-icon } *Active, Skypiean*

The user lets a Breath Dial go all at once: a gust in a cone that throws enemies back and sends their shots back.

| Stat | Value |
|---|---|
| Cooldown | 7 s |
| Damage | 4 |
| Range | 8 blocks, a cone 70 degrees wide |
| With a Breath Dial | damage, range and push +40 % |
| As an Art of Weather user | damage x1.25 |

### Dial Blend { #dial-blend }

![](abilities/dial-blend.png){ .ability-icon } *Active, Skypiean*

The user lets two dials go together. The base mod's **ALT** key switches between the two blends; Flash Impact comes first.

| Stat | Flash Impact | Breath Flame |
|---|---|---|
| Cooldown | 10 s | 10 s |
| Damage | 8 to every enemy around | 12 to the first enemy in sight |
| Range | 4 blocks around | 20 blocks |
| Also | Blindness for 3 s | sets it on fire for 5 s |
| Stronger with | a Flash Dial (+40 %) | a Flame Dial (+40 %) |
| As an Art of Weather user | damage x1.25 | damage x1.25 |

### Mantra Mark { #mantra-mark }

![](abilities/mantra-mark.png){ .ability-icon } *Active, Birkan and Wingless Birkan*

The user reads the one they look at with their Mantra. For 20 seconds the user alone sees it outlined, even through walls, and their next blow on it (in person: not a shot or an ability) hurts more. The mark goes with that blow.

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Range | 30 blocks |
| Mark | 20 s |
| Next blow | x1.5 damage |

### Divine Stride { #divine-stride }

![](abilities/divine-stride.png){ .ability-icon } *Active, Birkan with wings*

The user braces, wings swept back, then bounds forward straight through the enemies in front, hitting each of them once.

| Stat | Value |
|---|---|
| Wind-up | 1 s |
| Cooldown | 10 s |
| Damage | 12 |
| Range | 12 blocks (line) |
| Needs | wings |

### War Cry { #war-cry }

![](abilities/war-cry.png){ .ability-icon } *Active, Shandia*

The user lets out a war cry. They and the players around them who are not their enemies hit harder for a while.

| Stat | Value |
|---|---|
| Cooldown | 30 s |
| Effect | Strength I for 15 s |
| Range | 10 blocks around |

### Berserker { #berserker }

![](abilities/berserker.png){ .ability-icon } *Active, Shandia*

The user goes wild for a few seconds: they hit harder and faster, but their guard drops.

| Stat | Value |
|---|---|
| Duration | 8 s |
| Cooldown | 30 s, once it ends |
| Damage | +4 |
| Attack speed | +25 % |
| Armour | <span class="stat-malus">-4</span> |

<!-- animations -->
??? example "Animations"

    Taken in game.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Axe Slash](animations/sky-axe-slash.webp){ loading=lazy }
      <figcaption>Axe Slash</figcaption>
    </figure>
    <figure markdown="span">
      ![Breath Gale](animations/sky-breath-gale.webp){ loading=lazy }
      <figcaption>Breath Gale</figcaption>
    </figure>
    <figure markdown="span">
      ![Divine Stride](animations/sky-divine-stride.webp){ loading=lazy }
      <figcaption>Divine Stride</figcaption>
    </figure>
    <figure markdown="span">
      ![Impact](animations/sky-impact.webp){ loading=lazy }
      <figcaption>Impact</figcaption>
    </figure>
    <figure markdown="span">
      ![Sky Leap](animations/sky-sky-leap.webp){ loading=lazy }
      <figcaption>Sky Leap</figcaption>
    </figure>
    </div>
<!-- /animations -->

