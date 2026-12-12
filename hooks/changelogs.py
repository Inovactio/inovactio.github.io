"""Folds the older versions of a changelog, at build so that the Markdown stays plain.

Each version keeps its title, its date and its download link in sight; its notes fold under their own first sentence.
The latest version of each Minecraft line stays open. assets/javascripts/changelog.js opens the version a link points at.
"""
import html
import logging
import re

log = logging.getLogger("mkdocs.hooks.changelogs")

VERSION = re.compile(r'(<h2 id="[^"]*">)([^<]*)')
BODY = re.compile(r'<div class="changelog-body"[^>]*>.*?\n</div>', re.S)


def text_of(fragment):
    return re.sub(r"\s+", " ", html.unescape(re.sub(r"<[^>]+>", "", fragment))).strip()


def lead(body):
    """What the version says of itself: the bold start of a paragraph, or else the first sentence."""
    paragraphs = re.findall(r"<p>(.*?)</p>", re.sub(r"<blockquote>.*?</blockquote>", "", body, flags=re.S), re.S)
    for paragraph in paragraphs[:2]:
        bold = re.match(r"\s*<strong>(.*?)</strong>", paragraph, re.S)
        if bold:
            return text_of(bold[1]).rstrip(":")
    if not paragraphs:
        return "Release notes"
    return re.match(r".*?[.!:](?=\s|$)|.*", text_of(paragraphs[0]))[0].rstrip(":")


def on_page_content(content, page, **kwargs):
    if not page.url.endswith("changelog/"):
        return content
    parts = re.split(r'(?=<h2 id="v)', content)
    seen = set()
    for i, part in enumerate(parts[1:], 1):
        line = "1.21.1" if "Minecraft 1.21.1" in VERSION.match(part)[2] else "1.20.1"
        state = "" if line in seen else " open"
        seen.add(line)
        parts[i], found = BODY.subn(
            lambda m: f'<details class="changelog-notes"{state}>\n<summary>{html.escape(lead(m[0]))}</summary>\n{m[0]}\n</details>', part)
        if found != 1:
            log.warning("%s: %d notes under one version, expected 1", page.url, found)
    return "".join(parts)
