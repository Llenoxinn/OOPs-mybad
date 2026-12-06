/**
 * Module 02: Class Relationships in Kotlin
 * Demonstrates all 5 core relationships:
 * 1. Realization (implements interface)
 * 2. Specialization (extends superclass)
 * 3. Weak Dependency (uses-a via method parameter)
 * 4. Aggregation (has-a, independent lifetime)
 * 5. Composition (owns-a, dependent lifetime)
 */

// --- Interface for Realization ---
interface Flyable {
    fun fly(): String
}

// --- Part in Composition (created & owned exclusively by Bird) ---
class Wing(val spanCm: Int)

// --- Used in Weak Dependency (passed temporarily to a method) ---
class Food(val name: String)

// --- Abstract Superclass ---
abstract class Bird(val name: String) {
    // COMPOSITION: Bird creates and owns its own Wings.
    // If this Bird is garbage-collected, its Wings go with it.
    private val leftWing = Wing(30)
    private val rightWing = Wing(30)

    fun wingSpanTotal(): Int = leftWing.spanCm + rightWing.spanCm

    // WEAK DEPENDENCY: Bird temporarily uses Food as a parameter, doesn't store it.
    fun eat(food: Food): String = "$name eats ${food.name}."
}

// --- SPECIALIZATION (extends Bird) + REALIZATION (implements Flyable) ---
class Duck(name: String) : Bird(name), Flyable {
    override fun fly(): String = "$name flies with a ${wingSpanTotal()}cm total wingspan!"
}

// --- AGGREGATION (has-a, independent lifetime) ---
class Pond(val location: String) {
    // Ducks are created OUTSIDE Pond and can leave or belong to another Pond.
    private val ducks: MutableList<Duck> = mutableListOf()

    fun addDuck(duck: Duck) {
        ducks.add(duck)
    }

    fun listResidents(): String =
        "$location pond has: ${ducks.joinToString { it.name }}"
}

fun main() {
    val donald = Duck("Donald")
    val daisy = Duck("Daisy")

    // Weak dependency in action
    println(donald.eat(Food("bread crumbs")))

    // Realization + Specialization + Composition in action
    println(donald.fly())

    // Aggregation in action (ducks exist independently of the pond)
    val parkPond = Pond("UP Lagoon")
    parkPond.addDuck(donald)
    parkPond.addDuck(daisy)
    println(parkPond.listResidents())
}
