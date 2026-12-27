---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - village
  - villages
  - town
  - market square
  - tavern
  - port
  - marine post
  - mayor
  - governor
  - chief
  - elder
  - jarl
  - town hall
  - flag
  - desert
  - snowy plains
  - savanna
  - taiga
  - mending
  - pirate village
  - revolutionary camp
---

# Villages

<script>
// Links to the sections that left this page when it was split.
(function () {
  var moved = {
    'village-people': 'the-people bodies-of-their-own their-clothes',
    'village-reputation': 'your-name-in-a-village winning-a-village-over lost-villagers-and-castaways how-do-i-make-them-stop-following-me stolen-goods sick-in-bed the-notice-board errands what-they-ask-for where-you-stand',
    'civilians-and-factions': 'how-do-i-join-each-faction becoming-a-bounty-hunter joining-the-revolutionary-army playing-a-civilian',
    'village-growth': 'prosperity-a-village-grows villages-build-on-the-water-and-on-the-hills the-school life-and-death-of-a-village a-dead-village-lives-again',
    'village-crimes': 'hands-off-the-villagers a-village-defends-itself village-killers-are-hunted',
    'village-commands': 'for-operators-cruise-locate commands-for-operators'
  };
  var id = location.hash.slice(1);
  for (var page in moved) if (id && moved[page].split(' ').indexOf(id) >= 0) location.replace('../' + page + '/#' + id);
})();
</script>

The islands are lived in. **One Piece villages** rise in five lands, each in its land's own look, each with its own name, its people and their day. They are where the [merchants](merchants-and-contracts.md) set up their stalls, where the merchant ship anchors, and where the [village events](village-events.md) happen. One place in three is larger: a walled [town](towns.md). Since 0.7.0 a village can [grow into a town](village-growth.md#prosperity-a-village-grows) too.

!!! abstract "In short"
    - **Five lands, five looks**: plains, desert, snowy plains, savanna and taiga. New villages are in land not explored yet.
    - **Someone holds most of them**: the Marines, a pirate crew or the Revolutionaries. The [flag on the hall](#the-hall-and-its-flag) says who.
    - **They mend themselves** after three minutes of peace, and [no monster spawns](#no-monsters) there.
    - **To find one**: a Navigator's [Sea Chart](trades/navigator.md), or [`/cruise locate village`](village-commands.md#for-operators-cruise-locate) for an operator.

| To know more about... | Read |
|---|---|
| the villagers, their faces and their clothes | [The people of the villages](village-people.md) |
| choosing a side: Marine, pirate, Bounty Hunter, Revolutionary | [Civilians and factions](civilians-and-factions.md) |
| the notice board, the errands and being liked | [Errands and reputation](village-reputation.md) |
| new buildings, the school, a dead village | [How a village grows, dies and comes back](village-growth.md) |
| what a blow, a theft or a murder costs | [Crimes and punishment](village-crimes.md) |
| taking a village with your crew | [A village under your flag](village-flags.md) |
| the larger places with walls, a bank and a colosseum | [Towns](towns.md) |
| raids, feasts, fevers | [Village events](village-events.md) |
| the `/cruise` commands | [Commands for operators](village-commands.md) |

??? note "Only in new land"
    Villages are part of the world's generation: they appear in land that has not been explored yet. **Villages already made keep their shape**: what 0.4.0 brings (the four new looks, the halls, the towns, the pirates' and the Revolutionaries' villages) is found in new land only. A village made before has no hall, and never passes under a flag.

??? note "Minecraft's own villages no longer generate"
    Since 0.4.0 a world has Cruise's villages alone. They grow in the same lands, and about one more in six stands where a vanilla village would have taken the room. With the vanilla villages go the villagers and their trades, the iron golems and the raids. Villages already generated stay as they are, and the log book no longer counts them among the places to find. To have both kinds, set `withVanillaVillages = true` under `villages` in `config/inocruise-common.toml`; it is read when the server or the world starts. The older `vanillaVillages` setting is no longer read. See [Configuration](configuration.md#villages).

## Five lands, five looks

A village takes the look of the land around it, even when it stands on that land's beach. Who heads it, and what his building is called, follows the land too.

| Land | Where | How it is built | Its people | At its head | His building |
|---|---|---|---|---|---|
| **Plains** | plains, sunflower plains, meadows | white walls and red roofs | skins of every tone, fair the most often; black or dark brown hair half the time | Mayor | Town Hall |
| **Desert** | desert | sandstone houses with flat roofs behind crenellated parapets, terracotta and glazed tiles, cloth awnings, a dome on the tavern and on the hall, jars where the plains have barrels; no timber and no brick | brown skins; black hair about one in two | Governor | Governor's Palace |
| **Snowy plains** | snowy plains | spruce planks on a foot of stone, stone chimneys, roofs in steps that carry the snow, firewood by the doors, carved ice on the square | the fairest skins; blond hair nearly one in three | Chief | Great Hall |
| **Savanna** | savanna | acacia and fired clay: walls of yellow or red clay or of logs, roofs of four slopes far out over the walls, a gallery on posts over each door, a square of beaten earth round a well of clay | the deepest skins; black hair about one in two | Elder | Elders' Hall |
| **Taiga** | taiga | rough stone, mossy at the foot, between posts of logs; roofs of logs laid in steps under a ridge beam, pumpkins behind the houses, shields along the hall | fair skins; blond hair one in four | Jarl | Longhouse |

**What they wear** (since 0.9.0): in every land the people of a trade wear the same clothes, dyed in their land's own colours (see [Their clothes](village-people.md#their-clothes)). Before 0.9.0 each land had a dress of its own painted on its people: turbans and robes in the desert, furs in the snow, grass skirts in the savanna, Elbaf's horned helmets in the taiga.

Everything a village has is there under each look: the square and its well, the tavern, the workshops, the windmill inland, the port, the lighthouse and the shipyard by the sea, the notice board, the events, the flag.

- Under the snow the lanes stay clear, and a village by a frozen sea has its port all the same: the ice takes its piers and its boats.
- In the savanna a new block, the **Terracotta Chimney Cap**, smokes on the chimneys.
- A pirate crew's blockhouse is built in the land's own way; the Marines' post and the Revolutionaries' camp are the same everywhere.

**A village stands in a clearing.** No tree grows on a village's ground (its plots, its lanes, a town's wall) nor within eight blocks of it, in any land: the trees round a village are whole, and the forest begins a few steps from its houses. A tree you plant in a village grows as anywhere.

## What a village is made of

| | |
|---|---|
| **The market square** | a well, a bell, the notice board and four stalls. The travelling merchants set up here. |
| **The hall** | on the square, with a mast on its roof and the village's flag on it. The one at the village's head is there by day. See [The hall and its flag](#the-hall-and-its-flag). |
| **The tavern** | with its barkeeper, who sells the rumours of the events. In the evening a musician plays there: a flute, a violin or a guitar, and the Musician's own tunes. |
| **Trade buildings** | four to six of them: restaurant, forge, workshop, laboratory, sewing room, tannery, masonry. |
| **Houses** | one inhabitant in every house and every workshop. |
| **By the water** | a port with its piers, a shipyard and a fisherman's house on stilts, and on the sea a lighthouse. A fishing boat, and sometimes a dinghy, are moored at the piers. |
| **Inland** | a windmill, with its fields of wheat, Bitter Grass and Medicinal Herb. |
| **The farm** | animals in its pen; a cat or a dog hangs about the square. |

A village on a slope has roads that climb from house to house: every door is joined to the market square, with never more than one block to step up. Smoke rises from the chimneys (each wears a **Chimney Cap**, a [block](blocks.md#village-blocks) you can take for your own roof), and the bell rings at dawn and at dusk. The coastal villages made since 0.4.0 are a little wider.

**Every village has a name**: Honey Village, Anchor Town, Komura... It comes up on your screen as you walk in, and the Navigator's [Log Book](bestiary-and-logbook.md) keeps the names of the villages you have been to. A place made since 0.4.0 whose name is a word is called a Village or a Town for what it is; villages already made keep their names.

**One place in three is a town** (one in four in a world made before 0.6.0): about twice a village's houses, more than twice its people, a workshop of every trade, a wall, a garrison, and four buildings a village only gets as it [grows](village-growth.md#prosperity-a-village-grows). See [Towns](towns.md).

## The hall and its flag

Every village made since 0.4.0 has a hall on its market square. In the plains it is the town hall: the tallest house on the square, with a stepped gable, a balcony over its doors and a mast on its roof. The desert's palace is under a dome; the savanna's hall keeps the stepped gable.

**The one at the village's head** (the mayor in the plains; see the [table](#five-lands-five-looks) for the others) is there by day, behind his desk. Right click him and he tells you:

- what his village is: its name, its people, its workshops, its port, and whether it is a town;
- who is there: the Marines, a pirate crew, the Revolutionaries, a group of players, or nobody;
- what it would take to put the village under your flag: see [A village under your flag](village-flags.md).

He is one of the villagers. Striking him is a crime like any other, and if he is killed another one comes three days later.

**The flag on the mast says who holds the village.**

| On the mast | Who holds the village |
|---|---|
| The Marines' flag | the Marines, who keep a post in it or a base beside it |
| A Jolly Roger like no other | a pirate crew: each has its own name and its own flag |
| The Revolutionary Army's flag | the Revolutionaries, who have a camp near it |
| The flag of a group of players (for a crew, its own Jolly Roger) | the players who took it |
| A bare mast | nobody, or a village whose people are all dead |

<a id="marines"></a>

## Whose village

Of eight new villages:

| How many | Whose | What stands there |
|---|---|---|
| Three in eight | **the Marines'** | for two of them a small **Marine post** among the houses, with a few soldiers; for the third a large **Marine base** beside the village, with its captains and its prison |
| Two in eight | **a pirate crew's** | a blockhouse among the houses, with its crow's nest; or, by the sea, their ship moored off the port, a gangway running to her from the foot of the lighthouse, their Jolly Roger at her masthead |
| One in eight | **the Revolutionary Army's** | their camp apart from the village: three tents round a fire in a clearing, some thirty blocks from the last houses, with no path to it |
| Two in eight | **nobody's** | a bare mast |

- By the sea, where there is water enough for a ship, pirates are twice as many: they have the villages the Marines' post would have had.
- Where the land will not do for the large base, the village has the post instead. Where the land around a village is too rough or too wet for a camp, the village is nobody's.
- Villages already made keep whoever they had.

**Those who keep a village walk about in it** (since 0.4.1). Their captain and the first man of each post keep their place; the others are on the square by day, at the tavern in the evening, and go back to their post at night. The Revolutionaries all stay in their camp. Each of them has a **name**, shown with his rank when you look at him: "Dorn, Marine Captain". One who falls is relieved three days later. Ask the one at the village's head **where they are**: he says how many are left, and you see them through the walls for a minute (see [By force](village-flags.md#by-force)).

**The Marines** come for whoever commits a crime in the village. Every Marine player has the friend's price at the stalls of a Marine village: 10 % off.

**A pirate crew's men** are no friends of the Marines or the Bounty Hunters, whom they strike on sight. Anyone else they leave alone, unless struck first; they remember a blow for five minutes.

**The Revolutionaries.** Eight of them keep the camp, soldiers, brutes and a captain: fighters of their own: since 0.9.0 they wear a Goggles Cap and the Revolutionary Jacket, their captain the Revolutionary Greatcoat (see [Their clothes](village-people.md#their-clothes)). Like a crew's men they strike the Marines and the Bounty Hunters on sight and leave everyone else alone, unless struck first. Every Revolutionary player has the friend's price in such a village. The camp is no part of the village: nothing mends it, and breaking it is nobody's crime.

A village that someone keeps is not won by good turns or by a great bounty: it is taken from them by force. A village that nobody holds can pass under your flag. Both are told in [A village under your flag](village-flags.md).

## Villages mend themselves

A village can be damaged, and recovers. Whatever broke it (an ability, an explosion, fire, a hand), it puts itself back block by block, from the ground up, once it has been left in peace for **three minutes**: the ruins last as long as the fight, then a house is back in about half a minute.

- **What you build in a village is cleared away** as it mends and handed back to you, dropped where it stood: a chest comes back with what it held.
- **A village's own blocks give nothing** when they break, and its chests come back empty.
- **Breaking them by hand is a crime.** The first two blocks in a day are warnings; the third closes the village to you and raises your bounty, as striking a villager does.
- **A village whose people were all killed no longer mends**: its ruins stay.
- **With Lootr** (since 0.9.0): Lootr puts its own chest in place of a village's chest, and each player finds their own loot in it. Cruise takes that chest as the village's own: the swap is no damage, and the village does not put its old chest back. Breaking a Lootr chest that still has loot to give is a theft from the village, as breaking any of its chests with something in it is.

A server chooses what happens to its villages' blocks with `villageDamage`, under `villages` in the world's `serverconfig/inocruise-server.toml` (in `config/inocruise-common.toml` before 0.7.0):

| Value | What it does |
|---|---|
| `MEND` (default) | a village can be damaged and mends, as told above |
| `FORBID` | on top of that, nothing can be broken or built in a village by hand, by an explosion or by an ability |
| `NOTHING` | villages are not protected at all, and what is broken stays broken |

A player in creative mode is outside these rules: what he changes in a village stays. See [Configuration](configuration.md#villages).

## No monsters

Since 0.4.1 **no monster spawns in a living village or town**: by night or in a dark corner, no hostile creature appears on its ground, from its foundations up, and no phantom comes for whoever stands in one.

- Monsters still **walk in from outside**: a town's [guards](towns.md#the-guards) keep their work.
- Spawners, eggs and commands work as anywhere; the fighters of a raid or an assault and the creatures of the events are untouched.
- A village whose people are all dead has its monsters back.
- A server can turn this off: `monstersInVillages`, see [Configuration](configuration.md). A data pack can let some monsters through, with the entity tag `inocruise:spawns_in_villages`.

## Finding one

- **How many.** In a world made since 0.6.0 there is a place every **24 chunks**, and one in three is a [town](towns.md). Both are options of the world, set when it is made (`spacing` and `townShare` in `serverconfig/inocruise-server.toml`, see [Configuration](configuration.md#inocruise-servertoml)). A world made before keeps its old spacing, 34 chunks, and one town in four.
- A Navigator's [Sea Chart](trades/navigator.md) of the village kind leads to the nearest of these villages not yet charted, and to one of Minecraft's villages when there is none in reach. A chart drawn to a town is named for it.
- The arrival of the [merchant ship](events-at-sea.md#the-merchant-ship) names the village it anchors off, when there is one with a port near. A port on a river is too shallow for it.
- The [village events](village-events.md) are announced with the name of their village and its coordinates.
