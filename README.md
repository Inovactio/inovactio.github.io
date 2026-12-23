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

## 3D models

A page shows models with `<div class="model-viewer" data-models="..." data-ids="..."></div>`; the build
(`hooks/model_viewers.py`) adds their pictures and names, so the page reads without JavaScript too. With a new model:

- its small picture goes in `thumbs/<id>.webp` beside it (240 x 180, transparent, the viewer's start view);
- its size in the game and its see-through or glowing textures go in `hooks/model_viewers.json`, read from the mod's
  released code. A model without a size there shows none: never guess one.

## Building locally

```bash
python -m venv ../site-venv
../site-venv/Scripts/pip install -r requirements.txt   # bin/ instead of Scripts/ outside Windows
../site-venv/Scripts/mkdocs serve
```

Pull requests run `mkdocs build --strict`; merging to `main` deploys to the `gh-pages` branch. The merge
commit must not say `[skip ci]`, in its title or its body: GitHub then skips the deploy and the live site
stays on the previous version.

© Inovactio. All Rights Reserved.
