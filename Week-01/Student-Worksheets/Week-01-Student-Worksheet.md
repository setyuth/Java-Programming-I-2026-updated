# Week 1 Student Worksheet — Introduction to Java Programming
### សន្លឹកកិច្ចការសិស្ស — មេរៀនទី ១

**COMP 3151 | Java Programming I**

**ឈ្មោះ (Name):** ______________________  **អត្តលេខ (Student ID):** ______________  **កាលបរិច្ឆេទ (Date):** ____________

> This worksheet is **student-facing**. It contains no answers. Instructor solutions are in `Teacher-Answer-Keys/Week-01-Answer-Key.md`.
>
> **Status: REVISION 2 — DRAFT for instructor review.** Homework is now an online Moodle quiz. All expected outputs below were produced by running the reference solutions on JDK 25.

---

## សេចក្តីណែនាំ (Instructions)

- វាយកូដដោយដៃខ្លួនឯង (កុំ copy-paste) ដើម្បីឱ្យចេះសរសេរ។
- ប្រើឈ្មោះ class និងឈ្មោះឯកសារតាមដែលកំណត់។ ឈ្មោះឯកសារត្រូវដូចឈ្មោះ class។
- សម្រាប់ Week 1 សូមបង្ហាញតែ **អក្សរអង់គ្លេស** ក្នុងលទ្ធផល (output)។
- ប្រសិនបើមានកំហុស សូមអានសារកំហុសទីមួយ៖ **ឈ្មោះឯកសារ → លេខបន្ទាត់ → សារ → `^`**។
- អ្នកអាចប្រើ **IntelliJ IDEA ឬ VS Code** (IDE មួយណាក៏បាន)។
- ប្រើតែអ្វីដែលបានរៀនក្នុង Week 1៖ `System.out.println`, `System.out.print`, comment (`//`, `/* */`)។

---

## Quick Reference (ក្រដាសជំនួយ)

**Template សម្រាប់កម្មវិធី Java:**

```java
public class ClassName {
    public static void main(String[] args) {
        // your statements here
    }
}
```

| ត្រូវចាំ | |
|---|---|
| ឈ្មោះឯកសារ = ឈ្មោះ class + `.java` | `StudentCard` → `StudentCard.java` |
| ប្រយោគបញ្ជាបញ្ចប់ដោយ `;` | `System.out.println("Hi");` |
| អត្ថបទនៅក្នុង `" "` | `"Hello"` |
| `println` = ចុះបន្ទាត់ · `print` = មិនចុះបន្ទាត់ | |
| `println();` = បន្ទាត់ទទេ | |
| ប្រកាន់អក្សរធំ-តូច (case-sensitive) | `System` ≠ `system` |
| Comment | `// ខ្លី` · `/* វែង */` |
| Run ក្នុង IDE | IntelliJ: ចុច ▶ ក្បែរ `main` ឬ `Shift+F10` · VS Code: ចុច ▶ Run Java ឬ Run លើ `main` |

---

# PART 1 — Exercises (លំហាត់)

## Exercise 1 (Easy): Self Introduction — ណែនាំខ្លួនឯង

**Problem statement:** Write a Java program that introduces yourself using four lines of text.

**Requirements:**
1. Class name: `SelfIntroduction` (file name: `SelfIntroduction.java`).
2. Use `System.out.println` to print **exactly 4 lines**.
3. Line 1 must contain your own name.
4. Do not use anything except `System.out.println`.

**Hints:**
- ចាប់ផ្តើមពីរចនាសម្ព័ន្ធដូច `HelloWorld` (class + `main`)។
- ១ បន្ទាត់ក្នុងលទ្ធផល = ១ `System.out.println(...)`។
- កុំភ្លេច `;` នៅចុងគ្រប់បន្ទាត់ និង `" "` ជុំវិញអត្ថបទ។

**Input:** none (this program does not read anything from the keyboard).

**Expected output** (use your own name on line 1; the other lines should match):

```text
Hello! My name is Sok Dara.
I am a student in COMP 3151.
I am learning Java Programming I.
This is my first Java program!
```

**Expected behavior:** the program compiles without errors and prints four separate lines in this order.

---

## Exercise 2 (Normal): Student Card — កាតសិស្ស

**Problem statement:** Write a program that prints a framed student card. Use `print` for each label and `println` for each value.

**Requirements:**
1. Class name: `StudentCard` (file name: `StudentCard.java`).
2. The top line and the bottom line are 30 equal signs (`=`).
3. The title `STUDENT CARD` is printed with 9 spaces before it.
4. Each of the three data lines must be produced with **two statements**: `System.out.print("Label : ");` then `System.out.println("Value");`.
5. Keep the labels aligned exactly as shown (`Name    : `, `Course  : `, `Subject : `).
6. Use your own name for the `Name` line.

**Hints:**
- ដកឃ្លា (space) ក្នុងអត្ថបទក៏ត្រូវរាប់ដែរ។ អក្សរ `"Name    : "` មានដកឃ្លា ៤ មុនសញ្ញា `:`។
- សាកល្បងបោះពុម្ពបន្ទាត់ `=` មុន ហើយរាប់ឱ្យបាន ៣០។
- ប្រសិនបើអក្សរជាប់គ្នា សូមពិនិត្យថាអ្នកប្រើ `print` ឬ `println` ត្រូវកន្លែងទេ។

**Input:** none.

**Expected output** (use your own name on the `Name` line):

```text
==============================
         STUDENT CARD
==============================
Name    : Sok Dara
Course  : COMP 3151
Subject : Java Programming I
==============================
```

**Expected behavior:** 7 lines are printed; the colons line up; the values appear on the same lines as their labels.

---

## Exercise 3 (Optional Challenge): Star Tree — ដើមឈើផ្កាយ

> This exercise is **optional**. Try it if you finish Exercises 1 and 2 early, or at home.

**Problem statement:** Draw a tree with stars and print a caption that contains quotation marks.

**Requirements:**
1. Class name: `TreePicture` (file name: `TreePicture.java`).
2. Print 5 rows of stars with 1, 3, 5, 7 and 9 stars, centered like a triangle.
3. Print the trunk `|||` under the tree.
4. Print one empty line.
5. Print the caption so that the quotation marks appear in the output: `Caption: "Java is fun!"`.

**Hints:**
- ដើម្បីបង្ហាញសញ្ញាក្រចកពីរ `"` ក្នុងលទ្ធផល សូមសរសេរ `\"` ក្នុងអត្ថបទ។ ឧទាហរណ៍៖ `"He said \"Hi\""` បង្ហាញ `He said "Hi"`។
- ជួរទីមួយមានដកឃ្លា ៤ មុន `*`។ ជួរក្រោយៗ ដកឃ្លាតិចទៅៗ។
- ដើម (trunk) មានដកឃ្លា ៣ មុន `|||`។
- បន្ទាត់ទទេសម្រាប់បង្កើតដោយ `System.out.println();`។

**Input:** none.

**Expected output:**

```text
    *
   ***
  *****
 *******
*********
   |||

Caption: "Java is fun!"
```

**Expected behavior:** the shape looks like a tree; the caption shows the quotation marks.

---

# PART 2 — Knowledge Assessment (ការវាយតម្លៃចំណេះដឹង)

Answer these 5 questions. (Q1, Q2 and Q4 will be asked in class.)

**Q1 (Multiple choice).** តើឧបករណ៍មួយណាបកប្រែឯកសារ `.java` ទៅជា bytecode (`.class`)?

- A. `java`
- B. `javac`
- C. JVM
- D. IntelliJ IDEA

**Q2 (Multiple choice).** ឯកសារមួយមានកូដ `public class Greeting { ... }`។ តើឈ្មោះឯកសារត្រូវជាអ្វី?

- A. `greeting.java`
- B. `Greeting.txt`
- C. `Greeting.java`
- D. `Main.java`

**Q3 (Short answer).** ពន្យល់ភាពខុសគ្នារវាង **JDK** និង **JVM** ក្នុង ១-២ ប្រយោគ។

**Q4 (Code reading).** តើកម្មវិធីនេះបង្ហាញលទ្ធផលអ្វី? សូមសរសេរលទ្ធផលពិតប្រាកដ (រួមទាំងចំនួនបន្ទាត់)។

```java
public class Q4 {
    public static void main(String[] args) {
        System.out.print("Java ");
        System.out.println("is");
        System.out.print("fun");
        System.out.println("!");
    }
}
```

**Q5 (Find the error).** កូដខាងក្រោមមានកំហុសមួយ។ តើកំហុសជាអ្វី ហើយត្រូវកែយ៉ាងដូចម្តេច? តើ compiler នឹងបង្ហាញសារអ្វី (ប្រហែល)?

```java
public class Test {
    public static void main(String[] args) {
        System.out.println("Hi")
    }
}
```

---

# PART 3 — Homework (កិច្ចការផ្ទះ): Online Multiple-Choice Quiz

**Where:** e-learning system (Moodle) → course **Java Programming I** → **Week 1 Homework Quiz**.

**About the quiz**
- 12 multiple-choice questions. Each question has **one** correct answer.
- Some questions show short Java code. Read the code carefully, line by line.
- Deadline, number of attempts and time limit: as set by your instructor in the e-learning system.
- Do the quiz **by yourself**. You may use your IDE to test small programs, but you must understand your answers.
- The weekly quizzes are part of **Assignments and Homework (30% of the course grade)**.

**Study checklist (what the quiz covers)**
- [ ] តួនាទីរបស់ JDK, JVM និង `javac`
- [ ] លំដាប់ compile-and-run: `.java` → `javac` → `.class` → JVM
- [ ] ពាក្យបញ្ជា `javac` និង `java` ក្នុង command line
- [ ] ឈ្មោះឯកសារ = ឈ្មោះ `public class` + `.java`
- [ ] `main` method និងរចនាសម្ព័ន្ធកម្មវិធី
- [ ] `print`, `println` និង `println();`
- [ ] Comment (`//`, `/* */`) និងការ comment out
- [ ] ក្បួនដាក់ឈ្មោះ class (PascalCase)
- [ ] ការអានសារកំហុស (error message) និង Java ប្រកាន់អក្សរធំ-តូច

**Tip:** ធ្វើលំហាត់ 1 និង 2 និងសំណួរ Part 2 ឱ្យចប់មុន ដើម្បីរៀបចំខ្លួនសម្រាប់ quiz។

---

*End of Student Worksheet. Next week: Variables and Data Types.*

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 1*
