# The Big Picture Study Guide — How All of CMSC 23 Connects

If OOP & Design Patterns feel like 30 disconnected definitions right now, **read this page first**. Every single topic in this exam is actually part of **one connected story**.

---

## 1. The Mindset Shift Coming from C / C++

In C, when you have different kinds of items (say `Book`, `Periodical`, `PC`), your instinct is to write:
- A `struct` with a `type` enum, and
- A big `switch (item.type)` function that handles all the logic in one place.

**That exact habit is what CMSC 23 teaches you to break!**
Why? Because in a large system, whenever you add a 4th item type (`Tablet`), you have to hunt down **every single `switch`/`if-else`** across 20 files and edit them — and if you miss one, you ship a bug.

**The OOP Mindset (Tell, Don't Ask):**
- **Don't ask** an object *"What type are you? Are you a Book? Are you a PC?"*
- **Tell** the object *"Compute your own due date!"* (`item.dueDate(borrowDate)`) via a shared **interface**.

Everything else in CMSC 23 — **Polymorphism**, **UML**, **SOLID**, and **all 10 Design Patterns** — is just a structured way of applying **"Tell, Don't Ask"** cleanly!

---

## 2. How SOLID Is Actually ONE Connected Chain (Not 5 Random Rules)

Read S → O → L → I → D as one story:

1. **S (SRP):** *"Stop putting everything in one God Class (`LibraryCard`). Let each class own its own job."*
2. **O (OCP):** *"Once each class owns its own job behind a common interface, you can add new classes (`Tablet`) without editing old `when` blocks."*
3. **L (LSP):** *"When you create subtypes/realizations to extend the system, make sure every subtype truly honors the parent's contract (no surprise crashes!)."*
4. **I (ISP):** *"Wait — what if a subtype (`StoneCliff`) can't honor a giant interface (`Prop`) because it can't burn or break? Split the giant interface into smaller **Role Interfaces** (`ClimbableProp`, `BurnableProp`, `BreakableProp`)!"*
5. **D (DIP):** *"Finally, make sure your high-level classes (`LibraryCard`) talk ONLY to those interfaces (`BorrowableItem`), never to concrete classes (`Book`)."*

See how they all lock together?
- **SRP** splits responsibilities.
- **OCP** makes them extensible.
- **LSP** keeps polymorphism safe.
- **ISP** keeps interfaces lean.
- **DIP** keeps classes decoupled.

---

## 3. The 3-Question Decision Tree: Picking Any Design Pattern

When an exam question describes a scenario and asks **"Which Design Pattern fits best?"**, walk through this flowchart:

```mermaid
flowchart TD
    Start["What is the MAIN problem?"] --> Q1{"Creating objects?"}
    Start --> Q2{"Wrapping / combining objects?"}
    Start --> Q3{"Behavior / communication?"}

    Q1 -->|"1 product per subclass"| FM["Factory Method"]
    Q1 -->|"Family of matching products"| AF["Abstract Factory"]
    Q1 -->|"Only 1 global instance (opt)"| SG["Singleton"]

    Q2 -->|"Same interface, stack layers"| DEC["Decorator"]
    Q2 -->|"Translate incompatible interface"| ADP["Adapter"]
    Q2 -->|"Tree of files & folders (opt)"| CMP["Composite"]
    Q2 -->|"Simple front-end for subsystem (opt)"| FAC["Facade"]

    Q3 -->|"Client swaps algorithm at runtime"| STR["Strategy"]
    Q3 -->|"Object auto-transitions modes"| STA["State"]
    Q3 -->|"Action as object / Undo-Redo"| CMD["Command"]
    Q3 -->|"1-to-many push notifications"| OBS["Observer"]
    Q3 -->|"Lock steps, override blanks"| TMP["Template Method"]
    Q3 -->|"Loop with hasNext() / next()"| ITR["Iterator"]
```

---

## 4. Recommended Zero-Overwhelm Study Plan

### Phase 1 — Remove Kotlin Friction (30 mins)
1. Read [`00-kotlin-basics/KOTLIN_FOR_C_CPP_DEVS.md`](../00-kotlin-basics/KOTLIN_FOR_C_CPP_DEVS.md) (maps C/C++ directly to Kotlin).
2. Skim [`00-kotlin-basics/NOTES.md`](../00-kotlin-basics/NOTES.md) for `open`, `override`, `?.`, `?:`, and `try/catch`.

### Phase 2 — Master OOP, UML & SOLID (1–2 hours)
1. Read `01-oop-fundamentals/NOTES.md` → `02-class-relationships-and-uml/NOTES.md` → `03-solid-principles/NOTES.md`.
2. Practice the 5 drills in [`09-uml-practice/UML_DRILLS.md`](../09-uml-practice/UML_DRILLS.md) (this locks in UML arrows + Kotlin syntax at the same time!).

### Phase 3 — Master the 10 Core Design Patterns (2 hours)
1. Read `04`, `05`, and `06` `NOTES.md`.
2. Don't memorize code line-by-line! Instead, for each pattern, make sure you can explain in 1 sentence:
   - **What problem it solves**
   - **What its UML shape looks like**
   - **How it differs from its "twin"** (Factory Method vs Abstract Factory, Decorator vs Adapter, Strategy vs State vs Template Method).
3. Skim [`08-bad-vs-good-refactors/`](../08-bad-vs-good-refactors/) to see smelly code turn into clean patterns.

### Phase 4 — Test Yourself (1 hour)
1. Flip through [`FLASHCARDS.md`](FLASHCARDS.md) (25 active-recall cards).
2. Take [`MOCK_EXAM.md`](MOCK_EXAM.md), check [`ANSWER_KEY.md`](ANSWER_KEY.md).
3. Take [`MOCK_EXAM_2.md`](MOCK_EXAM_2.md) (the tricky edge cases!), check [`ANSWER_KEY_2.md`](ANSWER_KEY_2.md).
4. Keep [`CHEAT_SHEET.md`](CHEAT_SHEET.md) open for your final 15-minute review before the exam!
