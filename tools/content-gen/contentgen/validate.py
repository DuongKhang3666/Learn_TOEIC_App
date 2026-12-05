"""Checks a built content bundle (spec 8.3 step 3).

Errors block the build; warnings go to the report. The app's ContentValidator (run by
BundledContentTest) stays the final gate; this adds the checks that only matter while authoring:
near-duplicates, answer position balance, "longest option is the answer", letter references in
explanations, vocab hygiene and full-test composition.
"""
from __future__ import annotations

import re
from collections import Counter, defaultdict
from difflib import SequenceMatcher

P5_BLANK = "-------"
FULL_TEST_PARTS = {1: 6, 2: 25, 3: 39, 4: 30, 5: 30, 6: 16, 7: 54}
LETTER_REF = re.compile(r"\(([A-D])\)")


class Report:
    def __init__(self):
        self.errors: list[str] = []
        self.warnings: list[str] = []

    def err(self, where: str, msg: str):
        self.errors.append(f"{where}: {msg}")

    def warn(self, where: str, msg: str):
        self.warnings.append(f"{where}: {msg}")


def _dups(ids):
    return [k for k, n in Counter(ids).items() if n > 1]


def _norm(text: str) -> str:
    return re.sub(r"[^a-z0-9 ]+", "", text.lower()).strip()


def validate(bundle: dict, generated_ids: set[str]) -> Report:
    """`generated_ids`: questions whose option order was set by the build (no letter references allowed)."""
    r = Report()
    groups = bundle["groups"]

    for d in _dups([g["id"] for g in groups]):
        r.err(d, "duplicate group id")
    for d in _dups([q["id"] for g in groups for q in g["questions"]]):
        r.err(d, "duplicate question id")

    for g in groups:
        _group(g, r, generated_ids)

    _near_duplicates(groups, r)
    _balance(groups, r)
    _vocab(bundle["vocab"], r)
    _grammar(bundle, r)
    _sw(bundle["swTasks"], r)
    _tests(bundle, r)
    _roadmap(bundle, r)
    return r


def _group(g: dict, r: Report, generated_ids: set[str]):
    gid, part = g["id"], g.get("part")
    qs = g.get("questions", [])
    if part not in range(1, 8):
        r.err(gid, f"part must be 1..7, got {part}")
        return
    if g.get("difficulty") not in range(1, 6):
        r.err(gid, "difficulty must be 1..5")
    if not g.get("topic"):
        r.err(gid, "missing topic")
    if g.get("usage", "PRACTICE") not in ("PRACTICE", "PLACEMENT", "TEST"):
        r.err(gid, f"bad usage {g.get('usage')}")
    listening = part <= 4
    passages, transcript = g.get("passages", []), g.get("transcript", [])
    if listening and passages:
        r.err(gid, "listening group cannot have passages")
    if not listening and transcript:
        r.err(gid, "reading group cannot have a transcript")
    for i, line in enumerate(transcript, 1):
        if not line.get("text", "").strip() or not line.get("speaker"):
            r.err(gid, f"transcript line {i} incomplete")
    graphic = g.get("graphic")
    if graphic:
        for i, row in enumerate(graphic["rows"], 1):
            if len(row) != len(graphic["columns"]):
                r.err(gid, f"graphic row {i} has {len(row)} cells, needs {len(graphic['columns'])}")

    n = len(qs)
    expect = {1: 1, 2: 1, 3: 3, 4: 3, 5: 1, 6: 4}.get(part)
    if expect and n != expect:
        r.err(gid, f"Part {part} needs {expect} question(s), has {n}")
    if part == 1 and not (g.get("imageRef") or g.get("imageDescription")):
        r.err(gid, "Part 1 needs imageRef or imageDescription (img:)")
    if part == 2 and len(transcript) != 1:
        r.err(gid, "Part 2 needs exactly one spoken question line")
    if part == 3 and len({l["speaker"] for l in transcript}) < 2:
        r.err(gid, "Part 3 needs at least 2 speakers")
    if part == 3 and len(transcript) < 4:
        r.warn(gid, "Part 3 conversation is very short (< 4 turns)")
    if part == 4 and not transcript:
        r.err(gid, "Part 4 needs a transcript")
    if part == 6:
        if len(passages) != 1:
            r.err(gid, "Part 6 needs exactly 1 passage")
        else:
            for k in range(1, 5):
                if f"[[{k}]]" not in passages[0]["text"]:
                    r.err(gid, f"Part 6 missing blank [[{k}]]")
    if part == 7:
        if len(passages) == 1 and n not in range(2, 5):
            r.err(gid, f"Part 7 single passage needs 2-4 questions, has {n}")
        elif len(passages) in (2, 3) and n != 5:
            r.err(gid, f"Part 7 multiple passages need 5 questions, has {n}")
        elif len(passages) == 0 or len(passages) > 3:
            r.err(gid, "Part 7 needs 1-3 passages")

    for q in qs:
        qid = q["id"]
        opts = q.get("options", [])
        need = 3 if part == 2 else 4
        if len(opts) != need:
            r.err(qid, f"needs {need} options, has {len(opts)}")
        if len({o.strip().lower() for o in opts}) != len(opts):
            r.err(qid, "duplicate options")
        if any(not o.strip() for o in opts):
            r.err(qid, "empty option")
        if q.get("answer") not in range(len(opts)):
            r.err(qid, "answer out of range")
        if not q.get("explanationVi", "").strip():
            r.err(qid, "missing explanation")
        if q.get("difficulty") not in range(1, 6):
            r.err(qid, "difficulty must be 1..5")
        stem = q.get("stem")
        if part in (1, 2, 6) and stem is not None:
            r.err(qid, f"Part {part} has no stem")
        if part == 5 and (stem is None or P5_BLANK not in stem):
            r.err(qid, f"Part 5 stem needs the blank '{P5_BLANK}' (write ___)")
        if part in (3, 4, 7) and not stem:
            r.err(qid, f"Part {part} needs a stem")
        if not q.get("skillTag"):
            r.warn(qid, "no skillTag")
        if qid in generated_ids and LETTER_REF.search(q.get("explanationVi", "")):
            r.err(qid, "explanation refers to (A)-(D) but the build sets option order: quote the option text instead")


def _near_duplicates(groups: list[dict], r: Report):
    """Same Part 5 sentence, Part 2 question or opening line written twice (fuzzy)."""
    by_part = defaultdict(list)
    for g in groups:
        if g["part"] == 5:
            key = g["questions"][0].get("stem", "")
        elif g.get("transcript"):
            key = g["transcript"][0]["text"]
        elif g.get("passages"):
            key = g["passages"][0]["text"][:200]
        else:
            key = g.get("imageDescription", "")
        key = _norm(key)
        if key:
            by_part[g["part"]].append((g["id"], key))
    for part, items in by_part.items():
        seen: dict[str, str] = {}
        for gid, key in items:
            if key in seen:
                r.warn(gid, f"same text as {seen[key]}")
                continue
            seen[key] = gid
        if len(items) <= 600:
            for i in range(len(items)):
                for j in range(i + 1, len(items)):
                    a, b = items[i][1], items[j][1]
                    if a == b or abs(len(a) - len(b)) > 0.2 * max(len(a), len(b)):
                        continue
                    sm = SequenceMatcher(None, a, b)
                    if sm.real_quick_ratio() > 0.92 and sm.quick_ratio() > 0.92 and sm.ratio() > 0.92:
                        r.warn(items[j][0], f"almost the same as {items[i][0]}")


def _balance(groups: list[dict], r: Report):
    by_part = defaultdict(list)
    for g in groups:
        for q in g["questions"]:
            by_part[g["part"]].append(q)
    for part, qs in sorted(by_part.items()):
        n_opt = 3 if part == 2 else 4
        if len(qs) >= 40:
            counts = Counter(q["answer"] for q in qs)
            for k in range(n_opt):
                share = counts.get(k, 0) / len(qs)
                if abs(share - 1 / n_opt) > 0.05:
                    r.warn(f"Part {part}", f"answer {'ABCD'[k]} is {share:.0%} of {len(qs)} (target {1 / n_opt:.0%} ±5%)")
        if len(qs) >= 20 and part != 5:
            longest = sum(
                1 for q in qs
                if len(q["options"][q["answer"]]) > max(len(o) for i, o in enumerate(q["options"]) if i != q["answer"])
            )
            if longest / len(qs) > 0.45:
                r.warn(f"Part {part}", f"the correct option is the longest in {longest}/{len(qs)} questions")


def _vocab(vocab: list[dict], r: Report):
    for d in _dups([v["id"] for v in vocab]):
        r.err(d, "duplicate vocab id")
    seen = {}
    for v in vocab:
        key = (v["word"].lower(), v["pos"])
        if key in seen:
            r.warn(v["id"], f"'{v['word']}' ({v['pos']}) already defined as {seen[key]}")
        seen[key] = v["id"]
        for f in ("word", "pos", "meaningVi", "topic"):
            if not v.get(f):
                r.err(v["id"], f"missing {f}")
        if v.get("level") not in range(0, 6):
            r.err(v["id"], "level must be 0..5")
        ipa = v.get("ipaUs")
        if ipa and not (ipa.startswith("/") and ipa.endswith("/")):
            r.warn(v["id"], f"IPA should be written /like this/: {ipa}")
        ex = v.get("exampleEn")
        if not ex:
            r.warn(v["id"], "no example sentence")
        else:
            head = v["word"].lower().split()[0][:4]
            if len(head) == 4 and head.endswith("e"):  # wipe → wiping, face → facing
                head = head[:3]
            if head not in ex.lower():
                r.warn(v["id"], f"example does not seem to use '{v['word']}'")


def _grammar(bundle: dict, r: Report):
    tags = Counter(q.get("skillTag") for g in bundle["groups"] for q in g["questions"])
    for d in _dups([t["id"] for t in bundle["grammar"]]):
        r.err(d, "duplicate grammar id")
    for t in bundle["grammar"]:
        n = tags.get(t["skillTag"], 0)
        if n == 0:
            r.warn(t["id"], f"no question tagged {t['skillTag']}")
        elif n < 10:
            r.warn(t["id"], f"only {n} questions tagged {t['skillTag']} (MVP: 10)")


def _sw(tasks: list[dict], r: Report):
    for d in _dups([t["id"] for t in tasks]):
        r.err(d, "duplicate sw task id")
    for t in tasks:
        tid, skill, no = t["id"], t["skill"], t["taskNo"]
        if no not in range(1, (12 if skill == "SPEAKING" else 9)):
            r.err(tid, "taskNo out of range")
        for f in ("prompt", "sampleAnswer"):
            if not t.get(f):
                r.err(tid, f"missing {f}")
        pic = (skill == "SPEAKING" and no in (3, 4)) or (skill == "WRITING" and no <= 5)
        if pic and not (t.get("imageRef") or t.get("imageDescription")):
            r.err(tid, "needs img:")
        info = (skill == "SPEAKING" and no in (8, 9, 10)) or (skill == "WRITING" and no in (6, 7))
        if info and not t.get("infoText"):
            r.err(tid, "needs info:")
        if skill == "WRITING" and no <= 5 and len(t.get("requiredWords", [])) != 2:
            r.err(tid, "Writing Q1-5 needs exactly 2 words:")
    sets = defaultdict(set)
    for t in tasks:
        sets[(t["setId"], t["skill"])].add(t["taskNo"])
    for (sid, skill), nos in sets.items():
        need = 11 if skill == "SPEAKING" else 8
        if len(nos) != need:
            r.warn(sid, f"{skill} set has {len(nos)}/{need} tasks")


def _tests(bundle: dict, r: Report):
    groups = {g["id"]: g for g in bundle["groups"]}
    tasks = {t["id"]: t for t in bundle["swTasks"]}
    used_test_groups = set()
    for t in bundle["tests"]:
        tid = t["id"]
        for d in _dups(t["items"]):
            r.err(tid, f"item {d} repeated")
        sw = t["type"] in ("SPEAKING", "WRITING")
        for item in t["items"]:
            if sw:
                if item not in tasks:
                    r.err(tid, f"unknown sw task {item}")
            elif item not in groups:
                r.err(tid, f"unknown group {item}")
            else:
                used_test_groups.add(item)
        if sw:
            continue
        parts = [groups[i]["part"] for i in t["items"] if i in groups]
        if parts != sorted(parts):
            r.warn(tid, "parts are not in order")
        if t["type"] == "FULL":
            counts = Counter()
            for i in t["items"]:
                if i in groups:
                    counts[groups[i]["part"]] += len(groups[i]["questions"])
                    if groups[i].get("usage", "PRACTICE") != "TEST":
                        r.err(tid, f"full test uses non-TEST group {i}")
            for part, need in FULL_TEST_PARTS.items():
                if counts[part] != need:
                    r.warn(tid, f"Part {part}: {counts[part]} questions (real test: {need})")
        if t["type"] == "LISTENING" and any(p > 4 for p in parts):
            r.err(tid, "listening test uses a Reading group")
        if t["type"] == "READING" and any(p < 5 for p in parts):
            r.err(tid, "reading test uses a Listening group")
        for i in t["items"]:
            usage = groups[i].get("usage", "PRACTICE") if i in groups else None
            if t["type"] == "PLACEMENT" and usage != "PLACEMENT":
                r.err(tid, f"placement test uses non-PLACEMENT group {i}")
            if t["type"] != "PLACEMENT" and usage == "PLACEMENT":
                r.err(tid, f"PLACEMENT group {i} used outside the placement test")
            if t["type"] in ("MINI", "LISTENING", "READING") and usage == "PRACTICE":
                r.warn(tid, f"{i} is a PRACTICE group (already seen in practice)")
        if t["type"] in ("MINI", "LISTENING", "READING"):
            n = sum(len(groups[i]["questions"]) for i in t["items"] if i in groups)
            if n != 100:
                r.warn(tid, f"{n} questions (expected 100)")
    for g in bundle["groups"]:
        if g.get("usage") in ("TEST", "PLACEMENT") and g["id"] not in used_test_groups:
            r.warn(g["id"], f"{g['usage']} group not used by any test")


def _roadmap(bundle: dict, r: Report):
    grammar = {t["id"] for t in bundle["grammar"]}
    tests = {t["id"] for t in bundle["tests"]}
    for d in _dups([u["id"] for u in bundle["roadmap"]]):
        r.err(d, "duplicate unit id")
    for u in bundle["roadmap"]:
        for gid in u.get("grammarTopicIds", []):
            if gid not in grammar:
                r.err(u["id"], f"unknown grammar topic {gid}")
        if u.get("unitTestId") and u["unitTestId"] not in tests:
            r.err(u["id"], f"unknown test {u['unitTestId']}")
