"""Builds app/src/main/assets/content from tools/content-gen/src (spec 8.3 step 5).

    python build.py            parse + validate + write assets (bumps manifest version if anything changed)
    python build.py --check    parse + validate only
    python build.py --emit-schema

No AI and no network: the content in src/ is written by hand (spec 9).
"""
from __future__ import annotations

import argparse
import json
import sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent
sys.path.insert(0, str(ROOT))

from contentgen import extras, formats, schema  # noqa: E402
from contentgen.validate import validate  # noqa: E402

SRC = ROOT / "src"
ASSETS = ROOT.parent.parent / "app" / "src" / "main" / "assets" / "content"
OUT = ROOT / "out"

MVP = {  # spec 8.2, practice bank
    "Part 1 (nhóm)": (lambda c: c["groups"][1], 30),
    "Part 2 (câu)": (lambda c: c["questions"][2], 150),
    "Part 3 (hội thoại)": (lambda c: c["groups"][3], 40),
    "Part 4 (bài nói)": (lambda c: c["groups"][4], 30),
    "Part 5 (câu)": (lambda c: c["questions"][5], 300),
    "Part 6 (đoạn)": (lambda c: c["groups"][6], 30),
    "Part 7 đoạn đơn": (lambda c: c["p7_single"], 60),
    "Part 7 đoạn kép/ba": (lambda c: c["p7_multi"], 15),
    "Full test": (lambda c: c["full_tests"], 2),
    "Từ vựng": (lambda c: c["vocab"], 600),
    "Ngữ pháp (chủ đề)": (lambda c: c["grammar"], 30),
    "Bộ Speaking": (lambda c: c["sp_sets"], 5),
    "Bộ Writing": (lambda c: c["wr_sets"], 5),
    "Nhóm từ dễ nhầm": (lambda c: c["confusables"], 60),
    "Câu tìm chỗ sai": (lambda c: c["errors"], 150),
}


def collect() -> tuple[dict, set[str]]:
    bundle = {"groups": [], "vocab": [], "grammar": [], "swTasks": [], "tests": [], "roadmap": []}
    generated: set[str] = set()
    for path in sorted((SRC / "questions").rglob("*")):
        if path.suffix == ".q":
            groups = formats.parse_questions(path)
            generated |= {q["id"] for g in groups for q in g["questions"]}
            bundle["groups"] += groups
        elif path.suffix == ".json":
            bundle["groups"] += formats.load_json(path)
    for path in sorted((SRC / "vocab").rglob("*")):
        if path.suffix == ".v":
            bundle["vocab"] += formats.parse_vocab(path)
        elif path.suffix == ".json":
            bundle["vocab"] += formats.load_json(path)
    for path in sorted((SRC / "grammar").rglob("*")):
        if path.suffix == ".md":
            bundle["grammar"].append(formats.parse_grammar(path))
        elif path.suffix == ".json":
            bundle["grammar"] += formats.load_json(path)
    for path in sorted((SRC / "sw").rglob("*")):
        if path.suffix == ".sw":
            bundle["swTasks"] += formats.parse_sw(path)
        elif path.suffix == ".json":
            bundle["swTasks"] += formats.load_json(path)
    for path in sorted((SRC / "tests").rglob("*.json")):
        bundle["tests"] += formats.load_json(path)
    for path in sorted((SRC / "roadmap").rglob("*.json")):
        bundle["roadmap"] += formats.load_json(path)
    bundle["confusables"] = extras.parse_confusables(SRC / "extras" / "confusables.txt")
    bundle["errors"] = extras.parse_errors(SRC / "extras" / "errors.txt")
    bundle["guide"] = formats.load_json(SRC / "extras" / "guide.json")
    _resolve_tests(bundle)
    return bundle, generated


def _resolve_tests(bundle: dict):
    """A test may list `itemsPrefix` instead of items: every group with that id prefix, in Part order,
    optionally limited to `parts` (e.g. [1, 2, 3, 4] for a Listening test)."""
    groups = bundle["groups"]
    for t in bundle["tests"]:
        prefix = t.pop("itemsPrefix", None)
        parts = set(t.pop("parts", range(1, 8)))
        if prefix:
            chosen = sorted((g for g in groups if g["id"].startswith(prefix) and g["part"] in parts), key=lambda g: (g["part"], g["id"]))
            t["items"] = [g["id"] for g in chosen]


def schema_errors(bundle: dict) -> list[str]:
    errs = []
    for kind, key in (("question_group", "groups"), ("vocab", "vocab"), ("grammar_topic", "grammar"), ("sw_task", "swTasks"), ("test", "tests"), ("roadmap_unit", "roadmap")):
        for item in bundle[key]:
            errs += schema.check(kind, item, item.get("id", "?"))
    return errs


def extra_errors(bundle: dict) -> list[str]:
    errs = []
    grammar = {t["id"] for t in bundle["grammar"]}
    for g in bundle["confusables"]:
        if len(g["notes"]) != len(g["words"]):
            errs.append(f"{g['id']}: every word needs one = usage line")
        if any(not n["examples"] for n in g["notes"]):
            errs.append(f"{g['id']}: every word needs an example")
        if len(g["fills"]) < 3:
            errs.append(f"{g['id']}: needs at least 3 fill-ins")
        if g["grammarId"] and g["grammarId"] not in grammar:
            errs.append(f"{g['id']}: unknown grammar {g['grammarId']}")
    if len({g["id"] for g in bundle["confusables"]}) != len(bundle["confusables"]):
        errs.append("confusables: duplicate id")
    for e in bundle["errors"]:
        if e["grammarId"] not in grammar:
            errs.append(f"{e['id']}: unknown grammar {e['grammarId']}")
        if " ".join(e["tokens"]) == e["correct"]:
            errs.append(f"{e['id']}: the wrong sentence equals the correct one")
    for sec in bundle["guide"]:
        for b in sec["blocks"]:
            for go in b.get("go", []):
                if go[2] not in GUIDE_TARGETS:
                    errs.append(f"guide {sec['id']}: unknown target {go[2]}")
    return errs


GUIDE_TARGETS = {"roadmap", "tests", "vocab", "settings", "vocab_quiz", "confusables", "errors", "builder", "roleplay", "stats", "mistakes"}


def counts(bundle: dict) -> dict:
    practice = [g for g in bundle["groups"] if g.get("usage", "PRACTICE") == "PRACTICE"]
    groups = Counter(g["part"] for g in practice)
    questions = Counter()
    for g in practice:
        questions[g["part"]] += len(g["questions"])
    sw = {(t["setId"], t["skill"]) for t in bundle["swTasks"]}
    return {
        "groups": groups,
        "questions": questions,
        "p7_single": sum(1 for g in practice if g["part"] == 7 and len(g.get("passages", [])) == 1),
        "p7_multi": sum(1 for g in practice if g["part"] == 7 and len(g.get("passages", [])) > 1),
        "full_tests": sum(1 for t in bundle["tests"] if t["type"] == "FULL"),
        "vocab": len(bundle["vocab"]),
        "grammar": len(bundle["grammar"]),
        "sp_sets": sum(1 for s in sw if s[1] == "SPEAKING"),
        "wr_sets": sum(1 for s in sw if s[1] == "WRITING"),
        "all_questions": sum(len(g["questions"]) for g in bundle["groups"]),
        "confusables": len(bundle["confusables"]),
        "errors": len(bundle["errors"]),
    }


def dump(items: list[dict]) -> str:
    """One item per line: small files, readable diffs."""
    if not items:
        return "[]\n"
    return "[\n" + ",\n".join(json.dumps(i, ensure_ascii=False, separators=(",", ":")) for i in items) + "\n]\n"


def outputs(bundle: dict) -> dict[str, str]:
    files = {}
    for part in range(1, 8):
        files[f"q_part{part}.json"] = dump([g for g in bundle["groups"] if g["part"] == part])
    files["vocab.json"] = dump(bundle["vocab"])
    files["grammar.json"] = dump(sorted(bundle["grammar"], key=lambda t: (t["level"], t["order"])))
    files["sw.json"] = dump(bundle["swTasks"])
    files["tests.json"] = dump(bundle["tests"])
    files["roadmap.json"] = dump(bundle["roadmap"])
    # Extra practice, read straight from assets by the app (not in the manifest, never in the database).
    files["confusables.json"] = dump(bundle["confusables"])
    files["errors.json"] = dump(bundle["errors"])
    files["guide.json"] = dump(bundle["guide"])
    return files


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--check", action="store_true", help="validate only, do not write assets")
    ap.add_argument("--emit-schema", action="store_true")
    ap.add_argument("--warnings", action="store_true", help="print every warning")
    args = ap.parse_args()

    if args.emit_schema:
        schema.emit(ROOT / "schema")
        print("schema written to", ROOT / "schema")
        return 0

    try:
        bundle, generated = collect()
    except formats.FormatError as e:
        print("FORMAT ERROR", e)
        return 1

    errors = schema_errors(bundle)
    errors += extra_errors(bundle)
    report = validate(bundle, generated)
    errors += report.errors
    c = counts(bundle)

    lines = ["# Content report", "", "| Loại | Hiện có | MVP |", "|---|---|---|"]
    for name, (fn, target) in MVP.items():
        have = fn(c)
        lines.append(f"| {name} | {have} | {target}{' ✅' if have >= target else ''} |")
    lines += ["", f"Tổng số câu hỏi (cả đề thi): {c['all_questions']}", "", f"## Lỗi ({len(errors)})", *errors, "", f"## Cảnh báo ({len(report.warnings)})", *report.warnings]
    OUT.mkdir(exist_ok=True)
    (OUT / "report.md").write_text("\n".join(lines) + "\n", encoding="utf-8")

    print("\n".join(lines[:len(MVP) + 6]))
    print(f"errors: {len(errors)}  warnings: {len(report.warnings)}  (full list: out/report.md)")
    for e in errors[:40]:
        print("  ERROR", e)
    if args.warnings:
        for w in report.warnings:
            print("  warn ", w)
    if errors:
        return 1
    if args.check:
        return 0

    files = outputs(bundle)
    manifest_path = ASSETS / "manifest.json"
    old_version = json.loads(manifest_path.read_text(encoding="utf-8"))["version"] if manifest_path.exists() else 0
    changed = any(not (ASSETS / name).exists() or (ASSETS / name).read_text(encoding="utf-8") != text for name, text in files.items())
    stale = [p for p in ASSETS.glob("*.json") if p.name not in files and p.name != "manifest.json"]
    version = old_version + 1 if (changed or stale) else old_version
    manifest = {
        "version": version,
        "questionFiles": [f"q_part{p}.json" for p in range(1, 8)],
        "vocabFiles": ["vocab.json"],
        "grammarFiles": ["grammar.json"],
        "swTaskFiles": ["sw.json"],
        "testFiles": ["tests.json"],
        "roadmapFiles": ["roadmap.json"],
    }
    ASSETS.mkdir(parents=True, exist_ok=True)
    for name, text in files.items():
        (ASSETS / name).write_text(text, encoding="utf-8", newline="\n")
    for p in stale:
        p.unlink()
    manifest_path.write_text(json.dumps(manifest, indent=2) + "\n", encoding="utf-8", newline="\n")
    print(f"assets written, manifest version {old_version} -> {version}" if version != old_version else "assets unchanged")
    return 0


if __name__ == "__main__":
    sys.exit(main())
