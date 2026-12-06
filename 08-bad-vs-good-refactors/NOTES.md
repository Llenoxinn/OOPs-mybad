# Module 08 — Before vs After: Refactoring to Design Patterns

In OOP exams, you are rarely asked *"Write a Decorator from scratch"* without context. Instead, you are shown **smelly / tightly-coupled code** and asked to **identify the smell and refactor it** using the right pattern.

## Code Smell → Pattern Cheat Table

| Code Smell You See in the Problem | Refactor To |
|---|---|
| `when (type) { "STANDARD" -> StandardDelivery() ... }` inside a creator/workflow class | **Factory Method** |
| Parallel `when (theme)` blocks creating matching UI/game objects across multiple methods | **Abstract Factory** |
| Subclass explosion (`BorderedBoldUppercaseText`, `BoldItalicText`, ...) | **Decorator** |
| Wrapping a third-party/legacy class whose method names don't match what your client expects | **Adapter** |
| Giant `when (algorithm)` inside a calculator/sorter/pricing class | **Strategy** |
| Giant `when (currentState)` duplicated across `pressButton()`, `insertCoin()`, `cancel()` | **State** |
| Hardcoded calls to `email.send()`, `sms.send()`, `slack.post()` inside a data model | **Observer** |
| Copy-pasted 5-step algorithm across 3 classes where only 2 steps differ | **Template Method** |
| Need to queue actions, log them, or add **Undo / Redo** | **Command** |
| Client directly indexing internal `Array`/`Node` fields of a custom data structure | **Iterator** |

## Files in This Folder
- [`Refactor01_FactoryMethod.kt`](Refactor01_FactoryMethod.kt) — Removing `when (type)` instantiation in a notification dispatcher
- [`Refactor02_Decorator.kt`](Refactor02_Decorator.kt) — Eliminating coffee add-on subclass explosion
- [`Refactor03_State.kt`](Refactor03_State.kt) — Replacing tangled order-status `when` blocks with State objects
- [`Refactor04_Observer.kt`](Refactor04_Observer.kt) — Decoupling a YouTube channel from concrete subscriber types
