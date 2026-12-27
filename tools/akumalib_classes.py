"""Writes docs/akumalib/classes.json: AkumaLib's public classes, read from its source code in both versions.

    python -I -X utf8 tools/akumalib_classes.py <AkumaLib 1.21.1 folder> <AkumaLib 1.20.1 folder>

Run it at each release of AkumaLib, on the released code. The site's build cannot do it: the sources are not in this
repository. hooks/akumalib_docs.py then adds the page of each class, and warns about a page that names a class gone.

A class is in the list when an addon may use it: public, and out of the packages the library keeps for itself (PRIVATE).
A class of client/ that a page names, and any class a page declares as its own, are in the list all the same.
What it is for is the first sentence of its comment; since when, on 1.21.1, comes from the release tags.
"""

import json
import re
import subprocess
import sys
from pathlib import Path

ROOT = "src/main/java/com/inovactio/akumalib/"
PRIVATE = ("gametest/", "mixins/", "network/", "events/", "commands/", "compat/", "config/", "loot/", "renderers/layers/",
           "client/", "effects/", "AkumaLibMod", "api/mixins/")
# parts of client/ an addon calls
KEPT = ("client/firstperson/", "client/pieces/", "api/mixins/")
DECLARATION = re.compile(r"^public (?:(abstract|final|sealed|non-sealed) )*(class|interface|enum|record|@interface) (\w+)", re.M)
DOCS = Path(__file__).parent.parent / "docs/akumalib"
OUT = DOCS / "classes.json"
# the classes with no comment of their own in the code, or whose comment speaks to us alone
TEXTS = json.loads(Path(__file__).with_name("akumalib_texts.json").read_text(encoding="utf-8"))


def sentence(comment):
    """The first sentence of a class comment, in plain words."""
    text = re.sub(r"^\s*\*? ?", "", comment, flags=re.M)
    text = re.split(r"\n\s*@\w+ |<p>|<ul>|<pre>|\n\s*\n", text)[0]
    text = re.sub(r"\{@(?:link|linkplain|code|value)\s+([^}]*)\}", lambda m: "`%s`" % re.sub(r"^.*#|\(.*$", "", m[1].split()[-1]), text)
    text = re.sub(r"</?(?:p|b|i|em|ul|ol|li|pre|br|code|strong|h\d)/?>", "", text)
    # what only we can read: ticket numbers, dates, who asked
    text = re.sub(r"\s*\([^()]*(?:#\d+|maintainer|\d{4}-\d\d-\d\d)[^()]*\)", "", text)
    text = re.sub(r"\s+", " ", text).replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&").strip()
    for stop in re.finditer(r"[^\d.][.:](?=\s+[A-Z`\"]|\s*$)|\w:(?= )", text):
        done = text[:stop.end()]
        if done.count("(") == done.count(")") and len(done) > 25:
            text = done
            break
    text = text.rstrip(".:").strip()
    return "" if re.search(r"#\d+|maintainer|⚠", text) else text


def declared():
    """The classes a page gives as its own, in its front matter."""
    heads = (page.read_text(encoding="utf-8").split("\n---\n")[0] for page in DOCS.rglob("*.md"))
    return {name.strip() for head in heads for names in re.findall(r"^classes: \[(.*)\]$", head, re.M) for name in names.split(",")}


def named():
    """The classes the pages write about."""
    pages = (page.read_text(encoding="utf-8") for page in DOCS.rglob("*.md")
             if page.name not in ("changelog.md", "size-defects.md", "base-mod-fixes.md"))
    return {name for text in pages for name in re.findall(r"`([A-Z]\w+)(?:[.#(][^`]*)?`", text)}


def classes(folder, shown, own):
    found = {}
    root = Path(folder) / ROOT
    for path in sorted(root.rglob("*.java")):
        inside = path.relative_to(root).as_posix()
        private = inside.startswith(PRIVATE) and not inside.startswith(KEPT)
        if private and path.stem not in own and not (inside.startswith("client/") and path.stem in shown):
            continue
        code = path.read_text(encoding="utf-8")
        match = DECLARATION.search(code)
        if not match or match[3] != path.stem or "@Deprecated" in code[max(0, match.start() - 80):match.start()]:
            continue
        comment = re.findall(r"/\*\*(.*?)\*/\s*(?:@[^\n]*\n\s*)*\Z", code[:match.start()], re.S)
        kind = "abstract class" if "abstract " in match[0] else match[2].replace("@interface", "annotation")
        found[match[3]] = {"package": inside.rsplit("/", 1)[0].replace("/", ".") if "/" in inside else "",
                           "kind": kind, "text": sentence(comment[0]) if comment else ""}
    return found


def anywhere(folder):
    """Every class of a version, public or not: one that only became public is not a new one."""
    root = Path(folder) / ROOT
    return {path.stem for path in root.rglob("*.java") if not path.relative_to(root).as_posix().startswith("gametest/")}


def since(folder, names):
    """The release of the 1.21.1 line each class came with, for those the 1.20.1 line does not have."""
    def git(*args):
        return subprocess.run(["git", "-C", folder, *args], capture_output=True, text=True, encoding="utf-8").stdout.split()
    first = {}
    tags = sorted((t for t in git("tag") if re.search(r"1\.21\.1-v?\d+\.\d+\.\d+$", t)),
                  key=lambda t: [int(n) for n in re.findall(r"\d+", t.rsplit("-", 1)[1])])
    for tag in tags:
        there = {Path(p).stem for p in git("ls-tree", "-r", "--name-only", tag, ROOT) if "/gametest/" not in p}
        for name in names & there:
            first.setdefault(name, re.search(r"[\d.]+$", tag)[0])
    return first


def main(new, old):
    shown, own = named(), declared()
    here, there = classes(new, shown, own), classes(old, shown, own)
    current = re.search(r"^mod_version=(.+)$", (Path(new) / "gradle.properties").read_text(encoding="utf-8"), re.M)[1].strip()
    came = since(new, set(here) - set(there))
    before = anywhere(old)
    listed = []
    for name in sorted(set(here) | set(there), key=str.lower):
        entry = {"name": name, **(here.get(name) or there[name])}
        if not entry["text"] and name in there:
            entry["text"] = there[name]["text"]
        entry["text"] = TEXTS.get(name) or entry["text"]
        entry["lines"] = [line for line, side in (("1.21.1", here), ("1.20.1", there)) if name in side]
        if name not in here and name not in shown:
            continue  # gone from the current version, and no page speaks of it
        if name not in there:
            entry["since"] = came.get(name, current)
            if name in before:
                print("not public in the older version:", name)
        listed.append(entry)
    OUT.write_text(json.dumps({"version": current, "classes": listed}, ensure_ascii=False, indent=0) + "\n", encoding="utf-8", newline="\n")
    print(len(listed), "classes,", sum(len(e["lines"]) == 2 for e in listed), "in both versions,",
          sum(not e["text"] for e in listed), "without a comment")


if __name__ == "__main__":
    main(*sys.argv[1:3])
