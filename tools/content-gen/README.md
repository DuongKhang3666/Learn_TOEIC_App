# content-gen

Builds the app's bundled content (`app/src/main/assets/content/*.json`) from hand-written sources.
No AI and no network (spec 9): every item in `src/` is written by hand and checked by the validator.

```
python build.py              # parse + validate + write assets (bumps manifest version if anything changed)
python build.py --check      # parse + validate only
python build.py --warnings   # also print every warning
python build.py --emit-schema  # write schema/*.schema.json (mirrors core/model/Content.kt)
```

On Windows set `PYTHONIOENCODING=utf-8` first. The report (counts vs. the spec 8.2 MVP, errors,
warnings) is written to `out/report.md` (git-ignored). Errors stop the build; warnings do not.

## Layout

| Folder | Format | Becomes |
|---|---|---|
| `src/questions/p1..p7/` | `.q` | practice groups → `q_part1..7.json` |
| `src/questions/tests/` | `.q` with `u=TEST` | full-test groups (`f1_`, `f2_`), never shown in practice |
| `src/questions/placement/` | `.q` with `u=PLACEMENT` | placement forms A/B (`pl1_`, `pl2_`), only used by the placement tests |
| `src/questions/unit/` | `.q` with `u=TEST` | end-of-unit tests (`ut_l1_01_`... → `unit_lX_uY_test`, linked by `unitTestId` in the roadmap) |
| `src/questions/legacy/` | `.json` | sample items from earlier phases (practice) |
| `src/vocab/` | `.v` | `vocab.json` |
| `src/grammar/` | `.md` | `grammar.json` |
| `src/sw/` | `.sw` (+ legacy `.json`) | `sw.json` |
| `src/tests/tests.json` | JSON | `tests.json` (`itemsPrefix` expands to every group with that id prefix, optionally limited by `"parts": [1, 2, 3, 4]`) |
| `src/roadmap/roadmap.json` | JSON | `roadmap.json` |

## `.q` — questions

```
// comment
@p3_a_001 p=3 d=2 t=office            group header: id, part, difficulty 1-5, topic [, u=TEST] [, src=...]
img: description of the photo           Part 1 (or any group with a picture)
> M US: spoken line                      transcript line: speaker (M, W, M1, W2...) + optional accent
g: Graphic title                         graphic for "Look at the graphic" questions
g| Col 1 | Col 2                         first g| row = columns, then data rows
# email | To: ... | Subject: ...         passage: type | title; following lines are the text
tr: Vietnamese translation               optional, shown after answering
? Question stem | skill.tag | trap [d=4]  "_" as the stem when the options are the question (P1, P2, P6)
* correct option
- wrong option
= explanation (Vietnamese; quote option text, never "(A)")
~ key; vocab; words
```

- Part 5 stems use `___` for the blank. Part 6 passages mark blanks `[[1]]`..`[[4]]`; P7 insertion
  points are written `—[1]—` and those questions use the options `[1]`..`[4]`.
- Passage lines must not start with a directive character (`@ > ? * - = ~ #`, `g:`, `img:`, `tr:`, `//`):
  use `•` for bullets.
- **Answer position is not authored.** Write the key first; the build puts it at
  `sha1(SLOT_SALT + question id) % n`. It is stable (editing other items never moves it) and
  `SLOT_SALT` is chosen so every Part stays near 25% per letter. Options that are all `[1]`..`[4]`
  keep their natural order.

## `.v` — vocabulary

```
## t=office l=1
word | pos | /ipa/ | nghĩa | English definition | Example. | Câu ví dụ. | collocation; ... | word family; ... | synonyms; ...
```

## `.md` — grammar topics

Front matter `id`, `title`, `level`, `order`, `skillTag`, then `---`, then Markdown. Questions are
linked to a topic through the same `skillTag` (the validator warns if a topic has fewer than 10).

## `.sw` — Speaking / Writing tasks

```
@sp_s2_q01 set=sw_set2 skill=S no=1 prep=45 resp=45 d=2
prompt: ...        img: ...   info: ...   words: a; b   sample: ...   template: ...   phrases: a; b
```

A field continues on the following lines until the next field; a literal `\n` inside a field is
a line break. Speaking sets have 11 tasks, Writing sets 8; add a matching `speaking_setN` /
`writing_setN` entry in `tests.json`.

## Validator checks (contentgen/validate.py)

Structure per Part (question counts, speakers, blanks, passages), duplicate ids, near-duplicate
texts, letter references in explanations, answer-letter balance (±5%), "the key is the longest
option" (> 45%), vocab examples that don't use the word, grammar topics with too few questions,
SW set completeness, full tests (TEST-only groups, real-test question counts per Part
6/25/39/30/30/16/54), placement tests (PLACEMENT-only groups, never reused elsewhere),
LISTENING/READING tests (right Parts) and 100 questions for mini/Listening/Reading tests.
