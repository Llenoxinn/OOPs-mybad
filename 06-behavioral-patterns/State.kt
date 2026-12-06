/**
 * Behavioral Pattern 2: State Pattern
 * Course Example: States of Matter (Solid <-> Liquid <-> Gas)
 * Behavior changes automatically as the Matter object transitions between states.
 */

// --- State Interface ---
interface MatterState {
    val phaseName: String
    fun heat(matter: Matter)
    fun cool(matter: Matter)
}

// --- Concrete States (aware of transitions to neighboring states) ---
class SolidState : MatterState {
    override val phaseName = "Solid"
    override fun heat(matter: Matter) {
        println("Melting! Solid -> Liquid")
        matter.state = LiquidState()
    }
    override fun cool(matter: Matter) {
        println("Already Solid (just getting colder).")
    }
}

class LiquidState : MatterState {
    override val phaseName = "Liquid"
    override fun heat(matter: Matter) {
        println("Evaporating! Liquid -> Gas")
        matter.state = GasState()
    }
    override fun cool(matter: Matter) {
        println("Freezing! Liquid -> Solid")
        matter.state = SolidState()
    }
}

class GasState : MatterState {
    override val phaseName = "Gas"
    override fun heat(matter: Matter) {
        println("Already Gas (getting hotter).")
    }
    override fun cool(matter: Matter) {
        println("Condensing! Gas -> Liquid")
        matter.state = LiquidState()
    }
}

// --- Context ---
class Matter(val substance: String, var state: MatterState = SolidState()) {
    fun heat() = state.heat(this)
    fun cool() = state.cool(this)
    fun status(): String = "$substance is currently ${state.phaseName}."
}

fun main() {
    val water = Matter("Water")
    println(water.status())
    water.heat() // Solid -> Liquid
    water.heat() // Liquid -> Gas
    water.heat() // stays Gas
    println(water.status())
    water.cool() // Gas -> Liquid
    water.cool() // Liquid -> Solid
    println(water.status())
}
