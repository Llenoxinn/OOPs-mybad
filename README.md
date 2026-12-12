# CMSC 23 — Object-Oriented Programming & Design Patterns Reviewer (Kotlin)

![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Course](https://img.shields.io/badge/Course-CMSC%2023-0A66C2?style=flat-square)
![Focus](https://img.shields.io/badge/Topics-OOP%20%7C%20UML%20%7C%20SOLID%20%7C%20Design%20Patterns-2EA043?style=flat-square)

A structured, self-contained study repository featuring clear lecture notes, runnable Kotlin examples, UML translation drills, before-and-after refactoring labs, interactive flashcards, and practice exams covering **Object-Oriented Programming** and **Design Patterns**.

> Reference material adapted from the [CMSC 23 Lecture Notes](https://howdoigithelp.github.io/CMSC23MDNotes/).

---

## Start Here

- **Short on time or feeling overwhelmed?** Read **[`MASTER_REVIEWER.md`](MASTER_REVIEWER.md)** — the entire course (C/C++→Kotlin bridge, OOP, UML, SOLID, all 10 Core Design Patterns, code skeletons, and exam traps) compacted into **one single file**.
- **Want to test yourself right away?** Open [`07-exam-reviewer/FLASHCARDS.md`](07-exam-reviewer/FLASHCARDS.md) and [`07-exam-reviewer/MOCK_EXAM.md`](07-exam-reviewer/MOCK_EXAM.md).
- **Want everything in one printable PDF?** Open [`07-exam-reviewer/latex/LE2_COMPLETE_REVIEWER.pdf`](07-exam-reviewer/latex/LE2_COMPLETE_REVIEWER.pdf): Kotlin syntax for C/C++ programmers, full LE2 solutions, practice drills with solutions, Mock Exam 2 with expanded answers, and a pattern/SOLID/UML reference (source: [`LE2_COMPLETE_REVIEWER.tex`](07-exam-reviewer/latex/LE2_COMPLETE_REVIEWER.tex)).
- **Reviewing the 2nd Mock Exam (LE2)?** See [`07-exam-reviewer/LE2_MOCK_EXAM_SOLUTIONS.md`](07-exam-reviewer/LE2_MOCK_EXAM_SOLUTIONS.md) for worked answers, then drill with [`LE2_PRACTICE_DRILLS.md`](07-exam-reviewer/LE2_PRACTICE_DRILLS.md).
- **Want deeper examples or runnable `.kt` files?** Browse any individual module below.

---

## Curriculum & Study Modules

### Part I — Language & OOP Foundations
| # | Module | Key Topics Covered | Notes & Code |
| :-: | :--- | :--- | :--- |
| **00** | **Kotlin Essentials** | Types, collections, null safety (`?.`, `?:`), classes, constructors, `open`/`override`, interfaces, abstract classes, visibility, exceptions | [`00-kotlin-basics/`](00-kotlin-basics/) |
| **01** | **OOP Fundamentals** | Objects & classes, data/behavior/organizational abstraction, data hiding, interface vs implementation, encapsulation, inheritance, compile-time vs run-time polymorphism | [`01-oop-fundamentals/`](01-oop-fundamentals/) |
| **02** | **Class Relationships & UML** | Realization (`..|>`), specialization (`--|>`), weak dependency (`..>`), association (`-->`), aggregation (`o--`), composition (`*--`), PlantUML notation | [`02-class-relationships-and-uml/`](02-class-relationships-and-uml/) |
| **03** | **SOLID Principles** | SRP (God Class), OCP, LSP, ISP (Role Interfaces), DIP — with side-by-side bad vs. good Kotlin refactors | [`03-solid-principles/`](03-solid-principles/) |

### Part II — GoF Design Patterns
| # | Module | Key Topics Covered | Notes & Code |
| :-: | :--- | :--- | :--- |
| **04** | **Intro & Creational Patterns** | GoF overview, **Factory Method**, **Abstract Factory**, *Singleton (Optional)* | [`04-design-patterns-intro-and-creational/`](04-design-patterns-intro-and-creational/) |
| **05** | **Structural Patterns** | **Decorator**, **Adapter**, *Composite (Optional)*, *Facade (Optional)* | [`05-structural-patterns/`](05-structural-patterns/) |
| **06** | **Behavioral Patterns** | **Strategy**, **State**, **Command**, **Observer**, **Template Method**, **Iterator** | [`06-behavioral-patterns/`](06-behavioral-patterns/) |

### Part III — Practice, Refactors & Exam Prep
| # | Module | What's Included | Folder |
| :-: | :--- | :--- | :--- |
| **07** | **Exam Reviewer** | High-yield [Cheat Sheet](07-exam-reviewer/CHEAT_SHEET.md), 25 [Interactive Flashcards](07-exam-reviewer/FLASHCARDS.md), [Mock Exam 1](07-exam-reviewer/MOCK_EXAM.md) & [Mock Exam 2](07-exam-reviewer/MOCK_EXAM_2.md) with full answer keys, plus [LE2 Mock Exam Solutions](07-exam-reviewer/LE2_MOCK_EXAM_SOLUTIONS.md) and [LE2 Practice Drills](07-exam-reviewer/LE2_PRACTICE_DRILLS.md) | [`07-exam-reviewer/`](07-exam-reviewer/) |
| **08** | **Before vs. After Refactors** | Code-smell-to-pattern table and 4 smelly-to-clean Kotlin refactoring labs | [`08-bad-vs-good-refactors/`](08-bad-vs-good-refactors/) |
| **09** | **UML Practice Drills** | Step-by-step UML-to-Kotlin checklist, 5 PlantUML/Mermaid drills, and runnable Kotlin solutions | [`09-uml-practice/`](09-uml-practice/) |
| **10** | **Multi-Pattern Capstones** | Two complete Kotlin mini-systems combining SOLID, custom exceptions, and multiple Design Patterns | [`10-lab-exercises-practice/`](10-lab-exercises-practice/) |

---

## How to Run the Kotlin Examples

Every `.kt` file in this repository is self-contained with its own `fun main()`.

### Option A — Kotlin Playground (No Installation Required)
Copy any `.kt` file into [play.kotlinlang.org](https://play.kotlinlang.org/) and click **Run**.

### Option B — Local Command Line (`kotlinc` + `java`)
```bash
kotlinc path/to/Example.kt -include-runtime -d out.jar
java -jar out.jar
```

---

## Recommended Study Flow

1. **Bridge the syntax** with [`00-kotlin-basics/KOTLIN_FOR_C_CPP_DEVS.md`](00-kotlin-basics/KOTLIN_FOR_C_CPP_DEVS.md).
2. **Build the core foundations** by reading Modules `01` through `03` and completing [`09-uml-practice/UML_DRILLS.md`](09-uml-practice/UML_DRILLS.md).
3. **Master the 10 core patterns** in Modules `04` through `06`, focusing on the problem each solves, its UML structure, and how it differs from similar patterns (*Strategy vs. State*, *Factory Method vs. Abstract Factory*, *Decorator vs. Adapter*).
4. **Practice spotting smells** in Module `08` and see full multi-pattern architectures in Module `10`.
5. **Test yourself** using the [Flashcards](07-exam-reviewer/FLASHCARDS.md), [Mock Exam 1](07-exam-reviewer/MOCK_EXAM.md), and [Mock Exam 2](07-exam-reviewer/MOCK_EXAM_2.md), then keep the [Cheat Sheet](07-exam-reviewer/CHEAT_SHEET.md) handy for final review.
