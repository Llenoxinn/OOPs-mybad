# Module 10 — Multi-Pattern Capstone Mini-Projects

Real OOP architectures (and big exam design questions) rarely use just one pattern in isolation. These two self-contained Kotlin systems show how **SOLID principles, custom exceptions, and multiple GoF patterns** work together cleanly.

## Capstones
1. **[`Capstone01_LibrarySystem.kt`](Capstone01_LibrarySystem.kt)**
   - **Concepts combined**: SRP, OCP, DIP, Custom Exceptions (`ItemAlreadyBorrowedException`), **Strategy** (swappable `PenaltyPolicy`), and **Observer** (`LibraryObserver` notified on overdue items).
2. **[`Capstone02_RPGDungeon.kt`](Capstone02_RPGDungeon.kt)**
   - **Concepts combined**: **Abstract Factory** (`ZoneFactory` for Overworld vs Dungeon), **Decorator** (`FireEnchant`, `CritEnchant` stacked on `Weapon`), **State** (`HeroState`: `HealthyState` ↔ `PoisonedState`), and **Command** (`AttackCommand` / `HealCommand` with Undo).
