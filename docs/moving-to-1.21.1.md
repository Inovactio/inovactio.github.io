---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - 1.21.1
  - 1.21
  - neoforge
  - port
  - version
  - versions
  - requirements
  - beta
---

# Moving to 1.21.1

Seven of the mods now have a version for **Minecraft 1.21.1** with **NeoForge**, beside their version for Minecraft 1.20.1 with Forge, and [Rework Rework no Mi](mods/rework-rework-no-mi/index.md) is on 1.21.1 only. Every 1.21.1 file is a release except those of InoFruits and Awaken Path, which are still **betas**: please report what goes wrong.

**1.20.1 is not left behind.** It is still maintained (bug fixes). Play the line you like: a mod that is on both has the same content, with the differences listed below. Only 1.21.1 has Rework Rework no Mi and what [AkumaLib 7.2.0 to 7.5.0](#akumalib) added. Missing Missing no Mi 9.2.0 and 10.0.0, Race Race no Mi 1.1.0 and 1.1.1, Sky Island 1.1.1 and Impel Down 1.0.0 are on 1.21.1 only too: what they add is not on 1.20.1. Sky Island 1.1.2 is on both.

This page is for:

- **players**, to pick the right files and know what plays differently on 1.21.1;
- **server owners and modpack authors**, to put the right versions together;
- **datapack authors**, whose files move on 1.21.1 ([Datapacks](#datapacks));
- **addon developers** building on AkumaLib ([Addon developers](#addon-developers)).

## The files { #files }

AkumaLib, Missing Missing no Mi, Race Race no Mi, Sky Island and Impel Down have their own version numbers on 1.21.1: AkumaLib 7.5.1, Missing Missing no Mi 10.1.0, Race Race no Mi 1.2.0 and Impel Down 1.0.0 are published for 1.21.1 only, while 1.20.1 is on 7.1.1, 9.1.2, 1.0.0 and 0.2.0. Sky Island is 1.1.2 on both, with a file for each. InoFruits and Awaken Path keep the number of the 1.20.1 version they were ported from: InoFruits 4.0.1 for 1.21.1 is the 4.0.1 of 1.20.1. The **file name** tells the two apart: the 1.21.1 jar has `1.21.1` before the version. Both files are on the same CurseForge page of each mod: take the one for your Minecraft version.

| Mod | 1.20.1 (Forge) | 1.21.1 (NeoForge) |
|---|---|---|
| [AkumaLib](akumalib/index.md) | 7.1.1: `akumalib-7.1.1.jar` | 7.5.1: `akumalib-1.21.1-7.5.1.jar` (a release) |
| [Missing Missing no Mi](mods/missing-missing-no-mi/index.md) | 9.1.2: `inomissing-9.1.2.jar` | 10.1.0: `inomissing-1.21.1-10.1.0.jar` (a release, 1.21.1 only) |
| [Race Race no Mi](mods/race-race-no-mi/index.md) | 1.0.0: `racenomi-1.0.0.jar` | 1.2.0: `racenomi-1.21.1-1.2.0.jar` (a release, 1.21.1 only) |
| [Sky Island](mods/sky-island/index.md) | 1.1.2: `inosky-1.1.2.jar` | 1.1.2: `inosky-1.21.1-1.1.2.jar` (a release, no longer a beta; 1.1.1 is on 1.21.1 only) |
| [Impel Down](mods/impel-down/index.md) | 0.2.0: `inoimpel-0.2.0.jar` | 1.0.0: `inoimpel-1.21.1-1.0.0.jar` (a release, 1.21.1 only) |
| [InoFruits](mods/inofruits/index.md) | 4.0.1: `inofruits-4.0.1.jar` | 4.0.1: `inofruits-1.21.1-4.0.1.jar` (a beta) |
| [Awaken Path](mods/awaken-path/index.md) | 2.4.0: `mineminenomiawakenpath-2.4.0.jar` | 2.4.0: `mineminenomiawakenpath-1.21.1-2.4.0.jar` (a beta) |
| [Rework Rework no Mi](mods/rework-rework-no-mi/index.md) | **not on 1.20.1** | 3.0.0: `inorework-1.21.1-3.0.0.jar` (a release) |
| [Awaken Awaken no Mi](mods/awaken-awaken-no-mi/index.md) | 4.0.1 | **not on 1.21.1** |
| [Cruise Cruise no Mi](mods/cruise/index.md) | 0.9.0 | **not on 1.21.1 yet** |

Never mix the lines: a 1.21.1 addon needs the 1.21.1 AkumaLib and the 1.21.1 Mine Mine no Mi, and a 1.20.1 file does not load on 1.21.1, nor the other way round.

## Requirements { #requirements }

| | 1.20.1 | 1.21.1 |
|---|---|---|
| Minecraft | 1.20.1 | 1.21.1 |
| Mod loader | Forge **47.4.2** or newer | NeoForge **21.1.208** or newer |
| Java | 17, as Minecraft 1.20.1 | **21** |
| [Mine Mine no Mi](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod) | **0.11.6** (`1.20.1-0.11.6`) | **0.11.1** or newer of its 1.21.1 line (`1.21.1-0.11.1`; AkumaLib 7.3.0 and later need it) |
| AkumaLib | see each mod below | **7.5.0 for 1.21.1**, which needs Mine Mine no Mi 1.21.1-0.11.1: Missing 10.1.0, Rework 3.0.0 and Race 1.2.0 need it, and the other 1.21.1 addons run on it (the oldest version each one accepts: below) |

Do not compare the two numbers: each line of Mine Mine no Mi has its own. 0.11.1 is a version of its 1.21.1 line, 0.11.6 one of its 1.20.1 line.

What each mod needs:

| Mod | On 1.20.1 | On 1.21.1 |
|---|---|---|
| AkumaLib (7.1.1 on 1.20.1, 7.5.1 on 1.21.1) | Mine Mine no Mi 0.11.6 or newer; JEI, EMI and Curios optional | Mine Mine no Mi 1.21.1-0.11.1 or newer; JEI, EMI and Curios optional |
| Missing Missing no Mi (9.1.2 on 1.20.1, 10.1.0 on 1.21.1) | AkumaLib 7.1.0 or newer; Curios optional (5.2.0 or newer) | AkumaLib **7.5.0 for 1.21.1** or newer, the same AkumaLib on the server and on every client; Mine Mine no Mi 1.21.1-0.11.1 or newer (it does not start with 1.21.1-0.11.0); Curios optional |
| Race Race no Mi (1.0.0 on 1.20.1, 1.2.0 on 1.21.1) | AkumaLib 7.1.0 or newer; Sky Island, Impel Down, Cruise and Missing optional | Mine Mine no Mi 1.21.1-0.11.1 or newer (1.2.0 does not start with 0.11.0) and AkumaLib **7.5.0 for 1.21.1** or newer; Sky Island 1.1.2, Impel Down 1.0.0 and Missing Missing no Mi 10.1.0 optional (their 1.21.1 files); Cruise is not on 1.21.1 |
| Sky Island 1.1.2, on both | AkumaLib 7.1.0 or newer (7.1.1 is recommended); Race Race no Mi optional; Valkyrien Skies 2 optional | Mine Mine no Mi **1.21.1-0.11.1** or newer (1.1.2 does not start with 0.11.0) and AkumaLib **7.3.0 for 1.21.1** or newer, on the server and on every client; Race Race no Mi 1.1.0 for 1.21.1 optional; Impel Down 1.0.0 for 1.21.1 optional; no Valkyrien Skies |
| Impel Down (0.2.0 on 1.20.1, 1.0.0 on 1.21.1) | AkumaLib 7.1.0 or newer; Race Race no Mi optional | AkumaLib 7.3.0 for 1.21.1 or newer and Mine Mine no Mi 1.21.1-0.11.1 or newer; Race Race no Mi 1.1.0 for 1.21.1 and Lootr optional |
| InoFruits 4.0.1 | AkumaLib 6.1.0 or newer | AkumaLib 7.1.0 for 1.21.1 or newer |
| Awaken Path 2.4.0 | AkumaLib 6.0.0 or newer; Awaken Awaken no Mi optional | AkumaLib 7.1.0 for 1.21.1 or newer |
| Rework Rework no Mi 3.0.0 | not on 1.20.1 | Mine Mine no Mi 1.21.1-0.11.1 or newer and AkumaLib **7.5.0 for 1.21.1** or newer |
| Awaken Awaken no Mi 4.0.1 | AkumaLib 6.9.0 or newer | not on 1.21.1 |
| Cruise Cruise no Mi 0.9.0 | AkumaLib 6.7.0 or newer; Valkyrien Skies 2 optional | not on 1.21.1 yet |

Every mod goes on the client **and** on the server, on both lines. Missing Missing no Mi and Rework Rework no Mi need `allow-flight=true` in a server's `server.properties`.

!!! warning "Update every addon together"
    On 1.21.1, take Mine Mine no Mi **1.21.1-0.11.1** and AkumaLib **7.5.1 for 1.21.1**, and the 1.21.1 file of each addon. Rework Rework no Mi 3.0.0, Missing Missing no Mi 10.1.0 and Race Race no Mi 1.2.0 need them: they do not start with an older AkumaLib, nor with Mine Mine no Mi 0.11.0. Sky Island 1.1.2, Impel Down 1.0.0, InoFruits 4.0.1 and Awaken Path 2.4.0 run on them as they are. AkumaLib 7.2.0 and earlier do not load with Mine Mine no Mi 0.11.1: move Mine Mine no Mi, AkumaLib and the addons together, on the server and on every client.

    **The server and every player need the same AkumaLib.** 7.1.0 and 7.2.0 do not connect to each other: a 7.1.0 game cannot join a 7.2.0 server, nor the other way round. 7.2.0 and 7.3.0 share protocol 28, but 7.3.0 adds blocks and creatures. 7.4.0 is on protocol 31 and 7.5.0 on protocol 41: a game on another number cannot join. Update the server and every player together.

## What is not on 1.21.1 { #not-ported }

- **Awaken Awaken no Mi** is not ported to 1.21.1: play it on 1.20.1. Awaken Path is ported. On 1.21.1, new awakenings come with [Rework Rework no Mi](mods/rework-rework-no-mi/index.md#awakenings), fruit by fruit: each fruit it remakes has its own.
- **Cruise Cruise no Mi** is on 1.20.1 only for now: it is not ported yet.
- **Valkyrien Skies** has no 1.21.1 version yet, so nothing of ours works with it on 1.21.1: Sky Island's ships do not rise to Skypiea, and Cruise (1.20.1 only anyway) is the other mod that used it.
- **Infusion no Mi** is not on 1.21.1, and Missing Missing no Mi's support for it is gone on that line: the Nomi Nomi no Mi's infusion is the only one there.
- **Hasshoken and Ryusoken**: the base mod's unfinished Hasshoken and sword-style techniques are gone from Mine Mine no Mi's 1.21.1 version, and with them AkumaLib's fixes for them.

## Start a new world { #new-world }

**A 1.20.1 world is not converted.** The 1.21.1 line starts on new worlds: do not open a 1.20.1 world, or a 1.20.1 server's world, with the 1.21.1 mods. Keep a 1.20.1 world on 1.20.1.

## What plays differently { #differences }

InoFruits and Awaken Path have the same content on 1.21.1 as their 1.20.1 versions. AkumaLib 7.2.0 to 7.4.0, Missing Missing no Mi 9.2.0 and 10.0.0, Race Race no Mi 1.1.0 and 1.1.1, Sky Island 1.1.1 and 1.1.2 and Impel Down 1.0.0 are on 1.21.1 only: what each adds is in its section below and in its changelog. What follows is everything else that differs. Most of it comes from Minecraft 1.21 itself or from Mine Mine no Mi's 1.21.1 version.

### In every mod { #all-mods }

These come with Minecraft 1.21 and Mine Mine no Mi's 1.21.1 version, through AkumaLib, so they touch every addon:

- **Armour counts twice, as in 1.21.** The game's own armour lowers a blow first, then the base mod takes off its own protection. A body with 10 armour points takes about **20 % less** than on 1.20.1. This is the 1.21 calculation, kept as it is.
- **Knockback follows 1.21.** A blow pushes its target away from **what hit it**: a projectile pushes along its flight, a summon that strikes from behind pushes towards its master. On 1.20.1 the push always went away from the attacker.
- **Changing form keeps your share of health.** Entering a form, leaving it, going straight from one form to another, with or without a size change: at 75 % health you stay at 75 %. Leaving a kept form and joining a world in a grown form give your share back too.
- **A rider's seat grows with the rider.** A giant sitting on a mount sits lower, by the length of his seated body.
- **The base mod's land structures keep off the water.** Bandit camps, forts and houses, marine bases and watch towers, the trainers' buildings and the tavern no longer stand on a lake or half in the sea: they move up to 32 blocks to firm ground. `/locate` and maps point where they really stand.
- **No Valkyrien Skies**, and **no Hasshoken or sword-style techniques** in the base mod (see [above](#not-ported)).

### AkumaLib 7.2.0 to 7.5.0 { #akumalib }

All of [In every mod](#all-mods), and the [base mod fixes](#base-mod-fixes) below. JEI, EMI and Curios stay optional.

Versions 7.2.0 to 7.5.0 are on 1.21.1 only. What 7.2.0 adds there: the fruits an addon remakes take the place of the originals, art teachers come with the base mod's trainers, a rare master NPC knows Rokuogan, and an NPC whose Zoan fruit is awakened takes its awakened forms. All of it: [changelog](akumalib/changelog.md#v7-2-0-1-21-1).

What 7.3.0 adds: six wild beasts with their spawn eggs (the Sphinx, the Basilisk, the Manticore, the venomous spider, the puzzle scorpion and the white wolf), blade trees, a darkness land and a smoke land with their thick fog, and a long-bodied race (Longleg, Longarm, Snakeneck, Buccaneer) that keeps its body under a hybrid that is a man with additions. It needs Mine Mine no Mi 1.21.1-0.11.1, and AkumaLib 7.2.0 and earlier do not load with 0.11.1. All of it: [changelog](akumalib/changelog.md#v7-3-0-1-21-1).

What 7.4.0 adds: a Logia's body opens where a blow goes through it and an arrow flies on, the view rises behind the biggest beasts, big NPCs walk up to their target, and rushes and dives hit what they go through on a slow connection too. All of it: [changelog](akumalib/changelog.md#v7-4-0-1-21-1).

What 7.5.0 adds: a new smoke for awakened Zoans, allies that attack whoever your abilities wound, NPCs of one side that protect each other, and a world that no longer stays stuck on "Saving worlds". All of it: [changelog](akumalib/changelog.md#v7-5-0-1-21-1).

### Missing Missing no Mi { #missing }

On 1.21.1, Missing Missing no Mi 9.1.0 was a beta; 9.2.0 is the first stable version there, and 10.1.0 the latest; 9.2.0 and later are for 1.21.1 only (1.20.1 is at 9.1.2). What 10.1.0 adds, the awakenings of Atsu Atsu and Hoya Hoya first of all: [changelog](mods/missing-missing-no-mi/changelog.md#v10-1-0-1-21-1). What 10.0.0 added, the fruits of the Five Elders first of all: [changelog](mods/missing-missing-no-mi/changelog.md#v10-0-0-1-21-1). What 9.2.0 added: [changelog](mods/missing-missing-no-mi/changelog.md#v9-2-0-1-21-1). What plays differently from 1.20.1:


- **Damage follows the base mod's 1.21 calculation.** The base mod now deals a blow in its own way, and some figures move a little:
    - **Armour counts twice**: the game's own armour lowers a blow first, then the base mod takes off its own protection. A body with 10 armour points takes about 20 % less than on 1.20.1.
    - **A fruit's multiplier applies to the blow before the base mod's bonuses**, which are added after it (your punch damage, a technique's weapon, Haki). A Spinosaurus blow lands 22.5 where it landed 25.
    - **A guard that stops a whole blow lets 0.1 through** (Goru, Big Father, Kagamiyama's ice).
    - **Missing's own damage reductions come before the base mod's shells and guards**, which see the reduced blow. Kuri's Cream Shell keeps its 1.20.1 share.
    - **Jake relays the health really lost** on a killing blow, not the whole blow, so he relays a little less then.
- **Knockback follows 1.21.** A blow pushes its target away from what hit it: a projectile pushes along its flight, a summon that strikes from behind pushes towards its master. This touches the summons (Phantom Pack, Soot Crow, Soul Homies, King Tree and Land Homies) and the projectiles of many fruits. A straight shot pushes almost as on 1.20.1; a curved or homing one may push another way. **Cubooster** (Kyubu) keeps pushing away from its user, so its cubes stay on their line.
- **A rider's seat grows with the rider.** On Guru's creatures, Nori's mounts, Jake's jacket, Kyubu's platform and the Soul Homies, a giant rider sits lower, by the length of his seated body. On 1.20.1 the seat only changed below size 1.
- **Changing form keeps your share of health.** Entering a form, leaving it, or going straight from one to another: at 75 % health you stay at 75 %.
- **Doron's outfits keep their 1.20.1 armour.**
- **No Infusion no Mi.** That addon is not on 1.21.1, so the Nomi Nomi's infusion is the only one there. For datapack authors, the infusion bonuses are now a data map (see [Datapacks](#datapacks)).
- **The base mod's Hasshoken and sword-style techniques are gone** from its 1.21.1 version.
- **The creatures new in 1.21 give Lineage Factor traits** (since 9.2.0): the armadillo the Armadillo Lineage, the breeze the Breeze Lineage, the bogged the Skeleton Lineage ([Lineage Factor traits](mods/missing-missing-no-mi/fruits/nomi-nomi-no-mi.md#lineage-factor-traits)). 9.1.0 for 1.21.1 gave none.
- Base mod fixes from AkumaLib that Missing players will see: Kyubi's Vanish hides its user again; Nuke's Pass and the techniques that cross walls go through them again; after a death, your technique bar comes back with its cooldowns; riding a base mod NPC puts you on top of it, and NPCs sit on mounts as players do.

### Race Race no Mi { #race }

On 1.21.1, Race Race no Mi is at **1.2.0**, a release published for 1.21.1 only; 1.20.1 stays on 1.0.0. 1.2.0 redraws the flight of the Lunarians and lets Living Wall stop shots ([changelog](mods/race-race-no-mi/changelog.md#v1-2-0-1-21-1)). 1.1.1 made three race rules work in a fight and added spawn eggs for the two teachers ([changelog](mods/race-race-no-mi/changelog.md#v1-1-1-1-21-1)). What 1.1.0 added there: the Kuja snake of Serpent Call bites on its own between orders, Electro's sparks crackle round a Mink's hands while it is on, the Armament Haki aura shows over a cyborg arm part, a Longleg, Longarm, Snakeneck or Buccaneer keeps the race's body under a hybrid that is a man with additions, pirate NPCs no longer wear the base mod's fishman pirate skins, and the races have a fixed order in the creator book. 1.2.0 needs Mine Mine no Mi 1.21.1-0.11.1 and AkumaLib 7.5.0. All of 1.1.0: [changelog](mods/race-race-no-mi/changelog.md#v1-1-0-1-21-1).

What plays differently from 1.20.1, since 1.0.0 for 1.21.1:

- **Armour counts twice, as in 1.21.** The game's own armour lowers a blow first, then the base mod takes off its own protection: a body with 10 armour points takes about 20 % less than on 1.20.1. Piercing techniques (Ultimate Hammer, Rokuogan) pierce the base mod's share only.
- **Knockback follows 1.21.** A blow pushes its target away from what hit it, not always away from the attacker.
- **Changing form keeps your share of health**, as every form of the 1.21.1 line does.
- **A Buccaneer's will holds on the death itself.** A killing blow still leaves 1 health once every 5 minutes, and it now also saves a Buccaneer who was already at 1 health, as a Totem would.
- **The base mod's Hasshoken and sword-style techniques are gone** from its 1.21.1 version.

Kept as on 1.20.1:

- **Stealth's ambush** still strikes twice as hard from hiding.
- **Living Wall, Neck Sway, Foresight Counter and Third Eye Awakening** react to a blow on a player in Peaceful and in creative too.
- **Rock Hurl** throws its rock forwards: the base mod's 1.21.1 aim no longer catches the rock in the user's hands.
- **The Tontatta Lance** counts as a spear for other mods (common tag `c:tools/spear`).

### Sky Island 1.1.0 to 1.1.2 { #sky-island }

On 1.21.1 Sky Island is **1.1.2**, a release (1.1.0 was the beta there): it needs Mine Mine no Mi **1.21.1-0.11.1** and AkumaLib **7.3.0 for 1.21.1**, and does not start with Mine Mine no Mi 0.11.0. On 1.20.1, [1.1.2](mods/sky-island/changelog.md#v1-1-2) has the same fixes for the fight against Enel, but not what 1.1.1 added. All of it: [changelog](mods/sky-island/changelog.md#v1-1-2-1-21-1).


- **No Valkyrien Skies.** Valkyrien Skies has no 1.21.1 version yet: on this line a ship does not rise to Skypiea, and the balloon octopus has no ship to bring home.
- **The Vearth urn is now Minecraft's decorated pot.** Our ten sherds go on the vanilla pot, with the same motifs.
    - The recipe is the same: the Vearth in the middle of the diamond, our sherds around it. Our sherds and vanilla's do not mix on one pot.
    - The pots of the villages and ruins wear exactly the sides their urns wore, in the same places.
- **Armour counts twice, as in 1.21**: a body with 10 armour points takes about 20 % less than on 1.20.1.
- **Knockback follows 1.21**: a blow pushes its target away from what hit it.
- The base mod's land structures now keep off the water (an AkumaLib fix). Skypiea's islands and buildings are not touched by it.
- **More great serpent lairs** (1.1.1): about one Upper Yard in four holds a lair, as intended; with 1.1.0, on 1.20.1, barely one in six. In a world played before, the lairs already there stay, and new ones appear only in land not yet explored. See [the great serpent](mods/sky-island/upper-yards.md#the-great-serpent).
- **Geysers and Impel Down's prisons** (1.1.1, with Impel Down 1.0.0 for 1.21.1): in a world started with both mods, a geyser whose spot falls on a prison or its gate comes up a little further on the sea instead, and the island keeps its way up. A world started before keeps every geyser where it was. See [Getting there](mods/sky-island/getting-there.md#geysers-and-impel-downs-prisons).

### Impel Down { #impel-down }

Impel Down 1.0.0 is on 1.21.1 only; 1.20.1 stays on 0.2.0. What 1.0.0 added (Newkama Land, the Marine's escort, the escape clues, the treasure in the depots, level 6's new cells, Lootr support...) is not on 1.20.1: see its [changelog](mods/impel-down/changelog.md#v1-0-0-1-21-1). Beside that, 1.21.1 plays differently:

- **Armour counts twice, as in 1.21**: a body with 10 armour points takes about 20 % less than on 1.20.1. The guards' blows and the prisoners' too.
- **Knockback follows 1.21**: a blow pushes its target away from what hit it.
- **What you keep over a death is the same as on 1.20.1**: your escape and raid bonuses and the head jailers you beat stay; your current trip, warmth and level title go with the body.
- **The handcuffs, nets and leads of the base mod work again** on 1.21.1 (an AkumaLib fix): a blow wears handcuffs down, a key opens them, and only a handcuffed player can be led.

### InoFruits 4.0.1 { #inofruits }

- **Some abilities now react to real hits, as their descriptions say.** On 1.20.1 they never saw the hits of a fight.
    - **Blood Reserve** fills with the health a blow really took from you, after armour and protection.
    - **Retribution** (Oki Oki) sends back a share of the health you really lost.
    - **The Hydra's heads** fall to the blows the base mod deals, once per blow.
    - **Diamondback Guard** protects first, and only what gets past it reaches the Hydra's heads: a raised guard protects the necks again.
- **Armour counts twice, as in 1.21**: a body with 10 armour points takes about 20 % less than on 1.20.1.
- **Knockback follows 1.21**: a blow pushes its target away from what hit it.
- **Changing form keeps your share of health.**

Kept as on 1.20.1: **Oatari**'s Looting bonus still raises the chance that a mob drops its equipment.

### Awaken Path 2.4.0 { #awaken-path }

- **Awaken Awaken no Mi stays on 1.20.1.** On 1.21.1 an awakened fruit gets what the base mod, Missing Missing no Mi and [Rework Rework no Mi](mods/rework-rework-no-mi/index.md#awakenings) give it; the awakened abilities of Awaken Awaken no Mi are on 1.20.1 only.
- Your time with the fruit and the last milestone you were told are kept over a death and on the way back from the End, as on 1.20.1.
- "Force Enable Awakenings" stays in the server config, as in 2.4.0 on 1.20.1.

## Base mod fixes on 1.21.1 { #base-mod-fixes }

Mine Mine no Mi's 1.21.1 port lost some of what worked on 1.20.1. AkumaLib 7.1.0 for 1.21.1 puts it back. Each fix has its switch in the `baseModFixes` section of `akumalib-server.toml`, **on by default**.

- **Vanishing works again.** Kyubi's Vanish, Suke's and Doa's invisibility hide the body again, and Doa leaves no sprint trail.
- **Handcuffs**: a blow wears them down, a key opens them, and nobody gets a second pair. They are drawn on the body again, the kairoseki ones with their own look.
- **Nets**: a blow wears a net down, and a second net thrown at someone already caught falls as an item.
- **Leads**: only a handcuffed player can be put on a lead, and he stays on it.
- **Bound bodies**: an NPC with bound hands uses no technique, an unconscious body has its abilities off, and a body held by a net, ice or a grab keeps its facing and its limbs still.
- **Effects that hang on their kind work again**: smoke caught by touch reaches a rider, Noro's slowness slows swings, the Mummy virus and Ice Oni spread, screen colours and textures (unconscious, ice, nets) show in first person, quests count a cured effect, Haoshoku Haki shortens what it weakens, Koro leaves what cannot be taken off.
- **Riding NPCs**: whoever rides a base mod NPC sits on top of it, and an NPC sits on a mount as a player does.
- **Your technique bar after a death**: it comes back with its cooldowns.
- **Passing through blocks**: Pass Through and the techniques that cross walls go through them again.
- **Cola**: a cola or an ultra cola quenches dehydration again, and eating while dehydrated no longer throws an error.
- **NPC outfits**: dressed NPCs show their clothes in their colours again, and the dye recipe takes outfit pieces.
- **Doriki after a reload**: an NPC or a boss loaded from the save keeps its Doriki, fighting style, faction, fruit and techniques.
- **Clima-Tact**: a Clima-Tact holding weather balls saves and syncs without an error, and a copy no longer shares its charges.
- **Projectiles**: a projectile whose owner is gone or in another dimension no longer breaks on the client (it could disconnect a player).
- **A dedicated server starts.** With the base mod 1.21.1-0.11.0 alone, a dedicated server stopped while loading, on client code. It now starts, and players can join it. Mine Mine no Mi 0.11.1 now does this itself, and AkumaLib 7.3.0 leaves it to it. This fix had no switch: the server needed it to start.
- **A bandit captain without a knife** no longer stops the server.
- **A full form on fire** draws its flames instead of crashing.

The fixes AkumaLib already made on 1.20.1 are described on [Mine Mine no Mi fixes](akumalib/utilities/base-mod-fixes.md).

## Datapacks { #datapacks }

A datapack written for the 1.20.1 versions needs a few changes on 1.21.1:

- **Folders are singular.** Minecraft 1.21 names the folders of its registries in the singular: `structures` becomes `structure`, `loot_tables` becomes `loot_table`, `tags/items` becomes `tags/item`, `tags/blocks` becomes `tags/block`, `tags/entity_types` becomes `tags/entity_type`. For example AkumaLib's boss tag moves from `data/akumalib/tags/entity_types/bosses.json` to `data/akumalib/tags/entity_type/bosses.json`, and the base mod's Clima-Tact tag from `data/mineminenomi/tags/items/clima_tacts.json` to `data/mineminenomi/tags/item/clima_tacts.json`. Folders that were already singular, such as `tags/mob_effect` and `tags/worldgen/biome`, stay as they are, and so do the mods' own folders (`akumalib/dfboxes`, `npc_names`, Impel Down's `arrest` and `prison_races`...).
- **`#forge:` tags become `#c:` tags**, the common tags NeoForge shares with other loaders. Some names change too: `#forge:glass` is `#c:glass_blocks`. Race Race no Mi's Tontatta Lance is in `c:tools/spear`.
- **Global loot modifiers** are listed in `data/neoforge/loot_modifiers/global_loot_modifiers.json` instead of `data/forge/...`, and the condition that aims one at a table is `neoforge:loot_table_id` instead of `forge:loot_table_id`.
- **Missing Missing no Mi's infusion bonuses** (which bonus a weapon gets from each Zoan fruit) are a data map on 1.21.1: `data/inomissing/data_maps/item/infusion_bonuses.json`, with an object `values` from a fruit's item id to its bonus, for example `"mineminenomi:zou_zou_no_mi": "knockback"`. On 1.20.1 they were files of `data/<namespace>/infusion_bonuses/`.

## Addon developers { #addon-developers }

An addon for the 1.21.1 line is a NeoForge 1.21.1 mod built on AkumaLib 7.5.0 for 1.21.1 (7.1.0 is enough for an addon that needs nothing newer). In short:

- **Build**: ModDevGradle (`net.neoforged.moddev`) instead of ForgeGradle, NeoForge 21.1.208, Java 21. NeoForge runs on Mojang's names: no `fg.deobf`, no reobfuscation, no refmap.
- **Versions**: take AkumaLib and Mine Mine no Mi from CurseForge, as [Your first technique](akumalib/getting-started.md#1-add-the-dependencies) shows. The file name carries Minecraft's version, while the game sees the mod version (`7.5.0`, `0.11.1`). A version range in your mod file uses the mod version: `[7.1.0,)` for AkumaLib.
- **Mod file**: `META-INF/neoforge.mods.toml` instead of `mods.toml`, with `type="required"` instead of `mandatory = true`. Your mod's constructor receives the mod event bus and its container: `MyMod(IEventBus modEventBus, ModContainer container)`.
- **API**: what Minecraft 1.21 and NeoForge changed shows in your code: attributes and effects are `Holder<Attribute>` and `Holder<MobEffect>`, entity data lives in data attachments instead of capabilities (AkumaLib's own, such as `akumalib:form_tint`, `akumalib:traits` or `akumalib:player_stores`, are attachments), and packets are NeoForge's native payloads.
- **A blow on a player, as struck**: on 1.21 the game scales a blow on a player by the difficulty before `LivingIncomingDamageEvent`, and does not post it at all in Peaceful or on a creative player. AkumaLib posts `com.inovactio.akumalib.api.events.combat.LivingAttackEvent` back, at the head of `Player.hurt`, server side, with the blow as struck: listen to it when a blow's own amount on a player matters.
- **Size suspended**: `SizeScale.suspend(entity)` and `SizeScale.resume(entity)` replace the persistent-data flag `SizeScale.SUSPEND_FLAG`; `SizeScale.isSuspended(entity)` reads the mark.
- **Size**: since 1.21.1, `SIZE` reaches the body through Minecraft's own scale (a modifier `akumalib:size` on `generic.scale`), which grows the box, eyes, drawing and camera; Minecraft's scale stops at 0.0625 and 16.

How to declare the dependency on either line: [Your first technique](akumalib/getting-started.md#1-add-the-dependencies). [AkumaLib's pages](akumalib/index.md) show the code of both versions, in two tabs. A page not rewritten yet shows the 1.20.1 code, and says so at its top: most of it is the same on 1.21.1, apart from what Minecraft 1.21 and NeoForge changed and the points above.
