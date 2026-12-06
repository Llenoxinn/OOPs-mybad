# CMSC 23 Master Reviewer — Everything in One File (Kotlin)

> **Zero-Overwhelm Edition:** If you only read **one file** before the exam, read this. Every concept, UML rule, SOLID principle, and Design Pattern on your coverage is here — compact, complete, and written for someone who already knows C/C++.

## Quick Jump
1. [Kotlin in 3 Minutes (for C/C++ Devs)](#1-kotlin-in-3-minutes-for-cc-devs)
2. [OOP Paradigm & 3 Pillars](#2-oop-paradigm--3-pillars)
3. [Class Relationships & UML Arrows](#3-class-relationships--uml-arrows)
4. [SOLID Principles (One Connected Story)](#4-solid-principles-one-connected-story)
5. [Design Patterns Decision Tree + All 10 Core Patterns](#5-design-patterns-decision-tree--all-10-core-patterns)
6. [Twin Comparisons (Most Tested Exam Traps)](#6-twin-comparisons-most-tested-exam-traps)

---

## 1. Kotlin in 3 Minutes (for C/C++ Devs)

| C / C++ | Kotlin | Note |
|---|---|---|
| `const int x = 5;` / `int y = 5;` | `val x = 5` / `var y = 5` | `val` = locked, `var` = mutable; `;` optional |
| `printf("%s %d", n, x)` | `println("$n $x")` | String templates (`${expr}`) |
| `int add(int a, int b)` | `fun add(a: Int, b: Int): Int` | Return type at the end |
| `new Book("A")` | `Book("A")` | No `new`, no `delete` |
| `std::vector<int>` | `listOf(...)` / `mutableListOf(...)` | `listOf` is read-only |
| `switch (x) { ... break; }` | `when (x) { 1 -> ...; else -> ... }` | No `break` needed; returns a value |
| `a > b ? a : b` | `if (a > b) a else b` | `if` is an expression |
| `ptr ? ptr->len() : 0` | `ptr?.len() ?: 0` | `?.` safe call, `?:` fallback, `!!` force (crashes if null) |
| `virtual` method/class | `open` class & `open` fun | **Kotlin is `final` by default!** |
| `virtual void f() = 0;` | `interface` or `abstract fun f()` | No `()` when implementing an `interface` |

### The 4 Kotlin OOP Rules You MUST Know
1. **Classes & methods are `final` by default** → write `open class Animal` and `open fun speak()` to allow inheritance/overriding.
2. **Superclass has `()`, Interface has NO `()`** → `class Duck(n: String) : Bird(n), Flyable`.
3. **Constructor `val`/`var` creates a field** → `class Book(private val title: String)` declares + initializes `title` in 1 line.
4. **Exceptions** → Domain methods `throw CustomException("msg")`; callers `try { ... } catch (e: CustomException) { ... } finally { ... }`. (No `throws` clause in Kotlin.)

---

## 2. OOP Paradigm & 3 Pillars

- **Core Mindset Shift (from C):** Stop writing `struct` + big `switch (item.type)` functions. Instead of **asking** an object its type (`if (x is Book)`), **tell** it to do its own job (`item.dueDate()`) through a shared interface.
- **3 Abstractions of an Object:** **Data** (relevant attributes), **Behavior** (methods hiding mechanics), **Organizational** (grouping related data + behavior into domain entities).
- **Data Hiding:** Hide implementation (`private` fields), expose only a safe contract (`public` interface). Protects invariants and lets you refactor internals without breaking callers.

| Pillar | Plain-English Meaning | Key Exam Distinction |
|---|---|---|
| **Encapsulation** | Bundle data + methods and protect state via validated methods | Making fields `private` then adding dumb public getters/setters for everything defeats encapsulation! |
| **Inheritance** | Subclass (*Specialization*) reuses & extends Superclass (*is-a*) | 1 superclass max in Kotlin; prefer composition + interfaces when sharing roles |
| **Polymorphism** | Same call, different behavior depending on type | **Compile-time** = Method **Overloading** (same name, diff params). **Run-time** = Method **Overriding** (dynamic dispatch via interface/superclass). |

---

## 3. Class Relationships & UML Arrows

| Relationship | Arrow | PlantUML | Plain English | How It Looks in Kotlin |
|---|---|---|---|---|
| **Specialization** | Solid + hollow triangle | `Sub --\|> Super` | *is-a* (inheritance) | `class Dog : Animal()` |
| **Realization** | Dashed + hollow triangle | `Impl ..\|> Interface` | implements contract | `class Book : Borrowable` |
| **Weak Dependency** | Dashed + open arrow | `Client ..> Used` | *uses-a* (temporary) | `fun eat(food: Food)` (param/local ONLY, NOT a field) |
| **Association** | Solid + open arrow | `A --> B` | *knows-a* | Stored as a field (`val advisor: Advisor`) |
| **Aggregation** | Solid + **hollow** diamond | `Whole o-- Part` | *has-a* (independent) | Field passed in; **Part survives if Whole is deleted** (`Pond o-- Duck`) |
| **Composition** | Solid + **filled** diamond | `Whole *-- Part` | *owns-a* (dependent) | Field created inside Whole; **Part dies with Whole** (`Bird *-- Wing`) |

- **Class Box:** `(C)` Concrete, `(I)` *Interface*, `(A)` *Abstract*. *Italics* = abstract. Visibility: `+` public, `-` private, `#` protected, `~` package.
- **Delete Test:** Delete `Playlist` → `Song` still exists (**Aggregation** `o--`). Delete `House` → `Room` is gone (**Composition** `*--`).

---

## 4. SOLID Principles (One Connected Story)

Read **S → O → L → I → D** as a single chain:
1. **S — Single Responsibility (SRP):** Don't build a **God Class** (like `LibraryCard` calculating due dates for `Book`, `Periodical`, `PC` via `is` checks). Give each class **one** cohesive job. Domain methods **throw** exceptions; callers handle them.
2. **O — Open/Closed (OCP):** **Open for extension, closed for modification.** Replace `when (acc) { is Credit -> ...; is Debit -> ... }` inside `Bank` with `acc.applyMonthlyChange()`. Adding `SavingsAccount` requires **zero edits** to `Bank`. *(An empty `PayrollAccount.applyMonthlyChange() {}` is fine — it accurately models no monthly change.)*
3. **L — Liskov Substitution (LSP):** Every subtype must safely replace its supertype **without surprises**. *(Classic violation: mutable `Square` extending mutable `Rectangle` breaks independent `width`/`height` expectations → fix by having both realize immutable `Shape`.)*
4. **I — Interface Segregation (ISP):** Don't force a class to implement methods it doesn't use (e.g., fat `Prop` forcing `StoneCliff` to implement `burn()`). Split into **Role Interfaces** (`BreakableProp`, `BurnableProp`, `ClimbableProp`).
5. **D — Dependency Inversion (DIP):** Depend on **interfaces**, never concrete classes. (`LibraryCard` calls `item.commonName()` on `BorrowableItem`, NOT `book.title` on `Book`.)

```kotlin
// SOLID in 12 lines (SRP + OCP + LSP + ISP + DIP):
interface BorrowableItem { fun commonName(): String; fun loanDays(): Int }
class Book(private val title: String) : BorrowableItem {
    override fun commonName() = title; override fun loanDays() = 7
}
class LibraryCard(private val items: List<BorrowableItem>) {
    fun report() = items.joinToString("\n") { "${it.commonName()} (${it.loanDays()}d)" }
}
```

---

## 5. Design Patterns Decision Tree + All 10 Core Patterns

```mermaid
flowchart LR
    P["Need to..."] --> C["Create objects?"]
    P --> S["Wrap / structure objects?"]
    P --> B["Manage behavior / comms?"]

    C -->|"1 product per subclass"| FM["Factory Method"]
    C -->|"Matching family"| AF["Abstract Factory"]
    S -->|"Same interface, stack"| DEC["Decorator"]
    S -->|"Incompatible interface"| ADP["Adapter"]
    B -->|"Client swaps algo"| STR["Strategy"]
    B -->|"Auto mode transitions"| STA["State"]
    B -->|"Action object + Undo"| CMD["Command"]
    B -->|"1-to-many push"| OBS["Observer"]
    B -->|"Lock steps, fill blanks"| TMP["Template Method"]
    B -->|"hasNext() / next()"| ITR["Iterator"]
```

### Creational Patterns (Object Creation)
1. **Factory Method** *(Course ex: Online Marketplace Delivery)*
   - **Idea:** Abstract `Creator` has `abstract fun createProduct(): Product`; subclasses override it to choose the concrete product.
   ```kotlin
   interface Delivery { fun ship(): String }
   abstract class Order {
       protected abstract fun createDelivery(): Delivery
       fun process() = createDelivery().ship()
   }
   class ExpressOrder : Order() { override fun createDelivery() = object : Delivery { override fun ship() = "Express!" } }
   ```
2. **Abstract Factory** *(Course ex: Text-based Zelda — Overworld vs Dungeon)*
   - **Idea:** One factory interface creates a **matching family** of related products (`createEnemy()`, `createWeapon()`).
   ```kotlin
   interface RegionFactory { fun createEnemy(): Enemy; fun createWeapon(): Weapon }
   class DungeonFactory : RegionFactory {
       override fun createEnemy() = Darknut(); override fun createWeapon() = MasterSword()
   }
   ```
3. *Singleton (Optional)* — `object AppConfig { ... }` in Kotlin. Often an **anti-pattern** (hidden global mutable state, hard to test, violates SRP).

### Structural Patterns (Composing Objects)
4. **Decorator** *(Course ex: Decorating Sentences)*
   - **Idea:** Wrapper **BOTH realizes AND wraps** the **same interface** so you can stack behaviors dynamically (`Bordered(Uppercase(Plain))`) without $2^N$ subclass explosion.
   ```kotlin
   interface Sentence { fun render(): String }
   class Plain(private val s: String) : Sentence { override fun render() = s }
   class Upper(private val w: Sentence) : Sentence { override fun render() = w.render().uppercase() }
   ```
5. **Adapter** *(Course ex: Printable Shipments)*
   - **Idea:** Implements the **Target** interface and wraps an incompatible **Adaptee** to translate calls without modifying the Adaptee.
   ```kotlin
   interface Printable { fun text(): String }
   class ShipmentAdapter(private val s: Shipment) : Printable { override fun text() = "Track: ${s.id}" }
   ```
6. *Composite (Optional)* — Tree of `FileLeaf` and `FolderComposite` sharing 1 interface (`FileSystemNode`).
7. *Facade (Optional)* — One simple class (`HomeTheaterFacade.watchMovie()`) hiding a messy multi-class subsystem.

### Behavioral Patterns (Communication & Delegation)
8. **Strategy** *(Course ex: Fraction Calculations)*
   - **Idea:** Client plugs interchangeable algorithms (`AddStrategy`, `MultiplyStrategy`) into a Context at runtime.
   ```kotlin
   interface Op { fun calc(a: Int, b: Int): Int }
   class Calculator(var op: Op) { fun run(a: Int, b: Int) = op.calc(a, b) }
   ```
9. **State** *(Course ex: States of Matter — Solid ↔ Liquid ↔ Gas)*
   - **Idea:** Context delegates to a `State` object; concrete states **know neighbors** and transition the context (`matter.state = LiquidState()`).
   ```kotlin
   interface MatterState { fun heat(m: Matter) }
   class SolidState : MatterState { override fun heat(m: Matter) { m.state = LiquidState() } }
   class Matter(var state: MatterState = SolidState()) { fun heat() = state.heat(this) }
   ```
10. **Command** *(Course ex: Zooming through a Maze)*
    - **Idea:** Encapsulate an action as an object (`execute()`, `undo()`) so an Invoker can queue, log, or undo it. *(Save `previousValue` before mutating so `undo()` restores accurately!)*
    ```kotlin
    interface Command { fun execute(); fun undo() }
    class MoveNorth(private val p: Player) : Command {
        override fun execute() { p.y++ }; override fun undo() { p.y-- }
    }
    ```
11. **Observer** *(Course ex: Weather & Headlines Push Notifier)*
    - **Idea:** Subject holds `MutableList<Observer>` (`subscribe`/`unsubscribe`) and pushes `it.update(...)` whenever state changes.
    ```kotlin
    interface Observer { fun update(temp: Double) }
    class Station {
        private val subs = mutableListOf<Observer>()
        fun subscribe(o: Observer) = subs.add(o)
        fun setTemp(t: Double) = subs.forEach { it.update(t) }
    }
    ```
12. **Template Method** *(Course ex: Brute Force Recipe)*
    - **Idea:** Abstract superclass locks the invariant algorithm skeleton in a **`final`** method and delegates variable steps to `protected abstract` methods.
    ```kotlin
    abstract class Solver<T> {
        fun solve(): T? { var c = first(); while (c != null) { if (ok(c)) return c; c = next(c) }; return null }
        protected abstract fun first(): T?; protected abstract fun next(c: T): T?; protected abstract fun ok(c: T): Boolean
    }
    ```
13. **Iterator** *(Course ex: Collection Traversal)*
    - **Idea:** Exposes `hasNext()` / `next()` to loop over any collection without leaking its internal array/tree/linked-list structure.

---

## 6. Twin Comparisons (Most Tested Exam Traps)

| Confused Pair | Exact Difference |
|---|---|
| **Factory Method vs Abstract Factory** | Factory Method = **inheritance**, creates **1 product**. Abstract Factory = **composition**, creates a **family of matching products**. |
| **Decorator vs Adapter** | Decorator keeps the **same interface** and stacks layers. Adapter converts an **incompatible interface** to a target interface. |
| **Strategy vs State** | Strategy = **client** swaps independent algorithms. State = **states themselves** trigger automatic transitions on the context. |
| **Strategy vs Template Method** | Strategy uses **composition** (swaps whole algo at runtime). Template Method uses **inheritance** (locks skeleton, overrides blanks at compile time). |
| **Aggregation vs Composition** | Aggregation (`o--`) = part **survives** without whole. Composition (`*--`) = part **dies** with whole. |
| **Overloading vs Overriding** | Overloading = **compile-time** (diff params). Overriding = **run-time** (subclass/interface dynamic dispatch). |

---

> **Done reading?** Test yourself right away with [`07-exam-reviewer/FLASHCARDS.md`](07-exam-reviewer/FLASHCARDS.md) and [`07-exam-reviewer/MOCK_EXAM.md`](07-exam-reviewer/MOCK_EXAM.md)!
