# Module 04 — Design Patterns Intro & Creational Patterns

> Covers: **Design Patterns Introduction** and **Creational Patterns** (Factory Method, Abstract Factory, *Singleton*).

---

## 1. Design Patterns Introduction

- **What is a Design Pattern?** A reusable, general architectural template for solving a recurring OOP design problem — *not* copy-paste code, but a blueprint.
- **History**: Inspired by architect Christopher Alexander; formalized for OOP in 1994 by the **Gang of Four (GoF)** (Gamma, Helm, Johnson, Vlissides) in *Design Patterns: Elements of Reusable Object-Oriented Software* (23 patterns).
- **Why Use Patterns?**
  - Proven solutions that naturally uphold **SOLID** principles.
  - Shared **vocabulary** ("Let's use an Adapter here" communicates an entire architecture in one word).
- **Why NOT Use Patterns?**
  - **Over-engineering**: adding unnecessary indirection and boilerplate to simple problems.
  - **Cargo-culting**: forcing a pattern just for the sake of using a pattern.
- **Three GoF Classifications**:
  1. **Creational** — How objects are instantiated without tight coupling to concrete classes.
  2. **Structural** — How classes and objects are composed into larger, flexible structures.
  3. **Behavioral** — How objects communicate and delegate responsibilities at runtime.

---

## 2. Creational Patterns

### A. Factory Method Pattern (Core)
- **Intent**: Define an interface/abstract method for creating an object, but let **subclasses** decide which concrete class to instantiate.
- **Problem**: A class performs core workflow logic (`processOrder()`), but directly calling `StandardDelivery()` or `when (type)` couples it to concrete classes and violates **OCP** & **DIP**.
- **Course Example**: *Online Marketplace Delivery* — `Order` (Creator) has `abstract fun createDelivery(): Delivery`. Subclasses `StandardOrder`, `ExpressOrder`, `SameDayOrder` override `createDelivery()`.
- **Why it's elegant**: Core workflow code depends only on the `Delivery` interface. Adding `DroneOrder` requires zero edits to `Order` (OCP + DIP).

```mermaid
classDiagram
    class Order {
        <<abstract>>
        +createDelivery()* Delivery
        +checkout() String
    }
    class StandardOrder {
        +createDelivery() Delivery
    }
    class ExpressOrder {
        +createDelivery() Delivery
    }
    class Delivery {
        <<interface>>
        +deliver(item: String) String
    }
    class StandardDelivery
    class ExpressDelivery

    StandardOrder --|> Order
    ExpressOrder --|> Order
    StandardDelivery ..|> Delivery
    ExpressDelivery ..|> Delivery
    Order ..> Delivery
    StandardOrder ..> StandardDelivery
    ExpressOrder ..> ExpressDelivery
```

---

### B. Abstract Factory Pattern (Core)
- **Intent**: Provide an interface for creating **families of related or dependent objects** without specifying their concrete classes.
- **Problem**: In a game with multiple zones (e.g., Overworld vs Dungeon), enemies, weapons, and traps must match the zone's theme. Mixing an Overworld enemy with a Dungeon-only weapon breaks consistency, and scattering `if (zone == "DUNGEON")` everywhere violates OCP.
- **Course Example**: *Bootleg Text-based Zelda Game* — `LevelFactory` interface declares `createEnemy()` and `createWeapon()`. `OverworldFactory` and `DungeonFactory` produce matching families.
- **Why it's elegant**: Swapping an entire family of products is a one-line change (pass a different `LevelFactory` to the game).

> **Exam Classic — Factory Method vs Abstract Factory:**
> - **Factory Method**: Uses **inheritance** (a subclass overrides **one** factory method to create **one** product).
> - **Abstract Factory**: Uses **composition** (a factory object implements **multiple** factory methods to create a **family of related products**).

---

### C. Singleton Pattern (Optional Read)
- **Intent**: Guarantee a class has only **one instance** and provide a global point of access to it.
- **Kotlin syntax**: `object AppConfig { ... }` is a built-in thread-safe Singleton.
- **Why it is often NOT elegant**:
  - Acts like **global mutable state** (causes hidden dependencies between unrelated parts of the codebase).
  - Hard to mock or reset in unit tests.
  - Violates **SRP** (manages both its own single-instance lifecycle and its business logic).
