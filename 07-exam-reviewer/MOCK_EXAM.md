# CMSC 23 OOP & Design Patterns — Mock Exam

> Try solving every section **without** looking at [`ANSWER_KEY.md`](ANSWER_KEY.md) first!

---

## Part I — Multiple Choice (10 pts)

1. **In Kotlin, what happens if you try to inherit from `class Vehicle` without any extra modifier?**
   - A. It compiles normally because Kotlin classes are open by default.
   - B. It fails to compile because Kotlin classes are `final` by default and require `open` (or `abstract`).
   - C. It compiles, but methods cannot be overridden.
   - D. It automatically converts `Vehicle` into an interface.

2. **Which UML arrow represents *Realization* (a class implementing an interface)?**
   - A. Solid line with hollow triangle (`--|>`)
   - B. Dashed line with hollow triangle (`..|>`)
   - C. Dashed line with open arrowhead (`..>`)
   - D. Solid line with filled diamond (`*--`)

3. **A `University` has `Department`s. If the `University` closes permanently, its `Department`s cease to exist. Which relationship best models this?**
   - A. Weak Dependency
   - B. Aggregation
   - C. Composition
   - D. Specialization

4. **A method `calculateFee(item: BorrowableItem)` uses `when (item) { is Book -> ...; is PC -> ... }`. Which TWO SOLID principles does this most directly violate?**
   - A. SRP and OCP
   - B. ISP and LSP
   - C. DIP and ISP
   - D. LSP and SRP

5. **Which concept is resolved at *compile time* rather than *run time*?**
   - A. Method overriding
   - B. Dynamic dispatch through an interface
   - C. Method overloading
   - D. Subtype polymorphism

6. **A class `SmartPrinter` implements a giant `Machine` interface containing `print()`, `scan()`, and `fax()`. A basic `ReceiptPrinter` only prints and throws `UnsupportedOperationException` in `scan()` and `fax()`. Which principle is primarily violated?**
   - A. Dependency Inversion Principle
   - B. Interface Segregation Principle
   - C. Open/Closed Principle
   - D. Single Responsibility Principle

7. **How does the *State* pattern differ from the *Strategy* pattern?**
   - A. State uses inheritance while Strategy uses composition.
   - B. In State, concrete state objects typically trigger transitions on the context; in Strategy, the client explicitly selects the algorithm.
   - C. Strategy is a Creational pattern while State is a Behavioral pattern.
   - D. State cannot change behavior at runtime.

8. **Which design pattern wraps an object in layers that implement the *exact same interface* as the wrapped object?**
   - A. Adapter
   - B. Facade
   - C. Decorator
   - D. Abstract Factory

9. **In the *Template Method* pattern, why is the template method itself kept `final` (non-`open` in Kotlin)?**
   - A. So subclasses cannot override the invariant skeleton/order of steps of the algorithm.
   - B. So the class can be instantiated without subclasses.
   - C. To allow multiple inheritance.
   - D. Because Kotlin forbids `open` methods in abstract classes.

10. **Why is the *Singleton* pattern often criticized as an anti-pattern?**
    - A. It cannot be implemented in Kotlin.
    - B. It creates too many object instances in memory.
    - C. It introduces global mutable state, hides dependencies, and makes unit testing harder.
    - D. It violates the Adapter interface.

---

## Part II — Pattern Identification (8 pts)

For each scenario, name the **single best Design Pattern** (and its category: Creational / Structural / Behavioral):

1. You are building a text editor where users can type, bold, delete, and press **Ctrl+Z** to undo their last 20 actions in reverse order.
2. You are building a cross-platform UI toolkit that must produce matching families of `Button`, `Checkbox`, and `Scrollbar` for either **Windows** or **macOS** without mixing styles.
3. A stock-trading app needs to push live price changes automatically to a mobile widget, an email alert service, and a charting panel whenever a stock price updates.
4. You have a legacy `OldPaymentGateway` class with `makeTransfer(cents: Int)`, but your new checkout system expects a `PaymentProcessor` interface with `pay(pesos: Double)`. You cannot edit `OldPaymentGateway`.
5. A coffee shop lets customers dynamically add any combination of `Milk`, `Mocha`, `Whip`, and `ExtraShot` to a `BaseCoffee`, computing the combined cost and description without creating subclasses for every combination.
6. A vending machine behaves differently when `insertCoin()` or `dispense()` is called depending on whether it is currently `Idle`, `HasCoin`, or `SoldOut`, transitioning automatically between those modes.
7. A data-mining tool parses CSV, JSON, and PDF files. All three follow the exact same 4-step pipeline (`openFile → extractData → parseData → closeFile`), differing only in `extractData` and `parseData`.
8. You want to traverse a custom `BinarySearchTree` in-order and pre-order using a uniform `hasNext()` / `next()` loop without exposing the tree's internal `Node` pointers.

---

## Part III — Spot the SOLID Violation & Refactor (3 Problems)

### Problem A
```kotlin
class NotificationManager {
    private val gmail = GmailSender() // concrete class

    fun alertUser(msg: String) {
        gmail.sendGmail(msg)
    }
}
```
1. Which SOLID principle is violated?
2. Sketch the refactored Kotlin interfaces/classes.

### Problem B
```kotlin
class ReportGenerator {
    fun generateAndSave(data: List<String>, filename: String) {
        val formatted = data.joinToString("\n")
        java.io.File(filename).writeText(formatted)
        println("Saved report to $filename!")
    }
}
```
1. Why does this violate **SRP** (list at least 2 distinct responsibilities mixed together)?
2. How should you split it?

### Problem C
```kotlin
interface Bird {
    fun eat()
    fun fly()
}

class Penguin : Bird {
    override fun eat() = println("Eating fish")
    override fun fly() = throw UnsupportedOperationException("Penguins cannot fly!")
}
```
1. Which TWO SOLID principles are violated here?
2. Refactor using **Role Interfaces**.

---

## Part IV — UML Class Diagram Challenge (2 Problems)

1. **Read the PlantUML snippet** and list every class relationship shown:
   ```plantuml
   interface AttackStrategy
   class SwordAttack
   class BowAttack
   class Hero {
     -strategy: AttackStrategy
     +attack(target: Monster)
   }
   class Monster

   SwordAttack ..|> AttackStrategy
   BowAttack ..|> AttackStrategy
   Hero o-- AttackStrategy
   Hero ..> Monster
   ```
2. **Design a UML Class Diagram** (in PlantUML or ASCII) for a **Factory Method** system where `DocumentApp` (abstract) has `createDocument(): Document`, and concrete apps `WordApp` and `SpreadsheetApp` create `WordDocument` and `SpreadsheetDocument`.

---

## Part V — Kotlin Coding Drills (2 Problems)

1. **Strategy Pattern**: Write a Kotlin `ShoppingCart` that accepts a `DiscountStrategy` (`NoDiscount`, `PercentageDiscount(percent)`, `FlatDiscount(amount)`) and computes `finalPrice(subtotal: Double): Double`.
2. **Decorator Pattern**: Write a `Message` interface with `content(): String`, a `SimpleMessage(text: String)`, and two decorators: `EncryptedDecorator` (reverses the string) and `TimestampDecorator` (prepends `"[2026] "`). Show how to stack them in `main()`.
