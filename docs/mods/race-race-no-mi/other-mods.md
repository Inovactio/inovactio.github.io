---
tags:
  - sky island
  - impel down
  - cruise
  - missing missing no mi
  - awaken
  - compatibility
  - incompatible
  - reborn mmnm races
  - dials
  - waver
  - prisoners
  - lineage factor
---

# With other mods

Race Race no Mi needs only Mine Mine no Mi and [AkumaLib](../../akumalib/index.md). The other addons below are optional: each reads Race Race no Mi's races through AkumaLib, so neither needs the other, and without Race Race no Mi they work as before.

!!! note "On Minecraft 1.21.1"
    Cruise Cruise no Mi is on 1.20.1 only for now, and Awaken Awaken no Mi stays on 1.20.1: what this page says about them holds on 1.20.1. Sky Island, Impel Down and Missing Missing no Mi have 1.21.1 files. See [Moving to 1.21.1](../../moving-to-1.21.1.md).

| Mod | What the races change there |
|---|---|
| [Sky Island](#sky-island) | its people are of the sky people; Jet, Ball and Water Dials and the Waver obey the sky people better; the sky people are at their strongest in Skypiea |
| [Impel Down](#impel-down) | prisoners of every race, the giants in their own cells, the Kuja women only |
| [Cruise Cruise no Mi](#cruise) (1.20.1 only) | the modified humans are feared at its markets and in its villages; a trait of their people for each race; the Fishman Karate Master in its villages |
| [Missing Missing no Mi](#missing) | a Lineage Factor for every race, grafted by the Nomi Nomi no Mi; the Oni's horns in a Zoan form; the Dalmatian's Rokushiki |
| [Awaken Awaken no Mi](#awaken) (1.20.1 only) | the leopard's awakened Rokushiki |
| [Cart's Addons](#carts-addons) | its Sky Folk leave the character creator |
| AkumaLib's second fruit | the cyborgs' [Green Blood Heart](#green-blood-heart) holds any mod's Devil Fruit |

!!! warning "Not with Reborn MMnM Races"
    Both mods rework the same races' ability trees: play with one or the other. See [Known incompatible mods](../../incompatible-mods.md#reborn-mmnm-races).

## Sky Island { #sky-island }

### Sky Island's people are of the sky people { #sky-npcs }

*Since Sky Island 1.1.0.* With Race Race no Mi installed, Sky Island's people are of Race Race no Mi's [sky people](sky-people.md), with the race's passives and the NPC use of its techniques ([NPCs](npcs.md#techniques)):

| Race | Sky Island's NPCs |
|---|---|
| Skypiean | Skypiean, Skypiean Merchant, Waver Dealer, White Beret Guard, White Beret Captain |
| Shandia | Shandia Warrior, Shandia Chief |
| Birkan | Birkan, Birkan Guard, Birkan Merchant, Birkan Dial Craftsman; Enel, Satori, Shura, Gedatsu, Ohm, Divine Soldier, Divine Soldier Commander (Enel's army came with him from Birka); Master of the Art of Weather (Haredas was born there) |
| none, they stay human | Weatheria Scientist, Weather Vendor |

- Given once, the first time the NPC appears in a world with Race Race no Mi, a world made before included, and kept.
- **One pair of wings.** Sky Island's people draw their own wings and antennae: Race Race no Mi draws none of its own on them (Sky Island lists them in the entity tag `racenomi:race_drawn`, see [Configuration](configuration.md#data-packs)).

### Dials obey the sky people { #dials }

The sky people master dials: the base mod's dials hit harder for them and are ready sooner ([Sky People](sky-people.md)). *Since Sky Island 1.1.0* three of Sky Island's own dials, those with a strength to grow, follow the same bonus: **+25 % for the sky people, +40 % for a Skypiean**, both grown by the altitude (x1 at Y 128 and under, x1.5 at Y 256 and over, and everywhere in Skypiea).

| Sky Island's dial | Without the race | Sky people, low | Skypiean, low | Sky people, in Skypiea | Skypiean, in Skypiea |
|---|---|---|---|---|---|
| Bonus | none | +25 % | +40 % | +37.5 % | +60 % |
| **Jet Dial**: the throw's speed | 2.2 | x1.25 | x1.4 | x1.375 | x1.6 |
| **Ball Dial**: the cloud holds | 5 s | 6.25 s | 7 s | 6.9 s | 8 s |
| **Water Dial**: the jet's reach | 6 blocks | 7.5 | 8.4 | 8.25 | 9.6 |
| **Water Dial**: its push | 1.2 | 1.5 | 1.68 | 1.65 | 1.92 |
| **The three**: ready again after | 0.5 s (10 ticks) | 0.4 s (8 ticks) | 0.3 s (6 ticks) | 0.3 s (6 ticks) | 0.2 s (4 ticks) |

A body grafted with the Sky People Lineage (the [Nomi Nomi no Mi](#missing)) has the sky people's +25 %, times the altitude, weakened as the graft is. Sky Island's other dials have no strength to grow and stay as they are.

### The Waver { #waver }

*Since Sky Island 1.1.0.* A rider of the sky people (Birkan, Shandia) rides a Waver **x1.25** as fast and turns x1.25 as fast; a **Skypiean**, raised on the waver, **x1.4**. The whole push grows by that factor, so the top speed does too, and the turn is tighter, taken at speed. This reads the rider's race only: a grafted lineage does not count, and the altitude does not change it.

### At their strongest in Skypiea { #skypiea }

The sky people grow stronger the higher they stand: their stats, their dial bonus and their Mantra are multiplied by a factor from x1 at Y 128 to **x1.5 at Y 256**, in any dimension. In **Sky Island's Skypiea** the factor is always x1.5, whatever the height. The [HUD gauge](race-and-style.md#hud) shows it.

## Impel Down { #impel-down }

*Since Impel Down 0.2.0.* With Race Race no Mi installed, Impel Down's prisoners are of every race, more of them and rarer ones the deeper. Each race has its own chance, in percent of a level's prisoners; the humans have the rest. Without Race Race no Mi every prisoner is human.

| Race | Level 1 | Level 2 | Level 3 | Level 4 | Level 5 | Level 6 |
|---|---|---|---|---|---|---|
| Fishmen (the base mod's) | 3 % | 4 % | 5 % | 6 % | 7 % | 8 % |
| Fishmen: Octopus, Whale Shark, Pufferfish, Hammerhead | 0.5 % each | 0.5 % each | 0.5 % each | 0.5 % each | 0.5 % each | 0.5 % each |
| Minks (the base mod's) | 0.05 % | 0.05 % | 0.05 % | 0.05 % | 0.05 % | 0.05 % |
| Minks: Cat, Jaguar, Polar Bear, Bull | 0.02 % each | 0.02 % each | 0.02 % each | 0.02 % each | 0.02 % each | 0.02 % each |
| Longarm, Longleg, Snakeneck Tribes, Half Giant | 0.05 % each | 0.05 % each | 0.05 % each | 0.05 % each | 0.05 % each | 0.05 % each |
| Tontatta, Skypiean, Shandia, Birkan | 0.05 % each | 0.05 % each | none | none | none | none |
| Cyborg | none | 0.05 % | 0.05 % | 0.05 % | 0.05 % | 0.05 % |
| Modified Human | none | none | 0.05 % | 0.05 % | 0.05 % | 0.05 % |
| Kuja (women only) | none | none | 0.02 % | 0.02 % | none | none |
| Wotan | none | none | none | 0.05 % | 0.05 % | 0.05 % |
| Oni | none | none | none | 0.05 % | 0.05 % | 0.05 % |
| Buccaneer | none | none | none | none | 0.02 % | 0.02 % |
| Elbaf Giant | none | none | 2 % | 3 % | 3 % | 4 % |
| Ancient Giant | none | none | none | none | none | 1 % |
| Lunarian | none | none | none | none | none | 0.01 % |

- **The giants' cells.** A body of size 3 or more (a Wotan, a giant) is jailed only in a giants' cell, a cell 11 blocks high or more: a giants' cell holds only giants, and stays empty with none to draw. A man's cell draws among the others; a bigger body (an Oni, a Buccaneer) that does not fit in it gives its chance to the human. Since Impel Down 1.0.0 (1.21.1), level 6 has four wide giants' cells, one at each avenue's end, each with 0 to 5 giants of every kind, and the last cell of each row holds the races between a man and a giant (lunarians, whale shark fishmen, polar bear minks, oni, buccaneers, half giants), who leave by its man's door bent over or crawling.
- **The Kuja are women only**, as among the pirates: 6 prisoners in 30 are women, so a woman of levels 3 and 4 is a Kuja at 0.1 %, a man never.
- A prisoner of a race holds its passives and uses its techniques ([NPCs](npcs.md#techniques)); a modified human wears a Raid Suit over the uniform, a cyborg its parts.
- The weights are a data pack: `data/inoimpel/prison_races/level1.json` to `level6.json`. More in Impel Down's [prisoners](../impel-down/prisoners.md).

## Cruise Cruise no Mi { #cruise }

### The modified humans are feared { #unsociable }

A modified human of the Germa (not a hidden one, who kept their emotions) has the flaw **Unsociable**: Minecraft's villagers and wandering traders and the base mod's traders sell to them at x1.25 and pay them 25 % less ([Modified Humans](modified-humans.md)). AkumaLib tells other mods the state, and *since Cruise 0.9.0* Cruise Cruise no Mi treats them as **feared, not refused** (before, its merchants and village heads turned them away):

| Where | A modified human |
|---|---|
| Cruise's market stalls | buys at **x1.25**, sells at **x0.75** ("They fear you: dearer to buy, less for what you sell") |
| A village's reputation | gains count **half** (x0.5), losses in full; never past the top of **Friend**, never Hero |
| The town hall | its head deals with them, but they can never take a village by trust: a village may fear them, it never trusts them |
| The bounty office | signs them up once the town **Likes** them (others must be a Friend) |

More on Cruise's [villages](../cruise/villages.md).

### Traits of the races { #cruise-traits }

A new Cruise character can be born with a trait of their people, drawn only for that race. *Since Cruise 0.9.0* the races that had none have theirs (the Kuja, the Three-Eye, Longarm, Longleg and Snakeneck Tribes, the Half Giant, and the minks of every kind).

| Race | Qualities | Flaws |
|---|---|---|
| Fishmen (the base mod's race) | Kin of the Sea | Dry Skin |
| Wotan | Kin of the Sea, Hearty Eater | Dry Skin, Sinks the Boat |
| Merfolk | Shoal Caller | Hunted |
| Giants | Hearty Eater | Sinks the Boat |
| Half Giant | Hearty Eater | |
| Lunarians | Warm Blood | Hunted |
| Oni | Fearsome | Feared |
| Buccaneers | Kind Soul | Hunted |
| Tontatta | Quick Harvest | Sweet Tooth |
| Modified Humans | Fearless | |
| Sky People | Light Body | Sky Sick |
| Kuja | Huntress: shots and throws deal 10 % more damage | |
| Three-Eye Tribe | Stone Reader: the treasure maps they read are drawn finer, the hints reach a block further (never with Treasure Nose) | Hunted |
| Longarm Tribe | Long Line: fish bite 15 % sooner | |
| Longleg Tribe | Wader: 20 % faster in shallow water up to 2 blocks deep | |
| Snakeneck Tribe | Lookout: a hostile creature within 24 blocks that goes for them glows for them 3 s | |
| Minks, every kind | Keen Nose: rare creatures within 32 blocks glow for them (never with Tracker) | Thick Fur: 10 % slower and 10 % hungrier in hot and dry places |

Every trait's figures: Cruise's [traits](../cruise/traits.md).

### And more { #cruise-more }

- The [Fishman Karate Master](npcs.md#teachers) also visits players in Cruise's villages.
- The Germa 66 ration box of the modified humans is crafted at Cruise's Inventor, from level 30 (4 iron ingots, 4 redstone, a diamond), instead of the crafting table.
- A Cruise raid's men may form a [crew of one race](npcs.md#crews).

## Missing Missing no Mi { #missing }

### Lineage Factor { #lineage-factor }

Every race and sub-race of Race Race no Mi, and each of the base mod's mink kinds, has a **Lineage Factor**: a trait with the same numbers and the same look as its passive (horns, tails, fins, wings, skins), never its size. The **Nomi Nomi no Mi** of Missing Missing no Mi grafts it on another body, through AkumaLib's grafted traits; past three traits a body grows unstable. The race and sub-race traits:

- Sky People, Skypiean, Birkan, Shandia; Elbaf, Ancient; Oni; Tontatta; Buccaneer, Broad, Stout and Great Buccaneer; Saw-shark, Ray, Garfish, Octopus, Whale Shark, Pufferfish, Hammerhead; Merfolk, Mermaid, Great Merfolk; Wotan; Dog, Lion, Bunny, Cat, Jaguar, Polar Bear and Bull Mink; and *since 1.0.0* Longarm, Longleg, Snakeneck, Kuja, Three-Eye and Half Giant.
- Three races take Missing's own trait as theirs: the fishmen Missing's **Fish-Man Strength**, the giants Missing's **Giant Lineage**, the Lunarians Missing's **Lunarian Traits** (drawn with a Lunarian's skin, and found only on a Lunarian of Race Race no Mi).
- A race's own trait is never grafted on that race. Cyborgs and modified humans have no blood, so no trait.
- A vanilla **pufferfish** lends Race Race no Mi's Pufferfish Lineage.
- Some traits give a bonus of the moment, put back every half second: the Skypiean, Birkan and Shandia traits grow with the altitude, the Ray's with bare hands, the Merfolk's and the Mermaid's in the sea, the Dog Mink's beside its pack. *Since 1.1.0, on Minecraft 1.21.1*, a creature that loses its last lineage trait loses those bonuses with it; before, a mob (not a player) could keep them.
- The [race sheet](race-and-style.md#race-sheet) lists a player's traits, by birth or grafted.

### The Oni's horns in a Zoan form { #oni-horns }

An [Oni](oni.md) keeps his horns in a whole Zoan form of Missing Missing no Mi that has a head, *since Missing 9.1.0* in the same shape as in his own body (before, a Zoan form could show one of the five classic shapes instead of an Oni's own).

### Rokushiki techniques of the fruits { #rokushiki-fruits }

The Dalmatian's techniques (Inu Inu no Mi, model Dalmatian) are the user's Rokushiki: Kiba Shigan asks the user to know Shigan, and so on. *Since 1.0.0* the [Rokushiki](rokushiki.md) are taught, never known by birth: such a technique first needs the Rokushiki art's mark (from the Rokushiki Instructor, or a player who knows the art) and that Rokushiki technique bought. The techniques keep their names and ids, so what a player already had stays.

## Awaken Awaken no Mi { #awaken }

The leopard's awakened Rokushiki (Neko Neko no Mi, model Leopard: Hyokei Rokushiki) are given only to an awakened user who has already unlocked that Rokushiki technique. As for the Dalmatian, that now goes through the [Rokushiki Instructor](rokushiki.md).

## Cart's Addons { #carts-addons }

Cart's Addons' **Sky Folk** (`cartaddon:sky_folk`) leave the character creator when Race Race no Mi is installed: its [sky people](sky-people.md) take their place. A player who already has the Sky Folk keeps it. It is a data pack file, `data/racenomi/akumalib/races/hidden.json`, which a data pack can replace to bring the Sky Folk back ([Configuration](configuration.md#creator)).

## The Green Blood Heart's second fruit { #green-blood-heart }

*Since 1.0.0.* A [cyborg](cyborgs.md) wearing the Green Blood Heart, a chest module, may eat **a second Devil Fruit**, of any mod: AkumaLib holds it beside the main fruit. The rules:

- Only beside a main fruit, and two powers at most, always: the main fruit, the Yami the base mod adds beside it, the second fruit. A Yami user with another fruit never takes a second. Never the Yomi Yomi no Mi, never a fruit already held.
- The second fruit gives its whole kit but its awakening; an awakened main fruit does not awaken it.
- Each use of its techniques costs **15 cola**, refused under that; a continuous technique pays once, at its start; its passives are free.
- The module is locked while it holds a fruit: it cannot come out nor be swapped. Losing the race loses the fruit, and the module comes back with the other parts.
- One Fruit per World counts it. A player only: never an NPC. The server setting `greenBloodHeart` turns it off ([Configuration](configuration.md#server)).
