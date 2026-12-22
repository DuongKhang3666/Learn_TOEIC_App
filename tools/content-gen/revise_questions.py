"""Rewrite single questions (and, if needed, passage text) inside existing groups.

    python revise_questions.py <spec> <target.q>...

Spec blocks:
    @<group id> q=<n | detail> [word=<w> p=<passage index>]
    %sub <old text> >>> <new text>        (optional, edits the group's passage text; must match once)
    ? <stem> | <skill> | <trap>          (new question; "{VOC}" in the stem is expanded for word=)
    * / - / = lines

The question keeps its place but gets "r=<k>" so its id changes (old answers and mistakes about
the replaced question no longer point at different text). q=detail picks the last
reading.detail question. "{VOC}" becomes 'In the first e-mail, the word "x" in paragraph 2 is
closest in meaning to' (or 'The word "x" in paragraph 2 is closest in meaning to' for one
passage), with the paragraph counted from the passage text.
"""
import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from replace_groups import blocks  # noqa: E402

NAMES = {"email": "e-mail", "web_page": "Web page", "text_message": "text message chain",
         "online_chat": "online chat discussion", "job_posting": "job posting"}
ORD = ["first", "second", "third"]


def passages(lines):
    out, cur = [], None
    for l in lines:
        if l.startswith("# "):
            cur = {"type": l[2:].split("|")[0].strip(), "lines": []}
            out.append(cur)
        elif l.startswith(("?", "~")):
            break
        elif cur is not None:
            cur["lines"].append(l)
    return out


def voc_stem(lines, word, pi, par=None):
    ps = passages(lines)
    p = ps[pi]
    if par is None:
        paras = [x for x in "\n".join(p["lines"]).split("\n\n") if x.strip()]
        body = [x for x in paras if len(x) > 60 or x.rstrip().endswith((".", "!", "?"))]
        par = next(i for i, x in enumerate(body, 1) if re.search(r"\b" + re.escape(word) + r"\b", x))
    core = f'the word "{word}" in paragraph {par} is closest in meaning to'
    if len(ps) == 1:
        return core[0].upper() + core[1:]
    t = p["type"]
    same = [i for i, x in enumerate(ps) if x["type"] == t]
    name = NAMES.get(t, t.replace("_", " "))
    which = f"{ORD[same.index(pi)]} {name}" if len(same) > 1 else name
    return f"In the {which}, {core}"


def q_spans(lines):
    starts = [i for i, l in enumerate(lines) if l.startswith("?")]
    spans = []
    for k, s in enumerate(starts):
        e = starts[k + 1] if k + 1 < len(starts) else len(lines)
        for j in range(s + 1, e):
            if lines[j].startswith("~") or not lines[j].strip():
                e = j
                break
        spans.append((s, e))
    return spans


def apply(spec_blocks, target):
    tb = blocks(target.read_text(encoding="utf-8").splitlines())
    done = []
    for bi, (gid, lines) in enumerate(tb):
        for head, body in spec_blocks.get(gid, []):
            args = dict(a.split("=", 1) for a in head.split()[1:])
            for l in [l for l in body if l.startswith("%sub ")]:
                old, new = l[5:].split(" >>> ")
                text = "\n".join(lines)
                if text.count(old) != 1:
                    sys.exit(f"{gid}: %sub text found {text.count(old)} times: {old!r}")
                lines = text.replace(old, new).split("\n")
            new_q = [l for l in body if not l.startswith("%sub ")]
            while new_q and not new_q[-1].strip():
                new_q.pop()
            spans = q_spans(lines)
            if args["q"] == "detail":
                idx = max(k for k, (s, _) in enumerate(spans) if "| reading.detail" in lines[s])
            else:
                idx = int(args["q"]) - 1
            s, e = spans[idx]
            old_line = lines[s]
            m = re.search(r"\|\s*r=(\d+)", old_line)
            rev = int(m.group(1)) + 1 if m else 1
            if "word" in args:
                stem = voc_stem(lines, args["word"], int(args.get("p", 0)), args.get("par"))
                new_q[0] = new_q[0].replace("{VOC}", stem)
            new_q[0] = new_q[0] + f" | r={rev}"
            lines = lines[:s] + new_q + lines[e:]
            done.append(gid)
            print(f"{gid} q{idx + 1}: {old_line[:70]}\n    -> {new_q[0][:110]}")
        tb[bi] = (gid, lines)
    if done:
        out = [l for _, ls in tb for l in ls]
        target.write_text("\n".join(out).rstrip("\n") + "\n", encoding="utf-8", newline="\n")
    return done


def main():
    spec = {}
    gid = None
    for l in Path(sys.argv[1]).read_text(encoding="utf-8").splitlines():
        if l.startswith("@"):
            gid = l[1:].split()[0]
            spec.setdefault(gid, []).append((l, []))
        elif gid and not l.startswith("//"):
            spec[gid][-1][1].append(l)
    done = []
    for t in sys.argv[2:]:
        done += apply(spec, Path(t))
    missing = set(spec) - set(done)
    if missing:
        sys.exit(f"not found: {sorted(missing)}")


if __name__ == "__main__":
    main()
