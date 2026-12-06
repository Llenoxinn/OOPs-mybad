/**
 * Module 00: Exceptions in Kotlin Demo
 * Demonstrates custom exceptions, throwing vs catching (SRP), and try/catch/finally.
 */

class InsufficientFundsException(message: String) : Exception(message)
class InvalidAmountException(message: String) : Exception(message)

class Wallet(private var balance: Double) {
    fun currentBalance(): Double = balance

    // SRP: Wallet reports errors by throwing; the caller decides how to handle/display them.
    fun withdraw(amount: Double) {
        if (amount <= 0) {
            throw InvalidAmountException("Withdrawal amount must be positive (got $amount).")
        }
        if (amount > balance) {
            throw InsufficientFundsException("Cannot withdraw $amount; only $balance available.")
        }
        balance -= amount
    }
}

fun main() {
    val wallet = Wallet(500.0)
    val attempts = listOf(200.0, -50.0, 400.0)

    for (amount in attempts) {
        try {
            println("Attempting to withdraw $amount...")
            wallet.withdraw(amount)
            println("Success! Remaining balance: ${wallet.currentBalance()}")
        } catch (e: InvalidAmountException) {
            println("Input error: ${e.message}")
        } catch (e: InsufficientFundsException) {
            println("Balance error: ${e.message}")
        } finally {
            println("--- Transaction attempt finished ---")
        }
    }

    // try-catch as an expression
    val parsedNumber: Int = try {
        "not_a_number".toInt()
    } catch (e: NumberFormatException) {
        -1
    }
    println("Fallback parsed number: $parsedNumber")
}
