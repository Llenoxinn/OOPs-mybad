# Module 02 — Class Relationships & UML Class Diagrams

> **Coverage:** Class Relationships · Unified Modelling Language (UML) for Class Diagrams (PlantUML)
> **Companion Code:** [`ClassRelationships.kt`](ClassRelationships.kt) · **Extra Drills:** [`../09-uml-practice/`](../09-uml-practice/)

## Table of Contents
1. [The Two Families of Class Relationships](#1-the-two-families-of-class-relationships)
2. [Type-Based Relationships (Realization & Specialization)](#2-type-based-relationships)
3. [Dependency Relationships (Weak, Association, Aggregation, Composition)](#3-dependency-relationships)
4. [UML Class Diagrams (PlantUML Conventions)](#4-uml-class-diagrams-plantuml-conventions)
5. [How to Read Any UML Arrow in 5 Seconds](#5-how-to-read-any-uml-arrow-in-5-seconds)
6. [Quick Self-Check](#6-quick-self-check)

---

## 1. The Two Families of Class Relationships

In CMSC 23, every relationship between two classes falls into one of two buckets:
1. **Type-Based Relationships** — *"What kind of thing is it?"* (Subtyping: **Realization** and **Specialization**).
2. **Dependency Relationships** — *"What other objects does it talk to or hold?"* (**Weak Dependency**, **Association**, **Aggregation**, **Composition**).

---

## 2. Type-Based Relationships

### A. Realization (`..|>` — Implements an Interface)
A class promises to fulfill a contract defined by an `interface`.
- **Plain English:** *"can-do"* or *"acts-as"* (e.g., `Book` **realizes** `BorrowableItem`).
- **Kotlin:** `class Book : BorrowableItem` *(no parentheses!)*
- **UML Arrow:** **Dashed line + hollow triangle** pointing to the interface.

### B. Specialization (`--|>` — Extends a Superclass)
A subclass inherits attributes and behavior from a more general superclass (`open class` or `abstract class`).
- **Plain English:** *"is-a"* (e.g., `Duck` **is a** `Bird`).
- **Kotlin:** `class Duck(name: String) : Bird(name)` *(calls parent constructor!)*
- **UML Arrow:** **Solid line + hollow triangle** pointing to the superclass.

### C. Multiple Type Relationships
A class in Kotlin can specialize **at most ONE superclass**, but it can realize **many interfaces**:
```kotlin
class Duck(name: String) : Bird(name), Flyable, Swimmable
```

---

## 3. Dependency Relationships

Look at **where Class `B` appears inside Class `A`'s code** — that instantly tells you which dependency it is!

### A. Weak Dependency (`..>` — *uses-a*)
- **How to spot it in code:** `B` appears ONLY as a **method parameter**, **return type**, or **local variable** inside a method of `A`. `A` does **NOT** store `B` as a field/property.
- **Example:** `Bird.eat(food: Food)` — `Bird` uses `Food` temporarily during `eat()`, then forgets it.

```kotlin
class Bird {
    fun eat(food: Food) { println("Eating ${food.name}") } // Weak Dependency: Bird ..> Food
}
```

### B. Structural Dependencies (`A` stores `B` as a field/property)
Whenever `A` keeps a reference to `B` as an attribute, it is a **structural dependency**. There are 3 strengths:

| Relationship | Strength | Plain-English Phrase | Lifetime Rule | Real-World Example |
|---|---|---|---|---|
| **Association** (`-->`) | General | *knows-a* | Two peer objects hold references to each other (no whole-part hierarchy) | `Student --> Advisor` |
| **Aggregation** (`o--`) | Weak whole-part | *has-a* | **Independent lifetime:** If you destroy the Whole, the Parts **still exist**. Parts are usually **passed in** from outside. | `Pond o-- Duck`, `Team o-- Player`, `Playlist o-- Song` |
| **Composition** (`*--`) | Strong whole-part | *owns-a / part-of* | **Dependent lifetime:** If you destroy the Whole, the Parts **die with it**. Parts are usually **created inside** the Whole. | `Bird *-- Wing`, `House *-- Room`, `University *-- College` |

> [!TIP]
> **The "Delete Test" for Aggregation vs Composition:**
> Ask: *"If I delete the Whole object right now, do the Part objects still make sense on their own?"*
> - Delete a `Playlist` → the `Song`s still exist in your library → **Aggregation** (`o--`, **hollow** diamond).
> - Delete a `House` → its `Room`s cease to exist → **Composition** (`*--`, **filled** diamond).
> - Memory trick: **F**illed diamond = **F**orever bound (Composition). **H**ollow diamond = **H**angs out independently (Aggregation).

---

## 4. UML Class Diagrams (PlantUML Conventions)

### Anatomy of a Class Box
A UML class box has **3 compartments** stacked vertically:
1. **Header (Name & Kind):**
   - `(C)` Concrete class — regular font (`Duck`)
   - `(I)` Interface — *italicized* (`<<interface>> Flyable`)
   - `(A)` Abstract class — *italicized* (`<<abstract>> Bird`)
2. **Middle (Attributes / Fields):** `visibility name: Type`
3. **Bottom (Methods / Operations):** `visibility name(param: Type): ReturnType`
   - *Italicized* method = `abstract` method
   - Underlined member = `static` / `companion object` member

### Visibility Symbols
| Symbol | Kotlin Modifier | PlantUML Rendered Icon |
|---|---|---|
| `+` | `public` | Green circle *(unfilled = field, filled = method)* |
| `-` | `private` | Red square *(unfilled = field, filled = method)* |
| `#` | `protected` | Yellow diamond *(unfilled = field, filled = method)* |
| `~` | `package` / `internal` | Blue triangle |

---

## 5. How to Read Any UML Arrow in 5 Seconds

| Relationship | Line Style | Head / End Shape | PlantUML | Where Does the Symbol Point? |
|---|---|---|---|---|
| **Specialization** | Solid | Hollow triangle | `Sub --\|> Super` | Triangle points to **Superclass** |
| **Realization** | Dashed | Hollow triangle | `Impl ..\|> Interface` | Triangle points to **Interface** |
| **Weak Dependency** | Dashed | Open arrow | `Client ..> Used` | Arrow points to **Used class** |
| **Association** | Solid | Open arrow | `A --> B` | Arrow points to **Referenced class** |
| **Aggregation** | Solid | **Hollow** diamond | `Whole o-- Part` | Diamond touches the **Whole** |
| **Composition** | Solid | **Filled** diamond | `Whole *-- Part` | Diamond touches the **Whole** |

```mermaid
classDiagram
    class Flyable {
        <<interface>>
        +fly() String
    }
    class Bird {
        <<abstract>>
        #name: String
        -leftWing: Wing
        +eat(food: Food) String
    }
    class Duck {
        +fly() String
    }
    class Pond {
        -ducks: List~Duck~
    }
    class Wing {
        +spanCm: Int
    }
    class Food {
        +name: String
    }

    Duck --|> Bird : Specialization (is-a)
    Duck ..|> Flyable : Realization (implements)
    Bird ..> Food : Weak Dependency (uses-a)
    Pond o-- Duck : Aggregation (has-a)
    Bird *-- Wing : Composition (owns-a)
```

---

## 6. Quick Self-Check

<details><summary>Q1: Class <code>Printer</code> has a method <code>print(doc: Document)</code>, and does NOT store <code>doc</code> as a field. What UML arrow connects <code>Printer</code> to <code>Document</code>?</summary>
<strong>Weak Dependency</strong>: <code>Printer ..&gt; Document</code> (dashed line with open arrowhead).
</details>

<details><summary>Q2: In <code>Department o-- Professor</code>, which class is the Whole and which is the Part? What happens to the <code>Professor</code> if the <code>Department</code> is deleted?</summary>
The diamond touches the Whole (<code>Department</code>). Because it is a <strong>hollow</strong> diamond (Aggregation), the <code>Professor</code> still exists independently even if the <code>Department</code> is dissolved.
</details>
