# Changelog

Every Impel Down release, newest first: for Minecraft 1.20.1 (Forge) and, since 2026-12-10, for Minecraft 1.21.1 (NeoForge; the entries say "for Minecraft 1.21.1"). The 0.2.0 file for 1.21.1 kept the version number of the 1.20.1 version it was ported from; 1.0.0 is published for 1.21.1 only, and 1.20.1 stays on 0.2.0. Both are published on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down).

## 1.0.0 for Minecraft 1.21.1 { #v1-0-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-19 · [Download](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down/files/CF_FILE_ID_IMPEL_1_0_0)</small>

<div class="changelog-body" markdown="0">
<p><strong>The first stable version on 1.21.1.</strong> After the 0.2.0 beta, Impel Down moves to the release channel. A hidden
refuge, Newkama Land, waits between levels 5 and 6; a Marine can take a prisoner down to a cell himself; level 6 gets
four great giants' cells; and a jailed player now hears how to get out, from rumours to a key snatched through the
door.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> and
<strong>AkumaLib 7.3.0 for 1.21.1</strong> or newer. Race Race no Mi 1.1.0 for 1.21.1 and Lootr are optional. Client and server.</p>
<p>⚠️ <strong>Update Mine Mine no Mi to 0.11.1 and AkumaLib to 7.3.0 on the server and on every client</strong> together with
Impel Down: this version does not start with Mine Mine no Mi 0.11.0.</p>
<p>⚠️ <strong>Worlds from 0.2.0 keep working.</strong> Each tower is rebuilt to the new layout at its next mending (the tower's reset
after the last player leaves): level 6's new cells, and level 4's Minorhinoceros at the west end of the kitchens. A
level waits while anyone is on it or a jailed player has his cell there, and a chest that holds something or a block a
player put down is left as it is. The blade trees, the tower's beasts and their spawn eggs now belong to AkumaLib:
those already in your world and inventories are kept.</p>
<hr>
<h2>New</h2>
<ul>
<li><strong>Newkama Land, the hidden refuge of level 5.5</strong>, about 70 blocks across, dug in the rock between levels 5 and 6:
  a lilac gallery, a cabaret with mirror balls, a pink dance floor, a stage with red curtains, tables and a bar, a
  merchant's stall, and four wings (kitchen, dormitory, screens' room, and the queen's room with its golden throne).<ul>
<li>Two hidden ways in: a wall halfway down the stairs from level 5 to level 6, and a wall of ice at the foot of level
  5's lone tower, up a secret stair. They look like the wall around them; use one and the whole wall swings open,
  then shuts after 3 seconds, never on someone standing in it. Nothing digs, blasts or breaks into the refuge.</li>
<li>It is a safe place: the guards leave you alone there, even after you struck a jailer, and no alarm rings.
  Entering it shows "Newkama Land / A hidden paradise".</li>
<li>Its people: Newkamas, who never stray more than 20 blocks from home; the Queen, 400 health, who fights back; and
  a merchant selling food, drinks and medic bags for Belly.</li>
</ul>
</li>
<li><strong>A Marine escorts a prisoner down to his cell.</strong> A player on the World Government's side cuffs a downed prisoner
  with the base mod's handcuffs (normal or kairoseki, not explosive): a freed or escaped player, a pirate or
  revolutionary player (with PvP arrest on), a loose prisoner, or a pirate or revolutionary NPC. The prisoner is
  cuffed in kairoseki and pulled on a leash, through the Gate of Justice and the staff lift; the guards let the pair
  pass. Click the door or grille of any free cell, on any level, no key needed: a player is jailed there as if
  arrested, an NPC becomes one of the tower's prisoners. A cell held by a jailed player, a cell of the wrong size
  (giant or man) or a prisoner too far away is refused with a message. The escort ends, the prisoner freed and
  uncuffed, if the Marine goes more than 16 blocks away, strikes a guard, logs out or dies. A loose prisoner taken
  out this way is no escapee: no escape bounty, and his time is not lifted, unless the escort breaks off outside.</li>
<li><strong>Clues for an escape.</strong><ul>
<li>A jailer at your bars jingles his keys and speaks a line over his head for 3.5 seconds, seen even through level
  2's solid doors.</li>
<li>The other prisoners whisper rumours to a jailed player near them: the round's key, the coming riot, a hook under
  a flagstone, a paradise under level 5, the great gate.</li>
<li>The arrival line is now one: "Arrested! Jailed on level N of Impel Down for M minutes. Keep an ear on the other
  prisoners...". The reminder to fetch your gear from the depot comes when your cell opens.</li>
</ul>
</li>
<li><strong>Lootr support</strong>: with Lootr installed, every loot chest and barrel of the tower (levels, depots, caches, lairs,
  the Devil Fruit vault) gives each player his own loot, renewed for everyone at the mending. The vault stays shut
  while its door is. Lootr has no double chests, so a double loot chest becomes two single ones.</li>
<li><strong>New server settings</strong>:<ul>
<li><code>arrest.fixedPrison</code> (off) with <code>fixedPrisonX</code> and <code>fixedPrisonZ</code>: every arrest, send and surrender goes to the
  prison whose tower stands at that place, gate or no gate. With no prison there, a warning in the log and the
  nearest prison instead. A player beaten by a guard inside a tower still stays in that tower.</li>
<li><code>gates.newGates</code> (on): off, no new prison or Gate of Justice is built in new land; those already built keep
  working and arrests go on. A change fully applies after a restart.</li>
<li><code>treasureRefillEvery</code> (default 3): see the treasure below.</li>
</ul>
</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Each level's depots hold its treasure</strong>: Belly pouches, gold, the trophies of its famous prisoners, and the rare
  pieces (captain's capes on levels 4 to 6, level 6's uniques), shared among that level's depot chests. The treasure
  comes back at one mending of the tower in three, for the whole level at once; the rest of a depot still fills at
  every mending. The server setting <code>treasureRefillEvery</code> (default 3) sets it: the treasure comes back at one mending
  in this many. The Devil Fruit vault under level 6 is unchanged, with its fruit boxes and keys.</li>
<li><strong>Level 6's cells</strong>: each avenue now has a row of 6 cells a side and ends in one wide giants' cell, 35 blocks
  across, 14 deep and 16 high, with chains on its back wall and no bed. 4 giants' cells in all, instead of 12, for
  the same 47 cells. Each holds 0 to 5 giants, drawn anew at the mendings. With Race Race no Mi, the last cell of
  each row holds the races bigger than a man but smaller than a giant (lunarians, whale shark fishmen, polar bear
  minks, oni, buccaneers, half giants), who leave by its man's door bent over or crawling.</li>
<li><strong>The warden stands twice a man's size</strong>, 3.6 blocks tall: his techniques reach about 1.4 times as far, his arm
  about 4.7 blocks, and his blows push harder. His health, blows, technique damage and cooldowns are as before.</li>
<li><strong>Level 6 prisoners hold a Devil Fruit 40 % of the time</strong>, up from 25 %. Only the default changes: a server whose
  config already lists <code>tower.prisonerFruitChances</code> keeps its own values. Prisoners already in their cells keep what
  they drew.</li>
<li><strong>Release</strong>: a released prisoner (time served or sentence lifted) now comes out in front of his prison's Gate of
  Justice with an oak boat, dropped at his feet if his inventory is full. With no prison standing there any more, he
  goes back where he was taken, or to the world spawn. The door sound plays for him too.</li>
<li><strong>Arrest from outside</strong>: you are no longer thrown into your cell on the spot. Cuffed, with Slowness X and
  Resistance V, you wait where you were beaten under "Arrested!" and "You are being taken to Impel Down...", until
  your cell is ready: 30 seconds at most. Your gear is safe in your prison record meanwhile, even over a logout.</li>
<li><strong>Escapes</strong>:<ul>
<li>A riot comes at 40 to 80 % of your sentence at the latest (<code>arrest.riotMinutes</code> is still the cap; 0 still means
  no riot).</li>
<li>Hidden hooks are 2.5 times as common on levels 4 to 6 (25 % with the default setting).</li>
<li>A hook forces the door in 90 seconds. The setting is now <code>arrest.toolSeconds</code> (was <code>toolMinutes</code>): an old value
  is dropped for the new default.</li>
<li>Only an arrested prisoner can force his door with a hook, not one who gave himself up, and the hook is taken off
  him at his release.</li>
</ul>
</li>
<li><strong>Freed prisoners</strong>: an opened cell frees its prisoner on the next tick, no longer up to 2 seconds later, and a
  blast that opens several cells frees them all at once. A freed prisoner follows the player who opened his cell,
  with a key or a hook; the nearest player only when nobody opened it (a riot, a broken bar).</li>
<li><strong>The whole World Government side is spared</strong>: the base mod's World Government faction and any faction allied with
  it are now let be like Marines (bounty hunters are not), and watched like them when they loot. Only a blow at a
  keeper (a jailer, the Blugori, a tower beast), yours or your pet's or summon's, marks you as an intruder: a blow at
  a pig or an escaped prisoner no longer turns the whole tower against you.</li>
<li><strong>The levels' fog</strong> keeps its distances, but eases in over a second when you change level, is round rather than
  flat (it also covers looking up and down) and covers the sky. Under water, the game's own fog wins where it is
  thicker.</li>
<li><strong>The lift and the control desk</strong> show their choices on the base mod's parchment, with plank buttons and the title
  in ink. The control desk's buttons were white text over the darkened world.</li>
<li><strong>Block textures redrawn in vanilla 1.21.1's style</strong>: the blade leaves and logs, the crimson grass, the dark cell
  doors, the vault door, and the staff lift's floor, lever, walls, posts, beams and desk. Seen from the side, the
  lift desk no longer shows a large dark plate.</li>
<li><strong>The tower's beasts are AkumaLib's creatures</strong>: the Sphinx, the Basilisk, the Manticores, the venomous spiders, the
  puzzle scorpions and the white wolves, with their spawn eggs. In Impel Down they take the jailers' side with the
  tower's numbers as before; set down elsewhere, they are wild, with their own numbers. The demon guards and the
  prison Blugori stay Impel Down's. The blade trees' blocks are AkumaLib's too, in the same forest.</li>
<li><strong>With Mine Mine no Mi: Sky Island</strong>: in a world started with both mods, a geyser that would come up on a prison or
  its gate takes another way round its island.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>A jailed player is no longer set down inside a wall.</strong> Level 4's hung prisoners in the pens and level 5's
  prisoners frozen in the ice could be drawn as a jailed player's cell: about 1 in 40 on level 4 and 1 in 13 on
  level 5, he was put in the bricks and suffocated again and again until his time ended. Only real cells are drawn
  now, and a player already jailed in such a place is moved to a real cell of his level.</li>
<li><strong>Freed prisoners a little too big for the doors</strong> (a fishman of Race Race no Mi, an oni, any body made bigger) no
  longer stay stuck behind their cell door: they stoop or crawl through each door and stand up again, all the way to
  the gate. Giants still break out at the hall.</li>
<li><strong>The key snatch works</strong>: from inside a shut cell, with cuffed hands, a blow at the cell door reaches the jailer on
  his round behind it, and he steps right up to the bars. A blow at a jailer off his round now does nothing.</li>
<li><strong>With a cell key in hand</strong>, a click that lands on a cellmate goes to the cell door behind him.</li>
<li><strong>No more server freeze</strong>, about 5 seconds, when a prisoner was first sent to a tower never visited.</li>
<li><strong>The world border</strong>: you could be jailed in a tower outside it and die there again and again. Only prisons
  standing fully inside the border are used now; with none, a defeat by the Marines is a normal death.</li>
<li><strong>Sent from the Nether</strong>, a player now goes to the prison of his overworld place (his Nether coordinates times 8),
  not to the one nearest his raw Nether coordinates.</li>
<li><strong>Arrests skip a prison whose Gate of Justice was never built</strong> and go to the nearest one that has its gate; to the
  nearest prison still when none near has one.</li>
<li><strong>What you drop when you die in the tower while jailed</strong> is kept with your gear and given back at your release.</li>
<li><strong>A cell left open</strong> is shut for its next prisoner, and a loose prisoner who dies has his door shut again: back in
  his cell, he is no longer loose again the next second.</li>
<li><strong>A Marine's plain handcuffs</strong> no longer stay on a prisoner on his way to the cell, after his release or after a
  death.</li>
<li><strong>A prisoner freed while dying</strong> no longer stands up again, and a dying chief is no longer renewed by a mending.</li>
<li><strong>A jailer drawn off his round by a long fight</strong> now walks back to his post.</li>
<li><strong>A chief or the warden copied into another world by another mod</strong> is no longer bound to his post there, and
  fights.</li>
<li><strong>The lift gate, the lift desk, the giants' cell grille and the control desk</strong> now break at a pickaxe's speed.</li>
<li><strong>A shut lift gate</strong> is no longer a way through for creatures.</li>
<li><strong>Prisons</strong> no longer get an odd gravel, dirt, granite or ore block in their stone facing where a neighbouring
  chunk's vein ran into it. Prisons already built keep what they have.</li>
<li><strong>A monument</strong> can no longer reach into a prison and its gate in new worlds; a world from 0.2.0 keeps its prisons
  where they are.</li>
<li><strong>A Gate of Justice</strong> only starts in the overworld, no longer in another mod's dimension of deep oceans.</li>
<li><strong><code>/locate</code>, explorer maps and dolphins</strong> no longer lead to a structure a prison kept from being built.</li>
<li><strong>Server settings</strong>: a bad value in a per-level list (<code>escapeBounty</code>, <code>jailers</code>...) no longer shifts every later
  level onto the next level's value, and <code>chiefHealth</code> accepts <code>3</code> as well as <code>3.0</code>. A config reload no longer
  resets how long a tower has been kept from its mending.</li>
<li><strong>On a Turkish system</strong>, freed prisoners have their tempers again.</li>
<li><strong>The great snail</strong> no longer fills the server log with 29 warnings each time a tower is built.</li>
</ul>
</div>

## 0.2.0 for Minecraft 1.21.1: beta { #v0-2-0-1-21-1 }

<small>Beta for Minecraft 1.21.1 (NeoForge), 2026-12-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down/files/10216392)</small>

<div class="changelog-body" markdown="0">
<p><strong>Impel Down comes to Minecraft 1.21.1 and NeoForge.</strong> This is Impel Down 0.2.0, the same version as on 1.20.1, with
the same prison, guards, prisoners and escapes, rebuilt for the 1.21.1 port of Mine Mine no Mi. Still a <strong>beta</strong>:
please report bugs.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.0</strong> and
<strong>AkumaLib 7.1.0 for 1.21.1</strong> or newer. Race Race no Mi 1.0.0 for 1.21.1 is optional. Needed on both the client and
the server.</p>
<p>⚠️ <strong>Start a new world.</strong> A 1.20.1 world is not converted: the 1.21.1 line starts on new worlds.</p>
<hr />
<h2>What is different from 1.20.1</h2>
<ul>
<li><strong>Armour counts twice, as in 1.21</strong>: a body with 10 armour points takes about 20 % less than on 1.20.1. The guards'
  blows and the prisoners' too.</li>
<li><strong>Knockback follows 1.21</strong>: a blow pushes its target away from what hit it.</li>
<li><strong>What you keep over a death is the same as on 1.20.1</strong>: your escape and raid bonuses and the head jailers you beat
  stay; your current trip, warmth and level title go with the body.</li>
<li><strong>The handcuffs, nets and leads of the base mod work again</strong> on 1.21.1 (an AkumaLib fix): a blow wears handcuffs
  down, a key opens them, and only a handcuffed player can be led.</li>
</ul>
</div>

## 0.2.0 (beta) { #v0-2-0 }

<small>Released 2026-12-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down/files/10138251)</small>

<div class="changelog-body" markdown="0">
<p><strong>Beat Impel Down: break in, rob the warden's vault, and get out alive.</strong> Escapes and break-ins now raise your
bounty, the prisoners you free follow you, fight or run, and every prisoner has a name. Still a beta: please report
bugs.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 7.1.0</strong> or newer.
Race Race no Mi is optional. Needed on both the client and the server.</p>
<hr />
<ul>
<li><strong>Impel Down Beaten</strong>: a new challenge for reaching level 6, killing the warden and getting out alive in one trip.</li>
<li><strong>Bounty and titles</strong>: escaping your cell pays much more (10,000 on level 1 up to 300,000 on level 6) with a new
  wanted poster, the title Impel Down Escapee and the advancement Great Escape. Breaking in and getting out alive pays
  the deepest level you reached, once a day, and from level 4 down the title Impel Down Raider.</li>
<li><strong>The Devil Fruit vault</strong>: under level 6, behind the warden's post. The warden now drops the Vault Key; open its
  seastone door (the alarm rings) for a Golden Box and two Iron Boxes, each with its key. Nothing else gets in. It
  fills again at one reset in three.</li>
<li><strong>Freed prisoners</strong> now follow their liberator, fight the guards around them, or flee straight for the gate; those
  with a Devil Fruit fight or follow more often. A freed prisoner who gets out pays his liberator a fifth of his
  level's escape bounty, five a day; if you are offline, you are paid at your next login. Freed prisoners in the lift's cabin ride along with you.</li>
<li><strong>Every prisoner has a name</strong>, a woman's for the women, and the same person comes back in the same place after a
  reset.</li>
<li><strong>Prisoners' races</strong> (with Race Race no Mi) follow the story: fishmen everywhere, sky people and Tontattas on the
  upper levels, Kuja women on levels 3 and 4, Oni, Buccaneers and Lunarians deeper, and rare traces of the rest. A big
  body is only jailed in a cell it fits in: no more prisoners stuck in walls.</li>
<li><strong>Level 2's puzzle scorpions join into a centipede</strong> when two or three hunt the same foe: the head pinches and runs
  faster, the middle kicks, the tail stings over the body.</li>
<li><strong>The beasts and demon guards have a new look</strong>: the Sphinx, Manticore, Basilisk, white wolf, venomous spider, puzzle
  scorpion, Minotaurus, Minorhinoceros, Minokoala and Minozebra.</li>
<li><strong>The staff lift</strong>: a riveted iron cabin, a parchment level board, the gate shutting behind you, a grinding ride with
  a light shake, and fixes (every rider's screen fades, one ride at a time).</li>
<li><strong>Level 0's great snail</strong> is now the base mod's den den mushi; break any part of it to cut the tower's alarm.</li>
<li>New server settings: <code>vaultRefillEvery</code>, and the new escape bounty defaults.</li>
</ul>
</div>

## 0.1.0 (beta) { #v0-1-0 }

<small>Released 2026-11-17 · [Download](https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down/files/9671173)</small>

<div class="changelog-body" markdown="0">
<p><strong>The first beta: the World Government's great prison under the sea.</strong> Find it in the deep ocean behind its Gate of
Justice, or lose a fight to the Marines as a pirate and wake up in a cell. Things may still change, and bugs are
likely: please report them.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.8.1</strong> or newer.
Needed on both the client and the server.</p>
<hr />
<ul>
<li><strong>Getting in</strong>: prisons stand in the deep oceans, each behind its Gate of Justice, with a pier for your boat. Or get
  arrested: a pirate or revolutionary beaten by a marine or a bounty hunter is jailed on a level set by his bounty.</li>
<li><strong>Seven levels</strong>: the entrance (level 0), then Crimson Hell, Wild Beast Hell, Starvation Hell, Blazing Hell,
  Freezing Hell and Eternal Hell, each with its own land, beasts and dangers: blade trees, the Basilisk and the
  Sphinx, hunger, a lake of fire, the cold.</li>
<li><strong>Guards</strong> stronger the deeper you go: jailers, riflemen, hooded guards, a head jailer on levels 1 to 6, the four demon
  guards, the chief of the guard and the warden. Surveillance snails raise the alarm.</li>
<li><strong>Keys and lifts</strong>: a cell key per level, the master key, and the lift key to ride to any level whose head
  jailer you have beaten.</li>
<li><strong>Prisoners</strong> live in their cells. Open a cell and they make a run for the great gate.</li>
<li><strong>In jail</strong>: your gear waits in your level's depot. Serve your time, or escape: leave by the great gate and
  your bounty grows.</li>
<li><strong>Loot</strong>: chests richer the deeper, and Devil Fruit boxes, one always on level 6.</li>
<li><strong>The tower resets</strong> some time after the last player leaves.</li>
<li>Server settings in <code>serverconfig/inoimpel-server.toml</code>, and the <code>/impel</code> command for operators.</li>
</ul>
</div>
