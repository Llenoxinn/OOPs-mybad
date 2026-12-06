# CMSC 23 OOP & Design Patterns — Mock Exam 2 (Harder / Edge Cases)

> Focuses on **tricky Kotlin compiler rules, debugging broken pattern implementations, subtle pattern distinctions, and SOLID edge cases**. Check [`ANSWER_KEY_2.md`](ANSWER_KEY_2.md) only after finishing!

---

## Part I — "Will This Compile?" Kotlin OOP Traps (5 pts)

For each snippet, state **Compiles** or **Compile Error** (and explain the exact fix if it errors):

1.
```kotlin
class Animal(val name: String) {
    fun speak() = "..."
}
class Cat(name: String) : Animal(name) {
    override fun speak() = "Meow"
}
```

2.
```kotlin
interface Drawable {
    val color: String
    fun draw(): String
}
class Circle(override val color: String) : Drawable() {
    override fun draw() = "Drawing $color circle"
}
```

3.
```kotlin
abstract class Worker {
    abstract fun work(): String
    fun clockIn() = "Clocked in"
}
fun test() {
    val w = Worker()
    println(w.clockIn())
}
```

4.
```kotlin
class SecretBox(private val code: Int)
fun peek(box: SecretBox) = println(box.code)
```

5.
```kotlin
open class Base {
    protected open fun helper() = 42
}
class Sub : Base() {
    fun reveal() = helper()
}
```

---

## Part II — Debug the Broken Design Pattern (4 Problems)

### Bug 1 — Broken Decorator
```kotlin
interface Text { fun show(): String }
class PlainText(private val s: String) : Text { override fun show() = s }

class BoldDecorator(private val inner: PlainText) : Text {
    override fun show() = "**${inner.show()}**"
}
```
What is the critical design bug in `BoldDecorator`, and what does it prevent you from doing?

### Bug 2 — Broken Template Method
```kotlin
abstract class GameLoop {
    open fun runTurn() {
        drawMap()
        takeInput()
        updatePhysics()
    }
    abstract fun drawMap()
    abstract fun takeInput()
    abstract fun updatePhysics()
}
```
Why is marking `runTurn()` as `open` a subtle mistake in Template Method?

### Bug 3 — Broken Observer
```kotlin
class NewsAgency {
    var subscriber: NewsChannel? = null
    fun publish(news: String) {
        subscriber?.receive(news)
    }
}
```
List **two** ways this fails to implement the Observer pattern properly.

### Bug 4 — Broken Command Undo
```kotlin
class SetVolumeCommand(private val speaker: Speaker, private val newLevel: Int) : Command {
    override fun execute() { speaker.volume = newLevel }
    override fun undo() { speaker.volume = 0 } // BUG!
}
```
Why is `undo()` broken here, and how do you fix it?

---

## Part III — Subtle Comparisons (4 Short-Answer Questions)

1. A `PayrollAccount` implements `Account.applyMonthlyChange()` with an **empty body `{}`** because payroll accounts earn no interest. Does this violate **ISP** or **OCP**? Justify your answer (based on CMSC 23 lecture notes).
2. You have a `FileManager` that creates a `TempBuffer` inside `save()` as a local variable and discards it when `save()` finishes. Is the UML arrow `FileManager *-- TempBuffer` (Composition) or `FileManager ..> TempBuffer` (Weak Dependency)? Why?
3. When would you choose **Composite** over **Decorator**?
4. When would you choose **Abstract Factory** over **Factory Method**?

---

## Part IV — Refactoring Challenge (Kotlin)

Refactor this smelly code into the **State Pattern** so adding a new `EmergencyState` requires **zero edits** to `TrafficLight`:
```kotlin
class TrafficLight(var color: String = "RED") {
    fun next() {
        when (color) {
            "RED" -> color = "GREEN"
            "GREEN" -> color = "YELLOW"
            "YELLOW" -> color = "RED"
        }
    }
    fun action(): String = when (color) {
        "RED" -> "STOP"
        "GREEN" -> "GO"
        "YELLOW" -> "SLOW DOWN"
        else -> "UNKNOWN"
    }
}
```
