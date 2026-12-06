# OOPs-mbmb — CMSC 23 OOP & Design Patterns Reviewer (Kotlin)

A structured study guide, runnable Kotlin code examples, and practice exam pack covering the **Object-Oriented Programming Paradigm** and **Design Patterns** exam coverage in Kotlin.

> Based on the [CMSC 23 Lecture Notes](https://howdoigithelp.github.io/CMSC23MDNotes/).

### Start Here (Recommended First Reads!)
- **Coming from C / C++?** Read [`00-kotlin-basics/KOTLIN_FOR_C_CPP_DEVS.md`](00-kotlin-basics/KOTLIN_FOR_C_CPP_DEVS.md) first to map Kotlin syntax directly to C/C++.
- **Feeling overwhelmed by all the topics?** Read [`07-exam-reviewer/BIG_PICTURE_STUDY_GUIDE.md`](07-exam-reviewer/BIG_PICTURE_STUDY_GUIDE.md) to see how OOP, SOLID, and all 10 Design Patterns fit into one story + a pattern decision tree.

---

## Study Roadmap

| # | Module | Topics Covered | Folder |
|---|--------|----------------|--------|
| 00 | **Kotlin Essentials** | Types, Collections, Null Safety, Kotlin OOP (`open`, `override`, `interface`, `abstract`, visibility), Exceptions | [`00-kotlin-basics/`](00-kotlin-basics/) |
| 01 | **OOP Fundamentals** | Object & Class, Data/Behavior/Organizational Abstraction, Data Hiding, Interface vs Implementation, Encapsulation, Inheritance, Polymorphism | [`01-oop-fundamentals/`](01-oop-fundamentals/) |
| 02 | **Class Relationships & UML** | Realization, Specialization, Weak Dependency, Aggregation, Composition, PlantUML Class Diagrams | [`02-class-relationships-and-uml/`](02-class-relationships-and-uml/) |
| 03 | **SOLID Principles** | SRP (God Class), OCP, LSP, ISP (Role Interfaces), DIP — with Bad vs Good Kotlin refactors | [`03-solid-principles/`](03-solid-principles/) |
| 04 | **Design Patterns Intro & Creational** | GoF Intro, **Factory Method**, **Abstract Factory**, *Singleton (Optional)* | [`04-design-patterns-intro-and-creational/`](04-design-patterns-intro-and-creational/) |
| 05 | **Structural Patterns** | **Decorator**, **Adapter**, *Composite (Optional)*, *Facade (Optional)* | [`05-structural-patterns/`](05-structural-patterns/) |
| 06 | **Behavioral Patterns** | **Strategy**, **State**, **Command**, **Observer**, **Template Method**, **Iterator** | [`06-behavioral-patterns/`](06-behavioral-patterns/) |
| 07 | **Exam Reviewer** | High-yield Cheat Sheet, 25 Interactive Flashcards, Mock Exam 1 & 2, Full Answer Keys | [`07-exam-reviewer/`](07-exam-reviewer/) |
| 08 | **Before vs After Refactors** | Smell-to-Pattern guide + 4 smelly-to-clean Kotlin refactoring labs | [`08-bad-vs-good-refactors/`](08-bad-vs-good-refactors/) |
| 09 | **UML Practice Drills** | UML-to-Kotlin translation checklist + 5 PlantUML/Mermaid drills & runnable solutions | [`09-uml-practice/`](09-uml-practice/) |
| 10 | **Multi-Pattern Capstones** | Full Kotlin mini-projects combining SOLID, Exceptions, Strategy, Observer, Abstract Factory, Decorator, State, Command | [`10-lab-exercises-practice/`](10-lab-exercises-practice/) |

---

## How to Run the Kotlin Examples

### Option 1: Kotlin Playground (Zero Setup)
Copy any `.kt` file into [play.kotlinlang.org](https://play.kotlinlang.org/) and click **Run**. Every `.kt` file in this repo is self-contained with its own `fun main()`.

### Option 2: Command Line (`kotlinc` + `java`)
```powershell
kotlinc path/to/File.kt -include-runtime -d out.jar
java -jar out.jar
```

---

## Recommended Study Order Before the Exam

1. Skim `00-kotlin-basics/NOTES.md` if you need a refresher on Kotlin syntax (`open`, `override`, `lateinit`, `?.`, `?:`, `object`).
2. Read `01` through `03` and pay close attention to **UML arrows** and **SOLID code smells** (like `is` type checks and fat interfaces).
3. Study `04` through `06` — for each pattern, memorize: **Problem**, **UML structure**, **Kotlin skeleton**, and **How it differs from similar patterns** (e.g., Strategy vs State, Factory Method vs Abstract Factory).
4. Review `07-exam-reviewer/CHEAT_SHEET.md`, then take `07-exam-reviewer/MOCK_EXAM.md` without peeking at `ANSWER_KEY.md`!
