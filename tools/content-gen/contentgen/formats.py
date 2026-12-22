"""Parsers for the compact authoring formats in tools/content-gen/src (see README.md).

Every parser returns plain dicts shaped exactly like the app's @Serializable classes in
core/model/Content.kt, so the build can dump them straight to assets/content.
"""
from __future__ import annotations

import hashlib
import json
import re
from pathlib import Path

ACCENTS = {"US", "UK", "AU", "CA"}
P5_BLANK = "-------"
POSITION = re.compile(r"^\[\d\]$")
DIRECTIVE = re.compile(r"^(@|>|\?|\*|-|=|~|#|g:|g\||img:|tr:|//)")


class FormatError(Exception):
    def __init__(self, path: Path, line: int, msg: str):
        super().__init__(f"{path.name}:{line}: {msg}")


SLOT_SALT = "s90:"  # chosen so every Part's answer letters stay within a few % of uniform (validate.py checks)


def answer_slot(question_id: str, n: int) -> int:
    """Stable position of the correct option: a hash of the id, so editing other items never moves it."""
    return int(hashlib.sha1((SLOT_SALT + question_id).encode("utf-8")).hexdigest(), 16) % n


def _header(path: Path, no: int, line: str) -> tuple[str, dict[str, str]]:
    parts = line[1:].split()
    if not parts:
        raise FormatError(path, no, "header without id")
    fields = {}
    for p in parts[1:]:
        if "=" not in p:
            raise FormatError(path, no, f"expected key=value, got '{p}'")
        k, v = p.split("=", 1)
        fields[k] = v
    return parts[0], fields


# ---------------------------------------------------------------------------- questions (.q)

def parse_questions(path: Path) -> list[dict]:
    groups: list[dict] = []
    g: dict | None = None
    q: dict | None = None
    passage: dict | None = None
    options: list[tuple[bool, str]] = []

    def close_question(no: int):
        nonlocal q, options
        if q is None:
            return
        if not options:
            raise FormatError(path, no, f"{q['id']}: question without options")
        correct = [t for ok, t in options if ok]
        wrong = [t for ok, t in options if not ok]
        if len(correct) != 1:
            raise FormatError(path, no, f"{q['id']}: needs exactly one '*' option")
        if all(POSITION.match(t) for _, t in options):
            # "[1]".."[4]" sentence-position items keep their natural order
            q["options"] = sorted(t for _, t in options)
            q["answer"] = q["options"].index(correct[0])
        else:
            slot = answer_slot(q["id"], len(options))
            q["options"] = wrong[:slot] + correct + wrong[slot:]
            q["answer"] = slot
        if not q.get("explanationVi"):
            raise FormatError(path, no, f"{q['id']}: missing '=' explanation")
        g["questions"].append(q)
        q, options = None, []

    def close_group(no: int):
        nonlocal g, passage
        close_question(no)
        passage = None
        if g is not None:
            for p in g["passages"]:
                p["text"] = p["text"].strip("\n")
            groups.append(_clean_group(g))
        g = None

    no = 0
    for no, raw in enumerate(path.read_text(encoding="utf-8").splitlines(), 1):
        line = raw.rstrip()
        if line.startswith("//"):
            continue
        if passage is not None and not DIRECTIVE.match(line):
            passage["text"] += line + "\n"
            continue
        if not line.strip():
            continue
        if line.startswith("@"):
            close_group(no)
            gid, f = _header(path, no, line)
            try:
                g = {
                    "id": gid,
                    "part": int(f["p"]),
                    "topic": f["t"],
                    "difficulty": int(f["d"]),
                    "usage": f.get("u", "PRACTICE"),
                    "source": f.get("src", "HANDMADE"),
                    "imageRef": f.get("img"),
                    "imageDescription": None,
                    "passages": [],
                    "transcript": [],
                    "graphic": None,
                    "audioRef": f.get("audio"),
                    "translationVi": None,
                    "questions": [],
                }
            except KeyError as e:
                raise FormatError(path, no, f"header needs {e}") from None
            continue
        if g is None:
            raise FormatError(path, no, "content before the first '@' header")
        passage = None
        if line.startswith(">"):
            m = re.match(r"^>\s*([A-Za-z0-9]+)(?:\s+(US|UK|AU|CA))?\s*:\s*(.+)$", line)
            if not m:
                raise FormatError(path, no, "transcript line must look like '> W US: text'")
            g["transcript"].append({"speaker": m.group(1), "accent": m.group(2) or "US", "text": m.group(3).strip()})
        elif line.startswith("img:"):
            g["imageDescription"] = line[4:].strip()
        elif line.startswith("tr:"):
            text = line[3:].strip()
            g["translationVi"] = (g["translationVi"] + "\n" + text) if g["translationVi"] else text
        elif line.startswith("#"):
            kind, _, title = line[1:].partition("|")
            passage = {"type": kind.strip(), "title": title.strip() or None, "text": ""}
            g["passages"].append(passage)
        elif line.startswith("g:"):
            g["graphic"] = {"title": line[2:].strip() or None, "columns": [], "rows": []}
        elif line.startswith("g|"):
            if g["graphic"] is None:
                g["graphic"] = {"title": None, "columns": [], "rows": []}
            cells = [c.strip() for c in line[2:].split("|")]
            if not g["graphic"]["columns"]:
                g["graphic"]["columns"] = cells
            else:
                g["graphic"]["rows"].append(cells)
        elif line.startswith("?"):
            close_question(no)
            fields = [s.strip() for s in line[1:].split("|")]
            stem = fields[0] if fields else "_"
            extra = {}
            rest = []
            for f in fields[1:]:
                if f.startswith("d="):
                    extra["difficulty"] = int(f[2:])
                elif f.startswith("r="):
                    # revision: a rewritten question gets a new id so old answers/mistakes don't point at it
                    extra["rev"] = f[2:]
                else:
                    rest.append(f)
            if stem in ("", "_"):
                stem = None
            elif g["part"] == 5:
                stem = re.sub(r"_{3,}|-{3,}", P5_BLANK, stem)
            q = {
                "id": f"{g['id']}_q{len(g['questions']) + 1}" + (f"r{extra['rev']}" if "rev" in extra else ""),
                "stem": stem,
                "options": [],
                "answer": 0,
                "explanationVi": "",
                "skillTag": (rest[0] if len(rest) > 0 and rest[0] else None),
                "trapTag": (rest[1] if len(rest) > 1 and rest[1] else None),
                "difficulty": extra.get("difficulty", g["difficulty"]),
                "keyVocab": [],
            }
        elif line.startswith("*") or line.startswith("-"):
            if q is None:
                raise FormatError(path, no, "option before '?' question line")
            options.append((line.startswith("*"), line[1:].strip()))
        elif line.startswith("="):
            if q is None:
                raise FormatError(path, no, "explanation before '?' question line")
            q["explanationVi"] = (q["explanationVi"] + " " + line[1:].strip()).strip()
        elif line.startswith("~"):
            if q is None:
                raise FormatError(path, no, "key vocab before '?' question line")
            q["keyVocab"] = [w.strip() for w in line[1:].split(",") if w.strip()]
        else:
            raise FormatError(path, no, f"unknown line: {line[:40]}")
    close_group(no)
    return groups


def _clean_group(g: dict) -> dict:
    """Drops empty optional fields so the JSON stays small (the app has defaults)."""
    out = {}
    for k, v in g.items():
        if v is None or v == [] or (k == "usage" and v == "PRACTICE") or (k == "source" and v == "HANDMADE"):
            continue
        out[k] = v
    out["questions"] = [_clean_question(q) for q in g["questions"]]
    for p in out.get("passages", []):
        if p.get("title") is None:
            p.pop("title", None)
    for line in out.get("transcript", []):
        if line.get("accent") == "US":
            line.pop("accent")
    return out


def _clean_question(q: dict) -> dict:
    return {k: v for k, v in q.items() if not (v is None or v == [])}


# ---------------------------------------------------------------------------- vocab (.v)

def slug(text: str) -> str:
    return re.sub(r"[^a-z0-9]+", "_", text.lower()).strip("_")


def parse_vocab(path: Path) -> list[dict]:
    items = []
    topic, level = None, None
    for no, raw in enumerate(path.read_text(encoding="utf-8").splitlines(), 1):
        line = raw.strip()
        if not line or line.startswith("//"):
            continue
        if line.startswith("##"):
            f = dict(p.split("=", 1) for p in line[2:].split() if "=" in p)
            topic, level = f.get("t"), int(f.get("l", "1"))
            continue
        if topic is None:
            raise FormatError(path, no, "word before '## t=<topic> l=<level>'")
        cells = [c.strip() for c in line.split("|")]
        if len(cells) < 4:
            raise FormatError(path, no, "need at least word | pos | ipa | meaning")
        cells += [""] * (10 - len(cells))
        word, pos, ipa, meaning, definition, ex_en, ex_vi, coll, family, syn = cells[:10]
        item = {
            "id": f"voc_{slug(word)}",
            "word": word,
            "ipaUs": ipa or None,
            "pos": pos,
            "meaningVi": meaning,
            "definitionEn": definition or None,
            "exampleEn": ex_en or None,
            "exampleVi": ex_vi or None,
            "collocations": [s.strip() for s in coll.split(";") if s.strip()],
            "wordFamily": [s.strip() for s in family.split(";") if s.strip()],
            "synonyms": [s.strip() for s in syn.split(";") if s.strip()],
            "topic": topic,
            "level": level,
        }
        items.append({k: v for k, v in item.items() if not (v is None or v == [])})
    return items


# ---------------------------------------------------------------------------- grammar (.md)

def parse_grammar(path: Path) -> dict:
    text = path.read_text(encoding="utf-8")
    head, sep, body = text.partition("\n---\n")
    if not sep:
        raise FormatError(path, 1, "grammar file needs a header, a '---' line, then Markdown")
    meta = {}
    for no, line in enumerate(head.splitlines(), 1):
        if line.strip():
            k, _, v = line.partition(":")
            meta[k.strip()] = v.strip()
    try:
        return {
            "id": meta["id"],
            "title": meta["title"],
            "level": int(meta["level"]),
            "order": int(meta["order"]),
            "skillTag": meta["skillTag"],
            "contentMd": body.strip() + "\n",
        }
    except KeyError as e:
        raise FormatError(path, 1, f"grammar header needs {e}") from None


# ---------------------------------------------------------------------------- speaking & writing (.sw)

SW_KEYS = {
    "prompt": "prompt",
    "img": "imageDescription",
    "imgref": "imageRef",
    "info": "infoText",
    "words": "requiredWords",
    "sample": "sampleAnswer",
    "template": "template",
    "phrases": "usefulPhrases",
}


def parse_sw(path: Path) -> list[dict]:
    tasks = []
    t: dict | None = None
    key: str | None = None

    def close():
        if t is None:
            return
        for k in ("requiredWords", "usefulPhrases"):
            if isinstance(t.get(k), str):
                t[k] = [s.strip() for s in t[k].split(";") if s.strip()]
        for k, v in list(t.items()):
            if isinstance(v, str):
                t[k] = v.replace("\\n", "\n").strip()  # a literal \n in a .sw field is a line break
        tasks.append({k: v for k, v in t.items() if not (v is None or v == [] or v == "" or (k == "usage" and v == "PRACTICE"))})

    for no, raw in enumerate(path.read_text(encoding="utf-8").splitlines(), 1):
        line = raw.rstrip()
        if line.startswith("//"):
            continue
        if line.startswith("@"):
            close()
            tid, f = _header(path, no, line)
            skill = {"S": "SPEAKING", "W": "WRITING"}[f["skill"]]
            t = {
                "id": tid,
                "setId": f["set"],
                "skill": skill,
                "taskNo": int(f["no"]),
                "prompt": "",
                "prepSec": int(f["prep"]),
                "responseSec": int(f["resp"]),
                "sampleAnswer": "",
                "difficulty": int(f["d"]),
                "usage": f.get("u", "PRACTICE"),
            }
            key = None
            continue
        m = re.match(r"^([a-z]+):\s?(.*)$", line)
        if m and m.group(1) in SW_KEYS:
            if t is None:
                raise FormatError(path, no, "field before the first '@' header")
            key = SW_KEYS[m.group(1)]
            t[key] = m.group(2)
        elif key is not None and t is not None:
            t[key] = t[key] + "\n" + line
        elif line.strip():
            raise FormatError(path, no, f"unknown line: {line[:40]}")
    close()
    return tasks


def load_json(path: Path) -> list[dict]:
    data = json.loads(path.read_text(encoding="utf-8"))
    if not isinstance(data, list):
        raise FormatError(path, 1, "JSON source must be an array")
    return data
