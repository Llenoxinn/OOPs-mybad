# Module 04 — Design Patterns Intro & Creational Patterns

> **Coverage:** Design Patterns Introduction · **Factory Method** (Core) · **Abstract Factory** (Core) · *Singleton (Optional)*
> **Companion Code:** [`FactoryMethod.kt`](FactoryMethod.kt) · [`AbstractFactory.kt`](AbstractFactory.kt) · [`Singleton.kt`](Singleton.kt)

## Table of Contents
1. [Design Patterns Introduction (The GoF Basics)](#1-design-patterns-introduction)
2. [Factory Method Pattern (Core)](#2-factory-method-pattern-core)
3. [Abstract Factory Pattern (Core)](#3-abstract-factory-pattern-core)
4. [Factory Method vs Abstract Factory (Exam Favorite!)](#4-factory-method-vs-abstract-factory)
5. [Singleton Pattern (Optional Read)](#5-singleton-pattern-optional-read)
6. [Quick Self-Check](#6-quick-self-check)

---

## 1. Design Patterns Introduction

### What Is a Design Pattern?
A design pattern is **not** a library or a snippet you copy-paste — it is a **battle-tested architectural blueprint** for solving a recurring OOP design problem cleanly.

- **History:** Inspired by building architect Christopher Alexander; formalized for OOP in 1994 by the **Gang of Four (GoF)** (Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides) — **23 classic patterns**.
- **Why Use Patterns?**
  1. **Shared vocabulary:** Saying *"Let's wrap `Shipment` with an Adapter"* instantly explains the whole design to your teammates.
  2. **SOLID by construction:** Patterns naturally enforce OCP, DIP, and SRP.
- **Why NOT Use Patterns?**
  1. **Over-engineering:** Turning a 5-line function into 6 interfaces and 4 classes just to feel fancy.
  2. **Cargo-culting:** Applying a pattern blindly without actually having the problem it solves.

### The 3 GoF Categories
| Category | Core Question It Solves | Patterns in CMSC 23 |
|---|---|---|
| **Creational** | *How do I create objects without hardcoding concrete classes?* | **Factory Method**, **Abstract Factory**, *Singleton* |
| **Structural** | *How do I compose objects into larger, flexible structures?* | **Decorator**, **Adapter**, *Composite*, *Facade* |
| **Behavioral** | *How do objects communicate, delegate algorithms, and manage state?* | **Strategy**, **State**, **Command**, **Observer**, **Template Method**, **Iterator** |

---

## 2. Factory Method Pattern (Core)

> **Plain English:** *"My base class knows the workflow, but I'll let my subclasses decide WHICH concrete product to build."*

### The Pain Without It
Suppose `MarketplaceOrder.processOrder()` needs to create a `Delivery` object. If you write:
```kotlin
// BAD: MarketplaceOrder is tightly coupled to every concrete Delivery class!
val delivery = when (type) {
    "STANDARD" -> StandardDelivery()
    "EXPRESS"  -> ExpressDelivery()
    else       -> throw IllegalArgumentException("Unknown type")
}
```
Every time the business adds `SameDayDelivery` or `DroneDelivery`, you have to edit `MarketplaceOrder` (violates **OCP** & **DIP**).

### How It Works (Step-by-Step)
1. Define a **Product interface** (`Delivery`).
2. Create **Concrete Products** (`StandardDelivery`, `ExpressDelivery`, `SameDayDelivery`).
3. Define an abstract **Creator** (`MarketplaceOrder`) with:
   - An abstract **Factory Method**: `protected abstract fun createDelivery(): Delivery`
   - Business logic (`processOrder()`) that calls `createDelivery()` and works **only** with the `Delivery` interface.
4. Create **Concrete Creators** (`StandardOrder`, `ExpressOrder`, `SameDayOrder`) that each override `createDelivery()` to return one specific product.

```mermaid
classDiagram
    class MarketplaceOrder {
        <<abstract>>
        #createDelivery()* Delivery
        +processOrder() String
    }
    class StandardOrder {
        #createDelivery() Delivery
    }
    class ExpressOrder {
        #createDelivery() Delivery
    }
    class Delivery {
        <<interface>>
        +deliver(item: String) String
    }
    class StandardDelivery
    class ExpressDelivery

    StandardOrder --|> MarketplaceOrder
    ExpressOrder --|> MarketplaceOrder
    StandardDelivery ..|> Delivery
    ExpressDelivery ..|> Delivery
    MarketplaceOrder ..> Delivery
    StandardOrder ..> StandardDelivery
    ExpressOrder ..> ExpressDelivery
```

---

## 3. Abstract Factory Pattern (Core)

> **Plain English:** *"Give me ONE factory object that knows how to produce a whole matching family of compatible items."*

### The Pain Without It
In the CMSC 23 *Bootleg Text-based Zelda Game*, each region (Overworld vs Dungeon) has its own **family** of matching objects:
- **Overworld family:** `Bokoblin` (Enemy) + `WoodenSword` (Weapon)
- **Dungeon family:** `Darknut` (Enemy) + `MasterSword` (Weapon)

If the game code manually creates enemies and weapons with `if (region == "DUNGEON")` scattered everywhere, it's easy to accidentally spawn an Overworld `Bokoblin` with a Dungeon-only `MasterSword`, and adding a `Volcano` region forces edits everywhere!

### How It Works (Step-by-Step)
1. Define an **Abstract Product** interface for each kind of item (`Enemy`, `Weapon`).
2. Create **Concrete Products** grouped by family (`Overworld`: `Bokoblin` + `WoodenSword`; `Dungeon`: `Darknut` + `MasterSword`).
3. Define an **Abstract Factory** interface (`RegionFactory`) with one creation method per product:
   - `fun createEnemy(): Enemy`
   - `fun createWeapon(): Weapon`
4. Create a **Concrete Factory** per theme (`OverworldFactory`, `DungeonFactory`).
5. The client (`TextZeldaGame(private val factory: RegionFactory)`) calls `factory.createEnemy()` and `factory.createWeapon()`. Swapping the entire zone theme is a **1-line change**!

```mermaid
classDiagram
    class RegionFactory {
        <<interface>>
        +createEnemy() Enemy
        +createWeapon() Weapon
    }
    class OverworldFactory
    class DungeonFactory
    class TextZeldaGame {
        -factory: RegionFactory
    }

    OverworldFactory ..|> RegionFactory
    DungeonFactory ..|> RegionFactory
    TextZeldaGame o-- RegionFactory
```

---

## 4. Factory Method vs Abstract Factory

| Dimension | Factory Method | Abstract Factory |
|---|---|---|
| **How many products created?** | **One** product (`createDelivery()`) | A **family of related products** (`createEnemy()`, `createWeapon()`, ...) |
| **Mechanism** | **Inheritance** (subclass overrides factory method) | **Composition** (client holds a `RegionFactory` object) |
| **CMSC 23 Example** | Online Marketplace Delivery | Bootleg Text-based Zelda Game |
| **When to pick it** | You have one product hierarchy and want subclasses to choose which concrete class to instantiate | You have multiple product hierarchies that MUST stay visually/logically compatible as a set |

---

## 5. Singleton Pattern (Optional Read)

- **Intent:** Guarantee a class has **at most one instance** and provide a global access point.
- **In Kotlin:** Simply write `object AppConfig { ... }` (automatically thread-safe and lazy-initialized).

> [!WARNING]
> **Why CMSC 23 Warns That Singleton Is Often NOT Elegant:**
> 1. It is essentially **global mutable state** in disguise — any class anywhere can secretly mutate it.
> 2. It hides dependencies (a class uses `AppConfig` inside its body without declaring it in its constructor).
> 3. It makes **unit testing painful** because state leaks from one test to the next.
> 4. It violates **SRP** (manages both its own single-instance lifecycle and its domain responsibilities).

---

## 6. Quick Self-Check

<details><summary>Q1: You are building a cross-platform UI library that must create matching <code>Button</code>, <code>Checkbox</code>, and <code>Dialog</code> for Windows or macOS. Factory Method or Abstract Factory?</summary>
<strong>Abstract Factory</strong> — you need a <em>family of related, compatible products</em> per OS theme.
</details>

<details><summary>Q2: Why does Factory Method follow OCP?</summary>
Because adding a new product (e.g., <code>DroneDelivery</code>) only requires adding <code>DroneDelivery</code> and <code>DroneOrder</code> — you never modify <code>MarketplaceOrder.processOrder()</code>.
</details>
