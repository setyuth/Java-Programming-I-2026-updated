# Week 5 — Student Worksheet: Loop Statements

Name: ______________  ID: ______________

> លំហាត់ទាំងនេះសម្រាប់អនុវត្ត (មិនដាក់ពិន្ទុ)។

# E. Exercises

## Exercise 1 (Easy) — Multiplication Table
**Statement:** អានលេខមួយ ហើយបង្ហាញតារាងគុណរបស់វាពី 1 ដល់ 12។
**Requirements:** class `Exercise1Table`; `Scanner`; one `for` loop.
**Hints:** counter `i` ចាប់ពី 1; condition `i <= 12`; ដាក់ `(number * i)` ក្នុងតង្កៀប។
**Expected behavior:** exactly 12 result lines.

```text
Enter a number (1-12): 6
6 x 1 = 6
6 x 2 = 12
6 x 3 = 18
6 x 4 = 24
6 x 5 = 30
6 x 6 = 36
6 x 7 = 42
6 x 8 = 48
6 x 9 = 54
6 x 10 = 60
6 x 11 = 66
6 x 12 = 72
```

## Exercise 2 (Normal) — Sum from 1 to N
**Statement:** អាន N ហើយគណនាផលបូក ចំនួនលេខគូ និងមធ្យមភាគពី 1 ដល់ N។
**Requirements:** class `Exercise2Sum`; ប្រើ `do-while` សួរឡើងវិញពេល N < 1; `for` loop; average មាន ២ ខ្ទង់ក្រោយក្បៀស។
**Hints:** `int sum = 0;` មុន loop; លេខគូ `i % 2 == 0`; `(double) sum / n`។
**Expected behavior:** N = 0 ត្រូវសួរម្តងទៀត។

```text
Enter N (1 or more): 0
Enter N (1 or more): 10
Sum: 55
Even numbers: 5
Average: 5.50
```

## Exercise 3 (Optional Challenge) — Guess the Number
**Statement:** លេខសម្ងាត់គឺ 37 (ថេរ)។ អ្នកលេងមាន 5 ដងដើម្បីទាយ។
**Requirements:** class `Exercise3Guess`; `final` constants; `for` loop; `break` ពេលទាយត្រូវ; `continue` ពេលលេខក្រៅ 1–100 (នៅតែរាប់ជាមួយដង); បង្ហាញ `Too low.` / `Too high.` / `Game over...`។
**Hints:** ប្រើ `boolean found = false;` ដើម្បីដឹងថាទាយត្រូវឬអត់ ក្រោយ loop។
**Expected behavior:**

```text
Guess (1-100): 50
Too high.
Guess (1-100): 25
Too low.
Guess (1-100): 37
Correct in 3 tries!
```

# G. Knowledge Check

**G1.** (Multiple choice) Which loop always runs its body at least once?
A) `for`  B) `while`  C) `do-while`  D) none

**G2.** (Code reading) What is printed?
```java
int s = 0;
for (int i = 1; i <= 4; i++) {
    s += i;
}
System.out.println(s);
```

**G3.** (Code reading) What is printed?
```java
for (int i = 1; i <= 5; i++) {
    if (i == 2) {
        continue;
    }
    if (i == 4) {
        break;
    }
    System.out.print(i);
}
```

**G4.** (Short answer) Why is this loop infinite? How do you fix it?
```java
int n = 3;
while (n > 0) {
    System.out.println(n);
}
```

**G5.** (Short answer) You must show a menu until the user chooses 0. Which loop do you choose, and why?

# H. Homework
ធ្វើ **Moodle quiz: Week 05** (12 multiple-choice questions) ក្នុងប្រព័ន្ធ e-learning មុនថ្ងៃកំណត់។ រាប់ក្នុង **Assignments and Homework (30%)**។

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 5*
