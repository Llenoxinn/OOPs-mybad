import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * Module 00: Kotlin Basics Demo
 * Covers types, collections, control flow, functions, null safety, and LocalDate.
 */
fun formatGreeting(name: String, prefix: String = "Hello", excited: Boolean = false): String {
    val punctuation = if (excited) "!" else "."
    return "$prefix, $name$punctuation"
}

fun main() {
    // 1. val (immutable) vs var (mutable)
    val course = "CMSC 23"
    var reviewHours = 2
    reviewHours += 1
    println("$course review hours: $reviewHours")

    // 2. Collections: List, MutableList, Map, Pair
    val pillars: List<String> = listOf("Encapsulation", "Inheritance", "Polymorphism")
    val todo: MutableList<String> = mutableListOf("SOLID", "UML")
    todo.add("Design Patterns")

    val patternCounts: MutableMap<String, Int> = mutableMapOf(
        "Creational" to 2,
        "Structural" to 2,
        "Behavioral" to 6
    )
    println("Pillars: $pillars | Todo: $todo | Patterns: $patternCounts")

    // 3. Ranges and loops
    print("Countdown: ")
    for (i in 3 downTo 1) print("$i ")
    println("Go!")

    // 4. when expression
    val score = 88
    val standing = when (score) {
        in 90..100 -> "Excellent"
        in 75..89 -> "Good"
        in 60..74 -> "Passing"
        else -> "Needs Review"
    }
    println("Score $score -> $standing")

    // 5. Default & named parameters
    println(formatGreeting("Dexter"))
    println(formatGreeting(name = "Dexter", excited = true, prefix = "Good luck"))

    // 6. Null safety (?, ?., ?:)
    val optionalNote: String? = null
    val noteLength = optionalNote?.length ?: 0
    println("Note length safely resolved: $noteLength")

    // 7. LocalDate (used in CMSC 23 LibraryCard examples)
    val borrowDate = LocalDate.of(2026, 5, 1)
    val dueDate = borrowDate.plusDays(7)
    val today = LocalDate.of(2026, 5, 11)
    val daysLate = ChronoUnit.DAYS.between(dueDate, today).coerceAtLeast(0)
    println("Borrowed: $borrowDate | Due: $dueDate | Days late: $daysLate")
}
