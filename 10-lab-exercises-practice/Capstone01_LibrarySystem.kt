import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * Capstone 01: Library Borrowing System
 * Combines: SOLID (SRP, OCP, DIP) + Custom Exceptions + Strategy (Penalty) + Observer (Alerts)
 */

// --- Custom Exception (SRP: domain methods throw, callers handle) ---
class ItemUnavailableException(message: String) : Exception(message)

// --- Strategy: Swappable Penalty Policies ---
interface PenaltyPolicy {
    fun computeFee(daysLate: Long): Double
}

class StandardPenaltyPolicy(private val ratePerDay: Double = 3.5) : PenaltyPolicy {
    override fun computeFee(daysLate: Long): Double = daysLate.coerceAtLeast(0) * ratePerDay
}

class GracePeriodPenaltyPolicy(private val graceDays: Long = 2, private val ratePerDay: Double = 5.0) : PenaltyPolicy {
    override fun computeFee(daysLate: Long): Double = (daysLate - graceDays).coerceAtLeast(0) * ratePerDay
}

// --- Observer: Overdue Notification Subscribers ---
interface OverdueObserver {
    fun onOverdue(borrower: String, itemName: String, fee: Double)
}

class EmailAlertObserver : OverdueObserver {
    override fun onOverdue(borrower: String, itemName: String, fee: Double) {
        println("  [Email -> $borrower] Overdue: '$itemName' | Penalty: PHP %.2f".format(fee))
    }
}

class LibrarianLogObserver : OverdueObserver {
    override fun onOverdue(borrower: String, itemName: String, fee: Double) {
        println("  [Librarian Log] Recorded PHP %.2f overdue fee for $borrower ($itemName)".format(fee))
    }
}

// --- Domain Abstraction (DIP & OCP) ---
interface Borrowable {
    val title: String
    val loanDays: Long
    var isBorrowed: Boolean
}

class LibraryBook(override val title: String) : Borrowable {
    override val loanDays = 7L
    override var isBorrowed = false
}

class LibraryTablet(override val title: String) : Borrowable {
    override val loanDays = 1L
    override var isBorrowed = false
}

// --- Core System ---
class LibraryDesk(var penaltyPolicy: PenaltyPolicy) {
    private val observers = mutableListOf<OverdueObserver>()
    private val records = mutableListOf<Triple<String, Borrowable, LocalDate>>()

    fun addObserver(obs: OverdueObserver) = observers.add(obs)

    fun checkout(borrower: String, item: Borrowable, date: LocalDate) {
        if (item.isBorrowed) {
            throw ItemUnavailableException("'${item.title}' is already borrowed!")
        }
        item.isBorrowed = true
        records.add(Triple(borrower, item, date))
        println("Checked out '${item.title}' to $borrower on $date.")
    }

    fun auditOverdue(today: LocalDate) {
        println("\n=== Auditing Overdue Items on $today ===")
        for ((borrower, item, borrowDate) in records) {
            val dueDate = borrowDate.plusDays(item.loanDays)
            val lateDays = ChronoUnit.DAYS.between(dueDate, today)
            if (lateDays > 0) {
                val fee = penaltyPolicy.computeFee(lateDays)
                observers.forEach { it.onOverdue(borrower, item.title, fee) }
            }
        }
    }
}

fun main() {
    val desk = LibraryDesk(StandardPenaltyPolicy())
    desk.addObserver(EmailAlertObserver())
    desk.addObserver(LibrarianLogObserver())

    val book = LibraryBook("Design Patterns (GoF)")
    val tablet = LibraryTablet("iPad Lab #3")
    val borrowDay = LocalDate.of(2026, 5, 1)

    desk.checkout("Dexter", book, borrowDay)
    desk.checkout("Ada", tablet, borrowDay)

    try {
        desk.checkout("Bob", book, borrowDay) // Should throw ItemUnavailableException
    } catch (e: ItemUnavailableException) {
        println("Caught expected error: ${e.message}")
    }

    desk.auditOverdue(LocalDate.of(2026, 5, 10))

    // Swap Strategy at runtime!
    println("\n--- Switching to Grace Period Policy (2 free days, PHP 5/day) ---")
    desk.penaltyPolicy = GracePeriodPenaltyPolicy()
    desk.auditOverdue(LocalDate.of(2026, 5, 10))
}
