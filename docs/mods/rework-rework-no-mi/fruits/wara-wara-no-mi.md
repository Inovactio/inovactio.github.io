---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "hawkins"
  - "basil hawkins"
  - "straw"
  - "straw doll"
  - "dolls"
  - "lives"
  - "tarot"
  - "cards"
  - "scarecrow"
  - "awakening"
  - "awakened"
---

# Wara Wara no Mi

![](../fruit-icons/wara-wara-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Box** | ![Golden box](../../../assets/mineminenomi/golden_box.png "Golden box: texture from Mine Mine no Mi"){ .box-icon } Golden |
| **Replaces** | the base mod's Wara Wara no Mi (`mineminenomi:wara_wara_no_mi`) |
| **Abilities** | 10: 9 active, 1 passive, of which 1 unlocks once awakened |

The straw fruit of Basil Hawkins. Its user keeps a stock of **borrowed lives**: Straw Man takes a body's life as a straw doll, and with Life Minus every blow the user takes goes to one of those bodies instead. Around that stock the kit gives the straw sword and its whip, the giant scarecrow form Goma no So and its Straw Spikes, the floating Straw Man Giant with its 22 tarot cards, Straw Bind, and once awakened, Life Harvest.

Straw fears fire: in Goma no So the user takes more fire damage, the giant burns, and a straw bind comes undone in fire, unless Armament Haki says otherwise (see [Haki](#haki) and [Fire](#fire)).

Found in the base mod's **golden Devil Fruit box**, in place of the original. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability in game, with the default settings, for a user of a man's size: every ability follows its user's size, so a bigger body reaches farther and hits harder. Damage is given in health points (2 are one heart), as the ability screen shows it.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit (AkumaLib's awakened damage, x1.5, on every technique of the fruit but its awakening techniques).

## Straw Man { #straw-man }

![](../abilities/straw-man.png){ .ability-icon } *Active · Punch*

Press to ready the fist, then strike a body with an empty hand: the punch takes that body's life as a **straw doll**. It works when one of these is true:

- the user's Doriki is above the target's;
- the target is under **30 %** of its health;
- the target is a player of the user's own crew (taken with no other condition).

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Cooldown | 20 s |
| Damage | 0.8 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Cooldown | <span class="awk-v">14 s</span> |
| Damage | <span class="awk-v">0.8 (+0.4)</span> |

</div>

- **Refused**: the cooldown is only **3 s**. The user is told why: "This body's life is already held", "Your stock of lives is full", "No room in your inventory for the doll", "Their Doriki is not under yours, and they are not weakened", or "Cannot be taken" (the user himself, a body with no stats, or a player struck by an NPC).
- **A guard stops it**: a target that blocks, with a shield or with Haki, keeps its life (3 s cooldown).
- **One doll per victim on the whole server**: a body whose life is already held by anyone cannot be taken again until it gets it back.
- The victim is not told.
- A player gets the doll in his inventory; with a full inventory nothing is taken. An NPC keeps the lives it takes in itself, and never takes a player's.
- Armament Haki adds to the punch as to any hardened fist.

### The straw doll { #straw-doll }

The doll is an item named after its victim ("Steve's Straw Doll"), dyed a random colour. It stores the victim's health at the moment it was taken.

- **A life of the stock**: the dolls count in the main inventory (hotbar included) and the off hand, up to the stock (10, 12 awakened). Dolls elsewhere (a chest, the Ender Chest) are not lives.
- **Spent by Life Minus**: each blow it pays takes its amount off the stored health. At 0, or when its victim dies, the doll comes out of the user, crumbles, and the victim gets his life back.
- **Right-click your own doll** (a doll of yourself, held by you): your life comes back and the doll is gone.
- **Fire does not burn it.** A doll on the ground that falls into the void, is destroyed (by an explosion for example) or disappears after its time there (5 minutes) gives the life back to its victim, and nothing else happens to him.
- **Gone with its body**: when a body that is not a player's dies or disappears for good, its doll crumbles as that body goes, in the inventory of whoever holds it.
- **Worth nothing once its victim has his life back** another way (his death, a command): such a doll is removed by itself the next time the stock is counted.
- An offline victim whose doll is used up gets his life back at his next login.
- The base mod's straw dolls become this mod's, with the same victim, stored health, dye and name. Ope Ope no Mi's Mes treats this doll as the base mod's.

## Warabide Sword { #warabide-sword }

![](../abilities/warabide-sword.png){ .ability-icon } *Active · Weapon*

Press: a sword of straw wound over a real blade comes to the user's hand. Press again to put it away; the sword is gone as soon as the ability ends.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage | 8 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage | <span class="awk-v">10</span> |

</div>

- The sword's blows are melee blows of a weapon: AkumaLib's awakened x1.5 does not apply to them; the awakened fruit gives the +2 above instead.
- **Hardened** ![](../abilities/warabide-sword-haki.png "Hardened icon"){ .fruit-icon }: with Armament Haki on, the blade turns black, ignores **a quarter of the armour** and touches a Logia. The ability's icon turns black too.
- The base mod's own Warabide Sword item disappears from a converted player's inventory: this one comes out at the press.

## Life Minus { #life-minus }

![](../abilities/life-minus.png){ .ability-icon } *Passive*

Every blow the user takes goes **whole** to one of his lives, drawn at random: the body bound to it takes the blow in his place, with its own armour, wherever it is in a loaded world. The user takes nothing.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Lives | 10 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Lives | <span class="awk-v">12</span> |

</div>

- **What is sent**: the blow as it lands on the user after his invulnerability frames but before his armour, potions and enchantments. The victim's own armour then lowers it.
- **The lives**: his straw dolls, his [Straw Man Giant](#straw-man-giant) while it stands (it takes the blow on its own health), and The Star's straw life (see [Straw Man Card](#straw-man-card)).
- **Skipped**: a victim offline, in an unloaded place, dead, invulnerable, in creative or spectator mode, or who blocks the blow, is passed over and loses nothing; the next life is tried. With no life able to take it, the blow stays the user's.
- **Never sent**: the void and the kill command, and a blow that was itself sent by a straw doll (two Wara users holding each other's lives do not bounce a blow forever).
- **Paused** like the base mod's passives: in water, and disabled by sea-stone.
- **The gauge**: the lives held show as "held/most" beside the passive, red at 1 life or less. The picture of the tarot card drawn last shows above it.
- A victim killed by a sent blow "took a blow meant for a straw man", says the death message.

## Warabide-to { #warabideto }

![](../abilities/warabideto.png){ .ability-icon } *Active · Line*

Press: the straw of the blade unwinds into a whip that lashes along the user's look, at once (no wind-up), and strikes **every body on the line**. The first wall stops it. It works with a sword in hand or not, and strikes as hard either way: the sword held adds nothing.

| Stat | Value |
|---|---|
| Cooldown | 8 s |

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage | 12 |
| Range | 10 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage | <span class="awk-v">12 (+6)</span> |
| Range | <span class="awk-v">14 blocks (line)</span> |

</div>

- The line meets a body up to about 0.6 block past its edge.
- A lash that meets nobody still swings and pays its cooldown.
- **Hardened** ![](../abilities/warabideto-haki.png "Hardened icon"){ .fruit-icon }: with Armament Haki on, the whip turns black, ignores **a quarter of the armour** and touches a Logia.
- Slash and physical damage.

## Goma no So { #goma-no-so }

![](../abilities/goma-no-so.png){ .ability-icon } *Active · Form*

Press: after a 1-second cast, straw wraps the user into a **giant scarecrow** with long metal nails for claws: his own body grown, straw on his skin and straw shedding round him. Press again to end it early.

| Stat | Value |
|---|---|
| Cooldown | 40 s, less when ended early |
| Charge | 1 s |

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Hold | 30 s |
| Size | x2.5 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Hold | <span class="awk-v">45 s</span> |
| Size | <span class="awk-v">x3</span> |

</div>

**Stats while active**

| Stat | Value |
|---|---|
| Punch Damage | +10 (the nail claws) |
| Reach | +1.75 blocks |
| Speed | x0.85 |
| Straw Bind's hold | x1.5 |
| Straw Bind's bodies | +1 |
| Fire damage taken | x1.5 |

- **The size**: the form raises the user's size, so his health and his blows grow with the bigger body by AkumaLib's size rules. His reach grows only by the 1.75 blocks above, whatever the size would give.
- **No damage cut**: the dolls keep him alive.
- **The cooldown follows the time held**: 40 s for the whole form, less for a form ended early, never under a quarter (10 s). A cast cut short pays a share of it.
- **Hardened claws**: with Armament Haki on, the claws turn black and his melee blows deal **+20 %**.
- **Fire**: fire hurts him half again as much in this form, unless his whole body is hardened or The Sun shines (see [Fire](#fire)).
- **Pressed again** in the first 0.5 s of the form, it does not end. Other techniques do not end it either: the [Straw Man Giant](#straw-man-giant) can stand at the same time.
- [Straw Spikes](#straw-spikes) work only in this form, and [Straw Bind](#straw-bind) is stronger in it.

## Straw Man Giant { #straw-man-giant }

![](../abilities/straw-man-giant.png){ .ability-icon } *Active · Summon*

Press: a big straw man comes out of the user's sword (the sword need not be out), **floats** and fights for him. While it stands it is **one of his lives**. A [tarot card](#straw-man-card) is drawn as it comes out. Press again, from 0.5 s on, to send it back: it falls into straw.

| Stat | Value |
|---|---|
| Cooldown | 90 s, less when sent back early |
| Flies up to, above the ground | 5 blocks |
| Its blows | 4.8 |

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Stands | 60 s |
| Its health | 60, up to 180 with the user's Doriki |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Stands | <span class="awk-v">120 s</span> |
| Its health | <span class="awk-v">90, up to 270 with the user's Doriki</span> |

</div>

- **Its blows** take 4.8 health each (the tooltip writes them 12, on the base mod's scale). They are its own attacks: AkumaLib's awakened x1.5 does not apply to them. The Chariot and Judgement, dealt as the technique's own hits, get it.
- **Its health** follows the user's Doriki on a square-root curve: 60 at none, 180 at 10,000 Doriki (half again as much awakened). The tooltip shows the figure for the user's Doriki now. It is set when the giant comes out.
- **Its body** is 5 blocks tall at a man's size and takes the user's own size, not the one [Goma no So](#goma-no-so) gives: called in the form, it is as tall as out of it. It floats 0.6 block over the ground and flies up to 5 blocks above the ground under it (both grow with its size). It resists knockback (0.6) and takes no fall damage.
- **How it fights**: it attacks whoever hurts its master or whom its master strikes, and follows him when it is more than 8 blocks away with nothing to fight. It gives up a target more than 64 blocks away. It obeys the base mod's **Command** orders. Its master's own blows do not hurt it.
- **Left behind**: more than 32 blocks from its master with nothing to fight, or more than 64 in a fight, it comes out of the straw again at his side. Not while The Hermit freezes it, nor under a Stay or Guard order.
- **A life**: Life Minus may send one of the user's blows to it; it takes it on its own health.
- **It burns**: fire hurts it half again as much, unless The Sun shines.
- **The cooldown follows the time it stood**: 90 s for its whole time, less for a giant sent back early, never under a quarter (22.5 s). **Killed**, or crumbled by The Tower: the whole 90 s.
- It leaves when its master leaves, dies or changes world, gives no loot, and does not survive a world reload (it falls apart).
- The first card drawn as it comes out is never The Tower.

## Straw Man Card { #straw-man-card }

![](../abilities/straw-man-card.png){ .ability-icon } *Active · Card*

Press while the user's Straw Man Giant stands: draws a **tarot card** on it, one of the 22 major arcana at random. Each card has its effect, **not always in the user's favour**. Greyed while no giant of his stands.

| Stat | Value |
|---|---|
| Cooldown | 10 s |

The card floats above the giant for 2 s and its picture stays above Life Minus's gauge until the next draw. Three cards are against the user (IX, XII and XVIII). Every reach below grows with the user's size.

| Card | Effect |
|---|---|
| **0 - The Fool** | Two of the user's lives (the bodies of his dolls) within 16 blocks of the giant fight each other for 4 s. With a player in the pair, each takes the other's blow every second (3.2). Needs two such bodies near. |
| **I - The Magician** | For 8 s, the next straw technique the user uses ([Warabide-to](#warabideto), [Straw Bind](#straw-bind), [Straw Spikes](#straw-spikes) or [Life Harvest](#life-harvest)) is played again by the giant, from its place, at its target. |
| **II - The High Priestess** | Every body the user may fight within 24 blocks of the giant glows for 6 s. |
| **III - The Empress** | The giant is healed in full. |
| **IV - The Emperor** | The user, the giant and their allies within 8 blocks of the giant get Resistance I for 8 s. |
| **V - The Hierophant** | The giant chases its target for 6 s, with Speed II. |
| **VI - The Lovers** | For 6 s, every blow the giant takes strikes its target too, for as much. |
| **VII - The Chariot** | The giant throws a volley of long metal nails at its target, within 16 blocks and in sight: 8 damage (awakened: 8 (+4)). |
| **VIII - Justice** | For 6 s, half of every blow the user takes goes back to whoever struck it. |
| **IX - The Hermit** | Against the user: the giant stands frozen for 4 s. |
| **X - Wheel of Fortune** | Two more cards are drawn and played (never the Wheel again). |
| **XI - Strength** | For 8 s, the giant's blows deal x1.5 (7.2). |
| **XII - The Hanged Man** | Against the user: he is bound by his own straw for 2 s. Fire frees him, unless his Armament Haki is on. |
| **XIII - Death** | The giant's next blow is a scythe: a body under 15 % of its health is finished at once. |
| **XIV - Temperance** | The next 3 blows Life Minus sends to dolls cost them half their amount (the victim still takes the whole blow). |
| **XV - The Devil** | The giant's target is bound for 2 s, and its life is taken as a doll if Straw Man could take it. |
| **XVI - The Tower** | Every body the user may fight within 4 blocks of the giant is bound for 2 s, then the giant falls apart (the whole cooldown). Never drawn as the giant comes out, nor by the Wheel at that moment. |
| **XVII - The Star** | One more straw life for 30 s, worth 10 health: it takes the blows Life Minus sends it until those 10 are spent. |
| **XVIII - The Moon** | Against the user: the giant loses half its health. |
| **XIX - The Sun** | For 10 s, straw does not fear fire: no extra fire damage in Goma no So nor on the giant. |
| **XX - Judgement** | Every body of the user's lives within 16 blocks of him that he may fight takes 4 (awakened: 4 (+2)). |
| **XXI - The World** | The cooldowns left on the user's other equipped techniques are halved. |

- What the cards gave the user ends with his death.
- A Straw Man Giant called out by an NPC draws a card every 30 s while it fights.
- A Wara Wara user who ate the fruit before this ability existed gets it within seconds.

## Straw Bind { #straw-bind }

![](../abilities/straw-bind.png){ .ability-icon } *Active · Bind*

Press: straw shoots at the enemy in sight and wraps him, at once (no wind-up): he can **neither strike nor move** for 2 seconds. Fire frees him.

| Stat | Value |
|---|---|
| Cooldown | 14 s |
| Range | 8 blocks (line) |
| Hold | 2 s |
| In Goma no So, its hold | x1.5 |
| In Goma no So, its bodies | +1 |

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage | 3.2 |
| Bodies | 1 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage | <span class="awk-v">3.2 (+1.6)</span> |
| Bodies | <span class="awk-v">2</span> |

</div>

- **The bind**: the base mod's Bind and a full stop of movement, for the hold.
- **More bodies** (awakened, or in Goma no So): after the first, the nearest other bodies he may fight within 8 blocks and in sight, nearest first.
- **Fire frees** a straw-bound body as soon as it is on fire.
- **Hardened** ![](../abilities/straw-bind-haki.png "Hardened icon"){ .fruit-icon }: with Armament Haki on, the bind turns black, fire no longer frees it, and it holds **3 s**.
- **In Goma no So**: it holds half as long again (3 s; 4.5 s hardened) and takes one more body.
- No enemy in sight: "needs a target", and only a short cooldown.

## Straw Spikes { #straw-spikes }

![](../abilities/straw-spikes.png){ .ability-icon } *Active · Area*

Press, **in Goma no So** only: the user's straw bristles into spikes all round him, at once, and strikes every body near. A wall between him and a body stops its spike. Greyed outside the form.

| Stat | Value |
|---|---|
| Cooldown | 12 s |

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage | 14 |
| Range | 3 blocks (area) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage | <span class="awk-v">14 (+7)</span> |
| Range | <span class="awk-v">5 blocks (area)</span> |

</div>

- The radius is taken from the edge of his body and grows with his size, so in Goma no So's big body it reaches much farther than 3 blocks from his centre.
- Physical damage, which Armament Haki hardens.

<div class="awk-only" markdown>

## Life Harvest { #life-harvest }

![](../abilities/life-harvest.png){ .ability-icon } *Active · Awakening*

Awakened. Press: after a 2-second cast, straw bursts from the ground all round the user and runs outward, to its edge in 2 seconds. **Every body it reaches that Straw Man could take becomes a doll at once**, within his stock; the others are bound for 2 seconds. All take damage, once each.

| Stat | Value |
|---|---|
| Cooldown | 90 s |
| Charge | 2 s |
| Damage | 4 (an awakening technique: no x1.5) |
| Range | 24 blocks (area, 48 at most for a big user) |

- **The straw** runs along the ground from where the user stood: up steps of 3 blocks and down drops of 8 at most, and no more than 12 blocks above or below him in all. It does not reach a body flying over it, nor one in a cave under it. It stops where it is if the user dies or leaves.
- **A doll**: a body that meets Straw Man's conditions (Doriki under the user's, under 30 % of its health, or a crew mate), while the stock and the inventory have room.
- **Bound**: every other body hit is bound 2 s, as by Straw Bind; fire frees them unless his Armament Haki is on.
- A cast cut short pays a share of the cooldown.
- Needs the awakened fruit. Played again by the giant through The Magician, the lives it takes go to the giant's master.

</div>

## Haki { #haki }

Armament and Observation Haki change the straw:

- **Armament Haki on** (hardening): the [Warabide Sword](#warabide-sword) and [Warabide-to](#warabideto) turn black, ignore a quarter of the armour and touch a Logia; [Straw Bind](#straw-bind) turns black, fire no longer frees it and it holds 3 s; in [Goma no So](#goma-no-so) the nail claws turn black and deal +20 %. The three abilities' icons turn black while it is on.
- **Full-body hardening on**: straw no longer fears fire (no extra fire damage in Goma no So).
- **Observation Haki aura mastered**: the user senses his lives. The bodies of his dolls within 64 blocks are outlined through walls, for his eyes only, and he is told "One straw life left" when he holds a single one.

## Fire { #fire }

The straw's weakness:

- in Goma no So, fire hurts the user **half again as much**;
- the Straw Man Giant takes fire damage half again as much;
- a straw bind that is not hardened comes undone in fire, freeing its prisoner;
- the dolls never burn: no life is lost to fire.

Full-body Armament Haki removes the weakness for the user, and **XIX - The Sun** removes it for 10 s for him and his giant.

## NPCs { #npcs }

Captains, notorious NPCs and other fruit users of the base mod can draw the Wara Wara no Mi and fight with it.

- **Their lives** are the dolls they took (never from a player) and **their men present**: the allied base mod NPCs around them within 32 blocks, up to the stock. Life Minus sends their blows to those.
- They call out the Straw Man Giant against a target they see, draw a card every 30 s while it fights, and send it back once the fight has been over for 5 s.
- When an NPC dies or disappears for good, every life it took goes back.
- Their [Goma no So](#goma-no-so) always stands its whole time (30 s, 45 s awakened).
- An NPC that takes out the Warabide Sword puts its own weapon away, and takes it back after.
- Life Harvest only with an awakened fruit and a target within 12 blocks.

## From the original fruit { #conversion }

A player who ate the base mod's Wara Wara no Mi gets this one when he logs in. Straw Man, Warabide Sword and Life Minus keep their places on his ability bar; the other abilities are unlocked. His base mod straw dolls become this mod's, with the same victim, stored health, dye and name, and the base mod's Warabide Sword item goes away.
