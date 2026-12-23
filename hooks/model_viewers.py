"""Completes the 3D viewers of the pages (assets/javascripts/model-viewer.js), so that the pages stay plain: a viewer is
written `<div class="model-viewer" data-models="..." data-ids="..."></div>`.

- The list of its models, a small still picture (thumbs/<id>.webp beside the model, see below) and a name each: what a
  reader without JavaScript gets, and the buttons of the others. It stays out of the search index: the page already
  names its models. A viewer with data-list (a page of clothes, which has its own inventory of icons) lists only the first.
- What a model file does not say, from model_viewers.json: `scales`, a model's size in the game over its size in its file
  (only the models whose size is known: they show it in blocks, and can stand next to a player), and `layers`, how the
  game draws a texture ("translucent", "translucent 0.7 bright", "glow"), read from the mods' released code.

A model without a small picture shows its name alone. To make the missing ones, open the page of the model and save the
viewer's start view: 240 x 180, transparent, in thumbs/.
"""
import html
import json
import os
import posixpath
import re

VIEWER = re.compile(r'<div class="model-viewer"([^>]*)></div>')
_data = {}
_models = {}


def on_config(config):
    with open(os.path.join(os.path.dirname(__file__), "model_viewers.json"), encoding="utf-8") as f:
        _data.update(json.load(f))
    return config


def model(docs, path):
    """A model's name and the textures it wears."""
    if path not in _models:
        with open(os.path.join(docs, path + ".json"), encoding="utf-8") as f:
            text = f.read()
        _models[path] = json.loads(text)["name"], set(re.findall(r'"texture": ?"([^"]+)"', text))
    return _models[path]


def on_page_content(content, page, config, files):
    docs = config["docs_dir"]

    def complete(match):
        attributes = dict(re.findall(r'data-([a-z]+)="([^"]*)"', match.group(1)))
        models, ids = attributes["models"], attributes["ids"].split()
        # the models' folder under docs/mods/, from the page's address
        folder = posixpath.normpath(posixpath.join(page.url, models))
        paths = {i: posixpath.join(folder, i) for i in ids}
        items = []
        for i in ids[:1] if "list" in attributes else ids:
            thumb = posixpath.join(posixpath.dirname(i), "thumbs", posixpath.basename(i) + ".webp")
            picture = os.path.exists(os.path.join(docs, folder, thumb))
            items.append("<li>" + (f'<img src="{models}{thumb}" alt="" width="240" height="180" loading="lazy">' if picture else "")
                         + f"<span>{html.escape(model(docs, paths[i])[0])}</span></li>")
        scales = {i: _data["scales"][p[5:]] for i, p in paths.items() if p[5:] in _data["scales"]}
        layers = {}
        for i, p in paths.items():
            for texture in sorted(model(docs, p)[1]):
                how = _data["layers"].get(posixpath.join(posixpath.dirname(p)[5:], texture))
                if how:
                    layers[posixpath.join(posixpath.dirname(i), texture)] = how
        extra = ""
        if scales:
            player = posixpath.relpath("assets/models/player.json", page.url or ".")
            extra += f' data-player="{player}" data-scales="{html.escape(json.dumps(scales, separators=(",", ":")))}"'
        if layers:
            extra += f' data-layers="{html.escape(json.dumps(layers, separators=(",", ":")))}"'
        return (f'<div class="model-viewer"{match.group(1)}{extra}>'
                f'<ul class="model-list" data-search-exclude>{"".join(items)}</ul></div>')

    return VIEWER.sub(complete, content)
