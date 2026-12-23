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
├── index.md       home page, one card per mod, grouped by theme
├── mods/<mod>/    player wiki, one folder per mod
└── akumalib/      AkumaLib developer documentation
```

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
