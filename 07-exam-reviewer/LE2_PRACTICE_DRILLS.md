# LE2 Practice Drills — Problems in the Same Style as the 2nd Mock Exam

> Same format as the LE2 handout: **trace the output → write a subclass → refactor into a pattern and name the roles**. Answers are hidden in `▶ Answer` blocks — try first, then check.
> Worked solutions to the original handout: [`LE2_MOCK_EXAM_SOLUTIONS.md`](LE2_MOCK_EXAM_SOLUTIONS.md)

---

## 1. Tracing: Methods That Mutate Properties

```kotlin
open class Counter(var n: Int) {
    open fun step(k: Int): Int {
        n = n + k
        return n * 2
    }
    fun reset(): Int {
        val old = n
        n = 0
        return old
    }
}
open class TenCounter : Counter(10)
class Doubler(n: Int) : Counter(n) {
    override fun step(k: Int): Int {
        return super.step(k * 2) + 1
    }
}
```

1. `println(Counter(3).step(4))`
2. `println(TenCounter().n)`
3. `println(TenCounter().step(5))`
4. `val c = Counter(2); c.step(3); println(c.n)`
5. `val c = Counter(2); c.step(3); println(c.reset() + c.n)`
6. `println(Doubler(1).step(2))`
7. `val c: Counter = Doubler(0); println(c.step(1))`
8. `println(TenCounter(5).n)`

<details><summary>▶ Answer</summary>

1. **14** — `n = 3+4 = 7`, return `7*2`.
2. **10** — `: Counter(10)`.
3. **30** — `n = 15`, return 30.
4. **5** — the side effect persists on `c`.
5. **5** — `reset()` returns old value 5 and sets `n = 0`; `5 + 0 = 5`. (Left operand is evaluated first.)
6. **11** — `super.step(4)`: `n = 1+4 = 5`, returns 10; `+1` → 11.
7. **5** — declared type `Counter`, runtime type `Doubler` → `Doubler.step` runs: `super.step(2)`: `n = 2`, returns 4; `+1` → 5.
8. **Compile error** — `TenCounter` has no constructor parameter.
</details>

---

## 2. Tracing: Which Override Runs?

```kotlin
open class P {
    open fun hi() = "P-hi"
    open fun bye() = "P-bye"
    fun both() = hi() + "/" + bye()
}
open class M : P() {
    override fun hi() = "M-hi"
}
open class N : M() {
    override fun bye() = "N-bye"
    open fun extra() = "N-extra"
}
class O : N() {
    override fun hi() = "O-hi+" + super.hi()
}
```

1. `println(N().hi())`
2. `println(N().bye())`
3. `println(M().bye())`
4. `println(N().both())`
5. `println(O().both())`
6. `val p: P = O(); println(p.hi())`
7. `val p: P = N(); println(p.extra())`
8. `println(O().extra())`

<details><summary>▶ Answer</summary>

1. **M-hi** — N doesn't override `hi`; nearest is M.
2. **N-bye**
3. **P-bye**
4. **M-hi/N-bye** — `both()` is in P, but `hi()`/`bye()` inside it dispatch on the **runtime** object (N). This is the #1 trap.
5. **O-hi+M-hi/N-bye** — `super.hi()` in O means "the version in N's chain" → M's.
6. **O-hi+M-hi** — dynamic dispatch.
7. **Compile error** — declared type `P` has no `extra()`.
8. **N-extra** — inherited.
</details>

---

## 3. Tracing: Interfaces + List Polymorphism

```kotlin
interface Shape { fun area(): Int }

class Rect(val w: Int, val h: Int) : Shape {
    override fun area() = w * h
}
class Sq(val s: Int) : Shape {
    override fun area() = s * s
}
class Dot : Shape {
    val r: Int = 5
    override fun area() = 0
}
fun total(l: List<Shape>): Int {
    var t = 0
    for (s in l) t += s.area()
    return t
}
fun countBig(l: List<Shape>, min: Int): Int {
    var c = 0
    for (s in l) if (s.area() >= min) c++
    return c
}

val a = Rect(2, 3)
val b = Sq(4)
val d = Dot()
val list = listOf(a, b, d, Rect(1, 1))
```

1. `println(a.area())`
2. `println(d.area())`
3. `println(d.r)`
4. `println(total(list))`
5. `println(countBig(list, 6))`
6. `println(total(listOf()))`
7. `val s: Shape = Sq(3); println(s.s)`
8. `println(Dot(5).area())`

<details><summary>▶ Answer</summary>

1. **6**
2. **0** — `r` is irrelevant; `area()` returns literal 0.
3. **5**
4. **23** — 6 + 16 + 0 + 1.
5. **2** — areas 6, 16, 0, 1 → 6 and 16 are ≥ 6.
6. **0** — loop never runs.
7. **Compile error** — `Shape` has no property `s`. (Fix: `val s = Sq(3)` or cast.)
8. **Compile error** — `Dot` has no constructor parameter.
</details>

---

## 4. Coding: Write the Specialization

Each problem follows the IndentedLine template:
```kotlin
class Child(inherited: T, val extra: U) : Parent(inherited) {
    override fun method(): R { /* use super.method() */ }
}
```

### 4.1 `ShoutedLine`
Using the `Line` class from the exam, write `ShoutedLine` whose `display()` returns the line in UPPERCASE followed by `nBangs` exclamation marks. `ShoutedLine(listOf("hi","there"), 3).display()` → `"HI THERE!!!"`.

<details><summary>▶ Answer</summary>

```kotlin
class ShoutedLine(words: List<String>, val nBangs: Int) : Line(words) {
    override fun display(): String {
        return super.display().uppercase() + "!".repeat(nBangs)
    }
}
```
</details>

### 4.2 `NumberedLine`
`display()` returns `"<lineNo>: <words>"`. `NumberedLine(listOf("a","b"), 7).display()` → `"7: a b"`.

<details><summary>▶ Answer</summary>

```kotlin
class NumberedLine(words: List<String>, val lineNo: Int) : Line(words) {
    override fun display(): String = "$lineNo: " + super.display()
}
```
</details>

### 4.3 `ReversedLine` (no extra attribute)
`display()` returns the words in reverse order. `ReversedLine(listOf("a","b","c")).display()` → `"c b a"`.

<details><summary>▶ Answer</summary>

```kotlin
class ReversedLine(words: List<String>) : Line(words) {
    override fun display(): String = Line(words.reversed()).display()
}
```
or build the string with a loop over `words.reversed()` then `dropLast(1)`. (`super.display()` alone can't reorder, so reuse `Line` on a reversed list.)
</details>

### 4.4 `DiscountedProduct`
```kotlin
open class Product(val name: String, val price: Double) {
    open fun total(qty: Int): Double = price * qty
    open fun label(): String = "$name @ $price"
}
```
Write `DiscountedProduct` with an attribute `percent: Int`. `total` applies the discount; `label` appends `" (-<percent>%)"`.
`DiscountedProduct("Pen", 10.0, 20).total(3)` → `24.0`, `.label()` → `"Pen @ 10.0 (-20%)"`.

<details><summary>▶ Answer</summary>

```kotlin
class DiscountedProduct(name: String, price: Double, val percent: Int) : Product(name, price) {
    override fun total(qty: Int): Double = super.total(qty) * (100 - percent) / 100
    override fun label(): String = super.label() + " (-$percent%)"
}
```
`30.0 * 80 / 100 = 24.0` ✓
</details>

### 4.5 `BoxedLine` (harder)
`display()` wraps the line with `nPad` dashes on each side: `BoxedLine(listOf("x"), 2).display()` → `"--x--"`. Then: what does `IndentedLine(listOf("x"), 1)` print if you change `BoxedLine` to extend `IndentedLine` instead (and pass `nPad` as `nSpaces` too)?

<details><summary>▶ Answer</summary>

```kotlin
class BoxedLine(words: List<String>, val nPad: Int) : Line(words) {
    override fun display(): String = "-".repeat(nPad) + super.display() + "-".repeat(nPad)
}
```
If `class BoxedLine(words: List<String>, val nPad: Int) : IndentedLine(words, nPad)` (IndentedLine must be made `open`), then `super.display()` already has the indent: `BoxedLine(listOf("x"), 2).display()` → `"--  x--"`. Note IndentedLine must be `open` — Kotlin classes are **final by default**.
</details>

---

## 5. Design Patterns: Refactor & Name the Roles

### 5.1 Factory Method — Documents
```kotlin
interface Document { fun open(): String }
class PdfDoc(val path: String) : Document { override fun open() = "PDF $path" }
class WordDoc(val path: String) : Document { override fun open() = "DOCX $path" }

class Editor {
    fun openFile(kind: String, path: String): String {
        val doc = when (kind) {
            "pdf" -> PdfDoc(path)
            "word" -> WordDoc(path)
            else -> PdfDoc(path)
        }
        return "Editor: " + doc.open()
    }
}
```
a) Apply Factory Method (change only `Editor`, add classes). b) Factory method name? c) Factories? d) Products? e) OCP violation?

<details><summary>▶ Answer</summary>

```kotlin
abstract class Editor {
    abstract fun createDocument(path: String): Document
    fun openFile(path: String): String {
        val doc = createDocument(path)
        return "Editor: " + doc.open()
    }
}
class PdfEditor : Editor() {
    override fun createDocument(path: String): Document = PdfDoc(path)
}
class WordEditor : Editor() {
    override fun createDocument(path: String): Document = WordDoc(path)
}
```
b) `createDocument` c) `Editor` (creator), `PdfEditor`, `WordEditor` (concrete creators) d) `Document` (product), `PdfDoc`, `WordDoc` (concrete products) e) Adding `ExcelDoc` requires editing the `when` inside `Editor.openFile` — modification, not extension.
</details>

### 5.2 Factory Method — spot the mistakes
A classmate submitted this. List every problem.
```kotlin
class Notifier {
    open fun createNotification(message: String): SMSNotification = SMSNotification(message)
    fun sendNotification(message: String, recipient: String) {
        createNotification(message).send(recipient)
    }
}
class EmailNotifier : Notifier() {
    override fun createNotification(message: String) = EmailNotification(message)
}
```

<details><summary>▶ Answer</summary>

1. `Notifier` isn't `open`/`abstract` → `EmailNotifier` can't extend it (**compile error**).
2. Return type is the concrete `SMSNotification`, not the `Notification` interface → `EmailNotifier`'s override returning `EmailNotification` is an incompatible return type (**compile error**). The factory method must return the **product interface**.
3. Design: better to make `Notifier` abstract with `abstract fun createNotification(...): Notification` and add `SMSNotifier`, so the base class isn't secretly coupled to SMS.
</details>

### 5.3 Strategy (likely next pattern) — Shipping fees
```kotlin
class Checkout {
    fun fee(method: Int, kg: Double): Double = when (method) {
        1 -> 50.0 + 10 * kg       // standard
        2 -> 120.0 + 15 * kg      // express
        else -> 0.0               // pickup
    }
}
```
Refactor with Strategy so the method can be **swapped at runtime**. Name the roles.

<details><summary>▶ Answer</summary>

```kotlin
interface ShippingStrategy { fun fee(kg: Double): Double }
class Standard : ShippingStrategy { override fun fee(kg: Double) = 50.0 + 10 * kg }
class Express  : ShippingStrategy { override fun fee(kg: Double) = 120.0 + 15 * kg }
class Pickup   : ShippingStrategy { override fun fee(kg: Double) = 0.0 }

class Checkout(var strategy: ShippingStrategy) {
    fun fee(kg: Double) = strategy.fee(kg)
}
// val c = Checkout(Standard()); c.strategy = Express()
```
Context: `Checkout`. Strategy: `ShippingStrategy`. Concrete strategies: `Standard`, `Express`, `Pickup`.
**Factory Method vs Strategy:** FM *creates an object* via subclass override (inheritance, decided once); Strategy *delegates an algorithm* to an object you hold (composition, swappable at runtime).
</details>

### 5.4 Decorator — Line formatting
Instead of `IndentedLine`, `ShoutedLine`, `IndentedShoutedLine`, `ShoutedIndentedNumberedLine`…, how would Decorator avoid the class explosion? Sketch it.

<details><summary>▶ Answer</summary>

```kotlin
interface Displayable { fun display(): String }
class PlainLine(val words: List<String>) : Displayable {
    override fun display() = words.joinToString(" ")
}
abstract class LineDecorator(val inner: Displayable) : Displayable
class Indent(inner: Displayable, val n: Int) : LineDecorator(inner) {
    override fun display() = " ".repeat(n) + inner.display()
}
class Shout(inner: Displayable) : LineDecorator(inner) {
    override fun display() = inner.display().uppercase()
}
// Indent(Shout(PlainLine(listOf("hi","you"))), 2).display() → "  HI YOU"
```
Component: `Displayable`. Concrete component: `PlainLine`. Decorator: `LineDecorator` (wraps **and** implements the component). Concrete decorators: `Indent`, `Shout`. Order matters: `Shout(Indent(...))` gives the same here but not in general.
</details>

### 5.5 Template Method — spot it
```kotlin
abstract class Report {
    fun generate(): String = header() + "\n" + body() + "\n" + footer()
    open fun header() = "=== REPORT ==="
    abstract fun body(): String
    open fun footer() = "--- end ---"
}
class SalesReport : Report() { override fun body() = "Sales: 100" }
```
a) Which pattern? b) Which is the template method? c) Which are hooks vs. primitive (required) steps? d) Output of `SalesReport().generate()`?

<details><summary>▶ Answer</summary>

a) Template Method. b) `generate()` (non-open, fixes the order of steps). c) `body()` is the abstract **primitive operation** (must override); `header()`/`footer()` are **hooks** (optional overrides with defaults). d)
```
=== REPORT ===
Sales: 100
--- end ---
```
</details>

---

## 6. Short-Answer Theory (likely 1–2 pointers each)

1. Why must `Line` be declared `open` for `IndentedLine` to compile?
2. Difference between `class B : A(12)` and `class B(x: Int) : A(x)`?
3. What is dynamic dispatch? Give an example from the mock exam.
4. Which SOLID principle does `ff(l: List<Foo>)` demonstrate, and why?
5. Factory Method uses ______ (inheritance/composition); Abstract Factory uses ______.
6. Name the four roles of Factory Method.
7. Why is a `when` on a type code a code smell? Name two patterns that remove it.

<details><summary>▶ Answer</summary>

1. Kotlin classes are **final by default**; `open` allows subclassing. Same for methods: `display` must be `open` to be overridden.
2. The first always passes 12 (B takes no args); the second forwards a caller-supplied value.
3. The method version is chosen by the object's **runtime** class, not the variable's declared type. `val q: Q = S(); q.yyy()` prints `bar`.
4. **OCP** (and **DIP**): `ff` depends on the `Foo` abstraction; new `Foo` implementations work without modifying `ff`. Also shows **LSP**: any `Foo` can be substituted.
5. Inheritance; composition.
6. Product, Concrete Product, Creator, Concrete Creator.
7. Every new type forces editing the `when` (OCP violation) and couples the class to all concretes. Factory Method (for creation), Strategy / State (for behaviour), plain polymorphism.
</details>

---

## 7. Exam-Day Checklist

- [ ] Tracing: write a value table; assignments happen **before** the `return` below them.
- [ ] `: Parent(arg)` — the argument is fixed per subclass; child with no params can't take args.
- [ ] Nearest override up the chain wins; methods called *inside* a parent method still dispatch to the runtime class.
- [ ] Declared type decides **what compiles**; runtime type decides **what runs**.
- [ ] Subclass template: plain param for inherited fields, `val` for new attributes, `override`, `super.method()`.
- [ ] Factory method returns the **interface**; creator is **abstract**; one concrete creator per product; type-code parameter disappears.
- [ ] OCP answer = "adding a new type requires modifying the `when` in existing class X".
