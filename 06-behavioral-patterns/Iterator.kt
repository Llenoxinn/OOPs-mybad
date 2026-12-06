/**
 * Behavioral Pattern 6: Iterator Pattern
 * Provides sequential traversal over a collection without exposing its internal storage.
 */

// --- Iterator Interface ---
interface CustomIterator<T> {
    fun hasNext(): Boolean
    fun next(): T
}

// --- Aggregate / Collection Interface ---
interface IterableCollection<T> {
    fun createForwardIterator(): CustomIterator<T>
    fun createReverseIterator(): CustomIterator<T>
}

// --- Concrete Collection ---
class StudyPlaylist(private val topics: List<String>) : IterableCollection<String> {
    override fun createForwardIterator(): CustomIterator<String> = ForwardIterator(topics)
    override fun createReverseIterator(): CustomIterator<String> = ReverseIterator(topics)
}

// --- Concrete Iterators ---
class ForwardIterator<T>(private val items: List<T>) : CustomIterator<T> {
    private var index = 0
    override fun hasNext(): Boolean = index < items.size
    override fun next(): T {
        if (!hasNext()) throw NoSuchElementException("No more elements.")
        return items[index++]
    }
}

class ReverseIterator<T>(private val items: List<T>) : CustomIterator<T> {
    private var index = items.size - 1
    override fun hasNext(): Boolean = index >= 0
    override fun next(): T {
        if (!hasNext()) throw NoSuchElementException("No more elements.")
        return items[index--]
    }
}

// Client depends ONLY on CustomIterator — doesn't care how StudyPlaylist stores its data!
fun <T> printAll(iterator: CustomIterator<T>) {
    while (iterator.hasNext()) {
        println(" - ${iterator.next()}")
    }
}

fun main() {
    val playlist = StudyPlaylist(listOf("SOLID", "Factory Method", "Decorator", "Observer", "Iterator"))

    println("=== Forward Order ===")
    printAll(playlist.createForwardIterator())

    println("\n=== Reverse Order ===")
    printAll(playlist.createReverseIterator())
}
