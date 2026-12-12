"""The fruit pages' layout, done at build so that the generated Markdown stays plain.

- Fruit page (mods/<mod>/fruits/<fruit>/): a row of its abilities, icon and name, under the title. The ones an
  awakening adds follow the page's Normal / Awakened switch.
- Fruit list (mods/<mod>/fruits/): each "Fruit | Theme | Box | Abilities" table becomes a grid of cards, which
  assets/javascripts/fruit-finder.js searches and filters. A list without boxes (Awaken Awaken no Mi) stays a table.
- "About the values" is the same note on every page: folded.
"""
import html
import logging
import re

log = logging.getLogger("mkdocs.hooks.fruit_pages")

FRUIT_PAGE = re.compile(r"mods/[^/]+/fruits/[^/]+/$")
FRUIT_LIST = re.compile(r"mods/[^/]+/fruits/$")
ABILITY = re.compile(r'<h2 id="([^"]+)">([^<]*)<a class="headerlink"[^>]*>[^<]*</a></h2>\s*<p><img [^>]*class="ability-icon"[^>]* src="([^"]+)"')
ROW = re.compile(r'<tr>\s*<td>(<img [^>]*class="fruit-icon"[^>]*>) <a href="([^"]+)"><strong>(.*?)</strong></a></td>\s*'
                 r"(?:<td>([^<]*)</td>\s*)?<td>(<img [^>]*class=\"box-icon\"[^>]*>) (\w+)</td>\s*<td>(.*?)</td>\s*</tr>", re.S)


def on_page_markdown(markdown, page, **kwargs):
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


def on_page_content(content, page, **kwargs):
    if FRUIT_LIST.match(page.url):
        return re.sub(r"<table>.*?</table>", grid, content, flags=re.S)
    # A renamed fruit's old page only redirects: it has no table.
    if FRUIT_PAGE.match(page.url) and "<table>" in content:
        links = ability_row(content, page.markdown)
        if not links:
            log.warning("no ability found on %s", page.url)
            return content
        row = f'<nav class="ability-row" aria-label="Abilities" data-search-exclude>{"".join(links)}</nav>\n'
        return content.replace("<table>", row + "<table>", 1)
    return content
