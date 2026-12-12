# LE2 Practice Drills — Problems in the Same Style as the 2nd Mock Exam

> Same format as the LE2 handout: **trace the output → write a subclass → refactor into a pattern and name the roles**. Answers are hidden in `▶ Answer` blocks — try first, then check.
> Full PDF version (problem → answer → explanation): [`latex/LE2_COMPLETE_REVIEWER.pdf`](latex/LE2_COMPLETE_REVIEWER.pdf)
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
6. **O-hi+M-hi** — the actual object is an `O`, so its override runs (run-time polymorphism).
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

Each problem follows the IndentedLine template. All answers use only plain parameters, `val` attributes, `for` loops, `+`, and `super` — the same tools as the exam's `Line` class and the lecture notes.
```kotlin
class Child(inheritedParam: T, val newAttribute: U) : Parent(inheritedParam) {
    override fun method(): R { /* use super.method() */ }
}
```

### 4.1 `ExclaimedLine`
Using the `Line` class from the exam, write `ExclaimedLine`, whose `display` returns the line followed by `nBangs` exclamation marks. `ExclaimedLine(listOf("hi","there"), 3).display()` → `"hi there!!!"`.

<details><summary>▶ Answer</summary>

```kotlin
class ExclaimedLine(words: List<String>, val nBangs: Int) : Line(words) {
    override fun display(): String {
        var bangs = ""
        for (i in 1..nBangs) {
            bangs = bangs + "!"
        }
        return super.display() + bangs
    }
}
```
The loop adds one `!` per repetition, and the result goes *after* the parent's line.
</details>

### 4.2 `NumberedLine`
`display()` returns `"<lineNo>: <words>"`. `NumberedLine(listOf("a","b"), 7).display()` → `"7: a b"`.

<details><summary>▶ Answer</summary>

```kotlin
class NumberedLine(words: List<String>, val lineNo: Int) : Line(words) {
    override fun display(): String {
        return "$lineNo: " + super.display()
    }
}
```
</details>

### 4.3 `ReversedLine` (no extra attribute)
`display()` returns the words in reverse order. `ReversedLine(listOf("a","b","c")).display()` → `"c b a"`.

<details><summary>▶ Answer</summary>

```kotlin
class ReversedLine(words: List<String>) : Line(words) {
    override fun display(): String {
        var concatenation = ""
        for (i in words.size - 1 downTo 0) {
            concatenation = concatenation + words[i] + " "
        }
        return concatenation.dropLast(1)
    }
}
```
`super.display()` cannot reorder the words, so the override builds the string itself, walking the indices backwards with `downTo` (used in the lecture notes) and removing the last space with `dropLast(1)` like `Line` does.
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
    override fun total(qty: Int): Double {
        return super.total(qty) * (100 - percent) / 100
    }
    override fun label(): String {
        return super.label() + " (-$percent%)"
    }
}
```
`30.0 * 80 / 100 = 24.0` ✓. `name` and `price` have no `val` because they are already attributes of `Product`.
</details>

### 4.5 `BoxedLine` (harder)
`display()` wraps the line with `nPad` dashes on each side: `BoxedLine(listOf("x"), 2).display()` → `"--x--"`. Then: what must change, and what is the output, if `BoxedLine` extends `IndentedLine(words, nPad)` instead of `Line`?

<details><summary>▶ Answer</summary>

```kotlin
class BoxedLine(words: List<String>, val nPad: Int) : Line(words) {
    override fun display(): String {
        var dashes = ""
        for (i in 1..nPad) {
            dashes = dashes + "-"
        }
        return dashes + super.display() + dashes
    }
}
```
To extend `IndentedLine`, it must first be declared `open class IndentedLine` (Kotlin classes are **final by default**). Then `super.display()` already includes the indent, so `BoxedLine(listOf("x"), 2).display()` → `"--  x--"`.
</details>

---

## 5. Design Patterns: Refactor & Name the Parts (lecture-notes terms)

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
open class Editor {
    open fun newDocument(path: String): Document {
        return PdfDoc(path)
    }
    fun openFile(path: String): String {
        val doc = newDocument(path)
        return "Editor: " + doc.open()
    }
}
class WordEditor : Editor() {
    override fun newDocument(path: String): Document {
        return WordDoc(path)
    }
}
```
b) `newDocument` c) `Editor` (factory) and `WordEditor` (factory specialization) d) `Document` (product abstraction), `PdfDoc`, `WordDoc` (product realizations) e) Adding `ExcelDoc` requires editing the `when` inside `Editor.openFile` — the factory is modified instead of extended. (Abstract variant with `PdfEditor` + `WordEditor` is equally correct.)
</details>

### 5.2 Factory Method — spot the mistakes
A classmate submitted this. List every problem.
```kotlin
class Notifier {
    open fun newNotification(message: String): SMSNotification = SMSNotification(message)
    fun sendNotification(message: String, recipient: String) {
        newNotification(message).send(recipient)
    }
}
class EmailNotifier : Notifier() {
    override fun newNotification(message: String) = EmailNotification(message)
}
```

<details><summary>▶ Answer</summary>

1. `Notifier` isn't `open` → `EmailNotifier` can't extend it (**compile error**; classes are final by default).
2. The factory method returns the concrete `SMSNotification`, so the override returning `EmailNotification` is rejected (**compile error**). The notes say the factory method is "specified to return the abstraction `Product`" → return type must be `Notification`.

With both fixed, it is exactly the mock exam's answer.
</details>

### 5.3 Strategy — Shipping fees
```kotlin
class Checkout {
    fun fee(method: Int, kg: Double): Double = when (method) {
        1 -> 50.0 + 10 * kg       // standard
        2 -> 120.0 + 15 * kg      // express
        else -> 0.0               // pickup
    }
}
```
Refactor with Strategy so the method can be **swapped at runtime**. Name the parts.

<details><summary>▶ Answer</summary>

```kotlin
interface ShippingStrategy { fun execute(kg: Double): Double }
class Standard : ShippingStrategy { override fun execute(kg: Double): Double = 50.0 + 10 * kg }
class Express  : ShippingStrategy { override fun execute(kg: Double): Double = 120.0 + 15 * kg }
class Pickup   : ShippingStrategy { override fun execute(kg: Double): Double = 0.0 }

class Checkout(var strategy: ShippingStrategy) {
    fun fee(kg: Double): Double {
        return strategy.execute(kg)
    }
}
// val c = Checkout(Standard()); c.fee(2.0) == 70.0; c.strategy = Express(); c.fee(2.0) == 150.0
```
Lecture-notes Strategy: a `Strategy` abstraction with `execute(...)`, one realization per strategy, and a class that holds a strategy and calls `strategy.execute(...)`. Here: abstraction `ShippingStrategy`, realizations `Standard`/`Express`/`Pickup`, used by `Checkout`.
**Factory Method vs Strategy:** in FM a *subclass of the factory* decides which object to *create*; in Strategy the class *holds* a strategy object and *delegates* a calculation to it (swappable any time).
</details>

### 5.4 Decorator — Line formatting
Instead of `IndentedLine`, `BorderedLine`, `IndentedBorderedLine`, `NumberedBorderedLine`…, how does the lecture notes' Decorator avoid the class explosion? Sketch it.

<details><summary>▶ Answer</summary>

```kotlin
// SimpleClass: Line from the exam
abstract class BaseDecorator(protected val wrappedObject: Line) : Line(wrappedObject.words) {
    abstract override fun display(): String
}
class BorderedLine(wrappedObject: Line) : BaseDecorator(wrappedObject) {
    override fun display(): String {
        return "[" + wrappedObject.display() + "]"
    }
}
class IndentDecorator(wrappedObject: Line, val nSpaces: Int) : BaseDecorator(wrappedObject) {
    override fun display(): String {
        var spaces = ""
        for (i in 1..nSpaces) {
            spaces = spaces + " "
        }
        return spaces + wrappedObject.display()
    }
}
// val plain = Line(listOf("hi", "you"))
// IndentDecorator(BorderedLine(plain), 2).display()  → "  [hi you]"
// BorderedLine(IndentDecorator(plain, 2)).display()  → "[  hi you]"
```
Notes' parts: the simple class (`Line`), an abstract `BaseDecorator` that **specializes** it and keeps a **`protected` `wrappedObject`**, and decorators that call `wrappedObject`'s version and then add something extra. One class per feature instead of one per combination (2ⁿ). Order of wrapping matters.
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
a) Which pattern? b) Which is the template method? c) Which steps *must* be implemented and which *may* be overridden? d) Output of `SalesReport().generate()`?

<details><summary>▶ Answer</summary>

a) Template Method. b) `generate()` (not `open`, so the order of steps is fixed). c) `body()` is an abstract step with no default → must be implemented; `header()`/`footer()` are concrete steps with defaults → may be overridden. (The notes: make a step abstract when it has no default.) d)
```
=== REPORT ===
Sales: 100
--- end ---
```
</details>

### 5.6 Observer — a weather publisher
Write a `WeatherPublisher` with a list of observers and `subscribe`, `unsubscribe`, `notifyObservers`. Write an observer that prints the temperature and one that warns above 35.

<details><summary>▶ Answer</summary>

```kotlin
interface TempObserver { fun update(temp: Double) }

class WeatherPublisher {
    private val observers = mutableListOf<TempObserver>()
    private var temperature = 0.0
    fun subscribe(o: TempObserver) { observers.add(o) }
    fun unsubscribe(o: TempObserver) { observers.remove(o) }
    fun notifyObservers() {
        for (o in observers) {
            o.update(temperature)
        }
    }
    fun setTemperature(t: Double) {
        temperature = t
        notifyObservers()
    }
}
class Display : TempObserver {
    override fun update(temp: Double) { println("Now: $temp C") }
}
class HeatAlarm : TempObserver {
    override fun update(temp: Double) {
        if (temp > 35) {
            println("WARNING: heat!")
        }
    }
}
```
Notes' parts: a **publisher** with `subscribe`/`unsubscribe`/`notifyObservers`, and an **observer (subscriber)** abstraction with `update(...)`.
</details>

---

## 6. Short-Answer Theory

1. Why must `Line` be declared `open` for `IndentedLine` to compile?
2. Difference between `class B : A(12)` and `class B(x: Int) : A(x)`?
3. What is run-time polymorphism, and which two relationships achieve it (lecture notes)? Example from the mock exam.
4. Which SOLID principle does `ff(l: List<Foo>)` demonstrate, and why?
5. How does Factory Method differ from Abstract Factory?
6. Name the parts of Factory Method in the lecture notes' terms.
7. Why is a `when` on a type code a code smell? Which patterns remove it?

<details><summary>▶ Answer</summary>

1. Kotlin classes are **final by default**; `open` allows specialization. Same for methods: `display` must be `open` to be overridden.
2. The first always passes 12 (`B` takes no args, so `B(5)` fails); the second forwards a caller-supplied value.
3. The version of a method that runs is chosen by the object's **actual** class at run time; achieved through **specialization** and **realization**. `val q: Q = S(); q.yyy()` prints `bar`.
4. **DIP** ("depend on abstractions instead of implementations"): `ff` uses only `Foo`. Also **OCP** (new `Foo` realizations need no change to `ff`) and **LSP** (any realization can be substituted).
5. FM: **one** factory method, overridden by factory specializations. AF: an `AbstractFactory` with **several** factory methods (`newProductA()`, `newProductB()`), realized by factory variants that each create a matching family (the notes' dungeon monster variants).
6. Product, product realizations, factory, factory method, factory specializations.
7. Every new type forces editing the `when` (OCP violation) and couples the class to all concretes (DIP); the notes call `is`-checks in a `when` a "symptom of smelly design". Factory Method (creation), Strategy / State (behaviour), or plain overriding.
</details>

---

## 7. Exam-Day Checklist

- [ ] Tracing: write a value table; assignments happen **before** the `return` below them.
- [ ] `: Parent(arg)` — the argument is fixed per subclass; a child with no params can't take args.
- [ ] Nearest override up the chain wins; methods called *inside* a parent method still run the actual object's version.
- [ ] Declared type decides **what compiles**; the actual object decides **what runs**.
- [ ] Specialization template: plain param for inherited attributes, `val` for new attributes, `override`, `super.method()`.
- [ ] Build strings with `for` loops and `+`, like the exam's `Line` class.
- [ ] Factory Method in the notes' words: factory, factory method (returns the product abstraction), factory specialization, product, product realization.
- [ ] OCP answer = "adding a new type requires modifying the `when` in existing class X; with the pattern we extend instead".
