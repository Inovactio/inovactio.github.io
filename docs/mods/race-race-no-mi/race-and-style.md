---
tags:
  - fighting style
  - swordsman
  - brawler
  - sniper
  - black leg
  - art of weather
  - creator book
  - race sheet
  - gauges
  - auto-crawl
  - hybrid
  - devil fruit form
  - book order
---

# Race and style

How a race works with the base mod's fighting styles, and what Race Race no Mi shows a player about their race: the creator book's lines and order, a race's body under a Devil Fruit form, the race sheet, the gauges on the HUD, and the two client settings.

## Race and fighting style { #style-links }

Some races fight better with one of the base mod's fighting styles, chosen in the character creator: their own techniques hit **25 % harder** (x1.25) in that style. Only the race's own techniques are raised, never the base mod's style techniques, and a player has one style, so two links never add up. Each link is a line of the race's passive in its tooltip and in the creator book.

| Race | Style | What is raised |
|---|---|---|
| [Giants](giants.md), and the [Wotan](wotan.md) who share their techniques | Swordsman | *Since 1.0.0.* the damage of the six giant techniques: Stomp, Giant's Grip, Boulder Throw, Hakoku, Elbaf Charge, Continent Puller (Dorry fights with a sword, Brogy with an axe) |
| [Minks](minks.md) | Swordsman or Brawler | *Since 1.0.0.* the damage of every mink technique (Electro through the blade as through the fists) |
| [Sky People](sky-people.md) | Art of Weather | *Since 1.0.0.* the damage of the dial techniques: Axe Slash, Impact, Breath Gale, Dial Blend (the Clima-Tact was remade with Skypiea's dials) |
| [Cyborgs](cyborgs.md) | Sniper | *Since 1.0.0.* the damage of the five shots: Franky Cannon, Franky Radical Beam, Franky Rocket Launcher, Coup de Vent, Weapons Left |
| [Kuja](kuja.md) | Sniper | the Kuja techniques: Serpent Strike, Serpent Bind, Kuja Volley |
| [Longarm Tribe](longarm.md) | Brawler | the damage of the four striking techniques (Reaching Fist, Long Grab, Wide Sweep, Arm Sling); Arm Vault reaches and springs 25 % farther, and Arm Sling throws 30 % faster |
| [Longleg Tribe](longleg.md) | Black Leg | the damage of the two kicks (Low Sweep, Falling Heel); Long Stride goes 25 % farther, and Great Leap's leap grows by the square root of 1.25 (about 12 % farther and higher) |
| [Snakeneck Tribe](snakeneck.md) | Brawler or Sniper | the damage of the three blows (Long Headbutt, Neck Coil, Neck Whip); Neck Sway lasts 25 % longer |

Other races work with an item or a body rather than a style: the Oni with a blunt weapon ([Oni](oni.md)), the sky people with the dials ([Sky People](sky-people.md)), and every human with the Rokushiki, whose cooldowns are 15 % shorter for them ([Rokushiki](rokushiki.md)).

## The creator book { #creator-book }

*Since 1.0.0.* The character creator (AkumaLib's book) shows **stat lines** beside each race's preview: the key figures of the race's passives, the same lines and figures as their tooltips, in green. A sub-race's page adds its own passives' lines under its race's. A page holds 1 to 4 lines; the Cyborg, whose body is made of parts, has none. A description or a line too long for the page ends on "...", and the whole text shows in a tooltip while the mouse is over it.

<figure markdown="span">
  ![The creator book on the Fishman race](ingame/book-fishman.webp){ loading=lazy }
  <figcaption>The Fishmen in the creator book, their stat lines in green</figcaption>
</figure>

**The order of the races** (*since 1.1.0, on Minecraft 1.21.1*): after the base mod's races (and Cart's Addons' own, when it is installed), the book shows the Sky People, the Giants, the Oni, the Tontatta, the Lunarians, the Merfolk, the Buccaneers, the Modified Humans, the Wotan, then the Longarm Tribe, the Longleg Tribe, the Snakeneck Tribe, the Half Giant, the Kuja and the Three-Eye Tribe: the order of this site's Races menu. In 1.0.0 the Wotan and the Longarm Tribe shared one place, so which of the two came first could change. Nothing saved depends on this order: a player's race is kept by its id.

A node that asks a number of uses of other techniques shows each count on its tooltip, read again at every drawing, in green once reached. None of Race Race no Mi's nodes asks one now: Rokuogan opens once the six Rokushiki are bought ([Rokushiki](rokushiki.md)). The six's uses are still counted, and the race sheet shows them.

## Under a Devil Fruit form { #forms }

*Since 1.1.0, on Minecraft 1.21.1 (with AkumaLib 7.3.0).* A **hybrid that is a man with additions** keeps the race's body: wings, a flower, a shell or horns put over the player's own body, nothing of it hidden or reshaped. The base mod's Hana Wings, Hana Calendula, Kame Walk and Punk Corna Dio are of that kind.

- **A long body stays long**: a [Longleg](longleg.md) keeps his long legs, a [Longarm](longarm.md) his long arms, a [Snakeneck](snakeneck.md) his neck and a [Buccaneer](buccaneers.md) his broad chest. The form's additions sit on the real limbs: wings on the back of a broad chest, what grows at a hand at the end of a long arm. Armour, a cape, held items, first person and the size stay the body's, as without a form.
- **A size form** (the player's own body made bigger or smaller: Deka, Gomu Gigant, Mini, Inga Zarashi, Volt Amaru) makes the same body bigger or smaller: a Longleg in Deka is a big Longleg.
- **The race's marks stay** under such a form: the [sky people](sky-people.md)'s wings and antennae, a [mink](minks.md)'s ears and tail, a [fishman](fishmen.md)'s fins, crest and tail, a [Tontatta](tontatta.md)'s tail and nose, the [Oni](oni.md)'s horns. A mark gives way only where the form's own model takes that spot: the back under the form's own wings or shell (Hana Wings, Kame Walk), the face under a muzzle or a beak, the skull under a hood or animal ears, the tail under a tail of the form's.
- **A whole beast** (a full form), or a hybrid that hides or reshapes the body, keeps its own model, on a man's body at the player's size.

This comes with AkumaLib 7.3.0, which Race Race no Mi 1.1.0 needs. On Minecraft 1.20.1, any form or hybrid gives back a man's body at the player's size until it ends.

## The race sheet { #race-sheet }

*Since 1.0.0.* In the base mod's character screen, a third plank beside Professions and Titles, **Race**, opens a read-only sheet for a player with a race, in the base mod's open book:

- **Left page**: the race and sub-race with the creator book's icon (or "Main race - no sub-race"), the body's size ("Size x1.25 (2.25 blocks)", for example), the creator book's bonus lines, and the race's passives (the base mod's tooltip on hover).
- **Right page**: the **lineage traits**, by birth or grafted by the Nomi Nomi no Mi of [Missing Missing no Mi](other-mods.md#missing), and the **arts known** (Rokushiki, Fish-Man Karate), how each was learnt ("by birth", or "mark from an instructor"), and each counted technique's uses (the Rokushiki's six). The page turns when it runs past the book.

It is read from AkumaLib's shared lists, so another addon's race shows there too.

<figure markdown="span">
  ![The race sheet of a Fishman](ingame/sheet-fishman.webp){ loading=lazy }
  <figcaption>A fishman's race sheet</figcaption>
</figure>

## Gauges on the HUD { #hud }

*Since 1.0.0.* In combat mode, three races have a gauge under their passive's icon on the base mod's ability bar, shown only while it has something to say:

| Race | The gauge | When |
|---|---|---|
| [Sky People](sky-people.md) | the altitude's factor, for example "x1.28", in blue: the figure their stats, dial bonus and Mantra are multiplied by | above Y 128, or anywhere in Sky Island's Skypiea (x1.50) |
| [Lunarians](lunarians.md) | "Lit" in gold or "Out" in grey: the flame on the back | always, for a Lunarian |
| [Oni](oni.md) | the Drunken Mood drawn ("Laughing", "Crying", "Angry", "Depressed") and its seconds left, in the mood's colour | while a mood is on |

The client setting **Race Gauges** (Options > Controls, or `raceGauges` in `config/racenomi-client.toml`) hides them.

## Auto-Crawl { #auto-crawl }

A race taller than a man hunches under a low roof, and where even the hunch does not fit, the game puts it on all fours. *Since 1.0.0* each player chooses, with the **Auto-Crawl** button in Options > Controls, under Auto-Jump (`autoCrawl` in `config/racenomi-client.toml`):

- **ON** (the default): the game's own choice, the body crawls where neither standing nor hunching fits.
- **OFF**: the body steps up to 1 block aside to stand or hunch instead, and crawls only while Sneak is held or where it has nowhere else to go.

Either way, a body bent narrower that lets go of Sneak beside a block stands up a step aside instead of staying bent, hands on the ground. The server is told each player's choice when they join and at each change. More on hunching and crawling on the [Giants](giants.md) page.

All settings: [Configuration](configuration.md).
