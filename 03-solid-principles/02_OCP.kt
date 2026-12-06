/**
 * SOLID — 02: Open/Closed Principle (OCP)
 * Bad: Bank must be modified every time a new Account type is added.
 * Good: Bank is closed for modification; new Account types extend the Account interface.
 */

// ==================== GOOD (Open for Extension, Closed for Modification) ====================
interface Account {
    val owner: String
    val balance: Double
    fun applyMonthlyChange()
}

class CreditAccount(override val owner: String, override var balance: Double) : Account {
    override fun applyMonthlyChange() {
        balance *= 1.03 // 3% monthly interest
    }
}

class DebitAccount(
    override val owner: String,
    override var balance: Double,
    var active: Boolean = true
) : Account {
    override fun applyMonthlyChange() {
        balance *= 1.005 // 0.5% monthly interest
        if (balance < 500.0) active = false
    }
}

class PayrollAccount(override val owner: String, override var balance: Double) : Account {
    override fun applyMonthlyChange() {
        // Intentionally inert: payroll accounts have no monthly interest/deactivation.
    }
}

// Bank NEVER needs to be edited when we add SavingsAccount, TimeDepositAccount, etc.!
class Bank(private val accounts: List<Account>) {
    fun runMonthlyUpdate() {
        for (account in accounts) {
            account.applyMonthlyChange()
        }
    }
}

fun main() {
    val accounts = listOf(
        CreditAccount("Alice", 1000.0),
        DebitAccount("Bob", 400.0),
        PayrollAccount("Charlie", 15000.0)
    )
    val bank = Bank(accounts)
    bank.runMonthlyUpdate()

    for (acc in accounts) {
        val extra = if (acc is DebitAccount) " (active=${acc.active})" else ""
        println("${acc.owner}: %.2f%s".format(acc.balance, extra))
    }
}
