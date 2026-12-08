# NPC names

`api.entities.NpcNames` gives NPCs a random One Piece-flavoured name - `"Sea Wolf" Rudo D. Kessel`, `Ezra Grisham`, `Hamish` - from pools that are data pack data, so addons do not each write their own.

```java
String name = NpcNames.draw("prisoner", random);                       // the kind's own chance of a "D."
NpcNames.draw("pirate", random, NpcNames.Options.DEFAULT.woman(true)); // a woman's given name
NpcNames.draw("pirate", random, NpcNames.Options.DEFAULT.dChance(0.1F)); // a strong NPC: a D. more often

// on an entity, as its custom name shown above its head; the same seed gives the same name
NpcNames.give(entity, "prisoner", RandomSource.create(seed), NpcNames.Options.DEFAULT);
```

- **Kinds**: AkumaLib ships `pirate`, `prisoner`, `marine` and `civilian`. An unknown kind draws a civilian name (and logs it).
- **Seeded**: the same random state and options give the same name while the pools stay the same - a plan-placed NPC that comes back after mending keeps its name if it keeps its seed.
- **The "D."** (Will of D.) is rare and always comes with a family name: 1 % for pirates, 0.5 % for prisoners, never for marines and civilians unless the caller passes `dChance`.
- Pools are server data: draw on the server (the custom name syncs to clients by itself).

## Pools

`data/<namespace>/npc_names/<kind>.json`:

```json
{
  "given": ["Rudo", "Garrick"],
  "women": ["Marla", "Rosca"],
  "family": ["Kessel", "Brigante"], "family_chance": 0.6,
  "epithets": ["Sea Wolf", "Iron Jaw"], "epithet_chance": 0.35,
  "d_chance": 0.01
}
```

The kind is the file's path. Every namespace's file of a kind **adds** to its lists (an addon extends `pirate` with its own `data/mymod/npc_names/pirate.json`); a chance set there wins over AkumaLib's. To **replace** a pool, a pack overrides `data/akumalib/npc_names/<kind>.json` itself. A new kind is a new file. No canon character names in the pools.
