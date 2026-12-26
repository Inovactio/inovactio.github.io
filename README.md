# inovactio.github.io

Source of <https://inovactio.github.io/>: the player wikis and developer documentation of Inovactio's
Minecraft mods, built with [MkDocs Material](https://squidfunk.github.io/mkdocs-material/).

## Content rules

- Each mod is documented from its **`main` branch**, the published version. A release PR
  `develop` → `main` of a mod comes with a PR here updating that mod's section.
- Every player-facing fact comes from the mod's code, lang files, data or README on `main`.

## Layout

```
docs/
├── index.md       home page: a search over every Devil Fruit, the first steps, one card per mod
├── first-steps/   the four pages for players: install, get a fruit, awaken it, questions and problems.
│                  The versions, the chests' odds and the options they give come from the base mod: check them
│                  when Mine Mine no Mi or AkumaLib moves on
├── assets/home/   the home page's pictures, reduced from the mods' own (keep them light: 560 x 260 at most for a card)
├── mods/<mod>/    player wiki, one folder per mod
└── akumalib/      AkumaLib developer documentation: its only home, nothing of it is written in AkumaLib's repository
```

## 3D models

A page shows models with `<div class="model-viewer" data-models="..." data-ids="..."></div>`; the build
(`hooks/model_viewers.py`) adds their pictures and names, so the page reads without JavaScript too. With a new model:

- its small picture goes in `thumbs/<id>.webp` beside it (240 x 180, transparent, the viewer's start view);
- its size in the game and its see-through or glowing textures go in `hooks/model_viewers.json`, read from the mod's
  released code. A model without a size there shows none: never guess one.

## AkumaLib's pages

- One page, one need: what it is for, a picture, a small example, the settings in a table, the traps, the pages beside it.
  Plain English, short. What only we need (defects, how a fix was found) stays out.
- **The code comes from `samples/akumalib/`**, a folder for each Minecraft version. `<!-- code: Name#part title="File.java" -->`
  shows a part of it, in two tabs, or in one block when both versions are the same. After a change:
  `samples/akumalib/check.sh <a NeoForge 1.21.1 project built once>` compiles both versions.
- `classes: [Name, ...]` in a page's front matter gives the import lines under its title, and makes it those classes' page.
- **The list of classes** is `docs/akumalib/classes.json`. At each AkumaLib release, on its released code:
  `python -I -X utf8 tools/akumalib_classes.py <AkumaLib 1.21.1> <AkumaLib 1.20.1>`. The words for a class without a comment
  are in `tools/akumalib_texts.json`.
- **A page that moves** gets a line in `hooks/akumalib_moves.json`, a part of a page in `hooks/akumalib_anchors.json`: the old
  address then leads to the new one.
- On these pages the search box reads their own index (`hooks/akumalib_docs.py`, `overrides/main.html`).

## Building locally

```bash
python -m venv ../site-venv
../site-venv/Scripts/pip install -r requirements.txt   # bin/ instead of Scripts/ outside Windows
../site-venv/Scripts/mkdocs serve
```

Pull requests run `mkdocs build --strict`; merging to `main` deploys to the `gh-pages` branch. The merge
commit must not say `[skip ci]`, in its title or its body: GitHub then skips the deploy and the live site
stays on the previous version.

## Tables, pictures and search

- `hooks/light_pages.py` gives every picture its size and loads it when the reader comes near, and turns a table of four
  columns or more into cards on a phone. A table read across (a column per level, per tier) stays a table: name its first
  column in `ACROSS` if the figures in the other names do not tell.
- `hooks/search_words.json` holds the words players search for: the characters of each fruit, and the search tags of pages.
- The search data loads when the reader comes to the search box (`overrides/main.html`).
- Some generated pages carry hand additions that a new generation must keep: "Stats while active" on the InoFruits
  fruits, the figures Awaken's tooltips leave out, and the whole "Failed SMILEs" page of Missing.

© Inovactio. All Rights Reserved.

## Fruit pages

The Markdown of a fruit page stays plain: a table of facts, then `## Ability { #id }` with its icon, its kind, its text and
its `Stat | Value` tables. The build (`hooks/fruit_cards.py`) lays it out as cards. An animation of the page's "Animations"
gallery goes to the ability its caption names; when it names none, the build warns, and `hooks/fruit_animations.json` says
which ability it belongs to.
