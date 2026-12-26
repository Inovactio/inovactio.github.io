---
title: Lines
description: A rope, a thread or a chain between two bodies that follows them by itself. AkumaLines, LineAnchor, LineStyle.
classes: [AkumaLines, LineAnchor, LineStyle, LineHandEvent]
---

# Lines

A rope, a thread, a beam between two points. Its ends follow a hand or a body by themselves.

<!-- code: RopeExample#rope title="server side" -->

Particles in a row stay where they were put, look like dots, and cost a packet each. A line is one packet.

## Its ends: `LineAnchor` { #lineanchor }

| Call | The end is |
|---|---|
| `hand(body)`, `hand(body, hand)` | in the hand, in first person too |
| `center(body)` | in the middle of the body |
| `body(entity, part)` | at a height: `0` the feet, `1` the top. It stays right when the body changes form |
| `entity(entity, offset)` | at the feet, and a little aside |
| `point(vec)` | a fixed point |

## Its look: `LineStyle` { #linestyle }

| Setter | Default | What it does |
|---|---|---|
| `color(argb)`, `endColor(argb)` | brown | `0xAARRGGBB`. Two colours make a gradient: `endColor` comes after `color` |
| `width(blocks)` | `0.05` | from 0.005 to 2 |
| `taut()` | yes | a straight line |
| `ropeLength(blocks)` | | a rope of that length: it hangs, then gets tight. Much longer than the way, it hangs under the ground |
| `sag(blocks)` | | hangs by that much, at any distance |
| `segments(n)` | `24` | how smooth the curve is, 64 at most |
| `fullBright(true)` | no | shines |
| `striped(true)` | no | twisted, as a lead |
| `lifetime(ticks)`, `fadeOut(ticks)` | `0` | goes away by itself, and fades |

`AkumaLines.update(level, id, from, to, style)` changes a line. Its lifetime starts again.

`hand` in third person is a guess. `LineHandEvent`, on the client, moves the point, to the tip of a rod for example. *1.21.1 only.*

<!-- code: FloatingHand#hand -->

## Traps

!!! warning "Always close it"
    A line without a lifetime stays until `close`, or until the body it is tied to is gone. Between two fixed points, give it a lifetime too: if your ability forgets, it stays until the player leaves.

## See also

- [Pull, push and swallow](motion.md#pull): to reel the body in
- [Particles](particles.md)
