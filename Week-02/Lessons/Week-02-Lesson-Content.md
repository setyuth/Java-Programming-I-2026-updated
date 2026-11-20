# Week 2 — Variables and Data Types
### មេរៀនទី ២ — អថេរ និងប្រភេទទិន្នន័យ

**COMP 3151 | Java Programming I | JDK 25 LTS + IntelliJ IDEA or VS Code | 60 minutes**

> **Status: DRAFT for instructor review (not approved).** Completed from the earlier partial draft: the student worksheet, answer key and slides outline were added. All Java programs were compiled with `javac --release 25` and run on OpenJDK 25 (original run: 25.0.4.1; re-verified in this session on 25.0.5.1 with identical outputs and messages). IDE steps are the same as Week 1 (IntelliJ IDEA or VS Code); they were not tested in the IDEs themselves.
> **Testing note:** every Java program in this lesson was compiled with `javac --release 25` and run on OpenJDK 25.0.4.1. All expected outputs and compiler messages below were copied from those real runs. IDE steps are the same as Week 1 (IntelliJ IDEA or VS Code); they were not tested in the IDEs themselves.
> **Scope reminder:** Week 2 programs use **hard-coded values only**. Keyboard input (`Scanner`) and arithmetic operators are taught in **Week 3**. The `+` sign is used in Week 2 **only to join text and values when printing** (concatenation).

---

# A. Lesson Overview

| Item | Detail |
|---|---|
| Week / Title | Week 2 — Variables and Data Types |
| Syllabus topics | Variables, declaration and initialization; identifiers; primitive types; String; constants with `final`; basic comments and readable naming |
| Syllabus evidence | Write a student profile program using suitable data types |
| Related course outcome | Outcome 2: create and execute simple Java programs using variables and data types |
| Prerequisites | Week 1: class and `main`, `System.out.println` / `print`, comments, file name = class name, reading a compiler error |
| Required before class | JDK 25 and one IDE (IntelliJ IDEA **or** VS Code) working (as in Week 1) |

## A1. Lesson description (ការពិពណ៌នាមេរៀន)

សប្តាហ៍មុន យើងបានបង្ហាញតែអត្ថបទថេរៗ ដោយ `System.out.println("...")`។ ថ្ងៃនេះយើងរៀន **អថេរ (variable)** ដើម្បីទុកទិន្នន័យក្នុងកម្មវិធី ហើយប្រើវាឡើងវិញ។ និស្សិតនឹងស្គាល់ **ប្រភេទទិន្នន័យ (data type)** ចម្បងៗ គឺ `int`, `double`, `char`, `boolean` និង `String` រៀនប្រកាស (declare) កំណត់តម្លៃដំបូង (initialize) និងផ្លាស់ប្តូរតម្លៃ (assign) ក៏ដូចជារៀនដាក់ឈ្មោះអថេរឱ្យអានងាយ និងប្រើ **ថេរ (constant)** ដោយ `final`។ នៅចុងម៉ោង និស្សិតសរសេរកម្មវិធី **ប្រវត្តិរូបនិស្សិត (Student Profile)** ដោយប្រើប្រភេទទិន្នន័យសមស្រប។

## A2. Learning objectives (គោលបំណងនៃការសិក្សា)

នៅចុងម៉ោងសិក្សា និស្សិតអាច៖

1. **Explain** — ពន្យល់ថា អថេរ (variable) ជាអ្វី ដោយប្រើឧបមា "ប្រអប់មានស្លាកឈ្មោះ"។
2. **Choose** — ជ្រើសប្រភេទទិន្នន័យសមស្រប (`int`, `double`, `char`, `boolean`, `String`) សម្រាប់ទិន្នន័យដែលបានផ្តល់។
3. **Declare and initialize** — ប្រកាសអថេរ កំណត់តម្លៃដំបូង និងផ្លាស់ប្តូរតម្លៃរបស់វា។
4. **Distinguish** — ញែកភាពខុសគ្នារវាង `'A'` (char, ក្រចកតែមួយ) និង `"A"` (String, ក្រចកពីរ)។
5. **Print** — បង្ហាញតម្លៃរបស់អថេរជាមួយស្លាកអត្ថបទ ដោយប្រើ `+` (ភ្ជាប់អត្ថបទ)។
6. **Name** — ដាក់ឈ្មោះអថេរតាមក្បួន identifier និង camelCase ឱ្យមានន័យ។
7. **Use constants** — ប្រកាសថេរដោយ `final` ហើយពន្យល់ហេតុអ្វីមិនអាចប្តូរតម្លៃ។
8. **Recognize** — ដឹងថា `String` មិនមែនជា primitive type ហើយមាន primitive types ផ្សេងទៀត (`byte`, `short`, `long`, `float`) (awareness)។
9. **Read and fix** — អាន និងកែកំហុសទូទៅទាក់ទងនឹងអថេរ (type mismatch, មិនទាន់កំណត់តម្លៃ, មិនទាន់ប្រកាស, ប្រកាសស្ទួន)។
10. **Build** — សរសេរកម្មវិធី Student Profile ដោយប្រើប្រភេទទិន្នន័យសមស្រប។

## A3. Expected learning outcomes (លទ្ធផលដែលរំពឹងទុក)

By the end of the session each student should be able to show, on their own computer:

- A program that declares at least one variable of each type: `int`, `double`, `char`, `boolean`, `String`, and prints them with labels.
- A program that changes a variable's value and prints it again.
- At least one constant declared with `final` and named in `UPPER_SNAKE_CASE`.
- A correct oral explanation of "variable", "data type", and "why `'A'` and `"A"` are different".
- Correct reading of one variable-related compiler error (file, line, problem).

## A4. Required materials

| For the instructor | For the students |
|---|---|
| Computer with JDK 25 and your IDE, projector | Laptop (or lab computer) with JDK 25 and an IDE |
| Slides (`PowerPoint-Outlines/Week-02-Slides-Outline.md`) | Student worksheet (`Student-Worksheets/Week-02-Student-Worksheet.md`) |
| Code files in `Java-Code-Examples/Week-02/` | Notebook / pen for notes |
| Teacher guide and answer key | Access to the e-learning (Moodle) system for the homework quiz |

---

# B. Detailed Lesson Content

> Format for every concept: **Definition → Khmer explanation → English terminology → Analogy → Syntax → Code → Line-by-line → Expected output → Common mistakes.**

---

## B1. What is a Variable? (អថេរជាអ្វី?)

**Definition (English):** A *variable* is a named place in the computer's memory that stores a value. Every variable has a **type**, a **name** and a **value**. The value can change while the program runs.

**ការពន្យល់ជាភាសាខ្មែរ:**
កម្មវិធីត្រូវការ "ចងចាំ" ទិន្នន័យ ដូចជាឈ្មោះ អាយុ ឬពិន្ទុរបស់និស្សិត។ យើងទុកទិន្នន័យទាំងនោះក្នុង **អថេរ (variable)**។ ពាក្យ "អថេរ" មានន័យថា "អ្វីដែលអាចប្រែប្រួលបាន" ព្រោះតម្លៃក្នុងអថេរអាចផ្លាស់ប្តូរបាន។ អថេរមាន ៣ ផ្នែក៖ **ប្រភេទ (type)**, **ឈ្មោះ (name)** និង **តម្លៃ (value)**។

**English terminology:** variable, type, name, value, memory.

**ឧបមា (Analogy):** អថេរប្រៀបដូច **ប្រអប់មានស្លាកឈ្មោះ**។ ស្លាកប្រាប់ឈ្មោះប្រអប់ ប្រភេទប្រអប់កំណត់ថាអាចដាក់អ្វីបាន ហើយរបស់ដែលនៅក្នុងប្រអប់ជាតម្លៃ។ យើងអាចយករបស់ចាស់ចេញ ហើយដាក់របស់ថ្មីចូលបាន។

| ប្រអប់ (Box) | អថេរ (Variable) |
|---|---|
| ស្លាកលើប្រអប់ | ឈ្មោះ (name) ឧ. `age` |
| ប្រភេទប្រអប់ (ប្រអប់ស៊ុត ប្រអប់ខ្មៅដៃ) | ប្រភេទ (type) ឧ. `int` |
| របស់នៅក្នុងប្រអប់ | តម្លៃ (value) ឧ. `20` |
| ដាក់របស់ថ្មី ជំនួសរបស់ចាស់ | កំណត់តម្លៃថ្មី (assignment) `age = 21;` |

**Complete code — `VariablesIntro.java`:**

```java
public class VariablesIntro {
    public static void main(String[] args) {
        int age = 20;
        double height = 1.65;
        String name = "Sok Dara";

        System.out.println(name);
        System.out.println(age);
        System.out.println(height);

        // change the value stored in the variable
        age = 21;
        System.out.println(age);
    }
}
```

**Expected output:**

```text
Sok Dara
20
1.65
21
```

**ពន្យល់ម្តងមួយបន្ទាត់ (Line-by-line):**

| កូដ | ពន្យល់ |
|---|---|
| `int age = 20;` | បង្កើតអថេរឈ្មោះ `age` ប្រភេទ `int` (លេខគត់) ហើយដាក់តម្លៃ `20` |
| `double height = 1.65;` | អថេរ `height` ប្រភេទ `double` (លេខទសភាគ) តម្លៃ `1.65` |
| `String name = "Sok Dara";` | អថេរ `name` ប្រភេទ `String` (អត្ថបទ) តម្លៃ `"Sok Dara"` |
| `System.out.println(name);` | បង្ហាញ **តម្លៃ** ក្នុងអថេរ `name` (ឈ្មោះអថេរ **គ្មានក្រចកពីរ**) |
| `age = 21;` | ប្តូរតម្លៃក្នុង `age` ពី `20` ទៅ `21` (មិនសរសេរ `int` ម្តងទៀតទេ) |
| `System.out.println(age);` | បង្ហាញតម្លៃថ្មី `21` |

**Common mistakes / misunderstandings:**
- គិតថា "អថេរ" គឺជាតម្លៃ។ តាមពិត អថេរជា **ប្រអប់** ហើយតម្លៃគឺរបស់នៅក្នុងប្រអប់។
- សរសេរ `System.out.println("name");` ហើយឆ្ងល់ថាហេតុអ្វីបង្ហាញ `name` មិនមែន `Sok Dara`។ ក្រចកពីរ = អត្ថបទដូចដែលមាន; គ្មានក្រចកពីរ = ឈ្មោះអថេរ។
- សរសេរ `int` ម្តងទៀតពេលប្តូរតម្លៃ (`int age = 21;` ពីរដង) → កំហុស `variable age is already defined`។

---

## B2. Data Types (ប្រភេទទិន្នន័យ)

**Definition (English):** A *data type* tells Java what kind of value a variable can hold and how much memory it needs. **Primitive types** (such as `int`, `double`, `char`, `boolean`) hold simple values. `String` holds text; it is a **class**, not a primitive type.

**ការពន្យល់ជាភាសាខ្មែរ:**
ប្រភេទទិន្នន័យប្រាប់ Java ថាអថេរអាចទុកទិន្នន័យប្រភេទអ្វី។ ក្នុង Week 2 យើងរៀន ៥ ប្រភេទចម្បង៖

| ប្រភេទ (Type) | ទុកអ្វី | ឧទាហរណ៍តម្លៃ | ការសរសេរតម្លៃ |
|---|---|---|---|
| `int` | លេខគត់ (whole number) | `20`, `-5`, `1001` | គ្មានក្រចក |
| `double` | លេខទសភាគ (decimal number) | `1.65`, `3.75` | មានចំណុច `.` |
| `char` | **តួអក្សរតែមួយ** (one character) | `'A'`, `'7'` | **ក្រចកតែមួយ** `' '` |
| `boolean` | ពិត ឬមិនពិត | `true`, `false` | គ្មានក្រចក |
| `String` | អត្ថបទ (text) | `"Sok Dara"`, `"Java"` | **ក្រចកពីរ** `" "` |

**ឧបមា:** ប្រភេទទិន្នន័យប្រៀបដូច **ប្រភេទប្រអប់**៖ ប្រអប់ស៊ុតទុកបានតែស៊ុត ប្រអប់ខ្មៅដៃទុកបានតែខ្មៅដៃ។ អថេរ `int` ទុកបានតែលេខគត់ មិនអាចទុកអត្ថបទបានទេ។ `boolean` ប្រៀបដូច **កុងតាក់ភ្លើង** ដែលមានតែ ២ ស្ថានភាព៖ បើក (`true`) ឬបិទ (`false`)។

> **ចំណាំសំខាន់:** `String` សរសេរដោយ **S អក្សរធំ**។ វាមិនមែនជា primitive type ទេ គឺជា class (យើងនឹងរៀន class នៅ Week 9)។ ក្នុង Week 2 គ្រាន់តែប្រើវាសម្រាប់ទុកអត្ថបទ។

**ប្រភេទផ្សេងទៀត (awareness — មិនតម្រូវឱ្យចាំទេ):**

| ប្រភេទ | ទុកអ្វី | កំណត់សម្គាល់ |
|---|---|---|
| `byte` | លេខគត់តូចណាស់ | -128 ដល់ 127 |
| `short` | លេខគត់តូច | -32768 ដល់ 32767 |
| `long` | លេខគត់ធំ | តម្លៃធំជាង `int` ត្រូវមាន `L` ចុងក្រោយ ឧ. `3000000000L` |
| `float` | លេខទសភាគ (ភាពសុក្រឹតទាប) | តម្លៃត្រូវមាន `f` ឧ. `4.5f` |

សម្រាប់លេខគត់ ប្រើ `int` ហើយសម្រាប់លេខទសភាគ ប្រើ `double` ក្នុងមុខវិជ្ជានេះ។

**Complete code (optional awareness) — `TypesAwareness.java`:**

```java
public class TypesAwareness {
    public static void main(String[] args) {
        byte smallNumber = 100;             // very small whole numbers
        short mediumNumber = 30000;         // small whole numbers
        int normalNumber = 2000000000;      // normal whole numbers
        long bigNumber = 3000000000L;       // big whole numbers: note the L
        float shortDecimal = 4.5f;          // decimal numbers: note the f
        double longDecimal = 3.14159265358979;

        System.out.println("byte   : " + smallNumber);
        System.out.println("short  : " + mediumNumber);
        System.out.println("int    : " + normalNumber);
        System.out.println("long   : " + bigNumber);
        System.out.println("float  : " + shortDecimal);
        System.out.println("double : " + longDecimal);
    }
}
```

**Expected output:**

```text
byte   : 100
short  : 30000
int    : 2000000000
long   : 3000000000
float  : 4.5
double : 3.14159265358979
```

**Common mistakes:**
- ប្រើ `int` សម្រាប់លេខទសភាគ (`int gpa = 3.75;`) → កំហុស (មើល Troubleshooting)។
- ប្រើ `'Sok'` ជា char ឬ `'AB'` → `char` ទុកបានតួអក្សរតែមួយប៉ុណ្ណោះ។
- សរសេរ `string` (s តូច) ជំនួស `String` → កំហុស `cannot find symbol`។
- សរសេរ `True` ឬ `"true"` ជំនួស `true` → ត្រូវតែជាអក្សរតូច ហើយគ្មានក្រចក។

---

## B3. Declaration, Initialization and Assignment (ប្រកាស កំណត់តម្លៃដំបូង និងប្តូរតម្លៃ)

**Definitions (English):**
- **Declaration** — creating a variable by giving its type and name.
- **Initialization** — giving the variable its first value.
- **Assignment** — storing a (new) value in an existing variable with `=`.

**ការពន្យល់ជាភាសាខ្មែរ:**
- **ប្រកាស (declare):** បង្កើតប្រអប់ ដោយប្រាប់ប្រភេទ និងឈ្មោះ។ ឧ. `int score;`
- **កំណត់តម្លៃដំបូង (initialize):** ដាក់របស់ចូលប្រអប់ជាលើកដំបូង។ ឧ. `int score = 70;`
- **ប្តូរតម្លៃ (assign):** ដាក់តម្លៃថ្មីជំនួសតម្លៃចាស់។ ឧ. `score = 85;`

សញ្ញា `=` ក្នុង Java **មិនមែនមានន័យថា "ស្មើ"** ដូចគណិតវិទ្យាទេ។ វាមានន័យថា "**យកតម្លៃខាងស្តាំ ទៅដាក់ក្នុងអថេរខាងឆ្វេង**"។

**Syntax:**

```text
type name;              // declaration
name = value;           // assignment
type name = value;      // declaration + initialization
```

**Complete code — `DeclareAndAssign.java`:**

```java
public class DeclareAndAssign {
    public static void main(String[] args) {
        // 1. Declaration: create the variable with a type and a name
        int score;
        // 2. Assignment: put a value into the variable
        score = 70;
        System.out.println("Score: " + score);

        // 3. Declaration and initialization in one line
        double price = 2.5;
        System.out.println("Price: " + price);

        // 4. Change (reassign) the values later
        score = 85;
        price = 3.0;
        System.out.println("New score: " + score);
        System.out.println("New price: " + price);
    }
}
```

**Expected output:**

```text
Score: 70
Price: 2.5
New score: 85
New price: 3.0
```

**ពន្យល់ (Line-by-line):**
- `int score;` — ប្រកាស `score` (មិនទាន់មានតម្លៃ)។
- `score = 70;` — ដាក់ `70` ចូល `score`។
- `double price = 2.5;` — ប្រកាស និងកំណត់តម្លៃក្នុងបន្ទាត់តែមួយ។
- `score = 85;` និង `price = 3.0;` — ប្តូរតម្លៃ (សម្គាល់ថា `3.0` បង្ហាញជា `3.0` មិនមែន `3`)។

**ក្បួនសំខាន់ៗ (Rules):**
1. ត្រូវ **ប្រកាសមុនប្រើ** (declare before use)។
2. ប្រភេទរបស់អថេរ **មិនប្តូរ**៖ `int` នៅតែជា `int` ជានិច្ច។
3. ត្រូវ **កំណត់តម្លៃមុនប្រើ** (initialize before use)។ អថេរក្នុង `main` មិនមានតម្លៃស្វ័យប្រវត្តិទេ។
4. ឈ្មោះអថេរតែមួយ **ប្រកាសបានតែម្តង** ក្នុង method តែមួយ។

**Common mistakes:** (សារកំហុសពិតពី JDK 25)

| កំហុស | កូដខុស | សារកំហុស |
|---|---|---|
| ប្រើមុនកំណត់តម្លៃ | `int score; System.out.println(score);` | `variable score might not have been initialized` |
| ប្រើមុនប្រកាស | `System.out.println(total);` | `cannot find symbol` |
| ប្រកាសស្ទួន | `int age = 20; int age = 21;` | `variable age is already defined in method main(String[])` |

---

## B4. Using the Five Types and Printing Variables (ប្រើប្រភេទទាំង ៥ និងបង្ហាញអថេរ)

**Definition (English):** In `System.out.println(...)`, text in double quotes is printed exactly as written. A variable name without quotes prints the variable's **value**. The `+` sign **joins** (concatenates) text and values into one line of output.

**ការពន្យល់ជាភាសាខ្មែរ:**
ដើម្បីបង្ហាញលទ្ធផលមានស្លាក ដូចជា `Age: 20` យើងភ្ជាប់អត្ថបទ និងអថេរដោយសញ្ញា `+`៖

```java
System.out.println("Age: " + age);
```

- `"Age: "` ក្នុងក្រចកពីរ = អត្ថបទដែលបង្ហាញដូចដែលសរសេរ (រួមទាំងដកឃ្លាក្រោយសញ្ញា `:`)។
- `age` គ្មានក្រចក = យកតម្លៃរបស់អថេរមកបង្ហាញ។
- `+` = ភ្ជាប់ទាំងពីរជាបន្ទាត់តែមួយ។

> **ចំណាំ:** ក្នុង Week 2 យើងប្រើ `+` ដើម្បី **ភ្ជាប់អត្ថបទ** ប៉ុណ្ណោះ។ ការគណនាដោយ `+ - * /` នឹងរៀននៅ Week 3។

**ក្បួនក្រចក (Quote rules):**

| សញ្ញា | ប្រើសម្រាប់ | ឧទាហរណ៍ |
|---|---|---|
| ក្រចកពីរ `" "` | `String` (អត្ថបទ) | `"Java Programming I"`, `"A"` |
| ក្រចកតែមួយ `' '` | `char` (តួអក្សរតែមួយ) | `'A'` |
| គ្មានក្រចក | លេខ, `true`/`false`, ឈ្មោះអថេរ | `20`, `3.75`, `true`, `age` |

**Complete code — `DataTypesDemo.java`:**

```java
public class DataTypesDemo {
    public static void main(String[] args) {
        int studentId = 1001;                   // whole number
        double gpa = 3.75;                      // decimal number
        char grade = 'A';                       // ONE character, single quotes
        boolean isEnrolled = true;              // true or false
        String course = "Java Programming I";   // text, double quotes

        System.out.println("Student ID: " + studentId);
        System.out.println("GPA: " + gpa);
        System.out.println("Grade: " + grade);
        System.out.println("Enrolled: " + isEnrolled);
        System.out.println("Course: " + course);
    }
}
```

**Expected output:**

```text
Student ID: 1001
GPA: 3.75
Grade: A
Enrolled: true
Course: Java Programming I
```

**Common mistakes:**
- ភ្លេចដកឃ្លាក្នុងអត្ថបទ៖ `"Age:" + age` បង្ហាញ `Age:20`។ សរសេរ `"Age: " + age` ទើបបង្ហាញ `Age: 20`។ ឧទាហរណ៍ពិត (`LogicNoSpace.java`):

```text
Age:20
Age: 20
```

- ដាក់ឈ្មោះអថេរក្នុងក្រចកពីរ: `println("age")` បង្ហាញពាក្យ `age` មិនមែនតម្លៃ។
- ដាក់ `"A"` ក្នុង `char` ឬ `'A'` ក្នុង `String` → កំហុស type mismatch។

---

## B5. Identifiers and Naming Conventions (ឈ្មោះអថេរ និងក្បួនដាក់ឈ្មោះ)

**Definition (English):** An *identifier* is a name that the programmer chooses (for a variable, a class, etc.). Java has **rules** (the compiler enforces them) and **conventions** (programmers agree to follow them).

**ឧបមា:** ក្បួន identifier ដូចច្បាប់ការសរសេរឈ្មោះក្នុងឯកសារផ្លូវការ (ត្រូវតែធ្វើតាម) ហើយ convention ដូចទម្រង់សរសេរអាសយដ្ឋានដែលគ្រប់គ្នាព្រមព្រៀងប្រើដូចគ្នា ដើម្បីអានបានលឿន។

**ក្បួនដែល compiler តម្រូវ (Rules):**

| ក្បួន | ត្រឹមត្រូវ | មិនត្រឹមត្រូវ |
|---|---|---|
| ប្រើតែអក្សរ, លេខ, `_`, `$` | `studentName`, `score_1` | `student-name`, `my score` |
| **មិនចាប់ផ្តើមដោយលេខ** | `score2`, `secondScore` | `2ndScore` |
| មិនមានចន្លោះ | `fullName` | `full name` |
| មិនជាពាក្យរក្សា (keyword) របស់ Java | `className` | `class`, `int`, `public` |
| ប្រកាន់អក្សរធំ-តូច (case-sensitive) | `age` ≠ `Age` ≠ `AGE` | |

**ក្បួនដែលអ្នកសរសេរកម្មវិធីព្រមព្រៀង (Conventions):**

| ក្បួន | ឧទាហរណ៍ល្អ | ឧទាហរណ៍មិនល្អ |
|---|---|---|
| អថេរប្រើ **camelCase** (ពាក្យទីមួយអក្សរតូច ពាក្យបន្ទាប់ចាប់ផ្តើមអក្សរធំ) | `studentName`, `totalScore`, `isEnrolled` | `StudentName`, `student_name`, `STUDENTNAME` |
| ថេរ (`final`) ប្រើ **UPPER_SNAKE_CASE** | `MAX_SCORE`, `PASS_SCORE` | `maxScore`, `MaxScore` |
| ឈ្មោះមានន័យ (meaningful) | `age`, `gpa`, `price` | `a`, `x1`, `thing` |
| ប្រើអក្សរឡាតាំង (A–Z) ក្នុងឈ្មោះ | `studentName` | ឈ្មោះជាអក្សរខ្មែរ |
| `boolean` ចាប់ផ្តើមដោយ `is` / `has` | `isEnrolled`, `hasScholarship` | `enrolled2` |

**Common mistakes:** (សារកំហុសពិតពី JDK 25)
- `int 2ndScore = 90;` → ឃើញកំហុសជាច្រើន ដូចជា `not a statement` និង `';' expected`។ ទុកចិត្តកំហុសទីមួយ ហើយប្តូរឈ្មោះមិនឱ្យចាប់ផ្តើមដោយលេខ។
- ប្រកាស `studentName` តែប្រើ `studentname` → `cannot find symbol` (ព្រោះប្រកាន់អក្សរធំ-តូច)។

---

## B6. Constants with `final` (ថេរដោយ `final`)

**Definition (English):** A *constant* is a variable whose value cannot change after it is first assigned. In Java, add the keyword **`final`** before the type.

**ការពន្យល់ជាភាសាខ្មែរ:**
ថេរ (constant) គឺជាអថេរដែល **មិនអាចប្តូរតម្លៃ** ក្រោយពីកំណត់ហើយ។ ប្រើសម្រាប់តម្លៃដែលមិនគួរប្តូរ ដូចជាពិន្ទុអតិបរមា ឬឈ្មោះសាលា។ វាជួយឱ្យកូដអានងាយ ("`MAX_SCORE`" មានន័យជាង "`100`") និងការពារកុំឱ្យប្តូរតម្លៃដោយច្រឡំ។

**ឧបមា:** ថេរប្រៀបដូច **លេខអត្តសញ្ញាណប័ណ្ណ** ឬ **ថ្ងៃខែឆ្នាំកំណើត**៖ កំណត់ម្តងហើយមិនប្តូរទេ។ ចំណែកអថេរធម្មតាដូច **អាយុ** ដែលប្រែប្រួលជារៀងរាល់ឆ្នាំ។

**Syntax:**

```text
final type NAME = value;
```

**Complete code — `ConstantsDemo.java`:**

```java
public class ConstantsDemo {
    public static void main(String[] args) {
        final String UNIVERSITY = "Example University";
        final int MAX_SCORE = 100;
        final int PASS_SCORE = 50;
        int myScore = 88;

        System.out.println("University: " + UNIVERSITY);
        System.out.println("Maximum score: " + MAX_SCORE);
        System.out.println("Pass score: " + PASS_SCORE);
        System.out.println("My score: " + myScore);
    }
}
```

**Expected output:**

```text
University: Example University
Maximum score: 100
Pass score: 50
My score: 88
```

**ពន្យល់:** `final String UNIVERSITY`, `final int MAX_SCORE` និង `final int PASS_SCORE` ជាថេរ (ឈ្មោះអក្សរធំទាំងអស់)។ `int myScore` ជាអថេរធម្មតា។

**កំហុសពេលព្យាយាមប្តូរថេរ (`ErrorFinalReassign.java`):**

```java
public class ErrorFinalReassign {
    public static void main(String[] args) {
        final int MAX_SCORE = 100;
        MAX_SCORE = 200;
        System.out.println(MAX_SCORE);
    }
}
```

```text
ErrorFinalReassign.java:4: error: cannot assign a value to final variable MAX_SCORE
        MAX_SCORE = 200;
        ^
1 error
```

**Common mistakes:**
- ភ្លេចដាក់ `final` ហើយប្តូរតម្លៃដែលមិនគួរប្តូរ។
- ដាក់ឈ្មោះថេរជា camelCase (`maxScore`)។ compiler មិនបដិសេធ ប៉ុន្តែផ្ទុយនឹង convention។
- ព្យាយាមប្តូរថេរ → `cannot assign a value to final variable`។

---

## B7. Putting it Together: Readable Code with Comments (រួមបញ្ចូលគ្នា)

**ការពន្យល់ជាភាសាខ្មែរ:** ឥឡូវយើងដាក់អថេរ ថេរ និងប្រភេទទាំងអស់ចូលគ្នា ក្នុងកម្មវិធីតែមួយ។ សម្គាល់ទម្លាប់ល្អ៖ ឈ្មោះមានន័យ, camelCase, ថេរអក្សរធំ, comment ខ្លីៗ ដើម្បីពន្យល់ហេតុផល។

**Complete code — `BookInfo.java`:**

```java
public class BookInfo {
    public static void main(String[] args) {
        final String LIBRARY = "School Library";
        String title = "Learn Java Step by Step";
        int pages = 320;
        double price = 12.5;
        char category = 'T';        // T = Technology
        boolean isAvailable = true;

        System.out.println("===== " + LIBRARY + " =====");
        System.out.println("Title    : " + title);
        System.out.println("Pages    : " + pages);
        System.out.println("Price    : $" + price);
        System.out.println("Category : " + category);
        System.out.println("Available: " + isAvailable);
    }
}
```

**Expected output:**

```text
===== School Library =====
Title    : Learn Java Step by Step
Pages    : 320
Price    : $12.5
Category : T
Available: true
```

**ពន្យល់:**
- `final String LIBRARY` ជាថេរ; `title`, `pages`, `price`, `category`, `isAvailable` ជាអថេរប្រភេទផ្សេងៗ។
- `"Price    : $" + price` — សញ្ញា `$` នៅក្នុងក្រចកពីរគ្រាន់តែជាអត្ថបទ។
- ដកឃ្លាក្នុង `"Title    : "` ធ្វើឱ្យសញ្ញា `:` តម្រឹមគ្នា។
- កម្មវិធីនេះមានរចនាសម្ព័ន្ធដូចកម្មវិធី Student Profile ដែលនិស្សិតនឹងសរសេរក្នុងលំហាត់ទី ២។

**ទម្លាប់ល្អ (Good habits):**
1. ដាក់ឈ្មោះឱ្យមានន័យ: `studentAge` ល្អជាង `a`។
2. ប្រកាសអថេរនៅដើម `main` មុនពេលប្រើ។
3. ប្រើ `final` សម្រាប់តម្លៃដែលមិនប្តូរ។
4. សរសេរ comment ពន្យល់ **ហេតុផល** មិនមែនពាក្យដដែលនឹងកូដ។

---

# I. Troubleshooting (ការដោះស្រាយបញ្ហា)

> All messages below are real output from JDK 25 (`javac`). IntelliJ IDEA and VS Code show the same problems as red underlines; hover over the red text to read the message. (IDE wording can be slightly different.)

## I1. Compile-time errors about variables

| # | Message (JDK 25) | មូលហេតុ | វិធីកែ |
|---|---|---|---|
| 1 | `incompatible types: String cannot be converted to int` (`int age = "twenty";`) | ដាក់អត្ថបទក្នុងអថេរ `int` | ប្រើតម្លៃជាលេខ `20` ឬប្តូរប្រភេទអថេរជា `String` |
| 2 | `incompatible types: possible lossy conversion from double to int` (`int age = 20.5;`) | ដាក់លេខទសភាគក្នុងអថេរ `int` | ប្តូរប្រភេទជា `double` ឬប្រើលេខគត់ |
| 3 | `variable score might not have been initialized` | ប្រើអថេរមុនកំណត់តម្លៃ | កំណត់តម្លៃមុនប្រើ៖ `int score = 0;` |
| 4 | `cannot find symbol` + `symbol: variable total` | ប្រើអថេរដែលមិនបានប្រកាស (ឬសរសេរឈ្មោះខុសអក្សរធំ-តូច) | ប្រកាសអថេរមុន ឬកែឈ្មោះឱ្យដូចគ្នាបេះបិទ |
| 5 | `variable age is already defined in method main(String[])` | ប្រកាសឈ្មោះដដែលពីរដង | ប្រកាសតែម្តង; ពេលប្តូរតម្លៃសរសេរតែ `age = 21;` |
| 6 | `cannot assign a value to final variable MAX_SCORE` | ប្តូរតម្លៃថេរ `final` | កុំប្តូរ; ឬដក `final` ប្រសិនបើតម្លៃត្រូវប្តូរ |
| 7 | `incompatible types: String cannot be converted to char` (`char grade = "A";`) | ប្រើក្រចកពីរសម្រាប់ `char` | ប្រើក្រចកតែមួយ `'A'` |
| 8 | `unclosed character literal` (`String name = 'Sok';`) | ប្រើក្រចកតែមួយសម្រាប់ `String` | ប្រើក្រចកពីរ `"Sok"` |
| 9 | `integer number too large` (`int bigNumber = 3000000000;`) | លេខធំជាងដែនកំណត់ `int` | ប្រើ `long` ហើយដាក់ `L`: `3000000000L` |
| 10 | `cannot find symbol` + `symbol: class string` (`string name`) | សរសេរ `string` អក្សរតូច | សរសេរ `String` (S ធំ) |
| 11 | `not a statement` / `';' expected` (`int 2ndScore = 90;`) | ឈ្មោះអថេរចាប់ផ្តើមដោយលេខ | ប្តូរឈ្មោះ ឧ. `secondScore` |

**ឧទាហរណ៍សារពិត (បន្ទាត់កូដ ជាមួយ `^` ចង្អុលកន្លែង):**

```text
ErrorTypeMismatch.java:3: error: incompatible types: String cannot be converted to int
        int age = "twenty";
                  ^
1 error
```

```text
ErrorLossyConversion.java:3: error: incompatible types: possible lossy conversion from double to int
        int age = 20.5;
                  ^
1 error
```

```text
ErrorNotInitialized.java:4: error: variable score might not have been initialized
        System.out.println(score);
                           ^
1 error
```

```text
ErrorUndeclared.java:4: error: cannot find symbol
        System.out.println(total);
                           ^
  symbol:   variable total
  location: class ErrorUndeclared
1 error
```

```text
ErrorDuplicateVariable.java:4: error: variable age is already defined in method main(String[])
        int age = 21;
            ^
1 error
```

```text
ErrorCharDoubleQuote.java:3: error: incompatible types: String cannot be converted to char
        char grade = "A";
                     ^
1 error
```

```text
ErrorIntTooLarge.java:3: error: integer number too large
        int bigNumber = 3000000000;
                        ^
1 error
```

```text
ErrorLowercaseString.java:3: error: cannot find symbol
        string name = "Dara";
        ^
  symbol:   class string
  location: class ErrorLowercaseString
1 error
```

**សារកំហុសច្រើនក្នុងពេលតែមួយ:** ពេលខ្លះកំហុសតែមួយធ្វើឱ្យ compiler បង្ហាញសារច្រើន។ ឧទាហរណ៍ `String name = 'Sok';` បង្ហាញ ៣ កំហុស ហើយ `int 2ndScore = 90;` បង្ហាញ ៤ កំហុស។ ដូចសប្តាហ៍មុន ត្រូវ **អានកំហុសទីមួយ** ជាមុន កែវា ហើយ compile ម្តងទៀត។

```text
ErrorStringSingleQuote.java:3: error: unclosed character literal
        String name = 'Sok';
                      ^
ErrorStringSingleQuote.java:3: error: unclosed character literal
        String name = 'Sok';
                          ^
ErrorStringSingleQuote.java:3: error: not a statement
        String name = 'Sok';
                        ^
3 errors
```

## I2. Logical mistakes (កម្មវិធី run បាន តែលទ្ធផលខុស)

| កំហុស | ឧទាហរណ៍ | លទ្ធផលដែលឃើញ | វិធីកែ |
|---|---|---|---|
| ភ្លេចដកឃ្លាក្នុងអត្ថបទ | `"Age:" + age` | `Age:20` | `"Age: " + age` |
| ដាក់ឈ្មោះអថេរក្នុងក្រចកពីរ | `println("age")` | `age` | `println(age)` |
| ភ្លេចប្តូរតម្លៃ | មិនបានសរសេរ `score = 85;` | តម្លៃចាស់នៅដដែល | កំណត់តម្លៃថ្មី |
| `double` បង្ហាញ `.0` | `double price = 3;` | `3.0` | ធម្មតា; `double` តែងបង្ហាញចំណុចទសភាគ |
| ជ្រើសប្រភេទមិនសមស្រប | `int` សម្រាប់ GPA | ទិន្នន័យមិនគ្រប់ / កំហុស | ប្រើ `double` |

## I3. IDE and environment problems

| បញ្ហា | មូលហេតុដែលអាចកើតមាន | វិធីដោះស្រាយ |
|---|---|---|
| IDE គូសក្រហមលើអថេរ | កំហុសប្រភេទ ឬឈ្មោះ | ចង្អុលកណ្តុរលើកន្លែងក្រហម អានសារ ហើយកែតាមតារាងខាងលើ |
| លទ្ធផលមិនប្តូរ ក្រោយកែកូដ | មិនបាន Run ឡើងវិញ ឬមើលផ្ទាំងចាស់ | ចុច Run ម្តងទៀត |
| ឯកសារ និង class ឈ្មោះខុសគ្នា | ភ្លេចក្បួន Week 1 | ប្តូរឈ្មោះឱ្យដូចគ្នា (`StudentProfile` → `StudentProfile.java`) |
| អក្សរខ្មែរក្នុង output ក្លាយជា `???` | Console/encoding | **បង្ហាញតែអក្សរអង់គ្លេសក្នុង output** (ដូច Week 1) |

---

*End of Week 2 Lesson Content.* Continue with `Week-02-Teacher-Guide.md`.

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 2*
