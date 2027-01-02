# Changelog

Every AkumaLib release, newest first: for Minecraft 1.20.1 (Forge) and, since 2026-12-10, for Minecraft 1.21.1 (NeoForge; the entries say "for Minecraft 1.21.1"). Up to 7.1.0, the 1.21.1 files kept the version number of the 1.20.1 version they were ported from; 7.2.0 to 7.5.1 are published for 1.21.1 only, and 7.1.1 for 1.20.1 only. Both are published on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/all).

## 7.5.1 for Minecraft 1.21.1 { #v7-5-1-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2027-01-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10830580)</small>

<div class="changelog-body" markdown="0">
<p><strong>A fix for players of Create Aeronautics.</strong> No new content and no balance change.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer and <strong>Mine Mine no Mi 0.11.1</strong>. Rework Rework no Mi 3.0.0,
Missing Missing no Mi 10.1.0 and Race Race no Mi 1.2.0 work with it as they are.</p>
<p>A 7.5.0 server and a 7.5.1 player can play together, and worlds are kept.</p>
<hr />
<h2>Fixed</h2>
<ul>
<li><strong>Create Aeronautics and Sable</strong>: the game no longer crashes when you open a world, or start a server, with one of them.</li>
</ul>
</div>

## 7.5.0 for Minecraft 1.21.1 { #v7-5-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2027-01-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10823576)</small>

<div class="changelog-body" markdown="0">
<p><strong>A new smoke for awakened Zoans, allies that follow your abilities into a fight, and an end to the worst wait of 1.21.1</strong>: a
world no longer stays stuck on "Saving worlds" when you leave it. Chained jumps no longer get you kicked from a server, a
player you carry stays in your hand even with lag, and NPCs of one side protect each other.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong> and <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or
newer. JEI, EMI and Curios are optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update the server and every client together</strong>: the network protocol goes from 31 to <strong>41</strong>, so an older AkumaLib cannot
join.</p>
<p><strong>The addons already published for 1.21.1</strong> run on it as they are.</p>
<p><strong>Where the server settings are.</strong> On Minecraft 1.21.1 they are in <code>config/akumalib-server.toml</code>, in the server's own folder (in
the game's folder in singleplayer). A copy put in the world's <code>serverconfig/</code> folder replaces it for that world. The notes of
7.4.0 named the second place only.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Awakened Zoans have a new smoke.</strong> A dark scarf that flows round the neck replaces the old one, in each form's own colour,
    and Mine Mine no Mi's Gear Fifth wears a ring of white cotton, as in the anime. Prefer the old smoke? Put
    <code>classicSmoke = true</code>, in the <code>[awakeningSmoke]</code> part of <code>config/akumalib-client.toml</code>. Only what you see changes.</li>
<li><strong>Your allies attack whoever your abilities wound.</strong> Tamed wolves, animals of Mine Mine no Mi and summoned allies already went for
    the enemy you struck by hand, but stood still when you fought with your fruit. They never turn on your own side.
    <code>fixTechniqueAllies = false</code>, in the <code>[baseModFixes]</code> part of <code>config/akumalib-server.toml</code>, gives back the old behaviour.</li>
<li><strong>NPCs of the same side are allies.</strong> Their protecting and healing abilities now cover each other. Marines, bounty hunters and
    the World Government count as one side, and an NPC who serves a master is on that master's side.</li>
<li><strong>The ability bar turns grey while you take or leave a form.</strong> Presses were already refused during that moment, and nothing
    said so. The slots light up again as soon as they answer.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Held, rooted or frozen by someone, no ability that moves you can be started any more.</strong> Before, some of them
    still could. You get the usual message, and the press costs nothing. NPCs and wild beasts follow the same rule.
    <code>holdsStopMoves = false</code>, in the <code>[holds]</code> part of <code>config/akumalib-server.toml</code>, gives back the old behaviour.</li>
<li><strong>The black wings of the Lunarians</strong> stretch out and beat as in the anime, and no wing opens in two any more, on the sky
    people neither.</li>
<li><strong>A small or giant NPC in a Zoan form</strong> is now as tall as a player of its size in that form. It was too small or far too
    big.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>A world no longer stays stuck on "Saving worlds" when you leave it.</strong> The game could stay there for ever when you left a
    world, or stopped a server, while new terrain was still loading: for example just after a Knock-Up Stream or a teleport,
    on a computer that was running late. The only way out was to kill the game. In singleplayer almost nothing was lost,
    because the game saves when you open its menu. On a server, players kept their items, but the world could go back by up to
    5 minutes. The fault is in Minecraft 1.21.1 itself, so it could happen without any mod. AkumaLib now lets the world finish
    saving, and the log says it when it had to step in. <code>fixStopLoop = false</code>, in the <code>[baseModFixes]</code> part of
    <code>config/akumalib-server.toml</code>, turns this fix off.</li>
<li><strong>Skywalk, Geppo, Sora no Michi and Kamisori no longer get you kicked for flying</strong> from a server where <code>allow-flight</code> is off,
    when you chain them. <code>fixFlightKick = false</code>, in the same part, turns this off.</li>
<li><strong>Sora no Michi has its twelve jumps from the first press</strong> after you learn it. That first press was lost, with the whole
    cooldown to wait.</li>
<li><strong>A player who is carried or thrown</strong> stays in the hand and flies the right distance, even with lag.</li>
<li><strong>Milk and totems of undying take Mine Mine no Mi's effects off again</strong>, as they did on 1.20.1: Dizzy, Fatigue, Hunger, the
    hormones and the like. What holds a body (Paralysis, Frozen, nets...) still stays on. <code>fixMilkCures = false</code>, in the same
    part, turns this off.</li>
<li><strong>You are no longer left on foot when your size changes as you get on a mount.</strong> If your size came back to normal just as
    you got on a horse, a boat or a minecart, the server had you seated but your own screen left you standing beside it. You
    could even end up stuck in the ground when it moved. The mount now carries you as it should.</li>
<li><strong>The Oto Oto and the Goe Goe no Mi follow every silence.</strong> Mine Mine no Mi's Silent already spared its bearer from the
    Oto Oto; a silence added by an addon did not. Don, Bon and Shan now spare whoever is in any silence. A user who is in one
    can no longer play them, nor use Todoroki or Dragon's Roar: the press is refused and costs nothing. NPCs do not play for a
    foe who cannot hear. <code>fixVoicesInSilence = false</code>, in the same part, turns this off.</li>
<li><strong>Spear Throw: the spear comes back to your hand.</strong> When it hit nothing it fell to the ground about 7 blocks in front of
    you, and a giant's circled his head before it fell. It now comes back to the hand, whatever your size. If you change
    dimension while it flies, it falls where it is.</li>
<li><strong>No more stuck poses.</strong> An ability you lose in the middle of its cast, or that a protected area or a challenge cuts
    short, takes back all it had begun: the pose, a size, a zone.</li>
<li><strong>Winged hybrid forms show their gestures in flight.</strong> An ability used in the air played without any.</li>
<li><strong>A rush along the ground stops at the edge of a void.</strong> It could slide over it, or start again in the air and go down.</li>
<li><strong>A rush is no longer pulled back when the server freezes for a moment.</strong></li>
<li><strong>Swallowed by someone</strong>: a player far from the server gets out with as many presses as one beside it, and abilities now aim at
    the one who swallowed you, no longer at you.</li>
<li><strong>A body that takes only part of a blow</strong> is no longer knocked down or cuffed by a blow it would have survived.</li>
<li><strong>An item held in a hybrid form</strong> is in the real hand of a race with long arms, and their sleeves no longer leave a strip of
    bare arm at the elbow, in armour or in clothes.</li>
<li><strong>Ability tooltips keep all their lines.</strong> The "Stats" lines took another place each time the game started, above or below
    the damage lines, and on some starts they hid one of them. They now always come after the damage. The fault is in
    Mine Mine no Mi.</li>
<li><strong>On a slope, what a power leaves on the ground no longer looks cut into slabs.</strong> It was drawn on the top of each block
    only. It now covers the sides of the steps too, for example the Gyuki's venom puddles. Only the look changes: it touches
    the same creatures as before.</li>
<li><strong>No more black patches on the ground</strong> where an awakened land stood, after you went away and came back.</li>
<li><strong>The health of a player in a giant form</strong> is no longer shown too low on the other players' screens.</li>
<li><strong>A little lighter</strong>: with shaders, a Logia that dodges costs about a quarter less to draw, and awakened lands weigh less on the
    server while it saves.</li>
</ul>
<h2>Something about Haki</h2>
<ul>
<li><strong>AkumaLib started to listen to Haki.</strong> How deep it goes, how much of it is left, what it can run through. Nothing changes
    in your game with this version.</li>
<li><strong>Every guard now knows what could break it.</strong> Nothing does, for now.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li>⚠️ <strong><code>BlockUseAbility</code> hears the right clicks by itself.</strong> If your addon had its own listener for it, take it out.</li>
<li><strong>Logia awakenings</strong>: <code>LogiaLandAbility</code> (the cast, the land, its end), <code>StillCast</code> (a cast standing still, on the ground),
    <code>MoltenLand</code>, <code>FrozenLand</code>, <code>LandPeaks</code>, lands with coves (<code>LogiaTerrainSpread.ragged</code>), <code>LogiaBorders</code> (two lands that meet) and
    <code>ShotClashes</code> (two shots that meet).</li>
<li><strong>Abilities that move their user</strong>: <code>MovesItsUser</code>, or a line in <code>data/akumalib/tags/abilities/moves_user.json</code>.</li>
<li><strong>Ground</strong>: <code>RisingColumns</code> (ground that rises and carries bodies), <code>TornGroundEntity.lump</code> / <code>reaching</code> / <code>smashAt</code> with an arc,
    <code>GroundBursts</code>, <code>GroundSides</code>, <code>TemporaryBlocks</code> that crack and break, <code>SparingGround</code> (lava that never flows and spares its side),
    <code>AwakeningTerrain</code> and its server option <code>awakeningTerrain</code>.</li>
<li><strong>Walls</strong>: <code>AkumaWalls</code> and <code>GroundRing</code> say whom a wall hides from a blow, a quake or a ring; <code>Surfaces.stops</code>;
    <code>WallPassages</code> takes a body through a wall; <code>AkumaProtection.mayEnter</code> asks protected areas and claimed land at once.</li>
<li><strong>Bodies</strong>: <code>MatterTravelAbility</code> and <code>SeesThroughMatter</code>, <code>ResistantBody</code>, <code>ClosingWoundsAbility</code>, <code>HealOverTime</code>, <code>FightClock</code>,
    <code>LivingWalls</code>, <code>SetApart</code>, <code>TurnedSteps</code>, <code>BrokenHolds</code>, <code>HoldBudget.resist</code>, <code>GiantRules</code>.</li>
<li><strong>Guards and shots</strong>: <code>GuardBreaks.register</code> / <code>breakEvery</code>, <code>StoppedShots</code>, <code>RealDamageProjectile</code>.</li>
<li><strong>Forms</strong>: <code>FlightMotion</code> and <code>FlightDrawing</code> (winged bodies that lean, dive and land), <code>AwakenSmoke.style</code>, <code>LoweredForms</code>,
    <code>DataMorphInfo.keepsLegLength</code>, <code>MetalArms</code>, and <code>keeps_drawing</code> in <code>data/&lt;namespace&gt;/akumalib/morph_transitions/</code>.</li>
<li><strong>Drawing</strong>: <code>CloudMass</code>, <code>FrameLayers</code>, <code>LightClock</code>, <code>ScreenGrade</code>, <code>SkyAurora</code>, <code>ZoneGust</code>, <code>BodyPieces.HeadBand</code>, a tint for
    <code>ParticleBursts.burst</code>, and <code>AkumaSounds</code>.</li>
<li><strong>Other</strong>: <code>AllyCalls</code> (whom a master's ability wounded), <code>AkumaStates.frozen</code> / <code>thaw</code>, <code>AwakenedLines.awakeningSection</code> (a part
    of a tooltip only an awakened user reads), <code>OwnedTalents</code> (talent webs for what is not a profession), <code>Leap.holdCourse</code> /
    <code>fromAir</code>, <code>ExtraLivesAbility.waitTicks</code>.</li>
<li><strong>Voices in a silence</strong>: <code>AkumaVoice</code> is what a cry, a song or an order asks. <code>needs</code> and <code>needsListener</code> refuse the press,
    <code>carries</code> asks again when the cry leaves, <code>reaches</code> says whether a target hears, and <code>line</code> is the sentence for the
    tooltip, in English and French.</li>
<li><strong>Shared pieces</strong>: <code>GameTestFilter</code> runs only the game tests named by <code>-PgameTests</code>. <code>PlayerBodyEntity</code> is a player's double
    left in the world, with their look, health and armour. <code>HeldTornadoEntity</code> is a tornado raised and held by its user.
    <code>SkinnedGroundRenderer</code> draws the real ground in another skin. <code>ArmKeys</code> keeps a first-person gesture as plain data.
    <code>LongArmGestures</code> shows the arm of a form with a long body. Nothing changes in the game.</li>
<li><strong>Holds let go of a body that dodges or turns to its element</strong> (<code>CarryAbility.slipsAway</code>), as the base mod's grabs do. Hardening
    Haki keeps hold of a Logia's body. An addon whose hold nothing slips from answers <code>false</code>.</li>
</ul>
<p><strong>Four public members are gone since 7.4.0</strong>; no published addon uses them: <code>WingsModel.createLunarianLayer()</code>, <code>WingsModel.strokeHanging(float, float, float)</code>,
the constructor <code>SyncBodyPiecesPacket(int, Map)</code> and <code>GameTestJournal.wrote(Level, BlockPos, BlockState)</code>. No other signature was removed or changed. An addon that uses any of the new
pieces declares <code>versionRange = "[7.5.0,)"</code>. Leave the top of the range open.</p>
</div>

## 7.1.1 { #v7-1-1 }

<small>Released for Minecraft 1.20.1 (Forge), 2026-12-28 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10699972)</small>

<div class="changelog-body" markdown="0">
<p><strong>Six fixes for Minecraft 1.20.1.</strong> No new content and no balance change.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI, EMI and Curios
are optional.</p>
<p>The network protocol is the same as in 7.1.0, and worlds are kept. The fixes work from the server.</p>
<hr />
<h2>Fixed</h2>
<ul>
<li><strong>Flying with a Devil Fruit</strong> for more than 4 seconds no longer kicks you from servers with <code>allow-flight=false</code>.</li>
<li><strong>Challenges</strong>: personal stores and furnaces from addons are no longer lost or doubled in a challenge.</li>
<li><strong>Server freeze</strong>: the server no longer freezes when an NPC's target is teleported far away.</li>
<li><strong>Server crash</strong>: the server no longer crashes when some bosses are hit just as they spawn.</li>
<li><strong>Long-bodied forms</strong>: you keep your ability bar if you log out while in one.</li>
<li><strong>Marines' prison</strong>: the world border no longer kills prisoners.</li>
</ul>
</div>

## 7.4.0 for Minecraft 1.21.1 { #v7-4-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-26 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10631280)</small>

<div class="changelog-body" markdown="0">
<p><strong>Logias you can see dodge, and far fewer missed blows on a slow connection.</strong> A Logia's body now opens where a blow goes
through it, and an arrow flies on. Rushes and dives hit what they go through even when the player is far from the server.
The view rises behind the biggest beasts, big NPCs walk up to their target, and several faults that closed a game or
stopped a server are fixed.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong> and <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or
newer. JEI, EMI and Curios are optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update the server and every client together</strong>: the network protocol goes from 28 to 31, so an older AkumaLib cannot
join.</p>
<p>⚠️ <strong>The published addons for 1.21.1</strong> (Missing Missing no Mi 9.2.0, Race Race no Mi 1.1.0, Rework Rework no Mi 1.0.0, Sky
Island 1.1.1, Impel Down 1.0.0, InoFruits 4.0.1, Awaken Path 2.4.0) run on it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>A blow that goes through a Logia is seen.</strong> The body opens where the blow passes, shows its element, and closes: a hole
    for a fist, an arrow or a shot, a tilted cut for a blade. An ability worth a quarter of the user's whole health turns the
    whole body to its element for a moment. Fire, lightning, light, magma, smoke, gas, snow, sand and ice each open in their
    own way. It works on Mine Mine no Mi's nine Logias, on players and NPCs, in any form. What hurts and what goes through
    do not change.</li>
<li><strong>An arrow that a Logia lets through flies on</strong> and may hit who stands behind, instead of bouncing off. So do tridents and
    Mine Mine no Mi's spear and chakram. Haki, Seastone and shields stop them as before.</li>
<li><strong>A server can turn both off</strong>: <code>logiaDodge = false</code>, in the <code>[logiaDodge]</code> part of
    <code>serverconfig/akumalib-server.toml</code>.</li>
<li><strong>The view from behind rises over a big beast's back</strong>, and the middle of the screen stays on what the user aims at. It is
    seen on the biggest forms of the addons that use it.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Big NPCs reach their target.</strong> A whole Zoan form or a giant used to stop a block or two short of a target that stood
    still, and hit nothing. It now walks those last blocks, so it hits more often. <code>fixNpcMeleeWalk = false</code>, in the
    <code>[baseModFixes]</code> part of <code>serverconfig/akumalib-server.toml</code>, gives back the old behaviour.</li>
<li><strong>A flying NPC stays on a target hidden for less than 3 seconds</strong>, behind a tree for example, instead of landing at once.</li>
<li><strong>An arm keeps its Haki in first person</strong> while an ability plays, and a body of gold, iron, stone or wood keeps its own arms
    and legs.</li>
<li><strong>Digging under the ground is easier.</strong> The user can go in with a stone or a root beside them, follows the slopes and
    passes over buried rock. They no longer come up through the stone floor of a building.</li>
<li><strong>The view from behind glides</strong> when the user comes out of the ground, instead of jumping.</li>
<li><strong>The dust of a transformation</strong> no longer covers the user's own view.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>An NPC with a Devil Fruit could freeze the server, or even crash it</strong>, when its target was very far away or in another
    world.</li>
<li><strong>Hitting a pirate's summon no longer closes the game</strong> of the player who hits it, on a dedicated server (Hoya Hoya's
    genie, for example).</li>
<li><strong>Placing a wanted poster on a dedicated server no longer closes the game.</strong></li>
<li><strong>A server no longer crashes</strong> when Higuma, Arlong, Chew, Kuroobi, Kuro, Gin or Pearl appears or is hit at the wrong
    moment.</li>
<li><strong>Rushes and dives on a slow connection</strong>: they hit everyone they go through, they no longer end before they start, and a
    dive stops where it aims instead of swinging back and forth.</li>
<li><strong>A server that falls behind</strong> no longer cuts a dive short, nor makes a transformation jump ahead.</li>
<li><strong>A body that is let go no longer flies off.</strong> When a hold ended at the wrong moment, the one held could be thrown up to
    70 blocks high.</li>
<li><strong>Items kept in a Devil Fruit's storage or in a cyborg's body</strong> (pocket, scroll, swamp, belly oven, storage and furnace
    modules, parts) come back from a challenge as they went in, neither lost nor doubled.</li>
<li><strong>Awakened lands work under a roof</strong>: in a cave or a house, the floor around the user turns, not the mountain above.</li>
<li><strong>The plants an awakened land covered</strong> come back whole when the land goes away.</li>
<li><strong>Holes and walls that go away by themselves</strong> also go away when the server was killed in the middle.</li>
<li><strong>Ending a flight in the air no longer kicks the player</strong> from a server where <code>allow-flight</code> is off. It happened after more
    than 4 s of flight, with every fruit that flies, Mine Mine no Mi's too. The player now has the usual 4 s to come back
    down, so <code>allow-flight=true</code> is still the setting to use. <code>fixFlightKick = false</code>, in the <code>[baseModFixes]</code> part of
    <code>serverconfig/akumalib-server.toml</code>, turns this fix off.</li>
<li><strong>A fruit's flight ends in creative and spectator mode.</strong> The user stayed stuck in the air.</li>
<li><strong>No more red flash</strong> when a form ends or changes and takes back the health it gave.</li>
<li><strong>With shaders</strong>, parts of a form are no longer drawn a second time in the sky, and the fog of short sight and of the dark
    and smoke lands hides what it should.</li>
<li><strong>A helmet and an Oni's horns</strong> sit on a hybrid's own head, and Punk Corna Dio no longer makes the horns three times too
    big.</li>
<li><strong>A player saved in a form with a long body</strong> (Missing's Anaconda, King Cobra, Caterpillar and Seiryu) keeps their whole
    combat bar, and is back in their normal body when they log in. They could lose every ability placed after the form, and
    stay stuck in it.</li>
<li><strong>A long body met on the way can be hit again.</strong> A player who logged in near one, or came back to it, hit nothing.</li>
<li><strong>The combat bar keeps its abilities</strong> when the server changes which fruits are replaced while someone plays.</li>
<li><strong>An NPC captain loaded from a save</strong> always keeps the abilities of its fruit.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Logia dodge</strong>: <code>LogiaBodyAbility</code> instead of <code>LogiaInvulnerabilityAbility</code>, with <code>DodgeMatters.register</code> on the client
    (families <code>BURNS</code>, <code>FLOWS</code>, <code>GRAINS</code>, <code>CRYSTALS</code>, <code>SPLINTERS</code>, <code>DRIPS</code>, <code>SWALLOWS</code>, <code>SHEETS</code>), or <code>LogiaDodge.declare</code>
    for a class you keep. A Logia that declares nothing does not change.</li>
<li><strong>Rushes and late players</strong>: <code>RushThroughAbility</code> (a rush through everybody, straight or turning, in the air or along the
    ground, with walls that break or stun), <code>AkumaSweep</code>, <code>LateSteps</code>, and <code>LateGame</code> to test them.</li>
<li><strong>Holds</strong>: <code>HoldBudget</code> (one chain of holds, then a respite), <code>Pins</code> (a body nailed where it stands), <code>Suction</code> (a breath
    drawn in), and <code>SwallowedBodies.Spec.struggle</code> / <code>spitFrom</code>.</li>
<li><strong>NPCs</strong>: <code>NpcFlight</code> and <code>ApproachFlightGoal</code> (fight on the ground, fly only to reach a target), <code>HitAndRunGoal</code>,
    <code>HeldMelee</code>.</li>
<li><strong>Ground</strong>: <code>TornColumns</code>, <code>MovedGround</code>, a <code>TornGroundEntity</code> that floats, <code>DrawnGround</code>, <code>GroundMarkEntity</code>, and the block
    tag <code>akumalib:underground/around</code>.</li>
<li><strong>Drawing</strong>: <code>BodyPieces</code> (a body drawn in pieces, a window in a chest), <code>ZoneEffects</code>, <code>LightEffects</code>, <code>FireBrush</code>,
    <code>SheetBrush</code>, <code>GroundLight</code>, and the particles <code>METAL_SPARK</code>, <code>GLOWING_FLAME</code>, <code>GLOWING_GLINT</code> and <code>GLOWING_RING</code>.</li>
<li><strong>Forms</strong>: <code>DataMorphInfo.cameraRise</code> and <code>raisesTail</code>, <code>FormSizes.declareHybrid</code>, <code>WornHead.seat</code>,
    <code>AutoAwakenedForms.keepStats</code>, <code>AkumaHorns.size</code>.</li>
<li><strong>First person</strong>: <code>ArmGestures</code> lays the Haki by default, <code>armGirth</code>, <code>heldItem</code>; <code>FirstPersonLimbs.ownLeg</code> and
    <code>restingLeg</code>; <code>PoseAnimation.Pose.handed</code> and <code>MirroredBody</code> for left-handed bodies.</li>
<li><strong>Other</strong>: <code>HeldKey</code>, <code>HeldInputs.presses</code>, <code>BareHand.strike</code>, <code>AwakenedLines</code>, <code>HealthLost</code>, <code>ChallengeBag</code>,
    <code>FruitReplacements.declareAbility</code>, <code>AkumaAim.withinSized</code>, a <code>ShortSight.apply</code> that shows your own effect, and a
    <code>SquadAbility</code> whose size and return are read for each user.</li>
</ul>
<p>No signature was removed or changed. An addon that uses any of the new pieces declares <code>versionRange = "[7.4.0,)"</code>. Leave the
top of the range open.</p>
</div>

## 7.3.0 for Minecraft 1.21.1 { #v7-3-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-19 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10424298)</small>

<div class="changelog-body" markdown="0">
<p><strong>Wild beasts, new lands and bodies that keep their race.</strong> Six wild creatures come with their spawn eggs, a forest of
blade trees and two new lands join the scorched one, and a long-bodied race keeps its long legs, arms, neck or chest
under a hybrid form. Addons get new pieces for their techniques: travel under the ground, bodies swallowed whole, bodies
that resist cuts, a cut fruit power and a short sight. A couple of server fixes too. It runs on Mine Mine no Mi
0.11.1, out now, and needs it: earlier AkumaLib versions stop at load with 0.11.1.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong> and <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or
newer. JEI, EMI and Curios are optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>New blocks and creatures</strong>: the network protocol stays 28, but the server and every player need the same
version. Update them together.</p>
<p>⚠️ <strong>Mine Mine no Mi 0.11.1 is required</strong>: AkumaLib 7.2.0 and earlier do not load with it, and 7.3.0 does not start
with 0.11.0. Update Mine Mine no Mi, AkumaLib and its addons together, on the server and on every client.</p>
<p>⚠️ <strong>The published addons for 1.21.1</strong> (Missing Missing no Mi 9.1.0, Race Race no Mi 1.0.0, Sky Island 1.1.0, Impel
Down 0.2.0, InoFruits 4.0.1, Awaken Path 2.4.0) run on it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Six wild beasts</strong>, each with its spawn egg in the Spawn Eggs tab: the <strong>Sphinx</strong> (claw, charge, ground slam, with a
  boss bar), the <strong>Basilisk</strong> (bite, tail whip, cry, with a boss bar), the <strong>Manticore</strong> (claw and pounce, in packs, and
  it talks), the <strong>venomous spider</strong> (bite and leap, Poison I), the <strong>puzzle scorpion</strong> (pincers and a Poison II sting;
  scorpions join into a centipede) and the <strong>white wolf</strong> (bite and leap, in packs). A wild beast takes the spot it is
  set down on as its home, hunts around it, answers whoever strikes it and goes for players in Survival or Adventure,
  never on Peaceful. Its moves grow with its size. No biome spawns them by itself: an addon, a datapack or a spawn egg
  puts them in the world.</li>
<li><strong>Blade trees</strong>: the Blade Log and the Blade Leaves, in the Natural Blocks tab after the cherry tree. The leaves have no
  collision, but they slow and cut a body that moves through them, like a sweet berry bush; only shears collect them.</li>
<li><strong>A darkness land and a smoke land</strong>, seen in game once an addon uses them: three darkness grounds (Darkness Ground,
  Deep Darkness and Swallowing Darkness, slowly rippling, the last one whirling), a Blackened Log, a near-black land with
  rising dark smoke, and a grey land of falling white ash and smouldering sounds. Neither has rain. Both come back as they
  were when the power ends, or stay for good, like the scorched land.</li>
<li><strong>Thick fog in a land</strong>: the smoke land ends the view at 24 blocks and the darkness land at 16. The fog eases in and
  out over a second as you walk in or out, so the edge of a land is no wall. A datapack can give such a fog to any biome.</li>
<li><strong>A long body keeps its race under a hybrid form</strong>: a Longleg keeps his long legs, a Longarm his long arms, a
  Snakeneck his neck and a Buccaneer his broad chest in a hybrid that is a man with additions (wings, a flower, a shell,
  horns), and the additions sit on the real limbs. A size form (Deka, Gigant, Mini and the like) makes the same body
  bigger or smaller: a Longleg in Deka is a big Longleg. Race marks (wings, antennae, ears, fins, tails) stay under such
  a form unless the form covers that spot itself. A whole beast keeps its own body, as before.</li>
<li><strong>A fruit's tooltip shows its own kit only</strong>: techniques that a fruit unlocks through Rokushiki or Haki can now stay off
  its tooltip in the inventory, as awakened techniques already did. An addon chooses which.</li>
<li><strong>Drinks from other mods can make you drunk</strong>: a datapack adds them to the item tag <code>akumalib:makes_drunk</code>, and
  finishing one gives Mine Mine no Mi's Drunk, the same way its sake does (a drink that already makes drunk counts once).</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Mine Mine no Mi 0.11.1</strong>: AkumaLib runs on it and requires it. The fixes that 0.11.1 now makes itself are left to
  it: a thrown item (the bandit leader&#39;s knife) no longer crashes, a dedicated server starts with the base mod alone,
  large ships come in their biomes, and a Logia takes the void and <code>/kill</code>. The server option <code>fixLogiaAbsoluteDamage</code>
  is gone with that last fix.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Changing worlds</strong> (the Marines' prison, a pocket world, an addon's dimension) no longer makes the server load the
  ground at your old position in the new world.</li>
<li><strong>An NPC post</strong> (a camp, a ship, a guard post) no longer brings one extra NPC when one of its people was taken to
  another world for a while; the one who comes back is still one of its people.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Underground</strong>: <code>BurrowAbility</code>, a technique that passes under the ground hidden (<code>Mode.PASS</code>) or digs a real tunnel
  (<code>Mode.DIG</code>). The ground is a block tag (<code>akumalib:underground/soft</code>, <code>/hard</code>, <code>/never</code>). Size, protected areas, claims
  and <code>npcAbilityGriefing</code> are followed, NPCs come up under their target.</li>
<li><strong>Swallowed bodies</strong>: <code>SwallowedBodies.swallow(owner, body, Spec)</code> carries a player, creature or NPC inside a body,
  hidden, with an optional blindness, crush or fruit cut, a time limit per kind, a size limit, <code>spit</code> / <code>free</code>, and an
  automatic release when the owner dies, leaves or the server stops.</li>
<li><strong>Bodies that resist cuts</strong>: <code>CutResistantBody.hold(body, Guard.of(share), ticks)</code>; Armament Haki or a heavy cut gets
  through, <code>BodyCutEvent</code> tells. New item tag <code>akumalib:blades</code> (swords and axes).</li>
<li><strong>A weapon in hand on any tag</strong>: <code>WeaponTechniques.requires(entity, refused, tags...)</code> and <code>handsHolding(...)</code>, with
  the refusal "You need a sword or an axe in hand!".</li>
<li><strong>Power cut</strong>: <code>AkumaStates.POWER_CUT</code> (sea water, kairoseki, Kurouzu, unconscious, the new effect
  <code>akumalib:nullified</code>) and <code>AkumaStates.cutPower(entity, ticks)</code>.</li>
<li><strong>Short sight</strong>: <code>ShortSight.apply(body, blocks, ticks[, observationPierces])</code>, the effects <code>akumalib:short_sight</code> and
  <code>akumalib:pierceable_short_sight</code>; a player sees a fog and nothing beyond, a mob drops a target beyond it.</li>
<li><strong>Lands and fog</strong>: the land biomes <code>akumalib:darkness_land</code> and <code>akumalib:smoke_land</code> for <code>LogiaTerrainSpread</code> (the
  smoke land may turn only the biome), and the synced data map <code>akumalib:fog</code>
  (<code>data/&lt;ns&gt;/data_maps/worldgen/biome/fog.json</code>, <code>{"end": 24, "start": 0.25}</code>, <code>start</code> optional). A fog that ends past
  the view distance now ends at it instead of vanishing.</li>
<li><strong>Recreated fruits</strong>: a recreated fruit stands for its original in the base mod's second-fruit option too (eating it,
  the kit kept beside the main fruit, One Fruit per World, <code>/removedf</code>, the character screen).</li>
<li><strong>Wild beasts</strong>: <code>akumalib:sphinx</code>, <code>basilisk</code>, <code>manticore</code>, <code>venomous_spider</code>, <code>puzzle_scorpion</code>, <code>white_wolf</code>; an
  addon keeps its own with a <code>BeastKeeper</code>, and <code>WildBeast.renameSavedKey</code> reads old saved ids.</li>
<li><strong>Blade trees</strong>: the blocks <code>akumalib:blade_log</code> and <code>akumalib:blade_leaves</code>, <code>BladeForest</code> (a whole forest from a seed)
  and the feature <code>akumalib:blade_tree</code>.</li>
<li><strong>Shared moves</strong>: <code>LeapStrikeAbility</code> (a leap onto a foe, then a strike) with <code>AkumaMotion.launch</code>, and
  <code>ParticleBursts.discharge</code> / <code>dischargePath</code>, a small lightning sized by its user.</li>
<li><strong>Bodies and forms</strong>: <code>DataMorphInfo.keepsBody()</code> / <code>AkumaBody.keptUnder(...)</code> (a hybrid that keeps the race body),
  <code>covers(Cover...)</code> (a spot the form takes from the race marks), <code>AkumaBody.bodyKept</code>, <code>LongBodies.kept</code>.</li>
<li><strong>Other</strong>: <code>SecretAbilities.mark</code> (a technique kept off its fruit's tooltip), <code>OutfitPiece</code> takes an optional texture
  sheet shared by several pieces, <code>AkumaDimensionTravel</code> clears the old floor on every move.</li>
</ul>
<p>No API signature was removed or changed (the dedicated-server patch and the <code>fixLogiaAbsoluteDamage</code> option were
internal). An addon that uses any of the new pieces declares <code>versionRange = "[7.3.0,)"</code>.
Leave the top of the range open.</p>
</div>

## 7.2.0 for Minecraft 1.21.1 { #v7-2-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-16 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10358713)</small>

<div class="changelog-body" markdown="0">
<p><strong>Recreated fruits, springs, a scorched land and stronger NPC masters.</strong> An addon can now remake one of Mine Mine no
Mi's fruits as a fruit of its own: AkumaLib hides the original everywhere and turns it into the new one, and a server
keeps any original it prefers. Art teachers come through the base mod's trainers, a rare master knows Rokuogan, a
Zoan NPC awakens its forms, and a few crashes are gone. Every published addon keeps running on it.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong> and <strong>Mine Mine no Mi 1.21.1-0.11.0</strong> or
newer. JEI, EMI and Curios are optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>The network protocol is now 28</strong>: a 7.1.0 game cannot join a 7.2.0 server, nor the other way round. Update the
server and every player together.</p>
<p>⚠️ <strong>The published addons for 1.21.1</strong> (Missing Missing no Mi 9.1.0, Race Race no Mi 1.0.0, Sky Island 1.1.0, Impel
Down 0.2.0, InoFruits 4.0.1, Awaken Path 2.4.0) run on it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Recreated fruits</strong>: an addon can remake one of the base mod's fruits as a fruit of its own. The original is then
  taken out of the fruit boxes, the chests, the creative tab, JEI and EMI, the NPCs' draws, the <code>/fruits</code> register and
  the commands, and the new fruit takes its place. A player who ate the original gets the new one at login with its
  techniques; an original fruit in an inventory, a chest or on the ground turns into the new one; One Fruit per World
  follows; a failed SMILE of that Zoan keeps its form. A server can keep any original instead (see below).</li>
<li><strong>Art teachers come with the base mod's trainers</strong>: the trainer spawner brings a teacher of a taught art (Rokushiki,
  Fish-Man Karate) one time in two, with the base mod's own timer, chance and limit. A teacher no longer appears in
  water, and a player deep underground no longer gets a new teacher at every visit.</li>
<li><strong>Rokuogan, the master's technique</strong>: a captain or notorious NPC that knows all the Rokushiki it can learn has a
  chance to know Rokuogan too (about 1 captain in 100, 1 notorious NPC in 25).</li>
<li><strong>Zoan NPCs awaken</strong>: an NPC whose Zoan fruit is awakened takes its awakened forms as a player does, body, stats and
  smoke. The awakening smoke follows a body that lowers its pose.</li>
<li><strong>A Zoan NPC lets go of a target that runs away</strong>: past 64 blocks, it drops the form it held for the fight.</li>
<li><strong>New pieces for the addons' techniques</strong>, seen in game once an addon uses them: a scorched land (charred ground,
  ash, glowing embers, charred trees, a smoky orange sky, ash falling in the air), a flame left on the ground that
  never spreads and spares its owner, springs that bounce a body off floors, walls and ceilings, and guard breaks that
  stop a raised guard (Tekkai and the like) and put a raised shield on its cooldown, as an axe does.</li>
<li><strong>Base mod women</strong> now wear every women's haircut, long hair down the back about two times in three.</li>
<li><strong>NPCs can wear a piece in any Curios slot</strong>: a marine with a cigar shows it.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Profession XP boosts</strong> now count on small gains: +10 % on 3 XP gives the extra point three times in ten, instead of
  never.</li>
<li><strong>Impel Down's jailers, prisoners and chiefs</strong>, and any NPC given the Rokushiki, wait the slower NPC cooldowns of the
  Six Powers, as captains already did.</li>
<li><strong>A full form drawn as a hybrid</strong> (a beast-man on a whole model) counts as a man's size for damage and reach.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>A server crash</strong> when a mob died while a fruit was hidden.</li>
<li><strong>The Marines' prison</strong>: a world border far from the prison no longer kills its prisoners in their cells.</li>
<li><strong>Size on other screens</strong>: an NPC's full form is drawn at its real size on every player's screen, not a man's size.</li>
<li><strong>A sleeping NPC singer</strong> (Uta Uta no Mi) is no longer taken away by its spawn post while its listener dreams.</li>
<li><strong>Ope Ope's Mes</strong> spares the holder of a straw doll made by a recreated fruit, as it spares the base one's.</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>akumalib-server.toml</code></strong>:</li>
<li><code>replacedFruits.keptFruits</code>: a list of fruit ids. When an addon recreates a fruit, the recreated one is used by
    default; put the original's id here (for example <code>"mineminenomi:kame_kame_no_mi"</code>) to keep the original instead,
    and the recreated fruit is then the one hidden and converted. Read when the server starts.</li>
<li><code>npcRokuoganChance</code> (default 20, in %): the chance that a master NPC knows Rokuogan. <code>0</code> turns it off.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Recreated fruits</strong>: <code>FruitReplacements</code> (<code>declare</code>, <code>replacedBy</code>, <code>is</code>, <code>live</code>, <code>isHidden</code>, <code>convert</code>,
  <code>declareItem</code> / <code>standsFor</code> for an item the base mod checks by name).</li>
<li><strong>Bodies and forms</strong>: <code>RecolouredSkins.onBareSkin</code> (a matter on the bare skin only) and <code>RecolouredSkins.painted</code> (a
  whole skin painted over), first-person Haki on a grafted arm, the base mod's coats on a broad chest,
  <code>FormSizes.asMan</code>, <code>AutoAwakenedForms.raiseReach</code>, <code>AwakenSmoke.drop</code>, <code>FormHold.foe(mob, last, blocks)</code>.</li>
<li><strong>Techniques</strong>: <code>Springs</code> and <code>SpringBounceEvent</code>, <code>GuardBreaks.breakGuard</code> and <code>GuardBreakEvent</code>,
  <code>SixPowersTechniques</code> (a fruit's own versions of the Six Powers), <code>SolidPanelEntity</code> and new <code>WallAbility</code> hooks
  (life, cooldown, ALT mode, animation), <code>StillFlames</code>, <code>AkumaUseChecks.ON_GROUND</code>.</li>
<li><strong>World</strong>: <code>AkumaFootprints</code> (worldgen features of several addons avoid each other), <code>BlockWrites</code> takes several
  watchers, <code>AkumaRoom.getsOut</code>, <code>WalkOntoGoal</code>, <code>SpawnPost.hold</code>, <code>NpcCurios</code>.</li>
<li><strong>Traits</strong>: <code>AkumaTraits.share</code> and <code>Trait.moment</code> (a stat that counts only at a moment, with its own period).</li>
<li><strong>Tests</strong>: public <code>TestPlayers</code> for an addon's game tests. <strong>Other</strong>: <code>AkumaAmounts.roundByChance</code>.</li>
<li><strong>Art teachers</strong>: <code>ArtTeachers.visit(type, where)</code>; the four-argument <code>visit</code> is deprecated (its chance and radius
  are no longer read), and <code>ArtTeachers.visitNow</code>, which no published addon used, is removed with the teachers' own
  loop.</li>
</ul>
<p>An addon that uses any of the new pieces declares <code>versionRange = "[7.2.0,)"</code>. Leave the top of the range open.</p>
</div>

## 7.1.0 for Minecraft 1.21.1: beta { #v7-1-0-1-21-1 }

<small>Beta for Minecraft 1.21.1 (NeoForge), 2026-12-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10216390)</small>

<div class="changelog-body" markdown="0">
<p><strong>AkumaLib comes to Minecraft 1.21.1 and NeoForge.</strong> This is AkumaLib 7.1.0, the same version as on 1.20.1, rebuilt
for the 1.21.1 port of Mine Mine no Mi. It carries the same content as 7.1.0 on 1.20.1, plus the fixes the base mod's
1.21.1 port needed. It is a <strong>beta</strong>: please report what goes wrong.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong> and <strong>Mine Mine no Mi 1.21.1-0.11.0</strong> or
newer. JEI, EMI and Curios are optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Start a new world.</strong> A 1.20.1 world is not converted: the 1.21.1 line starts on new worlds.</p>
<p>⚠️ <strong>Update every addon together.</strong> On 1.21.1, Missing Missing no Mi 9.1.0, Race Race no Mi 1.0.0, Sky Island
1.1.0, Impel Down 0.2.0, InoFruits 4.0.1 and Awaken Path 2.4.0 run on this AkumaLib. Awaken Awaken no Mi stays on
1.20.1, and Cruise Cruise no Mi is not ported yet.</p>
<hr />
<h2>What is different from 1.20.1</h2>
<ul>
<li><strong>No Valkyrien Skies.</strong> Valkyrien Skies has no 1.21.1 version yet, so nothing works with it on this line.</li>
<li><strong>Hasshoken and Ryusoken are gone.</strong> The base mod's 1.21.1 version no longer has the unfinished Hasshoken and
  sword-style techniques, so AkumaLib's fixes for them went with them.</li>
<li><strong>Armour counts twice, as in 1.21.</strong> On 1.21 the game's own armour lowers a blow first, then the base mod takes off
  its own protection. A body with 10 armour points takes about 20 % less than on 1.20.1. This is the 1.21 calculation,
  kept as it is.</li>
<li><strong>Knockback follows 1.21.</strong> A blow pushes its target away from what hit it: a projectile pushes along its flight, a
  summon that strikes from behind pushes towards its master. On 1.20.1 the push always went away from the attacker.</li>
<li><strong>Changing form keeps your share of health.</strong> Entering a form, leaving it, going straight from one form to another,
  with or without a size change: at 75 % health you stay at 75 %. Leaving a kept form and joining a world in a grown
  form give your share back too.</li>
<li><strong>A rider's seat grows with the rider.</strong> A giant sitting on a mount sits lower, by the length of his seated body.</li>
<li><strong>The base mod's land structures keep off the water.</strong> Bandit camps, forts and houses, marine bases and watch
  towers, the trainers' buildings and the tavern no longer stand on a lake or half in the sea: they move up to 32
  blocks to firm ground. <code>/locate</code> and maps point where they really stand.</li>
</ul>
<h2>Base mod fixes</h2>
<p>The base mod's 1.21.1 port lost some of what worked on 1.20.1. AkumaLib puts it back. Each fix has its switch in the
<code>baseModFixes</code> section of <code>akumalib-server.toml</code>, on by default.</p>
<ul>
<li><strong>Vanishing works again.</strong> Kyubi's Vanish, Suke's and Doa's invisibility hide the body again, and Doa leaves no
  sprint trail.</li>
<li><strong>Handcuffs</strong>: a blow wears them down, a key opens them, and nobody gets a second pair. They are drawn on the body
  again, the kairoseki ones with their own look.</li>
<li><strong>Nets</strong>: a blow wears a net down, and a second net thrown at someone already caught falls as an item.</li>
<li><strong>Leads</strong>: only a handcuffed player can be put on a lead, and he stays on it.</li>
<li><strong>Bound bodies</strong>: an NPC with bound hands uses no technique, an unconscious body has its abilities off, and a body
  held by a net, ice or a grab keeps its facing and its limbs still.</li>
<li><strong>Effects that hang on their kind work again</strong>: smoke caught by touch reaches a rider, Noro's slowness slows swings,
  the Mummy virus and Ice Oni spread, screen colours and textures (unconscious, ice, nets) show in first person,
  quests count a cured effect, Haoshoku Haki shortens what it weakens, Koro leaves what cannot be taken off.</li>
<li><strong>Riding NPCs</strong>: whoever rides a base mod NPC sits on top of it, and an NPC sits on a mount as a player does.</li>
<li><strong>Your technique bar after a death</strong>: it comes back with its cooldowns.</li>
<li><strong>Passing through blocks</strong>: Pass Through and the techniques that cross walls go through them again.</li>
<li><strong>Cola</strong>: a cola or an ultra cola quenches dehydration again, and eating while dehydrated no longer throws an error.</li>
<li><strong>NPC outfits</strong>: dressed NPCs show their clothes in their colours again, and the dye recipe takes outfit pieces.</li>
<li><strong>Doriki after a reload</strong>: an NPC or a boss loaded from the save keeps its Doriki, fighting style, faction, fruit
  and techniques.</li>
<li><strong>Clima-Tact</strong>: a Clima-Tact holding weather balls saves and syncs without an error, and a copy no longer shares its
  charges.</li>
<li><strong>Projectiles</strong>: a projectile whose owner is gone or in another dimension no longer breaks on the client (it could
  disconnect a player).</li>
<li><strong>A dedicated server starts.</strong> With the base mod 1.21.1-0.11.0 alone, a dedicated server stopped while loading, on client code. It now starts, and players can join it. This fix has no switch: the server needs it to start.</li>
<li><strong>A bandit captain without a knife</strong> no longer stops the server.</li>
<li><strong>A full form on fire</strong> draws its flames instead of crashing.</li>
</ul>
</div>

## 7.1.0 { #v7-1-0 }

<small>Released 2026-12-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/10137430)</small>

<div class="changelog-body" markdown="0">
<p><strong>NPCs with a Devil Fruit you can read and want to beat, smoother transformations, and the shared pieces of Race Race
no Mi 1.0.0, Missing Missing no Mi 9.1.0, Sky Island 1.1.0 and Impel Down 0.2.0.</strong> A fruit user NPC now
shows a faint aura of its fruit's type, takes a breath before its heavy techniques and pays more for the kill. Changing
form no longer pops from one size to the other. Women walk among the base mod's fighters. The taught arts (Rokushiki,
Fish-Man Karate), the Logia lands of the awakenings and the dyeable outfits come from here. No signature was removed
or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is now 26</strong>: a 7.0.0 or older game cannot join a 7.1.0 server, nor the other way round.
Update the server and every player together.</p>
<p>⚠️ <strong>Race Race no Mi 1.0.0, Missing Missing no Mi 9.1.0, Sky Island 1.1.0 and Impel Down 0.2.0 need AkumaLib
7.1.0 or newer.</strong> The other published addons (Cruise Cruise no Mi, Awaken Awaken no Mi, Awaken Path, InoFruits) run on
it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>NPCs with a Devil Fruit, readable fights</strong>:</li>
<li>A mob or an NPC that has eaten a Devil Fruit (or a SMILE) shows it before the fight: a few faint particles around
    it, in its fruit type's colour (Logia, Paramecia, Zoan). Never which fruit. Players never show it.</li>
<li>Before a heavy technique (an area, a leap, a dive from above) it stops, faces you, holds its arms out, with sparks
    and a sound, for half a second: time to dodge.</li>
<li>Its techniques wait 1.5 times a player's cooldown, and at least 2 seconds pass between two of them.</li>
<li>It is worth the fight: the Doriki, belly and bounty the base mod gives for the kill are doubled for a wooden box
    fruit, tripled for an iron box fruit and quadrupled for a golden box fruit. The fruit is never dropped.</li>
<li>It keeps out of water: it waits on the shore or uses what it can throw, heads straight for dry ground if it falls
    in, and a flying one lands on dry ground only (a ship's deck counts).</li>
<li><strong>Transformations ease in</strong>: going into a form or out of it, the body and the model grow or shrink over a short time
  (three quarters of a second for a full form, a quarter for a partial one) with particles of the form's colour.
  Meanwhile you can move but not strike nor use a technique. The form itself is on at once, as before.</li>
<li><strong>Women among the base mod's fighters</strong>: one new generic fighter in five (grunts, brutes, snipers, captains,
  notorious NPCs) of the pirates, Marines, bandits and revolutionaries is a woman, with her own face and hair over her
  skin's clothes. A notorious woman without a wanted poster takes a woman's name. NPCs already in a world stay as they
  are; bosses, traders and trainers are never drawn.</li>
<li><strong>Taught arts</strong>: the base of Race Race no Mi's Rokushiki and Fish-Man Karate. A teacher NPC, a trial, one mark per
  art, the techniques of the art in the abilities tree, and each technique's uses counted (a node may ask for a number
  of uses, shown as it goes: "Tekkai 37/100").</li>
<li><strong>The character screen has a Race plank</strong>, beside Professions and Titles: your race and sub-race, size, bonuses and
  passives, your lineage traits (born or grafted) and the arts you know, with each counted technique's uses.</li>
<li><strong>The creator book</strong> no longer cuts a text silently: a line that does not fit ends on "...", and the whole text
  shows when the mouse is over it.</li>
<li><strong>Logia lands</strong>: the awakened Logia of Missing Missing no Mi 9.1.0 turn the land around them into their own blocks
  and biomes, in tiers, the whole relief and the trees included. Their blocks and biomes come from here.</li>
<li><strong>Dragon Number Thirteen</strong> remade: a heavy body on four legs, bat wings, a big low head and a curved tail.</li>
<li><strong>New looks</strong>: three more women's haircuts and a long beard for generated people; the Oni's five new horns, four new
  tails and seven noses for the Tontatta; the Kuja's snake worn over the body; a third eye painted in the skin; a neck
  that bends and knees on long legs; the Tontatta tail and the Lunarian wings redrawn in Minecraft's style.</li>
<li><strong>A prisoner sees the time left</strong> of his sentence in red in the action bar.</li>
<li><strong>Mounts</strong>: a race up to 2.125 times a man's size can still ride (before: 2), for the Half Giant and the Buccaneers
  at the top of their slider.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>An awakened fruit's bare-handed blows</strong> get the awakened x1.5 too (an awakened Bari Bari's Pistol hit as a fruit
  not awakened), and the Punch Damage line shows it in green.</li>
<li><strong>The base mod's Art of Weather techniques</strong> (Weather Ball, Weather Egg, Gust Sword, the tempos) accept any weapon in
  the <code>mineminenomi:clima_tacts</code> item tag, not only its three Clima-Tacts.</li>
<li><strong>On a lagging server</strong> a lasting technique or a charge now runs at the world's pace: before, a technique of 3
  seconds could end in barely more than one and lose half its blows. Cooldowns keep the real time.</li>
<li><strong>NPC weapon techniques</strong> (jailers, Marine chiefs) no longer wait 1.5 times longer on top of their own NPC cooldown.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Tornadoes</strong> no longer tear out bedrock, end portal frames or spawners, nor empty chests, and respect protected
  areas block by block. Only living bodies are hurt by their touch.</li>
<li><strong>Big forms</strong> stop rising under the first block above them: no more going through a roof or the Nether's bedrock.
  A hybrid wider than a man stands up beside a block instead of staying bent.</li>
<li><strong>Dashes</strong>: the camera is no longer stuck after a feint.</li>
<li><strong>Random teleports</strong> no longer land on the Nether's roof or in the End's void, and do nothing if the body changed
  world meanwhile.</li>
<li><strong>Temporary land</strong>: the ground comes back after its chunk was unloaded and loaded again, and when two zones overlap.</li>
<li><strong>Talents</strong> are cleared properly (with their techniques) at a change of profession, at a death that costs all XP and
  after a <code>/reload</code>.</li>
<li><strong>Merfolk tails</strong>: a wide player model no longer gets a merfolk's shrunk legs after a slim player was drawn.</li>
<li><strong>A tooltip crash</strong> (Kami-e for a human) and a dozen small fixes: carries cut short, an NPC's temporary blocks left
  behind when it leaves, leaks on long servers.</li>
<li><strong>French</strong>: the base mod's races, factions and fighting styles have their French names; the creator book's sub-race
  short names start with a capital.</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>akumalib-server.toml</code></strong>:</li>
<li><code>npcFruitUsers</code>: <code>npcFruitAura</code> (true), <code>npcFruitDorikiTier1/2/3</code>, <code>npcFruitBellyTier1/2/3</code>,
    <code>npcFruitBountyTier1/2/3</code> (2, 3, 4: what the kill reward is multiplied by).</li>
<li><code>npcPacing</code>: <code>npcCooldownMultiplier</code> (1.5), <code>npcWindUpTicks</code> (10, 20 ticks = 1 s, 0: none), <code>npcAbilityGapTicks</code>
    (40).</li>
<li><code>morphTransitions</code>: <code>morphTransitions</code> (true; false: forms change in one tick, as in the base mod). Durations by
    form in the data pack <code>data/&lt;namespace&gt;/akumalib/morph_transitions</code>.</li>
<li><code>awakenedFruits</code>: <code>logiaAwakeningTerrain</code> (<code>PERMANENT</code>, <code>TEMPORARY</code> or <code>OFF</code>: what an awakened Logia's land
    leaves behind; <code>OFF</code> refuses the technique) and <code>logiaAwakeningTerrainFruits</code> (one fruit's own mode, for example
    <code>["inomissing:mori_mori_no_mi=TEMPORARY"]</code>).</li>
<li><code>baseModFixes</code>: <code>fixClimaTactTag</code> and <code>fixLateServerTechniques</code> (both true).</li>
<li><strong><code>/akumalib art grant &lt;player&gt; &lt;art&gt;</code></strong> and <strong><code>/akumalib art revoke &lt;player&gt; &lt;art&gt;</code></strong> (operators) give or take an
  art's mark without the trial.</li>
<li>Data lists <code>akumalib:npc_wind_up</code> and <code>akumalib:npc_no_wind_up</code> force or spare an NPC technique's wind-up, and
  <code>akumalib:npc_no_gap</code> spares an ability the gap between an NPC's techniques (a take-off that the technique from the
  air follows at once: Missing's Float, then Vise); the share
  of women is the data pack <code>npc_kinds</code>, by faction.</li>
<li>A server whose <code>akumalib-server.toml</code> still holds a mount size of 2.0 keeps it until the value is changed or the file
  deleted.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Arts</strong>: <code>Art</code>, <code>Art.Builder</code> (<code>mastery()</code>, an extra node condition on a base mod technique), <code>Arts</code> (<code>teach</code>,
  <code>forget</code>), <code>ArtTeachers</code>, <code>ArtTrialQuest</code>: a taught art with its teacher, trial, mark and counted uses.</li>
<li><strong>Second fruits</strong>: <code>SecondFruits</code>, a second Devil Fruit beside the main one (two powers at most), a SMILE included,
  its forms, colours, kit and awakening read from it.</li>
<li><strong>Logia lands</strong>: <code>LogiaTerrainSpread</code>, <code>LogiaTerrain</code>, <code>LogiaTerrainLand</code>, <code>LogiaTerrainTiers</code>, <code>AkumaBlocks</code>,
  <code>AkumaBiomes</code>, <code>NaturalTrees</code>, <code>StructureFootprints</code>.</li>
<li><strong>Outfits</strong>: <code>OutfitItem</code>, <code>Outfits</code>, <code>OutfitModels</code>, <code>OutfitPiece</code>: dyeable worn clothes, layer by layer, for addons.</li>
<li><strong>NPCs</strong>: <code>AkumaNpcKinds</code>, <code>NpcPacing</code>, <code>FactionRules</code>, <code>NpcStrength</code>, <code>StrikeMarks</code>.</li>
<li><strong>Bodies</strong>: <code>AkumaSnakes</code> (and <code>SnakeScarfModel</code>, <code>SnakeChain</code>), <code>AkumaThirdEyes</code>, <code>SkinMarks</code>, <code>AkumaBody.neck</code>,
  <code>PoseTracks.neck</code> and <code>PoseTracks.knee</code>; <code>AkumaDials</code> (a race's dial mastery for an addon's own dials).</li>
<li><strong>Fights</strong>: <code>BlowPushes</code> (a blow's push multiplied for the tick it lands), <code>ParticleBursts</code> (one particle with its own
  motion, a point on the body), <code>SpentShot</code>, <code>HakiCost.pauseRestWhile</code>, <code>AkumaAim.isAlly</code>.</li>
<li><strong>Races</strong>: an entry of an <code>akumalib/races</code> file may be optional (<code>{"id": ..., "required": false}</code>).</li>
</ul>
<p>An addon that uses any of the new pieces declares <code>versionRange = "[7.1.0,)"</code>. Leave the top of the range open.</p>
</div>

## 7.0.0 { #v7-0-0 }

<small>Released 2026-12-06 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9972608)</small>

<div class="changelog-body" markdown="0">
<p><strong>Coloured forms, fitted fins and capes, names over big bodies, and the shared pieces of Missing Missing no Mi 9.0.0's
awakenings.</strong> An operator can colour a player's Zoan form part by part, seen by everyone. Fishmen's fins no longer go
through the head, capes fit a broad chest, a name over a big or small body keeps a man's letters, and racial looks
(horns, dwarf tails and noses, mink kinds and fur) are now rolled from the player and the world. A man at normal size
plays exactly as before. No signature was removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is now 24</strong>: a 6.9.1 or older game cannot join a 7.0.0 server, nor the other way round.
Update the server and every player together.</p>
<p>⚠️ <strong>Racial looks change once.</strong> Horns, dwarf tails and noses, mink kinds and mink fur colours are now picked from the
player's UUID and the world's seed: at this update, existing players and NPCs get new ones, once. From then on a look
stays the same in that world, and the same player can look different from one world or server to another. Nothing
else of a character changes (no stat depends on these looks).</p>
<p>⚠️ <strong>Missing Missing no Mi 9.0.0 needs AkumaLib 7.0.0 or newer.</strong> The other published addons run on it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Colour a player's form</strong>: <code>/akumalib tint</code> colours a player's Zoan form or morph the way a successful SMILE is
  coloured, seen by everyone and kept through death and logout until cleared. One colour per part (<code>head</code>, <code>horns</code>,
  <code>ears</code>, <code>neck</code>, <code>body</code>, <code>arms</code>, <code>legs</code>, <code>tail</code>, <code>wings</code>), as a colour that keeps the shading, an overlay, or a
  gradient from a dark colour to a light one (a black form with a light belly). Minecraft's 16 dyes and six One Piece
  colours (<code>momonosuke</code>, <code>kaido</code>, <code>marco</code>, <code>haki</code>, <code>gear5</code>, <code>lucci</code>) come by name. Operators only by default.
  <code>/akumalib tint set &lt;targets&gt; #RRGGBB [opacity] [multiply|overlay] [parts]
  /akumalib tint set &lt;targets&gt; #DARK #LIGHT [opacity] [gradient] [parts]
  /akumalib tint clear &lt;targets&gt; [parts]
  /akumalib tint show &lt;target&gt;</code></li>
<li><strong>A SMILE success's hybrid arm</strong> in first person now shows the SMILE's colours too.</li>
<li><strong>Names over big and small bodies</strong>: a name keeps a man's letters at every size, and floats just over the head
  instead of far above a giant or inside a small body. A man's name does not move.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Fishmen's dorsal fin</strong> (Saw-shark, Garfish, Wotan, Whale Shark, Hammerhead) no longer goes through the back of the
  head: it starts lower down the back and sweeps toward the feet.</li>
<li><strong>Capes and back items in Curios</strong> follow a broad chest (Whale Shark, Buccaneers): the captain's cape no longer
  vanishes inside the back, and drums and bags sit on it.</li>
<li><strong>Marine recruiters</strong> no longer pile up at a base's front desk when the floor under them is gone: a desk has one
  recruiter, who comes back to it, and the old doubles are cleaned on a visit. A recruiter put by a command or an egg
  from this version on is never removed.</li>
<li><strong>Hair colour</strong>: a hat drawn on the skin is no longer taken for the hair (dyed hair, the Tontatta tail, the mink
  mane); a bald Tontatta's tail takes its brows, beard or skin instead of a fixed brown.</li>
<li><strong>A full form seen as a man</strong>: in first person with an item in hand, your Zoan's full form was drawn as a plain man
  in the inventory's picture of you and by cameras detached from your eyes (Missing Missing no Mi's Cerberus and
  others). It now shows the form. Third person was never affected.</li>
<li><strong>A shared cooldown lost at login</strong>: abilities that share one cooldown (Nami's Thunder Ball and Cool Ball, Missing
  Missing no Mi's Ami Ami nets) were all free again after a login, a respawn or a return from the End while one of
  them was cooling down. They stay locked until it ends.</li>
<li><strong>Devil Fruit boxes</strong>: a fruit a data pack takes out of a box no longer comes back through another mod's loot
  changes.</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>akumalib-server.toml</code></strong>, section <code>formTint</code>: <code>formTintPermission</code> (2, the level <code>/akumalib tint</code> asks for) and
  <code>formTintSelf</code> (false; true lets a player below that level tint their own form).</li>
<li><strong><code>/akumalib</code></strong> no longer asks level 2 as a whole: each of its commands asks for its own level, the same as before,
  so that <code>tint</code> can follow the switches above.</li>
<li><strong>Servers with <code>spawn-animals=false</code></strong> keep a technique's summoned ally that an addon marks as such; real animals
  are still removed.</li>
<li>The recruiters' desks are kept in <code>data/akumalib_desk_recruiters.dat</code>. The shared cooldown fix follows <code>fixSaveLoad</code>
  (<code>akumalib-server.toml</code>), the full form fix <code>fixClientState</code> (<code>akumalib-client.toml</code>), in the section
  <code>baseModFixes</code>.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Blocks</strong>: <code>TemporaryBlocks.Group.swap</code> (turn a block into another for a while, given back with the group,
  <code>swapSize</code>); every group now gives its blocks back as soon as their chunk unloads.</li>
<li><strong>Flight</strong>: <code>AkumaMotion.restartFloatingCount</code>, for a technique that keeps its user in the air longer than a server
  without flight allows.</li>
<li><strong>Bodies and fights</strong>: <code>SummonedAlly</code>, <code>MistakenEnemies</code> (a rule that makes two bodies enemies whatever their sides),
  <code>AwakenedParts.swap</code> (a model part the awakening changes), <code>TornadoModel</code> (layer <code>akumalib:tornado#main</code>) and
  <code>TornadoEntity.stirsSurroundings</code>.</li>
<li><strong>Looks</strong>: <code>AkumaRolls</code> (<code>pick</code>, <code>chance</code>: one roll on UUID, salt and world seed); <code>AkumaHorns</code>, <code>AkumaDwarves</code>,
  <code>AkumaMinks</code> take a <code>LivingEntity</code> (the <code>UUID</code> forms stay). <code>SkinTones.hairOrFaceColour</code>,
  <code>RecolouredSkins.hairOrFaceColour</code>. <code>SmileColours.texture</code> takes the model drawn (the two-value form stays).</li>
<li><strong>Boxes</strong>: a <code>dfboxes</code> removal now holds against loot modifiers; a data pack lifts it by overriding the removing file
  with <code>"pools": []</code>.</li>
</ul>
<p>An addon that uses any of the new pieces declares <code>versionRange = "[7.0.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.9.1 { #v6-9-1 }

<small>Released 2026-11-24 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9800167)</small>

<div class="changelog-body" markdown="0">
<p><strong>A crash in the creator book fixed.</strong> Opening the tooltip of some techniques in the creator book could stop the
game (AkumaLib 6.9.0). 6.9.1 replaces 6.9.0 and carries all of it (see 6.9.0 below).
A man at normal size plays exactly as before. No signature was removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is still 23</strong>: 6.9.1 plays with 6.8.0, 6.8.1 and 6.9.0 servers and players. Update everyone
anyway: the crash is on the player's side.</p>
<p>⚠️ <strong>Awaken Awaken no Mi 4.0.0 needs AkumaLib 6.9.0 or newer.</strong> The other published addons run on it as they are.</p>
<p>The awakened Zoan forms and the ×1.5 show right everywhere in Missing Missing no Mi only with its next version.</p>
<hr />
<h2>New in 6.9.1</h2>
<ul>
<li><strong>Creator book crash</strong>: the tooltip of some techniques (seen in packs with other addons) no longer stops the game. Such a technique
  grows with your size like the others; the awakened ×1.5 stays for your fruit's own techniques.</li>
</ul>
</div>

## 6.9.0 { #v6-9-0 }

<small>Released 2026-11-24 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9791043)</small>

<div class="changelog-body" markdown="0">
<p><strong>Awakened Zoans, awakened damage and a Yami crash fixed.</strong> Once a player's Zoan fruit is awakened, its own forms become
their awakened selves, with the smoke and stronger stats, for the Zoans of every mod. An awakened fruit's own techniques deal
×1.5 damage, and their tooltips show it. A Yami user with a huge stock of absorbed blocks can join a world again. A man
at normal size plays exactly as before, and nothing changes while awakenings are off.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is still 23</strong>: 6.9.0 plays with 6.8.0 and 6.8.1 servers and players. Update everyone anyway,
so that the awakened forms and damage are the same for all.</p>
<p>⚠️ <strong>Awaken Awaken no Mi 4.0.0 needs AkumaLib 6.9.0 or newer.</strong> The other published addons run on it as they are.</p>
<p>The awakened Zoan forms and the ×1.5 show right everywhere in Missing Missing no Mi only with its next version.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Awakened Zoan forms.</strong> Once your Zoan fruit is awakened (with the base mod's "Enable Awakenings" on), the forms of
  your fruit's Point abilities become their awakened selves (a SMILE's forms and NPCs' forms do not): the awakening smoke around the neck, and the form's own
  strength, armour, toughness and health ×1.5, at least +4 armour and +2 toughness, and +0.5 regeneration. A weakness of
  the form is halved instead. It is the same form, so every technique of the form still works in it. The form's tooltip
  shows the awakened stats, marked "(Awakened)".</li>
<li><strong>The smoke fits every body</strong>: as wide as the head, the ribbons ending half way to the feet, on a small otter as on a
  tall horse, and on forms drawn in their own way.</li>
<li><strong>Awakened fruits hit harder.</strong> Once your fruit is awakened, its own Devil Fruit techniques deal <strong>×1.5 damage</strong>:
  blows, shots and explosions, on top of your size. Haki, Rokushiki, fighting styles, race techniques and another
  fruit's techniques never change, and neither do the techniques made for the awakening itself. Every damage line of a
  tooltip shows it as a green bonus, such as <code>Damage 12 (+6)</code>, equipped or not.</li>
<li><strong>Random NPC names</strong>: NPCs of the addons can get a name of their own, such as <code>"Broadside" Viggo Solberg</code>, from
  pools of pirate, Marine, prisoner and civilian names. A data pack can add names or replace the pools.</li>
<li><strong>Lightning for show</strong>: a technique's lightning that only lights the sky no longer powers a lightning rod or scrapes
  copper, even in a protected area.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Yami Yami no Mi, "Invalid player data" at login.</strong> A Yami user who had absorbed a huge number of blocks (Black Hole,
  Liberation) was thrown out of every world at login. The stock of absorbed blocks now stops at 30 000, and a player
  who already has more can join again.</li>
<li><strong>Hidden marks</strong> of techniques (Missing Missing no Mi's Shiku Primed and others) no longer show in the inventory and
  on the screen.</li>
<li><strong>First person</strong>: the fur and claws of a form's arm now follow your hand during a technique (many InoFruits forms).</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>akumalib-server.toml</code></strong>, section <code>awakenedFruits</code>: <code>awakenedDamage</code> (1.5; 1 turns the ×1.5 off).</li>
<li><strong><code>data/&lt;namespace&gt;/npc_names/&lt;kind&gt;.json</code></strong> for the NPC name pools (<code>pirate</code>, <code>marine</code>, <code>prisoner</code>, <code>civilian</code>).</li>
<li>The Yami stock cap follows the switch <code>fixCrashGuards</code> in the section <code>baseModFixes</code>.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Awakenings</strong>: <code>AutoAwakenedForms</code> (<code>awakenAsPoints</code> for animal forms that do not come from a Point, <code>skip</code>),
  <code>Awakenings.damageFactor</code>, <code>Awakenings.markWhile</code> (an ability that is an awakening only while a condition holds),
  <code>SizeTooltips.damageLine</code> (a kit's own damage line with the bonus), <code>AwakenZoanSmokeLayer.drawHere</code> for a renderer
  that draws its body itself.</li>
<li><strong>NPCs</strong>: <code>api/entities/ai/NpcAbilityGoals</code> (the base mod's ability goals, made to hold on an NPC),
  <code>CarryAbility.getNpcHold</code>, <code>NpcNames</code>.</li>
<li><strong>New pieces</strong>: <code>SwellingBlastAbility</code>, <code>TechniqueClouds</code> (rain or a storm cloud near the user), <code>VisualBolts</code>,
  <code>MorphStats.healthPercent</code>, <code>ItemDrawScale</code>, <code>AkumaSpawnSize.growInFlight</code> and <code>bodyTimes</code>,
  <code>AkumaSize.attackWithoutSize</code>, the <code>DragonThirteenModel</code>.</li>
<li><strong>MixinExtras</strong> now comes inside the AkumaLib jar, and AkumaLib's own changes to Minecraft chain with other mods'
  instead of replacing them.</li>
<li><strong>Removed</strong>: the unused three-value constructor of <code>AwakenZoanMorphRenderer</code>; <code>SizeHearing.listeningPoint</code> takes a
  position instead of a camera. No published addon used either. Nothing else was removed or changed.</li>
</ul>
<p>An addon that uses any of the new pieces declares <code>versionRange = "[6.9.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.8.1 { #v6-8-1 }

<small>Released 2026-11-17 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9668586)</small>

<div class="changelog-body" markdown="0">
<p><strong>Lineage traits, minks drawn anew, towers that mend, and peace with Transponder Snails.</strong> 6.8.1 replaces 6.8.0 and
carries all of it (see 6.8.0 below). On top of it, the game no longer stops at start-up beside Transponder Snails 2.2.0. A
body can now carry the traits of a race over its own, the Lineage Factor of the Nomi Nomi no Mi and of Race Race no Mi.
Minks get new ears, muzzles, tails and manes, seven kinds of them, and a white feral form. NPCs can wear the look of a
race. The creator book shows more than seven techniques on a page. A place the world puts back is now mended even when
nobody stood near it. A man at normal size plays exactly as before. No signature was removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is 23 since 6.8.0</strong> (it was 21 in 6.7.0). The server and every player must have AkumaLib
6.8.0 or 6.8.1 (those two play together). A 6.7.0 game cannot join a 6.8.1 server, nor the other way round.</p>
<p>⚠️ <strong>Race Race no Mi 0.5.0 needs AkumaLib 6.8.0 or newer.</strong> The other published addons, Missing Missing no Mi 8.0.0
among them, run on it as they are.</p>
<hr />
<h2>New in 6.8.1</h2>
<ul>
<li><strong>Transponder Snails 2.2.0</strong>: the game no longer stops at start-up when it is installed beside AkumaLib (every
  AkumaLib since 6.4.0 did). Both mods change how close to your eyes the game starts drawing; they now do it together:
  small bodies still see clean corners, and the snails' video calls keep their own view.</li>
</ul>
</div>

## 6.8.0 { #v6-8-0 }

<small>Released 2026-11-17 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9666324)</small>

<div class="changelog-body" markdown="0">
<p><strong>Lineage traits, minks drawn anew, and towers that mend.</strong> A body can now carry the traits of a race over its own, the
Lineage Factor of the Nomi Nomi no Mi and of Race Race no Mi. Minks get new ears, muzzles, tails and manes, seven kinds
of them, and a white feral form. NPCs can wear the look of a race. The creator book shows more than seven techniques on a
page. A place the world puts back is now mended even when nobody stood near it. A man at normal size plays exactly as
before. No signature was removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is now 23</strong> (it was 21 in 6.7.0). The server and every player must have AkumaLib 6.8.0. A
6.7.0 game cannot join a 6.8.0 server, nor the other way round.</p>
<p>⚠️ <strong>Race Race no Mi 0.5.0 needs AkumaLib 6.8.0.</strong> The other published addons, Missing Missing no Mi 8.0.0 among them,
run on it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Lineage traits.</strong> A body can carry the traits of other races over its own: their stats, part of their size and
  their look (horns, a tail, a mink's ears). Each race and sub-race has its own Lineage Factor; a race's own bodies carry
  it already and can never be given it twice. Past three traits a body grows unstable: it loses some health and every
  trait weakens. Traits are kept at death by default. The base mod's races have theirs too: <strong>Human Lineage</strong> (+25 %
  Doriki and Haki experience) and <strong>Mink Lineage</strong> (+50 % speed, a higher jump, softer falls, a dog's, lion's or bunny's
  ears and tail).</li>
<li><strong>Minks drawn anew</strong> (with Race Race no Mi): ears, a muzzle in relief, a tail that wags, the lion's mane, the bull's
  horns, for seven kinds of mink: dog, lion, bunny, cat, jaguar, polar bear and bull, each in a few canon fur colours.
  The fur takes the skin colour chosen in the book; the lion's mane takes the colour of your hair. In their feral form
  their fur turns white, the tail and mane grow and the eyes shine red in the dark. Without Race Race no Mi, minks look
  as before.</li>
<li><strong>NPCs of a race look like it.</strong> An NPC given a race by an addon wears its horns, tail, fins and skin colour, as a
  player of that race does.</li>
<li><strong>The creator book shows every technique.</strong> A page with more than seven techniques puts them on two or three rows. A
  page with seven or fewer is unchanged.</li>
<li><strong>A furnace you carry</strong> (for addons): Race Race no Mi's Furnace Module cooks with the game's furnace screen, no block
  placed.</li>
<li><strong>One double jump for every addon</strong>, taken from the Seiryu hybrid's (Missing Missing no Mi). Race Race no Mi's Heel
  Boosters use it: your game moves you at once, then the server checks it, so the jump never comes late. Once until
  you touch the ground, water, a ladder or a mount.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Places the world puts back</strong> (Impel Down, the Mirro-World). A place left with its chunks unloaded stayed broken
  until someone stood in it again for long enough. It is now mended as soon as its chunk loads.</li>
<li><strong>A shulker box</strong> in a place the world puts back no longer vanishes with its contents: it drops as an item, with
  everything still inside.</li>
<li><strong>A mink in Sulong</strong>, drawn beside other minks, could take the mane and tail size of the one drawn before it for a
  frame. Each one now has its own.</li>
<li><strong>A giant turned human</strong> no longer counts as a giant for the Lineage traits.</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>akumalib-server.toml</code></strong>, section <code>traits</code>: <code>stableTraits</code> (3), <code>unstableHealthLoss</code> (10 %), <code>unstableWeakening</code>
  (15 %) and <code>traitsKeptOnDeath</code> (true).</li>
<li><strong><code>/akumalib faction prison send &lt;player&gt; &lt;minutes&gt; [level]</code></strong> sends a pirate to prison for the time you give (and, in
  a prison with levels such as Impel Down, to that level). <code>send &lt;player&gt;</code> alone still uses his bounty, as before.</li>
<li><strong><code>akumalib-server.toml</code></strong>, section <code>npcFruitUsers</code>: <code>npcSmileChance</code> (0 to 100 %, <strong>default 0 = off</strong>). Above 0, a
  pirate NPC with no fruit may spawn locked in a failed SMILE form, when an addon has one. Marines and bandits never do.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Traits</strong> (<code>api/races/AkumaTraits</code>, <code>TraitAbility</code>, <code>BaseRaceTraits</code>): register a trait, graft it, take it away; a
  shared passive that shows it. <code>HeldInputs.Input.JUMP</code>.</li>
<li><strong>Minks</strong> (<code>api/races/AkumaMinks</code>): <code>players()</code>, <code>declareSubRace</code>, <code>look</code>, <code>feral</code>, <code>furColour</code>.</li>
<li><strong>NPC looks</strong>: <code>NpcRaceRenderers.humanoids()</code>, <code>SkinSwaps.registerLiving</code>, <code>RecolouredSkins.skinColour</code>.</li>
<li><strong>NPC SMILE users</strong>: <code>util/NpcSmiles</code>.</li>
<li><strong>Worlds</strong>: <code>SpawnPost.Settings</code> takes a <code>stock</code> (the 4-value constructor stays), <code>SpawnPostBlockEntity.reaches</code>.</li>
<li><strong>Baton and spear techniques</strong> (<code>WeaponTechniques</code>): eight techniques of a held weapon (Knockout Blow, Flurry, Sweep,
  Parry, Thrust, Spear Charge, Spear Whirl, Spear Throw), each with its NPC goal. AkumaLib gives them to no one by
  itself; the weapons are the item tags <code>akumalib:batons</code> and <code>akumalib:spears</code>.</li>
<li><strong>Shared particles</strong>: <code>akumalib:drop</code>, <code>puff</code>, <code>glint</code>, <code>ring</code>, and <code>AkumaParticleProviders</code> for an addon's own.</li>
<li><strong>Smaller pieces</strong>: <code>PersonalFurnace</code>, <code>TechniquePose</code>, <code>AkumaFlight.isFlying</code> / <code>pose</code>,
  <code>AttributeBonusHelper.setTransient</code>, <code>BaseModAccess</code>, <code>DoubleJumps</code> (a double jump an addon registers).</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.8.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.7.0 { #v6-7-0 }

<small>Released 2026-11-14 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9619311)</small>

<div class="changelog-body" markdown="0">
<p><strong>SMILEs, several trades in Crew mode, and clothes that show.</strong> The SMILE comes in, the artificial fruit that copies a
Zoan. You only learn whether yours worked once you eat it. In Crew mode a player can now hold more than one trade if the
server allows it. A data pack can choose the races and fighting styles of the character creator. Clothes worn by NPCs no
longer vanish, capes show over a top, and blasts and bullets now hit long creatures such as the Ender Dragon. A man at
normal size plays exactly as before. No signature was removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional. Curios is optional.</p>
<p>⚠️ <strong>The network protocol is now 21</strong> (it was 17 in 6.4.0 to 6.6.0). The server and every player must have AkumaLib
6.7.0. A 6.6.0 game cannot join a 6.7.0 server, nor the other way round.</p>
<p>⚠️ <strong>Missing Missing no Mi 8.0.0 needs AkumaLib 6.7.0.</strong> The other published addons run on it as they are.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>SMILEs.</strong> A SMILE is an artificial fruit made from a Zoan. A success and a failure look exactly the same until the
  fruit is eaten, even in the tooltip. A success gives the whole Zoan it copied, in other colours, and it can awaken. A
  failure gives a failed form when an addon has one for that Zoan, and no power otherwise. A SMILE user cannot swim, and a
  second fruit kills him as any other would. SMILEs stay outside One Fruit per World. The character screen shows the SMILE
  you ate. In Missing Missing no Mi the Nomi Nomi no Mi makes them.</li>
<li><strong>The odds of a SMILE follow the Zoan it copies.</strong> 50 % for a wooden-box Zoan, 35 % for an iron-box one, 15 % for a
  golden-box one, each set in the server config.</li>
<li><strong>Several trades in Crew mode.</strong> A server can let each player hold more than one trade. The next trade opens once the
  last one taken reaches level 25. The professions screen lists your trades and has a Take a trade button. By default a
  player still holds one trade, as before.</li>
<li><strong>Races and fighting styles by data pack.</strong> A data pack can take a race, a sub-race or a fighting style out of the
  character creator, bring one back that a mod already has, and change a race's size range. A player who already has a
  removed race or style keeps it.</li>
<li><strong>NPCs wear capes.</strong> An addon can give its NPCs a cape on the back, worn through Curios.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Clothes on NPCs.</strong> A flat cloth piece worn by an NPC (a Marine shirt, a cap, a prisoner's outfit) vanished or showed
  smeared bits. It is now drawn whole, at every size.</li>
<li><strong>Capes over a top.</strong> A captain's cape or a fluffy cape worn in the Curios back slot disappeared under a shirt or a
  jacket. It now hangs over it, for players and NPCs.</li>
<li><strong>Clothes on players.</strong> A flat top or a pair of trousers flickered against the outer layer of the skin, and a belt
  could vanish under it. A hat or glasses worn in a Curios slot sank into the hair. Both now sit just outside the skin.</li>
<li><strong>Long creatures.</strong> A blast that touched only the head or the tail of a creature made of parts (the Ender Dragon, the
  Sphinx of Impel Down) missed it. A bullet, a fireball or a punch from Mine Mine no Mi went through such a creature
  without a scratch. Both now hit it.</li>
<li><strong>A SMILE form after <code>/removedf</code>.</strong> A failed SMILE form stayed drawn on the player, for him and for everyone who saw
  him, after the fruit was taken away. It now leaves. Any form lost between two updates no longer stays drawn either.</li>
<li><strong>Places the world puts back</strong> (the Mirro-World, Impel Down). A mob standing in a hole was buried when its chunk came
  back. A place in a chunk nobody stood in could stay broken for good. Both are fixed.</li>
<li><strong>The Scent Lure</strong> (Cruise Cruise no Mi) no longer says that something moves nearby when nothing came.</li>
<li><strong>Guard posts.</strong> A guard who followed a player into a chunk that unloaded was replaced by a second guard. He now keeps
  his place.</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>akumalib-server.toml</code></strong>, section <code>smiles</code>, holds <code>smileSuccessChanceTier1</code>, <code>smileSuccessChanceTier2</code> and
  <code>smileSuccessChanceTier3</code> (50, 35 and 15 %). Beside <code>professionMode</code>, <code>maxTrades</code> (1 to 14, default 1) and
  <code>nextTradeLevel</code> (default 25) set the trades of Crew mode.</li>
<li><strong><code>/akumalib smile</code></strong> (operators) gives a SMILE, at random, a success or a failure, and tells what a SMILE held in hand
  is.</li>
<li><strong>Data packs</strong> list the creator's races in <code>data/&lt;namespace&gt;/akumalib/races/</code> and its fighting styles in
  <code>data/&lt;namespace&gt;/akumalib/fighting_styles/</code>. The documentation has an example.</li>
<li><strong><code>akumalib-client.toml</code></strong>, section <code>baseModFixes</code>, gets <code>fixClothes</code> (capes and clothes) and <code>fixNpcArmour</code> (clothes
  on NPCs), both on.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>SMILEs</strong> (<code>api/smile</code>). <code>Smiles</code>, <code>SmileForms</code> for a Zoan's failed forms, <code>SmileColours</code> for a full form drawn by
  its own renderer.</li>
<li><strong>NPCs</strong>. Generated skins from grey layers (<code>LookSet</code>, <code>AkumaLooks</code>), <code>NpcArmour</code>, <code>NpcBack</code> (a cape through
  Curios), <code>AkumaNpcRaces</code> (an NPC drawn into a race without a race mod).</li>
<li><strong>Factions</strong>. <code>Prisons</code> (a prison an addon can replace) and <code>Arrests</code> (a player beaten by a faction is sent to it
  instead of dying).</li>
<li><strong>Worlds</strong>. <code>WorldMending</code> zones with a clock of their own, <code>SpawnPost</code> and <code>SpawnPostBlockEntity</code>.</li>
<li><strong>Forms and bodies</strong>. <code>DataMorphInfo</code> (a form given as data), <code>FormMarks</code>, <code>AkumaBody.declare</code> and arm girth,
  <code>SkinTints</code>.</li>
<li><strong>Smaller pieces</strong>. <code>EntityHighlights.mark</code> with a colour, <code>TimeMarks</code>, <code>GreyedSlots.silentlyUnless</code>, <code>AkumaRaces.is</code>,
  <code>Techniques.holds</code>, <code>CarryAbility.refusesGrab</code>, <code>AkumaPackets.work</code>, the trades of <code>AkumaProfessions</code>, and
  <code>CreatorEntryData</code>.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.7.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.6.0 { #v6-6-0 }

<small>Released 2026-11-09 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9523277)</small>

<div class="changelog-body" markdown="0">
<p><strong>Haki on posed limbs, and tools for operators and addons.</strong> In a form that keeps your own body, such as Gear Fifth,
Armament Haki now covers your arms and legs while Geppo or another move poses them. Operators get commands to check and
change a player's life as a civilian, a pirate or a prisoner. A man at normal size plays exactly as before. Nothing was
removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional.</p>
<p>The network protocol is still 17, as in 6.4.0 and 6.5.0. Update AkumaLib on the server and on every client all the same:
Awaken Awaken no Mi 3.0.2 needs 6.6.0.</p>
<hr />
<h2>Fixes</h2>
<ul>
<li><strong>Haki on posed limbs in a partial form.</strong> In a form that keeps your own body (Gear Fifth, a hybrid form), Geppo,
  Kamisori, Kamie, a backflip or a cartwheel pose your legs and arms. Armament Haki stayed on the limbs at rest, so a
  posed arm showed bare beside a coated one. The coating now follows the pose.</li>
</ul>
<h2>For server operators</h2>
<ul>
<li><strong><code>/akumalib faction</code></strong> (operators only, permission level 2), to check or change a player's place as a civilian, a
  pirate or a prisoner. With no player named, it acts on you.</li>
<li><code>strikes show|clear</code>: a civilian's strikes of the day (blows on the law and thefts).</li>
<li><code>peak show|set</code>: the highest bounty a player ever had, against the cap that decides whether he may go back to a
    civilian life.</li>
<li><code>prison send|end|lift</code>: send a pirate to a cell now, let him out as a civilian once his time is served, or let him
    out still a pirate.</li>
<li><code>fading show|skip_quiet|skip_day</code>: a pirate's bounty waiting or fading, and skipping its wait or one of its days.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong><code>ModeTooltips</code></strong> (<code>util/tooltip</code>): one tooltip page per mode of an ability, <code>text(modId, id, lines...)</code> and
  <code>pages(...)</code>.</li>
<li><strong><code>PoseAnimation</code></strong> (<code>api/animations</code>): a pose laid over an animation's whole length, by name if wanted, with
  <code>armsEmpty()</code> and <code>turn(...)</code>.</li>
<li><strong><code>ArmGestures</code></strong> and <strong><code>ArmGesture</code></strong> (<code>client/firstperson</code>): one engine for first-person gestures, started by the
  body's animation, in vanilla's empty-hand frame. <code>HandGrafts.dress(...)</code> lays an arm's coating and graft on an arm
  drawn elsewhere.</li>
<li><strong><code>AkumaMotion.shoveAway(user, target, push, lift)</code></strong>: a body thrown away from the user, level with the ground.</li>
<li><strong><code>AkumaSize.damageOf</code> / <code>hurtOf</code></strong>: a hit known only by its technique's core follows the size of its user.</li>
<li><strong><code>CivilianFaction.strikes</code></strong>, <strong><code>CivilianReturn.setPeak</code> / <code>quiet</code> / <code>fadeFrom</code> / <code>skipQuiet</code> / <code>skipFadeDay</code></strong>,
  <strong><code>MarinePrison.send</code> / <code>end</code></strong>: what <code>/akumalib faction</code> uses.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.6.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.5.0 { #v6-5-0 }

<small>Released 2026-11-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9508828)</small>

<div class="changelog-body" markdown="0">
<p><strong>Fairer NPC bounties, small bodies that fly as high as a man, and four new fishman looks.</strong> Notorious NPC pirates carry
a tenth of the bounty they used to, and a wanted poster pays exactly what it shows. A body smaller than a man now flies
as high as a man. Race Race no Mi's four new fishman sub-races get their looks. A man at normal size plays exactly as
before. Nothing was removed or changed for addons.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional.</p>
<p>The network protocol is still 17, as in 6.4.0. Update AkumaLib on the server and on every client all the same: Race
Race no Mi 0.4.0 needs 6.5.0.</p>
<hr />
<h2>Bounties</h2>
<ul>
<li><strong>Notorious NPC pirates carry a tenth of their old bounty.</strong> A captain who would have reached 300,000,000 now reaches
  about 30,000,000. A wanted poster shows that lower bounty, and a bounty hunter gets <strong>exactly what the poster shows</strong>.</li>
<li><strong>Players' bounties do not change</strong>, and bounties already in your world keep their value.</li>
<li>Servers can change it: <code>bountyMultiplierNpc</code> in <code>akumalib-server.toml</code>, section <code>bounties</code>, <code>0.1</code> by default. <code>1</code>
  gives back Mine Mine no Mi's bounties.</li>
</ul>
<h2>Bodies smaller than a man</h2>
<ul>
<li><strong>Flight as high as a man</strong>: a small body (a Tontatta, or a player the creator's slider made small) flew only half as
  high as a man, Moku stopping at about 15 blocks. It now climbs at a man's speed to a man's ceiling. A man and bigger
  bodies fly as before.</li>
</ul>
<h2>Races</h2>
<ul>
<li><strong>Four new fishman looks</strong>, for Race Race no Mi's new sub-races: the <strong>octopus</strong> (two more arms, your own drawn again
  behind your real ones, sleeves and armour too), the <strong>whale shark</strong> (a broad chest, a wide dorsal fin, three gill slits a
  side, white spots), the <strong>pufferfish</strong> (spines along the skin that stand up for 2 s after a blow, brown spots) and the
  <strong>hammerhead</strong> (two lobes at the brow with an eye at each end, gills, a tall fin).</li>
<li><strong>Spots on the bare skin only</strong>: a fish's spots are never painted on a shirt or the hair.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong><code>SizeBodyStats.liftOnly(uuid)</code></strong>: one of your own <code>JUMP_HEIGHT</code> modifiers lifts only. A sprint jump pushes forward as
  a man's does, not by the whole extra height.</li>
<li><strong><code>AkumaFishmen.Look</code></strong>: <code>OCTOPUS</code>, <code>WHALE_SHARK</code>, <code>PUFFERFISH</code>, <code>HAMMERHEAD</code>, and <code>Look.tinted()</code>.</li>
<li><strong><code>RecolouredSkins.SkinTint.spotted(rgb, mask, spots)</code></strong> and <code>SkinTones.tint(..., linesOnSkin)</code>: a mask's spots on the
  bare skin only. <code>SkinTint</code> gets a sixth part, <code>linesOnSkin</code>; the 6.4.0 constructors stay.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.5.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.4.0 { #v6-4-0 }

<small>Released 2026-11-06 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9480836)</small>

<div class="changelog-body" markdown="0">
<p><strong>A choice screen, fish tails, and small bodies that see and breathe right.</strong> Addons can now show a screen with one
picture of you per choice, which you turn by dragging. Merfolk get a fish tail in the water, the race horns two more
shapes, and a body smaller than a man no longer sees through a corner or bobs under the water. The mode key no longer
ends another transformation. A man at normal size plays exactly as before. No method was removed or changed; one class,
<code>TransmutationProjectile</code>, no longer claims a hit listener it never really had (no published addon used it).</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are
optional.</p>
<p>⚠️ <strong>New network protocol (17).</strong> A 6.4.0 game cannot join a 6.3.0 server, and the other way round: update AkumaLib on
the server and on every client together.</p>
<p>⚠️ <strong>Forge 47.4.2 or newer.</strong> On an older Forge, opening a chest crashed the game; that Forge now gets the game's
dependency screen instead.</p>
<hr />
<h2>Choice screen</h2>
<ul>
<li><strong>One picture of you per choice</strong>, side by side, each in that choice's look. Your heads follow the pointer, and
  dragging turns them all round. Under each one: its name, a line about it, and the techniques it gives, with their
  icons. A click chooses. Missing's Fuku Fuku wardrobe and Race's Raid Suits use it.</li>
</ul>
<h2>Races</h2>
<ul>
<li><strong>Merfolk</strong>: a race brought by an addon can have a fish tail in the water and legs on land. The legs shrink into the
  hips as the tail grows, with bubbles, and the tail waves faster as you swim. Leggings and boots hide while it is out.</li>
<li><strong>Chests that flare</strong>: a race's chest can be broader at the shoulders than at the waist, or the other way round
  (Race's three Buccaneer busts). Armour and jackets follow it.</li>
<li><strong>Two more horn shapes</strong>: Harald's (long, thin, almost straight) and Oars' (from the temples, slanting up). With five
  shapes instead of three, a player who already has horns may get another shape, once.</li>
<li><strong>Changing race in the character creator</strong> no longer keeps the old sub-race: an Ancient Giant turned Tontatta is a
  Tontatta's size, with no horns.</li>
<li><strong>Creator book</strong>: a sub-race's own techniques are listed first on the Race page, and its name reads cleanly.</li>
</ul>
<h2>Bodies smaller than a man</h2>
<ul>
<li><strong>No seeing through a corner</strong> in first person.</li>
<li><strong>The third-person camera</strong> stays out of the walls.</li>
<li><strong>Breathing at the surface</strong>: jump held in the water, a small body floats with its eyes above water about as often as a
  man, where it shot out and fell back under.</li>
</ul>
<h2>The mode key</h2>
<ul>
<li><strong>It no longer ends another transformation</strong> that is running, nor puts it on cooldown.</li>
<li><strong>It changes the mode on cooldown</strong>, while silenced, handcuffed or in water: a mode is a choice for later. Whether the
  technique can be used is checked when you use it.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Matter giants</strong> (Missing's Stone Giant, and the golems of the same kind): their reach and step come from their body's
  size only. The biggest size reached 23 blocks and stepped 8 blocks high; it now reaches as a body of its size.</li>
<li><strong>No Devil Fruit in an item frame</strong> when Mine Mine no Mi's "One Fruit per World" is <code>EXTENDED</code>: a fruit cannot be hung,
  and one already in a frame drops out at its foot, the frame left on the wall.</li>
<li><strong>Mine Mine Extra Slots</strong>: the game no longer stops at start-up with both mods.</li>
<li><strong>The start-up report</strong> no longer says an addon's hook is missing when it works.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong><code>ChoiceScreens</code></strong>: <code>register(id, chooser)</code> and <code>open(player, id, title, chosen, choices)</code>, checked on the server;
  the client's <code>ChoiceScreen.dresser</code> puts a choice's look on the pictures.</li>
<li><strong><code>AkumaMerfolk.declare(raceOrSubRace, colour)</code></strong> and <code>AkumaMerfolk.inTail(entity)</code>.</li>
<li><strong><code>AkumaStates.UNSOCIABLE</code></strong> (<code>akumalib:unsociable</code>): a body nobody trades with. An addon lists its own effect in the
  tag; a mod with traders asks <code>AkumaStates.unsociable(entity)</code>.</li>
<li><strong><code>AkumaBody.Shape.waist(wide, deep)</code></strong>, after <code>chest</code>: a chest broader at one end, drawn in three bands. The
  6.3.0 constructor stays.</li>
<li><strong><code>AkumaHorns.Shape.HARALD</code></strong> and <strong><code>OARS</code></strong>.</li>
<li><strong><code>AkumaRaces.subRace(stats)</code></strong>: the sub-race, only if it belongs to the race.</li>
<li><code>TransmutationProjectile</code> no longer declares <code>NuProjectileEntity.IOnHitEntityEvent</code>; its hit still works as before.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.4.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.3.0 { #v6-3-0 }

<small>Released 2026-11-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9405199)</small>

<div class="changelog-body" markdown="0">
<p><strong>Small bodies get their due, and tooltips tell the truth at every size.</strong> A body smaller than a man (the size slider,
or a race brought by an addon) no longer loses damage, falls as safely as a man, sits right on a mount and stays drawn
as far as anyone. A technique's tooltip now gives the cooldown, range and damage you really get at your size. A man at
normal size plays exactly as before. No signature was removed or changed.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Same network protocol as 6.0.0 to 6.2.0 (16): a 6.3.0 game plays with a 6.2.0 server and the other way round. Update
AkumaLib on the server and on every client all the same: damage and falls are counted on the server, the camera, the
drawing and the tooltips on the client.</p>
<hr />
<h3>Bodies smaller than a man</h3>
<ul>
<li><strong>No damage penalty.</strong> Under size 1 a body keeps a man's damage and a man's swing. Its lower health is the price of
  being hard to hit.</li>
<li><strong>Falls.</strong> A small body takes no harm from a fall of 3 blocks, like a man, where it used to be hurt sooner the smaller
  it was. It never takes more damage than a man from the same height.</li>
<li><strong>Camera.</strong> The third-person camera comes closer to a small body, as it backs off from a big one.</li>
<li><strong>Mounts.</strong> A small rider sits on its mount or in its boat, instead of having its eyes under the floor.</li>
<li><strong>Sneaking.</strong> A very small body no longer goes under the floor when it sneaks (a man in Mini Mini's form, and smaller).</li>
<li><strong>Seen from afar.</strong> Other players see a small body as far away as a man's.</li>
</ul>
<h3>Tooltips</h3>
<ul>
<li><strong>The real figures.</strong> Cooldown, range and damage read the figure at your size, alone: 24 damage at size 4 where it
  read "12 (+12)". The cooldown follows the size too, to a tenth of a second when the size changes it. A man at normal
  size reads the same lines as before.</li>
</ul>
<h3>Giants</h3>
<ul>
<li><strong>A race over size 4</strong> is its full size in its own game too, not a bit smaller than the server sees it.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong><code>AkumaBody</code></strong>: a race, a sub-race or an NPC type declares a longer neck, longer arms with elbows, longer legs or a
  broader chest. Real parts of the model: armour, held items and every layer follow them.</li>
<li><strong><code>AkumaDwarves</code></strong>: a round bushy tail in the hair's colour and a pointed nose, from the UUID, for a race, a sub-race
  or an NPC type.</li>
<li><strong><code>RecolouredSkins.hairColour</code></strong> reads the hair's colour of any skin; <strong><code>SkinTint.skinAndHair</code></strong> tints a skin and its
  hair. The four-argument <code>SkinTint</code> constructor stays.</li>
<li><strong><code>WingsLayer.Kind.LUNARIAN</code></strong>: long black wings, with their own slow flight beat (<code>WingsModel.Stroke.FLIGHT</code>).</li>
<li><strong><code>SizeTooltips.cooldownLine</code></strong> and <strong><code>rangeLine</code></strong>, and <strong><code>AkumaSize.factorAt</code></strong>: the factor really applied.
  <code>SizeTooltips.line</code> keeps its signature and now gives the figure at the size.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.3.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.2.0 { #v6-2-0 }

<small>Released 2026-11-01 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9395490)</small>

<div class="changelog-body" markdown="0">
<p><strong>No more "Connection Lost" on Seiryu, Anaconda and King Cobra, and no more crash with Soru.</strong> Asking for one of these
three forms threw the player out of the game. Soru crashed the game for anyone whose size is not a man's, as soon as
ModernFix was installed. Both are fixed, along with a memory leak in zones and worlds that stayed in memory, and a newer
Mine Mine no Mi can no longer stop the game over a small change AkumaLib did not expect. No signature was removed or
changed.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Same network protocol as 6.1.0 (16): a 6.2.0 game plays with a 6.1.0 server and the other way round. Update AkumaLib
on the server and on every client all the same: the fix for the three forms works on the server, the fix for Soru on
the client.</p>
<hr />
<h3>Fixes</h3>
<ul>
<li><strong>Seiryu, Anaconda and King Cobra.</strong> Asking for the full form made the hybrid go away, then "Connection Lost". The
  three forms now work, solo and on a server, at every size.</li>
<li><strong>Soru with ModernFix.</strong> A body whose size is not a man's crashed the game when it vanished: Soru, or anything that
  hides you the same way. With shaders it happened in first person too. A man in the Deka form was hit as well.</li>
<li><strong>Back from a save.</strong> After a relog, a portal or a chunk loading again, a big body was a man's size on the server until
  its next change of pose: mobs and projectiles missed it, and its techniques aimed from a man's eyes.</li>
<li><strong>Blocks that stayed.</strong> In singleplayer, a block laid by a technique could be forgotten and stay for good.</li>
<li><strong>The Marine recruiter</strong> hands out the uniform once. Joining, resigning and joining again gave four new pieces each
  time. If you already had a uniform before this version, you get one more, once.</li>
<li><strong>Titles.</strong> You can change the title you wear once every half second, so a click too soon changes nothing.</li>
<li><strong>Race colours</strong> take more of your skin and less of your hair. A fishman's colour used to leave part of the skin
  bare on many skins, and could colour the hair instead. Clothes in the very colour of your skin take it too.</li>
<li><strong>Race wings</strong> stop flickering and can no longer be seen through from some angles.</li>
<li><strong>Dye layers</strong> no longer risk going wrong when a recipe viewer reads them in singleplayer.</li>
</ul>
<h3>A newer Mine Mine no Mi</h3>
<ul>
<li><strong>A small change in the base mod no longer stops the game.</strong> Where AkumaLib hooks a spot that can move from one version
  to the next, it now carries on without that hook if the spot is gone. You lose that one fix, and the game's log names
  it when loading ends, louder if the fix was a protection against cheating. This is about AkumaLib's own hooks: Cruise
  Cruise no Mi 0.5.1 still has three that can stop the game.</li>
<li><strong>Three hooks another mod may want too</strong> (sounds, drawing what a technique spawns, Forge's registers) give way the same
  way, and are named in the log.</li>
</ul>
<h3>Less memory, fewer hitches</h3>
<ul>
<li><strong>Zones that show their blocks</strong> no longer eat memory for as long as they last, and rebuild only when a block changes
  or you move. Going through a portal no longer leaves the other dimension's zones behind, and a player who arrives
  sees the zones already open there.</li>
<li><strong>Save and Quit</strong> no longer keeps the old world in memory. Two players who fought each other are let go too.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong><code>PoseTracks</code></strong>: the helpers every technique's pose copied (<code>track</code>, <code>lean</code>, <code>scale</code>, <code>copyLayers</code>).</li>
<li><strong><code>AkumaFishmen</code></strong>: the base mod's three fishman looks, on players or on your own humanoid NPCs. <code>declareSubRace</code> gives
  a look to a sub-race of any main race, and <code>Look.WOTAN</code> is an orange dorsal fin alone.</li>
<li><strong><code>AkumaHorns</code></strong>: curved horns on the players of a race you declare, shape and colour from the UUID.</li>
<li><strong><code>AkumaSize.sizeRatio</code></strong>: how big a target is next to a user. A creature counts by its height.</li>
<li><strong><code>AkumaTitles.wearAsked</code></strong>: <code>wear</code> for what a client asks, at most once in half a second.</li>
<li><strong><code>MixinReport</code></strong>: set it as the <code>plugin</code> of your mixin config, and every optional injection of yours that did not
  apply is named when the game has loaded. <strong><code>@Protection</code></strong> on one makes that an error block.</li>
<li><strong><code>gradlew checkMixinTargets -PbaseModJar=&lt;jar&gt; [-PmodJar=&lt;jar&gt;]</code></strong> in AkumaLib's repository compares every mixin target
  of a jar with a Mine Mine no Mi jar, without a game. See the docs, "Mixins and new versions of the base mod".</li>
<li>A recruiter button whose id is too long for the network is left out, instead of breaking the whole desk.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.2.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.1.0 { #v6-1-0 }

<small>Released 2026-10-30 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9375870)</small>

<div class="changelog-body" markdown="0">
<p><strong>No more techniques lost at launch.</strong> On some launches, a game with several addons could quietly lose
techniques while starting. A server then refused that player with "The following mod versions do not match", even
with the same versions on both sides, and the next launch could be fine. It no longer happens in our tests: if a
server still refuses you with 6.1.0, please send us your log. Skins given by addons no longer flicker, and
a big body's waves now run as far as they are wide. No signature was removed or changed.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Same network protocol as 6.0.0 (16): a 6.1.0 game plays with a 6.0.0 server and the other way round. Update AkumaLib
on the server and on every client all the same: the fix for refused joins works on the game that has it.</p>
<hr />
<h3>Fixes</h3>
<ul>
<li><strong>Refused by a server with the same mods on both sides.</strong> While the game starts, mods load at the same time, and an
  addon that builds on another addon (Infusion no Mi on Missing Missing no Mi, for one) could make the game lose
  techniques, from one to hundreds, of an addon or of Mine Mine no Mi itself. It only happened on some launches, with
  no error. The game now keeps them all, whichever mods you have.</li>
<li><strong>Skins that flickered.</strong> A skin an addon puts on a player (a fishman's colour, a form's skin) was drawn over yours
  and flickered. It is now drawn instead of yours, on the body and on the first-person arm.</li>
<li><strong>Race wings</strong> are no longer flat: they have a little thickness and stop flickering.</li>
<li><strong>Race colours</strong> look the same on every skin. The colour is read from your cheeks and hands, whatever your
  complexion, and dark hair is no longer taken for skin.</li>
</ul>
<h3>Bodies of every size</h3>
<ul>
<li><strong>A big body's wave runs further</strong>, not only wider. At four times a man's size, a wave runs twice as far.</li>
<li><strong>A zone's tooltip</strong> gives the radius the zone really has at your size.</li>
<li><strong>Techniques made for a form</strong> wait their normal cooldown and spawn at a man's size for a man in that form, as their
  reach and damage already did.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong><code>SkinSwaps</code></strong>: one skin for a player, by priority, on the body and the first-person arm. <code>ArmSkins</code> is deprecated
  and still works.</li>
<li><strong><code>KeptForms</code></strong>: a big form whose techniques keep a man's figures.</li>
<li><strong><code>SizedStep</code></strong>: a step height that follows the body.</li>
<li><strong><code>CivilianFaction.exempt</code></strong>: a sanctioned fight, where a blow on the law is no civilian's strike and ends no truce.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.1.0,)"</code>. Leave the top of the range open.</p>
</div>

## 6.0.0 { #v6-0-0 }

<small>Released 2026-10-29 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9362766)</small>

<div class="changelog-body" markdown="0">
<p><strong>Bodies of every size.</strong> A player can now be bigger or smaller than a man, and everything follows: his reach, his
blows, his techniques, his walk, his jump, his health, the camera, the sounds and what he summons. A man at normal
size plays exactly as before. The character creator becomes a book with a size slider for every race, and addons can
now bring races of their own, giants included (Race Race no Mi). Large pirate ships and Marine battleships generate
again, and wild mobs may now have eaten a Devil Fruit.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>⚠️ <strong>Network protocol 16.</strong> The sizes are now sent to the players, so 6.0.0 does not play with 5.2.0 or older:
update the server and every client together.</p>
<p>⚠️ <strong>Why a 6.</strong> One method an addon could call changed what it gives back (<code>NpcStyles.giveFruit</code>, see the end), and
the size system changes how far and how hard the techniques of a big or small body reach. Nothing else was taken out.
Every published addon accepts 6.0.0 as it is: Awaken Awaken no Mi, Awaken Path, Cruise Cruise no Mi, InoFruits,
Missing Missing no Mi and Sky Island.</p>
<hr />
<h3>New</h3>
<ul>
<li><strong>Your size.</strong> Mine Mine no Mi's character creator gets a size slider, from 0.75 to 1.25 times a man in small
  steps, a man in the middle. A race brought by an addon can be bigger by nature (Race Race no Mi's fishmen and
  giants) and have its own slider. The size stays with you through death, a relog and a change of dimension.</li>
<li><strong>Everything follows the body.</strong> A big body reaches farther, hits harder, walks with bigger strides, jumps higher,
  falls from higher, has more health and takes knockback less. Its techniques grow with it: areas, beams, projectiles,
  explosions, dashes, grabs (a giant can grab several at once), walls, cages, zones, the creatures it summons, the
  particles and the sounds. A small body is the other way round.
  The tooltips give the range a technique has at your size.</li>
<li><strong>The limits of a big body.</strong> It is slower in the air and sinks faster in water when it does not swim up, cannot
  ride a horse or a boat past twice a man's size, and its cooldowns are a little longer. Under a roof too low for it,
  it gets out instead of choking in the blocks. Chests and wandering traders open as far as its arm reaches.</li>
<li><strong>The camera, the box and the eyes</strong> follow the size: first person at the body's real eye height, third person
  backs off with the size, steps up higher blocks, casts a bigger shadow, hears from its middle.</li>
<li><strong>Forms that make you bigger</strong> add to your own size: a giant in a form that doubles a man is bigger still.
  Above four times a man, what a form adds grows less and less, and nothing goes past sixteen. Mine Mine no Mi's Deka, Gomu Gigant, Brachio Guard and Daibutsu count in that total: the Daibutsu of a man is about 11 blocks
  high instead of 13.</li>
<li><strong>A new character creator.</strong> The choices of each step (faction, race, style, profession) are laid out in a grid,
  with the chosen one's sub-races, a 3D preview of the race you can turn, its bonuses, its description and its
  techniques with their full tooltips. Locked choices say why. <code>characterCreator.gridBook = false</code> in
  <code>akumalib-client.toml</code> gives back Mine Mine no Mi's own screen.</li>
<li><strong>Wild mobs with Devil Fruits.</strong> Any mob that spawns on its own may have eaten a Devil Fruit of the wooden box and
  use it (<code>mobFruitChance</code> in <code>akumalib-server.toml</code>, section <code>npcFruitUsers</code>, 0.01 % by default). A peaceful animal
  that has one no longer flees: it turns on whoever hits it. Bosses, water mobs and Mine Mine no Mi's NPCs are left
  out. A Zoan given to a mob that is not built like a man takes its full form only.</li>
<li><strong>Server switches</strong> in <code>akumalib-server.toml</code>, section <code>sizeSystem</code>, all on by default: <code>sizeSlider</code> (the
  creator's slider), <code>raceBaseSizes</code> (races bigger than a man), <code>sizeSliderUnderOne</code> (when off, a body the slider
  made smaller keeps a man's strength), <code>sizeInPvp</code> (when off, damage and knockback between two players as two men's)
  and <code>bodyReachMenus</code> (when off, chests and traders at a man's distance). The same section holds every figure of the size system. A change is applied to the players online
  within a second.</li>
</ul>
<h3>Mine Mine no Mi fixes</h3>
<ul>
<li><strong>Large pirate ships and Marine battleships never appeared.</strong> They looked for a list of oceans that Mine Mine no
  Mi 0.11.6 does not have. They now generate in the deep oceans of new chunks.</li>
<li><strong>Ice Age froze the server for a moment</strong> each time it was cast. Its start is now light.</li>
<li><strong>Explosions beside a giant tornado</strong> (Awaken's Glittering Storm) froze the server for up to two seconds. They no
  longer do.</li>
<li><strong>The forms that are your own body</strong> (Deka, Gomu Gigant, Hito Daibutsu, Mini, Inga Zarashi, Volt Amaru, and Awaken's
  Titan and Daibutsu) hid your cape, your hat, your parrot and everything addons draw on a player. They are shown now.</li>
<li><strong>A second body inside the Mammoth hybrid.</strong> What is drawn over a player in a hybrid (Haki, a race's wings or fins)
  stayed on a man at rest inside the hybrid. It now follows the hybrid's body.</li>
<li><strong>Wide forms crawled beside a block.</strong> A wide form such as Mammoth Guard Point dropped to the crawling pose against
  a wall. It now stands, lifted onto the block.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li>A drawing cancelled by a vanishing effect (Missing Missing no Mi's Shima Merge) could crash the game at a size other
  than a man's. It no longer does.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong>The size system</strong>: the <code>akumalib:size</code> attribute and <code>AkumaSize</code> (<code>factor</code>, <code>factorFor</code>, <code>hurt</code>, <code>damage</code>,
  <code>setBodySize</code>, <code>addFactorScale</code>), <code>SizeScale</code>, <code>AbilityContext</code>, <code>AkumaShapes</code>, <code>BlockShapeSize</code>, <code>AkumaSpawnSize</code>,
  <code>RaySize</code>, <code>SizeGrabs</code>, <code>SizeTooltips</code>. Areas and lines through the base mod's <code>RangeComponent</code> and AkumaLib's bases
  follow the size by themselves. Tags <code>akumalib:size_exempt</code> (a technique that must not grow), <code>size_form_made</code>,
  <code>form_keeps_reach</code>, <code>size_followers</code>. See <a href="../size/">Attributes and size</a> and the <a href="../utilities/size-defects/">size defects register</a>.</li>
<li><strong><code>FormSizes.declare(form, size[, mode])</code></strong>: a form that makes its user bigger, as a modifier of the size.</li>
<li><strong>Races</strong>: <code>AkumaRaces.countAs</code> (a race that counts as a base race for its techniques and prices),
  <code>setCategoryIcon</code>, <code>setSize</code> (a race's base size and slider). <code>AkumaCreator.describe</code> fills the creator book.</li>
<li><strong>Looks</strong>: <code>ArmSkins</code> (a skin over the first-person arm), <code>RecolouredSkins.tinted</code> (a colour laid on a player's skin)
  and <code>RecolouredSkins.hair</code>, race wings an ability can move.</li>
<li><strong><code>TornGroundEntity</code></strong>: ground torn out, carried and thrown, bursting where it lands.</li>
<li><strong>Mobs with fruits</strong>: the entity tag <code>akumalib:humanoid_fruit_users</code>, <code>NpcStyles.isHumanoid</code>,
  <code>NpcStyles.registerBeastFruits</code> (the full form of a Zoan for a mob that is no humanoid).</li>
<li><strong>Changed</strong>: <code>NpcStyles.giveFruit</code> now returns the abilities given (<code>List&lt;AbilityCore&lt;?&gt;&gt;</code>), or null when the fruit
  is refused, where it returned the goals. The compiled call is the same: an addon built against 5.x keeps running; one
  that stored the result as a list of goals needs a change to compile. <code>AkumaAim.ahead</code> takes a man's reach and grows it
  by the user's size itself. No other signature was removed or changed.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[6.0.0,)"</code>. Leave the top of the range open.</p>
</div>

## 5.2.0 { #v5-2-0 }

<small>Released 2026-10-23 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9300971)</small>

<div class="changelog-body" markdown="0">
<p><strong>Haki techniques that cost Haki, and a crash on new worlds gone.</strong> Addons can now make techniques that pay from
your Haki gauge instead of needing your Haki switched on: once the gauge is spent they are greyed until it comes
back. Bows, guns and cannons can take their ammunition from an addon's own storage. A new world could crash the
server at its very first start on Windows, and saved captains could lose their
Rokushiki: both are fixed. No signature was removed or changed.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Same network protocol as 5.1.0 (10): a 5.2.0 game plays with a 5.1.0 server and the other way round.</p>
<hr />
<h3>Mine Mine no Mi fixes</h3>
<ul>
<li><strong>Crash on the first start of a new world.</strong> On Windows, a new world (single player or server) could stop in its
  very first moment while Mine Mine no Mi set up its server settings file. The settings are now written again
  until they go through, and the world starts.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Captains lost their Rokushiki after a reload.</strong> A Marine captain (or another NPC with Rokushiki) saved in the
  world could come back without its Rokushiki techniques once the world was loaded again. It keeps them now.</li>
</ul>
<h3>New</h3>
<ul>
<li><strong>Haki techniques pay the Haki gauge.</strong> A technique made with Armament Haki (in an addon such as Missing Missing
  no Mi) unlocks with your Haki mastery and no longer needs your Haki switched on. It pays from the Haki gauge
  instead: once per use, or every second while a form stays on. When the gauge is spent the technique is refused and
  greyed on the bar, and comes back once the gauge has rested a little. The tooltip gives the cost. These techniques
  hit a Logia's body, as Haki does. NPCs pay nothing.</li>
<li><strong>Ammunition from other places.</strong> Bows, crossbows, Mine Mine no Mi's guns, cannons and Gun Array can take their
  arrows, bullets, gun powder and cannon balls from a place an addon gives you (Missing Missing no Mi's Poke Poke
  pocket), once your inventory has none.</li>
<li><strong>Forms that reshape your own body.</strong> An addon's form can now stretch or lift your own body for as long as it is
  on (Missing Missing no Mi's Pachycephalosaurus hybrid).</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong><code>HakiCost</code></strong>: <code>afterMastery</code>, <code>perUse</code>, <code>perTick</code>, <code>canPay</code> / <code>pay</code>, <code>carriesHaki</code>. See <a href="../utilities/haki-cost/">Haki techniques</a>.</li>
<li><strong><code>AmmoSources</code></strong>: register a place a player keeps ammunition in.</li>
<li><strong><code>PlayerPoses</code></strong>: a pose held on the player's model while a form is on.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[5.2.0,)"</code>. Leave the top of the range open.</p>
</div>

## 5.1.0 { #v5-1-0 }

<small>Released 2026-10-20 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9268171)</small>

<div class="changelog-body" markdown="0">
<p><strong>Join the Marines, and come back from piracy.</strong> A Marine recruiter now sits at the front desk of Mine Mine no
Mi's Marine bases: a civilian can sign up there, a Marine can resign, and a pirate can buy an amnesty or give
themselves up and serve a sentence in a new prison. Captains and notorious NPCs blink around with Soru far less. The
forms are drawn better: NPCs are no longer missing a torso or limbs, arrows stuck in a full form no longer crash the
game, hybrid claws follow the arm, and weapons take their pose in whole forms. AkumaLib is now in French too. No
signature was removed or changed.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>⚠️ <strong>Network protocol 10.</strong> The recruiter's window adds two messages, so 5.1.0 does not play with 5.0.0: update the
server and every client together.</p>
<hr />
<h3>Mine Mine no Mi fixes</h3>
<ul>
<li><strong>Marine captains without a torso.</strong> Once an NPC fruit user took a form that hides part of the body (Mochi's
  Flowing Body, Onyudo's hybrid...), every NPC of its kind was drawn with that part missing, new ones too, until the
  game restarted. Each NPC is now drawn whole again after the one in its form.</li>
<li><strong>Crash with arrows stuck in a full form.</strong> A player or an NPC in a full form whose body is partly hidden (a
  missile, a beast's run form) crashed the game of everyone who saw it as soon as an arrow was stuck in it. It no
  longer does.</li>
<li><strong>Hybrid claws and fur follow the arm.</strong> On every punch, the claws, fur and sleeves of a hybrid form ran ahead of
  the arm they sit on, and sat a little off it with an item in hand. They now move with the arm, in Mine Mine no Mi's
  forms and the addons' alike.</li>
<li><strong>Weapons in whole forms.</strong> In a whole humanoid form (a giant, a stone body...) the arms hung down while you drew a
  bow, raised a shield, aimed a gun or a bazooka, or held a crossbow. They now take the pose, for players and NPCs.</li>
<li><strong>Weapons in hybrid forms on NPCs.</strong> An NPC in a hybrid or partial form held its weapon where somebody else's hand
  was (a captain's sword floated where you drew your bow). It is now in its own hand.</li>
</ul>
<h3>New</h3>
<ul>
<li><strong>The Marine recruiter.</strong> A recruiter now stands at the front desk of Mine Mine no Mi's small and large Marine
  bases, in old worlds too (he appears when a player walks into the base). He does not move, fight or get hurt.
  <ul>
  <li><strong>Join the Marines:</strong> a civilian or a bounty hunter with no bounty and no crew becomes a Marine Chore Boy, with the
    Marine hat, shirt, trousers and boots.</li>
  <li><strong>Resign:</strong> a Marine becomes a civilian again.</li>
  <li>Each refusal says why: already a Marine, a pirate, a bounty, a crew.</li>
  </ul></li>
<li><strong>Back to civilian life.</strong> A pirate whose bounty never went over 500 000 can stop being one, at the same desk. They
  must leave their crew first.
  <ul>
  <li><strong>Amnesty:</strong> pay half your bounty in Belly. Your bounty goes to 0, your wanted poster is gone and you are a
    civilian.</li>
  <li><strong>Give yourself up:</strong> serve a sentence of 2 minutes, plus 1 per 5 000 of bounty, 30 at most, counted only while
    you are online. You serve it in a cell of a new prison, in Kairoseki handcuffs, abilities off. Your weapons and
    fruit boxes are kept and given back at the end, where you surrendered, as a civilian.</li>
  <li><strong>A fading bounty:</strong> after 3 game days online with no new bounty, it loses a fifth of its start every game day.
    At 0 you are still a pirate, but the amnesty is free.</li>
  <li><strong>Truce:</strong> inside a Marine base, a pirate who could go back, with no weapon in hand and no Marine struck or
    robbed in the last minute, is left alone by the Marines.</li>
  </ul></li>
<li><strong>Fewer Rokushiki for captains and notorious NPCs.</strong> Fights are easier to read: a captain (pirate, Marine, bandit
  leader) or a notorious NPC (vice admiral, notorious captain) no longer blinks around with Soru all the time. Most
  know one Rokushiki technique, some none, a few two or three (a notorious NPC two at most), and Soru is no more
  likely than Shigan. Their Rokushiki wait twice as long as a player's, and 15 s at least between two Soru. They keep
  the same techniques after a reload. Named bosses (Morgan, Kuro, Mr. 1...) are unchanged. New section
  <code>npcRokushiki</code> in <code>akumalib-server.toml</code>: the split, the Soru wait, the multiplier, and <code>npcRokushiki = false</code> for
  Mine Mine no Mi's own draw and cooldowns.</li>
<li><strong>French translation.</strong></li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong><code>MarineRecruiter.addPirateOptions</code></strong>: add your own choices to a pirate's window at the recruiter's desk.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[5.1.0,)"</code>. Leave the top of the range open.</p>
</div>

## 5.0.0 { #v5-0-0 }

<small>Released 2026-10-18 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9247090)</small>

<div class="changelog-body" markdown="0">
<p><strong>Mine Mine no Mi's NPCs get better at using Devil Fruits, and servers can turn professions off.</strong> Grunts, brutes and
snipers can now get a fruit, flying Zoans fly on NPCs, NPCs no longer wreck the terrain or set fires, and a Logia is a
rare boss. A notorious NPC keeps its fruit after a reload, and under One Fruit per World NPCs no longer draw a fruit
somebody already has. A server can turn off any profession, and a civilian who robs the Marines turns pirate. The
corrections of Mine Mine no Mi of 4.0.0 to 4.8.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>⚠️ <strong>Network protocol 9.</strong> The list of turned-off professions is now sent to the players, so 5.0.0 does not play
with 4.5.0 to 4.8.0: update the server and every client together.</p>
<p>⚠️ <strong>Why a 5.</strong> Nothing an addon uses was taken out. Two inner pieces changed, both for the turned-off professions:
the message that sends players their professions, and the client side that reads it, now carry that list. No published
addon used them. But an addon that asked for "AkumaLib 4" only refuses to start beside 5.0.0, so take these versions
or newer with it: <strong>Cruise Cruise no Mi 0.5.1</strong>, <strong>Awaken Path 2.3.1</strong> and <strong>Missing Missing no Mi
4.0.0</strong>. InoFruits, Awaken Awaken no Mi and Sky Island accept 5.0.0 as they are.</p>
<hr />
<h3>Mine Mine no Mi fixes</h3>
<ul>
<li><strong>A notorious NPC lost its fruit's techniques.</strong> After a reload, a vice admiral or another notorious NPC kept its
  fruit but no longer used any of its techniques, or used those of another fruit. It now uses its own fruit's again.</li>
<li><strong>One Fruit per World and NPCs.</strong> With NPC fruit users on, captains and notorious NPCs could draw a fruit a player
  already had. Under One Fruit per World they now draw only fruits nobody has, and an NPC's fruit takes nobody's
  place. With no fruit left, the NPC has none.</li>
<li><strong>The Marines circled a civilian for ever.</strong> A civilian who opened a chest in a Marine building had every Marine
  around set on them, though they could not hurt them. They now leave them alone, unless they steal (see below).</li>
</ul>
<h3>New</h3>
<ul>
<li><strong>Grunts, brutes and snipers with Devil Fruits.</strong> Two new settings in <code>akumalib-server.toml</code>, section
  <code>npcFruitUsers</code>, <code>troopFruitGruntChance</code> and <code>troopFruitBruteSniperChance</code> (0 to 100 %, decimals allowed, off by
  default), give the common troops of the pirates, the Marines and the bandits a Devil Fruit whose techniques they
  use. Troops spawn about 25 times as often as captains: 0.5 % for grunts and 2 % for brutes and snipers keep fruit
  users rare. A grunt only gets a fruit of the wooden box, a brute or a sniper one of the wooden or iron box, even
  when every fruit is in every box. Under One Fruit per World they never get a taken fruit, and they keep theirs
  after a reload. Captains and notorious NPCs keep Mine Mine no Mi's own setting.</li>
<li><strong>NPCs no longer wreck the terrain.</strong> With the new <code>npcAbilityGriefing</code> setting (same section, <code>false</code> by default),
  the abilities of NPCs break and replace no block: no crater, no broken wall. Their techniques still hit, knock back
  and apply their effects. Blocks they lay into air and walls that are taken down again still appear. NPCs light no
  fire either. Players are not concerned: Mine Mine no Mi's "Ability Griefing" alone decides for them. Set it to
  <code>true</code> to let NPCs break blocks as before.</li>
<li><strong>Logia NPCs are rarer.</strong> A captain, bandit leader, vice admiral or notorious NPC draws a Logia four times less
  often than another fruit: a player without Haki cannot touch one, so it stays a rare boss. Troops never get one.</li>
<li><strong>Flying NPCs.</strong> An NPC with a flying Zoan form now takes off: it circles above its target, comes down for a low
  pass every 5 s, lands after 20 s and rests 10 s. A player with a sword reaches it on each low pass.</li>
<li><strong><code>/akumalib npcfruit &lt;targets&gt; &lt;fruit&gt;</code></strong> (operators): gives any Devil Fruit to an NPC, an addon's included, with
  its techniques. <code>clear</code> takes it off. The NPC keeps it after a reload.</li>
<li><strong>Turn off a profession.</strong> The new <code>disabledProfessions</code> setting in <code>akumalib-server.toml</code> lists professions the
  server turns off. A profession turned off gives no XP and no talents, its workstation does not open, and it is
  hidden from the Professions screen and the character creator. Its XP and talents are taken back at the next login;
  in Crew mode a player whose profession is off chooses again. Items already made stay and work.</li>
<li><strong>A civilian who steals turns pirate.</strong> Taking a weapon (swords, axes, guns, the cannon, bullets, cannonballs,
  arrows...) or a Devil Fruit box from a chest in a Marine building makes a civilian a pirate at once. Anything else
  is one strike per chest opened, counted with their blows on the law: three in a game day and they are a pirate. Breaking
  the chest counts too. Once they are a pirate, the Marines go for them.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Spreading zones and chests.</strong> A zone that turns the ground around its user (Awaken's Candle World, Sabaku no
  Okoku and the others) took furnaces, chests and barrels with the rest: they came back empty, and a buried chest
  spilled its items. It now leaves them alone, and protected areas too.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong>NPCs:</strong> <code>FlightAbilityWrapperGoal</code> and <code>AboveTargetAbilityWrapperGoal</code> (an NPC flies with a flight passive and
  strikes from above), <code>AkumaProtection.canBreakBlocksAt(entity, pos)</code> (a lasting break an NPC may not make),
  <code>NpcStyles.giveFruit</code> / <code>takeFruit</code>.</li>
<li><strong>Shared kit helpers</strong>, moved out of Missing Missing no Mi so every addon has one copy: <code>SquadAbility</code> (a squad
  that fights for its user, a player or an NPC), <code>ExtraLivesAbility</code>, <code>GroundLayerBlock</code> and <code>SparedEffect</code> with
  <code>GroundLayers.spareAround</code>, <code>ZoanMounts</code>, <code>ArmCoating.coat</code>, <code>AkumaAim.inSight</code> / <code>inPath</code> / <code>fromFront</code>,
  <code>ParticleBursts.burst</code>, <code>BigFormsStand</code>, <code>MatterSource</code>, <code>Shots.hostile</code>.</li>
<li><strong>Opt-in hooks:</strong> <code>HoldingSphereEntity</code> (<code>slack</code>, <code>releases</code>, <code>opensFrames</code>, <code>getHeld</code>), <code>MoveAbility.strikesInPath()</code>.
  <code>GustAbility.turnBack</code> now defaults to <code>Shots.turnBack</code>.</li>
<li><strong>Civilians:</strong> <code>CivilianFaction.stole(player, stack)</code> reports a theft from a chest of your own; the item tag
  <code>#akumalib:turns_civilian_pirate</code> lists what turns a civilian at once.</li>
<li><strong><code>SpreadingBlockAbility</code></strong> now refuses blocks with a block entity and protected areas in its base
  <code>canReplaceBlock</code>: a subclass that returns <code>super</code> gets it for free.</li>
</ul>
<p>An addon that uses any of these declares <code>versionRange = "[5.0.0,)"</code>. Leave the top of the range open: a range that stops
at the next major refuses it, as <code>[4.x,5)</code> refuses 5.0.0.</p>
</div>

## 4.8.0 { #v4-8-0 }

<small>Released 2026-10-16 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9205279)</small>

<div class="changelog-body" markdown="0">
<p><strong>The character creator crash of 4.7.0 is fixed, Haki shows in Gear Fifth, and civilians get their place in the book.</strong>
4.7.0 could stop the game in the character creator: it no longer does. Armament Haki now shows on a body in a form
like Gear Fifth. The Civilian faction gets its page, and a civilian who attacks the law becomes a pirate. The
corrections of Mine Mine no Mi of 4.0.0 to 4.7.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Nothing changes for a player's setup: the network protocol is the same (8), so 4.5.0 to 4.8.0 play together. Nothing
changes for an addon either: no signature was removed or changed, and an addon made for 4.0.0 to 4.7.0 works with 4.8.0.</p>
<hr />
<h3>Fixes</h3>
<ul>
<li><strong>The character creator crashed.</strong> In 4.7.0, scrolling the races in Mine Mine no Mi's character creator stopped the
  game. It no longer does.</li>
</ul>
<h3>Mine Mine no Mi fixes</h3>
<ul>
<li><strong>Haki in a form that keeps your body.</strong> In Gear Fifth, and in the other forms that keep the player's own body and
  add to it, the Armament Haki of a punching arm stayed beside the body while the arm moved, and full-body Haki did
  not show at all. Both now show as they do without the form.</li>
</ul>
<h3>New</h3>
<ul>
<li><strong>Civilians.</strong> The Civilian faction has its page in the faction book, after the Revolutionaries, with its own icon
  and flag.</li>
<li><strong>A civilian who attacks the law becomes a pirate.</strong> A civilian who strikes 3 different Marines or World Government
  men in one day becomes a pirate. He is warned after the 1st and the 2nd, and the count starts again each day.</li>
<li><strong>Struck back.</strong> A Bounty Hunter or a Revolutionary that a civilian struck may strike him back for 30 seconds after
  his last blow.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong><code>CivilianFaction</code></strong>: the Civilian's page, icon, flag and rules above.</li>
</ul>
<p>An addon that uses it declares <code>versionRange = "[4.8.0,5)"</code>.</p>
</div>

## 4.7.0 { #v4-7-0 }

<small>Released 2026-10-15 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9193477)</small>

<div class="changelog-body" markdown="0">
<p><strong>Awakenings and trades get their own tabs.</strong> In the abilities screen a fruit's awakened abilities now sit in an
Awakening tab of their own, and a trade's abilities in a Profession tab. A technique that waits for a form is greyed
on the bar until the form is on. Creative flight climbs again after a fruit flight. The corrections of Mine Mine no Mi
of 4.0.0 to 4.6.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Nothing changes for a player's setup: the network protocol is the same (8), so 4.5.0, 4.6.0 and 4.7.0 play together.
Nothing changes for an addon either: no signature was removed or changed, and an addon made for 4.0.0 to 4.6.0 works
with 4.7.0.</p>
<hr />
<h3>Mine Mine no Mi fixes</h3>
<ul>
<li><strong>Creative flight that would not climb.</strong> A player who went into creative mode while a Devil Fruit flight was on
  could switch creative flight on but never rise. Creative flight climbs again.</li>
</ul>
<h3>New</h3>
<ul>
<li><strong>An Awakening tab.</strong> The awakened abilities of a fruit get a tab of their own in the abilities screen, right after
  Devil Fruit. Its picture is your fruit outlined in gold. The fruit's tooltip lists only its base abilities, and the
  tooltip of an awakened ability says "Awakening" under its name. For the addons that mark their awakenings: Awaken
  Awaken no Mi 2.3.0 does.</li>
<li><strong>A Profession tab.</strong> The abilities of a trade get a tab of their own too. Its picture is your trade's icon.</li>
<li><strong>Greyed techniques.</strong> In the addons built on AkumaLib, a technique that needs a form you are not in is greyed on the
  ability bar. It lights up as soon as the form is on. A cooldown is still drawn over it.</li>
</ul>
<h3>Improved</h3>
<ul>
<li><strong>Talent webs follow the GUI Scale.</strong> The talent web screen is the size of the game's other screens: GUI Scale makes
  it and its words larger or smaller. It fits the web again when the window is resized.</li>
</ul>
<h3>For addon makers</h3>
<ul>
<li><strong>Awakenings.</strong> <code>Awakenings.mark(...)</code> sets abilities apart as a fruit's awakening: the Awakening tab and the
  tooltips above come from it. <code>Awakenings.canUnlock(user, fruit)</code> is the shared unlock check (the fruit eaten and
  awakened). The abilities keep the Devil Fruit category, which Seastone, water and <code>/remove_df</code> read. Mark them on both
  sides, at mod construction or in the common setup.</li>
<li><strong>Profession tab.</strong> <code>ProfessionAbilities.CATEGORY</code> for a trade's abilities.</li>
<li><strong>Greyed slots.</strong> A <code>MorphGates</code> gate is greyed by itself. <code>GreyedSlots.unless(ability, check)</code> greys a technique for
  any other condition.</li>
<li><strong>Walls.</strong> <code>WallAbility</code>: an ability that goes on while its wall stands, ends when the wall goes, and brings it down
  when used again.</li>
<li><strong>Armour.</strong> <code>HiddenArmour</code> hides one armour piece at a time during a technique.</li>
<li><strong>Wings and antennae.</strong> <code>client.race</code>: the wings of the Skypieans, the Shandia and the Birkans (<code>WingsLayer</code>) and the
  Skypieans' antennae (<code>AntennaeLayer</code>), for a mod that puts a race on players, with a filter for who wears them.</li>
<li><strong>Claims.</strong> <code>ClaimEvents.allowed(level, entity, pos, state)</code> asks for a block of another world than the entity's.</li>
</ul>
<p>An addon that uses them declares <code>versionRange = "[4.7.0,5)"</code>.</p>
</div>

## 4.6.0 { #v4-6-0 }

<small>Released 2026-10-12 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9147855)</small>

<div class="changelog-body" markdown="0">
<p><strong>A crash at launch is gone, and powers can now have a world of their own.</strong> With several fruit mods installed the
game could stop before the title screen, on one launch and not on the next: it no longer does. Addons get what a
power needs to take players into its own world and bring them back, and a world that mends itself. The corrections of
Mine Mine no Mi of 4.0.0 to 4.5.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>Nothing changes for a player's setup: the network protocol is the same (8), so 4.5.0 and 4.6.0 play together. Nothing
changes for an addon either: no signature was removed or changed, and an addon made for 4.0.0 to 4.5.0 works with 4.6.0.</p>
<hr />
<h2>Mine Mine no Mi fixes</h2>
<ul>
<li><strong>The game stopped before the title screen, now and then.</strong> With Mine Mine no Mi and one or more mods that add
  fruits, a launch could end on an error before the title screen, or a fruit could lose its place in the ability
  menu, and the next launch be fine. Every launch now goes through.</li>
</ul>
<h2>Improved</h2>
<ul>
<li><strong>Skypiea generates faster.</strong> New chunks of a world built on AkumaLib's cells (Sky Island's islands) take about
  13 % less time to generate. The worlds are the same.</li>
<li><strong>Talent webs.</strong> A node that gives an ability shows that ability's own picture, and a web that grows to one side
  (a tree from its foot) fills its window when it opens.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Pocket worlds.</strong> For a power that has a world of its own: <code>PocketGuests</code> keeps who was taken in, by whom and
  where each stood, saved with the world, and brings them back, a player who left the game included;
  <code>AkumaDimensionTravel.place</code> sets a body down standing still at the nearest free place, never inside another body
  or a wall; <code>WorldMending</code> makes a dimension come back as it was some time after it was dug or built in.</li>
<li><strong>Block writes.</strong> <code>BlockWrites</code>: a mod watches a dimension and is told of every block that changes there, whoever
  changed it.</li>
<li><strong>Catchable creatures.</strong> <code>CatchableCreature.addQuietStep</code> and <code>addLinger</code>: an addon says how much closer a player
  may come before a creature reacts, and how much longer a creature waits before it takes off.</li>
</ul>
<p>An addon that uses them declares <code>versionRange = "[4.6.0,5)"</code>.</p>
</div>

## 4.5.0 { #v4-5-0 }

<small>Released 2026-10-11 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9130597)</small>

<div class="changelog-body" markdown="0">
<p><strong>Powers now meet each other.</strong> Lightning hurts a soaked target more, fire dries it, ice holds it longer, rust bites
steel, wind blows clouds away, and a creature or a player held by one power can no longer be taken by another. All of
it works between the fruits of Mine Mine no Mi and those of every addon, without any of them knowing the others. A
Zoan's head that stayed turned to one side is straight again. The corrections of Mine Mine no Mi of 4.0.0 to 4.4.0 are
all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi 0.11.6</strong> or newer. JEI and EMI are optional.</p>
<p>⚠️ <strong>Mine Mine no Mi 0.11.6 is now the minimum.</strong> A game still on 0.11.5 must update the base mod first.</p>
<p>⚠️ <strong>The network protocol is now 8:</strong> a client and a server must both have 4.5.0. 4.5.0 and 4.4.0 refuse each other.</p>
<p>Nothing changes for an addon: no signature was removed or changed, and an addon made for 4.0.0 to 4.4.0 works with
4.5.0.</p>
<hr />
<h2>Added</h2>
<ul>
<li><strong>Lightning and water.</strong> Lightning hurts a soaked target 25 % more. Any lightning counts (Goro Goro no Mi, Electro,
  the weather tempos, a thunderstorm) and any way of being soaked: standing in water, the bubbles of the Awa Awa no Mi,
  a thrown bottle of water.</li>
<li><strong>Ice and water.</strong> Ice holds a soaked target frozen 2 seconds longer.</li>
<li><strong>Fire and water.</strong> Fire and magma deal 20 % less to a soaked target, and dry it. The burn a target keeps afterwards
  does not count.</li>
<li><strong>Metal.</strong> Lightning hurts a body made of metal 25 % more, and the rust of the Sabi Sabi no Mi hurts steel 25 % more.
  Gold does not rust. A Supa Supa no Mi user is made of metal while Spider hardens their body.</li>
<li><strong>Wind.</strong> Using an air technique (Rankyaku, the pound cannons, wind blades) blows away the smoke star and chloro ball
  clouds in front of the user.</li>
<li><strong>A sign when it happens.</strong> A short burst of particles and a sound show each of these reactions.</li>
<li><strong>One master at a time.</strong> A creature that already belongs to a player through a Devil Fruit power can no longer be
  tamed by another player.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>A Zoan's head stayed turned to one side.</strong> After you had turned your camera a whole turn and the server had set
  your position (a teleport, an ability that moves you), the head or the neck of a form stayed turned to one side for
  good, walking or not. It is straight again. Every addon's forms are covered.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Shared states</strong> (<code>api.effects.AkumaStates</code>): what a body is in, as mob effect tags that any addon fills from its own
  data. <code>silenced</code> (<code>akumalib:silenced</code>, the base mod's Silent), <code>soaked</code> (<code>akumalib:soaked</code>: in water or bubbles, or the
  base mod's Wet or Washed; rain is not counted), <code>metal</code> and <code>rusts</code> (<code>akumalib:metal</code>, <code>akumalib:rustproof</code>, with two
  hidden effects to lay through <code>AkumaStates.hold</code> while a power makes its user steel or gold). <code>canBeHeard</code> is a ready
  can-use check for a power that has to be heard.</li>
<li><strong>Reactions</strong> (<code>api.effects.AkumaReactions</code>): <code>on(element, state, reaction)</code> says once what a blow of an element of
  the base mod does to a body in a state. <code>by(technique)</code> names a technique the base mod gave no element, <code>spare</code>
  takes a technique that is of an element in name only (steam, boiling water) out of the reactions to it, and <code>show</code>
  plays the particles and the sound.</li>
<li><strong>Wind</strong> (<code>util.Winds</code>): the entity type tag <code>akumalib:blown_away</code> lists what an air technique blows away.
  <code>Winds.blow(user)</code> for a wind technique of another element.</li>
<li><strong>Whose a creature is</strong> (<code>util.Masters</code>): a power that takes creatures declares its hold with <code>claim</code> and asks
  <code>isTaken</code> before taking one. The same for players with <code>claimPlayer</code> and <code>isHeld</code>: the first hold keeps him.</li>
<li><strong><code>LookWinding.unwind(entity)</code></strong> for a creature of your own drawn with a model that shares the head's angle between
  several parts.</li>
<li><strong>Talent webs</strong> (<code>api.professions.talents</code>): a profession can have a web of talents, one file per profession at
  <code>data/&lt;namespace&gt;/talent_webs/&lt;path&gt;.json</code>, read with <code>AkumaTalents.total(player, profession, bonus)</code> and <code>has(...)</code>;
  <code>TalentEvent.Taken</code> and <code>Reset</code>. A player earns 1 point every 5 levels and spends it from a Talents button on the
  profession's page or with the Talents key (J). Nothing shows for a profession that has no web. See the Talent webs
  page of the docs.</li>
<li>Built against Mine Mine no Mi 0.11.6.</li>
</ul>
</div>

## 4.4.0 { #v4-4-0 }

<small>Released 2026-10-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9118223)</small>

<div class="changelog-body" markdown="0">
<p><strong>One more damage type icon, a softer landing for flying forms, and a large set of shared pieces for addon makers.</strong>
Abilities whose damage is indirect now show it as an icon like the other damage types, a player in a flying form who
leaves the game in the air no longer pays the fall when coming back, and addons get the pieces that several fruit kits
had each written for themselves. The corrections of Mine Mine no Mi of 4.0.0 to 4.3.0 are all still there, each with
its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p><strong>The network protocol is unchanged (7):</strong> 4.4.0 and 4.3.0 play together. Nothing changes for an addon: no signature
was removed or changed, and an addon made for 4.0.0 to 4.3.0 works with 4.4.0.</p>
<hr />
<h2>Added</h2>
<ul>
<li>
<p><strong>An icon for indirect damage.</strong> In an ability's tooltip the damage type "indirect" was written as a line of text
  while every other type had its icon. It has one now, beside the others.</p>
</li>
<li>
<p><strong>Flying forms and a lost connection.</strong> A player in a flying form who leaves the game in the air came back as a
  man in the sky and paid the whole fall. The first fall after coming back is now free, for every addon whose flight
  is built on AkumaLib.</p>
</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li>
<p><strong>Whom an ability may reach.</strong> <code>AkumaAim</code> gathers the rules every sweep, hold and projectile should follow:
  <code>canStrike</code> and <code>mayFight</code> (never a player in creative, never the animal of another player unless its master is
  there and may be fought, never an armour stand), and the usual shapes: <code>within</code>, <code>ahead</code>, <code>alongLook</code>, <code>around</code>.</p>
</li>
<li>
<p><strong>Small helpers moved in from a fruit addon:</strong> <code>TechniqueSource</code>, <code>Techniques</code>, <code>Smash</code>, <code>Holds</code>, <code>SparedFalls</code>,
  <code>PanelWalls</code>, <code>GroundLayers</code>, <code>CooldownFamily</code>.</p>
</li>
<li>
<p><strong>A creature that loses its quarry.</strong> <code>Quarry</code> makes a creature forget the one it is after, in its target and in
  its memory (piglins and wardens keep it there): <code>forget</code>, <code>dropPursuers</code>, and <code>blind</code>, which stops a creature from
  taking any quarry for a while.</p>
</li>
<li>
<p><strong>A body in another matter.</strong> <code>MatterBodyMorphInfo</code> is a form that is the player's own model in a skin worked out
  from his own, at any size: a giant of stone, a coat of metal. <code>MatterMorphRenderer</code> draws its first-person arm in
  that matter. <code>MorphEyes</code> gives a form's eyes for the poses it names its box for.</p>
</li>
<li>
<p><strong>Giants of matter.</strong> <code>MatterGiantAbility</code>: a giant body at several sizes, chosen before it is raised, whose
  matter takes the blows, grows back on the right ground and falls apart when none is left.</p>
</li>
<li>
<p><strong>Forms that last a time.</strong> <code>TimedSizeFormAbility</code>: a form with a time limit in several sizes, whose cooldown is
  paid for the share of the time it was held.</p>
</li>
<li>
<p><strong>Items a player keeps with him.</strong> <code>PlayerStore</code>: a store that follows a player over a death, opened with any
  chest screen of the game, and that hands back what it refuses.</p>
</li>
<li>
<p><strong>Strong bodies and turned shots.</strong> <code>StrongBodies</code> (players, bosses and the <code>akumalib:bosses</code> entity tag) for a
  hold that lasts less on them, and <code>Shots</code> to send a projectile back the way it came (the
  <code>akumalib:thrown_weapons</code> entity tag stays with its thrower).</p>
</li>
<li>
<p><strong>Counting blocks.</strong> <code>BlockScan.countAround</code> and <code>BlockScan.nearest</code>, for a power that feeds on the stone, the
  gold or the plants around its user.</p>
</li>
</ul>
<p>An addon that uses them declares <code>versionRange = "[4.4.0,5)"</code>.</p>
<p>All of these are described on the <a href="https://inovactio.github.io/akumalib/">AkumaLib pages</a>.</p>
</div>

## 4.3.0 { #v4-3-0 }

<small>Released 2026-10-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9100417)</small>

<div class="changelog-body" markdown="0">
<p><strong>Devil Fruit boxes without tiers, a book of the fruits found, and new tools for addon makers.</strong> A server can put
every Devil Fruit in every box, <code>/fruits</code> shows on a screen what has become of each fruit in your world, and addons
get decoys, waves, dives, holding spheres and techniques that pass through blocks. The corrections of Mine Mine no Mi
of 4.0.0 to 4.2.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p><strong>The network protocol is new (7): update the server and every player together.</strong> A 4.2.0 game cannot join a 4.3.0
server, nor the other way round. Nothing changes for an addon: no signature was removed or changed, and an addon made
for 4.0.0 to 4.2.0 works with 4.3.0.</p>
<hr />
<h2>Added</h2>
<ul>
<li><strong>Devil Fruit boxes without tiers.</strong> A server can now put every Devil Fruit in every box: <code>fruitBoxMode</code> in
  <code>akumalib-server.toml</code>, <code>NORMAL</code> as before or <code>MIXED</code>. In mixed boxes every fruit has the same chance, unless
  <code>fruitBoxKeepWeights</code> is on. Every fruit of every installed mod is taken, and a fruit is still found only once in
  a world where that rule is on. An operator changes it while the server runs with
  <code>/akumalib fruitboxes mode normal|mixed</code>.</li>
<li><strong>The fruits found, on a screen.</strong> <code>/fruits</code> opens a book that lists every Devil Fruit and what has become of it in
  your world: free, on the ground, carried or eaten, and by whom, with a search line and filters. It is open to
  whoever Mine Mine no Mi's <code>/check_fruits</code> is open to; operators also see where a fruit lies and can go there.
  It needs one fruit per world to be on.</li>
</ul>
<h2>Fixed</h2>
<ul>
<li><strong>Temporary blocks of a player who leaves the game</strong> come down as he leaves: they used to stay until the server
  stopped.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><strong>Decoys.</strong> <code>DecoyEntity</code> is a copy of a player that stands in his place: set under his name, it does not move,
  draws the monsters that are his enemies, and ignores his own blows; how it ends is the addon's.
  <code>PlayerCopyRenderer</code> draws it with its maker's body and arms, in the skin the addon gives it, with an optional
  layer over it, and it keeps its maker's look for a player who never saw him. <code>PlayerCopy</code> is what the renderer asks
  of an entity, so a body of your own can be drawn as a player too. <code>RecolouredSkins</code> gives a player's own skin in
  another matter, and <code>PlayerSkins</code> a skin from a profile.</li>
<li><strong>Passing through blocks.</strong> <code>BlockPassageAbility</code> is the base of a technique during which its user passes through
  blocks - a dive under the ground, a walk through a wall - and is put where he fits at the end. <code>AkumaRoom</code> finds
  that place: the first room straight above a point, or the nearest one all round it.</li>
<li><strong>Blocks taken out for a while.</strong> A <code>TemporaryBlocks</code> group now also takes blocks out (<code>cut</code>) and gives them back
  when it is removed: a pit, a gap. A block somebody set there meanwhile stays, a chest is never taken out, and
  whoever is in the gap as it closes is set on top.</li>
<li><strong>A temporary layer goes under bodies too.</strong> A block one can stand in (a pool on the ground, a web) can now be
  laid with <code>lay</code>, and no longer leaves a hole under everybody caught in it.</li>
<li><strong>Holding spheres.</strong> <code>HoldingSphereEntity</code>: a sphere that closes over a body, holds it and takes its air, with a
  hit as it shuts and one every second after. The addon gives the look and the sounds.</li>
<li><strong>Waves.</strong> <code>WaveAbility</code>: a wave that leaves from its user's feet and runs ahead of him, hitting each body once
  and carrying it along.</li>
<li><strong>Dives and gusts.</strong> <code>DiveStrikeAbility</code>: a dive on the enemy in sight that ends in one blow. <code>GustAbility</code>: a
  blow of air in a cone that throws bodies back and can turn shots back. <code>ServerAim</code> tells a client the point its
  server aimed at.</li>
</ul>
<p>An addon that uses them declares <code>versionRange = "[4.3.0,5)"</code>.</p>
<p>All of these are described on the <a href="https://inovactio.github.io/akumalib/">AkumaLib pages</a>.</p>
</div>

## 4.2.0 { #v4-2-0 }

<small>Released 2026-10-07 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9087203)</small>

<div class="changelog-body" markdown="0">
<p><strong>Four more corrections of Mine Mine no Mi, and sturdier temporary blocks.</strong> A player carrying another one is no
longer taken out of the world when his rider leaves, a Logia whose power is off no longer swims through the ground,
a throw no longer sends a player twice as far now and then, and a transformed player crouched under a low ceiling is
no longer stood up into it. The corrections of 4.0.0 and 4.1.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>No signature was removed or changed: an addon made for 4.0.0 or 4.1.0 works with 4.2.0. The network protocol is the
same (6): 4.0.0, 4.1.0 and 4.2.0 play together.</p>
<hr />
<h2>Mine Mine no Mi fixes</h2>
<p>Each has its own switch in <code>akumalib-server.toml</code> (section <code>baseModFixes</code>), on by default.</p>
<ul>
<li><strong>Riding a player.</strong> When a player sitting on another player's back left the game, the player carrying him was
  taken out of the world: nobody saw him any more, and he saw nothing, until he logged in again. The rider is now
  taken off first (<code>fixRiderLeaving</code>).</li>
<li><strong>A Logia in the ground, its power off.</strong> A Logia merged in the blocks of its element went on crossing them,
  flying and breathing in them while its abilities were disabled (seastone, a net, handcuffs), in a protected area
  that refuses abilities, and kept the flight when the fruit was taken away. The blocks now close, the flight ends,
  and it smothers in a block like anybody (<code>fixBlockTravel</code>).</li>
<li><strong>Thrown twice.</strong> A technique that hurts a player and then throws him sent that player his throw twice. Now and
  then he flew nearly twice as far, and higher, than the same technique did the time before. The throw is now sent
  once (<code>fixDoubleThrow</code>).</li>
<li><strong>Crouched in a form under a low ceiling.</strong> A transformed player whose form is taller standing than crouching,
  crouched in a low corridor, was stood up into the ceiling: he smothered and could not crouch again until he left
  the form. The game is now told the right size, and he stays crouched until there is room (<code>fixMorphPoseSize</code>).</li>
</ul>
<h2>Fixed</h2>
<ul>
<li><strong>Temporary blocks stay temporary.</strong> The walls and bridges a technique raises for a while could be made permanent:
  a shovel or a hoe used on them, nylium that turned to netherrack, or their owner leaving by the End's way out.
  They now all come down when their time is over. A wither that breaks them gets no drop, a wall no longer gets a
  slit on servers with claim mods, and a real block set where a temporary one stood drops its item again.</li>
<li><strong>Markers on the screen</strong> are cleared when you change world or dimension: they could stay for hours in another
  world, or point at the other dimension's places.</li>
<li><strong>Highlighted creatures</strong> that were already glowing keep their own glow when the highlight ends.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><code>ClaimEvents.isAsking()</code>: tells the question asked to the claim mods from a real break, for a listener of
  <code>BreakEvent</code> that must not act on the question.</li>
</ul>
<p>All of these are described on the <a href="https://inovactio.github.io/akumalib/">AkumaLib pages</a>.</p>
</div>

## 4.1.0 { #v4-1-0 }

<small>Released 2026-10-06 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9081758)</small>

<div class="changelog-body" markdown="0">
<p><strong>Three more corrections of Mine Mine no Mi, and new tools for addon makers.</strong> A Logia can no longer fall out of the
world for ever, a technique you are refused no longer cuts the one that was running, and opening your own ender
chest in a faction building is no longer a theft. The corrections of 4.0.0 are all still there, each with its switch.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>No signature was removed or changed: an addon made for 4.0.0 works with 4.1.0. The network protocol is the same
(6): 4.0.0 and 4.1.0 play together.</p>
<hr />
<h2>Mine Mine no Mi fixes</h2>
<p>Each has its own switch in <code>akumalib-server.toml</code> (section <code>baseModFixes</code>), on by default.</p>
<ul>
<li><strong>A Logia in the void.</strong> A Logia user who fell out of the world kept falling for ever, and an operator could not
  kill one with <code>/kill</code>. Both now work as for anybody else (<code>fixLogiaAbsoluteDamage</code>).</li>
<li><strong>A refused technique stopped the one that was running.</strong> Pressing a technique that could not be used (nothing in
  reach, nothing to give back, no ammunition) ended the lasting technique you had running and started its cooldown.
  A refused press now changes nothing (<code>fixRefusedPress</code>).</li>
<li><strong>Thefts that were not thefts.</strong> In a marine or a revolutionary building, opening your own ender chest, or a
  storage window of another mod, counted as stealing and lowered your loyalty. Only a chest of the place counts now
  (<code>fixChestTheft</code>).</li>
</ul>
<h2>Fixed</h2>
<ul>
<li><strong>Coasts read the same way every time.</strong> A dimension shaped by the overworld's seas (Sky Island's islands and
  sea of clouds) asks AkumaLib where the sea is. On a few columns right on a coastline, the answer could differ
  from one moment to the next. It is now always the same.</li>
<li><strong>Messages between the game and the server go one way only.</strong> On a world opened to LAN, a modified game could
  send the host messages that are meant for players. They are now refused.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li><code>SteadyBiomes</code>: reads the biome of a column that is not loaded with the same answer every time. Use it in any
  search that looks for a place by its biome and is checked again afterwards.</li>
<li>A packet registered on your own channel should be given its direction: without one, Forge accepts it from
  either side.</li>
<li>World events: <code>EventClock</code> (so many days between two events, so many hours' stay), <code>Whereabouts</code> (a place told
  as a way and a distance - "to the north-east, about 400 blocks" - and a rumour told from a named place),
  <code>AkumaWorldEvents.rumoursNear</code> (every rumour near a place, nearest first: what a board of news lists) and
  <code>AkumaWorldEvents.hasEnded</code> (for an entity that goes with its event).</li>
<li><code>AkumaAmounts.grouped</code>: an amount with its thousands grouped, <code>12 500</code>, the same in every language.</li>
<li><code>UnseenSeat</code>: the base of a seat entity nobody sees, which is saved with whoever sits on it.</li>
<li><code>BookScreen</code>, <code>NoteScreen</code> and <code>ParchmentNote</code>: Mine Mine no Mi's open book and its parchment note as bases for
  your own screens - the frame, the arrows and the pages of the one, the sheet, the slots and the inks of the other.</li>
<li>A use check that refuses is now told before the base mod's own refusals (protected area, pool in use). It is still
  a refusal, with the check's own words.</li>
</ul>
<p>All of these are described on the <a href="https://inovactio.github.io/akumalib/">AkumaLib pages</a>.</p>
</div>

## 4.0.0 { #v4-0-0 }

<small>Released 2026-10-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9038031)</small>

<div class="changelog-body" markdown="0">
<p><strong>AkumaLib now repairs Mine Mine no Mi itself.</strong> After a full read of the base mod's code, this version corrects
its faults in some seventy-five places: crashes and freezes, things lost at a relog, items destroyed for nothing, checks the
server never made, protected areas that were not protected, and a great deal of needless work on every tick and
every frame. Until now AkumaLib changed nothing in your game on its own. From 4.0.0 it does: for the better, and
each correction can be switched off.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p><strong>This is a beta.</strong> Every correction was tested by itself, most of them in automated game tests, some in a real
client and on a dedicated server with two players. Very few have been played in a long, normal game yet. If
something behaves oddly, switch the correction off in the config (see below) and tell us.</p>
<p>⚠️ <strong>The network protocol is new (6).</strong> A 4.0.0 client cannot join a 3.1.0 or older server, nor the other way
round. Update the server and every player together.</p>
<p>⚠️ <strong>Addons must be updated with it.</strong> No signature was removed or changed: an addon made for 3.1.0 works with
4.0.0 as it is. But 4.0.0 is a new major number, and an addon that told Forge it accepts "any 3.x" refuses to start
beside it. Use the versions of the addons released for AkumaLib 4.</p>
<hr>
<h3>Switching a correction off</h3>
<p>Every correction of Mine Mine no Mi has a switch, in the section <code>baseModFixes</code> of <code>akumalib-server.toml</code> (in the
world's <code>serverconfig</code> folder) or of <code>akumalib-client.toml</code> (in <code>config</code>). All are on, except one that is named
below. Setting one to <code>false</code> gives the base mod's own behaviour back for that group of corrections.</p>
<hr>
<h3>Mine Mine no Mi: crashes, freezes and lost progress</h3>
<ul>
<li><strong>Worlds that froze at "Preparing spawn area".</strong> On some seeds a new world never finished loading, because of how
Humandrills were created. It now loads.</li>
<li><strong>Six crashes and freezes.</strong> Among them: a crash with the "In Event" effect, a crash with a tenth combat bar, a
freeze when a mod's weighted list was not in the expected order, and players with a flight power who could be
kicked when respawning.</li>
<li><strong>Things that were lost at a relog.</strong> Loyalty was rounded down at every login (a small penalty grew to a full
point each time). A second transformation worn over a first was forgotten. The blocks stored by the Yami Yami no Mi
came back as other kinds of blocks. A cooldown bar restarted full. Training points of an old save were reset.</li>
<li><strong>Techniques left running.</strong> A technique in use when you died, or when you left the End, came back half-working:
no bonus, still draining, sometimes stuck until you logged out. It is now ended cleanly first.</li>
<li><strong>Coming back from the End.</strong> Leaving the End healed you completely and gave back a stolen shadow or a taken
heart. You now come back as you went in.</li>
<li><strong>Effects that never end.</strong> An effect given with no end (by a command, another mod, or one of ours) vanished from
your screen as soon as your character was drawn: no icon, while the server still applied it. It now stays.</li>
<li><strong>Hotbar keys.</strong> If you had changed your hotbar keys, leaving combat mode put them back to 1-9, and leaving a server
while in combat mode left them unbound. Your keys are now given back in both cases.</li>
<li><strong>World events.</strong> A caravan or a visit that had already happened could happen a second time after a restart.</li>
<li><strong>Challenges.</strong> In single player, a second world opened without closing the game used the challenge data of the
first one.</li>
</ul>
<h3>Mine Mine no Mi: items and blocks</h3>
<ul>
<li><strong>Items destroyed for nothing.</strong> The MH5 gas could wipe out everything around it when its area was simply
unloaded. A Straw Doll left in a cave took its owner's totems away. A Sake Cup used from the off hand erased the
enchantments of the item in the main hand. A Devil Fruit dropped next to a hopper vanished even with "One Fruit
per World" off.</li>
<li><strong>Baku Factory.</strong> Opening the crafting grid while standing on a chest emptied the chest on the ground. It no
longer touches the block under you.</li>
<li><strong>Black Hole.</strong> Blocks turned to darkness stayed in the world for good when their user logged out, died or changed
dimension. They are now given back.</li>
<li><strong>Dyeing in the crafting grid.</strong> The colour layer you pick is now yours: on a server, the layer one player picked
was the layer everybody dyed on.</li>
</ul>
<h3>Mine Mine no Mi: combat and techniques</h3>
<ul>
<li><strong>Launches seen backwards in multiplayer.</strong> A very fast launch (Yutai Ridatsu, Spring Snipe and others) was shown
to the other players going the opposite way. They now see it go the right way.</li>
<li><strong>Explosions at a distance.</strong> Gastanet and Death Wink hurt nobody when the blast was far from the caster. They
now hurt what is beside the blast. Dai Enkai's ring of fire burned allies and spared enemies; it is the right way
round now.</li>
<li><strong>Techniques shouted twice.</strong> With "Anime Scream" on, 58 techniques were announced twice in chat.</li>
<li><strong>Instant shots.</strong> Guns and other instant shots went through walls and could hit the farther of two targets. A shot
now stops at the first block and hits the nearest target (server option <code>fixHitScan</code>).</li>
<li><strong>Imbuing Haki and durability.</strong> With Haki on, nothing you wore or held lost durability: armour, shield, elytra,
tools. Haki now protects the item in your hand only (server option <code>fixImbuingDurability</code>).</li>
<li><strong>Tornadoes.</strong> A tornado tore blocks out of the ground only inside protected areas, the one place it should not.
It no longer lifts blocks.</li>
<li><strong>Changing a transformation's size ended it.</strong> For an addon's transformation that comes in several sizes, pressing
the mode key while transformed ended the transformation and put it on cooldown. It is now left running.</li>
</ul>
<h3>Mine Mine no Mi: NPCs</h3>
<ul>
<li><strong>NPCs after a reload.</strong> A grunt, brute, sniper or captain whose area had been unloaded came back without the
techniques of its fighting style: snipers no longer shot, bandit leaders no longer threw knives. They now fight as
they did. NPCs were also healed to full every time their chunk was loaded again, and those from a camp or a base
no longer went away. Both are fixed.</li>
<li><strong>NPCs on old servers.</strong> On a server that has run for weeks, NPCs used their techniques in bursts or late: their
timers lost precision as the world aged. They now stay exact.</li>
<li><strong>Barkeeper rumours.</strong> A pirate who paid 1000 belly for a rumour was always told "nothing new", even when there was
one. He is now told it.</li>
<li><strong>White Walkie.</strong> A guest who turned the page of a White Walkie's storage saw nothing change, while the owner had the
storage opened on him. The page now changes for the player who turns it.</li>
</ul>
<h3>Mine Mine no Mi: servers, rules and protection</h3>
<ul>
<li><strong>The server now checks what the screens checked.</strong> Selling to a trader, buying from one, being healed by a
doctor, resetting the ability tree, buying rum, equipping an ability and starting a challenge are now verified by
the server itself. Buying with a full inventory no longer takes your belly for nothing.</li>
<li><strong>Crew names.</strong> A crew whose name was the same as an existing one, capitals and spaces aside, was announced to the
whole server and never created. The name is now refused, as is a name made of spaces. The server also checks the
details of a crew's flag as it checks the rest of it.</li>
<li><strong>Protected areas.</strong> An explosion that went off just outside a protected area destroyed blocks inside it. It no
longer does, and an area set to rebuild itself now rebuilds what such an explosion takes.</li>
<li><strong>Areas that rebuild themselves.</strong> A block destroyed in such an area gave its drop and came back anyway, and a chest
spilled its contents and came back full. A block that will be rebuilt now drops nothing, and a chest waiting to be
rebuilt keeps its contents through a restart.</li>
<li><strong>Griefing protection.</strong> Shima Yurashi, Ryu no Ibuki, the Blue Sword and Ice Age changed blocks where abilities are
not allowed to: with griefing off, and inside protected areas. They now follow the same rules as every other
ability.</li>
<li><strong>Claim mods.</strong> New server option <code>abilityBlockEvents</code> (<strong>off by default</strong>): when on, a block changed by an ability
is announced to claim and protection mods, which can refuse it.</li>
<li><strong>One Fruit per World.</strong> Under the extended rule, a shulker box you picked up kept one fruit out of two, and
coloured boxes were not checked: every fruit is now removed, whatever the colour of the box. The options that deal
with a dropped fruit nobody sees any more only worked for a fruit a single player had seen: they now apply when the
last player walks away. A fruit taken out of a container by that rule could come back in it after a restart.</li>
</ul>
<h3>Mine Mine no Mi: lighter servers</h3>
<ul>
<li><strong>Needless work on every tick.</strong> The base mod did a lot of it for every mob, and sent each of its particles to
every player of the dimension, however far. Both are gone: less memory churn, fewer packets, and nothing changes
in what you see.</li>
<li><strong>Fewer packets.</strong> A Devil Fruit user standing in water made the server send about 240 packets a second to
everyone around; it is now about 20, and the weakness works the same. A revived Yomi Yomi no Mi user, a player
carrying somebody and idle NPCs no longer make the server send an update many times a second, and the splashes of
running on water are sent in one go.</li>
<li><strong>Freezes.</strong> Aiming El Thor, Raigo and a few others at the horizon could freeze the server for seconds while it
loaded the land in between. The end of a challenge froze it for a third of a second, sometimes more. Raigo and
Ursus Shock carved their whole crater in a single tick, and Liberation threw up to a thousand projectiles at once.
None of these freezes the server any more: the large ones are spread over a few ticks (server option
<code>fixAbilitySpikes</code>), and the result is the same.</li>
<li><strong>Nekkai Jigoku.</strong> While it ran, the ability took a fifth of the server's time on its own, for up to thirty seconds.
It now takes a fraction of that, and boils the same water.</li>
<li><strong>Large searches.</strong> Closing a chest under the extended One Fruit rule, a fruit user's death, sea animals looking
for kairoseki, Ice Age and other large builds: each walked through tens or hundreds of thousands of blocks it did
not need. They now read what they need directly.</li>
<li><strong>Challenges and server memory.</strong> Each challenge left 99 chunks of its arena loaded for good, and each player's
arena stayed in the server's memory after a challenge, a little more for every player who had played one. Both are
now let go once nobody is there.</li>
<li><strong>Pirate NPCs.</strong> Their list grew for as long as the server ran and slowed every pirate down a little more each hour.</li>
</ul>
<h3>Mine Mine no Mi: on your screen</h3>
<ul>
<li><strong>Deka, Mini, Gomu Gigant and other morphs on wide-armed skins.</strong> These morphs, and the Hana wings, were drawn with
the slim-armed body whatever your skin. Each skin now gets its own.</li>
<li><strong>Third-person view inside a block.</strong> A Logia inside its element, or the Ishi Ishi no Mi's user inside stone, saw
a close-up of their own character in third person (F5). The camera now stays at its normal distance while you are
inside the blocks you can pass through; against a wall, it still stops at the wall.</li>
<li><strong>Glowing and teams.</strong> A glowing entity was always outlined in white. It is outlined in its team's colour again.</li>
<li><strong>Punk Cross and handcuffs.</strong> What was drawn on a body after these two was shifted, by several blocks under Punk
Cross. It is drawn in its place.</li>
<li><strong>Frozen mobs and lightning discharges.</strong> Two frozen mobs of the same kind were drawn facing the same way, and two
discharges on screen were drawn with the same bolts. Each now has its own.</li>
<li><strong>Drums of Liberation.</strong> The sound was silent and never stopped. It can now be heard, and ends.</li>
<li><strong>Smoother with many mobs on screen.</strong> Ability effects drawn on bodies no longer rebuild their drawing settings on
every frame, armour textures are no longer looked up on every frame, and the game no longer works out, for every
mob on every frame, fifteen special effects that mob does not have (client option <code>skipIdleLayers</code>).</li>
</ul>
<hr>
<h3>For addon makers</h3>
<ul>
<li><strong>Awakened-zoan smoke in any colour.</strong> The scarf of smoke around an awakened form was always black. An addon can
now give each form its own colour, such as white clouds. Forms that set nothing keep the black smoke they had.</li>
<li><strong>Abilities fired with the mouse.</strong> An addon can now make an ability answer to a held right or left click, even
with an empty hand aimed at nothing.</li>
<li><strong>Gauges that show more than a number.</strong> An addon's gauge can now draw its own marks under its icon: one pip
per head, a bar, a second line.</li>
<li><strong>Carrying a target.</strong> A new base for techniques that take a body along while their user stays free to move, with
a way out for the one carried (one blow, a total of damage, or none) and a message for each side.</li>
<li><strong>Grabs that never let go.</strong> A grab technique that caught a target it could not pull in (one pinned to the
ground, for example) kept it held for ever and left its user unable to use other techniques. The target is now
let go after two seconds.</li>
</ul>
<p>All of these are described on the <a href="https://inovactio.github.io/akumalib/">AkumaLib pages</a>.</p>
</div>

## 3.1.0 { #v3-1-0 }

<small>Released 2026-09-30 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9019263)</small>

<div class="changelog-body" markdown="0">
<p><strong>Tools for addon makers, taken from Missing Missing no Mi.</strong> Blocks a technique puts in the world and takes back,
bodies thrown into walls, allies an ability summons, forms put on from outside a fruit, markers on one player's
screen, first-person arms and legs drawn right with a form on: the parts every fruit addon ends up writing are now
written once, in the library. On its own, AkumaLib still changes nothing in your game.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>No signature was removed or changed: an addon made for 3.0.0 works with 3.1.0.</p>
<p>⚠️ <strong>The network protocol is new (5).</strong> A 3.1.0 client cannot join a 3.0.0 or older server, nor the other way
round. Update the server and every player together. <strong>Missing Missing no Mi 1.0.0 needs AkumaLib 3.1.0.</strong></p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Blocks that go away on their own.</strong> Walls, cages and platforms a technique raises disappear when it ends,
  when their owner dies or when the server stops. Breaking them, blowing them up or pushing them with a piston
  drops nothing.</li>
<li><strong>Techniques that end with their user.</strong> A continuous technique can stop when its user dies; in Mine Mine no Mi
  it keeps going. The library also turns gravity back on after a floating technique, even across a reconnect, and
  gives a soft landing after a leap.</li>
<li><strong>Thrown bodies hit what they meet.</strong> A body sent flying slams into the wall or the ground it meets, once.</li>
<li><strong>Summoned allies behave.</strong> A summoned creature does not hit with its master's punch strength, only attacks
  what it should, and leaves when its master goes.</li>
<li><strong>Forms put on from outside a fruit</strong> (a curse that turns someone into a toy) are seen by every player, stay
  after a respawn, a dimension change or a reconnect as long as they still apply, and come off at the right size.</li>
<li><strong>Outlined creatures and screen markers for one player.</strong> An ability can outline a creature, or point at places
  on the screen, for its user only.</li>
<li><strong>Ropes and lines seen by late comers.</strong> A player who comes into range after a line was drawn now sees it.</li>
<li><strong>Progress, shared cooldowns and unlocks.</strong> A technique can count its uses to unlock the next one, and two
  techniques can share one cooldown.</li>
<li><strong>Several hits in one blow.</strong> A technique can hit the same target several times in a row, each hit counted.</li>
<li><strong>First-person arms and legs with a form on.</strong> Claws, nails and tools a form puts on the hands follow the arm
  as it moves, a Black Leg user sees their leg rather than a bare arm, and Haki and Diable Jambe cover them as they
  do without a form.</li>
</ul>
<p>All of these are described on the <a href="https://inovactio.github.io/akumalib/">AkumaLib pages</a>.</p>
</div>

## 3.0.0 { #v3-0-0 }

<small>Released 2026-09-30 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9016738)</small>

<div class="changelog-body" markdown="0">
<p><strong>Devil Fruit boxes can now be changed without code.</strong> Addons, modpacks and servers choose which fruits each box
(wooden, iron, golden) can give, how rare each one is, and can take any fruit out, the base mod's included, with a
simple data file. The chance for a box to give a fruit of the tier above is unchanged.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>⚠️ <strong>This is a major version: update your addons with it.</strong> Addons that fill the boxes through AkumaLib now declare
their fruits in data files, so <strong>InoFruits and Missing Missing no Mi need their next version</strong> (made for AkumaLib
3.0.0) for their fruits to appear in the boxes. An addon built for AkumaLib 2.x that uses one of the removed parts
listed below will not start with 3.0.0.</p>
<p>The network protocol is unchanged (4): a 3.0.0 client can join a 2.8.0 to 2.12.0 server and the other way round.
Install it on the server to use data files: the boxes are rolled there.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Devil Fruit boxes from data files.</strong> A data pack or an addon puts a file in
  <code>data/&lt;namespace&gt;/akumalib/dfboxes/</code>, in the same shape as the base mod's box tables, to <strong>add</strong> fruits to a
  box, make any fruit <strong>rarer or more common</strong>, or <strong>remove</strong> one. Several files add up, and a server's data pack
  has the last word. See the <a href="https://inovactio.github.io/akumalib/loot-injection/devil-fruit-boxes/">Devil Fruit boxes page</a>.</li>
<li><strong>A warning for fruits nobody can find.</strong> When the game starts, any Devil Fruit that ended up in no box is named
  in the log.</li>
</ul>
<h2>For addon makers: removed</h2>
<p>These were marked for removal and are gone:</p>
<ul>
<li>the automatic box filling of <code>registerFruitItem</code>, and its three-argument form: declare the fruit in a data file;</li>
<li><code>AkumaLootInjection</code>;</li>
<li><code>BlockOverlayManager.addOverlay</code>, <code>removeOverlay</code> and <code>removeAllForZone</code> (they did nothing), and the old
  <code>SyncZoneOverlayPacket</code> constructor: use <code>addZone</code> / <code>removeZone</code>;</li>
<li><code>AkumaI18n.MESSAGE_MISSING</code> and its <code>akumalib.ability.missing_message</code> text: use <code>MESSAGE_MISSING_MATERIALS</code>.</li>
</ul>
</div>

## 2.12.0 { #v2-12-0 }

<small>Released 2026-09-30 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9016500)</small>

<div class="changelog-body" markdown="0">
<p><strong>The ability bar shows the right techniques after a change, on every screen.</strong> After a fruit change or a
rearranged combat bar, you, and the players around you, could see an empty slot, a technique that was no longer
there, or lose one of two swapped techniques, until the next refresh. In multiplayer, the others then saw no
transformation and no technique running.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0, 2.6.x, 2.7.0, 2.8.0, 2.9.0, 2.10.0 or 2.11.0
keeps compiling and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>The network protocol is unchanged (4): a 2.12.0 client can join a 2.8.0 to 2.11.0 server and the other way round.
Install it on both the server and the clients to get the fix everywhere.</p>
<hr />
<h2>Fixes</h2>
<ul>
<li><strong>Combat bar slots follow the server.</strong> Each slot now shows the technique it really holds after a refresh:</li>
<li>after eating a new fruit, the new techniques appear at once instead of leaving empty slots;</li>
<li>two techniques swapped between slots both stay;</li>
<li>a technique taken off the bar disappears from it.</li>
</ul>
<p>This applies to your own bar and to what the other players see of you: your transformations and your running
  techniques show up for them straight away.</p>
</div>

## 2.11.0 { #v2-11-0 }

<small>Released 2026-09-28 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/9003163)</small>

<div class="changelog-body" markdown="0">
<p><strong>Transformations that change size are now drawn at their real size.</strong> Some Zoan and Devil Fruit forms were drawn
far bigger or smaller than intended, and much bigger than the body that actually gets hit; the base mod's own Mammoth
and Allosaurus hybrids were among them. This release also brings three new tools for addon makers.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0, 2.6.x, 2.7.0, 2.8.0, 2.9.0 or 2.10.0 keeps
compiling and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>The network protocol is unchanged (4): a 2.11.0 client can join a 2.8.0, 2.9.0 or 2.10.0 server and the other way
round.</p>
<p>⚠️ <strong>Some transformations will look different after the update.</strong> They were drawn at the wrong size until now, so
they change on screen, back to the size their authors chose:</p>
<ul>
<li>in Mine Mine no Mi, the <strong>Mammoth hybrid</strong> was drawn twice its size, and the <strong>Allosaurus hybrid</strong> almost half again
  as big;</li>
<li>in addons, every form that is drawn bigger or smaller than the player, over the player: some shrink (InoFruits'
  Tsuchi golem, Isa Isa and Kuma Kuma hybrids...), a few small ones grow back a little (Nezu Nezu, Ita Ita, Usa Usa
  hybrids...).</li>
</ul>
<hr />
<h3>New</h3>
<p>For addon makers:</p>
<ul>
<li><strong>Projectiles that latch on.</strong> A new kind of projectile sticks to the first creature it meets, rides it and hits it
  several times, each hit counting as a full ability hit. It stops being drawn on contact and shows each cut instead.</li>
<li><strong>Hands that count as blades.</strong> A technique that turns the user's hands into blades (claws, scissors...) now lets
  them use the sword techniques that need a sword, with an empty hand, keeping everything a bare fist gets.</li>
<li><strong>Wind has its icon.</strong> Wind techniques now show an element icon in their tooltip, like fire or ice already did.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Transformations are drawn at the size they were made for.</strong> A form drawn over the player, such as a hybrid, was
  drawn at the square of its size: a form meant to be one and a half times as big came out more than twice as big.</li>
<li><strong>The body of a transformed player matches the form on every screen.</strong> When a player turned into a bigger hybrid,
  other players (and the player's own game) still treated them as the size of a normal player: they were hit, pushed
  and blocked as if they had not grown. Their body now follows the form everywhere.</li>
</ul>
</div>

## 2.10.0 { #v2-10-0 }

<small>Released 2026-09-28 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8997832)</small>

<div class="changelog-body" markdown="0">
<p><strong>Dying no longer wipes your professions or your titles</strong>, a bug since 2.8.0. And server owners can now choose what
a death costs: nothing, a share of every profession's XP, or everything.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0, 2.6.x, 2.7.0, 2.8.0 or 2.9.0 keeps compiling
and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>The network protocol is unchanged (4): a 2.10.0 client can join a 2.8.0 or 2.9.0 server and the other way round.</p>
<hr />
<h3>New</h3>
<ul>
<li><strong>What a death costs, your choice.</strong> Server owners now decide what players' professions lose when they die, in the
  world's <code>serverconfig/akumalib-server.toml</code>:</li>
<li><code>deathXpLoss = "KEEP"</code>: nothing is lost (the default);</li>
<li><code>deathXpLoss = "PERCENT"</code>: a share of every profession's XP is lost, set by <code>deathXpLossPercent</code> (10 by default),
    so levels can go down;</li>
<li><code>deathXpLoss = "ALL"</code>: every profession goes back to level 1.</li>
</ul>
<p>The chosen trade and the recipes you learned are always kept. Coming back from the End never costs anything.</p>
<h3>Fixes</h3>
<ul>
<li><strong>Dying no longer wipes your professions or your titles.</strong> Since 2.8.0, every death, and every return from the End,
  made players lose all their profession XP or all their titles. Both are kept again.</li>
</ul>
</div>

## 2.9.0 { #v2-9-0 }

<small>Released 2026-09-27 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8993035)</small>

<div class="changelog-body" markdown="0">
<p><strong>Ability tooltips can now say what the icons leave out.</strong> Mine Mine no Mi shows an ability's damage type, element
and haki as small icons after its name, and shows nothing at all for some of them (wind, honey, rubber, rust, gravity,
indirect hits). Addons can now write those in words, and say when a hit goes through armour or through an
intangible Logia. Tornadoes made by addons also stop hurting a second time on contact.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0, 2.6.x, 2.7.0 or 2.8.0 keeps compiling and keeps
working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>The network protocol is unchanged (4): a 2.9.0 client can join a 2.8.0 server and the other way round.</p>
<hr />
<h3>New</h3>
<ul>
<li><strong>"Source" and "Pierces" lines in ability tooltips.</strong> An addon's ability can now show, in its tooltip:</li>
<li><strong>Source</strong>: the element or kind of hit Mine Mine no Mi has no icon for, like "Source Wind, Indirect";</li>
<li><strong>Pierces</strong>: "Pierces Armour, Logia" for a hit that ignores armour or lands on a Logia user who would otherwise let
    it pass through.</li>
</ul>
<p>InoFruits is the first to use them.</p>
<h3>Fixes</h3>
<ul>
<li><strong>Tornadoes made by addons no longer hurt twice.</strong> A creature caught in an addon's tornado took the tornado's own
  damage and, on top of it, a hit for "flying into a wall". An addon can now turn that second hit off; InoFruits'
  wind tornadoes do.</li>
</ul>
</div>

## 2.8.0 { #v2-8-0 }

<small>Released 2026-09-27 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8990178)</small>

<div class="changelog-body" markdown="0">
<p><strong>Titles to earn and wear, recipes to find, and world events</strong>: things that come to the world now and then, announced
in the chat and told by Mine Mine no Mi's barkeepers. Mobs from the base mod's structures no longer appear inside
walls.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0, 2.6.x or 2.7.0 keeps compiling and keeps
working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>⚠️ <strong>The network protocol changed (4)</strong>: a 2.8.0 client cannot join a 2.7.x or older server, nor the other way round.
Update the server and every player together.</p>
<hr>
<h3>New</h3>
<ul>
<li><p><strong>Titles.</strong> Players now earn titles and can wear one after their name in the player list, like
&quot;Steve - Chef of the Baratie&quot;. A new <strong>Titles</strong> plank in the character screen lists them by category: the ones you
have, the one you wear, and how to earn the others. Click a title to wear it, click it again to take it off.</p>
</li>
<li><p>Titles come from the mods that use AkumaLib (Cruise Cruise no Mi gives one at levels 25, 50, 75 and 100 of each
profession), and modpacks can add their own with a data pack, earned through an advancement.</p>
</li>
<li><p><strong>Recipes to find.</strong> Some recipes are no longer reached by level alone: their recipe has to be found first (in a
chest, on a stall...) and read once to be learned for good. Until then, the profession page shows them as
&quot;Find its recipe&quot;.</p>
</li>
<li><p><strong>World events.</strong> The mods that use AkumaLib can now bring events to the world, the way Mine Mine no Mi brings its
caravans: they come on their own now and then near a player, are announced in the chat, and end on time. Cruise
Cruise no Mi's merchant ship, Sea King and wreck are the first ones. Operators can list, start and stop them with
<code>/akumalib events</code>.</p>
</li>
<li><p><strong>Barkeepers tell rumours again.</strong> In Mine Mine no Mi 0.11.5 a barkeeper always answered &quot;nothing new&quot; to a player
who is not a Marine or a Bounty Hunter; now he tells of the world events near him.</p>
</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Mobs from structure spawners no longer appear inside walls.</strong> In Mine Mine no Mi's camps, bases and houses, the
guards and trainers now appear where they fit, on solid ground and on the spawner's side of the walls. Server owners
who prefer the base mod's own placement can turn this off with <code>fixStructureSpawnerPlacement</code>, in the new
<code>[baseModFixes]</code> section of <code>serverconfig/akumalib-server.toml</code>.</li>
<li><strong>Long names on a profession's page are readable again.</strong> In the Unlocks column, a name too long for the page ends
in &quot;…&quot;, and hovering it shows the whole name.</li>
</ul>
</div>

## 2.7.0 { #v2-7-0 }

<small>Released 2026-09-26 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8980645)</small>

<div class="changelog-body" markdown="0">
<p><strong>Server owners now choose how fast professions level</strong>, from the server's own config file: a speed for every
profession, and each profession's level curve, without writing a data pack.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0 or 2.6.x keeps compiling and keeps working. That
is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>The network protocol is unchanged (3): a 2.7.0 client can join a 2.6.x or 2.5.0 server and the other way round.</p>
<hr />
<h3>New</h3>
<ul>
<li><strong>Profession XP settings.</strong> The world's <code>serverconfig/akumalib-server.toml</code> now has:
<ul>
<li><code>xpMultiplier</code>: speeds up or slows down XP in every profession (2.0 = twice as fast, 0.5 = half as fast);</li>
<li><code>curves</code>: one line per profession, with how much each level costs and a speed of its own.</li>
</ul>
<p>Every installed profession is already listed when the world starts, with its usual values, so you only change
  numbers. Players keep their XP: their levels simply follow the new curve. A line you never changed keeps up with the
  mod's own updates and with data packs, even after a <code>/reload</code>; a line you changed stays as you set it. Edit the file
  with the world closed. For a modpack, put the file in <code>defaultconfigs/</code> and every new world starts with it.</p></li>
</ul>
<h3>Fixes</h3>
<ul>
<li>A very steep profession curve no longer gives players wrong levels at the top of the scale.</li>
</ul>
</div>

## 2.6.1 { #v2-6-1 }

<small>Released 2026-09-25 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8974805)</small>

<div class="changelog-body" markdown="0">
<p><strong>A start-up crash fix.</strong> With AkumaLib 2.6.0 (and 2.5.0), a normal game launched from a launcher
crashed while loading, before the main menu. 2.6.1 fixes it. Nothing else changes.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>Replace 2.6.0 with 2.6.1: addons made for 2.6.0 (InoFruits 3.1.0 among them) work with it as they are.
2.6.1 can play with a 2.6.0 or 2.5.0 server or client.</p>
<hr />
<h3>Fixes</h3>
<ul>
<li><strong>The game crashed on start-up.</strong> A part of the library that changes the size of transformed
  players could not find what it needed in a normal game, and Forge stopped loading. It only worked in
  the development environment, which is why it was not caught before release.</li>
</ul>
</div>

## 2.6.0 { #v2-6-0 }

<small>Released 2026-09-25 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8974217)</small>

<div class="changelog-body" markdown="0">
<p>Three additions for addons with gauges, flying forms and pushes, taken out of InoFruits where each had been written three to five times: a <strong>gauge passive</strong>, a <strong>two-form flight</strong> in the shape of the base mod's Phoenix, and <strong>directional pushes</strong> next to the pulls.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.5.0 keeps compiling and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>The network protocol is unchanged (3): a 2.6.0 client can join a 2.5.0 server and the other way round.</p>
<hr />
<h3>New</h3>
<h4>Gauge passive</h4>
<ul>
<li><strong><code>GaugePassiveAbility</code></strong>: a passive holding one value between zero and a maximum, shown on the HUD. It clamps every change and does nothing on an unchanged value. Every server change is synced to the holder, and the value is saved under a key you choose, so an ability migrated onto it keeps its saves. The <code>GaugeComponent</code> is client-only. <code>getValue</code>, <code>add</code>, <code>spend</code>, <code>fill</code>, <code>drain</code>, plus four hooks: <code>onValueChanged</code>, <code>gaugeText</code>, <code>gaugeColour</code>, <code>shouldRenderGauge</code>.</li>
<li><strong><code>AkumaGauge.draw</code></strong>: the icon-plus-text layout of every ability gauge, for a gauge with no stored value (a figure computed from health).</li>
</ul>
<h4>Flight</h4>
<ul>
<li><strong><code>TwoFormFlightAbility</code></strong>: the flight of a Zoan with two flying forms, on the base mod's <code>PropelledFlightAbility</code>, as the Phoenix does it. Each form is a <code>Form</code> (its point ability, its morph, sprint and cruise speed and acceleration), plus a ceiling. The gate is the points' continuity (the morph lags a tick on a switch), the speed is read off the active morph, and <code>speedMultiplier</code> scales both for a buff.</li>
<li><strong><code>AkumaFlight.takeOff / land</code></strong>: switches a flight passive on and off from the forms' start and end events, as <code>PhoenixFlyPointAbility</code> does. It never enables through a pause (haki overuse, Seastone, protected areas).</li>
</ul>
<h4>Motion</h4>
<ul>
<li><strong><code>AkumaMotion.shoveAlong</code></strong> (replaces the motion) and <strong><code>nudgeAlong</code></strong> (adds to it): a push along a direction rather than toward a point. The degenerate direction (straight up, or a target on the origin) becomes a straight lift instead of a silent push of zero.</li>
</ul>
<h4>Documentation</h4>
<ul>
<li>Passives, Movement and "Pulls and pushes" pages cover the three.</li>
</ul>
</div>

## 2.5.0 { #v2-5-0 }

<small>Released 2026-09-24 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8965631)</small>

<div class="changelog-body" markdown="0">
<p>Two large groups of additions since 2.4.0: <strong>professions</strong> (workstations, catchable creatures, traps, gathering) — the systems behind <em>Cruise Cruise no Mi</em> — and <strong>worldgen and dimensions</strong> (a cell grid, the overworld read from another dimension, travel between dimensions, the worldgen and fluid registers) — the ones behind <em>Mine Mine no Mi: Sky Island</em>. Both are written for every addon.</p>
<p><strong>No signature was removed or changed</strong>: an addon built against 2.4.0 keeps compiling and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5. JEI and EMI are optional.</p>
<p>⚠️ <strong>The network protocol moves from 2 to 3</strong>: a client and a server must both run 2.5.0, or the connection is refused. Update both sides together.</p>
<hr>
<h3>New</h3>
<h4>Professions</h4>
<ul>
<li><strong>Framework</strong>: a profession registry (<code>AkumaProfessionRegistry</code>), per-player XP and levels (<code>AkumaProfessions</code>, the <code>ProfessionData</code> capability), level curves in data (<code>data/&lt;ns&gt;/professions/*.json</code>: <code>base_xp × L^exponent</code>), synced to the client. Events: <code>ProfessionXpEvent</code>, <code>ProfessionLevelUpEvent</code>, <code>ProfessionChangeEvent</code>.</li>
<li><strong>Modes</strong> (<code>akumalib-server.toml</code>, <code>professionMode</code>): <strong>Solo</strong> (every profession), <strong>Crew</strong> (one chosen profession per player; changing it resets everything), <strong>Auto</strong> (Solo in singleplayer and LAN, Crew on a dedicated server). <code>/profession</code> command (choose, mode, reset, get, set, addxp).</li>
<li><strong>Professions screen</strong> (K, and a plank on Mine Mine no Mi's character screen): levels and XP; in Crew mode only the chosen profession, or the list with Choose buttons before any choice.</li>
<li><strong>Profession pages</strong>: the screen wears Mine Mine no Mi's parchment and planks; clicking a profession opens its page in the base mod's book: level, <strong>perks</strong> (<code>Profession.withPerk</code>) and <strong>unlocks</strong> by level (<code>ProfessionUnlocks</code>: workstation recipes, profession-only seeds and blocks by their minimum level, and addon providers; synced from the server).</li>
<li><strong>Mine Mine no Mi's character creator</strong>: in Crew mode, a fourth tab &quot;Profession&quot; (a client mixin): the arrows cycle the professions and Random, Finish applies the choice.</li>
<li><strong>Icons</strong>: an item (<code>withIcon</code>) or a dedicated texture of any size (<code>withIconTexture</code>), shown in the screen and in the creator tab.</li>
<li><strong>XP boosts</strong>: <code>ProfessionXpBoostEffect</code>, and exclusive effect groups (<code>AkumaEffectGroups</code>: one effect of a group at a time).</li>
</ul>
<h4>Workstations</h4>
<ul>
<li><code>WorkstationBlock</code> + <code>ProfessionRecipe</code> (JSON, shapeless, a level and an XP each) + one shared menu and screen: recipes shown as silhouettes until the level is reached and until first made. <code>ProfessionCraftEvent</code> can change the result.</li>
<li><strong>Recipes are not a crafting grid</strong>: up to <strong>36 ingredients</strong> (<code>ProfessionRecipe.MAX_INGREDIENTS</code>), read as a bill of materials (<code>getPortions()</code>: each ingredient with its count). The workstation screen shows each line as <strong>have / need</strong>.</li>
<li><strong>JEI and EMI</strong>: every workstation of every addon gets a category (the ingredients as a list with their counts, the result, the level, the XP), with no addon code.</li>
<li><strong>Notes in JEI and EMI</strong> (<code>RecipeViewers.note(items, text...)</code>): an information page for an item no recipe explains (a part made at one station and fitted at another).</li>
<li><strong>Profession drops in JEI and EMI</strong> (<code>ProfessionDrops</code>): what a gathering profession gets and from what (the rocks a miner breaks, the creatures a hunter catches), with each output's chance, count, level and XP; built on the server and synced before the recipes. <code>LootSummary</code> reads a loot table into outputs with their chances. <code>CreatureHabitats</code> says where a catchable creature lives (its biomes in the wild and in traps), shown under a &quot;Where?&quot; label; <code>BiomeNames</code> is the biome list it uses, for any other &quot;where&quot; line.</li>
</ul>
<h4>Catchable creatures</h4>
<ul>
<li><code>CatchableCreature</code> / <code>CatchableFlyingCreature</code>: small creatures caught rather than killed, with variants (a rare one as a texture swap), a minimum render range, a capture that rolls <code>capture/&lt;entity&gt;</code> and fires <code>CreatureCaptureEvent</code>, and release from an item (a released creature is calm and kept).</li>
<li><strong>Reactions</strong> to a player who does not sneak: <code>FLEE</code>, <code>TAKE_OFF</code> (runs 2–3 s, flies off and vanishes), <code>ATTACK</code> (a few hits, then the take-off).</li>
<li><strong>Perches</strong> (<code>CreaturePerch</code>): on top of a block (a hornet on a flower, a lizard on a rock) or on a side face (a beetle on a trunk, drawn nose up by <code>CatchableCreatureRenderer</code>); still until disturbed or hurt; tall plants are sat on, not in; one creature to a block; breaking a perch (or the block above or below it) startles the creature, which flees.</li>
<li><strong>Flying creatures</strong> stay airborne when spawned in the air; one that <code>canLand()</code> rests on solid ground now and then (never on water); they flee up into the air.</li>
<li><strong>Surface spawner</strong> (<code>data/&lt;ns&gt;/creature_spawns/*.json</code>: entity, biomes, chance, group, max around the player, sky, altitude): tries every 5 s around each player, on the surface, through the entity's own spawn rules. Vanilla's natural spawning put most attempts underground.</li>
<li>Creature spawns take an optional <code>time</code> (<code>day</code> or <code>night</code>: a firefly), <code>underground</code> (a spot in the caves under the surface: a floor, room above, no sky), <code>min_y</code> and <code>max_y</code> (with the biomes under the base mod's sky islands, the islands alone).</li>
<li><strong>Creature spawns keep to their dimension</strong>: the Overworld, unless <code>&quot;dimensions&quot;</code> names others (<code>[]</code> for every one). An entry with no biomes no longer spawns in the Nether.</li>
<li><strong>Lures</strong>: <code>CreatureSpawns.lure(level, player, rounds)</code> runs a player's spawn entries a few rounds early and says how many landed. It cannot bring anything the place would not give on its own.</li>
</ul>
<h4>Traps</h4>
<ul>
<li><code>TrapBlock</code> (+ one shared block entity type): set on the ground, it closes on a creature after a random delay, picked from <code>data/&lt;ns&gt;/trapping/*.json</code> (entity, weight, biomes, sky, which traps); a right-click collects it through the capture. Single use or reusable; optionally kept to one profession.</li>
<li><strong>Trap catches keep to their dimension</strong> too: the Overworld unless <code>&quot;dimensions&quot;</code> says otherwise.</li>
<li><strong>A trap remembers what it was made of</strong>: the stack it was placed from (<code>getGear()</code>, NBT included) is saved with it, handed to the capture, and given back when it is broken. Two hooks read it: <code>delayFor(gear, random)</code> and <code>isSpentBy(player, gear)</code>.</li>
</ul>
<h4>Gathering</h4>
<ul>
<li><code>HangingFruitBlock</code>: a fruit hanging under leaves that ripens (random ticks, bone meal) and grows back once picked; kept softly to a profession (others bruise half the fruit, practitioners sometimes pick two and earn XP). Hangs in generated trees through vanilla's <code>attached_to_leaves</code> decorator.</li>
<li><code>ProfessionBlockItem</code>: a block item only a profession's practitioners can place (a farmer's sapling) — or <strong>one of several</strong> (<code>or(profession, minLevel)</code>: &quot;Only a Farmer or a Lumberjack can plant this.&quot;).</li>
<li><code>ProfessionCropBlock</code> and <code>ProfessionSeedsItem</code> (both item classes take a minimum level): a crop with the fruit's rules (others spoil half the ripe harvests, practitioners sometimes reap one more and earn XP), and seeds only the profession sows.</li>
</ul>
<h4>Worldgen and dimensions</h4>
<ul>
<li><strong>Worldgen registers on <code>AkumaRegistry</code></strong>: <code>DENSITY_FUNCTION_TYPES</code>, <code>BIOME_SOURCES</code>, <code>CHUNK_GENERATORS</code>, <code>STRUCTURE_TYPES</code>, <code>STRUCTURE_PLACEMENT_TYPES</code>, <code>STRUCTURE_PIECE_TYPES</code>, <code>FEATURES</code> and <code>PLACEMENT_MODIFIER_TYPES</code>. They register codecs and types; the instances come from datapack registries. ⚠️ A structure whose piece type is not registered generates once and is lost on reload.</li>
<li><strong>Fluids</strong>: <code>FLUIDS</code> and <code>FLUID_TYPES</code> on <code>AkumaRegistry</code>. A <code>Fluid</code> that is not a <code>FlowingFluid</code> never flows — a body of liquid that stays where it was placed (a sea with no container); the javadoc says why and what <code>LiquidBlock</code> would do instead.</li>
<li><strong><code>AkumaCells</code></strong>: a deterministic grid of jittered cells, each of which may hold a round feature — &quot;an island here, and nothing for a few thousand blocks&quot;. <code>mask</code>, <code>cellAt</code>, <code>featureAt</code>, and a filter every reader shares. The outline can be <strong>warped</strong> off a circle (off by default); <code>blend</code> mixes a per-cell value across overlapping features (weighted, no seam where two meet); a <code>RadiusRule</code> (<code>withRadiusRule</code>) lets a cell's radius depend on the cell. The nine-cell condition is stated in the javadoc as an inequality to check with your own numbers.</li>
<li><strong><code>OverworldLookup</code></strong>: the overworld's biome and seed from anywhere, including another dimension's worldgen thread: <code>is(x, z, tag)</code>, <code>coverage(x, z, tag)</code> (0 to 1, smoothed over a window wide enough to be a fade), <code>seed()</code>.</li>
<li><strong><code>AkumaDimensionTravel</code></strong>: send a body to another dimension with what it rides and who rides it, arriving with a chosen velocity (<code>send</code>); push an entity so the push sticks on the client, rider case included (<code>launch</code>); generate the arrival early (<code>preload</code>). The arrival chunk is held loaded across the transfer, for a boat or a mob as for a player.</li>
<li><code>AkumaJigsaw</code>: add a placed feature or a structure template to another mod's jigsaw pool (a village's decorations) at server start, without replacing its files.</li>
</ul>
<h4>Currency</h4>
<ul>
<li><code>AkumaCurrency</code>: read, give and take Belly and Extol through Mine Mine no Mi.</li>
</ul>
<h4>Doriki</h4>
<ul>
<li><code>AkumaStats</code>: read and grant Mine Mine no Mi's Doriki, synced to the client. <code>DorikiGainEffect</code>: an effect that multiplies the Doriki earned in fights (NPC and player kills) while it lasts.</li>
<li><code>AkumaDevilFruits</code>: which fruit an entity ate, whether it is a Zoan, whether it is transformed; end its abilities' cooldowns.</li>
<li><code>AkumaStats.runsOnCola</code>/<code>getCola</code>/<code>addCola</code>: refill a cyborg's Cola as the base mod's Cola does, synced. <code>SatietyEffect</code>: an effect that slows hunger drain while it lasts.</li>
</ul>
<h4>Advancements</h4>
<ul>
<li>Triggers <code>akumalib:profession_level</code>, <code>akumalib:profession_craft</code> (item predicate on the result, NBT included), <code>akumalib:creature_capture</code> (creature, variant, tool, released).</li>
</ul>
<h4>Registry</h4>
<ul>
<li><code>AkumaRegistry</code>: menu, block entity, recipe type and recipe serializer registers (and the worldgen and fluid registers above).</li>
</ul>
<h3>Fixes (within this cycle, never released)</h3>
<ul>
<li>A data-load crash (<code>TrapCatches</code> built before its Gson) that made every world fail to load.</li>
<li>The profession sync no longer throws for a player with no open connection (a player being disconnected, a game test's player).</li>
<li>A blank profession no longer reads as a finished one (&quot;level 1, Max&quot;, a gold XP bar).</li>
<li>From the code review: a reusable trap waited no delay after a collection; <code>requires_sky</code> failed under leaves (now: nothing solid above); the spawner goes through Forge's spawn hooks; workstation ingredients are matched rather than first-fit; an interrupted take-off no longer leaves a creature floating.</li>
</ul>
</div>

## 2.4.0 { #v2-4-0 }

<small>Released 2026-09-18 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8909955)</small>

<div class="changelog-body" markdown="0">
<p>Nine groups of additions and two fixes since 2.3.0. <strong>No signature was removed or changed</strong>: an addon built against 2.3.0 keeps compiling and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5.</p>
<p>⚠️ <strong>One fix changes how existing abilities behave</strong>: a charge force-stopped from outside (water, Seastone, handcuffs) now releases what its start put in the world. See <em>Fixes</em> below.</p>
<hr>
<h3>New</h3>
<h4>Targeting: three more <code>AkumaTargeting</code> helpers</h4>
<p><code>AkumaTargeting</code> already had <code>firstInLine</code>, <code>firstInSight</code> and <code>inCone</code>. It gains the three checks aimed abilities kept re-deriving by hand:</p>
<table>
<thead>
<tr>
<th>Method</th>
<th>Answers</th>
</tr>
</thead>
<tbody>
<tr>
<td><code>aimPoint(caster, range)</code></td>
<td>where the caster is aiming: the hit location, or <code>range</code> blocks along the look on a miss</td>
</tr>
<tr>
<td><code>isEnemy(user, target)</code></td>
<td>the one enemy check, through the base mod's own faction predicate, caster excluded</td>
</tr>
<tr>
<td><code>sizedRange(caster, base)</code></td>
<td>a reach grown by the caster's own bulk, so a fixed range stays usable in a large morph</td>
</tr>
</tbody>
</table>
<h4>Pulls: <code>AkumaMotion</code> and <code>PullProfile</code></h4>
<p>Moving a body toward a point - a target dragged to a centre, a user lunging at a target, loot drawn to hand - as one call. A <code>PullProfile</code> states the speed curve (<code>base</code>, <code>perBlock</code>, <code>max</code>, <code>boost</code>), the vertical rule, whether the pull replaces or adds to the motion, and a minimum distance. The velocity always goes through <code>AbilityHelper.setDeltaMovement</code>, so a player's client cannot drop it.</p>
<h4>Deferred work: <code>AkumaTickQueue</code></h4>
<p>One queue for work that has to wait for a later tick - typically a blow that must land at the end of the tick so the triggering hit's invulnerability frames do not swallow it.</p>
<h4>Effect owners: <code>EffectOwners</code></h4>
<p>Who applied an effect to whom, for effects whose point is that relationship. <strong>Keyed on the target's UUID</strong>, so it survives the entity object being replaced while the effect lives on - a dimension change, a respawn, a chunk reload.</p>
<h4>Charges: <code>ChargeGuard</code>, <code>IChargeInterruptible</code>, <code>AkumaCharges.interrupt</code></h4>
<ul>
<li><strong><code>ChargeGuard</code></strong> tells a completed charge from one stopped early, and gives the partial cooldown an early stop should cost. It reads the charge's own progress rather than counting ticks, so it agrees with the component under a changed <code>TIME_PROGRESSION</code>.</li>
<li><strong><code>IChargeInterruptible</code></strong>: a charge whose start puts something in the world (a lock, a pose, a sphere) implements it to take that back when the charge is cut from outside.</li>
<li><strong><code>AkumaCharges.interrupt(entity, ability)</code></strong>: the one right way to cut a charge yourself - neither firing the ability nor leaking its start state.</li>
<li><strong><code>DomainAbility.interruptCharge</code></strong>: a zone's charge can be cancelled from outside, taking down its sphere or putting back the blocks it had placed.</li>
</ul>
<h4>Zone sounds: <code>ZoneSoundSet.intervalClip</code></h4>
<p>A zone's charge sound was replayed every 18 ticks - the pace of the base mod's short Room sound - so any longer clip layered two or three copies of itself over the whole charge. A set can now declare its clip's length, and <code>setZoneSounds</code> replays it only once a play has finished. The cadence is taken at the slot's base pitch, since a lower pitch plays a clip for longer. A set without it keeps the old cadence.</p>
<h4>Protected areas: <code>AkumaProtection</code></h4>
<p>The protected-area checks the base mod only runs on the caster and on block placement, for everything else an ability touches (a pulled target, a landing point, a container). Matches the base mod exactly: the server's global whitelist, <code>ABILITY_GRIEFING</code> and the <code>mobGriefing</code> gamerule.</p>
<h4>Lines: <code>AkumaLines</code></h4>
<p>A line between two anchors - a rope, a thread, a tether - drawn on the client as real geometry. <strong>One packet</strong> instead of a particle per step, and an end anchored to an entity follows it every frame.</p>
<h4>Failed presses: <code>AkumaAbilityHelper.FAILED_PRESS_COOLDOWN</code></h4>
<p>The cooldown an aimed ability charges when it finds nothing or is refused: never zero (a held key would sweep a room for free), never the full cooldown. <code>GrabAbility.DEFAULT_WHIFF_COOLDOWN</code> now points to it, at the same value.</p>
<hr>
<h3>Fixes</h3>
<ul>
<li><strong>A force-stopped charge now cleans up after itself.</strong> <code>AbilityHelper.emergencyStopAbility</code> - reached by water, Seastone, handcuffs, nets and anything calling <code>disableAbilities</code> - skipped the charge's end event, which is where a charge takes back what its start put in the world. A zone left its sphere behind, a spreading zone's charge blocks became permanent, and a charging user stayed rooted. A mixin now runs <code>AkumaCharges.interrupt</code> first. <code>StompAbility</code>, <code>OceanAbility</code> and every <code>DomainAbility</code> implement the cleanup.</li>
<li><strong><code>OceanAbility</code></strong> scans one surface per column and covers grass, instead of leaving holes in a meadow.</li>
</ul>
<hr>
<h3>Documentation</h3>
<ul>
<li>New pages and sections for every addition above</li>
<li><code>ChargeGuard</code> documented as preventive for most abilities, with the exact list of stops that reach a charge's end event</li>
<li>The awakened-Zoan smoke head anchor does not work on every partial morph, and why</li>
</ul>
</div>

## 2.3.0 { #v2-3-0 }

<small>Released 2026-09-14 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8879631)</small>

<div class="changelog-body" markdown="0">
<p>One addition, three fixes and one deprecation since 2.2.0. No signature was removed: a renamed
constant keeps its old name as a deprecated alias, so an addon built against 2.2.0 keeps compiling
and keeps working. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5.</p>
<p>⚠️ <strong>Two fixes change how existing abilities play</strong>: every <code>InstantDashAbility</code> now hits over the
width it declares, and a <code>RunningSmashAbility</code> hits a target twice a second instead of every tick.
See <em>Fixes</em> below.</p>
<hr>
<h3>New</h3>
<h4>Spreading zones are restored when their holder leaves</h4>
<p>A <code>SpreadingBlockAbility</code> puts back the ground it converted from its own ticks, and those ticks stop
the moment its holder is gone: a logout, a dimension change, a server shutdown. The ability reloaded
afterwards is a fresh instance that knows none of the positions, so the converted blocks stayed in the
world <strong>for good</strong>.</p>
<p>The static zone registry that allows a restore from outside existed, but the only thing draining it
lived in Awaken Awaken no Mi. Any other addon extending the class left its blocks behind.</p>
<p>The library now ships <code>SpreadingBlockCleanupHandler</code> itself:</p>
<table>
<thead>
<tr>
<th>Event</th>
<th>Restores</th>
</tr>
</thead>
<tbody>
<tr>
<td><code>PlayerLoggedOutEvent</code></td>
<td>the zones of the player leaving</td>
</tr>
<tr>
<td><code>EntityLeaveLevelEvent</code></td>
<td>the zones of an entity changing dimension or being unloaded</td>
</tr>
<tr>
<td><code>ServerStoppingEvent</code></td>
<td>every zone still active</td>
</tr>
</tbody>
</table>
<ul>
<li><strong>You wire nothing.</strong> Extending <code>SpreadingBlockAbility</code> is enough.</li>
<li><strong>Running alongside an addon's own copy is harmless.</strong> A zone leaves the registry when it restores,
and each restore walks a snapshot of the registry, so whichever handler runs second finds nothing
left to do. An addon can drop its copy on its next library bump rather than in lockstep.</li>
</ul>
<hr>
<h3>Fixes</h3>
<h4><code>InstantDashAbility</code> hits over <code>GetWidth()</code></h4>
<p><code>GetWidth()</code> (default <code>2.5</code>) was declared overridable and never read: the dash path was swept with the
user's entity reach instead. An override changed nothing, and the width grew in creative mode and with
any reach bonus.</p>
<p>⚠️ <strong>Every dash changes width</strong>:</p>
<table>
<thead>
<tr>
<th>Dash</th>
<th>Before</th>
<th>After</th>
</tr>
</thead>
<tbody>
<tr>
<td>Ferret Dart (InoFruits)</td>
<td>about 3, more in creative</td>
<td><strong>1.5</strong>, the width it already declared</td>
</tr>
<tr>
<td>Totsushin (InoFruits)</td>
<td>about 3</td>
<td><strong>2.5</strong></td>
</tr>
<tr>
<td>Hyozan: Kyousou (Awaken Awaken no Mi)</td>
<td>about 3</td>
<td><strong>2.5</strong></td>
</tr>
</tbody>
</table>
<p>The width no longer depends on the game mode or on reach bonuses.</p>
<h4><code>RunningSmashAbility</code> no longer hits every tick</h4>
<p>Its hit tracker was cleared every tick while its hits clear the target's invulnerability frames, so
nothing limited the rate: a target the knockback did not throw clear took the damage <strong>20 times a
second</strong>. The tracker now resets every <strong>10 ticks</strong>, the window <code>MoveAbility</code> already uses, so a
target in contact is hit about twice a second.</p>
<p>⚠️ A subclass that turns knockback off was the one hitting every tick, and loses the most. Awaken
Awaken no Mi's Reverse Slow Smash, at its default damage, drops from 16 to <strong>1.6 real HP per second</strong>
against a target in contact.</p>
<p>The 10-tick window is shared by all targets: a target first hit on the last tick of a window can be
hit once more on the next tick.</p>
<h4><code>CraftingAbility</code> shows a real message when materials are missing</h4>
<p>Its default message was a developer placeholder, <em>&quot;A message is missing here please contact the dev
to fix it.&quot;</em>, shown to every player lacking the materials unless the subclass set its own. The
default is now <strong>&quot;You do not have the materials to use this ability.&quot;</strong> It stays overridable through
the <code>message</code> field.</p>
<hr>
<h3>Deprecated</h3>
<ul>
<li><strong><code>AkumaI18n.MESSAGE_MISSING</code></strong>: use <code>MESSAGE_MISSING_MATERIALS</code>. The old name is an alias of the
new one, and its lang key <code>akumalib.ability.missing_message</code> stays mapped to the new text, so an
addon built against 2.2.0 shows the right line rather than a raw key. Both go at the next major
version.</li>
</ul>
<hr>
<h3>Notes for addon developers</h3>
<ul>
<li><strong>Bump your <code>akumalib_version</code> to <code>2.3.0</code></strong> if you rely on the zone restore: below it, your
<code>mods.toml</code> range would accept a library that restores nothing.</li>
<li><strong>If you carried your own copy of <code>SpreadingBlockCleanupHandler</code>, delete it</strong> once you require
2.3.0. Keeping it is harmless, just redundant.</li>
<li><strong>Check your dashes and running smashes in game.</strong> A dash declaring a narrow <code>GetWidth()</code> now needs
a more precise aim; a running smash without knockback deals a tenth of what it did.</li>
<li>The distributable jar still comes from <code>gradlew releaseJar</code>, in <code>build/release</code> — never from
<code>build/libs</code>.</li>
<li>Run the control build (<code>gradlew build -PakumalibFromMaven</code> in the consumer, after
<code>gradlew publishToMavenLocal</code> here) before releasing anything that depends on this version.</li>
</ul>
<hr>
<h3>Consumers</h3>
<ul>
<li><strong>Awaken Awaken no Mi</strong>, in its next release, requires AkumaLib 2.3.0 and drops its own copy of the
zone restore handler.</li>
</ul>
</div>

## 2.2.0 { #v2-2-0 }

<small>Released 2026-09-13 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8873859)</small>

<div class="changelog-body" markdown="0">
<p>Six additions and one behaviour change since 2.1.0. No existing signature moved, so an addon built
against 2.1.0 keeps compiling. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5.</p>
<p>⚠️ <strong>One default changed</strong>: a <code>TornadoEntity</code> is no longer put out by rain. See <em>Changes</em> below.</p>
<hr>
<h3>New</h3>
<h4><code>AkumaLootInjection</code> — addon fruits inside the base mod's own box pool</h4>
<p>An addon fruit could never come out of the base mod's <strong>5% tier cascade</strong> — the roll where a wooden
box upgrades into an iron one — because that nested roll resolves through a code path that skips loot
modifiers by design. Every addon fruit was therefore rarer than a base mod fruit of the same tier,
and no number in a loot file could fix it.</p>
<p>The fruit is now added as an entry <strong>inside</strong> the pool <code>mineminenomi:fruits</code>, while the table is
still being loaded:</p>
<ul>
<li><strong>Parity is weight 100</strong>, the figure every base mod fruit already carries. No share to compute and
nothing to re-tune when a fruit is added.</li>
<li><strong>The cascade works</strong>, because the upgraded roll draws from a pool that now holds the addon fruit.</li>
<li><strong>The base mod's own guard applies</strong>: the entry carries <code>FruitAlreadyExistsFunction</code>, as theirs do.</li>
</ul>
<p><code>registerFruitItem</code> injects <strong>by default</strong>, into the box matching the fruit's tier, with an
<code>inLootBoxes</code> overload to opt out. That removes a whole class of bug: a fruit registered with no loot
entry exists, drops from commands and grants its abilities, and cannot be found in survival — with
nothing logged. Two consumers had shipped exactly that.</p>
<p><code>AkumaLootInjection.addFruit(...)</code> is public for anything registered another way. Each injected table
logs one line at server start.</p>
<h4><code>BlockHighlightManager</code> — outline block positions through terrain, for one player</h4>
<p>Draws a box around scattered block positions <strong>visible through walls</strong>, sent to a single player. The
three obvious routes each fail: particles are depth-tested against terrain, glowing marker entities
cost hundreds of real entities per player, and <code>BlockOverlayManager</code> shades a contiguous zone rather
than single blocks.</p>
<pre><code>BlockHighlightManager.show(player, groupId, positions, colour, ticks);
BlockHighlightManager.clear(player, groupId);
</code></pre>
<ul>
<li>Positions travel in <strong>groups</strong>, one colour each, keyed by a UUID the caller owns.</li>
<li>A group <strong>counts itself down on the client</strong>: an ability showing something for twelve seconds sends
one packet and never has to take it away.</li>
<li>⚠️ Capped at <strong>512 positions</strong> per group, enforced when writing and when reading.</li>
<li>Cleared on level unload, so highlights never survive into the next world.</li>
</ul>
<h4><code>GrabAbility.beginGrab(user, target)</code> — a grab that is not a melee swing</h4>
<p><code>GrabAbility</code> only knew one way to catch somebody: open a reach window, then turn the next hit into
the grab. A <strong>ranged</strong> grab — a tongue, a rope, a harpoon — decides its target when a projectile
arrives, with no swing to intercept. <code>beginGrab</code> is that entry; the pull, the hold and the release
run exactly as they do for a melee catch.</p>
<ul>
<li>It applies the one-tick <code>ANTI_KNOCKBACK</code> the melee path applies. Without it, the impact that caught
the target knocks them straight back out of the grab.</li>
<li>Server side only, and it refuses to start a second grab while one is running.</li>
</ul>
<h4><code>AkumaTargeting.inCone(caster, target, halfAngleDegrees)</code></h4>
<p>The cone test two consumers were carrying as character-for-character copies. Written as a plain dot
product against a cosine rather than delegated to <code>TargetPredicate.testAdvancedInView(float)</code>, whose
float is documented nowhere. A target standing exactly on the caster counts as inside the cone.</p>
<h4><code>IAwakenZoanSmokeLayerHeadAnchor</code> — the awakened-zoan smoke follows the model's head</h4>
<p>A form implementing this marker has its smoke moved to the pivot of the morph model's head, read at
render time, before its Y/Z offsets apply. On most morph models that pivot is where the neck leaves
the body, so the offsets shrink to small corrections — and the scarf follows the model when it moves
its head.</p>
<ul>
<li>Only Y and Z follow the pivot, never X: some models shift the head group sideways and compensate in
the cubes.</li>
<li><strong>Opt-in</strong>: a form without the marker renders exactly as before.</li>
</ul>
<h4><code>AkumaRollTableModifier</code> — an insertion mode</h4>
<p><code>&quot;mode&quot;: &quot;append&quot;</code> (the default, and what every existing file already means) or <code>&quot;mode&quot;: &quot;compete&quot;</code>.
<code>compete</code> inserts the rolled loot at the <strong>front</strong> of the list, for a container that keeps only its
first match. An unrecognised value is a hard codec error rather than a silent fall back to <code>append</code>.</p>
<p>For Devil Fruit boxes you no longer need this at all — <code>AkumaLootInjection</code> handles them. It stays
for chests and any container whose pool cannot be reached.</p>
<hr>
<h3>Changes</h3>
<h4>A tornado is no longer put out by rain</h4>
<p><code>TornadoEntity</code> was a copy of the base mod's Suna Suna no Mi sandstorm, and it inherited the
sandstorm's rule: water <em>and rain</em> discard it. A generic funnel switching itself off when the weather
turns is nonsense, so the rule is now two hooks:</p>
<table>
<thead>
<tr>
<th>Hook</th>
<th>Default</th>
<th></th>
</tr>
</thead>
<tbody>
<tr>
<td><code>isQuenchedByWater()</code></td>
<td><code>true</code></td>
<td>kept — water is the universal Devil Fruit weakness</td>
</tr>
<tr>
<td><code>isQuenchedByRain()</code></td>
<td><code>false</code></td>
<td><strong>changed</strong> — override and return <code>true</code> for a sand funnel</td>
</tr>
</tbody>
</table>
<p>⚠️ <strong>This changes existing consumers.</strong> A tornado subclass that overrides neither hook now survives
rain where it did not before — AwakenAwakenNoMi's diamond funnel among them.</p>
<hr>
<h3>Fixes</h3>
<ul>
<li><strong><code>compete</code> could replace a higher-tier fruit with a lower one.</strong> The cascade pool is rolled before
the same-tier pool, so its fruit heads the list, and a <code>compete</code> insert went in front of it: the
player lost the upgrade, and nothing said so.</li>
</ul>
<hr>
<h3>Notes for addon developers</h3>
<ul>
<li><strong>Bump your <code>akumalib_version</code> to <code>2.2.0</code></strong> so your <code>mods.toml</code> range refuses an older library rather
than loading against one and crashing during registration.</li>
<li>⚠️ <strong>If you shipped loot modifier files for Devil Fruit boxes, delete them.</strong> With injection on by
default, keeping them makes a fruit appear in the pool <em>and</em> get inserted by the modifier.</li>
<li>The distributable jar still comes from <code>gradlew releaseJar</code>, in <code>build/release</code> — never from
<code>build/libs</code>.</li>
<li>Run the control build (<code>gradlew build -PakumalibFromMaven</code> in the consumer, after
<code>gradlew publishToMavenLocal</code> here) before releasing anything that depends on this version.</li>
</ul>
<hr>
<h3>Consumers released alongside</h3>
<ul>
<li><strong>Awaken Awaken no Mi 1.1.0</strong> requires AkumaLib 2.2.0: its twelve new awakened forms place their
smoke with the head anchor.</li>
</ul>
</div>

## 2.1.0 { #v2-1-0 }

<small>Released 2026-09-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8853606)</small>

<div class="changelog-body" markdown="0">
<p>Six additions since 2.0.0. Everything here is <strong>additive</strong> — no existing signature moved, so an addon
built against 2.0.0 keeps compiling. That is why this is a minor bump.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5.</p>
<hr>
<h3>New</h3>
<h4><code>MorphGates</code> — a factory for <code>requiresMorph</code> conditions</h4>
<p>Every ability locked to a form was writing the same use-condition by hand, and a form gate that is
subtly wrong fails in the worst possible way: the ability is simply usable out of shape, which nothing
logs and nobody notices until somebody tries it. One addon had eleven such copies. They are now one
constant each.</p>
<h4><code>MorphStats</code> — a builder for a morph ability's attribute block</h4>
<p>A Zoan form is mostly a wall of attribute modifiers — speed, armour, knockback resistance, step
height, jump height, reach — and the base mod's own morphs write them out longhand. This builds the
block instead, which makes two forms of the same fruit readable side by side and stops the modifier
UUIDs being copy-pasted between them.</p>
<p><code>onlyWhile(...)</code> adds a <strong>conditional block</strong>: a set of modifiers that applies only while some
predicate holds, so a form that is faster in water or heavier on land is one declaration rather than
a tick handler.</p>
<h4><code>AkumaTargeting</code> — the target-picking helpers</h4>
<p>Consolidates the entity selection every ability was reimplementing, and — more usefully — <strong>documents
which of them exclude the caster and which do not</strong>. That distinction had already produced two
shipped bugs in a consumer, where a technique with a radius damaged the person who used it.</p>
<h4><code>AmplifiedPresentation</code> and the amplification bus</h4>
<p>The pattern where a form amplifies its own fruit's kit — the base mod does it with Venom Demon and
Shinokuni — has three axes: the numbers, the shape of the technique, and its name and icon. The third
is pushed once by the form rather than polled by each technique, and that is the part a sixth ability
in a kit forgets.</p>
<p><code>AmplificationBus.push(entity, amplified, ...abilities)</code> is the whole of the wiring;
<code>IAmplifiableAbility</code> and <code>AmplifiedPresentation</code> are what a technique implements to answer.</p>
<h4><code>MarkerEffect</code> — a base for effects that are read, not felt</h4>
<p>An effect that exists only so something else can ask about it has no per-tick work, and saying so
matters: returning true from <code>isDurationEffectTick</code> asks the game to tick it every single tick for
nothing. It also settles the client-visibility override that, left at its default, makes an effect
exist only on the server — so the overlay is never painted and the failure looks like the colour
being wrong rather than like the effect being invisible.</p>
<h4><code>OverlayEffect</code> — a marker that also tints the body it is on</h4>
<p>Adds the body tint on top of <code>MarkerEffect</code>. ⚠️ <strong>The alpha has to be spelled out</strong>: <code>new Color(rgb)</code>
fills it in at 255, which paints the body a flat silhouette with no skin left underneath. Two
calibrated values are documented on the class — around 100 for something the user wears and has to
stay readable through, around 150 for a mark whose whole job is to be impossible to miss.</p>
<p>⚠️ The amplifier on such an effect is <strong>not always a potency</strong>. An instance carries a duration and an
amplifier and nothing else, so it is the only place a per-application value can travel — one consumer
puts a <code>DyeColor</code> id there, which is what makes sixteen colours one registered effect instead of
sixteen.</p>
<hr>
<h3>Documentation</h3>
<p>Three corrections, each of which had already cost somebody a wrong answer:</p>
<ul>
<li><strong><code>ModAttributes.STEP_HEIGHT</code> is an alias, not an inert attribute.</strong> It resolves to Forge's own, so
writing to it works and reading the Forge one back reflects it.</li>
<li><strong>What does and does not exclude the caster</strong>, spelled out per helper rather than left to be
discovered by damaging yourself.</li>
<li><strong>Only one of <code>MarkerEffect</code>'s four overrides was ever load-bearing</strong> — the other three restate
defaults, and the class says which is which so a subclass knows what it is actually inheriting.</li>
</ul>
<hr>
<h3>Notes for addon developers</h3>
<ul>
<li><strong>Bump your <code>akumalib_version</code> to <code>2.1.0</code></strong> so your <code>mods.toml</code> range refuses an older library
rather than loading against one and crashing during registration.</li>
<li><code>gradlew build</code> leaves a <strong>mapped</strong> jar in <code>build/libs</code>; the distributable comes from
<code>gradlew releaseJar</code>, in <code>build/release</code>. The two are indistinguishable by eye, and shipping the
mapped one produces a mod that loads and then fails on its first Minecraft call.</li>
<li>Consumers resolving AkumaLib from Maven need <code>gradlew publishToMavenLocal</code> in this checkout first.</li>
<li>⚠️ <strong>Run the control build before releasing anything that depends on this.</strong> The composite build
(<code>includeBuild('../AkumaLib')</code>) puts this project's classes on the classpath directly, which hides a
resource missing from the packaged jar completely — a lang file, a texture, <code>mods.toml</code> itself.
<code>gradlew build -PakumalibFromMaven</code> in the consumer is the only build that would catch it.</li>
</ul>
</div>

## 2.0.0 { #v2-0-0 }

<small>Released 2026-09-07 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8831768)</small>

<div class="changelog-body" markdown="0">
<p>Ten changes since 1.0.0. Everything here is <strong>additive</strong> — no existing signature moved, so an addon
built against 1.0.0 keeps compiling.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong> and <strong>Mine Mine no Mi</strong> 0.11.5.</p>
<hr>
<h3>New</h3>
<h4><code>GrabAbility</code> — a base class for grabs</h4>
<p>Mine Mine no Mi has exactly one worked grab, <code>SpinningBrawlAbility</code>, and roughly two thirds of it is
plumbing rather than technique. This class owns that part: the four-way state machine behind the key,
the reach window that turns the first entity struck into the grabbed target, the hold, and a cooldown
that runs once however the grab ends — at full price only if the grab actually connected.</p>
<p>A subclass provides three things: what happens on the catch, on each tick of the hold, and on release.
The throw is deliberately left out, so a technique can end by hurling its target or by dropping it.</p>
<h4><code>BarrelRollAnimation</code> — the missing roll axis</h4>
<p><code>ForwardRollAnimation</code> somersaults; the base mod's <code>YAW_SPIN</code> pirouettes. Neither is a body spinning
about the axis it faces along. Typed on <code>EntityModel</code> rather than <code>HumanoidModel</code>, so it is not
restricted to player-shaped models.</p>
<h4><code>ProduceItemAbility</code> — for fruits that make their own substance</h4>
<p>The counterpart of <code>CraftingAbility</code>. Crafting is materials in, result out — a recipe, a cost, a
failure message. A fruit producing salt, ink, honey or bone has none of those, because the user <em>is</em>
the material. On <code>CraftingAbility</code> such an ability spends three abstract methods saying nothing and
carries a charge component it never starts.</p>
<p>A subclass provides the stack, and optionally a sound. A full inventory and a holder with no inventory
at all are both handled here.</p>
<h4><code>BoomerangProjectile</code> — an out-and-back projectile</h4>
<p>The base mod's <code>ChakramEntity</code> has reusable return maths but an unusable base class: it extends
<code>AbstractArrow</code> and hurts with a vanilla trident source, which carries no <code>AbilityCore</code> and therefore
skips the ability damage pipeline entirely. This extends <code>NuProjectileEntity</code> like every other ability
projectile and borrows only the steering.</p>
<h4><code>registerFruitItem</code> — group a fruit's abilities</h4>
<p><code>registerItem</code> was the wrong entry point for a Devil Fruit and nothing said so. The difference is one
call, <code>AbilityGroups.addFruitGroup</code>, and it is what ties a fruit's moves together in the ability menu.
Registered as a plain item, a fruit loads, drops, is edible and grants its abilities — ungrouped.
Nothing logs it; it shows up only when a player opens the menu.</p>
<h4><code>akumalib:roll_table</code> — a loot modifier consumers drive from data</h4>
<p>Addons need to add items to loot tables they do not own. Minecraft loot tables do not merge, so the
only supported route is a Forge global loot modifier, which needs a codec registered in Java — and the
codec is identical for every addon. Consumers now ship JSON only.</p>
<hr>
<h3>Fixed</h3>
<h4>The loot modifier never rolled its table</h4>
<p>It had never worked. Every invocation logged <code>Detected infinite loop in loot tables</code> and contributed
nothing. Found after about fifty wooden Devil Fruit boxes in a dev client produced no drop against a
0.208 chance — roughly 1 in 116,000 of being luck.</p>
<h4>Opening a box could crash the server thread</h4>
<p><code>StackOverflowError</code>, from the modifier re-entering itself: every public <code>getRandomItems*</code> overload
funnels into one private method that calls <code>ForgeHooks.modifyLoot</code>, so rolling a table from inside a
modifier re-enters the modifier pipeline with the same context. The nested table is now rolled raw.</p>
<hr>
<h3>Notes for addon developers</h3>
<ul>
<li><code>gradlew build</code> leaves a <strong>mapped</strong> jar in <code>build/libs</code>; the distributable comes from
<code>gradlew releaseJar</code>, in <code>build/release</code>. The two are indistinguishable by eye, and shipping the
mapped one produces a mod that loads and then fails on its first Minecraft call.</li>
<li>Consumers resolving AkumaLib from Maven need <code>gradlew publishToMavenLocal</code> in this checkout first.</li>
<li>Bump your <code>akumalib_version</code> to <code>2.0.0</code> so your <code>mods.toml</code> range refuses an older library rather
than loading against one and crashing during registration.</li>
</ul>
</div>

## 1.0.0 { #v1-0-0 }

<small>Released 2026-09-03 · [Download](https://www.curseforge.com/minecraft/mc-mods/akumalib/files/8799343)</small>

<div class="changelog-body" markdown="0">
<p><strong>AkumaLib</strong> is a shared ability framework for <a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-mod" rel="nofollow">Mine Mine no Mi</a> addons.</p>
<blockquote>
<p>⚠️ <strong>This is a library, not a content mod.</strong> On its own it adds <strong>no fruits, no abilities and no items</strong> — nothing will change in your game. Install it only because another mod requires it.</p>
</blockquote>
<hr>
<h3>For players</h3>
<p>Install it alongside Mine Mine no Mi and the addon that asked for it. That's all there is to do.</p>
<p><strong>Requires</strong></p>
<ul>
<li>Minecraft <strong>1.20.1</strong></li>
<li>Forge <strong>47.4.18</strong> or newer</li>
<li>Mine Mine no Mi</li>
</ul>
<p><strong>Known consumers</strong></p>
<ul>
<li><a href="https://www.curseforge.com/minecraft/mc-mods/awaken-awaken-no-mi" rel="nofollow">Awaken Awaken no Mi</a> 1.0.0 — the addon AkumaLib was extracted from</li>
</ul>
<hr>
<h3>For addon developers</h3>
<p>Mine Mine no Mi gives you <code>Ability</code> and a set of components. Everything above that — a zone that charges and expands, a wave that converts terrain, a passive that grants attribute bonuses under a condition — you would otherwise write yourself, slightly differently each time. AkumaLib is that layer, extracted once and shared: <strong>65 classes, 17 ability base classes, 12 utilities</strong>.</p>
<h4>Ability base classes</h4>
<table>
<thead>
<tr>
<th>Class</th>
<th>For</th>
</tr>
</thead>
<tbody>
<tr>
<td><code>ZoneAbility</code></td>
<td>a charged spherical zone applying effects continuously</td>
</tr>
<tr>
<td><code>SpreadingBlockAbility</code></td>
<td>a zone that replaces ground blocks and restores them at the end</td>
</tr>
<tr>
<td><code>DomainAbility</code></td>
<td>the shared parent of both, carrying the four-slot <code>ZoneSoundSet</code></td>
</tr>
<tr>
<td><code>BlockWaveAbility</code></td>
<td>a radial wave converting blocks outward — sphere, surface or terrain-following</td>
</tr>
<tr>
<td><code>ConditionalStatPassiveAbility</code></td>
<td>a passive granting attribute bonuses while a condition holds</td>
</tr>
<tr>
<td><code>AuraAbility</code></td>
<td>a passive aura ticking every nearby enemy</td>
</tr>
<tr>
<td><code>StompAbility</code> · <code>MoveAbility</code> · <code>InstantDashAbility</code></td>
<td>charged stomp, continuous dash, teleport dash</td>
</tr>
<tr>
<td><code>BlockUseAbility</code> · <code>CraftingAbility</code> · <code>TransmutationAbility</code> · <code>GroundAbility</code></td>
<td>smaller bases</td>
</tr>
</tbody>
</table>
<h4>Utilities</h4>
<p><code>PropagationHelper</code> (BFS propagation with easing), <code>BlockPlacingHelper</code>, <code>AttributeBonusHelper</code> (idempotent attribute modifiers), tooltip helpers, plus morph, animation and networking scaffolding.</p>
<h4>Why the base classes carry so many warnings</h4>
<p>Most exist because something shipped broken first. Extending the class gets you the fix for free:</p>
<ul>
<li><code>SpreadingBlockAbility</code> restores blocks through <code>Block.updateFromNeighbourShapes</code> — putting a remembered state back raw leaves a grass block flagged <code>snowy</code> under open sky.</li>
<li>Its zones are tracked statically and restored on <code>PlayerLoggedOutEvent</code>, because the tick that drains the restore queue stops the moment the holder leaves — and the blocks stayed <strong>permanently</strong>.</li>
<li><code>ConditionalStatPassiveAbility</code> applies and removes idempotently rather than on transitions: <code>addPermanentModifier</code> persists in NBT, and a reconnect turned a conditional bonus into a permanent one.</li>
<li>It also hooks <code>DisableComponent.addStartEvent</code>, because a Devil Fruit passive <strong>is</strong> disabled the moment its holder gets wet, and <code>PassiveAbility.tick()</code> stops dispatching before it can clean up.</li>
</ul>
<h4>Adding it to your project</h4>
<pre><code># gradle.properties
akumalib_version=1.0.0
</code></pre>
<pre><code>// build.gradle
implementation fg.deobf(&quot;com.inovactio:akumalib:${akumalib_version}&quot;)
</code></pre>
<pre><code># mods.toml
[[dependencies.yourmod]]
    modId = &quot;akumalib&quot;
    mandatory = true
    versionRange = &quot;[${akumalib_version},)&quot;
    ordering = &quot;AFTER&quot;
    side = &quot;BOTH&quot;
</code></pre>
<hr>
<h3>⚠️ API stability</h3>
<p>Publishing freezes the API. From 1.0.0 onward, a breaking change to the shared surface is a <strong>major</strong> version bump and forces a synchronised release of the library and every consumer. Your <code>versionRange</code> should exclude the next major.</p>
<hr>
<p><em>All Rights Reserved.</em></p>
</div>
