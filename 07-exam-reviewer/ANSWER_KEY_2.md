# CMSC 23 Mock Exam 2 — Answer Key

---

## Part I — "Will This Compile?" Kotlin OOP Traps

1. **Compile Error** — Two errors: `Animal` is `final` by default (needs `open class Animal`), AND `speak()` is `final` by default (needs `open fun speak()`).
2. **Compile Error** — `Drawable` is an **interface**, so it has no constructor! Remove the parentheses: `class Circle(override val color: String) : Drawable`.
3. **Compile Error** — Cannot instantiate an `abstract class` (`Worker()`) directly; you must instantiate a concrete subclass.
4. **Compile Error** — `code` is `private` to `SecretBox` and cannot be accessed by top-level function `peek`.
5. **Compiles!** — `protected` members are accessible inside subclasses (`Sub`).

---

## Part II — Debug the Broken Design Pattern

### Bug 1 — Broken Decorator
`BoldDecorator` wraps concrete `PlainText` instead of the `Text` interface!
- **Consequence**: You **cannot stack/chain decorators** (e.g., `ItalicDecorator(BoldDecorator(PlainText("hi")))` won't even compile) and it violates **DIP**.
- **Fix**: Change parameter to `private val inner: Text`.

### Bug 2 — Broken Template Method
Marking `runTurn()` as `open` lets subclasses override the **algorithm skeleton** and skip or reorder steps (`drawMap`, `takeInput`, `updatePhysics`), defeating the purpose of Template Method.
- **Fix**: Remove `open` (in Kotlin, methods are `final` by default).

### Bug 3 — Broken Observer
1. It only supports **one** subscriber (`var subscriber`) instead of a **one-to-many** collection (`MutableList<Observer>` with `subscribe`/`unsubscribe`).
2. It depends on a **concrete class** (`NewsChannel`) instead of an `Observer` interface (violates **DIP**).

### Bug 4 — Broken Command Undo
Hardcoding `speaker.volume = 0` doesn't restore the volume to what it was *before* `execute()` ran (e.g., if volume was `70` and changed to `90`, undo should restore `70`, not `0`).
- **Fix**: Save `private var previousLevel: Int = 0` inside `execute()` before changing `speaker.volume`, then restore `speaker.volume = previousLevel` in `undo()`.

---

## Part III — Subtle Comparisons

1. **Neither — it is acceptable!** Per the CMSC 23 SOLID notes, an empty `applyMonthlyChange()` accurately models how `PayrollAccount` behaves each month (it doesn't change) and keeps `Bank` closed for modification (OCP) while preparing `PayrollAccount` if monthly rules change in the future.
2. **Weak Dependency (`FileManager ..> TempBuffer`)** — `TempBuffer` is only a **local variable** inside `save()`, NOT a stored structural field/attribute of `FileManager`.
3. Choose **Composite** when modeling a **tree / part-whole hierarchy** of many children (1-to-many, e.g., Folders containing Files and Folders). Choose **Decorator** when wrapping a **single object** in layers to add responsibilities (1-to-1 chain).
4. Choose **Abstract Factory** when you must instantiate **multiple related products that belong to the same compatible family/theme** (e.g., Dungeon Enemy + Dungeon Weapon). Choose **Factory Method** when a creator subclass only needs to decide **one** product type.

---

## Part IV — Refactoring Challenge (TrafficLight → State Pattern)

```kotlin
interface LightState {
    fun action(): String
    fun next(light: TrafficLight)
}

class RedState : LightState {
    override fun action() = "STOP"
    override fun next(light: TrafficLight) { light.state = GreenState() }
}

class GreenState : LightState {
    override fun action() = "GO"
    override fun next(light: TrafficLight) { light.state = YellowState() }
}

class YellowState : LightState {
    override fun action() = "SLOW DOWN"
    override fun next(light: TrafficLight) { light.state = RedState() }
}

class TrafficLight(var state: LightState = RedState()) {
    fun next() = state.next(this)
    fun action(): String = state.action()
}
```
