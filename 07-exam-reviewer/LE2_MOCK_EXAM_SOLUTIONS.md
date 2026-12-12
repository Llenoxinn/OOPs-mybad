# LE2 — 2nd Mock Exam: Full Solutions & Explanations

> Worked answers to the **2nd Mock Exam (LE2)** handout, with line-by-line traces, the traps the examiner is testing, and the reasoning you need to reproduce the answer on a fresh problem.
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
| DP1 | `abstract class Notifier` + `SMSNotifier` / `EmailNotifier` | Factory Method |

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
| `val q: Q = S(); q.yyy()` | `bar` | **dynamic dispatch** — the runtime type (`S`) decides, not the declared type (`Q`) |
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
        return " ".repeat(nSpaces) + super.display()
    }
}
```

`IndentedLine(listOf("Hello", "World"), 4).display()` → `"    Hello World"` (4 spaces).

**Version without `repeat` (if you blank on the stdlib):**
```kotlin
class IndentedLine(words: List<String>, val nSpaces: Int) : Line(words) {
    override fun display(): String {
        var spaces = ""
        for (i in 1..nSpaces) spaces = spaces + " "
        return spaces + super.display()
    }
}
```
(`1..0` is an empty range, so `nSpaces = 0` correctly adds nothing.)

**What the grader checks — and the mistakes that cost points:**

| ✅ Do | ❌ Don't | Why |
|---|---|---|
| `words: List<String>` (plain parameter) | `val words: List<String>` | `words` already exists as a property in `Line`. Redeclaring it with `val` is a compile error (*"hides member of supertype and needs 'override' modifier"*) — and `Line.words` isn't `open` so you can't override it either. |
| `val nSpaces: Int` | `nSpaces: Int` | The spec says it's an **attribute**, so it must be a property (`val`). |
| `: Line(words)` | `: Line` | You must call the superclass constructor and forward `words`. |
| `override fun display()` | `fun display()` | Missing `override` = compile error. Works only because `Line.display` is `open`. |
| `super.display()` | copy-pasting the loop | Reuse — that's the point of specialization (DRY). |
| Return a `String` | `println(...)` inside `display` | The spec says display **returns** a string. |

**UML of the relationship:** `IndentedLine --|> Line` (specialization / inheritance).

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

**Refactored (only `Notifier` changed + new classes added — `Notification`, `SMSNotification`, `EmailNotification` untouched):**
```kotlin
// Creator — abstract, holds the workflow
abstract class Notifier {
    // ★ THE FACTORY METHOD
    abstract fun createNotification(message: String): Notification

    // Business logic depends ONLY on the Notification interface
    fun sendNotification(message: String, recipient: String) {
        val notification = createNotification(message)
        notification.send(recipient)
    }
}

// Concrete Creators — each decides which concrete product to build
class SMSNotifier : Notifier() {
    override fun createNotification(message: String): Notification = SMSNotification(message)
}

class EmailNotifier : Notifier() {
    override fun createNotification(message: String): Notification = EmailNotification(message)
}

// Client
fun main() {
    val notifier: Notifier = EmailNotifier()
    notifier.sendNotification("Exam in 2 days!", "student@uni.edu")
}
```

Output:
```
sending email to student@uni.edu
Exam in 2 days!
email sent
```

**Recipe you can reuse on ANY Factory Method question (5 steps):**
1. Find the `when`/`if` chain that does `new`-ing (`SMSNotification(...)`, `EmailNotification(...)`).
2. Make the class holding it `abstract` (the **Creator**).
3. Replace the `when` with a call to an `abstract fun createX(...): ProductInterface` (the **factory method**). Return type = the **interface**, not a concrete class.
4. Delete the type-code parameter (`notificationType: Int`) — the subclass choice replaces it.
5. Add one **Concrete Creator** per branch, each overriding `createX` to return one concrete product.

> Variant some instructors accept: make the factory method `protected abstract` (it's only meant to be called by `sendNotification`). Both are correct; `protected` shows deeper understanding.

### C-b. Name of the factory method
**`createNotification`** (the `abstract fun createNotification(message: String): Notification` in `Notifier`).

### C-c. Which classes are factories (creators)?
- **`Notifier`** — the abstract **Creator** (declares the factory method).
- **`SMSNotifier`** and **`EmailNotifier`** — the **Concrete Creators** (implement the factory method).

### C-d. Which classes are products?
- **`Notification`** — the **Product** interface.
- **`SMSNotification`** and **`EmailNotification`** — the **Concrete Products**.

### C-e. How does the original code violate the Open/Closed Principle?
> **OCP:** software entities should be **open for extension but closed for modification**.

In the original, `Notifier.sendNotification` hard-codes every concrete type in a `when` block. To add a new channel (e.g. `PushNotification`) you **must open and edit `Notifier`** — add a `3 -> PushNotification(message)` branch. Existing, tested code is modified every time the system grows, so `Notifier` is **not closed for modification**. It's also tightly coupled to every concrete product class (violates DIP), and relies on "magic" type codes (1, 2) where a typo silently falls into `else` and sends an SMS.

After the refactor, adding push notifications = write `PushNotification : Notification` and `PushNotifier : Notifier`. **Zero existing lines change.** ✅

**Model answer (write this on the exam):**
> "The `when` statement in `sendNotification` lists every concrete notification class. Adding a new notification type requires modifying `Notifier` by adding a new branch, so the class is not closed for modification. With Factory Method, new types are added by creating a new `Notification` subclass and a new `Notifier` subclass that overrides `createNotification`, without changing existing code."

---

## What This Exam Tells You About the Real One

| Section | What they test | How to prepare |
|---|---|---|
| A. Tracing | order of statements, constructor arguments in `: Parent(…)`, nearest override wins, interface polymorphism over a list | Trace with a table: variable values after each line |
| B. Coding | write a **subclass** with an **extra constructor attribute** that **overrides** a method and **calls `super`** | Memorise the template: `class Child(p: T, val extra: U) : Parent(p) { override fun m() = … + super.m() }` |
| C. Patterns | refactor a `when`-on-type-code into a pattern; name the roles; connect to a SOLID principle | Know the role names for every core pattern (see [`LE2_PRACTICE_DRILLS.md`](LE2_PRACTICE_DRILLS.md) §5) |
