# Module 05 — Structural Design Patterns

> **Coverage:** **Decorator** (Core) · **Adapter** (Core) · *Composite (Optional)* · *Facade (Optional)*
> **Companion Code:** [`Decorator.kt`](Decorator.kt) · [`Adapter.kt`](Adapter.kt) · [`CompositeAndFacade.kt`](CompositeAndFacade.kt)

## Table of Contents
1. [Decorator Pattern (Core)](#1-decorator-pattern-core)
2. [Adapter Pattern (Core)](#2-adapter-pattern-core)
3. [Decorator vs Adapter (Exam Favorite!)](#3-decorator-vs-adapter)
4. [Composite & Facade (Optional Reads)](#4-composite--facade-optional-reads)
5. [Quick Self-Check](#5-quick-self-check)

---

## 1. Decorator Pattern (Core)

> **Plain English:** *"Wrap an object in layers — like wearing a t-shirt, then a hoodie, then a raincoat. You're still a `Person`, just with extra stacked abilities!"*

### The Pain Without It: Combinatorial Subclass Explosion
In the CMSC 23 *Decorating Sentences* example, imagine you have a `PlainSentence` and 3 optional formatting features: **Uppercase**, **Bordered**, and **Tagged**.
If you try to model combinations using **inheritance**, you end up writing:
- `UppercaseSentence`, `BorderedSentence`, `TaggedSentence`
- `UppercaseBorderedSentence`, `UppercaseTaggedSentence`, `BorderedTaggedSentence`
- `UppercaseBorderedTaggedSentence` ... ($2^N$ subclasses for $N$ features, and you can't even apply a border *twice*!)

### How It Works (Step-by-Step)
1. Define a **Component interface** (`Sentence { fun render(): String }`).
2. Create a **Concrete Component** (`PlainSentence`) — the core object at the center.
3. Create an abstract **Base Decorator** (`SentenceDecorator(protected val wrapped: Sentence) : Sentence`) that **BOTH realizes AND wraps** `Sentence`.
4. Create **Concrete Decorators** (`UppercaseDecorator`, `BorderedDecorator`, `TagDecorator`) that call `wrapped.render()` and add behavior before/after it.
5. At runtime, stack them in **any order**:
```kotlin
val fancy: Sentence = BorderedDecorator(
    TagDecorator(
        UppercaseDecorator(PlainSentence("Hello OOP")),
        tag = "CMSC 23"
    )
)
```

> [!IMPORTANT]
> **Critical Bug to Avoid:** Always wrap the **interface** (`wrapped: Sentence`), NEVER the concrete class (`wrapped: PlainSentence`). Wrapping the concrete class makes stacking impossible!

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

> **Plain English:** *"A travel power-plug adapter — your US charger doesn't fit a European wall outlet, so you put a translator in between without modifying the wall or the charger."*

### The Pain Without It
In the CMSC 23 *Printable Shipments* example:
- Your `ReceiptPrinter` client only accepts objects implementing `interface Printable { fun printableContent(): String }`.
- You already have a `Shipment` class with `trackingNumber`, `recipient`, `destination`, `shippingCost()`.
- **Why not just make `Shipment` implement `Printable` directly?**
  1. You might **not own** `Shipment` (it could be a third-party/legacy library class).
  2. Even if you own it, stuffing receipt-formatting logic into `Shipment` violates **SRP** (printing isn't a shipment's job) and **OCP**.

### How It Works (Step-by-Step)
1. Keep the **Target interface** (`Printable`) and **Adaptee** (`Shipment`) untouched.
2. Create an **Adapter class** (`PrintableShipmentAdapter`) that:
   - **Realizes** the Target interface (`: Printable`)
   - **Wraps** an instance of the Adaptee (`private val shipment: Shipment`)
3. Inside `printableContent()`, translate the call into `shipment`'s existing properties/methods!

```mermaid
classDiagram
    class ReceiptPrinter {
        +print(item: Printable)
    }
    class Printable {
        <<interface>>
        +printableContent() String
    }
    class Shipment {
        +trackingNumber: String
        +shippingCost() Double
    }
    class PrintableShipmentAdapter {
        -shipment: Shipment
        +printableContent() String
    }

    ReceiptPrinter ..> Printable
    PrintableShipmentAdapter ..|> Printable
    PrintableShipmentAdapter o-- Shipment : adapts
```

---

## 3. Decorator vs Adapter

| Dimension | Decorator | Adapter |
|---|---|---|
| **Interface change?** | **SAME interface** (`Sentence` → `Sentence`) | **DIFFERENT interface** (`Shipment` → `Printable`) |
| **Goal** | Add/stack extra responsibilities dynamically | Make two incompatible interfaces work together |
| **Can you chain/stack multiple?** | **Yes** (`Bordered(Uppercase(Plain))`) | Usually **No** (just 1 translator layer) |
| **CMSC 23 Example** | Decorating Sentences | Printable Shipments |

---

## 4. Composite & Facade (Optional Reads)

### Composite Pattern (*Tree Hierarchies*)
- **Mental Model:** A folder on your computer can contain files *or* other folders — yet you can ask **either** a single file or an entire folder *"What is your size?"*
- **Structure:** Both `FileLeaf` (Leaf) and `FolderComposite` (Composite holding `List<FileSystemNode>`) implement the same `FileSystemNode` interface (`sizeKb()`, `display()`).
- **Difference from Decorator:** Decorator wraps **1** object to add behavior; Composite holds **0..* children** to represent a recursive tree.

### Facade Pattern (*Simple Front Door*)
- **Mental Model:** Pressing one **"Movie Night"** button on a smart remote instead of manually dimming 4 lights, turning on the projector, switching HDMI input, and setting 5.1 surround sound.
- **Structure:** A single `HomeTheaterFacade` class exposes `startMovieNight()` and coordinates `Projector`, `SoundSystem`, and `RoomLights` behind the scenes.

---

## 5. Quick Self-Check

<details><summary>Q1: How can you tell from a UML diagram whether a wrapper class is a <strong>Decorator</strong> or an <strong>Adapter</strong>?</summary>
In a <strong>Decorator</strong>, the wrapper implements and wraps the <strong>exact same interface</strong> (<code>Decorator ..|&gt; Component</code> and <code>Decorator o-- Component</code>). In an <strong>Adapter</strong>, the wrapper implements the <strong>Target</strong> interface but wraps a <strong>different Adaptee</strong> class.
</details>

<details><summary>Q2: Why is modifying a legacy class directly to implement a new interface worse than writing an Adapter?</summary>
You might not have access to the legacy class's source code, and even if you do, modifying it violates <strong>OCP</strong> and mixes unrelated responsibilities (violating <strong>SRP</strong>).
</details>
