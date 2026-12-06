# Module 06 — Behavioral Design Patterns

> Covers all 6 core CMSC 23 Behavioral Patterns: **Strategy**, **State**, **Command**, **Observer**, **Template Method**, and **Iterator**.

Behavioral patterns focus on how objects **communicate**, **delegate algorithms**, and **assign responsibilities** at runtime.

---

## 1. Strategy Pattern
- **Intent**: Define a family of interchangeable algorithms, encapsulate each one in its own class, and let the client/context swap them at runtime.
- **Problem**: A `Calculator` or `Sorter` with a giant `when (operation)` block violates OCP & SRP.
- **Course Example**: *Fraction Calculations* — `FractionOperation` strategy interface (`compute(a, b)`) realized by `AddFraction`, `SubtractFraction`, `MultiplyFraction`, `DivideFraction`.
- **Key Idea**: **Composition over Inheritance** — Context *has-a* Strategy (`o--`).

## 2. State Pattern
- **Intent**: Allow an object to alter its behavior when its internal **state** changes, making it appear as if the object changed its class.
- **Problem**: Giant `when (currentState)` switch statements duplicated across every method (`heat()`, `cool()`, `compress()`).
- **Course Example**: *States of Matter* — `Matter` holds `var state: MatterState`. Calling `matter.heat()` delegates to `state.heat(this)`, which transitions `SolidState` → `LiquidState` → `GasState`.

> **Exam Classic — Strategy vs State (they have almost identical UML!):**
> - **Strategy**: The **client** explicitly chooses and injects the algorithm; strategies are independent and don't know about each other.
> - **State**: States **know about neighboring states** and trigger **automatic transitions** on the context (`context.state = LiquidState()`).

## 3. Command Pattern
- **Intent**: Encapsulate a request/action as a standalone **object**, allowing you to parameterize clients, queue/log requests, and support **undo/redo**.
- **Roles**:
  - **Command** (`interface Command { fun execute(); fun undo() }`)
  - **ConcreteCommand** (binds a Receiver + action parameters)
  - **Receiver** (object that actually performs the work — e.g., `MazePlayer`)
  - **Invoker** (triggers `execute()` and maintains an undo stack — e.g., `GameController`)
- **Course Example**: *Zooming through a Maze* — `MoveCommand` (`Up`, `Down`, `Left`, `Right`) with full `undo()`.

## 4. Observer Pattern
- **Intent**: Define a **one-to-many** subscription dependency so that when one object (**Subject / Publisher**) changes state, all registered dependents (**Observers / Subscribers**) are notified automatically.
- **Problem**: Polling ("Are there updates yet? Are there updates yet?") wastes resources and tightly couples publishers to concrete displays.
- **Course Example**: *Push Notifier for Weather & Headlines* — `WeatherStation` maintains a list of `WeatherObserver`s and calls `observer.update(data)` whenever new readings arrive.

## 5. Template Method Pattern
- **Intent**: Define the **invariant skeleton** of an algorithm in an abstract base class, deferring specific variable steps to subclasses via `abstract` (or `open` hook) methods.
- **Problem**: Multiple algorithms share the exact same high-level loop/structure, duplicating boilerplate code.
- **Course Example**: *Brute Force Recipe* — `BruteForceSolver` defines final `solve()` (start → check → advance until found or exhausted) while subclasses implement `firstCandidate()`, `nextCandidate()`, and `isSolution()`.

> **Exam Classic — Strategy vs Template Method:**
> - **Strategy** uses **composition** (swaps the entire algorithm at runtime).
> - **Template Method** uses **inheritance** (locks the algorithm skeleton in the superclass and overrides individual steps at compile time).

## 6. Iterator Pattern
- **Intent**: Provide a standard way to traverse elements of a collection **sequentially** without exposing its underlying data structure (array, tree, linked list, graph).
- **Roles**:
  - **Iterator** (`hasNext(): Boolean`, `next(): T`)
  - **Aggregate / Collection** (`createIterator(): CustomIterator<T>`)
- **Why it's elegant**: Separates traversal logic from collection storage (SRP), and allows multiple simultaneous or custom traversals (forward, reverse, filtered).
