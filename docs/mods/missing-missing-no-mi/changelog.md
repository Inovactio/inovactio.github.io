# Changelog

Every Missing Missing no Mi release, newest first: for Minecraft 1.20.1 (Forge) and, since 2026-12-10, for Minecraft 1.21.1 (NeoForge; the entries say "for Minecraft 1.21.1"). 9.1.0 for 1.21.1 was a beta; 9.2.0, the first stable version on 1.21.1, 10.0.0 and 10.1.0 are for 1.21.1 only, and 9.1.1 and 9.1.2 are for 1.20.1 only. The 1.21.1 files keep the version number of the 1.20.1 version they are ported from. Both are published on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/all).

## 10.1.0 for Minecraft 1.21.1 { #v10-1-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2027-01-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10823579)</small>

<div class="changelog-body" markdown="0">
<p><strong>Two new awakenings, the Atsu Atsu's volcano and the Hoya Hoya's giant genie</strong>, and awakened Zoans wear the smokes of the
anime. Winged forms lean into their turns and dive, the forms given by a failed SMILE are drawn again in the Minecraft style,
and a new world no longer freezes while the stages of Uta World are being built.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or newer and
<strong>AkumaLib 7.5.0 for 1.21.1</strong> or newer. <strong>Update AkumaLib and Missing together, on the server and on every client</strong>: Missing 10.1.0
does not start with AkumaLib 7.4.0. Curios is optional. Servers: <code>allow-flight=true</code>, as before.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Atsu Atsu no Mi: awakening, Atsukazan.</strong> A volcano of baked clay, 12 blocks high, rises where you aim and stands for 15
    seconds.<ul>
<li>Every 3 seconds the ground glows, then lava runs to the four closest enemies, 8 damage each. A wall stops it.</li>
<li>At the end, or when you press again, it rumbles, turns white and erupts: 40 damage up to 12 blocks away, down to 20 at 24 blocks.
    Nobody takes more than 80 in all.</li>
<li>The ground, the plants and the crops come back as they were.</li>
<li>With the awakening, the whole kit is stronger: Netsuryo Up lasts longer, Atsutto Odoroku Hana Jet flies 24 blocks, Atsuage lifts 3 enemies, Net
    Tire bounces 3 times, and Slippery Slippery works on any solid ground.</li>
</ul>
</li>
<li><strong>Hoya Hoya no Mi: awakening, Majin Daisaidan.</strong> A giant genie, 32 blocks tall, rises behind you for 15 seconds.<ul>
<li>Every 3 seconds, half of the area around it turns dark, then its halberd sweeps it. Run to the other side, or stay close to
    the giant.</li>
<li>Its last strike splits the ground open where you look. The trench closes a few seconds later and the ground is back as it
    was. Buildings and protected areas are not touched.</li>
<li>You can still give orders: a genie comes out of the giant to strike. A heavy hit sends the giant back.</li>
<li>With the awakening, the whole kit is stronger: more health for the genie, longer orders, wider attacks, and three blades for
    Majin Saidan.</li>
</ul>
</li>
<li>
<p><strong>Soru Soru no Mi: the sun and the thundercloud hunt monsters.</strong> With a player, they now go by themselves for the nearest
    hostile monster within 16 blocks. Whoever strikes you, or whoever you strike, by hand or with an ability, comes first, and Follow and Stay still
    hold them.</p>
<ul>
<li>They never choose an animal, a villager, a golem, a player, or a creature that is named, tamed or on a lead. Endermen,
    piglins, wardens, marines, pirates and bandits are left alone unless they are after you or one of your allies.</li>
</ul>
</li>
<li>
<p><strong>The awakening smokes of the anime.</strong> The Kirin wears its scarf of white cloud, Cerberus two dark arches edged with light, the Elders'
    beasts their arch of ink, and the Gear Fifth of Toshi Toshi its ring of white cotton. Every other awakened Zoan wears the new flowing scarf. To keep the
    old smoke: <code>classicSmoke = true</code>, in <code>config/akumalib-client.toml</code>.</p>
</li>
<li><strong>Winged forms fly like real birds.</strong> The falcon, the eagle, the albatross, the Nue, the bat, the vampire, Nidhoggr, the Pegasus,
    the Kabutomushi and the Suzumebachi lean into their turns, lie down with their speed, tip into a dive and rear up to
    land. The Kirin leans a little. Speed and damage do not change.</li>
<li><strong>The tallest forms walk like giants</strong>: Toshi Toshi's giant, the Onyudo, the biggest bodies of Ishi Ishi, Mori Mori and Gasha
    Gasha, and Big Father go through leaves and bamboo without breaking them, are not held by vines, cobwebs or bushes, wade while their
    eyes are above the water, and climb a third of their height. Goru Goru's biggest golems do too, but still fear water.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Four Logia awakenings are cast standing still, on the ground</strong>: Daishinrin, Dai Numachi, Paper Land and Syrup Land. In the air
    the slot is grey and costs nothing. You can still end them from anywhere. Abilities that move you, like Slingshot, wait for
    the end of the cast.</li>
<li><strong>Nobody hears a cry from inside a silence.</strong> Roars, songs and orders are refused, for free, to a user in a silence, and do nothing to
    whoever is in one. Lash still hurts, but its order fails.</li>
<li><strong>Your servants attack whoever your abilities wound</strong>, as they did for a blow by hand: the Kibi Kibi's servants, the genie, the
    homies of Soru Soru, Kazenbo, the Gasha Gasha's turret.</li>
<li><strong>Tearing the Mountain</strong> still goes under walls, but no longer reaches another storey: a cellar is safe from it, and so is the floor
    above.</li>
<li><strong>Tooltips tell what an awakening changes</strong> only once your fruit is awakened.</li>
<li><strong>Milk and totems of undying</strong> take many effects off again, but not the Shibo Shibo's Dried Out, which needs water or time, nor Stomped
    Flat.</li>
<li><strong>Blood and dust</strong> are drawn with the same drops and puffs for every beast: the Spinosaurus, the Chihuahua, the hounds, the Saber
    Tiger and the koala.</li>
<li><strong>Hoya Hoya no Mi: a better genie.</strong> It now goes for the enemy you look at, and so do Maji Giren, Maji Karu, Majin Saidan and
    Genie Grab.<ul>
<li>Use Genie Command on a block and the genie guards that place for 15 seconds.</li>
<li>It gets tougher with your Doriki, from 120 to 360 health. A small hit no longer sends it back: it takes more than 15% of your
    health, and at least 8 health.</li>
<li>Wider attacks: Maji Giren 4 blocks, Majin Saidan 6, and much more with Great Genie (9 and 12).</li>
<li>New look for its halberd, its attacks and the trail of smoke that ties it to you. Smoke ends when you use it again.</li>
</ul>
</li>
<li><strong>47 of the 48 failed SMILE forms are drawn again</strong>, with large boxes and painted details, like the other Zoans. The last
    one, the second face of the Hito Hito no Mi, was already in this style. Colours, animations, abilities, damage and hit boxes do
    not change.<ul>
<li>The wings of the birds stay clear of the arms and legs at rest, and those of the pteranodon stay behind the back while
    crouching.</li>
</ul>
</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Uta World no longer freezes a new world.</strong> Its big stages are built in the background when a world is created. That stopped
    the server for a moment again and again, up to 3 seconds at a time, even when nobody had the fruit. They are now built bit by
    bit, and much sooner. The stages are the same, and the ones already built stay as they are.<ul>
<li>The first big dream after the game or the server starts can take a moment longer to begin. The server froze for that moment
    before.</li>
</ul>
</li>
<li><strong>Fengxi: Devastating Charge on a slow connection.</strong> Ending the charge early throws the carried enemy from where the user
    stops. The enemy was left up to 10 blocks behind.</li>
<li><strong>Fengxi: a player carried on the tusks</strong> sees the crosshair where their blows really go. They hit the ground in front of
    their target.</li>
<li><strong>Azure dragon: Kaen Daiko goes out in the ice.</strong> While the dragon is frozen, it no longer burns or wounds whoever touches it,
    it cannot lunge, and it can be struck by hand. All of it comes back when it thaws, and a lunge refused in the ice costs nothing.</li>
<li><strong>City of Gold in singleplayer</strong>: the city no longer forgets its user, nor loses its gold when they go far away and come back.</li>
<li><strong>A Logia awakening no longer ends at once</strong> when the key is pressed once too often: Daishinrin, Dai Numachi, Paper Land and
    Syrup Land.</li>
<li><strong>Lift and Constriction's Carry</strong> keep a player in the hand and throw them the right way, even with lag.</li>
<li><strong>Sefer Briah</strong> has its whole cooldown, 45 seconds, even when another page is pressed during its cast. It came back after 10.</li>
<li><strong>The wolf, the Dalmatian and the Saber Tiger</strong>: the abilities built on Rokushiki leave with the fruit, whatever takes it away.</li>
<li><strong>Coming out of syrup, wood, mud or paper</strong> no longer chokes you for a moment.</li>
<li><strong>A thrown sword, spear, trident or chakram is never lost</strong>: stopped by U-turn or by the Gunyo Gunyo's web, it falls and stays its
    owner's. Maki Maki no longer puts a chakram in a scroll.</li>
<li><strong>On a slope</strong>, the syrup, cream, clay, mochi, oil and butter laid on the ground cover the sides of the steps too, as do the
    Bakotsu's frost, the ground the Sandworm splits, the Gyuki's venom and the ring of Serpent Lash.</li>
<li><strong>Until When? and Upturned Street</strong> no longer leave blocks hanging in the air where another technique's pit was open.</li>
<li><strong>Sewing Stinger</strong>: the user no longer shrinks and swells when going up and down on the stilts.</li>
<li><strong>The fluffy cape</strong> lies on the back of the Sandworm, Gyuki and Bakotsu hybrids instead of going through it.</li>
<li><strong>The bat and Nidhoggr hybrids</strong> show the gestures of their abilities in flight.</li>
<li><strong>Daishinrin's lowest oaks</strong> grow on flat ground too.</li>
<li><strong>An NPC killed while it swings Rakko Hammer</strong> drops its own weapon. It dropped the mace it takes for that blow.</li>
<li><strong>The Nue's Abduction lets go</strong> of a prey that dodges or turns to its element, as the Eagle's Carry Off. Hardening Haki keeps
    hold of a Logia's body, for both and for the Riki Riki's Lift.</li>
<li><strong>A little less work for the game</strong> in every frame, for each player and creature in sight that has no SMILE form.</li>
</ul>
</div>

## 9.1.2 { #v9-1-2 }

<small>Released for Minecraft 1.20.1 (Forge), 2026-12-29 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10700866)</small>

<div class="changelog-body" markdown="0">
<p>The 26 new Devil Fruit icons were missing from 9.1.1. They are here now.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 7.1.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>Worlds are kept. Nothing else changes from 9.1.1.</p>
<hr />
<h2>Fixed</h2>
<ul>
<li><strong>26 Devil Fruits</strong> now show their new icons.</li>
</ul>
</div>

## 9.1.1 { #v9-1-1 }

<small>Released for Minecraft 1.20.1 (Forge), 2026-12-28 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10699977)</small>

<div class="changelog-body" markdown="0">
<p><strong>New fruit icons, new looks for the failed SMILEs, and fixes for Minecraft 1.20.1.</strong> No new fruit and no balance change.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 7.1.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>Missing 9.1.1 works with AkumaLib 7.1.0, but updating both together is recommended: AkumaLib 7.1.1 has fixes for flying
fruits and long-bodied forms.</p>
<p>Worlds are kept. Players need this version to see the new icons and models.</p>
<hr />
<h2>Changed</h2>
<ul>
<li><strong>26 Devil Fruits</strong> have new icons.</li>
<li><strong>The 48 failed SMILE forms</strong> have new models and textures, closer to Minecraft's own style. Their techniques and stats
  are unchanged.</li>
</ul>
<h2>Fixed</h2>
<ul>
<li><strong>Uo Uo no Mi, Model: Seiryu</strong>: if you die as the dragon, you now really die and can respawn at once.</li>
<li><strong>Tatsumaki, Tatsumaki Kaifu and Karasu Hiko</strong> no longer get players kicked from servers with <code>allow-flight=false</code>.</li>
</ul>
</div>

## 10.0.0 for Minecraft 1.21.1 { #v10-0-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-26 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10631290)</small>

<div class="changelog-body" markdown="0">
<p><strong>The fruits of the Five Elders are here: Gyuki, Itsumade, Bakotsu, Sandworm and Fengxi.</strong> Five new mythical Zoans, each with
a tall hybrid, a giant beast, its own abilities, an ultimate and an awakening, and NPCs fight with them. The Seiryu is made
again after the anime, Gocha Gocha is remade, four more fruits get their awakening, 26 fruit icons are redrawn, and a
Logia's body opens where a blow goes through it.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or newer and
<strong>AkumaLib 7.4.0 for 1.21.1</strong> or newer, the same AkumaLib on the server and on every client. Curios is optional. Servers:
<code>allow-flight=true</code>, as before.</p>
<p>⚠️ <strong>Update Missing and AkumaLib together, on the server and on every client</strong>: this version does not start with an older
AkumaLib.</p>
<hr />
<h2>New: the fruits of the Five Elders</h2>
<p>All five are mythical Zoans, found in golden boxes. Their hybrids climb one block without jumping, and the whole beasts are
seen from over their back in third person. Damage is for a user of normal size.</p>
<ul>
<li><strong>Ushi Ushi no Mi, Model: Gyuki</strong>, the ox-headed spider. Its venom takes 1 health and 1 % of the target's health each
    second (10 at most) and 20 % of their armour. Milk does not cure it.<ul>
<li><strong>Heavy Point</strong>: 4.5 blocks tall, +20 health then +20 %. <strong>Walk Point</strong>: 6 blocks tall, +40 health then +35 %.</li>
<li><strong>Wall Climb</strong>: both forms climb walls, and hold on to them while crouching.</li>
<li><strong>Piercing Leg</strong>: a leg like a spear through everyone in line, 22 damage at 6 blocks, 28 at 8 for the whole beast. Its
    other mode, <strong>Leg Flurry</strong>, stabs 8 times, 28 and 36 damage in all.</li>
<li><strong>Corrosive Venom</strong>: 12 and 16 damage, and a puddle of venom for 6 s.</li>
<li><strong>Ox Glare</strong>: the enemy looked at, up to 16 blocks away, is pushed back and cannot walk or jump for up to 4 s. Any hit
    they land on the user frees them.</li>
<li><strong>Spider Rotor</strong>: the user flies while spinning for 8 s, 6 damage at each pass.</li>
<li><strong>Venom Orb Rain</strong>, the ultimate: 5 orbs, 6 for the whole beast, 16 and 18 damage each. An enemy can hit an orb just
    before it lands to send it back.</li>
<li><strong>Awakened</strong>: +50 % damage, stronger venom, 8 orbs, Ox Glare on 5 enemies at once.</li>
</ul>
</li>
<li><strong>Tori Tori no Mi, Model: Itsumade</strong>, the giant bird with a snake's body. It breathes fire and flies in both forms.<ul>
<li><strong>Heavy Point</strong>: 4 blocks tall, +20 health then +10 %, flies at 17 blocks per second. <strong>Fly Point</strong>: 5 blocks tall, +30
    health then +20 %, flies at 22 blocks per second.</li>
<li><strong>Piercing Ray</strong>, one ability with three modes: a ray through every enemy (22 damage at 40 blocks, 28 at 56), <strong>Sweeping
    Ray</strong> from left to right that leaves embers (18 and 24), and <strong>Fire Spit</strong>, 3 fireballs (6 and 8 each).</li>
<li><strong>Skewer Dive</strong>: a dive through everyone on the way, 20 damage over 16 blocks, 26 over 20.</li>
<li><strong>Saw Bite</strong> (whole bird): 20 damage at 6 blocks.</li>
<li><strong>Serpent Lash</strong>: the tail strikes everyone around, 12 and 16 damage, and pushes them 6 blocks away.</li>
<li><strong>Until When?</strong>, the ultimate: a great ray of fire of 48 blocks that follows the user's look for 2 s. It melts the
    ground into a trench of fire, 5 blocks wide and 3 deep (9 and 5 once awakened), and the whole trench bursts 1 s later,
    with the walls in the way. 46 damage at most, 52 for the whole bird. The trench stays. Where the server's settings protect
    the ground, the ray and the burst still hit but dig nothing.</li>
<li><strong>Awakened</strong>: +50 % damage, longer reach, 5 fireballs, and Saw Bite on everyone in front.</li>
</ul>
</li>
<li><strong>Uma Uma no Mi, Model: Bakotsu</strong>, the skeleton horse. Fast on the ground. Its blade of ice is
    the sword the user holds: a better sword cuts harder, and bare hands make a blade of ice.<ul>
<li><strong>Heavy Point</strong> and <strong>Walk Point</strong>: 4 blocks tall, +20 health then +10 %, and +30 then +20 %. A player runs at 9 and
    12 blocks per second, 10.3 and 13.8 once awakened, and climbs a block and a half without jumping. The whole horse holds its
    sword between its teeth.</li>
<li><strong>Flash Charge</strong>: a charge through everyone on the way, 18 damage over 14 blocks, 20 over 18. It follows the user's look
    a little.</li>
<li><strong>Ice Blade</strong>: a wide cut, 20 and 22 damage, that freezes for up to 3 s. Its other mode, <strong>Flying Ice Slash</strong>, is a
    crescent of ice that goes 18 blocks and slows down, 15 and 17 damage.</li>
<li><strong>Back Kick</strong>: 16 and 18 damage, and everyone in front flies 9 blocks away, even in the ice.</li>
<li><strong>Bone Bite</strong> (whole horse): 20 damage, 30 on a frozen enemy, and the ice breaks.</li>
<li><strong>Frozen Gallop</strong>, the ultimate: 4 charges in a row, each where the user looks, then the ice bursts under everyone cut.
    38 and 44 damage at most on one enemy. Using it again stops it sooner.</li>
<li><strong>Awakened</strong>: +50 % damage, longer charges, a fifth charge in Frozen Gallop, a kick of 12 blocks.</li>
</ul>
</li>
<li><strong>Mushi Mushi no Mi, Model: Sandworm</strong>, 20 blocks long. It lives under the ground and swallows its enemies.<ul>
<li><strong>Heavy Point</strong>: 4.5 blocks tall, +20 health then +20 %. <strong>Walk Point</strong>: the whole worm, +40 health then +35 %. It
    climbs walls 2 blocks high and takes no fall damage, but its long body can be struck.</li>
<li><strong>Sand Dive</strong>: up to 8 s under natural ground, hidden and out of reach. Coming out hurts and throws back everyone close,
    10 and 12 damage. Its other mode, <strong>Jaws from Below</strong>, bursts out under an enemy and throws them 6 blocks up, 18 and 24
    damage. The ground shakes first: leaving it in time avoids the bite, and so does a built floor.</li>
<li><strong>Vacuum Breath</strong>: sucks in enemies, items and shots for 3 s, up to 10 and 16 blocks away, then blows them away, 13 and
    16 damage.</li>
<li><strong>Swallow Whole</strong> (whole worm): swallows an enemy for up to 4 s, chews them and spits them 10 blocks high, 24 damage in
    all. They get out sooner by jumping again and again. Bosses, giants and much stronger enemies are only bitten.</li>
<li><strong>Grinding Bite</strong> (whole worm): 26 damage, through half of the armour.</li>
<li><strong>Island Eater</strong>, the ultimate: sucks in everything around for 4 s, up to 14 and 20 blocks away, with the ground itself,
    then spits it all into the sky. 44 and 52 damage at most. Enough damage from the front stops it.</li>
<li><strong>Awakened</strong>: +50 % damage, longer reach, 12 s under the ground, 2 enemies swallowed at once.</li>
</ul>
</li>
<li><strong>Ino Ino no Mi, Model: Fengxi</strong>, the giant boar with a burning spine. Slow, but the hardest of all to bring down.<ul>
<li><strong>Heavy Point</strong>: 4.5 blocks tall, +30 health then +20 %. <strong>Walk Point</strong>: 6 blocks tall, +50 health then +35 %. Nothing
    pushes the whole boar, no fall hurts it, and it climbs 2 blocks without jumping.</li>
<li><strong>Impenetrable Hide</strong>: the user takes 10 % less damage, 25 % less as the whole boar. A single blow of 35 damage or more
    goes through the hide and through half of the armour. Bare fists without Haki are hurt on the whole boar.</li>
<li><strong>Boar Rush</strong>: straight ahead over 12 blocks, 18 damage, 14 blocks and 22 damage for the whole boar. Everyone on the way
    is thrown forward and knocked down for 1 s. Its other mode, <strong>Stampede</strong>, runs for 5 s and turns with the user's look,
    10 and 12 damage per hit. The whole boar goes through stone.</li>
<li><strong>Blade Somersault</strong>: a leap that comes down tusks first, 24 and 30 damage. A circle on the ground shows where.</li>
<li><strong>Stunning Roar</strong>: pushes every enemy in front 6 blocks away, up to 7 and 10 blocks ahead, stuns them for up to 2 s and
    cuts short the ability they were charging.</li>
<li><strong>Devastating Charge</strong>, the ultimate: 40 blocks, with the first enemy met carried on the tusks, then thrown 15 blocks.
    42 damage for that enemy, 54 for the whole boar.</li>
<li><strong>Awakened</strong>: +50 % damage, Boar Rush over 20 blocks, a roar of 24 blocks all around, a charge of 60 blocks that carries
    3 enemies.</li>
</ul>
</li>
</ul>
<p>Awakenings follow Mine Mine no Mi's server option "Enable Awakenings", off by default. Every ability and every figure is on the pages of the fruits.</p>
<h2>New: awakenings and the rest</h2>
<ul>
<li><strong>Four fruits get their awakening</strong>, with one new ability each, and all their other abilities get stronger, in gold in
    their tooltips.<ul>
<li><strong>Goru Goru: City of Gold</strong>. The ground turns to gold 24 blocks around for 15 s. Golden tendrils strike and hold every
    enemy on it, 36 damage in all. A jump at the right time avoids them. The user needs no gold for their abilities there.</li>
<li><strong>Riki Riki: Tearing the Mountain</strong>. The user tears out a whole hill, 25 blocks wide, carries it over their head, then
    smashes it up to 32 blocks away: 60 damage, 16 blocks around. The ground comes back after a while.</li>
<li><strong>Bisu Bisu: Biscuit Sando</strong>. The ground becomes a giant biscuit, 48 blocks wide. Pairs of biscuits slam shut on the
    enemies, then two enormous ones fall on everything. Only the 12 holes are safe. 80 damage at most.</li>
<li><strong>Gunyo Gunyo: Rising Clay</strong>. A wave of living clay, 24 blocks around for 12 s, climbs the enemies in it, holds them up
    to the neck and squeezes them, then bursts for 12 damage. Leaving it in time saves them.</li>
</ul>
</li>
<li><strong>Gocha Gocha no Mi is remade.</strong><ul>
<li>Everyone who merges is seen going into the giant, and coming out.</li>
<li><strong>Great Weapon</strong>: the giant holds one huge weapon in both hands, the strongest one its members brought. It gets longer
    with each weapon merged.</li>
<li><strong>Bunri</strong>, a new ability: the giant pulls out the last creature merged and throws it up to 12 blocks away. The creature
    then fights what it hit. Players are never thrown.</li>
<li>Two players without a faction can merge.</li>
</ul>
</li>
<li><strong>A blow that goes through a Logia is seen</strong> on Missing's seven Logias too: wood in splinters (Mori Mori), mud (Numa
    Numa), syrup (Ame Ame), mochi (Mochi Mochi), melted matter (Toro Toro), sheets of paper (Pasa Pasa) and soot (Susu Susu).
    The arrow flies on, except in the mud, which keeps it.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Uo Uo no Mi, Model: Seiryu, made again after the anime</strong>: the hybrid, the whole dragon and every strong ability. Damage,
    reach, durations and cooldowns do not change.<ul>
<li><strong>The hybrid</strong> keeps the user's own head, hair, shirt and trousers, with sky-blue scales, brown antlers, clawed arms,
    dragon legs and a thick tail. A captain's coat now shows on it.</li>
<li><strong>The dragon</strong> flows along its way, leans into its turns and breathes on the spot. Large azure scales, a beige belly,
    golden antlers, a black mane.</li>
<li><strong>Seen from behind</strong>, the view stands further back and over the dragon, with the target in the middle of the screen.</li>
<li><strong>Winds, fire and storms</strong> are all drawn again: tornadoes of grey dust, a thick jet of flames for Bolo Breath, a winding
    cloud for Hail Storm, great lightnings for Thunder Roar. Once awakened, dragons of wind, fire, frost and lightning come
    out of them.</li>
</ul>
</li>
<li><strong>26 fruit icons are redrawn</strong>: Atsu, Batto, Beri, Bisu, Juku, Memo, Mira, Moa, Muchi, Nemu, Noko, Nuke, Numa, Onyudo,
    Pamu, Riki, Kirin, Nidhoggr, Shari, Shiku, Shiro, Soru, Susu, Toge, Wapu and Woshu.</li>
<li><strong>Six awakenings reach 24 blocks</strong>: Mucho Tenmo (12 before), Kama Kama no Ryōiki (10), Desmontaje Total (14), Arrow Field
    (16), Cannon Field's cannons (16) and Thunder of the Nue (16). Silk Prison reaches 12 (8 before). The damage on one enemy
    does not change. For a giant user, no awakened area goes past 48 blocks.</li>
<li><strong>A held sword adds nothing to the cuts of the body or of a fruit's blade</strong>: Koala Claw, Rending Claws, Punc Hair, Thorn
    Whip, Kirisaki, Dai Setsudan, O Kanabashi, Himorogiri and Choki Choki's awakening deal the same with or without a sword in
    hand.</li>
<li><strong>Fire, sparks and rings of light shine in the dark</strong>, for some 40 fruits. They went brown in a cave and black at night.</li>
<li><strong>The arm keeps its Haki in first person</strong> while an ability plays.</li>
<li><strong>The Cheetah and Koala hybrids climb one block without jumping</strong>.</li>
<li><strong>Tunnel</strong> (Oshi Oshi) stops after half a second when there is no more ground to push. It was used to fly.</li>
<li><strong>A press that does nothing costs half a second</strong>: Thrown Coin with no berry, The Mount's Weapons on foot, Phantomize with
    no picture, Portrait with no paper, Hade Iro with nobody in sight.</li>
<li><strong>NPCs use their abilities more</strong>: Cerberus, Risu Risu, Toshi Toshi, Oshi Oshi, Toge Toge, Kirin and Alpaca NPCs no longer
    lose the turn of an ability, and Eagle, Falcon, Albatross, Nue and Triceratops NPCs strike sooner after they take off.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>A creature merged by Gocha Gocha is never lost</strong>, nor doubled after a server crash, and the giant gives everyone their
    fair share of health back when it ends.</li>
<li><strong>Anaconda, King Cobra, Caterpillar and Seiryu: a player saved in the form</strong> keeps their whole combat bar, and is back in
    their normal body when they log in. They could lose every ability placed after the form, and stay stuck in it.</li>
<li><strong>The same long bodies can be hit by everyone.</strong> A player who logged in near one, or came back to it, hit nothing.
    For their user, the hit boxes no longer stay behind once the list of abilities was opened in the form.</li>
<li><strong>A weapon with an infused Zoan</strong> keeps it through a challenge. The sword came back empty and its fruit stayed locked.</li>
<li><strong>An Uta Uta captain no longer wakes the player it has just put to sleep.</strong></li>
<li><strong>Hobi Hobi's toy land and Jake Jake's puppet</strong> no longer show pieces of other blocks.</li>
<li><strong>Iro Iro: the paint is seen at last</strong>: Camouflapaint on the body it hides, the splashes of Hade Iro and the stripes of
    Uragiri Iro.</li>
<li><strong>Tunnel</strong> goes its 25 blocks (about 14 before). <strong>Upturned Street</strong> lands where the user looks, takes no block when it
    fails, and no longer blinks as it lands.</li>
<li><strong>Through the Weapon</strong> no longer stops at an ally in front.</li>
<li><strong>Paper Land</strong> hurts the enemies on it under a roof too.</li>
<li><strong>Daishinrin</strong> no longer grows a tree in a player or a creature.</li>
<li><strong>Syrup Land and Paper Land</strong> give no last blow when Seastone, a net or a lost fruit ends them.</li>
<li><strong>An awakened land laid over another one</strong> leaves no hole and no pool.</li>
<li><strong>Gon Bomba, Gon Inferno and Gon Fuoco di Dio</strong> are drawn as far as they hurt for a big user.</li>
<li><strong>Seiryu: Kaen Hakke</strong> is seen by everybody when an NPC uses it, and the NPC looks where it goes. <strong>Bolo Breath</strong> goes out
    when its user is gone, and <strong>Kaen Daiko</strong> is solid under shaders.</li>
<li><strong>Seiryu: a user killed as the whole dragon</strong> dies like anyone else. A player saw the death screen but stayed at 1 HP, and
    could not respawn before they died a second time. Their items dropped at the first death, their experience at both.</li>
<li><strong>Seiryu: the prey of Tatsumaki and Tatsumaki Kaifu</strong> is no longer kicked from a server where <code>allow-flight</code> is off.</li>
<li><strong>Karasu Hiko</strong> (Susu Susu no Mi): a flight of more than 4 s that ends in the air no longer kicks the user from such a
    server.</li>
<li><strong>Seiryu: the whole dragon's Kaifu</strong> hits enemies on the ground. It touched nobody there.</li>
<li><strong>Seiryu: Kaen Hakke</strong> hits up to the end of its rush on a slow connection.</li>
<li><strong>Seiryu: Tail Grab and Whisker Grab</strong> hurt a thrown player who hits a wall, no longer one who lands on open ground.</li>
<li><strong>Mobs killed by creatures that fight for a player</strong> (puppets, servants, mounts and what they shoot) drop their experience
    and loot for that player.</li>
<li><strong>An NPC cut short in Rakko Hammer</strong> gets its own weapon back.</li>
<li><strong>Longarm and Longleg users</strong> (Race Race no Mi): what an ability puts on a hand, an arm or a leg sits at the right place.</li>
<li><strong>Alpacaman</strong>: a helmet and an Oni's horns are on the alpaca's head.</li>
</ul>
</div>

## 9.2.0 for Minecraft 1.21.1 { #v9-2-0-1-21-1 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-19 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10424303)</small>

<div class="changelog-body" markdown="0">
<p><strong>The first stable version on 1.21.1.</strong> After the 9.1.0 beta, Missing moves to the release channel. Hybrids keep a
long-bodied race's legs, arms, neck or chest, the mole really goes under the ground, three 1.21 creatures give a
lineage, the Lineage Factor Sample shows again, capes keep their colour on whole forms, and some 120 tooltip figures
now say exactly what the techniques do. This version is for Minecraft 1.21.1 only: on 1.20.1, Missing stays at 9.1.0.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> and
<strong>AkumaLib 7.3.0 for 1.21.1</strong> or newer, the same AkumaLib on the server and on every client. Curios is optional.
Servers: <code>allow-flight=true</code>, as before.</p>
<p>⚠️ <strong>Update Mine Mine no Mi to 0.11.1 and AkumaLib to 7.3.0 on the server and on every client</strong> together with
Missing: this version does not start with Mine Mine no Mi 0.11.0.</p>
<hr />
<h2>New</h2>
<ul>
<li><strong>Hybrids keep the race body.</strong> With Race Race no Mi, a Longleg keeps his long legs, a Longarm his long arms, a
  Snakeneck his neck and a Buccaneer his broad chest in Missing's forms that are a man with additions, and the
  additions sit on the real limbs: Batto Batto Assault, Kumo Kumo Onigumo Heavy, Tama Tama Egg, the forms of Ame
  Spikes, Buki Espada and Revolver, Choki Choki, Guru Propeller, Hira Corrida, Kama Tsume, Koro Wheels, Mori Flower and
  Root Arms, Noko Drill, Shiro Body Cannons and Toge's Hands, Fingers, Feet, Step and Hair, and the failed SMILE forms
  with wings, gills, a tail, a hump, horns, a frill and the like (22 of them). A form that replaces or redraws a part of
  the body keeps a man's body, as before. A race's own wings, ears, antennae, fins or tail give way only where the
  form's model takes that spot.</li>
<li><strong>Zoan lineages for the 1.21 creatures</strong>: the <strong>armadillo</strong> gives the new Armadillo Lineage (+2 armour, +1
  toughness), the <strong>breeze</strong> the new Breeze Lineage (+1 attack knockback, +1 jump), and the <strong>bogged</strong> the Skeleton
  Lineage, as the stray does (+25 % arrow damage). Both new traits need 100 knowledge to graft.</li>
<li><strong>A fruit's tooltip lists its own kit only</strong>: the techniques unlocked by Rokushiki or Haki stay off the fruit's
  tooltip in the inventory, even once unlocked (Gasha Gasha, the Anaconda and the King Cobra, Mochi Mochi, the
  Dalmatian, the Wolf, the Saber Tiger). Their own tooltip, the abilities screen and their unlocks do not change.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Mole Burrow</strong> (the failed mole SMILE) <strong>really goes under the ground</strong>: you sink until you are all under, move
  under the surface at a walking pace, hidden, and burst out throwing up what is around, with the same 6 damage, reach
  and cooldown. It needs natural ground (dirt, sand, gravel, clay, stone, deepslate, the Nether's rocks); on planks or
  bricks the press does nothing and costs no cooldown. A wall of other blocks stops you without ending the dive. Water
  and lava are never entered. You are hidden as soon as you are all under, and a hit that lands before that ends it.</li>
<li><strong>Seiryu hybrid's Tail Grab holds its prey in front of you</strong>, a little to the tail's side, in view, instead of beside
  and behind you. In first person you see the tail coiled round it. Against a wall the prey is held beside you as
  before. Damage, duration, reach and the throw are unchanged.</li>
<li><strong>Soru Soru's The Land Comes Alive wakes under a roof</strong>, in a cave or under an overhang: it takes the ground nearest
  your height instead of the top of the world. In the open nothing changes.</li>
<li><strong>Some 120 tooltip figures corrected</strong>: charge and hold times in tenths of a second, damage lines with their awakened
  bonus, cone hits called cones, missing cooldown, form and second-target lines added, a radius for every area. The
  fruit pages and the all abilities table show the corrected figures.</li>
<li><strong>Won't Let Go</strong> (Dachshund) lands its sixth bite, as its tooltip says.</li>
<li><strong>Genie Grab</strong> takes the Great Genie's +25 %, like every other blow of the genie.</li>
<li><strong>Acceleration</strong> (Aro Aro): only a bare blow or Arrow Lance spends a charge, and Arrow Lance spends one, not two.</li>
<li><strong>"You must be on the ground to use this ability."</strong>: the same refusal for every technique that needs your feet on
  the ground, now in French too.</li>
<li><strong>A fruit an addon recreates</strong> is read as such by Missing: a weapon can eat a recreated Zoan and takes its kit and
  form, and a failed SMILE of a recreated Zoan gives the recreated hybrid's stats.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>The Lineage Factor Sample is visible again</strong> in the inventory, in your hand and on the ground.</li>
<li><strong>Capes keep their colour on whole forms</strong> (Onyudo, Cerberus, Koala, Ratatoskr, Gunyo's clay armour and the others):
  they no longer turn white, dyed or not.</li>
<li><strong>Pass Through</strong> (Nuke Nuke): a fast fall no longer leaves you a block inside the ground.</li>
<li><strong>An NPC singer</strong> (Uta Uta no Mi) that sang you into its dream is no longer taken out of the world while you dream:
  Impel Down's level 6 warden no longer vanishes, and the dream lasts its whole time.</li>
</ul>
</div>

## 9.1.0 for Minecraft 1.21.1: beta { #v9-1-0-1-21-1 }

<small>Beta for Minecraft 1.21.1 (NeoForge), 2026-12-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10216398)</small>

<div class="changelog-body" markdown="0">
<p><strong>Missing Missing no Mi comes to Minecraft 1.21.1 and NeoForge.</strong> This is Missing 9.1.0, the same version as on
1.20.1, with the same fruits, awakenings and Logia lands, rebuilt for the 1.21.1 port of Mine Mine no Mi. It is a
<strong>beta</strong>: please report what goes wrong.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.x</strong> and
<strong>AkumaLib 7.1.0 for 1.21.1</strong> or newer, the same AkumaLib on the server and on every client. Curios is optional.
Servers: <code>allow-flight=true</code>, as before.</p>
<p>⚠️ <strong>Start a new world.</strong> A 1.20.1 world is not converted: the 1.21.1 line starts on new worlds.</p>
<hr />
<h2>What is different from 1.20.1</h2>
<ul>
<li><strong>Damage follows the base mod's 1.21 calculation.</strong> The base mod now deals a blow in its own way, and some figures
  move a little:<ul>
<li><strong>Armour counts twice</strong>: the game's own armour lowers a blow first, then the base mod takes off its own
protection. A body with 10 armour points takes about 20 % less than on 1.20.1.</li>
<li><strong>A fruit's multiplier applies to the blow before the base mod's bonuses</strong>, which are added after it (your punch
damage, a technique's weapon, Haki). A Spinosaurus blow lands 22.5 where it landed 25.</li>
<li><strong>A guard that stops a whole blow lets 0.1 through</strong> (Goru, Big Father, Kagamiyama's ice).</li>
<li><strong>Missing's own damage reductions come before the base mod's shells and guards</strong>, which see the reduced blow.
Kuri's Cream Shell keeps its 1.20.1 share.</li>
<li><strong>Jake relays the health really lost</strong> on a killing blow, not the whole blow, so he relays a little less then.</li>
</ul>
</li>
<li><strong>Knockback follows 1.21.</strong> A blow pushes its target away from what hit it: a projectile pushes along its flight,
  a summon that strikes from behind pushes towards its master. This touches the summons (Phantom Pack, Soot Crow,
  Soul Homies, King Tree and Land Homies) and the projectiles of many fruits. A straight shot pushes almost as on
  1.20.1; a curved or homing one may push another way. <strong>Cubooster</strong> (Kyubu) keeps pushing away from its user, so its
  cubes stay on their line.</li>
<li><strong>A rider's seat grows with the rider.</strong> On Guru's creatures, Nori's mounts, Jake's jacket, Kyubu's platform and
  the Soul Homies, a giant rider sits lower, by the length of his seated body. On 1.20.1 the seat only changed below
  size 1.</li>
<li><strong>Changing form keeps your share of health.</strong> Entering a form, leaving it, or going straight from one to another:
  at 75 % health you stay at 75 %.</li>
<li><strong>Doron's outfits keep their 1.20.1 armour.</strong></li>
<li><strong>No Infusion no Mi.</strong> That addon is not on 1.21.1, so the Nomi Nomi's infusion is the only one here. For datapack
  authors: the infusion bonuses are now a data map, <code>data/inomissing/data_maps/item/infusion_bonuses.json</code>.</li>
<li><strong>The base mod's Hasshoken and sword-style techniques are gone</strong> from its 1.21.1 version.</li>
<li><strong>The creatures new in 1.21 give no Lineage Factor trait</strong>: the armadillo, the bogged and the breeze.</li>
</ul>
<h2>Base mod fixes from AkumaLib that Missing players will see</h2>
<ul>
<li>Kyubi's Vanish hides its user again.</li>
<li>Nuke's Pass and the techniques that cross walls go through them again.</li>
<li>After a death, your technique bar comes back with its cooldowns.</li>
<li>Riding a base mod NPC puts you on top of it, and NPCs sit on mounts as players do.</li>
</ul>
</div>

## 9.1.0 { #v9-1-0 }

<small>Released 2026-12-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/10137857)</small>

<div class="changelog-body" markdown="0">
<p><strong>12 more awakenings, and Logia lands.</strong> Ami, Choki, Kama, Mori, Gasha, Fuwa, Numa, Pasa, Ame, Shiro, Juku and Soru
get their awakening. Each has an awakening technique of its own, and its base techniques grow stronger once the fruit
is awakened. The four Logia awakenings turn the land around the user into forest, swamp, candy or paper. Mori, Numa,
Ame and Pasa users can also dive into their own matter and travel through it.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 7.1.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Update AkumaLib to 7.1.0 on the server and on every client.</strong> Both sides need the same version.</p>
<p>⚠️ <strong>The awakenings need the base mod's server option "Enable Awakenings"</strong>, which is off by default. Without it
no fruit is awakened and the awakening techniques stay locked.</p>
<p>⚠️ <strong>The Logia lands stay by default.</strong> Daishinrin, Dai Numachi, Syrup Land and Paper Land change the land for good
unless the server sets AkumaLib's <code>logiaAwakeningTerrain</code> (in <code>akumalib-server.toml</code>) to bring it back at the end, or
to turn these techniques off.</p>
<hr />
<h2>New awakenings</h2>
<p>Each awakening technique is in the Awakening tab and needs the awakened fruit. Its values are in its tooltip and on the
wiki, and the base techniques show their awakened values in gold.</p>
<ul>
<li><strong>Ami Ami no Mi.</strong> <strong>Mucho Tenmo</strong> lays a barbed web 12 blocks round on the ground for 12 s. Enemies on it are
  slowed, hurt for 3 a second and wrapped for 1 s when they move, and their arrows and shots stop in the air.
  Cooldown 60 s. Awakened, the nets need no material and each has its own cooldown. Mucho Neto Net throws a fan of 3
  nets that hold 5 s, and Mucho Tetsujo Mo cages up to 4 enemies. Neto Net Hoso Mo's dome is 8 blocks wide for 10 s.
  Mucho Cho Shi Mo, Mucho Kaji Mo and Millionet hold 4 s, the burning nets burn 8 s, and No Shock Taimo takes 85 % off blows, with Zenshin Taimo reaching 14 blocks.</li>
<li><strong>Choki Choki no Mi.</strong> <strong>Dai Hasami</strong> raises two blades of the ground, 16 blocks long, where the user aims, up to
  20 blocks away. They shut at once on every enemy between them for 30 and pinch them 2 s. No block is changed.
  Cooldown 45 s. Awakened, Hasami cuts up to obsidian and Kamikiri cuts twice as fast. O Kanabashi dashes 36 blocks,
  and Kirikabe's wall is 15 by 9 for 20 s. Dai Setsudan cuts every enemy in a 90° arc, and Kami Hashi's bridge is
  48 blocks long. Keep Out, Kirisaki and more get stronger too.</li>
<li><strong>Kama Kama no Mi.</strong> <strong>Kama Kama no Ryōiki</strong> turns the air 10 blocks around the user into sickles for 12 s. It
  follows the user, cuts every enemy in it for 3 a second, cuts the enemy shots that come in, and cuts the grass and
  leaves. Cooldown 60 s. Awakened, Kama Tsume has no time limit and all 8 techniques throw more blades, cut farther or
  last longer.</li>
<li><strong>Mori Mori no Mi.</strong> <strong>Daishinrin</strong> spreads a forest of the place's own trees up to 64 blocks around the user for
  180 s, in three tiers. First grass and flowers, then young trees, moss and the forest biome after 5 s, where
  enemies are slowed. 10 s after that come great trees, the trees already there grow into great trees of their own wood,
  and roots seize up to 3 enemies every 4 s. Cooldown 300 s. Awakened, Jukon, Edayari, Senbon Kui, Konwan, Jurin Heki,
  the golem, Wakagi, Bokarin, Hanaguruma, Hisho, Kogosei and Hosaku get stronger, and fire hurts the user less.</li>
<li><strong>Numa Numa no Mi.</strong> <strong>Dai Numachi</strong> turns the land 24 blocks around the user into a bottomless swamp for 120 s,
  in three tiers. At once the whole swamp is the user's own, for Hikizuri Komi, Numa no Te and Numa Kura. Pools and the
  swamp biome come after 3 s, and enemies get Slowness II. After 5 s more, mangroves grow, the trees already there
  turn to mangroves, and every 5 s each enemy is swallowed for a moment. Cooldown 300 s. Awakened, all 10 techniques
  hold longer, reach farther or shoot more.</li>
<li><strong>Ame Ame no Mi.</strong> <strong>Syrup Land</strong> turns the land 24 blocks around the user into a land of candy for 120 s. First
  comes syrup that slows, then crystal sugar and syrup pools after 3 s, which stick the enemies. After 5 s more come
  candy canes, and up to 3 enemies are hardened in syrup every 4 s, for 4. It ends with 8 to every enemy on it.
  Cooldown 300 s. Awakened, Syrup Spear reaches 18 blocks, Spike Burst and Syrup Pool are 6 blocks wide, and Slingshot
  recovers faster.</li>
<li><strong>Pasa Pasa no Mi.</strong> <strong>Paper Land</strong> turns the land 24 blocks around the user into paper for 120 s. Loose sheets come
  after 3 s and cut every enemy. After 5 s more come piles, towers and giant books, and up to 3 enemies are wrapped every
  5 s. It ends with 6 to every enemy on it. Burnt paper does nothing. Cooldown 300 s. Awakened, every technique grows:
  more sheets and pages, the Sefer reach 28 blocks, Paper Wall has 11 panels, and Sefer Briah heals more.</li>
<li><strong>Gasha Gasha no Mi.</strong> <strong>Desmontaje Total</strong> sends out a wave 14 blocks around the user. It hits every enemy for 6
  and takes apart their weapons and armor for 10 s (5 s on a boss). Then their gear comes back, and it is never lost.
  The pieces fuse into an iron cage around the enemy with the most health. Cooldown 120 s. Awakened, every construction
  is free. Muralla is 17 by 9, with two turrets and three soldiers, and Unión Armado and Blindado last twice as long and
  hit harder.</li>
<li><strong>Fuwa Fuwa no Mi.</strong> <strong>Ukishima</strong> tears out the ground where the user looks, 16 blocks round, 10 deep at the middle and
  2 at the rim. It lifts it 25 blocks into the air with everyone on it, for up to 30 s. It then falls back into its
  hole, the enemies still on it take 30 instead of fall damage, and the ground is whole again. Cooldown 60 s.
  Awakened, Fuyu flies up to 120 blocks high, Shishi Odoshi makes 5 lion heads, Chimaki buries 8 enemies, and the
  whole kit gets stronger.</li>
<li><strong>Shiro Shiro no Mi.</strong> <strong>Fortress Rising</strong> raises a castle 24 blocks around the user for 120 s: a courtyard, then a
  rampart with a gate after 3 s, then four towers after 8 s. The walls swallow the enemy nearest them every 4 s and a
  tower spits it onto another enemy. At the end the gate throws out every enemy still inside for 8. Everything comes
  back as it was. Cooldown 300 s. Awakened, Body Cannons, Big Volley, Portcullis, Drawbridge, Castle Tank, Big Father
  and Open the Doors get stronger.</li>
<li><strong>Juku Juku no Mi.</strong> <strong>Juku Juku: Sudden Ripening</strong> sends a wave of ripening every 6 s, 24 blocks around the user, for
  30 s. The ground rots and crumbles, what is built falls into ruin, crops and young animals ripen, and enemies grow
  old. Every crumbled block comes back at the end. Cooldown 180 s. Awakened, all 5 techniques reach farther, and the
  rotting ones rot faster.</li>
<li><strong>Soru Soru no Mi.</strong> <strong>The Land Comes Alive</strong> gives a soul to the land 32 blocks around the user for 60 s. A giant
  tree rises at her side and strikes her enemies. Each enemy is fought by two homies made of the land, and living walls
  rise at the edge to keep them in. Everything goes back at the end. Cooldown 180 s. Awakened, the homies have half
  again as much health and hit half again as hard, a lost soul comes back after 30 s instead of 60, and every technique
  gets stronger.</li>
</ul>
<h2>New techniques</h2>
<ul>
<li><strong>Soul Infusion (Soru Soru).</strong> The user puts a soul into a tree, rock or flower and it becomes a homie that follows
  her and obeys Command, 3 at once (5 awakened). The block never comes back.</li>
<li><strong>Kodama (Mori Mori), Numa Tsutai (Numa Numa), Syrup Dive (Ame Ame) and Paper Dive (Pasa Pasa).</strong> Crouch on wood
  and leaves, mud, syrup and candy, or paper, and the user sinks in and travels through it.</li>
</ul>
<h2>Changes</h2>
<ul>
<li><strong>Keep Out (Choki Choki).</strong> Each press throws the next slab, and the slot counts the slabs left. After 10 s without a
  press, the slabs left fall away.</li>
<li><strong>Blindado (Gasha Gasha)</strong> now holds together with the Unión Armado colossus. Their fists and armor add up, and the
  colossus turns the Haki blue.</li>
<li><strong>Phantom Dragon (Bijo Bijo)</strong> rises 8 blocks ahead of the user and stands 10 blocks tall.</li>
<li><strong>Thorheim and Ragna Go-Arrow (Nidhoggr)</strong> leave from the drawn dragon's mouth, for every player who sees them.</li>
<li><strong>Batto Batto and its Vampire model.</strong> The bat forms are drawn after Minecraft's new bat.</li>
<li><strong>Geburtstag</strong> no longer puts out the user's last own soul.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li>The Ami Ami's thrown nets share their cooldown again for its whole length. Before, one net could follow another at
  once.</li>
<li>Millionet now burns its target for 4 s, as its description says.</li>
<li>Hasami's punches get the awakened bonus.</li>
<li>Tooltips: Syrup Land, Paper Land and the Giant Tree's branch show the damage they really deal; awakened, Sacrifice
  says up to 8 souls, and the blows of the Thundercloud, the Sun, the Soul Sword, Misery and the infused homies show
  the x1.5 they get.</li>
</ul>
<h2>For servers and modpacks</h2>
<ul>
<li>New options in <code>inomissing-server.toml</code> set how far each Logia land spreads, from 8 to 64 blocks: <code>moriForestRadius</code>
  (64 by default), <code>numaSwampRadius</code>, <code>ameFloodRadius</code> and <code>pasaLandRadius</code> (24 by default).</li>
<li>AkumaLib's <code>logiaAwakeningTerrain</code> decides for all four whether the land stays, comes back at the end, or cannot be
  used. <code>logiaAwakeningTerrainFruits</code> sets it fruit by fruit.</li>
<li>New block tags say which blocks each Logia travels through (<code>inomissing:logia_block_pass/...</code>), what Sudden Ripening
  may rot and what Fortress Rising may push through.</li>
</ul>
</div>

## 9.0.0 { #v9-0-0 }

<small>Released 2026-12-06 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9973115)</small>

<div class="changelog-body" markdown="0">
<p><strong>24 new fruits and the awakenings.</strong> 24 Devil Fruits come in, from the manga, the films and the anime. 25 fruits get
an awakening of their own, with new awakening abilities and base abilities that grow stronger once the fruit is
awakened. Most Zoan hybrids and full forms, and many summons, are redrawn in big Minecraft style blocks.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 7.0.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Update AkumaLib to 7.0.0 on the server and on every client.</strong> Both sides need the same version.</p>
<p>⚠️ <strong>The awakenings need the base mod's server option "Enable Awakenings"</strong>, which is off by default. Without it
no fruit is awakened and the awakening abilities stay locked.</p>
<p>⚠️ <strong>On a server set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h2>New fruits</h2>
<ul>
<li><strong>Raki Raki no Mi</strong> (Baccarat, <em>Film Gold</em>), Paramecia, iron box. She steals luck with a touch. While her luck reserve
  lasts, blows and shots at her may miss, and each miss spends some of it. Her luck is Minecraft's own Luck, so it also
  helps her fishing and her loot.</li>
<li><strong>Aro Aro no Mi</strong> (Manmayer Gunko), Paramecia, golden box. Arrows that bind, carry, pierce and steer bodies and shots.
  It has a bird to ride, a path to walk in the air and Arrow Field as its awakening.</li>
<li><strong>Jara Jara no Mi</strong> (Mad Treasure, <em>Heart of Gold</em>), Paramecia, iron box. Chains grown from the body. Chain Hammer,
  Mad Chain, Chain Lock, Mad Anchor with Chain Bridge on Alt, Mad Collar, Treasure Chain and Gigantea, a giant of chains.</li>
<li><strong>Oshi Oshi no Mi</strong> (Morley), Paramecia, wooden box. She pushes the ground like clay. Tunnel, Upturned Street, Through
  the Weapon and Rolling Ground. What she pushes stays pushed.</li>
<li><strong>Nori Nori no Mi</strong> (Bluegrass), Paramecia, wooden box. She rides and steers whatever she rides, creatures and
  players she may fight, and uses her mount's own weapons.</li>
<li><strong>Tsutsu Tsutsu no Mi</strong> (Urban), Paramecia, wooden box. The top of the head becomes a cannon made of hair. Cannon
  Shot, Volley, Mortar Shot and Grand Cannon fill a heat gauge, and a full gauge greys the cannon until it is cleaned.</li>
<li><strong>Iku Iku no Mi</strong> (Biblo), Paramecia, wooden box. What is in his territory grows, thrown things, held items and
  blocks, never a living body. Grow a Block makes the block looked at one big block for 60 s, and grown food feeds
  twice. A grown infused weapon releases its beast twice as big.</li>
<li><strong>Iba Iba no Mi</strong> (a God's Knight), Paramecia, golden box. Thorned iron vines out of the ground and the body. Fire
  burns the thorns. Its bramble serpents are its awakening.</li>
<li><strong>Bijo Bijo no Mi</strong> (Ann, <em>Stampede</em>), Paramecia, iron box. She touches a picture and it steps out as a phantom.
  Portrait Card, Show Decoys and Phantom Dragon. Pressing an illusion again makes it vanish.</li>
<li><strong>Ushi Ushi no Mi, Model: Bull</strong> (Minotaurus), Zoan, iron box. A Holstein bull man and a whole bull.</li>
<li><strong>Rako Rako no Mi</strong> (Pomsky), Zoan, iron box. The sea otter, with Rakko Hammer and Shell Breaker.</li>
<li><strong>Kumo Kumo no Mi</strong> (Onigumo), Zoan, iron box. A spider man with six arms that strike with each blow and 1 more
  block of reach, and a whole spider.</li>
<li><strong>Inu Inu no Mi, Model: Chihuahua</strong> (Minochihuahua), Zoan, wooden box. A fast little jailer dog.</li>
<li><strong>Inu Inu no Mi, Model: Hound</strong>, Zoan, iron box. A red bloodhound that marks its prey and tracks it through walls.</li>
<li><strong>Mushi Mushi no Mi, Model: Caterpillar</strong>, Zoan, wooden box. Silk and poison, and a crawling colossus.</li>
<li><strong>Batto Batto no Mi</strong> (Stussy), Zoan, iron box. A winged hybrid and a bat. Sleep Bite, Thermal Vision and Dive.</li>
<li><strong>Yutai Yutai no Mi, Model: Koala</strong> (Minokoala), Zoan, wooden box. A big koala man.</li>
<li><strong>Uma Uma no Mi, Model: Zebra</strong> (Minozebra), Zoan, iron box. The horse forms in a zebra coat, with Ushirogeri.</li>
<li><strong>Risu Risu no Mi, Model: Ratatoskr</strong> (Ragnir), Mythical Zoan, golden box. An ice squirrel man and a whole ice
  squirrel. Ragna Izuchi needs rain.</li>
<li><strong>Inu Inu no Mi, Model: Cerberus</strong> (Shamrock's sword), Mythical Zoan, golden box. Three heads, spiked collars and a
  giant three headed dog. The paws burn with black flames once awakened.</li>
<li><strong>Ryu Ryu no Mi, Model: Kirin</strong> (Killingham), Mythical Zoan, golden box. A centaur and a whole qilin that fly, with
  nightmares for whoever sleeps. Dream Feast gives 3 foods marked Dream, which fill the stomach without saturation and
  fade after a minute.</li>
<li><strong>Tori Tori no Mi, Model: Nue</strong>, Mythical Zoan, golden box. A flying beast of legend. Thunder of the Nue is a great
  storm and Yokai Flames a beam.</li>
<li><strong>Ryu Ryu no Mi, Model: Nidhoggr</strong> (Loki), Mythical Zoan, golden box. A black dragon 16 blocks high. Thorheim ends in
  a swelling ball of lightning that carves a crater and hits the bodies it reaches. Ragna Jinheim gathers its cloud over
  the ground the user aims at, up to 48 blocks.</li>
<li><strong>Saru Saru no Mi, Model: Shojo</strong> (Grount), Mythical Zoan, golden box. A huge red ape arm and the whole shojo. Its
  Leap charges while the key is held and crushes where it lands.</li>
</ul>
<h2>New awakenings</h2>
<p>Each awakening ability is in the Awakening tab and needs the awakened fruit. Unless said otherwise it lasts 15 s over
24 blocks around the user, its cooldown is 60 s from its end, and using it again ends it early.</p>
<ul>
<li><strong>Ton Ton no Mi.</strong> <strong>Ton Ton Juryoku</strong> makes everything around heavier every 3 s, then crushes all enemies at once
  for 36. Float, Vise, Heavy Body and Hyakuton Stomp get stronger.</li>
<li><strong>Nui Nui no Mi.</strong> <strong>Nui Nui Tapis</strong> turns the ground into a cloth. Rows of stitches hurt and sew the enemies on it,
  and at the end the thread is pulled for 40. Nuitsuke, Tsukuroi, Ude Nui and Nui Tobi get stronger.</li>
<li><strong>Pamu Pamu no Mi.</strong> <strong>Punc Field</strong> bursts the ground under every enemy once a second, and everything still swollen
  ruptures at the end for 10 to 40. All 7 base abilities get stronger, and Punc Bala shows its shots left on its slot.</li>
<li><strong>Ato Ato no Mi.</strong> <strong>Ato no Galeria</strong> makes an art gallery. Enemies in it are 40 % slower and deal 40 % less, and
  those who stay 5 s are hung in a mural. The varnish hurts them all for 40 at the end. Dying Art, Heaven's Do Art,
  Panorama Art and Readymade Art get stronger.</li>
<li><strong>Hira Hira no Mi.</strong> <strong>Gran Bandera</strong> waves the ground like a flag, tosses the enemies and cuts their armour by 30 %,
  then Lock hits them all for 40. Corrida Glaive now stays out until its one blow. Vipera Glaive, Army Bandera, Death
  Enjambre, Steel Cape and Lock get stronger.</li>
<li><strong>Hobi Hobi no Mi.</strong> <strong>Omocha no Kuni</strong> makes a land of toys for 20 s. Creatures that stay 5 s and players that stay
  10 s become toys. Every creature in it is turned, however many. Keiyaku, Little Black Bears, Atamawari Ningyo, Noroi
  and Kaijo get stronger.</li>
<li><strong>Buki Buki no Mi.</strong> <strong>Arsenal</strong> makes a cannon come out of the block the user touches, 3 cannons one per use, each
  shooting the closest enemy for 25 s. Gatling Girl and Missile Girl get stronger.</li>
<li><strong>Guru Guru no Mi.</strong> <strong>Taifu</strong> spins the ground, drags the enemies in, hurts them for 2 to 4 a blow and turns their
  shots aside. Toppu Matasaburo, Guru Guru Toshaho, Hiko and Kaiten Ningen get stronger.</li>
<li><strong>Ishi Ishi no Mi.</strong> <strong>Ishi no Kuni</strong> turns earth, sand and wood to stone for 60 s. Stone fists come out under the
  enemies every 3 s, and spikes launch them all for 40 at the end. Everything comes back as it was. All 7 base
  abilities get stronger.</li>
<li><strong>Giro Giro no Mi.</strong> <strong>Peeping Mind Kioku</strong> opens a great eye every 3 s. Enemies that do not turn their back forget
  their last ability or who they fought, and the user sees them through walls. It does no damage. Giro Giro Vision,
  Peeping Mind, Hierro Lagrima Mekujira and Insight get stronger.</li>
<li><strong>Fuku Fuku no Mi.</strong> <strong>Fuku Fuku Kigae</strong> dresses the enemies who stay on its cloth in the chosen outfit, and their
  own armour no longer protects them. In a faction's clothes their own side attacks them. Doron, Dress Up, Garb Blade
  and Gofukuten get stronger.</li>
<li><strong>Fude Fude no Mi.</strong> <strong>Ukiyo-e no Kuni</strong> turns the ground and the walls into a canvas. Drawings come alive at once on
  any block and cost no ink, and a great wave of ink hits for 40 at the end. Ink, Nuke Suzume, Nobori Ryu, Kazenbo and
  Ink Snakes get stronger.</li>
<li><strong>Jake Jake no Mi.</strong> <strong>Jake Jake Ningyo</strong> gathers the blocks around into a big puppet for 20 s. The user walks in it
  and throws its heavy fists, and the puppet takes the hits. Possession, Ninin-baori and Rarara Ranbo get stronger.</li>
<li><strong>Kuri Kuri no Mi.</strong> <strong>Hot Cream</strong> gives the cream a heat gauge. The hotter it is the harder it burns, and boiling
  cream catches enemies in caramel. <strong>Flambage</strong> sets all the cream ablaze for 40 to 80. Cream Monster becomes a
  colossus of cream 4.5 blocks tall with 6 tentacles. All 7 base abilities get stronger.</li>
<li><strong>Tsutsu Tsutsu no Mi.</strong> <strong>Cannon Field</strong> raises 3 cannons out of the ground for 12 s, shooting the closest enemies.
  It does not heat the head cannon. Cannon Shot, Volley, Mortar Shot, Grand Cannon
  and the Heat Gauge get stronger.</li>
<li><strong>Uta Uta no Mi.</strong> <strong>Dream Overflow</strong> lets the dream leak into the real world. The Uta World abilities work outside
  it, Tot Musica excepted, and the user flies while her voice lasts. Song, Staff and Trick or Treat get stronger.</li>
<li><strong>Mushi Mushi no Mi, Model: Kabutomushi.</strong> <strong>Great Horn Charge</strong> catches up to 4 enemies in the horn's fork and
  throws them all for 40. Awakened, the beetle wears an oversized horn. Its forms and all 6 abilities get stronger.</li>
<li><strong>Mushi Mushi no Mi, Model: Suzumebachi.</strong> <strong>Suzumebachi Su</strong> sets down a nest. Its hornets sting and mark the
  enemies, then the whole colony strikes every marked enemy for 30. Awakened, the hornet wears a great stinger. Its
  forms and all 4 abilities get stronger.</li>
<li><strong>Inu Inu no Mi, Model: Jackal.</strong> <strong>Anubisu no Shinpan</strong> becomes the awakening. It bites for 35 a target under 30 %
  health.</li>
<li><strong>Inu Inu no Mi, Model: Hound.</strong> <strong>The Kill</strong> makes every enemy around the prey, and <strong>Phantom Pack</strong> calls 4 spectral
  bloodhounds. Using Phantom Pack again sends the pack away.</li>
<li><strong>Mushi Mushi no Mi, Model: Caterpillar.</strong> <strong>Silk Prison</strong> spins a woven sphere of silk that wraps and poisons every
  enemy inside, until the user undoes it.</li>
<li><strong>Inu Inu no Mi, Model: Cerberus.</strong> <strong>Black Flame Fangs</strong>, <strong>Smoke Leash</strong> and <strong>Flying Pack</strong>, where the three heads
  leave their necks and bite by themselves.</li>
<li><strong>Tori Tori no Mi, Model: Nue.</strong> <strong>Thunder of the Nue</strong> calls a black thundercloud up to 48 blocks away. 7 bolts fall,
  then the whole cloud discharges in a ball of lightning.</li>
<li><strong>Iba Iba no Mi.</strong> <strong>Iba Launcher</strong>, <strong>Ibaride Serpent</strong> and <strong>Ibaran Kiryu</strong>, the bramble serpents and the dragon
  skull.</li>
<li><strong>Aro Aro no Mi.</strong> <strong>Arrow Field</strong> gives an arrow to every enemy around and throws the whole crowd the way the user
  faces.</li>
<li><strong>Every Zoan.</strong> Awakened forms are stronger and show smoke. The Cerberus' paw flames, the Kabutomushi's horn and the
  Suzumebachi's stinger show only on the awakened forms.</li>
</ul>
<h2>Reworked fruits</h2>
<ul>
<li><strong>Seiryu.</strong> Bolo Breath is a cone of fire that ends in a swelling ball and its crater. Tatsumaki raises real tornadoes
  and a second press ends it. Tatsumaki keeps going while another ability is used. The dragon and the hybrid are
  redrawn in big blocks.</li>
<li><strong>Toshi Toshi.</strong> Child Self, Old Self and both futures give their stats only while their form is on, and each mode
  now gets its own.</li>
<li><strong>Uma Uma.</strong> The whole horse is 70 % faster. It is Minecraft's own horse, its coat picked from its owner. Bare hand
  blows punch unless the user knows Black Leg.</li>
<li><strong>Zanpa (Fuwa Fuwa).</strong> The time in the water follows the gap of Doriki, from 1 s to 5 s. It starts with a blow that
  can be dodged, and it no longer chains with Chimaki.</li>
<li><strong>Nuke Nuke.</strong> Pass Through lasts 30 s and recharges 5 s plus half of the time spent.</li>
<li><strong>Mori Mori.</strong> Jukon and Jukai end once nobody is held.</li>
<li><strong>Nomi Nomi.</strong> <strong>Cut the Brain</strong> turns the user's brain into Punk Records, a block that keeps their knowledge. At
  Punk Records the user makes <strong>satellites</strong> and calls them out with <strong>Satellites</strong>. Atlas strikes, Lilith shoots
  bubbles of sea water, Shaka marks whoever the user fights, Pythagoras heals, Edison repairs gear and York carries a
  bag. A book behind the "?" of the Punk Records screen tells what each one does.</li>
</ul>
<h2>Models and art</h2>
<ul>
<li>Most Zoan hybrids and full forms are redrawn in big Minecraft style blocks. Wolf, Eagle, Falcon, Albatross, Vampire,
  Kyubi, Jackal, Tanuki, Dalmatian, Dachshund, Cheetah, Pegasus, Uma, Onyudo, Rako, Okuchi, Seiryu, Spinosaurus,
  Kabutomushi, Suzumebachi, Triceratops, Rosamygale, Nidhoggr, Alpaca, Bake-danuki, Pachycephalosaurus, Saber Tiger,
  Shojo, Ratatoskr and the Tama Tama rooster, chick and yolk. They are also much lighter on the frame rate.</li>
<li>Many hybrids tint the player's skin in their own colour.</li>
<li>Big hybrids step up a whole block.</li>
<li>Redrawn in big blocks too. The Hoya genie, the Fuwa colossal lion, Big Father, the Soru homies, the Hobi toys, the
  Fude drawings, the Giro tear whales and everything in Uta World.</li>
<li>The Shiro castle's inside is reworked room by room. Existing castles are updated and keep their furniture.</li>
<li>New fruit icons for the Nidhoggr, and new stems for the Batto, Nori and Shojo fruits. The Tsutsu heat gauge icon is
  redrawn.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li>Holds never push a body into blocks nor across dimensions, and another user's hold is kept.</li>
<li>Grapples take the user off the mount, pull a big body faster, and the first fall after a pull is free.</li>
<li>Searches of some abilities no longer grow twice for a big body.</li>
<li>The Kill, Phantom Pack, Silk Prison, Ishi no Kuni and Taifu keep going while another ability is used.</li>
<li>Summoned allies stay on a server with <code>spawn-animals=false</code>.</li>
<li>Summons, walls and drawings leave with their chunk and come back with it.</li>
<li>Little Tyrant, the Nemu Nemu memories and Hakobune damage bonuses work again.</li>
<li>Koro's bombs get the awakened bonus.</li>
<li>Fire Girl lands all its pulses on a slow server.</li>
<li>The awakened Missile Girl no longer opens every body around to the next hit.</li>
<li>Sickle Girl no longer leaves the chain arm on the hand.</li>
<li>Silk Wrap gets its cooldown when it lands.</li>
<li>The Shiku Primed effect goes with the fruit.</li>
<li>The Vampire bat is drawn inside its box.</li>
<li>Child Self's hand in first person stays on the arm.</li>
<li>Gunyo no Su's web stands closer for a man, and a Saber Tiger NPC lands Pounce up close.</li>
</ul>
<h2>For servers and modpacks</h2>
<ul>
<li>By default the boxes no longer give the duplicates of two other addons (Cart and Blitz Utility). The removals are in
  data files of their own, so a server can put them back.</li>
<li>Old saves are safe. Removed abilities and items (Hidden Room, the Dream Dish, the swabbing effect, the hand made
  Hellhound forms) are dropped cleanly when the world loads.</li>
</ul>
</div>

## 8.1.0 { #v8-1-0 }

<small>Released 2026-11-18 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9687839)</small>

<div class="changelog-body" markdown="0">
<p><strong>Fifteen fruits reworked, and the Nomi Nomi grafts lineages.</strong> The Mane Mane, Toge Toge, Mira Mira, Toki Toki, Goru
Goru, Memo Memo, Gunyo Gunyo, Shima Shima, Shiku Shiku, Atsu Atsu, Kibi Kibi and Kuri Kuri no Mi, and the Triceratops,
Pachycephalosaurus and Saber Tiger, get new art, new icons and stronger kits. The Toshi Toshi gets four new abilities.
The Nomi Nomi learns from what it discovers, and grafts the traits of a creature's blood on itself and its allies. Pirate
NPCs can eat SMILEs, and the Gutsu Gutsu gets an oven in its belly.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.8.1</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Update AkumaLib to 6.8.1 on the server and on every client.</strong> Its network protocol changed since 6.7.0 (the one
Missing 8.0.0 needed), so both sides need the same version.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h2>Toshi Toshi no Mi</h2>
<ul>
<li><strong>Roshi</strong> (new) pushes the enemy in front to the end of its years, 30 on an aged enemy and 12 otherwise. An aged
  creature at 30 health or less dies of old age. Reach 4, cooldown 12 s.</li>
<li><strong>Old Age Wave</strong> (new) ages every enemy in 6 blocks around her and hurts them for 8. Cooldown 40 s. A child she made
  gets its age back instead.</li>
<li><strong>Rejuvenation</strong> (new) takes years off an ally in front (a player crouches to agree) or off herself: 8 health back, and
  old age, slowness, weakness and poison gone. On herself it costs 20 conviction. Cooldown 20 s.</li>
<li><strong>Old Self</strong> (new) is the <strong>ALT mode of Child Self</strong>: her own body aged, slower (-20 % speed) but sturdier (+4 armour,
  +50 % knockback resistance). Marines who hunt her lose her beyond 8 blocks.</li>
<li><strong>NDE</strong> now leaves the target aged for 10 s after the bones show. Still no damage.</li>
<li><strong>Futures are cheaper</strong>: the muscle future costs 10 conviction to start (was 15), the giant 40 (was 50).</li>
</ul>
<h2>Nomi Nomi no Mi</h2>
<ul>
<li><strong>Knowledge by discoveries.</strong> Each repeat of the same subject gives half the one before, down to nothing (a Zoan
  sampled: 40, 20, 10, 5...). New things to learn from: a Devil Fruit analysed on its user (10), a biome entered for the
  first time (3), a technique seen within 16 blocks or taken (2, not his own), a trait grafted (15).</li>
<li><strong>Lineage Factor traits.</strong> One prick of the Syringe takes one creature's blood. The sample lists the creature, its
  race, its Zoan (in form) and every trait it carries; a right click picks the next trait. The Syringe now also pricks
  the Ender Dragon.</li>
<li><strong>Lineage Graft</strong> (new, from 100 knowledge, 3 s cast, 2 min cooldown) puts the picked trait on a body. Two ALT modes:
  <strong>Self Graft</strong> on himself (he pricks his forearm), <strong>Graft Another</strong> on a crouching player or one of his own creatures
  in reach (he pricks their chest). Up to 3 traits are stable; more make the body unstable and every trait weaker.</li>
<li><strong>Lineage Purge</strong> (new, same knowledge, cast and cooldown) takes the newest trait off, with the same two modes, <strong>Self
  Purge</strong> and <strong>Purge Another</strong>. Lineage Graft no longer takes traits off when used crouching.</li>
<li><strong>Traits</strong> are passives always on (they cannot be paused in the abilities screen):</li>
<li>Steel Skin, Regeneration, Superhuman Strength, Night Vision, Giant Lineage (x1.5 size), Dwarf Lineage (x0.6 size),
    Fish-Man Strength (with a fishman's dorsal fin) and Lunarian Traits (wings, fire immunity, -15 % damage taken and +2
    armour). The Lunarian Traits come only from a Lunarian of the Race Race no Mi.</li>
<li><strong>Blaze Lineage</strong>: an unarmed blow sets the target on fire for 3 s, and hits +2 harder on a target already burning.</li>
<li><strong>A trait for every vanilla creature</strong>, 41 in all. For example Wolf Lineage (+2 damage, +10 % speed), Horse Lineage
    (+15 % speed, higher step), Spider Lineage (climbs walls), Fish Lineage (breathes under water), Ender Lineage (blinks
    away from a projectile), Shulker Lineage (+8 armour crouching), Warden Lineage and Dragon Lineage. Villagers,
    illagers, the allay and the vex give none.</li>
<li>The rare and boss ones (Lunarian, warden, wither skeleton, enderman, Wither, Ender Dragon) need 300 knowledge.</li>
<li><strong>Analysis</strong> lists a body's traits, in red when the body is unstable.</li>
<li>With the Race Race no Mi, a race keeps its race and gets the trait on top. A race's own trait cannot be grafted on it.</li>
<li>Operators can list, add, remove or clear traits with <code>/missing nomi lineage &lt;targets&gt;</code>.</li>
</ul>
<h2>Gutsu Gutsu no Mi</h2>
<ul>
<li><strong>Belly Oven</strong> (new) opens a furnace kept in the user's belly. No fuel and no cost: the heat never runs out. It cooks
  every furnace recipe at its own speed, and keeps cooking with the screen closed. What is inside is kept over log out,
  and drops at death like the inventory.</li>
</ul>
<h2>SMILEs</h2>
<ul>
<li><strong>Pirate NPCs can eat SMILEs</strong>: captains, notorious pirates, grunts, brutes and snipers spawn in a failed SMILE form and
  use its techniques. Off by default: set AkumaLib's server option <code>npcSmileChance</code> to turn it on.</li>
<li>The Kibi Kibi's dango tames every NPC SMILE user, captains included. Its description says so again.</li>
</ul>
<h2>Rework: Mane Mane, Toge Toge, Mira Mira</h2>
<ul>
<li><strong>Mane Mane.</strong> A friend of the copied player holds back his first blow; the second lands and ends the look. Under a
  creature's look the user lets out its cry now and then. Face Touch reaches a man at a giant's feet. New icons and
  gestures.</li>
<li><strong>Toge Toge.</strong> Stinger Finger's passage grows with the user (1x2x3 for a man, 2x4x6 at four times his size). New
  icons, a black stem on the fruit, and redrawn urchin, arms and ground spikes.</li>
<li><strong>Mira Mira.</strong> <strong>Mirror Image on ALT</strong> gives the look of the last one she copied to the body she looks at, for 30 s (a
  player crouches to agree). From inside <strong>Mirro-World</strong>, her hand comes out of a mirror by a door and pulls in the first
  enemy within 4 blocks. New icons, more ornate mirrors and gestures for every ability.</li>
</ul>
<h2>Rework: Toki Toki, Goru Goru, Memo Memo</h2>
<ul>
<li><strong>Toki Toki</strong> is now an <strong>iron box</strong> fruit (was golden). <strong>Shelter</strong> sends a group, the ally touched and the allies
  within 3 blocks of them, 5 in all. <strong>Jump Ahead</strong> has a short cast. A ring of hours (twelve closing glints and a brass
  ring) now shows the way out and back. NPCs use Jump Ahead near death and Shelter on a wounded ally. New icons, gestures
  and dial.</li>
<li><strong>Goru Goru: 12 slots instead of 14.</strong> <strong>Gon Bomba</strong> holds Gon Tempesta (the default) and Gon Bomba (ALT), and strikes
  Gon Inferno while the user is the golem. <strong>Gold Splash</strong> (new) is the default mode of Gon L'ira di Dio: a wave of gold
  10 blocks long, 14 damage and a push, that leaves 4 ingots where it falls. New icons, and the gauntlet and gold redone.</li>
<li><strong>Memo Memo.</strong> <strong>Rewind</strong> (new) reads the film of the one you look at, in your chat only: their fruit, faction, who hit
  them last and whom they hit last. The user holds real shears while cutting. NPCs use Cut and Paste. New icons, film and
  gestures.</li>
</ul>
<h2>Rework: Triceratops, Pachycephalosaurus, Saber Tiger</h2>
<ul>
<li><strong>Triceratops: 9 slots instead of 10.</strong> <strong>Horn Charge</strong> now holds both charges, picked by the form: the beast's Horn
  Charge (26, breaks blocks up to stone) and the hybrid's Tamaceratops (20). Horn Lift 20 (was 14), Ground Stomp 18 (was
  10), the hybrid's punch 9 (was 6). Heliceratops is capped at 6 a blow.</li>
<li><strong>Pachycephalosaurus: 11 slots instead of 10.</strong> <strong>Bounding Leap</strong> (new): the hybrid bounds where she looks, even in the
  air, twice, with no fall damage until she lands. Wall Breaker 20 (was 16), Tail Sweep 14 / 18 (was 10 / 13), Ul-Zugan as
  the whole dinosaur 20 (was 18).</li>
<li><strong>Saber Tiger.</strong> Both forms get 15 armour and 3 toughness. Claw Rake 14 (was 10), Pounce 16 (was 14, 24 from an
  ambush), Gagan 18 (was 14), with new fangs of air along its shot. The failed SMILE's Plunging Fangs now bleeds, as its
  text says.</li>
<li><strong>All three</strong>: new models from the anime, new icons and fruit icons, new particles, and the hybrid's own arm in first
  person. Captains use more of the kit, and slots grey out when they cannot be used (feet off the ground and the like).</li>
</ul>
<h2>Rework: Gunyo Gunyo, Shima Shima, Shiku Shiku</h2>
<ul>
<li><strong>Gunyo Gunyo: 8 slots instead of 9.</strong> <strong>Giant Golem is the ALT mode of the Golems</strong>, sharing one 30 s cooldown. The
  golems take the base mod's Command orders.</li>
<li><strong>Gunyo no Su</strong> has a 1 s cast (was 3 s) and stands at most 6 blocks away, 3 to 9 blocks across. The web now stays
    until used again or until its maker goes 32 blocks away; the 20 s cooldown starts then.</li>
<li><strong>Clay Wall</strong> stays up to 15 s, and using it again brings it down. <strong>Clay Bridge</strong> is laid like the Bari Bari's
    stairs, 16 blocks long and 3 wide, following your look as stairs you walk without jumping; it stays until used again.</li>
<li>Everything remade in terracotta, with new icons and gestures.</li>
<li><strong>Shima Shima.</strong> At a big size the arm, hand, face and spikes now land where they should (the fist used to land behind
  its target). The island's size bonus is about x3.5 on land and x3 at sea (was up to x5.6). <strong>Island Face</strong> also comes
  out of a rock face you aim at. <strong>Island Hand</strong> also throws a boat with those in it. <strong>Rising Wall</strong> stays until used
  again. New models, icons and particles.</li>
<li><strong>Shiku Shiku.</strong> <strong>Wasting</strong> takes 1 health a second (was 1 every 2 s). <strong>Feminization Disease</strong> makes the sick one's
  blows x0.85 for its 2 minutes. <strong>Contagion</strong> and <strong>Epidemic</strong> spare players you may not fight and other players'
  animals. Epidemic is greyed until you have given a disease. New icons and effect icons.</li>
</ul>
<h2>Rework: Atsu Atsu, Kibi Kibi, Kuri Kuri</h2>
<ul>
<li><strong>Atsu Atsu.</strong> While Netsuryo Up is on, what hits the user's bare body gets burnt. <strong>Net Tire</strong> bounds once per roll and
  the bound hits. <strong>Atsu Atsu no Gatling</strong> throws slow heat balls. Net Surfing, Slippery Slippery and the 10,000 Degree
  Press are greyed when they cannot be used, instead of a message. New icons, fruit icon and gestures.</li>
<li><strong>Kibi Kibi.</strong> The dango is pinched from the cheek into the empty main hand. Servants show a small sign over their
  head. NPC users tame the beasts around them. <strong>Every lent creature</strong> (Kibi, Muchi, Kote, Nemu, Jake, Memo) now waits
  while its master is away. New icons, fruit icon and dango.</li>
<li><strong>Kuri Kuri.</strong> The cream's burn counts as the user's hit and grows with the user's size, so Ball, Grab, Wave and Monster
  hit harder. Lighter Cream Monster, and its tentacles go back in under Cream Shell. Cream on the first-person arm.</li>
<li><strong>Waves.</strong> Cream Wave, Net Surfing, Doro Nami and Great Wave no longer go twice too fast for a big body.</li>
</ul>
<h2>Other changes</h2>
<ul>
<li><strong>Fixed a crash</strong> when right-clicking an infused beast in singleplayer.</li>
<li><strong>NPCs.</strong> The alpaca captain now lands Woolly Kick. NPCs no longer hold back Atsu's Net Tire and Steam Iron, Kibi's
  throw and Kuri's Cream Monster, Flood and Shell.</li>
<li><strong>Icons.</strong> The Bisu Bisu's ten icons and ten of the base mod's SMILE techniques redrawn. Rarara Ranbo and the Hito Hito
  and Tama Tama infused beasts get their own icons. The Shari Shari fruit has a steel stem.</li>
</ul>
<h2>For servers and modpacks</h2>
<ul>
<li>Removed the particles <code>inomissing:ring_particle</code> and <code>inomissing:glint_particle</code>: the same drawings are now AkumaLib's
  <code>akumalib:ring</code> and <code>akumalib:glint</code>. Worlds are not affected.</li>
<li>Merged abilities keep their old ids as aliases, so saves keep working: <code>gon_tempesta</code> and <code>gon_inferno</code> (now
  <code>gon_bomba</code>), <code>tamaceratops</code> (now <code>horn_charge</code>), <code>gunyo_giant_golem</code> (now <code>gunyo_golems</code>).</li>
</ul>
</div>

## 8.0.0 { #v8-0-0 }

<small>Released 2026-11-14 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9619316)</small>

<div class="changelog-body" markdown="0">
<p><strong>Eight new fruits, the SMILEs, and Zoan weapons.</strong> The Toshi Toshi, Nomi Nomi, Woshu Woshu, Mato Mato, Iro Iro and
Jake Jake no Mi come in, with the Ushi Ushi no Mi, Model: Alpaca and the Inu Inu no Mi, Model: Bake-danuki. The Nomi
Nomi makes SMILEs, and a failed SMILE now gives a body of its own with two techniques. The Nomi Nomi can also make a
weapon or a tool eat a Zoan fruit, and whoever holds it calls out the Zoan's beast. The Bisu Bisu and the Kumo Kumo get
new models and more strength. Missing now runs beside the addon Infusion no Mi.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.7.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Update AkumaLib to 6.7.0 on the server and on every client.</strong> Its network protocol changed, so both sides need the
same version.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h2>New fruits</h2>
<ul>
<li><strong>Toshi Toshi no Mi</strong> (Jewelry Bonney), Paramecia, golden box. She changes the age of people and things, and takes on
  futures of herself paid by her conviction. The fruit is not complete yet, and more abilities are coming in a later
  update.</li>
<li><strong>Nomi Nomi no Mi</strong> (Dr. Vegapunk), Paramecia, golden box. A brain that grows with what it learns. It studies the
  living, samples Zoan users, makes SMILEs and makes weapons eat Zoan fruits. The fruit is not finished yet, and more
  is coming in a later update, such as Punk Records, grafts and clones.</li>
<li><strong>Inu Inu no Mi, Model: Bake-danuki</strong> (Pato, <em>Unlimited World Red</em>), Mythical Zoan, golden box. Magic leaves that turn
  into objects, clones, disguises and darkness.</li>
<li><strong>Jake Jake no Mi</strong> (Kelly Funk), Paramecia, iron box. The user becomes a jacket worn by a creature or an ally.</li>
<li><strong>Woshu Woshu no Mi</strong> (Tsuru), Paramecia, wooden box. She washes and wrings enemies like laundry and hangs them out to
  dry.</li>
<li><strong>Mato Mato no Mi</strong> (Vander Decken IX), Paramecia, wooden box. What he throws flies to the target he marked.</li>
<li><strong>Iro Iro no Mi</strong> (Psycho P, <em>Heart of Gold</em>), Paramecia, wooden box. Paint that hides, copies faces and turns enemies
  on each other.</li>
<li><strong>Ushi Ushi no Mi, Model: Alpaca</strong>, Zoan, wooden box. An alpaca that spits, kicks behind and rams.</li>
<li>Every new fruit has its models, poses in third and first person, particles and icons, and NPCs can draw and use it.</li>
</ul>
<h2>Toshi Toshi no Mi</h2>
<ul>
<li><strong>Conviction</strong> fills as she fights, from 60 at the start. It pays for her futures. Out of a fight it drifts back
  toward 30.</li>
<li><strong>Distortion Future</strong> makes her the muscle future (a broad body with thick arms, punch +12, 30 % less damage taken) or,
  on ALT, Kyojin Mitaina Mirai, a giant four times a man's size. Crouching, the press ages the enemy she touches, or gives
  a child she made its age back.</li>
<li><strong>Toshi Tsuki</strong> turns the enemy in front into a child, for good on a creature and for 90 s on a player or a boss.</li>
<li><strong>Oil Shock</strong> rusts an enemy's metal weapon and armour (half their durability), or crumbles the metal blocks she aims
  at.</li>
<li><strong>NDE</strong> is a harmless shot that shows the target its bones. A creature freezes and flees, a player is shaken for a
  few seconds.</li>
<li><strong>Child Self</strong> makes her a child, faster and jumping higher, but frailer. Marines who do not already hunt her ignore
  her until she strikes.</li>
<li><strong>Awakening.</strong> The awakened fruit opens Nika Mitaina Mirai (Bonney in white, with a longer reach and a higher jump),
  Tokudai!! "Nika no Punch" (a Gear 3 punch of 39 on a 10-block line) and Atashi Ga Ichiban Jiyuna Mirai (30 s of all
  her strength, then 30 s worn out).</li>
<li><strong>Everything she changed comes back</strong> when she dies, logs out or loses the fruit. Children grow up again and aged
  bodies get their years back.</li>
</ul>
<h2>Nomi Nomi no Mi</h2>
<ul>
<li><strong>Knowledge</strong> is a gauge from 0 to 300 that never falls. It rises as he samples Zoans, pricks animals, analyses and
  makes SMILEs. His bald head grows at each stage.</li>
<li><strong>Analysis</strong> shows a target's health, armour, fruit and weaknesses, and tells whether a SMILE in hand worked.</li>
<li><strong>Perfect Memory</strong> gives 25 % more experience and Doriki from fights.</li>
<li><strong>Syringe</strong> takes the Lineage Factor of a Zoan user while he is in his hybrid or full form. A player only where you may
  fight him, or an ally.</li>
<li><strong>SMILE Making</strong> (from 100 knowledge) turns a sample and an apple into a SMILE. The odds follow the Zoan copied, 50 %
  for a wooden-box Zoan, 35 % for an iron-box one, 15 % for a golden-box one.</li>
<li><strong>Infusion</strong> (from 300 knowledge) makes a weapon or a tool eat the Zoan fruit held in the other hand. See below.</li>
<li>Operators can set the gauge with <code>/missing nomi knowledge</code>.</li>
</ul>
<h2>Zoan weapons</h2>
<ul>
<li><strong>Any weapon or tool can eat a Zoan fruit</strong> through the Nomi Nomi's Infusion, as Funkfreed did. The fruit counts as in
  use while the item exists, and it is freed if the item is destroyed.</li>
<li><strong>Infused Beast.</strong> Whoever holds the item can turn it into the Zoan's whole animal, which follows him and fights at his
  side, then call it back into his hand. Each infused item in your bag has its own entry in the bar, with the icon of its
  Zoan's full form.</li>
<li><strong>Every Zoan works</strong>, those of Mine Mine no Mi and of Missing alike. The Hito Hito gives a man who fights bare-handed,
  dressed as a pirate or a Marine grunt. The Daibutsu gives its golden giant. The Seiryu gives its dragon, which its
  owner rides on the head and flies.</li>
<li><strong>Riding.</strong> The owner rides a beast whose Zoan can be ridden (the elephant, the bison, the horse, the Pegasus...). A
  flying beast flies where he looks.</li>
<li><strong>A bonus per Zoan</strong> while the item is in the main hand (damage, reach, speed, armour, mining speed, self-repair and
  more), stronger for a rarer fruit.</li>
<li>One beast out at a time, a shared 1 minute wait once it is back. A beast killed gives its item back, resting 5
  minutes. A renamed item gives its name to the beast.</li>
<li><strong>One Fruit per World</strong> holds. A copied infused item does nothing, an item left unseen too long is emptied, and an item
  eaten by an anvil or a repair gives its fruit back.</li>
<li>Operators can infuse or clear an item with <code>/missing nomi infuse</code>.</li>
</ul>
<h2>SMILEs</h2>
<ul>
<li><strong>Failed SMILE forms.</strong> A failed SMILE now gives a body of its own and two techniques, after the SMILEs of the work
  where there are some.</li>
<li>Mine Mine no Mi's Zoans, the Bison, Giraffe (Hamlet), Elephant (Babanuki), Mammoth, Rhinoceros, Turtle (Usunoro), Mole,
    Leopard, Axolotl, Allosaurus, Brachiosaurus, Pteranodon, Phoenix and Daibutsu.</li>
<li>Missing's Zoans, the Wolf, Tanuki, Dachshund, Jackal, Dalmatian, Falcon, Albatross, Eagle, Tama Tama, Saber Tiger,
    Cheetah, Alpaca, Uma Uma (two forms), Triceratops (two forms), Pachycephalosaurus, Spinosaurus and Rosamygale.</li>
<li>Missing's snakes and insects, the King Cobra (a cobra coiled through the body), Anaconda (a long snake tail in place
    of the legs), Kabutomushi (a horn and a second pair of arms) and Suzumebachi (a second pair of arms and small wings).</li>
<li>Missing's mythical Zoans, the Yamata no Orochi (eight snakes for hair), Onyudo (a giant monk's hood), Vampire (bat
    wings in place of the legs), Pegasus (a small wing on each ankle), Kyubi no Kitsune (nine fox tails), Okuchi no
    Makami (a frosted wolf head for a hand), Bake-danuki (an inked tail and a leaf on the forehead) and Seiryu (a dragon
    arm, horns and whiskers, or a dragon belt, one of the three at random).</li>
<li>Every Zoan of Missing now has its failed form.</li>
<li><strong>A failed form gives its Zoan's hybrid stats</strong>, and the user is stuck in it for good. Its <strong>SMILE Body</strong> passive shows
  those stats in the ability list.</li>
<li><strong>A successful SMILE</strong> gives the whole Zoan in other colours. The Seiryu's dragon, the King Cobra and the Anaconda now
  change colour too.</li>
<li><strong>The Kibi Kibi's dango tames SMILE users</strong>, never real Zoans. A creature or an NPC that ate a SMILE serves the user. A
  SMILE player is held 5 s, then takes no dango for 10 s. A real Zoan player is no longer held at all.</li>
</ul>
<h2>Inu Inu no Mi, Model: Bake-danuki</h2>
<ul>
<li><strong>Two forms.</strong> The tanuki-man with the brush tail, and Pato's small tanuki that holds items in its paws.</li>
<li><strong>Konoha Henge</strong> turns a leaf into a tool, a weapon, a shield, arrows or a block for 60 s. The leaf object cannot be
  kept, stored or copied.</li>
<li><strong>Bunshin no Ha</strong> makes a loyal clone of someone you saw, at half their strength, with two of their techniques.</li>
<li><strong>Utsushi no Ha</strong> borrows the last technique you saw or took, for one use.</li>
<li><strong>Bake no Ha</strong> gives you the look of a creature or a player you saw, for 60 s.</li>
<li><strong>Yami no Ha</strong> spreads a zone of pitch dark. <strong>Kusuri no Ha</strong> heals you or the ally you look at.</li>
<li><strong>Henge</strong> turns you into an umbrella that floats down and turns shots aside, or (ALT) a giant brush that paints one
  stroke of 20.</li>
<li><strong>Hyakki Yako</strong>, the finisher, a storm of leaves that strikes 30 around you and calls clones of the last bodies you
  saw.</li>
</ul>
<h2>Jake Jake no Mi</h2>
<ul>
<li><strong>Possession</strong> makes you the jacket of a creature or an NPC nearby, which serves you for 15 s. Never a player. A boss
  struggles and throws you off.</li>
<li><strong>Ninin-baori</strong> makes you the jacket of an ally for 30 s, who hits harder and moves faster, more with your Doriki. A
  player ally crouches to agree, and crouches again to take you off.</li>
<li><strong>Rarara Ranbo</strong> throws six punches with the wearer's arms.</li>
<li>Press the technique again to get off. While worn, only Rarara Ranbo strikes.</li>
</ul>
<h2>Woshu Woshu no Mi</h2>
<ul>
<li><strong>Sentaku</strong> scrubs the enemy in front, who becomes laundry for 8 s (no blows, no techniques, half speed).</li>
<li><strong>Tenpiboshi</strong> hangs a body out on a clothesline, or (ALT, Long Line) up to three. A body taller than about 2.6 blocks
  cannot be hung.</li>
<li><strong>Zokin Shibori</strong> wrings a body for 6 (10 on laundry) and makes it drop what it holds.</li>
<li><strong>Senshin</strong> washes the heart of a body that is laundry or hung out. A creature stops fighting you for 5 minutes.</li>
<li>Armament Haki halves the times, and so does being a boss.</li>
</ul>
<h2>Mato Mato no Mi</h2>
<ul>
<li><strong>Mato Tsuke</strong> marks a creature or a player with each hand, two marks at once. A player stays marked 10 minutes.</li>
<li><strong>Mato Nage</strong> makes arrows, tridents, snowballs, items and shots fly to the mark for 20 s. A thrown weapon hits for
  twice its attack, enchantments counted.</li>
<li><strong>Nikudan</strong> flings a creature you touch at the mark.</li>
<li><strong>Tobi Nori</strong> breaks a block off the ground and rides it to the mark.</li>
<li><strong>Hakobune</strong>, the ultimate, raises a mass of ground that goes through walls, follows the mark and bursts on it, 20 to
  every body on its way.</li>
<li>The marks go with the fruit.</li>
</ul>
<h2>Iro Iro no Mi</h2>
<ul>
<li><strong>Camouflapaint</strong> paints you, your crew and your beasts the colours of what is behind you, for up to 20 s. Press it
  again to wash it off, and the wait is only for the time used.</li>
<li><strong>Copy Paint</strong> paints your face as someone you saw. It fools only from afar.</li>
<li><strong>Migawari Nuri</strong> paints a crude double of you that monsters go for.</li>
<li><strong>Hade Iro</strong> makes the body you look at glow pink through walls, for you and your allies. On ALT, <strong>Uragiri Iro</strong>
  paints a creature in another side's colours and the creatures around turn on it.</li>
<li>Observation Haki sees through every paint. None of the techniques deals damage.</li>
</ul>
<h2>Ushi Ushi no Mi, Model: Alpaca</h2>
<ul>
<li><strong>Two forms</strong>, the alpaca-man and the whole alpaca.</li>
<li><strong>Alpaca Spit</strong> 5 (cooldown 8 s) covers a player's screen in green. On ALT, <strong>Sticky Spit</strong> slows the body hit and
  leaves a sticky puddle.</li>
<li><strong>Woolly Kick</strong> kicks behind you for 14. <strong>Neck Ram</strong> charges head down for 10 and knocks the enemy down.</li>
<li><strong>Guard Stomp</strong> comes down on the forefeet for 12 around you. On ALT, <strong>Pronk</strong> leaps high from the ground and strikes
  10 where you land.</li>
<li><strong>Spit Volley</strong> spits five globs of 5. <strong>Thick Wool</strong> takes a quarter off close blows and falls, but fire hurts more.</li>
</ul>
<h2>Bisu Bisu no Mi</h2>
<ul>
<li><strong>New models.</strong> The soldier and the armour redrawn after the anime, the biscuit wall, the pile and the rations
  repainted.</li>
<li><strong>Stronger soldiers</strong>, 80 health and 10 damage (were 50 and 8), and they take the base mod's Command orders. The armour
  holds 120 (was 80).</li>
<li><strong>Honey Pretzel</strong> (new) thrusts with the held sword for 16 and a shock wave. On ALT, <strong>Crash Pretzel</strong> strikes 22 and
  explodes without breaking blocks.</li>
</ul>
<h2>Kumo Kumo no Mi, Model: Rosamygale Grauvogeli</h2>
<ul>
<li><strong>New models</strong>, and both forms are stronger (armour 16, more health).</li>
<li><strong>Venom Bite</strong> 22 (was 18). <strong>Venom Legs</strong> (new) strikes with the six arms in a fan, 22 and poison.</li>
<li><strong>Wall Walker</strong> holds on under ceilings, and crouching lets go.</li>
<li><strong>Oshizumaria is Marianette's second press</strong>, and <strong>Web Trap is Hard Gum's default</strong>. Two slots fewer. Hard Gum spares
  your player allies.</li>
</ul>
<h2>Other changes</h2>
<ul>
<li><strong>Old age is shared</strong> by the Juku Juku, the Toshi Toshi and the Vampire's Draining Bite. An aged body also loses a
  quarter of its health (given back with its years), jumps lower and wears its metal gear faster. It leans forward. Its
  own Armament Haki halves the time.</li>
<li><strong>Cast bars.</strong> Sea Urchin Stinger, Merge, Punc Bala, Army Bandera and Rocket Dash show a cast bar for their wind-up,
  which can be interrupted like any cast.</li>
<li><strong>Pets lent by another fruit</strong> (Kibi Kibi, Kote, Memo, Muchi, Nemu, Peto) go back to their owner, still tamed, instead
  of turning wild.</li>
<li><strong>Big bodies.</strong> Soru Soru's homies, the sun's fireball and Fude Fude's Kazenbo hit as hard as their master is big.
  Peeping Mind and Karasu Renkon keep a target a big body took from afar. Pamu Pamu's blasts, the Pegasus's blows,
  Jukai's wave and Overfed's heat no longer grow twice for a big body.</li>
<li><strong>NPCs.</strong> A captain with the Soru Soru now uses the Sun and Soul Sword. NPCs use the alpaca's new techniques.</li>
<li><strong>Texts</strong> of the new techniques rewritten in plain words.</li>
</ul>
<h2>Infusion no Mi</h2>
<ul>
<li><strong>Missing runs beside Infusion no Mi</strong> (by XxNblitz). With it installed, its infusion applies and the Nomi Nomi's
  Infusion steps aside with a message (a server option keeps both). Each mod leaves the other's weapons alone, and
  weapons already infused by Missing keep their beast.</li>
</ul>
</div>

## 7.2.0 { #v7-2-0 }

<small>Released 2026-11-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9546443)</small>

<div class="changelog-body" markdown="0">
<p><strong>Ten old fruits made new, and the Seiryu redrawn.</strong> Gutsu, Hoya, Mori, Ame, Toro, Pasa, Susu, Juku, Kyubu and the
Spinosaurus get new models, poses in third and first person, particles and icons, with fairer numbers, new techniques
and ALT modes. The Uo Uo Seiryu gets a new hybrid, an indigo dragon and a new Kaen Daiko fire. In first person, your arm
now wears your race's or your form's skin during every gesture.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.6.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h2>New models</h2>
<ul>
<li><strong>New models, poses, first-person gestures, particles and icons</strong> for Gutsu, Hoya, Mori, Ame, Toro, Pasa, Susu, Juku,
  Kyubu and Ryu Ryu Model: Spinosaurus. The fruits keep their icons, except the Gutsu Gutsu and the Spinosaurus, redrawn.</li>
<li><strong>Gutsu Gutsu</strong>: the furnace glows on the belly as it fills, and steam comes from the shoulders. Molten Sphere has its
  own ball, born between the hands. Metal Casing's jet arcs from the mouth.</li>
<li><strong>Hoya Hoya</strong>: the genie redrawn. Smoke comes apart part by part, Maji Karu has its own swing, Genie Grab pins with
  the left hand, Genie Shield sweeps with its haft. The master rubs his belly while the genie is out.</li>
<li><strong>Mori Mori</strong>: Edayari is a fan of five branches, one per finger. Kinniku Mori Mori plants the arms in the ground and
  the golem rises.</li>
<li><strong>Ame Ame</strong>: a new syrup arm and hand, spikes laid back during Spiked Charge, spikes rising out of the hardened pool,
  syrup round a held body. Slingshot tips forward in flight.</li>
<li><strong>Toro Toro</strong>: Pressure Jet's stream from the hand, a new pool and blast, frost on the skin while Frozen Stiff, and a
  jar in place of the pool while she is shut in it.</li>
<li><strong>Pasa Pasa</strong>: the body comes apart into sheets (Paper Swarm, Sefer Briah), the pages in hand before they leave, the
  paint on the skin while the pages are smudged.</li>
<li><strong>Susu Susu</strong>: a new crow and obelisk. Karasusu's crows leave the shoulders, and Karasu Hiko's body comes apart into
  the murder and forms again.</li>
<li><strong>Juku Juku</strong>: a swirl at the bottom of Sinkhole's pit and on Decaying Touch's face, an aged body with white hair and a
  bowed head, rot stains on gear.</li>
<li><strong>Kyubu Kyubu</strong>: a white wire on the cubes' edges, a real air cube that forms and bursts, a cubed body made from the
  victim's own skin, a Totem stack that topples. On Cube Ride you stand on the cube.</li>
<li><strong>Ryu Ryu, Model: Spinosaurus</strong>: the beast and the hybrid redrawn after the anime (sail, short muzzle, thick tail).
  The hybrid wears its helmet and chestplate and holds its item in the fist. New claw, bite, blood and dust particles.</li>
<li><strong>Techniques wait for their gesture</strong>, as in 7.0.0 and 7.1.0. A few now have a short cast with its bar: Kinniku Mori
  Mori, Syrup Pool, Great Wave, Flow, Paper Swarm and Gokuro.</li>
<li><strong>First person</strong>: during a gesture the arm is drawn in your race's or form's skin, as outside one, for every fruit.</li>
</ul>
<h2>Uo Uo no Mi, Model: Seiryu</h2>
<ul>
<li><strong>A new hybrid</strong>: you keep your face, hair and torso, with dragon pieces over them. Your chestplate is worn and fitted,
  and your held item sits in the scale fist.</li>
<li><strong>The dragon is indigo</strong>, horns and eyes repainted, and so are the technique icons. The fruit keeps its azure icon.</li>
<li><strong>Kaen Daiko's fire dragon is redrawn</strong>: the head is bigger and no longer shows the body through it, and both antlers
  are alike.</li>
</ul>
<h2>Gutsu Gutsu no Mi</h2>
<ul>
<li><strong>Molten Shot</strong> 14 (was 9), cooldown 3.5 s. Its ALT, <strong>Molten Sphere</strong> (new): a big slow ball, 26 within 3 blocks,
  4 ingots.</li>
<li><strong>Molten Stream</strong> 3 a burn (was 2), cooldown 12 s. While Overfed it is a torrent, 1.5 times as wide and as strong.</li>
<li><strong>Metal Casing</strong> burns 8 as it is poured. Its ALT, <strong>Heat Metal</strong> (new): the metal armour of the enemy in sight
  heats, 1 a piece each second for 5 s, and its steam blinds 2 s.</li>
<li><strong>Overfed</strong> heats round you, more with a fuller furnace: ice and snow melt and what burns catches fire.</li>
<li><strong>Arm the Crew</strong> hands each ally the weapon Forge is set to.</li>
<li>A giant's Molten Stream hits the man on the ground he aims at. Slots grey when the furnace runs short.</li>
</ul>
<h2>Hoya Hoya no Mi</h2>
<ul>
<li><strong>Genie Grab</strong> (new): the genie seizes the enemy it fights and pins it, 6 damage, 3 s (1 s on a player or a boss).</li>
<li><strong>Maji Karu is the ALT of Maji Giren</strong> now. Maji Giren 18 (was 16), sweeps a guarding target twice as far. Majin
  Saidan 24, cooldown 10 s, cuts soft blocks in its way. Maji Karu 28.</li>
<li><strong>Genie Shield sends back</strong> the shots that come at you from the front.</li>
<li>A giant's genie strikes as hard as he is big and chases as far as its leash. Genie Command refuses a target past the
  leash. All the texts rewritten, with the numbers you need.</li>
</ul>
<h2>Mori Mori no Mi</h2>
<ul>
<li><strong>Stronger</strong>: Jukon 24, Edayari 28, Senbon Kui 28, Jukai 32, Eda Shigure 8 thrusts of 5, Konwan 8.</li>
<li><strong>Edayari's fan</strong> of five branches strikes every enemy in it once.</li>
<li><strong>Wakagi grows back</strong> under a weak fire (under 20). A stronger fire still kills it for good.</li>
<li>Jukon's roots are as big as the bigger of you and the target. Kinniku Mori Mori is greyed off natural ground.</li>
</ul>
<h2>Ame Ame no Mi</h2>
<ul>
<li><strong>Spiked Charge is the ALT of Spike Burst</strong> now, each with its own cooldown. Spike Burst 20, Spiked Charge 18,
  Syrup Spear 18, Syrup Pool 14.</li>
<li><strong>Syrup Grab</strong> (new, ALT of Syrup Spear): the arm catches the first enemy on the line, 8 damage, and brings it back
  stuck against you for 3 s.</li>
<li><strong>Your fists hit +4</strong> on a body the syrup holds.</li>
<li><strong>Slingshot is a held charge</strong>: up to 2 s, about 10 blocks for a tap and 30 at full charge. You strike the first
  enemy you run into, 6 to 20 by the charge, and it stays stuck 1.5 s.</li>
</ul>
<h2>Toro Toro no Mi</h2>
<ul>
<li><strong>Pressure Jet is the ALT of Liquid Blast</strong> now. Liquid Blast 12, Great Wave 18, Geyser 16, Liquid Sphere 14, Pressure
  Jet 6 a blow.</li>
<li><strong>The jar</strong>: an empty bucket or glass bottle used on the pool shuts her in for 5 s, no technique. Nothing is spent.</li>
<li>A giant's Geyser, Liquid Blast and Great Wave push as hard as he is big. Slots grey outside the pool or while frozen.</li>
</ul>
<h2>Pasa Pasa no Mi</h2>
<ul>
<li><strong>Sefer Ha-Zohar is the ALT of Sefer Ha-Bahir</strong>, and each page explodes, half its damage to enemies within 2 blocks.
  <strong>Sefer Assiah is the ALT of Sefer Atziluth</strong>.</li>
<li><strong>Stronger</strong>: Paper Blades 36, Sefer Ha-Bahir 18, Paper Mummy 12.5, Paper Storm 4 a cut, Sefer Ha-Zohar 12 a page.</li>
<li><strong>Paper Swarm cuts</strong> every enemy it goes through, 4 once a second.</li>
<li><strong>The paint</strong>: a dye or an ink sac used on the paper user smudges his pages for 10 s, and the Sefer and Warding Page
  are refused.</li>
</ul>
<h2>Susu Susu no Mi</h2>
<ul>
<li><strong>Stronger, slower crows</strong>: Kokuro 14, Karasu Renkon 8 x 3, Hijona Kokuu 16, Obelisusu 20. Karasusu's crows peck
  every 2 s, and as hard as their user is big.</li>
<li><strong>Karasu Hiko pecks and disarms</strong>: 3 to each body the murder goes through, and it drops what it holds in its main hand.
  A crow carries the item a few blocks off. Players only where they may be fought.</li>
<li>Gokuro gathers with a cast bar.</li>
</ul>
<h2>Juku Juku no Mi</h2>
<ul>
<li><strong>Rot Gear is the ALT of Aging Touch</strong> now: one slot less.</li>
<li>A giant's Kare-San-Sui rubble hits twice as hard as a man's, and a giant can touch a body at his feet.</li>
<li>The tooltips give the numbers: the aged target's speed and damage, Rot Gear's wear, the rubble's damage.</li>
</ul>
<h2>Kyubu Kyubu no Mi</h2>
<ul>
<li><strong>Cube Wall is laid 4 ticks after the press</strong>: the cubes travel to their places first. Air Cubooster leaves the hand
  at tick 2.</li>
<li><strong>Cube Ride goes as fast as its rider is big.</strong></li>
<li>Cubooster and Cube Wall are greyed with no cube. Clearer tooltips.</li>
</ul>
<h2>Ryu Ryu no Mi, Model: Spinosaurus</h2>
<ul>
<li><strong>Rending Claw, Crushing Leap and Paddle Tail deal 22</strong> (were 18, 18, 16).</li>
<li>Crushing Leap leaps a little farther in the whole dinosaur, and is greyed in the air.</li>
<li>Frenzy's tooltip says what it does: more damage on enemies under half health.</li>
</ul>
<h2>Other fixes</h2>
<ul>
<li><strong>Pachycephalosaurus' Tail Sweep and Spinosaurus' Paddle Tail</strong> hit the whole ring round a big body, no longer only a
  man's ring. Kyubi's and Tanuki's tails spare armour stands and others' pets.</li>
<li><strong>Burns and hits on a lagging server</strong> come as often as on a server on time (Gutsu, Mori, Susu, Toro).</li>
</ul>
</div>

## 7.1.0 { #v7-1-0 }

<small>Released 2026-11-08 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9508836)</small>

<div class="changelog-body" markdown="0">
<p><strong>Six fruits made new and the Kote Kote no Mi rebuilt.</strong> Hobi, Ton, Ato, Nui and the two Mushi Mushi models
(Suzumebachi and Kabutomushi) get new models, gestures in third and first person, particles and icons, with fixes and
fairer numbers. The Kote Kote no Mi is reworked from top to bottom: bigger gauntlets, a rule of two hands, Tensei Hoshi
that sends the gauntlets back, and four new techniques. The tooltip of a technique with an ALT mode now has a page per
mode.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.5.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h2>New models</h2>
<ul>
<li><strong>New models, gestures and particles</strong> for Hobi, Ton, Ato, Nui, Kote, Mushi Mushi Model: Suzumebachi and Mushi Mushi
  Model: Kabutomushi, in third and first person.</li>
<li><strong>Hobi Hobi</strong>: the Headcracker Doll of the anime puts itself together after the cloud, bites with a snap of wood and
  comes apart into its toys, also when it is killed. Toys are ducks, puppets, rocking horses or robots, by the creature
  they were. The child is smaller, and sparks at her right hand show Omocha is ready.</li>
<li><strong>Ton Ton</strong>: a ring of earth, a crack or a crater, dust and chips where the weight falls. Heavy Body cracks the ground
  as it comes on and leaves footprints. Senton Press lands on its target and lays it on its back for its 3 s pin.</li>
<li><strong>Ato Ato</strong>: a body turned into art is drawn flat, bent and cut into ink-ringed panes, and goes back in a puff of
  smoke. Dying Art's mural rises out of the ground behind its victim. Heaven's Do Art paints its giant and raises a
  dome, clearer from inside.</li>
<li><strong>Nui Nui</strong>: a new needle in the hand, and the white stitches of the anime round every body sewn.</li>
<li><strong>Suzumebachi and Kabutomushi</strong>: the hybrids and the whole insects of the anime, and <strong>they fly lying down</strong>, armour
  included. The Kabutomushi hybrid wears its helmet over its egg-shaped head.</li>
<li><strong>Kote Kote</strong>: bigger gauntlets (x1.35), a ring of lightning on Gauntlet Hammer, Grande's strikes and A Jien Te's
  rams, and the base mod's lightning in the gauntlets' colours. Your own gauntlets, bolts and flash no longer fill your
  view in first person.</li>
<li><strong>Techniques wait for their gesture</strong>, as in 7.0.0: Hobi, Ton, Ato, Nui, Suzumebachi and Kote strike a few ticks
  after the press, when the hand gets there.</li>
<li><strong>New icons</strong>: the techniques of Hobi, Ton, Ato, Nui, Suzumebachi, Kabutomushi and Kote, the two Mushi forms, and the
  fruits Ton, Ato and Kote.</li>
</ul>
<h2>Kote Kote no Mi</h2>
<ul>
<li><strong>The two hands</strong>: each technique takes one gauntlet or two and is greyed on your bar while they are busy. Never more
  than two gauntlets out.</li>
<li><strong>Tensei Hoshi</strong> sends the gauntlets back: a Gauntlet Punch or a block of Gauntlet Grab that strikes its target
  comes back off the far pane and strikes it again from behind, the same blow (a punch does about 32 in all).</li>
<li><strong>Gauntlet Hammer</strong> (new): both gauntlets clasped hang over the spot in sight, then fall after a short charge: 30
  within 3 blocks, enemies thrown up and out.</li>
<li><strong>Gauntlet Rush</strong> (mode of Gauntlet Punch): six blows of 5 in 1.2 s, each sent back by Tensei Hoshi. Both hands.</li>
<li><strong>Gauntlet Boulder</strong> (mode of Gauntlet Grab): tear a 3 x 3 x 2 mass of ground, hold it over your head, throw it for
  32 within 3 blocks. The hole closes 20 s later. Both hands.</li>
<li><strong>Lightning Catch</strong> (mode of Lightning Barrier): for 3 s an open gauntlet catches the first enemy shot near you,
  holds it a moment in the fist and throws it back at its sender, x1.5 damage. One hand.</li>
<li><strong>Grande</strong> strikes: each second a giant gauntlet hits the nearest enemy in or close to the dome for 12. Cooldown 24 s
  instead of 30.</li>
<li><strong>A Jien Te rams</strong>: an enemy the steered boat or minecart runs into takes 10 and is thrown, once a second at most.</li>
<li><strong>Gauntlet Lift has three charges</strong>, in the air too, all back when you land. A giant is thrown as high as his size.</li>
<li><strong>Stronger blows</strong>: Gauntlet Punch 16 (was 14), cooldown 5 s. Gauntlet Grab's throw 16 (was 12) and it no longer
  falls short far away. Gauntlet Vise 24 (was 18), cooldown 14 s.</li>
</ul>
<h2>Hobi Hobi no Mi</h2>
<ul>
<li><strong>Little Black Bears and Zettai Meirei reach farther for a big user</strong>: 6 and 24 blocks for a man, about 10 and 42 at
  a giant's size.</li>
<li><strong>Little Black Bears' bears are under contract</strong> as soon as they fall.</li>
<li><strong>Toys keep their own size</strong>: a toy freed from the Headcracker Doll no longer comes back at its maker's size.</li>
<li><strong>A refused Omocha touch</strong> (a boss, a protected area, someone's pet, a toy) costs nothing: no cooldown.</li>
<li><strong>Greyed on your bar</strong>: Atamawari Ningyo without 8 toys under contract nearby, Zettai Meirei without one.</li>
<li>Taming a toy no longer gives the vanilla "Best Friends Forever" advancement.</li>
</ul>
<h2>Ton Ton no Mi</h2>
<ul>
<li><strong>Float and Heavy Body end each other</strong>: turning one on turns the other off.</li>
<li><strong>A giant's Manton Tackle hits</strong> what stands in its path, no longer only the line from its eyes.</li>
<li><strong>Float rises faster for a big body</strong>, so a giant reaches its height in the same time as a man. Heavy Body's crush
  reaches round a big body too.</li>
<li><strong>Greyed on your bar</strong>: Vise on the ground, Hyakuton Stomp and Senton Knuckle in the air.</li>
</ul>
<h2>Ato Ato no Mi</h2>
<ul>
<li><strong>A body turned into art cannot use its weapons</strong>: no sword, axe, blunt, spear, gun or bow technique while it holds
  one. Fruit, Haki and race techniques still work.</li>
<li><strong>Panorama Art</strong>: its tooltip gives its true reach, about 9 blocks, and its paint cloud fills its cone for a big body.</li>
<li><strong>Heaven's Do Art</strong>'s dome is as wide as its user is tall.</li>
</ul>
<h2>Nui Nui no Mi</h2>
<ul>
<li><strong>Nuitsuke</strong> brings a body caught in the air within 4 blocks of the ground down and sews it to the ground, unhurt.
  Higher, or over water, it is held where it is.</li>
<li><strong>Ude Nui</strong> no longer adds a held sword's damage.</li>
<li><strong>Haute Couture: Patchwork</strong> gathers as far round its target as its user reaches, and its short wait is now a charge.</li>
<li><strong>Threads</strong> are as thick as their user is big.</li>
</ul>
<h2>Mushi Mushi no Mi, Model: Kabutomushi</h2>
<ul>
<li><strong>Beetle Upper</strong>: 16 a body (was 10). Its rush grows with you (19 blocks for a man, 38 at a giant's size), hits all
  in its way, and starts after a short charge.</li>
<li><strong>A giant's blows</strong>: Four Arm Rush hits at its feet, and Horn Toss throws a body behind it, both with a giant's reach.</li>
<li><strong>Horn Toss</strong> throws at the end of a short charge, then lowers its horn.</li>
<li><strong>The wing cases open only in flight</strong>, no longer on every jump.</li>
<li><strong>Greyed on your bar</strong>: Beetle Ram in the air, Horn Dive on the ground (the Triceratops' Magnumceratops too), the five
  striking techniques while the shell is shut.</li>
</ul>
<h2>Mushi Mushi no Mi, Model: Suzumebachi</h2>
<ul>
<li><strong>Stronger forms</strong>: hybrid punch 6, armour 5, toughness 2, +20 % health (was 4 / 3 / 1 / +10 %); whole hornet
  punch 5, armour 3, toughness 1, +10 % health (was 3 / 2 / 0 / +5 %).</li>
<li><strong>Pink Hornets needs either form.</strong></li>
<li><strong>Needle Dash at a big size</strong> hits what her body goes through: 28 at a giant's size, where it hit nothing.</li>
<li><strong>Stinger, Numbing Sting and Mandible Bite</strong> reach like melee blows for a big body. Stinger and Numbing Sting stab at
  the end of a short charge, same cooldown.</li>
<li><strong>The wings spread only in flight</strong>, no longer on every jump. Venom Spray's cloud fills its cone for a big body.</li>
</ul>
<h2>Tooltips</h2>
<ul>
<li><strong>A technique with an ALT mode</strong> shows one tooltip page per mode, opened on the mode in use, with each mode's own
  text and numbers, as the base mod does for Gomu Gomu no Pistol. The ALT key turns the page. Thirty-seven techniques
  have them, Kote's three among them.</li>
</ul>
</div>

## 7.0.0 { #v7-0-0 }

<small>Released 2026-11-06 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9480842)</small>

<div class="changelog-body" markdown="0">
<p><strong>Four new fruits and the old ones made new.</strong> The Inu Inu no Mi, Model: Okuchi no Makami, the Neko Neko no Mi,
Model: Cheetah, the Nemu Nemu no Mi and the Shari Shari no Mi join the addon. Seventeen older fruits get new models,
gestures in third and first person and their own particles, and many of them new techniques or fairer numbers. Uta's
dream is now the stadium of the film Red.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47.4.2</strong> or newer, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.4.0</strong> or newer.
Client and server. Curios is optional, 5.2.0 or newer. On an older Forge the server crashes as soon as a chest is opened.</p>
<p>AkumaLib 6.4.0 has a new network protocol: <strong>update the server and every player at the same time.</strong></p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h2>Inu Inu no Mi, Model: Okuchi no Makami (golden box, Zoan)</h2>
<ul>
<li><strong>Okuchi Heavy Point</strong>, the white hybrid, and <strong>Okuchi Walk Point</strong>, the wolf god, 3 blocks high, +30 health.</li>
<li><strong>Namuji Hyoga</strong>: after a 1 s charge, a wave of ice runs about 20 blocks dead straight and stops on the first body: 24
  (30 from the wolf), frozen 3 s. Cooldown 30 s.</li>
<li><strong>Kagamiyama</strong>: a coat of ice takes 30 of the harm others deal you, then breaks for 8 and slowness within 4 blocks.
  While it holds, your other techniques hit x1.25 and freeze x1.5. 20 s, cooldown 50 s.</li>
<li><strong>Himorogiri</strong> (hybrid): leap up to 8 blocks, spin, strike down for 26 in 3 blocks, frozen 2 s. Your weapon counts.</li>
<li><strong>Frost Weapon</strong> (+5 a blow and slowness 2 s, 45 s) or its mode <strong>Mahoroba</strong> (a charged strike for 22, frozen 3 s),
  the only ice out of a form. Weapon or bare hand, same numbers.</li>
<li><strong>Ice Wall</strong>: packed ice 5 wide and 4 high for 12 s.</li>
<li><strong>Freezes</strong>: a body is not frozen again until 3 s after it thawed. An Oni keeps its horns on the wolf god.</li>
</ul>
<h2>Neko Neko no Mi, Model: Cheetah (iron box, Zoan)</h2>
<ul>
<li><strong>Cheetah Heavy Point</strong> (+60 % speed) and <strong>Cheetah Walk Point</strong> (+150 %): the fastest and frailest cat, no health added.</li>
<li><strong>Sanbai-soku Rocket Dash</strong>: a 4 s run at +120 % speed, every creature met hit once for 10 and thrown aside. Press
  again to stop. Cooldown 15 s.</li>
<li><strong>Kagitsuke</strong>: smell the creature you look at, through walls, up to 48 blocks. It glows 30 s and you alone see its trail.</li>
<li><strong>Hayatobi</strong>: leap on the creature in sight (10 blocks) for 14, or 21 on the run.</li>
<li><strong>Tsumekake</strong>: hook the legs for 12. It falls (1.5 s still), then is slowed 3 s.</li>
<li><strong>Zebra Rush</strong>: six zigzag passes through the enemies in sight within 12 blocks, 5 each, your view kept on the enemy.
  It never goes through a wall nor ends in water. A held sword adds nothing to the claws.</li>
</ul>
<h2>Nemu Nemu no Mi (wooden box, Paramecia)</h2>
<ul>
<li><strong>Komoriuta</strong>: a lullaby puts enemies within 6 blocks to sleep, 8 s (players 4 s, bosses half). A blow wakes them.</li>
<li><strong>Yume Kui</strong>: take a memory from a sleeper within 4 blocks: you +10 % damage and +5 % resistance, it -10 % damage,
  60 s, 5 at most. Each blow you take gives one back. Cooldown 3 s.</li>
<li><strong>Saimin</strong>: a sleeper within 12 blocks becomes your puppet: a creature fights for you 15 s, a player wakes slowed 50 %
  for 6 s. Never a boss.</li>
<li><strong>Omokage</strong>: violet smoke of 5 blocks for 6 s, with three images of the past that monsters attack.</li>
<li><strong>Yume no Sekai</strong>: a 12-block wave puts all to sleep 6 s and takes a memory from each enemy, 4 at most. You swell,
  fall slowly and take no fall damage. Press again to end it early, for a shorter cooldown.</li>
<li><strong>Memories go back</strong> to their owners if you lose the fruit.</li>
</ul>
<h2>Shari Shari no Mi (wooden box, Paramecia)</h2>
<ul>
<li><strong>Wheel Arms</strong> (20 s): each bare-hand punch grinds 2 more times for 2, 1 against iron armour or better.</li>
<li><strong>Wheel Feet</strong> (15 s): +60 % speed, higher steps, a kick while gliding does +4.</li>
<li><strong>Wheel Roll</strong>: a hoop that rolls 14 blocks in 1 s where you look, through every enemy (10 each). Only a wall stops it.</li>
<li><strong>Spinning Top</strong> (held up to 3 s): 3 every 0.5 s within 2.5 blocks, and shots go back to their shooter.</li>
<li><strong>Great Wheel</strong>: a 4-block wheel rolls 24 blocks out and back, 14 to each enemy each way. Breaks nothing.</li>
</ul>
<h2>New models</h2>
<ul>
<li><strong>New models, gestures and particles</strong> for Uta, Buku, Wapu, Bisu, Gasha, Moa, Choki, Buki, Giro, Bata, Ami, Kama,
  Ishi, Numa, Inu Inu Model: Wolf, Tori Tori Model: Falcon and the Soru homies (sabre, sword, suns, clouds, Misery).</li>
<li><strong>Techniques wait for their gesture</strong>: the blow, the shot or the form comes when the hand, foot or blade gets there,
  a few ticks after the press, in third and first person.</li>
<li><strong>New icons</strong>: the fruits Bata, Buki, Ishi, Numa, Ami and Kama, and the techniques of Ishi, Falcon, Choki, Giro, Wapu,
  Buku and Uta.</li>
<li><strong>The thrown Soul Sword</strong> is drawn with the item's model, so a resource pack changes it too.</li>
</ul>
<h2>Uta Uta no Mi</h2>
<ul>
<li><strong>Uta World</strong> is the stadium of the film Red, with the Animal Band, two dancers and 28 fans. They are only decor:
  shots and blows go through.</li>
<li><strong>Creatures that hear the song</strong> come into the dream as your puppets (the 16 nearest) and fight the dreamers. They
  come back where they stood. One beaten in the dream loses 60 % of its health. Bosses and others' creatures sleep.</li>
<li><strong>The stage grows</strong> with its biggest dreamer, up to 4 times, and Tot Musica with it.</li>
<li><strong>Toy</strong> (mode of Staff): the enemy you look at is a stuffed toy for 4 s. A blow undoes it.</li>
<li><strong>Parade Float</strong>: a flying float you steer for 20 s, up to 3 allies on board. Press again to land everyone safely.</li>
<li><strong>Dream Healing</strong>: 30 % of full health to an ally or yourself. Cooldown 20 s.</li>
<li><strong>A longer dream</strong>: a full voice now lasts 5 minutes of dream (it was 1 minute), 2 min 30 with Tot Musica. The voice
  still refills in 100 s. The Voice tooltip and the book say it.</li>
</ul>
<h2>Buku Buku no Mi</h2>
<ul>
<li><strong>Bookmark</strong> (mode of Imprison): shut yourself in your own book for up to 4 s, untouchable. Cooldown 20 s.</li>
<li><strong>A burnt book</strong> lets its prisoner out on fire for 3 s. <strong>"Hon" no Sekai</strong>'s book is as big as its target.</li>
</ul>
<h2>Wapu Wapu no Mi</h2>
<ul>
<li><strong>Warp</strong> just past its range lands near its end, no longer halfway.</li>
<li><strong>Warp Other</strong> takes the nearest enemy in front (3 blocks) and sends it where you look, never over lava.</li>
<li><strong>Scatter</strong> sends every foe farther away. <strong>Reflex Warp</strong> has no distance limit.</li>
</ul>
<h2>Mochi Mochi no Mi</h2>
<ul>
<li><strong>Mochi Wall</strong> is 7 wide and 4 high. <strong>Tori Mochi</strong> throws much farther, about 20 blocks.</li>
<li><strong>Extra Arms is a passive</strong>: arms follow your close blows, once a second on one enemy, hard with Armament Haki.</li>
<li><strong>Awakening</strong>: Chikara, Kashiwa, Kuzu Mochi and Mochi Ginchaku swell their own donut, no Muso Donuts needed.</li>
<li><strong>Kuri Mochi</strong> swells its own donut: aimed, or on its mode a <strong>Sentry</strong> that shoots the nearest enemy, 24 spikes in 6 s.</li>
</ul>
<h2>Ishi Ishi no Mi</h2>
<ul>
<li><strong>Ishi Ude</strong> (new): a stone arm strikes a line of 8 blocks for 12. Cooldown 10 s, 6 stone.</li>
<li><strong>Stone Giant</strong> rises out of the stones around you. Its step and reach follow its body, its fists hit +20 / 27.7 /
  31.5 / 34, and its hands stay stone in first person.</li>
<li><strong>Charlestone</strong>: more spikes on a wider ring, cooldown 15 s instead of 25. <strong>Bitestone</strong> bites 3 blocks out.</li>
</ul>
<h2>Kama Kama no Mi</h2>
<ul>
<li><strong>The nails alone</strong>: a held sword no longer adds to the cuts.</li>
<li><strong>Renzan and Tsuji Giri are greyed</strong> on your bar until Kama Tsume is on, as they need the nails out.</li>
<li><strong>Midareuchi</strong>: every blade lands, 3 each (30 with the whirlwind), and no longer throws the target out.</li>
<li><strong>Kamaitachi</strong> cuts through 3 blocks of rock, <strong>Tsumujikaze</strong> 4. Never obsidian.</li>
<li><strong>Hits no longer lost</strong> between players: the whirlwind and Tsumujikaze strike 11 ticks apart.</li>
</ul>
<h2>Ami Ami no Mi</h2>
<ul>
<li><strong>x1.5 damage</strong>: sticky net 3, barbed 6.5, fire 6, boiling water 9, iron cage 12.</li>
<li><strong>Mucho-Mucho Zenshin Taimo</strong> (mode of No Shock Taimo): in the net body, fall on an enemy within 8 blocks and hold it 3 s.</li>
<li><strong>Armament Haki</strong> goes through the net body. In the net body you wear your own skin cut into meshes.</li>
</ul>
<h2>Numa Numa no Mi</h2>
<ul>
<li><strong>Gatling Gun</strong>: every mud ball lands, 1.5 each (24 a burst), without throwing the target away.</li>
<li><strong>Hikizuri Komi</strong> hides an ally unharmed. Crouch to come out. <strong>Doro Nami</strong> deals 14 instead of 20.</li>
<li><strong>Numa Sensui</strong>: you sink into the mud and see only mud, never through rock, and never come up in water.</li>
<li><strong>Numa no Te</strong> never stops a boss. Water no longer flows into the swamp.</li>
</ul>
<h2>Bata Bata no Mi</h2>
<ul>
<li><strong>The butter sticks</strong>: friend and foe in it cannot jump. Slippery Sheet is now <strong>Sticky Sheet</strong>.</li>
<li><strong>Butter Cuffs and Butter Wrap</strong> throw a ball (12 blocks) that takes the first enemy it meets and can be dodged.</li>
</ul>
<h2>Bisu Bisu no Mi</h2>
<ul>
<li><strong>A giant can wear the Biscuit Armour</strong>, and its toughness follows your health (80 for a man).</li>
<li><strong>Soldiers</strong> of a big user rise beside him. One formed again costs a hunger point.</li>
<li><strong>Hard Biscuit</strong> aims past your own soldiers. <strong>Crush Biscuit</strong> is refused in water and rain.</li>
</ul>
<h2>Inu Inu no Mi, Model: Wolf</h2>
<ul>
<li><strong>Rankyaku</strong>: <strong>Koro</strong> skips a blade over the ground (12), its mode <strong>Lupus Fall</strong> fires 4 wolves of air (4 x 5).</li>
<li><strong>Tekkai Kenpo</strong> (new, hybrid): <strong>Don Poro</strong> punches for 10 and winds 2 s, its mode <strong>Matenro</strong> kicks the target up.</li>
<li><strong>Rokaru Area Network</strong> (new, hybrid): a Soru rush (10 blocks), then 8 claw slashes, 12 in all.</li>
<li><strong>Jusshigan</strong> is one thrust of 9. <strong>Gekko Jusshigan</strong> needs Shigan and Geppo: rise, then plunge.</li>
<li><strong>A held sword</strong> no longer adds to claws and fangs. <strong>Kyukaku</strong> smells farther for a big body.</li>
</ul>
<h2>Tori Tori no Mi, Model: Falcon</h2>
<ul>
<li><strong>A held sword</strong> no longer adds to Kagizume, Tobizume and Hane Tsubute.</li>
<li><strong>Tobizume</strong> dives faster. <strong>Hayabusa no Me</strong> sees farther for a big body.</li>
</ul>
<h2>Buki Buki no Mi</h2>
<ul>
<li><strong>Espada Girl</strong> has seven weapons, picked on the mode key: blades, sickles, axe, cleaver, sai, cannon, musket.</li>
<li><strong>A giant's guns hit</strong>. Flying Disk Girl and Sickle Girl no longer add the held sword.</li>
</ul>
<h2>Other fruits</h2>
<ul>
<li><strong>Choki Choki no Mi</strong>: <strong>Kamikiri picks locks</strong>, an empty hand opens iron doors and trapdoors. Keep Out loses no slab
  for a big user.</li>
<li><strong>Gasha Gasha no Mi</strong>: Cañón Armado fires bullets and arrows once a second, shells every 2 s.</li>
<li><strong>Moa Moa no Mi</strong>: <strong>Hyakubai Ho</strong>, Hyakubai Gan on a cannon's ball, 39 and a burst of 15. Gekitsui swings a big body
  over you.</li>
<li><strong>Giro Giro no Mi</strong>: only a player's or a pirate's, marine's or bandit's stronger mind shocks Peeping Mind.</li>
<li><strong>Soru Soru no Mi</strong>: a name tag names your homie, and the next homie of that kind keeps it, after death too.
  <strong>Soul Pocus</strong> takes a soul within 9 blocks, not 6.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Techniques no longer miss on a slow server</strong>: Narikiba, Choyaku, Kyoken, Tobikakari, Kaeshi Kiba, Hoegoe, Miburui,
  O Rankyaku, O Kanabashi, Ultimate Faust, Daija Shime, Kamiyose, Ishi Ude, Mochi Tsuki, Omokage, Yume no Sekai, Seiryu
  Storm, Biscuit Hei, Biscuit Armour, Biscuit Wall, Juice Drain and Soru: Inazuma.</li>
<li><strong>Weapons count</strong>: the Soul Sword and Gutsu's Forged Blade as swords, the Forged Maul and Clay Morning Star as blunt
  weapons, the Forged Spear and Ink Spear as spears, for the base mod's techniques.</li>
<li><strong>Mekujira</strong> of a big NPC no longer misses.</li>
<li><strong>Fuku Fuku no Mi</strong>: dragging in the wardrobe turns the pictures round.</li>
</ul>
</div>

## 6.1.0 { #v6-1-0 }

<small>Released 2026-11-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9405201)</small>

<div class="changelog-body" markdown="0">
<p><strong>Big against small.</strong> Five techniques now treat a body twice your size, or twice smaller, the way the story does: Nui
sews a giant all over, Muchi brings it to its knees, Moa hits it harder, Poke swallows a small one whole and Onyudo pins
it flat. Onyudo reaches further and recharges sooner, an Oni keeps the horns in every Zoan form, the Seiryu looks
right in a real game, and six Gasha poses play in full. A player of a man's size keeps the same numbers.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.3.0</strong> or newer. Client and
server. Curios is optional, 5.2.0 or newer.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it
the server kicks their users.</p>
<hr />
<h3>Big against small</h3>
<p>A body counts as twice your size (or twice smaller) by its height: a player or a creature, forms included.</p>
<ul>
<li><strong>Nuitsuke</strong> (Nui Nui no Mi): on a body twice your size it holds 10 s instead of 6, with rings of thread round the
  whole body tied to the ground. Its plain blows and body techniques do not land while it is sewn. Still harmless, and
  Hodoki undoes it at once.</li>
<li><strong>Kneel!</strong> (Muchi Muchi no Mi): a body twice your size really kneels, hands on the ground, its head at your height.
  It cannot walk, for 8 s on a player and 12 s on a creature, and the cooldown is longer on such a target.</li>
<li><strong>Gekitsui</strong> (Moa Moa no Mi): on a body twice your size it comes down harder, 39 damage instead of 26, with a wider
  blast and a ring of earth and dust.</li>
<li><strong>Swallowing Pocket</strong> (Poke Poke no Mi): a body twice smaller than you that stands in the open pocket is drawn in and
  carried. It comes out unhurt after 5 s or at a second press, and always comes back out: if you die, leave, change
  world or the server stops. A swallowed player sees black and can do nothing, and nothing can hurt them.</li>
<li><strong>Giant's Stomp</strong> (Hito Hito no Mi, Model: Onyudo): a body twice smaller is pinned flat on its face for 2.5 s instead
  of 1. In the giant form that is anyone of a man's size.</li>
</ul>
<h3>Oni horns on the Zoans</h3>
<ul>
<li><strong>An Oni of Race Race no Mi keeps the horns</strong> in every Zoan form that has a head, in the shape and colour of your
  own: wolf, jackal, dalmatian, dachshund, tanuki, kyubi, falcon, eagle, albatross, vampire bat, pegasus, horse,
  beetle, triceratops, pachycephalosaurus, spinosaurus, saber tiger, rosamygale, Orochi (on each of its eight heads),
  Onyudo, Suzumebachi, King Cobra, Anaconda and Seiryu. They follow the head when it turns and bites.</li>
<li><strong>King Cobra and Anaconda</strong>: the body no longer flickers.</li>
</ul>
<h3>Hito Hito no Mi, Model: Onyudo</h3>
<ul>
<li><strong>Further and sooner.</strong> Earth Splitter, Long Thrust, Great Sweep, Giant's Stomp and Dread Gaze reach about half as far
  again and recharge sooner. Their damage does not change. NPC users of the fruit use the new reach too.</li>
</ul>
<h3>Uo Uo no Mi, Model: Seiryu</h3>
<ul>
<li><strong>The hybrid's arms</strong> stay on its broad chest in a real game. They used to stand apart from a narrow torso.</li>
<li><strong>The claws</strong> of the left paws no longer turn inward and cross.</li>
<li><strong>The top of the dragon's body</strong> no longer flickers.</li>
</ul>
<h3>Gasha Gasha no Mi</h3>
<ul>
<li><strong>Six poses play in full</strong>: Blindado, Canon Armado, Desmontar, Soldado, Torreta and Det Sterkeste Strike stopped at
  their first frame.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Fude Fude no Mi</strong>: a rider smaller than a man sits right on the ink dragon and the ink crane, instead of a
  little above them.</li>
<li><strong>Magnumceratops</strong> stops short of its target by your size, as Horn Dive already did.</li>
<li><strong>Imprison</strong> refuses a creature from another mod that it cannot hold, instead of throwing you out of the server.</li>
<li><strong>Giro Giro no Mi</strong>: Viola's sight still shows the vanished, but no longer undoes a hiding of another mod or of this
  one's own forms (Kyubu, Gocha, Zan Giri Mochi's roll).</li>
<li><strong>Shiro's castle and Mira's mirrors</strong>: one damaged entry in the save no longer empties the whole list.</li>
<li><strong>Warp</strong>: an NPC right next to its target no longer warps away backwards.</li>
<li><strong>Nui and Poke</strong> in singleplayer no longer risk a rare error when you strike a blow.</li>
<li><strong>Curios</strong> older than 5.2.0 now gets the game's dependency screen.</li>
</ul>
</div>

## 6.0.1 { #v6-0-1 }

<small>Released 2026-10-30 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9376687)</small>

<div class="changelog-body" markdown="0">
<p><strong>The Fude Fude no Mi draws with a brush, and its drawings come to life.</strong> Its dragon and its snakes now have long bodies, every drawing is painted in more detail and rises off a picture in ink on the ground. The Mochi Mochi no Mi is fixed in first person, the rings of its awakening stay with you, and the Uma, Jackal and snake hybrids no longer flicker or colour your clothes. A player of a man's size keeps the numbers he had.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.1.0</strong> or newer. Client and server. Curios is optional.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover, and without it the server kicks their users.</p>
<hr />
<h3>Fude Fude no Mi</h3>
<ul>
<li><strong>You need a brush to draw.</strong> Hold the game's brush in either hand. The off hand is the good one: it leaves your main hand free for the ink weapon, which asks you to change hands when the brush is in the main hand. Without a brush the ability refuses, with a message. Dissolving a creature or putting the weapon away needs no brush. NPCs draw as before. A server can turn this off with <code>fudeFudeNeedsBrush</code> in <code>inomissing-server.toml</code>, and each tooltip says how your server is set.</li>
<li><strong>Nobori Ryu runs on a long body.</strong> The ink dragon's ten segments follow its head down the path it took. Up a wall the body hangs down it, then comes over the top by itself. Each segment can be struck: a blow on one is a blow on the dragon.</li>
<li><strong>The ink snakes slither to their prey</strong> and wind up round it on long bodies. They squeeze the coils in, then their heads turn to the face and lunge. Their damage has not changed.</li>
<li><strong>Ideyo</strong>: each drawing is first traced as a picture in ink on the ground, from the head down, then rises off it while the picture fades. It used to be a dark smear.</li>
<li><strong>More detail in the ink</strong>: scales on the dragon and the snakes, feathers on the crane, smoke and embers on the Kazenbo, washes on the cloud, strokes on the double. The ink weapon and the dango are redrawn in ink.</li>
</ul>
<h3>Mochi Mochi no Mi</h3>
<ul>
<li><strong>Mochi Hadan</strong>: the Gatling turns in first person too.</li>
<li><strong>Mochi Tsuki</strong>: in first person you now see the twisted arm and your weapon stretch out towards the crosshair.</li>
<li><strong>Zan Giri Mochi</strong>: the roll goes its whole 8 blocks even on a slow connection, so it reaches the enemy before the sweep. In first person your hand is hidden during the roll and the spiked arm is smaller, so you can see.</li>
<li><strong>Muso Donuts</strong>: the rings of the awakening go where you go and face where you look. They used to stay where they rose, turned every which way.</li>
</ul>
<h3>Hybrids</h3>
<ul>
<li><strong>King Cobra, Anaconda, Uma and Jackal</strong>: the skin no longer flickers.</li>
<li><strong>Uma and Jackal</strong>: only your skin takes the colour. Your clothes and hair keep theirs.</li>
<li>A fishman of Race Race no Mi in a King Cobra or Anaconda hybrid wears the snake's skin, then his own colour again when he leaves the form.</li>
</ul>
</div>

## 6.0.0 { #v6-0-0 }

<small>Released 2026-10-29 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9362909)</small>

<div class="changelog-body" markdown="0">
<p><strong>Every fruit follows your size, and seven new fruits.</strong> With AkumaLib 6.0.0 a player can be bigger or smaller than a man, and every ability of this addon now follows the size of its user: reach, areas, damage, walls, summons, holds and the bodies they make. A player of a man's size keeps the numbers he had. The Inu Inu no Mi, Model: Jackal, the Uma Uma no Mi, the Inu Inu no Mi, Model: Dalmatian, the Hebi Hebi no Mi, Model: King Cobra and Model: Anaconda, the Beri Beri no Mi and the Toge Toge no Mi join the addon. The Seiryu's dragon is half as big again and fire no longer hurts it.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 6.0.0</strong> or newer. Client and server. Curios is optional.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly or hover (now the Beri Beri Grape too), and without it the server kicks their users.</p>
<hr />
<h3>Size</h3>
<ul>
<li><strong>Your size counts.</strong> A bigger body reaches farther, strikes harder and covers more ground with every technique of the addon; a smaller one less. At a man's size nothing changes. At a giant's size (4 times a man) the areas and reaches are about twice a man's, and the melee techniques (bites, claws, punches, grabs, sweeps) reach by the giant's arm, about 2.5 times.</li>
<li><strong>Everything a technique makes is your size</strong>: walls (Muralla, Stand! and Jurin Heki grow with the body, 48 blocks wide at most), rings, pits, swamps, clouds, nets, books, mirrors, doors, cubes, balls and drawn creatures.</li>
<li><strong>Summons and followers stand round a big user, not inside him</strong>, and keep their distance by his size: Biscuit soldiers, Gasha soldier, Gunyo golems, Hobi toys and Nutcracker, Uta note soldiers, Pink Hornets, the Hoya genie and the Soru homies. A big master's genie comes out with its whole health.</li>
<li><strong>Holds take more than one body for a big user</strong>: Makitsuki, Shimetsuke, Tail Grab and Jaw Grab hold 2 bodies for a giant, 3 for a bigger one. Riki's Lift also takes the body beside a giant's sight.</li>
<li><strong>A giant hits what is before his feet.</strong> Techniques that aim at a block or a point (Pillar Sweep and more than thirty others), Suzumebachi's stings and the Pegasus's Feather Volley no longer stop in the air over it.</li>
<li><strong>Steps follow the body</strong>: Koro's Wheels, Atsu's Net Tire, Moa Soku, Castle Tank, the Toge stilts and urchin, Kakeashi and the snakes climb as high as the body is big.</li>
<li><strong>Forms that make a body of their own now give it a size</strong>, a man's too: the golems (Golden Tesoro, Stone Giant, Kinniku Mori Mori), Gasha's mecha and colossus, Big Father, Biscuit Armour, Gocha's merged giant, Fashion Punc and the Stinger Hedgehog. Inside them reach, damage and health grow with the form, cooldowns are a bit longer and you walk a bit slower. For example Gon Bomba in Golden Tesoro goes from 22 to about 35, and a man in the colossus has about 50 health. The colossus is smaller (11 blocks high for a man, 12.6 for a giant instead of 57.6), and the old "power" lines are gone from the tooltips.</li>
<li><strong>Techniques that grow you count as size too</strong>: Heaven's Do Art (x2), Overfed (x1.6), Red Collar (x1.25) and Juicy Giant (x1.5 to x3). The bigger body brings its reach, damage and health. Own Youth and the Hobi child shrink you, but a man keeps a man's numbers in them.</li>
<li><strong>Whole Zoans, Onyudo's giant and the Seiryu's dragon</strong> keep their technique numbers for a man. Their punch reaches by the body's size, their old flat reach bonus is gone.</li>
<li><strong>Mountain Throw</strong> tears out a mass as big as its thrower: 5 x 5 x 3 for a man, 7 x 7 x 4 at twice his size, 9 x 9 x 6 for a giant.</li>
<li><strong>The Haki techniques do not grow</strong> (Heavy Stick, Heavy Slam, Snake Dance), nor Anubisu no Shinpan, which takes a share of its target's health.</li>
<li><strong>NPCs</strong>: a big mob's techniques reach as far as its body is big.</li>
</ul>
<h3>New fruits</h3>
<ul>
<li><strong>Inu Inu no Mi, Model: Jackal</strong> (iron box, Zoan). <strong>Jackal Heavy Point</strong>, the hybrid, and <strong>Jackal Walk Point</strong>, a dark jackal, +65 % speed. <strong>Narikiba</strong>: the whole jackal takes your sword in its mouth and dashes about 14 blocks, cutting everything on its line for the sword's damage + 10; greyed without a sword. <strong>Choyaku</strong> bounds about 10 blocks up and 14 along, no fall damage. <strong>Hikagami Gari</strong> springs up to 7 blocks and bites the back of the legs: 4 damage and <strong>Hamstrung</strong> for 5 s (60 % slower, no jump). <strong>Anubisu no Shinpan</strong> weighs its target, then bites for 3, or 30 on a target at 20 % of its health or less. Passives: <strong>Sabaku Bashiri</strong> (+20 % speed in deserts and badlands, never slowed by soul sand) and <strong>Shiniku Gui</strong> (rotten flesh does not give Hunger, a kill gives back 3 health).</li>
<li><strong>Uma Uma no Mi</strong> (iron box, Zoan). The ground horse: <strong>Uma Heavy Point</strong> and <strong>Uma Walk Point</strong>, a bay horse one ally can ride with a click. <strong>Uma Kamitsuki</strong> bites for 20, or 30 on whoever struck your rider or a friend in the last 5 s. <strong>Kakeashi</strong> gallops at +60 % speed and climbs 1.5-block steps on a stamina gauge; its mode <strong>Fumitsubushi</strong> tramples every body under 2 blocks high for 10 and knocks it down.</li>
<li><strong>Inu Inu no Mi, Model: Dalmatian</strong> (wooden box, Zoan). A hybrid and a whole dalmatian. <strong>Kamikudaki</strong> (bite), <strong>Tobikakari</strong> (springs up to 8 blocks, 8 damage, pins 1.5 s), <strong>Hoegoe</strong> (a bark that pushes back 2 blocks and cuts what they charge or hold), <strong>Banken</strong> (takes half the blows on the ally you look at, enemies near deal 25 % less), <strong>Miburui</strong> (shakes off Slowness, wet and fire) and <strong>Kyoken</strong> (10 blows faster and faster, 18 in all). In the hybrid, four Six Powers bites unlock with the Rokushiki you know: <strong>Kiba Shigan</strong>, <strong>O Rankyaku</strong>, <strong>Tekkai: Kaeshi Kiba</strong> and <strong>Soru: Inazuma</strong>.</li>
<li><strong>Hebi Hebi no Mi, Model: King Cobra</strong> (iron box, Zoan). The half-snake stands on a king cobra tail, the whole cobra crawls low through holes and rears up for its techniques. <strong>Modoku</strong> spits venom (10, Poison II, <strong>Corroded</strong>: armour -20 %), a miss leaves a poison cloud. <strong>Heavy Stick</strong> thrusts the tail for 22 (pays the Haki gauge). <strong>Makitsuki</strong> holds an enemy 4 s. <strong>Ikaku</strong> frightens small creatures away and weakens the others. <strong>Hebigami-Tsuki: Salamander</strong> raises two flame cobras that bite 3 times each.</li>
<li><strong>Hebi Hebi no Mi, Model: Anaconda</strong> (iron box, Zoan). The half-snake and a whole anaconda about 12 blocks long. <strong>Heavy Slam</strong> (pays the Haki gauge, lands on a Logia), <strong>Snake Dance</strong> (slips blows and shots for 4 s, needs Observation Haki), <strong>Shimetsuke</strong> (an 8 s hold, only a blow of 8 or more frees the prey), <strong>Kamiyose</strong> (bite and pull) and its mode <strong>Marunomi</strong> (the whole anaconda swallows small creatures, heals, and gives back their loot and XP), and <strong>Daija Shime</strong>, a narrowing ring that crushes for 30. None works in water.</li>
<li><strong>Beri Beri no Mi</strong> (wooden box, Paramecia). Your body is made of balls, and every attack throws some of them: an attack is greyed until its balls are back, no arms means no blows and no item, no legs means you float at half speed. <strong>Grape</strong> splits you into a bunch for up to 20 s: it dodges every blow, rises up to 5 blocks while you hold jump, and its mode scatters you (slower, shots go through, no blows of yours). <strong>Swarm</strong> (6 balls, 18 in all), <strong>Cannonball</strong> (10 a throw, one charge per arm), <strong>Bounce</strong> (5 balls that bounce 4 times) and <strong>Berry Rain</strong> (you rise as balls, untouchable, and 12 cannonballs fall within 6 blocks, 30 at the centre, no block broken).</li>
<li><strong>Toge Toge no Mi</strong> (wooden box, Paramecia). <strong>Stinger Finger</strong> slashes the 3 nearest enemies twice and digs into a wall; its mode <strong>Double Stinger</strong> stabs 5 times. <strong>Stinger Hedgehog</strong> rolls you into an urchin (+60 % speed, 6 on contact, 12 falling on a body). <strong>Sewing Stinger</strong>: spiked soles, or stilts in its mode. <strong>Stinger Step</strong> makes spikes burst out of the ground round your foot, in the ground's colour. <strong>Sea Urchin Stinger</strong> charges 12 blocks head first through stone. <strong>Toge Toge Doping</strong> (+5 punch, +20 % speed for 30 s) and <strong>Stinger Flail</strong>, a 180° sweep under Doping. <strong>Toge Grip</strong> hangs from ceilings and climbs walls. Wool, carpets and leather armour catch the spikes and stick you 2 s.</li>
</ul>
<h3>Changes</h3>
<ul>
<li><strong>Uo Uo no Mi, Model: Seiryu.</strong></li>
<li>The whole dragon is <strong>half as big again</strong>: 45 blocks long, and its reach, Bolo Breath (72 blocks), Tatsumaki, Kaifu, Dragon Storm, Kaen Daiko and the flame clouds grow with it. Damage is unchanged.</li>
<li>New passive <strong>Seiryu Scales</strong>: no fire hurts the dragon or the hybrid, and you are put out at once.</li>
<li>The hybrid's hands get three black claws and a clawed thumb, and Armament Haki now shows on its arm.</li>
<li><strong>The long bodies follow the head</strong>: the Seiryu, the King Cobra and the Anaconda turn their neck with the head, keep up at a sprint and sway in an S. The dragon is no longer seen as a long rigid bar, after a teleport either.</li>
<li><strong>Zan Giri Mochi</strong> starts with a spiked mochi donut charge (8 blocks, 6 on the first enemy met) before the giant arm sweep.</li>
<li><strong>Batto Batto no Mi, Model: Vampire</strong>: the hybrid is smaller, about 2.9 blocks tall.</li>
<li><strong>Bisu Bisu no Mi</strong>: the biscuit soldiers are a man's height and keep 4 blocks from you, so they no longer crowd you.</li>
<li><strong>NPCs</strong>: a mob that is not humanoid given one of our Zoans takes only the whole animal form.</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Maki Maki no Mi: Katon</strong> burns what you aim at.</li>
<li><strong>Uo Uo no Mi, Model: Seiryu: Tail Grab</strong> reaches what its tooltip says, 6 blocks in the hybrid and 18 as the dragon. It caught bodies farther than that.</li>
<li><strong>Atsu Atsu no Mi</strong>: in the 10,000 degrees form, your body no longer shows inside Net Tire's wheel.</li>
<li><strong>Fude Fude no Mi</strong>: drawn creatures can be called on a plain's grass and snow.</li>
</ul>
</div>

## 5.0.0 { #v5-0-0 }

<small>Released 2026-10-23 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9301383)</small>

<div class="changelog-body" markdown="0">
<p><strong>Seven new fruits, reworked kits and redrawn Zoans.</strong> Soru Soru, Shiro Shiro, Shibo Shibo, Susu Susu, Poke Poke, the Uo Uo no Mi, Model: Seiryu and the Inu Inu no Mi, Model: Dachshund join the addon. Mori, Hira, Fuwa, Gasha, Pamu, Choki and Guru get new techniques, modes and looks, and the techniques made with Armament Haki now pay the Haki gauge. Seventeen Zoans are redrawn with their ability icons, many fruits get a gesture for each technique, and NPCs hold their forms longer.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 5.2.0</strong> or newer. Client and server. Curios is optional.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly (now the Seiryu and the Soru thundercloud too), and without it the server kicks their users.</p>
<hr />
<h3>New fruits</h3>
<ul>
<li><strong>Soru Soru no Mi</strong> (golden box, Paramecia). Everyone has souls, 1 per 1,000 Doriki (10 at most). <strong>Soul Pocus</strong> takes a soul from a frightened enemy, below half your max health; the mode key turns it into <strong>Give Back a Soul</strong>. Stolen souls fill a reserve of 100, spent before your own. Each soul brings out a homie: the <strong>Thundercloud</strong> (ridden with a double jump or a right click), the <strong>Sun</strong> (your blows burn) and the <strong>Soul Sword</strong>. With all three out, <strong>Misery</strong> fuses them for one minute. <strong>Sacrifice</strong> burns souls for +2 attack and +10 % size each, <strong>Geburtstag</strong> makes another fruit's creation fight for you. NPCs with it ride their thundercloud.</li>
<li><strong>Shiro Shiro no Mi</strong> (golden box, Paramecia). You carry a castle: a whole fortress inside, with empty rooms you furnish yourself. <strong>Open the Doors</strong> lets in anyone who right-clicks you; the mode key turns it into <strong>Into the Castle</strong>, and your body waits outside until a blow brings you back. Shots and bodies that go into the castle's gate come out in front of you. Outside: <strong>Body Cannons</strong>, which take their balls from any chest put in the castle, <strong>Castle Tank</strong> (treads, crushes for 14) and <strong>Big Father</strong>, an 18-block fortress with 300 health of its own whose cannons fire by themselves. Big Father cannot jump, reaches 9.5 blocks and adds <strong>Portcullis</strong> (up to 6 enemies in a 25-block cone), <strong>Drawbridge</strong> and <strong>Big Volley</strong>. Its cooldown runs from 10 s to 2 minutes, by how much of the fortress is left.</li>
<li><strong>Shibo Shibo no Mi</strong> (iron box, Paramecia). <strong>Wring</strong> grabs an enemy and wrings it dry; the mode key turns it into <strong>Twisting Throw</strong> and <strong>Press</strong>. Wrung or dried enemies get <strong>Dried Out</strong>, less max health until water. Weapon hits fill a juice gauge (100). <strong>Self Wring</strong> wrings out harmful effects. <strong>Juice Drain</strong> dries every enemy within 10 blocks for 3 s. <strong>Juicy Giant</strong> spends the juice to grow from x1.5 to x3, and its cooldown follows the time spent as a giant (10 s to 1 minute).</li>
<li><strong>Susu Susu no Mi</strong> (golden box, Logia). A soot body and <strong>Susu Hiko</strong>, a Logia flight like the Moku's. <strong>Karasusu</strong> sets three soot crows to guard you. <strong>Karasu Hiko</strong>: you fly as a murder of crows for 6 s and nothing touches you, Haki included. <strong>Obelisusu</strong> dashes 12 blocks and raises obelisks under those you passed. Three swarm slots, each with two modes on the mode key: <strong>Karasu Renkon</strong> / <strong>Rakuro</strong>, <strong>Kokuro</strong> / <strong>Shokuro</strong> and <strong>Hijona Kokuu</strong> / <strong>Gokuro</strong>. Every swarm binds with Slowness IV for 3 s.</li>
<li><strong>Uo Uo no Mi, Model: Seiryu</strong> (golden box, Mythical Zoan). <strong>Seiryu Heavy Point</strong>, a dragon hybrid whose tail kicks you up on a double jump, with no fall damage. <strong>Seiryu Fly Point</strong>, a dragon about 30 blocks long that flies on flame clouds, with half again its max health and a 10-block reach. Its techniques: <strong>Bolo Breath</strong> (a fire beam, 48 blocks as the dragon, that breaks blocks), <strong>Kaifu</strong> (wind blades), a bite, claws and a grab that change with the form, <strong>Dragon Tail Sweep</strong> (in front of you), <strong>Tatsumaki</strong> / <strong>Tatsumaki Kaifu</strong>, <strong>Dragon Storm</strong> (Thunder Roar / Hail Storm), and <strong>Kaen Daiko</strong>, a fire dragon that burns those who strike it, whose second press lunges as <strong>Shoryu: Kaen Hakke</strong>. Water puts its fire out.</li>
<li><strong>Poke Poke no Mi</strong> (wooden box, Paramecia). <strong>Pockets</strong>: a 54-slot pocket, kept at death. Bows, crossbows, guns, the cannon and Gun Array take their ammunition from it once the inventory has none. <strong>Swallowing Pocket</strong>: your belly swells and its zip opens for 4 s to swallow what is shot at you from the front; arrows, tridents, bullets and cannon balls go into the pocket when there is room. You cannot move while it is open, only turn. <strong>Store</strong> puts your held item in the pocket, or (mode key) the items lying within 5 blocks. A zip shows on your belly, which you can hide in the client options.</li>
<li><strong>Inu Inu no Mi, Model: Dachshund</strong> (wooden box, Zoan). <strong>Dachshund Heavy Point</strong>, the hybrid, and <strong>Dachshund Walk Point</strong>, a dog that fits in a one-block hole, +50 % speed. <strong>Badger Hunt</strong> goes through soft ground to a target within 12 blocks and bursts out under it for 10, breaking no block. <strong>Big Bark</strong>: small creatures flee, the others are slowed. <strong>Won't Let Go</strong> hangs on the enemy for up to 6 s, 2 damage a second. <strong>Low Run</strong> flattens the dog under slabs for 8 s, +50 % speed.</li>
</ul>
<h3>Changes</h3>
<ul>
<li><strong>Mori Mori no Mi reworked.</strong></li>
<li>New: <strong>Senbon Kui</strong> (stakes all round, 22 within 4.5 blocks, bleeding), <strong>Konwan</strong> (two root arms for up to 30 s, each of your hits followed by one of theirs for 7 and bleeding) and <strong>Jurin Heki</strong> (a wall of trees with 150 health for up to 15 s; use it again to bring it down; fire burns it unless Bokarin is on).</li>
<li>On the mode key: <strong>Jukon</strong> / <strong>Jukai</strong> (a wave of roots 18 blocks out, 28) and <strong>Edayari</strong> / <strong>Eda Shigure</strong> (8 thrusts of 4).</li>
<li>Ryokuka's slot is now <strong>Hosaku</strong>: every plant within 6 blocks grows as with bone meal, twice. The greening walk is gone.</li>
<li>Stronger: Jukon 20 every 16 s (was 14 every 20 s), Kyusui 5 a second (was 4), Edayari 24 every 10 s (was 20 every 8 s), golem fists +14 / +30 (were +10 / +22) and golem armour +8 / +14 (was +6 / +12). Kinniku Mori Mori makes the new techniques bigger too.</li>
<li><strong>Hira Hira no Mi reworked.</strong> Vipera Glaive and Corrida Glaive are one ability, switched with the mode key; Corrida folds the sword into the bull mace. The Glaive is greyed without a sword, Steel Cape without a cape. New <strong>Arma Bandera</strong>: your next bare-hand hit deals 4 and softens the enemy for 8 s, armour and armed hits halved. Flag Body turns you into a waving ribbon as you float down, and Army Bandera raises a ring of ground out to 9 blocks.</li>
<li><strong>Fuwa Fuwa no Mi reworked.</strong></li>
<li><strong>Item Kaiten</strong> now holds Item Hassha: lift up to 6 blocks, then each press throws one where you look (8 damage, one every 0.75 s). The blocks stay up while you use your other techniques.</li>
<li><strong>Shishi Odoshi</strong> gets a mode: the <strong>Colossal Shishi Odoshi</strong>, a 16-block lion head that charges 40 blocks through everything, 50 damage, no block broken, 45 s cooldown. The three lions are redrawn.</li>
<li>Greyed when they cannot work: Ryuki in the air, Shishi Odoshi and Shishi Funjin too high above the ground, Fusen without a boat, Item Kaiten with nothing to lift.</li>
<li><strong>Fuyu</strong> flies with its own pose (still, forward, rising, falling). The fruit's icon is redrawn.</li>
<li><strong>Gasha Gasha no Mi reworked.</strong> Techniques are greyed when their parts or conditions are missing, and a Scrap Parts gauge shows what you carry. <strong>Soldado</strong> is a squad of one (60 health, 10 a blow, 90 s) that comes back 10 s after it breaks. Cañón Armado and Torreta take their ammunition from the Poke Poke pocket too. The ten ability icons are redrawn.</li>
<li><strong>Pamu Pamu no Mi: Punc Bala reworked.</strong> It now arms your next shot (arrow, bullet, cannonball, trident...), which flies swollen and bursts where it lands: 8 damage within 3 blocks, no block broken, 15 s cooldown. Fashion Punc swells up and lets its air out.</li>
<li><strong>Choki Choki no Mi.</strong> Every ability but Hasami is greyed until the scissors are out. The scissors are redrawn as two long curved blades.</li>
<li><strong>Guru Guru no Mi.</strong> The spinning parts are made of your own body: your hair for Puropera, your arms for Senpu and Toshaho, blades on your calves for Suketo. With Puropera you fly lying face forward, and an ally can ride on your back. Toshaho swings the held body round you at arm's length, and Matasaburo spins your arms.</li>
<li><strong>Kote Kote no Mi redrawn.</strong> The giant gauntlet, the Lightning Barrier and Grande's dome have new models: rounded gauntlets with glowing lines and a halo, a barrier of thin branching bolts, and a milky, cloudy dome crossed by lightning with a bright ring on the ground.</li>
<li><strong>Haki techniques pay the Haki gauge</strong> instead of needing Armament Haki on. They unlock with the Haki mastery and cost: Blindado, Kaku Mochi, Yaki Mochi and Mochi Hadan 20 a second, Naguri Mochi 60, Zan Giri Mochi 100, Det Sterkeste Strike 200, Ultimate Faust 400 (it now needs full-body hardening mastered). An empty gauge greys them until it fills back. They cost nothing while your own Armament Haki is on, and their hits reach a Logia.</li>
<li><strong>NPCs hold their forms.</strong> Once transformed, an NPC keeps its form for a minimum time: 40 s for the Seiryu dragon, Union Armado, Kinniku Mori Mori and the Stone Giant; 30 s for Golden Tesoro, Gattai and the Orochi and Onyudo giants; 20 s for the Zoan hybrids and the armours; 10 to 15 s for the short forms. Big Father and Juicy Giant last their whole NPC time.</li>
<li><strong>Seventeen Zoans redrawn</strong>, hybrid and whole form, more detailed and in the anime's colours: Kyubi no Kitsune, Pachycephalosaurus, Spinosaurus, Triceratops, Yamata no Orochi, Wolf, Rosamygale, Vampire, Pegasus (now a noble pegasus), Tanuki, Kabutomushi, Suzumebachi, Saber Tiger, Onyudo, Falcon, Eagle and Albatross. The hybrids keep your own torso, broadened, with their own arms and hands that hold your item. The Wolf and Saber Tiger hybrids are 1.5 times your size.</li>
<li><strong>Their ability icons are redrawn</strong> to match, for all seventeen.</li>
<li><strong>A gesture for each technique</strong> instead of the generic raised arms: Pamu, Fuwa, Hira, Choki, Mochi, Numa, Atsu, Riki, Noko, Goru, Kote and the Saber Tiger. On Pamu, Hira, Riki and Noko the effect comes at the gesture's strike, a few ticks after the press. Zan Giri Mochi now always sweeps from your right to your left.</li>
<li><strong>No more built-in capes</strong> on Biscuit Armour, the Biscuit soldiers, the Gunyo golems and the Uta note soldiers. The cape you wear is the only one, and it lies on the armour's back.</li>
<li><strong>Devil Fruit boxes</strong>: with Cart's addons or Blitz Utilities installed, the boxes no longer drop their copies of this addon's fruits (Blitz's Seiryu among them).</li>
</ul>
<h3>Fixes</h3>
<ul>
<li><strong>Choki Choki no Mi: Kirikabe</strong> could be used without the scissors. It now needs them, like the rest of the kit.</li>
<li><strong>Vampire</strong>: white bits no longer float off the wings, and the wings no longer go through the body.</li>
<li><strong>Falcon, Eagle and Albatross: the wings stay on the body in flight.</strong> While the wings beat, a gap opened between them and the body. They now stay joined, and the falcon's body is slimmer.</li>
<li><strong>NPC captains keep their Rokushiki after a reload</strong> (with AkumaLib 5.2.0).</li>
</ul>
</div>

## 4.2.0 { #v4-2-0 }

<small>Released 2026-10-20 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9268172)</small>

<div class="changelog-body" markdown="0">
<p><strong>Forms look right, and NPCs use more of their kit.</strong> Capes, coats and armour now fit the forms, or stay off where they would look wrong. Weapons sit right in every form: the whole animals carry them in the mouth, flat and at their real size, and the giants draw a bow or raise a shield. NPC captains in a form keep their own look, use their close-range blows and answer your arrows. Ame Ame and Toro Toro move to tier 3, four Logias get their return effect, and Ishi Ishi hits less hard. Several crashes are gone.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 5.1.0</strong> or newer. Client and server. Curios is optional.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly, and without it the server kicks their users.</p>
<hr />
<h2>Changes</h2>
<ul>
<li><strong>Ame Ame no Mi and Toro Toro no Mi are tier 3 now</strong>, in the golden box like every other Logia. Troops (grunts, brutes, snipers) never get a Logia anymore.</li>
<li><strong>Logia return effects for Mori, Numa, Pasa and Toro.</strong> With Mine Mine no Mi's server option for Logia return effects turned on, a bare fist that goes through the body now gets something back. Mori holds the attacker in place 1 s, Numa gives Slowness III for 2 s, Pasa cuts for 3 damage, Toro pushes the attacker back about a block. The option is off by default.</li>
<li><strong>Ishi Ishi no Mi hits less hard.</strong> Ishiusu now deals 14 damage (was 26), Bitestone 10 (was 15), Charlestone 9 (was 14) and Pulpostone 8 (was 12). An NPC captain with this fruit could kill a fresh player in one hit. Ishi Kobushi and the Stone Giant's power are unchanged.</li>
<li><strong>All the fruits of the addon are in Mine Mine no Mi's fruit item tags</strong> (devil fruit, Paramecia, Logia, Zoan). Data packs, other mods and JEI tag search see them now.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Fruit users among the NPCs draw their forms right.</strong> A captain in Stone Giant, Golden Armour, Golden Tesoro, Kinniku Mori Mori, Metal Coat, Netsuryo Up or Flat Hiding was drawn black, and in Fashion Punc, Heaven's Do Art, Gattai, Overfed, Own Youth or Red Collar it had a black or missing arm and leg. Each form now shows the NPC's own look in stone, gold, wood, metal and so on, like a player's. Players are not changed.</li>
<li><strong>Kote Kote no Mi: the left gauntlet glows like the right one.</strong> In the dark only the right hand had its glowing lines, the left one stayed plain.</li>
<li><strong>Hybrid forms keep their claws and fur on your arms and head.</strong> The Batto Vampire hybrid's claws floated in front of the chest during Draining Bite, and its mask stayed upright during Echolocation, while the arms and head moved. In the Tanuki, Kyubi and Onyudo hybrids the bite, Fox Fire and Great Sweep moved the claws or sleeves twice as far as the arm (Goru Goru's gauntlet too, in Gon Bomba and Gon Tempesta). Together with AkumaLib 5.1.0, the claws and sleeves of every hybrid, of this addon and of Mine Mine no Mi, also follow the arm on a punch and with an item in hand.</li>
<li><strong>No more crash when a fighter in a full form has arrows stuck in it.</strong> A Buki Buki captain hit by arrows crashed the game of every player nearby as it turned into Missile Girl, and a Zoan captain could do the same as it switched to its run form (Saber Tiger, Tanuki, Wolf, Kabutomushi...). Players in those forms could crash too. Fixed together with AkumaLib 5.1.0.</li>
<li><strong>Mira Mira no Mi: no more server crash when Mirro-World lets you out.</strong> When a Mira captain's area unloaded while you were in Mirro-World, the server could crash as you came back out. You now come out on the next moment, safely.</li>
<li><strong>NPC fruit users now use their close-range techniques.</strong> A captain with one of this addon's fruits often never used its close blows, even with you right in front of it. It now uses Kagizume (Falcon), Four Arm Rush (Kabutomushi), Mandible Bite (Suzumebachi), Senton Knuckle and Senton Press (Ton), Revolver Leg (Buki), Jaw Grab and Thrash (Orochi), Dai Setsudan and Kirisaki (Choki), Kama Kama no Renzan and Enbu (Kama) and Met Punc (Pamu). Ude Nui (Nui) and Dying Art (Ato) also no longer wait for the captain to happen to look straight at you.</li>
<li><strong>Hoya Hoya no Mi NPCs give their genie orders.</strong> A Hoya captain called its genie and then never ordered Great Genie, Maji Giren, Majin Saidan, Maji Karu or Genie Shield. It does now, while the genie is out. Its own fists still hit nothing while the genie is out, as for a player.</li>
<li><strong>Ami Ami no Mi NPCs throw all four nets.</strong> A captain only ever threw Mucho Neto Net. It now throws Mucho Neto Net, Mucho Cho Shi Mo, Mucho Kaji Mo and Millionet in turn.</li>
<li><strong>NPCs answer your arrows.</strong> Techniques used against shots (Toki Toki's Postpone, Kote Kote's Lightning Barrier, Nuke Nuke's Untouched, Pasa Pasa's Sefer Yetzirah, Gunyo Gunyo's Clay Wall, Muchi Muchi's Back!, Wapu Wapu's Scatter, Hane Arashi and Wing Gust) almost never came against a real bow. An NPC now uses them when an arrow flies at it.</li>
<li><strong>Capes, coats and armour fit the forms.</strong> A captain's cape or a Marine coat used to vanish on Biscuit Armour, Clay Armour and the Gasha mech, and sat human-sized inside the big torso of the hybrid forms. It now hangs behind the hybrid's own torso and wing roots and covers the armours' plates; a cape worn in a Curios slot does the same. Where it would look wrong it is left off: every full animal form (wolf, birds, insects, dinosaurs...), Toro's pool, Buki's missile and disk, Tama's yolk, Mori's sapling, Orochi's hybrid and the Rosamygale and Kyubi hybrids; the Spinosaurus hybrid folds its sail under a cape. On the Zoan hybrids, worn armour now takes the size of the hybrid's torso, arms and legs instead of floating inside them; a piece that would have to grow more than twice is left off (birds' wing-arms), and the Rosamygale hybrid keeps only its helmet.</li>
<li><strong>Weapons sit right in every form.</strong> In a whole form (Gocha's giant, the Stone Giant...) your arms now take the pose of what you do with your weapon: bow drawn, shield raised, gun or bazooka aimed, crossbow held, trident raised. In a hybrid or partial form, an NPC's weapon is in its own hand again (it used to float where yours was). The whole animals (Wolf, Tanuki, Kyubi, Saber Tiger, the birds, the bat, Pegasus, the dinosaurs, the insects, the spider, the Orochi) carry your main-hand item in the mouth: a weapon lies flat across it, gripped by the handle and at its real size (a spear or staff by the middle of its shaft; a gun or bazooka by its grip, pointing ahead), anything else small, like a fox; the rooster keeps it in its wing, and the off-hand item is no longer drawn on top of it. Forms with no real hands draw no weapon: Buki's spinning disk and missile, Toro's pool, Tama's yolk, Mori's sapling, Fude's flat drawing and the Gasha mech and colossus. An arm turned into a weapon (Ame's spear, Noko's drill, Mochi's arms, Mori's branch, Buki's Espada, revolver and gatling, Gasha's cannon and power arms, Goru's gauntlet, Choki's scissors, Kama Tsume) no longer holds your main-hand item; your other hand keeps its own. Fixed together with AkumaLib 5.1.0.</li>
</ul>
</div>

## 4.1.0 { #v4-1-0 }

<small>Released 2026-10-19 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9256142)</small>

<div class="changelog-body" markdown="0">
<p><strong>NPCs fight better with this addon's fruits.</strong> The Uta Uta no Mi and the Hobi Hobi no Mi now have their NPC version, so every fruit of the addon can be drawn by Mine Mine no Mi's captains, notorious NPCs and troops. NPCs use more techniques, Zoan NPCs switch form for their attacks, and each flying fruit has its own time in the air. Creatures now go for the Shima Shima's island face instead of following its user's spirit.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 5.0.0</strong> or newer. Client and server.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly, and without it the server kicks their users.</p>
<hr />
<h2>NPCs</h2>
<ul>
<li><strong>Uta Uta no Mi.</strong> An NPC singer takes the players who hear it into its Uta World stage, as a player singer does. The NPC sleeps where it sang, guarded by its puppets, and a double of it fights on the stage with Note Soldiers, Staff and Knight Form. The dream lasts as long as its voice. Beat the double and the NPC loses 60 % of its health. Players always come back to their body: when the double is beaten, when someone strikes the sleeping NPC, when it dies or leaves, or when its voice is spent.</li>
<li><strong>Hobi Hobi no Mi.</strong> An NPC with it is a child, smaller and weaker. Its touch makes a player or a creature a toy, and its Little Black Bears turn nearby animals into bears. A toy made by an NPC is free after 2 minutes at most, or as soon as the NPC dies, is knocked out, gets wet, leaves or loses the fruit.</li>
<li><strong>More techniques for NPCs.</strong></li>
<li><strong>Biscuit Hei</strong> (Bisu): 3 biscuit soldiers fight for the NPC and crumble when it dies.</li>
<li><strong>Pink Hornets</strong> (Suzumebachi): 4 hornets go for its target and leave when it dies.</li>
<li><strong>Hana Jet</strong> (Atsu): a steam jet at its target, and its head butt hits harder in the jet.</li>
<li><strong>Gauntlet Grab</strong> (Kote): rips a block from the ground and throws it. With NPC block breaking off, the ground stays whole and a crumbling copy flies.</li>
<li><strong>Numa Sensui</strong> (Numa), <strong>Thread Pull</strong> (Rosamygale) and <strong>Nui Tobi</strong> (Nui): to reach a target more than 6 blocks away.</li>
<li><strong>Paper Swarm</strong> and <strong>Paper Flight</strong> (Pasa): the NPC scatters into sheets for 30 s and casts its paper techniques from the air.</li>
<li><strong>Float</strong> and <strong>Vise</strong> (Ton): the NPC floats over its target and drops a Vise on it.</li>
<li><strong>Zoan NPCs switch form for their attacks.</strong> A Zoan NPC no longer stays in one form up close. After 5 s in a form it takes the other one when a technique of that form is ready, then comes back. Wolf, Saber Tiger, Tanuki, Triceratops, Kabutomushi, Eagle, Falcon and Pachycephalosaurus. So you now see their Shippu, Pounce, Scurry, Horn Charge, Beetle Ram, Carry Off, Tsukami Otoshi and Skull Smash.</li>
<li><strong>Each flight its own time in the air.</strong> The flying fruits (Falcon, Eagle, Albatross, Pegasus, Vampire, Kabutomushi, Suzumebachi and the Fuwa Fuwa) fly about 12 s, then rest 10 s on the ground. The others (Triceratops, Guru, Buku, Mori, Pasa and Ton) only hop up 3 s for an attack from the air, then fight 20 s on the ground. A Triceratops NPC no longer stays in the air far too long.</li>
<li><strong>Ato, Mane and Gasha NPCs use their kit better.</strong> An Ato NPC lays its Mosaic Art under its target. A Mane NPC touches faces even in a busy fight, so it really copies them. A Gasha NPC takes its Blindado armour first and calls its mech only while the armour cools down.</li>
</ul>
<h2>For addon makers</h2>
<ul>
<li>Another addon can now make any creature fight as one of this addon's Zoans in full form, with the real techniques. See the page <a href="../developers/">for addon developers</a>.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Shima Shima no Mi: creatures followed the invisible spirit.</strong> After a Merge, the creatures that were after you went on chasing your spirit. Now they go for the island's face, and the hostile monsters within 32 blocks that see the face come to it too. Their blows on the face pass half on to you, as before. With the face broken, they lose interest. Shima NPCs work the same way.</li>
<li><strong>Uta Uta no Mi: a player could stay stuck on the stage.</strong> A player who logged in at the very moment a dream took them was left on the stage with no dream.</li>
</ul>
</div>

## 4.0.0 (beta) { #v4-0-0 }

<small>Released 2026-10-18 · Beta · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9247445)</small>

<div class="changelog-body" markdown="0">
<p><strong>Wave 8: the Blackbeard Pirates, and two Marines.</strong> Nine new Devil Fruits: Shiku Shiku, Wapu Wapu, Riki Riki, Gabu Gabu, Muchi Muchi, Shima Shima, Gunyo Gunyo, Inu Inu no Mi, Model: Kyubi no Kitsune and Uma Uma no Mi, Model: Pegasus. Mine Mine no Mi's captains, notorious NPCs and troops can now eat this addon's fruits and fight with them, the flying Zoans in the air. Many older fruits get their own particles and redrawn icons, and bonuses now show as stats instead of potion effects.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 5.0.0</strong> or newer. Client and server.</p>
<p>⚠️ <strong>AkumaLib 5.0.0 is now the minimum.</strong> Update it before this version.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly (now the Pegasus too), and without it the server kicks their users.</p>
<hr />
<h2>Paramecia</h2>
<h3>Shiku Shiku no Mi</h3>
<p><em>Iron box · 5 abilities</em></p>
<p>Diseases that pass from the sick to everyone near them, but never back to you.</p>
<ul>
<li><strong>Fever</strong>: the enemy you look at moves slower and every blow it deals, techniques too, is 30 % weaker.</li>
<li><strong>Wasting</strong>: the sick one loses 1 health every 2 s and nothing heals it. A death by Wasting is yours, even when the disease passed on from another body: the loot, the bounty and the kill count go to you.</li>
<li><strong>Coughing Fit</strong>: now and then one of the sick one's ready abilities fails and has to wait 5 s.</li>
<li><strong>Feminization Disease</strong>: lasts 2 minutes and passes the furthest. A player is drawn with the other skin build, and anyone who catches it is dazed for 3 s.</li>
<li><strong>Epidemic</strong>: a cloud of the last disease you gave, laid where you look. Everyone in it catches the disease, but never you. It only reaches those in sight of its heart.</li>
<li><strong>Contagion</strong>: a sick body passes each disease to everyone close to it, friend or foe. The four diseases hold one another back for 6 s after a cast.</li>
<li><strong>Antibodies</strong>: a strong Haki breaks the diseases and cures the sick around. Each cured body is then immune for 30 s to the diseases it had, not to the others.</li>
</ul>
<h3>Wapu Wapu no Mi</h3>
<p><em>Iron box · 8 abilities</em></p>
<p>Warps for you, your allies, your foes and your shots.</p>
<ul>
<li><strong>Warp</strong>: you are in an instant where you look, up to 40 blocks, on the ground your sight meets or in the air at its end. Never through a wall, never into water or lava. A warp does not save you from a fall.</li>
<li><strong>Warp Other</strong>: touch the enemy in front of you and it is warped 24 blocks where you look. Bosses are too strong for it, and it never drops a body over the void.</li>
<li><strong>Group Warp</strong>: you warp with your own creatures around you. A player comes along only if they crouch.</li>
<li><strong>Catch</strong>: the ally you look at, up to 64 blocks, is warped to your side, and its fall is forgotten. A player must crouch to be caught.</li>
<li><strong>Warp Shot</strong>: for 10 s every projectile you fire comes out behind the enemy you look at, flying at its back.</li>
<li><strong>Reflex Warp</strong>: for 5 s you are on guard. The first blow or shot that hurts misses you and you come out behind the one who dealt it.</li>
<li><strong>Behind the Back</strong>: you warp behind the enemy you look at, up to 24 blocks, facing its back. Your first blow on it within 2 s deals 1.5 times the damage.</li>
<li><strong>Scatter</strong>: every enemy and flying projectile within 6 blocks is warped 4 to 8 blocks away, each its own way. Your pets and crouching allies stay.</li>
</ul>
<h3>Riki Riki no Mi</h3>
<p><em>Iron box · 9 abilities</em></p>
<p>An abnormal strength: you tear a mountain out of the ground and throw it. The ground you tear out always closes again.</p>
<ul>
<li><strong>Strength</strong> (passive): +4 punch damage, every blow throws further, and your bare hands break blocks twice as fast.</li>
<li><strong>Mountain Throw</strong>: a mass of ground is torn out in front of you and carried over your head. Use it again to throw it where you look. It bursts for 30 on what it hits. Natural ground only.</li>
<li><strong>Lift</strong>: the enemy in front of you is held over your head. Use it again to throw it, and it takes 12 when it slams into something. Shorter on players and bosses.</li>
<li><strong>Ground Slam</strong>: both fists on the ground. The enemies around take 14 and are thrown up and away.</li>
<li><strong>Charged Punch</strong>: drawn back up to 3 s, let go by a second press. From 8 to 40 damage, harder and further the longer it is drawn.</li>
<li><strong>Leap</strong>: hold the key up to 4 s and you crouch to gather strength. A tap is a short leap, a full charge goes about 60 blocks high. You take no fall damage, and where you land a shock deals 4 to 24 to the enemies around, with an explosion, more from higher. Cooldown 8 to 20 s.</li>
<li><strong>Pillar Sweep</strong>: tears out the tree trunk you look at, or a pillar of ground, and holds it as a club. Each further press sweeps a half circle in front for 14. 3 sweeps or 10 s, then it crumbles.</li>
<li><strong>Rock Volley</strong>: tears up the ground in front of you and hurls it as 7 chunks in a fan, 5 each.</li>
<li><strong>Clap</strong>: a shock in front of you. 6 damage, the enemies are thrown back and stunned 1.5 s.</li>
<li>Leap and Ground Slam work from the ground only. Mountain Throw, Lift and the club take your hands, so only one at a time.</li>
</ul>
<h3>Gabu Gabu no Mi</h3>
<p><em>Wooden box · 6 abilities</em></p>
<p>Your body makes the liquor, and your liquor makes everyone else drunk.</p>
<ul>
<li><strong>Suiken</strong> (passive): every bare-hand blow that lands makes the enemy a little drunk.</li>
<li><strong>Shugo Roppu</strong>: after a great gulp, a stream of burning liquor 8 blocks ahead for 2 s, 28 damage in all. It stops at walls.</li>
<li><strong>Sake Shibuki</strong>: liquor spat in a cone in front of you. No damage, but the enemies get very drunk.</li>
<li><strong>Shuki</strong>: a cloud of fumes where you look, up to 16 blocks. Enemies in it get more drunk every second they stay.</li>
<li><strong>Sakedeppo</strong>: a jet of liquor at the enemy you look at, up to 24 blocks. 6 damage, it pushes it back and makes it very drunk.</li>
<li><strong>Tokkuri</strong>: fills up to 4 empty glass bottles of your bag with liquor.</li>
<li><strong>Drunkenness</strong>: a drunk body sways and its walk drifts. Very drunk, one blow in four misses and one shot in four goes astray. Too drunk, it falls asleep for 4 s, until a blow wakes it. When the drunkenness wears off, a hangover makes it weaker and slower for a while. A Gabu user is never drunk.</li>
<li><strong>Liquor Bottle</strong>: anyone can use it. Thrown, it shatters and makes everyone around drunk, but the thrower's allies. Drunk while crouching, it heals 4.</li>
</ul>
<h3>Muchi Muchi no Mi</h3>
<p><em>Iron box · 9 abilities</em></p>
<p>A whip, and whatever it lashes obeys. Every order is one stroke that reaches 12 blocks and needs the whip in hand.</p>
<ul>
<li><strong>Whip</strong>: takes the whip out into your empty hand, with a long reach. Use it again to put it away. It vanishes if it leaves your hands.</li>
<li><strong>Lash</strong>: a player lashed obeys a short order: stop, step back or drop what they hold.</li>
<li><strong>Obey</strong>: the creature you lash fights for you for 30 s. Three at most, never a boss.</li>
<li><strong>Move!</strong>: the ground you lash tears itself out, flies at the nearest enemy and bursts for 18. Never under someone you may not fight. The hole closes after a while.</li>
<li><strong>Close in!</strong>: the ground closes round the enemy you lash, a cage that holds it for 4 s, 2 s on players and bosses.</li>
<li><strong>Back!</strong>: the projectile you lash turns back on the one who sent it.</li>
<li><strong>Stand!</strong>: the ground you lash rises as a wall that stops bodies and shots. Use it again to bring it down.</li>
<li><strong>Halt!</strong>: the one you lash cannot move, 3 s for a player and 5 s for a creature. It can still fight back.</li>
<li><strong>Kneel!</strong>: the one you lash cannot jump nor sprint and walks slower, 6 s for a player and 10 s for a creature. Halt! and Kneel! hold each other back for 4 s.</li>
</ul>
<h3>Shima Shima no Mi</h3>
<p><em>Golden box · 8 abilities</em></p>
<p>You merge with the island and move it as your own body. The more solid ground around you, the bigger the island, from x1 to x6, and everything grows with it: size, reach, damage and cooldowns.</p>
<ul>
<li><strong>Merge</strong>: you sink into the ground in 2 s (a blow stops it) and become the spirit of the island. Unseen and out of reach, you fly through everything around the place you sank. Use it again to come out where you aim. Only your arms and face can be hurt, and half of each blow on them reaches you. While merged, only the island's techniques answer you. The other ones are greyed on the bar while you are not merged.</li>
<li><strong>Island Arm</strong>: a giant arm of ground rises beside where you aim and strikes down on it, 26 damage at x1 up to 156 at x6.</li>
<li><strong>Island Hand</strong>: a giant hand seizes the one you aim at and holds it up. Use it again to throw it where you look. Half as long on players and bosses.</li>
<li><strong>Arm Swarm</strong>: 12 small arms rise in a field where you aim and strike every creature there once.</li>
<li><strong>Island Face</strong>: a huge face of rock rises where you sank, and it is your own head, at giant size, made of ground. It speaks when you talk in the chat, and used again it rises where you aim.</li>
<li><strong>Face Bite</strong>: the face turns to the nearest enemy, opens its jaw and bites everything in front of its mouth.</li>
<li><strong>Rising Ground</strong>: spikes in a line that throw enemies up, or a wall that stops bodies and shots (the ability mode key changes it).</li>
<li><strong>Itch</strong> (passive): merged, you feel every creature standing on your land, and those around your face.</li>
<li>No block of the world is touched: the arms, the face and the spikes take the colour of the ground they rise from.</li>
</ul>
<h3>Gunyo Gunyo no Mi</h3>
<p><em>Iron box · 9 abilities</em></p>
<p>Clay out of your body, soft or hardened. Your golems always form again, and the clay never stays in the world.</p>
<ul>
<li><strong>Golems</strong>: three clay golems rise and fight for you, 80 health and 10 a blow, slow and heavy. A broken golem melts and forms again after 10 s, 20 s if the blow had Haki or it stood in water. Use it again to melt them all.</li>
<li><strong>Giant Golem</strong>: your golems merge into one giant twice their size, 240 health and 22 a blow. Use it again to split it. Broken, it melts and the three form again after 20 s.</li>
<li><strong>Nyudo Gunyo</strong>: a bed of soft clay where you aim. Nobody takes fall damage on it, and enemies sink in, very slow and unable to jump. Use it again to take it away.</li>
<li><strong>Gunyo no Su</strong>: a standing clay web where you aim, bigger the longer you hold the key, up to 3 s. It stops every projectile and holds the enemies that touch it for 3 s.</li>
<li><strong>Clay Weapon</strong>: a hardened spiked morning star in your hand, 9 damage a blow.</li>
<li><strong>Clay Wall</strong>: five panels of clay across your sight, soft then hard. Bodies and shots stop on them.</li>
<li><strong>Bury</strong>: soft clay climbs the enemy you look at and holds it for 3 s. It cannot move nor hit.</li>
<li><strong>Clay Armour</strong>: a heavy armour of hardened clay plates and a closed helm, worn until you take it off. +12 armour, +4 armour toughness, +4 punch, resistance to knockback, 15 % slower. Cooldown 40 s once it is off.</li>
<li><strong>Clay Bridge</strong>: a path of mud bricks 3 wide from your feet to where you aim, up to 16 blocks, flat or as stairs. It only fills empty space and goes after 20 s.</li>
</ul>
<h2>Zoan</h2>
<h3>Inu Inu no Mi, Model: Kyubi no Kitsune</h3>
<p><em>Golden box · 9 abilities</em></p>
<p>The nine-tailed fox spirit, who takes the look of whoever she touched. Every technique needs one of her two forms, but Face Touch and Disguise.</p>
<ul>
<li><strong>Kyubi Heavy Point</strong>: a fox-woman with nine tails, quick and strong.</li>
<li><strong>Kyubi Walk Point</strong>: a great nine-tailed vixen, fast with long jumps. She sits while crouching, her tails curled round her.</li>
<li><strong>Face Touch</strong>: you touch whoever you look at and remember their look. The Mane Mane no Mi's own, shared.</li>
<li><strong>Disguise</strong>: you take a look you remember, until you use it again or take a blow. A look taken ends the fox forms, and a form taken ends the look.</li>
<li><strong>Tail Sweep</strong>: the nine tails sweep all round you, 20 as the hybrid and 24 as the vixen. Enemies are thrown away.</li>
<li><strong>Nine Tails</strong>: the tails strike in front of you one after the other, nine times.</li>
<li><strong>Fox Fire</strong>: three pale flames follow the enemy you look at and set it on fire, 9 each. With no one in sight they go for the nearest monster first, never a tamed animal.</li>
<li><strong>Fox Fire Ring</strong>: 5 pale flames turn round you for 10 s. A flame that touches an enemy burns it and is spent. Use it again to throw the flames left at the enemy you look at.</li>
<li><strong>Vanish</strong>: you are unseen for 4 s and leave a false image where you stood, in your form, your armour and your held item. Monsters go for the image, which goes at the first blow. Striking a blow shows you again.</li>
</ul>
<h3>Uma Uma no Mi, Model: Pegasus</h3>
<p><em>Golden box · 11 abilities</em></p>
<p>The war mount of the addon. It flies in both forms and carries two players on its back, who keep fighting.</p>
<ul>
<li><strong>Pegasus Assault Point</strong>: the winged horse-man. It flies and fights with hooves and wings.</li>
<li><strong>Pegasus Fly Point</strong>: the whole winged war horse. It stands on the ground until a double jump takes it up.</li>
<li><strong>Pegasus Flight</strong>: flies in both forms, never slowed nor tired by its riders.</li>
<li><strong>Pegasus Rideable</strong>: two other players ride on its back. Only those it may not fight get a seat, their falls are spared, and their blows never reach it.</li>
<li><strong>Charge</strong>: a gallop on the ground or in the air, 22 to every enemy in its path, thrown aside.</li>
<li><strong>Hoof Kick</strong>: it bucks and kicks behind it, 24 and a hard throw back.</li>
<li><strong>Wing Gust</strong>: the wings beat forward, 8 and a strong push to every enemy in front.</li>
<li><strong>Dive</strong>: a leap if on the ground, then a dive on the enemy you look at. 34 to everyone around the landing.</li>
<li><strong>Rearing</strong>: it rears and crashes its forehooves, 18 to every enemy in front, thrown up.</li>
<li><strong>Tailwind</strong>: for 10 s, +40 % movement speed to you, your riders, your pets and the players around who crouch.</li>
<li><strong>Feather Volley</strong>: 9 white feathers in a fan where you look, 4 each.</li>
<li>Its blows never reach its own riders.</li>
</ul>
<hr />
<h2>Changes</h2>
<ul>
<li><strong>NPCs use this addon's fruits.</strong> Mine Mine no Mi's captains, notorious NPCs and troops can now draw the fruits of every wave, from Ami Ami to Shiku Shiku, and fight with most of their techniques. The weakest troops get the wooden box fruits. Only the Uta Uta no Mi and the Hobi Hobi no Mi stay out.</li>
<li><strong>Zoans</strong> take their fighting form up close and the other form further off.</li>
<li><strong>Flying fruits fly on an NPC</strong>: the Falcon, the Eagle, the Albatross, the Kabutomushi, the Suzumebachi, the Triceratops, the Vampire and the Pegasus, the Guru propeller, the Mori flower, the Fuwa float and the Buku book. They circle over you, dive on you and come down to rest.</li>
<li>Giants take their big form only where they fit. A Tama NPC must be killed as an egg, a chick and a rooster, an Orochi NPC eight times.</li>
<li>Each NPC aims at its own target, its summons fight for it, and what it leaves behind (servants, caught shots, a worn look) is let go when it dies or leaves.</li>
<li>An NPC's gold, metal and turret bullets never run out, and nothing of it can be farmed: a Fuku NPC keeps its own armour, an NPC's turret drops nothing.</li>
<li><strong>NPCs with this addon's fruits break no blocks</strong>, as for the base mod's fruits, unless the server sets <code>npcAbilityGriefing</code> to true in <code>akumalib-server.toml</code> (off by default): no ice melted by the Atsu Atsu no Mi, no blocks carried off by Item Kaiten, Gauntlet Grab, Desmontar or Cubreak, no ground changed by Back to Lava or Entomb. Players are not affected.</li>
<li><strong>Bonuses are stats, not potion effects.</strong> They now show in the tooltip, with the same numbers:</li>
<li><strong>Draining Bite</strong> (Vampire): each bite gives +10 % attack damage and +5 % movement speed, 5 bites at most, for 60 s. Give Back takes them all off. The Stolen Youth effect is gone.</li>
<li><strong>Sefer Briah</strong> (Pasa) and <strong>Tsukuroi</strong> (Nui): their own heal over 5 s instead of Regeneration.</li>
<li><strong>Grande</strong> (Kote): the dome cuts the damage taken inside by 20 % for you and those who are not your enemies.</li>
<li><strong>Coiled Guard</strong> (Orochi) and <strong>Monk's Guard</strong> (Onyudo): the stance's slowness is a speed stat while it holds.</li>
<li>Kibi Dango, Kibi Dan-boshi and Full Strength still give effects, and now write them in their tooltips.</li>
<li><strong>Their own particles.</strong> Ink for the Fude Fude, molten metal for the Gutsu Gutsu, gold flakes for the Goru Goru, steam for the Atsu Atsu, violet spores for the Noko Noko, leaves for the Mosa Mosa, venom for the Rosamygale and the Suzumebachi, mirror shards for the Mira Mira, a dial of time for the Toki Toki, pink notes for the Uta Uta, cyan lightning for the Kote Kote, paint for the Ato Ato, rot for the Juku Juku and blood for the Vampire. Every new fruit of this wave has its own too.</li>
<li><strong>Redrawn icons</strong>, in the style of Mine Mine no Mi, one colour for each fruit: Gocha, Buku, Vampire, Mochi, Bisu, Hoya, Memo, Uta, Eagle, Pasa, Nuke, Maki, Kote, Mira, Moa, Koro, Gutsu, Kuri, Fude, Fuku, Onyudo, Rosamygale, Spinosaurus, Toki, Albatross, Mosa, Noko, Tama and Orochi, with the status effect icons that go with them. Venom Bite and Cling are redrawn to read on the bar.</li>
<li><strong>Mochi Mochi no Mi.</strong></li>
<li><strong>Zan Giri Mochi</strong> is now a sweep: one second of twisting, then a giant mochi arm sweeps round you, 8 blocks out, and throws every enemy it crosses.</li>
<li><strong>Yaki Mochi</strong> is readied for 5 s, and each swing throws a burning fist, 3 at most.</li>
<li><strong>Naguri Mochi</strong> and <strong>Mochi Ginchaku</strong> punch in a fast rush pose.</li>
<li>The rings of <strong>Muso Donuts</strong> are lumpy and hand-shaped, and float over your head at different heights.</li>
<li><strong>Cooldowns.</strong> Chikara Mochi 25 s (was 12 s), Peck 5 s (was 3 s).</li>
<li><strong>Riders.</strong> The Albatross, the Falcon and the Kabutomushi take the Pegasus's rules: no seat for an enemy, a rider's fall is spared, riders' blows never hit the mount, no choking in a wall, and a rider who leaves in flight comes back on the ground. Beak Strike no longer hits its own rider.</li>
<li><strong>Charges in their path.</strong> Double Roll Pretzel (Bisu) and Spiked Charge (Ame) strike only what they run through in front, once a dash.</li>
<li><strong>Biscuit Hei</strong>: a lost soldier comes back 10 s after its loss, beside the others.</li>
<li><strong>Totem Cube</strong> can be used right after another technique.</li>
<li><strong>A failed press costs a short wait</strong> on many techniques, instead of nothing: Torreta, Soldado, Entomb, Order, Levitation, Jusshigan, Cling, Marianette, Oshizumaria, Cocoon, Hard Gum, Ikidomaria, Web Trap, Magnumceratops, Eightfold Strike, Jaw Grab, Sinkhole, Send Ahead and Postpone.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>The Vampire was missing from the creative tab.</strong> With another addon that adds items after this one, the Batto Batto no Mi, Model: Vampire was pushed out of the Devil Fruits tab and the search tab. It now stays.</li>
<li><strong>Toboe</strong> kept its night bonus of +3 damage and speed for good after a logout mid-hunt. A player who still has it loses it at login.</li>
<li><strong>Magnumceratops</strong> hurt bodies it could not see from where it landed, under a roof.</li>
<li><strong>Crawling, swimming and sleeping in a form</strong> now use the form's own eyes. The Ame spear no longer suffocates crawling in a one-block gap.</li>
<li><strong>Creative players, players with PvP off and other players' pets</strong> are no longer hit or aimed at by Keep Out, Death Enjambre, Vipera Glaive, Kare-San-Sui, the Atsu heat ball, the Vampire dark shot, the Gutsu molten shot, the Numa mud ball, the Pasa sheet, the Toro blast and iron ball. The Ame syrup spares them too.</li>
<li><strong>Bisu</strong>: a soldier lost far away and found again no longer makes a fourth one.</li>
<li><strong>Piglins and other creatures that hunt by memory</strong> now forget their quarry after Levitation, Order, Toki Ahead and the Uta dream.</li>
<li><strong>Gekitsui</strong> no longer sets a body inside a wall.</li>
<li><strong>Arm the Crew</strong> (Gutsu) arms every creature that is yours: toys, puppets and pets.</li>
<li><strong>Kyukoka</strong> (Falcon) now shows the dive pose.</li>
<li><strong>Cream Body</strong> (Kuri) burns only a bare-handed blow, not a sonic boom or an explosion.</li>
<li><strong>Fire weakness</strong> of the Mori Mori and the Pasa Pasa now counts fire techniques too, not only fire in the world.</li>
<li><strong>The Ami cage and net</strong> let go of a player who died and came back.</li>
<li><strong>A body held under water</strong> by Vise or Paper Wrap can drown again.</li>
<li><strong>Creatures lent</strong> by the Kote Kote's Solmente no longer breed young that stay yours.</li>
<li><strong>Muso Donuts</strong> was missing the second line of its description.</li>
</ul>
</div>

## 3.0.0 (beta) { #v3-0-0 }

<small>Released 2026-10-15 · Beta · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9195525)</small>

<div class="changelog-body" markdown="0">
<p><strong>Wave 7: the fruits of Whole Cake Island.</strong> Eleven new Devil Fruits: Mira Mira, Kuri Kuri, Bata Bata, Buku Buku, Bisu Bisu, Hoya Hoya, Tama Tama, Tori Tori Model Albatross, Memo Memo, Gocha Gocha, and Mochi Mochi with its awakening, the first awakening of this addon. Wall abilities now stay up while you hold them, the birds really beat their wings, the Fuwa boat turns where you look, and the Gasha Gasha no Mi builds from real metal.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 4.7.0</strong> or newer. Client and server.</p>
<p>⚠️ <strong>AkumaLib 4.7.0 is now the minimum.</strong> Update it before this version.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly (now the Albatross and the Flying Book of the Buku Buku no Mi too), and without it the server kicks their users.</p>
<hr />
<h2>Paramecia</h2>
<h3>Mira Mira no Mi</h3>
<p><em>Wooden box · 6 abilities</em></p>
<p>Mirrors that turn shots back, that copy a look, and that open into Mirro-World, a world of endless mirror halls.</p>
<ul>
<li><strong>Reflection</strong>: a mirror raised in front of you for 4 s. Shots from the front go back, blows from the front are stopped.</li>
<li><strong>Mirror</strong>: lays a standing mirror, a door into Mirro-World.</li>
<li><strong>Mirro-World</strong>: your next punch raises a mirror behind the target and pushes it in. A player pushed in finds every door shut for a minute, unless he follows you out or you fall.</li>
<li><strong>Mirror Image</strong>: you take the look of whoever you look at.</li>
<li><strong>Decoys</strong>: the animals around you take the look of whoever you look at.</li>
<li><strong>Ask the Mirrors</strong>: every mirror tells you which players passed in front of it, latest first.</li>
<li><strong>Mirro-World</strong> is a world of its own: curved galleries, a crimson checkered floor, glowing mirrors in gold frames. You can build and break there, and every place mends itself 30 s after it last changed.</li>
<li><strong>Anyone can craft a mirror</strong> (three glass panes between two columns of iron) and lay it. Only the fruit's user opens mirrors, others go in only right behind the user. The mirror is in the Misc tab and is held in 3D.</li>
</ul>
<h3>Kuri Kuri no Mi</h3>
<p><em>Iron box · 7 abilities</em></p>
<p>Cream without end, and its sugar burns. <strong>Cream Burn</strong> bites every second, lasts longer with each touch and washes off in water.</p>
<ul>
<li><strong>Cream Ball</strong>: a ball of cream that hits, burns and slows the legs.</li>
<li><strong>Cream Grab</strong>: a tentacle springs at the enemy you look at, burns it and pulls it to you.</li>
<li><strong>Cream Wave</strong>: a wave that hits everything in its path, pushes it back and burns it.</li>
<li><strong>Cream Flood</strong>: cream on the ground around you, 8 blocks wide. It slows and burns enemies who wade in, never you or your side. A second use takes it back.</li>
<li><strong>Cream Monster</strong>: a puddle of cream spreads under you and follows you. Four tentacles wait in it and spring out at any enemy who comes near, to strike, burn and hold.</li>
<li><strong>Cream Shell</strong>: a full shelter. You take almost no damage but cannot move, strike or use anything else. It has a health of its own.</li>
<li><strong>Cream Body</strong> (passive): you are always covered in cream, and a bare fist that hits you gets burnt. A weapon does not.</li>
</ul>
<h3>Bata Bata no Mi</h3>
<p><em>Wooden box · 6 abilities</em></p>
<p>Butter: soft it holds, melted it makes everyone slide, heated it burns.</p>
<ul>
<li><strong>Butter Lump</strong>: a thrown lump that hits and slows the legs.</li>
<li><strong>Butter Cuffs</strong>: butter wraps the hands of the enemy you look at. It cannot strike or use what it holds.</li>
<li><strong>Butter Wrap</strong>: the same on the whole body. It cannot move or strike.</li>
<li><strong>Slippery Sheet</strong>: melted butter on the ground where you look. Everyone slides on it, friend and foe, but you.</li>
<li><strong>Butter Slide</strong>: a mode. You move faster and leave a slippery trail.</li>
<li><strong>Burning Butter</strong>: heats all your butter at once. Whoever is in your cuffs or wrap, and enemies on your butter, get burnt, then it all melts away.</li>
<li>A target gets free with time (sooner for a player), when someone else hits it, or in fire.</li>
</ul>
<h3>Buku Buku no Mi</h3>
<p><em>Iron box · 7 abilities</em></p>
<p>Books that fly, blind and imprison.</p>
<ul>
<li><strong>Cutting Page</strong>: a torn page thrown edge on. It cuts and makes the target bleed.</li>
<li><strong>Book Barrage</strong>: a volley of eight heavy books in three covers.</li>
<li><strong>Book Wall</strong>: a row of great books standing. Bodies and shots stop on them, fire burns them down.</li>
<li><strong>Swallowing Book</strong>: an open book swallows shots from the front. Use it again to throw them all back.</li>
<li><strong>Flying Book</strong>: a mode. You stand on a book and fly freely, on the stamina gauge.</li>
<li><strong>Hon no Sekai</strong>: a book opens over the enemy you look at for as long as you hold it. A player sees only pages, a creature forgets who it was after. It shuts when you get hit.</li>
<li><strong>Imprison</strong>: a creature under half its health (never a boss) becomes a book in your bag, and comes out whole where you use the book. A player is shut in a book for 4 s, out of the fight.</li>
</ul>
<h3>Bisu Bisu no Mi</h3>
<p><em>Iron box · 8 abilities</em></p>
<p>Biscuit hard as hardtack: soldiers, shields, a wall and an armour that grows arms. Water and rain make it soft, and soft biscuit is eaten.</p>
<ul>
<li><strong>Biscuit Hei</strong>: a mode. Three biscuit soldiers follow you and fight. A broken one forms again after 10 s.</li>
<li><strong>Hard Biscuit</strong>: a pile of shields falls on the enemy you look at. It hits and pins it for a moment.</li>
<li><strong>Biscuit Wall</strong>: five panels of biscuit. Bodies and shots stop on them.</li>
<li><strong>Biscuit Armour</strong>: a large armour four blocks high that takes the blows. Each new use adds a pair of arms and swords (2, 4, 6) and more damage. What it has left shows on screen. Broken, it lets you out unharmed.</li>
<li><strong>Double Roll Pretzel</strong>: in the armour only. A thrust forward with two spinning swords.</li>
<li><strong>Crush Biscuit</strong>: shapes a biscuit sword in your hand for up to 60 s. It crumbles in water or rain.</li>
<li><strong>Crumb Burst</strong>: a fan of hard crumbs at every enemy in front of you.</li>
<li><strong>Biscuit Rations</strong>: four hard biscuits, too hard to eat. Use one on water and it becomes a soaked biscuit you can eat.</li>
<li><strong>Soft biscuit</strong>: in water or rain, soldiers and the armour take twice the damage and the wall lasts half as long. Anyone, an enemy too, eats a soft soldier with a right click.</li>
</ul>
<h3>Hoya Hoya no Mi</h3>
<p><em>Iron box · 8 abilities</em></p>
<p>Rub your belly and a huge genie with a halberd comes out, tied to you by a trail of smoke. It fights by itself, but while it is out you walk slowly, strike nothing and use no item.</p>
<ul>
<li><strong>Genie</strong>: a mode. The genie hunts whoever you hit or who hit you, then the nearest monster, within 24 blocks. It draws creatures onto itself, climbs over walls, and one blow in three is a wide sweep. Use it again to call it back.</li>
<li><strong>Genie Command</strong>: sends the genie after the enemy you look at.</li>
<li><strong>Maji Giren</strong>: the halberd slams on the genie's target and sweeps everyone around it.</li>
<li><strong>Majin Saidan</strong>: a flying slash from the genie through every enemy in its way.</li>
<li><strong>Maji Karu</strong>: the heaviest blow. The target is driven into the ground and held a moment.</li>
<li><strong>Genie Shield</strong>: the genie comes back in front of you and takes blows from the front on its own life.</li>
<li><strong>Smoke</strong>: the genie turns to smoke for 3 s. Nothing touches it.</li>
<li><strong>Great Genie</strong>: the genie grows three times bigger for a while, with a longer reach and harder blows.</li>
<li><strong>The genie's life</strong> is a gauge on your screen. It heals slowly while the genie is in your belly. A heavy blow on you or any hold sends it back.</li>
<li><strong>Your Armament Haki shows on its halberd</strong>, and its blows then reach a Logia.</li>
</ul>
<h3>Memo Memo no Mi</h3>
<p><em>Wooden box · 4 abilities</em></p>
<p>Pulls memories out of a head as a strip of film, cuts frames out and pastes others in. Cut, Paste and Forgotten Skill need shears in your bag.</p>
<ul>
<li><strong>Memories Fil Flashback</strong>: threads go to the enemies in front of you. For 3 s they stand lost in old memories: no step, no blow, no ability. A player sees the world as an old film.</li>
<li><strong>Cut</strong>: the creature you look at forgets its quarrel for 10 s, or until something hits it. The cut frames are kept as a <strong>Memory Reel</strong> that names who it was after.</li>
<li><strong>Paste</strong>: with empty hands, the creature takes you for a friend and fights for you for 30 s. With a Memory Reel in hand, it takes the kept anger and goes after the one named on the reel. Never on a boss.</li>
<li><strong>Forgotten Skill</strong>: the enemy you look at forgets 3 to 6 random abilities of his bar for 15 s.</li>
</ul>
<h3>Gocha Gocha no Mi</h3>
<p><em>Wooden box · 2 abilities</em></p>
<p>Merge with your allies into one giant, bigger and stronger with each member. Alone, the fruit gives nothing.</p>
<ul>
<li><strong>Gattai</strong>: your own creatures within 6 blocks merge at once. Allied players merge by right clicking you while it is open. Four members at most, one for each limb, and each limb takes the look of its member. Use it again to split.</li>
<li><strong>Great Weapon</strong>: the giant sweeps what is in front of it, harder with each merged weapon.</li>
<li><strong>Never by force</strong>: a player merges only by his own click and gets out when he likes, like getting off a mount. Inside, he sees from the giant's eyes, uses his own abilities from there, and nothing reaches him.</li>
<li><strong>The giant's life</strong> is shared. Split, everyone comes out with the same share of health lost. If the giant falls, nobody dies: everyone comes out with one heart and a short stun.</li>
</ul>
<h3>Mochi Mochi no Mi</h3>
<p><em>Golden box · 14 abilities, and 9 awakened</em></p>
<p>Mochi, sticky and stretchy, soft to hold and hardened into fists. Whoever is stuck in mochi cannot step or strike. Water and rain free them, and a stuck player can eat his way out by holding the use key.</p>
<ul>
<li><strong>Mochi Body</strong> (passive): blows without Haki pass through you, as through a Logia. Unlocked once you have the future sight of Observation Haki.</li>
<li><strong>Stretching Arm</strong>: a soft arm shoots at the enemy you look at and holds it.</li>
<li><strong>Mochi Lump</strong>: a thrown lump of soft mochi that sticks the first enemy it meets.</li>
<li><strong>Flowing Body</strong>: you melt and flow a few blocks the way you look, your chest open in a ring of mochi. Nothing reaches you for a moment.</li>
<li><strong>Extra Arms</strong>: for 12 s, two mochi arms out of your back follow each of your blows with two more.</li>
<li><strong>Yanagi Mochi</strong>: many legs of mochi stamp a place in front of you.</li>
<li><strong>Tori Mochi</strong>: a whip seizes the enemy you look at and throws it where you look.</li>
<li><strong>Mochi Tsuki</strong>: your arm twists and drives your weapon in a long stab. Needs a weapon in hand.</li>
<li><strong>Mochi Wall</strong>: five panels of soft mochi. An enemy who touches it is stuck.</li>
<li><strong>Hardened mochi</strong> comes once you have Armament hardening:</li>
<li><strong>Kaku Mochi</strong>: both forearms pressed into square blocks, for harder fists.</li>
<li><strong>Naguri Mochi</strong>: a barrage of square fists.</li>
<li><strong>Yaki Mochi</strong>: one great fist shot at range that sets on fire everything in its way.</li>
<li><strong>Mochi Hadan</strong>: one bullet, and while you hold the use key with an empty hand, your forearm fires as a Gatling gun.</li>
<li><strong>Zan Giri Mochi</strong>: you roll forward as a ring, seize the first enemy met, go up with it and smash it down.</li>
</ul>
<h4>The awakening</h4>
<p>Nine awakened techniques, unlocked once the fruit is awakened. They have their own <strong>Awakening</strong> tab in the abilities screen.</p>
<ul>
<li><strong>Muso Donuts</strong>: four rings of mochi swell in the air around you, each turned its own way. They stand while you hold the ability, up to 25 s. Use it again and they go. The five techniques below come out of the rings.</li>
<li><strong>Chikara Mochi</strong>: a giant arm from a ring punches the enemy you look at and sends it flying.</li>
<li><strong>Mochi Ginchaku</strong>: for 4 s every ring keeps punching the enemy nearest to it.</li>
<li><strong>Kuzu Mochi</strong>: nine arms, one after the other, on the place you look at.</li>
<li><strong>Kashiwa Mochi</strong>: two giant hands clap on the enemy you look at and stick it. Hold the use key and they clap again, four claps in all.</li>
<li><strong>Kuri Mochi</strong>: a ring bristles with spikes and shoots them where you look.</li>
<li><strong>Nagare Mochi</strong>: the ground around the enemy you look at turns to mochi and seizes him. It slows whoever walks in it.</li>
<li><strong>Kagami Mochi</strong>: mochi falls on the enemy you look at and shuts it in a shell.</li>
<li><strong>Amadare Mochi</strong>: arms rise from the ground under every enemy around you and stick them.</li>
<li><strong>The world is never damaged</strong>: the mochi laid on the ground or in the air goes away by itself.</li>
</ul>
<h2>Zoan</h2>
<h3>Tama Tama no Mi</h3>
<p><em>Wooden box · 5 abilities</em></p>
<p>You never choose a form. You are an egg, and a killing blow cracks you open: a yolk comes out, then you are born again stronger, a chick, then a rooster.</p>
<ul>
<li><strong>Three Lives</strong> (passive): each killing blow costs a life. You become a yolk for 5 s, then the next form. As a yolk you cannot move, strike or use abilities, but nothing hurts you. Killed as a rooster, you die for real. Lost lives come back after 10 minutes, and the gauge shows the time left.</li>
<li><strong>The egg</strong> has no technique. Its shell gives armour and cracks as your health goes down.</li>
<li><strong>Peck</strong>: a quick beak blow on the enemy in front. Chick and rooster.</li>
<li><strong>Dash</strong>: run much faster for 5 s. Chick and rooster.</li>
<li><strong>Wing Flurry</strong>: the rooster beats its wings and throws back enemies in front.</li>
<li><strong>Crow</strong>: the rooster shakes every enemy around, slowed and weakened.</li>
</ul>
<h3>Tori Tori no Mi, Model: Albatross</h3>
<p><em>Wooden box · 6 abilities</em></p>
<p>The third bird of the addon. The falcon is fast, the eagle hits hard, the albatross lasts.</p>
<ul>
<li><strong>Albatross Assault Point</strong>: the hybrid. Flies and keeps its hands.</li>
<li><strong>Albatross Fly Point</strong>: the whole bird, the longest wings of the addon.</li>
<li><strong>Albatross Flight</strong>: flies like the other birds. When it flies hurt, its flight gauge lasts three times as long, and it flies 30 % faster over water or in the rain.</li>
<li><strong>Albatross Rideable</strong>: another player can ride on the whole bird's back.</li>
<li><strong>Beak Strike</strong>: throws itself at the one it looks at, from the air or the ground, and strikes with its beak.</li>
<li><strong>Wing Wall</strong>: a held guard with crossed wings. Blows from the front are cut to 30 %, shots from the front are stopped.</li>
</ul>
<hr />
<h2>Changes</h2>
<ul>
<li><strong>Walls stay up while their ability goes on.</strong> Green Wall, Paper Wall, Muralla and the new walls keep their ability on while the wall stands, and a second use brings the wall down. The cooldown starts when the wall goes. Muralla shows how long it lasts.</li>
<li><strong>Gasha Gasha no Mi builds from real metal.</strong> Torreta takes 4 iron ingots and 2 gunpowder, Soldado 6 iron and 2 copper ingots, Cañón Armado 2 iron, Blindado 3 iron, Unión Armado 8 iron and 2 copper. Six metal blocks within three blocks of you (iron or copper blocks, anvils, rails, iron bars, chains, cauldrons, hoppers, lanterns...) give it all for free. Putting things away costs nothing.</li>
<li><strong>Birds beat their wings.</strong> The Falcon, the Eagle and the Albatross take their flight pose only in real flight, never on a jump or a fall. Their wings always beat in flight, harder while climbing, and the hybrids spread their arms.</li>
<li><strong>Vampire forms redrawn.</strong> Both forms of the Batto Batto no Mi, Model: Vampire have a new look, day and night, and both eyes now match. Their wings open in real flight only.</li>
<li><strong>Greyed techniques.</strong> A technique that needs a form, a giant, a genie, an armour or a ring is greyed on the bar until it can be used.</li>
<li><strong>Redrawn icons.</strong> The Ink Sabre, Ink Spear, Ink Dango, Kibi Dango and the three still lifes of the Ato Ato no Mi, in the style of Mine Mine no Mi. The 17 clothes (bandit, fur, padded, revolutionary, samurai and shishi sets) are redrawn bigger, on the same shapes as the base mod's clothes.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>The Fuwa boat did not turn.</strong> A boat flown by Fusen kept its heading and pulled your view back when you looked around. It now turns towards where its rider looks.</li>
</ul>
</div>

## 2.1.0 { #v2-1-0 }

<small>Released 2026-10-11 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9130599)</small>

<div class="changelog-body" markdown="0">
<p><strong>Powers now meet each other</strong>, and the broken necks of the animal forms are fixed. The fruits of this addon answer to the fruits of Mine Mine no Mi and of the other addons: silence stops the song, water washes paint and ink off, steel takes lightning and rust, wind blows spores away, and a creature held by one power can no longer be taken by another.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi 0.11.6</strong> and <strong>AkumaLib 4.5.0</strong> or newer. Client and server.</p>
<p>⚠️ <strong>Mine Mine no Mi 0.11.6 and AkumaLib 4.5.0 are now the minimum.</strong> Update both before this version.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>, as before. Several fruits fly, and without it the server kicks their users.</p>
<hr />
<h2>Powers that meet</h2>
<ul>
<li><strong>Silence stops the song.</strong> The Silent of the Nagi Nagi no Mi counters the Uta Uta no Mi. Someone under Silent is not taken into Uta World. Silent near a sleeping ally wakes them up. A singer under Silent cannot be heard.</li>
<li><strong>Water washes paint off.</strong> A target turned into art by the Ato Ato no Mi goes back to normal in water, in the bubbles of the Awa Awa no Mi or when hit by a bottle of water.</li>
<li><strong>Ink runs under bubbles too.</strong> The drawings of the Fude Fude no Mi now also dissolve in the bubbles of the Awa Awa no Mi and under a bottle of water, not only in water.</li>
<li><strong>Gold washes off the same way.</strong> The gold dust and the golden statue of the Goru Goru no Mi are also washed off by the bubbles of the Awa Awa no Mi and by a bottle of water.</li>
<li><strong>Steel and gold.</strong> A Buki Buki no Mi user in a weapon form is made of steel: lightning and the rust of the Sabi Sabi no Mi hurt them 25 % more. A Goru Goru no Mi user in Golden Armour, and a target turned into a golden statue, are made of gold: lightning hurts them 25 % more, and gold does not rust.</li>
<li><strong>Wind blows spores away.</strong> Any air technique used facing a spore cloud of the Noko Noko no Mi clears it.</li>
<li><strong>One master at a time.</strong> A creature held by one power can no longer be taken by another. A toy of the Hobi Hobi no Mi, a puppet of the Uta Uta no Mi, a servant of the Kibi Kibi no Mi and a collared creature each stay with their master.</li>
<li><strong>The same for players.</strong> A player already held by one power (a collar, a toy curse, a dango) can no longer be taken by another of these powers at the same time. The song of the Uta Uta no Mi still takes everyone who hears it, and a body asleep under the song can no longer be collared.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>The broken necks of the animal forms.</strong> A form's head or neck could stay turned to one side for good. It is straight again, with AkumaLib 4.5.0.</li>
<li><strong>Heads lying on their side.</strong> Whole animal forms no longer hold their head on its side when they look left or right. Seen most on the pachycephalosaurus, also the saber tiger, the spinosaurus, the triceratops, the eagle and the falcon.</li>
<li><strong>Necks bent at a standstill.</strong> Whole animal forms now turn their body with the camera when standing still. Before, only the neck turned and it looked broken.</li>
<li><strong>Solmente could take another player's pet.</strong> Solmente of the Kote Kote no Mi could be used on the cat, the wolf or the parrot of another player, who then lost it for good. It now leaves it alone.</li>
<li><strong>A collared marine did not obey.</strong> A marine collared by the Peto Peto no Mi now obeys the Command ability of its master, like any other collared creature.</li>
</ul>
</div>

## 2.0.0 { #v2-0-0 }

<small>Released 2026-10-10 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9118748)</small>

<div class="changelog-body" markdown="0">
<p>The big one: <strong>33 new Devil Fruits and 264 new abilities</strong>. The addon now has <strong>54 fruits and 442 abilities</strong>: the fruits of Wano, and non-canon fruits from the films, the anime arcs and the video games.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi</strong> 0.11.5 and <strong>AkumaLib 4.4.0</strong> or newer. Client and server.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>. More fruits fly now (the Eagle, the Vampire, the Triceratops, the Pasa Pasa, the Uta Uta in its world, and the six of 1.0.0); without it the server kicks their users.</p>
<hr />
<h3>Logia</h3>
<h4>Pasa Pasa no Mi</h4>
<p><em>Golden box · 14 abilities · Simon's fruit (Great Hidden Treasure of the Nanatsu Islands)</em></p>
<p>A body of paper sheets that flies as a swarm: sheets that cut, bind and wall, and six marked pages with their own powers. Fire is its weakness.</p>
<p>Logia Invulnerability Pasa, Paper Swarm, Paper Flight, Paper Blades, Paper Storm, Paper Mummy, Paper Wall, Sefer Ha-Bahir, Sefer Ha-Zohar, Sefer Atziluth, Sefer Assiah, Sefer Briah, Sefer Yetzirah, Warding Page.</p>
<h4>Ame Ame no Mi</h4>
<p><em>Iron box · 6 abilities · Gasparde's fruit (Dead End Adventure)</em></p>
<p>A body of green candy syrup that holds whoever hits it. The syrup hardens into spears and spikes and makes a pool that holds enemies and lets allies walk.</p>
<p>Logia Invulnerability Ame, Syrup Spear, Spike Burst, Spiked Charge, Slingshot, Syrup Pool.</p>
<h4>Toro Toro no Mi</h4>
<p><em>Iron box · 8 abilities · Honey Queen's fruit (Clockwork Island Adventure)</em></p>
<p>A body of liquid that flows through gaps as a pool, with a blast, a great wave, a geyser, a pressure jet and a sphere that drowns.</p>
<p>Logia Invulnerability Toro, Flow, Liquid Blast, Great Wave, Liquid Sphere, Geyser, Pressure Jet, Slick.</p>
<h3>Paramecia</h3>
<h4>Goru Goru no Mi</h4>
<p><em>Golden box · 14 abilities · Gild Tesoro's fruit (Film Gold)</em></p>
<p>Gold moved at will. Every ability needs gold, held while it lasts and given back: statues, lances, a storm of gold, a golden armour and a giant golden golem.</p>
<p>Gold Hoard, Golden Senses, Gold Dust, Golden Statue, Gon Bomba, Gon Lancia, Gon L'ira di Dio, Gon Incantesimo, Gon Frenesia, Gon Tempesta, Golden Armour, Golden Tesoro, Gon Inferno, Gon Fuoco di Dio.</p>
<h4>Toki Toki no Mi</h4>
<p><em>Golden box · 4 abilities · Kozuki Toki's fruit</em></p>
<p>Sends the user, an ally, an enemy or shots forward in time: gone from the present, back at the same place a moment later.</p>
<p>Jump Ahead, Shelter, Send Ahead, Postpone.</p>
<h4>Uta Uta no Mi</h4>
<p><em>Golden box · 7 abilities · Uta's fruit (Film Red)</em></p>
<p>Whoever hears the song is carried into Uta World, a concert stage in its own dimension where the singer flies and fights. A blow on a sleeping body wakes the dreamer.</p>
<p>Song, Musical Note Soldiers, Staff, Trick or Treat, Knight Form, Tot Musica, Voice.</p>
<h4>Atsu Atsu no Mi</h4>
<p><em>Iron box · 12 abilities · Don Accino's fruit (Ice Hunter arc)</em></p>
<p>Body heat raised by levels up to ten thousand degrees: balls of heat, steam that seizes, and a burning body thrown and rolled at enemies. Ice and snow melt around the user.</p>
<p>Netsuryo Up, Atsuyaki Tamago, Atsu Atsu no Gatling, Atsu Gesho, Atsuage, Atsutto Odoroku Hana Jet, Atsu Atsu Head, Steam Iron, Steam Iron: 10,000 Degree Press, Net Tire, Slippery Slippery, Atsu Atsu no Net Surfing.</p>
<h4>Fude Fude no Mi</h4>
<p><em>Iron box · 10 abilities · Kanjuro's fruit</em></p>
<p>What is drawn with ink becomes real: sparrows, a rising dragon, snakes, a double of the user, weapons and food. The user can also hide flat on a wall.</p>
<p>Ink, Nuke Suzume, Nobori Ryu, Kazenbo, Ink Double, Sumigumo, Flat Hiding, Ink Weapon, Ink Food, Ink Snakes.</p>
<h4>Gutsu Gutsu no Mi</h4>
<p><em>Iron box · 9 abilities · Bill's fruit (Silver Mine arc)</em></p>
<p>A body that is a furnace: it eats metal and makes weapons for the user and the crew, spits molten metal, cases enemies in metal and coats itself.</p>
<p>Furnace, Smelt, Forge, Arm the Crew, Molten Shot, Molten Stream, Metal Casing, Metal Coat, Overfed.</p>
<h4>Kote Kote no Mi</h4>
<p><em>Iron box · 9 abilities · Adio's fruit (One Piece Odyssey)</em></p>
<p>Great gauntlets of light that punch, grab, lift and crush, and raise barriers of lightning that turn shots back.</p>
<p>Gauntlet Punch, Gauntlet Grab, Lightning Barrier, Tensei Hoshi, Grande, Gauntlet Vise, Gauntlet Lift, Solmente, A Jien Te.</p>
<h4>Moa Moa no Mi</h4>
<p><em>Iron box · 7 abilities · Byrnndi World's fruit (3D2Y)</em></p>
<p>Multiplies the size or the speed of things up to a hundred times: pebbles thrown like cannonballs, giant shots, and bursts of speed.</p>
<p>Jubai Sandan, Gojubai Ho, Hyakubai Gan, Hyakubai Giri, Jubai Soku, Hyakubai Soku: Renda, Gojubai Soku: Gekitsui.</p>
<h4>Modo Modo no Mi</h4>
<p><em>Iron box · 6 abilities · Ain's fruit (Film Z)</em></p>
<p>Sends what it touches twelve years back: a body gets smaller and weaker at each touch, a creature is erased at the fifth, stone turns back to lava, a worn item is new again.</p>
<p>Modo Modo, Modo Modo Shot, Back to Lava, Entomb, Own Youth, Renew.</p>
<h4>Noko Noko no Mi</h4>
<p><em>Iron box · 7 abilities · Musshuru's fruit (Episode of Chopper Plus)</em></p>
<p>Poisonous mushroom spores: clouds that poison and stiffen, fungi that spread, and a great spore bomb. Milk, fire or time cure the spores.</p>
<p>Spin Drill, Shade Dance, Cross Shade, Lot Stiffen, Run Hypha, Snow Spore, Fatal Bomb.</p>
<h4>Peto Peto no Mi</h4>
<p><em>Iron box · 7 abilities · Breed's fruit (Caesar Retrieval arc)</em></p>
<p>A collar of green jelly makes its wearer obey: creatures serve, players get short orders. Three collars at most, and one can be released.</p>
<p>Collar, Order, Full Strength, Red Collar, Levitation, Recall, Release.</p>
<h4>Fuku Fuku no Mi</h4>
<p><em>Wooden box · 4 abilities · Kin'emon's fruit</em></p>
<p>A leaf or a stone becomes clothes: seven outfits made of real armour, for the user or for an ally who crouches to accept.</p>
<p>Doron, Dress Up, Garb Blade, Gofukuten.</p>
<h4>Juku Juku no Mi</h4>
<p><em>Wooden box · 6 abilities · Shinobu's fruit</em></p>
<p>What the user touches ripens and rots: blocks crumble, the ground opens under enemies, gear wears out, and the living grow old.</p>
<p>Decaying Touch, Sinkhole, Kare-San-Sui, Aging Touch, Rot Gear, Ripen.</p>
<h4>Kibi Kibi no Mi</h4>
<p><em>Wooden box · 2 abilities · Tama's fruit</em></p>
<p>A dango pulled from the cheek tames the animal that eats it, for good. A tamed animal follows the orders of the base mod.</p>
<p>Kibi Dango, Kibi Dan-boshi.</p>
<h4>Koro Koro no Mi</h4>
<p><em>Wooden box · 6 abilities · Peseta's fruit (Silver Mine arc)</em></p>
<p>Hands and feet become train wheels: the user rolls fast, much faster on rails, rams, skids, jumps and throws explosives.</p>
<p>Wheels, Ram, Skid, Rail Jump, Bakudan Ame, Spin.</p>
<h4>Kyubu Kyubu no Mi</h4>
<p><em>Wooden box · 7 abilities · Gairam's fruit (3D2Y)</em></p>
<p>Cuts what it touches into cubes: blocks taken and thrown, a wall of cubes, a cube that carries the user, and an enemy shut in a cube.</p>
<p>Cubreak, Cubooster, Cube Wall, Air Cube, Living Cube, Totem Cube, Cube Ride.</p>
<h4>Maki Maki no Mi</h4>
<p><em>Wooden box · 7 abilities · Raizo's fruit</em></p>
<p>Scrolls that catch things and give them back: an attack caught and returned, fire, a flood, a storage scroll that follows the user, and clones.</p>
<p>Maki Maki no Jutsu, Hokan, Scroll Wrap, Katon, Deluge, Storage Scroll, Bunshin no Jutsu.</p>
<h4>Mane Mane no Mi</h4>
<p><em>Wooden box · 2 abilities · Bentham's fruit</em></p>
<p>The user takes the look of anyone touched, player or creature, and keeps a memory of the faces. Monsters fooled by the look leave the user alone.</p>
<p>Face Touch, Mane Mane Memory.</p>
<h4>Mosa Mosa no Mi</h4>
<p><em>Wooden box · 8 abilities · Binz's fruit (Film Z)</em></p>
<p>Makes the plants around the user grow and obey: thorn whips, vines that hold, a green wall, a root bridge and a plant that devours.</p>
<p>Greenery, Mosa Mosa Dance, Thorn Whip, Vine Grip, Green Wall, Devouring Plant, Root Bridge, Mosa Mosa Kuzushi.</p>
<h4>Nuke Nuke no Mi</h4>
<p><em>Wooden box · 5 abilities · Tanaka's fruit (Film Gold)</em></p>
<p>Passes through walls and floors and takes an ally along, lets shots pass through, and opens a temporary pit under enemies.</p>
<p>Pass Through, Through Illusion, Bottomless Hell, Take Along, Untouched.</p>
<h3>Zoan</h3>
<h4>Tori Tori no Mi, Model: Eagle</h4>
<p><em>Iron box · 7 abilities · Buzz's fruit (Straw Hat Chase)</em></p>
<p>The heavy bird next to the Falcon: slower, tougher, hitting harder, carrying its prey longer, with a gust of wings that turns shots back.</p>
<p>Eagle Assault Point, Eagle Fly Point, Eagle Flight, Talon Strike, Carry Off, Wing Gust, Screech.</p>
<h4>Inu Inu no Mi, Model: Tanuki</h4>
<p><em>Wooden box · 9 abilities · Bunbuku's fruit</em></p>
<p>A round brawler and a small quick animal: a belly drum, a belly bash, a burrow under the ground, and playing dead so monsters lose interest.</p>
<p>Tanuki Heavy Point, Tanuki Walk Point, Tanuki Bite, Tail Swipe, Belly Drum, Belly Bash, Scurry, Play Dead, Burrow.</p>
<h3>Ancient Zoan</h3>
<h4>Kumo Kumo no Mi, Model: Rosamygale Grauvogeli</h4>
<p><em>Iron box · 11 abilities · Black Maria's fruit</em></p>
<p>A giant spider that walks on walls and lays webs. Webs hold enemies and let allies through, a cocoon shuts a target in, and the bite poisons.</p>
<p>Rosamygale Heavy Point, Rosamygale Walk Point, Wall Walker, Hard Gum, Marianette, Oshizumaria, Ikidomaria, Web Trap, Cocoon, Venom Bite, Thread Pull.</p>
<h4>Neko Neko no Mi, Model: Saber Tiger</h4>
<p><em>Iron box · 11 abilities · Who's-Who's fruit</em></p>
<p>An ambush hunter, fast and frail: a pounce, a hold on the throat, and the Six Powers done with fangs.</p>
<p>Saber Tiger Heavy Point, Saber Tiger Walk Point, Saber Bite, Pounce, Throat Hold, Claw Rake, Roar, Evasive Leap, Gagan, Tekkai: Kibasen, Shigan: Madara.</p>
<h4>Ryu Ryu no Mi, Model: Pachycephalosaurus</h4>
<p><em>Iron box · 10 abilities · Ulti's fruit</em></p>
<p>A fast headbutter. Running into enemies knocks them away, and the skull breaks walls, pins a target down and falls like a meteor.</p>
<p>Pachycephalosaurus Heavy Point, Pachycephalosaurus Walk Point, Thick Skull, Skull Smash, Ul-Zugan, Ul-Meteor, Wall Breaker, Pin Down, Tail Sweep, Skull Barrage.</p>
<h4>Ryu Ryu no Mi, Model: Spinosaurus</h4>
<p><em>Iron box · 9 abilities · Page One's fruit</em></p>
<p>A predator that does not let go: claws that make enemies bleed, more damage on bleeding enemies, a jaw that crushes and a leap that lands on them.</p>
<p>Spinosaurus Heavy Point, Spinosaurus Walk Point, Frenzy, Rending Claw, Shred, Cling, Jaw Crush, Paddle Tail, Crushing Leap.</p>
<h4>Ryu Ryu no Mi, Model: Triceratops</h4>
<p><em>Iron box · 11 abilities · Sasaki's fruit</em></p>
<p>The most armoured form of the addon. The frill spins to fly for a while, the horns charge and lift, and the whole triceratops shakes the ground.</p>
<p>Triceratops Heavy Point, Triceratops Guard Point, Thick Hide, Frill Flight, Triceratops Flight, Tamaceratops, Magnumceratops, Heliceratops, Horn Charge, Horn Lift, Ground Stomp.</p>
<h3>Mythical Zoan</h3>
<h4>Batto Batto no Mi, Model: Vampire</h4>
<p><em>Golden box · 11 abilities · Patrick Redfield's fruit (Unlimited World Red)</em></p>
<p>A winged vampire and a giant bat, both flying. The bite drains youth, a darkness covers the area, and every ability is stronger at night.</p>
<p>Vampire Assault Point, Vampire Fly Point, Vampire Flight, Wing Slash, Draining Bite, Give Back, Darkness, Dark Shot, Red Dash, Swarm of Bats, Echolocation.</p>
<h4>Hebi Hebi no Mi, Model: Yamata no Orochi</h4>
<p><em>Golden box · 10 abilities · Kurozumi Orochi's fruit</em></p>
<p>Eight heads and eight lives. The heads bite one after the other, reach far, grab and devour, and the user comes back each time a head is lost.</p>
<p>Orochi Heavy Point, Orochi Guard Point, Eight Lives, Multi Bite, Long Neck, Devour, Eightfold Strike, Coiled Guard, Jaw Grab, Thrash.</p>
<h4>Hito Hito no Mi, Model: Onyudo</h4>
<p><em>Golden box · 8 abilities · Onimaru's fruit</em></p>
<p>The giant monk of the legends: a giant with a long reach, wide sweeps, a stomp, a guard that blocks from the front and a gaze that frightens.</p>
<p>Onyudo Heavy Point, Onyudo Guard Point, Great Sweep, Long Thrust, Monk's Guard, Giant's Stomp, Dread Gaze, Earth Splitter.</p>
<h3>Changes to the fruits of 1.0.0</h3>
<ul>
<li><strong>Allies are spared.</strong> Sweeps, holds, pulls and projectiles no longer touch the pet of another player, and no longer hit a crew mate.</li>
<li><strong>An ability that finds no target costs half a second</strong>, not its full cooldown.</li>
<li><strong>Armament Haki works on the abilities.</strong> Hardening strengthens the blows of the body, Imbuing the weapons and thrown objects.</li>
<li><strong>Tooltips.</strong> Every ability shows its damage type as an icon and its real numbers: total damage of a multi-hit, durations, costs. Forms show their bonuses as stats.</li>
<li><strong>Inu Inu no Mi, Model: Wolf.</strong> The night bonuses of Yako are stats shown in its tooltip (speed, attack damage, healing), and the screen no longer blinks.</li>
<li><strong>Fuwa Fuwa no Mi.</strong> Item Hassha does 8 damage every 1.5 seconds (it was 12 every half second).</li>
<li><strong>Mori Mori no Mi.</strong> The void and <code>/kill</code> are no longer survived (fixed in AkumaLib, for every Logia).</li>
<li><strong>Gasha Gasha no Mi.</strong> Desmontar gives back half of what a thing is made of, and only when one recipe makes it: no more duplication.</li>
<li><strong>Flying Zoans.</strong> A player who leaves the game in the air lands without damage when coming back.</li>
<li><strong>Whole forms</strong> of the Wolf, the Falcon, the Kabutomushi and the Suzumebachi have their eyes redrawn.</li>
<li>Many fixes found by replaying every kit, alone and with two players.</li>
</ul>
<h3>Also</h3>
<ul>
<li>A server chooses the creatures a power works on with entity tags (data packs): <code>inomissing:bosses</code> for the bodies that holds last less on, <code>inomissing:hobi_immune</code>, <code>inomissing:numa_unheld</code>, <code>inomissing:thrown_weapons</code>.</li>
<li>Every status effect has its icon, and every Logia its own particles.</li>
</ul>
</div>

## 1.0.0 { #v1-0-0 }

<small>Released 2026-10-05 · [Download](https://www.curseforge.com/minecraft/mc-mods/missing-missing-no-mi/files/9069580)</small>

<div class="changelog-body" markdown="0">
<p>The first release. A Forge addon for <strong>Mine Mine no Mi</strong> that adds the Devil Fruits of <em>One Piece</em> the base mod does not have yet: <strong>21 fruits and 178 abilities</strong>, from the manga, the anime and the films. Every fruit keeps its name and its techniques from the work, drops from the base mod's own Devil Fruit boxes and stands in its Devil Fruits creative tab, sorted by type like the base mod's own.</p>
<p>Requires Minecraft <strong>1.20.1</strong>, Forge <strong>47+</strong>, <strong>Mine Mine no Mi</strong> 0.11.5 and <strong>AkumaLib 4.0.0</strong> or newer. Client and server.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>. Six fruits fly (Fuwa Fuwa, Guru Guru, Mori Mori, Tori Tori Model: Falcon, both Mushi Mushi); with the default setting the server kicks their users for flying.</p>
<hr>
<h3>Logia</h3>
<h4>Mori Mori no Mi</h4>
<p><em>Golden box · 10 abilities · Aramaki's fruit</em></p>
<p>A body of living wood fed by the sun: roots, branch spears, a wooden golem that the user grows back from, and a flower that spins to fly.</p>
<p>Logia Invulnerability Mori, Kogosei, Ryokuka, Jukon, Edayari, Kinniku Mori Mori, Wakagi, Bokarin, Hanaguruma, Hisho.</p>
<h4>Numa Numa no Mi</h4>
<p><em>Golden box · 11 abilities · Caribou's fruit</em></p>
<p>The ground turns to swamp and swallows what stands on it. Mud arms hold enemies in place, a wave of mud runs ahead, and the swamp stores arrows and items to spit them back out.</p>
<p>Logia Invulnerability Numa, Numa Numa no Gatling Gun, Numachi, Numa Kyu, Hikizuri Komi, Numa Sensui, Numa Kura, Doro Nami, Numa no Te, Haki Dashi, Sokonashi Numa.</p>
<h3>Paramecia</h3>
<h4>Fuwa Fuwa no Mi</h4>
<p><em>Golden box · 10 abilities · Shiki's fruit</em></p>
<p>Free flight, items lifted and thrown, lion heads raised from the ground, and a boat that flies with its passengers.</p>
<p>Fuyu, Item Kaiten, Item Hassha, Shishi Odoshi, Shishi Odoshi: Chimaki, Zanpa, Shishi Funjin, Ryuki, Tatsumaki, Fusen.</p>
<h4>Gasha Gasha no Mi</h4>
<p><em>Golden box · 10 abilities · Douglas Bullet's fruit</em></p>
<p>Takes blocks apart and builds with the pieces: a wall, a cannon, a turret, a soldier, and a colossus.</p>
<p>Desmontar, Taller, Muralla, Cañón Armado, Torreta, Soldado, Unión Armado, Ultimate Faust, Blindado, Det Sterkeste Strike.</p>
<h4>Ishi Ishi no Mi</h4>
<p><em>Golden box · 8 abilities · Pica's fruit</em></p>
<p>The user merges with stone, travels inside it, strikes out of it and rises as a stone giant.</p>
<p>Stone Mass, Stone Assimilation, Pulpostone, Charlestone, Ishiusu, Bitestone, Ishi Kobushi, Stone Giant.</p>
<h4>Buki Buki no Mi</h4>
<p><em>Iron box · 8 abilities · Baby 5's fruit</em></p>
<p>The body becomes weapons: sword, revolver, gatling, sickle, flying disk, and a missile the user pilots.</p>
<p>Espada Girl, Revolver Girl, Revolver Leg, Gatling Girl, Sickle Girl, Fire Girl, Missile Girl, Flying Disk Girl.</p>
<h4>Hira Hira no Mi</h4>
<p><em>Iron box · 7 abilities · Diamante's fruit</em></p>
<p>Steel that ripples like cloth: a sword that unrolls, a sword folded into a bull-headed mace, a steel cape, ground that waves like a flag, and spiked iron balls that rain down.</p>
<p>Vipera Glaive, Corrida Glaive, Army Bandera, Death Enjambre, Steel Cape, Lock, Flag Body.</p>
<h4>Hobi Hobi no Mi</h4>
<p><em>Iron box · 7 abilities · Sugar's fruit</em></p>
<p>Turns creatures and players into toys. Toys under contract obey, can be ordered to fight harder, and one toy can be given its shape back.</p>
<p>Omocha, Keiyaku, Little Black Bears, Atamawari Ningyo, Noroi, Zettai Meirei, Kaijo.</p>
<h4>Pamu Pamu no Mi</h4>
<p><em>Iron box · 9 abilities · Gladius's fruit</em></p>
<p>Bursts blocks, items and worn armour, never a body. The user's own body swells into a balloon that bursts when hit.</p>
<p>Met Punc, Bracchium, Jirai Punc, Punc Bala, Catapult Punc, Punc Rock Fest, Punc Hair, Fashion Punc, Punc Rock Super Arena.</p>
<h4>Ton Ton no Mi</h4>
<p><em>Iron box · 7 abilities · Machvise's fruit</em></p>
<p>Weight changed at will: light enough to float, then dropped from above at one of four weights. A knuckle, a stomp, a tackle and a press on the ground.</p>
<p>Float, Vise, Heavy Body, Senton Knuckle, Hyakuton Stomp, Manton Tackle, Senton Press.</p>
<h4>Ami Ami no Mi</h4>
<p><em>Wooden box · 7 abilities · Largo's fruit</em></p>
<p>Nets of every kind: plain, iron, barbed, burning, boiling, and a dome.</p>
<p>Mucho Neto Net, Neto Net Hoso Mo, Mucho Cho Shi Mo, Mucho Tetsujo Mo, Mucho Kaji Mo, Millionet, No Shock Taimo.</p>
<h4>Ato Ato no Mi</h4>
<p><em>Wooden box · 8 abilities · Jora's fruit</em></p>
<p>Turns the world into art: an art cloud, a mosaic floor, a sculpture, and shots that fall as still lifes.</p>
<p>Broken-Fu Art, Dying Art, Fukugen, Heaven's Do Art, Panorama Art, Still Life Art, Mosaic Art, Readymade Art.</p>
<h4>Choki Choki no Mi</h4>
<p><em>Wooden box · 8 abilities · Inazuma's fruit</em></p>
<p>Scissor hands that cut the ground like paper: walls, a bridge that climbs, and cuts that open armour.</p>
<p>Hasami, O Kanabashi, Keep Out, Kirikabe, Kamikiri, Dai Setsudan, Kirisaki, Kami Hashi.</p>
<h4>Giro Giro no Mi</h4>
<p><em>Wooden box · 5 abilities · Viola's fruit</em></p>
<p>Sees through walls and far away, reads minds, and throws whales made of tears.</p>
<p>Giro Giro Vision, Peeping Mind, Senrigan, Hierro Lagrima: Mekujira, Insight.</p>
<h4>Guru Guru no Mi</h4>
<p><em>Wooden box · 7 abilities · Buffalo's fruit</em></p>
<p>Limbs that spin like propellers: flight, wind, and a human top.</p>
<p>Puropera, Toppu: Matasaburo, Guru Guru Toshaho, Suketo, Senpu, Hiko, Kaiten Ningen.</p>
<h4>Kama Kama no Mi</h4>
<p><em>Wooden box · 8 abilities · Eric's fruit</em></p>
<p>Sickle nails and blades of air: single cuts, flurries, a dash through the enemy and a ring of blades.</p>
<p>Kama Tsume, Kama Kama no Kamaitachi, Kama Kama no Tsumujikaze, Kama Kama no Kamaitachi Midareuchi, Kama Kama no Renzan, Kama Kama no Tsuji Giri, Kama Kama no Kiri Harai, Kama Kama no Enbu.</p>
<h4>Nui Nui no Mi</h4>
<p><em>Wooden box · 7 abilities · Leo's fruit</em></p>
<p>Sews enemies to the ground and to each other, sews their arms, mends, and swings on a thread.</p>
<p>Nuitsuke, Nuiawase, Haute Couture: Patchwork, Tsukuroi, Hodoki, Ude Nui, Nui Tobi.</p>
<h3>Zoan</h3>
<h4>Inu Inu no Mi, Model: Wolf</h4>
<p><em>Iron box · 11 abilities · Jabra's fruit</em></p>
<p>A wolf and a wolf-man, with the wolf's own Rokushiki: a bite, a howl that weakens, tracking by scent, and the Ten Finger Pistol.</p>
<p>Wolf Walk Point, Wolf Heavy Point, Kamitsuki, Shippu, Toboe, Kyukaku, Yako, Jusshigan, Gekko Jusshigan, Rankyaku: Koro, Tekkai Kenpo: Roga no Kamae.</p>
<h4>Mushi Mushi no Mi, Model: Kabutomushi</h4>
<p><em>Iron box · 10 abilities · Kabu's fruit</em></p>
<p>A rhinoceros beetle that flies and carries a rider: the horn, four arms, a ram through blocks, and a shell that turns shots back.</p>
<p>Kabutomushi Heavy Point, Kabutomushi Walk Point, Kabutomushi Flight, Kabutomushi Rideable, Beetle Upper, Horn Toss, Horn Dive, Four Arm Rush, Shell Guard, Beetle Ram.</p>
<h4>Mushi Mushi no Mi, Model: Suzumebachi</h4>
<p><em>Iron box · 9 abilities · Bian's fruit</em></p>
<p>A hornet that flies: stings that poison and numb, a spray of venom, a swarm, and a bite.</p>
<p>Suzumebachi Heavy Point, Suzumebachi Walk Point, Suzumebachi Flight, Stinger, Pink Hornets, Needle Dash, Venom Spray, Numbing Sting, Mandible Bite.</p>
<h4>Tori Tori no Mi, Model: Falcon</h4>
<p><em>Iron box · 11 abilities · Pell's fruit</em></p>
<p>A falcon that flies and carries a rider: talons, a stoop from the sky, thrown feathers, and eyes that mark everything around.</p>
<p>Falcon Assault Point, Falcon Fly Point, Falcon Flight, Falcon Rideable, Tobizume, Tsukami Otoshi, Hane Arashi, Kyukoka, Kagizume, Hayabusa no Me, Hane Tsubute.</p>
<h3>Also</h3>
<ul>
<li>Each fruit is as common in its box as a Mine Mine no Mi fruit of the same tier. The fruits are listed in data files, so a modpack or a server can move one to another box, make it rarer or take it out with a data pack.</li>
<li>The Zoans have their own models for every form, and many techniques have their own: nets, mud, steel, toys, feathers, sculptures.</li>
<li><strong>Curios</strong> is optional: with it, a cape worn in the back slot counts for the Hira Hira no Mi's Steel Cape.</li>
<li>A server can protect creatures from the Hobi Hobi no Mi with the entity tag <code>inomissing:hobi_immune</code>. Bosses, and pets tamed by somebody else, are never made toys.</li>
</ul>
</div>
