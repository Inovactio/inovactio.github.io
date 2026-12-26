# Suction

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

`Suction` is a breath drawn in: tick after tick, everything before a mouth, or all round it, is dragged into it. It moves
bodies, items and shots, and deals no damage: what happens to whoever reaches the mouth is the technique's. Players and
NPCs, server side.

```java
// once, constants of the technique: 16 blocks, a cone of 50 degrees, 10 HP felt in the face choke it
private static final Suction BREATH = Suction.builder().range(16.0D).cone(50.0F).choke(10.0F).build();

this.breath = BREATH.begin(user, this.getCore());   // when it starts
this.breath.tick(mouth, user.getLookAngle());       // each tick it lasts
if (this.breath.isChoked()) { ... }                 // struck in the face: stop the technique
this.breath.caught().forEach(body -> ...);          // who is at the mouth now: bite, swallow, throw back
this.breath.end();                                  // whatever ended it
```

## The pull

It grows from the edge to the mouth. `pull(edge, middle, grip)` gives it in blocks a tick; the defaults are 0.06, 0.2 and
0.45, against 0.13 for a man who runs and 0.1 for one who walks.

| Where he stands | What happens |
|---|---|
| The edge of the range | he leaves |
| Halfway | running, he loses ground slowly |
| The last third | he is taken, lifted off the ground to the mouth |

- In a cone, the side counts as the edge does, out of the last third.
- A mouth high over the ground reaches whoever stands before the user, near or far: a body lower than it is measured at its
  own height.
- A solid wall stops the breath. So does a block he crouches behind, for a mouth no higher than a man's: a higher one sees
  over it. A dash is not braked, out of the last third.
- **A player** obeys a few ticks late, and later still on a bad connection. He is drawn from where he will be once he has
  done what he was already told, or he would swing round the mouth and not be there when your technique strikes. He is told
  at once, so that he is pulled as hard by an NPC, or by a player who logged in before him, as by anyone else. Nothing to do
  on your side.
- Items come along. A foe's shots bend towards the mouth and still strike; the user's own do not.

## Who resists

- Whoever the user may not fight (`AkumaAim.mayFight`) feels nothing.
- A boss (`akumalib:bosses`) and a body four times as strong by its doriki are pulled half as hard.
- A body more than `tallest` times as high as the user (2) does not move; it is caught only if it stands at the mouth.

## Choking

`choke(hp)`: the health, golden hearts included, the user really loses to blows from the side he faces, since `begin`. A blow in the back does not
count. Once choked, `tick` draws nothing more.

## Size

Range, pull and mouth are a man's: they grow with the user's size, never with a form's own. The pull is already sized, so a
technique listed in `size_pushes` for the throw at its end does not grow it a second time.
