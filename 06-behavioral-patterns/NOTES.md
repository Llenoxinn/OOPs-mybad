# Module 06 — Behavioral Design Patterns

> **Coverage:** **Strategy** · **State** · **Command** · **Observer** · **Template Method** · **Iterator** *(All 6 are Core!)*
> **Companion Code:** [`Strategy.kt`](Strategy.kt) · [`State.kt`](State.kt) · [`Command.kt`](Command.kt) · [`Observer.kt`](Observer.kt) · [`TemplateMethod.kt`](TemplateMethod.kt) · [`Iterator.kt`](Iterator.kt)

## Table of Contents
1. [Strategy Pattern](#1-strategy-pattern)
2. [State Pattern](#2-state-pattern)
3. [Command Pattern](#3-command-pattern)
4. [Observer Pattern](#4-observer-pattern)
5. [Template Method Pattern](#5-template-method-pattern)
6. [Iterator Pattern](#6-iterator-pattern)
7. [Master Comparison: Strategy vs State vs Template Method](#7-master-comparison-strategy-vs-state-vs-template-method)
8. [Quick Self-Check](#8-quick-self-check)

---

## 1. Strategy Pattern

> **Plain English:** *"A game controller with swappable cartridges — plug in `AddStrategy`, `MultiplyStrategy`, or `QuickSortStrategy` at runtime without changing the console itself."*

- **The Pain Without It:** A `FractionCalculator` with `when (op) { "+" -> ...; "-" -> ...; "*" -> ... }` grows bloated and violates **OCP** & **SRP** every time you add a new operation.
- **How It Works:**
  1. Define a **Strategy interface** (`FractionStrategy { fun calculate(a: Fraction, b: Fraction): Fraction }`).
  2. Put each algorithm in its own **Concrete Strategy** (`AddStrategy`, `SubtractStrategy`, `MultiplyStrategy`, `DivideStrategy`).
  3. The **Context** (`FractionCalculator(var strategy: FractionStrategy)`) delegates work to `strategy.calculate(a, b)`.
- **Key Characteristic:** The **client** explicitly chooses and swaps the strategy. Individual strategies are independent and do **not** know about each other.

---

## 2. State Pattern

> **Plain English:** *"Water automatically changes how it behaves when you heat or cool it: Solid → Liquid → Gas. Each phase knows which phase comes next."*

- **The Pain Without It:** Duplicating giant `when (phase) { "SOLID" -> ...; "LIQUID" -> ...; "GAS" -> ... }` blocks inside *every* method (`heat()`, `cool()`, `compress()`).
- **How It Works:**
  1. Define a **State interface** (`MatterState { fun heat(matter: Matter); fun cool(matter: Matter) }`).
  2. Create a **Concrete State** class for each state (`SolidState`, `LiquidState`, `GasState`).
  3. The **Context** (`Matter(var state: MatterState = SolidState())`) delegates `heat()` to `state.heat(this)`.
  4. Inside `SolidState.heat(matter)`, the state itself triggers the transition: `matter.state = LiquidState()`.
- **Key Characteristic:** Concrete states **know about neighboring states** and perform **automatic transitions** on the Context.

---

## 3. Command Pattern

> **Plain English:** *"Turn every action into a physical restaurant order slip — now you can hand it to a kitchen queue, log it, or tear it up (**Undo**)."*

- **The Pain Without It:** UI buttons or keyboard handlers directly call `runner.moveBy(0, 1)` — making it impossible to build a clean **Undo/Redo** history stack or macro queue.
- **The 4 Roles (Memorize These!):**
  1. **Command** (`interface Command { fun execute(); fun undo() }`)
  2. **ConcreteCommand** (`MoveCommand(runner, dx, dy)`) — binds a Receiver + parameters
  3. **Receiver** (`MazeRunner`) — the object that actually performs the work
  4. **Invoker** (`MazeController`) — triggers `command.execute()` and pushes it onto an `ArrayDeque` history stack for `undoLast()`

> [!WARNING]
> **Exam Trap on `undo()`:** If a command overwrites a value (e.g., `speaker.volume = newLevel`), `undo()` must restore the **saved `previousLevel`** — NEVER hardcode a guess like `0`!

---

## 4. Observer Pattern

> **Plain English:** *"Subscribing to a YouTube channel — instead of refreshing the page every 5 seconds (polling), the channel pushes a notification to every subscriber the instant a video drops."*

- **The Pain Without It:** Either clients wastefully poll *"Any updates yet?"*, or `WeatherStation` hardcodes calls to `phone.alert()` and `tv.show()` (violating **DIP** & **OCP**).
- **How It Works:**
  1. **Observer interface** (`WeatherObserver { fun update(temp: Double, cond: String) }`).
  2. **Subject / Publisher** (`WeatherStation`) holds `private val observers = mutableListOf<WeatherObserver>()` with `subscribe()`, `unsubscribe()`, and `notifyObservers()`.
  3. Whenever state changes (`setMeasurements(...)`), `WeatherStation` calls `notifyObservers()`, which loops through all subscribers and calls `it.update(...)`.

---

## 5. Template Method Pattern

> **Plain English:** *"A fill-in-the-blanks recipe — the chef locks the exact order of steps (`open → extract → parse → close`), and subclasses only fill in the blanks."*

- **The Pain Without It:** Copy-pasting the exact same loop/skeleton (`start → loop while candidate != null → check solution → advance`) across `PinCracker`, `SquareRootSolver`, and `PasswordSolver`.
- **How It Works:**
  1. An `abstract class` (`BruteForceSolver<T>`) defines the **Template Method** `fun solve(): T?` — kept **`final`** (no `open` in Kotlin!) so subclasses **cannot** mess up the algorithm's order of steps.
  2. Variable steps are declared as `protected abstract fun` (`firstCandidate()`, `nextCandidate()`, `isValidSolution()`).
  3. Subclasses only implement those abstract steps.

---

## 6. Iterator Pattern

> **Plain English:** *"A TV remote's 'Next Channel' button — you can step through channels one by one without knowing whether they're stored in an Array, LinkedList, or Binary Tree."*

- **The Pain Without It:** Exposing a collection's internal array/nodes breaks encapsulation (clients break if you switch from `Array` to `LinkedList`) and mixes traversal state into the collection itself (violates **SRP**).
- **The 2 Roles:**
  1. **Iterator** (`interface CustomIterator<T> { fun hasNext(): Boolean; fun next(): T }`)
  2. **Aggregate / Collection** (`interface IterableCollection<T> { fun createIterator(): CustomIterator<T> }`)
- **Bonus Benefit:** You can have multiple independent iterators on the same collection at once (e.g., `ForwardIterator` and `ReverseIterator`).

---

## 7. Master Comparison: Strategy vs State vs Template Method

| Dimension | Strategy | State | Template Method |
|---|---|---|---|
| **Composition or Inheritance?** | **Composition** (`Context o-- Strategy`) | **Composition** (`Context o-- State`) | **Inheritance** (`Sub --\|> Super`) |
| **Who switches the behavior?** | The **client** explicitly sets/swaps it | The **states themselves** transition automatically | Fixed at **compile time** by which subclass you instantiate |
| **Do siblings know each other?** | **No** (completely independent) | **Yes** (`SolidState` creates `LiquidState`) | **No** |
| **CMSC 23 Example** | Fraction Calculations | States of Matter | Brute Force Recipe |

---

## 8. Quick Self-Check

<details><summary>Q1: Strategy and State have almost identical UML diagrams. What is the dead giveaway that tells you which one a system is using?</summary>
Check <strong>who triggers the switch</strong>: if concrete objects transition the context to another sibling (e.g., <code>matter.state = LiquidState()</code>), it's <strong>State</strong>. If the client manually plugs in an independent algorithm, it's <strong>Strategy</strong>.
</details>

<details><summary>Q2: Why should the template method itself be <code>final</code> (non-<code>open</code> in Kotlin)?</summary>
To protect the invariant algorithm skeleton so subclasses can only customize the variable primitive steps, not reorder or skip required steps.
</details>
