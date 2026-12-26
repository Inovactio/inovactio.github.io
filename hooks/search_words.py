"""The words players search for, on the pages that answer them.

search_words.json holds them. Under "fruits", the characters who ate each fruit: every mod's page of the fruit gets a
line with their names, for the search only, as the page itself does not name them, and their names as search tags. A
tag outranks everything, and answers to its first letters: the words of "everyday" are never tags, or "Honey Queen"
would come before the pages about honey, and "Sandersonia" before those about sand. Under "pages", the search tags of
other pages.
"""

import html
import json
import re
from pathlib import Path

from mkdocs.plugins import event_priority

WORDS = json.loads(Path(__file__).with_suffix(".json").read_text(encoding="utf-8"))
FRUIT = re.compile(r"/fruits/([^/]+)/$")
EVERYDAY = set(WORDS["everyday"])


def eaters(page):
    fruit = FRUIT.search(page.url)
    return WORDS["fruits"].get(fruit[1].replace("-no-mi", ""), []) if fruit else []


def names_to_tags(names):
    for name in re.split(r"\s*[(),]\s*", ",".join(names)):
        words = [word for word in name.split() if word.lower() not in EVERYDAY and not word.isdigit()]
        if any(len(word) > 2 for word in words):
            yield " ".join(words)


def on_page_markdown(markdown, page, **kwargs):
    tags = [str(tag) for tag in page.meta.get("tags") or []]
    words = WORDS["pages"].get(page.url, []) + list(names_to_tags(eaters(page)))
    if words:
        page.meta["tags"] = tags + [word for word in words if word not in tags]
    return markdown


# After link_previews, which reads the page as written. Before fruit_cards, which keeps a fruit's title right above its
# header, where the styles look for it: a line put between the two later sends the fruit's picture to the top of the page.
@event_priority(-40)
def on_page_content(content, page, **kwargs):
    names = eaters(page)
    if not names:
        return content
    line = "Eaten in the story by %s." % ", ".join(names)
    return content.replace("</h1>", "</h1>\n<p hidden>%s</p>" % html.escape(line, quote=False), 1)
