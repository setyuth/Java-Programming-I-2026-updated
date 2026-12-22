# Week 4 — Conditional Statements
### មេរៀនទី ៤ — ប្រយោគលក្ខខណ្ឌ (if, if-else, else-if, nested if, switch)

**COMP 3151 | Java Programming I | JDK 25 LTS + IntelliJ IDEA or VS Code | 60 minutes**

> **Status: DRAFT for instructor review (not approved).**
> **Testing note:** every Java program in this lesson was compiled with `javac --release 25` and run on OpenJDK 25.0.5.1. All expected outputs, keyboard-input transcripts and compiler/runtime messages below were copied by script from those real runs (programs that read input were run in a real pseudo-terminal, so each transcript shows exactly what a student sees, including the typed input). IntelliJ IDEA and VS Code menus and behaviour were **not** tested in the IDEs themselves.
> **Scope reminder:** Week 4 uses variables, types, `final`, operators, `System.out`, `Scanner` and the new topics only. **No** loops (Week 5), arrays, methods of our own, classes of our own, or `try-catch`. Strings are **not** compared with `==` in this lesson (String comparison is taught later); decisions are made on numbers, `char` and `boolean` values. The `? :` shortcut is not used. The classic `switch` with `case` and `break` is the required form.

---

# A. Lesson Overview

| Item | Detail |
|---|---|
| Week / Title | Week 4 — Conditional Statements |
| Syllabus topics | Boolean expressions; `if`; `if-else`; `else-if`; nested `if`; `switch`; choosing a condition for a problem |
| Syllabus evidence | Create a student grading program using score ranges |
| Related course outcome | Outcome 3: use conditional statements and loops to control program execution (conditionals this week, loops in Week 5) |
| Prerequisites | Week 1: class and `main`, `println`, reading compiler errors. Week 2: `int` / `double` / `char` / `boolean`, `String`, `final`. Week 3: comparison and logical operators (`== != > < >= <= && || !`), `printf`, `Scanner` (`nextInt`, `nextDouble`, `nextLine`) |
| Required before class | JDK 25 and one IDE (IntelliJ IDEA **or** VS Code) working; students can run a program that reads keyboard input (Week 3) |

## A1. Lesson description (ការពិពណ៌នាមេរៀន)

ក្នុង Week 3 កម្មវិធីរបស់យើងអាចគណនា និងអានទិន្នន័យពីក្តារចុច ហើយយើងបានឃើញលទ្ធផល `true` ឬ `false` ពីការប្រៀបធៀប។ ប៉ុន្តែកម្មវិធីនោះ **ធ្វើគ្រប់បន្ទាត់ពីលើចុះក្រោម ដោយមិនសម្រេចចិត្តអ្វីទាំងអស់** ។ ថ្ងៃនេះយើងប្រើលទ្ធផល `true`/`false` ដើម្បីឱ្យកម្មវិធី **សម្រេចចិត្ត (decision making)** ថាត្រូវធ្វើបន្ទាត់ណា និងរំលងបន្ទាត់ណា។ និស្សិតនឹងរៀន `if`, `if-else`, `else-if`, nested `if` និង `switch` ហើយរៀនជ្រើសរើសលក្ខខណ្ឌឱ្យត្រូវនឹងបញ្ហា។ នៅចុងម៉ោង និស្សិតសរសេរ **កម្មវិធីដាក់ពិន្ទុនិស្សិត (student grading program)** ដែលប្រើចន្លោះពិន្ទុ (score ranges) ដើម្បីកំណត់ grade A ដល់ F។

## A2. Learning objectives (គោលបំណងនៃការសិក្សា)

នៅចុងម៉ោងសិក្សា និស្សិតអាច៖

1. **Write** — សរសេរ boolean expression ដែលផ្តល់ `true` ឬ `false` ហើយរក្សាទុកក្នុងអថេរ `boolean`។
2. **Use** — ប្រើ `if` ដើម្បីដំណើរការកូដតែពេលលក្ខខណ្ឌជា true។
3. **Use** — ប្រើ `if-else` ដើម្បីជ្រើសរើសមួយក្នុងពីរផ្លូវ។
4. **Build** — សរសេរ `else-if` ladder សម្រាប់ចន្លោះពិន្ទុច្រើនកម្រិត ហើយដឹងថាលំដាប់លក្ខខណ្ឌសំខាន់។
5. **Explain** — ពន្យល់ភាពខុសគ្នារវាង `else-if` និង `if` ច្រើនដាច់ពីគ្នា។
6. **Use** — ប្រើ nested `if` ដើម្បីពិនិត្យលក្ខខណ្ឌមួយក្នុងលក្ខខណ្ឌមួយទៀត។
7. **Use** — ប្រើ `switch` ជាមួយ `case`, `break`, `default` និងពន្យល់ពី fall-through។
8. **Choose** — ជ្រើសរើស `if-else`, `else-if` ឬ `switch` ឱ្យត្រូវនឹងបញ្ហា (choosing a condition for a problem)។
9. **Build** — សរសេរកម្មវិធីដាក់ពិន្ទុនិស្សិតដោយប្រើចន្លោះពិន្ទុ។
10. **Debug** — អានសារកំហុស compile របស់ `if` / `switch` ហើយកែកំហុសតក្កវិជ្ជា (logic) ទូទៅ។

## A3. Expected learning outcomes (លទ្ធផលដែលរំពឹងទុក)

By the end of the session each student should be able to show, on their own computer:

- A program that reads an `int` and prints different messages with `if-else` (Exercise 1).
- A working student grading program: reads a name and a score, rejects a score outside 0–100, prints grade A–F and PASS/FAIL (Exercise 2) — the syllabus evidence for this week.
- A correct explanation of "why the order of conditions matters in an else-if ladder" and "what happens when `break` is missing".
- Correct reading of at least one `if`-related compile error (`incompatible types: int cannot be converted to boolean`).

## A4. Required materials

| For the instructor | For the students |
|---|---|
| Computer with JDK 25 and your IDE, projector; keyboard input tested in your IDE (Week 3, B7a) | Laptop (or lab computer) with JDK 25 and an IDE |
| Slides (`PowerPoint-Outlines/Week-04-Slides.pptx`) | Student worksheet (`Student-Worksheets/Week-04-Student-Worksheet.md`) |
| Code files in `Java-Code-Examples/Week-04/` | Notebook / pen for notes |
| Teacher guide and answer key | Access to the e-learning (Moodle) system for the homework quiz |

---

# B. Detailed Lesson Content

> Format for every concept: **Definition → Khmer explanation → English terminology → Analogy → Syntax → Code → Line-by-line → Expected output → Common mistakes.**

---

## B1. Boolean Expressions (កន្សោម boolean)

**Definition (English):** A **boolean expression** is an expression whose result is always `true` or `false`. It is built from comparison operators (`==`, `!=`, `>`, `<`, `>=`, `<=`), logical operators (`&&`, `||`, `!`) and `boolean` variables. A **condition** is a boolean expression used to make a decision.

**ការពន្យល់ជាភាសាខ្មែរ:**
ក្នុង Week 3 យើងបានបង្ហាញ `true`/`false` នៅលើអេក្រង់។ ថ្ងៃនេះយើងប្រើវាជា **លក្ខខណ្ឌ (condition)** ។ លក្ខខណ្ឌគឺជាសំណួរ "បាទ/ចាស ឬ ទេ" ដែលកម្មវិធីសួរខ្លួនឯង ឧទាហរណ៍ "តើ `score >= 50` ឬទេ?" ។ ចម្លើយតែងតែជា `true` ឬ `false` ប៉ុណ្ណោះ។ អ្នកអាចរក្សាចម្លើយក្នុងអថេរ `boolean` ដូចជា `boolean passed = score >= 50;` ។

**ឧបមា (Analogy):** សំណួរ "បាទ/ចាស ឬ ទេ" ដែលអ្នកយាមច្រកសួរ៖ "តើអ្នកមានប័ណ្ណសិស្សទេ?" ចម្លើយមានតែ **បាទ** (`true`) ឬ **ទេ** (`false`) ។ ហើយ `&&` ដូចសួរពីរសំណួរ "មានប័ណ្ណសិស្ស **ហើយ** មានសំបុត្រ?" ។

**Syntax:**

```text
boolean result = comparison;          // e.g. boolean passed = score >= 50;
condition = score >= 50 && age >= 18; // combine with && || !
```

**Complete code — `BooleanExpressionDemo.java`:**

```java
// BooleanExpressionDemo.java - a boolean expression always gives true or false
public class BooleanExpressionDemo {
    public static void main(String[] args) {
        int score = 72;
        int age = 19;
        boolean isMember = true;

        System.out.println("score >= 50             : " + (score >= 50));
        System.out.println("score == 100            : " + (score == 100));
        System.out.println("age >= 18 && isMember   : " + (age >= 18 && isMember));
        System.out.println("score < 50 || age < 18  : " + (score < 50 || age < 18));
        System.out.println("!isMember               : " + (!isMember));
        System.out.println("score % 2 == 0          : " + (score % 2 == 0));

        // A boolean expression can be stored in a boolean variable
        boolean passed = score >= 50;
        System.out.println("passed                  : " + passed);
    }
}
```

**Expected output:**

```text
score >= 50             : true
score == 100            : false
age >= 18 && isMember   : true
score < 50 || age < 18  : false
!isMember               : false
score % 2 == 0          : true
passed                  : true
```

**ពន្យល់ (Line-by-line):**

| កូដ | ពន្យល់ |
|---|---|
| `score >= 50` | `72 >= 50` ជា `true` |
| `age >= 18 && isMember` | `19 >= 18` true **និង** `isMember` true → `true` |
| `score < 50 \|\| age < 18` | ទាំងពីរជា false → `false` |
| `!isMember` | `isMember` ជា true ត្រឡប់ជា `false` |
| `score % 2 == 0` | `72 % 2` ជា `0` ដូច្នេះលេខគូ → `true` |
| `boolean passed = score >= 50;` | ទុកលទ្ធផលក្នុងអថេរ `passed` ដើម្បីប្រើពេលក្រោយ |

**Common mistakes:**
- ប្រើ `=` ជំនួស `==` (ជាកំហុសដែលជួបញឹកញាប់បំផុត — មើល I1)។
- សរសេរ `50 <= score <= 100` (ត្រូវសរសេរ `score >= 50 && score <= 100`)។
- ភ្លេចតង្កៀបពេលបង្ហាញជាមួយអត្ថបទ (Week 3)។

---

## B2. The if and if-else Statements (ប្រយោគ if និង if-else)

**Definition (English):** An **`if` statement** runs a block of code **only when** its condition is `true`. An **`if-else` statement** has two blocks: the `if` block runs when the condition is `true`, and the `else` block runs when it is `false`. **Exactly one** of the two blocks runs.

**ការពន្យល់ជាភាសាខ្មែរ:**
- **`if`** — "បើ (លក្ខខណ្ឌ) ជា true ចូរធ្វើកូដក្នុងប្លុក { }" បើជា false កម្មវិធីរំលងប្លុកនោះ ហើយបន្តបន្ទាត់បន្ទាប់។
- **`if-else`** — "បើ true ធ្វើប្លុកទី ១ ពុំនោះទេ (else) ធ្វើប្លុកទី ២" ។ ចាំបាច់មានតែមួយប្លុកដំណើរការ។
- **ប្លុក (block)** គឺកូដដែលនៅចន្លោះ `{` និង `}` ។ **សូមដាក់ `{ }` ជានិច្ច** ទោះមានតែមួយបន្ទាត់ក៏ដោយ និងចូលបន្ទាត់ (indent) ៤ ដកឃ្លា។

**ឧបមា (Analogy):** `if` ដូច "បើភ្លៀង យកឆ័ត្រ" — បើមិនភ្លៀង អ្នកមិនធ្វើអ្វីទេ។ `if-else` ដូច **ផ្លូវបំបែកពីរ**៖ "បើមានសំបុត្រ ចូល ពុំនោះទេ ទៅទិញសំបុត្រ" — អ្នកត្រូវជ្រើសមួយក្នុងពីរ មិនអាចទៅទាំងពីរបានទេ។

**Syntax:**

```text
if (condition) {
    // runs when condition is true
}

if (condition) {
    // runs when condition is true
} else {
    // runs when condition is false
}
```

**Complete code — `IfElseDemo.java`:**

```java
// IfElseDemo.java - if and if-else with fixed values
public class IfElseDemo {
    public static void main(String[] args) {
        final int PASS_MARK = 50;
        int score = 72;

        // 1. if only: the block runs only when the condition is true
        if (score >= PASS_MARK) {
            System.out.println("You passed.");
        }

        // 2. if-else: exactly one of the two blocks runs
        if (score >= PASS_MARK) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        // 3. even or odd with the remainder operator
        int number = 7;
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }

        // 4. a boolean variable can be the condition by itself
        boolean hasTicket = true;
        if (hasTicket) {
            System.out.println("Please enter.");
        } else {
            System.out.println("Please buy a ticket.");
        }

        System.out.println("Done.");   // always runs, it is outside the if
    }
}
```

**Expected output:**

```text
You passed.
Result: PASS
7 is odd.
Please enter.
Done.
```

**ពន្យល់ (Line-by-line):**
- ទី ១: `72 >= 50` ជា true → បង្ហាញ `You passed.`។
- ទី ២: `if-else` → ជា true ដូច្នេះបង្ហាញ `Result: PASS` ហើយរំលង `else`។
- ទី ៣: `7 % 2` ជា `1` មិនស្មើ `0` ដូច្នេះលក្ខខណ្ឌជា false → ដំណើរការ `else` → `7 is odd.`។
- ទី ៤: `boolean hasTicket` អាចជាលក្ខខណ្ឌដោយខ្លួនឯង — សរសេរ `if (hasTicket)` មិនបាច់ `== true`។
- `Done.` នៅក្រៅ `if` ដូច្នេះដំណើរការជានិច្ច។

**កម្មវិធីអានពីក្តារចុច — `PassFailLive.java`:**

```java
// PassFailLive.java - read a score and decide PASS or FAIL
import java.util.Scanner;

public class PassFailLive {
    public static void main(String[] args) {
        final int PASS_MARK = 50;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your score: ");
        int score = input.nextInt();

        if (score >= PASS_MARK) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
            System.out.println("You need " + (PASS_MARK - score) + " more marks.");
        }
        input.close();
    }
}
```

**Expected output (run 1: វាយ 72; run 2: វាយ 35; run 3: វាយ 50):**

```text
Enter your score: 72
Result: PASS
```

```text
Enter your score: 35
Result: FAIL
You need 15 more marks.
```

```text
Enter your score: 50
Result: PASS
```

**ពន្យល់:** `PASS_MARK` ជាថេរ (`final`) ដូច្នេះប្តូរតម្លៃកន្លែងតែមួយបាន។ ពិន្ទុ `50` ជា `PASS` ព្រោះយើងប្រើ `>=` (រួមទាំង 50)។ ក្នុងប្លុក `else` មានពីរបន្ទាត់ ហើយ `PASS_MARK - score` គណនាចំនួនពិន្ទុដែលខ្វះ (`50 - 35 = 15`)។ **ត្រូវសាកល្បងតម្លៃព្រំដែន (boundary value)** ដូចជា 50 ជានិច្ច។

**Common mistakes:**
- ដាក់ `;` ក្រោយ `if (...)` → `if (score >= 50);` ធ្វើឱ្យ if ធ្វើ "អ្វីទាំងអស់" ហើយប្លុកខាងក្រោមដំណើរការជានិច្ច (មើល I3)។
- ភ្លេច `{ }` ហើយសរសេរច្រើនបន្ទាត់ → មានតែបន្ទាត់ទី ១ ប៉ុណ្ណោះដែលជារបស់ `if` (មើល I3)។
- ប្រើ `>` ជំនួស `>=` → ពិន្ទុ 50 ក្លាយជា FAIL (កំហុសតម្លៃព្រំដែន)។
- សរសេរ `else (condition)` — `else` មិនមានលក្ខខណ្ឌទេ។ ត្រូវប្រើ `else if (condition)` (B3)។
- សរសេរ `if score >= 50` ដោយគ្មានតង្កៀប `( )` → កំហុស compile (មើល I1)។

---

## B3. The else-if Ladder (else-if ច្រើនកម្រិត)

**Definition (English):** An **`else-if` ladder** (chain) tests several conditions **in order, from top to bottom**. Java runs the block of the **first** condition that is `true` and **skips all the rest**. A final `else` (optional) runs when none of the conditions is true.

**ការពន្យល់ជាភាសាខ្មែរ:**
ពេលមានលទ្ធផលច្រើនជាងពីរ (ឧ. grade A, B, C, D, F) យើងប្រើ `else if` ។ Java ពិនិត្យលក្ខខណ្ឌ **ម្តងមួយៗពីលើចុះក្រោម** ។ ពេលជួបលក្ខខណ្ឌណាមួយជា `true` វាដំណើរការប្លុកនោះ ហើយ **ចាកចេញពី ladder ទាំងមូលភ្លាម** ។ ដូច្នេះ **លំដាប់នៃលក្ខខណ្ឌសំខាន់ណាស់** ៖ ត្រូវដាក់លក្ខខណ្ឌតឹងបំផុត (ពិន្ទុខ្ពស់បំផុត) នៅលើគេ។

**ឧបមា (Analogy):** **ជណ្តើរ** ដែលអ្នកឡើងពីលើចុះក្រោម ហើយឈប់នៅជំហានដំបូងដែលត្រូវ។ ឬដូចអ្នកគិតថ្លៃសំបុត្រ៖ "អាយុ ≥ 60 → ឥតគិតថ្លៃ; **បើមិនមែន** អាយុ ≥ 18 → ថ្លៃពេញ; **បើមិនមែន** → ថ្លៃកុមារ" — អ្នកឈប់នៅការផ្គូផ្គងដំបូង។

**Syntax:**

```text
if (condition1) {
    // runs if condition1 is true
} else if (condition2) {
    // runs if condition1 is false AND condition2 is true
} else if (condition3) {
    // ...
} else {
    // runs if none of the conditions above is true (optional)
}
```

**else-if ខុសពី if ច្រើនដាច់ពីគ្នា:** ក្នុង `else-if` ladder មាន **មួយសាខាប៉ុណ្ណោះ** ដំណើរការ។ ប៉ុន្តែ `if` ដាច់ពីគ្នាច្រើន គឺ **ពិនិត្យគ្រប់ if ទាំងអស់** ដូច្នេះអាចដំណើរការច្រើនជាងមួយ (មើលកំហុស `LogicSeparateIfs` ក្នុង I3)។

**កូដពេញលេញ:** ladder ត្រូវបានប្រើក្នុង `GradeLive.java` (B7)។ ឧទាហរណ៍ខ្លីសម្រាប់ពិន្ទុ `75` (ladder: `>= 85` → A, `>= 70` → B, `>= 60` → C, `>= 50` → D, ពុំនោះ → F)៖ `75 >= 85` ជា false; `75 >= 70` ជា true → **B** ហើយឈប់។

**លំដាប់ខុស (កំហុសតក្កវិជ្ជា):** បើអ្នកដាក់ `score >= 50` មុន `score >= 85` នោះពិន្ទុ 95 នឹងជួប `>= 50` មុន ហើយបានតែ "D" ។ មើល `LogicWrongOrder` ក្នុង I3។

**Common mistakes:**
- ដាក់លក្ខខណ្ឌខុសលំដាប់ (ពិន្ទុខ្ពស់ត្រូវនៅលើ)។
- សរសេរ `else if` ជា `elseif` ឬ `else-if` (Java មិនមាន)។
- ភ្លេច `else` ចុងក្រោយ ដូច្នេះតម្លៃដែលមិនត្រូវនឹងលក្ខខណ្ឌណាមួយ ត្រូវបានរំលងដោយស្ងាត់ៗ។
- ប្រើ `if` ច្រើនដាច់ពីគ្នា ជំនួស `else-if` (ទទួលបានលទ្ធផលច្រើន)។

---

## B4. Nested if (if ក្នុង if)

**Definition (English):** A **nested `if`** is an `if` (or `if-else`) placed **inside** the block of another `if` or `else`. The inner decision is made only if the outer condition allowed the program to get there.

**ការពន្យល់ជាភាសាខ្មែរ:**
ពេលខ្លះយើងត្រូវ **ពិនិត្យលក្ខខណ្ឌមួយជាមុន** ហើយទើប **ពិនិត្យលក្ខខណ្ឌមួយទៀត** តែក្នុងករណីដែលលក្ខខណ្ឌទី ១ ជា true ប៉ុណ្ណោះ។ ឧទាហរណ៍ ATM៖ ត្រូវពិនិត្យ PIN មុន ហើយទើបពិនិត្យថាតើមានលុយគ្រប់គ្រាន់ឬទេ។ ប្រសិនបើ PIN ខុស យើងមិនបាច់សួរពីចំនួនទឹកប្រាក់ទេ។

**ឧបមា (Analogy):** **ច្រកត្រួតពិនិត្យនៅអាកាសយានដ្ឋាន** ៖ ច្រកទី ១ ពិនិត្យលិខិតឆ្លងដែន បើបានឆ្លងទើបចូលទៅច្រកទី ២ ពិនិត្យសំបុត្រយន្តហោះ។ អ្នកមិនបាច់ទៅច្រកទី ២ ទេ បើច្រកទី ១ ផ្អាក។

**Syntax:**

```text
if (outerCondition) {
    if (innerCondition) {
        // both outer and inner are true
    } else {
        // outer true, inner false
    }
} else {
    // outer false
}
```

**Complete code — `NestedIfLive.java`:**

```java
// NestedIfLive.java - nested if: check the PIN first, then the amount
import java.util.Scanner;

public class NestedIfLive {
    public static void main(String[] args) {
        final int CORRECT_PIN = 1234;
        double balance = 500.00;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        int pin = input.nextInt();

        if (pin == CORRECT_PIN) {
            System.out.print("Enter amount to withdraw: ");
            double amount = input.nextDouble();
            if (amount <= balance) {
                balance = balance - amount;
                System.out.printf("Approved. New balance: $%.2f%n", balance);
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Wrong PIN.");
        }
        input.close();
    }
}
```

**Expected output (run 1: PIN 1234, amount 200 · run 2: PIN 1234, amount 800 · run 3: PIN 9999):**

```text
Enter PIN: 1234
Enter amount to withdraw: 200
Approved. New balance: $300.00
```

```text
Enter PIN: 1234
Enter amount to withdraw: 800
Insufficient balance.
```

```text
Enter PIN: 9999
Wrong PIN.
```

**ពន្យល់ (Line-by-line):**
- `final int CORRECT_PIN = 1234;` — ថេរ PIN ត្រឹមត្រូវ។ `balance` ជា `500.00`។
- `if (pin == CORRECT_PIN)` — ប្លុកខាងក្រៅ៖ ពិនិត្យ PIN។ ប្រសិនបើខុស ទៅ `else` → `Wrong PIN.`
- ក្នុងប្លុកនោះ យើងអាន `amount` (កម្មវិធីសួរតែពេល PIN ត្រូវ — ដូច្នេះរូបភាពទី ៣ មិនសួរ amount ទេ)។
- `if (amount <= balance)` — ប្លុកខាងក្នុង៖ មានលុយគ្រប់ → `balance = balance - amount;` ហើយបង្ហាញជា `printf("%.2f")` ។ បើមិនគ្រប់ → `Insufficient balance.`

**ជម្រើសមួយទៀត:** ពេលខ្លះ nested if អាចសរសេរខ្លីដោយ `&&` (ឧ. `if (pin == CORRECT_PIN && amount <= balance)`) ប៉ុន្តែបើអ្នកចង់ឱ្យសារផ្សេងគ្នាសម្រាប់ "PIN ខុស" និង "លុយមិនគ្រប់" ត្រូវប្រើ nested if។

**Common mistakes:**
- ភ្លេចបិទ `}` ឬដាក់ `else` ជាប់ `if` ខុសគូ → ប្រើ indentation ឱ្យច្បាស់ ហើយរាប់ `{` និង `}` ឱ្យស្មើគ្នា។
- Nested ជ្រៅពេក (៣-៤ កម្រិត) ពិបាកអាន → គិតពី `&&` ឬ else-if។
- សរសេរ `if (pin = CORRECT_PIN)` (ប្រើ `=`)។

---

## B5. The switch Statement (ប្រយោគ switch)

**Definition (English):** A **`switch` statement** chooses one block of code by comparing **one value** against a list of `case` values. `break` ends the switch. `default` runs when no `case` matches. If `break` is missing, execution **falls through** into the next `case`.

**ការពន្យល់ជាភាសាខ្មែរ:**
`switch` សមស្របពេលយើងមាន **តម្លៃមួយ** (ឧ. លេខម៉ឺនុយ លេខថ្ងៃ ឬអក្សរ grade) ហើយចង់ជ្រើសរើសសកម្មភាពតាម **តម្លៃពិតប្រាកដ** នីមួយៗ។
- `switch (តម្លៃ)` — តម្លៃដែលត្រូវពិនិត្យ។
- `case 1:` — បើតម្លៃស្មើ `1` ចូលបន្ទាត់នេះ។
- `break;` — **ឈប់** ហើយចេញពី switch។ បើភ្លេច `break` កម្មវិធីនឹង **ធ្លាក់ទៅ case បន្ទាប់ (fall-through)** ។
- `default:` — បើគ្មាន case ណាត្រូវ (ដូច `else` ចុងក្រោយ)។
- ដាក់ `case 6:` និង `case 7:` ជាប់គ្នាដោយគ្មាន `break` ចន្លោះ ដើម្បីឱ្យតម្លៃពីរធ្វើដូចគ្នា (ការប្រើ fall-through ដោយចេតនា)។

**ប្រភេទតម្លៃដែល switch ទទួល (ក្នុងមុខវិជ្ជានេះ):** `int` និង `char` ។ (Java ក៏ទទួល `String` ដែរ ប៉ុន្តែយើងមិនទាន់ប្រើក្នុងថ្នាក់នេះ។ `switch` មិនអាចពិនិត្យ **ចន្លោះ** (range) បានទេ ហើយ `double` មិនអនុញ្ញាតទេ — មើល I1។)

**ឧបមា (Analogy):** **ប៊ូតុងជណ្តើរយន្ត** ឬ **ម៉ាស៊ីនលក់ភេសជ្ជៈ** ៖ ចុចលេខ `3` ម៉ាស៊ីនលោតទៅទីតាំងលេខ `3` ដោយផ្ទាល់ ហើយចេញភេសជ្ជៈនោះ។ `break` ដូចជា "ចប់ហើយ ឈប់"។ ប្រសិនបើគ្មាន `break` ម៉ាស៊ីនបន្តចេញភេសជ្ជៈបន្ទាប់ទៀត!

**Syntax:**

```text
switch (value) {
    case value1:
        // code
        break;
    case value2:
        // code
        break;
    default:
        // code when no case matches
}
```

**Complete code — `SwitchDayLive.java`:**

```java
// SwitchDayLive.java - classic switch with break, default, and grouped cases
import java.util.Scanner;

public class SwitchDayLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int day = input.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend!");
                break;
            default:
                System.out.println("Invalid day number.");
        }
        input.close();
    }
}
```

**Expected output (run 1: វាយ 2 · run 2: វាយ 6 · run 3: វាយ 9):**

```text
Enter day number (1-7): 2
Tuesday
```

```text
Enter day number (1-7): 6
Weekend!
```

```text
Enter day number (1-7): 9
Invalid day number.
```

**ពន្យល់ (Line-by-line):**
- `switch (day)` — យកតម្លៃ `day` ទៅប្រៀបធៀបជាមួយ `case` នីមួយៗ។
- `case 2:` ត្រូវនឹងពេលវាយ `2` → បង្ហាញ `Tuesday` ហើយ `break` ចេញ។
- `case 6:` មិនមាន `break` ដូច្នេះធ្លាក់ទៅ `case 7:` ហើយបង្ហាញ `Weekend!` ដូចគ្នាទាំង ៦ និង ៧ (fall-through ដោយចេតនា)។
- `default:` ដំណើរការពេលវាយ `9` (មិនមាន case)។ `default` ចុងក្រោយមិនចាំបាច់ `break` ទេ។

**switch ជាមួយ char — `SwitchCharDemo.java`:**

```java
// SwitchCharDemo.java - switch can also use a char value
public class SwitchCharDemo {
    public static void main(String[] args) {
        char grade = 'B';

        switch (grade) {
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println("Good");
                break;
            case 'C':
                System.out.println("Fair");
                break;
            default:
                System.out.println("Please see your teacher");
        }
    }
}
```

```text
Good
```

តម្លៃ `char` ក្នុង `case` ប្រើសញ្ញាក្បៀសតែមួយ `'B'` (មិនមែនសញ្ញាក្រចក `"B"` ទេ)។

**កំហុស fall-through (មិនបានចេតនា):** ប្រសិនបើអ្នកភ្លេច `break` ទាំងអស់ នឹងបានលទ្ធផលច្រើន ដូចក្នុង `LogicSwitchNoBreak` (មើល I3)។

> **Teacher note (optional, not required by the syllabus):** Java 14+ also has an **arrow form** (`case 1 -> ...`) that has no fall-through. This course uses the classic form with `break`. A tested example is in `Java-Code-Examples/Week-04/extra/SwitchArrowNote.java` (output `Tuesday`); mention it in one sentence at most. A tested `switch` on a `String` is in `extra/SwitchStringNote.java`; do not teach String comparison this week.

**Common mistakes:**
- ភ្លេច `break` (fall-through ដោយអចេតនា)។
- ភ្លេច `default` ដូច្នេះតម្លៃមិនត្រឹមត្រូវ ត្រូវបានរំលងដោយស្ងាត់ៗ។
- សរសេរ `case` ដូចគ្នាពីរដង → កំហុស `duplicate case label` (I1)។
- ប្រើ `switch` សម្រាប់ចន្លោះពិន្ទុ — ត្រូវប្រើ else-if។
- ភ្លេច `:` ក្រោយ `case 1` (សរសេរ `case 1;`)។
- ដាក់ `switch (day == 2)` (boolean) — `switch` ត្រូវការតម្លៃ មិនមែនលក្ខខណ្ឌទេ។

---

## B6. Choosing a Condition for a Problem (ជ្រើសរើសលក្ខខណ្ឌឱ្យត្រូវនឹងបញ្ហា)

**Definition (English):** Choosing the right decision structure means reading the problem and matching it to `if`, `if-else`, `else-if`, nested `if` or `switch`.

**ការពន្យល់ជាភាសាខ្មែរ:** មុនសរសេរកូដ សូមសួរខ្លួនឯង ៣ សំណួរ៖ (១) តើមានប៉ុន្មានលទ្ធផល? (២) តើជាចន្លោះ (range) ឬតម្លៃពិតប្រាកដ? (៣) តើលក្ខខណ្ឌមួយត្រូវពិនិត្យបន្ទាប់ពីលក្ខខណ្ឌមួយទៀតឬទេ?

| ស្ថានភាពបញ្ហា | ទម្រង់ដែលគួរប្រើ | ឧទាហរណ៍ |
|---|---|---|
| ធ្វើអ្វីមួយ **តែពេល** លក្ខខណ្ឌពិត | `if` | បើពិន្ទុខ្វះ ប្រាប់ "ត្រូវសិក្សាបន្ថែម" |
| **ពីរ** លទ្ធផល (ត្រូវ / មិនត្រូវ) | `if-else` | PASS / FAIL, គូ / សេស |
| **ច្រើន** លទ្ធផលតាម **ចន្លោះ** (range) | `else-if` ladder | grade A-F តាមពិន្ទុ |
| លក្ខខណ្ឌទី ២ **អាស្រ័យលើ** លក្ខខណ្ឌទី ១ | nested `if` | ពិនិត្យ PIN ហើយទើបពិនិត្យលុយ |
| លក្ខខណ្ឌពីរ **ត្រូវ true ទាំងពីរ** ក្នុងពេលតែមួយ | `&&` ក្នុង `if` | `age >= 18 && hasId` |
| ជ្រើសរើសតាម **តម្លៃពិតប្រាកដ** ច្រើនតម្លៃ | `switch` | ម៉ឺនុយ 1-4, លេខថ្ងៃ 1-7, grade `'A'` |
| ការពារកំហុសមុនគណនា | `if` ពិនិត្យមុន | ពិនិត្យ `b == 0` មុនចែក |

**ការប្រើ if ដើម្បីការពារចែកនឹង 0 (បន្តពី Week 3):** ក្នុង Week 3 យើងបានដឹងថា `int` ចែក `0` បណ្តាលឱ្យកម្មវិធីគាំង។ ឥឡូវយើងអាចពិនិត្យមុនបាន៖

```java
// DivideByZeroCheck.java - use if to avoid dividing by zero
import java.util.Scanner;

public class DivideByZeroCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();

        if (b == 0) {
            System.out.println("Cannot divide by zero.");
        } else {
            System.out.println(a + " / " + b + " = " + (a / b));
        }
        input.close();
    }
}
```

**Expected output (run 1: 10 និង 2 · run 2: 10 និង 0):**

```text
Enter first number: 10
Enter second number: 2
10 / 2 = 5
```

```text
Enter first number: 10
Enter second number: 0
Cannot divide by zero.
```

ប្រៀបធៀបជាមួយកំណែគ្មានការពិនិត្យ (`RuntimeDivideByZero`) ក្នុង I2។ (Week 14 នឹងបង្ហាញវិធីគ្រប់គ្រងកំហុសដោយ `try-catch`។)

**ឧទាហរណ៍គិតជាជំហាន (Thinking steps):** "ប្រព័ន្ធដាក់ grade" → (១) លទ្ធផលច្រើន (A-F) → (២) ជាចន្លោះ → ជ្រើស `else-if` ladder → (៣) ពិនិត្យពិន្ទុត្រឹមត្រូវ (0-100) ជាមុន → ដូច្នេះមាន nested if ខាងក្រៅ។ នេះគឺជាអ្វីដែលយើងសរសេរក្នុង B7។

---

## B7. Putting it Together: Student Grading Program (កម្មវិធីដាក់ពិន្ទុនិស្សិត)

**គោលបំណង:** នេះគឺជា **ភស្តុតាងសិក្សា (syllabus evidence)** របស់ Week 4 — ប្រើចន្លោះពិន្ទុកំណត់ grade។ ក្នុងឧទាហរណ៍នេះ (មាត្រដ្ឋាននេះជាឧទាហរណ៍សម្រាប់មេរៀន មិនមែនមាត្រដ្ឋានផ្លូវការរបស់សាកលវិទ្យាល័យទេ — គ្រូអាចកែបាន)៖

| ពិន្ទុ (score) | Grade |
|---|---|
| 85 – 100 | A |
| 70 – 84 | B |
| 60 – 69 | C |
| 50 – 59 | D |
| 0 – 49 | F |
| ក្រៅ 0 – 100 | Invalid score |

**Complete code — `GradeLive.java`:**

```java
// GradeLive.java - student grading program (else-if ladder + nested validation)
import java.util.Scanner;

public class GradeLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter score (0-100): ");
        int score = input.nextInt();

        if (score >= 0 && score <= 100) {
            char grade;
            if (score >= 85) {
                grade = 'A';
            } else if (score >= 70) {
                grade = 'B';
            } else if (score >= 60) {
                grade = 'C';
            } else if (score >= 50) {
                grade = 'D';
            } else {
                grade = 'F';
            }
            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
        } else {
            System.out.println("Invalid score. Please use 0 to 100.");
        }
        input.close();
    }
}
```

**Expected output (run 1: 92 · run 2: 75 · run 3: 45 · run 4: 150):**

```text
Enter score (0-100): 92
Score: 92
Grade: A
```

```text
Enter score (0-100): 75
Score: 75
Grade: B
```

```text
Enter score (0-100): 45
Score: 45
Grade: F
```

```text
Enter score (0-100): 150
Invalid score. Please use 0 to 100.
```

**ពន្យល់ (Line-by-line):**
- `if (score >= 0 && score <= 100)` — **nested if ខាងក្រៅ**៖ ពិនិត្យថាពិន្ទុត្រឹមត្រូវមុន (ត្រូវការ `&&` ព្រោះលក្ខខណ្ឌទាំងពីរត្រូវពិត)។ បើមិនត្រូវ ទៅ `else` → `Invalid score...`។
- `char grade;` — ប្រកាសអថេរ `grade` **ដោយមិនទាន់ដាក់តម្លៃ** ។ Java ទាមទារថា **គ្រប់ផ្លូវ** ក្នុង ladder ត្រូវដាក់តម្លៃឱ្យ `grade` មុនយើងប្រើវា។ ladder របស់យើងមាន `else` ចុងក្រោយ ដូច្នេះគ្រប់ផ្លូវបានដាក់តម្លៃ។ បើអ្នកលុប `else` Java នឹងប្រាប់ `variable grade might not have been initialized` (មើល I1)។
- ladder `>= 85` → `'A'`, `>= 70` → `'B'`, `>= 60` → `'C'`, `>= 50` → `'D'`, ពុំនោះទេ → `'F'` ។ លំដាប់ពីខ្ពស់ទៅទាប។ ពិន្ទុ `92` ឈប់ត្រង់ A ។ ពិន្ទុ `75` ឆ្លងកាត់ `>= 85` (false) ហើយឈប់ត្រង់ B ។ ពិន្ទុ `45` ឆ្លងកាត់ទាំងអស់ ហើយទៅ `else` → F។
- **សាកល្បងតម្លៃព្រំដែន:** `85`, `84`, `70`, `69`, `60`, `59`, `50`, `49`, `0`, `100`, `-1`, `101`។

**Common mistakes:**
- ដាក់ ladder ខុសលំដាប់ (មើល I3)។
- ប្រើ `score > 85` ជំនួស `score >= 85` (ពិន្ទុ 85 ទទួលបាន grade ទាបជាង)។
- ភ្លេចពិនិត្យពិន្ទុក្រៅ 0-100 (ពិន្ទុ 150 នឹងបាន "A")។
- ប្រើ `||` ជំនួស `&&` ក្នុងការពិនិត្យចន្លោះ (មើល I3)។

---

# I. Troubleshooting (ការដោះស្រាយបញ្ហា)

> All messages below are real output from JDK 25 (`javac` / `java`). IntelliJ IDEA and VS Code show the same compile problems as red underlines; hover over the red text to read the message (wording can differ slightly).

## I1. Compile-time errors

| # | Message (JDK 25) | កូដមានបញ្ហា | មូលហេតុ | វិធីកែ |
|---|---|---|---|---|
| 1 | `incompatible types: int cannot be converted to boolean` | `if (score = 50)` | ប្រើ `=` ជំនួស `==` | `if (score == 50)` |
| 2 | `incompatible types: int cannot be converted to boolean` | `if (score)` | លក្ខខណ្ឌជាលេខ មិនមែន boolean | `if (score > 0)` |
| 3 | `'(' expected` + `')' expected` (២ កំហុស) | `if score >= 50 {` | ភ្លេចតង្កៀប `( )` ជុំវិញលក្ខខណ្ឌ | `if (score >= 50) {` |
| 4 | `'else' without 'if'` | `};` រួចទើប `else` | មាន `;` ក្រោយ `}` ដូច្នេះ if ចប់ហើយ | លុប `;` |
| 5 | `'else' without 'if'` + `reached end of file while parsing` | ភ្លេចបិទ `}` របស់ if | ចំនួន `{` និង `}` មិនស្មើ | ថែម `}` ឱ្យគ្រប់គូ |
| 6 | `variable result might not have been initialized` | `String result;` ដាក់តម្លៃតែក្នុង `if` | ផ្លូវ else មិនបានដាក់តម្លៃ | ដាក់តម្លៃដំបូង ឬបន្ថែម `else` |
| 7 | `cannot find symbol` + `symbol: variable result` | ប្រកាស `result` ក្នុង `{ }` ហើយប្រើក្រៅ | អថេរមើលឃើញតែក្នុងប្លុករបស់វា (scope) | ប្រកាសអថេរមុន `if` |
| 8 | `duplicate case label` | `case 1:` ពីរដង | case ដូចគ្នាពីរ | ប្តូរ ឬលុប case ដែលជាន់គ្នា |
| 9 | `primitive patterns are a preview feature and are disabled by default.` | `switch (price)` ដែល `price` ជា `double` | `switch` មិនទទួល `double` ក្នុងមុខវិជ្ជានេះ | ប្រើ `int`/`char` ឬ `if-else` |

> **ចំណាំអំពីសារ JDK 25 លើ `switch (double)`:** សារនេះនិយាយពី "preview feature" ដែលអាចធ្វើឱ្យនិស្សិតភ្ញាក់ផ្អើល។ អត្ថន័យសម្រាប់ថ្នាក់យើងគឺ៖ **កុំប្រើ `double` ក្នុង `switch`** ។ ប្រើ `if-else` ជំនួស។

**សារពិត (ជាមួយ `^` ចង្អុលកន្លែង):**

```text
ErrorAssignInIf.java:5: error: incompatible types: int cannot be converted to boolean
        if (score = 50) {
                  ^
1 error
```

```text
ErrorIntCondition.java:5: error: incompatible types: int cannot be converted to boolean
        if (score) {
            ^
1 error
```

```text
ErrorNoParens.java:5: error: '(' expected
        if score >= 50 {
          ^
ErrorNoParens.java:5: error: ')' expected
        if score >= 50 {
                      ^
2 errors
```

```text
ErrorElseWithoutIf.java:8: error: 'else' without 'if'
        else {
        ^
1 error
```

```text
ErrorMissingBrace.java:7: error: 'else' without 'if'
        else {
        ^
ErrorMissingBrace.java:11: error: reached end of file while parsing
}
 ^
2 errors
```

```text
ErrorUninitialized.java:9: error: variable result might not have been initialized
        System.out.println(result);
                           ^
1 error
```

```text
ErrorScope.java:8: error: cannot find symbol
        System.out.println(result);
                           ^
  symbol:   variable result
  location: class ErrorScope
1 error
```

```text
ErrorDuplicateCase.java:9: error: duplicate case label
            case 1:
            ^
1 error
```

```text
ErrorSwitchDouble.java:5: error: primitive patterns are a preview feature and are disabled by default.
        switch (price) {
               ^
  (use --enable-preview to enable primitive patterns)
1 error
```

> **ចំណាំអំពី `ErrorMissingBrace`:** សារចង្អុលទៅ `else` ប៉ុន្តែមូលហេតុពិតគឺ `}` បាត់ខាងលើ។ **កំហុសពិតច្រើនតែនៅមុនបន្ទាត់ដែល compiler ចង្អុល** — សូមមើលបន្ទាត់ខាងលើ។

## I2. Runtime errors (កំហុសពេល run)

| ស្ថានភាព | សារ (JDK 25) | មូលហេតុ | វិធីកែ |
|---|---|---|---|
| `int` ចែកនឹង `0` | `java.lang.ArithmeticException: / by zero` | ចែកលេខគត់នឹងសូន្យ | ពិនិត្យ `if (b == 0)` មុនចែក |
| វាយ `abc` ពេល `nextInt()` | `java.util.InputMismatchException` | ទិន្នន័យមិនត្រូវប្រភេទ (មើល Week 3 I2) | វាយលេខ (Week 14 នឹងរៀនគ្រប់គ្រង) |

សារពិតសម្រាប់ `RuntimeDivideByZero` (បញ្ចូល `10` និង `0`)៖

```text
Enter first number: 10
Enter second number: 0
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at RuntimeDivideByZero.main(RuntimeDivideByZero.java:11)
```

**ការអានសារ:** `at RuntimeDivideByZero.main(RuntimeDivideByZero.java:11)` — លេខ `11` គឺលេខបន្ទាត់ដែលមានបញ្ហា។ **ដំណោះស្រាយ:** `DivideByZeroCheck` ក្នុង B6។

## I3. Logical mistakes (កំហុសតក្កវិជ្ជា — កម្មវិធី run បាន តែលទ្ធផលខុស)

| ស្ថានភាព | កូដ | លទ្ធផលពិត | វិធីកែ |
|---|---|---|---|
| `;` ក្រោយ `if (...)` | `if (score >= 50);` (`score = 30`) | `You passed!` (ខុស!) | លុប `;` |
| ភ្លេច `{ }` | `if (score >= 50)` + ពីរបន្ទាត់ក្រោម | `Congratulations!` ត្រូវបានបង្ហាញទោះ FAIL | ដាក់ `{ }` ជានិច្ច |
| លំដាប់ ladder ខុស | `>= 50` មុន `>= 60`, `>= 70`, `>= 85` | ពិន្ទុ 95 → `Grade D` | ដាក់ពិន្ទុខ្ពស់មុន |
| `if` ដាច់ពីគ្នា ជំនួស `else-if` | បី `if` ដាច់ពីគ្នា (`score = 90`) | `Grade A`, `Grade B`, `Grade D` | ប្រើ `else if` |
| `\|\|` ជំនួស `&&` ក្នុងចន្លោះ | `score >= 0 \|\| score <= 100` (`score = 150`) | `Valid score` (ខុស!) | `score >= 0 && score <= 100` |
| ភ្លេច `break` | `switch` មិនមាន `break` (`day = 2`) | `Tuesday`, `Wednesday`, `Other day` | ដាក់ `break;` |

សារពិតទាំងអស់ (ចាប់ពីលើចុះក្រោមតាមតារាង)៖

`LogicSemicolonAfterIf` (`score = 30`):

```text
You passed!
End
```

`LogicNoBraces` (`score = 30`):

```text
Congratulations!
```

`LogicWrongOrder` (`score = 95`):

```text
Grade D
```

`LogicSeparateIfs` (`score = 90`):

```text
Grade A
Grade B
Grade D
```

`LogicOrInsteadOfAnd` (`score = 150`):

```text
Valid score
```

`LogicSwitchNoBreak` (`day = 2`):

```text
Tuesday
Wednesday
Other day
```

> កំហុសតក្កវិជ្ជាទាំងនេះ **មិនបង្ហាញសារកំហុសទេ** ។ វិធីរកឃើញ៖ សាកល្បងតម្លៃច្រើន (រួមទាំងតម្លៃព្រំដែន) ហើយប្រៀបធៀបលទ្ធផលជាមួយអ្វីដែលរំពឹង។

## I4. Habits that prevent mistakes (ទម្លាប់ល្អ)

- ដាក់ `{ }` ជានិច្ច ទោះ if មានតែមួយបន្ទាត់។
- ចូលបន្ទាត់ (indent) ៤ ដកឃ្លា ហើយបិទ `}` ឱ្យត្រឹមជួរជាមួយ `if` របស់វា។ ក្នុង IDE ទាំងពីរមានមុខងារ **Reformat code** (IntelliJ: `Ctrl+Alt+L`; VS Code: `Shift+Alt+F`) — *(shortcut keys not tested here; may differ on macOS/Linux)*។
- សួរខ្លួនឯង៖ "តើ `=` ឬ `==`?" រាល់ពេលសរសេរលក្ខខណ្ឌ។
- សាកល្បងតម្លៃព្រំដែនជានិច្ច (ឧ. 49, 50, 84, 85)។
- សរសេរ ladder ពីលក្ខខណ្ឌតឹងបំផុតទៅធូរបំផុត។

*End of Week 4 Lesson Content.* Continue with `Week-04-Teacher-Guide.md`.

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 4*
