# Week 1 PowerPoint Outline — Introduction to Java Programming
### គ្រោងស្លាយ — មេរៀនទី ១ (១០ ស្លាយ)

**COMP 3151 | Java Programming I | JDK 25 LTS + IntelliJ IDEA or VS Code**

> **Status: REVISION 2 — DRAFT for instructor review.** Updated for IntelliJ IDEA **or** VS Code and the Moodle homework quiz. This is an outline only (Markdown). A `.pptx` file will be generated only if you request it.
>
> **Design suggestions:** large font (≥ 28 pt for text, ≥ 24 pt for code); a monospace font for code (e.g. Consolas); one idea per slide; dark code background with light text; keep Khmer text short. Code on slides uses English text only. All code shown was compiled and run with JDK 25.

**Slide timing guide (matches the 60-minute plan):** Slides 1 → Welcome (0:00–0:05) · Slides 2–4, 8, 9 → Concept explanation (0:05–0:15) · Slides 5–7 → used during the Live demo (0:15–0:30) · Slide 10 → Summary (0:55–1:00).

---

## Slide 1 — Welcome to Java Programming I

**Title:** COMP 3151 · Java Programming I — សូមស្វាគមន៍!

**Key points:**
- ១៦ សប្តាហ៍ · ១ ម៉ោង/សប្តាហ៍ · Java 25 LTS + IntelliJ IDEA ឬ VS Code
- ការវាយតម្លៃ: វត្តមាន ១០% · Midterm ១០% · កិច្ចការ ៣០% · Final ៥០%
- គោលដៅថ្ងៃនេះ: **run កម្មវិធី Java ដំបូង**

**Teacher notes:**
- ស្វាគមន៍និស្សិត។ សួរ "តើនរណាធ្លាប់សរសេរកម្មវិធី?" និង "តើនរណាដំឡើង JDK 25 និង IntelliJ រួច?" (លើកដៃ)។
- ប្រាប់ថា "កំហុសជារឿងធម្មតា។ អ្នកសរសេរកម្មវិធីគ្រប់គ្នាជួបកំហុសរាល់ថ្ងៃ។"
- កុំចំណាយលើ ៥ នាទីនេះលើសកំណត់។

---

## Slide 2 — What is Programming? (ការសរសេរកម្មវិធីជាអ្វី?)

**Key points:**
- Program = បញ្ជីជំហានសម្រាប់កុំព្យូទ័រ
- Programming language = ភាសាសម្រាប់សរសេរជំហាននោះ (ឧ. Java)
- កុំព្យូទ័រធ្វើតាម **អ្វីដែលយើងសរសេរ** ទាំងស្រុង

**Visual:** តារាងពីរជួរ — Recipe (រូបមន្តធ្វើម្ហូប) ↔ Program (កម្មវិធី): រូបមន្ត ↔ source code · ជំហាន ↔ statement · អ្នកចម្អិន ↔ កុំព្យូទ័រ · ម្ហូប ↔ output

**Teacher notes:**
- សួរ: "បើរូបមន្តសរសេរខុសមួយជំហាន តើម្ហូបចេញមកយ៉ាងម៉េច?" → ភ្ជាប់ទៅកូដ។
- គ្រូនិយាយថា កុំព្យូទ័រ "ស្តាប់បង្គាប់ តែមិនឆ្លាតខ្លួនឯង"។

---

## Slide 3 — Where is Java Used? (Java ប្រើនៅទីណា?)

**Key points:**
- Back-end និងប្រព័ន្ធធំៗ (ធនាគារ ក្រុមហ៊ុន)
- កម្មវិធី Android (Java ឬ Kotlin)
- ហ្គេម: Minecraft Java Edition
- ឧបករណ៍អ្នកអភិវឌ្ឍន៍ (IntelliJ IDEA ខ្លួនឯង)
- Java ≠ JavaScript!

**Teacher notes:**
- កុំអះអាងថា "Java ល្អបំផុត" ឬប្រើតួលេខទីផ្សារដោយមិនបានពិនិត្យប្រភពថ្មី។ និយាយថា "ប្រើយ៉ាងទូលំទូលាយ និងជាភាសាដំបូងល្អ"។
- សួរ: "តើអ្នកស្គាល់កម្មវិធីណាដែលអាចសរសេរដោយ Java?"

---

## Slide 4 — How Java Works: JDK, javac and JVM

**Key points:**
- `.java` (source code) → **javac** → `.class` (bytecode) → **JVM** → Output
- **javac** = អ្នកបកប្រែ (compile)
- **JVM** = អ្នកដំណើរការ (run)
- **JDK** = ប្រអប់ឧបករណ៍ពេញលេញ (មាន javac + JVM + ...)
- "Write Once, Run Anywhere"

**Visual (diagram):**

```text
HelloWorld.java  ──javac──►  HelloWorld.class  ──java (JVM)──►  Output
 (source code)    compile      (bytecode)          run
```

**Teacher notes:**
- គូរដ្យាក្រាមលើក្តារ ហើយសួរនិស្សិតឱ្យបំពេញ។
- ឧបមា: bytecode = ឯកសារ PDF; JVM = កម្មវិធីអាន PDF; PDF តែមួយបើកបានលើគ្រប់ឧបករណ៍។
- កំហុសធម្មតា: "JDK = JVM" (ទេ JVM ជាផ្នែកក្នុង JDK)។

---

## Slide 5 — Setup Check: JDK 25 and an IDE (IntelliJ IDEA or VS Code)

**Key points:**
- ពិនិត្យ JDK ក្នុង Command Prompt: `java --version` · `javac --version`
- ត្រូវបង្ហាញលេខ **25**
- **IntelliJ IDEA:** New Project → Name → Java → Build system: IntelliJ → JDK 25 → ដោះ "Add sample code" → Create → New Java Class → ▶ Run
- **VS Code:** ដំឡើង Extension Pack for Java → Open Folder → New File `HelloWorld.java` → ▶ Run Java

**Code on slide:**

```text
java --version
javac --version
```

```text
openjdk 25.0.4.1 2026-08-18
javac 25.0.4.1
```

**Teacher notes:**
- Live demo D1 + D2 (6 នាទី)។ ធ្វើតាមដំណើរពិតលើអេក្រង់ ព្រោះនិស្សិតនឹងធ្វើដូចគ្នា។
- ពិនិត្យលើកុំព្យូទ័ររបស់អ្នក មុនថ្នាក់ ថា JDK ក្នុង PATH ឬអត់ (មើល Teacher Guide)។
- ប្រសិនបើនិស្សិតមិនទាន់តំឡើង ឱ្យតំឡើងអំឡុងពេលហាត់ស្មើគ្នា។

---

## Slide 6 — Your First Program: Hello World

**Key points:**
- ឈ្មោះឯកសារ = ឈ្មោះ class: `HelloWorld.java`
- `main` = ចំណុចចាប់ផ្តើមកម្មវិធី
- `;` បញ្ចប់ប្រយោគបញ្ជា · `" "` ដាក់អត្ថបទ

**Code on slide:**

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

**Output on slide:**

```text
Hello, World!
```

**Teacher notes:**
- វាយកូដផ្ទាល់ (live) ពន្យល់ម្តងមួយបន្ទាត់។ ឧបមា: class = ផ្ទះ; main = ទ្វារមុខ។
- `public static void main(String[] args)` ឱ្យចាំជាទម្រង់ថេរសិន។ ប្រាប់ថា `void` និង method នឹងរៀននៅ Week 7 ហើយ `static` នៅ Week 10។
- សួរមុន Run: "តើនឹងបង្ហាញអ្វី?"
- បើ IntelliJ បង្កើត sample code ជាទម្រង់ `void main()` សូមបញ្ជាក់ថា ថ្នាក់នេះប្រើទម្រង់ប្រពៃណី។

---

## Slide 7 — print vs println

**Key points:**
- `println` = សរសេរហើយ **ចុះបន្ទាត់**
- `print` = សរសេរហើយ **នៅបន្ទាត់ដដែល**
- `println();` = បន្ទាត់ទទេ

**Code on slide:**

```java
System.out.print("Java ");
System.out.print("is ");
System.out.println("fun!");
System.out.println("Next line");
```

**Output on slide:**

```text
Java is fun!
Next line
```

**Teacher notes:**
- កូដនេះជាផ្នែកខ្លីពី `PrintVsPrintln.java`; បើចង់បង្ហាញពេញលេញ ប្រើឯកសារក្នុង `Java-Code-Examples/Week-01/`។
- សួរ: "ហេតុអ្វី `Java is fun!` នៅក្នុងបន្ទាត់តែមួយ?"
- រំលឹកពីការភ្លេចដកឃ្លាក្នុងអត្ថបទ (`"Java "`)។

---

## Slide 8 — Comments and Naming Conventions

**Key points:**
- Comment = កំណត់ចំណាំសម្រាប់មនុស្ស (compiler មិនអាន)
- `// ខ្លី` · `/* វែង */`
- ឈ្មោះ class: **PascalCase** (`HelloWorld`, `StudentCard`)
- ឈ្មោះឯកសារ = ឈ្មោះ class + `.java`
- Indentation: ៤ ដកឃ្លាក្នុងគ្រប់ `{ }`
- Java ប្រកាន់អក្សរធំ-តូច

**Code on slide:**

```java
// single-line comment
/* multi-line
   comment */
System.out.println("Hello");   // end-of-line comment
```

**Teacher notes:**
- ឧបមា: comment = sticky note; naming convention = ទម្រង់ឈ្មោះអាសយដ្ឋានលើសំបុត្រ។
- បង្ហាញ commenting out: ដាក់ `//` មុនបន្ទាត់មួយ ហើយ run → បន្ទាត់នោះមិនបង្ហាញ។
- ពន្យល់ថា ក្នុង Week 1 គ្រូនឹងរៀបចំ output ជាអក្សរអង់គ្លេស ដើម្បីជៀសវាងបញ្ហា console។

---

## Slide 9 — Reading Compiler Errors (អានសារកំហុស)

**Key points:**
- Compiler = គ្រូពិនិត្យអត្ថបទ
- សារកំហុសប្រាប់៖ **ឯកសារ · បន្ទាត់ · ប្រភេទកំហុស · `^`**
- អានកំហុស **ទីមួយ** ជាមុន; កែម្តង ១ កំហុស; compile ម្តងទៀត

**Code and message on slide (real JDK 25 output):**

```java
public class ErrorMissingSemicolon {
    public static void main(String[] args) {
        System.out.println("Hello")
    }
}
```

```text
ErrorMissingSemicolon.java:3: error: ';' expected
        System.out.println("Hello")
                                   ^
1 error
```

**Teacher notes:**
- សួរនិស្សិត៖ "កំហុសនៅបន្ទាត់ណា? Compiler ចង់បានអ្វី?"
- បង្ហាញថា `^` ចង្អុលទៅទីតាំងដែលត្រូវមាន `;`។
- កំហុសញឹកញាប់ក្នុង Week 1: `;` ភ្លេច · `system` ជំនួស `System` · `"` មិនបិទ · `}` ខ្វះ · ឈ្មោះឯកសារខុស។

---

## Slide 10 — Summary, Exercises and Homework

**Key points (សង្ខេប):**
1. កម្មវិធី = ជំហានសម្រាប់កុំព្យូទ័រ
2. `.java` → `javac` → `.class` → JVM
3. `class` + `main` + `;` + `{ }`
4. `println` ចុះបន្ទាត់ · `print` មិនចុះ
5. អានសារកំហុស ហើយកែម្តងមួយ

**Today's tasks:** Exercise 1 (Easy) · Exercise 2 (Normal) · Challenge (optional)

**Homework (due before Week 2):** online multiple-choice quiz on Moodle (12 questions)

**Next week:** Variables and Data Types (ទុកទិន្នន័យក្នុងកម្មវិធី)

**Teacher notes:**
- សួរ Quick assessment Q1, Q2, Q4 មុនស្លាយនេះ (មើល Teacher Guide C6)។
- ពន្យល់ការធ្វើ quiz លើ Moodle៖ កាលកំណត់ ចំនួនដងអាចធ្វើ និងរយៈពេល (តាមការកំណត់របស់គ្រូ)។
- ទុកពេល ១ នាទីសម្រាប់សំណួរ។

---

*End of PowerPoint outline. Ask for a `.pptx` file if you want me to generate it later.*

---
*Instructor: Mr. SET YUTH · COMP 3151 Java Programming I · 2026 · Week 1*
