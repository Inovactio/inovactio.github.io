# Changelog

Every Race Race no Mi release, newest first: for Minecraft 1.20.1 (Forge) and, since 2026-12-10, for Minecraft 1.21.1 (NeoForge; the entries say "for Minecraft 1.21.1"). 1.0.0 for 1.21.1, a beta, kept the version number of the 1.20.1 version it was ported from; 1.1.0, the first stable version on 1.21.1, 1.1.1 and 1.2.0 are published for 1.21.1 only. Both lines are published on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/all).

## 1.2.0 for Minecraft 1.21.1 { #v1-2-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2027-01-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/10823580)</small>

<div class="changelog-body" markdown="0">
<p><strong>The Lunarians' black wings fly as in the anime, and Living Wall really protects your friends</strong>: it stops arrows and shots
too. Demon Leap and Eleclaw land on their target whatever key you hold, and eleven abilities show their true damage.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or newer and
<strong>AkumaLib 7.5.0 for 1.21.1</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> 1.1.1 for 1.21.1 is
optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update Race and AkumaLib together, on the server and on every client</strong>: this version does not start with an older
AkumaLib.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Lunarians: Black Wings flies as in the anime.</strong> The user stands up in place, lies along a fast flight, goes head down in a
    dive, leans into the turns and rears up before the ground. The wings strike with Wing Gust, and abilities show their
    gestures in the air. NPCs fly the same way. Speed, height and cooldown do not change.</li>
<li><strong>Buccaneers: Living Wall stops arrows and shots</strong> that come from the front, not only blows. An NPC who raises it covers the
    NPCs of its side behind it.</li>
<li><strong>Servers: the masters' fee is a setting.</strong> <code>mastersFee</code>, in the <code>[arts]</code> part of <code>config/racenomi-server.toml</code>: what the
    Rokushiki instructor and the Fish-Man Karate master ask for their trial, 5000 belly by default, 0 for free.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Kuja: the snake bites whoever your abilities wound</strong>, between your orders, as it did for a blow by hand.</li>
<li><strong>Every race hold lets go</strong> of a body that dodges or turns to its element, as Mine Mine no Mi's grabs do: Giant's Grip, Crushing
    Hold, Bear Hug, Neck Coil, Arm Sling, Serpent Bind, Franky Kentauros and Winch Danton. Hardening Haki keeps hold of a Logia's body.</li>
<li><strong>Bear Hug and Neck Coil cool down faster when you let go early</strong>: for the time held, a quarter of the cooldown at least.
    Crushing Hold already did.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Demon Leap and Eleclaw thrown at an enemy come down on it</strong> whatever movement key you hold. Holding forward threw Demon Leap 8 blocks
    too far, for no damage.</li>
<li><strong>Eleclaw, Comet Rabbit and Demon Leap on a slow connection</strong>: a leap made while running no longer ends where it began.</li>
<li><strong>Eleven abilities show their real damage in their tooltip.</strong> Giant's Grip, Impact, Dial Blend, Divine Stride, Breath Gale,
    Undertow and Sparking Blast showed 2.5 times too little. Crushing Hold, Neck Coil, Arm Sling (the slam) and Answering Fist
    (its most) showed 2.5 times too much. Only the text changes, the damage is the same.</li>
<li><strong>Percentages are written properly</strong> on the race pages and in the character creator: "+25 %", where it said "+%25" or only
    "+25".</li>
</ul>
</div>

## 1.1.1 for Minecraft 1.21.1 { #v1-1-1-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-26 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/10631292)</small>

<div class="changelog-body" markdown="0">
<p><strong>Three race rules that did nothing in a fight now work</strong>: the Buccaneer's Answering Fist, the Lunarian's flame and the
crying Oni. The Snake Bow fires the Sniper abilities, two teachers get a spawn egg, and rushes hit everyone they go through
on a slow connection.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or newer and
<strong>AkumaLib 7.4.0 for 1.21.1</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> 1.1.1 for 1.21.1 is
optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update Race and AkumaLib together, on the server and on every client</strong>: this version does not start with an older
AkumaLib.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Spawn eggs for the two teachers</strong>: the Rokushiki Instructor and the Fishman Karate Master, in the Race tab and in the Spawn
    Eggs tab. A teacher placed with an egg never disappears.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Answering Fist</strong> (Buccaneer) hits harder the more health the user lost in the last 5 s, up to twice, as its tooltip says.
    In a fight it always hit like a plain punch.</li>
<li><strong>Lunarian: a heavy blow puts the flame out</strong> for 4 s, when the user really loses a quarter of their health or more to it,
    after the half that the lit flame keeps off. No blow did it before.</li>
<li><strong>Oni: Drunken Moods, crying</strong> heals the user by a quarter of the health their blows take. It never healed in a fight.</li>
<li><strong>The Snake Bow fires the Sniper abilities.</strong> The arrow flew as a plain one.</li>
<li><strong>Rushes hit everyone they go through on a slow connection</strong>: Underfoot Dash, Flameless Rush, Elbaf Charge, Buccaneer Charge,
    Henry Blazer, Mink Assault, Mo Golova, Inu Odoshi, Aka Byobu, Moon Rabbit and Moon Raid. They missed those met on the last
    steps.</li>
<li><strong>A cyborg part or a Raid Suit taken off in a challenge</strong> no longer leaves its abilities behind once back home.</li>
<li><strong>An Oni on hands and feet in a hybrid form</strong>: the muzzle, the ears and the fur stay on the head and the arms.</li>
</ul>
</div>

## 1.1.0 for Minecraft 1.21.1 { #v1-1-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-19 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/10424305)</small>

<div class="changelog-body" markdown="0">
<p><strong>The first stable version on 1.21.1.</strong> After the 1.0.0 beta, Race Race no Mi moves to the release channel. The Kuja
snake now fights at your side, Electro crackles round a Mink's hands the whole time it is on, the Haki aura covers a
cyborg arm again, and a long-bodied race keeps its body under a hybrid form.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> and
<strong>AkumaLib 7.3.0 for 1.21.1</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> 1.1.1 for
1.21.1 is optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update Mine Mine no Mi to 0.11.1 and AkumaLib to 7.3.0 on the server and on every client</strong> together with
Race: this version does not start with Mine Mine no Mi 0.11.0.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>The Kuja snake fights for you between orders.</strong> While it follows you, the snake from Serpent Call bites, every
  2 seconds, whoever hurt you, whoever you hit in the last 5 seconds, or whoever hurt it, within 16 blocks, with
  Serpent Strike's bite (Poison I). Your orders (Serpent Strike, Serpent Bind, Snake Bow, the Volley) still come first
  and take it over at once.</li>
<li><strong>Electro sparks the whole time it is on</strong>: white and cyan arcs crackle round a Mink's hands and along what they
  hold, in first and third person, on players and Mink NPCs.</li>
<li><strong>A long body keeps its race under a hybrid form</strong>: a Longleg keeps his long legs, a Longarm his long arms, a
  Snakeneck his neck and a Buccaneer his broad chest in the hybrids that are a man with additions (wings, a flower, a
  shell, horns), and a size form such as Deka makes the same body bigger. Sky wings, antennae, mink ears, fins and tails
  stay under such a form unless the form takes that spot itself.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Pirate NPCs no longer wear the base mod's three fishman pirate skins</strong> with Race installed: they get a pirate skin
  of a normal tone instead. A base fishman stays a fishman; Race's own fishmen are unchanged.</li>
<li><strong>The races' order in the Character Creator book</strong>: Wotan, then the Longarm Tribe, the Longleg Tribe, the Snakeneck
  Tribe, the Half Giant, the Kuja and the Three-Eye Tribe, as on the site.</li>
<li><strong>Dengeki Kick's path</strong> (Dengeki Blue) grows with your size as Mink lightning does: a giant Blue's path is a little
  denser than before.</li>
<li><strong>"You must be on the ground to use this ability."</strong>: the refusal of Electrical Shower, Mink Leap, Demon Leap, Demon
  Quake and Tail Hammer is the one every mod now shares.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>The Armament Haki aura shows over a cyborg arm</strong> again, in the piece's shape, in first and third person.</li>
<li><strong>A Mink whose connection drops mid-leap</strong> no longer lands the leap's blow.</li>
<li><strong>A creature that loses its last lineage trait</strong> no longer keeps the trait's altitude, sea or bare-hands bonuses.</li>
</ul>
<p>Where each change is on this site: <a href="../kuja/#serpent-call">Serpent Call</a>, <a href="../minks/#electro">Electro</a>,
<a href="../race-and-style/#forms">Under a Devil Fruit form</a>, <a href="../npcs/#born">NPCs born of a race</a>,
<a href="../race-and-style/#creator-book">The creator book</a>, <a href="../modified-humans/#dengeki-blue">Dengeki Blue</a>,
<a href="../cyborgs/#body">The cyborg body</a>, <a href="../minks/#eleclaw">Eleclaw</a> and <a href="../minks/#comet-rabbit">Comet Rabbit</a> (Mink Leap),
<a href="../other-mods/#lineage-factor">Lineage Factor</a>.</p>
</div>

## 1.0.0 for Minecraft 1.21.1: beta { #v1-0-0-1-21-1 }

<small>Beta for Minecraft 1.21.1 (NeoForge), 2026-12-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/10216400)</small>

<div class="changelog-body" markdown="0">
<p><strong>Race Race no Mi comes to Minecraft 1.21.1 and NeoForge.</strong> This is Race Race no Mi 1.0.0, the same version as on
1.20.1, with the same races, arts and techniques, rebuilt for the 1.21.1 port of Mine Mine no Mi. It is a <strong>beta</strong>:
please report what goes wrong.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.0</strong> and
<strong>AkumaLib 7.1.0 for 1.21.1</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> 1.1.0 for
1.21.1 is optional. Install it on the client and on the server.</p>
<p>⚠️ <strong>Start a new world.</strong> A 1.20.1 world is not converted: the 1.21.1 line starts on new worlds.</p>
<hr />
<h2>What is different from 1.20.1</h2>
<ul>
<li><strong>Armour counts twice, as in 1.21.</strong> The game's own armour lowers a blow first, then the base mod takes off its
  own protection: a body with 10 armour points takes about 20 % less than on 1.20.1. Piercing techniques (Ultimate
  Hammer, Rokuogan) pierce the base mod's share only.</li>
<li><strong>Knockback follows 1.21.</strong> A blow pushes its target away from what hit it, not always away from the attacker.</li>
<li><strong>Changing form keeps your share of health</strong>, as every form of the 1.21.1 line does.</li>
<li><strong>A Buccaneer's will holds on the death itself.</strong> A killing blow still leaves 1 health once every 5 minutes, and it
  now also saves a Buccaneer who was already at 1 health, as a Totem would.</li>
<li><strong>The base mod's Hasshoken and sword-style techniques are gone</strong> from its 1.21.1 version.</li>
</ul>
<h2>Kept as on 1.20.1</h2>
<ul>
<li><strong>Stealth's ambush</strong> still strikes twice as hard from hiding.</li>
<li><strong>Living Wall, Neck Sway, Foresight Counter and Third Eye Awakening</strong> react to a blow on a player in Peaceful and in
  creative too.</li>
<li><strong>Rock Hurl</strong> throws its rock forwards: the base mod's 1.21.1 aim no longer catches the rock in the user's hands.</li>
<li><strong>The Tontatta Lance</strong> counts as a spear for other mods (common tag <code>c:tools/spear</code>).</li>
</ul>
</div>

## 1.0.0 { #v1-0-0 }

<small>Released 2026-12-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/10137600)</small>

<div class="changelog-body" markdown="0">
<p><strong>Every race is in: the Race Race no Mi leaves the beta.</strong> Six new races join the creator book: the <strong>Half Giant</strong>, the
<strong>Kuja</strong>, the <strong>Three-Eye tribe</strong> and the three long-limbed tribes (<strong>Longarm</strong>, <strong>Longleg</strong>, <strong>Snakeneck</strong>). The
<strong>Rokushiki</strong> and <strong>Fish-Man Karate</strong> are now arts taught by a master after a trial, open to every race. NPCs of every
race fight with their race's techniques, and pirates, Marines and prisoners are born of the races the lore gives them.
The Oni and the Tontatta get new techniques, the cyborgs a module that holds a second Devil Fruit, and every race's
numbers went through a balance pass.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 7.1.0</strong> or newer
(with an older AkumaLib the game stops at start-up).
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a>,
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-impel-down">Impel Down</a> and
<a href="https://www.curseforge.com/minecraft/mc-mods/cruise-cruise-no-mi">Cruise Cruise no Mi</a> are optional.
Needed on both the client and the server.</p>
<p>⚠️ <strong>Update AkumaLib to 7.1.0 first</strong>, on the server and every client (its network protocol changed).</p>
<p>⚠️ <strong>Rokushiki and Fish-Man Karate are taught now.</strong> Nobody knows the Rokushiki by birth any more, humans included:
find the Marine instructor. A Wotan is no longer born to Fish-Man Karate: he learns it from the master. What you had
already unlocked stays yours (see "Old saves" below).</p>
<hr />
<h2>New races</h2>
<ul>
<li><strong>Half Giant</strong>: a man's body made bigger, from twice to three times a man (slider by 0.125). Up to 2.125 he still
  rides a horse, a boat or a minecart, sleeps in a man's bed and hunches through a man's door; above it he lives as a
  giant (no vanilla mount, the giants' hunch and couch). At every size he works blocks by zones as the giants do (2x2x2
  under 2.5, 3x3x3 from it) and shares their techniques; a small Half Giant's Giant's Grip holds a man's body.</li>
<li><strong>Kuja</strong>: the warriors of Amazon Lily (among the NPCs, women only). Kuja Blood: Haki learnt faster and earlier, any bow drawn faster, arrows
  that hit harder. Their snake, worn over the body, comes out with <strong>Serpent Call</strong>: it follows you, grows with your
  Doriki, and is sent at your enemy by <strong>Serpent Strike</strong> and <strong>Serpent Bind</strong>, while the <strong>Snake Bow</strong> (unlimited, in
  your snake's colours) and the <strong>Kuja Volley</strong> guide their arrows at its prey.</li>
<li><strong>Three-Eye tribe</strong>: a third eye painted on the brow. Three-Eye Blood: Observation Haki learnt faster, its aura
  reaches further, Future Sight earlier. <strong>Third Eye Glare</strong>, <strong>Foresight Counter</strong>, <strong>Opening Strike</strong> and <strong>Third Eye
  Awakening</strong>.</li>
<li><strong>Longarm tribe</strong>: arms with two elbows. Longarm Blood reaches further. <strong>Reaching Fist</strong>, <strong>Long Grab</strong>, <strong>Wide
  Sweep</strong>, <strong>Arm Sling</strong>, and <strong>Arm Vault</strong>: the long arms grip a block up to 20 blocks away and fling you to it.</li>
<li><strong>Longleg tribe</strong>: long legs with knees, a higher step, a faster stride and softer falls. <strong>Long Stride</strong>, <strong>Great
  Leap</strong>, <strong>Low Sweep</strong> and <strong>Falling Heel</strong> (Black Leg users hit and go further).</li>
<li><strong>Snakeneck tribe</strong>: a long neck that bends at three joints; the Observation aura reaches further. <strong>Long
  Headbutt</strong>, <strong>Neck Whip</strong>, <strong>Neck Coil</strong> and <strong>Neck Sway</strong>.</li>
<li>Each new race has its <strong>Lineage Factor</strong>, and NPCs may be born of it.</li>
</ul>
<h2>Taught arts</h2>
<ul>
<li><strong>Rokushiki</strong>: taught by a <strong>Marine instructor</strong>, to anyone who passes his trial, whatever the race. One mark, then
  the six techniques to buy in the tree; <strong>Rokuogan</strong> opens once the six are bought. New bonus nodes: <strong>Tekkai Go</strong>,
  <strong>Rankyaku Ran</strong> and <strong>Shigan Oren</strong>. Rokuogan's wave now goes through those behind the one struck. The race page of
  the character screen counts each technique's uses. Humans cool their Rokushiki 15 % quicker; other races pay more
  training points for it.</li>
<li><strong>Fish-Man Karate</strong>: fishmen and merfolk are born to it. Anyone else is taught by the <strong>Fish-Man Karate master</strong>
  (he visits beaches and Cruise villages) after his trial, or by a player who knows it. Wotans learn the whole art.
  The karate was redone after the canon: <strong>Uchimizu</strong>, <strong>Kachiage</strong>, <strong>Samehada</strong>, <strong>Karakusagawara</strong>, <strong>Yarinami</strong>,
  <strong>Murasame</strong>, <strong>Mizu Osu</strong>, <strong>Mizu Shuryudan</strong>, <strong>Mizu Taiho</strong>, and the new <strong>Senmaigawara Seiken</strong>, <strong>Samegawara
  Seiken</strong>, <strong>Kairyu Ipponzeoi</strong> (a column of sea water heaved up and thrown over), <strong>Uzushio Ipponzeoi</strong> (a wheel of
  water and a whirlpool), <strong>Yabusame</strong> (arrows of water) and <strong>Buraikan</strong> (a ball of water driven down the line like a
  drill, breaking the wall it meets). The fists' shock goes through water. Shark on Tooth (a water drill and a jaw)
  and Two Fish Engine (a torpedo) for the right fish.</li>
<li>The masters fight back with their own art's techniques.</li>
</ul>
<h2>Every race</h2>
<ul>
<li><strong>NPCs fight with their race</strong>: every active technique of every race has an NPC version, with its own way of being
  used (a Sky Leap on a foe, a Coup de Boo to escape, a Skywalk to climb, Electro and Sulong for minks...). NPCs of one
  faction count each other as allies.</li>
<li><strong>Races by faction, from the lore</strong>: pirate crews of a single race, the Kuja among the pirates (women only), races
  far rarer among the Marines. With Impel Down, prisoners are of every race too.</li>
<li><strong>Race and fighting style</strong>: a few pairs hit 25 % harder, and the book says so: giants and Swordsmen, minks and
  Swordsmen or Brawlers, sky people and the Art of Weather, cyborgs and Snipers, Longarms and Brawlers, Longlegs and
  Black Leg, Snakenecks and Brawlers or Snipers.</li>
<li><strong>Gauges on the screen</strong> in combat mode: the sky people's altitude bonus, the Lunarian's flame, the Oni's drunken
  mood (a client option hides them).</li>
<li><strong>The creator book</strong> shows each race's stat lines; the character screen has a Race page.</li>
<li><strong>Auto-Crawl</strong> (Options &gt; Controls, on by default): a big body that meets a low ceiling crawls by itself, and stands
  up beside a block instead of staying bent. Oni, Buccaneers and small Half Giants hunch through an open oak door.</li>
<li><strong>Poses and first-person gestures</strong> for the race techniques, and the techniques' own sounds.</li>
<li><strong>The whole mod in French.</strong></li>
</ul>
<h2>Oni and Tontatta</h2>
<ul>
<li><strong>Oni</strong>: <strong>Thunder Club</strong> and <strong>Drunken Moods</strong>, ten horn shapes instead of five. Drunk gives +10 % damage a level
  but no more resistance.</li>
<li><strong>Tontatta</strong>: <strong>Tontatta Swing</strong>, <strong>Weapon Snatch</strong> and the <strong>Tontatta Lance</strong> passive; four new tails (seven in all) and seven noses.</li>
</ul>
<h2>Cyborgs and modified humans</h2>
<ul>
<li><strong>Green Blood Heart</strong>: a chest module that holds a second Devil Fruit. Each use of its techniques costs 15 cola. Its
  plan is found in labs.</li>
<li><strong>One item per part</strong>, the tier carried by the item: your old parts are changed as they load, nothing is lost.</li>
<li><strong>Balance</strong>: parts hit x1.0 / x1.3 / x1.6 by tier (iron / diamond / netherite), so every iron part hits less than
  before (Franky Radical Beam: 50 instead of 90). Tsuiseki Hodan needs netherite shoulders. Chest and shoulders together give at most 20 armour.</li>
<li><strong>Modified humans</strong>: one Raid Suit colour per player, picked by the first ration box; any box after gives that
  colour. A suit's techniques open with your Doriki at no price, and its bare-handed bonus grows with it. Traders fear
  a modified human instead of refusing him: they buy at 1.25 times the price and pay 25 % less. Stealth: the first blow out of hiding reveals you and deals double.
  A player who changes race forgets the suit's colour and the box: back as a modified human, a new box and a new choice.</li>
</ul>
<h2>Balance</h2>
<ul>
<li><strong>Humans</strong>: Haki experience x1.5 (Doriki stays x1.25).</li>
<li><strong>Giants</strong>: Stomp deals 10 real health to each body (20 at a giant's size). The Ancient giant walks and strikes 10 %
  slower, takes 15 % more from arrows and explosions, and can be pushed back.</li>
<li><strong>Lunarians</strong>: lit, they walk 15 % slower; a fire technique or a blow of a quarter of their health puts the flame out
  for 4 s.</li>
<li><strong>Minks</strong>: below 4000 Doriki, the Sulong is poorly controlled: it ends by itself after half a full-moon night and
  tires you twice as long.</li>
<li><strong>Fish-Man Karate</strong>: every technique's damage and cooldown were set again (all of them on the art's page of the
  wiki). A taught student pays 1.5 times the training points and gets a smaller water bonus on a few techniques.</li>
<li><strong>Sky people</strong>: Sky Island's Jet, Ball and Water Dials grow with their dial bonus. Axe Slash now gets the Art of
  Weather's x1.25 like the other dial techniques (10 instead of 8).</li>
<li><strong>Minks</strong>: Electro adds to the blow it rides on.</li>
<li><strong>Sizes counted once</strong>: some techniques of big bodies counted the size twice (Impact, the cyborg's blasts).</li>
</ul>
<h2>Fixes</h2>
<ul>
<li>The Raid Suit stays on leaving the End; taking it off and on again no longer makes its techniques ready; its parts
  and the cyborg parts are drawn right for players who arrive later.</li>
<li>Shoulder Carry sets the one carried beside the shoulder, not on the giant's head or in the ceiling.</li>
<li>Cola Overdrive gives the figures of the fridge fitted.</li>
<li>Germa Boots: hovering no longer kicks you for flying.</li>
<li>Giant hands: no liquids taken, protected spawn and world border respected.</li>
<li>Third Eye Glare breaks a charge cleanly. Black Wings' end no longer cuts a fruit's flight.</li>
<li>Stealth: Ambush never lands in a wall, a potion's invisibility is kept.</li>
<li>Coup de Vent no longer throws its user up; Henry Cracker keeps its six strikes on a lagging server.</li>
<li>Arlong, Kuroobi and Chew keep their own colours: no more fishman skin tint over their textures.</li>
<li>Tooltips that say what the code does: a Netherite Armored Chest reads 20 armour (the cap), Tsuiseki Hodan 1.4 cola
  a shell; the Snakeneck's neck is a head and a half long, not two.</li>
</ul>
<h2>Old saves</h2>
<ul>
<li>A Wotan who had bought Fish-Man Karate becomes a student for free at his next login.</li>
<li>Rokushiki techniques already unlocked are kept.</li>
<li>A modified human keeps the suit he wears as his colour.</li>
<li>The Ancient giant's old knockback resistance is taken off at login.</li>
</ul>
<h2>Server settings</h2>
<ul>
<li><strong><code>cyborgs.greenBloodHeart</code></strong> (true): the Green Blood Heart holds a second fruit.</li>
<li><strong>Client</strong>: <code>autoCrawl</code> and <code>raceGauges</code> in <code>racenomi-client.toml</code>, also in Options &gt; Controls.</li>
</ul>
</div>

## 0.5.0 (beta) { #v0-5-0 }

<small>Released 2026-11-17 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/9666325)</small>

<div class="changelog-body" markdown="0">
<p><strong>Cyborgs rebuilt part by part, and minks reborn.</strong> The cyborg now builds Franky's body himself: he crafts parts and
fits them, each part giving its techniques, from iron to netherite. Minks get four new kinds, a full kit of Zou's
techniques and the Sulong under the full moon. Every race now has a Lineage Factor, a Human may be a hidden modified
human who finds out late, NPCs of the world can be of our races, and every item has its own creative tab. Still a beta:
the numbers may change with your feedback.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.8.0</strong> or newer
(with an older AkumaLib the game stops at start-up).
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> is optional.
Needed on both the client and the server.</p>
<p>⚠️ <strong>Cyborgs from 0.4.0 start bare.</strong> The base mod's cyborg techniques and Cyborg Passive Bonuses leave the tree: whoever
bought them gets the points back, and the techniques now come from the parts you fit. Craft your first parts at a
crafting table and fit them with the <strong>Body</strong> technique.</p>
<hr />
<h2>Cyborgs, rebuilt</h2>
<ul>
<li><strong>A body you build.</strong> A bare cyborg gives nothing. With the <strong>Body</strong> technique he fits crafted parts in six slots
  (head, right arm, left arm, chest, shoulders, legs) and accessory slots. Each part gives its zone's stats and its own
  techniques for as long as it is fitted, and is kept over death.</li>
<li><strong>Three tiers per part</strong>: iron, diamond and netherite. A tier goes up at the crafting table (the iron part and 4
  diamonds, then the diamond part and a netherite ingot). Higher tiers hit much harder, use less cola and wait less.</li>
<li><strong>Slots open with your Doriki.</strong> A new cyborg has one arm and one accessory. The left arm opens at half the server's
  Doriki limit (5000 by default), and up to five accessories open along the way. A closed slot shows the Doriki it
  needs.</li>
<li><strong>Two arms</strong>: each arm gives its own part's techniques; never the same part twice.</li>
<li><strong>Franky's techniques, from his canon</strong>, 29 of them over 14 parts: Fresh Fire, Master Nail, Franky Triangle Jacker,
  Strong Right (the fist now flies on a chain and is reeled back), Strong Hammer, Franky Boxing, Southland Suplex,
  Weapons Left, Ouch Finger, Hoshi Shield, Coup de Vent, Hakugeki Ho, Franky Radical Beam, Strong Impact Right, Super
  Strong Dexter, Cola Overdrive, Franky Nipple Light, Franky Destroy Ho, Tsuiseki Hodan, Franky Rocket Launcher, Franky
  Cannon, Coup de Boo, Franky Kentauros, Ultimate Hammer, Franky Tank (its treads come down and roll) and more.</li>
<li><strong>Accessories</strong> (no tier): Cola Tank, Back Plating, Magnet Insulator, Shock Absorbers, Head Lamp, Skywalk Kit (oak
  planks lay themselves under your feet over the void), Airbag, <strong>Heel Boosters</strong> (a second jump in the air, once until you land, the same double jump as the Seiryu hybrid's), and three
  modules: <strong>Workbench</strong> (a crafting grid anywhere), <strong>Storage</strong> (nine slots you carry) and <strong>Furnace</strong> (cooks any
  smelting recipe, one cola per item, even with its screen closed).</li>
<li><strong>Plans</strong>: the Vegapunk Arms and Rocket Shoulders are learnt from plans found in labs and chests or sold by traders.
  <strong>Super Vega Cola</strong> refills your cola and makes your bare hands hit harder for a minute; the bonus grows with your
  size.</li>
<li><strong>Parts drawn on the body</strong>, tinted by tier, the jaws, forearms and legs in your skin's own colour as Franky's; in
  first person too, on the arm that wears them and on the Black Leg leg.</li>
<li><strong>Cyborg NPCs</strong> wear parts by their strength: a grunt one or two iron parts, a captain three, a notorious pirate four.</li>
</ul>
<h2>Minks</h2>
<ul>
<li><strong>Four new kinds</strong>: <strong>Cat</strong> (sees in the dark, faster blows), <strong>Jaguar</strong> (bare-handed blows may bleed, +2 damage),
  <strong>Polar Bear</strong> (never freezes, swims faster, more health and toughness, 1.5 times a man) and <strong>Bull</strong> (a sprinting
  blow knocks back twice as far, harder to push, 1.25 times a man). The Dog, Lion and Bunny get a passive of their own
  too: the Dog's pack grows stronger beside crew allies, the Lion hits harder, the Bunny falls softly and jumps higher.</li>
<li><strong>New looks</strong>: ears, a muzzle, a tail, the lion's mane, the bull's horns, in canon fur colours or the skin tint chosen
  in the book. Your skin takes the fur's colour.</li>
<li><strong>A new kit</strong>: Electro (charged fists and weapon), <strong>Sulong</strong> (under the full moon and an open sky: bigger, white fur,
  red eyes, much stronger, tired afterwards), Eleclaw, Mink Assault, Electrical Luna, Electrical Tempesta, Electrical
  Shower and Moon Raid (with a crew mink in Sulong beside you). Each kind has its own techniques: Moon Rabbit and Comet
  Rabbit, Inu Odoshi, Aka Byobu, Mo Golova, Juken Karajishi and more.</li>
<li><strong>Your mink is kept</strong>: the base mod's mink techniques you had become ours, on the same slot, points paid back.</li>
<li>The creator book shows the whole kit, on two rows when a page has more than seven.</li>
</ul>
<h2>Every race</h2>
<ul>
<li><strong>Lineage Factor</strong>: every race and sub-race has its own trait, the same numbers as its passive and its look, that the
  Nomi Nomi no Mi of Missing Missing no Mi can graft on another body.</li>
<li><strong>The hidden modified human</strong>: the first time a player is a Human, 1 in 100 is secretly a modified human, as Sanji.
  Nothing shows it until 5000 Doriki and 20 hours played: then the Raid Suit's body and techniques wake up. Servers can
  set it to <code>DRAW</code>, <code>CHOICE</code> (a page of its own in the book) or <code>OFF</code>.</li>
<li><strong>NPCs of our races</strong>: the base mod's grunts, brutes, snipers, captains and notorious pirates may be born a giant, an
  Oni, a Tontatta, a fishman and so on, with the race's size and look. Marines get a race far more rarely, by canon.</li>
<li><strong>A creative tab</strong>, "Race Race no Mi", with every item of the addon.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Henry Cracker</strong> strikes its six times and <strong>Henry Blazer</strong> lays its full lightning trail on a lagging server too.</li>
<li><strong>Stealth Decoy</strong> hides you for Stealth's full time, without touching Stealth's cooldown.</li>
<li><strong>Moon Raid</strong>: the partner's blow is no longer lost.</li>
<li><strong>Cyborg NPCs</strong> keep their parts' stats after the world reloads.</li>
</ul>
<h2>Server settings</h2>
<ul>
<li><strong><code>giantsSelectable</code> and <code>skyPeopleSelectable</code> are gone</strong> from <code>racenomi-server.toml</code>. To keep a race out of the
  character creator, use AkumaLib's races data pack instead: it works for every race of every mod. A player who
  already has the race keeps it. For example, <code>data/myserver/akumalib/races/creator.json</code> in a data pack:</li>
</ul>
<p><code>json
  { "remove": ["racenomi:giant", "racenomi:wotan", "racenomi:sky_people"] }</code>
- <strong><code>[humans]</code></strong>: <code>hiddenModifiedHuman</code> (<code>DRAW</code>, <code>CHOICE</code> or <code>OFF</code>) and <code>hiddenModifiedChance</code> (0.01).</p>
</div>

## 0.4.0 (beta) { #v0-4-0 }

<small>Released 2026-11-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/9508837)</small>

<div class="changelog-body" markdown="0">
<p><strong>The Wotan becomes a race of its own, and the fishmen get four new species.</strong> The Wotan is now a full race, a giant's
body with a fishman's karate, in seven fish species. The fishmen gain the Octopus, the Whale Shark, the Pufferfish and
the Hammerhead. The merfolk learn Ultramarine, and the Tontatta fly as high as a man and jump as high as they hold the
key. Still a beta: the numbers may change with your feedback.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.5.0</strong> or newer
(with an older AkumaLib the game stops at start-up).
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> is optional.
Needed on both the client and the server.</p>
<hr />
<h2>The Wotan, a race of its own</h2>
<ul>
<li><strong>No longer a giant's sub-race</strong>: the Wotan is a main race in the character creator, <strong>3.5 times a man</strong> (6.3 blocks;
  the slider goes from 3.28 to 3.72), up from 2.5.</li>
<li><strong>A giant's body</strong>: he hunches under low roofs, crawls, wades through water, breaks and places blocks by area, sleeps
  on hay, and has the Elbaf giants' eight techniques: Stomp, Giant's Grip, Boulder Throw, Hakoku, Elbaf Charge, Roar of
  Elbaf, Pride of Elbaf and Shoulder Carry.</li>
<li><strong>A fishman's karate</strong>: he counts as a fishman for the base mod, so the whole Fishman Karate tree is his.</li>
<li><strong>Seven species</strong>: Saw-shark, Ray, Garfish, Octopus, Whale Shark, Pufferfish and Hammerhead Wotan. Each has Fishman
  Body, its fish's own passive, look and skin colour. The Whale Shark Wotan also gets the whale shark's broad chest.</li>
<li><strong>His own book faces</strong> for the race and each species, and his own tab of techniques.</li>
<li><strong>Wotan Body</strong> is gone: Fishman Body takes its place.</li>
<li><strong>Your Wotan is kept</strong>: a Wotan from 0.3.0 becomes a <strong>Saw-shark Wotan</strong>, with his techniques, his bar and his size
  slider.</li>
<li>Servers: <code>giantsSelectable = false</code> takes the Wotan out of the creator too.</li>
</ul>
<h2>Fishmen: four new species</h2>
<ul>
<li><strong>Octopus</strong>: +30 % attack speed, armed or not. Two more arms, your own drawn again behind your real ones.</li>
<li><strong>Whale Shark</strong>: 1.5 times a man (2.7 blocks), +2 toughness and +4 health. A broad chest, a wide dorsal fin and white
  spots.</li>
<li><strong>Pufferfish</strong>: a close attacker takes 2 damage from your spines, and one time in four is poisoned 3 s. The spines
  stand up for 2 s after a blow.</li>
<li><strong>Hammerhead</strong>: +2 damage, and your blows push 50 % further. Two lobes at the brow with an eye at each end.</li>
<li>Each has its book face, and its page shows Fishman Body first, then its own passive. The Saw-shark, Ray and Garfish
  keep theirs, and the base mod's three pages get our faces too.</li>
</ul>
<h2>Merfolk</h2>
<ul>
<li><strong>Merman Combat: Ultramarine</strong> (new, after Princely Fist in the tree): gather water for 0.5 s, then hurl it in one
  narrow torrent, 14 damage, 14 blocks on land and 21 in the water. Enemies are thrown hard, twice as hard in the
  water. Cooldown 12 s.</li>
</ul>
<h2>Tontatta</h2>
<ul>
<li><strong>Flight as high as a man</strong>: Moku and other flights climbed only to about 15 blocks; now to a man's ceiling, at a man's
  speed.</li>
<li><strong>The jump follows the key</strong>: hold jump for the full 4.25 blocks, let go early for less, tap it for a man's 1.25. A
  sprint jump pushes forward as a man's does.</li>
<li><strong>A jump no longer slows you</strong>: the Tontatta keeps its extra speed in the air.</li>
</ul>
<h2>Tooltips</h2>
<ul>
<li><strong>A technique with an ALT mode</strong> shows one tooltip page per mode, with each mode's own text and numbers, as the base
  mod does for Gomu Gomu no Pistol. It opens on the mode in use. Tail Sweep, the Trident, Buccaneer Charge, Pink Hornet,
  Sparking Figure, Winch Arm and Dial Blend have them.</li>
</ul>
</div>

## 0.3.0 (beta) { #v0-3-0 }

<small>Released 2026-11-06 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/9480844)</small>

<div class="changelog-body" markdown="0">
<p><strong>Three new races and the Raid Suits of Germa 66.</strong> The Buccaneers, the merfolk and the modified humans join the
other races. The modified humans wear the five Raid Suits of the Vinsmoke family, picked from their ration box, each
with its own techniques. The Oni, the Tontatta and the Lunarians get two more techniques each, the giants can carry a
friend on their shoulder and climb higher, and the Tontatta jump higher, run faster and fall further unhurt.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer (an older Forge crashes when a chest is opened),
<strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.4.0</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> is optional.
Needed on both the client and the server. AkumaLib 6.4.0 has a new network protocol: the server and every player must
update together.</p>
<hr />
<h2>The Buccaneers (new)</h2>
<ul>
<li><strong>Twice a man's height</strong> (size 2, 3.6 blocks; the slider goes from 1.875 to 2.125), a broad chest and your own skin.
  Counts as a human for Rokushiki. Hold sneak to bend through a door.</li>
<li><strong>Three busts to choose from</strong> in the character creator, only a look: the <strong>Broad Buccaneer</strong> (broad shoulders and
  chest over a narrower waist), the <strong>Stout Buccaneer</strong> (belly and hips under a smaller chest) and the <strong>Great
  Buccaneer</strong> (broad all the way down).</li>
<li><strong>Buccaneer Blood</strong>: +2 bare hand damage and +2 toughness. A killing blow leaves you at 1 health instead, once every
  5 minutes.</li>
<li><strong>Six techniques</strong>:</li>
<li><strong>Living Wall</strong>: for 5 s, a blow from the front at an ally behind you lands on you instead; you take half damage
    from the front and are not pushed back. Press again to stop it early: the cooldown is then the share of the time
    used, never under a quarter.</li>
<li><strong>Crushing Hold</strong>: lifts a body up to 0.6 of your height and crushes it, 3 damage at once and each second for 4 s,
    then drops it at your feet. 8 damage on you frees it. Press again to let go early, for a shorter cooldown.</li>
<li><strong>Buccaneer Charge</strong>: a 6-block rush shoulder first, every enemy on the way takes 7 and is thrown off the path.
    <strong>ALT Buccaneer Palm</strong>: an open palm ahead, 10 damage, throws the enemy far back, no run needed.</li>
<li><strong>Ground Breaker</strong>: after a 1 s cast, both fists down: 12 damage to every enemy within 5 blocks, thrown up.</li>
<li><strong>Rock Hurl</strong>: tears a rock from the ground and throws it where you look; it bursts for 9 within 2.5 blocks. The
    hole closes after 20 s.</li>
<li><strong>Answering Fist</strong>: punches the nearest enemy in front of you for 10 and throws it far, up to twice as hard the more
    health you lost in the last 5 s (twice at half your health).</li>
<li><strong>Every technique has its own icon, pose and effects</strong>, and each bust its own face in the character creator's book.</li>
</ul>
<h2>The Merfolk (new)</h2>
<ul>
<li><strong>A fish tail in the water, legs on land.</strong> The tail comes out when you swim off the bottom, and your leggings and
  boots are hidden while it is out.</li>
<li><strong>Two sub-races</strong>: the <strong>Mermaid</strong> (a man's size, coral tail, <strong>Swift Tail</strong>: +50 % swim speed) and the <strong>Great
  Merfolk</strong> (size 1.25, grey-blue tail, <strong>Great Body</strong>: +2 toughness).</li>
<li><strong>Merfolk Body</strong>: swim 4.5 times as fast (a fishman 3 times), breathe and see in the dark under water. With a Devil
  Fruit you lose all of it, unless a Bubbly Coral keeps you dry.</li>
<li><strong>Fishman Karate</strong> at a fishman's price for the five techniques open to every race. Two Fish Engine and Yarinami stay
  the fishmen's.</li>
<li><strong>Six techniques</strong>, each with its own icon, pose and water effects (the trident is drawn as one):</li>
<li><strong>Undertow</strong>: a cone of water, 8 blocks (12 in the water), 6 damage, carries enemies away and slows them.</li>
<li><strong>Tail Sweep</strong>: the tail strikes all around within 3.5 blocks, 10 damage on land, 18 in the water, and throws away.
    <strong>ALT Tail Leap</strong>: a bound on the tail, 8 blocks (12 when you leap from the water); on landing the tail strikes
    around for 10.</li>
<li><strong>Siren Song</strong>: you sing for 5 s; enemies within 8 blocks of you are slowed and weakened while they hear it, and
    creatures forget their target. You strike no blow while you sing, and a hit does not stop the song. Press again to
    stop singing, for a shorter cooldown.</li>
<li><strong>Sea Escort</strong>: allies within 6 blocks (players who are not your enemies, your pets) swim like dolphins and breathe
    under water for 30 s.</li>
<li><strong>Princely Fist</strong>: a punch, 12 damage, the enemy cannot move for 1 s.</li>
<li><strong>Trident Throw</strong>: a trident of water thrown up to 30 blocks, 10 damage (15 with a trident in hand). <strong>ALT Trident
    Thrust</strong>: a thrust through every enemy on a 6-block line, 14 damage (21 with a trident).</li>
</ul>
<h2>The Modified Humans (new)</h2>
<ul>
<li><strong>The Vinsmoke's bodies</strong>: a man's size, counted as a human for Rokushiki and styles. No Human Will.</li>
<li><strong>Modified Body</strong>: projectiles and cutting blows hurt 25 % less, 1 health back every 2 s, +2 bare hand damage, +10 %
  speed. Lovestruck and Negative never take hold, and the Conqueror's Haki knocks you out half as long.</li>
<li><strong>Unsociable</strong>, a flaw always on: villagers, wandering traders and the base mod's traders shake their head and will
  not trade with you. With Cruise Cruise no Mi, merchants and village heads refuse you too, and you win no reputation.</li>
<li><strong>The Germa 66 ration box</strong>: given once, the first time you are a modified human. Use it to put your suit on or take
  it off. <strong>Sneak and use</strong> opens a screen with the five suits: you in each one (drag to turn), its name and its seven
  techniques. Click one to wear it; the box remembers it. Only a modified human can use the box. A lost box can be
  crafted by a modified human (4 iron ingots, 4 redstone, a diamond; with Cruise Cruise no Mi, it is the Inventor's, level
  30) or bought from the base mod's pirate and marine traders for 5000 to 7500 Belly. The suit comes off when you die.</li>
<li><strong>The suits</strong> are worn on the body: belt, collar, gauntlets, boots and a cape with the number on its back. Poison
  Pink's cape is a pair of butterfly wings that beat. Nobody sees anything of you under Stealth.</li>
<li><strong>Raid Suit</strong> (any suit): fire hurts half as much, no fall damage, +4 bare hand damage.</li>
<li><strong>Seven techniques a suit</strong>, given while it is worn and gone when it comes off (a technique on your bar comes back to
  its slot). Every one has its own icon, pose and effects.</li>
<li><strong>Any suit</strong>: <strong>Germa Boots</strong> (the jets hold you up in the air for up to 8 s, then throw you in a big leap
    where you look) and <strong>Cape Shield</strong> (the cape spreads into a shield for 3 s and stops every attack from the front; press again to fold
    it early, for a shorter cooldown).</li>
<li><strong>Black Bug</strong> (red, blue and green): after a 1 s crouch, an 8-block rush through every enemy, 18 damage, +50 % for
    each other colour of suit that struck the same enemy in the last 2 s.</li>
</ul>
<h3>Sparking Red</h3>
<ul>
<li><strong>Sparking Figure</strong>: a 6-block rush that bursts on the first body, 16 damage and 10 around. <strong>ALT Double</strong>: a longer
  cast, 26 damage and 16 within 5 blocks, costs you 4 health.</li>
<li><strong>Sparking Valkyrie</strong>: five beams of light through everything, 25 blocks, 6 damage each.</li>
<li><strong>Sparking Blast</strong>: after a 1.5 s cast, a ball of light flies 30 blocks and bursts for 22 within 4 blocks.</li>
<li><strong>Sparking Flash</strong>: blinds and slows for 4 s those within 8 blocks who look at you.</li>
<li><strong>Black Bug</strong>.</li>
</ul>
<h3>Dengeki Blue</h3>
<ul>
<li><strong>Dengeki Kick</strong>: a lightning leap onto the enemy you look at (10 blocks), 14 damage, paralysed 1.5 s and thrown.</li>
<li><strong>Henry Blazer</strong>: a 16-block zigzag, 12 damage (18 with a sword).</li>
<li><strong>Henry Needle</strong>: an electric needle, 30 blocks, 14 damage, paralysed 2 s.</li>
<li><strong>Henry Cracker</strong>: you rise into a storm that strikes 6 times for 6 within 5 blocks.</li>
<li><strong>Black Bug</strong>.</li>
</ul>
<h3>Winch Green</h3>
<ul>
<li><strong>Winch Arm</strong>: the gauntlet flies out on its steel cable, grabs the enemy and pulls it to you. <strong>ALT Winch
  Grapple</strong>: the hand grabs the block or body you look at (20 blocks) and pulls you there.</li>
<li><strong>Winch Punch</strong>: the fist on its cable, 16 blocks, 14 damage, thrown far.</li>
<li><strong>Winch Danton</strong>: grabs an enemy and swings it round, 12 damage to each body it hits.</li>
<li><strong>Winch Bomber</strong>: a series of jabs, then a wave along a 10-block line, 20 damage. Your arms come down after it.</li>
<li><strong>Black Bug</strong>.</li>
</ul>
<h3>Stealth Black</h3>
<ul>
<li><strong>Stealth</strong>: you vanish; your first blow does double damage.</li>
<li><strong>Silent Steps</strong> (passive): while hidden, no step is heard and mobs lose you.</li>
<li><strong>Stealth Rescue</strong>: the one beside you vanishes too, without ending your Stealth.</li>
<li><strong>Stealth Ambush</strong>: under Stealth, you appear behind the enemy you look at (12 blocks) and kick, 18 damage, doubled by
  Stealth to 36.</li>
<li><strong>Stealth Decoy</strong>: an image of you stands where you were and mobs go after it for 6 s, while your Stealth starts.</li>
</ul>
<h3>Poison Pink</h3>
<ul>
<li><strong>Pink Hornet</strong>: a ball of poison that bursts into a cloud (3 blocks, 5 s), 12 damage and Poison II for 8 s. <strong>ALT
  Pink Kosen</strong>: after a 1 s cast, a ray of poison from the palm, 24 blocks, 20 damage and Poison III for 14 s.</li>
<li><strong>Pink Rasen</strong>: a poison tornado around you for 3 s draws enemies in, strikes 4 times for 6 with Poison II, then
  throws them up.</li>
<li><strong>Poison Mist</strong>: a mist of 6 blocks for 6 s, enemies in it are poisoned and slowed, you heal 1 a second.</li>
<li><strong>Poison Draw</strong>: draws every poison and bad effect out of the one you touch and heals them 8; looking at no one, on
  yourself.</li>
<li><strong>Poison Touch</strong> (passive): your bare-handed blows give Poison II.</li>
</ul>
<h2>Oni, Tontatta and Lunarians: two more techniques each</h2>
<ul>
<li><strong>Oni</strong>: <strong>Demon Sweep</strong> (a swing all around, 9 damage within 3 blocks, x1.2 with a blunt weapon) and <strong>Demon Quake</strong>
  (strikes the ground, everything within 4 blocks takes 8 and is thrown up; from the ground only).</li>
<li><strong>Tontatta</strong>: <strong>Ant Burden</strong> (lifts the nearest enemy over your head, even one much bigger, and throws it ahead, 8
  damage when it lands) and <strong>Tonta Whirl</strong> (two turns around the enemy in 1 s, 4 blows of 1, then nausea and
  blindness for 3 s).</li>
<li><strong>Lunarians</strong>: <strong>Flameless Rush</strong> (flame out only: an 8-block rush, the first enemy met takes 10 and stops you) and
  <strong>Wing Gust</strong> (your wings throw back everything 6 blocks ahead, 4 damage, and burn 2 s with the flame lit; not with
  the wings hidden).</li>
</ul>
<h2>Giants</h2>
<ul>
<li><strong>Shoulder Carry</strong> (every giant): right-click with an empty hand on a crouching player at least twice smaller than you
  to take them on your shoulder, one at a time. They can hit and use their techniques from there, but not on you, and
  you do not hurt them. They get down by crouching again, their fall spared; a crouching giant sets them down with an
  empty right-click.</li>
<li><strong>Higher steps</strong>: a giant steps a third of his height: Wotan 1.5 blocks, Elbaf 2.4, Ancient 3.6. A giant wading in
  water can jump, and climbs out onto a bank no higher than his step.</li>
<li><strong>The Ancient Giant</strong> breaks and places 5x5x5 blocks, so he fits the hole he digs (the Elbaf and the Wotan keep
  3x3x3). His skin is red, green or your own, a third each: some players change colour once.</li>
<li><strong>Continent Puller</strong> hits for 24 damage instead of 8, the strongest giant technique.</li>
<li><strong>Two new horn shapes</strong> for the Ancient Giant and the Oni: Harald's (long, thin, almost straight) and Oars' (from the
  temples). Some players who already had horns get another shape once.</li>
</ul>
<h2>Tontatta</h2>
<ul>
<li><strong>Tontatta Strength</strong> now gives a jump of 4.25 blocks (a man 1.25) and 15 % more speed, and a fall of 6 blocks
  unhurt, then a quarter of a man's damage a block: a fall of about 46 blocks kills a Tontatta, not 23.</li>
<li><strong>Small bodies</strong> (Tontatta and anyone smaller than a man): you no longer see through the walls of a corner, the
  third-person camera stays out of the walls, and you can stay at the surface of the water to breathe.</li>
<li>The book says it: less health than a man, but blows as strong.</li>
</ul>
<h2>Commands</h2>
<ul>
<li><strong><code>/ability unlock_group</code></strong> has a group for each race and sub-race (<code>racenomi:giant</code>, <code>racenomi:wotan</code>...): a race
  gives its whole kit, a sub-race only its own. A technique given by a command is no longer taken back by the race
  check.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Changing race in the character creator</strong> no longer keeps the old sub-race's size, horns or body: an Ancient Giant
  turned Tontatta is a Tontatta's size.</li>
</ul>
</div>

## 0.2.0 (beta) { #v0-2-0 }

<small>Released 2026-11-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/9405200)</small>

<div class="changelog-body" markdown="0">
<p><strong>Three new races and three peoples of giants.</strong> The Oni, the Tontatta and the Lunarians join the sky people, the
fishmen, the humans and the giants, each with their own body and their own techniques. The giants now come as Elbaf
Giants, Wotan and Ancient Giants, and get two new techniques. Every icon of the sky people and the giants is redrawn.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.3.0</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> is optional.
Needed on both the client and the server.</p>
<hr />
<h3>The Oni (new)</h3>
<ul>
<li><strong>Nearly twice a man's height</strong> (size 1.75), with horns whose shape and colour are your own. Counts as a human for
  Rokushiki. Hold sneak to bend through a door.</li>
<li><strong>Oni Blood</strong>: harder bare hands and a tougher body. Drunk makes you stronger instead of sick: more damage and less
  damage taken for each level, up to level 5.</li>
<li><strong>Five techniques</strong>, bare-handed, stronger with a blunt weapon: Guard Breaker (breaks a raised shield), Horn Toss,
  Shock Fist (a shock wave in a line), Demon Skin (less damage taken, your blows push harder) and Demon Leap (a leap onto
  the enemy in sight, with a shock wave where you land).</li>
</ul>
<h3>The Tontatta (new)</h3>
<ul>
<li><strong>About 45 cm</strong> (size 0.25), with a round bushy tail in your hair's colour and, for some, a pointed nose. You go
  through slits a man cannot, and enemies have a hard time seeing and hitting you.</li>
<li><strong>Tontatta Strength</strong>: a man's blows and push, and you reach blocks as far as a man.</li>
<li><strong>Five techniques</strong>: Tonta Uppercut sends a man flying up, Underfoot Dash runs between legs, Tonta Barrage is twelve
  quick blows, Tail Hammer leaps onto an enemy, and Head Climb runs up a big body to strike its head.</li>
</ul>
<h3>The Lunarians (new)</h3>
<ul>
<li><strong>One and a half times a man</strong> (size 1.5), brown skin, white hair and long black wings. Fire and lava do not burn you.</li>
<li><strong>The flame on your back</strong>: lit, you take half the damage and every technique works. Out, you are a quick fighter:
  faster on foot and with your blows, harder bare hands, a higher jump, but only Flame Switch works. Water puts it out.</li>
<li><strong>Techniques</strong>: Flame Switch, Black Wings (8 s of flight, then you fall), Flame Blast, Flaming Blow and Flame Shroud.</li>
</ul>
<h3>Giants</h3>
<ul>
<li><strong>Three peoples to choose from</strong>: the Elbaf Giant (size 4, as before), the Wotan (size 2.5, an orange fin, swims and
  sees under water, takes less from blunt blows) and the Ancient Giant (size 6, horns and red or green skin, tougher and
  never pushed back, with Continent Puller). A giant made before this version stays an Elbaf-sized giant.</li>
<li><strong>Elbaf Charge</strong>: a charge straight ahead that throws small enemies aside.</li>
<li><strong>Roar of Elbaf</strong>: small enemies around you are slowed and weakened, you and your allies get stronger.</li>
<li><strong>Giant's Stomp</strong> reaches from the edge of your body, and hits what stood just beside a big giant.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>A technique of your old race</strong> no longer comes back after you change race. Its points are given back, as the base
  mod does.</li>
<li><strong>Sky dials</strong> keep their bonus every time in singleplayer.</li>
<li><strong>The race faces</strong> in the character creator no longer have their horns and hats cut off.</li>
<li><strong>Icons</strong>: every icon of the sky people and the giants is redrawn.</li>
</ul>
</div>

## 0.1.1 (beta) { #v0-1-1 }

<small>Released 2026-10-30 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/9376688)</small>

<div class="changelog-body" markdown="0">
<p><strong>Fishmen that look better and giants that bend in a hybrid.</strong> The fishmen's fins have some thickness and their skins more detail, and the flickering on their arms is gone. A hunched giant's hybrid form now bends with him. No number of the races has changed.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.1.0</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> is optional.
Needed on both the client and the server.</p>
<hr />
<h3>Fishmen</h3>
<ul>
<li><strong>No more flicker</strong>: the grey patch that flickered on the Saw-shark's and the Garfish's arm is gone, and so is the flicker of the skin colour.</li>
<li><strong>Fins with some thickness</strong>: fins, lobes, crest and tail are real slabs now, no longer flat. The saw has its teeth on both sides, and the gills are small ridges on the neck.</li>
<li><strong>The Ray's arm fin</strong> no longer floats behind the arm.</li>
<li><strong>Finer skins</strong>: lit rims and rays on the fins, the Ray's pale spots, the Garfish's scales.</li>
<li><strong>Your skin colour in other mods' forms</strong>: in a form that has its own skin, such as Missing Missing no Mi's King Cobra hybrid, you wear the form's skin, then your fishman colour again when you leave it.</li>
</ul>
<h3>Giants</h3>
<ul>
<li><strong>Hunched in a hybrid</strong>: the form bends with your body. Your bent body no longer comes out of it.</li>
<li><strong>Tails</strong> lie as they do when you stand, hunched or on all fours, instead of pointing at the sky.</li>
</ul>
</div>

## 0.1.0 (beta) { #v0-1-0 }

<small>Released 2026-10-29 · [Download](https://www.curseforge.com/minecraft/mc-mods/race-race-no-mi/files/9362166)</small>

<div class="changelog-body" markdown="0">
<p><strong>The first beta: play the sky people, the fishmen, the humans and the giants of One Piece.</strong> Pick your race and
sub-race in Mine Mine no Mi's character creator. Each one has its own body, its own passive and, for the sky people
and the giants, a branch of techniques of its own in the abilities tree.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.0.0</strong> or newer.
<a href="https://www.curseforge.com/minecraft/mc-mods/mine-mine-no-mi-sky-island">Mine Mine no Mi: Sky Island</a> is optional.
Needed on both the client and the server.</p>
<hr />
<h3>Sky People</h3>
<p>Three sub-races: <strong>Skypiean</strong>, <strong>Birkan</strong> and <strong>Shandia</strong>. Wings on their back, and they count as humans for
Rokushiki.</p>
<ul>
<li><strong>Stronger the higher they stand</strong>: their passive grows up to x1.5 from height 128 to 256, and is always full in
  Sky Island's Skypiea.</li>
<li><strong>Skypiean Body</strong>: +20 % speed. <strong>Birkan Body</strong>: +1 damage, +1 toughness. <strong>Shandia Body</strong>: +3 damage, +2 toughness.</li>
<li><strong>Dials</strong>: Mine Mine no Mi's Axe, Flame, Impact, Milky and Reject Dials hit 25 % harder and recharge 25 % faster in
  their hands (40 % for a Skypiean).</li>
<li><strong>Mantra</strong>: their Observation Haki grows faster and reaches farther (x1.25, x1.5 for a Birkan).</li>
<li><strong>Techniques</strong>, in a branch of the tree for the sky people only:</li>
<li>for all: <strong>Axe Slash</strong> (a blade of air), <strong>Impact</strong> (catch half of each blow, then let it out in a shockwave),
    <strong>Sky Leap</strong> (three bounds through the air, with wings);</li>
<li>Skypiean: <strong>Breath Gale</strong> (a gust that throws back enemies and shots), <strong>Dial Blend</strong> (a blinding shock or a jet
    of fire);</li>
<li>Birkan: <strong>Mantra Mark</strong> (a target seen through walls, the next blow on it x1.5), <strong>Divine Stride</strong> (a dash
    through enemies, with wings);</li>
<li>Shandia: <strong>War Cry</strong> (Strength for you and your allies), <strong>Berserker</strong> (more damage and attack speed, less
    armour).</li>
<li>A real dial carried makes the dial techniques stronger.</li>
<li>Operators can take a Birkan's wings off with <code>/racenomi wings remove &lt;player&gt;</code>: a <strong>Wingless Birkan</strong> loses the
  wing techniques and gets the strongest Mantra (x2) and more strength.</li>
</ul>
<h3>Fishmen</h3>
<p>Mine Mine no Mi's <strong>Saw-shark</strong>, <strong>Ray</strong> and <strong>Garfish</strong> made whole: a look of their own (fins, snout, skin colour of
the sub-race, in first person too) and a passive each.</p>
<ul>
<li>Fishmen are bigger than a man: 1.25 times a man's size, with the size slider.</li>
<li><strong>Fishman Body</strong>: swims much faster; under water, endless air, night vision and haste.</li>
<li><strong>Saw-shark Body</strong>: harder blows, and a bare-fisted blow may make the target bleed. <strong>Ray Body</strong>: a karate master, harder
  and faster blows with bare hands. <strong>Garfish Body</strong>: the fastest swimmer.</li>
<li>Arlong, Kuroobi and Chew have their sub-race's passive too.</li>
</ul>
<h3>Humans</h3>
<ul>
<li><strong>Human Will</strong>: +25 % Doriki and Haki experience. Humans grow faster than anyone.</li>
</ul>
<h3>Giants</h3>
<p>The people of Elbaf: <strong>four times a man's size</strong> (about 7 blocks high), with a narrow size slider. Their reach,
blows, health and strides are a giant's, and so are their techniques. They do not count as humans for Rokushiki.</p>
<ul>
<li><strong>A giant in a human world</strong>: he hunches under a low roof and crawls lower down (no techniques on all fours), walks
  through leaves, bamboo, vines and cobwebs, wades through water shallower than him, and goes through a portal as soon
  as he touches it.</li>
<li><strong>Blocks by zones</strong>: he breaks and places blocks by 3x3x3 (one item per block placed). The <strong>G</strong> key switches to
  precision mode, one block at a time, with his long reach. Ability griefing and protected areas are followed.</li>
<li><strong>Rest and storage</strong>: he sleeps on a 3x3 of hay or wool, and opens chests from his reach.</li>
<li><strong>Pride of Elbaf</strong> (passive): weakness and despair do not take hold of him, and below 30 % health he hits 25 %
  harder.</li>
<li><strong>Techniques</strong>, in a branch of the tree for giants only: <strong>Stomp</strong> (those around are hurt and thrown up),
  <strong>Giant's Grip</strong> (a man-sized body seized, then thrown), <strong>Boulder Throw</strong> (a boulder of real ground torn out,
  held over his head and thrown; the hole closes again), <strong>Hakoku</strong> (a cut that flies on through every body in its
  path, a weapon in hand).</li>
</ul>
<h3>Server settings</h3>
<p><code>&lt;world&gt;/serverconfig/racenomi-server.toml</code>, everything on by default: the giants and the sky people can be taken out
of the character creator, a giant's zones and his hay or wool bed can be turned off.</p>
</div>

