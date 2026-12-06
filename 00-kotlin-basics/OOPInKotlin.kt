/**
 * Module 00: OOP in Kotlin Demo
 * Covers classes, constructors, init, open/override, interfaces, abstract classes, and visibility.
 */

// Interface (Realization) — defines a contract without backing state
interface BorrowableItem {
    fun commonName(): String
    fun loanPeriodDays(): Int
}

// Abstract class — cannot be instantiated directly; shares state & behavior
abstract class LibraryResource(
    val id: String,
    protected var timesBorrowed: Int = 0
) : BorrowableItem {

    init {
        require(id.isNotBlank()) { "Resource ID must not be blank." }
    }

    open fun checkout() {
        timesBorrowed++
        println("[Checkout] ${commonName()} (borrowed $timesBorrowed time(s))")
    }

    abstract fun describe(): String
}

// Concrete specialization + realization
class Book(
    id: String,
    private val title: String,
    private val author: String
) : LibraryResource(id) {

    // Secondary constructor delegating to primary
    constructor(id: String, title: String) : this(id, title, "Unknown Author")

    override fun commonName(): String = "$title by $author"
    override fun loanPeriodDays(): Int = 7
    override fun describe(): String = "Book[$id]: $title ($author) — ${loanPeriodDays()} days loan"
}

class Periodical(
    id: String,
    private val issueTitle: String
) : LibraryResource(id) {

    override fun commonName(): String = issueTitle
    override fun loanPeriodDays(): Int = 1
    override fun describe(): String = "Periodical[$id]: $issueTitle — ${loanPeriodDays()} day loan"
}

// Data class — auto-generates equals, hashCode, toString, copy
data class Member(val name: String, val cardNumber: String)

fun main() {
    val member = Member("Ada Lovelace", "LIB-001")
    val items: List<LibraryResource> = listOf(
        Book("B-101", "Design Patterns", "GoF"),
        Book("B-102", "Mystery Pamphlet"),
        Periodical("P-201", "IEEE Software Vol. 42")
    )

    println("Member: $member")
    for (item in items) {
        println(item.describe())
        item.checkout()
    }
}
