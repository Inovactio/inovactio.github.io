# Doriki and Cola

`AkumaStats` reads and grants the base mod's **Doriki**, and refills a cyborg's **Cola**. `DorikiGainEffect` is an effect that raises the Doriki a player earns in fights while it lasts.

## Reading and granting

```java
double doriki = AkumaStats.getDoriki(player);
AkumaStats.addDoriki(serverPlayer, 10, StatChangeSource.NATURAL);
```

| Method | Side | Does |
|---|---|---|
| `getDoriki(player)` | both | the Doriki, `0` for an entity without stats |
| `addDoriki(ServerPlayer, amount, source)` | server | adds (a negative amount takes some) and syncs the client; `false` if refused or no stats |

It goes through `IEntityStats.alterDoriki`, which, read from the base mod's bytecode (0.11.5), does three things:

- it fires a cancelable `DorikiEvent.Pre` whose amount other mods may change;
- it clamps to the server's Doriki limit (`ServerConfig.getDorikiLimit`);
- it does **not** sync the client, as with the Belly (see [Currency](currency.md)). `addDoriki` resyncs the player itself.

## An NPC's strength, drawn once: `NpcStrength`

A guard's Doriki in a range, its health = Doriki / 40 (never under 20), full, and both hakis' experience in their ranges, as the base mod's own NPCs have them (#903):

```java
public static final NpcStrength RECRUIT = new NpcStrength(1500, 2500, 0, 0, 30, 40);

// from finalizeSpawn AND the first server tick, behind the entity's own saved flag
if (!this.enlisted && RECRUIT.draw(this) >= 0) { this.enlisted = true; }
```

- `draw(npc, factor)` multiplies the Doriki drawn (a hood's surplus). It returns the Doriki drawn, or `-1` while the base mod has not given the NPC its stats yet.
- The health follows the Doriki **drawn**, not the one held: the base mod caps what it holds at its Doriki limit, and a table past it still gives its health.
- The "drawn already" flag stays the entity's, under its own key: the base mod gives every `OPEntity` a Doriki as it is made, and an existing world's guards must not draw again. Attack, armour and knockback stay the caller's.

## More Doriki from fights

```java
// +10 % Doriki from fights per level of the effect
public static final RegistryObject<DorikiGainEffect> FIGHTING_SPIRIT = MyRegistry.REGISTRY.registerEffect(
        "Fighting Spirit", () -> new DorikiGainEffect(0xC04030, 0.10));
```

While the effect is on a player, every Doriki gain from defeating an NPC or a player (`StatChangeSource.KILL_NPC`, `KILL_PLAYER`) is multiplied by one plus its bonus. Several such effects add up. Gains from quests, challenges or commands are left alone. The library applies it on `DorikiEvent.Pre`, so the limit still clamps the result.

## A cyborg's Cola

```java
if (AkumaStats.runsOnCola(player)) {
    int added = AkumaStats.addCola(serverPlayer, 75);
}
```

| Method | Side | Does |
|---|---|---|
| `runsOnCola(player)` | both | whether the player has the base mod's Cola Fuel passive, as a cyborg does |
| `getCola(player)` | both | the Cola, `0` without stats |
| `addCola(ServerPlayer, amount)` | server | refills a cyborg, within the base mod's limit, and syncs the gauge; returns what was actually added, `0` for anyone else |

The base mod's own drinks do the same: its Cola refills 25 and its Ultra Cola 100, read from its bytecode (0.11.5).
