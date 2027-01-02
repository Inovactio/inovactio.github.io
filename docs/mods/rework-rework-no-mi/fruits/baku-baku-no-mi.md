---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "baku"
  - "wapol"
  - "munch-munch"
  - "munch"
  - "drum"
  - "eat"
  - "eat blocks"
  - "stomach"
  - "bites"
  - "bero cannon"
  - "baku tsuiho"
  - "baku baku shock"
  - "baku baku factory"
  - "fusion"
  - "slim up"
  - "ningen heiki"
  - "yukigesho"
  - "baku baku sekai"
  - "awakening"
  - "awakened"
---

# Baku Baku no Mi

![](../fruit-icons/baku-baku-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Wooden box](../../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden |
| **Replaces** | the base mod's Baku Baku no Mi (`mineminenomi:baku_baku_no_mi`) |
| **Abilities** | 10: 9 active, 1 passive, of which 1 unlocks once awakened |

In 3D, the six forms of [Baku Baku Shock](#baku-baku-shock), as they are and awakened: drag to turn, pinch or click then scroll to zoom; **Awakened** shows each form awakened, with its second storey. They are shown on the default skin, with its plainest block: in the game they wear the block eaten, and the player's own head.

<div class="model-viewer" data-models="../../" data-ids="forms/baku-house forms/baku-cannon forms/baku-mound forms/baku-tree forms/baku-bomb forms/baku-lamp"></div>

The Munch-Munch Fruit of Wapol: the user eats anything, walls and enemies included. What they eat stays in their **stomach** as bites, 8 at most, and the strong techniques spend them: a cannon made of their tongue, a spray of rubble, weapons all over their body. With [Baku Baku Shock](#baku-baku-shock), they become what they ate the most: a house, a tree, a cannon, twice as big and shooting.

The fruit plays in two times: eat (Baku Munch, Devouring Rush, or a plain block straight from the hand), then spend. It also gives ways to move, under the ground with Yukigesho or on slim legs with Slim Up, and a workshop in the belly: a crafting table anywhere, and two creatures fused into one that fights for the user. Awakened, mouths come out of the ground to help, and **Baku Baku Sekai** turns the whole place into a mouth.

Found in the base mod's **wooden Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit. A player who ate the original has this fruit instead: the Baku Munch, Bero Cannon and Baku Baku Factory they had in their ability bar become the new ones. Baku Tsuiho is now the second mode of Bero Cannon: its old slot stays empty, or takes Bero Cannon in that mode if the player had no Bero Cannon in the bar.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## The whole kit at a glance

- **Fill the stomach** (8 bites at most): Baku Munch (2 bites), Devouring Rush when it swallows somebody (1), a plain block eaten from the hand (1), any food (1).
- **Spend it**: Bero Cannon (1 bite), Baku Tsuiho (3), Ningen Heiki (4). Baku Baku Shock: one every 12 s, and one with each shot.
- **Up close**: Baku Munch, Devouring Rush, Yukigesho. **From afar**: Bero Cannon.
- **Against several foes**: Baku Tsuiho in front, Ningen Heiki all around.
- **Move**: Devouring Rush goes through walls and can carry an ally, Yukigesho goes under the ground, Slim Up gives speed and height.
- **Transformation**: Baku Baku Shock, in one of [six forms](#baku-forms): stone, metal, earth, wood, fire or glass.
- **Out of a fight**: Baku Baku Factory, a crafting table anywhere; its second mode, Baku Baku Fusion, makes one creature of two.
- **Awakened**: Baku Baku Sekai, and mouths of the ground that go with Baku Munch, Devouring Rush and Bero Cannon.
- **A Baku Munch that bites nothing** costs only [3 s](../index.md#miss).

## Stomach { #baku-stomach }

![](../abilities/baku-munch.png){ .ability-icon } *Passive*

Keeps what the user ate, as bites. A gauge on the screen shows each of them, the oldest on the left. The other techniques spend the oldest first, and their slot is grey while there are not enough.

| Stat | Value |
|---|---|
| Holds | 8 bites |
| A plain block eaten from the hand | 1 bite, 0.7 s to eat |
| Any other food | 1 bite |
| A bite is lost on | one blow worth 15 % of the user's max health |
| Emptied | after 20 minutes of play without eating, or by death |

- **To eat a block**: hold the use key with a plain block in the main hand and no block in sight. It feeds 3 hunger points (1.5 drumsticks) and 1 bite. The block is taken only at the end: let go before that, and it stays in the hand.
- **Plain blocks only**: not one that is renamed, enchanted or filled, nor a container, a machine or seastone. Seeds, redstone dust and string are not blocks to eat.
- **Any other food** gives what it always gives, and 1 bite if there is room.
- **Past 8 bites**, the oldest ones go.
- **The blow that costs a bite** has to come from somebody: a fall or a fire takes none.
- The stomach is kept when the player leaves the game. The time away does not count.
- Nothing can be eaten this way while the sea, seastone or a net cuts the user's power, nor in the middle of a technique's wind-up, of Devouring Rush or of Yukigesho.
- **What was eaten the most decides the form of [Baku Baku Shock](#baku-baku-shock).** As much of two kinds: the last one eaten wins. Food and swallowed bodies count as bites, but for no kind. With nothing else in the stomach, the form is the one of stone, made of bricks.
- **The six kinds of blocks**:
    - **Stone**: stone, bricks, concrete, ores, diamond and emerald blocks, and whatever is in none of the others.
    - **Metal**: blocks of iron, gold, copper or netherite, anvils, rails, chains, cauldrons.
    - **Earth**: dirt, grass, sand, gravel, clay, snow, mud.
    - **Wood**: logs, planks, leaves, wool, plants, hay, pumpkins, mushrooms.
    - **Fire**: TNT, netherrack, magma, nether bricks, coal blocks.
    - **Glass**: glass, ice, quartz, amethyst, glowstone, lanterns and torches, slime and honey.
- **The gauge** shows the form on the left and puts a gold edge on the bites that decide it. In grey on the right, when there is room: the form the user would have after eating the block they aim at, or hold.
- **With a full stomach**, a block of another kind than the one that leads can still be eaten from the hand, hungry or not.

## Baku Munch { #baku-munch }

![](../abilities/baku-munch.png){ .ability-icon } *Active · Melee*

Press: the user's head grows and takes one huge bite of what they aim at, a wall or an enemy. Either way it gives 2 bites and feeds 3 hunger points. What is there as the mouth shuts is bitten, not what was there at the press.

Awakened, with no enemy and no block in reach of the user's own mouth, a mouth comes out of the ground under the enemy they look at, farther away, and takes the same bite.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Damage | 8 |
| Range | 5 blocks |
| Fills | 2 bites |
| Bite in a wall | 4 blocks wide, 3 high, 4 deep |
| Bite in the ground | 4 by 4 blocks, 1 deep |
| Charge | 0.25 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 5 s |
| Damage | <span class="awk-v">8 (+4)</span> |
| Range | 5 blocks, <span class="awk-v">16 with a mouth of the ground</span> |
| Fills | 2 bites |
| Bite in a wall | 4 blocks wide, 3 high, 4 deep |
| Bite in the ground | 4 by 4 blocks, 1 deep |
| Charge | 0.25 s |

</div>

- **Eaten blocks are gone for good** and give no item and no experience.
- **Never eaten**: chests and everything else that holds something, machines, beds, seastone, bedrock, liquids, and the blocks another technique has put there for a while.
- **Where nothing may be broken** (a protected area, a server that forbids it, claimed land, or a block techniques may not break, such as a block of iron), no block goes, but the bite still fills the stomach.
- **The ground under the user stays**: aimed at their own feet, the bite goes in front of them.
- The mouth of the ground is 3 blocks wide and shuts 0.25 s after it comes out: a foe who has left it is not bitten. It needs ground at most 4 blocks under the foe.
- With Busoshoku Haki: Hardening on, the bite of the user's own mouth hits a Logia.
- A bigger user takes a bigger bite out of a wall, up to three times a man's in each direction. A bite in the ground is never more than one block deep.

## Devouring Rush { #devouring-rush }

![](../abilities/devouring-rush.png){ .ability-icon } *Active · Dash · Grab*

Press: mouth wide open, the user runs straight ahead and eats the walls in the way. The first enemy they meet is swallowed, chewed without harm, then spat out far ahead: the whole blow comes as they are spat. Press again to spit sooner.

**Pressed while crouching**, the mouth stays open for up to 5 s, and an ally with an empty hand can get on the user's tongue with a right click. Press again to run, with or without them.

Awakened, mouths come out of the ground on both sides of the way and bite those the user passes.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s, once it is all over |
| Damage | 14 |
| Range | 14 blocks, in 0.6 s |
| Hold | 2 s |
| Thrown | 10 blocks |
| Fills | 1 bite, for a body swallowed |
| Charge | 0.3 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s, once it is all over |
| Damage | <span class="awk-v">14 (+7)</span>, <span class="awk-v">from the mouths on each side too</span> |
| Range | 14 blocks, in 0.6 s |
| Hold | 2 s |
| Thrown | 10 blocks |
| Fills | 1 bite, for a body swallowed |
| Charge | 0.3 s |

</div>

- **Inside the mouth**, the prey can do nothing, and nobody else can hurt them.
- **To get out sooner**, a swallowed player presses Jump: each press takes 0.1 s off the hold (0.2 s for a user of the Gomu Gomu no Mi). An NPC struggles by itself, more slowly. They are spat all the same, with the blow and the throw.
- **Only bitten**, for the same damage and without the hold: a boss, a foe more than twice the user's size, one who already holds somebody, one whose whole body is diamond, and one who came out of such a mouth less than 5 s ago.
- **A heavy blow** on the user, worth 15 % of their max health, makes them spit the prey at once. It also shuts a mouth that waits for an ally.
- **With an ally on the tongue**, nobody is swallowed: the first enemy is only bitten. The ally gets off whenever they like, and at the end of the run. An ally more than twice the user's size cannot get on.
- **The walls**: what Baku Munch cannot break stops the run. The walls eaten on the way are gone for good and do not fill the stomach. The user runs up a block without stopping.
- Resistance to knockback shortens the throw.
- Awakened, an enemy is hurt only once by a rush, whichever mouth bites them. The mouths on the sides are 2 blocks wide.
- With Busoshoku Haki: Hardening on, the bite and the spit hit a Logia, who can then be swallowed. Without it, a Logia lets the mouth pass through and does not stop the run.
- A bigger user runs farther, but less than their size would say: 28 blocks for one four times as tall as a man.
- It does not work in a form of [Baku Baku Shock](#baku-baku-shock).

## Bero Cannon { #bero-cannon }

![](../abilities/bero-cannon.png){ .ability-icon } *Active · Projectile · ALT modes*

Two ways to spit out what was eaten, in one slot; the mode key switches between them (the icon and the name follow). They share their cooldown. The bites are paid as the shot leaves, not at the press.

### Bero Cannon { #bero-cannon-ball }

![](../abilities/bero-cannon.png){ .ability-icon } The default mode. The tongue hardens into a cannon and shoots the oldest bite. The ball bursts on the first enemy or wall it meets and hurts everyone close to it. It breaks no block.

Awakened, a mouth of the ground beside the user shoots a second ball at the same spot. An enemy is hurt by only one of the two.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 9 s |
| Damage | 16 |
| Range | 32 blocks |
| Radius | 2 blocks, the burst |
| Balls | 1 |
| Spends | 1 bite |
| Charge | 0.8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 9 s |
| Damage | <span class="awk-v">16 (+8)</span> |
| Range | 32 blocks |
| Radius | 2 blocks, the burst |
| Balls | <span class="awk-v">2</span> |
| Spends | 1 bite |
| Charge | 0.8 s |

</div>

- The second ball comes only if there is ground about 2 blocks beside the user, with no wall between.

### Baku Tsuiho { #baku-tsuiho }

![](../abilities/baku-tsuiho.png){ .ability-icon } The user fills their cheeks and spits out three bites at once: a spray of rubble in a cone in front of them. Each enemy takes one blow, twice as strong up close.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage up to 4 blocks | 24 |
| Damage farther | 12 |
| Range | 8 blocks |
| Spends | 3 bites |
| Charge | 1 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s |
| Damage up to 4 blocks | <span class="awk-v">24 (+12)</span> |
| Damage farther | <span class="awk-v">12 (+6)</span> |
| Range | 8 blocks |
| Spends | 3 bites |
| Charge | 1 s |

</div>

- The cone opens 22 degrees on each side of the user's look, and the foe must be in sight.
- Awakened, a mouth of the ground opens beside the user for this one too, but it adds no damage.

## Yukigesho { #yukigesho }

![](../abilities/yukigesho.png){ .ability-icon } *Active · Burrow*

Press, on earth, sand, gravel or snow: the user goes down into it and runs under it, out of reach. The earth that jumps over them shows where they are. Press again, or wait for the end: the ground splits and shakes for half a second, then a giant mouth comes out and shuts on everyone there.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s, from the way out |
| Damage | 18 |
| Duration | 4 s at most, the shaking included |
| Width | 3 blocks, the mouth |
| Speed | 5.6 blocks a second |
| Warning | 0.5 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 16 s, from the way out |
| Damage | <span class="awk-v">18 (+9)</span> |
| Duration | 4 s at most, the shaking included |
| Width | <span class="awk-v">6 blocks</span>, the mouth |
| Speed | 5.6 blocks a second |
| Warning | 0.5 s |

</div>

- **The ground** must be deep enough for the user's size, and away from water. Nothing is dug: the ground is left whole.
- **A second press** does nothing in the first 0.5 s.
- **Under the ground** the user uses no other technique.
- **Observation Haki**: an enemy with it on sees the ground shake a full second before. When such an enemy is within 5 blocks of the way out, the mouth waits for that second after a press too.
- The mouth shuts 0.25 s after the user is out, and moves with them.
- **Thrown out** by water or a protected area before the ground shook, the user comes up without a bite.
- The user cannot dive in the middle of Devouring Rush.
- In a form of [Baku Baku Shock](#baku-baku-shock), it works in the earth's only, and lasts 6 s there.

## Baku Baku Shock { #baku-baku-shock }

![](../abilities/baku-baku-shock.png){ .ability-icon } *Active · Transformation*

Press: the user's body turns into what they ate the most, twice as big and tougher, for as long as there is something in their stomach. One bite goes every 12 s. Press again to be oneself.

**Hold the use key with an empty main hand**: the barrels of the body shoot, every 2 s, at a target or not. Each shot takes a bite and bursts on the first enemy or wall it meets.

**Eat something else and the form changes with it**, 2 s at least after the last change.

Awakened, the body has a second storey, with two more barrels that fire with the others.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s, once it ends |
| Duration | 12 s for each bite, 96 s with a full stomach |
| Size | x2 |
| Max Health | about x1.4, plus what the form adds |
| Punch Damage | +4 |
| Step Height | one block |
| Damage of a shot | 16 |
| Range of a shot | 34 blocks |
| Radius | 4.2 blocks, the burst |
| One shot every | 2 s |
| Spends | 1 bite every 12 s, 1 for each shot |
| Charge | 0.8 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 15 s, once it ends |
| Duration | 12 s for each bite, 96 s with a full stomach |
| Size | x2 |
| Max Health | about x1.4, plus what the form adds |
| Punch Damage | +4 |
| Step Height | one block |
| Damage of a shot | <span class="awk-v">16 (+8)</span> |
| Range of a shot | 34 blocks |
| Radius | 4.2 blocks, the burst |
| One shot every | 2 s |
| Spends | 1 bite every 12 s, 1 for each shot |
| Charge | 0.8 s |

</div>

### The six forms { #baku-forms }

| Form | Max Health | Armor | Toughness | Speed | Pushes ignored | What it has of its own |
|---|---|---|---|---|---|---|
| **Stone**, a house | +6 | +9 | +3 | -20 % | all | its shots burst over 6.4 blocks |
| **Metal**, a cannon | +4 | +8 | +3 | -15 % | all | its shots throw the foe 4.5 blocks away |
| **Earth**, a mound | +6 | +6 | +2 | -5 % | half | [Yukigesho](#yukigesho) works, for 6 s |
| **Wood**, a tree | +8 | +4 | +1 | as usual | half | its shots slow the foe by 15 % for 2 s |
| **Fire**, a bomb | +2 | +4 | 0 | +10 % | a quarter | its shots burn: 1 damage a second (1.5 awakened) for 3 s |
| **Glass**, a lantern | 0 | +2 | 0 | +15 % | a quarter | its shots go 51 blocks; 2 damage (3 awakened) to whoever strikes it up close, once every 2 s |

- **The health of the form** is added first, then the size multiplies the whole. It is never a heal: the user keeps the same share of their health as they turn, change or come back. The base mod stops all health at 3,000.
- **The distances above are those of the form**, twice a man's height: the ability screen gives a man's (24 blocks, 3 for the burst). The other techniques reach farther in the form too, but hit no harder and wait no longer.
- **It ends** when the stomach is empty, at a second press, when the user dies, leaves the game or changes world, and when the sea or seastone cuts their power. The bite under way is lost.
- **What still works**: the whole kit, but Devouring Rush and Slim Up, and Yukigesho outside the earth form. Baku Munch fills the stomach, so it makes the form last.
- **Chests, doors, villagers** and the rest keep their click: no shot leaves. Nor does one with something in the main hand.
- **An enemy is hurt only once by a shot**, however many barrels fire.
- **The burn** does not add up: struck again, the foe burns from the start. Water puts it out, and what fire cannot hurt does not burn.
- **Under a ceiling or against a wall**, the user grows only as much as there is room, and gets the rest once out of there. Nothing is broken.
- A [Slim Up](#slim-up) under way ends as the user turns.

## Ningen Heiki { #ningen-heiki }

![](../abilities/ningen-heiki.png){ .ability-icon } *Active · Area*

Press: cannons and blades come out of the user's whole body, then fire all around. Those in front take the heaviest blow, then the blades a moment later; those at the sides and behind take half of the first blow and no blade.

Awakened, weapons also come out of the ground around the user, and the shots and the blades go farther.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 50 s |
| Damage in front | 36 (28, then 8 from the blades) |
| Damage at the sides and behind | 14 |
| Range | 10 blocks |
| Spends | 4 bites |
| Charge | 1.2 s |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | 50 s |
| Damage in front | <span class="awk-v">36 (+18)</span> (28, then 8 from the blades) |
| Damage at the sides and behind | <span class="awk-v">14 (+7)</span> |
| Range | <span class="awk-v">16 blocks</span> |
| Spends | 4 bites |
| Charge | 1.2 s |

</div>

- "In front" is 60 degrees on each side of where the user faces.
- The blades leave 0.3 s after the shots. Walls stop both.
- The weapons of the ground add no blow of their own: each enemy still takes the shots once and the blades once.

## Slim Up { #slim-up }

![](../abilities/slim-up.png){ .ability-icon } *Active · Body*

Press, on the ground: the user eats themselves from the feet up until only their head is left, then comes out of it slim. For 10 s they run much faster, walk up a block without jumping and jump three blocks higher, without hurting themselves as they land. The rest of the kit still works meanwhile. The awakening changes nothing here.

| Stat | Value |
|---|---|
| Cooldown | 30 s, once it ends |
| Duration | 10 s |
| Charge | 1.5 s |

**Stats while active**

| Stat | Value |
|---|---|
| Speed | +80 % |
| Jump Height | +3 |
| Step Height | +0.4 |
| Fall Resistance | +3 |

- **While they eat themselves**, the user cannot move, strike, mine or use another technique. After 0.65 s only the head is left: a target 0.8 blocks high, which can still be hit.
- **One blow worth 15 %** of their max health during that time stops it. Once slim, no blow does.
- **Press again** to be oneself before the end (not in the first 0.5 s). The sea and seastone end it too.
- If it ends in the air, the landing is still soft, for 5 s at most.
- It does not work in a form of [Baku Baku Shock](#baku-baku-shock), and turning into one ends it.

## Baku Baku Factory { #baku-factory }

![](../abilities/baku-factory.png){ .ability-icon } *Active · Utility · ALT modes*

Two modes, switched with the mode key (the icon and the name follow). NPCs use neither.

### Baku Baku Factory { #factory }

![](../abilities/baku-factory.png){ .ability-icon } The default mode. The door of the user's belly opens on a crafting table, to use anywhere. No cooldown and no bite to pay. It closes if the sea or seastone cuts the user's power.

### Baku Baku Fusion { #baku-fusion }

![](../abilities/baku-fusion.png){ .ability-icon } Press: the user swallows a creature in front of them. Press again within 10 s to swallow a second one: they come out as a single creature, with the body of the first and the head of the second, which fights for the user. Press again to split it.

| Stat | Value |
|---|---|
| Cooldown | 60 s, once the creature is gone |
| Range | 5 blocks |
| Time to find the second | 10 s |
| Duration | 30 s |
| Its health | the health of both together, 60 at most |
| Its blow | 3, every 5 s |
| Charge | 1 s for each creature |

- **Nothing is lost.** When the time is up, when the user splits it, dies or leaves, when it is more than 64 blocks away or when the server stops, both creatures come back as they were.
- **If it is beaten**, both come back with half their health at most. Nothing is dropped, and nobody gets experience for it.
- **If no second creature is found in time**, the first one is let go unharmed.
- **Cannot be fused**: bosses, wardens, elder guardians, shulkers, villagers and traders, NPCs, creatures that are tamed, named, on a leash, ridden or riding, and those that already serve somebody. Nor a creature more than twice the user's size.
- It strikes who hurts the user, then whom the user strikes, and follows the user otherwise. It takes the orders of the base mod's Command. The user's own blows do not hurt it.
- The press that splits it does nothing in the first 0.5 s.
- The awakening does not change its blow.

<div class="awk-only" markdown>

## Baku Baku Sekai { #baku-baku-sekai }

![](../abilities/baku-sekai.png){ .ability-icon } *Active · Area · Awakening*

Awakened. The user kneels and bites the ground, and the whole place becomes a mouth: a tongue, a gum, and twenty-four huge teeth around it. It bites **three times**, on every enemy inside. About two seconds before each bite, glowing hollows open in the ground: whoever stands in one is safe. They move after each bite.

The user can move and fight meanwhile. Press again to close it early. Its figures are made for the awakened fruit: the awakening's x1.5 does not apply to it.

| Stat | Value |
|---|---|
| Cooldown | 120 s, once it ends |
| Damage | 25, then 25, then 40 |
| Radius | 32 blocks |
| Bites | 5 s, 9 s and 13 s after the press |
| Hollows | 19 for each bite, 2 blocks in radius, lit 2.1 s before it |
| Charge | 3 s |

- **The cast** is made on the ground, and the user does not move during it.
- **To be safe**, stand in a hollow or leave the place: a hollow is never more than 6 blocks away for a mouth of a man's size. A jump is not enough: the teeth reach up to 14 blocks over the ground, and 6 under it.
- **The first two bites** come down from the edge to the middle, in 0.25 s. The last one falls everywhere at once.
- **Closed early**, it does not bite any more, and leaves no hole if the last bite has not come.
- **It ends** if the user dies, changes world, or if the sea or seastone cuts their power.
- **The teeth of the edge** are blocks, 10 to 14 high, and they go when it ends. None grows on a body or on a building.
- **The hole**: with the last bite, a player's mouth leaves a hole 16 blocks wide and up to 6 deep in the middle. What is built stays, and so does what holds items. The user goes down with the ground without a fall.
- **What stays** is the server's choice: AkumaLib's `awakeningTerrain`, in `config/akumalib-server.toml`. `FRUIT` (default) or `KEEP`: the hole stays. `GIVE_BACK`: the ground comes back. `NONE`: no block changes, teeth included, and the bites still hurt. For this fruit alone, add a line to `awakeningTerrainFruits`, for example `"inorework:baku_baku_no_mi=GIVE_BACK"`.
- **Size**: the radius grows by 8 blocks each time the user is twice as tall, 48 at most, and is never under 24.

</div>

## NPCs with this fruit

Their stomach is full from the start of a fight, with the ground they stand on. They use one technique at a time, the first of these that fits and is ready. They break no block, carry nobody and never use Baku Baku Factory.

- **Under 30 % of their health**: Slim Up, once a fight.
- **Under 60 % of their health**, with 3 bites or more and a target in sight within 16 blocks: Baku Baku Shock. They then shoot every 4 s, half as often as a player, at a target in sight within 22 blocks. Their barrels are up for 0.8 s before each shot and do not follow the target any more: step aside. In a form they use the rest of their kit, but not Devouring Rush, Slim Up nor Baku Baku Sekai, and Yukigesho only as earth.
- **Two foes or more within 8 blocks, or a target there under 40 % of its health**: Ningen Heiki. They take 1.6 s before they fire, longer than a player.
- **Three foes or more within 8 blocks**: Baku Tsuiho.
- **Within 3 blocks**: Baku Munch.
- **From 6 to 14 blocks, with nothing in the way**: Devouring Rush. Their mouth is open for 0.8 s before they go, and a wall stops them.
- **From 10 to 24 blocks**: Bero Cannon.
- **A target that hides or runs away for 1 s**, 4 to 16 blocks away: Yukigesho, if they stand on earth, sand or snow. They come out as soon as they are under it, after the same warning as a player.
- **Awakened**: Baku Baku Sekai goes before all the rest. They use it after 8 s of fight at least, on a target in sight within 24 blocks that is not running away, when they have less than 60 % of their health, two foes or more around, or 20 s of fight behind them. They do not if another NPC within 64 blocks is using its own awakening. While the hollows are lit, they strike nobody. They leave no hole, and it closes after 3 s with no foe inside.
