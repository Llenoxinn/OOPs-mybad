import kotlin.math.abs

/**
 * Behavioral Pattern 1: Strategy Pattern
 * Course Example: Fraction Calculations
 * Encapsulates interchangeable arithmetic algorithms behind FractionStrategy.
 */

data class Fraction(val num: Int, val den: Int) {
    init {
        require(den != 0) { "Denominator cannot be zero." }
    }

    fun simplified(): Fraction {
        val g = gcd(abs(num), abs(den))
        val sign = if (den < 0) -1 else 1
        return Fraction(sign * num / g, abs(den) / g)
    }

    override fun toString(): String = "$num/$den"

    companion object {
        private tailrec fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)
    }
}

// --- Strategy Interface ---
interface FractionStrategy {
    val symbol: String
    fun calculate(a: Fraction, b: Fraction): Fraction
}

// --- Concrete Strategies ---
class AddStrategy : FractionStrategy {
    override val symbol = "+"
    override fun calculate(a: Fraction, b: Fraction) =
        Fraction(a.num * b.den + b.num * a.den, a.den * b.den).simplified()
}

class SubtractStrategy : FractionStrategy {
    override val symbol = "-"
    override fun calculate(a: Fraction, b: Fraction) =
        Fraction(a.num * b.den - b.num * a.den, a.den * b.den).simplified()
}

class MultiplyStrategy : FractionStrategy {
    override val symbol = "*"
    override fun calculate(a: Fraction, b: Fraction) =
        Fraction(a.num * b.num, a.den * b.den).simplified()
}

class DivideStrategy : FractionStrategy {
    override val symbol = "/"
    override fun calculate(a: Fraction, b: Fraction) =
        Fraction(a.num * b.den, a.den * b.num).simplified()
}

// --- Context ---
class FractionCalculator(var strategy: FractionStrategy) {
    fun compute(a: Fraction, b: Fraction): Fraction = strategy.calculate(a, b)
}

fun main() {
    val f1 = Fraction(1, 2)
    val f2 = Fraction(2, 3)

    val strategies = listOf(AddStrategy(), SubtractStrategy(), MultiplyStrategy(), DivideStrategy())
    val calc = FractionCalculator(strategies.first())

    for (s in strategies) {
        calc.strategy = s // Swap algorithm dynamically at runtime!
        println("$f1 ${s.symbol} $f2 = ${calc.compute(f1, f2)}")
    }
}
