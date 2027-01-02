"""What AkumaLib's pages have that the other pages do not.

- `<!-- code: Name#part title="File.java" -->` shows a piece of samples/akumalib/, in both versions: two tabs, or one block
  when both versions are the same. What is shown is what samples/akumalib/check.sh compiles. A title that differs is
  written "1.21.1's | 1.20.1's".
- A page not rewritten yet, which names no classes, says that its code is for 1.20.1.
- A page that names its classes (`classes:` in its front matter) says under its title how to import them, and from which
  version they exist. The other classes of AkumaLib and those of Mine Mine no Mi that its code uses are listed with them.
- The list of every class (akumalib/classes.md), from docs/akumalib/classes.json, each with its page. Those the library
  keeps for itself are apart, named in akumalib_own_classes.json: a class with no page has to be in it.
- The settings, the commands and the files of a data pack ([settings], [commands], [folders], [tags] in a page), from
  docs/akumalib/reference.json, which tools/akumalib_reference.py reads from the released code.
- A search of their own: on AkumaLib's pages the search box reads an index with those pages and the classes only
  (overrides/main.html asks for it).
- The old addresses: akumalib_moves.json, for whole pages; akumalib_anchors.json, for the parts of a page.
"""

import html
import json
import logging
import posixpath
import re
from pathlib import Path

from mkdocs.plugins import event_priority
from mkdocs.structure.pages import Page

log = logging.getLogger("mkdocs.plugins.akumalib")
HERE = Path(__file__).parent
SAMPLES = HERE.parent / "samples/akumalib"
LINES = ("1.21.1", "1.20.1")
CODE = re.compile(r'^( *)<!-- code: ([\w./-]+?)(?:#([\w-]+))?(?: title="([^"]*)")? -->$', re.M)
LANGUAGES = {"gradle": "groovy"}

MOVED = json.loads((HERE / "akumalib_moves.json").read_text(encoding="utf-8"))
OWN = set(json.loads((HERE / "akumalib_own_classes.json").read_text(encoding="utf-8")))
ANCHORS = json.loads((HERE / "akumalib_anchors.json").read_text(encoding="utf-8"))


def address(page):
    """akumalib/size/#reading for size/index.md#reading"""
    path, _, part = page.partition("#")
    path = re.sub(r"(^|/)index$", r"\1", path[:-3])
    return "akumalib/" + (path.rstrip("/") + "/" if path else "") + ("#" + part if part else "")


# where a class is filed when no page of the menu carries it
PACKAGES = [("api.abilities", "Abilities"), ("api.effects", "Abilities"), ("api.morph", "Fruits and forms"), ("api.fruits", "Fruits and forms"),
            ("api.smile", "Fruits and forms"), ("api.secondfruit", "Fruits and forms"), ("api.renderers", "Look and animation"),
            ("api.animations", "Look and animation"), ("client", "Look and animation"), ("api.outfits", "Creatures and NPCs"),
            ("api.entities", "Creatures and NPCs"), ("api.traps", "Creatures and NPCs"), ("api.world", "World"), ("worldgen", "World"),
            ("api.blocks", "World"), ("api.events.world", "World"), ("api.", "Players and races")]
# pages that name many classes without being theirs
LISTS = ("changelog.md", "i-want-to.md", "classes.md", "core-concepts/index.md", "utilities/base-mod-fixes.md", "utilities/size-defects.md",
         "development.md", "index.md", "reference/settings.md", "reference/commands.md", "reference/data-packs.md")

state = {}


def on_config(config, **kwargs):
    data = json.loads((Path(config.docs_dir) / "akumalib/classes.json").read_text(encoding="utf-8"))
    reference = json.loads((Path(config.docs_dir) / "akumalib/reference.json").read_text(encoding="utf-8"))
    state.update(classes={c["name"]: c for c in data["classes"]}, pages={}, sections={}, titles={}, reference=reference)


class Listed(Page):
    """A page named index.md that the menu shows as any other: Material would make it its section's title."""
    is_index = False


def on_nav(nav, **kwargs):
    for item in nav.items:
        if item.title == "AkumaLib" and item.children:
            for section in item.children:
                for page in section.children or []:
                    state["sections"][page.file.src_uri] = section.title
                    state["titles"][page.file.src_uri] = page.title
                    page.__class__ = Listed


# ---------------------------------------------------------------- the code, in both versions

def piece(line, name, part):
    folder = SAMPLES / line
    path = next((p for p in (folder / name, folder / "com/example/mymod" / (name + ".java"), SAMPLES / "both" / name) if p.is_file()), None)
    if not path:
        return None, None
    text = path.read_text(encoding="utf-8").replace("\r\n", "\n")
    if part:
        found = re.search(r"^ *(?://|#) --8<-- \[start:%s\]\n(.*?)^ *(?://|#) --8<-- \[end:%s\]" % (part, part), text, re.S | re.M)
        if not found:
            return None, None
        text = found[1]
    text = re.sub(r"^ *(?://|#) --8<--.*\n", "", text, flags=re.M).strip("\n")
    margin = min((len(row) - len(row.lstrip()) for row in text.split("\n") if row.strip()), default=0)
    return "\n".join(row[margin:] for row in text.split("\n")), path.suffix[1:]


def used(markdown):
    """The classes of the two mods that the code of a page uses without showing their import: {full name: its versions}"""
    found = {}
    for match in CODE.finditer(markdown):
        for line in LINES:
            text, kind = piece(line, match[2], match[3])
            if kind != "java" or re.search(r"^import ", text, re.M):
                continue
            whole = (SAMPLES / line / "com/example/mymod" / (match[2] + ".java")).read_text(encoding="utf-8")
            for full, name in re.findall(r"^import ((?:com\.inovactio|xyz\.pixelatedw)[\w.]*\.(\w+));", whole, re.M):
                if re.search(r"(?<![\w.])%s\b" % name, text):
                    found.setdefault(full, set()).add(line)
    return found


def code(match):
    indent, name, part, title = match.groups()
    found = {line: piece(line, name, part) for line in LINES}
    found = {line: got for line, got in found.items() if got[0] is not None}
    if not found:
        log.warning("samples/akumalib has no '%s'%s", name, " with a part '%s'" % part if part else "")
        return ""

    def fence(line):
        text, kind = found[line]
        titles = (title or "").split(" | ")
        named = ' title="%s"' % titles[min(LINES.index(line), len(titles) - 1)] if title else ""
        return "```%s%s\n%s\n```" % (LANGUAGES.get(kind, kind), named, text)

    if len(found) == 2 and found["1.21.1"] == found["1.20.1"]:
        block = '<div class="akl-both" markdown>\n\n%s\n\n</div>' % fence("1.21.1")
    else:
        # "===!" opens a new set of tabs: two examples in a row are not one set of four
        block = "\n\n".join('===%s "%s"\n\n%s' % ("" if place else "!", line, re.sub(r"^(?=.)", "    ", fence(line), flags=re.M))
                            for place, line in enumerate(found))
    return re.sub(r"^(?=.)", indent, block, flags=re.M)


# ---------------------------------------------------------------- a page

def versions(entry):
    if len(entry["lines"]) == 2:
        return '<span class="akl-v">1.21.1</span> <span class="akl-v">1.20.1</span>'
    if entry["lines"] == ["1.20.1"]:
        return '<span class="akl-v">1.20.1 only</span>'
    return '<span class="akl-v akl-new">1.21.1 only, since %s</span>' % entry["since"]


def full_name(entry):
    return ".".join(part for part in ("com.inovactio.akumalib", entry["package"], entry["name"]) if part)


def imports(names, page, others):
    rows = []
    ours = [full.rsplit(".", 1)[1] for full in others if full.startswith("com.inovactio")]
    for name in list(names) + sorted(n for n in ours if n not in names and n in state["classes"]):
        entry = state["classes"].get(name)
        if not entry:
            log.warning("%s names a class AkumaLib does not have: %s", page.file.src_uri, name)
            continue
        rows.append('<li><code class="akl-import">import %s;</code> %s</li>' % (full_name(entry), versions(entry)))
    # a class the list leaves out, that the code uses all the same
    rows += ['<li><code class="akl-import">import %s;</code></li>' % full for full in sorted(others)
             if full.startswith("com.inovactio") and full.rsplit(".", 1)[1] not in state["classes"]]
    base = ['<li><code class="akl-import">import %s;</code>%s</li>' % (
        full, "" if len(others[full]) == 2 else ' <span class="akl-v">in the %s code</span>' % min(others[full]))
        for full in sorted(others) if full.startswith("xyz.pixelatedw")]
    if len(rows) == 1 and not base:
        return '<ul class="akl-imports">%s</ul>\n' % rows[0]
    if not rows and not base:
        return ""
    more = '<p>Of Mine Mine no Mi, in the code of this page:</p><ul class="akl-imports">%s</ul>' % "".join(base) if base else ""
    ours = '<ul class="akl-imports">%s</ul>' % "".join(rows) if rows else ""
    return '<details class="akl-imports-many"><summary>Imports and versions (%d %s)</summary>%s%s</details>\n' % (
        len(rows) + len(base), "class" if len(rows) + len(base) == 1 else "classes", ours, more)


# ---------------------------------------------------------------- what the released code says of itself

def badge(entry):
    """Nothing for what both versions have."""
    if len(entry["lines"]) == 2:
        return ""
    if entry["lines"] == ["1.20.1"]:
        return ' <span class="akl-v">1.20.1 only</span>'
    return ' <span class="akl-v akl-new">1.21.1 only%s</span>' % (", since " + entry["since"] if entry.get("since") else "")


def told(text, page):
    """A text and the page that says more: ["The boxes.", "loot-injection/devil-fruit-boxes.md"] """
    words, more = text[:2] if isinstance(text, list) else (text, "")
    if not more:
        return words, ""
    path, _, part = more.partition("#")
    title = state["titles"].get("akumalib/" + path)
    if not title:
        log.warning("reference.json leads to a page that is not in the menu: %s", more)
    return words, "[%s](%s%s)" % (title, posixpath.relpath("akumalib/" + path, posixpath.dirname(page.file.src_uri)), "#" + part if part else "")


def shown_settings(page):
    data, blocks = state["reference"], []
    for section in data["sections"]:
        words, more = told(section["text"], page)
        rows = []
        for e in data["settings"]:
            if (e["file"], e["section"]) != (section["file"], section["name"]):
                continue
            text = html.escape(e["text"], quote=False)
            text = re.sub(r"\b(true|false|%s):" % "|".join(e.get("values", ["true"])), r"<code>\1</code>:", text)
            figures = "<code>%s</code>" % html.escape(e["default"], quote=False)
            if "range" in e:
                figures += ", from %s to %s" % tuple(figure.removesuffix(".0") for figure in e["range"])
                other = e.get("on 1.20.1", {}).get("range")
                figures += " (%s to %s on 1.20.1)" % tuple(figure.removesuffix(".0") for figure in other) if other else ""
            elif "values" in e:
                figures += ", or " + ", ".join("<code>%s</code>" % v for v in e["values"] if '"%s"' % v != e["default"])
            own = "size-" + e["key"] if section["name"] == "sizeSystem" and re.fullmatch("[a-z]+", e["key"]) else e["key"]
            rows.append('<li id="%s"><div><code class="akl-name">%s</code> <span class="akl-default">%s</span>%s</div><p>%s</p></li>'
                        % (own, e["key"], figures, badge(e), text))
        blocks.append('## %s { #%s-%s }\n\n%s%s\n\n`[%s]` in `akumalib-%s.toml`\n\n<ul class="akl-classes akl-settings">%s</ul>' % (
            section["text"][2], section["file"], section["name"].lower(), words, " More: %s." % more if more else "",
            section["name"], section["file"], "".join(rows)))
    return '<div class="akl-finder" data-for="akl-settings"></div>\n\n' + "\n\n".join(blocks)


def shown_commands(page):
    data, groups = state["reference"], {}
    for e in data["commands"]:
        parts = e["command"].split()
        groups.setdefault(" ".join(parts[:2]) if parts[0] == "/akumalib" else parts[0], []).append(e)
    blocks = []
    for group, entries in groups.items():
        more = told(entries[0]["text"], page)[1]
        rows = ["| `%s` | %s | %s |" % (e["command"], told(e["text"], page)[0], WHO.get(e["level"], e["level"])) for e in entries]
        blocks.append("## `%s` { #%s }\n\n%s\n\n| Command | What it does | Who |\n|---|---|---|\n%s" % (
            group, group.split()[-1].strip("/"), more, "\n".join(rows)))
    return "\n\n".join(blocks)


WHO = {0: "everyone", 2: "operators", "canUse": "operators. Everybody on themselves with [`formTintSelf`](settings.md#formTintSelf)",
       "FruitRegister.permission": "operators, or everyone when Mine Mine no Mi's `/check_fruits` is open to all"}


def shown_folders(page):
    rows = []
    for e in state["reference"]["folders"]:
        words, more = told(e["text"], page)
        file = "data/akumalib/%s.json" % e["name"] if e["name"].startswith("data_maps") else "data/mymod/%s/<name>.json" % e["name"]
        rows.append("| `%s` | %s%s | %s |" % (file, words, badge(e), more))
    return "| File | What | More |\n|---|---|---|\n" + "\n".join(rows)


KINDS = {"abilities": "Abilities", "block": "Blocks", "entity_type": "Entities", "item": "Items", "mob_effect": "Effects", "worldgen/structure": "Structures",
         "worldgen/biome": "Biomes", "damage_type": "Damage types"}


def shown_tags(page):
    blocks = []
    for kind, title in KINDS.items():
        rows = []
        for e in state["reference"]["tags"]:
            if e["name"].startswith(kind + "/"):
                words, more = told(e["text"], page)
                rows.append("| `%s` | %s%s | %s |" % (e["name"][len(kind) + 1:], words, badge(e), more))
        if not rows:
            continue
        blocks.append("### %s: `tags/%s/` { #tags-%s }\n\n| Tag | What it holds | More |\n|---|---|---|\n%s" % (title, kind, kind.split("/")[-1].replace("_", "-"), "\n".join(rows)))
    left = [e["name"] for e in state["reference"]["tags"] if not e["name"].startswith(tuple(k + "/" for k in KINDS))]
    if left:
        log.warning("tags of a kind the page does not know: %s", ", ".join(left))
    return "\n\n".join(blocks)


SHOWN = {"[settings]": shown_settings, "[commands]": shown_commands, "[folders]": shown_folders, "[tags]": shown_tags}


OLD_CODE = """!!! note "Code for 1.20.1"
    This page has not been rewritten yet: its code is for Minecraft 1.20.1. On 1.21.1 a few names differ: [Moving to 1.21.1](%s#addon-developers).

"""


def on_page_markdown(markdown, page, **kwargs):
    uri = page.file.src_uri
    if not uri.startswith("akumalib/"):
        return markdown
    others = used(markdown)
    markdown = CODE.sub(code, markdown)
    for place, shown in SHOWN.items():
        if re.search(r"^%s$" % re.escape(place), markdown, re.M):
            markdown = re.sub(r"^%s$" % re.escape(place), lambda m: shown(page), markdown, flags=re.M)
    under = imports(page.meta.get("classes") or [], page, others)
    if not under and "classes" not in page.meta and "```java" in markdown and "on 1.21.1 only" not in markdown[:700]:
        under = OLD_CODE % posixpath.relpath("moving-to-1.21.1.md", posixpath.dirname(uri))
    if under:
        markdown = re.sub(r"^(# .*\n)", lambda m: m[1] + "\n" + under, markdown, count=1, flags=re.M)
    return markdown


@event_priority(-90)
def on_page_content(content, page, **kwargs):
    uri = page.file.src_uri
    if not uri.startswith("akumalib/"):
        return content
    inside = uri[len("akumalib/"):]
    if inside == "i-want-to.md":
        def need(match):
            entry = state["classes"].get(match[1])
            if not entry:
                log.warning("%s names a class AkumaLib does not have: %s", uri, match[1])
                return match[0]
            return match[0] if len(entry["lines"]) == 2 else match[0].replace("</td>", " %s</td>" % versions(entry))
        content = re.sub(r"<code>([A-Z]\w+)</code></a></td>", need, content)
    if inside not in LISTS:
        prose = re.sub(r"<pre.*?</pre>", "", content, flags=re.S)
        named = {}
        for name in re.findall(r"<code>(\w+)(?:[.#&(][^<]*)?</code>", prose):
            if name in state["classes"]:
                named[name] = named.get(name, 0) + 1
        for name in page.meta.get("classes") or []:
            if name in state["classes"]:
                named.setdefault(name, 0)
                state["pages"].setdefault(name, []).append((98.5, page, ""))
        own = set(page.meta.get("classes") or [])
        for heading, anchor, title in re.findall(r'<h([1-4]) id="([^"]+)">(.*?)</h\1>', content, re.S):
            for name in re.findall(r"<code>(\w+)</code>", title):
                if name in named:
                    state["pages"].setdefault(name, []).append((100 - int(heading) + 2 * (name in own), page, "" if heading == "1" else "#" + anchor))
        for name, times in named.items():
            state["pages"].setdefault(name, []).append((min(times, 60), page, ""))
    moved = ANCHORS.get(inside)
    if moved:
        def link(new):
            path, _, part = address(new).partition("#")
            return "#" + part if path == page.url else posixpath.relpath(path, page.url) + "/#" + part
        content += '\n<script type="application/json" id="akl-moved">%s</script>' % json.dumps({old: link(new) for old, new in moved.items()})
    return content


# ---------------------------------------------------------------- every class

def theme(entry):
    for score, page, anchor in state["pages"].get(entry["name"], [])[:1]:
        if page.file.src_uri in state["sections"]:
            return state["sections"][page.file.src_uri]
    return next((name for start, name in PACKAGES if entry["package"].startswith(start)), "Reference")


def words(text):
    return re.sub(r"`([^`]*)`", r"<code>\1</code>", html.escape(text, quote=False))


def on_env(env, config, files, **kwargs):
    for found in state["pages"].values():
        found.sort(key=lambda f: -f[0])
    target = files.get_file_from_path("akumalib/classes.md")
    if not target:
        return
    page = target.page
    rows, own, counts = [], [], {}
    for name in sorted(OWN - set(state["classes"])):
        log.warning("akumalib_own_classes.json names a class AkumaLib does not have: %s", name)
    for entry in state["classes"].values():
        found = state["pages"].get(entry["name"])
        if not found:
            if entry["name"] not in OWN:
                log.warning("no page speaks of %s: name it on one, or put it in akumalib_own_classes.json", entry["name"])
            own.append('<li id="%s"><div><code class="akl-name">%s</code> %s</div><p>%s</p></li>' % (
                entry["name"], entry["name"], versions(entry), words(entry["text"])))
            continue
        kind = theme(entry)
        counts[kind] = counts.get(kind, 0) + 1
        _, there, anchor = found[0]
        link = '<a class="akl-page" href="%s%s">%s</a>' % (posixpath.relpath(there.url, page.url) + "/", anchor, html.escape(there.title))
        rows.append('<li id="%s" data-theme="%s" data-lines="%s"><div><code class="akl-name">%s</code> %s</div><p>%s</p>'
                    '<div class="akl-where"><code class="akl-import">import %s;</code>%s</div></li>' % (
                        entry["name"], html.escape(kind), " ".join(entry["lines"]), entry["name"],
                        versions(entry), words(entry["text"]), full_name(entry), link))
    order = list(dict.fromkeys(state["sections"].values()))
    chips = "".join('<button type="button" data-theme="%s" aria-pressed="false">%s <small>%d</small></button>' % (name, name, counts[name])
                    for name in sorted(counts, key=lambda n: order.index(n) if n in order else 99))
    box = ('<div class="akl-finder" data-for="akl-classes"><input type="search" class="akl-find" placeholder="A class, or what it does: grab, dash, NPC…" '
           'aria-label="Find a class"><div class="akl-chips" role="group" aria-label="Theme">%s</div>'
           '<div class="akl-chips" role="group" aria-label="Version"><button type="button" data-line="1.20.1" aria-pressed="false">Exists on 1.20.1</button>'
           '</div><p role="status"></p></div>' % chips)
    page.content = page.content.replace("<p>[classes]</p>", box + '<ul id="akl-classes" class="akl-classes">%s</ul>'
        '<details class="akl-own"><summary>AkumaLib\'s own (%d classes)</summary><p>They run the library. Any version may change them, or take them away: '
        'do not build on them.</p><ul class="akl-classes">%s</ul></details>' % ("".join(rows), len(own), "".join(own)))


# ---------------------------------------------------------------- the search of these pages, the old addresses

STUB = """<!doctype html>
<html lang="en"><head><meta charset="utf-8"><title>Moved</title>
<link rel="canonical" href="{full}"><meta name="robots" content="noindex">
<script>location.replace({parts}[location.hash.slice(1)] || "{to}")</script>
<noscript><meta http-equiv="refresh" content="0; url={to}"></noscript></head>
<body><p>This page moved: <a href="{to}">{full}</a></p></body></html>
"""


@event_priority(-100)
def on_post_build(config, **kwargs):
    site = Path(config.site_dir)
    index = json.loads((site / "search/search_index.json").read_text(encoding="utf-8"))
    docs = [doc for doc in index["docs"] if doc["location"].startswith("akumalib/") and not doc["location"].startswith("akumalib/classes/")]
    docs.append({"location": "akumalib/classes/", "title": "Every class", "text": ""})
    docs += [{"location": "akumalib/classes/#" + entry["name"], "title": entry["name"], "text": words(entry["text"]), "boost": 0.4}
             for entry in state["classes"].values() if state["pages"].get(entry["name"])]
    (site / "search/akumalib_index.json").write_text(json.dumps({**index, "docs": docs}, separators=(",", ":"), ensure_ascii=False), encoding="utf-8")
    for old, new in MOVED.items():
        url = address(old)
        page = site / url / "index.html"
        if page.exists():
            log.warning("%s has moved, and still has a page", old)
            continue

        def link(target):
            path, _, part = address(target).partition("#")
            return posixpath.relpath(path, url) + "/" + ("#" + part if part else "")

        parts = {anchor: link(target) for anchor, target in ANCHORS.get(old, {}).items()}
        page.parent.mkdir(parents=True, exist_ok=True)
        page.write_text(STUB.format(to=link(new), full=config.site_url + address(new), parts=json.dumps(parts)), encoding="utf-8")
