# Module 03 — SOLID Principles

> Covers: **SOLID Objects** (SRP, OCP, LSP, ISP, DIP).

SOLID is an acronym for five OOP design principles that produce cohesive, extensible, maintainable architectures.

| Letter | Principle | One-Line Rule | Classic Violation (Code Smell) |
|---|---|---|---|
| **S** | **Single Responsibility Principle (SRP)** | An object/method should have one cohesive responsibility. | **God Class** that knows everyone's secrets and uses `when { x is Book -> ... }` to micromanage other objects. |
| **O** | **Open/Closed Principle (OCP)** | Open for **extension**, closed for **modification**. | Adding a new type requires editing an existing `if/else` or `when` block inside a client class (e.g., `Bank`). |
| **L** | **Liskov Substitution Principle (LSP)** | Any subtype/realization must be safely substitutable for its supertype without breaking behavior. | A subclass overrides a method to throw `UnsupportedOperationException` or violates the parent's postconditions (e.g., `Square` extending mutable `Rectangle`). |
| **I** | **Interface Segregation Principle (ISP)** | Clients/classes should not be forced to implement methods they don't use. | A "fat" interface (e.g., `Prop` with `burn()`, `breakOpen()`, `climb()`) forcing a `Rock` to write dummy `burn()` methods. |
| **D** | **Dependency Inversion Principle (DIP)** | Depend on **abstractions** (interfaces), not concrete implementations. | `LibraryCard` storing `List<Book>` and accessing `book.title` directly instead of `BorrowableItem.commonName()`. |

---

## Deep Dive on Each Principle (CMSC 23 Examples)

### 1. Single Responsibility Principle (SRP)
- **Course Example**: `LibraryCard` calculating due dates for `Book` (7 days), `Periodical` (1 day), and `PC` (0 days) using `is` type checks.
- **Why it's bad**: `LibraryCard` is acting as a **God Class**. Introspective checks (`is`, `instanceof`, `typeof`) are a major red flag — you are discriminating by type instead of delegating responsibility.
- **Fix**: Ask *"Who should be responsible for this?"*
  - `Date`/`LocalDate` handles date arithmetic.
  - Each `BorrowableItem` realization (`Book`, `Periodical`, `PC`) knows its own loan period / due date / penalty.
- **Methods & Exceptions**: A method should do one thing and **throw** exceptions rather than trying to handle/print them itself (delegate error handling to the caller).

### 2. Open/Closed Principle (OCP)
- **Course Example**: `Bank` looping over accounts and checking `if (a is CreditAccount) ... else if (a is DebitAccount) ...` to apply monthly changes.
- **Why it's bad**: Every time a new account type is introduced, you must crack open `Bank` and modify its internals.
- **Fix**: Put `applyMonthlyChange()` in the `Account` interface/abstract class. Each concrete account (`CreditAccount`, `DebitAccount`, `PayrollAccount`) implements its own monthly behavior. Adding `SavingsAccount` requires **zero edits** to `Bank`.
- **Note**: Closed for modification does *not* mean you can never fix bugs in a class — it means you shouldn't have to modify existing classes just to add new extensions.

### 3. Liskov Substitution Principle (LSP)
- **Test**: Anywhere the code expects supertype `T`, can you pass subtype `S` and have everything still work without surprises or special `if (x is S)` workarounds?
- If `PayrollAccount` cannot fulfill `Account`'s contract, it should **not** be a subtype of `Account`.
- LSP is what makes **run-time polymorphism** trustworthy.

### 4. Interface Segregation Principle (ISP)
- **Course Example**: Game world `Prop`s (inspired by *Breath of the Wild*): some props are breakable (wooden crate), some are burnable (grass), some are climbable (cliff).
- **Fix — Role Interfaces**: Split one fat `Prop` interface into focused **role interfaces** (`BreakableProp`, `BurnableProp`, `ClimbableProp`).
- Now client functions can be super expressive and type-safe: `fun smash(target: BreakableProp)` instead of `fun smash(target: Prop)`.
- **Balance**: Don't create one interface per single method blindly — group cohesive roles.

### 5. Dependency Inversion Principle (DIP)
- **Course Example**: `LibraryCard.borrowerReport()` accessing concrete `Book.title` directly vs calling `BorrowableItem.commonName()`.
- **Fix**: High-level modules (`LibraryCard`) and low-level modules (`Book`, `Periodical`, `PC`) should both depend on the abstraction (`BorrowableItem`).
