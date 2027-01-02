---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - faq
  - questions
  - problem
  - problems
  - crash
  - crashes
  - does not work
  - cannot join
  - kicked
  - allow-flight
  - lag
  - server lag
  - missing dependency
  - removedf
  - remove a fruit
---

# Questions and problems

## The game stops while it loads { #crash-at-loading }

Check these first, in this order:

1. **AkumaLib is missing or too old.** The loader's own screen then names it. Every mod here needs it: [what to download](install.md#what-to-download).
2. **A file is for the other Minecraft version.** Files for 1.20.1 (Forge) do not load on 1.21.1 (NeoForge), nor the other way round.
3. **On 1.21.1, Mine Mine no Mi and AkumaLib do not match.** Mine Mine no Mi `1.21.1-0.11.1` goes with AkumaLib **7.5.1 for 1.21.1**. AkumaLib 7.2.0 and earlier do not load with it, and 7.3.0 and later do not start with Mine Mine no Mi `1.21.1-0.11.0`. Rework Rework no Mi 3.0.0, Missing Missing no Mi 10.1.0 and Race Race no Mi 1.2.0 need AkumaLib 7.5.0 and do not start with an older one.
4. **Another addon is in conflict.** The two we know of are in [Known incompatible mods](../incompatible-mods.md).
5. **Forge is older than 47.4.2** on 1.20.1. Cruise Cruise no Mi does not start with it, and Missing Missing no Mi crashes when a chest is opened.

If none of these is the cause, the crash report names the mod that failed: it is in the `crash-reports` folder of the game.

## The game closes when I place a wanted poster { #wanted-poster }

On a 1.21.1 server, Mine Mine no Mi `1.21.1-0.11.1` closes the game of the player who places one, or who hits a pirate's summon. AkumaLib 7.4.0 and later correct both: [what to download](install.md#what-to-download). Playing alone, neither happens.

## I cannot join the server { #cannot-join }

Your mods are not the server's. Compare the versions of Mine Mine no Mi, **AkumaLib** and every addon: they must be the same on both sides. AkumaLib 7.5.0 does not connect to an older AkumaLib: the server and every player update it together, with Rework Rework no Mi, Missing Missing no Mi and Race Race no Mi. See [On a server](install.md#server).

## The server kicks me out { #flying }

The message is "Flying is not enabled on this server": put **`allow-flight=true`** in the server's `server.properties`, then restart it. Some fruits keep a player in the air, which Minecraft takes for cheating.

## My old world does not work on 1.21.1 { #old-world }

A 1.20.1 world is not converted: start a new one. See [Moving to 1.21.1](../moving-to-1.21.1.md#new-world).

## The box does not open { #need-a-key }

"You need a key!": have a **Key** in your inventory. [How do I get a Key?](get-a-devil-fruit.md#key)

## The box was empty { #empty-box }

It happens about one time in twenty. With **One Fruit per World** on, it also happens when every fruit the box could give already belongs to somebody. See [What is in a box?](get-a-devil-fruit.md#odds)

## I ate a second fruit and died { #second-fruit }

That is the rule: a second Devil Fruit kills. Two exceptions: the user of the **Yami Yami no Mi** when the server turns on **Yami Power**, and a cyborg of Race Race no Mi who wears the [Green Blood Heart](../mods/race-race-no-mi/cyborg-parts.md#green-blood-heart).

## I lost my fruit when I died { #lost-at-death }

That is the default. **Keep Devil Fruit**, set to `true` in `mineminenomi-server.toml` ([where is it?](install.md#server)), lets players keep it.

## I have a fruit, but no ability works { #abilities }

- Put the abilities in your bar: **R**, then **Abilities**.
- If **R** asks for a race, a faction and a fighting style, choose them first.
- Turn the bar on with **Left Alt**, then use the keys **1 to 8**. See [How do I use my fruit and its abilities?](get-a-devil-fruit.md#eat)
- Water, Seastone and handcuffs stop a fruit's powers.
- If a key does nothing, look in the game's controls, under "Mine Mine no Mi - Keys" and "Combat Bar", for another mod on the same key.

## Some abilities stay locked { #locked }

Those are the awakened ones. Mine Mine no Mi's option **Enable Awakenings** is off by default. [Awaken your fruit](awaken-your-fruit.md) says how to unlock them.

## My fruit is not the same any more { #reworked-fruit }

[Rework Rework no Mi](../mods/rework-rework-no-mi/index.md) made it again: the new fruit takes the place of the base mod's, for a player who already ate it too. 15 fruits are in that case: Mera, Yami, Moku, Wara, Bari, Bane, Ope, Noro, Supa, Awa, Hito, Mogu, the Giraffe, the Leopard and the Allosaurus. A server can keep any of the originals: [Keeping an original fruit](../mods/rework-rework-no-mi/index.md#kept-fruits).

## My arrow goes through a Logia { #arrow-through-a-logia }

It is meant to: a Logia's body opens where the blow passes, and the arrow flies on to whoever stands behind. Haki, Seastone and a shield stop it as before. A server that prefers the arrow to bounce off, as it did, sets `logiaDodge = false` in the `[logiaDodge]` section of `config/akumalib-server.toml` (AkumaLib 7.4.0 for 1.21.1 or later).

## A Zoan of the Five Elders has me { #five-elders }

- **Swallowed by the Sandworm**: jump, again and again. Each jump brings the way out nearer; so does hurting the worm. [Swallow Whole](../mods/missing-missing-no-mi/fruits/mushi-mushi-no-mi-model-sandworm.md#swallow-whole)
- **Nailed to the ground by the Gyuki's Ox Glare**: land a hit on the Gyuki and it lets go. [Ox Glare](../mods/missing-missing-no-mi/fruits/ushi-ushi-no-mi-model-gyuki.md#ox-glare)

## The ground is torn up { #torn-ground }

An ability that tears up or moves the ground ([Tearing the Mountain](../mods/missing-missing-no-mi/fruits/riki-riki-no-mi.md) of the Riki Riki no Mi, for example) puts it back by itself after a while. [Island Eater](../mods/missing-missing-no-mi/fruits/mushi-mushi-no-mi-model-sandworm.md#island-eater) and [Until When?](../mods/missing-missing-no-mi/fruits/tori-tori-no-mi-model-itsumade.md#until-when) are the exceptions: what the Sandworm swallows lands around it and stays there, and the trench of the Itsumade stays open. A server that wants no ground moved at all turns the base mod's ability griefing off.

## "This fruit is already owned by somebody else!" { #already-owned }

The server has **One Fruit per World** on, and another player has this fruit. `/fruits` lists the fruits still free, if the server lets you see it. See [Can two players have the same fruit?](get-a-devil-fruit.md#one-fruit-per-world)

## How do I remove my fruit? { #remove-a-fruit }

An operator does it with `/removedf <player>`. Players can use `/removedf` on themselves if the server turns on **Public /removedf**.

## How do I turn one fruit or one feature off? { #turn-off }

Each mod has its own settings: [InoFruits](../mods/inofruits/configuration.md), [Race](../mods/race-race-no-mi/configuration.md), [Sky Island](../mods/sky-island/configuration.md), [Impel Down](../mods/impel-down/configuration.md), [Cruise](../mods/cruise/configuration.md), [Awaken Awaken no Mi](../mods/awaken-awaken-no-mi/configuration.md), [Awaken Path](../mods/awaken-path/configuration.md). Those of Missing Missing no Mi are on [its first page](../mods/missing-missing-no-mi/index.md) and on the pages of its fruits.

With Rework Rework no Mi, a server can keep an original fruit instead of its new version: [Keeping an original fruit](../mods/rework-rework-no-mi/index.md#kept-fruits).

## The server lags { #lag }

- **Cruise Cruise no Mi**: its searches for villages and seas run in the background. Check that both settings of [`performance`](../mods/cruise/configuration.md#performance) are still `true`.
- **InoFruits**: `baizoMaxClones` limits the clones of one player. [InoFruits' settings](../mods/inofruits/configuration.md).
