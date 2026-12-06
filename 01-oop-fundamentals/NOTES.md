# Module 01 — OOP Paradigm & Fundamental Concepts

> Covers: **Object-Oriented Programming Paradigm** and **Fundamental Concepts of OOP**.

---

## 1. The Object-Oriented Programming Paradigm

In OOP, a program is modeled as a collection of collaborating **objects** that send messages (call methods) to each other, rather than a flat sequence of procedures mutating global data.

### Three Kinds of Abstraction in an Object
1. **Data Abstraction** — Representing relevant properties/state of an entity (e.g., a `Car` has `fuelLevel`, `speed`), while ignoring irrelevant details.
2. **Behavior Abstraction** — Representing what the entity can *do* via methods (e.g., `accelerate()`, `brake()`), hiding the step-by-step mechanics.
3. **Organizational Abstraction** — Grouping related data and behavior together into cohesive units (objects/classes) that mirror the problem domain.

### Class vs Object
- **Class**: The blueprint/template defining attributes (state) and methods (behavior).
- **Object**: A concrete runtime instance created from a class, with its own state.

### Data Hiding, Interface, and Implementation
- **Interface** (*what* an object does): The public methods exposed to clients.
- **Implementation** (*how* it does it): Private fields and internal logic hidden from clients.
- **Data Hiding**: Marking internal state `private` so clients cannot put the object into an invalid state, and so you can refactor the internal implementation without breaking any client code.

---

## 2. The Fundamental Concepts (Pillars) of OOP

### A. Encapsulation
Bundling data (attributes) and the methods that operate on that data inside a single class, while restricting direct external access to the internal state.
- **Why it matters**: Protects class invariants (e.g., a `Thermostat` never allows temperature below absolute zero; a `BankAccount` never allows negative deposits).
- **Anti-pattern**: Making all fields `public var` or blindly adding public getters/setters for every private field ("anemic" or leaky encapsulation).

### B. Inheritance
Creating a new class (**subclass / specialization**) from an existing class (**superclass / generalization**).
- Subclass inherits accessible attributes and methods (`public`, `protected`) from the superclass.
- Subclass can **extend** with new behavior or **override** inherited behavior.
- Models an **"is-a"** relationship (e.g., `ElectricCar` *is a* `Vehicle`).

### C. Polymorphism ("Many Forms")
The ability for different objects to respond to the same message/call in their own specific way.

| Type | Also Called | Mechanism | Resolved When? |
|---|---|---|---|
| **Compile-time Polymorphism** | Static / Ad-hoc | **Method Overloading** (same method name, different parameter types or count) | Compile time |
| **Run-time Polymorphism** | Dynamic / Subtype | **Method Overriding** via inheritance or interfaces (calling a method on a supertype/interface reference dispatches to the actual runtime object's implementation) | Run time |

> **Exam Tip:** Run-time polymorphism is what eliminates ugly `if (x is Book) ... else if (x is PC) ...` chains! Instead of asking an object its type, you simply call `item.dueDate()` and let dynamic dispatch run the right implementation.
