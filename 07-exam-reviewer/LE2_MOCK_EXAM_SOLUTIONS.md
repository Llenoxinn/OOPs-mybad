# LE2 — 2nd Mock Exam: Full Solutions & Explanations

> Worked answers to the **2nd Mock Exam (LE2)** handout, with line-by-line traces, the traps the examiner is testing, and the reasoning you need to reproduce the answer on a fresh problem.
> Full PDF version (problem → answer → explanation): [`latex/LE2_COMPLETE_REVIEWER.pdf`](latex/LE2_COMPLETE_REVIEWER.pdf)
> Runnable code: [`LE2Solutions.kt`](LE2Solutions.kt) · Practice set: [`LE2_PRACTICE_DRILLS.md`](LE2_PRACTICE_DRILLS.md)

---

## Quick Answer Table

| # | Answer | One-line reason |
|---|---|---|
| A1 | `6` | `a = b` runs **first**, so `b + a` is `3 + 3` |
| A2 | `7` | Constructor stores 7; nothing changed it |
| A3 | `12` | `B` always calls `A(12)` |
| A4 | `foobar` | `zzz()` is declared in `S` |
| A5 | `bar` | `S` inherits `R`'s override of `yyy()` |
| A6 | `x + y` of `u` (e.g. `BarX(3, 4)` → `7`) | `BarX.f()` adds |
| A7 | `0` (if `v = BarY()`) | `BarY`'s `x` and `y` are hard-coded to `0` |
| A8 | sum of every element's `f()` | `ff` uses polymorphism over `List<Foo>` |
| B1 | `IndentedLine` (code below) | override `display()` + reuse `super.display()` |
| C | factory method `newNotification` in `Notifier` + factory specialization `EmailNotifier` | Factory Method (lecture-notes terms) |

> ⚠️ **The handout never defines `u`, `v`, `w`.** On the real exam they will be given (e.g. `val u = BarX(3, 4)`, `val v = BarY()`, `val w = listOf(u, v)`). The *method* below works for any values.

---

## Part A — Basic OOP Principles

### Code 1
```kotlin
open class A(var a: Int) {
    open fun mtdx(b: Int): Int {
        a = b          // (1) overwrite the property FIRST
        return b + a   // (2) now a == b
    }
}
open class B : A(12) { }
```

#### A1. `println(A(5).mtdx(3))` → **`6`**

| Step | `a` | `b` | Note |
|---|---|---|---|
| `A(5)` | 5 | – | primary constructor stores 5 in `var a` |
| `mtdx(3)` enters | 5 | 3 | |
| `a = b` | **3** | 3 | property is overwritten |
| `return b + a` | 3 | 3 | `3 + 3 = 6` |

**Trap:** answering `8` (5 + 3). Statements run **top to bottom**; the assignment happens before the return. In general `mtdx(b)` always returns `2 * b`, whatever `a` started as.

#### A2. `println(A(7).a)` → **`7`**
`var a: Int` in the primary constructor **declares a property and assigns it**. Nothing calls `mtdx`, so it stays 7.

**Trap variant:** `val obj = A(7); obj.mtdx(2); println(obj.a)` → `2`. The method *mutates* the object (side effect).

#### A3. `println(B().a)` → **`12`**
`class B : A(12)` means: *"every `B` is constructed by calling `A`'s constructor with 12."* `B` has no parameters of its own, so `B()` is legal and `a` is always 12.

Related facts that are fair game:
- `B().mtdx(10)` → `20` (`B` inherits `mtdx` unchanged).
- `B(5)` → **compile error**: `B` has no constructor that takes an `Int`.
- `B` can be extended (it's `open`); `A` must be `open` for `B` to extend it at all.

---

### Code 2
```kotlin
open class Q { open fun yyy() { println("foo") } }
open class R : Q() { override fun yyy() { println("bar") } }
open class S : R() { open fun zzz() { println("foobar") } }
```

#### A4. `S().zzz()` → **`foobar`**
`zzz` is a new method declared in `S`. Nothing to resolve.

#### A5. `S().yyy()` → **`bar`**
Method lookup starts at the object's **actual (runtime) class** and walks **up** until it finds an implementation:

```
S  → no yyy()  ↑
R  → yyy() prints "bar"   ← FOUND, stop
Q  → (never reached)
```

**Rule:** the *nearest* override wins. `S` doesn't override `yyy`, so it inherits `R`'s version.

Common variants:
| Expression | Result | Why |
|---|---|---|
| `Q().yyy()` | `foo` | Q's own version |
| `R().yyy()` | `bar` | R overrides |
| `val q: Q = S(); q.yyy()` | `bar` | **run-time polymorphism** — the actual object (`S`) decides, not the declared type (`Q`) |
| `val q: Q = S(); q.zzz()` | **compile error** | the *declared* type `Q` has no `zzz()` — the compiler only sees what `Q` offers |
| `R().zzz()` | **compile error** | `zzz` lives in `S`, a subclass; parents don't get children's methods |

> 🧠 **Memory hook:** *Compiler checks the declared type (what can I call?). Runtime picks by the actual object (which version runs?).*

---

### Code 3
```kotlin
interface Foo { fun f(): Int }

class BarX(val x: Int, val y: Int) : Foo {
    override fun f(): Int = x + y
}
class BarY : Foo {
    val x: Int = 0
    val y: Int = 0
    override fun f(): Int = x - y
}
fun ff(l: List<Foo>): Int {
    var sum = 0
    for (elem in l) sum = sum + elem.f()
    return sum
}
```

#### A6. `println(u.f())`
`u` is a `BarX` → result is **`x + y`** of the constructor arguments.
- Example: `val u = BarX(3, 4)` → **`7`**.
- Example: `val u = BarX(10, -2)` → **`8`**.

#### A7. `println(v.f())` → **`0`**
`BarY` has **no constructor parameters**; `x` and `y` are `val`s initialised to `0` and can never change. `0 - 0 = 0`, *always*.

**Trap:** `BarY(5, 3)` → **compile error** (no such constructor). Don't confuse it with `BarX`.

#### A8. `println(ff(w))`
`ff` loops over the list and calls `f()` on each element. Each element runs **its own class's** `f()` (polymorphism through the interface).

Example: `val w = listOf(BarX(3, 4), BarY(), BarX(1, 2))`

| elem | runs | value | running `sum` |
|---|---|---|---|
| `BarX(3,4)` | `x + y` | 7 | 7 |
| `BarY()` | `x - y` | 0 | 7 |
| `BarX(1,2)` | `x + y` | 3 | **10** |

→ prints **`10`**. Note: a `BarY` always contributes 0, so just add up the `BarX` sums. Empty list → `0`.

**Why it's an OOP question:** `ff` depends only on the `Foo` abstraction. You can add `BarZ : Foo` tomorrow without touching `ff` → that's **polymorphism** + **Open/Closed**.

---

## Part B — OOP Principles Coding

### B1. `IndentedLine`

Given:
```kotlin
open class Line(val words: List<String>) {
    open fun display(): String {
        var concatenation: String = ""
        for (w in words) concatenation = concatenation + w + " "
        return concatenation.dropLast(1)   // removes the extra space
    }
}
```

**Answer (full marks):**
```kotlin
class IndentedLine(words: List<String>, val nSpaces: Int) : Line(words) {
    override fun display(): String {
        var spaces = ""
        for (i in 1..nSpaces) {
            spaces = spaces + " "
        }
        return spaces + super.display()
    }
}
```

`IndentedLine(listOf("Hello", "World"), 4).display()` → `"    Hello World"` (4 spaces).

The loop builds the spaces in the same style as the loop in `Line.display`, which is how the lecture notes build strings. (`1..0` is an empty range, so `nSpaces = 0` correctly adds nothing.)

**What the grader checks — and the mistakes that cost points:**

| ✅ Do | ❌ Don't | Why |
|---|---|---|
| `words: List<String>` (plain parameter) | `val words: List<String>` | `words` already exists as a property in `Line`. Redeclaring it with `val` is a compile error — and `Line.words` isn't `open` so you can't override it either. |
| `val nSpaces: Int` | `nSpaces: Int` | The spec says it's an **attribute**, so it must be a property (`val`). |
| `: Line(words)` | `: Line` | You must call the superclass constructor and forward `words`. |
| `override fun display()` | `fun display()` | Missing `override` = compile error. Works only because `Line.display` is `open`. |
| `super.display()` | copy-pasting the loop | Reuse — that's the point of a specialization. |
| Return a `String` | `println(...)` inside `display` | The spec says display **returns** a string. |

**UML of the relationship:** `IndentedLine --|> Line` (specialization, in the lecture notes' terms).

---

## Part C — Design Patterns: Factory Method

### C-a. Apply the pattern

Starting code (smelly):
```kotlin
class Notifier {
    fun sendNotification(notificationType: Int, message: String, recipient: String) {
        val notification = when (notificationType) {
            1 -> SMSNotification(message)
            2 -> EmailNotification(message)
            else -> SMSNotification(message)
        }
        notification.send(recipient)
    }
}
```

**Lecture-notes vocabulary** (use these words on the exam):
- **product** = the abstraction every created object realizes → `Notification`
- **product realizations** → `SMSNotification`, `EmailNotification`
- **factory** = the class that creates products → `Notifier`
- **factory method** = a method of the factory "specified to return the abstraction `Product`" that replaces the constructor calls; the notes name it `newProduct()` / `newDelivery()` → here `newNotification`
- **factory specialization** = a subclass of the factory that overrides the factory method

**Refactored (only `Notifier` changed + new code added):**
```kotlin
// Factory (a concrete superclass, like Shipment in the lecture notes)
open class Notifier {
    // Factory method: returns the product abstraction Notification.
    // The default product is SMS, like the old "else" branch.
    open fun newNotification(message: String): Notification {
        return SMSNotification(message)
    }

    fun sendNotification(message: String, recipient: String) {
        val notification = newNotification(message)   // replaces the when
        notification.send(recipient)
    }
}

// Factory specialization (like ExpressShipment in the lecture notes)
class EmailNotifier : Notifier() {
    override fun newNotification(message: String): Notification {
        return EmailNotification(message)
    }
}

fun main() {
    Notifier().sendNotification("Exam in 2 days!", "ana")       // text message
    EmailNotifier().sendNotification("Exam in 2 days!", "ana")  // email
}
```

This mirrors the notes' shipment example: `Shipment` gets `newDelivery()` returning a `StandardDelivery`, and the factory specialization `ExpressShipment` overrides it to return an `ExpressDelivery`.

**Recipe (the notes' "how to implement" steps):**
1. Make sure the products share a product abstraction (`Notification` already exists).
2. Add a factory method to the factory that returns the product abstraction.
3. Replace the direct constructor calls (the whole `when`) with a call to the factory method. The type-code parameter disappears.
4. For each extra product realization, create a factory specialization that overrides the factory method.

> **Equally correct variant:** the notes say "*if* you choose to build `Factory` as a concrete superclass…", so the factory may also be abstract: `abstract class Notifier` with `abstract fun newNotification(message: String): Notification`, plus two factory specializations `SMSNotifier` and `EmailNotifier`. Pick one and name things consistently in b–d.

### C-b. Name of the factory method
**`newNotification`** — declared in `Notifier` as `open fun newNotification(message: String): Notification` and overridden in `EmailNotifier`.

### C-c. Which classes are factories?
- **`Notifier`** — the factory (declares and uses the factory method).
- **`EmailNotifier`** — a factory specialization (overrides it).
- (Abstract variant: `Notifier`, `SMSNotifier`, `EmailNotifier`.)

### C-d. Which classes are products?
- **`Notification`** — the product abstraction.
- **`SMSNotification`** and **`EmailNotification`** — the product realizations.

### C-e. How does the original code violate the Open/Closed Principle?
> **OCP (lecture notes):** "Classes should be open to extension and closed to modification." Instead of changing a class, you should extend it.

In the original, `Notifier.sendNotification` constructs every product realization directly in a `when`. To add a new channel (e.g. `PushNotification`) you **must open and edit `Notifier`** to add a branch, so the factory is modified every time a product realization is added.

**Model answer (write this on the exam):**
> "The `when` inside `sendNotification` constructs every notification class directly. Adding a new notification type requires modifying `Notifier` by adding a new branch, so it is not closed to modification. With Factory Method, instead of modifying the factory to create a new product realization, we create an extension of the factory: a new `Notification` realization and a factory specialization that overrides `newNotification`, without changing existing code."

---

## What This Exam Tells You About the Real One

| Section | What they test | How to prepare |
|---|---|---|
| A. Tracing | order of statements, constructor arguments in `: Parent(…)`, nearest override wins, polymorphism over a list | Trace with a table: variable values after each line |
| B. Coding | write a **specialization** with an **extra constructor attribute** that **overrides** a method and **calls `super`** | Memorise the template: `class Child(p: T, val extra: U) : Parent(p) { override fun m(): R { … super.m() … } }` |
| C. Patterns | refactor a `when` on a type code into a pattern; name the parts; connect to a SOLID principle | Know each pattern's parts in the lecture notes' terms (see [`LE2_PRACTICE_DRILLS.md`](LE2_PRACTICE_DRILLS.md) §5) |
