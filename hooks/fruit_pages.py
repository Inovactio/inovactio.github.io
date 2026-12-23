"""The fruit pages' layout, done at build so that the generated Markdown stays plain.

- Fruit page (mods/<mod>/fruits/<fruit>/): a row of its abilities, icon and name, under the title. The ones an
  awakening adds follow the page's Normal / Awakened switch.
- Fruit list (mods/<mod>/fruits/): each "Fruit | Theme | Box | Abilities" table becomes a grid of cards, which
  assets/javascripts/fruit-finder.js searches and filters. A list without boxes (Awaken Awaken no Mi) stays a table.
- The awakened tables of a page list their figures in the order of the normal ones, so that the switch can be read as
  a comparison.
- "About the values" is the same note on every page: folded.
- assets/fruits.json: every fruit of the four fruit mods, with its techniques, for the home page's search
  (assets/javascripts/home.js).
"""
import html
import json
import logging
import posixpath
import re
from pathlib import Path

log = logging.getLogger("mkdocs.hooks.fruit_pages")

FRUIT_PAGE = re.compile(r"mods/[^/]+/fruits/[^/]+/$")
FRUIT_LIST = re.compile(r"mods/[^/]+/fruits/$")
ABILITY = re.compile(r'<h2 id="([^"]+)">([^<]*)<a class="headerlink"[^>]*>[^<]*</a></h2>\s*<p><img [^>]*class="ability-icon"[^>]* src="([^"]+)"')
ROW = re.compile(r'<tr>\s*<td>(<img [^>]*class="fruit-icon"[^>]*>) <a href="([^"]+)"><strong>(.*?)</strong></a></td>\s*'
                 r"(?:<td>([^<]*)</td>\s*)?<td>(<img [^>]*class=\"box-icon\"[^>]*>) (\w+)</td>\s*<td>(.*?)</td>\s*</tr>", re.S)


# The normal text of a technique and the awakened one after it; the rows of a table, under its header line.
NORMAL_AWAKENED = re.compile(r'(<div class="awk-n" markdown>\n.*?\n</div>)(\s*)(<div class="awk-a" markdown>\n.*?\n</div>)', re.S)
ROWS = re.compile(r"(?<=\|---\|---\|\n)(?:\|.*(?:\n(?=\|)|))+")

# What the home page's search says of a fruit's mod.
MODS = {
    "missing-missing-no-mi": "Missing Missing no Mi",
    "inofruits": "InoFruits",
    "rework-rework-no-mi": "Rework Rework no Mi (1.21.1)",
    "awaken-awaken-no-mi": "Awakening, by Awaken Awaken no Mi (1.20.1)",
}
FRUITS = {}  # page address: what the search shows
THEMES = {}  # page address: the fruit's theme, which only the fruit lists give


def same_order(match):
    """The rows of the awakened tables in the order of the normal ones; a row only the awakened has comes last."""
    normal, between, awakened = match.groups()
    orders = [[row.split("|")[1] for row in table.splitlines()] for table in ROWS.findall(normal)]
    if len(orders) != len(ROWS.findall(awakened)):
        return match.group(0)
    tables = iter(orders)

    def sort(table):
        order = next(tables)
        rows = table.group(0).splitlines()
        rows.sort(key=lambda row: order.index(row.split("|")[1]) if row.split("|")[1] in order else len(order))
        return "\n".join(rows)
    return normal + between + ROWS.sub(sort, awakened)


def on_page_markdown(markdown, page, **kwargs):
    if FRUIT_PAGE.match(page.url):
        markdown = NORMAL_AWAKENED.sub(same_order, markdown)
    return markdown.replace('!!! note "About the values"', '??? note "About the values"')


def ability_row(content, markdown):
    awakened = set(re.findall(r'<div class="awk-only" markdown>\s*## .*?\{ #([^ }]+)', markdown))
    links = []
    for anchor, name, icon in ABILITY.findall(content):
        css = ' class="awk-toc"' if anchor in awakened else ""
        links.append(f'<a{css} href="#{anchor}"><img alt="" src="{icon}">{name}</a>')
    return links


def card(match):
    icon, url, name, theme, box_icon, box, abilities = match.groups()
    names = [html.unescape(a) for a in re.findall(r"<a [^>]*>(.*?)</a>", abilities)]
    count = f"{len(names)} abilit{'y' if len(names) == 1 else 'ies'}"
    return (f'<li data-box="{box}" data-abilities="{html.escape("|".join(names))}"><a href="{url}">{icon}'
            f'<span><strong>{name}</strong><small>{f"{theme} · " if theme else ""}{count}</small></span>{box_icon}</a></li>')


def grid(match):
    table = match.group(0)
    if 'class="fruit-icon"' not in table or 'class="box-icon"' not in table:
        return table
    cards = [card(row) for row in ROW.finditer(table)]
    if len(cards) != table.count('class="fruit-icon"'):
        log.warning("a row of a fruit list does not have the expected shape: %d cards for %d fruits",
                    len(cards), table.count('class="fruit-icon"'))
        return table
    return '<ul class="fruit-grid">\n' + "\n".join(cards) + "\n</ul>"


def remember(content, page):
    """The fruit of a page, for the home page's search: its name, icon and techniques."""
    icon = re.search(r'<img [^>]*class="(?:mod|ability)-icon"[^>]* src="([^"]+)"', content)
    FRUITS[page.url] = {
        "name": page.title,
        "mod": MODS[page.url.split("/")[1]],
        "url": page.url,
        "icon": posixpath.normpath(posixpath.join(page.url, icon.group(1))) if icon else "",
        "abilities": [html.unescape(name).strip() for _, name, _ in ABILITY.findall(content)],
    }


def on_page_content(content, page, **kwargs):
    if FRUIT_LIST.match(page.url):
        for row in ROW.finditer(content):
            THEMES[posixpath.normpath(posixpath.join(page.url, row.group(2))) + "/"] = html.unescape(row.group(4) or "")
        return re.sub(r"<table>.*?</table>", grid, content, flags=re.S)
    # A renamed fruit's old page only redirects: it has no table.
    if FRUIT_PAGE.match(page.url) and "<table>" in content:
        remember(content, page)
        links = ability_row(content, page.markdown)
        if not links:
            log.warning("no ability found on %s", page.url)
            return content
        row = f'<nav class="ability-row" aria-label="Abilities" data-search-exclude>{"".join(links)}</nav>\n'
        return content.replace("<table>", row + "<table>", 1)
    return content


def on_post_build(config, **kwargs):
    fruits = [dict(fruit, theme=THEMES.get(url, "")) for url, fruit in sorted(FRUITS.items())]
    path = Path(config.site_dir, "assets", "fruits.json")
    path.write_text(json.dumps(fruits, ensure_ascii=False, separators=(",", ":")), encoding="utf-8")
