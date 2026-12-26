---
title: Screens
description: Windows that look like Mine Mine no Mi's - an open book with pages, a parchment note, and a ready-made "pick one of these" screen.
classes: [BookScreen, NoteScreen, ParchmentNote, MmnmGui, ChoiceScreens, ChoiceScreen]
---

# Screens

| You want | Use |
|---|---|
| to let a player choose between a few things | [`ChoiceScreens`](#a-choice-screen-choicescreens) |
| a book with pages | [`BookScreen`](#bookscreen) |
| a note: a list, one or two buttons | [`NoteScreen`](#notescreen) |

## Pick one of these: `ChoiceScreens` { #a-choice-screen-choicescreens }

The player is drawn once for each choice, in the look of that choice, with its name and the abilities it gives. A click chooses. Nothing to draw yourself.

<!-- code: OutfitChoice#register -->

<!-- code: OutfitChoice#open -->

<!-- code: OutfitChoiceClient#dresser -->

- A choice: its name, a line about it, the colour of its name, and the ids of its abilities.
- 16 choices at most, 12 abilities each. `-1` in place of the current choice: none.
- Without a dresser, the player is drawn as they are.

## A book: `BookScreen` { #bookscreen }

<!-- code: MyBookScreen#main title="MyBookScreen.java" -->

The class has the arrows, the wheel, and the places on the paper. What is on the pages, and the order in which it is drawn, is yours.

| It gives | |
|---|---|
| `left()`, `top()` | the corner of the book |
| `LEFT_PAGE`, `RIGHT_PAGE`, `PAGE_TOP`, `PAGE_WIDTH` | where a page's text starts, and how wide it is |
| `small(g, text, x, y, colour)` | smaller text |
| `page` | the open page, from 0 |
| `over(mouseX, mouseY, x, y, width, height)` | is the mouse there? |

A book of one page: leave `pages()` out.

## A note: `NoteScreen` { #notescreen }

<!-- code: OrderScreen#main title="OrderScreen.java" -->

`sheet` draws the paper at any size, its torn edge unchanged. `fit(text, width)` cuts a text that is too long.

**With slots to put items in**, your screen already extends the game's `AbstractContainerScreen`: call the same methods on `ParchmentNote`, the sheet in `renderBg` and the title in `renderLabels`, where the corner is `0, 0`. There, `title` and `fit` also take the font.

## Colours

The book's inks are in `MmnmGui`: `INK`, `INK_DIM`, and `GAINED`, a green. The note's are in `ParchmentNote`: `INK`, `FADED_INK`, `REWARD_INK`. They are not the same brown: use the one of your paper.

`MmnmGui` also draws Mine Mine no Mi's book, plank and arrows by themselves.

!!! warning "On 1.21.1, never `super.render` of the game's `Screen`"
    It draws the background again, over your window. `BookScreen` takes care of it. In a `NoteScreen`, end with `renderOver`.

## See also

- [Character creator](character-creator.md)
- [Talent webs](../professions/talent-webs.md)
