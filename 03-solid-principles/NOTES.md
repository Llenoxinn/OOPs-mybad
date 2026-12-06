# Module 03 — SOLID Principles

> **Coverage:** SOLID Objects (SRP · OCP · LSP · ISP · DIP)
> **Companion Code:** [`01_SRP.kt`](01_SRP.kt) · [`02_OCP.kt`](02_OCP.kt) · [`03_LSP.kt`](03_LSP.kt) · [`04_ISP.kt`](04_ISP.kt) · [`05_DIP.kt`](05_DIP.kt)

## Table of Contents
1. [SOLID Overview Table](#1-solid-overview-table)
2. [S — Single Responsibility Principle (SRP)](#2-s--single-responsibility-principle-srp)
3. [O — Open/Closed Principle (OCP)](#3-o--openclosed-principle-ocp)
4. [L — Liskov Substitution Principle (LSP)](#4-l--liskov-substitution-principle-lsp)
5. [I — Interface Segregation Principle (ISP)](#5-i--interface-segregation-principle-isp)
6. [D — Dependency Inversion Principle (DIP)](#6-d--dependency-inversion-principle-dip)
7. [Quick Self-Check](#7-quick-self-check)

---

## 1. SOLID Overview Table

| Letter | Principle | Plain-English Rule | #1 Red Flag / Code Smell |
|---|---|---|---|
| **S** | **Single Responsibility** | Every class/method owns **one** cohesive job. | A **God Class** micromanaging other objects or mixing business logic + UI + file I/O. |
| **O** | **Open/Closed** | Add new types by **writing new classes**, NOT by editing old `when`/`if` chains. | Having to open an existing class and add another `else if (x is NewType)` branch. |
| **L** | **Liskov Substitution** | Any subtype must work **anywhere** its supertype is expected without surprises. | A subclass throwing `UnsupportedOperationException` or silently breaking parent invariants. |
| **I** | **Interface Segregation** | Don't force classes to implement methods they don't use. | A "fat" interface forcing `StoneCliff` to implement `burn()` and `smash()`. |
| **D** | **Dependency Inversion** | High-level classes talk to **interfaces**, never concrete classes. | Storing `List<Book>` and reading `book.title` instead of `List<BorrowableItem>` + `item.commonName()`. |

---

## 2. S — Single Responsibility Principle (SRP)

> **Plain English:** *"Do your own job — don't do everyone else's job too."*

### The Pain Without SRP: The God Class
In the CMSC 23 Library example, a **God Class** `LibraryCard` tries to calculate due dates for every item type by inspecting their concrete class with `is`:

```kotlin
// BAD: LibraryCard is doing Book's, Periodical's, and PC's jobs!
fun penalty(b: BorrowableItem, borrowDate: LocalDate, today: LocalDate): Double {
    val dueDate = when {
        b is Book       -> borrowDate.plusDays(7)
        b is Periodical -> borrowDate.plusDays(1)
        b is PC         -> borrowDate.plusDays(0)
        else            -> borrowDate
    }
    // ...
}
```

> [!WARNING]
> **Huge Exam Smell:** Introspective type checks (`is`, `instanceof`, `typeof`) are almost ALWAYS a symptom of violating **SRP** and **OCP**! Instead of asking an object *"What type are you?"*, tell the object *"Compute your own due date!"*

### The Fix: Assign Responsibilities to the Right Object
Ask: *"Who naturally owns this knowledge?"*
- `LocalDate` owns date arithmetic (`plusDays`, `between`).
- Each `BorrowableItem` (`Book`, `Periodical`, `PC`) owns its own `dueDate()` and `penalty()`.
- `LibraryCard` only tracks which items were borrowed and sums `item.penalty(...)`.

**SRP for Methods & Exceptions:** A domain method should NOT print error messages or swallow errors — it should **throw an exception** and delegate error handling to the caller.

---

## 3. O — Open/Closed Principle (OCP)

> **Plain English:** *"Open for extension (add new subclasses/realizations), closed for modification (don't rewrite existing working classes)."*

### The Pain Without OCP: `Bank` with Type Checks
```kotlin
// BAD: Every time the bank launches a new account type (e.g., SavingsAccount),
// you must crack open Bank and edit this `when` block!
class BadBank(private val accounts: List<Account>) {
    fun runMonthlyUpdate() {
        for (acc in accounts) {
            when (acc) {
                is CreditAccount -> acc.applyInterest()
                is DebitAccount  -> { acc.applyInterest(); acc.deactivateIfLow() }
                is PayrollAccount -> { /* nothing */ }
            }
        }
    }
}
```

### The Fix: Push Varying Behavior Behind an Abstraction
Give `Account` an abstract `applyMonthlyChange()` method:
```kotlin
// GOOD: Bank NEVER changes even if you add 20 new account types!
class Bank(private val accounts: List<Account>) {
    fun runMonthlyUpdate() = accounts.forEach { it.applyMonthlyChange() }
}
```
- `CreditAccount.applyMonthlyChange()` → applies monthly interest.
- `DebitAccount.applyMonthlyChange()` → applies interest + deactivates if under-balanced.
- `PayrollAccount.applyMonthlyChange()` → empty `{}` *(this is totally fine — it accurately models that payroll accounts do not change monthly, and prepares the method if rules change later!)*.

> [!NOTE]
> "Closed for modification" does **not** mean you can never fix bugs inside a class. It means adding *new extensions/variants* shouldn't force surgical edits to existing client code.

---

## 4. L — Liskov Substitution Principle (LSP)

> **Plain English:** *"If `S` is a subtype of `T`, I should be able to pass `S` anywhere `T` is expected and nothing should break or act weird."*

### Classic LSP Trap: Mutable `Square` Extending Mutable `Rectangle`
Mathematically, a square is a rectangle. In mutable OOP code, **it breaks client expectations**:
```kotlin
fun resize(rect: Rectangle) {
    rect.width = 4
    rect.height = 10
    // Client reasonably expects area == 40!
    // If `rect` is a Square that forces width == height, area becomes 100 -> LSP VIOLATED!
}
```
**Fix:** Only use inheritance/realization when the subtype truly honors the supertype's behavioral contract. Here, make both `Rectangle` and `Square` realize an immutable `Shape` interface with `area(): Int`.

---

## 5. I — Interface Segregation Principle (ISP)

> **Plain English:** *"Never force a class to sign a contract containing methods that make no sense for it."*

### The Pain Without ISP: A Fat `Prop` Interface
In a *Breath of the Wild* game, if you put `smash()`, `ignite()`, and `climb()` all inside one giant `Prop` interface, then `StoneCliff` is forced to implement `ignite()` and `smash()` (either leaving broken empty methods or throwing `UnsupportedOperationException`, which also breaks LSP!).

### The Fix: Role Interfaces
Split the fat interface into small, cohesive **Role Interfaces**:
```kotlin
interface BreakableProp { fun smash(): String }
interface BurnableProp  { fun ignite(): String }
interface ClimbableProp { fun climb(): String }

class WoodenCrate : BreakableProp, BurnableProp { /* ... */ }
class StoneCliff  : ClimbableProp               { /* ... */ }
```
Now client functions become **self-documenting and compile-time safe**: `fun shootFireArrow(target: BurnableProp)` literally *cannot* be called on a `StoneCliff`!

> [!TIP]
> Don't overdo ISP by creating a separate interface for every single trivial method — group methods that genuinely belong to the same **role**.

---

## 6. D — Dependency Inversion Principle (DIP)

> **Plain English:** *"Depend on interfaces (abstractions), NOT on concrete classes."*

### Bad vs Good (CMSC 23 `LibraryCard` Example)
```kotlin
// BAD: LibraryCard accesses concrete Book's `.title` property directly.
// If you later borrow a Periodical or PC, this breaks!
r += "${book.title}, borrow date: $date\n"

// GOOD: LibraryCard talks ONLY to the BorrowableItem interface!
r += "${item.commonName()}, borrow date: $date\n"
```
Both the high-level module (`LibraryCard`) and the low-level modules (`Book`, `Periodical`, `PC`) now depend on the **same abstraction** (`BorrowableItem`).

---

## 7. Quick Self-Check

<details><summary>Q1: A <code>NotificationService</code> creates <code>val sms = TwilioSmsSender()</code> inside its constructor and calls <code>sms.sendTwilio(...)</code>. Which SOLID principle is violated?</summary>
<strong>Dependency Inversion Principle (DIP)</strong> (and OCP). <code>NotificationService</code> depends on a concrete class instead of an abstract <code>MessageSender</code> interface injected via constructor.
</details>

<details><summary>Q2: Why is <code>PayrollAccount.applyMonthlyChange() {}</code> (an empty method body) NOT considered a bad design in the CMSC 23 <code>Bank</code> example?</summary>
Because "doing nothing each month" is an accurate representation of a payroll account's monthly behavior, keeps <code>Bank</code> closed for modification (OCP), and leaves the hook ready if payroll rules ever change.
</details>
