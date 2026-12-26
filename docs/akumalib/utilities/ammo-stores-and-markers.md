# Ammunition, player stores, amounts and screen markers

## `AmmoSources`

Other places than the inventory a player's weapons take their ammunition from: a pocket in the body, a swamp. Once the inventory has none, the game and the base mod look in every registered source:

- bows, crossbows and the base mod's guns (anything `ProjectileWeaponItem`), through Forge's `LivingGetProjectileEvent`, on both sides;
- the base mod's gun powder, cannon balls and Gun Array bullets, which read the inventory themselves, through three mixins (`ModGunItemMixin`, `CannonEntityMixin`, `GunArrayAbilityMixin`).

```java
AmmoSources.register(new AmmoSources.Source() {
    public List<ItemStack> stacks(Player player) { return /* his live stacks */; }
    public void changed(Player player) { /* write them down */ }
});
```

- A source hands out its **live** stacks: the weapon shrinks the stack itself. `changed` is called on the server the tick after, so the source can save.
- The client asks too before it lets a bow be drawn: a client source answers with what the server last told it of the stacks (send them to the owner when they change).
- The inventory, and another mod's quiver, always go first.

## `PlayerStore`: items a player keeps with him

A store that belongs to a player and follows him over a death: a swamp he puts things in, a scroll. Make it once, as a constant, and open it with any chest screen of the game.

```java
public static final PlayerStore SWAMP = new PlayerStore("myaddon:swamp_store", 54)
        .refusing(stack -> stack.getItem() instanceof AkumaNoMiItem);

player.openMenu(new SimpleMenuProvider((id, inventory, p) -> ChestMenu.sixRows(id, inventory, SWAMP.of(player)), TITLE));
```

- `of(player)` is the live container, written back to his data on every change. `keeps(player)` says whether anything is in it without loading it. `spill(player)` drops it all at his feet.
- `refusing(...)` names what it does not keep: put in, it is handed back at once. Refuse Devil Fruits: the base mod keeps them out of every chest so that it knows where each one is, and counts as lost one it cannot find.
- The key is where it is written. Put the id of the addon in it and never change it once shipped.
- A player gets a new body when he dies and when he comes back from the End. The store is read again for the new body, so do not keep the container: ask `of(player)` each time.
- A challenge of the base mod saves the stores (and the furnaces below) with the bag and puts them back with it, whatever happened inside; when it gives no bag back (challenge caching off, a logout that outlasts the challenge), they stay as the arena left them. Nothing to do in the addon.

## `ChallengeBag`: what follows the bag through a challenge

*Since 7.4.0, on 1.21.1 only.* A challenge of the base mod saves the player's bag, stats, fruit and techniques on the way in and puts them back on the way out. It does not know the attachments of an addon, so items kept in one are doubled or lost, and a mark on a technique no longer agrees with the techniques. Name each attachment that has to agree with them, once, as the mod is built:

```java
ChallengeBag.keep(MyAttachments.ABYSS, Abyss.CODEC);   // the codec it is saved with will do
```

- It comes back exactly when the bag does. With challenge caching off, or after a logout that outlasts the challenge, it stays as the arena left it.
- A player who had none on the way in has none on the way out. What the codec does not write (a live entity) is not put back.
- `PlayerStore` and `PersonalFurnace` are kept already.
- To test it through a real challenge: [`TestChallenge`](test-players.md#a-real-challenge).

## `PersonalFurnace`: a furnace a player carries

*Since 6.8.0.* The game's furnace screen over three slots kept on the player (a `PlayerStore`), no block placed: a fruit user's belly, a cyborg's furnace part. It cooks every `smelting` recipe at the recipe's own speed and gives its experience as orbs. What heats it is yours.

```java
public static final PersonalFurnace OVEN = new PersonalFurnace("myaddon:belly_oven", player -> hasFruit(player))
        .fuel(PersonalFurnace.Fuel.ENDLESS)   // the default: never runs out
        .cooksWhenClosed(true)                // the default
        .keptAtDeath(false);                  // the default: drops as the inventory does

OVEN.open(serverPlayer, Component.translatable("ability.myaddon.belly_oven_title"));
```

- **Owner check** (constructor): read on the server every tick of a player whose furnace holds something. Once it is false (the fruit lost, the part taken off) the furnace spills at his feet. It also closes the screen.
- **`Fuel`**: `canPay(player)` is asked every tick and cooking waits while it is false; `pay(player)` is called once per item, when it comes out (false keeps the item raw); `flame(player)` (0 to 1, default full while `canPay`) is the flame drawn in the screen. `Fuel.ENDLESS` costs nothing. A creative player never pays. Example, one cola per item:

```java
.fuel(new PersonalFurnace.Fuel() {
    public boolean canPay(ServerPlayer p) { return cola(p) >= 1; }
    public boolean pay(ServerPlayer p) { return spendCola(p, 1); }
    public float flame(ServerPlayer p) { return cola(p) / (float) MAX_COLA; }
})
```

- **`cooksWhenClosed(false)`**: it cooks only while its owner has its screen open.
- **`keptAtDeath(true)`**: it stays with the player over a death. Otherwise it drops at his feet when he dies, unless the `keepInventory` rule is on.
- **`spill(player)`**: drops it all at his feet and stops the cooking, at any time: call it when the part is removed.
- `of(player)` gives the live slots (`INPUT`, `FUEL` which stays empty, `RESULT`), `keeps(player)` whether anything is in it, `cooked(player)` the ticks cooked on the current item, `tick(player)` one tick by hand (tests only, it ticks by itself).
- The fuel slot of the screen is locked. The client draws the game's own furnace screen, so a dedicated server needs nothing more.
- The key is where it is written. Put the id of the addon in it and never change it once shipped.

## `ScreenMarkers`

*Since 3.1.0.* Markers on one player's screen pointing at places in the world, for a while: a clairvoyance, a radar, Observation Haki.

```java
ScreenMarkers.show(user, new ResourceLocation("mymod", "radar"),
        List.of(new ScreenMarkers.Marker(name, target.position(), 0xFFF3C94C)), 300);
```

Along a band at the top of the screen, each marker sits in its direction from where the player looks, with its label and distance; one behind the player goes to the edge with an arrow. A new `show` with the same source replaces that source's markers, others stay. Labels are cut at 64 characters and a packet carries at most 256 markers. Both sides need 3.1.0 (network protocol 5).

## `AkumaAmounts`

`AkumaAmounts.grouped(12500)` gives `12 500`: an amount with its thousands grouped by a space, the way a price is written on a board, the same in every language. For any price, reward or amount of XP a screen or a chat line shows.

## `InoHelper`

Three small functions:

| Method | Does |
|---|---|
| `linearInterpollation(min, max, t)` | `min + (max - min) * t`; deprecated since 7.1.0, use `Mth.lerp(t, min, max)` |
| `colorToHex(color)` | a `java.awt.Color` as `#RRGGBB` |
| `calculateEffectDuration(user, target, min, max, dorikiThreshold)` | an effect duration from the Doriki gap: `min` at or below zero, `max` at or above the threshold, linear between. The same rule `TransmutationProjectile` uses |
