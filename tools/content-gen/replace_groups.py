"""Swap rewritten groups into a .q source file.

    python replace_groups.py <rewrites.q> <target.q>...

Every group in <rewrites.q> must be named after the group it replaces plus a revision suffix
("@f3_p3_08r", "@f3_p3_08r2"): the block of "@f3_p3_08" (or of an earlier revision) is cut out
and the new block goes in its place, so the test order is kept. A new id keeps old answers and
mistakes from pointing at text the learner never saw (they are dropped from reviews instead).
"""
import re
import sys
from pathlib import Path

HEADER = re.compile(r"^@(\S+)")


def blocks(lines: list[str]) -> list[tuple[str | None, list[str]]]:
    """Splits into (group id or None for leading text/comments, lines)."""
    out: list[tuple[str | None, list[str]]] = [(None, [])]
    for line in lines:
        m = HEADER.match(line)
        if m:
            out.append((m.group(1), [line]))
        elif line.startswith("// ") and out[-1][0] is not None and not out[-1][1][-1].strip():
            # a section comment after a blank line starts a new non-group block
            out.append((None, [line]))
        else:
            out[-1][1].append(line)
    return out


def base_id(gid: str) -> str:
    return re.sub(r"r\d*$", "", gid)


def main(rewrites: Path, targets: list[Path]) -> None:
    new = {base_id(gid): (gid, ls) for gid, ls in blocks(rewrites.read_text(encoding="utf-8").splitlines()) if gid}
    done: set[str] = set()
    for target in targets:
        done |= replace_in(target, new)
    missing = set(new) - done
    if missing:
        sys.exit(f"not found: {sorted(missing)}")
    # Tests that list their groups (mini tests) follow the new ids.
    tests = Path(__file__).parent / "src/tests/tests.json"
    text = tests.read_text(encoding="utf-8")
    for key, (nid, _) in new.items():
        text = re.sub(r'"' + re.escape(key) + r'(r\d*)?"', '"' + nid + '"', text)
    tests.write_text(text, encoding="utf-8", newline="\n")


def replace_in(target: Path, new: dict) -> set[str]:
    tb = blocks(target.read_text(encoding="utf-8").splitlines())
    seen = set()
    out: list[str] = []
    for gid, ls in tb:
        key = base_id(gid) if gid else None
        if key in new:
            nid, nls = new[key]
            body = [l for l in nls]
            while body and not body[-1].strip():
                body.pop()
            out.extend(body + [""])
            seen.add(key)
        else:
            out.extend(ls)
    if seen:
        target.write_text("\n".join(out).rstrip("\n") + "\n", encoding="utf-8", newline="\n")
        print(f"{target.name}: replaced {len(seen)} groups")
    return seen


if __name__ == "__main__":
    main(Path(sys.argv[1]), [Path(a) for a in sys.argv[2:]])
