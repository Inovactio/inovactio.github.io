# Changelog

Every Rework Rework no Mi release, newest first. The mod is for Minecraft 1.21.1 (NeoForge) only.

## 3.0.0 for Minecraft 1.21.1 { #v3-0-0 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2027-01-02 · [Download](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi/files/10823577)</small>

<div class="changelog-body" markdown="0">
<p><strong>Eleven more of Mine Mine no Mi's Devil Fruits made again from scratch: Magu, Hie, Goro, Gura, Kira, Doa, Baku, Sabi, the
Phoenix, the Brachiosaurus and the Bison.</strong> Each has new abilities, new models and animations, new icons and a new awakening, and
NPCs fight with it. That makes 26 fruits. The first fifteen get better too: Takt lifts the ground itself, blows no longer go through
walls, and awakened Zoans wear the smokes of the anime.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or newer
and <strong>AkumaLib 7.5.0</strong> for 1.21.1 or newer. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update Rework and AkumaLib together, on the server and on every client</strong>: this version does not start with an older
AkumaLib.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>: the Moku Moku no Mi, the Phoenix and the giant of the Goro Goro no
Mi fly, and the default setting kicks their user.</p>
<p>⚠️ <strong>Eleven more originals go away.</strong> The new fruits take the place of the originals everywhere, as the first fifteen did. A
player who already ate one gets the new fruit when they log in, with its abilities in the same slots of the combat bar, and
loses nothing else but the original's ice sword (Hie Hie). <strong>The abilities that are all new are unlocked, but not on the bar</strong>: put them
there from the abilities screen. An original in a chest or an inventory turns into the new one. To keep an original, put its id in <code>keptFruits</code>, in
the <code>[replacedFruits]</code> part of <code>config/akumalib-server.toml</code>, before you start the server.</p>
<p>⚠️ <strong>Some of these fruits change the land for good</strong>: the craters of Gura, Goro, Sabi, Magu and Baku, and the awakened lands. Server
options, listed below, give most of it back, or break nothing. Protected areas are always spared, and what an NPC breaks comes back.</p>
<hr />
<h2>New fruits</h2>
<p>All damage figures are before armour, for a user of a man's size.</p>
<ul>
<li><strong>Magu Magu no Mi</strong> (Logia): slow and heavy, with real lava. <strong>Dai Funka</strong>, a giant fist through every foe (30 damage), leaves lava
    for good in its crater; <strong>Ryusei Kazan</strong> is a volley or a rain of fists (20); <strong>Inugami Guren</strong> a hound that runs along the
    ground and bites (18); <strong>Meigo</strong> a claw worth 24 damage and 14 % of the foe's full health, whose wound halves healing. With
    <strong>Lava Flow</strong>, <strong>Magma Coating</strong>, an eruption under the foe, a punch in two blows, and a dive under the ground. The user swims in lava, and
    water hardens under their steps. Awakened: <strong>Shakunetsu Jigoku</strong>, 32 blocks of molten land with three volcanoes that follow the
    user.</li>
<li><strong>Hie Hie no Mi</strong> (Logia): blows leave notches of cold. Three slow a foe more and more, the fourth <strong>freezes</strong> them into a
    statue, and the blow that breaks it hurts more. Lances, a bird of ice 28 blocks far (20 damage), a wave that holds the feet,
    an ice sword, a wall, a great block that falls where you look (30), and <strong>Kudakegōri</strong>, which lets a blow break only a statue of you.
    <strong>Ice Age</strong> freezes 48 blocks around, the sea too. The user walks on water, glides on a road of ice and hides inside ice.
    Awakened: <strong>Eikyu Todo</strong>, 32 blocks of frozen land under a blizzard and an aurora.</li>
<li><strong>Magma against ice</strong>: the two Logias touch each other without Haki. When their shots cross, the stronger user's goes on with half its
    damage. Where their awakened lands meet stands a wall of steam.</li>
<li><strong>Goro Goro no Mi</strong> (Logia): cross a field in a flash with <strong>Spark Step</strong>, up to 100 blocks, and travel inside metal. <strong>El Thor</strong> falls
    from the sky where you look (32 damage), <strong>Hino</strong>, <strong>Kiten</strong> and <strong>Julungul</strong> are a bird, a wolf and a dragon of lightning, <strong>Volt Amaru</strong>
    turns you into a flying giant 5 blocks tall, and <strong>Raigo</strong> drops a ball of storm that leaves a black crater (50). Rain makes your
    lightning 20 % stronger, a thunderstorm 50 %. Brought down, your heart can start again, once every 10 minutes. Awakened: <strong>Raigeki
    Koya</strong>, 32 blocks around struck by lightning, for up to 2 minutes. Bolts also fall on it by themselves,
    rain or not, and if the land stays, so do they: then they strike any player and any monster.</li>
<li><strong>Gura Gura no Mi</strong> (Paramecia): Whitebeard's quakes. What your fist breaks bursts again 1.5 s later, for 30 % of the blow.
    <strong>Hakua</strong> sends a wave through every foe (22 damage), <strong>Gurash</strong> makes the ground fall in (22), <strong>Gekishin</strong> deals 24 and 14 % of the
    foe's full health, <strong>Kabutowari</strong> drives a head into the ground (26), <strong>Tenchi Meido</strong> throws up everyone within 14 blocks (17), and
    <strong>Shima Yurashi</strong> tilts the whole place three times: jump to avoid it. Hakua, Gurash and Shingen no Ichigeki each have a second form with the
    ALT key. Craters and rifts stay, with the trees and houses they take. Awakened: <strong>Tenchi Hokai</strong> cracks the sky for 30 s,
    24 blocks around, the ground rises and splits, then the sky falls.</li>
<li><strong>Kira Kira no Mi</strong> (Paramecia): <strong>Diamond Body</strong> stops 75 % of blades and shots, half of other blows and a quarter of Armament
    Haki, for up to 60 seconds. <strong>Brilliant Punk</strong>, a shoulder charge, carries off the first foe and breaks a wall (30 damage); <strong>Octagon
    Hammer</strong> splits the ground (20); <strong>Cabochon Knuckle</strong> breaks a guard (16); <strong>Briolette</strong> leaps and comes down hard (14); <strong>Table Cut</strong>
    leaps before an ally and stops what comes from the front. Awakened: <strong>Kira Sekai</strong>, 32 blocks of diamond, crystals that come out under foes, a
    light that runs between them, and one last charge (40).</li>
<li><strong>Doa Doa no Mi</strong> (Paramecia): doors, in any wall that is not protected, and nothing is ever broken. <strong>Door Door</strong> takes you through up to 8
    blocks of wall, and <strong>Open House</strong> leaves the way open for everyone. <strong>Air Door</strong> hides you in a green world for as long as you
    hold your breath, 24 seconds, alone or with friends. <strong>Back Door</strong> strikes from behind a foe up to 24 blocks away (12 damage), <strong>Ankle Door</strong>
    holds their feet, <strong>Trapdoor</strong> drops them from 10 blocks up (20), <strong>Kaiten Door</strong> makes their steps go astray, and <strong>Door Slam</strong> brings
    down a slab of ground (24). Awakened: <strong>Doa Sekai</strong>, 32 blocks around for 20 s, three great slabs fall with holes in the shape of a
    man (30, 30, then 50 damage). Stand in a hole!</li>
<li><strong>Baku Baku no Mi</strong> (Paramecia): eat the walls, swallow your foes. Your stomach holds eight bites, and your abilities spend them; a block
    held in the hand or any food fills it too. <strong>Baku Munch</strong> bites a wall or a foe 5 blocks away, <strong>Devouring Rush</strong> swallows the first foe on
    its way and spits them out, <strong>Yukigesho</strong> digs under the ground and shuts a giant mouth on everyone above (18 damage), <strong>Bero Cannon</strong>
    shoots what you ate, <strong>Ningen Heiki</strong> fires from your whole body (28), and <strong>Slim Up</strong> makes you thin and very fast for 10 seconds.
    <strong>Baku Baku Factory</strong> is a crafting table in your belly, and two creatures swallowed come out as one that fights for you.
    <strong>Baku Baku Shock</strong> turns you into what you ate
    the most, a house, a tree, a cannon..., twice as big, for as long as you have something in your stomach: six forms, each with its own strength, that shoot every 2 seconds (16 damage). Baku Munch no longer gives blocks. Awakened: <strong>Baku
    Baku Sekai</strong>, the ground becomes a mouth 32 blocks around and bites three times (25, 25, then 40 damage).</li>
<li><strong>Sabi Sabi no Mi</strong> (Paramecia): what you touch rusts. A rusted weapon hits half as hard, rusted armour protects half as much; a foe
    without iron is slower and weaker. Bullets and iron blades cannot hurt you without Haki. <strong>Rust Grip</strong> holds a foe, <strong>Rust Rush</strong> charges in
    a crust that stops a shot, <strong>Blade Catch</strong> turns the blade that strikes you to dust for 4 seconds, and <strong>Rust Break</strong> does it for good to
    iron doors, bars and blocks. Gold, diamond, netherite and seastone never rust. Awakened: <strong>Sabi Sekai</strong>, a wave of rust 32 blocks around (45
    damage) or 64 straight ahead (60). Jump over it!</li>
<li><strong>Tori Tori no Mi, Model: Phoenix</strong> (mythical Zoan): blue fire that closes wounds. Part of every blow you take comes back in 3
    seconds, as long as the <strong>Flame</strong> gauge lasts; Haki and Seastone shut the wounds. A hybrid with talons, or a whole phoenix four
    blocks high that an ally can ride, and both fly. <strong>Ongle</strong> (16 damage), <strong>Hoo-in</strong> (22), <strong>Bluebird</strong> (20), <strong>Fushicho no Goen</strong>, <strong>Tsubasa
    Embrace</strong> (12) and <strong>Tensei no Soen</strong>, a dive (32), strike; <strong>Saisei no Hono</strong> and <strong>Nashi no Tsubute</strong> heal you and your allies, and
    <strong>Fujiazami</strong> opens a shield of flame before a friend. Awakened: <strong>Fushicho no Mezame</strong>, a phoenix 20 blocks wide and a field that heals
    (40), and a rebirth from your own ashes, every 5 minutes at most.</li>
<li><strong>Ryu Ryu no Mi, Model: Brachiosaurus</strong> (ancient Zoan): a colossus 10.5 blocks high, or a massive hybrid. <strong>Brachio Bomber</strong> leaps and comes
    down head first (20 damage, 50 for the whole beast), <strong>Neck Ram</strong>, <strong>Brachio Grab</strong>, <strong>Brachio Tail</strong> and <strong>Brachio Stomp</strong> throw, hold, sweep
    and pin, and <strong>Brachio Shelter</strong> stops the shots aimed at the allies behind you. An ally can ride it. Three more abilities are for
    cyborgs only and run on cola: <strong>Black Coffee</strong>, a beam, <strong>Bry Pan</strong>, steel pincers, and <strong>Brachiojaurus</strong>. Awakened: <strong>Brachio Tower</strong>, the
    neck rises and falls like a tower, 24 blocks long (36 and 60).</li>
<li><strong>Ushi Ushi no Mi, Model: Bison</strong> (Zoan): Dalton's fruit, a hybrid and a beast faster than most horses that an ally can ride. <strong>Fiddle Banff</strong>
    rushes through a whole line (16 damage, 24 with the key held), <strong>Bison Smash</strong> gallops where you look for three seconds (18), <strong>Horn Lock</strong>
    holds a foe brow against brow and breaks a guard (16), <strong>Herd Guard</strong> shields your allies from shots, and <strong>Bison Leap</strong> and <strong>Bison Toss</strong>
    finish the kit. At a gallop, the beast shoves whoever it meets. Awakened: <strong>Bison Colossus</strong>, eight blocks high, then a charge 40 blocks
    long (64 in all). Kokutei Cross is gone, Horn Lock takes its place.</li>
</ul>
<p>Awakenings follow Mine Mine no Mi's server option "Enable Awakenings", off by default. Every ability and every figure is on the pages of the fruits.</p>
<h2>For servers</h2>
<p>In <code>config/inorework-server.toml</code>, one part for each fruit:</p>
<ul>
<li><strong>Ground that stays broken</strong>: <code>guraBreaksNature</code> and <code>guraBreaksBuildings</code>, <code>goroBreaksNature</code> and <code>goroBreaksBuildings</code>, <code>sabiBreaksIron</code>. <code>KEEP</code>
    (by default) leaves it broken, <code>GIVE_BACK</code> puts it back, <code>NONE</code> breaks nothing.</li>
<li><strong>Size of the awakened lands</strong>: <code>maguLandRadius</code>, <code>hieLandRadius</code> and <code>goroLandRadius</code>, 32 blocks by default, 8 to 64.</li>
<li><strong>Gura Gura</strong>: <code>guraSkyHeight</code> and <code>guraRisingRadius</code>. <strong>Doa Doa</strong>: <code>doaWalls</code>, which walls its doors open. <strong>Sabi Sabi</strong>: <code>sabiIronWear</code>, what
    iron loses each time it rusts.</li>
<li><strong>Goro Goro</strong>: <code>goroLandLightningSeconds</code>, 3 by default, the least time between two bolts on his land (0: none), and
    <code>goroLandLightningDamage</code>, 4 by default (0: only seen and heard).</li>
<li>In <code>config/akumalib-server.toml</code>: <code>logiaAwakeningTerrain</code> for the lands of the Logias, <code>awakeningTerrain</code> for those of the other fruits.</li>
</ul>
<h2>New for the first fruits</h2>
<ul>
<li><strong>Ope Ope: Takt lifts the ground.</strong> Press to raise a mass of earth 11 blocks wide and keep it over your head, press again to throw
    it. Hold the key to take more, up to 25 blocks wide. It crashes down and shatters, 15 to 30 damage; awakened, 15 to 35 blocks wide
    and up to 45 damage. You can carry it for 8 seconds, without striking or using another ability. The ground closes under your feet
    as you walk, so you never fall in your own hole, and a wall or a roof protects from it.</li>
<li><strong>Ope Ope: Takt holds a body the same way</strong>: press to catch it, it stays up and follows your finger, press again to throw
    it where you look. How long you hold it depends on the doriki of both: 3 seconds between equals, 1 to 6 on a player and up to 8
    on anything else. Not thrown in time, it falls unhurt.</li>
<li><strong>Hito Hito: Monster Point is 9 blocks tall</strong> (6 before). Damage, health and cooldowns do not change. Like a giant, it walks
    through leaves, is not held by vines or cobwebs, and wades where a man swims.</li>
<li><strong>The awakening smokes of the anime.</strong> The Leopard is wrapped in a rope of dark flames and the Giraffe wears a collar with two
    wings of flames. The awakened Points of the Hito Hito wear a ring of white
    cotton. Every other awakened Zoan wears the new flowing scarf; the Phoenix keeps its own. To keep the old smoke: <code>classicSmoke = true</code>, in
    <code>config/akumalib-client.toml</code>.</li>
<li><strong>The greatest abilities are heard from far away</strong>, fainter and duller with the distance: Dai Enkai and Black Hole from 96
    blocks, an awakening from 160.</li>
</ul>
<h2>Changed</h2>
<p>All damage figures are before armour.</p>
<ul>
<li><strong>No blow goes through a wall any more.</strong> Walls, floors, shut doors and glass now stop some thirty abilities that went
    through them, like Kyokaen, White Snake, Tidal Wave or Heavy Suplex. A low wall, an open door or a corner still hides nobody, and
    a quake of the ground goes under walls, but not to another storey.</li>
<li><strong>One rule for what a miss costs.</strong> What leaves you (a shot, a ray, a wave, a zone, a charge) costs its whole cooldown, hit or not. A blow
    or a hold at arm's length that finds nobody costs only 3 seconds. Most blows of the Hito Hito, the Allosaurus, the Leopard and the Giraffe, Kyubi Rush and Mogura Banana
    cost their whole cooldown before; Spring Launcher, Spring Death Hammer, Counter Shock, Shock Wille, Puncture Wille and Radio Knife cost only half a second.
    A press that starts nothing still costs half a second. Shugan: Oren, Gamma Knife and Ancient Devour still cost their whole cooldown, and so does Spring
    Catch now (half of it before). The tooltips say it: "Cooldown if you miss".</li>
<li><strong>Yami Yami: its strongest abilities hit harder.</strong><ul>
<li><strong>Kurouzu</strong>: 24 damage, 36 awakened (16 and 24 before). <strong>Dark Matter</strong>: 24 damage, 36 awakened (14 and 21 before).</li>
<li><strong>Black Hole</strong>: a foe thrown out of the darkness, by Black Hole itself or by <strong>Liberation</strong>, takes 16 damage and 8 % of
    its full health, 1.5 times that awakened (8 damage before, 12 awakened).</li>
<li>One Black Hole never takes more than 75 % of a foe's full health, nor more than 100 health from a creature or an NPC.</li>
<li>⚠️ NPCs with this fruit hit harder too: their Kurouzu now kills a player who has 20 health and no armour.</li>
</ul>
</li>
<li><strong>Leopard: Sai Dai Rin: Rokuogan</strong> deals 36 damage, and 40 to a foe held by the tail (24 and 28 before). Awakened: 54 and
    60 (36 and 42 before). It still ignores armour.</li>
<li><strong>Three awakenings are cast standing still, on the ground</strong>: Dai Enkai: Shodo, Hakuryo and Mugen Ankoku. In the air the slot is grey
    and costs nothing. You can still end them from anywhere. The abilities that move you, like Heat Dash or White
    Launcher, wait for the end of the cast.</li>
<li><strong>Held or frozen by someone, you no longer leave with an ability that moves you</strong>, like Ferocious Leap, Spring Hopper, Barrier Step or
    Sparkling Daisy. Refused, it costs nothing, and the rest of your kit still works.</li>
<li><strong>Holds like Mauling, Crunch or Heavy Suplex let go</strong> of a body that dodges or turns to its element. Hardening
    Haki keeps hold of a Logia's body. Nothing slips out of Tail Hold.</li>
<li><strong>Allosaurus Roar and Monster Roar fail in a silence</strong>, the one of R-ROOM: Silent too, and whoever is in one does not hear them.</li>
<li><strong>The Straw Man Giant attacks whoever your abilities wound</strong>, as it did for a blow by hand.</li>
<li><strong>NPCs no longer stand idle between two abilities</strong>: they come close and strike with their fists. An NPC of an unusual
    size is as tall as a player like it once in a whole Zoan form.</li>
<li><strong>An NPC with the Ope Ope no Mi</strong> no longer heals someone who is attacking it.</li>
<li><strong>Tooltips tell what an awakening changes</strong> only once your fruit is awakened.</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Yami Yami: Black World and Dark Matter</strong> no longer burn with the Mera Mera's orange flames.</li>
<li><strong>Wara Wara: Life Minus</strong> passed an ability's damage on 2.5 times too strong. The straw doll, and the foe whose life it
    holds, now take what the ability is worth. <strong>Justice</strong> gives back half of that same figure. Punches and weapons were
    already right.</li>
<li><strong>Mogu Mogu: a foe thrown against a wall</strong> at the end of Mogurazuka Highway is really stunned: it
    cannot walk for 1 s, 2 s awakened. It could still walk before.</li>
<li><strong>Leopard: awakened Tekkai: Utsugi</strong> gives back 8 to 30 damage, as its tooltip says (12 to 45 before).</li>
<li><strong>A rush that meets a wall ends there at once</strong>, even if you look around meanwhile, for Full Sprint, Predator Rush, Heat Dash,
    Sparkling Daisy and seven others. It also ends Kyukoka's dive, and crushes a player thrown by Washizukami.</li>
<li><strong>Heat Dash</strong> goes its whole length even when the server freezes for a moment, and no longer strikes, or stops on, an enemy right behind
    you or beside your path.</li>
<li><strong>A thrown trident, sword, spear or chakram is no longer lost</strong> when Hibashira, Kyokaen, a barrier, Amputate or an awakened Heavy Gong
    stops it: it falls and stays its owner's. Sent back by Barrier Racket or Coil Guard, it is still its owner's too.</li>
<li><strong>Yami Kyushu keeps the arrow or shot that strikes its guard</strong>, to be thrown back later. It used to fall to the ground.</li>
<li><strong>Awa no Ori, Relax Hour and Foxy Face Bombs</strong> no longer start on the other side of a door or a glass pane you stand against,
    and <strong>Barrier Crash</strong> and its Big Hand stop at any pane or door on their way.</li>
<li><strong>An ability cut short by a protected area</strong> no longer leaves its pose, its size or a slow-down behind.</li>
<li><strong>A Logia awakening no longer ends at once</strong> when the key is pressed once too often: Dai Enkai: Shodo, Hakuryo and Mugen
    Ankoku. <strong>Dai Enkai: Shodo</strong> raises no more pillars of fire once its user is dead.</li>
<li><strong>On a slope, the Yami Yami's darkness</strong> covers the sides of the steps too, and no longer looks cut.</li>
<li><strong>White Hound, Sparkling Daisy, Horn Toss, Machi Otoshi and Dai Enkai: Shodo</strong> no longer fill the server log with an error when a blow sent
    back kills their user.</li>
<li><strong>Allosaurus: the 3 extra damage of Heavy Point with a sword or an axe</strong> no longer stays on once you are out of the form.</li>
<li><strong>Giraffe: the Pasta Machine</strong> no longer makes the body jump to a giant size for a moment.</li>
<li><strong>Hito Hito: the abilities of a Point you left</strong> cool down at the right speed on a server that runs late.</li>
<li><strong>The Moku Moku no Mi counts as a Logia</strong> for the advancements and the recipe of the Devil Fruit encyclopedia.</li>
</ul>
</div>

## 2.0.0 for Minecraft 1.21.1 { #v2-0-0 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-26 · [Download](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi/files/10631286)</small>

<div class="changelog-body" markdown="0">
<p><strong>Nine more of Mine Mine no Mi's Devil Fruits made again from scratch: Yami, Ope, Moku, Noro, Supa, Awa, Hito, Mogu and
the Allosaurus.</strong> Each has new abilities, new models and animations, new icons and a new awakening, and NPCs fight with
it. The first six fruits get better too: all of Mera Mera's fire is drawn again, three awakenings now reach 24 blocks, and
the abilities show in first person.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.1</strong> or newer
and <strong>AkumaLib 7.4.0</strong> for 1.21.1 or newer. Install it on the client and on the server.</p>
<p>⚠️ <strong>Update Rework and AkumaLib together, on the server and on every client</strong>: this version does not start with an older
AkumaLib.</p>
<p>⚠️ <strong>Servers: set <code>allow-flight=true</code></strong> in <code>server.properties</code>: the Moku Moku no Mi flies, and the default setting kicks its
user.</p>
<p>⚠️ <strong>Nine more originals go away.</strong> The new fruits take the place of the originals everywhere, as the first six did. A
player who already ate one gets the new fruit when they log in, with its abilities in the same slots of the combat bar, and
loses nothing else. <strong>The abilities that are all new are unlocked, but not on the bar</strong>: put them there from the abilities
screen. An original in a chest or an inventory turns into the new one. To keep an original, put its id in <code>keptFruits</code>, in
the <code>[replacedFruits]</code> part of <code>serverconfig/akumalib-server.toml</code>, before you start the server.</p>
<hr />
<h2>New fruits</h2>
<ul>
<li><strong>Yami Yami no Mi</strong> (Logia): the user's darkness swallows foes, shots, items and the ground itself, and <strong>Liberation</strong>
    throws it all back. <strong>Kurouzu</strong> draws the first foe within 24 blocks into the user's hand and holds them 3 s without
    their Devil Fruit. <strong>Black Hole</strong> covers up to 14 blocks around the user, <strong>Black Road</strong> runs 24 blocks ahead, and in
    the dome of <strong>Black World</strong> foes see only 3 blocks. The price: the user dodges nothing and every attack hurts 1.5 times
    as much. Awakened: <strong>Mugen Ankoku</strong>, the land goes dark in three tiers and swallows up to 3 foes every 5 s.</li>
<li><strong>Ope Ope no Mi</strong> (Paramecia): hold <strong>ROOM</strong> to open a sphere of 12 to 36 blocks; the other abilities work inside it.
    <strong>Shambles</strong> changes places with a body, an item, a shot or a block. <strong>Amputate</strong> cuts foes apart without hurting them.
    <strong>Mes</strong> takes a heart, an item that can be squeezed from anywhere and taken back. <strong>Gamma Knife</strong> and <strong>Counter Shock</strong>
    go through armour. <strong>Scan</strong>, <strong>Takt</strong>, <strong>Curtain</strong>, <strong>Injection Shot</strong>, <strong>Operation</strong> and a swap of minds complete the
    kit. All of it costs <strong>stamina</strong>, shown on a gauge: 100, and the more doriki the user has, the less they pay. Awakened:
    a ROOM up to 48 blocks, 200 stamina, <strong>R-ROOM</strong> thrown on a foe, and <strong>K-ROOM</strong> with <strong>Shock Wille</strong> and <strong>Puncture
    Wille</strong>.</li>
<li><strong>Moku Moku no Mi</strong> (Logia): smoke that marks, holds and strikes. A smoked foe is seen through walls for up to 6 s, and can be
    pulled in or lifted by its own smoke. <strong>White Out</strong> holds everyone in a cone, <strong>White Snake</strong> seizes one foe, <strong>White
    Hound</strong> gathers a whole crowd, and <strong>Kemuri Gakure</strong> hides the user in a cloud. Jump twice to fly. White Blow, White Blow
    Rush, White Out and White Spark each have a second form with the ALT key. Awakened: <strong>Hakuryo</strong>, white smoke smothers the
    land and only the user sees through it.</li>
<li><strong>Noro Noro no Mi</strong> (Paramecia): each <strong>Noro Noro Beam</strong> slows a foe one level more, up to 2 on a player and 3 on the
    others. Blows on a slowed foe wait, then all land at once when the slowness ends. With the <strong>Beam Sword</strong>, <strong>Mirror
    Racket</strong>, <strong>Foxy Face Bombs</strong>, <strong>Noroma Curtain</strong> and a chamber of mirrors. Awakened: <strong>Noroma Sekai</strong>, 24 blocks where
    space itself is slowed, for 15 s.</li>
<li><strong>Supa Supa no Mi</strong> (Paramecia): a body of steel and blades. <strong>Spar Claw</strong> makes bare hands cut like a sword, <strong>Atomic
    Spurt</strong> turns the feet into skates, <strong>Sparkling Daisy</strong> rushes through foes and walls of wood or stone, <strong>Spider</strong> makes
    the whole body steel. With Busoshoku Hardening on, only Haki cuts it. The user climbs walls and answers a blow with
    <strong>Counter Cut</strong>. Awakened: <strong>Hamono Sekai</strong>, a land of blades 24 blocks wide on every side, with waves of 14 damage.</li>
<li><strong>Awa Awa no Mi</strong> (Paramecia): soap that washes the strength of foes away, a little more at each touch, until they are as
    smooth as a doll. A fleece of foam, a great wave, an egg of soap that lightning slides on, a carpet to slip on, a bubble
    prison, and soaped soles to glide on. Water rinses it all. Awakened: <strong>Awa Sekai</strong>, 24 blocks of ground and walls turned to foam.</li>
<li><strong>Hito Hito no Mi</strong> (Zoan): Chopper's Points. <strong>Eight Points in four slots</strong>, two in each, switched with the ALT key:
    Brain and Horn, Walk and Jumping, Heavy and Guard, Arm and Kung Fu. <strong>Three ability slots change with the Point worn</strong>,
    so each Point has its own moves. The Guard Point shields allies, the Walk Point is the fastest,
    the Jumping Point jumps over 8 blocks high. Awakened: <strong>Monster Point</strong>, 6 blocks tall, with Kokutei: Palme (30 damage).</li>
<li><strong>Mogu Mogu no Mi</strong> (Zoan): the mole really lives underground. <strong>Mogura Tonpo: Mogugyo</strong> dives into the soil for 8 s,
    hidden and out of reach; from below, <strong>Mogura Banana</strong> bursts out under a foe and <strong>Mogurazuka Highway</strong> drags one along
    the surface by the feet, up to 14 blocks. <strong>Otoshiana</strong> opens a pit under a foe. The hybrid mines fast and both forms see
    in the dark. Awakened: <strong>Machi Otoshi</strong>, the ground sinks 24 blocks around, 20 damage, and comes back after 15 s.</li>
<li><strong>Ryu Ryu no Mi, Model: Allosaurus</strong> (Zoan): a hybrid 2.5 blocks tall that fights with two weapons (<strong>X Calibur</strong>), its
    claws and its spines, and a whole beast 5 blocks tall with <strong>Predator Rush</strong> and <strong>Crunch</strong>, which an ally can ride. A
    bite that lands readies a faster, harder tail blow for 3 s. Awakened: <strong>Ancient Devour</strong>, 32 damage through most
    armour, and a fifth of it comes back as health.</li>
</ul>
<p>Awakenings follow Mine Mine no Mi's server option "Enable Awakenings", off by default. Every ability and every figure is on the pages of the fruits.</p>
<h2>New for the first fruits</h2>
<ul>
<li><strong>Mera Mera no Mi: all its fire is drawn again.</strong> An amber blaze, and a white-hearted sun once awakened, for every
    ability from Hiken to Dai Enkai: Entei, with a light on the ground. Each fire is as wide as what it burns: Hibashira's
    pillar is seen at its true size, 3.5 blocks of radius and 16 high.</li>
<li><strong>Dai Enkai: Shodo's land shows what it does</strong>: the ground cracks, flames mark each tier, and a mark on the ground warns
    before each column of fire. The last flare is announced too: the land holds its breath for 0.75 s.</li>
<li><strong>The abilities show in first person</strong>: Leopard, Giraffe, Bane Bane and Wara Wara now play their moves before the user's
    own eyes. A Black Leg user sees the leg of the form they wear.</li>
<li><strong>Wara Wara's abilities have a gesture</strong>: the hand throws the whip, pulls the bind tight, raises the harvest.</li>
<li><strong>Left-handed users</strong> strike with their left hand, on the body and in first person.</li>
<li><strong>A blow that goes through a Logia is seen</strong>: a body of fire or smoke opens where the fist, the blade or the arrow
    passes, then closes. The arrow goes on its way and may hit who stands behind.</li>
<li><strong>French texts</strong> for the abilities of the first six fruits.</li>
</ul>
<h2>Changed</h2>
<ul>
<li><strong>Three awakenings reach 24 blocks</strong>: <strong>Barrier World</strong> (12 before), <strong>Spring Field</strong> (14 before) and <strong>Life Harvest</strong> (12
    before). Life Harvest's straw now runs outward and takes 2 s to reach its edge. NPCs start them from the same distance as
    before.</li>
<li><strong>Mera Mera: every fire blow sets its target on fire for 3 s.</strong> It does not add up, and water or fire resistance stops it.</li>
<li><strong>Mera Mera: the user sees through their own flames</strong>: their Kyokaen is see-through and near flames are smaller in their
    own view.</li>
<li><strong>A second press ends more abilities</strong>, at the full cooldown: Spring Gatling, Coil Guard, Spring Grapple, Shigan: Madara,
    Shugan: Oren, Shugan: Madara, Mouchi Kirin and Henchi Kirin. On Dai Enkai: Onibi, it calls the dragons at once.</li>
<li><strong>A key pressed twice in haste no longer cancels an ability</strong>: the second press is ignored for the first half-second
    (barriers, Coil Guard, Spring Field, Goma no So, the Straw Man Giant, Tekkai: Mushikaku, the Pasta Machine).</li>
<li><strong>Giraffe: Rankyaku: Kiri Shigure</strong> counts each of its blades, 4 at most on the same enemy: 24 damage, 36 awakened (6 and
    9 before).</li>
<li><strong>A held sword adds nothing to the cuts of the body</strong>: Yontoryu: Gekirin, Rankyaku: Rodan, Rankyaku: Neji Hakujin,
    Rankyaku: Amane Dachi, Rankyaku: Kiri Shigure and Warabide-to deal the damage they say, sword in hand or not.</li>
<li><strong>Bane Bane: a press that finds nobody</strong> costs half a second and no Haki (Spring Pinball, Spring Grapple, Spring Launcher,
    Spring Death Hammer).</li>
<li><strong>Bane Bane: no leggings or boots are drawn over spring legs.</strong> They still protect the user.</li>
<li><strong>Leopard: Tail Hold holds its prey in front of the user</strong>, in view, instead of beside them.</li>
<li><strong>Leopard and Giraffe hybrids climb one block without jumping</strong>.</li>
<li><strong>A Leopard bigger than a man</strong> leaps slower with Ferocious Leap and Shugan: its size counted twice.</li>
<li><strong>Haki on the leopard</strong> covers its hands, claws and lower jaw, not its muzzle.</li>
<li><strong>The Straw Man Giant comes back to its master</strong> when they are more than 32 blocks away and there is no fight. Called
    during Goma no So, it keeps its normal size, 5 blocks for a man.</li>
<li><strong>A fruit's tooltip lists its own kit only</strong>: the abilities unlocked by Rokushiki or Haki stay off it, even once
    unlocked. Their own tooltip and the abilities screen do not change.</li>
<li><strong>Clearer tooltips</strong>: totals on one target, reaches, durations and stuns, with gold only on what the awakening changes.</li>
<li><strong>NPCs with these fruits are harder</strong>: the scarecrow of a Wara Wara NPC lasts its 30 s and the Barrier World of a Bari
    Bari NPC its 15 s (about 1 s before).</li>
</ul>
<h2>Fixes</h2>
<ul>
<li><strong>Enkai makes the next fire ability stronger for a player</strong>, as its tooltip says. It did nothing before.</li>
<li><strong>Dai Enkai: Entei, Dai Enkai: Onibi, Dai Enkai: Shodo and Barrier Drop work under a roof</strong>, with the same damage as in
    the open.</li>
<li><strong>Heat Dash goes its 16 blocks</strong> on the ground (4 to 8 before), and <strong>Mauling</strong> catches a prey at its 8 blocks.</li>
<li><strong>Dai Enkai: Onibi and Shinka: Shiranui land their fifth blow</strong>: 40 and 18 damage. Every blow of <strong>Spring Gatling</strong> counts too.</li>
<li><strong>Heat Dash, Barrier Bulls, Spring Snipe and Spring Hopper</strong> hit everyone they go through, on a distant server too. Spring
    Snipe leaves the ground when it is aimed a little down.</li>
<li><strong>Spring Stomp</strong> hits where the user landed, even after a very high fall.</li>
<li><strong>Kami-e: Bushin, the Pasta Machine, Goma no So and the Straw Man Giant</strong> stay on while the user uses other abilities.</li>
<li><strong>An ability cut by water, Seastone or handcuffs ends cleanly</strong>: no pose stays stuck, Onibi's dragons do not fall and
    Shodo does not flare.</li>
<li><strong>Spring Field ends with its master</strong>: a death, a logout or a lost fruit takes it away.</li>
<li><strong>Back from a death</strong>, a giraffe is no longer folded in its cube, nor a leopard frozen in its last claw.</li>
<li><strong>The awakened Leopard no longer sticks to ledges</strong> nor climbs over walls by walking into them.</li>
<li><strong>Kyokaen</strong> no longer lets a body through while it is still flinching from another blow.</li>
<li><strong>Barrier Press</strong> no longer hits a body that already left its walls, and an arrow that comes over a barrier hits who stands
    behind it.</li>
<li><strong>Coil Guard and Barrier Racket</strong> no longer send an ally's arrow back at the ally.</li>
<li><strong>A straw doll that blows up or runs out of time</strong> gives its life back, and a full inventory says why it refuses the doll.</li>
<li><strong>Longleg, Longarm and Oni users</strong> (Race Race no Mi): spring legs stand on the floor, what an ability puts on the hand is on
    the hand, and an Oni's horns are on the giraffe's head.</li>
<li><strong>Hybrid Giraffe and Leopard NPCs wear their fur</strong>, and an NPC in Goma no So its straw. An NPC saved in a form comes back in
    its normal body.</li>
<li><strong>Bari Bari NPCs</strong> no longer break their own cage.</li>
<li><strong>The combat bar keeps the fruit's abilities</strong> when the server's list of kept fruits changes during play.</li>
<li><strong>A server that keeps the original Bari Bari or Wara Wara</strong> no longer loses their bat, sword and dolls.</li>
</ul>
</div>

## 1.0.0 for Minecraft 1.21.1 { #v1-0-0 }

<small>Released for Minecraft 1.21.1 (NeoForge), 2026-12-16 · [Download](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi/files/10359439)</small>

<div class="changelog-body" markdown="0">
<p><strong>The first version: six of Mine Mine no Mi's Devil Fruits made again from scratch.</strong> Each one has every technique its
user shows in <em>One Piece</em>, new models and animations, new ability icons and a new awakening, and takes the place of the
original fruit everywhere.</p>
<p>Requires Minecraft <strong>1.21.1</strong>, NeoForge <strong>21.1.208</strong> or newer, Java <strong>21</strong>, <strong>Mine Mine no Mi 1.21.1-0.11.0</strong> or newer
and <strong>AkumaLib 7.2.0</strong> for 1.21.1 or newer. Needed on both the client and the server.</p>
<hr />
<h2>The fruits</h2>
<ul>
<li><a href="../fruits/mera-mera-no-mi/"><strong>Mera Mera no Mi</strong></a> (Logia): Ace's fire, from Hiken to Dai Enkai: Entei. Awakened, Dai Enkai: Shodo sets the land
  around you on fire.</li>
<li><a href="../fruits/wara-wara-no-mi/"><strong>Wara Wara no Mi</strong></a> (Paramecia): straw men, a straw giant, the Warabide sword, and the straw doll that steals a
  life. Awakened: Life Harvest.</li>
<li><a href="../fruits/bari-bari-no-mi/"><strong>Bari Bari no Mi</strong></a> (Paramecia): barriers to stand behind, to climb, to crush with and to throw. Awakened: Barrier
  World.</li>
<li><a href="../fruits/bane-bane-no-mi/"><strong>Bane Bane no Mi</strong></a> (Paramecia): spring legs and arms for hops, rebounds, pinball blows and Spring Death Knock.
  Awakened, Spring Field turns the ground to springs.</li>
<li><a href="../fruits/ushi-ushi-no-mi-model-giraffe/"><strong>Ushi Ushi no Mi, Model: Giraffe</strong></a> (Zoan): Kaku's square giraffe, his Rankyaku and his long neck. Rankyaku: Amane Dachi grows a
  ring blade around him that slices everything in its way and drops all it cuts; after it, every Rankyaku rests 25 s.
  A friend can ride the whole giraffe. Awakened: Bigan: Kiriman-Gyro.</li>
<li><a href="../fruits/neko-neko-no-mi-model-leopard/"><strong>Neko Neko no Mi, Model: Leopard</strong></a> (Zoan): Lucci's Rokushiki in a leopard's body, up to Rokuogan. Awakened: Shugan.</li>
</ul>
<h2>How it works</h2>
<ul>
<li><strong>The original goes away</strong>: the reworked fruit takes its place in the fruit boxes, the chests, the creative tab, the
  recipe viewers and the NPCs' draws.</li>
<li><strong>Nothing is lost</strong>: a player who already ate the original gets the new fruit and its abilities when he logs in, and
  an original fruit in a chest or an inventory turns into the new one.</li>
<li><strong>A server keeps any original it prefers</strong>: its id in <code>keptFruits</code>, in the <code>[replacedFruits]</code> part of
  <code>serverconfig/akumalib-server.toml</code>.</li>
<li><strong>NPCs fight with them</strong>, and every ability follows the size of its user.</li>
</ul>
</div>
