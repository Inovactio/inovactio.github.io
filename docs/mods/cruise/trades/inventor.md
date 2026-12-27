# Inventor

![](../icons/trades/inventor.png){ .mod-icon }

The Inventor builds the crew's gear at the **Workshop**: the Fisher's rods and parts, the Hunter's traps and nets, the Miner's and Lumberjack's tools, the Musician's instruments, hull parts for the Carpenter's boats, dials, and weapons and bombs for a fight. A second bench, the **Upgrade Bench**, fits their parts onto tools.

| | |
|---|---|
| Workstation | ![](../block-models/workshop.png){ .block-mini }**Workshop** |
| How it is made | crafting table, no level: Iron Ingots, a Crafting Table and planks |
| Second bench | ![](../block-models/upgrade-bench.png){ .block-mini }**Upgrade Bench**, to fit parts |
| Levels | 1 to 100; recipes up to level 50 |
| XP | every recipe built: 10 + 2 × its level, [less](../trades-and-levels.md#where-the-xp-comes-from) for a recipe more than ten levels under yours |

**Devil Fruits** (since 0.8.0): the [Gutsu Gutsu no Mi](../../missing-missing-no-mi/fruits/gutsu-gutsu-no-mi.md) (one more) and the [Gasha Gasha no Mi](../../missing-missing-no-mi/fruits/gasha-gasha-no-mi.md) (an ingredient back) help this trade. Its user earns 15 % more of its XP: see [Devil Fruits that help a trade](../trades-and-levels.md#devil-fruits-that-help-a-trade).

## Can I make the basic tools without the Inventor trade?

**Mostly no.** Apart from the Bug Catcher Net, every Cruise tool is made at the Workshop, and the Workshop asks for the Inventor trade and its level.

- **Anyone, at an ordinary crafting table:** the **Bug Catcher Net** (string and sticks), the benches of every trade (Workshop, Upgrade Bench and the others), the wood blocks, Flour and the Cruise guide. The vanilla fishing rod and vanilla tools are unchanged.
- **Inventor only, at the Workshop:** traps, the Reel and the Sieve (level 1), the Whopper Fishing Rod (5), the rod and line upgrades (8), the Woodsman's Axe (20), Enhanced Traps (22), the Enhanced Pickaxe (25), the Enhanced Bug Catcher Net (28), the Ultimate Reel (30), the Sea King Fishing Rod (32), the Felling Saw (35), the Catch Bag (46), and all the parts, instruments, dials and boat parts on this page.
- **The Lumberjack makes no tools**: his Woodsman's Axe and Felling Saw come from the Inventor.
- **Fitting a part needs no trade**: anyone can use the Upgrade Bench, as long as they have the part.

Whether you have the trade depends on the [mode](../trades-and-levels.md#solo-or-crew):

- **Solo** (single player and LAN by default): you practise all fourteen trades, so you are an Inventor too and only need the level.
- **Crew** (dedicated servers by default): only a player who picked the Inventor trade can use the Workshop. The others get these tools from their crew's Inventor or from a trade.
- A trade the server turned off cannot be practised by anyone.

## The benches

Both are built at an ordinary crafting table, and anyone can build them. They face you when you place them.

| Bench | Top | Middle | Bottom |
|---|---|---|---|
| Workshop | Iron Ingot, Iron Ingot, Iron Ingot | Planks, Crafting Table, Planks | Planks, Planks, Planks |
| Upgrade Bench | Iron Ingot, Iron Ingot, Iron Ingot | Planks, Smithing Table, Planks | Planks, Planks, Planks |

### The Upgrade Bench

This is where a part is **fitted** onto a tool.

- Put a tool in one slot and a part in the other, and take out the **same tool** with the part on it. It keeps its wear, its enchantments and the parts already fitted.
- The bench shows what the part will do **on that tool** before you fit it.
- Each part fits once per tool: the bench refuses a part that is already on it.
- It takes fishing rods (rod parts), bug nets and traps (hunting parts), and the [Carpenter](carpenter.md)'s boats (hull parts and sails).
- Anyone can use it: it asks for no trade and no level.

## Materials

- **Iron Scrap** is found in chests of shipwrecks, mineshafts, dungeons, ruined portals, pillager outposts, underwater ruins and village smiths, and comes up with fishing junk.
- **Mysterious Parts** are found in chests of shipwrecks, buried treasure, desert pyramids, jungle temples, mineshafts, dungeons, strongholds, ancient cities, underwater ruins and woodland mansions.
- **Dial Fragments** come from a [Miner](miner.md) who shatters one of Mine Mine no Mi's dials.
- **Pure Iron Ore** and **Diamond Fragments** come from the [Miner](miner.md).

## For the Fisher

- **Reel** (Inventor 1; Iron Ingot, Stick, 2 String): the base of the Whopper Fishing Rod and the Ultimate Reel. The Carpenter's Burning Tree Fishing Boat also takes one.
- **Whopper Fishing Rod** (Inventor 5; Reel, Raw Iron): catches run bigger. 128 uses, twice as many as an ordinary fishing rod.
- **Ultimate Reel** (Inventor 30; Reel, 2 Mysterious Parts, Raw Iron): the base of the next rod.
- ![](../icons/sea_king_fishing_rod.png){ .item-icon }**Sea King Fishing Rod** (Inventor 32; Ultimate Reel, Cola): the biggest catches of any rod, 320 uses, and its **hook floats on lava**. It is the only way to fish the Lava Flounder and the Burning Dragon.

### Rod parts

Fitted at the Upgrade Bench. **Every part fits every rod**, but it does most on the rod it was made for:

| Part (level; recipe) | Plain rod | Whopper | Sea King |
|---|---|---|---|
| Fishing Rod Upgrade (8; 1 Bamboo) | catches +0.20 bigger | +0.10 | +0.05 |
| Fishing Line Upgrade (8; 9 String) | Cruise's fish ×1.50 as often | ×1.35 | ×1.25 |
| Whopper Rod Upgrade (18; Raw Iron, 2 Iron Scrap) | +0.10 bigger | +0.25 | +0.15 |
| Sea King Rod Upgrade (40; Mysterious Dial) | +0.10 bigger, ×1.10 | +0.20, ×1.15 | +0.30, ×1.25 |

"Bigger" is how far the catch's size is pulled toward the top of its species' range; the bench shows +0.20 as "Catches bigger by 20%", and the bite factor as "This addon's fish x1.5 as often". See the [Fisher](fisher.md) for how they add up.

## Salt: for the Fisher, the Cook and the Chemist

| Sieve | Inventor level | Made from | Salt chance | Rest | Uses |
|---|---|---|---|---|---|
| ![](../icons/sieve.png){ .item-icon }Sieve | 1 | planks, Stick, 2 String | 60 % | 60 seconds | 48 |
| ![](../icons/fine_sieve.png){ .item-icon }Fine Sieve | 12 | Sieve, 2 Iron Scrap, 2 String | 80 % | 20 seconds | 128 |

Hold use on a water source in an ocean or beach biome for 2 seconds: the sieve may give **Crystallised Salt**, then needs its rest. Only sea water leaves salt. Crystallised Salt feeds the [Cook](cook.md) (Broiled Killifish, Hardtack Ration, Dinosaur Steak) and the [Chemist](chemist.md) (Salt Ball, Instant Freeze Ball).

## For the Hunter

- **Traps** (Inventor 1; 3 Nectar, Bamboo, a log): only a [Hunter](hunter.md) can set one and collect its catch. It closes on a creature after **2 to 5 minutes** and is used up once its catch is collected.
- **Enhanced Traps** (Inventor 22; Sweet Sap, 2 Nectar, 3 Iron Scrap): the same, but they close in **1 to 2.5 minutes**.
- **Enhanced Bug Catcher Net** (Inventor 28; 3 Raw Iron, 5 Mysterious Parts, Bamboo): 256 uses (the plain net has 64) and **+1.5 blocks of reach**.

### Hunting parts

Fitted at the Upgrade Bench. Each fits a net or a trap, and does the same kind of work on both:

| Part (level; recipe) | On a net | On a trap |
|---|---|---|
| Extension Pole (24; 3 Bamboo, 2 Iron Scrap, Antlion Lacewing) | +2.5 blocks of reach | springs 35 % sooner |
| Reinforced Frame (31; Hercules Beetle, Atlas Beetle, 3 Iron Ingot, Mysterious Parts) | wears half as often | survives its catch half the time |
| Steady Grip (39; 2 Ice Miyama Stag Beetle, 2 hides, 3 Iron Scrap, Mysterious Parts) | holds a creature up to 5 Hunter levels above you | same |
| Catch Bag (46; 4 String, 2 hides, 2 Sweet Sap, a wing) | 1 catch in 4 gives its by-products twice | same |

## For the Miner and the Lumberjack

| Tool | Inventor level | Made from | Rank, uses | What it does |
|---|---|---|---|---|
| ![](../icons/woodsmans_axe.png){ .item-icon }Woodsman's Axe | 20 | 2 Pure Iron Ore, 3 Diamond Fragment, 2 Mysterious Parts, 2 logs | diamond, 1 800 | a [Lumberjack](lumberjack.md)'s second log turns up **25 % more often**; a felling tool that hits for less than a diamond axe; mended with Diamond Fragments |
| ![](../icons/enhanced_pickaxe.png){ .item-icon }Enhanced Pick-axe | 25 | 5 Diamond Fragment, 3 Mysterious Parts, a log | diamond, 1 800 | a [Miner](miner.md)'s finds turn up **25 % more often**; mended with Diamond Fragments |
| ![](../icons/felling_saw.png){ .item-icon }Felling Saw | 35 | 4 Pure Iron Ore, 3 Mysterious Parts, 2 logs | iron, 1 200 | **one cut brings down the whole trunk**, up to 64 logs of the same wood, at one use per log |

The Felling Saw only takes logs that grew on a tree, not placed ones, and it works upward and outward from the cut, never below it.

## Hull parts, for the Carpenter's boats

Fitted on a boat at the Upgrade Bench. They stay on the boat item, and a wreck gives them back.

| Part | Inventor level | Made from | What it does |
|---|---|---|---|
| Iron Plating | 16 | 4 Iron Ingot, 4 Iron Scrap, planks | the hull takes **2 more blows** |
| Hull Ram | 26 | 3 Iron Ingot, 2 Pure Iron Ore, 2 Mysterious Parts, 2 planks | a moving boat deals **6 damage** to whatever it runs into, at most once a second |
| Burst Dial | 42 | Jet Dial, 3 Mysterious Parts, 3 Iron Ingot, 2 Iron Scrap | while you steer, right-click with a **Cola** and the boat leaps the way you look; the Cola is used up, and the dial needs 5 seconds before it takes another |

The sails are the [Tailor](tailor.md)'s, not the Inventor's. See [Boats](../boats.md).

## For the Musician

| Instrument | Inventor level | Made from | Tune reaches | Tune lasts | Uses |
|---|---|---|---|---|---|
| ![](../icons/bamboo_flute.png){ .item-icon }Bamboo Flute | 6 | 3 Bamboo, String | 8 blocks | 20 minutes | 32 |
| ![](../icons/violin.png){ .item-icon }Violin | 22 | 3 planks, stick, 4 String, Sweet Sap | 12 blocks | 25 minutes | 64 |
| ![](../icons/guitar.png){ .item-icon }Guitar | 38 | 4 planks, 3 String, Iron Scrap, Magnet | 16 blocks | 30 minutes | 128 |

Each one can then be improved, twice: a **Fine** one, then a **Master's** one, gilded, the Master's in black lacquer. Each step carries further, lasts longer and has more uses.

| Instrument | Inventor level | Made from | Tune reaches | Tune lasts | Uses |
|---|---|---|---|---|---|
| ![](../icons/fine_bamboo_flute.png){ .item-icon }Fine Bamboo Flute | 26 | Bamboo Flute, 2 Gold Nuggets, Sweet Sap | 10 blocks | 25 minutes | 48 |
| ![](../icons/fine_violin.png){ .item-icon }Fine Violin | 42 | Violin, Gold Ingot, 2 Sweet Sap | 15 blocks | 30 minutes | 96 |
| ![](../icons/masters_bamboo_flute.png){ .item-icon }Master's Bamboo Flute | 46 | Fine Bamboo Flute, Gold Ingot, Ink Sac | 12 blocks | 30 minutes | 64 |
| ![](../icons/fine_guitar.png){ .item-icon }Fine Guitar | 58 | Guitar, Gold Ingot, 2 Sweet Sap | 20 blocks | 35 minutes | 192 |
| ![](../icons/masters_violin.png){ .item-icon }Master's Violin | 62 | Fine Violin, 2 Adam Planks, Gold Ingot, Ink Sac | 18 blocks | 35 minutes | 128 |
| ![](../icons/masters_guitar.png){ .item-icon }Master's Guitar | 78 | Fine Guitar, 2 Adam Planks, 2 Gold Ingots, Ink Sac | 24 blocks | 40 minutes | 256 |

And the **grand piano**, placed and played seated, never worn out:

| Piano | Inventor level | Made from | Tune reaches | Tune lasts |
|---|---|---|---|---|
| ![](../icons/grand_piano.png){ .item-icon }Grand Piano | 40 | 4 Adam Planks, 2 Iron Ingots, Nether Quartz, Ink Sac, Gold Ingot | 20 blocks | 35 minutes |
| ![](../icons/fine_grand_piano.png){ .item-icon }Fine Grand Piano | 70 | Grand Piano, Gold Ingot, 2 Sweet Sap | 30 blocks | 45 minutes |
| ![](../icons/masters_grand_piano.png){ .item-icon }Master's Grand Piano | 100 | Fine Grand Piano, 2 Gold Ingots, Ink Sac | 40 blocks | 60 minutes |

See the [Musician](musician.md) for how they are played, and [the grand piano](musician.md#the-grand-piano).

## For the Navigator

The **Lens** (Inventor 28; Diamond Fragment, 2 Glass) and the **Magnet** (Inventor 30; 3 Pure Iron Ore, Redstone) both go into the [Navigator](navigator.md)'s **Eternal Pose** (Chart Table, level 50). The Magnet also goes into the Guitar.

## Dials

- ![](../icons/mysterious_dial.png){ .item-icon }**Mysterious Dial** (Inventor 34; 9 Dial Fragments): an empty dial shell.
    - At a **smithing table** it becomes one of Mine Mine no Mi's dials (see [Dial smithing](#dial-smithing)).
    - At the Workshop it is the base of the Flame Dial, the Thunder Dial, the Tone Dial and the Sea King Rod Upgrade.
- ![](../icons/jet_dial.png){ .item-icon }**Jet Dial** (Inventor 36; 7 Dial Fragments, 2 Balloon Catfish; **three per craft**, stacks to 16): press it and it **throws you hard the way you face**, with a little lift, and resets your fall so you take no damage from the height already fallen. The dial is used up. Cooldown 3 seconds. It also goes into the Burst Dial.
- **Flame Dial** (Inventor 38; Mysterious Dial, Spirit Firefly): Mine Mine no Mi's own Flame Dial, made at the Workshop.
- ![](../icons/thunder_dial.png){ .item-icon }**Thunder Dial** (Inventor 40; Mysterious Dial, Thunder Spider; **two per craft**, stacks to 16): press it and **a lightning bolt strikes where you look**, up to 24 blocks away. The dial is used up. Cooldown 3 seconds.
- ![](../icons/tone_dial.png){ .item-icon }**Tone Dial** (Inventor 44; Mysterious Dial, Note Block, 2 Iron Scrap; stacks to 16): press it on a **note block** to record that note and instrument, then press it in the air to play it back, loud (three times the volume). It is not used up. Cooldown 1 second. Recording again replaces the last note.

### Dial smithing

Mine Mine no Mi makes its dials at a vanilla **Smithing Table** from a Nautilus Shell. Cruise adds a second recipe for each dial that takes the **Mysterious Dial** in the shell's place ("An empty dial: at a smithing table, it takes a nautilus shell's place").

1. Leave the template slot empty.
2. Put the Mysterious Dial in the base slot.
3. Put a stack of **at least** the listed amount of the addition in the addition slot.

The smithing table asks for no Inventor level: anyone holding a Mysterious Dial can do this, but only an Inventor of level 34 or more can make Mysterious Dials. The dials for the Perfect Clima Tact can be made this way. Each dial and what it needs:

| Dial | Put on a Mysterious Dial |
|---|---|
| Axe Dial | 10 × Flint |
| Breath Dial | 8 × Feather |
| Eisen Dial | 8 × Iron Ingot |
| Flame Dial | 6 × Blaze Powder |
| Flash Dial | 10 × Glowstone Dust |
| Impact Dial | 10 × Gunpowder |
| Milky Dial | 4 × Sky Block |

## Weapons and ammunition

- **Clima Tact** (Inventor 26; 6 Lapis Lazuli, 3 Sticks), **Perfect Clima Tact** (Inventor 46; Clima Tact, Breath Dial, Milky Dial, Flame Dial, 2 Eisen Dial, 2 Flash Dial) and **Sorcery Clima Tact** (Inventor 50; Perfect Clima Tact, 8 Gold Ingots) are Mine Mine no Mi's weapons. By default their crafting-table recipes are removed, so only the Inventor makes them; a server can keep the original recipes (see [Configuration](../configuration.md)).
- ![](../icons/enhanced_bombs.png){ .item-icon }**Enhanced Bombs** (Inventor 42; 6 Gunpowder, 2 Iron Scrap, 1 Coal; **four per craft**): thrown like a [Chemist](chemist.md)'s ball, a bomb explodes where it lands (power 2). The world's mobGriefing game rule decides whether it breaks blocks. Cooldown 1 second.
- ![](../icons/blind_spot_cannonball.png){ .item-icon }**Blind Spot Cannonball** (Inventor 48; 2 Missile Manta Ray, 6 Enhanced Bombs; stacks to 16): a heavier blast (power 3.5). Its smoke **blinds everything within about 5 blocks for 0:06**, except the thrower.

## Talents

Every 5 Inventor levels give you a **talent point** (10 at level 50, 20 at level 100). Spend them in the Inventor's web of talents, opened by the **Talents** button on the trade's page of the trades book or with the **Talents** key (**J** by default). Each talent costs one point. You can take a talent that starts the web, or one linked to a talent you already have. Small talents of one kind add up. A point stays spent until a [Potion of Second Thoughts](chemist.md#the-potion-of-second-thoughts) gives them back. See [Talents](../trades-and-levels.md#talents).

| Talent | Kind | What it gives | Linked to |
|---|---|---|---|
| Tidy bench 1 | small, start | 2% more of what you make gives an ingredient back | Spare Parts |
| ![](../icons/mysterious_parts.png){ .item-icon }Spare Parts | **major** | 10% of what you make gives an ingredient back | Tidy bench 1, Apprentice 1 |
| Apprentice 1 | small | You earn 5% more Inventor XP | Spare Parts, Sturdy Work |
| ![](../icons/enhanced_pickaxe.png){ .item-icon }Sturdy Work | **major** | The tools you make come with Unbreaking I | Apprentice 1, Tidy bench 2, Tidy bench 3, Big batch 1 |
| Tidy bench 2 | small | 2% more of what you make gives an ingredient back | Sturdy Work, Thrift |
| Tidy bench 3 | small | 2% more of what you make gives an ingredient back | Second Batch, Sturdy Work |
| Big batch 1 | small | 3% more chance that a making of what stacks gives twice as many | Sturdy Work, Shock Prod, Fighting Inventor 1 |
| ![](../icons/iron_scrap.png){ .item-icon }Thrift | **major** | 15% more of what you make gives an ingredient back | Tidy bench 2, Tidy bench 4 |
| ![](../icons/iron_plating.png){ .item-icon }Second Batch | **major** | 20% chance that a making of what stacks gives twice as many | Apprentice 2, Tidy bench 3 |
| ![](../icons/thunder_powder.png){ .item-icon }Shock Prod | **ability** | A jolt that hurts and stuns the foe you look at. Gives the ability **Shock Prod** | Big batch 1, Quick Tools |
| Fighting Inventor 1 | small | Your Inventor abilities hit 5% harder | Big batch 1, Quick Tools |
| Tidy bench 4 | small | 2% more of what you make gives an ingredient back | Thrift, Fine Work |
| Apprentice 2 | small | You earn 5% more Inventor XP | Inventor's Notes, Second Batch |
| ![](../icons/felling_saw.png){ .item-icon }Quick Tools | **major** | The tools you make come with Efficiency I if they can take it | Shock Prod, Fighting Inventor 1, Fighting Inventor 2 |
| ![](../icons/reinforced_frame.png){ .item-icon }Fine Work | **major** | The tools you make come with Unbreaking II | Tidy bench 4, Big batch 2, Fighting Inventor 3 |
| ![](../icons/lens.png){ .item-icon }Inventor's Notes | **major** | You earn 15% more Inventor XP | Apprentice 3, Apprentice 2, Fighting Inventor 4 |
| Fighting Inventor 2 | small | Your Inventor abilities hit 5% harder | Quick Tools, Tidy bench 5 |
| Big batch 2 | small | 3% more chance that a making of what stacks gives twice as many | Fine Work, Tidy bench 5, Big batch 3 |
| Fighting Inventor 3 | small | Your Inventor abilities hit 5% harder | Fine Work, Magnet Pull |
| Apprentice 3 | small | You earn 5% more Inventor XP | Tidy bench 5, Inventor's Notes, Apprentice 4 |
| Fighting Inventor 4 | small | Your Inventor abilities hit 5% harder | Inventor's Notes, Jet Dash |
| Tidy bench 5 | small | 2% more of what you make gives an ingredient back | Big batch 2, Apprentice 3, Fighting Inventor 2, Fighting Inventor 5 |
| Big batch 3 | small | 3% more chance that a making of what stacks gives twice as many | Big batch 2, Big batch 4 |
| ![](../icons/magnet.png){ .item-icon }Magnet Pull | **ability** | The foes round you are pulled to you and slowed. Gives the ability **Magnet Pull** | Fighting Inventor 3 |
| Apprentice 4 | small | You earn 5% more Inventor XP | Apprentice 3, Apprentice 5 |
| ![](../icons/flame_powder.png){ .item-icon }Jet Dash | **ability** | Your boots throw you some 8 blocks where you look. Gives the ability **Jet Dash** | Fighting Inventor 4 |
| Fighting Inventor 5 | small | Your Inventor abilities hit 5% harder | Tidy bench 5, Spare Fuse |
| Big batch 4 | small | 3% more chance that a making of what stacks gives twice as many | Big batch 3 |
| Apprentice 5 | small | You earn 5% more Inventor XP | Apprentice 4 |
| ![](../icons/enhanced_bombs.png){ .item-icon }Spare Fuse | **major** | 20% of the bombs you throw are not used up | Fighting Inventor 5 |

The numbers after the names of small talents only tell them apart on this page: in game, small talents of one kind have the same name.

### Combat abilities

Taking an ability talent puts its ability in the **Profession** tab of the abilities screen, and you place it on your bar yourself. It costs nothing from your bag. Its small "Fighting Inventor" talents make the Inventor's abilities hit harder. Damage is on the base mod's scale, as in the ability screen.

| Ability | What it does | Needs | Cooldown | Damage | Range |
|---|---|---|---|---|---|
| **Shock Prod** | Jolt the enemy you look at. It hurts them a lot and stuns them for 1 and a half seconds. A player or a boss half as long | — | 10 s | 40 | 4 blocks |
| **Magnet Pull** | Switch your magnet on. Every enemy within 6 blocks is pulled to you and slowed for 2 seconds | — | 14 s | — | 6 blocks |
| **Jet Dash** | Fire your boots. You are thrown some 8 blocks where you look | — | 12 s | — | — |

#### Their moves

Since 0.6.0 each technique has a gesture of its own, seen by the other players and in first person. Here at a man's size, from the side:

| Technique | Its move |
|---|---|
| **Shock Prod** | ![Shock Prod, seen from the side](../moves/shock_prod.gif){ width="360" loading="lazy" } |
| **Magnet Pull** | ![Magnet Pull, seen from the side](../moves/magnet_pull.gif){ width="360" loading="lazy" } |
| **Jet Dash** | ![Jet Dash, seen from the side](../moves/jet_dash.gif){ width="360" loading="lazy" } |

### If you had the trade before 0.5.0

The perks by level are gone. The first time you play 0.5.0, your points are put for you on the talents that took their place, level by level, as long as you have points:

| Level | Points first put on |
|---|---|
| 10 | Tidy bench 1, Spare Parts |
| 25 | Apprentice 1, Sturdy Work |
| 40 | Tidy bench 2, Thrift |

## The recipes

Every Workshop recipe, with the Inventor level that unlocks it and the XP it pays:

| Makes | Level | XP | Ingredients |
|---|---|---|---|
| ![](../icons/reel.png){ .item-icon }Reel | 1 | 12 | Iron Ingot, Stick, 2 × String |
| ![](../icons/sieve.png){ .item-icon }Sieve | 1 | 12 | any planks, Stick, 2 × String |
| ![](../icons/traps.png){ .item-icon }Traps | 1 | 12 | 3 × ![](../icons/nectar.png){ .item-icon }Nectar, Bamboo, any logs |
| ![](../icons/whopper_fishing_rod.png){ .item-icon }Whopper Fishing Rod | 5 | 20 | ![](../icons/reel.png){ .item-icon }Reel, Raw Iron |
| ![](../icons/bamboo_flute.png){ .item-icon }Bamboo Flute | 6 | 22 | 3 × Bamboo, String |
| ![](../icons/fishing_line_upgrade.png){ .item-icon }Fishing Line Upgrade | 8 | 26 | 9 × String |
| ![](../icons/fishing_rod_upgrade.png){ .item-icon }Fishing Rod Upgrade | 8 | 26 | Bamboo, 2 × String, ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap |
| ![](../icons/fine_sieve.png){ .item-icon }Fine Sieve | 12 | 34 | ![](../icons/sieve.png){ .item-icon }Sieve, 2 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap, 2 × String |
| ![](../icons/iron_plating.png){ .item-icon }Iron Plating | 16 | 42 | 4 × Iron Ingot, 4 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap, any planks |
| ![](../icons/whopper_rod_upgrade.png){ .item-icon }Whopper Rod Upgrade | 18 | 46 | Raw Iron, 2 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap |
| ![](../icons/woodsmans_axe.png){ .item-icon }Woodsman's Axe | 20 | 50 | 2 × ![](../icons/pure_iron_ore.png){ .item-icon }Pure Iron Ore, 3 × ![](../icons/diamond_fragment.png){ .item-icon }Diamond Fragment, 2 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, 2 × any logs |
| ![](../icons/enhanced_traps.png){ .item-icon }Enhanced Traps | 22 | 54 | ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap, 2 × ![](../icons/nectar.png){ .item-icon }Nectar, 3 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap |
| ![](../icons/violin.png){ .item-icon }Violin | 22 | 54 | 3 × any planks, Stick, 4 × String, ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap |
| ![](../icons/extension_pole.png){ .item-icon }Extension Pole | 24 | 58 | 3 × Bamboo, 2 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap, ![](../icons/antlion_lacewing.png){ .item-icon }Antlion Lacewing |
| ![](../icons/enhanced_pickaxe.png){ .item-icon }Enhanced Pick-axe | 25 | 60 | 5 × ![](../icons/diamond_fragment.png){ .item-icon }Diamond Fragment, 3 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, any logs |
| Clima Tact | 26 | 62 | 6 × Lapis Lazuli, 3 × Stick |
| ![](../icons/fine_bamboo_flute.png){ .item-icon }Fine Bamboo Flute | 26 | 62 | ![](../icons/bamboo_flute.png){ .item-icon }Bamboo Flute, 2 × Gold Nugget, ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap |
| ![](../icons/hull_ram.png){ .item-icon }Hull Ram | 26 | 62 | 3 × Iron Ingot, 2 × ![](../icons/pure_iron_ore.png){ .item-icon }Pure Iron Ore, 2 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, 2 × any planks |
| ![](../icons/enhanced_bug_catcher_net.png){ .item-icon }Enhanced Bug Catcher Net | 28 | 66 | 3 × Raw Iron, 5 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, Bamboo |
| ![](../icons/lens.png){ .item-icon }Lens | 28 | 66 | ![](../icons/diamond_fragment.png){ .item-icon }Diamond Fragment, 2 × Glass |
| ![](../icons/magnet.png){ .item-icon }Magnet | 30 | 70 | 3 × ![](../icons/pure_iron_ore.png){ .item-icon }Pure Iron Ore, Redstone Dust |
| ![](../icons/ultimate_reel.png){ .item-icon }Ultimate Reel | 30 | 70 | ![](../icons/reel.png){ .item-icon }Reel, 2 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, Raw Iron |
| ![](../icons/reinforced_frame.png){ .item-icon }Reinforced Frame | 31 | 72 | ![](../icons/hercules_beetle.png){ .item-icon }Hercules Beetle, ![](../icons/atlas_beetle.png){ .item-icon }Atlas Beetle, 3 × Iron Ingot, ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts |
| ![](../icons/sea_king_fishing_rod.png){ .item-icon }Sea King Fishing Rod | 32 | 74 | ![](../icons/ultimate_reel.png){ .item-icon }Ultimate Reel, Cola |
| ![](../icons/mysterious_dial.png){ .item-icon }Mysterious Dial | 34 | 78 | 9 × ![](../icons/dial_fragment.png){ .item-icon }Dial Fragment |
| ![](../icons/felling_saw.png){ .item-icon }Felling Saw | 35 | 80 | 4 × ![](../icons/pure_iron_ore.png){ .item-icon }Pure Iron Ore, 3 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, 2 × any logs |
| ![](../icons/jet_dial.png){ .item-icon }Jet Dial ×3 | 36 | 82 | 7 × ![](../icons/dial_fragment.png){ .item-icon }Dial Fragment, 2 × ![](../icons/balloon_catfish.png){ .item-icon }Balloon Catfish |
| Flame Dial | 38 | 86 | ![](../icons/mysterious_dial.png){ .item-icon }Mysterious Dial, ![](../icons/spirit_firefly.png){ .item-icon }Spirit Firefly |
| ![](../icons/guitar.png){ .item-icon }Guitar | 38 | 86 | 4 × any planks, 3 × String, ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap, ![](../icons/magnet.png){ .item-icon }Magnet |
| ![](../icons/steady_grip.png){ .item-icon }Steady Grip | 39 | 88 | 2 × ![](../icons/ice_stag_beetle.png){ .item-icon }Ice Miyama Stag Beetle, 2 × any hides, 3 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap, ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts |
| ![](../icons/grand_piano.png){ .item-icon }Grand Piano | 40 | 90 | 4 × ![](../block-models/adam-planks.png){ .block-mini }Adam Planks, 2 × Iron Ingot, Nether Quartz, Ink Sac, Gold Ingot |
| ![](../icons/sea_king_rod_upgrade.png){ .item-icon }Sea King Rod Upgrade | 40 | 90 | ![](../icons/mysterious_dial.png){ .item-icon }Mysterious Dial |
| ![](../icons/thunder_dial.png){ .item-icon }Thunder Dial ×2 | 40 | 90 | ![](../icons/mysterious_dial.png){ .item-icon }Mysterious Dial, ![](../icons/thunder_spider.png){ .item-icon }Thunder Spider |
| ![](../icons/burst_dial.png){ .item-icon }Burst Dial | 42 | 94 | ![](../icons/jet_dial.png){ .item-icon }Jet Dial, 3 × ![](../icons/mysterious_parts.png){ .item-icon }Mysterious Parts, 3 × Iron Ingot, 2 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap |
| ![](../icons/enhanced_bombs.png){ .item-icon }Enhanced Bombs ×4 | 42 | 94 | 6 × Gunpowder, 2 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap, Coal |
| ![](../icons/fine_violin.png){ .item-icon }Fine Violin | 42 | 94 | ![](../icons/violin.png){ .item-icon }Violin, Gold Ingot, 2 × ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap |
| ![](../icons/tone_dial.png){ .item-icon }Tone Dial | 44 | 98 | ![](../icons/mysterious_dial.png){ .item-icon }Mysterious Dial, Note Block, 2 × ![](../icons/iron_scrap.png){ .item-icon }Iron Scrap |
| ![](../icons/catch_bag.png){ .item-icon }Catch Bag | 46 | 102 | 4 × String, 2 × any hides, 2 × ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap, any wings |
| ![](../icons/masters_bamboo_flute.png){ .item-icon }Master's Bamboo Flute | 46 | 102 | ![](../icons/fine_bamboo_flute.png){ .item-icon }Fine Bamboo Flute, Gold Ingot, Ink Sac |
| Perfect Clima Tact | 46 | 102 | Clima Tact, Breath Dial, Milky Dial, Flame Dial, 2 × Eisen Dial, 2 × Flash Dial |
| ![](../icons/blind_spot_cannonball.png){ .item-icon }Blind Spot Cannonball | 48 | 106 | 2 × ![](../icons/missile_manta_ray.png){ .item-icon }Missile Manta Ray, 6 × ![](../icons/enhanced_bombs.png){ .item-icon }Enhanced Bombs |
| Sorcery Clima Tact | 50 | 110 | Perfect Clima Tact, 8 × Gold Ingot |
| ![](../icons/fine_guitar.png){ .item-icon }Fine Guitar | 58 | 126 | ![](../icons/guitar.png){ .item-icon }Guitar, Gold Ingot, 2 × ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap |
| ![](../icons/masters_violin.png){ .item-icon }Master's Violin | 62 | 134 | ![](../icons/fine_violin.png){ .item-icon }Fine Violin, 2 × ![](../block-models/adam-planks.png){ .block-mini }Adam Planks, Gold Ingot, Ink Sac |
| ![](../icons/fine_grand_piano.png){ .item-icon }Fine Grand Piano | 70 | 150 | ![](../icons/grand_piano.png){ .item-icon }Grand Piano, Gold Ingot, 2 × ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap |
| ![](../icons/masters_guitar.png){ .item-icon }Master's Guitar | 78 | 166 | ![](../icons/fine_guitar.png){ .item-icon }Fine Guitar, 2 × ![](../block-models/adam-planks.png){ .block-mini }Adam Planks, 2 × Gold Ingot, Ink Sac |
| ![](../icons/masters_grand_piano.png){ .item-icon }Master's Grand Piano | 100 | 210 | ![](../icons/fine_grand_piano.png){ .item-icon }Fine Grand Piano, 2 × Gold Ingot, Ink Sac |

## Advancements

The **Inventor** tab ("Build, sift and fit parts at the Workshop") holds:

- **Tinkerer's Bench** (build a Workshop), **Apprentice Inventor** (reach Inventor level 5) and **Scavenger** (find Iron Scrap and Mysterious Parts);
- salt: Sea Sifter (make a Sieve), Salt of the Sea (sift salt), Finer Grains (make a Fine Sieve);
- rods: Reel It In (a Reel), Whopper! (a Whopper Fishing Rod), A Rod for a Sea King (the Sea King Fishing Rod);
- the Upgrade Bench: The Fitting Bench (build one), Rigged (fit a rod part), Fully Rigged (fit both the Fishing Rod Upgrade and the Fishing Line Upgrade on one rod), Man of Steel (fit a Whopper Rod Upgrade);
- Rock Breaker (an Enhanced Pick-axe);
- dials: Sky Shell (a Mysterious Dial), Fire in a Shell (a Flame Dial), Ignition (a Jet Dial), A Dial That Listens (a Tone Dial);
- **Blind Spot** (a Blind Spot Cannonball);
- one challenge, **Storm in a Shell** (a Thunder Dial).
