/**
 * Refactor Lab 02: Subclass Explosion -> Decorator Pattern
 */

// ==================== BEFORE (Subclass Explosion) ====================
// Imagine needing: Coffee, CoffeeWithMilk, CoffeeWithMocha, CoffeeWithWhip,
// CoffeeWithMilkAndMocha, CoffeeWithMilkAndWhip, CoffeeWithMochaAndWhip, ... (2^N classes!)

// ==================== AFTER (Decorator Pattern) ====================
interface Beverage {
    fun description(): String
    fun cost(): Double
}

class Espresso : Beverage {
    override fun description() = "Espresso"
    override fun cost() = 110.0
}

abstract class BeverageDecorator(protected val wrapped: Beverage) : Beverage

class OatMilk(wrapped: Beverage) : BeverageDecorator(wrapped) {
    override fun description() = "${wrapped.description()} + Oat Milk"
    override fun cost() = wrapped.cost() + 30.0
}

class MochaSyrup(wrapped: Beverage) : BeverageDecorator(wrapped) {
    override fun description() = "${wrapped.description()} + Mocha"
    override fun cost() = wrapped.cost() + 25.0
}

class ExtraShot(wrapped: Beverage) : BeverageDecorator(wrapped) {
    override fun description() = "${wrapped.description()} + Extra Shot"
    override fun cost() = wrapped.cost() + 40.0
}

fun main() {
    // Combine any add-ons in any order (even double ExtraShot!) with just 3 decorator classes
    val drink: Beverage = ExtraShot(ExtraShot(MochaSyrup(OatMilk(Espresso()))))
    println("${drink.description()} => PHP %.2f".format(drink.cost()))
}
