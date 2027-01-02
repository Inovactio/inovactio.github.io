---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Majin Daisaidan"
---

# Hoya Hoya no Mi

![](../fruit-icons/hoya-hoya-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Genie |
| **Box** | ![Iron box](../../../assets/mineminenomi/iron_box.png "Iron box: texture from Mine Mine no Mi"){ .box-icon } Iron |
| **Chance per opening** | iron **1.18%**, wooden **0.059%** ([how it works](index.md#box-odds)) |
| **Abilities** | 10: 9 active, 1 passive (1 hidden, not in the ability menu) |
| **Effects applied** | ![](../effect-icons/genie-master.png){ .effect-mini }[Genie Master](../effects.md#effect-genie-master) |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/hoya-genie objects/hoya-majin-saidan"></div>

<!-- animations -->
??? example "Animations"

    Taken in game, at size 1, third person.

    <div class="mob-gallery" markdown>
    <figure markdown="span">
      ![Maji Karu (ALT)](../animations/hoya-maji-karu-720.webp){ loading=lazy }
      <figcaption>Maji Karu (ALT)</figcaption>
    </figure>
    <figure markdown="span">
      ![Genie Grab](../animations/hoya-genie-grab-720.webp){ loading=lazy }
      <figcaption>Genie Grab</figcaption>
    </figure>
    </div>
<!-- /animations -->

Found in the base mod's **iron Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Genie { #hoya-genie }

![](../abilities/hoya-genie.png){ .ability-icon } *Active*

![Genie](../objects/hoya-genie.png){ .form-picture }

Applies ![](../effect-icons/genie-master.png){ .effect-mini }[Genie Master](../effects.md#effect-genie-master)

The user rubs their belly and a huge genie comes out, tied to them by a trail of smoke. It goes straight for the enemy they look at, then hunts the enemies around by itself and strikes them with its halberd. The other abilities are orders for the genie.

While the genie is out, the user walks slowly and can't attack or use items.

The genie can be attacked. It goes back in when it has no health left, or when the user takes a heavy hit or gets stunned. It keeps its health and slowly heals while it is in.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 15–60 s |
| Hold | ∞ s |
| Damage | 8 |
| Genie Strikes Every | 1.5 s |
| Genie Health | 120 |
| Genie Goes Up To | 24  blocks |
| User Speed | -40 % |
| Sent Back by a Hit Over | 15 % of health |
| Never by a Hit Under | 8 HP |

- The genie's health grows with the user's Doriki: 120 with none, 240 at 2,500 and 360 at 10,000.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 15–60 s |
| Hold | ∞ s |
| Damage | <span class="awk-v">8 (+4)</span> |
| Genie Strikes Every | 1.5 s |
| Genie Health | <span class="awk-v">180</span> |
| Genie Goes Up To | <span class="awk-v">36 blocks</span> |
| User Speed | <span class="awk-v">-20 %</span> |
| Sent Back by a Hit Over | <span class="awk-v">25 % of health</span> |
| Never by a Hit Under | 8 HP |

- Awakened, the genie's health is half again as much: 180 with no Doriki, 360 at 2,500 and 540 at 10,000.

</div>

- Whom the genie goes for, in this order: the enemy named with Genie Command, the one of the last order, whoever struck the user, whoever the user struck or wounded with an ability, then the nearest monster.
- A hit on the user sends the genie back only if it takes more than that share of their health and at least 8 HP. With 20 health, that is a hit of 8 or more.

## Genie Command { #hoya-command }

![](../abilities/hoya-command.png){ .ability-icon } *Active*

The user points at the enemy they look at, and the genie goes for it before any other.

Pointed at a block, the genie goes there and holds the place, striking the enemies that come near.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |
| Range | 24 blocks (line) |
| Duration | 15 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |
| Range | <span class="awk-v">36 blocks (line)</span> |
| Duration | <span class="awk-v">25 s</span> |

</div>

- While it holds a place, the genie only strikes the enemies its halberd reaches from there. It leaves it for the time of another order, and for good when the user points at an enemy or uses Genie Shield.

## Maji Giren { #hoya-maji-giren }

![](../abilities/hoya-maji-giren.png){ .ability-icon } *Active*

The genie goes to the enemy the user looks at and slams its halberd down on them. It hits the enemies around and sweeps them away. One that guards is swept twice as far.

With the **Alt key** it is **Maji Karu**: the genie goes to the enemy the user looks at and brings its halberd down on them with all its weight. The enemy is driven into the ground and can't move for a moment.

<div class="awk-n" markdown>

| Stat | Maji Giren | Maji Karu |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 8 s | 15 s |
| Damage | 18 | 28 |
| Range | 4 blocks (area) | — |
| Held in the Ground | — | 1.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Maji Giren | Maji Karu |
|---|---|---|
| Damage type | Physical, Indirect | Physical, Indirect |
| Haki | Special | Special |
| Cooldown | 8 s | 15 s |
| Damage | <span class="awk-v">18 (+9)</span> | <span class="awk-v">28 (+14)</span> |
| Range | <span class="awk-v">6 blocks (area)</span> | — |
| Held in the Ground | — | <span class="awk-v">2.5 s</span> |

</div>

- **Orders**: Maji Giren, Maji Karu, Majin Saidan and [Genie Grab](#hoya-grab) go to the enemy the user looks at, as far as the genie can go. With nobody in sight, they go to the enemy the genie is fighting.
- If its halberd doesn't reach the enemy, the genie gets there as smoke in 0.4 seconds, then strikes. An enemy hidden behind a wall can't be reached this way.
- After an order the genie goes on fighting that enemy for 15 seconds, 25 once awakened.
- As a [Great Genie](#hoya-great-genie), its Maji Giren hits 9 blocks around, 12 once awakened.

## Majin Saidan { #hoya-majin-saidan }

![](../abilities/hoya-majin-saidan.png){ .ability-icon } *Active*

![Majin Saidan](../objects/hoya-majin-saidan.png){ .form-picture }

The genie swings its halberd and sends a great flying slash at the enemy the user looks at. It goes through every enemy in its way and cuts through wood, leaves, glass and wool.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Projectile |
| Haki | Special |
| Cooldown | 10 s |
| Damage | 24 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Projectile |
| Haki | Special |
| Cooldown | 10 s |
| Damage | <span class="awk-v">24 (+12)</span> |
| Blades | <span class="awk-v">3</span> |

- Awakened, three slashes fly out in a fan. An enemy is hit by one of them at most.

</div>

- The slash is 6 blocks wide, and 12 as a [Great Genie](#hoya-great-genie).

## Genie Grab { #hoya-grab }

![](../abilities/hoya-grab.png){ .ability-icon } *Active*

The genie goes to the enemy the user looks at, seizes them in its hand and holds them. The enemy can't move or attack while held, and the genie can still take orders. Using it again lets go. So does a hit that takes more than 15 % of the genie's health. While the genie is a [Great Genie](#hoya-great-genie), the grab's blow takes its +25 %, like every other blow of the genie.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 14 s |
| Damage | 6 |
| Held | 3 s |
| Held, a Player or a Boss | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 14 s |
| Damage | <span class="awk-v">6 (+3)</span> |
| Held | <span class="awk-v">4.5 s</span> |
| Held, a Player or a Boss | <span class="awk-v">1.5 s</span> |

</div>

## Genie Shield { #hoya-shield }

![](../abilities/hoya-shield.png){ .ability-icon } *Active*

The genie comes back in front of the user and guards them with its halberd. While it is held, the genie takes the hits that come from the front instead of the user, and sends back what is shot at them. It can't attack while guarding.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | 4 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | <span class="awk-v">6 s</span> |

</div>

## Smoke { #hoya-smoke }

![](../abilities/hoya-smoke.png){ .ability-icon } *Active*

The genie turns to smoke for a moment. Nothing can hit it, but it can't attack. Using it again ends it.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | 3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Hold | <span class="awk-v">4.5 s</span> |

</div>

## Great Genie { #hoya-great-genie }

![](../abilities/hoya-great-genie.png){ .ability-icon } *Active*

The genie grows gigantic for a while. Its halberd reaches much farther, and all its attacks hit harder and wider.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Hold | 15 s |
| Genie Size | x3 |
| Halberd Reach | 12 blocks |
| Maji Giren Range | 9 blocks |
| Genie Damage | +25 % |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 45 s |
| Hold | <span class="awk-v">25 s</span> |
| Genie Size | x3 |
| Halberd Reach | 12 blocks |
| Maji Giren Range | <span class="awk-v">12 blocks</span> |
| Genie Damage | +25 % |

</div>

## Genie's Life { #hoya-genie-life }

![](../abilities/hoya-genie-life.png){ .ability-icon } *Passive*

!!! info "Hidden ability"
    It does not appear in the ability menu.

Shows the health of the genie. The genie keeps its health when it goes back in, and slowly heals while it is not out.

<div class="awk-n" markdown>

- It heals 1 health a second while it is not out.

</div>

<div class="awk-a" markdown>

- Awakened, it heals <span class="awk-v">2</span> health a second while it is not out.

</div>

<div class="awk-only" markdown>

## Majin Daisaidan { #majin-daisaidan }

![](../abilities/majin-daisaidan.png){ .ability-icon } *Active · Awakening*

Awakened. The genie rises behind the user as a giant. The half of the area the user looks at keeps darkening, then its halberd sweeps it. Enemies close to the giant are safe.

When its time is up, or when the ability is used again, the giant splits the ground where the user looks: a trench opens, then closes and lifts out anyone inside. The user keeps their hands free and can still order Maji Giren, Majin Saidan and Genie Grab. A heavy hit on the user sends the giant back.

| Stat | Value |
|---|---|
| Damage type | Physical, Indirect |
| Haki | Special |
| Cooldown | 60 s |
| Charge | 0.5 s |
| Hold | 15 s |
| Damage | 8 |
| Range | 40 blocks (area) |
| Sweeps Every | 3 s |
| Safe Near the Giant | 14 blocks |
| Last Blow Damage | 40 |
| Last Blow Length | 40 blocks |
| Sent Back by a Hit Over | 25 % of health |
| Never by a Hit Under | 8 HP |

- **The giant** rises 19 blocks behind the user, from the waist up, 32 blocks high, and stays there. The area is measured from it, not from the user. If the genie is already out, it goes back in first. The giant can't be attacked.
- **The sweeps**: half of the area goes dark for 2 seconds, then the halberd goes across it, five times in all. The half is the one the user looks at when it starts to darken, and it does not turn after that. An enemy escapes by going to the other half or within 14 blocks of the giant. Jumping doesn't help.
- **The last blow** comes 0.9 seconds after the time is up or the second press. It runs from the giant's foot to the edge of the area, 5 blocks wide, and also hits enemies close to the giant.
- One enemy takes 80 damage at most from the sweeps and the last blow together.
- **The trench** is up to 5 blocks wide and 10 deep. After 3 seconds it closes from the bottom up, in 1.5 seconds, and every block is back as it was. Falling in doesn't hurt. It takes natural ground, plants and trees, and leaves what players have built, the ground beside water or lava, and the ground under the user and their allies. It never opens into a cave. In a protected place, or with the server's ability griefing turned off, it is only an image: the blow still hurts.
- **Orders**: for Maji Giren, Majin Saidan and Genie Grab, a genie of the usual size comes out of the giant, strikes and goes back. Genie, Genie Command, Genie Shield, Smoke and Great Genie can't be used while the giant is there.
- It can only be cast on the ground. A cast cut short gives a share of the cooldown.
- It ends at once, without the last blow, if a heavy hit sends it back, or if the user loses their powers (Seastone), dies or leaves the world. The cooldown starts when it ends.
- Size: a bigger user's giant and its area are bigger, up to 48 blocks from the giant. NPCs never use it.

</div>
