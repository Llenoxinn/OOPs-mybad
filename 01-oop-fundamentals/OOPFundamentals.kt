/**
 * Module 01: OOP Paradigm & Fundamental Concepts
 * Demonstrates Encapsulation (data hiding + invariants), Inheritance,
 * Compile-time Polymorphism (overloading), and Run-time Polymorphism (overriding).
 */

// --- 1. Encapsulation & Data Hiding ---
class Thermostat(initialCelsius: Double) {
    // Hidden implementation detail — clients cannot corrupt temperature directly
    private var celsius: Double = initialCelsius.coerceIn(16.0, 30.0)

    // Public interface
    fun currentCelsius(): Double = celsius

    fun setTemperature(newCelsius: Double) {
        require(newCelsius in 16.0..30.0) {
            "Temperature $newCelsius°C is outside safe range (16.0..30.0)."
        }
        celsius = newCelsius
    }
}

// --- 2. Compile-time Polymorphism (Method Overloading) ---
class Calculator {
    fun add(a: Int, b: Int): Int = a + b
    fun add(a: Double, b: Double): Double = a + b
    fun add(a: Int, b: Int, c: Int): Int = a + b + c
}

// --- 3. Inheritance & Run-time Polymorphism (Method Overriding) ---
interface PluggableDevice {
    fun operate(): String
}

open class Appliance(val brand: String) : PluggableDevice {
    override fun operate(): String = "$brand appliance is running."
}

class ElectricFan(brand: String, private val speedLevel: Int) : Appliance(brand) {
    override fun operate(): String = "$brand fan is spinning at speed $speedLevel."
}

class Lamp(brand: String, private val lumens: Int) : Appliance(brand) {
    override fun operate(): String = "$brand lamp is glowing at $lumens lumens."
}

// Client depends ONLY on the PluggableDevice interface — no `is` checks needed!
fun powerOnAll(devices: List<PluggableDevice>) {
    for (device in devices) {
        println(device.operate()) // Run-time polymorphism (dynamic dispatch)
    }
}

fun main() {
    println("=== Encapsulation ===")
    val thermostat = Thermostat(22.0)
    thermostat.setTemperature(24.5)
    println("Thermostat set to: ${thermostat.currentCelsius()}°C")

    println("\n=== Compile-time Polymorphism (Overloading) ===")
    val calc = Calculator()
    println("add(2, 3) = ${calc.add(2, 3)}")
    println("add(2.5, 3.1) = ${calc.add(2.5, 3.1)}")
    println("add(1, 2, 3) = ${calc.add(1, 2, 3)}")

    println("\n=== Run-time Polymorphism (Overriding) ===")
    val roomDevices: List<PluggableDevice> = listOf(
        ElectricFan("Asahi", 3),
        Lamp("Philips", 800),
        Appliance("Generic")
    )
    powerOnAll(roomDevices)
}
