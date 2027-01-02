---
tags:
  - npc
  - npcs
  - pirates
  - marines
  - crew
  - teacher
  - instructor
  - fishman karate master
---

# NPCs

Race Race no Mi's races are not only the players': the base mod's NPCs are born of them, fight with their techniques, and two teachers walk the world. This page gathers every NPC side of the mod. The chances, the data pack files and the setting that scales them are on the [Configuration](configuration.md#npcs) page.

| | |
|---|---|
| **NPCs born of a race** | the base mod's grunts, brutes, snipers, captains and notorious pirates, by faction |
| **Crews of one race** | 11 % of the pirates' groups: fishmen, minks, Tontatta, Elbaf giants, Kuja |
| **Their techniques** | every race technique with an NPC use, their passives, Fish-Man Karate for the fishmen, merfolk and Wotan |
| **Teachers** | the Rokushiki Instructor (Marine bases), the Fishman Karate Master (beaches, Cruise's villages) |
| **Other mods' NPCs** | Sky Island's people, Impel Down's prisoners: [Other mods](other-mods.md) |

## NPCs born of a race { #born }

- **Who**: the base mod's generic fighters, grunts, brutes, snipers, captains and notorious pirates, of any faction. Never a boss nor a named character, who has his own race.
- **When**: once, the first time the NPC appears in the world. The NPCs of a world made before Race Race no Mi was added stay as they were, and an NPC that drew once (whatever came out) never draws again.
- **How often**: each race at its own chance by faction, from 14.91 % of the NPCs in all for most factions down to 0.41 % for bandits and bounty hunters, times the server's `npcRaceScale`: the full tables are on [Configuration](configuration.md#npcs). Pirates are the most varied: fishmen and Skypieans are common among them, Lunarians and ancient giants very rare, and only pirates are ever Kuja or Three-Eyes.
- **Room**: a body bigger than a man needs room where the NPC appears; where it would not fit, the NPC stays a man.
- **What it gets**: the race and sub-race, the race's size and look, its passives with their stats, and every technique of its race and sub-race that has an NPC use ([below](#techniques)). Its goals are given back each time it is loaded.
- **A Half Giant** draws its size on the creator's slider, as a player could pick it (size 2 to 3, by steps of 0.125), then a smaller one while its body would not fit where it stands.
- **The base mod's fishmen**: the base mod makes some of its pirate grunts, brutes and snipers fishmen. They keep that, unless their group is a crew of another race.
- **No fishman pirate skins** (*since 1.1.0, on Minecraft 1.21.1*): with Race Race no Mi installed, no NPC wears the base mod's three fishman pirate skins any more (light blue, khaki and teal). It gets one of the base mod's pirate skins, of a normal skin tone, instead. This happens each time an NPC joins the world: new ones, those already saved in a world, in a crew or in none. A base fishman stays a fishman (with no sub-race), and now looks like a man; Race Race no Mi's own fishmen, with their sub-races, are unchanged. On Minecraft 1.20.1 a base fishman keeps those skins as long as it stays a fishman.

<figure markdown="span">
  ![Pirate grunts of eight races](ingame/npc-row.webp){ loading=lazy }
  <figcaption>Pirate grunts born of a race: a fishman, a mink, a Skypiean, an Oni, a Lunarian, a Kuja, a Three-Eye and a Tontatta</figcaption>
</figure>

### Kuja women among the pirates { #kuja }

*Since 1.0.0.* The Kuja are women only among the NPCs: **0.25 % of all pirates**, never a man. AkumaLib makes 20 % of the pirates women, so a pirate woman is a Kuja one time in 80 (1.25 %). A Kuja NPC always wears her snake. More on the [Kuja](kuja.md) page.

### Crews of one race { #crews }

*Since 1.0.0.* Some groups are a crew of one race, every member drawing its own sub-race among the crew's: a fishman crew of Octopus, Whale Shark, Pufferfish and Hammerhead, a mink crew of Cat, Jaguar, Polar Bear and Bull.

| Pirate crew | Share of the pirates' groups |
|---|---|
| Fishmen | 6 % |
| Minks | 2 % |
| Tontatta | 1 % |
| Elbaf giants | 1 %, never in a structure |
| Kuja, all women | 1 % |

- **A group** is a whole structure (a pirate ship keeps its crew from one visit to the next, its spawners making the men again), or, out of a structure, the NPCs of one faction that appear within 24 blocks and 3 seconds of each other (the base mod's events, Cruise's raids...).
- The captain is a member like the others. The base mod's fishmen of the group take the crew's race, unless it is a fishman crew. A notorious pirate the world tracks (news, wanted posters) keeps its own draw.
- `npcRaceScale` scales the crews too; the data pack names them ([Configuration](configuration.md#crews)).

## What a race NPC fights with { #techniques }

*Since 1.0.0.* An NPC of a race uses **its race's techniques**, as a player of that race would, and holds its passives (their stats, their effects). Each technique has a rule for when the NPC uses it:

- **A blow or a hold**: when its target is within the technique's reach.
- **A shot, a throw, a line**: when its target is between two distances.
- **A blast round itself**: when enough foes are within its radius (one, two for Wide Sweep).
- **A leap**: on a target at a leap's distance.
- **A guard**: raised while its target is close.
- **A buff or a form**: raised for the fight, and put away at the latest after the time given.
- **A volley**: from any distance.

The distances below are for a body of size 1 (the Lunarians' at their own size): they grow with the NPC's body as the technique grows, plus half the NPC's width, so a giant starts its Stomp from farther than a Tontatta would. An NPC's side is spared by its blasts, as a player's, and it never uses a technique where abilities are forbidden. AkumaLib paces every NPC technique (a longer cooldown, a wind-up before the heavy ones, a gap between two techniques): see AkumaLib's [Devil Fruits on NPCs](../../akumalib/utilities/npc-fruits.md).

**Faction mates.** *Since 1.0.0.* For the techniques that help an ally (Sea Escort, Stealth Rescue), an NPC's allies are also the NPCs of its own faction that the factions do not call its enemies: a Marine captain's Marines. A player's allies are unchanged.

**Hard pressed.** Some techniques wait until the NPC is down to **half its health** or less: Coup de Boo's escape, Stealth Decoy, and the instructor's Tekkai Gō.

| Race | Technique: when an NPC uses it |
|---|---|
| [Sky People](sky-people.md) | Axe Slash: target 3 to 24 blocks · Impact: guard while the target is within 4 · Sky Leap: a leap on a target 9 to 13 blocks away · Breath Gale: target within 8, and against a shot flying at it · Dial Blend: shock with a foe within 4, fire at a target 4 to 20 · Mantra Mark: target 3 to 24 · Divine Stride: target within 12 · War Cry, Berserker: raised for the fight, 30 s at most |
| [Giants](giants.md), [Wotan](wotan.md) | Stomp: a foe within 4 · Giant's Grip: target within 3 · Boulder Throw: target 4 to 24 · Hakoku: target 3 to 20 · Elbaf Charge: target within 8 · Roar of Elbaf: a foe within 6 · Continent Puller: target within 12 |
| [Oni](oni.md) | Demon Leap: a leap · Demon Quake: a foe within 4 · Demon Sweep: a foe within 3 · Demon Skin, Drunken Moods: raised for the fight, 30 s at most · Guard Breaker: within 2.5 · Horn Toss: within 2 · Shock Fist: within 10 · Thunder Club: within 3 |
| [Tontatta](tontatta.md) | Ant Burden, Head Climb, Tonta Barrage, Tonta Uppercut, Tontatta Swing: within 3 · Tonta Whirl: within 4 · Weapon Snatch: within 6 · Underfoot Dash: within 8 · Tail Hammer: a leap. Not Tontatta Lance. |
| [Lunarians](lunarians.md) | Flame lit as soon as it sees its target, and kept lit; put out for a Flameless Rush (target within 8) when every flame technique cools down and the target is more than 6 blocks away, then lit again · Black Wings: only against a target in the air or 2.5 blocks or more above it, flying round it at its height while the wings last · Flame Blast: within 8 · Wing Gust: within 6 · Flaming Blow: within 3 · Flame Shroud: a foe within 4 |
| [Buccaneers](buccaneers.md) | Answering Fist: within 3 · Buccaneer Charge: the charge within 6, the palm within 3.5 · Crushing Hold: within 2.5 · Ground Breaker: a foe within 5 · Living Wall: guard while the target is within 4; on 1.21.1, since 1.2.0, it also covers the NPCs of its side behind it · Rock Hurl: target 3 to 24 |
| [Merfolk](merfolk.md) | Princely Fist: within 3 · Siren Song: a foe within 8 · Tail Sweep: the sweep with a foe within 3.5, the leap within 8 · Trident Assault: the throw at 4 to 20, the thrust within 6 · Ultramarine: target 3 to 14 · Undertow: within 8 · Sea Escort: in the water, with an ally within 6 blocks |
| [Minks](minks.md) | Electro: on while the target is within 30 blocks, 30 s at most · Sulong: [below](#sulong) · Eleclaw, Comet Rabbit: a leap · Mink Assault, Moon Raid, Moon Rabbit, Inu Odoshi, Aka Byobu: within 8 · Mo Golova: within 6 · Juken Karajishi: within 3.5 · Bear Hug: within 2.5 · Electrical Luna, Electrical Shower: a foe within 6 · Electrical Tempesta: a foe within 5 · Electro Roar: within 7 |
| [Modified Humans](modified-humans.md) | Germa Boots: within 10 · Cape Shield: against a shot flying at it, and a guard within 3 · Black Bug: within 8 · Sparking Red: Sparking Blast 3 to 20, Sparking Figure within 6, Sparking Flash a foe within 5, Sparking Valkyrie a volley · Dengeki Blue: Dengeki Kick within 10, Henry Needle 3 to 24, Henry Blazer within 10, Henry Cracker a foe within 5 · Winch Green: Winch Punch 3 to 16, Winch Arm (pull) 4 to 15, Winch Bomber within 3, Winch Danton within 4 · Stealth Black: Stealth raised for 30 s at most, Stealth Ambush within 12, Stealth Decoy once hard pressed, Stealth Rescue while hidden, on the nearest ally within 3 blocks · Poison Pink: Pink Hornet 3 to 20, Pink Rasen a foe within 4, Poison Mist a foe within 6, Poison Draw once a harmful effect is on it |
| [Cyborgs](cyborgs.md) | by the parts fitted: Franky Airbag guard within 3 · Cola Overdrive 20 s at most · Coup de Boo: once hard pressed, with a foe within 4 blocks, it charges 1 s, turns its back to the foe and lets go, the blast behind it blowing the foe back · Coup de Vent within 10 · Franky Southland Suplex, Franky Boxing, Franky Kentauros within 2.5 · Franky Destroy Ho 4 to 24 · Franky Cannon 5 to 28 · Franky Tank 15 s at most · Fresh Fire within 6, put out after 5 s · Hakugeki Ho, Franky Triangle Jacker 2 to 16 · Hoshi Shield guard within 4 · Master Nail within 8 · Franky Nipple Light a foe within 5 · Ouch Finger 3 to 24 · Franky Radical Beam 5 to 30 · Franky Rocket Launcher a volley · Franky Skywalk: a climb, with a target at least 3 blocks up and within 8 across, each jump leaving it a step, kept until Skywalk ends by itself · Strong Hammer, Super Strong Dexter, Ultimate Hammer within 3 · Strong Impact Right, Weapons Left 3 to 20 · Strong Right 3 to 16 · Tsuiseki Hodan 5 s at most |
| [Kuja](kuja.md) | Serpent Strike: within 4 · Serpent Bind: within 12 · Kuja Volley: 4 to 20, no bow needed. Not Serpent Call nor Snake Bow: the snake stays on her body. |
| [Longarm Tribe](longarm.md) | Reaching Fist: 2 to 7 · Long Grab, Arm Sling: 4 to 10 · Wide Sweep: two foes within 5 · Arm Vault: a leap |
| [Longleg Tribe](longleg.md) | Long Stride: 3 to 8 · Low Sweep: a foe within 5 · Great Leap: a leap · Falling Heel: in the air with 4 blocks or more of air below |
| [Snakeneck Tribe](snakeneck.md) | Long Headbutt: 2 to 6 · Neck Coil: within 3 · Neck Sway: guard within 3 · Neck Whip: a foe within 4.5 |
| [Three-Eye Tribe](three-eye.md) | Third Eye Glare: 3 to 16 · Foresight Counter: guard within 3 · Opening Strike: within 3. Not Third Eye Awakening. |

The cyborgs' tools (Body, Furnace, Storage, Workbench) and Heel Boost have no NPC use. Humans and fishmen have no race techniques of their own: a fishman fights with Fish-Man Karate.

### Fish-Man Karate { #fishman-karate }

*Since 1.0.0.* A fishman NPC of any sub-race, a merfolk NPC and a Wotan NPC fight with the base mod's Fish-Man Karate, which the base mod gives no NPC use. Two-Fish Engine, a swimming speed, is left out.

| Technique | When an NPC uses it |
|---|---|
| Kachiage Haisoku | target within 2.5 |
| Karakusagawara Seiken | target 2 to 12 |
| Mizu Osu | target within 6 |
| Mizu Shuryudan | a volley, from any distance |
| Mizu Taiho | target 4 to 24 |
| Pack of Sharks (Murasame) | target 2 to 16 |
| Samehada Shotei | guard while the target is within 3 |
| Shark on Tooth | target within 10 |
| Uchimizu | target 2 to 24 |
| Yarinami | target 3 to 24 |

The six techniques Race Race no Mi adds to the art (Senmaigawara Seiken, Samegawara Seiken, Kairyu Ipponzeoi, Uzushio Ipponzeoi, Yabusame, Buraikan) are fought with only by the [Fishman Karate Master](#teachers). The art, its master and its techniques: [Fish-Man Karate](fishman-karate.md).

### Sulong { #sulong }

A mink NPC takes its Sulong as a player does: under a full moon it can see, and only where its body has room to grow by 15 %. It puts it away when its target is gone or more than 30 blocks away, or after 60 seconds, and is tired afterwards.

*Since 1.0.0.* **Below 4000 Doriki**, an NPC's Sulong is poorly controlled, as a player's: it does not put it away, the Sulong runs to its own end (the moon lost, or 4 min 10 s at most), and the tiredness after it lasts twice as long. More on the [Minks](minks.md) page.

### Cyborg NPCs { #cyborgs }

The base mod's cyborg NPCs wear random parts by their strength, drawn once when they appear: a grunt 1 or 2 parts, a captain 3, a notorious pirate 4, mostly iron, some diamond and a few netherite for the strongest. They use the parts' techniques in the table above. Details on the [Cyborgs](cyborgs.md) page. An NPC never holds the Green Blood Heart's second fruit.

### Modified humans and the Raid Suit { #raid-suit }

A modified human NPC (Impel Down's prisoners, for one) wears a **Raid Suit** of its own, one of the five drawn at random and kept: Sparking Red, Dengeki Blue, Winch Green, Stealth Black or Poison Pink, with that suit's techniques. *Since 1.0.0* the suit is drawn **over its clothes**: the top, the trousers and the boots it wears are not drawn, so the suit shows (a captain's coat, an Impel Down uniform); its hat stays. Players keep their armour drawn over the suit.

## Teachers { #teachers }

*Since 1.0.0.* Two arts are taught: the **Rokushiki** (to everyone, nobody is born to it) and **Fish-Man Karate** (to anyone not born to it). Each has an NPC teacher who visits players where he belongs. Every 30 seconds, for each player standing where the teacher belongs, there is a chance that one arrives: placed on the ground 12 to 24 blocks from the player, never in the water, and only if none of his kind is already near. He stays while players are around, and is let go when they leave.

| | Rokushiki Instructor | Fishman Karate Master |
|---|---|---|
| **Who** | a Marine, in one of the base mod's Marine skins | a fishman in a white gi, a civilian |
| **Where** | inside the base mod's Marine bases, small and large | on a beach, or in one of [Cruise Cruise no Mi](../cruise/index.md)'s villages |
| **Chance every 30 s** | 35 %, if no instructor within 64 blocks | 20 %, if no master within 96 blocks |
| **Strength** | 4000 Doriki, 200 health, 12 armor, 10 toughness, 6 attack damage | the same |
| **To begin his trial** | 1,000 Doriki at least, and [5,000 belly by default](configuration.md#masters-fee), paid once (none when a player teaches) | the same |
| **The trial** | The Rokushiki Initiation: bring down 20 enemies bare-handed, 5 of them while running | Fish-Man Karate Initiation: land 30 unarmed blows, 10 of them standing in water |
| **What he opens** | the art's mark: all eight Rokushiki and the three variants in the abilities tree, each at its own price | the art's mark: the basic techniques, then Senmaigawara and Samegawara Seiken |
| **The art's page** | [Rokushiki](rokushiki.md) | [Fish-Man Karate](fishman-karate.md) |

- **Spawn eggs** (*since 1.1.1*): in creative mode, each teacher has an egg, in the Race Race no Mi tab and in the game's Spawn Eggs tab. A teacher set down by his egg stays for good, handy for a dojo or a server's spawn.
- Talk to him as to the base mod's trainers: he offers his art's trial to a player who may begin it, and takes it back once done. Any teacher of the art takes back a trial under way. A player who knows an art may teach it too, with no belly.
- **Struck, he fights back with his art.** The instructor: Soru (a dash), Shigan and Rokuogan within 2.5 blocks, Tekkai and Kami-E as guards within 3, Tekkai Gō once hard pressed, Rankyaku at 3 to 16 blocks, Rankyaku Ran at 3 to 20, Shigan Ōren within 3; never Geppo nor Kamisori, steps in the air. The master: the ten Fish-Man Karate techniques [above](#fishman-karate), and the six Race Race no Mi adds (Senmaigawara, Samegawara, Kairyu and Uzushio within 3 blocks, Yabusame at 4 to 14, Buraikan at 4 to 24), the born's own included.

<figure markdown="span">
  ![The Rokushiki Instructor and the Fishman Karate Master](ingame/npc-teachers.webp){ loading=lazy }
  <figcaption>The Rokushiki Instructor (left) and the Fishman Karate Master</figcaption>
</figure>

## Other mods' NPCs { #other-mods }

- **Sky Island**: its Skypieans, Birkans, Shandias, Enel and his priests and soldiers are of Race Race no Mi's sky people, with their passives and their techniques. They draw their own wings: Race Race no Mi adds none on them.
- **Impel Down**: its prisoners are of every race, deeper levels holding the rarer ones; the Kuja are women only there too.

Both, with their figures: [Other mods](other-mods.md).

## Challenge NPCs { #challenges }

The base mod's three challenge fishmen keep the race and sub-race it gives them: **Arlong** is a [Saw-shark](fishmen.md), **Kuroobi** a Ray and **Chew** a Garfish. Each carries [Fishman Body](fishmen.md#fishman-body) and his sub-race's passive, and fights with the base mod's techniques of [Fish-Man Karate](fishman-karate.md#npcs).

- **Their own colours.** Since 1.0.0 Race Race no Mi puts no fishman skin colour on them: their textures already carry their own (Arlong lavender, Kuroobi grey-white, Chew pale cyan). It draws no fins nor gills on them either. They are in the entity tag `racenomi:race_drawn` ([Configuration](configuration.md)).
- **Arlong's kick.** In his water phase, Arlong kicks down the body his Shark on Tooth has just bitten, as in the base mod.
