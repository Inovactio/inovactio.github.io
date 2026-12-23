"""Lighter pages, and tables that fit the screen.

- Every picture of a page but its first loads when the reader comes near it, and carries its size, so the text does
  not jump when it arrives.
- A wide table that lists things becomes small cards on a phone, a card per row (docs/assets/stylesheets/extra.css).
  The columns' names go to the style sheet through the table's style: no script needed. A table read across, such as
  one column per level, stays a table: it scrolls sideways and its first column stays in sight.

Runs after the hooks that rebuild a page's content.
"""

import html
import posixpath
import re
import struct
from pathlib import Path
from urllib.parse import unquote

from mkdocs.plugins import event_priority

IMAGE = re.compile(r"<img\b[^>]*>")
SOURCE = re.compile(r'\bsrc="([^"]+)"')
TABLE = re.compile(r"<table>(?=\s*<thead>\s*<tr>(.*?)</tr>\s*</thead>\s*<tbody>\s*<tr>\s*<td[^>]*>(.*?)</td>)", re.S)
HEADER = re.compile(r"<th\b[^>]*>(.*?)</th>", re.S)

# From this number of columns, a list becomes cards on a phone; from WIDE, its cells are set closer on a computer.
CARDS = 4
WIDE = 6

# Tables read across: the first column's name, for those the figures in the other names do not tell.
ACROSS = {"", "Stat", "Doriki", "Dial", "Sky Island's dial", "Wood"}
LEVEL = re.compile(r"(Level |Size )?\d")

sizes = {}


def size(path):
    """The width and height of a picture, read from the head of its file; None for a kind not read here."""
    if path not in sizes:
        sizes[path] = None
        if path.is_file():
            with path.open("rb") as file:
                head = file.read(32)
            if head[:8] == b"\x89PNG\r\n\x1a\n":
                sizes[path] = struct.unpack(">II", head[16:24])
            elif head[:4] == b"GIF8":
                sizes[path] = struct.unpack("<HH", head[6:10])
            elif head[8:15] == b"WEBPVP8" and head[15:16] == b"X":
                sizes[path] = tuple(1 + int.from_bytes(head[i:i + 3], "little") for i in (24, 27))
            elif head[8:15] == b"WEBPVP8" and head[15:16] == b"L":
                bits = int.from_bytes(head[21:25], "little")
                sizes[path] = (1 + (bits & 0x3FFF), 1 + (bits >> 14 & 0x3FFF))
            elif head[8:15] == b"WEBPVP8":
                sizes[path] = tuple(v & 0x3FFF for v in struct.unpack("<HH", head[26:30]))
    return sizes[path]


def images(content, page, docs):
    first = True

    def image(match):
        nonlocal first
        tag, extra = match[0], ""
        if "loading=" not in tag and not first:
            extra += ' loading="lazy"'
        first = False
        source = SOURCE.search(tag)
        if source and "://" not in source[1] and not re.search(r"\b(width|height|style)=", tag):
            found = size(docs / posixpath.normpath(posixpath.join(page.url, unquote(source[1]))))
            if found:
                extra += ' width="%d" height="%d"' % found
        return "<img" + extra + tag[4:]

    return IMAGE.sub(image, content)


def tables(content):
    def table(match):
        names = [html.unescape(re.sub(r"<[^>]+>", "", name)).strip() for name in HEADER.findall(match[1])]
        if len(names) < CARDS:
            return match[0]
        wide = " data-wide" if len(names) >= WIDE else ""
        # no name above a column of pictures: a list all the same
        across = names[0] in ACROSS and not re.fullmatch(r"\s*<img[^>]*>\s*", match[2])
        if across or sum(bool(LEVEL.match(name)) for name in names[1:]) > 1:
            return "<table data-across%s>" % wide
        style = "".join('--h%d:"%s";' % (i, name.replace("\\", "\\\\").replace('"', '\\"'))
                        for i, name in enumerate(names, 1) if i > 1 and name)
        return '<table data-cards%s style="%s">' % (wide, html.escape(style))

    return TABLE.sub(table, content)


@event_priority(-100)
def on_page_content(content, page, config, **kwargs):
    return tables(images(content, page, Path(config.docs_dir)))
