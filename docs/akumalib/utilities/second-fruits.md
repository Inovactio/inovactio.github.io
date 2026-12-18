# Second fruits

*Race #203.* A second Devil Fruit, held beside the main one: Race's cyborg Green Blood Heart. An addon says who may
hold one; AkumaLib owns the rest.

```java
SecondFruits.registerHolder(player -> hasTheModule(player));     // who may hold a second fruit
Optional<AkumaNoMiItem> second = SecondFruits.of(player);         // on both sides
boolean costs = SecondFruits.isSecondFruitAbility(player, core);  // an ability of the second fruit only (a cost to add)
SecondFruits.take(player, true, "Module removed");                // taken away, lost in the One Fruit per World record
```

## Rules

- **Two powers at most, always**: the main fruit, the Yami the base mod adds beside it (its "Yami power" option), the
  second fruit (`SecondFruits.powers`). A Yami + X user never takes a second; anything a holder of a second eats is
  the curse, the Yami included.
- A second only beside a main fruit; never the Yomi (its revival writes the main fruit); never a fruit already held (a
  SMILE success counts as its Zoan). A SMILE may be the second too (below).
- `give` keeps the same rules as eating: it refuses what eating would refuse.

## Eating

A holder eats a fruit where the base mod would kill him: it becomes his second fruit, claimed in the One Fruit per
World record as the base mod claims a main fruit (refused, with its message, when another holds it). A fruit the base
mod lets in beside the main one (the Yami with its option on) still goes the base mod's way. The base mod's own curse
rules are copied in `SecondFruits.baseCurses`; a test compares them with the base mod's eating.

### A recreated fruit and the "Yami power" option { #recreated-fruits }

*Since 7.3.0.* A fruit an addon recreates ([replaced fruits](replaced-fruits.md)) stands for its original in the
base mod's second-fruit option too. Should the original be the fruit that option names, the recreated one takes its
place there: eating it sets the power, a fruit eaten after it goes beside it, the kit kept beside the main fruit is the
recreated one (the hidden original's is not), and its One Fruit per World record is the one lost at death and
`/removedf` and refreshed at logout. The character screen names it. `SecondFruits.liveYami(ModFruits.YAMI_YAMI_NO_MI)`
is the fruit as the base mod names it, or the fruit that replaces it.

## Abilities

The second fruit's whole kit but its awakening (`Awakenings.isAwakening`), and Command for the Kage and the Ito, kept
through every login and respawn check, each ability's own unlock check still asked. Its awakening abilities are
refused even when the main fruit is awakened; nothing of it is amplified by an awakened main fruit. A Yami held as a
second makes its holder a Yami user: his own Logia body and Phoenix flames take a blow whole.

## A SMILE as the second fruit

*The maintainer's choice, 2026-12-05.* A holder who ate a fruit and eats a SMILE takes it as his second
(`Smiles.eat`; `SecondFruits.give(player, smileData)` from code). It follows the second fruit's rules:

- **Two powers at most**, the Yami included; a success never beside the Zoan the main power already counts as (a real
  Bison beside a Bison copy, a copy beside a copy of the same Zoan). A full module, or no module: the curse, as today.
- **Its kit but its awakening**: a success gives its Zoan's kit, a failure its form's techniques. `hasDevilFruit`
  does not see it, as it does not see a real second fruit, and the player's awakening does not awaken it.
- **Its form**: a failure locks its form for good (`SmileForms.forms`). Beside a main failure, the main one's form is
  worn and both forms' stats and techniques hold: one look at a time.
- **Its colours**: a form takes the hue of the SMILE whose kit it comes from (`Smiles.hue`), main or second. A real
  fruit's form is never turned, even beside a main copy.
- **No One Fruit per World record**, as for a main SMILE.

```java
Optional<SmileData> smile = SecondFruits.smile(player);   // the SMILE held as second fruit, on both sides
```

## Saved and synced

In the base mod's fruit capability tag (`akumalib_second_fruit`, and `akumalib_second_smile` for a SMILE): the disk, every sync packet, the copy made on respawn
with "Keep Devil Fruit" on. Setting the main fruit again does not forget it; only `take` does.

## One Fruit per World

| When | The second fruit |
|---|---|
| Logout | its record refreshed with the main fruit's |
| Death, "Keep Devil Fruit" on | kept with the main fruit, record in use |
| Death, "Keep Devil Fruit" off | lost (the world may grow it again), the Yomi's revival included |
| Login, its record another's or lost | taken away |
| Login, the main fruit taken away | lost with it |
| `/removedf` | lost with the main fruit |
| Pick-up ("Unable to pick Devil Fruits as user") | a holder may carry the one fruit he could take |

The player's character screen shows the second fruit on the main fruit's line, after its name, as the base mod shows the Yami; when both names do not fit across the screen, on the free line above it.
