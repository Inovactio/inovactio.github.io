---
title: Data pack files
description: What a data pack or your mod can change in AkumaLib without code - the folders it reads and its tags, on 1.21.1 and 1.20.1.
classes: []
---

# Data pack files

What you can change without a line of Java, from a data pack or from your mod's `src/main/resources/`.

## Folders { #folders }

One JSON file for each thing, in a folder that starts with **your** id.

[folders]

## Tags { #tags }

A tag is a list of ids. AkumaLib reads its own, and your file **adds** to it. So the folder starts with `akumalib`, not with your id:

```json title="data/akumalib/tags/abilities/size_exempt.json"
{ "values": [ "mymod:steel_skin" ] }
```

- `"replace": true` beside `values` drops what the others wrote: leave it out.
- An entry for a mod that may be missing: `{ "id": "othermod:sword", "required": false }`.
- In `tags/abilities/`, write ids only: another tag (`#mymod:mine`) is left out, and nothing says so.
- On 1.20.1, three folders have another name: `tags/blocks/`, `tags/items/`, `tags/entity_types/`.

[tags]
