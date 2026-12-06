# Module 00 — Kotlin Essentials for OOP

> **Coverage:** Kotlin Introduction · OOP in Kotlin · Exceptions in Kotlin
> **Companion Code:** [`KotlinBasics.kt`](KotlinBasics.kt) · [`OOPInKotlin.kt`](OOPInKotlin.kt) · [`ExceptionsDemo.kt`](ExceptionsDemo.kt)

## Table of Contents
1. [Variables, Types & Collections](#1-variables-types--collections)
2. [Control Flow & Functions](#2-control-flow--functions)
3. [Null Safety (No More Surprise Crashes)](#3-null-safety-no-more-surprise-crashes)
4. [OOP in Kotlin (Classes, Inheritance, Interfaces, Visibility)](#4-oop-in-kotlin)
5. [Exceptions in Kotlin](#5-exceptions-in-kotlin)
6. [Quick Self-Check](#6-quick-self-check)

---

## 1. Variables, Types & Collections

### `val` vs `var`
Think of `val` as a **locked label** (once attached to a value, you cannot point it to something else) and `var` as a **re-stickable label**.

```kotlin
val courseName: String = "CMSC 23"   // Read-only reference (cannot reassign)
var score: Int = 85                  // Mutable reference (can reassign)
score = 92                           // OK
// courseName = "CMSC 21"            // COMPILE ERROR!
```

> [!WARNING]
> **`val` on a MutableList does NOT freeze its contents!**
> `val list = mutableListOf("A")` means you cannot do `list = mutableListOf("B")`, **but** you *can* still do `list.add("B")`! To make the contents read-only, use `listOf(...)`.

### Core Collections You'll See on the Exam

| Collection | Read-Only | Mutable | Common Operations |
|---|---|---|---|
| **List** | `listOf(1, 2, 3)` | `mutableListOf(1, 2, 3)` | `xs[0]`, `xs.size`, `xs.add(4)`, `xs.remove(2)` |
| **Map** | `mapOf("a" to 1)` | `mutableMapOf("a" to 1)` | `m["a"]` (returns nullable `Int?`), `m["b"] = 2`, `for ((k, v) in m)` |
| **Pair** | `Pair("Book", 7)` or `"Book" to 7` | — | `p.first`, `p.second` |
| **Ranges** | `1..5` (1,2,3,4,5), `1 until 5` (1,2,3,4) | — | `5 downTo 1 step 2` (5,3,1) |

### String Templates
Instead of `"Hello " + name + "!"`, put `$` directly inside the string:
```kotlin
val name = "Ada"
val score = 95
println("Student $name got ${score + 5} with bonus!")
```

---

## 2. Control Flow & Functions

### `if` and `when` Are Expressions (They Return Values!)
Kotlin does **not** have Java's ternary operator (`cond ? a : b`). Instead, `if` itself returns a value:

```kotlin
val result = if (score >= 60) "Passed" else "Failed"

val letterGrade = when (score) {
    in 90..100 -> "A"
    in 80..89  -> "B"
    in 70..79  -> "C"
    else       -> "F"
}
```

### Functions: Default & Named Parameters
Default parameters eliminate the need to write multiple overloaded constructors/methods just for optional values:

```kotlin
fun greet(name: String, greeting: String = "Hello"): String {
    return "$greeting, $name!"
}

greet("Dexter")                          // "Hello, Dexter!"
greet(greeting = "Good luck", name = "Dexter") // Order doesn't matter with named args!
```

---

## 3. Null Safety (No More Surprise Crashes)

In Java/Python, any variable can unexpectedly be `null`/`None`, causing runtime crashes. In Kotlin, **types are non-nullable by default**:

```kotlin
var a: String = "Hello"
// a = null              // COMPILE ERROR!

var b: String? = "Hello" // The `?` explicitly allows null
b = null                 // OK
```

### The 3 Null-Handling Operators

| Operator | Name | What It Does | Example |
|---|---|---|---|
| `?.` | **Safe Call** | Runs the method/property ONLY if not null; otherwise returns `null` | `b?.length` → `null` (no crash) |
| `?:` | **Elvis Operator** | If left side is `null`, use the fallback value on the right | `b?.length ?: 0` → `0` |
| `!!` | **Not-Null Assertion** | Forces Kotlin to treat it as non-null — **crashes** with `NullPointerException` if null! | `b!!.length` (avoid!) |

---

## 4. OOP in Kotlin

### Classes, Primary Constructors, and `init`
In Kotlin, the primary constructor goes right in the class header. Putting `val` or `var` in front of a parameter automatically creates a **property** (field + getter/setter):

```kotlin
class BankAccount(
    val owner: String,           // Public read-only property
    initialBalance: Double       // Plain constructor parameter (NOT stored as a field)
) {
    var balance: Double = initialBalance
        private set              // Anyone can READ balance, only BankAccount can MODIFY it!

    // Runs immediately when the object is constructed
    init {
        require(initialBalance >= 0) { "Balance cannot start negative." }
    }

    fun deposit(amount: Double) {
        require(amount > 0) { "Deposit must be positive." }
        balance += amount
    }
}
```

### Inheritance (`open`) vs Realization (`interface`)

> [!IMPORTANT]
> **#1 Kotlin Exam Trap:** Classes and methods in Kotlin are **`final` by default**!
> If you write `class Animal` and then `class Dog : Animal()`, **it will NOT compile**. You MUST mark the parent class and any overridable method with `open` (or `abstract`).

| Relationship | Kotlin Syntax | Notice the `()`? |
|---|---|---|
| **Specialization** (Extending a class) | `class Dog(name: String) : Animal(name)` | **YES** — you must call the superclass constructor `()` |
| **Realization** (Implementing an interface) | `class Book : BorrowableItem` | **NO** — interfaces do not have constructors! |
| **Both at once** | `class Duck(n: String) : Bird(n), Flyable, Swimmable` | At most **1** superclass, **unlimited** interfaces |

### Abstract Class vs Interface — When to Use Which?

| Feature | `abstract class` | `interface` |
|---|---|---|
| Can be instantiated directly? | No | No |
| Can have constructors? | **Yes** | **No** |
| Can store state (backing fields)? | **Yes** (`var count = 0`) | **No** (properties cannot hold backing state) |
| Can have concrete methods? | Yes | Yes (default implementations) |
| Multiple inheritance allowed? | No (1 superclass max) | **Yes** (a class can realize many interfaces) |
| **Use when...** | Subclasses share common **state + partial implementation** | Unrelated classes share a **capability / role / contract** |

### Visibility Modifiers

| Modifier | Who Can See It? |
|---|---|
| `public` *(default)* | Everyone |
| `private` | Only inside the same class (or same file for top-level declarations) |
| `protected` | Inside the class **and its subclasses** |
| `internal` | Anywhere inside the same compiled module |

---

## 5. Exceptions in Kotlin

### Why Throw Exceptions Instead of Printing Errors?
Suppose `wallet.withdraw(500.0)` fails because the balance is only `100.0`.
- **Bad (Violates SRP):** `withdraw()` prints `"Not enough money!"` to the console. What if this code runs on a mobile app, a web server, or a unit test? `Wallet` shouldn't decide how the UI displays errors!
- **Good (Follows SRP):** `withdraw()` **throws** a custom exception (`InsufficientFundsException`). The **caller** catches it and decides whether to show a popup, log it, or retry.

```kotlin
class InsufficientFundsException(message: String) : Exception(message)

fun withdraw(amount: Double) {
    if (amount > balance) throw InsufficientFundsException("Short by ${amount - balance}")
    balance -= amount
}

// Caller handles it:
try {
    wallet.withdraw(500.0)
} catch (e: InsufficientFundsException) {
    println("Transaction declined: ${e.message}")
} finally {
    println("Always runs — whether an exception happened or not!")
}
```

> [!NOTE]
> Unlike Java, Kotlin has **no checked exceptions** — you never write `throws SomeException` in a method signature.

---

## 6. Quick Self-Check

<details><summary>Q1: Why does <code>class Cat : Animal()</code> fail to compile if <code>Animal</code> is declared as <code>class Animal</code>?</summary>
Because Kotlin classes are <code>final</code> by default. You must declare <code>open class Animal</code> (or <code>abstract class Animal</code>).
</details>

<details><summary>Q2: Why is there NO <code>()</code> after an interface name in <code>class Book : BorrowableItem</code>?</summary>
Because interfaces cannot have constructors or backing state. Only superclasses require a constructor call <code>()</code>.
</details>

<details><summary>Q3: What is the difference between <code>?.</code> and <code>?:</code>?</summary>
<code>?.</code> safely calls a member on a nullable object (returning <code>null</code> instead of crashing). <code>?:</code> (Elvis) provides a fallback value when the expression on its left evaluates to <code>null</code>.
</details>
