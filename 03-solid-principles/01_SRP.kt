import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * SOLID — 01: Single Responsibility Principle (SRP)
 * Bad: LibraryCard God Class uses `is` checks to compute due dates for every item type.
 * Good: Each BorrowableItem is responsible for its own loan rules & penalty.
 */

// ==================== BAD (God Class + `is` checks) ====================
open class BadItem(val name: String)
class BadBook(name: String) : BadItem(name)
class BadPeriodical(name: String) : BadItem(name)

class BadLibraryCard {
    // SMELL: LibraryCard knows internal rules of every item type!
    fun penalty(item: BadItem, borrowDate: LocalDate, today: LocalDate): Double {
        val dueDate = when (item) {
            is BadBook -> borrowDate.plusDays(7)
            is BadPeriodical -> borrowDate.plusDays(1)
            else -> borrowDate
        }
        val lateDays = ChronoUnit.DAYS.between(dueDate, today).coerceAtLeast(0)
        return lateDays * 3.5
    }
}

// ==================== GOOD (Cohesive Responsibilities) ====================
interface BorrowableItem {
    fun commonName(): String
    fun dueDate(borrowDate: LocalDate): LocalDate
    fun penalty(borrowDate: LocalDate, today: LocalDate): Double
}

class Book(private val title: String) : BorrowableItem {
    override fun commonName(): String = title
    override fun dueDate(borrowDate: LocalDate): LocalDate = borrowDate.plusDays(7)
    override fun penalty(borrowDate: LocalDate, today: LocalDate): Double {
        val lateDays = ChronoUnit.DAYS.between(dueDate(borrowDate), today).coerceAtLeast(0)
        return lateDays * 3.5
    }
}

class Periodical(private val title: String) : BorrowableItem {
    override fun commonName(): String = title
    override fun dueDate(borrowDate: LocalDate): LocalDate = borrowDate.plusDays(1)
    override fun penalty(borrowDate: LocalDate, today: LocalDate): Double {
        val lateDays = ChronoUnit.DAYS.between(dueDate(borrowDate), today).coerceAtLeast(0)
        return lateDays * 5.0
    }
}

class LibraryCard(val holder: String) {
    private val borrowed = mutableMapOf<BorrowableItem, LocalDate>()

    fun borrow(item: BorrowableItem, date: LocalDate) {
        borrowed[item] = date
    }

    // LibraryCard delegates penalty calculation to each item — zero `is` checks!
    fun totalPenalty(today: LocalDate): Double =
        borrowed.entries.sumOf { (item, borrowDate) -> item.penalty(borrowDate, today) }
}

fun main() {
    val borrowDate = LocalDate.of(2026, 5, 1)
    val today = LocalDate.of(2026, 5, 10)

    val card = LibraryCard("Ada")
    card.borrow(Book("Clean Architecture"), borrowDate)      // 2 days late -> 7.0
    card.borrow(Periodical("ACM Queue"), borrowDate)         // 8 days late -> 40.0

    println("${card.holder}'s total penalty on $today: PHP ${card.totalPenalty(today)}")
}
