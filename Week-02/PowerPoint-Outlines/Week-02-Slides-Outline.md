# Week 2 PowerPoint Outline — Variables and Data Types
### គ្រោងស្លាយ — មេរៀនទី ២ (១៣ ស្លាយ)

**COMP 3151 | Java Programming I | JDK 25 LTS + IntelliJ IDEA or VS Code**

> **Status: DRAFT for instructor review.** The slide file is `PowerPoint-Outlines/Week-02-Slides.pptx` (13 slides, speaker notes in Khmer). This outline lists what is on each slide. The slide count follows the lesson content (Week 1 had 10; Week 2 has 13 because it has seven concept slides and a quick-check slide).
>
> **Khmer font:** the theme's Khmer font and every Khmer text run use **Khmer UI** (Khmer Unicode, installed with Windows). On a Mac without Khmer UI, PowerPoint substitutes another Khmer font; to fix it, install a Khmer Unicode font and re-run `khmer_font_pass.py` with its name.

**Timing map (60 minutes):** Slides 1–2 → Review 0:00–0:05 · Slides 3–9 → Concepts 0:05–0:15 · Slide 10 + IDE demos → Live demo 0:15–0:30 · Slide 11 → Hands-on 0:30–0:50 · Slide 12 → Quick assessment 0:50–0:55 · Slide 13 → Summary and homework 0:55–1:00.

All code and outputs on the slides come from real runs on JDK 25.

| # | Slide title | What is on the slide | Real source |
|---|---|---|---|
| 1 | Variables and Data Types (title) | Course code, Khmer subtitle, goal "write a Student Profile program", four tiles: `int`, `double`, `String`, `final`; instructor Mr. SET YUTH | — |
| 2 | Review of Week 1 | 3 review questions (file name of `Greeting`, `print` vs `println`, `';' expected`) + bridge to variables | Week 1 |
| 3 | What is a Variable? | Box analogy: name tag `age`, type `int`, value `20`; code `int age = 20; age = 21;` | — |
| 4 | The Five Data Types | `int` · `double` · `char` · `boolean` · `String` with an example value each; note that `String` is a class; awareness of `byte`, `short`, `long`, `float` | `DataTypesDemo` |
| 5 | Quotes: 'A' vs "A" | `char` with single quotes, `String` with double quotes, no quotes; the real compiler message `incompatible types: String cannot be converted to char` | `ErrorCharDoubleQuote` |
| 6 | Declare, Initialize, Assign | 9-line program and its real 4-line output; `=` means "put into"; declare before use | `DeclareAndAssign` |
| 7 | Naming Variables | Rules (no leading digit, no spaces or `-`, not a keyword, case-sensitive), ✓/✗ examples, camelCase convention | — |
| 8 | Constants with final | `final int MAX_SCORE = 100;` and the real error `cannot assign a value to final variable MAX_SCORE`; ID-card analogy; UPPER_SNAKE_CASE | `ConstantsDemo`, `ErrorFinalReassign` |
| 9 | Printing Variables with + | `"Age:" + age` vs `"Age: " + age` with real output; quotes vs no quotes; note that arithmetic comes in Week 3 | `LogicNoSpace` |
| 10 | Putting It Together | `BookInfo.java` declarations (1 constant + 5 variables) and its real output | `BookInfo` |
| 11 | Your Turn: Practice | Exercise 1 (Easy, 8 min), 2 (Normal, 12 min), 3 (Challenge, optional); how to run in IntelliJ and VS Code; error-reading chain file → line → message → `^` | Worksheet |
| 12 | Quick Check | Q1 (valid `int` declaration), Q3 (valid name), Q2 (code reading) — answers only in the speaker notes | Worksheet Q1–Q3 |
| 13 | Summary & Homework | 5 takeaways; Moodle quiz (12 MCQ); worksheet; Week 3 preview (Operators and Scanner) | — |

**Speaker notes:** every slide has Khmer notes with the timing, the questions to ask, expected answers and common misunderstandings (they match the Teacher Guide).

**Tested:** the `.pptx` passed the structural validator and was rendered with LibreOffice (using Noto Sans Khmer for the preview) and every slide was inspected. **Not tested:** PowerPoint itself, and how Khmer UI looks on your machine (the preview font has different widths, so check each slide once in PowerPoint).

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 2*
