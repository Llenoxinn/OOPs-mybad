# UML Class Diagram Drills (5 Exercises)

For each diagram below:
1. Identify **every class relationship** (Realization, Specialization, Weak Dependency, Aggregation, Composition).
2. Identify the **Design Pattern** (if any).
3. Write the exact **Kotlin code** before checking [`UMLDrillsSolutions.kt`](UMLDrillsSolutions.kt).

---

## Drill 1 — Smart Home Remote (Command Pattern)
```mermaid
classDiagram
    class SmartCommand {
        <<interface>>
        +execute() String
    }
    class SmartLight {
        -isOn: Boolean
        +turnOn() String
        +turnOff() String
    }
    class LightOnCommand {
        -light: SmartLight
        +execute() String
    }
    class RemoteButton {
        -command: SmartCommand
        +press() String
    }

    LightOnCommand ..|> SmartCommand
    LightOnCommand o-- SmartLight
    RemoteButton o-- SmartCommand
```

---

## Drill 2 — Payment Adapter (Adapter Pattern)
```mermaid
classDiagram
    class CheckoutClient {
        +payOrder(processor: PesoPayment, amount: Double) String
    }
    class PesoPayment {
        <<interface>>
        +payPesos(pesos: Double) String
    }
    class UsdGateway {
        +chargeUsd(dollars: Double) String
    }
    class UsdToPesoAdapter {
        -gateway: UsdGateway
        -exchangeRate: Double
        +payPesos(pesos: Double) String
    }

    CheckoutClient ..> PesoPayment
    UsdToPesoAdapter ..|> PesoPayment
    UsdToPesoAdapter o-- UsdGateway
```

---

## Drill 3 — University Composition vs Aggregation
```mermaid
classDiagram
    class University {
        +name: String
        -colleges: List~College~
        -students: MutableList~Student~
        +enroll(s: Student)
    }
    class College {
        +title: String
    }
    class Student {
        +id: String
    }

    University *-- College : owns
    University o-- Student : has
```

---

## Drill 4 — Export Pipeline (Template Method)
```mermaid
classDiagram
    class DataExporter {
        <<abstract>>
        +export(rows: List~String~) String
        #formatHeader()* String
        #formatRow(row: String)* String
    }
    class CsvExporter {
        #formatHeader() String
        #formatRow(row: String) String
    }
    class HtmlExporter {
        #formatHeader() String
        #formatRow(row: String) String
    }

    CsvExporter --|> DataExporter
    HtmlExporter --|> DataExporter
```

---

## Drill 5 — Reverse Drill (Kotlin → PlantUML)
Draw the PlantUML class diagram for the following Kotlin code:
```kotlin
interface Sensor { fun read(): Double }
class TempSensor : Sensor { override fun read() = 36.5 }
class Monitor(private val sensor: Sensor) {
    fun report(formatter: Formatter): String = formatter.format(sensor.read())
}
class Formatter { fun format(v: Double) = "Value: $v" }
```

<details>
<summary>Reveal Drill 5 PlantUML Solution</summary>

```plantuml
interface Sensor {
  +read(): Double
}
class TempSensor {
  +read(): Double
}
class Monitor {
  -sensor: Sensor
  +report(formatter: Formatter): String
}
class Formatter {
  +format(v: Double): String
}

TempSensor ..|> Sensor
Monitor o-- Sensor
Monitor ..> Formatter
```
Relationships:
- `TempSensor ..|> Sensor` (Realization)
- `Monitor o-- Sensor` (Aggregation — stored as field, injected from outside)
- `Monitor ..> Formatter` (Weak Dependency — method parameter only)

</details>
