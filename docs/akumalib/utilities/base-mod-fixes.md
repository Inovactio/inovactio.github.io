# Fixes to the base mod

AkumaLib corrects faults of Mine Mine no Mi itself, for every mod that uses it and for a game with no addon at all.

!!! info "Since 4.0.0: some seventy-five corrections, each with a switch"
    After a full read of the base mod's code, 4.0.0 corrects it in some seventy-five places: crashes and freezes,
    progress lost at a relog, items destroyed for nothing, checks the server never made, protected areas, and a great
    deal of needless work per tick and per frame. The [4.0.0 changelog](../changelog.md#v4-0-0) lists them for players.

    Every one has a switch, on by default except `abilityBlockEvents`: server-side ones in the world's
    `serverconfig/akumalib-server.toml`, client-side ones in `config/akumalib-client.toml`, both in the section
    `[baseModFixes]`. Set one to `false` and the base mod's own behaviour is back for that group. Each switch's comment
    in the file says what it covers.

    **On 1.21.1, since AkumaLib 7.3.0**, some of these fixes are left to Mine Mine no Mi 0.11.1, which makes them itself:
    the thrown knife that crashed the game, the dedicated server, the large ships' biomes, and a Logia in the void and
    under `/kill`. The option `fixLogiaAbsoluteDamage` no longer exists there. It still does on 1.20.1 (AkumaLib 7.1.0).

    4.1.0 adds three: a Logia in the void and under `/kill` (`fixLogiaAbsoluteDamage`), a refused press that stopped the
    running technique (`fixRefusedPress`), and chest windows counted as thefts (`fixChestTheft`). See the
    [4.1.0 changelog](../changelog.md#v4-1-0).

    4.2.0 adds four: a rider who leaves the game on a player's back (`fixRiderLeaving`), the travel through blocks of a
    user whose power is off (`fixBlockTravel`), a throw sent twice to a player (`fixDoubleThrow`), and a form's size
    under a low ceiling (`fixMorphPoseSize`). See the [4.2.0 changelog](../changelog.md#v4-2-0).

    **7.4.0, on 1.21.1 only**, adds three: a big NPC that stops short of its target (`fixNpcMeleeWalk`), a flight left on
    in creative or spectator mode (`fixFlightLeftOn`) and the kick after a flight that ends in the air (`fixFlightKick`). [An arrow that goes through a Logia](#an-arrow-that-goes-through-a-logia)
    has a switch in a section of its own, `[logiaDodge]`, and [a few corrections](#smaller-corrections-of-740) need none.
    See the [7.4.0 changelog](../changelog.md#v7-4-0-1-21-1).

The sections below describe the older fixes in detail.

## Registrations lost while mods load

*Since 6.1.0.* Always on: it runs before any config is read. Forge keeps a deferred register's entries in a plain `LinkedHashMap`, and a class that registers an ability can load on any mod's thread while Forge builds the mods. Two puts together cut its links, and every entry behind the cut never reaches the game, with no error, on about one launch in twenty or thirty. The client is then refused by any server ("The following mod versions do not match"). `DeferredRegisterMixin` makes it one put at a time.

## Structure spawner mobs in walls

*Since 2.8.0.* `fixStructureSpawnerPlacement`, on by default.

Mine Mine no Mi's structure spawner (in its camps, bases, sky island houses and trainers' houses) moves each new mob
up to two blocks aside, without checking where. Mobs often appeared half or fully inside walls.

AkumaLib now places them where they fit:

1. where the base mod put them, if the mob fits there;
2. otherwise elsewhere within the same two blocks, in random order;
3. otherwise on the spawner's own block, then on the block above it.

A spot fits when the mob's whole body is free, it stands on solid ground, and nothing solid stands between it and the
spawner (so a spawner in a corridor never puts mobs in the room behind the wall). Which mob, how many and when stay
the base mod's.

Turned off, the base mod's own placement runs unchanged.

## Third-person camera inside a block

*Since 4.0.0.* Always on, client side.

A Logia travelling through its element, or any `LogiaBlockBypassingAbility` user inside the blocks it passes
(Missing Missing no Mi's Ishi Ishi no Mi in stone), saw a close-up of their own skin in third person (F5): the
vanilla camera stops at the first block behind the head, and that block was the one the player stood in.

While the player's head is inside a block they may pass through, the camera now ignores the blocks they may pass
through, and stands at its normal distance. Out of the blocks nothing changes: with their back to a wall, the camera
still stops at the wall.

## Partial morphs drawn at their scale squared

*Since 2.11.0.* A partial morph (a form drawn over the player, such as a hybrid) that scales itself in its
`preRenderCallback` was drawn at the **square** of that scale: a hybrid scaled 1.35 came out at 1.82, well past its box.

The cause is the base mod's cache of the current morph: `getCurrentMorph(boolean countPartials)` returns the cached
morph whatever `countPartials` says. The base mod's own held-item layer asks `getCurrentMorph(true)` every frame, so the
partial morph lands in the cache, `getCurrentMorph()` returns it too, and `MorphsHandler.preRenderHook` runs its
callback twice: once as the current morph, once as a partial one.

AkumaLib answers `getCurrentMorph()` without the cached partial, as the uncached lookup does. Your callback runs once,
and the scale you set is the scale drawn.

!!! warning "Forms change size on screen"
    Every scaled partial morph is drawn smaller (scale above 1) or larger (below 1) than before 2.11.0, at the size its
    author chose. The base mod's own Mammoth hybrid (2.0, drawn at 4.0) and Allosaurus hybrid (1.4, drawn at 1.96) are
    among them. If you tuned a scale by eye before 2.11.0, check it again.

## A partial morph's box on the client

*Since 2.11.0.* The base mod resizes a morphed body when its `MorphComponent` starts or ends a morph. On the client, a
partial morph arrives with the Devil Fruit sync instead, which resizes nothing: a player turned into a bigger hybrid
kept a 0.6 × 1.8 box on every screen, while the server used the morph's size. They were hit, pushed and blocked as a
normal player.

AkumaLib resizes every player whose box differs from what its morph asks for, on the client tick, and resizes it back
once when the morph ends. The size comes from your `MorphInfo.getSizes()`, as on the server.

## The Wind element icon

*Since 2.11.0.* `SourceElement.AIR` has no texture in the base mod, so wind techniques showed no element icon in the
ability tooltip. AkumaLib supplies one, only when the base mod returns none.

## Combat bar slots after an ability sync

*Since 2.12.0.* The base mod's ability sync (`AbilityDataBase.deserializeNBT`) keeps whatever ability a combat-bar
slot already holds and loads the slot's data into it, without checking that the data names that ability. It only
builds a new ability for an empty slot, and only empties a slot whose ability is no longer unlocked. So, on the
owner's client and on every player tracking them:

- after a **fruit change**, the slot stays empty until the next sync: the others see no form and no running technique;
- two abilities **swapped** between slots: one of them is lost;
- a slot **emptied** on the server keeps its old ability.

AkumaLib empties every slot whose ability is not the one the sync names, before the base mod fills them, so it builds
the right one. All of them are emptied before any is filled, because `setEquippedAbility` refuses an ability already
equipped in another slot. A slot that keeps its ability keeps the same instance, and with it the client-side state
(continuity, cooldown display).

!!! tip
    Before 2.12.0, an addon had to send `SSyncAbilityDataPacket` twice after changing a player's fruit for the new
    abilities to show. One sync is enough now.


## Large pirate ships and Marine battleships never generate

*Since 6.0.0.* Always on, data only.

Mine Mine no Mi's large pirate ship (`mineminenomi:pirate/large_ship`) and Marine battleship
(`mineminenomi:marine/battleship`) may only generate in the biomes of the tag `#mineminenomi:has_structure/large_ship`,
but the base mod ships that tag under another name (`has_structure/big_ship`). With an empty tag, neither ship ever
appeared in a world.

AkumaLib ships `data/mineminenomi/tags/worldgen/biome/has_structure/large_ship.json`, which points at the base mod's
`big_ship` tag: the deep oceans. Spacing, frequency and the ships themselves stay the base mod's. The tag uses
`"replace": false`, so a data pack that adds biomes to it (a player's own fix, for example) adds to it rather than
fighting it. Chunks already generated keep what they have: the ships appear in ocean explored after the update.

## No Devil Fruit in an item frame under the extended One Fruit rule

*Since 6.4.0.* `fixProtectionRules`, on by default.

With Mine Mine no Mi's "One Fruit per World" set to `EXTENDED`, the base mod keeps Devil Fruits out of containers: its
screens refuse to put one in a chest, and the fruits of the containers near a player fall at their feet. An item
frame is no container, so a fruit could still be hung in one and stay there.

Under that setting, the rule now holds for frames, plain and glowing:

- a click with a fruit on an empty frame does nothing: the fruit stays in the hand;
- a command or another mod that puts a fruit in a frame is refused;
- a fruit already in a frame (an existing world, or the setting switched on later) falls to the ground as an item,
  and the frame stays on its wall. It falls at the frame's own check that it still hangs, which Minecraft makes once
  every 100 ticks (5 seconds): a frame costs nothing more on the other ticks.

Under `NONE` or `SIMPLE`, or with `fixProtectionRules` false, frames take fruits as before.

## The mode key is a choice for later

*Since 6.4.0.* `fixModeKey`, on by default.

Mine Mine no Mi's mode key first asked whether the technique could be used. That question ended the transformation
running, even another one (Missing Missing no Mi's Gasha Gasha: Blindado on, choosing Union Armado's colossus ended
Blindado and put it on cooldown), and it refused the key on cooldown, while the technique was disabled (silence,
handcuffs, water), or when a check about the moment of use failed (no room under a roof for a size that was not even
the one being chosen).

The mode key now only changes the mode: on cooldown and disabled too, and it stops nothing. The checks run when the
technique is used. What may still refuse a mode is the technique's own rule for changing it, such as "not while the
form stands". The slot always shows the mode the technique is really in.

For an addon: a check about the mode chosen belongs in the technique's use checks (`addCanUseCheck`), not in the
mode change.

## Art of Weather techniques with a data-pack weapon

`fixClimaTactTag`, on by default. Weather Ball, Weather Egg, Gust Sword and the tempos accept any item of the tag
`mineminenomi:clima_tacts`, not only Mine Mine no Mi's three Clima-Tacts: a data pack lists its weapon in
`data/mineminenomi/tags/items/clima_tacts.json` (`tags/item` on 1.21.1; with `"replace": false`), and that weapon stores weather balls and
uses the techniques.

## A big NPC that stops short of its target

*Since 7.4.0, on 1.21.1 only.* `fixNpcMeleeWalk`, on by default: section `[baseModFixes]` of
`serverconfig/akumalib-server.toml`.

One of Mine Mine no Mi's NPCs with a body over a block wide (a full Zoan form, a giant) counted as arrived up to 1.7
blocks from its target, while its melee reaches 0.83 block round its box. Before a target that stood still, it stayed
there without a blow.

Once its way is done and its blow does not reach, it now goes straight at its target, if it sees it and stands about as
high. A body up to a block wide walks as before. So does one held where it is: `PathNavigation.stop` in a technique (a
wind-up, a rest) still holds it.

## A flight left on in creative or spectator mode

*Since 7.4.0, on 1.21.1 only.* `fixFlightLeftOn`, on by default: section `[baseModFixes]` of
`serverconfig/akumalib-server.toml`.

Mine Mine no Mi never ended a Devil Fruit's free flight (`FlyAbility`: sand, gas, smoke) when its player went into
creative or spectator mode in the air: `PassiveAbility.tick` skips the event that should end it as soon as the ability is
refused, and those two modes refuse it. The player hung there with no gravity, creative flight did not move him, and the
fruit's flight was still on when he came back to survival. An ability taken away in creative mode left the same behind.

The flight now ends with the mode, on the server and in the player's own game, and nothing of it stays once the ability
is gone. A [`PropelledFlightAbility`](../ability-base-classes/movement.md) ends its own flight and is not touched.

## A player kicked after a flight that ends in the air

*Since 7.4.0, on 1.21.1 only.* `fixFlightKick`, on by default: section `[baseModFixes]` of
`serverconfig/akumalib-server.toml`.

A server where flying is not allowed (`allow-flight=false` in `server.properties`, the default) kicks a player who stays
off the ground for more than 4 seconds. The game also counted those seconds during a Devil Fruit's flight, but kicks nobody
who has no gravity. The kick came the moment a longer flight ended up in the air, whatever ended it.

The time spent in a fruit's flight is no longer counted, for a `FlyAbility` and for a
[`PropelledFlightAbility`](../ability-base-classes/movement.md), the base mod's and the addons'. Once the flight is over,
the count runs as for anybody: the player has the usual 4 seconds to come back down. `allow-flight=true` is still the
setting to use with fruits that keep a player in the air in another way.

## An arrow that goes through a Logia

*Since 7.4.0, on 1.21.1 only.* `logiaDodge`, on by default: section `[logiaDodge]` of
`serverconfig/akumalib-server.toml`.

The game throws an arrow back when its hit did nothing, so an arrow a Logia let through bounced off smoke or light. It now
goes on its way and may strike who stands behind. So do the trident, the base mod's spear and chakram, and any other
`AbstractArrow`. Haki, seastone and shields stop them as before.

The same switch shows the blow going through the body, on the base mod's nine Logias too: the body opens where it passes,
shows its element, and closes. What goes through and what hurts is the same with the option on or off. With it off, the
Logia has its particles alone and arrows bounce off. How to give your own Logia its dodge:
[A blow going through a Logia](logia-dodge.md).

## Smaller corrections of 7.4.0

*On 1.21.1 only.*

- **A boss without its revenge meters** (`fixCrashGuards`, on by default). Higuma, Arlong, Chew, Kuroobi, Kuro, Gin and
  Pearl make their revenge meters in their own first tick. Struck or checked before it, they stopped the server. A meter
  that does not exist yet is now left alone.
- **A pirate judged in a client's game** (no switch). On a dedicated server, a renderer or a player's tick that asked
  whether one pirate may hurt another closed the game, because the base mod reads the crews from the running server and a
  client has none. Hitting a pirate's summon was enough, and so was placing a wanted poster, which looks there whether it
  has expired. Such a client now has no crews to read: a crew mate counts as an enemy there, for what is drawn or
  foreseen only. The server still decides every blow.
- **An NPC's leap at a target far away** (no switch). Before an NPC with a Devil Fruit dashes, leaps, dives or
  retreats, AkumaLib looks whether [it would end in water](npc-fruits.md#npc-fruit-users-keep-out-of-water). It looked at every block up to the target and loaded each chunk on
  the way, so a target taken very far away, or to another world, could freeze the server or crash it. It now stops at the
  first chunk that is not loaded, and a target in another world is none.
- **A bonus of zero in a tooltip** (no switch). Two bonuses that cancelled out left a stat line with "(-0-0)". A bonus
  under 0.005 is written as none.
- **A form's box in another pose** (`fixMorphPoseSize`): the box asked about is now the wearer's own
  (`MorphInfo.getSize`), so a form with another box on some bodies is measured right.

## Lower NPC bounties

*Since 6.5.0.* One key in `akumalib-server.toml`, section `bounties`, `0.1` by default.

A notorious NPC pirate's bounty climbs to hundreds of millions of belly, and a bounty hunter who redeems its wanted
poster gets the whole of it. Now an NPC's bounty grows by a tenth of what it did: the poster shows the lower amount and
pays exactly what it shows.

| Key | Default | |
|---|---|---|
| `bountyMultiplierNpc` | `0.1` | multiplies a notorious NPC pirate's bounty: its 100,000 to start, each gain after, and the 10,000 floor. `1` is Mine Mine no Mi's |

- **NPCs only**. A player's bounty, and what a player's poster pays, stay Mine Mine
  no Mi's. So do the bounty-based rules that read a player's bounty (Marine ambushes, the crew requirement, AkumaLib's
  return to civilian life).
- **New bounties only.** A bounty or a poster already saved keeps its value; only what is added from now on is lower.
- **Mine Mine no Mi's "Bounty Reward Multiplier"** multiplies the bounty a *player* gains from killing NPCs; it never
  touched NPC bounties, and this key does not touch players' bounties. The two do not combine.
- A poster shows the bounty issued when it was printed; when redeemed it pays the captain's bounty at that time, as in
  Mine Mine no Mi, which is the same unless the bounty grew since.
