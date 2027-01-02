---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
  - "Soru Soru: The Land Comes Alive"
---

# Soru Soru no Mi

![](../fruit-icons/soru-soru-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Soul |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Chance per opening** | golden **1.67%**, iron **0.083%**, wooden **0.004%** ([how it works](index.md#box-odds)) |
| **Abilities** | 10: 9 active, 1 passive |

In 3D: drag to turn, pinch or click then scroll to zoom.

<div class="model-viewer" data-models="../../" data-ids="objects/soru-thundercloud objects/soru-sun objects/soru-misery objects/soru-soul-sword"></div>

Found in the base mod's **golden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Souls { #soru-souls }

![](../abilities/soru-souls.png){ .ability-icon } *Passive*

Shows the user's own souls and the stolen souls they keep. Abilities that cost a soul take a stolen one first and one of the user's own only when they have no stolen soul left. Each own soul is a share of the user's max health, and the user gets more souls with more Doriki

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Stolen Souls Kept | <span class="awk-v">150</span> |

</div>

## Soul Pocus { #soru-soul-pocus }

![](../abilities/soru-soul-pocus.png){ .ability-icon } *Active*

The user asks everyone close to them for their life. Each one that is afraid of the user loses one soul to them, and a creature with only one soul dies

A target is afraid when its health is under half of the user's max health. Conqueror's Haki protects from the fear. The user has to be heard so it fails when they are silenced, and a Logia needs Haki

Everyone has 1 soul for each 1000 Doriki, or for each 20 max health without Doriki, up to 10, and each soul is a share of their max health. Stolen souls are kept and the other abilities use them first, they go back to their owners if the user leaves, dies or loses the power

The user sees pink soul smoke coming out of anyone who is afraid of them

With the **Alt key** it is **Give Back a Soul**: the user gives one stolen soul back to the one they look at. It only works with a soul the user took from that one

<div class="awk-n" markdown>

| Stat | Soul Pocus | Give Back a Soul |
|---|---|---|
| Cooldown | 12 s | 1 s |
| Range | 9 blocks (area) | — |
| Afraid Under | 50 % | — |
| Stolen Souls Kept | 100 | — |
| Give Back Range | — | 8  blocks |

</div>

<div class="awk-a" markdown>

| Stat | Soul Pocus | Give Back a Soul |
|---|---|---|
| Cooldown | 12 s | 1 s |
| Range | <span class="awk-v">14 blocks (area)</span> | — |
| Afraid Under | <span class="awk-v">65 %</span> | — |
| Stolen Souls Kept | <span class="awk-v">150</span> | — |
| Give Back Range | — | <span class="awk-v">14 blocks</span> |

- Awakened, a target is afraid when its health is under 65 % of the user's max health (the text still says half).

</div>

## Thundercloud { #soru-thundercloud }

![](../abilities/soru-thundercloud.png){ .ability-icon } *Active*

![Thundercloud](../objects/soru-thundercloud.png){ .form-picture }

The user puts a piece of their soul into a storm cloud that comes alive. It guards the user and strikes with lightning by itself whoever hits them or whoever they hit, then the hostile monsters near them. It uses Indra on one enemy and Tenman Daijizai Tenjin all around it

The user rides the cloud to fly by using it or by jumping twice while it is out. With the sun out too the sun shoots Heavenly Feuer Blitz, and with the sun and the sword out the cloud fires Maser

The cloud holds one soul while it is out, taken from the stolen souls first and from the user's own only when they have no stolen soul left. If it is destroyed the soul comes back after 60 seconds

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Cooldown | 2–60 s |
| Hold | ∞ s |
| Indra | 9  / 6s |
| Tenman Daijizai Tenjin | 20  / 25s |
| Maser | 16  / 20s |
| Homie Health | 60 |
| Souls While Out, Stolen First | 1 |

- The cloud strikes an enemy up to 20 blocks away. Tenman Daijizai Tenjin hits every enemy within 4 blocks of its target. A double jump calls the cloud from up to 24 blocks away.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Cooldown | <span class="awk-v">2–30 s</span> |
| Hold | ∞ s |
| Indra | <span class="awk-v">13.5</span>  / <span class="awk-v">4s</span> |
| Tenman Daijizai Tenjin | <span class="awk-v">30</span>  / 25s |
| Tenman Radius | <span class="awk-v">6 blocks</span> |
| Homie Reach | <span class="awk-v">28 blocks</span> |
| Cloud Called From | <span class="awk-v">36 blocks</span> |
| Maser | <span class="awk-v">24</span>  / 20s |
| Homie Health | <span class="awk-v">90</span> |
| Souls While Out, Stolen First | 1 |

- Awakened, every hit of the cloud deals half again as much (x1.5), as the tooltip shows.
- Awakened, a destroyed cloud's soul comes back after 30 seconds (the text still says 60).

</div>

- **Hunting by itself**{ #soru-hunt }: the thundercloud and the [sun](#soru-sun) of a player go for the nearest hostile monster they can see within 16 blocks of the user. They let go of one that stays out of sight for 3 seconds.
    - **The user's fight comes first**: whoever strikes the user, or whoever the user strikes by hand or wounds with an ability, is attacked before any monster. Soul Pocus counts too, on whoever it takes a soul from.
    - **Only when they are after the user or an ally**: endermen, piglins, zombified piglins, wardens, and the base mod's marines, pirates and bandits.
    - **Never by themselves**: a player, an animal, a villager, a golem, a creature with a name tag, on a lead, tamed or serving somebody, or a zombie villager being cured.
    - When they attack a monster the user is not fighting, their blows that hit several enemies spare the animals, villagers and players beside it.
    - Told to follow or to stay with the base mod's Command, they don't hunt.
    - The reach grows with the user's size, up to 32 blocks. An NPC's sun and thundercloud don't hunt, and neither do the sword, Misery and the other homies.

## Sun { #soru-sun }

![](../abilities/soru-sun.png){ .ability-icon } *Active*

![Sun](../objects/soru-sun.png){ .form-picture }

The user puts a piece of their soul into a ball of fire that comes alive. It guards the user and burns by itself whoever hits them or whoever they hit, then the hostile monsters near them. It uses Heavenly Feuer on one enemy and Heavenly Bonbon that bursts around it

While the sun is out the user's own hits set enemies on fire. With the thundercloud out too the sun shoots Heavenly Feuer Blitz

The sun holds one soul while it is out, taken from the stolen souls first and from the user's own only when they have no stolen soul left. If it is destroyed the soul comes back after 60 seconds

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Cooldown | 2–60 s |
| Hold | ∞ s |
| Heavenly Feuer | 7  / 5s |
| Heavenly Bonbon | 10  / 12s |
| Heavenly Feuer Blitz | 14  / 15s |
| User's Hits Burn | 4 s |
| Homie Health | 60 |
| Souls While Out, Stolen First | 1 |

- The sun shoots at an enemy up to 20 blocks away. Heavenly Bonbon bursts 3.5 blocks around its target.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Cooldown | <span class="awk-v">2–30 s</span> |
| Hold | ∞ s |
| Heavenly Feuer | <span class="awk-v">10.5</span>  / <span class="awk-v">3.5s</span> |
| Heavenly Bonbon | <span class="awk-v">15</span>  / 12s |
| Heavenly Bonbon Radius | <span class="awk-v">5 blocks</span> |
| Homie Reach | <span class="awk-v">28 blocks</span> |
| Heavenly Feuer Blitz | <span class="awk-v">21</span>  / 15s |
| User's Hits Burn | 4 s |
| Homie Health | <span class="awk-v">90</span> |
| Souls While Out, Stolen First | 1 |

- Awakened, every hit of the sun deals half again as much (x1.5), as the tooltip shows.
- Awakened, a destroyed sun's soul comes back after 30 seconds (the text still says 60).

</div>

- The sun hunts hostile monsters by itself, by the same rules as the [thundercloud](#soru-hunt).

## Soul Sword { #soru-soul-sword }

![](../abilities/soru-soul-sword.png){ .ability-icon } *Active*

![Soul Sword](../objects/soru-soul-sword.png){ .form-picture }

The user puts a piece of their soul into a sword that appears in their hand. Using the sword lets it go and it fights by itself, using it on the flying sword takes it back in hand

Every few seconds a hit of the sword is a special hit. Ikoku sends a cut flying forward, with the sun out it is Cognac and burns, with the thundercloud out it is Raitei and calls lightning

The sword holds one soul while it is out, taken from the stolen souls first and from the user's own only when they have no stolen soul left. If it is destroyed the soul comes back after 60 seconds

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Imbuing |
| Cooldown | 2–60 s |
| Hold | ∞ s |
| Sword Hit | 8 |
| Ikoku | 10 |
| Cognac | 12 |
| Raitei | 12 |
| Special Hit Every | 4 s |
| Homie Health | 40 |
| Souls While Out, Stolen First | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Indirect |
| Haki | Imbuing |
| Cooldown | <span class="awk-v">2–30 s</span> |
| Hold | ∞ s |
| Sword Hit | <span class="awk-v">12</span> |
| Ikoku | <span class="awk-v">15</span> |
| Cognac | <span class="awk-v">18</span> |
| Raitei | <span class="awk-v">18</span> |
| Special Hit Every | <span class="awk-v">3 s</span> |
| Homie Health | <span class="awk-v">60</span> |
| Souls While Out, Stolen First | 1 |

- Awakened, the flying sword's hits and every special hit, held or flying, deal half again as much (x1.5), as the tooltip shows.
- Awakened, a destroyed sword's soul comes back after 30 seconds (the text still says 60).

</div>

- The special hit of the sword held in hand grows with the user's size, as the flying sword's does.
- The flying sword goes for whoever strikes the user, and whoever the user strikes by hand or wounds with an ability.

## Misery { #soru-misery }

![](../abilities/soru-misery.png){ .ability-icon } *Active*

![Misery](../objects/soru-misery.png){ .form-picture }

The user fuses the thundercloud, the sun and the sword into Misery, a giant of fire and lightning that runs down their enemies and burns everything around her, for up to 60 seconds. It only works with the three out and costs no soul, the three keep theirs inside her

Using it again splits her and the three come back, as they do when the time is over. Using the ability of one of the three splits her too, that one stays in and the two others come back. If she is destroyed the three are destroyed too and their souls come back after 60 seconds

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 60 s |
| Hold | 60 s |
| Burns Around Her | 12  / s |
| Homie Health | 100 |

- She burns every enemy within 3 blocks of her.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 60 s |
| Hold | <span class="awk-v">90 s</span> |
| Burns Around Her | <span class="awk-v">18</span>  / s |
| Burn Radius | <span class="awk-v">4.5 blocks</span> |
| Homie Health | <span class="awk-v">150</span> |

- Awakened, she lasts up to 90 seconds (the text still says 60), and her burns deal half again as much (x1.5), as the tooltip shows.
- Awakened, if she is destroyed the souls of the three come back after 30 seconds (the text still says 60).

</div>

- She goes for whoever strikes the user, and whoever the user strikes by hand or wounds with an ability.

## Sacrifice { #soru-sacrifice }

![](../abilities/soru-sacrifice.png){ .ability-icon } *Active*

The user burns one soul to get stronger and bigger for a while. Each use burns one more soul, up to 5

The stolen souls are burnt first and the user's own only when they have no stolen soul left. Burning their own souls lowers their max health until it ends, and the last soul can never be burnt

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |
| Attack Damage per Soul | +2 |
| Size per Soul | +10 % |
| Souls Burnt at Most | 5 |
| Lasts | 30 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 1 s |
| Attack Damage per Soul | +2 |
| Size per Soul | +10 % |
| Souls Burnt at Most | <span class="awk-v">8</span> |
| Lasts | 30 s |

- Awakened, each use burns one more soul up to 8 (the description says 8; the message at the limit still says "5 souls").

</div>

## Geburtstag { #soru-geburtstag }

![](../abilities/soru-geburtstag.png){ .ability-icon } *Active*

The user puts a soul into a creation of another devil fruit user, like a biscuit soldier, and it fights for the user from now on

It holds one soul while it stands, taken from the stolen souls first and from the user's own only when they have no stolen soul left. If it is destroyed the soul comes back after 60 seconds

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | 10 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | <span class="awk-v">16 blocks (line)</span> |

- Awakened, if it is destroyed the soul comes back after 30 seconds (the text still says 60).

</div>

- It never puts out the user's last own soul: with one soul of their own and no stolen soul, it is refused ("Your last soul can not go out").

## Soul Infusion { #soru-soul-infusion }

![](../abilities/soru-soul-infusion.png){ .ability-icon } *Active*

The user puts a soul into the tree, rock or flower they look at, and it becomes a homie that follows the user and obeys Command

It holds one soul while it stands, stolen ones first, and stands until it is destroyed; the soul then comes back after the usual time. The block never comes back

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 10 s |
| Range | 12 blocks (line) |
| Homies at Once | 3 |
| Tree Homie Health | 40 |
| Rock Homie Health | 60 |
| Flower Homie Health | 20 |
| Homie Blow | 3  / 2s |

- A destroyed homie's soul comes back after 60 seconds.

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">6 s</span> |
| Range | <span class="awk-v">20 blocks (line)</span> |
| Homies at Once | <span class="awk-v">5</span> |
| Tree Homie Health | <span class="awk-v">60</span> |
| Rock Homie Health | <span class="awk-v">90</span> |
| Flower Homie Health | <span class="awk-v">30</span> |
| Homie Blow | <span class="awk-v">4.5</span>  / 2s |

- Awakened, a homie's blow deals half again as much (4.5, x1.5), as the tooltip shows.
- Awakened, a destroyed homie's soul comes back after 30 seconds.

</div>

- What can take a soul:
    - **A tree**: a natural tree, looked at on its wood or its leaves (the wood nearest under the leaves is taken). The whole tree, wood and leaves, goes and a tree homie stands at its foot. A post of logs set by hand, with no natural leaves, is refused.
    - **A rock**: stone, granite, diorite, andesite, deepslate, tuff, cobblestone, mossy cobblestone, cobbled deepslate, sandstone or red sandstone. The block looked at goes, with up to 2 blocks of the same stone touching it (3 at most), and a rock homie stands in its place.
    - **A flower**: any small flower. It goes and a flower homie of its colour stands in its place.
- The blocks are taken for good and drop nothing. A block holding an inventory, a block of The Land Comes Alive, a protected place, or the server's ability griefing turned off: refused, nothing is taken. A press at nothing that can take a soul, or with the most homies already out, says why and gives a 0.5 s cooldown.
- A homie follows the user and takes the base mod's Command orders (follow, stay). By itself it goes for whoever struck it or the user, else for whom the user last struck by hand or wounded with an ability, up to 24 blocks away. It strikes every 2 s.
- A homie's health grows with the user's Doriki, up to x3 at 10,000 Doriki (the figures above are for no Doriki).
- The homies go when the user goes to another world, logs out, dies, loses the power or is weakened by Seastone, as the fruit's other homies do. They are not kept when the world is saved and loaded again: the soul then comes back after the usual time.
- It never puts out the user's last own soul: with one soul of their own and no stolen soul, it is refused.
- Players only: an NPC with the fruit does not use it.

<div class="awk-only" markdown>

## Soru Soru: The Land Comes Alive { #soru-land-comes-alive }

![](../abilities/soru-land-comes-alive.png){ .ability-icon } *Active · Awakening*

Awakened. The user gives a soul to all the land around her. Flowers, grass, trees and rocks wake up with faces; a giant tree rises at her side and strikes her enemies. Each enemy in the land is fought by two homies made of the land itself, and living walls rise at the edge to keep them in. Everything goes back as it was at the end, or when used again.

| Stat | Value |
|---|---|
| Haki | Special |
| Cooldown | 180 s |
| Charge | 2 s |
| Hold | 60 s |
| Damage | 2 |
| Range | 32 blocks (area) |
| Homies Fighting | 20 |
| Giant Tree's Branch | 6 |

- **The cast.** 2 s, arms raised, while a ring of souls is drawn in from 7 blocks around. Pressing again during the cast does nothing. A cast cut short wakes nothing and gives a share of the cooldown. It costs no soul.
- **The land.** A circle with a radius of 32 blocks around the spot where the user stood, reaching 12 blocks over and under it. It stays there: it does not follow the user. Water, ground more than 12 blocks higher or lower, and builds (villages and other structures) are left alone. In each column the land is the ground nearest the user's height, not the top of the world, so it wakes under a roof, in a cave or under an overhang too (since 9.2.0); in the open nothing changes.
- **The wave.** Over 6 s, from the middle out, the land wakes: every small flower becomes a living flower with a face (its petals keep their colour), grass and ferns become grass with blinking eyes, tall grass and large ferns become tall grass with eyes.
- **The rooted.** Once the wave is done, up to 40 natural trees and bare rocks (stone with nothing on top, none within 3 blocks of another) wake where they stand, about one rock for two trees. Their blocks are gone while they are awake. They sway and follow the nearest enemy within 16 blocks with their eyes, but do not strike and cannot be hurt.
- **The giant tree.** It rises out of the ground 4 blocks behind the user over 3 s (it cannot be hurt while it rises), 12 blocks high, and stays rooted there.
    - Every 6 s it brings a branch down on an enemy up to 13 blocks from its middle: whoever struck the user in the last 5 s first, else the nearest. The branch lands 1.1 s after the swing, where the enemy stood, and deals 6 to every enemy within 3 blocks of that spot.
    - While the user is within 11 blocks of its middle, they take 30 % less damage from everything.
    - Health 300, up to 900 at 10,000 Doriki. Destroyed, it falls and the land goes on without it.
    - 4 white clouds with faces drift 18 blocks over the land: a look only.
- **The fighters.** From 1.5 s after the start, each enemy in the land (every creature the user may fight, up to 34 blocks from the middle) is fought by 2 homies, never 3, and 20 at most at a time.
    - Each comes from the decor nearest its enemy within 14 blocks: a rooted tree or rock leaves its place, a tree is pulled out whole, or a living flower gets up. With none near, a rock homie comes out of the ground 3 blocks before the enemy, on the middle's side, taking up to 3 blocks of stone from up to 8 blocks under the ground (the earth under the grass where there is no stone). Up to 3 new homies wake every 0.5 s.
    - They walk to their enemy and strike it for 2 every 2 s. Health: tree 40, rock 60, flower 20, up to x3 at 10,000 Doriki. They take no fall, suffocation or drowning damage, and the user's and his allies' hits do not hurt them.
    - A fighter destroyed is replaced 5 s later, not before, and its enemy gets no new homie in the meantime.
    - They take the base mod's Command: told to follow or stay, they leave their enemy and no new homie wakes; told to attack, two are on each enemy again.
- **The walls.** From 6 s on, where an enemy comes within 4 blocks of the edge (or up to 2 blocks past it), a living wall rises before it, 1.5 blocks inside the edge: 7 blocks wide and 4 high, of trunks or of stone in turn, with faces. 10 walls at most. They only fill air and plants.
    - A wall block mined drops nothing and grows back 5 s later, unless something stands in its place.
    - A wall opens before the user and his allies when they come near, and shuts behind them.
- **The end.** After 60 s, when used again, or when the user dies, logs out, goes to another world, loses the fruit, is weakened by Seastone, or the fruit is no longer awakened. Every homie goes in a puff of soul, the giant tree and the clouds go, the walls and every block the homies took come back at once, and the rest of the land comes back in a wave from the edge in over 4 s. The cooldown starts then.
- Everything it changes is given back, block for block: at its end, and also if the area unloads or the server stops. Trees taken come back with their leaves, which never decay.
- With the server's ability griefing turned off, or in a protected place, no block changes: no flower or grass wakes, no tree or rock is taken and no wall rises. The giant tree still rises and the rock fighters still come.
- The other techniques can be used while it lasts.
- Its reach, height and the giant tree grow with the user's size (the figures above are for size 1).
- Players only: an NPC never uses it. It needs the fruit awakened and is taken away when it no longer is.

</div>
