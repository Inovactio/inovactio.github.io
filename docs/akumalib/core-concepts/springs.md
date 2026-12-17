# Springs

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

## One bounce for every addon

A body that bounces off what it hits - a spring fruit's legs, a bouncy body, a dash that ricochets, bounce
pads - is `Springs` (#1299). While a spring is on:

- **Energy kept.** The arrival velocity is reflected on the face hit (each axis that hit, so corners too),
  multiplied by the spring's restitution, then capped. Only a hit at `minSpeed` or more bounces: walking and
  small hops never do.
- **Floor, walls, ceilings.** A wall met at 30 / 45 / 60 degrees sends back at the same angle (GameTest, to
  the degree). A ceiling sends down.
- **No vertical air drag** (maintainer, 2026-12-13). The body rises and falls on gravity alone, so each bounce
  leaves with r² of the last one's energy: a 10-block drop at r = 0.85 comes back to 7.4, 5.6, 4.0, 2.7
  blocks. With the vanilla drag it was 10, 4.6, 2.2. A fall faster than the game's top speed (3.92 blocks a
  tick) keeps the drag. The horizontal drag stays.
- **Steering.** The look pulls the exit direction toward it, by `steer` degrees at most, never back into the
  face.
- **Chains and perfect bounces.** `Springs.chain` counts the bounces since the spring went on. A jump pressed
  within `perfectWindow` ticks before or after a bounce makes it perfect (the restitution reads `perfect`).
- **Landing.** No fall damage while a spring is on. Crouched, the body lands without bouncing.
- **Compression.** `Springs.compression(entity, partialTick)` is how pressed the spring is (1 at a bounce, 0
  after `COMPRESSION_TICKS`), for a renderer.
- **Size.** Bounces are a man's at every size (maintainer, 2026-10-28): the trajectory reads no size, and
  while a spring is on `SizeBodyStats.ownJump` holds (see [Bodies taller than a man](../size/big-bodies.md)).
- **Game ticks only** (#1064). A late server does not change a trajectory.

## Registering one

Once, from common code: the client moves the player, the server checks.

```java
public static final Springs.Spring LEGS = Springs.register(Springs.Spring.of(id("spring_legs"))
        .restitution((entity, perfect) -> perfect ? 1.0D : 0.85D)
        .maxSpeed(2.5D)      // blocks a tick after a bounce
        .minSpeed(0.7D)      // the slowest hit that bounces: 0.7 is a fall of about four blocks, a jump lands at 0.45
        .steer(35.0D)        // degrees; 0 is a mirror
        .perfectWindow(3)    // ticks; 0: no perfect bounces
        .linger(30));        // ticks after the last bounce, once down, the spring goes off by itself; 0: never
```

`Spring.of(id)` gives 0.85 / 2.5 / 0.7 / 35 / 3 / 0. Whatever the restitution reads must be known on the client
too.

| Call | Side | |
|---|---|---|
| `Springs.on(entity, spring)` / `off(entity)` | server | Turns it on (a new spring resets the chain) or off (the fall is reset). Synced to the body and the players who see it. |
| `Springs.active(entity)`, `chain`, `lastBounce`, `compression` | both | Read the state. |
| `Springs.press(entity)` | where the body moves | A jump press for a perfect bounce. Players press through the jump key on their own; an AI calls it for its mob. |
| `SpringBounceEvent` | server | One per counted bounce: surface (`FLOOR`, `WALL`, `CEILING`), the face of the body that hit, speed in and out, `perfect`, the chain. A crouched landing comes with `bounced() == false`. Sounds, particles, a gauge go here. |
| `Surfaces.touching(entity, side, margin)` / `Surfaces.blocked(entity, motion, margin)` | both | Is the body against a face; which face stops this motion. For a dash that must stop or turn at a wall without its own collision code. |
| `SizeBodyStats.ownJumpAbility(id)` | both, at startup | An ability of yours whose jump the size must not grow (a spring is always one). |

## Where it runs

In the body's own move (`EntitySpringMoveMixin`, on `Entity.move` for its own motion), where the body is
simulated: a player's own client, as the vanilla jump, and the server for any other body (mobs, fake
players). The server never bounces a real player's body itself.

A player's client **reports each bounce once** (`SpringBouncePacket`, after the perfect window closes), never
a packet a tick. The server checks it: spring on, a speed in between the spring's slowest bounce and the game's
top speed, a speed out within the cap and the restitution, a contact near its own position, a face really
there, and no more than one report a tick past a burst of 4 (the chain feeds gauges). A refused report is not
counted; one that went far past the cap puts the player back. The motion itself travels with the player's own position packets.

## Checked

`SpringsGameTests` (batches `akumalib_springs`, `akumalib_springs_late`): energy kept bounce after bounce,
a mob bouncing on the server without fall damage, walls at 30 / 45 / 60 degrees, a ceiling, the speed cap,
steering within its cone, perfect presses, crouched landing, the linger, SIZE 0.5 / 1 / 2 / 4 identical,
the compression's decay, the chain kept by the same spring and reset by another, the server's check of a
player's report (distance, face, speeds, the burst), the wall touch, a late server (x2.5) bouncing the same per tick.

In game: a player on a spring keeping 100 % launched into a 3-block corridor bounces floor, glass, stone,
glass, stone, then floor four times; the server counts all nine and the player takes no fall damage.
