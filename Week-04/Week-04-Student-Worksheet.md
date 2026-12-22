# Week 4 — Student Worksheet: Conditional Statements
### ក្រដាសលំហាត់សម្រាប់និស្សិត — មេរៀនទី ៤

**COMP 3151 | Java Programming I | JDK 25 LTS | Sections E, G, H (no answers)**

> **Instructions (ណែនាំ):** សរសេរកម្មវិធីនីមួយៗក្នុង IntelliJ IDEA **ឬ** VS Code។ ឈ្មោះឯកសារត្រូវដូចឈ្មោះ class។ សរសេរ prompt មុនអានទិន្នន័យ។ **សាកល្បងតម្លៃច្រើន រួមទាំងតម្លៃព្រំដែន (boundary values)** ។ លំហាត់ទាំងនេះសម្រាប់អនុវត្ត មិនបានដាក់ពិន្ទុទេ។ កិច្ចការផ្ទះដាក់ពិន្ទុគឺ **Moodle quiz** (សូមមើលផ្នែក H)។
> ប្រើតែអ្វីដែលបានរៀនរួច៖ អថេរ, operators, `Scanner`, `printf`, `if`, `else if`, nested `if`, `switch`។ **មិនទាន់ប្រើ** loop, array, method ឬ `try-catch`។ កុំប្រៀបធៀប `String` ដោយ `==`។
> មាត្រដ្ឋាន grade សម្រាប់មេរៀននេះ៖ **A: 85–100 · B: 70–84 · C: 60–69 · D: 50–59 · F: 0–49**។

---

# E. Student Exercises

## Exercise 1 (Easy) — Voting Eligibility Checker

**File name:** `VotingChecker.java`

**Problem statement:** សរសេរកម្មវិធីសួរអាយុរបស់អ្នកប្រើ ហើយប្រាប់ថាអ្នកអាចបោះឆ្នោតបានឬអត់ (អាយុបោះឆ្នោត = 18)។

**Requirements:**
1. ប្រកាសថេរ `final int VOTING_AGE = 18;`
2. អានអាយុជា `int` ដោយ `Scanner` (មាន prompt `Enter your age: `)។
3. បើ `age >= VOTING_AGE` បង្ហាញ `You can vote.`
4. បើមិនដូច្នោះ បង្ហាញ `You are too young to vote.` ហើយបង្ហាញបន្ទាត់ទីពីរ `Years to wait: ` តាមដោយចំនួនឆ្នាំដែលនៅខ្វះ។
5. ប្រើ `if-else` និង `{ }`។

**Hints:**
- ចំនួនឆ្នាំដែលខ្វះ = `VOTING_AGE - age`។
- `if (age >= VOTING_AGE) { ... } else { ... }`
- កុំភ្លេច `import java.util.Scanner;`។

**Input/Output examples:**

Example 1
```text
Enter your age: 20
You can vote.
```

Example 2
```text
Enter your age: 15
You are too young to vote.
Years to wait: 3
```

**Expected behavior:** អាយុ `18` ត្រូវបោះឆ្នោតបាន (សាកល្បង `18` និង `17`)។ កម្មវិធីមិនគាំងទេ។

---

## Exercise 2 (Normal) — Student Grading Program

**File name:** `GradingProgram.java`

**Problem statement:** សរសេរកម្មវិធីអានឈ្មោះនិស្សិត និងពិន្ទុ ហើយបង្ហាញ grade និងលទ្ធផល PASS/FAIL។ (នេះជាភស្តុតាងសិក្សារបស់ Week 4។)

**Requirements:**
1. អានឈ្មោះដោយ `nextLine()` **មុន** ហើយទើបអានពិន្ទុជា `int` ដោយ `nextInt()`។ (សូមចាំបញ្ហា `nextLine()` ពី Week 3 — អានអត្ថបទមុនលេខ ដើម្បីជៀសវាង។)
2. ពិនិត្យថាពិន្ទុនៅចន្លោះ `0` ដល់ `100`។ បើមិនដូច្នោះ បង្ហាញ `Invalid score. Please use 0 to 100.` ហើយចប់។
3. បើត្រឹមត្រូវ ប្រើ `else-if` ladder កំណត់ `char grade`៖ A (≥ 85), B (≥ 70), C (≥ 60), D (≥ 50), F (ពុំនោះ)។
4. បង្ហាញ `Student:`, `Score  :`, `Grade  :` និង `Result :` (PASS បើ grade មិនមែន F, FAIL បើ F)។
5. ប្រើ nested `if` (ពិនិត្យចន្លោះមុន) និង `else-if`។

**Hints:**
- ប្រកាស `char grade;` មុន ladder ហើយដាក់តម្លៃក្នុងគ្រប់សាខា (រួមទាំង `else`)។
- ដាក់ពិន្ទុខ្ពស់នៅលើគេ ក្នុង ladder។
- ពិនិត្យចន្លោះ៖ `score < 0 || score > 100` (មិនត្រឹមត្រូវ) ឬ `score >= 0 && score <= 100` (ត្រឹមត្រូវ)។
- ប្រៀបធៀប `char` ដោយ `grade == 'F'` (សញ្ញាក្បៀសតែមួយ)។

**Input/Output examples:**

Example 1
```text
Enter student name: Dara
Enter score (0-100): 92
Student: Dara
Score  : 92
Grade  : A
Result : PASS
```

Example 2
```text
Enter student name: Vanna
Enter score (0-100): 45
Student: Vanna
Score  : 45
Grade  : F
Result : FAIL
```

Example 3
```text
Enter student name: Sokha
Enter score (0-100): 120
Invalid score. Please use 0 to 100.
```

**Expected behavior:** សាកល្បងយ៉ាងហោចណាស់៖ `100`, `85`, `84`, `70`, `60`, `50`, `49`, `0`, `-1`, `101`។ ពិន្ទុ `85` ត្រូវបាន A; `84` ត្រូវបាន B; `50` ត្រូវបាន D ហើយ PASS; `49` ត្រូវបាន F។

---

## Exercise 3 (Optional Challenge) — Menu Calculator

**File name:** `MenuCalculator.java`

**Problem statement:** សរសេរម៉ាស៊ីនគិតលេខដែលអានលេខពីរ ហើយឱ្យអ្នកប្រើជ្រើសប្រតិបត្តិការពីម៉ឺនុយ។ ប្រើ `switch`។ (បន្តពីម៉ាស៊ីនគិតលេខ Week 3 — ឥឡូវយើងអាចការពារការចែកនឹង 0 បាន។)

**Requirements:**
1. អានលេខពីរជា `double` (prompt: `Enter first number: ` និង `Enter second number: `)។
2. បង្ហាញម៉ឺនុយ `1. Add`, `2. Subtract`, `3. Multiply`, `4. Divide` ហើយ prompt `Choose (1-4): `។
3. អាន `int choice` ហើយប្រើ `switch` ជាមួយ `case`, `break` និង `default`។
4. បង្ហាញលទ្ធផលដោយ `printf` ជាមួយ ២ ខ្ទង់ទសភាគ (ឧ. `12.50 + 4.00 = 16.50`)។
5. ក្នុង `case 4` ប្រើ `if` ពិនិត្យថាលេខទីពីរមិនស្មើ 0។ បើ 0 បង្ហាញ `Cannot divide by zero.`
6. `default` បង្ហាញ `Invalid choice.`

**Hints:**
- `System.out.printf("%.2f + %.2f = %.2f%n", a, b, a + b);`
- ត្រូវមាន `break;` នៅចុងគ្រប់ `case`។
- ប្រៀបធៀប `double` ជាមួយ `0` ដោយ `b == 0` បាន។

**Input/Output examples:**

Example 1
```text
Enter first number: 12.5
Enter second number: 4
1. Add
2. Subtract
3. Multiply
4. Divide
Choose (1-4): 1
12.50 + 4.00 = 16.50
```

Example 2
```text
Enter first number: 10
Enter second number: 0
1. Add
2. Subtract
3. Multiply
4. Divide
Choose (1-4): 4
Cannot divide by zero.
```

Example 3
```text
Enter first number: 9
Enter second number: 3
1. Add
2. Subtract
3. Multiply
4. Divide
Choose (1-4): 7
Invalid choice.
```

**Expected behavior:** ជម្រើស 1–4 ត្រូវបានគណនាត្រឹមត្រូវ; ជម្រើសផ្សេងបង្ហាញ `Invalid choice.`; ចែកនឹង 0 មិនធ្វើឱ្យកម្មវិធីគាំង។

---

# G. Knowledge Assessment (no answers)

**Q1 (Multiple choice).** លក្ខខណ្ឌមួយណាត្រឹមត្រូវ ដើម្បីពិនិត្យថាអាយុ **យ៉ាងហោចណាស់ 18 និងតិចជាង 60**?

- A. `age >= 18 || age < 60`
- B. `age >= 18 && age < 60`
- C. `18 <= age < 60`
- D. `age > 18 && age <= 60`

**Q2 (Code reading).** តើកម្មវិធីនេះបង្ហាញអ្វី?

```java
int temperature = 22;
if (temperature >= 30) {
    System.out.println("Hot");
} else if (temperature >= 20) {
    System.out.println("Warm");
} else {
    System.out.println("Cold");
}
```

**Q3 (Short answer).** កម្មវិធីនេះបង្ហាញ `Valid age` សម្រាប់អាយុ `-5` ដែលជាកំហុស។ ពន្យល់ថាមានបញ្ហាអ្វី ហើយសរសេរលក្ខខណ្ឌដែលត្រឹមត្រូវ។

```java
int age = -5;
if (age >= 0 || age <= 120) {
    System.out.println("Valid age");
} else {
    System.out.println("Invalid age");
}
```

**Q4 (Code reading).** តើកម្មវិធីនេះបង្ហាញអ្វី? ពន្យល់មូលហេតុ។

```java
char size = 'M';
switch (size) {
    case 'S':
        System.out.println("Small");
        break;
    case 'M':
        System.out.println("Medium");
    case 'L':
        System.out.println("Large");
        break;
    default:
        System.out.println("Unknown");
}
```

**Q5 (Short answer).** សម្រាប់បញ្ហានីមួយៗ សូមជ្រើស `if-else`, `else-if`, nested `if` ឬ `switch` ហើយពន្យល់មួយឃ្លា៖
- (a) បង្ហាញឈ្មោះថ្ងៃ (Monday ដល់ Sunday) តាមលេខ 1–7។
- (b) កំណត់ថ្លៃតាក់ស៊ីតាមចម្ងាយ (តិចជាង 5 km, 5–10 km, លើស 10 km)។
- (c) ពិនិត្យថានិស្សិតបានចុះឈ្មោះ ហើយទើបពិនិត្យថាបានបង់ថ្លៃសិក្សា។
- (d) ប្រាប់ថាលេខមួយជាលេខគូ ឬលេខសេស។

---

# H. Homework

**Homework = Moodle quiz.** ធ្វើ **Moodle quiz "Week 04 — Conditional Statements"** (សំណួរ ១២ ជ្រើសរើសចម្លើយមួយ) នៅក្នុងប្រព័ន្ធ e-learning។ ពិន្ទុរាប់ក្នុងផ្នែក **Assignments and Homework (30%)** ។ ថ្ងៃកំណត់ ចំនួនដងសាកល្បង និងពេលវេលាកំណត់ដោយគ្រូក្នុង Moodle។

**ដំបូន្មាន:** សំណួរភាគច្រើនសុំឱ្យទាយលទ្ធផលកូដ។ សូម **វាយកូដក្នុង IDE ហើយ run** ដើម្បីផ្ទៀងផ្ទាត់ ព្រោះការសរសេរកូដជួយឱ្យអ្នកយល់ច្បាស់ជាងការទាយ។ ត្រូវធ្វើមុនថ្ងៃកំណត់។

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 4*
