/**
 * Structural Pattern 1: Decorator Pattern
 * Course Example: Decorating Sentences
 * Dynamically stacks formatting behaviors without subclass explosion.
 */

// --- Component Interface ---
interface Sentence {
    fun render(): String
}

// --- Concrete Component ---
class PlainSentence(private val words: String) : Sentence {
    override fun render(): String = words
}

// --- Base Decorator (BOTH realizes Sentence AND wraps a Sentence) ---
abstract class SentenceDecorator(protected val wrapped: Sentence) : Sentence

// --- Concrete Decorators ---
class UppercaseDecorator(wrapped: Sentence) : SentenceDecorator(wrapped) {
    override fun render(): String = wrapped.render().uppercase()
}

class BorderedDecorator(wrapped: Sentence, private val symbol: String = "*") : SentenceDecorator(wrapped) {
    override fun render(): String {
        val inner = wrapped.render()
        val bar = symbol.repeat(inner.length + 4)
        return "$bar\n$symbol $inner $symbol\n$bar"
    }
}

class TagDecorator(wrapped: Sentence, private val tag: String) : SentenceDecorator(wrapped) {
    override fun render(): String = "[$tag] ${wrapped.render()}"
}

fun main() {
    val base: Sentence = PlainSentence("OOP Design Patterns rock")

    // Stack decorators in any order at runtime!
    val fancy: Sentence = BorderedDecorator(
        TagDecorator(
            UppercaseDecorator(base),
            tag = "CMSC 23"
        ),
        symbol = "="
    )

    println(fancy.render())
}
