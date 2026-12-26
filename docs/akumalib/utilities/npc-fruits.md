# Devil Fruits on NPCs

## `/akumalib npcfruit`

*Since 5.0.0.* An operator command (level 2) to test fruit-using NPCs: it gives a Devil Fruit to an NPC the way the base mod gives one to its captains.

```
/akumalib npcfruit <targets> <fruit>    the fruit, and an AI goal for each of its abilities that has one
/akumalib npcfruit <targets> clear      the fruit and its goals taken off
```

- Every registered fruit is offered, an addon's as well: an addon has nothing to add for its fruits to appear.
- The goals are those of `MobsHelper.getDevilFruitAbilities`, at priority 2: one per ability given a goal wrapper (`addGoalWrapper`). The answer lists those abilities, or says there is none: then the NPC never uses the fruit.
- The goals of the fruit the NPC had are taken off first.
- Players and entities without an AI are refused.
- Under "One Fruit per World" the command still gives any fruit, a taken one included: a test tool for operators. It does not write the fruit in the One Fruit list either. The base mod's own random draw for its NPCs skips the taken fruits (`fixProtectionRules`).
- After a save and a reload the goals come back (`NpcStyles`, with `fixSaveLoad` on), on any NPC: the base mod's own captains and notorious NPCs, and any other mob given its fruit by the command.

The same from code: `NpcStyles.giveFruit(mob, fruit)` and `NpcStyles.takeFruit(mob)`.

### Zoans on mobs that are not humanoid

*Since 6.0.0.* A Zoan's hybrid and partial forms are drawn over a human body. A mob without one (a creeper, a spider, a wolf) may only take the **full form** of a Zoan (the whole animal).

- Humanoid means a Mine Mine no Mi NPC, or a mob in the entity type tag `akumalib:humanoid_fruit_users` (zombies, skeletons, piglins, illagers by default). A data pack can add more.
- A Zoan given to any other mob goes to the addon that knows its full form: it registers a `NpcStyles.BeastFruits` at its set-up (`NpcStyles.registerBeastFruits`). `give` returns the abilities the mob will use, or null for a fruit it does not know; `take` takes it all off again (`clear`).
- A Zoan no addon knows (the base mod's, for now) is refused on such a mob, with a message: `giveFruit` returns null and gives nothing.
- Fruits that are no Zoan are given as before.

## Troops with Devil Fruits

*Since 5.0.0.* Grunts, brutes and snipers of every faction (pirates, Marines, bandits) may spawn with a Devil Fruit, as the base mod's captains do. Off by default: two chances in `akumalib-server.toml`, 0.0 to 100.0 %, decimals allowed.

| Key | NPC | Tiers it may draw |
|---|---|---|
| `troopFruitGruntChance` | Grunt | 1 (wooden box) |
| `troopFruitBruteSniperChance` | Brute, sniper | 1-2 (wooden, iron box) |
| Mine Mine no Mi's "Open World Fruit Users Chance" | Captain, bandit leader, vice admiral, notorious captain | 1-3: the base mod's own draw, unchanged |

Troops are many: in a new world (a pirate ship, a Marine base, a bandit camp and twelve stops), 127 grunts and 24 brutes or snipers spawned for 6 captains. The same chance as the captains would give troops about 25 times as many fruit users. Values to start from: grunts 0.5 %, brutes and snipers 2 %, about one fruit-using troop for every 6 captains.

- The tier is the fruit's own, `AkumaNoMiItem.getTier()`: the caps hold with `fruitBoxMode = MIXED` too.
- A fruit is drawn among those with at least one ability given a goal wrapper (`addGoalWrapper`), as for the captains: an addon has nothing else to do for its fruits to reach the troops of their tier.
- Drawn once, at the end of the troop's `finalizeSpawn`: natural spawns, spawners, `/summon`, spawn eggs. A troop read from its save keeps its fruit and its techniques (`NpcStyles.giveFruit`) and never draws again.
- Under "One Fruit per World" the taken fruits are skipped, and the troop's fruit reserves nothing. With no fruit left in its tiers, the troop has none: it never draws from a higher tier.
- No fruit is dropped on death.

**Logia are rarer on NPCs.** *Since 5.0.0.* A Logia counts a quarter of another fruit in every NPC draw: captains, bandit leaders, vice admirals and notorious NPCs ("Open World Fruit Users Chance"), with or without "One Fruit per World". A player without haki cannot touch a Logia, so a Logia NPC stays a rare boss. The base mod's Logia are all tier 3: troops never draw one. With `fixProtectionRules` false the base mod's own draw is used, Logia as often as any fruit.

The draw from code: `ProtectionRules.freeFruitDraw(mob, maxTier)`; the weight is `ProtectionRules.LOGIA_DRAW_WEIGHT`.

## Any mob with a Devil Fruit

*Since 6.0.0.* Any mob that spawns naturally may have eaten a Devil Fruit: zombies, skeletons, creepers, spiders, endermen, but also cows, pigs, chickens, and other mods' mobs. One key in `akumalib-server.toml`, section `npcFruitUsers`:

| Key | Default | |
|---|---|---|
| `mobFruitChance` | `0.01` | chance in %, 0.0 to 100.0, per mob spawned; 0: off |

Mobs spawn by the thousands: 0.01 % is about one fruit user for 10,000 mobs, a real rarity.

- **Natural spawns only**: the world's spawning and a new chunk's animals. Spawners, spawn eggs, `/summon`, breeding, jockeys, raids, patrols and structures give none.
- **Never**: a boss (`forge:bosses`), a mob that spawns in water (fish, squids, drowned, guardians, axolotls: a fruit user cannot swim), or one of Mine Mine no Mi's NPCs, which have their own chances.
- **Tier 1 fruits only**, as a grunt's (`ProtectionRules.freeFruitDraw`): under "One Fruit per World" taken fruits are skipped and the mob's fruit reserves nothing; Logia are rarer.
- **Zoans**: a mob that is no humanoid takes a Zoan only as the whole animal, through an addon's `NpcStyles.BeastFruits`. A Zoan it is refused is left out of its draw and another fruit drawn; with none left, the mob has no fruit.
- **A peaceful mob** (a cow, a pig) stays calm and flees no more: whoever hits it, it turns on them with its fruit, and lets go once they are out of its follow range. Monsters and mobs that already strike back (wolves, golems) keep their own targeting.
- Kept after a reload: the fruit and its techniques (`NpcStyles.giveFruit`), and a peaceful mob's fight-back (mark `MobFruitUsers.MOB_FRUIT` in its persistent data).
- No fruit is dropped on death, and nothing shows the fruit before the fight.

From code: `MobFruitUsers.draw(mob)` gives a mob a fruit by the same draw; `MobFruitUsers.mayTakeFruit(mob)` says whether one may have it at all.

## Pirates with a failed SMILE

*Since 6.8.0.* A pirate with no Devil Fruit (captain, notorious captain, grunt, brute, sniper) may spawn as a failed SMILE user: locked in the odd form of a Zoan, it fights with that form's techniques, as Kaido's Gifters do. One key in `akumalib-server.toml`, section `npcFruitUsers`:

| Key | Default | |
|---|---|---|
| `npcSmileChance` | `0.0` | chance in %, 0.0 to 100.0, per pirate spawned; 0: off |

Grunts spawn about 20 times as often as captains: 3 % already gives a few.

- **Pirates only**: Marines and bandits never. Never an NPC that already has a fruit (the base mod's or a troop's draw comes first).
- **Any Zoan with a failure form** an addon declared ([SMILEs](smiles.md)), then one of its forms by their weights. A form whose techniques have no goal wrapper (`addGoalWrapper`) is never drawn: an addon wires its forms' techniques as it wires its fruits'.
- **A failure only**: a success is the real Zoan's power, which the base mod's draw gives already.
- Rolled at the spawn, drawn as the NPC joins its world (its faction is known then): natural spawns, a camp's NPCs, spawners, `/summon`.
- Kept after a reload: the SMILE is the NPC's fruit, saved with it; `NpcStyles` gives its techniques' goals back, `SmileForms` its form, which every player who comes to see it sees. The form's stats are saved with the NPC, so it keeps the form's health.
- No SMILE is dropped on death.

From code: `NpcSmiles.draw(mob)` gives a mob a failed SMILE by the same draw, `NpcSmiles.give(mob, zoan, form)` a chosen form; `NpcStyles.takeFruit(mob)` takes it off.

## An NPC with a fruit shows it

*Since 7.1.0.* An NPC or a mob that has eaten a Devil Fruit (or a failed SMILE) shows it before the fight: a few faint specks on a ring around its body, about six a second, in the colour the base mod gives the fruit's type: red for a Paramecia, yellow for a Logia, green for a Zoan (ancient, mythical and artificial types count as theirs, a SMILE as a Zoan). The player sees that it has a fruit, not which one. Players never show it, nor an invisible mob. One key in `akumalib-server.toml`, section `npcFruitUsers`:

| Key | Default | |
|---|---|---|
| `npcFruitAura` | `true` | `false`: no aura |

- No packet of its own: the mark is read from the mob's fruit, which the base mod sends to each player once, as he starts to see the mob, and saves with it. It is right after a reload. A fruit given or taken while players see the mob (`NpcStyles.giveFruit`, `/akumalib npcfruit`) is sent to them once.
- Drawn by the client only (`client/NpcFruitAuras`), within 24 blocks. From code: `NpcFruitAura.mark(entity)` gives the family shown, or null.

## A fruit user is worth the fight

*Since 7.1.0.* Killing an NPC or a mob that has eaten a Devil Fruit gives more than killing one without: the Doriki, the bounty and the belly Mine Mine no Mi gives for the kill are multiplied by the fruit's tier. The fruit is still never dropped. Keys in `akumalib-server.toml`, section `npcFruitUsers`:

| Key | Default | |
|---|---|---|
| `npcFruitDorikiTier1` / `Tier2` / `Tier3` | 2.0 / 3.0 / 4.0 | the kill's Doriki for a tier 1 (wooden box), 2 (iron) or 3 (golden) fruit; 1: as any NPC |
| `npcFruitBellyTier1` / `Tier2` / `Tier3` | 2.0 / 3.0 / 4.0 | the same for the belly |
| `npcFruitBountyTier1` / `Tier2` / `Tier3` | 2.0 / 3.0 / 4.0 | the same for the bounty, for a killer who can have one |

- What is multiplied is Mine Mine no Mi's own reward (`StatsGainHandler.giveStats`), with all its rules: the killer is a player (or the player behind an ability), a Marine who kills a Marine gets nothing, and so on. It gives 1 % of the victim's Doriki, only 0.01 % to a killer who already has more, so a fruit user still gives little to a much stronger player; a mob with no Doriki (`mobFruitChance`) gives none to multiply.
- Every NPC fruit user counts: the base mod's captains and notorious NPCs, troops, mobs, and NPCs given a fruit by `/akumalib npcfruit`. Not a player who has eaten one, nor a failed SMILE user (a SMILE has no tier).
- The fruit's tier is `AkumaNoMiItem.getTier()`, 1 to 3 (higher counts as 3). From code: `NpcFruitRewards.factor(victim, reward)`.

## NPC fruit users keep out of water

*Since 7.1.0.* A fruit user cannot swim, so a mob that holds a Devil Fruit (a captain, a notorious NPC, a troop, any mob given one, a SMILE eater) avoids water at all costs. Nothing to set, nothing asked of the addons.

- **Pathing.** Water and the ground at its border are forbidden nodes for it. A target in water or across water is followed to the shore only: the NPC waits there, a step back from the water, or uses what it can throw. A one-block bridge over water is closed to it; a deck, a bank or a wide bridge is not.
- **Dashes, leaps, dives and retreats.** A wrapped goal that would throw it into water (`DashAbilityWrapperGoal`, `JumpAbilityWrapperGoal`, `AboveTargetAbilityWrapperGoal` toward the target, `ReactiveRetreatAbilityWrapperGoal` away from it) does not start: Soru no longer flings a captain across a canal.
- **Already in water** (knocked back, spawned there, the ground gone): it heads straight for the nearest dry ground within 12 blocks before anything else, and climbs the bank. The base mod holds a fruit user's own walking still in water, so it is pushed there.
- **Flying NPCs** (`FlightAbilityWrapperGoal`, `ApproachFlightGoal`) may fly over water but land on solid ground only: they never go farther from the last dry ground they flew over than half the way they can fly before their rest, and when they come down (the rest, the target gone, the form ended) over water they fly back to it first.
- **A ship's deck is solid ground**: Marines and pirates keep fighting on their ship.
- Set whatever gave the fruit (the base mod's draw, the troops, `/akumalib npcfruit`, an addon), checked once a second, and again after a reload. The fruit taken off (`/akumalib npcfruit <npc> clear`), the mob gets its own water cost back; a mob that never held a fruit is not touched.

From code: `FruitUserWater.holdsFruit(mob)`, `FruitUserWater.dryGround(mob)`, `FruitUserWater.leapsIntoWater(mob, goal)`.

## How NPC fruit users fly

*Since 7.4.0, on 1.21.1 only.* An NPC that holds a flying fruit fights on the ground. It takes off only to reach a target it cannot reach on foot, and lands as soon as it is in range. Each fruit may declare how its NPCs fly; a flight that declares nothing gets this approach.

On the flight passive's builder:

```java
.addGoalWrapper(NpcFlight::goal)
```

- **Approach** (`ApproachFlightGoal`), the default. Once a second, while the NPC stands and its target stands (on the ground or in water; a target in the air is another behaviour's):
  - **In range** (within `setRange` blocks of its eyes, 12 by default, grown with its size, and in sight): it stays on the ground.
  - **Out of range**, it takes off when the target is out of reach on foot, twice in a row: no way there, or a way that ends below or above it (a height, a pillar, across a gap or water). A way cut short that ends at its height (round a wall, to a shore) is walked.
  - **Far or fleeing**, a target it can walk to: it walks, and takes off only when the target is still out of range after `setPatience` ticks of the chase (100, 5 s).
  - In the air it flies over to the target and comes down on the first dry ground within `setLandWithin` blocks of the target (its range by default) and in sight of it. With no such ground (a pillar a melee fighter cannot stand by), it stays in the air beside the target, at its height. While the target is held in a grab (`GRABBED`), the NPC stays where it is: at the height of a target it holds itself, both would rise for as long as the grab lasts. A fighter that strikes from afar but should land beside its target sets `setLandWithin` shorter than its range.
  - It gives up after `setGiveUp` ticks (200) and floats down (back to dry ground first over water). After a flight, landed or given up, it stays on the ground `setRest` ticks (100): the melee walk may take it under a height where it loses sight, it does not hop at once. `setSpeed` sets its speed (0.5 a tick) for a flight that is not a `PropelledFlightAbility`.
  - While it flies it holds the `MOVE` flag and cannot be interrupted: the melee walk waits, the techniques go on. On the ground it holds no flag, so the melee walk (a higher priority than a fruit's goals) never keeps it from asking. It is no paced technique: it neither waits for nor opens the gap between techniques.
- **Declaring a fruit's behaviours:** `NpcFlight.declare(MyFlight.INSTANCE, NpcFlight.Behaviour.ORBIT)`, once, at any time. `NpcFlight.behaviours(core)` reads them back.
  - `APPROACH` and `ORBIT` (the circling of `FlightAbilityWrapperGoal`) fly now.
  - `HOVER` (hold a height and shoot), `DIVE`, `RETREAT` (in the air, to break contact) and `CHASE` (a flying target) are declared but not written yet: a flight that declares only those gets the approach until they are.
- A goal built by hand keeps its own flight: `addGoalWrapper(FlightAbilityWrapperGoal::new)` still circles.

From code: `NpcFlight.goal(mob, core)`, `ApproachFlightGoal.isFlying(entity)`, `ApproachFlightGoal.reachable(mob, target)`.

## Fewer Rokushiki for captains and notorious NPCs

*Since 5.1.0.* The base mod gives every human captain 3 Rokushiki (2 for a bandit leader), Soru first, and a notorious NPC 3 to 5: fights with them are hard to read. Now a captain (pirate, Marine, bandit leader) or a human notorious NPC (vice admiral, notorious captain) draws how many it knows, and uses them from time to time. Section `npcRokushiki` of `akumalib-server.toml`:

| Key | Default | |
|---|---|---|
| `npcRokushiki` | `true` | `false`: Mine Mine no Mi's own draw and cooldowns, all the keys below ignored |
| `npcRokushikiNone` / `One` / `Two` / `Three` | 25 / 55 / 15 / 5 | weights of knowing 0, 1, 2 or 3 techniques; a notorious NPC knows 2 at most (the weight of 3 goes to 2) |
| `npcRokuoganChance` (since 7.2.0, on 1.21.1) | 20 | the chance, in percent, that an NPC that drew all it can know (3 for a captain, 2 for a notorious NPC) knows Rokuogan too; `0`: never |
| `npcSoruCooldown` | 15.0 | least seconds between two Soru (a player's Soru has 5 dashes in a row) |
| `npcRokushikiCooldownMultiplier` | 2.0 | their Rokushiki cooldowns against a player's |

- The techniques are the base mod's, with its AI wrappers: a captain draws from Soru, Shigan, Tekkai (7 each), Rankyaku (4, below 90 % health) and Kami-e (1); a notorious NPC from Soru, Shigan, Tekkai (5 each), Rankyaku, Geppo and Kami-e (4 each).
- *Since 7.2.0, on 1.21.1 only.* **Rokuogan, the master's technique**: it comes on top of the others, only to an NPC that drew all it can know, and changes none of their odds. With the default settings about 1 captain in 100 and 1 notorious NPC in 25 know it.
- Kept after a reload: the ids drawn are in the NPC's persistent data (`NpcRokushiki.KEY`). The base mod draws again at a reload (a captain through `NpcStyles`, with `fixSaveLoad` on; a notorious NPC in its constructor): the saved ones are given back instead.
- Only `CaptainEntity` and `NotoriousEntity` themselves: named bosses (Higuma, Morgan, Kuro, Jango, Sham, Buchi, Gin, Pearl, Don Krieg, Alvida, Cabaji, Miss Valentine, Mr. 0, 1, 3, 5) keep their kit and cooldowns, as do players.
- The longer cooldowns also apply to any other NPC given the draw (`NpcRokushiki.giveCaptain` / `giveNotorious`): an addon's jailers, prisoners and chiefs, say.

From code: `NpcRokushiki.known(npc)`, `NpcRokushiki.cooldown(entity, ability, cooldown)`.

## Readable fights against NPCs

*Since 7.1.0.* An NPC's techniques used through its AI (the wrapped goals, `AbilityWrapperGoal`) are paced so that a player can read the fight. Players, and what a player owns (a tamed creature, a clone), are never paced. Nothing is asked of the addons: it all happens in the base of the goals. Section `npcPacing` of `akumalib-server.toml`:

| Key | Default | |
|---|---|---|
| `npcCooldownMultiplier` | `1.5` | an NPC's wrapped techniques' cooldowns against a player's; 1: the same |
| `npcWindUpTicks` | `10` | the wind-up before a heavy technique, in ticks (20 = 1 s); 0: none |
| `npcAbilityGapTicks` | `40` | the least time between the starts of two techniques of the same NPC; 0: none |

- **Cooldowns.** Started that many times longer on the server, which sends the real length to the clients. A captain's Rokushiki keep `npcRokushikiCooldownMultiplier` instead, and a weapon technique (baton, spear) its own NPC cooldown (that multiplier, or a player's for an NPC armed with `playerCooldowns`): the two are not multiplied together.
- **Wind-up.** A heavy technique is one whose goal is an area (`AreaAbilityWrapperGoal`), a leap (`JumpAbilityWrapperGoal`) or a dive from above (`AboveTargetAbilityWrapperGoal`), and that has no charge of its own: a charge warns already. Never a projectile. A data pack can force one with `data/<namespace>/tags/abilities/npc_wind_up.json`, or spare one with `npc_no_wind_up.json` (a list of ability ids, `"replace"` as in a tag); AkumaLib spares the base mod's 1 Kilo Press, a float through a leap goal. For the wind-up the NPC stops, faces its target and holds its arms out to it, with sparks and a sound; then the technique is used. It is dropped if the NPC or its target dies meanwhile.
- **Gap.** Counted from the start of a technique (its wind-up included). Passives, haki and guards are not held back, nor an ability listed in `data/<namespace>/tags/abilities/npc_no_gap.json` (a list of ability ids, `"replace"` as in a tag): it neither waits for the gap nor opens it, for a take-off that the technique from the air must follow at once (Missing's Float, then Vise). Once the gap is over, a ready goal starts on a 1 in 4 draw at each check, so that the first goal of the list does not take every turn.

From code: `NpcPacing.cooldown`, `NpcPacing.heavy(goal)`, `NpcPacing.mayStart(npc, goal)`.

## NPCs break no terrain

*Since 5.0.0.* An NPC's abilities break or replace no block: captains, troops, notorious NPCs, any mob given a fruit. The ability still fires: it hurts, knocks back and applies its effects, and stays in the NPC's kit. One key in `akumalib-server.toml`, section `npcFruitUsers`:

| Key | Default | |
|---|---|---|
| `npcAbilityGriefing` | `false` | `true`: NPCs break blocks as players do |

- **Players are not concerned**: they stay under Mine Mine no Mi's own "Ability Griefing" alone. A projectile or a tamed creature acts for its owner: a player's projectile is a player's.
- **Only lasting destruction is cut.** A block laid into air is still laid, fire excepted: an NPC lights no fire, neither by its explosions (`setFireAfterExplosion`) nor laid into air, since fire spreads and burns for good. A `TemporaryBlocks` group still raises its walls (over flowers too) and cuts its gaps: they come back. `SpreadingBlockAbility` zones, which give their blocks back, still spread. The base mod's own temporary blocks (Barrier, Room, string walls) are laid into air.
- What is refused for an NPC: a block broken or replaced through `NuWorld.setBlockState` (both forms) and the base mod's block placers and queues, an `AbilityExplosion`'s blocks and fires, `Smash.through`, falling blocks and fire or ice through `ProtectionRules`, Takt's lifted blocks, AkumaLib's tornado and the base mod's (which lifts nothing anyway while `fixCombatChecks` is on).
- Not in a challenge arena: the base mod restores it.

Who acts is the entity a block call names, else the entity the server is ticking: the base mod's placers and queues are handed only the level, and an NPC's abilities run in its own tick, its projectiles in theirs. A block queued by an NPC is checked when it lands. The base mod's tornado is the one ability entity with no traceable owner that breaks blocks: its caster is read from it. An addon that breaks blocks with its own calls asks `AkumaProtection.canBreakBlocksAt(entity, pos)` for a change that lasts (a block melted, carried off, turned to another for good), and keeps `canAlterBlocksAt` for one given back or that breaks nothing. An addon's own temporary change made through `NuWorld.setBlockState` on an NPC's behalf goes in `NpcGriefing.temporarily(() -> ...)`.

## Ability goals that hold on an NPC

*Since 6.9.0.* `api/entities/ai/NpcAbilityGoals` holds copies of the base mod's ability goals, made to hold on an NPC. Give them to `addGoalWrapper` in place of the base ones: `addGoalWrapper((mob, core) -> new NpcAbilityGoals.CloseMelee<>(mob, core).setActivationDistance(4.0F))`.

| Copy | What it fixes |
|---|---|
| `CloseMelee`, `ActiveGuard`, `Area`, `Dash`, `Jump`, `Repeater`, `ActiveBuff`, `Morph` | The goal ends the tick after a one-blow ability. It also ends after a use the global cooldown dropped. Otherwise the base goal ran the whole fight for nothing. |
| all of them | The goal ends after `LIMIT` (600 ticks), or after `limit(ticks)`, and its end stops the continuity. An NPC never keeps a form, a buff or a hold for good. |
| `CloseMelee`, `ActiveGuard`, `Area`, `ActiveBuff` | The NPC turns to its target as the goal starts, before the use, as the base `Projectile`, `Dash`, `Jump` and `Repeater` goals do. A technique that takes the first body on its look then finds the target. |
| `Area` | No least distance unless one is set. The base goal's default is 10 blocks, so a blast round the user never fired. |
| `AntiProjectile` | Starts on one enemy shot within 8 blocks flying at the NPC. The base goal never started against a real bow. |

- `NpcAbilityGoals.offGlobalCooldown(goal)` takes the ability off the global cooldown. Use it for an NPC technique that loses every window to the goals listed before it.
- `NpcAbilityGoals.target(user, reach, fits)` gives the body a technique aims at:
  - for a player, the first body on his look;
  - for an NPC, its own target, within reach and in sight.
- `NpcAbilityGoals.inSight(user, reach, core)` does the same as `AkumaAim.inSight`, and also works for an NPC.
- `NpcAbilityGoals.aimPoint(user, range)` does the same as `AkumaTargeting.aimPoint`. For an NPC, it aims at the middle of its target. Use it for a throw at the end of a hold: a mob's look lags behind its head.
- Base goals that never start on the base mod's NPCs:
  - `Grab` and `ReactiveGuard` read the NPC's reach, which is 0. Use `CloseMelee` with the hold's reach, `ActiveGuard`, or `GuardWrapperGoal` instead.
  - `ReactiveRetreat` wants a revenge meter.
