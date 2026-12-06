# Module 09 — UML-to-Kotlin & Kotlin-to-UML Translation Guide

> **Goal:** Convert any PlantUML Class Diagram into exact, compiling Kotlin code — and draw clean PlantUML from any Kotlin snippet — without missing modifiers or arrows.
> **Practice Drills:** [`UML_DRILLS.md`](UML_DRILLS.md) · **Runnable Solutions:** [`UMLDrillsSolutions.kt`](UMLDrillsSolutions.kt)

---

## 1. Step-by-Step Translation Workflow (UML → Kotlin)

When an exam hands you a UML diagram, translate it in this exact order:
1. **Interfaces first** (`<<interface>>` → `interface Foo { ... }`).
2. **Abstract classes next** (`<<abstract>>` → `abstract class Bar { ... }`; italicized methods become `abstract fun`).
3. **Concrete superclasses** (any concrete class that has a `--|>` arrow pointing to it MUST be `open class`!).
4. **Concrete subclasses / realizations** (`class Sub : Super(), MyInterface` — remember: `()` for superclass, NO `()` for interface).
5. **Fields vs Parameters:**
   - `o--`, `*--`, `-->` → **stored as a property/field** inside the class.
   - `..>` (Weak Dependency) → **method parameter, return type, or local variable ONLY** (NOT a field!).

---

## 2. Complete UML → Kotlin Reference Table

| UML Element | Kotlin Equivalent | Watch Out! |
|---|---|---|
| `<<interface>> Name` | `interface Name` | No constructor, no backing state |
| `<<abstract>> Name` | `abstract class Name` | Cannot be instantiated directly |
| `Child --\|> Parent` | `class Child : Parent()` | `Parent` must be `open` or `abstract` |
| `Impl ..\|> Interface` | `class Impl : Interface` | **No `()`** after interface name |
| `+ x: Int` / `- x: Int` / `# x: Int` | `val x: Int` / `private val x: Int` / `protected val x: Int` | `public` is default in Kotlin |
| *Italicized* `+ f(): Int` | `abstract fun f(): Int` | Inside `abstract class` |
| Underlined member | Inside `companion object { ... }` | Class-level ("static") member |
| `Whole o-- Part` | Field injected via constructor/method | Part created **outside** Whole |
| `Whole *-- Part` | Field created inside `Whole` (`private val p = Part()`) | Part created & owned **exclusively** by Whole |
| `Client ..> Used` | `fun work(u: Used)` | Temporary use — NOT a field |

---

## 3. Multiplicity → Kotlin Type

| UML Multiplicity | Kotlin Property Type |
|---|---|
| `1` | Non-null reference (`val engine: Engine`) |
| `0..1` | Nullable reference (`var coupon: Coupon? = null`) |
| `0..*` or `*` | Collection (`val items: MutableList<Item> = mutableListOf()`) |
| `1..*` | Non-empty collection (validate in `init { require(items.isNotEmpty()) }`) |
