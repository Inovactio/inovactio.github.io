# Cruise Cruise no Mi

![](../../assets/icons/cruise.png){ .mod-icon }

**Cruise Cruise no Mi** brings the professions and the island life of *One Piece: Unlimited Cruise 2* to [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod): fourteen trades to learn, each with its workstation, its talents and combat abilities, its titles and its advancements, villages with their people and their events, and a sea where merchant ships, Sea Kings and wrecks come to you. Fish the seas down to the Sea Kings, net the island's creatures, cook the game's dishes, forge the weapons nobody could make, sew the Straw Hats' outfits, build your crew a boat - and sell it all for Belly. Names, recipes and art follow the game.

| | |
|---|---|
| Version documented | **0.9.0** (beta) |
| Mod id | `inocruise` |
| Minecraft | 1.20.1 (Forge) only, for now |
| Download | [CurseForge](https://www.curseforge.com/minecraft/mc-mods/cruise-cruise-no-mi) · [0.9.0](https://www.curseforge.com/minecraft/mc-mods/cruise-cruise-no-mi/files/10138254) · [changelog](changelog.md) |

!!! note "Minecraft 1.20.1 only, for now"
    Cruise Cruise no Mi is not on Minecraft 1.21.1: play it on 1.20.1. See [Moving to 1.21.1](../../moving-to-1.21.1.md#not-ported).

## Requirements

| Mod | Version |
|---|---|
| Minecraft | 1.20.1 |
| Forge | **47.4.2** or later: with an older one the game does not start |
| [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) | 0.11.6 |
| [AkumaLib](../../akumalib/index.md) | **6.7.0** or later: with an older one the game does not start |
| JEI or EMI | optional, recommended: every workstation, fish, creature and find shows in them |
| [Sky Island](../sky-island/index.md) | optional, **1.0.2** or later: five [traits of the sky](traits.md#traits-of-the-sky) |
| [Race Race no Mi](../race-race-no-mi/index.md) | optional: the [traits of its races](traits.md#traits-of-the-races) |
| Lootr | optional: village chests with loot for each player; buried treasures and stolen goods stay one for all (see [Villages](villages.md#villages-mend-themselves)) |
| Valkyrien Skies 2 | optional: the Carpenter builds and mends its ships (see [Boats](boats.md#ships-of-valkyrien-skies-optional)). Valkyrien Skies has no 1.21.1 version |

Client **and** server, the same version on both: 0.8.0 has a new network protocol, so a 0.8.0 client cannot join a 0.7.0 server, nor the other way round. 0.9.0 keeps that protocol but adds 52 worn clothes, so the server and the players must still update together.

!!! note "A beta"
    Everything is playable, but numbers - how often the [village events](village-events.md) and the [events out in the world](events-at-sea.md) come, what they carry and pay - may still move with the players' feedback.

## Solo or Crew

- **Solo** (single player): every trade is yours.
- **Crew** (dedicated servers): each player **chooses one trade** in Mine Mine no Mi's character creator, and needs the others. The Fisher's catch goes to the Cook, the Miner's ore to the Blacksmith, the Hunter's creatures to the Chemist. Since 0.8.0 a server can let each player [take more than one](trades-and-levels.md#several-trades).

The mode is AkumaLib's setting, in the world's `serverconfig/akumalib-server.toml`. A **Potion of Forgetting** lets a Crew player give up one trade for another.

Since 0.8.0 some **Devil Fruits help a trade**: the Kuku Kuku the Cook, the Gutsu Gutsu the Blacksmith, the Fuku Fuku the Tailor and others. See [Devil Fruits that help a trade](trades-and-levels.md#devil-fruits-that-help-a-trade).

## The fourteen trades

| Trade | Workstation | What it does |
|---|---|---|
| ![](icons/trades/fisher.png){ .item-icon }**[Fisher](trades/fisher.md)** | - | 37 fish with their sizes, by biome and depth, down to the lava. Better rods. The **Sea Kings**. |
| ![](icons/trades/hunter.png){ .item-icon }**[Hunter](trades/hunter.md)** | Tannery | Some thirty creatures, caught with the net or in traps, and from level 30 the base mod's big game. Leather, bait, lures. |
| ![](icons/trades/farmer.png){ .item-icon }**[Farmer](trades/farmer.md)** | - | Seven fruit trees, plantations, golden orchards in the sky, harvests of quality. |
| ![](icons/trades/cook.png){ .item-icon }**[Cook](trades/cook.md)** | Kitchen | The game's 29 dishes, in three qualities, each with a meal buff. |
| ![](icons/trades/inventor.png){ .item-icon }**[Inventor](trades/inventor.md)** | Workshop | Reels, sieves, nets, traps and their parts, dials, the Clima-Tacts, instruments. |
| ![](icons/trades/chemist.png){ .item-icon }**[Chemist](trades/chemist.md)** | Laboratory | Remedies, powders and battle balls, up to the Rumble Ball. |
| ![](icons/trades/miner.png){ .item-icon }**[Miner](trades/miner.md)** | Masonry | Finds in the rock, from Iron Scrap to diamonds. |
| ![](icons/trades/lumberjack.png){ .item-icon }**[Lumberjack](trades/lumberjack.md)** | - | The story's trees: the Kuuigosu, the Burning Tree, the colossal Treasure Tree Adam. |
| ![](icons/trades/carpenter.png){ .item-icon }**[Carpenter](trades/carpenter.md)** | Shipyard | Boats of four hulls and four shapes, hull parts, lockers, the Auction House. |
| ![](icons/trades/blacksmith.png){ .item-icon }**[Blacksmith](trades/blacksmith.md)** | Forge | The base mod's weapons nobody could make, up to Brook's Soul Solid. |
| ![](icons/trades/tailor.png){ .item-icon }**[Tailor](trades/tailor.md)** | Sewing Table | A hundred hats, capes and masks, every character outfit, the people's clothes (42 pieces), the boats' sails. |
| ![](icons/trades/merchant.png){ .item-icon }**[Merchant](trades/merchant.md)** | - | Better prices, contracts, the Auction House, treasure hunts, a stall in a town's market hall. |
| ![](icons/trades/navigator.png){ .item-icon }**[Navigator](trades/navigator.md)** | Chart Table | Log Pose, Barometer, Sounding Lead, Sea Charts, the Eternal Pose, a log book of the world. |
| ![](icons/trades/musician.png){ .item-icon }**[Musician](trades/musician.md)** | Music Stand | Scores played on a flute, a violin, a guitar or a grand piano, to buff the whole crew. |

Every trade's combat technique has its own gesture since 0.6.0, and follows the size of a giant. A **Cruise Guide**, a book handed to every player, says where to start and has a chapter for each trade. Every trade levels from 1 to 100, with a **talent point** every 5 levels to spend in its web of talents, combat abilities among them, and a **title** at levels 25, 50, 75 and 100. Its page in the profession book (**K**) shows what each level unlocks. How levels, XP, Solo and Crew work: [Trades and levels](trades-and-levels.md). A server can make any trade level faster or slower: see [Configuration](configuration.md).

## Across the trades

- **[Villages](villages.md)**: One Piece villages in five lands - plains, desert, snowy plains, savanna and taiga - each in its land's look, with a market square, a tavern, workshops, a town hall and a port, people who have their day there, each with a name, and a notice board with five small orders every morning and the news. No monster spawns in one. Marines, a pirate crew or the Revolutionaries keep some of them, and their men walk the square by day. Strike a villager and the village closes to you; break it and it mends itself; kill its people and it dies, until it [lives again](village-growth.md#a-dead-village-lives-again). Since 0.7.0 every village has a **[prosperity](village-growth.md#prosperity-a-village-grows)**: treated well, it grows building by building into a walled town; harmed, it shrinks. It has [guards of its own](village-crimes.md#a-village-defends-itself), calls the Marines when one of its people is killed, and sends [bounty hunters or a vice admiral](village-crimes.md#village-killers-are-hunted) after those who wipe villages out. Since 0.8.0 a growing village also [builds on the water and on the hills](village-growth.md#villages-build-on-the-water-and-on-the-hills): pontoons, bridges, a harbour with a lighthouse and terraces, and it [asks for what its land gives](village-reputation.md#what-they-ask-for).
- **[Towns](towns.md)**: one place in three is a walled town, with its guards, a market hall where the merchants always are, an inn that lets rooms and a warehouse that buys in bulk; and since 0.6.0 a **bank** with accounts, loans and deposit boxes, a **colosseum** with its ladder of ten tiers, its bets and [six grounds](towns.md#the-six-grounds), a **black market** under the tavern, a **bounty office**, and a quarter of **plots** from 9 by 9 to 25 by 25, where the Carpenter's **house plans** raise a house. One town in three has a noble quarter, with its manor, its nobles, their orders and the Antiquarian.
- **[Playing a civilian](civilians-and-factions.md#playing-a-civilian)**: everyone starts as one since 0.6.0, with no bounty and no side, and earns a side by what they do: a pirate by their crimes, a Bounty Hunter at a town's bounty office, a Revolutionary through a hooded contact. See [How do I join each faction?](civilians-and-factions.md#how-do-i-join-each-faction)
- **[Your name in a village](village-reputation.md#your-name-in-a-village)**: seven steps from Sworn Enemy to Hero, for each village and each player; prices, loans and doors follow it. Since 0.8.0 there are [many ways to win it](village-reputation.md#winning-a-village-over): a wish a day, cures, repairs, the night watch, feasts, lost villagers and castaways brought home, stolen goods brought back, sick villagers in bed, and lessons at the village [school](village-growth.md#the-school).
- **[Traits](traits.md)**: every player is born with 2 to 5 qualities and flaws, out of 85, some of them only for a race or only with Sky Island.
- **[A village under your flag](village-flags.md)**: a crew, the Marines or the Revolutionaries win a village by trust, by fear or by force, collect its rent, and keep it against raids - and, on a server, against other players.
- **[Village events](village-events.md)**: a concert on the square, a fever to cure with the Chemist's remedies, a swordsmith from Wano who forges the base mod's named blades, a fishing tournament on the quay. Announced in the chat, told on the notice boards and sold as rumours by the barkeepers.
- **Five [merchants](merchants-and-contracts.md)** come to the villages' market squares, keep the towns' market halls and roam the wild - the Fishmonger, the Hunting Merchant, the Travelling Cook, the Prospector and the Materials Trader - and buy what the trades make, for Belly. Each brings **contracts** that pay above the market. Each land has its [local and wanted goods](merchants-and-contracts.md#regional-prices-and-trade-routes), cheap here and dear there.
- **The [Auction House](auction-house.md)**: one market for the whole server.
- **[Treasure hunts](treasure-hunts.md)**: torn maps in chests, in fishing junk and on the merchants' stalls. A Merchant deciphers them; the X leads to a chest, and now and then to a Devil Fruit box.
- **The [Bestiary and the Log Book](bestiary-and-logbook.md)**: every fish, creature, land and place you find, and five trade collections (Herbarium, Minerals, Woods, Dishes, Tunes), with rewards as you fill them.
- **[Boats](boats.md)** of four hulls and four shapes, built by the Carpenter and rigged by the Tailor.
- **[Blocks](blocks.md)**: the benches, the lockers, the marble and the nine woods, in 3D.
- **[Events out in the world](events-at-sea.md)**: at sea, a merchant ship of one of five houses, a floating restaurant and its cooking contest, a Sea King that surfaces off the coast, wrecks adrift, a ship in distress to rebuild, a ghost ship in the fog, storms, schools of fish; on land, creature migrations and falling stars. Announced in the chat, told on the notice boards and sold as rumours by the barkeepers.
- **200 advancements**, a tab per trade, and Jack of All Trades for whoever reaches level 5 in all fourteen.

!!! note "Some of the base mod's recipes move to the trades"
    Its weapons (Jitte, Mace, Pipe, Scissors, Cannon, bullets, handcuffs) are made by the **Blacksmith**, the Clima-Tacts by the **Inventor**, the Umbrella, Medic Bag and Flag by the **Tailor**. A server can put them back on the crafting table: see [Configuration](configuration.md).
