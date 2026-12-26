# Changelog

Every Rework Rework no Mi release, newest first. The mod is for Minecraft 1.21.1 (NeoForge) only.

## 2.0.0 for Minecraft 1.21.1 { #v2-0-0 }

<small>Released for Minecraft 1.21.1 (NeoForge), RELEASEDATE · [Download](https://www.curseforge.com/minecraft/mc-mods/rework-rework-no-mi/files/FILEID-REWORK)</small>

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
