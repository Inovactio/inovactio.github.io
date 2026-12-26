# Swallowed bodies

!!! note "AkumaLib 7.3.0, on 1.21.1 only"
    New in AkumaLib 7.3.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`SwallowedBodies` keeps a living body that a power swallows and gives back later: a swamp body that drags a foe in, a
darkness that swallows what falls in it. The power decides when and how it looks; the library keeps the body and always
gives it back. Players and NPCs, as owners and as bodies. Server side.

```java
// once, a constant of the technique: at most 3 s for a player, 8 s for a creature or an NPC
static final SwallowedBodies.Spec SWALLOW = SwallowedBodies.Spec.of(60, 160, 160)
        .crush(2.0F)            // real HP each second, a blow of the owner's
        .cutFruit(20)           // the fruit is cut inside, then 1 s
        .maxSize(2.0F)          // a body more than twice the owner's size is refused
        .respite(120)           // once out, the same owner waits 6 s to take it again
        .spit(8.0F, 1.1D, 0.4D) // spat out: 8 HP, thrown
        .ability(INSTANCE);     // the blows' source and size rules

// on contact
if (SwallowedBodies.swallow(user, target, SWALLOW) == SwallowedBodies.Outcome.TOO_BIG) {
    pin(target); // the size is read at the first contact and kept until forgetContacts
}

// at the end of the technique
SwallowedBodies.spitAll(user, point, direction);
SwallowedBodies.forgetContacts(user);
```

## Inside

- Carried each tick at the owner's feet, or where `carry(...)` says.
- Out on the ground before its owner, or, when its time runs out, where `spitFrom(...)` (*since 7.4.0*) says: a maw high over the ground.
- Hidden from every client (the default; the base mod's own vanish, nothing drawn) or, with `hidden(false)`, shown
  where it is carried: sunk in the ground, say.
- Held: it cannot move, jump, use an item, break, place, interact or strike. A body inside hurts nobody.
- Hidden, it takes no blow but its owner's and what pierces every protection (`/kill`).
- Never harmed by the carry itself: suffocation in a wall, cramming, a fall, drowning, the void.
- `blind()`: blinded. `crush(hp)`: a blow of the owner's every second, grown by his size.
- `cutFruit(tail)`: the abilities `cutting(...)` picks (every Devil Fruit ability by default; spare an awakening
  there) are cut with `AkumaStates.cutPower`, the body is in the shared [Power cut](effects.md#shared-states-akumastates)
  state, and the cut lasts `tail` ticks after it comes out.

## Struggling

```java
.struggle(3, 0.35F).onStruggle((owner, body) -> bulge(owner))
SwallowedBodies.swallow(user, target, SWALLOW, Pins.ticks(user, target)); // a stronger foe is held less long
```

*Since 7.4.0.* Off unless the spec asks for it. Each press of a player's jump key takes that many ticks off his time, one press counted
every 3 ticks at most: mashing it halves the time inside. An NPC does it by itself, half as often; a creature does not.
When the presses made up the share given (here 35 %), the body is set down unharmed (`Why.STRUGGLED`); under that it
comes out sooner all the same, but spat, with the blow. The key is reported by the player's own client while he is
inside, no packet of the addon's needed; `SwallowedBodies.timeLeft(player, partialTick)` gives 1 to 0 for a gauge on his
screen, -1 when there is nothing to show.

## Ways out

Every swallow ends. The times per kind (player, creature, NPC) are required.

| What ends it | The body |
|---|---|
| `spit` / `spitAll` | spat at the point given (the first room above it), thrown along the direction, with the spit's blow |
| Its kind's time | spat before the owner, with the blow |
| Its struggle | set down before the owner, unharmed |
| `free`, or a technique of its own the spec names (`freedBy`) | set down before the owner, unharmed |
| The owner dies, logs out, is unloaded or changes world | set down where he was, unharmed |
| The body logs out | set down before the owner first, then saved |
| The body changes world or dies | let go |
| The server stops | set down, then saved |
| A body saved inside (a crash) | put out where it fits once it is back |

A body is never set down in a wall. Once out, the owner may not swallow it again for the respite;
`inRespite(owner, body)` and `respite(owner, body, ticks)` serve any other hold too.

## Refused

`swallow` answers `SWALLOWED`, `TOO_BIG` (the size, read at first contact: a Zoan that shrinks after the touch stays
too big until `forgetContacts`), `RESPITE`, or `REFUSED`: dead, the owner himself, inside another, holding bodies of
its own, in another world, a spectator or a creative player.

## Hooks

`onSwallow(owner, body)`, `onTick(owner, body)` after each carry, and `onSpit(owner, body, why)` after the body is out,
whatever ended it (`Why`: `SPAT`, `TIME`, `FREED`, `STRUGGLED`, `OWNER_GONE`, `BODY_GONE`, `SERVER_STOP`). Looks, sounds and a
fruit's own effects go there.

Questions: `isSwallowed`, `ownerOf`, `bodiesOf`, `ticksInside`, `ticksLeft`.
