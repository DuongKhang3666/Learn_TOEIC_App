"""Parsers for the extra practice files in src/extras (confusable words, find-the-error sentences).

They are written as their own JSON files (confusables.json, errors.json) next to the main content
and read directly by the app; they never go into the database.
"""
from __future__ import annotations

import re
from pathlib import Path

from .formats import FormatError

BLANK = "___"


def _lines(path: Path):
    for no, raw in enumerate(path.read_text(encoding="utf-8").splitlines(), 1):
        line = raw.strip()
        if line and not line.startswith("//"):
            yield no, line


def _cells(path: Path, no: int, line: str, n: int) -> list[str]:
    cells = [c.strip() for c in line.split("|")]
    if len(cells) != n or not all(cells):
        raise FormatError(path, no, f"expected {n} non-empty cells separated by |")
    return cells


def parse_confusables(path: Path) -> list[dict]:
    groups: list[dict] = []
    g: dict | None = None
    for no, line in _lines(path):
        tag, body = line[0], line[1:].strip()
        if tag == "#":
            gid, level, words, summary = _cells(path, no, body, 4)
            g = {"id": gid, "level": int(level), "words": [w.strip() for w in words.split("/")], "summary": summary,
                 "notes": [], "fills": [], "grammarId": None}
            groups.append(g)
            continue
        if g is None:
            raise FormatError(path, no, "line before the first # group")
        if tag == "=":
            word, usage = _cells(path, no, body, 2)
            if word not in g["words"]:
                raise FormatError(path, no, f"{g['id']}: '{word}' is not one of {g['words']}")
            g["notes"].append({"word": word, "usage": usage, "examples": []})
        elif tag == "-":
            en, vi = _cells(path, no, body, 2)
            if not g["notes"]:
                raise FormatError(path, no, "example before any = word")
            g["notes"][-1]["examples"].append({"en": en, "vi": vi})
        elif tag == "?":
            sentence, answer, vi = _cells(path, no, body, 3)
            if sentence.count(BLANK) != 1:
                raise FormatError(path, no, "a fill-in needs exactly one ___")
            if re.search(BLANK + r"[A-Za-z]", sentence):
                raise FormatError(path, no, "the blank must stand alone (no suffix after ___)")
            if answer not in g["words"]:
                raise FormatError(path, no, f"{g['id']}: answer '{answer}' is not one of {g['words']}")
            g["fills"].append({"sentence": sentence, "answer": answer, "vi": vi})
        elif tag == ">":
            g["grammarId"] = body
        else:
            raise FormatError(path, no, f"unknown line '{line[:20]}'")
    return groups


def parse_errors(path: Path) -> list[dict]:
    """Each item keeps the wrong sentence as tokens and the indexes of the wrong tokens."""
    items: list[dict] = []
    topic: dict | None = None
    for no, line in _lines(path):
        if line.startswith("@"):
            tid, name, grammar = _cells(path, no, line[1:].strip(), 3)
            topic = {"id": tid, "name": name, "grammarId": grammar}
            continue
        if topic is None:
            raise FormatError(path, no, "sentence before the first @ topic")
        num, level, wrong, right, vi, why = _cells(path, no, line, 6)
        tokens, marked, inside = [], [], False
        for raw in wrong.split():
            start = raw.startswith("[")
            word = raw.replace("[", "").replace("]", "")
            if start:
                inside = True
            if inside:
                marked.append(len(tokens))
            if "]" in raw:
                inside = False
            tokens.append(word)
        if inside or not marked:
            raise FormatError(path, no, "mark the wrong word(s) with [ ]")
        items.append({"id": f"er{int(num):03d}", "topic": topic["id"], "topicName": topic["name"], "grammarId": topic["grammarId"],
                      "level": int(level), "tokens": tokens, "wrong": marked, "correct": right, "vi": vi, "reason": why})
    ids = [i["id"] for i in items]
    if len(ids) != len(set(ids)):
        raise FormatError(path, 0, "duplicate sentence number")
    return items
