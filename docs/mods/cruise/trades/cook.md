# Cook

![](../icons/trades/cook.png){ .mod-icon }

The Cook turns the other trades' harvest into the islands' dishes at the **Kitchen**. A dish feeds you and also gives buffs: extra XP in one trade, more Doriki from fights, slower hunger, and a little Doriki of its own. The fish and the produce in a dish decide its **quality**, and a skilled Cook makes every meal's buffs last longer.

| | |
|---|---|
| Workstation | ![](../block-models/kitchen.png){ .block-mini }**Kitchen** |
| How it is made | crafting table, no level: a Cauldron, a Furnace and planks |
| Levels | 1 to 100; recipes up to level 50 |
| XP | every dish cooked: 10 + 2 × the recipe's level, [less](../trades-and-levels.md#where-the-xp-comes-from) for a recipe more than ten levels under yours |

**Devil Fruits** (since 0.8.0): the Kuku Kuku no Mi (one more) and the [Bisu Bisu no Mi](../../missing-missing-no-mi/fruits/bisu-bisu-no-mi.md) (an ingredient back) help this trade. Its user earns 15 % more of its XP: see [Devil Fruits that help a trade](../trades-and-levels.md#devil-fruits-that-help-a-trade).

## The Kitchen

You build the Kitchen at an ordinary crafting table. Anyone can build one:

| Top | Middle | Bottom |
|---|---|---|
| —, Cauldron, — | Planks, Furnace, Planks | Planks, Planks, Planks |

It faces you when you place it.

## Cooking

Put the ingredients into the Kitchen and take out the dish. Each recipe has a Cook level, and the recipe stays locked until you reach it.

The ingredients come from the whole crew: the [Fisher](fisher.md)'s catch, the [Hunter](hunter.md)'s creatures, the [Farmer](farmer.md)'s crops and fruit, Crystallised Salt from the [Inventor](inventor.md)'s Sieve, and even the [Chemist](chemist.md)'s Antidote Powder for the Fried Scorpion.

The Kitchen makes the game's 28 dishes and one extra, the ![](../icons/hardtack_ration.png){ .item-icon }**Hardtack Ration** (2 Flour and 1 Crystallised Salt, Cook 1). It goes into the Sandwich, and it feeds a little on its own (4 hunger). **Flour** is made from two Wheat at an ordinary crafting table, by anyone.

## Dish quality: Normal, Fine, Superb

The fish and the produce in a dish decide its quality at the moment you cook it:

- Each fish you catch has a size, which sits somewhere in its species' size range, from the smallest (0 %) to the biggest (100 %). The dish takes the average over all the fish in it.
- An average of **50 % or more** makes a **Fine** dish (green in the tooltip). **80 % or more** makes a **Superb** dish (gold). Anything lower is Normal.
- A dish counts the quality of its **produce** as it counts the size of its fish. The [Farmer](farmer.md#harvests-of-quality)'s crops and fruit come out plain, Fine or Superb: in the average, a plain one counts for 25 %, a Fine one for 65 % and a Superb one for 90 %. So a salad can be Superb too, but three plain herbs and one Superb one do not make a Superb salad.
- A dish is **never worse than its fish alone would make it**: plain produce beside a huge fish takes nothing away.
- A dish with no measured fish and no produce in it (eggs, creatures) is always **Normal**, unless a Cook talent upgrades it (see [Talents](#talents)).

What quality changes when you eat the dish:

| Quality | Extra hunger | Meal buffs last | Doriki from the dish |
|---|---|---|---|
| Normal | +0 | ×1 (10 minutes) | ×1 |
| Fine | +2 | ×1.25 (12:30) | ×1.5 |
| Superb | +4 | ×1.5 (15 minutes) | ×2 |

Quality also raises the price at the Travelling Cook (see [Selling](#selling)).

## What a dish gives

A dish's tooltip lists its hunger, its saturation, any Cola, its Doriki, and each buff with its duration. Quality is already counted in.

- **Hunger and saturation** grow with the recipe's Cook level. Hunger runs from 6 at level 1 to a full bar (20) at level 50, and saturation rises with it. The two drinks feed 70 % as much as a dish of the same level.
- **Appetite** (10 minutes): more XP in one trade. The trade depends on the dish: Fisher's, Hunter's, Farmer's, Cook's or Inventor's Appetite. It gives **+15 %** (I), **+30 %** (II) or **+45 %** (III). It raises the XP you earn; it never grants XP by itself.
- **Fighting Spirit** (10 minutes): **+5 % Doriki from fights per level of the buff**, from I (+5 %) to V (+25 %). Almost every dish gives it. A stronger Fighting Spirit replaces a weaker one.
- **Well Fed** (10 minutes), from the hearty dishes only: hunger drains **25 % slower** for dishes of Cook level 25 to 39 (Well Fed I), and **50 % slower** for dishes from Cook level 40 (Well Fed II).
- **Doriki**: most dishes give a little Doriki, but only while your Doriki is **below the dish's cap**, and never past it: food gets you started, fighting takes you further. A Fine dish gives ×1.5 and a Superb dish ×2, still capped. Past the cap, the tooltip reads "No more Doriki past N".

    | Doriki tier | Per dish | Only while your Doriki is below | First taste |
    |---|---|---|---|
    | 1 | +5 | 250 | +25 |
    | 2 | +10 | 750 | +50 |
    | 3 | +15 | 1 500 | +75 |
    | 4 | +20 | 2 500 | +100 |
    | 5 | +25 | 4 000 | +125 |

- **First taste**: the first time you eat each dish, you get **five times its tier's Doriki**. This ignores the cap and happens once per dish; a gold chat message counts how many dishes you have tasted (out of 23).
- The **Special Pirate Soda** also refills **75 Cola** for cyborgs.

### Eating rules

- Dishes are ordinary food: you eat them when you are hungry. The two drinks (Special Drink, Special Pirate Soda) are drunk.
- **One Appetite at a time**: the next dish's Appetite replaces the last. Fighting Spirit and Well Fed stay alongside it, and so does a [Musician](musician.md)'s tune.
- Quality and Chef's touch (the Chef's Touch talent and its small talents; the dish's tooltip shows it) lengthen every buff the meal gives, Well Fed and the Cotton Candy's Speed included.

## Every dish

Hunger and durations are for a Normal dish without Chef's touch; every buff lasts 10 minutes unless noted. Doriki reads "per dish / cap / first taste".

| Dish | Cook level | Hunger | Appetite | Fighting Spirit | Also | Doriki |
|---|---|---|---|---|---|---|
| Broiled Killifish | 1 | 6 | Fisher's I (+15 %) | I (+5 %) | — | +5 / 250 / +25 |
| ![](../icons/hardtack_ration.png){ .item-icon }Hardtack Ration | 1 | 4 | — | — | — | none |
| Angel Omelette | 3 | 7 | Farmer's I (+15 %) | I (+5 %) | — | +5 / 250 / +25 |
| Rice Cracker | 6 | 8 | Inventor's I (+15 %) | II (+10 %) | — | +5 / 250 / +25 |
| Wild Grass Pasta | 8 | 8 | Farmer's I (+15 %) | II (+10 %) | — | +10 / 750 / +50 |
| Special Drink (drink) | 10 | 6 | Hunter's I (+15 %) | II (+10 %) | — | +10 / 750 / +50 |
| Seagull Bone Soup | 12 | 9 | Fisher's II (+30 %) | II (+10 %) | — | +10 / 750 / +50 |
| Mock Cherry Pie | 15 | 10 | Cook's I (+15 %) | III (+15 %) | — | +10 / 750 / +50 |
| Special Pirate Soda (drink) | 15 | 7 | Inventor's I (+15 %) | III (+15 %) | refills 75 Cola | +10 / 750 / +50 |
| Fried Scorpion | 16 | 10 | Hunter's I (+15 %) | I (+5 %) | — | none |
| Simmered Ecrevisse | 18 | 11 | Fisher's II (+30 %) | III (+15 %) | — | +15 / 1 500 / +75 |
| Sandwich | 20 | 12 | Hunter's II (+30 %) | III (+15 %) | — | +15 / 1 500 / +75 |
| Cotton Candy | 22 | 12 | Hunter's I (+15 %) | — | Speed I for 0:30 | none |
| Horrific Pear Tart | 25 | 13 | Cook's II (+30 %) | IV (+20 %) | Well Fed I | +15 / 1 500 / +75 |
| Cactus Steak | 25 | 13 | Inventor's II (+30 %) | IV (+20 %) | Well Fed I | +15 / 1 500 / +75 |
| Fruit Macadonia | 30 | 14 | Farmer's II (+30 %) | II (+10 %) | Well Fed I | +20 / 2 500 / +100 |
| Shark Sushi | 32 | 15 | Fisher's II (+30 %) | IV (+20 %) | Well Fed I | +20 / 2 500 / +100 |
| Large Mushroom Salad | 35 | 16 | Cook's II (+30 %) | IV (+20 %) | Well Fed I | +20 / 2 500 / +100 |
| Spicy Miso Shark's Fin | 36 | 16 | Cook's II (+30 %) | IV (+20 %) | Well Fed I | +20 / 2 500 / +100 |
| Stamina Stew | 38 | 17 | Farmer's II (+30 %) | IV (+20 %) | Well Fed I | +20 / 2 500 / +100 |
| Sashimi Assortment | 40 | 17 | Fisher's III (+45 %) | V (+25 %) | Well Fed II | +25 / 4 000 / +125 |
| Sky Fish Sautee | 40 | 17 | Fisher's III (+45 %) | V (+25 %) | Well Fed II | +25 / 4 000 / +125 |
| Lover's Lunch | 44 | 18 | Cook's III (+45 %) | V (+25 %) | Well Fed II | +25 / 4 000 / +125 |
| ![](../icons/delicacy_assortment.png){ .item-icon }Delicacy Assortment | 45 | 19 | Fisher's III (+45 %) | V (+25 %) | Well Fed II | none |
| Sky Island Lunch | 46 | 19 | Hunter's III (+45 %) | V (+25 %) | Well Fed II | +25 / 4 000 / +125 |
| Meat-Lover's Delight | 47 | 19 | Hunter's III (+45 %) | V (+25 %) | Well Fed II | none |
| Dinosaur Steak | 48 | 19 | Fisher's III (+45 %) | V (+25 %) | Well Fed II | +25 / 4 000 / +125 |
| Roasted Meat Festival | 49 | 20 | Farmer's III (+45 %) | V (+25 %) | Well Fed II | none |
| ![](../icons/pirates_lunch.png){ .item-icon }Pirate's Lunch | 50 | 20 | Hunter's III (+45 %) | V (+25 %) | Well Fed II | +25 / 4 000 / +125 |

!!! note "Five dishes without Doriki"
    The Fried Scorpion, the Cotton Candy, the Delicacy Assortment, the Meat-Lover's Delight and the Roasted Meat Festival give no Doriki and no first-taste bonus, which is why the first-taste counter stops at 23. The **Cotton Candy** and the **Fried Scorpion** also lack the Cook's lines (hunger, Doriki, buffs) in their tooltips, and they do not count toward the Gourmet advancement.

## Talents

Every 5 Cook levels give you a **talent point** (10 at level 50, 20 at level 100). Spend them in the Cook's web of talents, opened by the **Talents** button on the trade's page of the trades book or with the **Talents** key (**J** by default). Each talent costs one point. You can take a talent that starts the web, or one linked to a talent you already have. Small talents of one kind add up. A point stays spent until a [Potion of Second Thoughts](chemist.md#the-potion-of-second-thoughts) gives them back. See [Talents](../trades-and-levels.md#talents).

| Talent | Kind | What it gives | Linked to |
|---|---|---|---|
| Fine palate 1 | small, start | 2% more chance that a dish you cook comes out one quality higher | Good Taste, Kitchen hand 1, Big pot 1 |
| ![](../icons/angel_omelette.png){ .item-icon }Good Taste | **major** | 10% chance that a dish you cook comes out one quality higher | Fine palate 1, Fine palate 2 |
| Kitchen hand 1 | small | You earn 5% more Cook XP | Fine palate 1, Cook's Notes |
| Big pot 1 | small | 2% more chance that a recipe gives one more dish | Fine palate 1, Hearty Meals |
| Fine palate 2 | small | 2% more chance that a dish you cook comes out one quality higher | Good Taste, Chef's Touch |
| ![](../icons/score_recipe.png){ .item-icon }Cook's Notes | **major** | You earn 15% more Cook XP | Kitchen hand 1, Kitchen hand 2 |
| ![](../icons/dinosaur_steak.png){ .item-icon }Hearty Meals | **major** | Your dishes feed 2 more | Slow fire 1, Slow fire 2, Big pot 1, Kitchen hand 3 |
| ![](../icons/stamina_stew.png){ .item-icon }Chef's Touch | **major** | The buffs of your dishes last 25% longer | Fine palate 2, Slow fire 3, Slow fire 1, Big pot 2 |
| Kitchen hand 2 | small | You earn 5% more Cook XP | Cook's Notes, Thrifty Kitchen, Slow fire 2, Fine palate 3 |
| Slow fire 1 | small | The buffs of your dishes last 5% longer | Chef's Touch, Hearty Meals |
| Slow fire 2 | small | The buffs of your dishes last 5% longer | Hearty Meals, Kitchen hand 2 |
| Kitchen hand 3 | small | You earn 5% more Cook XP | Hearty Meals, Second Serving |
| Slow fire 3 | small | The buffs of your dishes last 5% longer | Chef's Touch, Master Chef |
| Big pot 2 | small | 2% more chance that a recipe gives one more dish | Chef's Touch |
| ![](../icons/flour.png){ .item-icon }Thrifty Kitchen | **major** | 10% chance that a dish gives back one of its ingredients | Kitchen hand 2, Big pot 3 |
| Fine palate 3 | small | 2% more chance that a dish you cook comes out one quality higher | Kitchen hand 2 |
| ![](../icons/pirates_lunch.png){ .item-icon }Second Serving | **major** | 10% chance that a recipe gives one more dish | Master Chef, Big pot 3, Kitchen hand 3, Flambe |
| ![](../icons/roasted_meat_festival.png){ .item-icon }Master Chef | **major** | 15% more chance that a dish you cook comes out one quality higher | Slow fire 3, Second Serving, Fighting Cook 1 |
| Big pot 3 | small | 2% more chance that a recipe gives one more dish | Thrifty Kitchen, Second Serving, Fighting Cook 2 |
| ![](../icons/flame_powder.png){ .item-icon }Flambe | **ability** | A jet of flame before you. It burns the foes in front of you and sets them alight. Gives the ability **Flambe** | Second Serving, Nourishing |
| Fighting Cook 1 | small | Your Cook abilities hit 5% harder | Master Chef, Fighting Cook 3 |
| Fighting Cook 2 | small | Your Cook abilities hit 5% harder | Big pot 3, Spice Cloud |
| ![](../icons/seagull_bone_soup.png){ .item-icon }Nourishing | **major** | Your dishes give 20% more Doriki. The cap of their tier stays | Flambe, Crew Meal, Fine palate 4, Slow fire 4 |
| Fighting Cook 3 | small | Your Cook abilities hit 5% harder | Fighting Cook 1, Fighting Cook 4, Fine palate 4 |
| ![](../icons/flame_powder.png){ .item-icon }Spice Cloud | **ability** | Throw a pouch of spice. It hurts and blinds and slows the foes where it lands. Gives the ability **Spice Cloud** | Fighting Cook 2, Fighting Cook 5, Slow fire 4 |
| ![](../icons/sky_island_lunch.png){ .item-icon }Crew Meal | **ability** | You and your crewmates and your animals round you get 8 health back. Gives the ability **Crew Meal** | Nourishing |
| Fine palate 4 | small | 2% more chance that a dish you cook comes out one quality higher | Fighting Cook 3, Nourishing |
| Slow fire 4 | small | The buffs of your dishes last 5% longer | Nourishing, Spice Cloud |
| Fighting Cook 4 | small | Your Cook abilities hit 5% harder | Fighting Cook 3 |
| Fighting Cook 5 | small | Your Cook abilities hit 5% harder | Spice Cloud |

The numbers after the names of small talents only tell them apart on this page: in game, small talents of one kind have the same name.

### Combat abilities

Taking an ability talent puts its ability in the **Profession** tab of the abilities screen, and you place it on your bar yourself. It costs nothing from your bag. Its small "Fighting Cook" talents make the Cook's abilities hit harder. Damage is on the base mod's scale, as in the ability screen.

| Ability | What it does | Needs | Cooldown | Damage | Range |
|---|---|---|---|---|---|
| **Flambe** | Throw a jet of flame before you. Every enemy in front of you within 4 blocks is burnt and set alight for 3 seconds | — | 10 s | 30 | 4 blocks |
| **Spice Cloud** | Throw a pouch of spice. It bursts where it lands. Every enemy within 3 blocks is hurt and blinded and slowed for 3 seconds and loses you. A player or a boss half as long | — | 12 s | 20 | 3 blocks |
| **Crew Meal** | Hand a quick meal round. You and your crewmates and your animals within 6 blocks get 8 health back | — | 30 s | — | 6 blocks |

#### Their moves

Since 0.6.0 each technique has a gesture of its own, seen by the other players and in first person. Here at a man's size, from the side:

| Technique | Its move |
|---|---|
| **Flambe** | ![Flambe, seen from the side](../moves/flambe.gif){ width="360" loading="lazy" } |
| **Spice Cloud** | ![Spice Cloud, seen from the side](../moves/spice_cloud.gif){ width="360" loading="lazy" } |
| **Crew Meal** | ![Crew Meal, seen from the side](../moves/crew_meal.gif){ width="360" loading="lazy" } |

### If you had the trade before 0.5.0

The perks by level are gone. The first time you play 0.5.0, your points are put for you on the talents that took their place, level by level, as long as you have points:

| Level | Points first put on |
|---|---|
| 10 | Fine palate 1, Good Taste |
| 25 | Fine palate 2, Chef's Touch |
| 40 | Slow fire 3, Master Chef |

## The recipes

Every Kitchen recipe, with the Cook level that unlocks it and the XP it pays:

| Makes | Level | XP | Ingredients |
|---|---|---|---|
| ![](../icons/broiled_killifish.png){ .item-icon }Broiled Killifish | 1 | 12 | ![](../icons/forkedtail_killifish.png){ .item-icon }Forked-Tail Killifish, Bamboo or Stick, ![](../icons/crystallised_salt.png){ .item-icon }Crystallised Salt |
| ![](../icons/hardtack_ration.png){ .item-icon }Hardtack Ration | 1 | 12 | 2 × ![](../icons/flour.png){ .item-icon }Flour, ![](../icons/crystallised_salt.png){ .item-icon }Crystallised Salt |
| ![](../icons/angel_omelette.png){ .item-icon }Angel Omelette | 3 | 16 | 2 × ![](../icons/mystery_egg.png){ .item-icon }Mystery Egg, 2 × ![](../icons/red_fruit.png){ .item-icon }Red Fruit |
| ![](../icons/rice_cracker.png){ .item-icon }Rice Cracker | 6 | 22 | 2 × ![](../icons/ancient_rice.png){ .item-icon }Ancient Rice, ![](../icons/brown_fruit.png){ .item-icon }Brown Fruit |
| ![](../icons/wild_grass_pasta.png){ .item-icon }Wild Grass Pasta | 8 | 26 | 2 × any small flowers, 3 × ![](../icons/bitter_grass.png){ .item-icon }Bitter Grass |
| ![](../icons/special_drink.png){ .item-icon }Special Drink | 10 | 30 | 2 × ![](../icons/coconut.png){ .item-icon }Coconut, ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap, 3 × ![](../icons/blue_fruit.png){ .item-icon }Blue Fruit |
| ![](../icons/seagull_bone_soup.png){ .item-icon }Seagull Bone Soup | 12 | 34 | ![](../icons/seagull.png){ .item-icon }Seagull, ![](../icons/bone_fish.png){ .item-icon }Bone Fish, ![](../icons/striped_clam.png){ .item-icon }Striped Clam |
| ![](../icons/mock_cherry_pie.png){ .item-icon }Mock Cherry Pie | 15 | 40 | 3 × ![](../icons/red_fruit.png){ .item-icon }Red Fruit, ![](../icons/flour.png){ .item-icon }Flour, 2 × ![](../icons/mystery_egg.png){ .item-icon }Mystery Egg |
| ![](../icons/special_pirate_soda.png){ .item-icon }Special Pirate Soda | 15 | 40 | ![](../icons/brown_fruit.png){ .item-icon }Brown Fruit, 2 × ![](../icons/blue_fruit.png){ .item-icon }Blue Fruit, 3 × ![](../icons/coconut.png){ .item-icon }Coconut |
| ![](../icons/fried_scorpion.png){ .item-icon }Fried Scorpion | 16 | 42 | 2 × ![](../icons/clawed_scorpion.png){ .item-icon }Clawed Scorpion, ![](../icons/antidote_powder.png){ .item-icon }Antidote Powder |
| ![](../icons/simmered_ecrevisse.png){ .item-icon }Simmered Ecrevisse | 18 | 46 | 3 × ![](../icons/fist_crayfish.png){ .item-icon }Fist Crayfish, 3 × ![](../icons/bitter_grass.png){ .item-icon }Bitter Grass |
| ![](../icons/sandwich.png){ .item-icon }Sandwich | 20 | 50 | 2 × ![](../icons/flour.png){ .item-icon }Flour, 3 × ![](../icons/mystery_egg.png){ .item-icon }Mystery Egg, ![](../icons/hardtack_ration.png){ .item-icon }Hardtack Ration |
| ![](../icons/cotton_candy.png){ .item-icon }Cotton Candy | 22 | 54 | ![](../icons/sweet_sap.png){ .item-icon }Sweet Sap, ![](../icons/sleep_honey.png){ .item-icon }Sleep Honey, 3 × ![](../icons/nectar.png){ .item-icon }Nectar, Bamboo |
| ![](../icons/cactus_steak.png){ .item-icon }Cactus Steak | 25 | 60 | 3 × ![](../icons/cactus_pulp.png){ .item-icon }Cactus Pulp, ![](../icons/cactus_flower.png){ .item-icon }Cactus Flower, ![](../icons/red_fruit.png){ .item-icon }Red Fruit |
| ![](../icons/horrific_pear_tart.png){ .item-icon }Horrific Pear Tart | 25 | 60 | 3 × ![](../icons/horrific_pear.png){ .item-icon }Horrific Pear, ![](../icons/flour.png){ .item-icon }Flour, 3 × ![](../icons/nectar.png){ .item-icon }Nectar |
| ![](../icons/fruit_macadonia.png){ .item-icon }Fruit Macadonia | 30 | 70 | ![](../icons/golden_fruit.png){ .item-icon }Golden Fruit, ![](../icons/blue_fruit.png){ .item-icon }Blue Fruit, ![](../icons/red_fruit.png){ .item-icon }Red Fruit, ![](../icons/brown_fruit.png){ .item-icon }Brown Fruit |
| ![](../icons/shark_sushi.png){ .item-icon }Shark Sushi | 32 | 74 | ![](../icons/shark.png){ .item-icon }Shark, 2 × ![](../icons/ancient_rice.png){ .item-icon }Ancient Rice |
| ![](../icons/large_mushroom_salad.png){ .item-icon }Large Mushroom Salad | 35 | 80 | 5 × ![](../icons/mystery_mushroom.png){ .item-icon }Mystery Mushroom, ![](../icons/golden_matsutake.png){ .item-icon }Golden Matsutake, 3 × ![](../icons/horrific_pear.png){ .item-icon }Horrific Pear |
| ![](../icons/spicy_miso_sharks_fin.png){ .item-icon }Spicy Miso Shark's Fin | 36 | 82 | ![](../icons/shark.png){ .item-icon }Shark, 3 × ![](../icons/golden_fruit.png){ .item-icon }Golden Fruit |
| ![](../icons/stamina_stew.png){ .item-icon }Stamina Stew | 38 | 86 | ![](../icons/salamandrake.png){ .item-icon }Salamandrake, 3 × ![](../icons/wilted_carrot.png){ .item-icon }Wilted Carrot, 3 × ![](../icons/mystery_mushroom.png){ .item-icon }Mystery Mushroom |
| ![](../icons/sashimi_assortment.png){ .item-icon }Sashimi Assortment | 40 | 90 | 2 × ![](../icons/missile_manta_ray.png){ .item-icon }Missile Manta Ray, 2 × ![](../icons/ice_sunfish.png){ .item-icon }Ice Sunfish, ![](../icons/caltrop_starfish.png){ .item-icon }Caltrop Starfish, ![](../icons/bone_fish.png){ .item-icon }Bone Fish |
| ![](../icons/sky_fish_sautee.png){ .item-icon }Sky Fish Sautee | 40 | 90 | ![](../icons/sky_fish.png){ .item-icon }Sky Fish, 4 × ![](../icons/cactus_pulp.png){ .item-icon }Cactus Pulp |
| ![](../icons/lovers_lunch.png){ .item-icon }Lover's Lunch | 44 | 98 | ![](../icons/lovely_angel.png){ .item-icon }Lovely Angel, ![](../icons/golden_fruit.png){ .item-icon }Golden Fruit, 2 × ![](../icons/golden_egg.png){ .item-icon }Golden Egg, 3 × ![](../icons/golden_matsutake.png){ .item-icon }Golden Matsutake |
| ![](../icons/delicacy_assortment.png){ .item-icon }Delicacy Assortment | 45 | 100 | 3 × ![](../icons/sea_king_scale.png){ .item-icon }Sea King Scale, ![](../icons/great_terigius.png){ .item-icon }Great Terigius, ![](../icons/rock_lizard.png){ .item-icon }Rock Lizard, 3 × ![](../icons/cactus_flower.png){ .item-icon }Cactus Flower |
| ![](../icons/sky_island_lunch.png){ .item-icon }Sky Island Lunch | 46 | 102 | ![](../icons/giant_sky_fish.png){ .item-icon }Giant Sky Fish, 2 × ![](../icons/sky_fish.png){ .item-icon }Sky Fish, 2 × ![](../icons/golden_fruit.png){ .item-icon }Golden Fruit, 2 × ![](../icons/ancient_rice.png){ .item-icon }Ancient Rice |
| ![](../icons/meat_lovers_delight.png){ .item-icon }Meat-Lover's Delight | 47 | 104 | 2 × ![](../icons/sea_king_fin.png){ .item-icon }Sea King Fin, ![](../icons/seagull.png){ .item-icon }Seagull, 3 × ![](../icons/horrific_pear.png){ .item-icon }Horrific Pear, 2 × ![](../icons/golden_egg.png){ .item-icon }Golden Egg |
| ![](../icons/dinosaur_steak.png){ .item-icon }Dinosaur Steak | 48 | 106 | 2 × ![](../icons/great_terigius.png){ .item-icon }Great Terigius, 2 × ![](../icons/crystallised_salt.png){ .item-icon }Crystallised Salt |
| ![](../icons/roasted_meat_festival.png){ .item-icon }Roasted Meat Festival | 49 | 108 | 2 × ![](../icons/sea_king_head_crest.png){ .item-icon }Sea King Head Crest, ![](../icons/red_eyed_spotted_frog.png){ .item-icon }Red-Eyed Spotted Frog, ![](../icons/beat_alligator.png){ .item-icon }Beat Alligator, 3 × ![](../icons/golden_matsutake.png){ .item-icon }Golden Matsutake |
| ![](../icons/pirates_lunch.png){ .item-icon }Pirate's Lunch | 50 | 110 | ![](../icons/beat_alligator.png){ .item-icon }Beat Alligator, 2 × ![](../icons/rock_lizard.png){ .item-icon }Rock Lizard, 2 × ![](../icons/tempest_mouse.png){ .item-icon }Tempest Mouse, ![](../icons/ancient_rice.png){ .item-icon }Ancient Rice |

## Selling

The **Travelling Cook** buys every cooked dish and sells the basic ones (up to Cook level 15). A Fine dish fetches 25 % more, a Superb one 50 % more. See [Merchants and contracts](../merchants-and-contracts.md).

The floating restaurant's **head waiter** buys your dishes for a fifth more than the Travelling Cook does.

## The cooking contest

Every nine to thirteen days a restaurant ship drops anchor near a player for a day, and its head chef holds a **cooking contest**. See [Events at sea](../events-at-sea.md#the-floating-restaurant) for the restaurant itself.

- Each visit the chef cooks a dish of his own, named in the news: **its recipe's level is the score to beat**.
- Right-click him with your best dish in hand. A dish scores **its recipe's level**, **five more if it is Fine**, **ten more if it is Superb**.
- Reach the chef's score and you take the **gold**; within ten of it the **silver**, within twenty the **bronze**.
- The chef keeps the dish and pays at once: 2.5, 2 or 1.5 times its price in Belly, Cook XP, and four, two or one rare ingredients. A dish that takes no medal is simply paid for.
- One dish each visit, and only a Cook may enter, with a dish of a level they could cook themselves.

Taking the gold earns the title **Golden Ladle**.

## Advancements

The **Cook** tab ("Cook the islands' dishes at the Kitchen") holds:

- **Galley** (build a Kitchen) and **Apprentice Cook** (reach Cook level 5);
- one advancement per notable dish: Broiled Killifish, Angel Omelette, Seagull Bone Soup, Bottoms Up (Special Drink or Special Pirate Soda), Candy Floss (Cotton Candy), Crunch (Fried Scorpion), Horrifically Good (Horrific Pear Tart), Made with Love (Lover's Lunch), Sashimi Boat and Stamina to Spare (Stamina Stew);
- **Superb!**, for cooking a dish of Superb quality;
- three challenges: **The Captain's Table** (cook a Pirate's Lunch), **Gourmet** (eat each of the 26 dishes whose tooltips show the Cook's lines) and **The Sea King's Table** (cook the Delicacy Assortment, the Meat-Lover's Delight and the Roasted Meat Festival).
