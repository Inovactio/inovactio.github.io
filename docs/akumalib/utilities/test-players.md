# Test players

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

*Since 7.2.0 (#904).* `com.inovactio.akumalib.api.testing.TestPlayers` gives an addon's game tests the players AkumaLib's own tests use. Each is a real `ServerPlayer` with a connection whose packets go nowhere, so whatever writes to a client (an ability, a screen, a sync) finds one. Not a `FakePlayer`: advancements, abilities and the player events take him as a player.

```java
ServerPlayer visitor = TestPlayers.silent(helper.getLevel(), "visitor", helper.absoluteVec(new Vec3(2.5, 2, 2.5)));
TestPlayers.among(visitor);              // now getNearestPlayer sees him
try {
    // ...
} finally {
    TestPlayers.leave(visitor);          // or the level keeps him after the test
}
```

| Method | What it gives |
|---|---|
| `silent(level, name, at)` | a player standing there, a new id each call (the n-th of a run has the same id each run, so the same looks) |
| `silent(level, profile, at)` | the same, of that profile: for a check that makes thousands of players, which the server would keep the advancements of, one per id |
| `recording(level, name, at, sent)` | a silent player, each packet sent to him handed to `sent` |
| `among(player)`, `leave(player)` | puts him among his level's players, and takes him out: what looks for the nearest player (`getNearestPlayer`, a spawner, a mob's despawn) sees him only between the two |
| `hurtable(player)` | without the three seconds a player who just joined takes no blow in: he is never ticked to wear them off |
| `reborn(old, death)` | the body the game gives a player back, after a death or not, as the player list does it |
| `sized(helper, name, size)` | a silent player on the test's (2, 2, 2), of that SIZE |
| `mocked(connection)` | a connection set up as NeoForge's own tests do, on a channel of its own unless it has one |

- A silent player is in **no player list**, and nothing ticks him. For one who logged in (the player list, his saved data, travel between dimensions), place a mocked connection with `PlayerList.placeNewPlayer` and remove him at the end.
- AkumaLib's `gametest` package is not in its jar: this class is in `api/testing`, so an addon built against the released jar finds it.
