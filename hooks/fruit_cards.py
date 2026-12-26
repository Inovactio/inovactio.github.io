"""The fruit pages as cards, done at build so that the generated Markdown stays plain: the fruit and its facts, then the
row of its abilities (hooks/fruit_pages.py) beside its 3D models, then a card per ability: its main figures at the top,
the others as tiles, its animations beside the text. The ones an awakening adds follow the page's Normal / Awakened
switch. An animation goes to the ability its caption names, or to the one fruit_animations.json gives. The only thing left
out is "Hold | ∞ s".
"""
import html
import json
import logging
import os
import re

from mkdocs.plugins import event_priority

log = logging.getLogger("mkdocs.hooks.fruit_cards")

FRUIT_PAGE = re.compile(r"mods/[^/]+/fruits/[^/]+/$")
TAG = re.compile(r"<!--.*?-->|<(/?)([a-zA-Z][\w-]*)[^>]*?(/?)>", re.S)
VOID = {"img", "br", "hr", "input", "source", "wbr"}
CELLS = re.compile(r"<tr>\s*<td>(.*?)</td>\s*<td>(.*?)</td>\s*</tr>", re.S)
STATS = re.compile(r"<table>\s*<thead>\s*<tr>\s*<th>Stat</th>\s*<th>Value</th>\s*</tr>\s*</thead>.*?</table>", re.S)
KIND = re.compile(r'<p>(<img [^>]*class="ability-icon"[^>]*>)?\s*(<em>[^<]*</em>)</p>')
PICTURE = re.compile(r'<p>(<img [^>]*class="form-picture"[^>]*>)</p>')
FIGURE = re.compile(r'<figure[^>]*>\s*(<img [^>]*>)\s*<figcaption>(.*?)</figcaption>\s*</figure>', re.S)
# the figures a card shows at its top: the first name a table has, of each group
KEYS = (("Cooldown",), ("Damage", "Total Damage", "Projectile damage"),
        ("Range", "Reach", "Range (blocks)", "Zone Radius (blocks)"), ("Hold", "Duration", "Lasts"))
KEY_LENGTH = 24
# what comes just before a table that is not the whole ability's: the name of a form or of a mode, a sentence that opens it
LABEL = re.compile(r"(<p>\s*<strong>[^<]*</strong>(\s*|:((?!</p>).)*)</p>|:</p>)\s*$", re.S)
ENDLESS = ("Hold", "∞ s")
_placed = {}


def on_config(config):
    with open(os.path.join(os.path.dirname(__file__), "fruit_animations.json"), encoding="utf-8") as f:
        _placed.update(json.load(f))
    return config


def text(fragment):
    return html.unescape(re.sub(r"<[^>]*>", "", fragment)).strip()


def blocks(content):
    """The elements of a piece of page, one after the other."""
    found, start, depth = [], 0, 0
    for tag in TAG.finditer(content):
        closing, name, alone = tag.groups()
        if not name or alone or name.lower() in VOID:
            continue
        depth += -1 if closing else 1
        if closing and depth == 0:
            found.append(content[start:tag.end()].strip())
            start = tag.end()
    if content[start:].strip():
        found.append(content[start:].strip())
    return found


def pairs(css, rows):
    items = "\n".join(f"<div><dt>{name}</dt> <dd>{value}</dd></div>" for name, value in rows)
    css = f' class="{css}"' if css else ""
    return f"<dl{css}>\n{items}\n</dl>" if rows else ""


def key_rows(rows):
    """Where the rows a card shows at its top are, among an ability's."""
    names = [name for name, _ in rows]
    keys = []
    for group in KEYS:
        i = next((names.index(n) for n in group if n in names), None)
        if i is not None and rows[i] != ENDLESS and len(text(rows[i][1])) <= KEY_LENGTH:
            keys.append(i)
    return keys


def tiles(piece, before, lift):
    """A piece of an ability with its tables of figures as tiles, and the key figures of its first table if `lift`."""
    keys = []

    def table(match):
        nonlocal lift
        rows = CELLS.findall(match[0])
        opening = re.sub(r"^<div[^>]*>\s*", "", piece[:match.start()]) or before
        first = key_rows(rows) if lift and "<table>" not in opening and not LABEL.search(opening) else []
        lift = False
        keys.extend(rows[i] for i in first)
        return pairs("stats", [row for i, row in enumerate(rows) if i not in first and row != ENDLESS])

    return STATS.sub(table, piece), keys


def media_of(section, figures):
    return bool(figures) or any(PICTURE.fullmatch(piece) for piece in section)


def ability(section, figures, shown):
    """A card. `figures`: its animations; `shown`: the models of the page's viewer, whose still pictures would repeat it."""
    only = section[0].startswith('<div class="awk-only">')
    if only:
        section = blocks(section[0][len('<div class="awk-only">'):-len("</div>")])
    kind = KIND.fullmatch(section[1]) if len(section) > 1 else None
    if not kind:
        return "\n".join(['<div class="awk-only">', *section, "</div>"] if only else section)
    keys, body, wide, media, seen = [], [], [], [], set()
    for image, caption in figures:
        seen.add(re.search(r'src="([^"]*)"', image)[1])
        # a caption that only repeats the ability's name says nothing more
        named = "" if text(caption) == text(section[0]).rstrip("¶") else f"<figcaption>{caption}</figcaption>"
        media.append(f"<figure>{image}{named}</figure>")
    for i, piece in enumerate(section[2:], 2):
        picture = PICTURE.fullmatch(piece)
        if picture:
            source = re.search(r'src="([^"]*)"', picture[1])[1]
            if source not in seen and not (figures and re.sub(r".*/(\w+/[^/]*)\.\w+$", r"\1", source) in shown):
                media.append("<figure>" + picture[1].replace('class="form-picture"', 'class="still" loading="lazy"') + "</figure>")
            continue
        state = next((s for s in ("awk-n", "awk-a") if piece.startswith(f'<div class="{s}">')), "")
        # the figures of the whole ability: its first table, or the first one of its normal and of its awakened text;
        # under a smaller heading, they are those of one of its modes
        earlier = section[2:i]
        lift = not any("<h3" in e or "<table>" in e and (not state or not e.startswith('<div class="awk-')
                                                       or e.startswith(f'<div class="{state}">')) for e in earlier)
        # what opens it: for an awakened text, what opens the normal one before it
        before = next((e for e in reversed(earlier) if not (state and e.startswith('<div class="awk-'))), "")
        piece, top = tiles(piece, before, lift and "<h3" not in piece)
        if top:
            keys.append(pairs(f"main-figures {state}".strip(), top))
        # a table of several modes takes the whole width, with what follows it
        (wide if wide or "<table>" in piece and body and media_of(section, figures) else body).append(piece)
    icon, name = kind.groups()
    return (f'<div class="ability{" awk-only" if only else ""}">\n{icon or ""}\n{section[0]}\n<p class="ability-kind">{name}</p>\n'
            + "\n".join(keys) + f'\n<div class="ability-body">\n<div class="ability-text">\n' + "\n".join(body) + "\n</div>\n"
            + ('<div class="ability-media">\n' + "\n".join(media) + "\n</div>\n" if media else "")
            + ('<div class="ability-wide">\n' + "\n".join(wide) + "\n</div>\n" if wide else "") + "</div>\n</div>")


def head(title, sprite, table):
    facts = [(text(name), value) for name, value in CELLS.findall(table)]
    chips = [row for row in facts if row[0] in ("Type", "Theme", "Box")]
    more = [row for row in facts if row not in chips]
    # two more chips repeat the start of a fact in short
    short = []
    for name, value in more:
        chance = re.match(r"(\w+) ([\d.]+%)", text(value))
        if name == "Chance per opening" and chance:
            short.append(f"{chance[2]} per {chance[1]} box")
        count = re.match(r"(\d+):", text(value))
        if name == "Abilities" and count:
            short.append(f"{count[1]} abilit{'y' if count[1] == '1' else 'ies'}")
    short = "".join(f"<span>{s}</span>" for s in short)
    # the title stays out of the box: the search index gives what follows a heading in its box to that heading only
    title = title.replace(">", f">{sprite}", 1)
    return (f'{title}\n<div class="fruit-head">\n<div class="fruit-chips">\n{pairs("", chips)}\n'
            f'<p data-search-exclude aria-hidden="true">{short}</p>\n</div>\n{pairs("fruit-facts", more)}\n</div>')


def place(fruit, figures, names):
    """The animations of each ability, and those of none."""
    by_hand = _placed.get(fruit, {})
    placed, left = {}, []
    for image, caption in figures:
        said = text(caption)
        if said in by_hand:
            anchor = by_hand[said]
        else:
            named = [a for a, name in names.items() if re.search(rf"(?<!\w){re.escape(name.lower())}(?!\w)", said.lower())]
            anchor = max(named, key=lambda a: len(names[a]), default=None)
        if anchor in names:
            placed.setdefault(anchor, []).append((image, caption))
        else:
            log.warning("%s: no ability for the animation \"%s\": give it one in fruit_animations.json", fruit, said)
            left.append((image, caption))
    return placed, left


def fruit_page(content, fruit):
    sections = [[]]
    for block in blocks(content):
        if block.startswith("<h2") or re.match(r'<div class="awk-only">\s*<h2', block):
            sections.append([])
        sections[-1].append(block)
    title = sprite = table = viewer = row = ""
    figures, rest, note = [], [], None
    for block in sections[0]:
        if block.startswith("<h1"):
            title = block
        elif block.startswith('<nav class="ability-row"'):
            row = block
        elif 'class="mod-icon"' in block and not sprite:
            sprite = re.search(r"<img [^>]*>", block)[0].replace('class="mod-icon"', 'class="fruit-sprite"')
        elif block.startswith("<table>") and not table:
            table = block
        elif block.startswith('<div class="model-viewer"'):
            viewer = f'<div class="fruit-models">\n{block}\n{rest.pop()}\n</div>'
        elif re.search(r"<summary>Animations</summary>", block):
            figures = FIGURE.findall(block)
            if len(figures) != block.count("<img"):
                log.warning("%s: an animation does not have the expected shape", fruit)
                return None
            note = re.search(r"<p>(Taken in game.*?)</p>", block)
        else:
            rest.append(block)
    anchors = {}
    for section in sections[1:]:
        anchor, name = re.search(r'<h2 id="([^"]+)">(.*?)<a class="headerlink"', section[0], re.S).groups()
        anchors[anchor] = text(name)
    placed, left = place(fruit, figures, anchors)
    if note:
        rest = [b.replace("</details>", f"<p>Animations: {note[1][0].lower()}{note[1][1:]}</p>\n</details>") if "<summary>About the values" in b else b
                for b in rest]
    shown = set(re.search(r'data-ids="([^"]*)"', viewer)[1].split()) if viewer else set()
    rest = "\n".join(rest)
    lead = (f'<div class="fruit-lead">\n<div class="fruit-side">\n{row}\n{rest}\n</div>\n{viewer}\n</div>' if viewer
            else f"{row}\n{rest}")
    cards = [ability(section, placed.get(anchor, []), shown) for anchor, section in zip(anchors, sections[1:])]
    return "\n".join([head(title, sprite, table), lead, *cards])


# after the other hooks, which read the page as the Markdown gives it
@event_priority(-50)
def on_page_content(content, page, **kwargs):
    if FRUIT_PAGE.match(page.url) and '<nav class="ability-row"' in content:
        return fruit_page(content, page.url.split("/")[-2]) or content
    return content


def on_post_page(output, page, **kwargs):
    """The styles place the fruit's name and picture by what follows the title: nothing may stand in between."""
    if FRUIT_PAGE.match(page.url) and 'class="fruit-head"' in output and not re.search(r'</h1>\s*<div class="fruit-head">', output):
        log.warning("%s: something stands between the title and the fruit's header, its picture would leave its place", page.url)
    return output
