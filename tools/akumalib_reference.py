"""Writes docs/akumalib/reference.json: AkumaLib's settings, commands and data pack files, read from its RELEASED code.

    python -I -X utf8 tools/akumalib_reference.py <AkumaLib repository> [--check <folder of 1.21.1> <folder of 1.20.1>]

Run it at each release of AkumaLib, once its tag is there: it reads the newest tag of each line (akumalib/v1.21.1-7.4.0,
akumalib/v7.1.0) with git, never the files of the folder, so nothing unpublished can come through.

- A setting: its key, its section, its default, its range, and the comment the code writes in the file for the players.
- A command: every form that does something, and who may use it.
- A data pack file: each tag of akumalib and each folder read in a data pack.

What the code does not say in plain words is in tools/akumalib_reference_texts.json. A text is ["what it does", "the page that
says more"], and a section has its title after them. The script stops when a command, a
tag, a folder or a section has no text there, and names the texts that serve nothing any more. A setting may have other
words than its comment: they are refused as soon as the comment changes.

--check compares with what the game itself gives, one folder for each version: akumalib-server.toml and
akumalib-client.toml as it wrote them, and commands.txt, one line for each command: "<level><tab>/<words> <name:Type>".
hooks/akumalib_docs.py draws the pages from the result.
"""

import hashlib
import io
import json
import re
import subprocess
import sys
import tarfile
from pathlib import Path

JAVA = "src/main/java/com/inovactio/akumalib/"
DATA = "src/main/resources/data/akumalib/"
OUT = Path(__file__).parent.parent / "docs/akumalib/reference.json"
TEXTS = Path(__file__).with_name("akumalib_reference_texts.json")
NOTE = re.compile(r"#\d{2,}|maintainer|\d{4}-\d\d-\d\d|⚠")


class Release:
    """The code of one tag."""

    def __init__(self, repository, tag):
        self.tag = tag
        packed = subprocess.run(["git", "-C", repository, "archive", "--format=tar", tag, JAVA, DATA], capture_output=True)
        if packed.returncode:
            sys.exit("%s: %s" % (tag, packed.stderr.decode("utf-8", "replace")))
        with tarfile.open(fileobj=io.BytesIO(packed.stdout)) as tar:
            self.files = {f.name: tar.extractfile(f).read() for f in tar.getmembers() if f.isfile()}
        self.names = sorted(self.files)

    def read(self, name):
        return self.files[name].decode("utf-8").replace("\r\n", "\n")

    def java(self, folder=""):
        return [n for n in self.names if n.startswith(JAVA + folder) and n.endswith(".java")]

    def of(self, simple):
        """The code of a class, by its simple name."""
        return next((self.read(n) for n in self.names if n.endswith("/%s.java" % simple)), None)


# ---------------------------------------------------------------- a little Java

def closed(text, start):
    """Where the bracket opened at start is closed, strings and characters left alone."""
    depth, at = 0, start
    while at < len(text):
        c = text[at]
        if c in "\"'":
            at += 1
            while text[at] != c:
                at += 2 if text[at] == "\\" else 1
        elif c in "([{":
            depth += 1
        elif c in ")]}":
            depth -= 1
            if not depth:
                return at
        at += 1
    raise ValueError("never closed: " + text[start:start + 80])


def bare(code):
    """Without its comments, strings kept."""
    return re.sub(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])\'|//[^\n]*|/\*.*?\*/', lambda m: " " if m[0][0] == "/" else m[0], code, flags=re.S)


def arguments(text):
    """The arguments of a call, split at its own commas."""
    found, start, at = [], 0, 0
    while at < len(text):
        c = text[at]
        if c in "([{":
            at = closed(text, at)
        elif c == '"':
            at += 1
            while text[at] != '"':
                at += 2 if text[at] == "\\" else 1
        elif c == ",":
            found.append(text[start:at].strip())
            start = at + 1
        at += 1
    last = text[start:].strip()
    return found + [last] if last else found


def calls(text):
    """a.b(x).c(y) as [("a.b", "x"), ("c", "y")]"""
    found, at = [], 0
    while True:
        match = re.compile(r"\s*\.?\s*([\w.]+)\s*").match(text, at)
        if not match:
            return found
        at = match.end()
        if at < len(text) and text[at] == ".":
            found.append((match[1], None))
            continue
        if at >= len(text) or text[at] != "(":
            return found + [(match[1], None)]
        end = closed(text, at)
        found.append((match[1], text[at + 1:end]))
        at = end + 1


def string(expression):
    """"a" + "b" as ab; None when it is anything else."""
    parts = re.findall(r'"((?:\\.|[^"\\])*)"', expression)
    if not parts or re.sub(r'"(?:\\.|[^"\\])*"|[\s+]', "", expression):
        return None
    return "".join(parts).replace('\\"', '"').replace("\\\\", "\\")


# ---------------------------------------------------------------- the settings

def constants(release, simple):
    """The names of an enum, one written inside another class (Outer.Inner) included."""
    *outer, simple = simple.split(".")
    code = bare(release.of(simple) or (release.of(outer[-1]) if outer else None) or "")
    match = re.search(r"\benum %s\b[^{]*\{" % simple, code)
    if not match:
        sys.exit("an enum is not found: " + simple)
    body = code[match.end():closed(code, match.end() - 1)]
    names = []
    for part in arguments(body.split(";")[0]):
        names.append(re.match(r"(?:@\w+(?:\([^)]*\))?\s*)*(\w+)", part)[1])
    return names


def plain(text):
    """A comment without what only we can read."""
    text = re.sub(r"\s*\([^()]*(?:#\d{2,}|maintainer|\d{4}-\d\d-\d\d)[^()]*\)", "", re.sub(r"\s+", " ", text)).strip()
    return text


def settings(release):
    found, sections = [], {}
    for file, main in (("server", "AkumaServerConfig"), ("client", "AkumaClientConfig")):
        code = bare(release.of(main))
        start = code.index("static {")
        code = code[start:closed(code, code.index("{", start)) + 1]
        # one class to a section, in the order of the file
        for part in re.split(r"(?=\b\w+Section \w+ = new \w+Section\()", code):
            of = re.match(r"(\w+Section) ", part)
            if of:
                own = bare(release.of(of[1]))
                begin = own.index("{", own.index(of[1] + "("))
                part = own[begin:closed(own, begin) + 1]
            section = []
            for statement in re.findall(r'(?:"(?:\\.|[^"\\])*"|[^";])+', part):
                at = statement.find("builder")
                if at < 0:
                    continue
                comment = ""
                for name, given in calls(statement[at:]):
                    if name in ("builder.comment", "comment"):
                        lines = [string(a) for a in arguments(given)]
                        if None in lines:
                            sys.exit("a comment is not a text: " + given[:120])
                        comment = re.sub(r"(?<=\w/) (?=\w)", "", " ".join(lines))
                    elif name in ("builder.push", "push"):
                        section.append(string(given))
                        sections.setdefault((file, section[-1]), plain(comment) if comment and "Configuration" not in comment else "")
                    elif name in ("builder.pop", "pop"):
                        section.pop()
                    elif name in ("builder.define", "define") or re.match(r"(builder\.)?define[A-Z]", name):
                        found.append(setting(release, file, ".".join(section), name.split(".")[-1], arguments(given), plain(comment)))
    return found, sections


def setting(release, file, section, call, given, comment):
    key = string(given[0]) or string(re.match(r"List\.of\((.*)\)$", given[0])[1])
    entry = {"key": key, "file": file, "section": section, "text": comment}
    value = given[1]
    if call == "defineEnum":
        kind, name = value.rsplit(".", 1)
        entry.update(default='"%s"' % name, values=constants(release, ".".join(kind.split(".")[-2:])))
    elif call.startswith("defineList"):
        entry["default"] = "[]"
        if value not in ("List::of", "List.of()", "Collections::emptyList", "ArrayList::new"):
            sys.exit("the default of a list is not read: %s = %s" % (key, value))
    elif call == "defineInRange":
        entry.update(default=number(value), range=[number(given[2]), number(given[3])])
    else:
        entry["default"] = string(value) and '"%s"' % string(value) or value
    if NOTE.search(comment):
        print("one of our notes is left in the comment of", key, ":", NOTE.search(comment)[0])
    return entry


def number(text):
    text = text.strip().rstrip("DdFfL").replace("_", "")
    share = re.fullmatch(r"([\d.]+) / ([\d.]+)", text)
    if share:
        return str(float(share[1]) / float(share[2]))
    if not re.fullmatch(r"-?[\d.]+", text):
        sys.exit("a figure is not read: " + text)
    return text if "." not in text else str(float(text))


# ---------------------------------------------------------------- the commands

class Node:
    def __init__(self, word):
        self.word, self.level, self.runs, self.kids = word, None, False, []

    def then(self, kid):
        same = next((k for k in self.kids if k.word == kid.word), None)
        if not same:
            self.kids.append(kid)
            return
        same.runs |= kid.runs
        for grandchild in kid.kids:
            same.then(grandchild)


def commands(release):
    root = Node("")
    for name in release.java("commands/"):
        code = bare(release.read(name))
        match = re.search(r"dispatcher\.register\(", code)
        if not match:
            continue
        here = {}
        head = code[code.rindex("void register(", 0, match.start()):match.start()]
        for kind, made in re.findall(r"LiteralArgumentBuilder<\w+> (\w+) = ([^;]+);", head):
            here[kind] = node(release, code, made, here)
        for variable, enum, target, start in ((m[2], m[1], m[3], m.end()) for m in re.finditer(r"for \((\w+) (\w+) : \w+\.values\(\)\) \{\s*(\w+)\.then\(", head)):
            inside = head[start:closed(head, start - 1)]
            for constant in constants(release, enum):
                here[target].then(node(release, code, inside, {**here, variable: constant}))
        root.then(node(release, code, code[match.end():closed(code, match.end() - 1)], here))
    found = []

    def walk(one, words, level):
        level = one.level if one.level is not None else level
        words = words + [one.word]
        if one.runs:
            found.append({"command": "/" + " ".join(words), "level": level})
        for kid in sorted(one.kids, key=lambda k: (k.word[0] == "<", 0)):
            walk(kid, words, level)

    for one in sorted(root.kids, key=lambda n: n.word):
        walk(one, [], 0)
    return found


def shorter(listed):
    """/x show and /x show <player> as /x show [<player>]: one line for the forms that only add an argument."""
    found = []
    for entry in listed:
        last = found[-1] if found else None
        more = last and re.fullmatch(re.escape(last["whole"]) + r" (<\w+>)", entry["command"])
        if more and last["level"] == entry["level"] and last["lines"] == entry["lines"]:
            last["whole"] = entry["command"]
            last["added"].append(more[1])
        else:
            found.append({**entry, "whole": entry["command"], "added": []})
    for entry in found:
        entry["command"] += "".join(" [" + one for one in entry["added"]) + "]" * len(entry.pop("added"))
        del entry["whole"]
    return found


def word(expression, here):
    """The text a literal is made of: "x", a parameter that holds one, or the name of an enum's constant."""
    known = string(expression)
    if known is not None:
        return known
    base = expression.split(".")[0]
    if base not in here:
        sys.exit("the word of a command is not read: " + expression)
    return here[base].lower() if "toLowerCase" in expression else here[base]


def node(release, code, expression, here):
    chain = calls(expression.strip())
    first, given = chain[0]
    start, _, method = first.partition(".")
    if start in here:  # node.executes(...): a branch it was given, then a call on it
        chain[:1] = [(start, None), (method, given)] if method else chain[:1]
        first, given = start, None
    if given is None:
        made = here[first]
    elif first == "Commands.literal":
        made = Node(word(given, here))
    elif first == "Commands.argument":
        made = Node("<%s>" % word(arguments(given)[0], here))
    else:  # a method of the class that makes a branch: its own return, with what it is given
        match = re.search(r"\b%s\(([^)]*)\)\s*\{" % re.escape(first), code)
        if not match:
            sys.exit("a command is made in a way the script does not read: " + expression[:100])
        body = code[match.end():closed(code, match.end() - 1)]
        names = [p.split()[-1] for p in arguments(re.sub(r"<[^<>]*>", "", match[1]))]
        inner = {}
        for name, value in zip(names, arguments(given)):
            if string(value) is not None:
                inner[name] = string(value)
            elif re.match(r"(Commands\.|\w+\()", value):
                inner[name] = node(release, code, value, here)
        made = node(release, code, re.search(r"\breturn (.*);", body, re.S)[1], inner)
    for name, given in chain[1:]:
        if name == "then":
            made.then(node(release, code, given, here))
        elif name == "executes":
            made.runs = True
        elif name == "requires":
            level = re.search(r"hasPermission\((\d)\)", given)
            made.level = int(level[1]) if level else re.sub(r".*(?:::|hasPermission\()|\(\)|\)", "", given)
    return made


# ---------------------------------------------------------------- the files of a data pack

def data(release):
    # 1.20.1 has tags/items where 1.21.1 has tags/item: one name for both
    tags = {re.sub(r"^(block|item|entity_type)s/", r"\1/", name[len(DATA + "tags/"):-5])
            for name in release.names if name.startswith(DATA + "tags/") and name.endswith(".json")}
    folders = set()
    for name in release.java():
        if "/gametest/" in name:
            continue
        code = bare(release.read(name))
        tags |= {"abilities/" + found for found in re.findall(r'"tags/abilities/(\w+)\.json"', code)}
        if "ReloadListener" in code:
            known = dict(re.findall(r'String (\w+) = "([\w/]+)"', code))
            for given in re.findall(r"super\(([^;]*)\);", code):
                last = arguments(given)[-1]
                folder = string(last) or known.get(last)
                if folder and re.fullmatch(r"[a-z_/]+", folder):
                    folders.add(folder)
            folders |= set(re.findall(r'"(akumalib/[a-z_]+)"', code))
        folders |= {"data_maps/%s/%s" % (registry.lower().replace("biome", "worldgen/biome"), named) for named, registry in re.findall(
            r'DataMapType\.builder\(ResourceLocation\.fromNamespaceAndPath\([\w.]+, "(\w+)"\),\s*Registries\.(\w+)', code)}
    return sorted(t for t in tags if "gametest" not in t), sorted(folders)


# ---------------------------------------------------------------- both versions together

def mark(comment):
    return hashlib.sha1(comment.encode("utf-8")).hexdigest()[:8]


def newest(repository, pattern):
    tags = subprocess.run(["git", "-C", repository, "tag"], capture_output=True, text=True).stdout.split()
    fit = [t for t in tags if re.fullmatch(pattern, t)]
    return sorted(fit, key=lambda t: [int(n) for n in re.findall(r"\d+", t.rsplit("-", 1)[-1])])


def both(new, old, key):
    """The entries of the two versions as one list, in the order of the newer one."""
    left, right = {key(e): e for e in new}, {key(e): e for e in old}
    order = list(left)
    for at, name in enumerate(right):  # what only the older one has goes after the one it follows there
        if name not in left:
            before = [n for n in list(right)[:at] if n in order]
            order.insert(order.index(before[-1]) + 1 if before else 0, name)
    found = []
    for name in order:
        entry = dict(left.get(name) or right[name])
        entry["lines"] = [line for line, side in (("1.21.1", left), ("1.20.1", right)) if name in side]
        if len(entry["lines"]) == 2:
            other = {k: v for k, v in right[name].items() if k in ("default", "range", "level", "values") and v != entry.get(k)}
            if other:
                entry["on 1.20.1"] = other
        found.append(entry)
    return found


def main(repository, check):
    lines = newest(repository, r"akumalib/v1\.21\.1-\d+\.\d+\.\d+")
    now, before = Release(repository, lines[-1]), Release(repository, newest(repository, r"akumalib/v\d+\.\d+\.\d+")[-1])
    print("read:", now.tag, "and", before.tag)
    texts, missing, used = json.loads(TEXTS.read_text(encoding="utf-8")), [], set()

    def text(kind, name):
        used.add((kind, name))
        if name not in texts[kind]:
            missing.append("%s: %s" % (kind, name))
        return texts[kind].get(name, "")

    (new, sections), (old, older) = settings(now), settings(before)
    listed = both(new, old, lambda e: (e["file"], e["section"], e["key"]))
    # the release a setting came with, for those the 1.20.1 line does not have
    first = {}
    for tag in lines:
        for entry in settings(Release(repository, tag))[0]:
            first.setdefault((entry["file"], entry["section"], entry["key"]), tag.rsplit("-", 1)[1])
    for entry in listed:
        if entry["lines"] == ["1.21.1"]:
            entry["since"] = first[(entry["file"], entry["section"], entry["key"])]
        own = texts["settings"].get(entry["key"])
        if own:  # other words than the comment's, as long as the comment is the one they were written for
            used.add(("settings", entry["key"]))
            if own["for"] != mark(entry["text"]):
                missing.append("settings: %s, whose comment is now (%s): %s" % (entry["key"], mark(entry["text"]), entry["text"]))
            entry["text"] = own["text"]
        if not entry["text"]:
            missing.append("settings: " + entry["key"])
    parts = [{"file": file, "name": name, "text": text("sections", file + " " + name)} for file, name in {**sections, **older}]
    typed = both(commands(now), commands(before), lambda e: e["command"])
    short = shorter(typed)
    for entry in short:
        entry["text"] = text("commands", entry["command"])
    (tags, folders), (tags_before, folders_before) = data(now), data(before)

    def files(kind, left, right):
        return [{"name": n, "text": text(kind, n), "lines": [line for line, side in (("1.21.1", left), ("1.20.1", right)) if n in side]}
                for n in sorted({*left, *right})]

    result = {"versions": {"1.21.1": now.tag.rsplit("-", 1)[1], "1.20.1": before.tag.rsplit("v", 1)[1]}, "sections": parts, "settings": listed,
              "commands": short, "tags": files("tags", tags, tags_before), "folders": files("folders", folders, folders_before)}
    for kind, known in texts.items():
        for name in known:
            if (kind, name) not in used:
                print("a text that serves nothing any more:", kind, name)
    if missing:
        sys.exit("\n".join(["no text in %s:" % TEXTS.name, *missing]))
    OUT.write_text(json.dumps(result, ensure_ascii=False, indent=0) + "\n", encoding="utf-8", newline="\n")
    print(len(listed), "settings,", len(short), "commands (%d forms)," % len(typed), len(result["tags"]), "tags,", len(result["folders"]), "folders")
    if check:
        sys.exit(any([compare({**result, "commands": typed}, line, Path(folder)) for line, folder in zip(("1.21.1", "1.20.1"), check)]))


# ---------------------------------------------------------------- against the game

def compare(result, line, folder):
    """What the game writes and answers, against what the script read."""
    wrong = []
    for file in ("server", "client"):
        section, game = "", {}
        for row in (folder / ("akumalib-%s.toml" % file)).read_text(encoding="utf-8").splitlines():
            head = re.match(r"\s*\[([\w.]+)\]", row)
            value = re.match(r"\s*(\w+) = (.*)", row)
            if head:
                section = head[1]
            elif value:
                game[(section, value[1])] = value[2]
        read = {}
        for e in result["settings"]:
            if e["file"] == file and line in e["lines"]:
                read[(e["section"], e["key"])] = (e.get("on 1.20.1", {}) if line == "1.20.1" else {}).get("default", e["default"])
        for name in sorted({*game, *read}):
            a, b = game.get(name), read.get(name)
            if a != b and not (a and b and re.fullmatch(r"[\d.E-]+", a) and float(a) == float(b)):
                wrong.append("%s %s: the game has %s, the script %s" % (file, ".".join(name), a, b))
    game = {}
    for row in (folder / "commands.txt").read_text(encoding="utf-8").splitlines():
        level, command = row.split("\t")
        game[re.sub(r"<(\w+):\w+>", r"<\1>", command)] = int(level)
    read = {e["command"]: (e.get("on 1.20.1", {}) if line == "1.20.1" else {}).get("level", e["level"]) for e in result["commands"] if line in e["lines"]}
    for name in sorted({*game, *read}):
        if name not in game or name not in read or isinstance(read[name], int) and read[name] != game[name]:
            wrong.append("%s: the game has %s, the script %s" % (name, game.get(name), read.get(name)))
    print(line, "against the game:", "the same" if not wrong else "%d differences" % len(wrong), *wrong, sep="\n  " if wrong else " ")
    return bool(wrong)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[3:5] if "--check" in sys.argv else None)
