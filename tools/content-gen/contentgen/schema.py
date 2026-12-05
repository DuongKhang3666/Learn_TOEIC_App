"""JSON Schema of the bundled content (spec 8.1, 8.3 step 1).

Mirrors the @Serializable classes in app/src/main/java/com/khang/toeic/core/model/Content.kt.
`python build.py --emit-schema` writes schema/*.schema.json; keep both in step when a class changes.
"""
from __future__ import annotations

import json
from pathlib import Path

S = {"type": "string", "minLength": 1}
OPT_S = {"type": "string"}
INT = {"type": "integer"}
STRS = {"type": "array", "items": S}
LEVEL = {"type": "integer", "minimum": 0, "maximum": 5}
DIFF = {"type": "integer", "minimum": 1, "maximum": 5}
SOURCE = {"enum": ["HANDMADE", "GENERATED", "IMPORTED"]}
USAGE = {"enum": ["PRACTICE", "PLACEMENT", "TEST"]}


def obj(required: dict, optional: dict | None = None) -> dict:
    props = dict(required)
    props.update(optional or {})
    return {"type": "object", "additionalProperties": False, "required": list(required), "properties": props}


QUESTION = obj(
    {"id": S, "options": {"type": "array", "items": S, "minItems": 3, "maxItems": 4}, "answer": {"type": "integer", "minimum": 0, "maximum": 3}, "explanationVi": S, "difficulty": DIFF},
    {"stem": OPT_S, "skillTag": OPT_S, "trapTag": OPT_S, "keyVocab": STRS},
)

QUESTION_GROUP = obj(
    {"id": S, "part": {"type": "integer", "minimum": 1, "maximum": 7}, "topic": S, "difficulty": DIFF, "questions": {"type": "array", "items": QUESTION, "minItems": 1}},
    {
        "usage": USAGE,
        "source": SOURCE,
        "imageRef": OPT_S,
        "imageDescription": OPT_S,
        "passages": {"type": "array", "items": obj({"type": S, "text": S}, {"title": OPT_S})},
        "transcript": {"type": "array", "items": obj({"speaker": S, "text": S}, {"accent": {"enum": ["US", "UK", "AU", "CA"]}})},
        "graphic": obj({"columns": STRS, "rows": {"type": "array", "items": STRS}}, {"title": OPT_S}),
        "audioRef": OPT_S,
        "translationVi": OPT_S,
    },
)

VOCAB = obj(
    {"id": S, "word": S, "pos": S, "meaningVi": S, "topic": S, "level": LEVEL},
    {"ipaUs": OPT_S, "ipaUk": OPT_S, "definitionEn": OPT_S, "exampleEn": OPT_S, "exampleVi": OPT_S, "collocations": STRS, "wordFamily": STRS, "synonyms": STRS, "source": SOURCE},
)

GRAMMAR = obj({"id": S, "title": S, "level": LEVEL, "order": INT, "skillTag": S, "contentMd": S}, {"source": SOURCE})

SW_TASK = obj(
    {"id": S, "setId": S, "skill": {"enum": ["SPEAKING", "WRITING"]}, "taskNo": {"type": "integer", "minimum": 1, "maximum": 11}, "prompt": S, "prepSec": INT, "responseSec": INT, "sampleAnswer": S, "difficulty": DIFF},
    {"imageRef": OPT_S, "imageDescription": OPT_S, "infoText": OPT_S, "requiredWords": STRS, "template": OPT_S, "usefulPhrases": STRS, "usage": USAGE, "source": SOURCE},
)

TEST = obj(
    {"id": S, "type": {"enum": ["PLACEMENT", "FULL", "MINI", "LISTENING", "READING", "SPEAKING", "WRITING", "UNIT"]}, "title": S, "durationSec": INT, "items": STRS},
    {"level": LEVEL, "source": SOURCE},
)

UNIT = obj(
    {"id": S, "level": LEVEL, "order": INT, "title": S, "description": S},
    {
        "grammarTopicIds": STRS,
        "vocabTopic": OPT_S,
        "practice": {"type": "array", "items": obj({"part": INT, "count": INT}, {"difficultyMin": DIFF, "difficultyMax": DIFF})},
        "unitTestId": OPT_S,
        "source": SOURCE,
    },
)

SCHEMAS = {
    "question_group": QUESTION_GROUP,
    "vocab": VOCAB,
    "grammar_topic": GRAMMAR,
    "sw_task": SW_TASK,
    "test": TEST,
    "roadmap_unit": UNIT,
}


def emit(out_dir: Path):
    out_dir.mkdir(parents=True, exist_ok=True)
    for name, schema in SCHEMAS.items():
        doc = {"$schema": "https://json-schema.org/draft/2020-12/schema", "title": name, "type": "array", "items": schema}
        (out_dir / f"{name}.schema.json").write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def check(kind: str, item: dict, where: str) -> list[str]:
    """Minimal structural check against the schema (no external jsonschema dependency)."""
    return _check(SCHEMAS[kind], item, where)


def _check(schema: dict, value, where: str) -> list[str]:
    errs = []
    if "enum" in schema:
        return [] if value in schema["enum"] else [f"{where}: '{value}' not in {schema['enum']}"]
    t = schema.get("type")
    if t == "object":
        if not isinstance(value, dict):
            return [f"{where}: expected object"]
        for k in schema["required"]:
            if k not in value:
                errs.append(f"{where}: missing '{k}'")
        for k, v in value.items():
            if k not in schema["properties"]:
                errs.append(f"{where}: unknown field '{k}'")
            elif v is not None:
                errs += _check(schema["properties"][k], v, f"{where}.{k}")
    elif t == "array":
        if not isinstance(value, list):
            return [f"{where}: expected array"]
        if len(value) < schema.get("minItems", 0):
            errs.append(f"{where}: needs at least {schema['minItems']} items")
        for i, v in enumerate(value):
            errs += _check(schema["items"], v, f"{where}[{i}]")
    elif t == "string":
        if not isinstance(value, str):
            errs.append(f"{where}: expected string")
        elif len(value) < schema.get("minLength", 0):
            errs.append(f"{where}: empty")
    elif t == "integer":
        if not isinstance(value, int) or isinstance(value, bool):
            errs.append(f"{where}: expected integer")
        else:
            if "minimum" in schema and value < schema["minimum"]:
                errs.append(f"{where}: {value} < {schema['minimum']}")
            if "maximum" in schema and value > schema["maximum"]:
                errs.append(f"{where}: {value} > {schema['maximum']}")
    return errs
