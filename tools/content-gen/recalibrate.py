"""Suggest new difficulty values (d=1..5) from the app's per-question statistics (weakness #3).

In the app: Cài đặt → Thống kê từng câu → Xuất CSV. Then:
    python tools/content-gen/recalibrate.py toeic-question-stats-YYYY-MM-DD.csv          # report only
    python tools/content-gen/recalibrate.py stats.csv --apply                             # rewrite d= in src/

Rules: a group is recalibrated only when every question has at least --min answers. Its accuracy
on FIRST tries (not inflated by repeats) maps to a difficulty: >=85% -> 1, >=70% -> 2, >=55% -> 3,
>=40% -> 4, else 5, moving at most one step per run. Changes are written only with --apply; the report also lists
questions where a wrong option was picked more often than the key (possible ambiguity).
With one learner the numbers are noisy: treat them as hints, re-read the item before changing it.
"""
from __future__ import annotations

import argparse
import csv
import re
import sys
from collections import defaultdict
from pathlib import Path

HERE = Path(__file__).resolve().parent
BANDS = [(0.85, 1), (0.70, 2), (0.55, 3), (0.40, 4), (0.0, 5)]


def level(accuracy: float) -> int:
    return next(d for floor, d in BANDS if accuracy >= floor)


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("csv", type=Path)
    ap.add_argument("--min", type=int, default=1, help="answers per question needed (default 1: first tries)")
    ap.add_argument("--apply", action="store_true", help="rewrite d= in src/questions/**/*.q")
    args = ap.parse_args()

    rows = list(csv.DictReader(args.csv.open(encoding="utf-8")))
    groups: dict[str, list[dict]] = defaultdict(list)
    for r in rows:
        groups[r["group_id"]].append(r)

    changes: dict[str, tuple[int, int, float, int]] = {}
    for gid, qs in sorted(groups.items()):
        if any(int(q["answered"]) < args.min for q in qs):
            continue
        acc = sum(int(q["first_correct"]) for q in qs) / len(qs)
        old = int(qs[0]["difficulty"])
        target = level(acc)
        # One step per run: a single learner's numbers are noisy.
        new = old + (target > old) - (target < old)
        if new != old:
            changes[gid] = (old, new, acc, len(qs))

    print(f"{len(rows)} questions in {len(groups)} groups; {len(changes)} groups would change")
    for gid, (old, new, acc, n) in changes.items():
        print(f"  {gid:24} d={old} -> d={new}   first-try accuracy {acc:.0%} over {n} question(s)")

    suspicious = []
    for r in rows:
        picks = [int(r[f"pick_{c}"]) for c in "abcd"]
        key = "ABCD".index(r["answer"])
        worst = max(range(4), key=lambda i: picks[i] if i != key else -1)
        if picks[worst] > picks[key] and picks[worst] >= 2:
            suspicious.append((r["question_id"], "ABCD"[worst], picks[worst], r["answer"], picks[key]))
    if suspicious:
        print("\nOptions chosen more often than the key (check for ambiguity or a strong trap):")
        for qid, wrong, wn, key, kn in suspicious:
            print(f"  {qid:28} {wrong} x{wn}  vs key {key} x{kn}")

    if args.apply and changes:
        header = re.compile(r"^@(\S+)(.*?)\bd=(\d)")
        touched = 0
        for path in (HERE / "src" / "questions").rglob("*.q"):
            text = path.read_text(encoding="utf-8").splitlines(keepends=True)
            dirty = False
            for i, line in enumerate(text):
                m = header.match(line)
                if m and m.group(1) in changes:
                    new = changes[m.group(1)][1]
                    text[i] = line[: m.start(3)] + str(new) + line[m.end(3):]
                    dirty = True
                    touched += 1
            if dirty:
                path.write_text("".join(text), encoding="utf-8")
        print(f"\nupdated d= on {touched} group header(s); run build.py --check, then build.py")
    return 0


if __name__ == "__main__":
    sys.exit(main())
