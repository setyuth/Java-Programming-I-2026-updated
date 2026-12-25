# Week 5 — Loop Statements
### មេរៀនទី ៥ — ប្រយោគធ្វើដដែលៗ (for, while, do-while, break, continue)

**COMP 3151 | Java Programming I | JDK 25 LTS + IntelliJ IDEA or VS Code | 60 minutes**

> **Status: Approved by the instructor (25 December 2026).**
> Programs were compiled with `javac --release 25` and run on OpenJDK 25; outputs and messages are copied from those runs. IDE menus and shortcuts were not tested.
> **Scope:** Weeks 1–4 plus loops. No arrays, own methods, classes, `try-catch` or String comparison.

---

# A. Lesson Overview

| Item | Detail |
|---|---|
| Week / Title | Week 5 — Loop Statements |
| Syllabus topics | Why repetition is useful; `for`; `while`; `do-while`; loop counters and conditions; `break` and `continue`; avoiding infinite loops |
| Syllabus evidence | Generate multiplication tables and calculate a sum from 1 to N |
| Course outcome | Outcome 3: use conditional statements and loops to control program execution |
| Prerequisites | Variables (Week 2); operators, `+=`, `++`, `Scanner`, `printf` (Week 3); `if`, `switch`, boolean expressions (Week 4) |
| Materials | JDK 25, IntelliJ IDEA or VS Code, slides, worksheet, code in `Java-Code-Examples/Week-05/`, Moodle access |

**ការពិពណ៌នាមេរៀន:** ក្នុង Week 4 កម្មវិធីអាចសម្រេចចិត្ត ប៉ុន្តែបន្ទាត់នីមួយៗដំណើរការយ៉ាងច្រើនមួយដង។ ថ្ងៃនេះយើងប្រើ **loop** ដើម្បីឱ្យកម្មវិធីធ្វើការងារដដែលៗ ដោយសរសេរកូដតែម្តង។

**គោលបំណង (Learning objectives):** នៅចុងម៉ោង និស្សិតអាច៖
1. ពន្យល់ថាហេតុអ្វីត្រូវប្រើ loop។
2. សរសេរ `for`, `while` និង `do-while`។
3. ប្រើ loop counter និង condition បានត្រឹមត្រូវ។
4. ប្រើ `break` និង `continue`។
5. រក និងកែ infinite loop ព្រមទាំងបញ្ឈប់កម្មវិធីបាន។
6. បង្កើតតារាងគុណ និងគណនាផលបូកពី 1 ដល់ N។

**Expected learning outcomes:** each student runs a multiplication table (Exercise 1) and a sum from 1 to N (Exercise 2), and can say which of the three loops fits a problem.

---

# B. Detailed Lesson Content

## B1. Why Repetition is Useful (ហេតុអ្វីត្រូវធ្វើដដែលៗ)

**Definition:** A **loop** repeats a block of code while a condition is `true`. One round is called an **iteration**.

**ការពន្យល់:** បើចង់បង្ហាញសារ ១០០ ដង យើងមិនចាំបាច់សរសេរ ១០០ បន្ទាត់ទេ។ យើងសរសេរម្តង ហើយប្រាប់ Java ថាត្រូវធ្វើប៉ុន្មានដង (repetition)។

**ឧបមា:** រត់ជុំទីលាន ៥ ជុំ៖ អ្នករាប់ជុំ ហើយឈប់ពេលគ្រប់ ៥។

**Syntax (simplest idea):** `repeat while (condition) { statements }`

**Complete code — `WhyLoopDemo.java`:**

```java
// WhyLoopDemo.java - the same work without and with a loop
public class WhyLoopDemo {
    public static void main(String[] args) {
        // Without a loop: one line for every message
        System.out.println("Practice Java!");
        System.out.println("Practice Java!");
        System.out.println("Practice Java!");

        System.out.println("--- with a loop ---");

        // With a loop: write the line once
        for (int i = 1; i <= 3; i++) {
            System.out.println("Practice Java!");
        }
    }
}
```

**Expected output:**

```text
Practice Java!
Practice Java!
Practice Java!
--- with a loop ---
Practice Java!
Practice Java!
Practice Java!
```

**Line-by-line:** បីបន្ទាត់ដំបូងសរសេរដដែលៗដោយដៃ។ `for` ខាងក្រោមធ្វើការដូចគ្នា ហើយបើចង់បាន ១០០ ដង គ្រាន់តែប្តូរ `3` ជា `100`។

**Common mistakes:** ចម្លងបន្ទាត់ដដែលៗជំនួស loop; ដាក់បន្ទាត់ដែលគួរធ្វើតែម្តង (ដូចជា ចំណងជើង) ក្នុង loop។

## B2. The for Loop, Counters and Conditions

**Definition:** A **`for` loop** puts the start, the condition and the update of a **loop counter** on one line. It fits when the number of repetitions is known.

**ការពន្យល់:** `for` មានបីផ្នែក បំបែកដោយ `;`៖
- **initialization** (`int i = 1`) ធ្វើតែម្តងនៅដើម
- **condition** (`i <= 5`) ពិនិត្យមុនរាល់ជុំ បើ `false` គឺចេញពី loop
- **update** (`i++`) ធ្វើក្រោយរាល់ជុំ

**ឧបមា:** ឡើងកាំជណ្តើរ៖ ចាប់ផ្តើមកាំទី ១ ឡើងម្តងមួយ រហូតដល់កាំទី ៥។

**Syntax:**

```text
for (initialization; condition; update) {
    // body
}
```

**Complete code — `ForDemo.java`:**

```java
// ForDemo.java - for loops that count up, count down and skip
public class ForDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 2; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
```

**Expected output:**

```text
1 2 3 4 5 
5 4 3 2 1 
2 4 6 8 10
```

**Line-by-line:** loop ទី ១ រាប់ឡើង; ទី ២ ប្រើ `i--` រាប់ចុះ; ទី ៣ ប្រើ `i += 2` រំលងម្តងពីរ។ `System.out.println();` ចុះបន្ទាត់ក្រោយ loop។

**Trace (loop ទី ១):**

| i | i <= 5 | Action |
|---|---|---|
| 1 | true | print 1, i becomes 2 |
| 2–5 | true | print i, then add 1 |
| 6 | false | leave the loop |

**Common mistakes:** ប្រើ `,` ជំនួស `;`; `<` ជំនួស `<=` (off-by-one); ប្រើ `i` ក្រៅ loop (scope); ដាក់ `;` ក្រោយ `for (...)`។

### Multiplication table of one number (តារាងគុណ)

**Complete code — `TableLive.java`:**

```java
// TableLive.java - multiplication table of one number
import java.util.Scanner;

public class TableLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        input.close();
    }
}
```

**Expected output:**

```text
Enter a number: 7
7 x 1 = 7
7 x 2 = 14
7 x 3 = 21
7 x 4 = 28
7 x 5 = 35
7 x 6 = 42
7 x 7 = 49
7 x 8 = 56
7 x 9 = 63
7 x 10 = 70
```

**ពន្យល់:** `number` មិនប្តូរ; `i` ប្តូរពី 1 ដល់ 10។ តង្កៀប `(number * i)` ធ្វើឱ្យគុណមុនភ្ជាប់ជាអក្សរ។

### Sum from 1 to N (ផលបូក)

**Complete code — `SumLive.java`:**

```java
// SumLive.java - sum of the numbers from 1 to N
import java.util.Scanner;

public class SumLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = input.nextInt();

        int sum = 0;                 // start before the loop
        for (int i = 1; i <= n; i++) {
            sum += i;                // add the current number
        }

        System.out.println("Sum from 1 to " + n + " = " + sum);
        input.close();
    }
}
```

**Expected output:**

```text
Enter N: 5
Sum from 1 to 5 = 15
```

```text
Enter N: 100
Sum from 1 to 100 = 5050
```

**ពន្យល់:** `sum` ជា **accumulator** (ប្រអប់បូកបន្ត) ឧបមាដូចកូនជ្រូកសន្សំ។ ត្រូវប្រកាស និងដាក់ `0` **មុន** loop។ `sum += i;` ស្មើនឹង `sum = sum + i;`។ សម្រាប់ N=5៖ 1, 3, 6, 10, 15។ បើ N ធំខ្លាំង ផលបូកអាចលើសទំហំ `int`។

## B3. The while Loop

**Definition:** A **`while` loop** checks the condition first and repeats while it is `true`. It fits when the number of repetitions is **not** known in advance.

**ការពន្យល់:** យើងមិនដឹងថាអ្នកប្រើនឹងបញ្ចូលពិន្ទុប៉ុន្មាន។ គាត់វាយ `-1` ដើម្បីឈប់។ តម្លៃពិសេសនេះហៅថា **sentinel value**។

**ឧបមា:** ដួសបាយ **ខណៈដែល** នៅឃ្លាន។ បើមិនឃ្លានតាំងពីដំបូង ក៏មិនដួសសោះ។

**Syntax:**

```text
while (condition) {
    // body, including something that changes the condition
}
```

**Complete code — `WhileDemo.java`:**

```java
// WhileDemo.java - read marks until the user types -1
import java.util.Scanner;

public class WhileDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int total = 0;
        int count = 0;

        System.out.print("Enter a mark (-1 to stop): ");
        int mark = input.nextInt();

        while (mark != -1) {
            total += mark;
            count++;
            System.out.print("Enter a mark (-1 to stop): ");
            mark = input.nextInt();      // update: read the next value
        }

        System.out.println("Marks entered: " + count);
        System.out.println("Total: " + total);
        input.close();
    }
}
```

**Expected output:**

```text
Enter a mark (-1 to stop): 80
Enter a mark (-1 to stop): 65
Enter a mark (-1 to stop): 90
Enter a mark (-1 to stop): -1
Marks entered: 3
Total: 235
```

```text
Enter a mark (-1 to stop): -1
Marks entered: 0
Total: 0
```

**Line-by-line:** អានតម្លៃទី ១ មុន loop → ពិនិត្យ `mark != -1` → បូក និងរាប់ → អានតម្លៃបន្ទាប់ (update)។ Run ទី ២ បង្ហាញថា `while` អាចដំណើរការ **0 ដង**។

**Common mistakes:** ភ្លេច update (infinite loop); បូក `-1` ចូលផលបូក ព្រោះអានមុនបូកខុសលំដាប់។

## B4. The do-while Loop

**Definition:** A **`do-while` loop** runs the body first, then checks the condition. The body runs **at least once**.

**ការពន្យល់:** សមស្របសម្រាប់សួរព័ត៌មានឡើងវិញ (input validation) និងម៉ឺនុយ ព្រោះត្រូវសួរយ៉ាងហោចណាស់ម្តង។

**ឧបមា:** ភ្លក់សម្លជាមុន ហើយទើបសម្រេចថាថែមអំបិលទៀតឬទេ។

**Syntax:**

```text
do {
    // body
} while (condition);
```

**Complete code — `DoWhileDemo.java`:**

```java
// DoWhileDemo.java - ask again until the score is valid
import java.util.Scanner;

public class DoWhileDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int score;

        do {
            System.out.print("Enter score (0-100): ");
            score = input.nextInt();
        } while (score < 0 || score > 100);

        System.out.println("Accepted score: " + score);
        input.close();
    }
}
```

**Expected output:**

```text
Enter score (0-100): 150
Enter score (0-100): -5
Enter score (0-100): 88
Accepted score: 88
```

**Line-by-line:** `int score;` ត្រូវប្រកាស **ក្រៅ** `do` ព្រោះ condition ក៏ប្រើវា។ loop ធ្វើម្តងទៀតពេលពិន្ទុ **ខុស** (`< 0 || > 100`)។ មាន `;` ក្រោយ `while (...)`។ (បើវាយអក្សរ កម្មវិធីនៅតែគាំង; Week 14 នឹងដោះស្រាយ។)

**while ទល់នឹង do-while:**

**Complete code — `WhileVsDoWhile.java`:**

```java
// WhileVsDoWhile.java - condition first or body first
public class WhileVsDoWhile {
    public static void main(String[] args) {
        int x = 10;

        while (x < 5) {
            System.out.println("while body");
        }

        do {
            System.out.println("do-while body");
        } while (x < 5);
    }
}
```

**Expected output:**

```text
do-while body
```

**Common mistakes:** ភ្លេច `;`; ប្រកាសអថេរក្នុង `do`; សរសេរ condition ផ្ទុយ (ដាក់ condition នៃតម្លៃត្រូវ)។

### Menu with do-while and switch

**Complete code — `MenuLive.java`:**

```java
// MenuLive.java - a menu that repeats until the user chooses 0
import java.util.Scanner;

public class MenuLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice;

        do {
            System.out.println("1) Hello  2) Java version  0) Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Hello, student!");
                    break;               // leaves the switch only
                case 2:
                    System.out.println("We use JDK 25.");
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Unknown choice.");
            }
        } while (choice != 0);
        input.close();
    }
}
```

**Expected output:**

```text
1) Hello  2) Java version  0) Exit
Choose: 1
Hello, student!
1) Hello  2) Java version  0) Exit
Choose: 9
Unknown choice.
1) Hello  2) Java version  0) Exit
Choose: 2
We use JDK 25.
1) Hello  2) Java version  0) Exit
Choose: 0
Goodbye!
```

**សំខាន់:** `break` ក្នុង `switch` ចេញតែពី `switch` ប៉ុណ្ណោះ មិនចេញពី loop ទេ។ loop ឈប់ព្រោះ condition `choice != 0` ក្លាយជា `false`។

## B5. break and continue

**Definition:** **`break`** leaves the loop at once. **`continue`** skips the rest of the current iteration and goes to the next one.

**ការពន្យល់:** `break` = ឈប់ទាំងអស់។ `continue` = រំលងជុំនេះ តែបន្ត loop។

**ឧបមា:** ស្តាប់បញ្ជីចម្រៀង៖ `continue` = ចុច skip មួយបទ; `break` = បិទកម្មវិធីចាក់។

**Syntax:** `if (condition) { break; }` / `if (condition) { continue; }`

**Complete code — `BreakContinueDemo.java`:**

```java
// BreakContinueDemo.java - break leaves the loop, continue skips one round
public class BreakContinueDemo {
    public static void main(String[] args) {
        System.out.print("break:    ");
        for (int i = 1; i <= 8; i++) {
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("continue: ");
        for (int i = 1; i <= 8; i++) {
            if (i == 5) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
```

**Expected output:**

```text
break:    1 2 3 4 
continue: 1 2 3 4 6 7 8
```

**Line-by-line:** ពេល `i == 5`, `break` ចេញពី loop ដូច្នេះឃើញត្រឹម 4; `continue` រំលងតែ 5 ហើយ update `i++` នៅតែដំណើរការ។

**Common mistakes:** ក្នុង `while` ដាក់ `continue` មុន `i++` (update ត្រូវបានរំលង → infinite loop); ប្រើ `break` ច្រើនពេកជំនួស condition ច្បាស់។

## B6. Avoiding Infinite Loops (ជៀសវាង loop មិនចេះចប់)

**Definition:** An **infinite loop** never ends because its condition never becomes `false`.

**ឧបមា:** ដើរជុំរង្វង់មូលដោយគ្មានចំណុចឈប់។

**Syntax that causes it:** `while (true) { }` with no `break`, or a condition that the update never changes.

**Complete code — `InfiniteNoUpdate.java`:**

```java
// InfiniteNoUpdate.java - WRONG: i never changes
public class InfiniteNoUpdate {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            System.out.println("i = " + i);
            // missing: i++;
        }
    }
}
```

**Expected output:**

```text
i = 1
i = 1
i = 1
i = 1
i = 1
```

*(Only the first 5 lines are shown; the program never stops by itself.)*

**បញ្ឈប់កម្មវិធី (Stop a running program):**

| IDE | Steps |
|---|---|
| IntelliJ IDEA | ចុចប៊ូតុង **Stop** (ការ៉េក្រហម) ក្នុង Run window ឬ toolbar (Windows/Linux: `Ctrl+F2`; macOS: `⌘F2`) |
| VS Code | ចុចក្នុង **Terminal** ហើយចុច `Ctrl+C` (macOS ក៏ `Ctrl+C`); បើកំពុង Debug ចុច **Stop** (`Shift+F5`) |

*IDE buttons and shortcuts were not tested; check them on your machine before class.*

**Checklist មុន run:** (1) counter មានតម្លៃដំបូង? (2) condition អាចក្លាយជា `false`? (3) update ធ្វើឱ្យខិតទៅរកចំណុចឈប់?

**Common mistakes:** ភ្លេច `i++`; update ខុសទិស; `;` ក្រោយ `while (...)`; ប្រើ `!=` ហើយ counter លោតរំលងតម្លៃឈប់។

## B7. Nested Loop: Full Multiplication Tables (extension)

> **Note to instructor:** this is the only nested loop this week. The required exercises do not need it.

**Definition:** A **nested loop** is a loop inside another loop. For **each** round of the outer loop, the inner loop runs completely.

**ឧបមា:** នាឡិកា៖ ទ្រនិចនាទីវិលគ្រប់មួយជុំ ទើបទ្រនិចម៉ោងរំកិលមួយ។

**Syntax:**

```text
for (outer...) {
    for (inner...) {
    }
}
```

**Complete code — `NestedTablesDemo.java`:**

```java
// NestedTablesDemo.java - a loop inside a loop: tables of 2 to 4
public class NestedTablesDemo {
    public static void main(String[] args) {
        for (int number = 2; number <= 4; number++) {      // outer loop
            System.out.println("Table of " + number);
            for (int i = 1; i <= 3; i++) {                 // inner loop
                System.out.println("  " + number + " x " + i + " = " + (number * i));
            }
        }
    }
}
```

**Expected output:**

```text
Table of 2
  2 x 1 = 2
  2 x 2 = 4
  2 x 3 = 6
Table of 3
  3 x 1 = 3
  3 x 2 = 6
  3 x 3 = 9
Table of 4
  4 x 1 = 4
  4 x 2 = 8
  4 x 3 = 12
```

**Line-by-line:** outer `number` = 2, 3, 4; inner `i` = 1, 2, 3 សម្រាប់ `number` នីមួយៗ; សរុប 3 × 3 = 9 បន្ទាត់លទ្ធផលគុណ។

**Common mistakes:** ប្រើ `i` ទាំងពីរ loop (compile error); ដាក់ចំណងជើងក្នុង inner loop។

## B8. Which Loop? (ជ្រើស loop ណា)

| Situation | Loop |
|---|---|
| ដឹងចំនួនជុំ (1 to N, table) | `for` |
| មិនដឹងចំនួនជុំ អាចជា 0 ដង (sentinel) | `while` |
| ត្រូវធ្វើយ៉ាងហោចណាស់ម្តង (menu, validation) | `do-while` |

---

# I. Troubleshooting

## I1. Compile-time errors (real JDK 25 messages)

`for` ប្រើ `,` ជំនួស `;` → ប្រើ `;`
```text
ErrorForCommas.java:4: error: ';' expected
        for (int i = 1, i <= 5, i++) {
                         ^
ErrorForCommas.java:4: error: illegal start of expression
        for (int i = 1, i <= 5, i++) {
                          ^
ErrorForCommas.java:4: error: ';' expected
        for (int i = 1, i <= 5, i++) {
                              ^
3 errors
```

ប្រើ counter ក្រៅ loop → ប្រកាស `int i;` មុន loop
```text
ErrorCounterScope.java:7: error: cannot find symbol
        System.out.println("Last: " + i);
                                      ^
  symbol:   variable i
  location: class ErrorCounterScope
1 error
```

ភ្លេច `;` ក្រោយ do-while
```text
ErrorDoWhileSemicolon.java:7: error: ';' expected
        } while (i <= 5)
                        ^
1 error
```

`sum` គ្មានតម្លៃដំបូង → `int sum = 0;`
```text
ErrorSumNotStarted.java:6: error: variable sum might not have been initialized
            sum += i;
            ^
1 error
```

មានកូដក្រោយ `while (true)` ដែលគ្មាន `break`
```text
ErrorUnreachable.java:7: error: unreachable statement
        System.out.println("never");
        ^
1 error
```

## I2. Runtime problems

- **Infinite loop** មិនបង្ហាញសារកំហុសទេ។ បញ្ឈប់កម្មវិធី (B6) រួចពិនិត្យ condition និង update។
- វាយអក្សរពេល `nextInt()` → `java.util.InputMismatchException`។ វាយលេខ។

## I3. Logic errors (run បាន តែខុស)

| Problem | Real output | Fix |
|---|---|---|
| `i < 5` ជំនួស `i <= 5` | `Sum from 1 to 5 = 10` | `i <= 5` |
| `;` ក្រោយ `for (...)` | `i = 6` | លុប `;` |
| `int sum = 0;` ក្នុង loop (N=3) | prints 1, 2, 3 (not 6) | ប្រកាស `sum` មុន loop |

`i--` ជំនួស `i++` (first 5 lines, never ends):

```text
i = 1
i = 0
i = -1
i = -2
i = -3
```

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 5*
