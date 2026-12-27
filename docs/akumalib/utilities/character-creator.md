---
title: Character creator
description: What AkumaLib's character creator shows of your races, factions, styles and professions, and how to describe, lock or force an entry.
classes: [AkumaCreator, CreatorTab]
---

# Character creator

AkumaLib replaces Mine Mine no Mi's screen with a book: a tab for the faction, the race, the fighting style and the profession.

![The book, open on the Longleg: its preview, its size, its techniques](../../mods/race-race-no-mi/ingame/book-longleg.webp)

*The page of the Longleg, from Race Race no Mi.*

**There is nothing to do for yours to be in it.** It shows every faction, race and style that has a page (`setBookDetails`), with its techniques and its passives, and every [profession](../professions/index.md) in Crew mode.

## Say more about an entry { #describing-an-entry }

<!-- code: CreatorExamples#describe title="common setup" -->

| Call | If you leave it out |
|---|---|
| `icon(texture)` | the middle of its picture |
| `description(text)` | the text `race.mymod.longleg.description`, if it exists |
| `stat(text)` | no line |
| `technique(ability)` | those of its page |
| `previewSize(size)` | the size of the race, beside a man |
| `lockedUnless(test, reason)` | open to all |

`describe` gives a `CreatorDetails`, which takes these calls in a row. A locked entry has a padlock, and the server refuses it as well. The test is asked on the client and on the server: read only what both know. On a server set to give races at random, a locked race can still come out.

## Force a choice { #forcing-a-tab }

<!-- code: CreatorExamples#force title="client setup" -->

It only **shows** it: give the faction yourself, on the server. Return `null` to leave the choice open.

A tab with nothing to choose is not shown.

## The size slider { #size-slider }

It is under the preview of the race, a quarter less to a quarter more. A race changes it with [`setSize`](races.md#size), a server with [a data pack](races-by-datapack.md). `sizeSlider = false`, in [`akumalib-server.toml`](../core-concepts/index.md#server-file), removes it.

A player who prefers the first screen sets `gridBook = false` in `akumalib-client.toml`. That screen has no slider.

## See also

- [Register a race](races.md)
- [Races by data pack](races-by-datapack.md)
- [Civilians and prisons](../core-concepts/civilian-faction.md)
