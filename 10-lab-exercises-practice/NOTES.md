# Module 10 — Multi-Pattern Capstone Mini-Projects

> **Goal:** See how **SOLID principles, custom exceptions, and multiple GoF Design Patterns** fit together inside realistic Kotlin systems — just like full CMSC 23 lab exercises and long-form exam design questions.

---

## Capstone 01 — Library Borrowing System
**File:** [`Capstone01_LibrarySystem.kt`](Capstone01_LibrarySystem.kt)

| Concept Used | Where It Appears in the Code | Why It Was Chosen |
|---|---|---|
| **DIP & OCP** | `Borrowable` interface (`LibraryBook`, `LibraryTablet`) | `LibraryDesk` never checks `is LibraryBook` |
| **Custom Exception (SRP)** | `ItemUnavailableException` thrown by `checkout()` | `LibraryDesk` reports errors; `main()` decides how to display them |
| **Strategy Pattern** | `PenaltyPolicy` (`StandardPenaltyPolicy` vs `GracePeriodPenaltyPolicy`) | Swap overdue fee calculation rules at runtime without touching `LibraryDesk` |
| **Observer Pattern** | `OverdueObserver` (`EmailAlertObserver`, `LibrarianLogObserver`) | Automatically notify multiple listeners whenever an item is overdue |

---

## Capstone 02 — Mini RPG Dungeon Engine
**File:** [`Capstone02_RPGDungeon.kt`](Capstone02_RPGDungeon.kt)

| Concept Used | Where It Appears in the Code | Why It Was Chosen |
|---|---|---|
| **Abstract Factory** | `ZoneFactory` (`DungeonZoneFactory`) | Spawns a matching `Monster` + `RpgWeapon` family for the dungeon zone |
| **Decorator Pattern** | `FireEnchant(ShadowBlade())` | Stacks weapon damage buffs dynamically without subclass explosion |
| **State Pattern** | `HeroState` (`PoisonedState` → `HealthyState`) | Automatically applies poison damage each turn and transitions back to `HealthyState` when turns expire |
| **Command Pattern** | `AttackCommand` with `execute()` and `undo()` | Encapsulates combat turns so actions can be recorded in a history stack and cleanly rewound |
