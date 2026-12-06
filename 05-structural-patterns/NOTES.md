# Module 05 — Structural Design Patterns

> Covers: **Decorator** (Core), **Adapter** (Core), *Composite (Optional)*, *Facade (Optional)*.

Structural patterns explain how to assemble objects and classes into larger structures while keeping them flexible and loosely coupled.

---

## 1. Decorator Pattern (Core)

- **Intent**: Attach additional responsibilities/behaviors to an object **dynamically** by wrapping it in decorator objects that share the **same interface**.
- **Problem**: Using inheritance to combine optional features causes a **combinatorial class explosion** (`BorderedSentence`, `UppercaseSentence`, `BorderedUppercaseSentence`, `FancyBorderedUppercaseSentence`, ...).
- **Course Example**: *Decorating Sentences* — `Sentence` interface realized by `PlainSentence` and abstract `SentenceDecorator(protected val wrapped: Sentence)`. Concrete decorators (`BorderedDecorator`, `UppercaseDecorator`, `PrefixDecorator`) add behavior before/after delegating to `wrapped`.
- **Key UML Signature**: The Decorator **BOTH realizes (`..|>`) AND wraps (`o--` / `*--`)** the Component interface!

```mermaid
classDiagram
    class Sentence {
        <<interface>>
        +render() String
    }
    class PlainSentence {
        -text: String
        +render() String
    }
    class SentenceDecorator {
        <<abstract>>
        #wrapped: Sentence
        +render() String
    }
    class BorderedDecorator
    class UppercaseDecorator

    PlainSentence ..|> Sentence
    SentenceDecorator ..|> Sentence
    SentenceDecorator o-- Sentence : wraps
    BorderedDecorator --|> SentenceDecorator
    UppercaseDecorator --|> SentenceDecorator
```

---

## 2. Adapter Pattern (Core)

- **Intent**: Convert the interface of an existing class (**Adaptee**) into another interface (**Target**) that clients expect, letting incompatible classes work together without modifying them.
- **Problem**: A `Printer` expects `Printable` objects (`printableContent(): String`), but you have a `Shipment` class with `trackingId`, `destination`, `cost()` — and you cannot/should not pollute `Shipment` with printing logic (SRP + OCP).
- **Course Example**: *Printable Shipments* — `PrintableShipmentAdapter(private val shipment: Shipment) : Printable` translates `printableContent()` into calls on `shipment`.

> **Exam Classic — Decorator vs Adapter:**
> - **Decorator**: Keeps the **SAME interface** (`Sentence` → `Sentence`), adds/enhances behavior, and can be **stacked/chained**.
> - **Adapter**: Changes/translates an **INCOMPATIBLE interface** (`Shipment` → `Printable`) so an existing class fits a target interface.

---

## 3. Composite Pattern (Optional Read)
- **Intent**: Compose objects into **tree structures** so clients can treat individual objects (**Leaf**) and groups of objects (**Composite**) uniformly through a single interface.
- **Course Example**: *File System* — `FileNode` (Leaf) and `FolderNode` (Composite containing `List<FileSystemComponent>`) both implement `sizeKb()` and `display()`.

## 4. Facade Pattern (Optional Read)
- **Intent**: Provide a **simplified, unified interface** to a complex subsystem of many classes.
- **Why it's useful**: Reduces coupling between client code and subsystem internals (e.g., `HomeTheaterFacade.watchMovie()` coordinates `Projector`, `SoundSystem`, and `Lights` in one call).
