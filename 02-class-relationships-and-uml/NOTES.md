# Module 02 — Class Relationships & UML Class Diagrams

> Covers: **Class Relationships** and **Unified Modelling Language (UML) for Class Diagrams** (PlantUML conventions).

---

## 1. Class Relationships

Class relationships fall into two main categories: **Type-Based Relationships** and **Dependency Relationships**.

### A. Type-Based Relationships (Subtyping)

| Relationship | Meaning | Kotlin Example |
|---|---|---|
| **Realization** | A class implements an interface ("fulfills contract") | `class Book : BorrowableItem` |
| **Specialization** (Inheritance) | A subclass extends a superclass ("is-a") | `class Dog : Animal()` |
| **Abstract Class** | Shared base with partial implementation + abstract methods | `abstract class Shape` |
| **Multiple Type Relationships** | 1 superclass max + any number of interfaces | `class Duck : Bird(), Swimmable, Flyable` |

### B. Dependency Relationships (Collaboration)

| Relationship | Phrase | How It Looks in Code | Lifetime Rule |
|---|---|---|---|
| **Weak Dependency** | *uses-a* | Class `B` appears as a **method parameter**, **return type**, or **local variable** in `A` (NOT stored as a field) | Temporary (duration of method call) |
| **Association** | *knows-a* | `A` stores a reference to `B` as a field | General structural link |
| **Aggregation** | *has-a* (weak whole-part) | `A` holds a field/collection of `B` passed in from outside | **Independent**: if `A` is destroyed, `B` still exists (e.g., `Team` o-- `Player`) |
| **Composition** | *owns-a / part-of* (strong whole-part) | `A` creates and exclusively owns `B` inside `A` | **Dependent**: if `A` is destroyed, `B` is destroyed too (e.g., `House` *-- `Room`) |

> **Exam Tip — Aggregation vs Composition:**
> Ask: *"If I delete the Whole, do the Parts still make sense on their own?"*
> - Delete `Playlist` → `Song`s still exist → **Aggregation** (`o--`)
> - Delete `House` → its `Room`s cease to exist → **Composition** (`*--`)

---

## 2. UML Class Diagrams (PlantUML Conventions)

### Class Box Anatomy
1. **Header**: Class name + stereotype/badge
   - `(C)` Concrete class — normal text
   - `(I)` Interface (`<<interface>>`) — *italicized*
   - `(A)` Abstract class — *italicized*
2. **Top compartment**: Attributes (`visibility name: Type`)
3. **Bottom compartment**: Methods (`visibility name(param: Type): ReturnType`)
   - *Italicized* method = `abstract` method
   - Underlined = `static` / companion member

### Visibility Symbols
| Symbol | Visibility | PlantUML Rendered Icon |
|---|---|---|
| `+` | `public` | Green circle (unfilled = field, filled = method) |
| `-` | `private` | Red square (unfilled = field, filled = method) |
| `#` | `protected` | Yellow diamond (unfilled = field, filled = method) |
| `~` | `package` / `internal` | Blue triangle |

### The 6 UML Relationship Arrows (Memorize These!)

| Relationship | Arrow Style | PlantUML Syntax | Direction (`A` → `B`) |
|---|---|---|---|
| **Specialization** (Inheritance) | Solid line, hollow triangle | `Child --\|> Parent` | Arrow points to **Superclass** |
| **Realization** (Implements) | Dashed line, hollow triangle | `Impl ..\|> Interface` | Arrow points to **Interface** |
| **Weak Dependency** (*uses-a*) | Dashed line, open arrowhead | `Client ..> Dependency` | Arrow points to **Used class** |
| **Association** (*knows-a*) | Solid line, open arrowhead | `A --> B` | Arrow points to **Referenced class** |
| **Aggregation** (*has-a*) | Solid line, **hollow** diamond | `Whole o-- Part` | Diamond touches the **Whole** |
| **Composition** (*owns-a*) | Solid line, **filled** diamond | `Whole *-- Part` | Diamond touches the **Whole** |

### Visual Example (Mermaid)
```mermaid
classDiagram
    class Flyable {
        <<interface>>
        +fly() String
    }
    class Bird {
        <<abstract>>
        #name: String
        +eat() String
    }
    class Duck {
        +fly() String
    }
    class Pond {
        -ducks: List~Duck~
    }
    class Wing {
        -spanCm: Int
    }
    class Food

    Duck --|> Bird : Specialization
    Duck ..|> Flyable : Realization
    Bird ..> Food : Weak Dependency
    Pond o-- Duck : Aggregation
    Bird *-- Wing : Composition
```
