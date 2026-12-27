---
title: World events
description: Bring an event near players from time to time, a fallen star or a storm, announced in the chat, sold as a rumour by barkeepers, and ended on time.
classes: [WorldEventType, WorldEvent, AkumaWorldEvents, EventClock, Whereabouts, BarkeeperRumourEvent]
---

# World events

A merchant ship, a storm, a fallen star: something that comes near a player from time to time, is told to all, and goes away. AkumaLib keeps the calendar, the save and the end.

## Write one { #a-type-of-event }

<!-- code: FallenStarEvent#main title="FallenStarEvent.java" -->

<!-- code: EventExamples#register title="common setup" -->

| Override | Usual answer | What |
|---|---|---|
| `isEnabled()` | true | your setting. The one that runs still ends |
| `maxRunning()` | 1 | how many at once |
| `retryDelay()` | 1200 | the ticks before another try |
| `tick(level, event)` | nothing | once a second, while it lasts |
| `warningMessage(event)`, `endMessage(event)` | none | told before the end, and at the end |
| `rumourRange()` | 2000 | how far a barkeeper hears of it |

- It happens in the overworld only. The times are those of the game: a night skipped by sleeping does not make them shorter.
- `event.data()` is a tag of its own, saved. Write in it, at the start, what the end needs.
- `start` that answers false cancels it.

!!! warning "Do not load the ground to look at it"
    `findPlace` and `start` make the server wait. Take a place that is loaded, or build in `tick`, once `level.hasChunksAt(...)` says yes.

## What it puts down goes with it { #what-every-event-type-would-write-for-itself }

An entity in a place that is not loaded when the event ends stays there. Give it the number of its event, `event.id()`, and let it ask:

<!-- code: EventExamples#ended title="on the server" -->

## Tell where it is { #whereabouts }

"To the north-east, about 400 blocks", in the language of the player:

<!-- code: EventExamples#where title="Whereabouts" -->

`Whereabouts.within(player, pos, distance)` tells who is near enough to be told.

## Rumours { #rumours }

A player pays a barkeeper of Mine Mine no Mi for a rumour. The nearest event that has a `rumour` may be the answer. `AkumaWorldEvents.rumoursNear(server, place)` lists them all, for a notice board.

To sell a rumour of your own when no event is near, on 1.21.1:

<!-- code: RumourEvents#main title="1.21.1 only" -->

`BarkeeperRumourEvent.Answer` comes before he is paid: cancel it, and nothing else is said.

## Try it: the commands { #for-operators }

```text
/akumalib events list                       what runs, and when the next ones come
/akumalib events start <type>               one near you, now
/akumalib events stop <id>
/akumalib events next <type> <seconds>
```

By code: `AkumaWorldEvents.startNear(player, type)`, `running(server)`, `stop(server, id)`.

## See also

- [Places and seats](bodies-and-places.md)
- [Blocks placed for a while](blocks.md)
