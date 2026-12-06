# CMSC 23 Mock Exam — Answer Key & Explanations

---

## Part I — Multiple Choice

1. **B** — Kotlin classes and methods are `final` by default; `open` (or `abstract`) is required to inherit/override.
2. **B** — Dashed line with hollow triangle (`..|>`) = Realization. (`--|>` is Specialization, `..>` is Weak Dependency, `*--` is Composition.)
3. **C** — **Composition** (`*--`), because the parts' lifetime depends on the whole (`University`).
4. **A** — **SRP** (micromanaging each item's rules inside one method) and **OCP** (must edit the `when` block to add any new `BorrowableItem`).
5. **C** — **Method overloading** is compile-time (static) polymorphism. Overriding and interface dispatch are run-time polymorphism.
6. **B** — **Interface Segregation Principle (ISP)** — `ReceiptPrinter` is forced to implement methods (`scan`, `fax`) it doesn't use. (Throwing `UnsupportedOperationException` also creates an LSP hazard.)
7. **B** — Both use composition, but in **State**, states know about neighboring states and trigger automatic transitions on the context.
8. **C** — **Decorator** both realizes and wraps the same Component interface.
9. **A** — Keeping the template method non-overridable preserves the invariant algorithm skeleton while letting subclasses customize only the primitive steps.
10. **C** — Singleton acts as disguised global mutable state, creates hidden dependencies, and hampers testing.

---

## Part II — Pattern Identification

1. **Command Pattern** *(Behavioral)* — Encapsulates each edit action as an object with `execute()` and `undo()`.
2. **Abstract Factory Pattern** *(Creational)* — Creates compatible families of related UI widgets per OS theme.
3. **Observer Pattern** *(Behavioral)* — One-to-many push notifications from Subject to subscribed Observers.
4. **Adapter Pattern** *(Structural)* — Translates `OldPaymentGateway` (Adaptee) into `PaymentProcessor` (Target).
5. **Decorator Pattern** *(Structural)* — Dynamically stacks add-ons implementing the same `Beverage` interface.
6. **State Pattern** *(Behavioral)* — Vending machine delegates actions to state objects that transition automatically.
7. **Template Method Pattern** *(Behavioral)* — Abstract base class locks the 4-step pipeline; subclasses implement `extractData()` and `parseData()`.
8. **Iterator Pattern** *(Behavioral)* — Exposes `hasNext()` / `next()` traversal without leaking internal `Node` structure.

---

## Part III — SOLID Violations & Refactors

### Problem A — Violates **DIP** (Dependency Inversion Principle)
`NotificationManager` is tightly coupled to the concrete `GmailSender` class.
```kotlin
interface MessageSender {
    fun send(msg: String)
}

class GmailSender : MessageSender {
    override fun send(msg: String) = println("Gmail: $msg")
}

class NotificationManager(private val sender: MessageSender) {
    fun alertUser(msg: String) = sender.send(msg)
}
```

### Problem B — Violates **SRP** (Single Responsibility Principle)
`ReportGenerator` mixes **3 responsibilities**: (1) formatting report data, (2) writing to disk, and (3) console UI logging.
- **Fix**: Split into `ReportFormatter` (formats data to `String`), `FileStorage` (writes string to a file, throwing IO errors to caller), and let the caller handle printing/logging.

### Problem C — Violates **ISP** and **LSP**
- **ISP**: `Penguin` is forced to implement `fly()` even though it doesn't fly.
- **LSP**: Substituting a `Penguin` where a flying `Bird` is expected crashes with `UnsupportedOperationException`.
```kotlin
interface Bird {
    fun eat()
}

interface FlyingBird : Bird {
    fun fly()
}

class Penguin : Bird {
    override fun eat() = println("Eating fish")
}

class Eagle : FlyingBird {
    override fun eat() = println("Eating prey")
    override fun fly() = println("Soaring high!")
}
```

---

## Part IV — UML Class Diagram Solutions

1. **Relationships in the PlantUML snippet**:
   - `SwordAttack ..|> AttackStrategy` → **Realization** (`SwordAttack` implements `AttackStrategy`)
   - `BowAttack ..|> AttackStrategy` → **Realization** (`BowAttack` implements `AttackStrategy`)
   - `Hero o-- AttackStrategy` → **Aggregation** (`Hero` has-a `AttackStrategy` field; also the **Strategy Pattern**!)
   - `Hero ..> Monster` → **Weak Dependency** (`Hero.attack` temporarily uses `Monster` as a parameter)

2. **Factory Method UML (PlantUML)**:
   ```plantuml
   interface Document {
     +open(): String
   }
   class WordDocument
   class SpreadsheetDocument

   abstract class DocumentApp {
     +createDocument(): Document
     +launch(): String
   }
   class WordApp
   class SpreadsheetApp

   WordDocument ..|> Document
   SpreadsheetDocument ..|> Document
   WordApp --|> DocumentApp
   SpreadsheetApp --|> DocumentApp
   DocumentApp ..> Document
   WordApp ..> WordDocument
   SpreadsheetApp ..> SpreadsheetDocument
   ```

---

## Part V — Kotlin Coding Drills

### 1. Strategy Pattern (`ShoppingCart`)
```kotlin
interface DiscountStrategy {
    fun apply(subtotal: Double): Double
}

class NoDiscount : DiscountStrategy {
    override fun apply(subtotal: Double) = subtotal
}

class PercentageDiscount(private val percent: Double) : DiscountStrategy {
    override fun apply(subtotal: Double) = subtotal * (1.0 - percent / 100.0)
}

class FlatDiscount(private val amount: Double) : DiscountStrategy {
    override fun apply(subtotal: Double) = (subtotal - amount).coerceAtLeast(0.0)
}

class ShoppingCart(var discount: DiscountStrategy = NoDiscount()) {
    fun finalPrice(subtotal: Double): Double = discount.apply(subtotal)
}
```

### 2. Decorator Pattern (`Message`)
```kotlin
interface Message {
    fun content(): String
}

class SimpleMessage(private val text: String) : Message {
    override fun content(): String = text
}

abstract class MessageDecorator(protected val wrapped: Message) : Message

class EncryptedDecorator(wrapped: Message) : MessageDecorator(wrapped) {
    override fun content(): String = wrapped.content().reversed()
}

class TimestampDecorator(wrapped: Message) : MessageDecorator(wrapped) {
    override fun content(): String = "[2026] ${wrapped.content()}"
}

fun main() {
    val msg: Message = TimestampDecorator(EncryptedDecorator(SimpleMessage("Hello OOP")))
    println(msg.content()) // [2026] POO olleH
}
```
