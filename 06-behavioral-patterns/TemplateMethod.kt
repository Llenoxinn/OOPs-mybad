/**
 * Behavioral Pattern 5: Template Method Pattern
 * Course Example: Brute Force Recipe
 * Superclass locks the invariant search skeleton in solve(); subclasses implement variable steps.
 */

// --- Abstract Class with Template Method ---
abstract class BruteForceSolver<T> {
    // Template Method (final by default in Kotlin — subclasses CANNOT alter the algorithm skeleton!)
    fun solve(): T? {
        var candidate: T? = firstCandidate()
        while (candidate != null) {
            if (isValidSolution(candidate)) {
                return candidate
            }
            candidate = nextCandidate(candidate)
        }
        return null
    }

    // Primitive operations (variable steps filled in by subclasses)
    protected abstract fun firstCandidate(): T?
    protected abstract fun nextCandidate(current: T): T?
    protected abstract fun isValidSolution(candidate: T): Boolean
}

// --- Concrete Subclass 1: Find first integer x in [1..100] where x^2 == target ---
class IntegerSquareRootSolver(private val target: Int) : BruteForceSolver<Int>() {
    override fun firstCandidate(): Int = 1
    override fun nextCandidate(current: Int): Int? = if (current < target) current + 1 else null
    override fun isValidSolution(candidate: Int): Boolean = candidate * candidate == target
}

// --- Concrete Subclass 2: Crack a 3-digit PIN (000..999) ---
class PinCrackerSolver(private val secretPin: Int) : BruteForceSolver<Int>() {
    override fun firstCandidate(): Int = 0
    override fun nextCandidate(current: Int): Int? = if (current < 999) current + 1 else null
    override fun isValidSolution(candidate: Int): Boolean = candidate == secretPin
}

fun main() {
    val sqrtResult = IntegerSquareRootSolver(144).solve()
    println("Integer square root of 144: $sqrtResult")

    val pinResult = PinCrackerSolver(427).solve()
    println("Cracked 3-digit PIN: ${pinResult?.toString()?.padStart(3, '0')}")
}
