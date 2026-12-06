/**
 * Module 09: Runnable Kotlin Solutions for UML Drills 1–4
 */

// ==================== DRILL 1: Smart Home Remote (Command) ====================
interface SmartCommand {
    fun execute(): String
}

class SmartLight {
    private var isOn: Boolean = false
    fun turnOn(): String {
        isOn = true
        return "SmartLight is ON (isOn=$isOn)"
    }
    fun turnOff(): String {
        isOn = false
        return "SmartLight is OFF (isOn=$isOn)"
    }
}

class LightOnCommand(private val light: SmartLight) : SmartCommand {
    override fun execute(): String = light.turnOn()
}

class RemoteButton(private val command: SmartCommand) {
    fun press(): String = command.execute()
}

// ==================== DRILL 2: Payment Adapter ====================
interface PesoPayment {
    fun payPesos(pesos: Double): String
}

class UsdGateway {
    fun chargeUsd(dollars: Double): String = "Charged USD %.2f via UsdGateway".format(dollars)
}

class UsdToPesoAdapter(
    private val gateway: UsdGateway,
    private val exchangeRate: Double = 56.0
) : PesoPayment {
    override fun payPesos(pesos: Double): String = gateway.chargeUsd(pesos / exchangeRate)
}

class CheckoutClient {
    // Weak Dependency on PesoPayment (method parameter, not stored as field)
    fun payOrder(processor: PesoPayment, amount: Double): String = processor.payPesos(amount)
}

// ==================== DRILL 3: Composition vs Aggregation ====================
class College(val title: String)
class Student(val id: String)

class University(val name: String) {
    // Composition: University creates & exclusively owns its Colleges
    private val colleges: List<College> = listOf(College("College of Science"), College("College of Engineering"))
    // Aggregation: Students are created outside and enrolled
    private val students: MutableList<Student> = mutableListOf()

    fun enroll(s: Student) = students.add(s)
    fun summary(): String = "$name | Colleges: ${colleges.map { it.title }} | Students: ${students.map { it.id }}"
}

// ==================== DRILL 4: Export Pipeline (Template Method) ====================
abstract class DataExporter {
    // Template method (final by default)
    fun export(rows: List<String>): String = buildString {
        appendLine(formatHeader())
        rows.forEach { appendLine(formatRow(it)) }
    }.trimEnd()

    protected abstract fun formatHeader(): String
    protected abstract fun formatRow(row: String): String
}

class CsvExporter : DataExporter() {
    override fun formatHeader() = "ENTRY"
    override fun formatRow(row: String) = "\"$row\""
}

class HtmlExporter : DataExporter() {
    override fun formatHeader() = "<ul>"
    override fun formatRow(row: String) = "  <li>$row</li>"
}

fun main() {
    println("--- Drill 1 ---")
    val button = RemoteButton(LightOnCommand(SmartLight()))
    println(button.press())

    println("\n--- Drill 2 ---")
    val client = CheckoutClient()
    println(client.payOrder(UsdToPesoAdapter(UsdGateway()), 560.0))

    println("\n--- Drill 3 ---")
    val up = University("UP Diliman")
    up.enroll(Student("2026-00001"))
    println(up.summary())

    println("\n--- Drill 4 ---")
    val rows = listOf("SOLID", "UML")
    println(CsvExporter().export(rows))
    println(HtmlExporter().export(rows))
}
