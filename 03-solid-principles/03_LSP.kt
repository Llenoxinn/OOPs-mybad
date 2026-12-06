/**
 * SOLID — 03: Liskov Substitution Principle (LSP)
 * Classic Violation: Mutable Square extending mutable Rectangle breaks setWidth/setHeight expectations.
 * Good: Both Rectangle and Square realize an immutable Shape interface and can be substituted safely.
 */

// ==================== BAD (LSP Violation) ====================
open class BadRectangle(open var width: Int, open var height: Int) {
    fun area(): Int = width * height
}

class BadSquare(side: Int) : BadRectangle(side, side) {
    override var width: Int
        get() = super.width
        set(value) {
            super.width = value
            super.height = value // Surprise side-effect! Breaks client expecting width/height to be independent.
        }
    override var height: Int
        get() = super.height
        set(value) {
            super.width = value
            super.height = value
        }
}

// ==================== GOOD (LSP Compliant) ====================
interface Shape {
    fun area(): Int
}

class Rectangle(val width: Int, val height: Int) : Shape {
    override fun area(): Int = width * height
}

class Square(val side: Int) : Shape {
    override fun area(): Int = side * side
}

fun printArea(shape: Shape) {
    println("${shape::class.simpleName} area = ${shape.area()}")
}

fun main() {
    // Demonstrating the LSP trap:
    val bad: BadRectangle = BadSquare(5)
    bad.width = 4
    bad.height = 10
    println("BAD: Expected 4 * 10 = 40, but got ${bad.area()} (LSP violated!)")

    // Good: Any Shape is cleanly substitutable
    val shapes: List<Shape> = listOf(Rectangle(4, 10), Square(5))
    shapes.forEach(::printArea)
}
