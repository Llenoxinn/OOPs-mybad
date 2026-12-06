# Module 08 — Before vs After: Refactoring to Design Patterns

> **Goal:** Train your "pattern radar" so you can look at messy, tightly-coupled Kotlin code on an exam and immediately know **which Design Pattern fixes it** and **why**.

## Table of Contents
1. [How to Spot Which Pattern to Use](#1-how-to-spot-which-pattern-to-use)
2. [Guided Walkthrough of the 4 Refactor Labs](#2-guided-walkthrough-of-the-4-refactor-labs)

---

## 1. How to Spot Which Pattern to Use

| What You See in the Messy Code (Symptom) | Violated SOLID | Refactor To |
|---|---|---|
| `when (type) { "EMAIL" -> EmailNotifier() ... }` inside a workflow class | OCP, DIP | **Factory Method** |
| Parallel `when (theme)` blocks creating matching families (`Enemy` + `Weapon`) | OCP, DIP | **Abstract Factory** |
| $2^N$ subclasses for combinable features (`CoffeeWithMilkAndMocha`) | OCP | **Decorator** |
| Existing/legacy class whose method names don't match what the client expects | SRP, OCP | **Adapter** |
| Single `when (algorithm)` inside a calculator / sorter / discount class | SRP, OCP | **Strategy** |
| Same `when (status)` duplicated across 3+ methods (`pay`, `ship`, `cancel`) | SRP, OCP | **State** |
| Hardcoded calls to `mobileApp.push()`, `discord.post()` inside a publisher | DIP, OCP | **Observer** |
| Copy-pasted 4-step workflow across 3 classes where only 2 steps differ | DRY / OCP | **Template Method** |
| Need to queue actions, log them, or support **Undo / Redo** | SRP | **Command** |
| Client reaching into internal `Array`/`Node` pointers to loop over a collection | Encapsulation, SRP | **Iterator** |

---

## 2. Guided Walkthrough of the 4 Refactor Labs

| Lab File | Before (The Smell) | After (The Clean Design) |
|---|---|---|
| [`Refactor01_FactoryMethod.kt`](Refactor01_FactoryMethod.kt) | `BadNotificationService` uses `when (channel)` to instantiate senders | `NotificationDispatcher` defines `abstract fun createNotifier()`; subclasses pick `EmailNotifier` or `SmsNotifier` |
| [`Refactor02_Decorator.kt`](Refactor02_Decorator.kt) | Subclass explosion for every coffee + add-on combination | `OatMilk`, `MochaSyrup`, and `ExtraShot` wrap `Beverage` dynamically in any order |
| [`Refactor03_State.kt`](Refactor03_State.kt) | `OnlineOrder` duplicates `when (status)` inside `pay()`, `ship()`, `cancel()` | `PendingState`, `PaidState`, `ShippedState`, `CancelledState` each own their rules and transitions |
| [`Refactor04_Observer.kt`](Refactor04_Observer.kt) | `YouTubeChannel` hardcodes `mobileApp` and `emailBot` fields | `YouTubeChannel` holds `List<ChannelSubscriber>` and notifies any subscriber dynamically |
