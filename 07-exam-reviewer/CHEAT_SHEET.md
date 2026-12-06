# CMSC 23 OOP & Design Patterns — High-Yield Exam Cheat Sheet

---

## 1. UML Arrows Quick Reference (PlantUML)

| Relationship | Arrow | PlantUML | Meaning |
|---|---|---|---|
| **Specialization** | Solid + hollow triangle | `Sub --\|> Super` | *is-a* (inheritance / `open class`) |
| **Realization** | Dashed + hollow triangle | `Impl ..\|> Interface` | implements `interface` |
| **Weak Dependency** | Dashed + open arrow | `Client ..> Used` | *uses-a* (param / local var, NOT a field) |
| **Association** | Solid + open arrow | `A --> B` | *knows-a* (stored as a field) |
| **Aggregation** | Solid + **hollow** diamond | `Whole o-- Part` | *has-a* (part survives if whole is deleted) |
| **Composition** | Solid + **filled** diamond | `Whole *-- Part` | *owns-a* (part dies when whole is deleted) |

**Visibility:** `+` public, `-` private, `#` protected, `~` package/internal. *Italics* = abstract class/interface/method.

---

## 2. SOLID Principles in 30 Seconds

| Letter | Principle | Fix When Violated |
|---|---|---|
| **S** | Single Responsibility | Break up **God Classes**; delegate behavior to the object that owns the data; throw exceptions instead of handling them inside domain methods. |
| **O** | Open/Closed | Replace `when (x) { is A -> ... is B -> ... }` with an **interface/abstract method** so adding type `C` requires zero edits to existing code. |
| **L** | Liskov Substitution | Only inherit/realize if the subtype can replace the supertype **everywhere** without surprises or `UnsupportedOperationException`. |
| **I** | Interface Segregation | Split fat interfaces into focused **Role Interfaces** (e.g., `BreakableProp`, `BurnableProp`, `ClimbableProp`). |
| **D** | Dependency Inversion | Type fields & parameters as **interfaces** (`BorrowableItem`), never concrete classes (`Book`). |

---

## 3. All Covered Design Patterns at a Glance

| Pattern | Category | Core Intent | CMSC 23 Example |
|---|---|---|---|
| **Factory Method** | Creational | Subclasses override a factory method to pick which concrete product to create. | Online Marketplace Delivery |
| **Abstract Factory** | Creational | Factory interface creates a **family of related products** matching a theme. | Text-based Zelda (Overworld vs Dungeon) |
| *Singleton (opt)* | Creational | Single global instance (`object` in Kotlin). Often an anti-pattern (global state). | Catalog of Globals |
| **Decorator** | Structural | Wrap an object in layers sharing the **same interface** to stack behaviors dynamically. | Decorating Sentences |
| **Adapter** | Structural | Wrap an incompatible class to translate it into the **target interface** a client expects. | Printable Shipments |
| *Composite (opt)* | Structural | Tree structure treating leaf and container uniformly via one interface. | File System (Files & Folders) |
| *Facade (opt)* | Structural | Simple unified front-end over a complex multi-class subsystem. | Home Theater |
| **Strategy** | Behavioral | Swap interchangeable algorithms at runtime via composition. | Fraction Calculations |
| **State** | Behavioral | Object delegates to a State object that triggers automatic transitions to other states. | States of Matter (Solid/Liquid/Gas) |
| **Command** | Behavioral | Encapsulate a request/action as an object (enables queueing, logging, **Undo**). | Zooming through a Maze |
| **Observer** | Behavioral | One-to-many pub/sub: Subject notifies all subscribed Observers on state change. | Push Notifier (Weather & Headlines) |
| **Template Method** | Behavioral | Superclass locks the algorithm skeleton; subclasses override specific variable steps. | Brute Force Recipe |
| **Iterator** | Behavioral | Traverse a collection sequentially (`hasNext()`/`next()`) without exposing internals. | Collection Traversal |

---

## 4. "Don't Confuse These!" Exam Traps

| Pair | Key Difference |
|---|---|
| **Factory Method vs Abstract Factory** | Factory Method = **inheritance**, creates **1 product**. Abstract Factory = **composition**, creates a **family of related products**. |
| **Decorator vs Adapter** | Decorator keeps the **same interface** and stacks behaviors. Adapter converts an **incompatible interface** into a target interface. |
| **Strategy vs State** | Strategy = **client** chooses/swaps the algorithm; strategies don't know each other. State = **states** know neighboring states and transition the context automatically. |
| **Strategy vs Template Method** | Strategy uses **composition** (swaps whole algorithm at runtime). Template Method uses **inheritance** (locks skeleton, overrides steps at compile time). |
| **Aggregation vs Composition** | Aggregation (`o--`) = part exists **independently**. Composition (`*--`) = part's **lifetime depends** on the whole. |
| **Overloading vs Overriding** | Overloading = **compile-time** polymorphism (same name, different params). Overriding = **run-time** polymorphism (subclass replaces superclass method). |

---

## 5. Kotlin Exam Gotchas
1. Classes & methods are **`final` by default** → must add `open` to inherit/override.
2. Superclass inheritance calls constructor `class B : A()`; interface realization has **no `()`**: `class B : MyInterface`.
3. `val` = read-only reference; `var` = reassignable reference.
4. `?.` = safe call, `?:` = Elvis fallback, `!!` = force non-null (risks NPE).
5. `if` and `when` are **expressions** (no `?:` ternary operator like Java/C).
