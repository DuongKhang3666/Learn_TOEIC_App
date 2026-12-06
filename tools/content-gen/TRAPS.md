# ETS-style trap checklist (weakness #3)

Use this when writing or reviewing test items. Real TOEIC items are hard less because of rare
words than because the wrong options are *tempting*. Every Part 3/4/7 question should pass at
least the first three checks; tag the main trap in the `?` line (`? stem | skill | trap`).

## All Parts
- **Key is paraphrased**, never copied: "printer is showing an error" → "A device is malfunctioning".
- **Distractors reuse words from the audio/passage** (`word_repeat`): at least one wrong option
  contains a word the learner heard/read, used in the wrong sense or about the wrong thing.
- **Every distractor is plausible** for the setting (same topic, same grammar, similar length).
- **No option is longer/more specific than the others** just because it is the key.
- Explanation (`=`) names the trap: "C lặp từ *slides* nhưng người nói không nói thiếu slide".

## Part 1 (photos)
- `person_absent`: no people → reject any option with an action verb.
- `related_object`: object in the photo but the action is wrong (helmets already on ≠ putting on).
- `similar_sound`: copy / coffee, walk / work.
- State vs action: "is being stacked" (action in progress) vs "have been stacked" (state).

## Part 2 (question–response)
- `wrong_wh`: answers another WH-question (When? → "At the station").
- `similar_sound` / `word_repeat`: repeats a word of the question but does not answer.
- `indirect`: the key answers indirectly ("Let me check the schedule", "Hasn't Ms. Lee left?").
- Yes/No questions where the key avoids yes/no.

## Part 3 / Part 4 (conversations, talks)
- `word_repeat`: distractor uses a word from the talk about something else.
- `wrong_speaker`: "What does the **woman** offer?" — an option says what the **man** offered.
- `time_shift`: past vs future ("What will happen next week?" — option is what happened today).
- `rejected_option`: something proposed and then refused (table at 8:30 → patio at 7).
- `implied_meaning`: "What does the man mean when he says '…'?" — literal reading is the trap.
- `graphic`: the key requires combining the graphic with the audio; a distractor matches the
  audio word but not the graphic row.
- `inference`: "What can be inferred…" — key is never stated word-for-word.

## Part 5 / Part 6
- Word form near the blank (adjective vs adverb), collocations, tense from a time clue in
  another sentence (Part 6), sentence insertion that repeats a noun but breaks the logic.

## Part 7 (reading)
- `not_mentioned`: "What is NOT mentioned…" — three options are paraphrased from different
  paragraphs.
- `word_repeat`: option copies a phrase from the passage but changes who/when/how many.
- `inference` / `cross_reference`: multi-passage questions need two documents (date in the
  e-mail + price in the table).
- `sentence_insert`: "[1]–[4]" — the key fits a pronoun/linking word reference.
- Synonym questions: the closest meaning **in context**, not the most common meaning.

## Review procedure
1. Read only the questions and options: if you can answer without the audio/passage, rewrite.
2. Read the key against the transcript: if it shares 3+ consecutive words, paraphrase it.
3. Check that ≥ 1 distractor reuses a transcript word (tag `word_repeat` if it is the main trap).
4. Re-run `python build.py --check --warnings`.
5. After using the app for a while, export stats (Cài đặt → Thống kê từng câu) and run
   `python recalibrate.py stats.csv` to adjust `d=`.
