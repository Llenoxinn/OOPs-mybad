# Module 01 — OOP Paradigm & Fundamental Concepts

> **Coverage:** Object-Oriented Programming Paradigm · Fundamental Concepts of OOP
> **Companion Code:** [`OOPFundamentals.kt`](OOPFundamentals.kt)

## Table of Contents
1. [What Is the OOP Paradigm?](#1-what-is-the-oop-paradigm)
2. [Objects, Classes & The 3 Kinds of Abstraction](#2-objects-classes--the-3-kinds-of-abstraction)
3. [Data Hiding: Interface vs Implementation](#3-data-hiding-interface-vs-implementation)
4. [The 3 Fundamental Pillars of OOP](#4-the-3-fundamental-pillars-of-oop)
5. [Common Misconceptions & Exam Traps](#5-common-misconceptions--exam-traps)
6. [Quick Self-Check](#6-quick-self-check)

---

## 1. What Is the OOP Paradigm?

In **procedural/imperative programming** (like C), a program is a list of step-by-step instructions that mutate loose variables and structs. As the program grows, *any* function can accidentally corrupt *any* piece of shared data.

In **Object-Oriented Programming (OOP)**, you organize software around **objects** — self-contained entities that own their own data and expose specific behaviors. Instead of reaching inside an object to edit its data, other objects **send messages** (call methods) to ask it to do work.

> **Mental Model:** Think of a **car**. You don't reach under the hood and manually squirt fuel into the cylinders to speed up — you press the gas pedal (the **interface**), and the engine handles the internal mechanics (the **implementation**).

---

## 2. Objects, Classes & The 3 Kinds of Abstraction

- **Class** = The **blueprint** (e.g., `BankAccount` defines what fields and methods every account will have).
- **Object** = A **live instance** built from that blueprint (e.g., `dextersAccount` with balance `5000.0`, `adasAccount` with balance `12000.0`).

An object provides **three distinct layers of abstraction**:

| Abstraction Layer | Plain-English Meaning | Concrete Example (`LibraryBook`) |
|---|---|---|
| **Data Abstraction** | Keeping only the attributes that matter to the domain and ignoring irrelevant details | Stores `title`, `isbn`, `isBorrowed` — ignores paper weight or ink color |
| **Behavior Abstraction** | Exposing *what* the object can do via methods while hiding *how* it's done | `borrow()` and `returnBook()` hide internal date/status bookkeeping |
| **Organizational Abstraction** | Grouping related data + behavior together into cohesive units that mirror the real world | A `Library` has `Book`s and `LibraryCard`s collaborating, instead of 50 unrelated global arrays |

---

## 3. Data Hiding: Interface vs Implementation

Every well-designed object has two sides:
1. **The Interface (`public`)** — The *contract* of what the object promises it can do. Clients depend **only** on this.
2. **The Implementation (`private`)** — The internal fields, helper methods, and data structures used to fulfill that contract.

### Why Data Hiding Matters
Suppose your `Thermostat` stores temperature internally as `private var celsius: Double`:
- **Safety (Invariants):** Clients cannot do `thermostat.celsius = -9999.0`. They must call `setTemperature(...)`, which validates the range.
- **Freedom to Refactor:** Later, you can change the internal storage to `private var kelvin: Double` without breaking a single line of client code — as long as `currentCelsius()` still returns Celsius!

---

## 4. The 3 Fundamental Pillars of OOP

### Pillar 1: Encapsulation
**Definition:** Bundling data (attributes) and the methods that operate on that data inside one class, **and** protecting the internal state from invalid external modification.

```kotlin
// BAD: No encapsulation — anyone can set an illegal negative balance!
class BadAccount {
    var balance: Double = 100.0
}

// GOOD: Encapsulated — balance can only change through validated methods
class GoodAccount(initialBalance: Double) {
    private var balance: Double = initialBalance

    fun currentBalance(): Double = balance
    fun deposit(amount: Double) {
        require(amount > 0) { "Deposit must be positive." }
        balance += amount
    }
}
```

> [!WARNING]
> **Exam Trap:** Making a field `private` and then blindly adding a public getter AND public setter (`getBalance()`, `setBalance(x)`) with no validation **defeats encapsulation** — it's just a `public var` with extra steps!

---

### Pillar 2: Inheritance (Specialization)
**Definition:** Creating a specialized subclass from an existing superclass so the subclass **reuses** shared attributes/methods and **extends or overrides** behavior.
- Models an **"is-a"** relationship (e.g., `ElectricFan` *is an* `Appliance`).
- Remember in Kotlin: the superclass and overridable methods must be marked `open` (or `abstract`).

---

### Pillar 3: Polymorphism ("Many Forms")
**Definition:** The ability for the same method call or interface to behave differently depending on the inputs or the actual runtime object.

There are **two kinds of polymorphism** — know the exact difference for the exam:

#### A. Compile-Time Polymorphism (Static — Method Overloading)
Same method name, **different parameter types or parameter count**. The compiler picks which version to call *before* the program even runs.
```kotlin
class Calculator {
    fun add(a: Int, b: Int): Int = a + b
    fun add(a: Double, b: Double): Double = a + b
    fun add(a: Int, b: Int, c: Int): Int = a + b + c
}
```

#### B. Run-Time Polymorphism (Dynamic — Method Overriding)
Different classes implement the same interface or override the same superclass method. A client holds a reference typed as the **supertype/interface**, and at **runtime** Kotlin dispatches to the actual object's implementation.

```kotlin
interface PluggableDevice {
    fun operate(): String
}
class ElectricFan : PluggableDevice { override fun operate() = "Spinning!" }
class Lamp : PluggableDevice        { override fun operate() = "Glowing!" }

fun powerOnAll(devices: List<PluggableDevice>) {
    // Dynamic dispatch! No `if (d is ElectricFan)` needed!
    for (d in devices) println(d.operate())
}
```

> [!TIP]
> **Why Run-Time Polymorphism Is Huge:** It is the foundation of **OCP**, **DIP**, and almost every **Design Pattern**. Whenever you replace an `if (x is TypeA) ... else if (x is TypeB) ...` chain with a single `x.doWork()` call, you are using run-time polymorphism!

---

## 5. Common Misconceptions & Exam Traps

| Misconception | Reality |
|---|---|
| *"Encapsulation just means making fields private."* | It's **both** bundling state + behavior AND protecting invariants through a controlled public interface. |
| *"Overloading and Overriding are the same thing."* | **Overloading** = same class, different parameter lists, **compile-time**. **Overriding** = subclass/interface, identical signature, **run-time**. |
| *"Inheritance is always the best way to reuse code."* | Overusing inheritance creates rigid hierarchies. Prefer **composition + interfaces** when sharing capabilities across unrelated classes. |

---

## 6. Quick Self-Check

<details><summary>Q1: You change a class's internal <code>List</code> to a <code>Map</code>, and zero client files break. Which OOP concept made this possible?</summary>
<strong>Data Hiding / Separation of Interface and Implementation</strong> (Encapsulation). Because clients only talked to the public interface, changing the hidden implementation had zero ripple effect.
</details>

<details><summary>Q2: Is calling <code>item.operate()</code> on a <code>List&lt;PluggableDevice&gt;</code> compile-time or run-time polymorphism?</summary>
<strong>Run-time polymorphism (dynamic dispatch)</strong> — the exact <code>operate()</code> method executed depends on the actual runtime object (<code>ElectricFan</code> vs <code>Lamp</code>) stored in the list.
</details>
