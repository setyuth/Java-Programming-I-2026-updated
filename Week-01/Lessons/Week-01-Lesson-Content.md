# Week 1 — Introduction to Java Programming
### មេរៀនទី ១ — ការណែនាំអំពីការសរសេរកម្មវិធី Java

**COMP 3151 | Java Programming I | JDK 25 LTS + IntelliJ IDEA or VS Code | 60 minutes**

> **Status: REVISION 2 — DRAFT for instructor review (not approved).** Changes in this revision: students may use **IntelliJ IDEA or VS Code**; the weekly homework is now a **Moodle XML multiple-choice quiz**.
>
> **Testing note:** every Java program in this lesson was compiled with `javac --release 25` and run on OpenJDK 25.0.4.1, and all expected outputs and compiler messages below were copied from those real runs. The IntelliJ IDEA and VS Code steps were **not** tested in the IDEs themselves; they are written from general knowledge, and menu names may differ slightly between versions. Please try them once on your own machine before class.

---

# A. Lesson Overview

| Item | Detail |
|---|---|
| Week / Title | Week 1 — Introduction to Java Programming |
| Syllabus topics | What programming is; Java use cases; JDK and JVM; compile and run; JDK 25 setup; IntelliJ IDEA; first class and main method; Hello World; comments and naming conventions |
| Syllabus evidence | Create and run a Hello World program; explain the basic program structure |
| Related course outcomes | Outcome 1 (JDK, JVM, compile-and-run); starts Outcome 2 (create and run simple programs) |
| Prerequisites | None. Students only need basic computer skills (files, folders, installing software). |
| Strongly recommended before class | JDK 25 and **one IDE (IntelliJ IDEA or VS Code)** already installed (see the Pre-class Setup Guide below) |

## A1. Lesson description (ការពិពណ៌នាមេរៀន)

មេរៀននេះជាមេរៀនដំបូងនៃមុខវិជ្ជា Java Programming I។ និស្សិតនឹងរៀនថា ការសរសេរកម្មវិធី (programming) ជាអ្វី ហើយ Java ត្រូវបានគេប្រើនៅកន្លែងណាខ្លះ។ បន្ទាប់មក និស្សិតនឹងស្គាល់ JDK និង JVM និងដំណើរការ compile-and-run។ ក្រោយមក និស្សិតនឹងប្រើ IDE (IntelliJ IDEA ឬ VS Code) ដើម្បីសរសេរ និង run កម្មវិធី Java ដំបូងរបស់ខ្លួន គឺ **Hello World**។ ចុងក្រោយ និស្សិតរៀនអំពីកំណត់ចំណាំ (comment) ក្បួនដាក់ឈ្មោះ (naming convention) និងរបៀបអានសារកំហុស (error message) ងាយៗ។

## A2. Learning objectives (គោលបំណងនៃការសិក្សា)

នៅចុងម៉ោងសិក្សា និស្សិតអាច៖

1. **Explain** — ពន្យល់ថា កម្មវិធី (program) និងការសរសេរកម្មវិធី (programming) ជាអ្វី ដោយប្រើពាក្យសាមញ្ញរបស់ខ្លួនឯង។
2. **List** — រាយឧទាហរណ៍កន្លែងប្រើប្រាស់ Java យ៉ាងតិច ៣។
3. **Distinguish** — ពន្យល់ភាពខុសគ្នារវាង JDK និង JVM។
4. **Describe** — រៀបរាប់ដំណើរការ compile-and-run: `.java` → `javac` → `.class` → JVM → លទ្ធផល (output)។
5. **Verify** — ពិនិត្យថា JDK 25 ត្រូវបានតំឡើង ដោយប្រើ `java --version` និង `javac --version`។
6. **Create and run** — បង្កើត project (ឬបើកថតគម្រោង) ក្នុង IDE (IntelliJ IDEA ឬ VS Code) ហើយសរសេរ និង run កម្មវិធី Hello World។
7. **Identify** — ចង្អុលបង្ហាញផ្នែកសំខាន់ៗនៃកម្មវិធី Java: class, main method, statement, curly braces `{ }`, semicolon `;`។
8. **Use** — ប្រើ `System.out.println` និង `System.out.print` ដើម្បីបង្ហាញអត្ថបទ។
9. **Apply** — សរសេរ comment និងដាក់ឈ្មោះ class តាម naming convention។
10. **Read** — អានសារកំហុស (error message) ពី compiler ហើយកែកំហុសសាមញ្ញៗ។

## A3. Expected learning outcomes (លទ្ធផលដែលរំពឹងទុក)

By the end of the session each student should be able to show, on their own computer:

- `java --version` and `javac --version` displaying version 25 (or the IDE configured to use JDK 25).
- A working `HelloWorld` program that they typed themselves and ran in their IDE (IntelliJ IDEA or VS Code).
- At least one more program that prints several lines using both `println` and `print`.
- A correct oral explanation of "JDK vs JVM" and "what `javac` does".
- Correct reading of one compiler error (the file name, the line number, and the problem).

## A4. Required materials

| For the instructor | For the students |
|---|---|
| Computer with JDK 25 and your IDE (IntelliJ IDEA and/or VS Code), projector | Laptop (or lab computer) with JDK 25 and an IDE (IntelliJ IDEA **or** VS Code) |
| Slides (see `PowerPoint-Outlines/Week-01-Slides-Outline.md`) | Student worksheet (`Student-Worksheets/Week-01-Student-Worksheet.md`) |
| Code files in `Java-Code-Examples/Week-01/` | Notebook / pen for notes |
| Teacher guide and answer key | Access to the e-learning (Moodle) system for the homework quiz |
| A terminal / Command Prompt window ready | |

---

# Pre-class Setup Guide (សម្រាប់និស្សិត — ត្រូវធ្វើមុនថ្នាក់ ឬនៅដើមថ្នាក់)

> Share this with students **at least one week before** Week 1 if possible. Setup problems can easily use 15–20 of the 60 minutes.

## Step 1. តំឡើង JDK 25

ជម្រើស A (ងាយជាងគេ — តាម IntelliJ ប្រសិនបើប្រើ IntelliJ): ធ្វើតាមជំហាន IntelliJ ខាងក្រោម ហើយក្នុង New Project ជ្រើស JDK → **Download JDK** → Version **25** → ជ្រើស Vendor (ឧ. Eclipse Temurin ឬ Oracle OpenJDK) → Download។

ជម្រើស B (តំឡើងដោយខ្លួនឯង): ទាញយក JDK 25 ពី https://www.oracle.com/java/technologies/downloads/ (ឬ OpenJDK distribution ផ្សេងដែលជា JDK 25) ហើយតំឡើង។

> **Teacher note:** a JDK that IntelliJ downloads for itself is usually **not** added to the system PATH. That means `java --version` in Command Prompt may fail even though IntelliJ works. For the command-line demo (`javac` / `java`) you need the JDK installed with Option B (and PATH set), or run the commands from IntelliJ's built-in **Terminal** tab only if it finds `javac`. Check this on your own computer before class.

## Step 2. ពិនិត្យការតំឡើង (Verify)

បើក Command Prompt (Windows: ចុច Windows key → វាយ `cmd`) រួចវាយ៖

```text
java --version
javac --version
```

លទ្ធផលត្រូវតែបង្ហាញលេខ **25** ឧទាហរណ៍ (លេខ update និង vendor អាចខុសគ្នា):

```text
openjdk 25.0.4.1 2026-08-18
javac 25.0.4.1
```

(ជាមួយ Oracle JDK បន្ទាត់ទីមួយអាចចាប់ផ្តើមដោយ `java 25...` ជំនួស `openjdk 25...`។)

## Step 3. ជ្រើសរើស IDE មួយ (IntelliJ IDEA ឬ VS Code)

និស្សិតអាចប្រើ **IntelliJ IDEA** ឬ **Visual Studio Code (VS Code)** (ត្រូវការតែមួយប៉ុណ្ណោះ)។ លទ្ធផលនៃកម្មវិធីដូចគ្នាទាំងពីរ។

**ជម្រើស 1 — IntelliJ IDEA:** ទាញយកពី https://www.jetbrains.com/idea/download/ ហើយប្រើកំណែឥតគិតថ្លៃ (free edition) ដែលមានសម្រាប់ Java។ កំណែផ្សេងៗអាចមានឈ្មោះ ឬ menu ខុសគ្នាបន្តិចបន្តួច។

**ជម្រើស 2 — VS Code:**

1. តំឡើង JDK 25 ដោយខ្លួនឯង (Step 1 ជម្រើស B) ព្រោះ VS Code ប្រើ JDK ដែលមាននៅក្នុងកុំព្យូទ័រ។
2. ទាញយក VS Code ពី https://code.visualstudio.com/ ហើយតំឡើង។
3. បើក VS Code → ផ្ទាំង **Extensions** (`Ctrl+Shift+X`) → ស្វែងរក **"Extension Pack for Java"** (ពី Microsoft) → ចុច **Install**។
4. ប្រើកំណែថ្មីនៃ extension ដើម្បីឱ្យគាំទ្រ Java 25។

> **Teacher note:** please confirm on your own machine that the current Extension Pack for Java detects JDK 25 and runs a Java 25 program (Command Palette → **Java: Configure Java Runtime** shows the detected JDKs). I could not test VS Code in this environment.

## Step 4. ដំឡើងបានជោគជ័យនៅពេលណា?

- [ ] `javac --version` បង្ហាញ 25.x (ឬ IDE ប្រើ JDK 25)
- [ ] IDE (IntelliJ IDEA ឬ VS Code) បើកបាន ហើយបង្កើត/បើកថតគម្រោងថ្មីបាន

---

# B. Detailed Lesson Content

> Format for every concept: **Definition → Khmer explanation → English terminology → Analogy → Syntax → Code → Line-by-line → Expected output → Common mistakes.**

---

## B1. What is Programming? (ការសរសេរកម្មវិធីជាអ្វី?)

**Definition (English):** A *program* is a list of instructions that tells a computer what to do. *Programming* is the process of writing, testing and fixing those instructions using a *programming language*.

**ការពន្យល់ជាភាសាខ្មែរ:**
កុំព្យូទ័រមិនអាចគិតខ្លួនឯងបានទេ។ វាធ្វើតែអ្វីដែលយើងប្រាប់វាប៉ុណ្ណោះ ហើយត្រូវប្រាប់ជាជំហានៗ តាមលំដាប់លំដោយ។ បញ្ជីជំហានទាំងនោះហៅថា **កម្មវិធី (program)**។ យើងសរសេរជំហានទាំងនោះដោយប្រើ **ភាសាសរសេរកម្មវិធី (programming language)** ដូចជា Java។ អត្ថបទដែលយើងសរសេរហៅថា **កូដ (code)** ឬ **source code**។

**English terminology:** program, programming, programming language, code, source code, instruction.

**ឧបមា (Analogy):**
ការសរសេរកម្មវិធីប្រៀបដូចការសរសេរ **រូបមន្តធ្វើម្ហូប (recipe)**។ កុំព្យូទ័រជាអ្នកចម្អិនម្ហូបដែលស្តាប់បង្គាប់ខ្លាំង តែមិនឆ្លាតខ្លួនឯង។ បើរូបមន្តសរសេរខុសមួយជំហាន ម្ហូបក៏ខុសដែរ។

| Recipe (រូបមន្តធ្វើម្ហូប) | Program (កម្មវិធី) |
|---|---|
| រូបមន្ត | Source code |
| ជំហាននីមួយៗ | Statement (ប្រយោគបញ្ជា) |
| អ្នកចម្អិនម្ហូប | កុំព្យូទ័រ |
| ម្ហូបដែលចេញមក | Output (លទ្ធផល) |

**Common mistakes / misunderstandings:**
- "កុំព្យូទ័រឆ្លាត វាយល់ពីអ្វីដែលខ្ញុំចង់មានន័យ" → **ខុស។** កុំព្យូទ័រធ្វើតាមអក្សរ និងសញ្ញាដែលយើងសរសេរប៉ុណ្ណោះ។
- "ការសរសេរកម្មវិធីត្រូវការពូកែគណិតវិទ្យាខ្លាំង" → ការគិតជាជំហានៗ (logic) សំខាន់ជាង។ គណិតវិទ្យាសាមញ្ញគ្រប់គ្រាន់សម្រាប់ដើមដំបូង។

---

## B2. What is Java and Where is it Used? (Java ជាអ្វី ហើយប្រើនៅទីណា?)

**Definition (English):** Java is a general-purpose, object-oriented programming language first released in 1995 (originally at Sun Microsystems, now maintained by Oracle and the open-source community). It is designed so that the same program can run on many different operating systems.

**ការពន្យល់ជាភាសាខ្មែរ:**
Java ជាភាសាសរសេរកម្មវិធីដែលមានអាយុជាង ៣០ ឆ្នាំ ប៉ុន្តែនៅតែត្រូវបានប្រើយ៉ាងទូលំទូលាយ។ គោលគំនិតសំខាន់របស់វាគឺ **"Write Once, Run Anywhere"** ដែលមានន័យថា សរសេរម្តង ហើយ run បានលើច្រើនប្រព័ន្ធប្រតិបត្តិការ (Windows, macOS, Linux)។

**កន្លែងប្រើប្រាស់ Java (Java use cases):**

| ប្រភេទ | ឧទាហរណ៍ |
|---|---|
| កម្មវិធីខាងក្រោយរបស់គេហទំព័រ និងប្រព័ន្ធធនាគារ (back-end / enterprise systems) | ប្រព័ន្ធធំៗរបស់ក្រុមហ៊ុន និងស្ថាប័នហិរញ្ញវត្ថុជាច្រើនប្រើ Java |
| កម្មវិធី Android | កម្មវិធី Android ជាច្រើនសរសេរដោយ Java ឬ Kotlin |
| ហ្គេម | Minecraft: Java Edition សរសេរដោយ Java |
| កម្មវិធី desktop និងឧបករណ៍អ្នកអភិវឌ្ឍន៍ | IntelliJ IDEA ខ្លួនឯង ក៏សរសេរដោយ Java និង Kotlin |
| ការវិភាគទិន្នន័យធំ (big data) | ឧបករណ៍ទិន្នន័យធំៗមួយចំនួនប្រើ Java |

> **Teacher note:** avoid saying "Java is the best / number one language." Say "Java is widely used and a strong first language because it teaches clear structure." Do not claim exact market-share numbers unless you have checked a current source.

**ហេតុអ្វីរៀន Java ជាភាសាដំបូង?** វាមានរចនាសម្ព័ន្ធច្បាស់លាស់ ជួយឱ្យស្គាល់គំនិតសំខាន់ៗ (variables, loops, methods, classes) ហើយអ្វីដែលរៀនអាចយកទៅប្រើជាមួយភាសាផ្សេងទៀតបាន។

**Common mistakes:**
- **Java ≠ JavaScript។** ពួកវាជាភាសាពីរផ្សេងគ្នា ទោះបីឈ្មោះស្រដៀងគ្នា។ (សួរនិស្សិតថា ធ្លាប់ឮឬទេ?)

---

## B3. JDK, JVM and the Compile-and-Run Process (JDK, JVM និងដំណើរការ compile-and-run)

**Definitions (English):**
- **Source code** — the `.java` file that you write.
- **Compiler (`javac`)** — a tool that checks your source code and translates it into **bytecode**.
- **Bytecode** — the `.class` file; a compact instruction format that is not tied to one operating system.
- **JVM (Java Virtual Machine)** — the program that reads and runs bytecode on your computer.
- **JDK (Java Development Kit)** — the full toolkit for developers: it contains `javac`, the `java` launcher, the JVM and other tools.

**ការពន្យល់ជាភាសាខ្មែរ:**
កុំព្យូទ័រមិនយល់ Java ដោយផ្ទាល់ទេ។ ដូច្នេះមាន ២ ជំហាន៖

1. **Compile (ចងក្រង)៖** `javac` ពិនិត្យកូដរបស់យើង បើគ្មានកំហុស វាបកប្រែជា **bytecode** ដាក់ក្នុងឯកសារ `.class`។
2. **Run (ដំណើរការ)៖** **JVM** អាន bytecode ហើយធ្វើតាមវាលើកុំព្យូទ័រ។

**ដំណើរការទាំងមូល (Diagram):**

```text
  HelloWorld.java        javac          HelloWorld.class          java (JVM)
  (source code)   ─────────────────►   (bytecode)        ─────────────────►   Output
  យើងសរសេរ          Compile (ចងក្រង)     ឯកសារដែលបានបកប្រែ        Run (ដំណើរការ)      លទ្ធផលលើអេក្រង់
```

**ឧបមា (Analogy):**
- **`javac`** ប្រៀបដូច **អ្នកបកប្រែ (translator)** ដែលបកប្រែអត្ថបទរបស់យើងទៅជាភាសាកណ្តាល។
- **Bytecode** ប្រៀបដូចឯកសារ **PDF** ហើយ **JVM** ប្រៀបដូចកម្មវិធីអាន PDF (PDF reader)។ ឯកសារ PDF តែមួយ អាចបើកបានលើ Windows, Mac និង Linux ព្រោះគ្រប់ម៉ាស៊ីនមានកម្មវិធីអាន PDF។ ដូចគ្នាដែរ bytecode តែមួយ run បានលើគ្រប់ប្រព័ន្ធដែលមាន JVM។ នេះជាមូលហេតុនៃ "Write Once, Run Anywhere"។
- **JDK** ប្រៀបដូច **ប្រអប់ឧបករណ៍ពេញលេញរបស់ជាង (toolbox)** ដែលមានទាំងឧបករណ៍សរសេរ/បកប្រែ (`javac`) និងម៉ាស៊ីនដំណើរការ (JVM)។

**Syntax / commands:**

```text
javac HelloWorld.java      (Compile: បង្កើតឯកសារ HelloWorld.class)
java HelloWorld            (Run: មិនត្រូវសរសេរ .class ឬ .java ទេ)
```

**Common mistakes:**
- សរសេរ `java HelloWorld.class` → **ខុស។** ត្រូវសរសេរ `java HelloWorld`។
- គិតថា JDK និង JVM ជារឿងតែមួយ → **ខុស។** JVM គ្រាន់តែជាផ្នែកមួយនៅក្នុង JDK។ (JDK = ឧបករណ៍ទាំងអស់ · JVM = ផ្នែកដែល run)
- ភ្លេច compile ពេលក្រោយកែកូដ ហើយ run ម្តងទៀត (ពេលប្រើ command line) → លទ្ធផលនៅតែជាកូដចាស់។ (IntelliJ compile ដោយស្វ័យប្រវត្តិពេលចុច Run។)

---

## B4. Verifying JDK 25 (ពិនិត្យការតំឡើង JDK 25)

**Definition:** Checking that the correct Java tools are installed and available.

**Khmer explanation:** មុនពេលសរសេរកម្មវិធី យើងត្រូវប្រាកដថាកុំព្យូទ័រមាន JDK កំណែ **25** ពិតប្រាកដ។ យើងប្រើពាក្យបញ្ជា (command) ពីរ។

```text
java --version
javac --version
```

**Expected output (example; the exact update number and vendor may differ):**

```text
openjdk 25.0.4.1 2026-08-18
javac 25.0.4.1
```

**Common mistakes:**
- `'javac' is not recognized as an internal or external command` (Windows) → JDK មិនទាន់ក្នុង PATH។ មើលផ្នែក Troubleshooting។
- `java --version` បង្ហាញកំណែផ្សេង (ឧ. 17 ឬ 21) → មានច្រើនកំណែក្នុងកុំព្យូទ័រ។ ក្នុង IntelliJ ត្រូវកំណត់ Project SDK ទៅ 25។

---

## B5. IDE — Create a Project and Run a Program (IntelliJ IDEA ឬ VS Code)

**Definition:** An **IDE (Integrated Development Environment)** is a program that combines a code editor, a compiler/runner and debugging tools in one window. Students may use **either IntelliJ IDEA or Visual Studio Code (VS Code)**; both are accepted and this lesson shows both.

**Khmer explanation:** IDE ប្រៀបដូច **ការិយាល័យពេញលេញ** សម្រាប់អ្នកសរសេរកម្មវិធី៖ មានកន្លែងសរសេរកូដ ប៊ូតុង Run និងកន្លែងបង្ហាញលទ្ធផល ទាំងអស់នៅក្នុងបង្អួចតែមួយ។ វាក៏ជួយបង្ហាញកំហុសជាក្រហម មុនពេលយើង run ផង។

### B5a. IntelliJ IDEA — បង្កើត project

**ជំហានបង្កើត project ដំបូង:**

1. បើក IntelliJ IDEA → ចុច **New Project**។
2. **Name:** `JavaProgramming1` (ប្រើអក្សរអង់គ្លេស គ្មានចន្លោះ)។ **Location:** ជ្រើសថតសម្រាប់រក្សាទុក។
3. **Language:** Java · **Build system:** IntelliJ · **JDK:** ជ្រើស **25** (ឬ Download JDK → 25)។
4. **ដោះធីក (uncheck) "Add sample code"** ដើម្បីឱ្យយើងសរសេរកូដដោយខ្លួនឯង។ បន្ទាប់មកចុច **Create**។
5. ក្នុងផ្ទាំង **Project** ខាងឆ្វេង ចុចខាងស្តាំលើថត **src** → **New** → **Java Class** → វាយ `HelloWorld` → ចុច Enter។
6. វាយកូដក្នុងឯកសារដែលបើកឡើង។
7. **Run:** ចុចព្រួញបៃតង ▶ ក្បែរ `main` ឬចុចខាងស្តាំក្នុង editor → **Run 'HelloWorld.main()'** (Windows/Linux: `Shift+F10`)។
8. លទ្ធផលបង្ហាញក្នុងផ្ទាំង **Run** នៅខាងក្រោម។

> **Teacher notes (please verify on your IntelliJ version):**
> - If you leave "Add sample code" checked, newer IntelliJ versions may generate a `Main` class. With a Java 25 project it may use Java 25's *simplified* `void main()` form (no `public static`). This course teaches the **traditional** `public static void main(String[] args)`. Ask students to delete generated sample code and type the traditional form themselves.
> - IntelliJ has shortcuts (Live Templates): typing `psvm` + `Tab` and `sout` + `Tab`. Their exact output depends on the IntelliJ version, so **first make students type everything by hand**, and introduce shortcuts only after they understand each word.
> - The new class may start with a `package ...;` line if the file is inside a package. That is fine.

### B5b. VS Code — បើកថតគម្រោង និង run កម្មវិធី

**ជំហាន:**

1. បង្កើតថតថ្មីក្នុងកុំព្យូទ័រ ឈ្មោះ `JavaProgramming1` (អក្សរអង់គ្លេស គ្មានចន្លោះ)។
2. VS Code → **File → Open Folder...** → ជ្រើសថតនោះ។ *(ជម្រើសមួយទៀត៖ `Ctrl+Shift+P` → វាយ **Java: Create Java Project...** → ជ្រើស **No build tools** → ជ្រើសថត → វាយឈ្មោះ project។)*
3. ក្នុងផ្ទាំង **Explorer** ចុច **New File** → វាយ `HelloWorld.java` → Enter។ *(បើ wizard បង្កើតថត `src` សូមដាក់ឯកសារក្នុង `src`។)*
4. វាយកូដដោយដៃ។ រង់ចាំឱ្យ Java extension ផ្ទុករួច (រង្វង់វិលនៅ status bar ខាងក្រោមបាត់)។
5. **Run:** ចុច **▶ Run Java** (ជ្រុងខាងលើស្តាំ) ឬចុច **Run** ដែលលេចនៅលើបន្ទាត់ `main`។
6. លទ្ធផលបង្ហាញក្នុងផ្ទាំង **Terminal** (ឬ **Debug Console**) នៅខាងក្រោម។
7. **Terminal ក្នុង VS Code:** `` Ctrl+` `` បើក terminal ដើម្បីប្រើ `javac` / `java` បាន (ប្រសិនបើ JDK នៅក្នុង PATH)។

> **Teacher notes (please verify on your VS Code version — not tested here):**
> - The **Create Java Project** wizard may generate a sample `App.java` that already contains a `main` method. Ask students to delete it or ignore it, and to run the file they created (`HelloWorld.java`), so two `main` classes do not confuse them.
> - If the **Run** button or the **Run | Debug** link above `main` does not appear, wait for the extension to finish loading, then check the JDK with **Java: Configure Java Runtime**.
> - Format code with **Format Document** (`Shift+Alt+F`).
> - The integrated terminal makes the command-line demo (`javac` / `java`) easy in one window.

**Common mistakes (IDE ទាំងពីរ):**
- បង្កើត class/ឯកសារដោយឈ្មោះមានចន្លោះ ឬអក្សរខ្មែរ (ឧ. `Hello World`) → ប្រើ `HelloWorld`។
- IntelliJ: ភ្លេចកំណត់ JDK → បង្ហាញ "Project JDK is not specified"។ ដោះស្រាយ៖ **File → Project Structure → Project → SDK**។
- VS Code: មិនទាន់ដំឡើង **Extension Pack for Java** ឬ JDK មិនត្រូវបានរកឃើញ → មិនមានប៊ូតុង Run។
- ចុច Run ពេលកំពុងបើកឯកសារដែលគ្មាន `main` → គ្មានអ្វី run។

---

## B6. The First Program: Hello World (កម្មវិធីដំបូង)

**Definition (English):** A *class* is the container that holds Java code. The *main method* is the entry point — the place where the JVM starts running your program. A *statement* is one instruction that ends with a semicolon `;`.

**ការពន្យល់ជាភាសាខ្មែរ:**
កម្មវិធី Java ទាំងអស់ត្រូវមាន **class** ហើយ class មួយដែលអាច run បាន ត្រូវមាន **main method**។ JVM ចាប់ផ្តើមធ្វើការពី `main` ជានិច្ច។

**ឧបមា:** class ប្រៀបដូច **ផ្ទះមួយ** ហើយ main method ប្រៀបដូច **ទ្វារមុខ** ដែលម្ចាស់ចូលចាប់ផ្តើមពីទីនោះ។ គ្មានទ្វារមុខ គឺចូលមិនបាន។

**Complete code — `HelloWorld.java`:**

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

**Expected output:**

```text
Hello, World!
```

**ពន្យល់ម្តងមួយបន្ទាត់ (Line-by-line):**

| បន្ទាត់ | កូដ | ពន្យល់ |
|---|---|---|
| 1 | `public class HelloWorld {` | `class` = បង្កើតផ្ទះ/កុងតឺន័រ។ `HelloWorld` = ឈ្មោះ class **ត្រូវដូចឈ្មោះឯកសារ** (`HelloWorld.java`)។ `public` = អ្នកណាក៏ចូលប្រើបាន។ `{` = ចាប់ផ្តើមខ្លឹមសារ class។ |
| 2 | `public static void main(String[] args) {` | នេះជា **main method** ជាចំណុចចាប់ផ្តើមកម្មវិធី។ សម្រាប់ពេលនេះ **ចាំជាទម្រង់ថេរ (fixed pattern)** ហើយសរសេរឱ្យត្រូវគ្រប់អក្សរ។ អត្ថន័យលម្អិតនឹងរៀននៅមេរៀនក្រោយ (`void` និង method នៅ Week 7, `static` នៅ Week 10)។ |
| 3 | `System.out.println("Hello, World!");` | បង្ហាញអត្ថបទ `Hello, World!` លើអេក្រង់ ហើយចុះបន្ទាត់ថ្មី។ អត្ថបទត្រូវដាក់ក្នុង **ក្រចកពីរ `" "`**។ បញ្ចប់ដោយ **semicolon `;`**។ |
| 4 | `}` | បិទ main method |
| 5 | `}` | បិទ class |

**ផ្នែកនៃបន្ទាត់ទី ៣ (System.out.println):**
- `System` = class ដែលមានស្រាប់ក្នុង Java library។
- `out` = ទីកន្លែងបញ្ចេញលទ្ធផល (អេក្រង់/console)។
- `println` = "print line" គឺបង្ហាញអត្ថបទហើយចុះបន្ទាត់។
- `( )` = ដាក់អ្វីដែលចង់បង្ហាញ។ `" "` = អត្ថបទ។ `;` = ចប់ប្រយោគបញ្ជា។

**ក្បួនសំខាន់ៗ (Rules):**
1. Java **ប្រកាន់អក្សរធំ-តូច (case-sensitive)**៖ `System` ≠ `system`, `main` ≠ `Main`។
2. គ្រប់ប្រយោគបញ្ជា (statement) ត្រូវបញ្ចប់ដោយ `;`។
3. គ្រប់ `{` ត្រូវមាន `}` ជាគូ។
4. ឈ្មោះឯកសារ = ឈ្មោះ `public class` + `.java`។

**Common mistakes:**

| កំហុស | ឧទាហរណ៍ខុស | ត្រឹមត្រូវ |
|---|---|---|
| ភ្លេច `;` | `System.out.println("Hi")` | `System.out.println("Hi");` |
| អក្សរតូច/ធំខុស | `system.out.println(...)` ឬ `System.out.Println(...)` | `System.out.println(...)` |
| ភ្លេចបិទក្រចកពីរ | `println("Hi);` | `println("Hi");` |
| ភ្លេចបិទ `}` | (class ឬ method មិនបិទ) | ដាក់ `}` ឱ្យគ្រប់គូ |
| ឈ្មោះ `main` ខុស | `mian`, `Main` | `main` |
| ឈ្មោះឯកសារមិនដូច class | `hello.java` សម្រាប់ `HelloWorld` | `HelloWorld.java` |

---

## B7. `print` vs `println` (បង្ហាញលទ្ធផល)

**Definition:** `System.out.println(...)` prints text and then moves to a new line. `System.out.print(...)` prints text and stays on the same line.

**ការពន្យល់ជាភាសាខ្មែរ:**
- `println` = សរសេរហើយ **ចុះបន្ទាត់ថ្មី** (ដូចចុចប៊ូតុង Enter)។
- `print` = សរសេរ **បន្តនៅបន្ទាត់ដដែល**។
- `println()` ដែលគ្មានអ្វីក្នុងវង់ក្រចក = **បន្ទាត់ទទេ** (empty line)។

**ឧបមា:** `print` ដូចសរសេរបន្តក្នុងបន្ទាត់ដដែលនៃសៀវភៅ ហើយ `println` ដូចសរសេរចប់ហើយចុះទៅបន្ទាត់ថ្មី។

**Complete code — `PrintVsPrintln.java`:**

```java
public class PrintVsPrintln {
    public static void main(String[] args) {
        // println prints the text and then moves to a NEW line
        System.out.println("Line 1 - using println");
        System.out.println("Line 2 - using println");

        // print prints the text and STAYS on the same line
        System.out.print("Java ");
        System.out.print("is ");
        System.out.print("fun!");

        // println() with nothing inside prints an empty line
        System.out.println();
        System.out.println();

        // mixing print and println
        System.out.print("Name: ");
        System.out.println("Sok Dara");
    }
}
```

**Expected output:**

```text
Line 1 - using println
Line 2 - using println
Java is fun!

Name: Sok Dara
```

> សម្គាល់: ក្រោយ `Java is fun!` មាន `println()` ពីរ។ ទីមួយបញ្ចប់បន្ទាត់ ទីពីរបង្កើតបន្ទាត់ទទេ។ ដូច្នេះមានបន្ទាត់ទទេមួយរវាង `Java is fun!` និង `Name: Sok Dara`។

**Common mistakes:**
- ប្រើ `print` ទាំងអស់ ហើយឆ្ងល់ថាហេតុអ្វីអក្សរជាប់គ្នាក្នុងបន្ទាត់តែមួយ។
- ភ្លេចដកឃ្លា (space) ក្នុងអត្ថបទ៖ `print("Java")` និង `print("is")` ទទួលបាន `Javais`។ ត្រូវសរសេរ `print("Java ")` (មានដកឃ្លាក្នុងក្រចកពីរ)។

---

## B8. Comments (កំណត់ចំណាំក្នុងកូដ)

**Definition (English):** A *comment* is text inside the source code that the compiler ignores. It is written for humans.

**ការពន្យល់ជាភាសាខ្មែរ:**
Comment ជាអត្ថបទក្នុងកូដដែល **compiler មិនអាន** ហើយមិនប៉ះពាល់លទ្ធផលទេ។ វាសម្រាប់មនុស្សអាន ដើម្បីពន្យល់ថាកូដធ្វើអ្វី ឬហេតុអ្វីសរសេរបែបនេះ។

**ឧបមា:** ដូចក្រដាសសម្គាល់ (sticky note) ដែលយើងបិទលើសៀវភៅ ដើម្បីរំលឹកខ្លួនឯង ឬប្រាប់អ្នកដទៃ។

**ប្រភេទ Comment ដែលរៀនក្នុង Week 1:**

| ប្រភេទ | Syntax | ប្រើពេលណា |
|---|---|---|
| Single-line comment | `// អត្ថបទ` | ពន្យល់ខ្លីលើបន្ទាត់តែមួយ |
| Multi-line comment | `/* អត្ថបទ ... */` | ពន្យល់វែង ឬកំណត់ត្រាកម្មវិធី (ឈ្មោះ អ្នកសរសេរ គោលបំណង) |

> ព័ត៌មាន៖ Java មាន comment ប្រភេទទីបី `/** ... */` (Javadoc) សម្រាប់បង្កើតឯកសារ។ យើងនឹងមិនប្រើនៅមេរៀននេះទេ។

**Complete code — `CommentsDemo.java`:**

```java
/*
 * Program : CommentsDemo
 * Purpose : Show the three kinds of comments in Java
 * Author  : Instructor
 * Week    : 1
 */
public class CommentsDemo {

    // This is a single-line comment. The compiler ignores it.
    public static void main(String[] args) {
        System.out.println("Comments are notes for humans."); // comment at the end of a line

        /* This is a multi-line comment.
           It can use many lines.
           The compiler ignores all of it. */
        System.out.println("The compiler never reads comments.");

        // System.out.println("This line is 'commented out', so it does NOT run.");
        System.out.println("End of program.");
    }
}
```

**Expected output:**

```text
Comments are notes for humans.
The compiler never reads comments.
End of program.
```

**ពន្យល់:**
- Comment ពហុបន្ទាត់ខាងលើគេ ជាកំណត់ត្រាកម្មវិធី (ឈ្មោះ គោលបំណង)។
- បន្ទាត់ `System.out.println("This line is 'commented out'...")` ត្រូវបានដាក់ `//` ពីមុខ ដូច្នេះវា **មិន run** (នេះហៅថា *commenting out*)។ ជាបច្ចេកទេសមានប្រយោជន៍ពេលសាកល្បងកូដ។

**Good habits (ទម្លាប់ល្អ):**
- សរសេរ comment ពន្យល់ **ហេតុអ្វី** ឬ **គោលបំណង** មិនមែនគ្រាន់តែថ្លែងឡើងវិញនូវអ្វីដែលកូដអះអាងស្រាប់ទេ។
- មិនចាំបាច់ comment គ្រប់បន្ទាត់។ ប្រើ comment តែពេលវាជួយឱ្យយល់កាន់តែងាយ។
- សរសេរ comment ជាភាសាអង់គ្លេសសាមញ្ញ ក្នុងឯកសារកូដ ដើម្បីជៀសវាងបញ្ហា encoding។

**Common mistakes:**
- ភ្លេចបិទ `*/` ក្នុង multi-line comment → កូដទាំងអស់ក្រោយវាក្លាយជា comment។ (IntelliJ បង្ហាញពណ៌ប្លែកឱ្យឃើញ។)
- ប្រើ `#` ឬ `<!-- -->` ជា comment (ជាភាសាផ្សេង) → ខុសក្នុង Java។

---

## B9. Naming Conventions and Code Style (ក្បួនដាក់ឈ្មោះ និងរចនាប័ទ្មកូដ)

**Definition (English):** A *naming convention* is an agreed style for writing names so that code is easy to read. Java programmers use **PascalCase** (also called UpperCamelCase) for class names.

**ការពន្យល់ជាភាសាខ្មែរ:**
ក្បួនដាក់ឈ្មោះមិនមែនជាក្បួន compiler ទេ ប៉ុន្តែជាការព្រមព្រៀងរបស់អ្នកសរសេរកម្មវិធីទូទាំងពិភពលោក ដើម្បីឱ្យអានកូដរបស់គ្នាបានងាយ។

**ឧបមា:** ដូចទម្រង់សរសេរអាសយដ្ឋានលើសំបុត្រ។ បើគ្រប់គ្នាប្រើទម្រង់ដូចគ្នា នោះអានបានលឿន។

**ក្បួនសម្រាប់ Week 1:**

| ក្បួន | ឧទាហរណ៍ល្អ | ឧទាហរណ៍មិនល្អ |
|---|---|---|
| ឈ្មោះ class ចាប់ផ្តើមដោយ **អក្សរធំ** និងប្រើ **PascalCase** | `HelloWorld`, `StudentCard` | `helloworld`, `hello_world` |
| ឈ្មោះ class មិនមានចន្លោះ | `MyProfile` | `My Profile` |
| ឈ្មោះ class មិនចាប់ផ្តើមដោយលេខ | `Week1Demo` | `1Demo` |
| ឈ្មោះឯកសារ = ឈ្មោះ `public class` + `.java` | `HelloWorld.java` | `hello.java` |
| ឈ្មោះមានន័យ (meaningful) | `StudentCard` | `abc`, `test123` |
| ប្រើអក្សរឡាតាំង (A–Z, a–z) និងលេខ សម្រាប់ឈ្មោះឯកសារ និង class | `MyProfile` | ឈ្មោះជាអក្សរខ្មែរ |
| **Indentation:** ចូលបន្ទាត់ ៤ ដកឃ្លា ក្នុងគ្រប់ `{ }` | ក្នុង `HelloWorld` ខាងលើ | កូដទាំងអស់ជាប់គែមឆ្វេង |
| ១ ប្រយោគបញ្ជា ក្នុង ១ បន្ទាត់ | | `a(); b(); c();` |

> **Tip:** IDE អាចរៀបចំ indentation ឱ្យដោយស្វ័យប្រវត្តិ៖ IntelliJ `Ctrl+Alt+L` · VS Code `Shift+Alt+F` (Format Document) (Windows/Linux)។ (សាកល្បងក្នុង IDE របស់អ្នក មុនបង្រៀន។)
>
> **មើលទៅមុខ:** ឈ្មោះ method និង variable នឹងប្រើ **camelCase** (ឧ. `calculateTotal`)។ យើងនឹងរៀននៅមេរៀនក្រោយ។

**Common mistakes:**
- ឈ្មោះឯកសារ `helloworld.java` តែ class ជា `HelloWorld` → error (មើល Troubleshooting)។
- ដាក់ឈ្មោះ class តាមអក្សរតូចទាំងអស់។ (compiler ទទួលយក ប៉ុន្តែផ្ទុយនឹង convention។)
- កូដមិនមាន indentation ធ្វើឱ្យពិបាកអាន និងពិបាកស្វែងរក `}` ដែលបាត់។

---

## B10. Reading a Compiler Error Message (អានសារកំហុស)

**Definition (English):** A *compile-time error* is a problem that the compiler finds **before** the program runs. The program will not be created until all such errors are fixed.

**ការពន្យល់ជាភាសាខ្មែរ:**
Compiler ប្រៀបដូចគ្រូពិនិត្យអត្ថបទ។ បើមានកំហុសអក្ខរាវិរុទ្ធ ឬវេយ្យាករណ៍ គ្រូនឹងមិនទទួលយក ហើយចង្អុលប្រាប់កន្លែងខុស។ សារកំហុសរបស់ Java ប្រាប់៖ **ឈ្មោះឯកសារ**, **លេខបន្ទាត់**, **ប្រភេទកំហុស** និង **សញ្ញា `^`** ចង្អុលទៅទីតាំងប្រហាក់ប្រហែល។

**ឧទាហរណ៍ពិត (real compiler output from JDK 25):**

កូដ `ErrorMissingSemicolon.java` ភ្លេច `;`:

```java
public class ErrorMissingSemicolon {
    public static void main(String[] args) {
        System.out.println("Hello")
    }
}
```

សារកំហុស:

```text
ErrorMissingSemicolon.java:3: error: ';' expected
        System.out.println("Hello")
                                   ^
1 error
```

**របៀបអាន:**

| ផ្នែកនៃសារ | អត្ថន័យ |
|---|---|
| `ErrorMissingSemicolon.java:3` | កំហុសនៅក្នុងឯកសារនេះ **បន្ទាត់ទី ៣** |
| `error: ';' expected` | Compiler រំពឹងថានឹងមាន `;` |
| បន្ទាត់កូដ + `^` | សញ្ញា `^` ចង្អុលកន្លែងដែល `;` ត្រូវមាន |
| `1 error` | មានកំហុសសរុប ១ |

**ក្បួនសំខាន់សម្រាប់អានកំហុស:**
1. អាន **កំហុសទីមួយ** (ខាងលើបំផុត) ជាមុន។ កំហុសក្រោយៗអាចកើតពីកំហុសទីមួយ។
2. មើលលេខបន្ទាត់ ប៉ុន្តែបើមើលបន្ទាត់នោះមិនឃើញកំហុស សូមមើលបន្ទាត់ **មុននោះ** ផង។
3. កែម្តង ១ កំហុស ហើយ compile/run ម្តងទៀត។
4. **កំហុស syntax ត្រូវបានរាយមុន** ហើយកំហុសប្រភេទ "cannot find symbol/package does not exist" អាចលេចឡើងក្រោយពេលកែ syntax រួច។ (សាកល្បងជាមួយកូដដែលមានកំហុសច្រើនក្នុងពេលតែមួយ។)

**ប្រភេទកំហុស (Types of errors) — សង្ខេប:**

| ប្រភេទ | ពេលណាកើតឡើង | ឧទាហរណ៍ |
|---|---|---|
| **Syntax / compile-time error** | មុន run (ពេល compile) | ភ្លេច `;`, ខុសអក្សរធំតូច |
| **Runtime error** | ពេលកំពុង run | (មេរៀនក្រោយៗ) ឧ. ចែកនឹង ០ |
| **Logical error** | កម្មវិធី run បាន តែលទ្ធផលខុស | សរសេរ `print` ជំនួស `println` |

---

## B11. Enrichment (optional, not required): Escape Sequences

> **Optional.** Teach only if time allows. It is needed only for the **Challenge** exercise (printing quotation marks).

សន្មតថាយើងចង់បង្ហាញអក្សរដែលមានសញ្ញាក្រចកពីរ `"` ក្នុងលទ្ធផល។ ព្រោះ `"` ប្រើសម្រាប់បើក/បិទអត្ថបទ យើងត្រូវដាក់ backslash `\` នៅពីមុខ៖

| សរសេរក្នុងកូដ | លទ្ធផល |
|---|---|
| `\"` | `"` (ក្រចកពីរ) |
| `\n` | ចុះបន្ទាត់ថ្មី |
| `\t` | ដកឃ្លាធំ (tab) |

```java
System.out.println("Caption: \"Java is fun!\"");
```

លទ្ធផល: `Caption: "Java is fun!"`

---

# I. Troubleshooting (ការដោះស្រាយបញ្ហា)

> All compiler and runtime messages below are real output from JDK 25 (`javac` / `java`). IntelliJ shows the same problems with red underlines and a message window; the wording is the same or very similar.

## I1. Compile-time (syntax) errors

| # | Message (JDK 25) | មូលហេតុ | វិធីកែ |
|---|---|---|---|
| 1 | `error: ';' expected` | ភ្លេចដាក់ `;` នៅចុងប្រយោគបញ្ជា | ដាក់ `;` ឱ្យត្រូវកន្លែង ដែលសញ្ញា `^` ចង្អុល (ឬចុងបន្ទាត់មុន) |
| 2 | `error: unclosed string literal` | ភ្លេចបិទក្រចកពីរ `"` | បិទអត្ថបទដោយ `"` |
| 3 | `error: reached end of file while parsing` | ភ្លេចបិទ `}` (មិនគ្រប់គូ) | រាប់ `{` និង `}` ឱ្យស្មើគ្នា ហើយប្រើ indentation ជួយមើល |
| 4 | `error: class Greeting is public, should be declared in a file named Greeting.java` | ឈ្មោះឯកសារមិនដូចឈ្មោះ `public class` | ប្តូរឈ្មោះឯកសារ ឬ class ឱ្យដូចគ្នា (ក្នុង IntelliJ ប្រើ **Refactor → Rename**) |

## I2. Compile-time errors about names (semantic errors)

| # | Message (JDK 25) | មូលហេតុ | វិធីកែ |
|---|---|---|---|
| 5 | `error: package system does not exist` | សរសេរ `system.out...` (s តូច) | ប្តូរជា `System` (S ធំ) |
| 6 | `error: cannot find symbol` + `symbol: method Println(String)` | សរសេរ `Println` (P ធំ) | ប្តូរជា `println` (p តូច) |

> សម្គាល់: សម្រាប់ `system.out.println` Java 25 មិនបង្ហាញ "cannot find symbol" ទេ តែបង្ហាញ **`package system does not exist`**។ នេះជារឿងធម្មតា ចាំថាបញ្ហាគឺអក្សរធំ-តូច។

**ឧទាហរណ៍សារពិត:**

```text
ErrorWrongCase.java:3: error: package system does not exist
        system.out.println("Hello");
              ^
1 error
```

```text
ErrorWrongMethodName.java:3: error: cannot find symbol
        System.out.Println("Hello");
                  ^
  symbol:   method Println(String)
  location: variable out of type PrintStream
1 error
```

## I3. Errors when running (កំហុសពេល run ក្នុង command line)

| # | Message | មូលហេតុ | វិធីកែ |
|---|---|---|---|
| 7 | `Error: Could not find or load main class HelloWorldX` + `Caused by: java.lang.ClassNotFoundException: HelloWorldX` | វាយឈ្មោះ class ខុស ឬមិនទាន់ compile ឬនៅខុសថត | ពិនិត្យឈ្មោះ (case-sensitive) ហើយ `javac` ម្តងទៀត ក្នុងថតត្រឹមត្រូវ |
| 8 | `Error: Main method not found in class ErrorNoMain, please define the main method as: public static void main(String[] args)` | សរសេរ `main` ខុស (ឧ. `mian`) ឬបាត់ | កែឱ្យជា `public static void main(String[] args)` |

ឧទាហរណ៍សារពិត (#8, class ដែល compile បាន តែគ្មាន `main` ត្រឹមត្រូវ):

```text
Error: Main method not found in class ErrorNoMain, please define the main method as:
   public static void main(String[] args)
or a JavaFX application class must extend javafx.application.Application
```

## I4. Setup and environment problems

| បញ្ហា | មូលហេតុដែលអាចកើតមាន | វិធីដោះស្រាយ |
|---|---|---|
| `'javac' is not recognized as an internal or external command` (Windows) | JDK មិនទាន់ក្នុង PATH ឬបើក Command Prompt មុនពេលតំឡើង | បិទបើក Command Prompt ថ្មី; ពិនិត្យ `JAVA_HOME` និង PATH ឱ្យបង្ហាញថត `bin` របស់ JDK 25។ ឬប្រើ IntelliJ សម្រាប់ run។ |
| `java --version` បង្ហាញកំណែ 8/11/17/21 | មាន JDK ច្រើនកំណែ | ដាក់ JDK 25 `bin` នៅមុនក្នុង PATH ឬប្រើ IntelliJ ជាមួយ SDK 25 |
| IntelliJ: "Project JDK is not specified" | មិនទាន់ជ្រើស SDK | **File → Project Structure → Project → SDK** → ជ្រើស 25 (ឬ Add SDK → Download JDK) |
| IntelliJ ប្រើ JDK ផ្សេងពី 25 | Project SDK ឬ Language level ខុស | ពិនិត្យ **Project Structure → Project** (SDK = 25, Language level = 25) |
| VS Code: គ្មានប៊ូតុង Run / គ្មាន "Run \| Debug" លើ `main` | Extension Pack for Java មិនទាន់ដំឡើង ឬកំពុងផ្ទុក ឬបើកឯកសារដោយមិនបានបើកថត | ដំឡើង extension; រង់ចាំឱ្យផ្ទុករួច; ប្រើ **File → Open Folder** |
| VS Code: រក JDK មិនឃើញ ឬប្រើ JDK ខុសកំណែ | មិនទាន់តំឡើង JDK 25 ឬ extension ប្រើ JDK ផ្សេង | តំឡើង JDK 25; `Ctrl+Shift+P` → **Java: Configure Java Runtime** ហើយពិនិត្យ JDK ដែលរកឃើញ |
| VS Code: មិនឃើញលទ្ធផល | មើលខុសផ្ទាំង | បើកផ្ទាំង **Terminal** ឬ **Debug Console** ខាងក្រោម |
| ឯកសារឈ្មោះ `HelloWorld.java.txt` | Windows លាក់ file extension | បើក File Explorer → View → **File name extensions** ហើយប្តូរឈ្មោះ |
| ចុច Run មិនកើតអ្វី | បើកឯកសារមិនមាន `main` ឬមិនបានជ្រើស class | បើកឯកសារដែលមាន `main` ហើយចុច ▶ ក្បែរ `main` |
| លទ្ធផលអក្សរខ្មែរបង្ហាញជា `???` ឬប្រអប់ | Console/font/encoding ជួនកាលមិនគាំទ្រអក្សរខ្មែរ | **Week 1: បង្ហាញតែអក្សរអង់គ្លេសក្នុង output។** សរសេរខ្មែរបានក្នុង comment ប៉ុន្តែយើងណែនាំអក្សរអង់គ្លេសក្នុងកូដ។ |

## I5. Logical mistakes (កម្មវិធី run បាន តែលទ្ធផលខុស)

| កំហុស | ឧទាហរណ៍ | លទ្ធផលដែលឃើញ | វិធីកែ |
|---|---|---|---|
| ប្រើ `print` ជំនួស `println` | `print("Hello"); print("World");` | `HelloWorld` ជាប់គ្នាក្នុងបន្ទាត់តែមួយ | ប្រើ `println` ឬដាក់ `print("Hello ")` |
| ភ្លេចដកឃ្លាក្នុងអត្ថបទ | `print("Name:"); println("Sok");` | `Name:Sok` | ដាក់ដកឃ្លា៖ `print("Name: ")` |
| ប្រើ `println()` ច្រើនពេក | ដាក់ `println();` ច្រើន | មានបន្ទាត់ទទេលើសចំណុះ | ពិនិត្យចំនួន |
| វាយអត្ថបទខុសតិចតួច | `"Hello World"` ជំនួស `"Hello, World!"` | លទ្ធផលខុសពីអ្វីដែលតម្រូវ | ប្រៀបធៀបជាមួយ expected output តួអក្សរម្តងមួយ |
| កែកូដ ប៉ុន្តែមើលលទ្ធផលចាស់ | មិនបាន Run ឡើងវិញ | លទ្ធផលមិនប្តូរ | ចុច Run ម្តងទៀត ហើយមើលផ្ទាំង Run ថ្មី |

---

*End of Week 1 Lesson Content.* Continue with `Week-01-Teacher-Guide.md` (teaching schedule, live coding, evaluation checklist).

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 1*
