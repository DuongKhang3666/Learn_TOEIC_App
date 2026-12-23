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
| `src/questions/tests/` | `.q` with `u=TEST` | full tests 1–20: `fN_listening.q`, `fN_reading_56.q`, `fN_reading_7.q` (groups `fN_p1_01`...), never shown in practice |
| `src/questions/placement/` | `.q` with `u=PLACEMENT` | placement forms A–F (`pl1_`...`pl6_`), 52 questions each (about a quarter of every Part: P1 2, P2 6, P3 3 conversations, P4 3 talks with a graphic last, P5 8, P6 1 text, P7 2/3/4 singles + one 5-question multiple-passage set), only used by the placement tests |
| `src/questions/unit/` | `.q` with `u=TEST` | end-of-unit tests (`ut_l1_01_`... → `unit_lX_uY_test`, linked by `unitTestId` in the roadmap); each covers the Parts its unit practises, split in real-test proportions |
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
? Question stem | skill.tag | trap [d=4] [r=2]  "_" as the stem when the options are the question (P1, P2, P6); r= = revision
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

### Full-test layout (real-test composition)

Every full test follows the ETS sample test / IIBC published format, the validator checks the counts:

| Part | Layout |
|---|---|
| 1 | 6 photo groups (CC0 photos in `app/src/main/assets/images`, `img=<group id>.jpg`; every Part 1 group in the app has one) |
| 2 | 25 items |
| 3 | 13 conversations × 3: three speakers at 03 and 10, implied meaning at 06 and 09, graphics at 11–13 |
| 4 | 10 talks × 3: implied meaning at 02, 05, 08, graphics at 09–10 |
| 5 | 30 items |
| 6 | 4 passages × 4, one sentence insertion each |
| 7 | singles 01–10 with 2,2,2,2,3,3,3,4,4,4 questions (insertion at 05 and 09, chats with implied meaning at 02 and 08), doubles 11–12, triples 13–15 (5 each); vocabulary in context at 10, 12, 14 |

A new test also needs `mini_test_N`, `listening_test_N`, `reading_test_N` and `full_test_N` in
`src/tests/tests.json`; until then the report warns "TEST group not used by any test".

### Editing published items

A question's id comes from its group id and position. When a question is rewritten (different
meaning, not a typo fix), give it a new id so old answers and mistakes do not point at text the
learner never saw:

- `r=N` on the `?` line: a new id for that question only.
- `python replace_groups.py <rewrites.q> <target.q>...`: swap whole groups; the rewrite is named
  `@<old id>r` (`r2`, `r3`...) and keeps the old position.
- `python revise_questions.py <spec> <target.q>...`: rewrite single questions (and, with `%sub`,
  passage text) inside existing groups; adds `r=` for you. `{VOC}` builds a vocabulary-in-context stem.
- `python recalibrate.py <stats.csv> [--apply]`: suggest `d=` from the app's per-question export.
- `TRAPS.md`: checklist of ETS-style traps per Part used when writing or revising items.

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
