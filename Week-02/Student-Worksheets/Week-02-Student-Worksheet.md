# Week 2 Student Worksheet — Variables and Data Types
### សន្លឹកកិច្ចការសិស្ស — មេរៀនទី ២

**COMP 3151 | Java Programming I**

**ឈ្មោះ (Name):** ______________________  **អត្តលេខ (Student ID):** ______________  **កាលបរិច្ឆេទ (Date):** ____________

> This worksheet is **student-facing**. It contains no answers. Instructor solutions are in `Teacher-Answer-Keys/Week-02-Answer-Key.md`.
>
> **Status: DRAFT for instructor review.** All expected outputs below were produced by running the reference solutions on JDK 25.

---

## សេចក្តីណែនាំ (Instructions)

- វាយកូដដោយដៃខ្លួនឯង (កុំ copy-paste) ដើម្បីឱ្យចេះសរសេរ។
- ឈ្មោះឯកសារត្រូវដូចឈ្មោះ class (ដូច Week 1)។
- បង្ហាញតែ **អក្សរអង់គ្លេស** ក្នុងលទ្ធផល (output)។
- ប្រសិនបើមានកំហុស សូមអានសារកំហុសទីមួយ៖ **ឈ្មោះឯកសារ → លេខបន្ទាត់ → សារ → `^`**។
- អ្នកអាចប្រើ **IntelliJ IDEA ឬ VS Code**។
- **កម្មវិធីទាំងអស់ប្រើតម្លៃដែលសរសេរក្នុងកូដ (hard-coded) ប៉ុណ្ណោះ។** មិនទាន់អានពីក្តារចុច ឬគណនាដោយ `+ - * /` ទេ (Week 3)។ ប្រើ `+` តែដើម្បីភ្ជាប់អត្ថបទជាមួយអថេរ។

---

## Quick Reference (ក្រដាសជំនួយ)

| ប្រភេទ (Type) | ទុកអ្វី | ឧទាហរណ៍ |
|---|---|---|
| `int` | លេខគត់ | `int age = 20;` |
| `double` | លេខទសភាគ | `double gpa = 3.75;` |
| `char` | តួអក្សរតែមួយ — **ក្រចកតែមួយ** | `char grade = 'A';` |
| `boolean` | `true` ឬ `false` | `boolean isEnrolled = true;` |
| `String` | អត្ថបទ — **ក្រចកពីរ** (S ធំ) | `String name = "Dara";` |

| ត្រូវចាំ | ឧទាហរណ៍ |
|---|---|
| ប្រកាស + កំណត់តម្លៃ | `int score = 70;` |
| ប្តូរតម្លៃ (មិនសរសេរប្រភេទម្តងទៀត) | `score = 85;` |
| ថេរ (constant) | `final int MAX_SCORE = 100;` |
| ឈ្មោះអថេរ = camelCase | `studentName`, `isEnrolled` |
| ឈ្មោះថេរ = UPPER_SNAKE_CASE | `MAX_SCORE` |
| បង្ហាញស្លាក + តម្លៃ | `System.out.println("Age: " + age);` |
| ឈ្មោះអថេរ **គ្មានក្រចក** | `println(age)` បង្ហាញតម្លៃ · `println("age")` បង្ហាញពាក្យ age |

---

# PART 1 — Exercises (លំហាត់)

## Exercise 1 (Easy): Favorite Things — របស់ដែលខ្ញុំចូលចិត្ត

**Problem statement:** Write a program that stores three favorite things in variables of three different types and prints them with labels.

**Requirements:**
1. Class name: `FavoriteThings` (file name: `FavoriteThings.java`).
2. Declare exactly three variables: one `String` (a favorite food), one `int` (a lucky number), one `boolean` (whether you like Java).
3. Use meaningful camelCase names.
4. Print three lines using `+` to join the label and the variable.
5. Use hard-coded values (no keyboard input).

**Hints:**
- ប្រើ `String favoriteFood = "...";` សម្រាប់អត្ថបទ (ក្រចកពីរ)។
- `boolean` ទទួលតែ `true` ឬ `false` (គ្មានក្រចក)។
- ដកឃ្លាក្រោយសញ្ញា `:` ក្នុងស្លាក៖ `"Lucky number: "`។

**Input:** none.

**Expected output** (your own values are fine; the labels should match):

```text
Favorite food: Fried rice
Lucky number: 7
Likes Java: true
```

**Expected behavior:** the program compiles without errors and prints three lines, each with a label and the value of its variable.

---

## Exercise 2 (Normal): Student Profile — ប្រវត្តិរូបនិស្សិត

**Problem statement:** Write a student profile program. This is the evidence activity from the syllabus: *use suitable data types*.

**Requirements:**
1. Class name: `StudentProfile` (file name: `StudentProfile.java`).
2. Declare **one constant** with `final` for the university name (`UPPER_SNAKE_CASE`).
3. Declare **six variables** of suitable types: full name, student ID, age, GPA, grade letter, and whether the student has a scholarship.
   - Use each of `String`, `int`, `double`, `char` and `boolean` at least once.
4. Print the profile in the framed layout shown below (labels aligned).
5. Use your own information (or the sample values).

**Hints:**
- GPA មានចំណុចទសភាគ → `double`។ Grade ជាតួអក្សរតែមួយ → `char` ដោយក្រចកតែមួយ `'B'`។
- Student ID ជាលេខគត់ → `int`។ Scholarship ជា `true`/`false` → `boolean`។
- ស្លាកត្រូវតម្រឹម៖ `"Name       : "` មានដកឃ្លាគ្រប់គ្រាន់ ដើម្បីឱ្យសញ្ញា `:` នៅជួរតែមួយ។
- ប្រសិនបើអ្នកធ្លាប់មើល `BookInfo` ក្នុងថ្នាក់ សូមប្រើរចនាសម្ព័ន្ធដូចគ្នា។

**Input:** none.

**Expected output** (using the sample values):

```text
===== STUDENT PROFILE =====
University : Example University
Name       : Sok Dara
Student ID : 1001
Age        : 20
GPA        : 3.5
Grade      : B
Scholarship: false
===========================
```

**Expected behavior:** 9 lines are printed; the colons line up; every value comes from a variable (not typed directly inside the `println` text).

---

## Exercise 3 (Optional Challenge): Update the Record — កែប្រែកំណត់ត្រា

> This exercise is **optional**. Try it if you finish Exercises 1 and 2 early, or at home. It is not graded.

**Problem statement:** A student's score and grade change after a re-check. Show the record **before** and **after** the change, using the **same variables**.

**Requirements:**
1. Class name: `UpdateRecord` (file name: `UpdateRecord.java`).
2. Declare a constant `PASS_SCORE` with value `50`.
3. Declare `int score = 70;` and `char grade = 'C';`.
4. Print the pass score and the "before" line.
5. **Change** the two variables (new score `85`, new grade `B`) **without declaring them again**.
6. Print the "after" line.

**Hints:**
- ប្តូរតម្លៃ៖ `score = 85;` (**មិនសរសេរ** `int` ម្តងទៀត)។ ប្រសិនបើសរសេរ `int score = 85;` នឹងមានកំហុស `variable score is already defined`។
- ភ្ជាប់ច្រើនផ្នែកក្នុងបន្ទាត់តែមួយ៖ `"Before -> Score: " + score + ", Grade: " + grade`។

**Input:** none.

**Expected output:**

```text
Pass score: 50
Before -> Score: 70, Grade: C
After  -> Score: 85, Grade: B
```

**Expected behavior:** the same two variables print different values before and after the change; the program compiles without errors.

---

# PART 2 — Knowledge Assessment (ការវាយតម្លៃចំណេះដឹង)

Answer these 5 questions. (Q1, Q2 and Q3 will be asked in class.)

**Q1 (Multiple choice).** តើបន្ទាត់មួយណាប្រកាសអថេរ `int` ហើយកំណត់តម្លៃដំបូងបានត្រឹមត្រូវ?

- A. `int age = 20;`
- B. `integer age = 20;`
- C. `int age = "20";`
- D. `Int age = 20;`

**Q2 (Code reading).** តើកម្មវិធីនេះបង្ហាញលទ្ធផលអ្វី?

```java
public class Q2 {
    public static void main(String[] args) {
        int points = 70;
        points = 85;
        System.out.println("Points: " + points);
    }
}
```

**Q3 (Multiple choice).** តើឈ្មោះមួយណាអាចប្រើជាឈ្មោះអថេរបានត្រឹមត្រូវ និងធ្វើតាម convention?

- A. `full name`
- B. `3rdPlace`
- C. `my-score`
- D. `fullName`

**Q4 (Short answer).** ហេតុអ្វីបានជាយើងប្រើ `final` សម្រាប់តម្លៃដូចជា `MAX_SCORE = 100`? សូមឆ្លើយ ១-២ ប្រយោគ។

**Q5 (Find the errors).** កូដខាងក្រោមមាន **កំហុសពីរ**។ សូមរកកំហុសទាំងពីរ ហើយសរសេរបន្ទាត់ដែលកែរួច។

```java
public class Test {
    public static void main(String[] args) {
        int count = "five";
        char letter = "B";
        System.out.println(count);
        System.out.println(letter);
    }
}
```

---

# PART 3 — Homework (កិច្ចការផ្ទះ): Online Multiple-Choice Quiz

**Where:** e-learning system (Moodle) → course **Java Programming I** → **Week 2 Homework Quiz**.

**About the quiz**
- 12 multiple-choice questions. Each question has **one** correct answer.
- Some questions show short Java code. Read the code carefully, line by line, and predict the output.
- Deadline, number of attempts and time limit: as set by your instructor in the e-learning system.
- Do the quiz **by yourself**. You may use your IDE to test small programs, but you must understand your answers.
- The weekly quizzes are part of **Assignments and Homework (30% of the course grade)**.

**Study checklist (what the quiz covers)**
- [ ] អថេរ (variable) = ប្រភេទ + ឈ្មោះ + តម្លៃ
- [ ] ប្រភេទ `int`, `double`, `char`, `boolean`, `String` និងការជ្រើសប្រភេទសមស្រប
- [ ] `String` មិនមែន primitive type
- [ ] ក្រចកតែមួយ `'A'` (char) និងក្រចកពីរ `"A"` (String)
- [ ] ប្រកាស កំណត់តម្លៃដំបូង និងប្តូរតម្លៃ
- [ ] ក្បួនឈ្មោះ identifier និង camelCase
- [ ] ថេរដោយ `final` និង `UPPER_SNAKE_CASE`
- [ ] ភ្ជាប់អត្ថបទ និងអថេរដោយ `+` ពេលបង្ហាញ
- [ ] អានសារកំហុសអំពីអថេរ (type mismatch, មិនទាន់កំណត់តម្លៃ)

**Tip:** ធ្វើលំហាត់ 1 និង 2 និងសំណួរ Part 2 ឱ្យចប់មុន ដើម្បីរៀបចំខ្លួនសម្រាប់ quiz។

---

*End of Student Worksheet. Next week: Operators and Console Input/Output.*

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 2*
