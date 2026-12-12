---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - prosperity
  - prosperous
  - flourishing
  - school
  - lesson
  - pontoon
  - bridge
  - harbour
  - lighthouse
  - terrace
  - dead village
  - abandoned village
  - revival
  - repopulation plan
---

# How a village grows, dies and comes back

!!! abstract "In short"
    - Trade with a village, help it and leave it in peace: it goes from **Modest** to **Prosperous** (30 points), **Flourishing** (80) and **Town** (150), and puts up new buildings at each step.
    - Harm it and it loses points. Nothing already built is destroyed.
    - Kill its people faster than new ones move in and it dies. People come back after 7 days, or sooner if a player pays for it.

## Prosperity: a village grows

Since 0.7.0 every village has a **prosperity**, in points. Treat it well and it grows, building by building, into a walled town; harm it and it falls back.

| What happens | Points |
|---|---|
| A day nobody harms it | +1 |
| 1,000 Belly of trade with its merchants and stalls | +1 |
| An order or an errand done there | +5 |
| A raid beaten back | +10 |
| 500 Belly given at its town hall | +1 |
| A blow on one of its people | -5 |
| One of its blocks broken by hand | -1 |
| A raid lost | -20 |
| A murder | a whole step down |

**Four steps.**

| Step | From | What it brings |
|---|---|---|
| **Modest** | 0 | where a village starts |
| **Prosperous** | 30 | new houses with their people, a barracks with its guards, and a [school](#the-school) |
| **Flourishing** | 80 | the workshops of the trades it lacks, an inn, a warehouse and a market hall; by the sea, a longer quay |
| **Town** | 150 | walls, a bank, a bounty office, a colosseum and plots for sale: see [Towns](towns.md); by the sea, a lighthouse and a mooring pontoon |

- **Built before your eyes.** Each new building rises block by block over a day, one at a time, on the free land round the village, as the town plan has it.
- **Nothing of yours is torn down.** A building waits while something of yours stands on its spot. Since 0.8.0 a spot in shallow water gets a pontoon, a spot on a steep slope a terrace, and a building that cannot go on its own spot is built on free ground nearby: see [below](#villages-build-on-the-water-and-on-the-hills). The walls follow the ground and only fill air and leaves: where a tree trunk or a block of yours stands on their line, they leave a gap.
- **A town that falls back** under 150 points is a village again by name. Its bank, inn, warehouse, market hall, colosseum and bounty office close and their keepers leave, its barracks' guards too, and nothing new is built until it climbs back. Nothing is destroyed.
- **See how it is doing.** Its step shows when you walk in ("Fuchsia - prosperous village"), and the head's window has a page with a bar to the next step and a box to **give Belly**.
- **New worlds make towns as before**, at 150 points. In a world played with 0.6.1, towns start as towns and villages at 0.

Every number here, and the whole system, is a setting of the world: see [Configuration](configuration.md#prosperity).

## Villages build on the water and on the hills

Since 0.8.0 a growing village no longer stops at the shore or at the foot of a hill.

- **Pontoons.** A warehouse, an inn or a new house whose spot is in shallow water (8 blocks deep at most, 12 blocks from land at most) rises on a pontoon: a deck on piles over the water, and a walkway on beams, with rails and lanterns, from its door to the shore.
![Two houses of a savanna village grown on pontoons over the water, by the lanes of the village](pictures/pontoon.webp)

- **Bridges.** Where a lane of the village crosses a river 16 blocks wide at most, the village builds a bridge with the lane, block by block: a wooden deck between two beams, with rails, posts and lanterns; in sandstone in the desert. Its people cross it.
- **A harbour.** A village by the sea with a port grows a harbour. At **Flourishing** its stone quay goes on along the shore. As a **town**, a tall **lighthouse** rises in the sea at the end of a stone jetty, and a wooden pontoon goes out where any boat can come alongside.
- **Terraces.** A building planned on a steep slope is built on its own spot, on a terrace: the hill behind it held by retaining walls in the land's own stone, with a stair in each, and a wall under it on the low side.
- **Steps from the door.** A building grown on a slope gets steps from its door down to the ground, so its door is never out of reach.
- **A new spot instead of none.** A building a village cannot put on its own spot is built on free ground nearby, within the future town walls, its door toward the nearest lane.
- **Room round new buildings.** The village clears the trees, tall grass and ferns two blocks round what it builds, so the forest no longer presses against its walls. Wild pumpkins, melons, huge mushrooms, Explosive Rocks and bees' nests no longer stop a building either. Saplings, flowers, plots and anything a player placed are left alone.

![A savanna town's lighthouse in the sea at the end of its jetty, the port's pontoons beside it](pictures/lighthouse.webp)

![A savanna village grown into a town by the sea: its school in front, the colosseum, the port and the lighthouse](pictures/grown-town.webp)

In a world played with 0.7.0, villages by the water or on a slope get their pontoons, bridges, harbour and terraces as they grow.

## The school

Since 0.8.0 a village that becomes **Prosperous** builds a school near its square, in the look of its land: a bell, a blackboard, a teacher's desk and desks for its children. New towns have one too, and a Prosperous village of an older world builds its school on free ground nearby.

- **Give a lesson.** With a trade at **level 25 or more**, right click the school's lectern by day. The village's children come and sit at their desks for a minute.
- A lesson gives no XP, but **+5 reputation** and a point of prosperity, once a day in each village.
- In the desert, the lectern is the carved sandstone beside the teacher's desk.

![A plains village's school by the river, with its bell on the roof and benches by the door](pictures/school.webp)

## Life and death of a village

**New inhabitants.** A village does not stay empty after a death. Three days later, at dawn, someone new moves into the house: a fisherman after a fisherman, a child after a child, a musician at the tavern again, a new head at the hall. They only arrive while nobody is looking. The farm's animals and the cat or dog of the square come back the same way.

**A village can die.** Kill all the people of a village but one, before anyone new has moved in, and the village is dead, until it [lives again](#a-dead-village-lives-again):

- nobody comes to live there, and the last inhabitant leaves at dawn;
- the travelling merchants and the merchant ship stay away, and its notice board is closed;
- its name comes up in grey, as an abandoned village;
- it no longer mends, its mast stands bare, and a flag that flew over it comes down;
- everyone on the server is told, and the killers share a very large bounty: **25,000 Belly for each inhabitant the village had**, split by how many each of them killed; since 0.7.0 that bounty [climbs with each village](village-crimes.md#village-killers-are-hunted).

## A dead village lives again

Since 0.7.0 a dead village does not stay a ruin.

- **With time**: **7 days** after it died, people move back in by themselves.
- **Paid for**: at the dead village's notice board, a player **Liked or better** by a living village within 1,000 blocks can pay **2,000 Belly for each of its people** to bring it back. It counts as a good deed.
- **The Carpenter's repopulation plan**: made at the Shipyard at Carpenter level 30, and laid in a dead village. It says why when it is refused: on open ground, or on a server where villages are not brought back.

Its people come back **one each dawn**, the head first, and the village mends its broken blocks as usual. A block of yours standing where it had another stays.

See [Configuration](configuration.md#revival).
