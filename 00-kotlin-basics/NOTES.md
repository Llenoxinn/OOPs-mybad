# Module 00 — Kotlin Essentials for OOP

> Covers: **Kotlin Introduction**, **OOP in Kotlin**, and **Exceptions in Kotlin**.

---

## 1. Variables, Types & Collections

| Concept | Kotlin Syntax | Notes |
|---|---|---|
| Immutable reference | `val x: Int = 10` | Preferred by default (cannot be reassigned) |
| Mutable reference | `var y: Int = 10` | Can be reassigned |
| String templates | `"Hello, $name! 1+1=${1 + 1}"` | Avoid manual string concatenation |
| Pair | `val p = Pair("A", 1)` or `"A" to 1` | Access via `p.first`, `p.second` |
| Read-only List | `val xs = listOf(1, 2, 3)` | Cannot `.add()` or `.remove()` |
| Mutable List | `val xs = mutableListOf(1, 2, 3)` | Supports `.add()`, `.remove()`, `xs[0] = 9` |
| Map | `val m = mapOf("a" to 1)` / `mutableMapOf(...)` | Key-value lookup: `m["a"]` returns nullable `Int?` |
| Ranges | `1..5` (inclusive), `1 until 5`, `5 downTo 1 step 2` | `IntRange` / `IntProgression` |

### Control Flow as Expressions
In Kotlin, `if` and `when` return values (there is **no** ternary `a ? b : c` operator):
```kotlin
val status = if (score >= 60) "Pass" else "Fail"

val grade = when (score) {
    in 90..100 -> "A"
    in 80..89 -> "B"
    else -> "C"
}
```

### Functions (Default & Named Arguments)
```kotlin
fun greet(name: String, greeting: String = "Hello"): String = "$greeting, $name!"
// Call with named args:
greet(greeting = "Hi", name = "Ada")
```

---

## 2. Null Safety

By default, Kotlin types **cannot** hold `null` (`String` ≠ `String?`).

| Operator | Meaning | Example |
|---|---|---|
| `?` | Nullable type | `var nickname: String? = null` |
| `?.` | Safe call (returns `null` if receiver is `null`) | `nickname?.length` |
| `?:` | Elvis operator (fallback if left side is `null`) | `nickname ?: "Anonymous"` |
| `!!` | Not-null assertion (throws `NullPointerException` if `null`) | `nickname!!.length` (avoid!) |

---

## 3. OOP in Kotlin

### Classes, Constructors & Properties
- **Primary constructor** sits in the class header. Putting `val` or `var` declares a property automatically.
- **`init` block** runs immediately after the primary constructor (great for validation).
- **Secondary constructors** (`constructor(...) : this(...)`) must delegate to the primary constructor.

```kotlin
class BankAccount(val owner: String, initialBalance: Double) {
    var balance: Double = initialBalance
        private set // readable outside, only modifiable inside the class!

    init {
        require(initialBalance >= 0) { "Initial balance cannot be negative." }
    }
}
```

### Inheritance (`open`) & Realization (`interface`)
> **Exam Gotcha:** In Kotlin, classes and methods are **`final` by default**! You **must** mark a class and its overridable methods with `open` to inherit/override them.

| Relationship | Kotlin Syntax | Superclass/Interface Requirement |
|---|---|---|
| **Specialization** (Inheritance) | `class Dog(name: String) : Animal(name)` | `Animal` must be `open` or `abstract`; call superclass constructor `()` |
| **Realization** (Interface) | `class Book : BorrowableItem` | No `()` after interface name |
| **Multiple** | `class SmartPhone : Device(), Chargeable, Connectable` | At most **one** superclass, any number of interfaces |

### Abstract Classes vs Interfaces
- **`abstract class`**: Cannot be instantiated directly. Can have **constructors**, **state (backing fields)**, concrete methods, and `abstract` methods.
- **`interface`**: Cannot be instantiated and **cannot hold backing state** (no constructor). Can declare abstract methods/properties and default method implementations.

### Visibility Modifiers
| Modifier | Visibility |
|---|---|
| `public` (default) | Visible everywhere |
| `private` | Visible only inside the declaring class (or file for top-level) |
| `protected` | Visible inside the class **and its subclasses** |
| `internal` | Visible anywhere inside the same module |

---

## 4. Exceptions in Kotlin

- Use `throw` to signal that a method encountered an error it **should not** handle itself (ties directly to **SRP** — methods report problems; callers decide how to handle them).
- Define custom exceptions by extending `Exception(message)`.
- Catch with `try { ... } catch (e: CustomException) { ... } finally { ... }`.
- `finally` **always** runs (whether an exception was thrown or not).
- Kotlin has **no checked exceptions** (no `throws` clause in method signatures).
