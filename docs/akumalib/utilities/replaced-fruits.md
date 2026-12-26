# Replaced fruits

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

An addon may recreate a Mine Mine no Mi fruit entirely: its own item, its own kit. It declares which base
fruit its fruit replaces; AkumaLib hides the original everywhere and converts it into the new one.

```java
// at the addon's construction or set-up, on both sides
FruitReplacements.declare(ResourceLocation.parse("mineminenomi:kame_kame_no_mi"),
        ResourceLocation.fromNamespaceAndPath(MODID, "kame_kame_no_mi"), 100);

Optional<Item> by = FruitReplacements.replacedBy(ModFruits.YAMI_YAMI_NO_MI.get());  // "replaced, and by what?"
boolean yami = FruitReplacements.is(fruit, ModFruits.YAMI_YAMI_NO_MI.get());      // the Yami or what replaces it
ResourceLocation id = FruitReplacements.live(savedId);                              // a saved id, as it stands now
```

## Places, the live fruit and the server's choice

The base fruit and every fruit that claims it form one place. One of them is **live**; the others are **hidden** and
converted into it. The live fruit is:

1. the one the server lists in `akumalib-server.toml`, `[replacedFruits] keptFruits` (e.g.
   `"mineminenomi:kame_kame_no_mi"` keeps the original: then the addon's fruit is hidden and converted into it);
2. otherwise the claim of the highest priority (the first declared on a tie). A claim that loses is logged, and its
   fruit is hidden and converted too.

Read when the server starts and when its settings are saved. A client joined to a server resolves with the server's
settings, which NeoForge syncs.

## What a hidden fruit leaves

- `ModValues.DEVIL_FRUITS` (the base mod's leaves, One Fruit per World, randomized fruits, its NPC draw, the
  encyclopedia, `/checkfruits`, the fruit argument); the list keeps its order otherwise.
- Every creative tab, the addon's own included; JEI and EMI.
- The three Devil Fruit boxes: its entries give the live fruit at the same weight (dropped where the box holds the
  live fruit already), whatever the `dfboxes` files say; a hidden fruit put in by another mod never comes out.
- The NPC draws of AkumaLib (captains, notorious, troops, natural mobs, and what calls `ProtectionRules.freeFruitDraw`),
  `/akumalib npcfruit`, `/akumalib smile` (a hidden id given gives the live fruit) and `/fruits`.

## What is converted

- What a player or an NPC ate, when it joins a world (and at login, and when the settings change): the id, the
  hidden fruit's abilities taken off, the live fruit's unlocked through their own unlock checks and put in the slots of
  those they stand for ([below](#a-recreated-fruits-own-abilities)); a SMILE copying a hidden Zoan; a second fruit.
- Stacks: a player's inventory (at login, then every second), the ender chest at login, every slot of a container
  opened, an item on the ground.
- One Fruit per World records, at server start: the hidden fruit's record becomes the live fruit's; when both have
  one, the live fruit's stays.

## The base mod's checks by fruit

`hasDevilFruit(hidden)` answers yes for the holder of the live fruit, so the base mod's own checks (Yomi, Yami, Kage,
Ito, the Mera's Striker...) hold for the recreated fruit. `getDevilFruit()` still gives the real id. Checks written
another way (comparing the item or the id) are not covered: use `FruitReplacements.is` in your own code.

## A recreated fruit's own items

A recreated fruit may make its own copy of an item the base mod checks by name (the Wara Wara's straw doll). Declare it
once, at set-up, on both sides:

```java
FruitReplacements.declareItem(ResourceLocation.parse("mineminenomi:straw_doll"),
        ResourceLocation.fromNamespaceAndPath(MODID, "straw_doll"));
```

The base mod's checks by that item then take it as the original: Ope Ope's Mes spares a Wara user who holds a straw
doll of the recreated fruit (`MesStandInItemMixin`). `FruitReplacements.standsFor(item)` answers the same question in
your own code.

## A recreated fruit's own abilities

*Since 7.4.0, on 1.21.1 only.* Tell AkumaLib which base ability each of yours stands for, beside the fruit's declaration:

```java
FruitReplacements.declareAbility(
        xyz.pixelatedw.mineminenomi.abilities.kame.KameGuardPointAbility.INSTANCE, KameGuardPointAbility.INSTANCE);
```

Whoever ate the hidden fruit then keeps his combat bar: each technique of the live fruit takes the slot of the one it
stands for, the other slots do not move. It holds whenever the fruit is converted (a player or an NPC joining a world, a
login, the server's settings changing while he plays, a second fruit) and both ways, so also when the server goes back
to the original.

- An ability with no declared twin leaves its slot empty; a new technique is unlocked, not put on the bar.
- The live technique's own unlock check still applies: refused, its slot stays empty.
- A slot is never taken from another technique.
- A technique in use as the fruit is converted is stopped, its animation too.
- What an ability holds besides its slot (a stock, a mode) is yours to carry over, before the conversion:
  `EntityJoinLevelEvent` at `EventPriority.HIGHEST`.

## Not done

- The fruit-type item tags (`mineminenomi:logia` and the others) are the addon's data, as for any fruit; the base mod
  reads none of them in its code.
- A registered item cannot be removed: `/give` still makes a hidden fruit, converted as soon as it is met.
- Structure files (binary NBT) that hold a fruit directly, and the saved data of other mods that keep a fruit id: read
  them through `FruitReplacements.live`.
