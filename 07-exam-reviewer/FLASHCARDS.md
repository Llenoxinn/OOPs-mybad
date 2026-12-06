# CMSC 23 Interactive Flashcards (25 Active-Recall Cards)

Click any question to reveal the answer! Great for quick mobile review on GitHub.

---

### OOP & Kotlin
<details><summary>1. What are the 3 kinds of abstraction an Object provides?</summary>
<strong>Data abstraction</strong> (relevant state/attributes), <strong>Behavior abstraction</strong> (methods hiding mechanics), and <strong>Organizational abstraction</strong> (bundling related state + behavior into domain entities).
</details>

<details><summary>2. What is the difference between an object's Interface and its Implementation?</summary>
The <strong>Interface</strong> is <em>what</em> the object can do (public contract). The <strong>Implementation</strong> is <em>how</em> it does it (hidden private fields and internal logic).
</details>

<details><summary>3. Compile-time vs Run-time polymorphism?</summary>
<strong>Compile-time</strong>: Method overloading (same name, different params). <strong>Run-time</strong>: Method overriding / dynamic dispatch via inheritance or interfaces.
</details>

<details><summary>4. Why does <code>class Dog : Animal()</code> fail in Kotlin if <code>Animal</code> has no modifier?</summary>
Kotlin classes and methods are <code>final</code> by default. You must mark the superclass (and overridable methods) with <code>open</code> (or <code>abstract</code>).
</details>

<details><summary>5. What does <code>val x = name?.length ?: 0</code> do in Kotlin?</summary>
Safe-calls <code>.length</code> if <code>name</code> is non-null; otherwise the Elvis operator <code>?:</code> returns the fallback <code>0</code>.
</details>

<details><summary>6. According to SRP, should a domain method catch/print its own errors or throw an exception?</summary>
<strong>Throw an exception.</strong> The method reports the problem; the caller decides how to handle or display it.
</details>

---

### Class Relationships & UML
<details><summary>7. Realization vs Specialization in UML?</summary>
<strong>Realization</strong> (<code>..|&gt;</code>, dashed line + hollow triangle) = class implements an interface. <strong>Specialization</strong> (<code>--|&gt;</code>, solid line + hollow triangle) = subclass inherits from superclass.
</details>

<details><summary>8. Weak Dependency vs Structural Dependency?</summary>
<strong>Weak Dependency</strong> (<code>..&gt;</code>) = class B is only a method parameter, return type, or local variable. <strong>Structural Dependency</strong> = class B is stored as a field/attribute.
</details>

<details><summary>9. Aggregation vs Composition (UML arrows + lifetime rule)?</summary>
<strong>Aggregation</strong> (<code>o--</code>, hollow diamond): part survives if whole is destroyed. <strong>Composition</strong> (<code>*--</code>, filled diamond): part's lifetime depends on the whole.
</details>

<details><summary>10. In PlantUML class diagrams, what do italicized names and <code>+ - # ~</code> mean?</summary>
<em>Italics</em> = abstract class, interface, or abstract method. <code>+</code> public, <code>-</code> private, <code>#</code> protected, <code>~</code> package/internal.
</details>

---

### SOLID Principles
<details><summary>11. What is a "God Class" and which SOLID principle does it violate?</summary>
A class that holds too many responsibilities, knows other objects' secrets, and micromanages them (often via <code>is</code> type checks). Violates <strong>SRP</strong> (and usually <strong>OCP</strong>).
</details>

<details><summary>12. Why are <code>is</code> / <code>instanceof</code> checks considered a code smell?</summary>
They discriminate by concrete type, forcing you to edit existing client code whenever a new subtype is added (violates <strong>OCP</strong> & <strong>SRP</strong>). Replace with polymorphism.
</details>

<details><summary>13. What does "Closed for modification, open for extension" (OCP) mean?</summary>
You should be able to add new behavior/types by writing new classes (implementing an interface or extending a base class) without editing existing working code.
</details>

<details><summary>14. What is the Liskov Substitution Principle (LSP) test?</summary>
Can every instance of supertype <code>T</code> be replaced by subtype <code>S</code> without breaking client expectations or throwing surprise exceptions? If not, <code>S</code> shouldn't extend/realize <code>T</code>.
</details>

<details><summary>15. How do Role Interfaces solve Interface Segregation Principle (ISP) violations?</summary>
Instead of one fat interface (e.g., <code>Prop</code>), split into cohesive capability interfaces (<code>BreakableProp</code>, <code>BurnableProp</code>, <code>ClimbableProp</code>) so classes only implement what makes sense.
</details>

<details><summary>16. State the Dependency Inversion Principle (DIP).</summary>
High-level and low-level modules should both depend on <strong>abstractions (interfaces)</strong>, not concrete implementations.
</details>

---

### Design Patterns
<details><summary>17. Factory Method vs Abstract Factory?</summary>
<strong>Factory Method</strong> uses inheritance (one abstract method creating one product). <strong>Abstract Factory</strong> uses composition (a factory object with multiple methods creating a <em>family of related products</em>).
</details>

<details><summary>18. Why is Singleton often considered an anti-pattern?</summary>
It acts as global mutable state, hides dependencies between classes, complicates unit testing, and violates SRP.
</details>

<details><summary>19. What makes the Decorator pattern's UML unique?</summary>
The Decorator <strong>BOTH realizes (<code>..|&gt;</code>) AND wraps (<code>o--</code>)</strong> the exact same Component interface.
</details>

<details><summary>20. Decorator vs Adapter?</summary>
<strong>Decorator</strong> keeps the <em>same interface</em> and stacks added behavior. <strong>Adapter</strong> translates an <em>incompatible interface</em> into the target interface a client expects.
</details>

<details><summary>21. Strategy vs State?</summary>
Both delegate to a composed interface, but in <strong>Strategy</strong> the <em>client</em> swaps algorithms independently; in <strong>State</strong> the <em>state objects</em> know neighboring states and trigger automatic transitions.
</details>

<details><summary>22. Strategy vs Template Method?</summary>
<strong>Strategy</strong> uses <em>composition</em> to swap an entire algorithm at runtime. <strong>Template Method</strong> uses <em>inheritance</em> to lock the algorithm skeleton and override specific steps in subclasses.
</details>

<details><summary>23. Name the 4 roles in the Command pattern.</summary>
<strong>Command</strong> (interface), <strong>ConcreteCommand</strong>, <strong>Receiver</strong> (does the real work), and <strong>Invoker</strong> (executes & stores command history for undo).
</details>

<details><summary>24. What problem does the Observer pattern solve?</summary>
Eliminates wasteful polling and tight coupling by letting a <strong>Subject</strong> automatically push updates to any number of subscribed <strong>Observers</strong>.
</details>

<details><summary>25. What does the Iterator pattern hide from client code?</summary>
The collection's internal data structure (array, linked list, tree, graph), exposing only uniform <code>hasNext()</code> and <code>next()</code> traversal.
</details>
