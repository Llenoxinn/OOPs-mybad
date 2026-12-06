# Module 09 — UML-to-Kotlin & Kotlin-to-UML Translation Guide

A very common exam task is: **"Given this UML Class Diagram, write the corresponding Kotlin code"** (or vice versa). Use this checklist to translate cleanly without missing modifiers.

---

## UML → Kotlin Translation Checklist

| UML Element | Kotlin Equivalent |
|---|---|
| `<<interface>> Name` / `(I)` | `interface Name { ... }` |
| `<<abstract>> Name` / `(A)` / *Italicized class* | `abstract class Name { ... }` |
| Concrete superclass with subclasses (`Child --\|> Parent`) | `open class Parent` (don't forget `open`!) |
| Concrete class with no subclasses | `class Name` |
| `+ field: Type` | `val field: Type` or `var field: Type` (default `public`) |
| `- field: Type` | `private val field: Type` or `private var field: Type` |
| `# field: Type` | `protected val field: Type` or `protected var field: Type` |
| *Italicized method* `+ foo(): Int` | `abstract fun foo(): Int` (inside abstract class) or `fun foo(): Int` (inside interface) |
| Underlined member | Inside `companion object { ... }` |
| `Child --\|> Parent` | `class Child(...) : Parent(...)` |
| `Impl ..\|> Interface` | `class Impl : Interface` (no `()`) |
| `Whole o-- Part` (Aggregation) | `Whole` receives `Part` via constructor/method and stores it in a field |
| `Whole *-- Part` (Composition) | `Whole` constructs and exclusively owns `Part` inside itself |
| `Client ..> Dependency` (Weak Dep) | `Dependency` appears as a **method parameter**, **return type**, or **local variable** — NOT as a field |

---

## Multiplicity Quick Guide
- `1` → single non-null reference (`val engine: Engine`)
- `0..1` → nullable reference (`var coupon: Coupon? = null`)
- `0..*` or `*` → list/collection (`val items: MutableList<Item> = mutableListOf()`)
- `1..*` → non-empty list/collection (validate in `init` with `require(items.isNotEmpty())`)
