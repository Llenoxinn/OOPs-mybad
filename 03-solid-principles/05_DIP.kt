import java.time.LocalDate

/**
 * SOLID — 05: Dependency Inversion Principle (DIP)
 * High-level modules (LibraryCard) and low-level modules (Book, PC)
 * both depend on the abstraction (LibraryItem), NOT on concrete classes.
 */

// Abstraction
interface LibraryItem {
    fun commonName(): String
}

// Low-level concrete implementations
class HardcoverBook(private val title: String, private val isbn: String) : LibraryItem {
    override fun commonName(): String = "Book: $title (ISBN $isbn)"
}

class WorkstationPC(private val stationNumber: Int) : LibraryItem {
    override fun commonName(): String = "Workstation PC #$stationNumber"
}

// High-level module depends ONLY on LibraryItem (never references HardcoverBook.title directly!)
class MemberCard(private val memberName: String) {
    private val borrowed = mutableMapOf<LibraryItem, LocalDate>()

    fun borrow(item: LibraryItem, date: LocalDate) {
        borrowed[item] = date
    }

    fun borrowerReport(): String {
        val lines = mutableListOf("Borrower Report for $memberName:")
        for ((item, date) in borrowed) {
            lines.add(" - ${item.commonName()} | borrowed on $date")
        }
        return lines.joinToString("\n")
    }
}

fun main() {
    val card = MemberCard("Grace Hopper")
    val today = LocalDate.of(2026, 5, 1)
    card.borrow(HardcoverBook("Refactoring", "978-0134757599"), today)
    card.borrow(WorkstationPC(12), today)

    println(card.borrowerReport())
}
