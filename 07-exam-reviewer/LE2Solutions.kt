/**
 * LE2 — 2nd Mock Exam: runnable solutions.
 * Run: paste into https://play.kotlinlang.org and click Run.
 * Explanations: LE2_MOCK_EXAM_SOLUTIONS.md
 */

// ===================== Part A — Code 1 =====================
open class A(var a: Int) {
    open fun mtdx(b: Int): Int {
        a = b
        return b + a
    }
}
open class B : A(12)

// ===================== Part A — Code 2 =====================
open class Q { open fun yyy() { println("foo") } }
open class R : Q() { override fun yyy() { println("bar") } }
open class S : R() { open fun zzz() { println("foobar") } }

// ===================== Part A — Code 3 =====================
interface Foo { fun f(): Int }
class BarX(val x: Int, val y: Int) : Foo {
    override fun f(): Int = x + y
}
class BarY : Foo {
    val x: Int = 0
    val y: Int = 0
    override fun f(): Int = x - y
}
fun ff(l: List<Foo>): Int {
    var sum = 0
    for (elem in l) sum = sum + elem.f()
    return sum
}

// ===================== Part B — IndentedLine =====================
open class Line(val words: List<String>) {
    open fun display(): String {
        var concatenation = ""
        for (w in words) concatenation = concatenation + w + " "
        return concatenation.dropLast(1)
    }
}

class IndentedLine(words: List<String>, val nSpaces: Int) : Line(words) {
    override fun display(): String {
        var spaces = ""
        for (i in 1..nSpaces) {
            spaces = spaces + " "
        }
        return spaces + super.display()
    }
}

// ===================== Part C — Factory Method =====================
interface Notification { fun send(recipient: String) }

class SMSNotification(val message: String) : Notification {
    override fun send(recipient: String) {
        println("sending text message to $recipient")
        println(message)
        println("message sent")
    }
}
class EmailNotification(val message: String) : Notification {
    override fun send(recipient: String) {
        println("sending email to $recipient")
        println(message)
        println("email sent")
    }
}

// Factory (a concrete superclass, like Shipment in the lecture notes)
open class Notifier {
    // Factory method: returns the product abstraction Notification
    open fun newNotification(message: String): Notification {
        return SMSNotification(message)
    }

    fun sendNotification(message: String, recipient: String) {
        val notification = newNotification(message)
        notification.send(recipient)
    }
}

// Factory specialization (like ExpressShipment in the lecture notes)
class EmailNotifier : Notifier() {
    override fun newNotification(message: String): Notification {
        return EmailNotification(message)
    }
}

fun main() {
    println("--- Part A ---")
    println(A(5).mtdx(3))   // 6
    println(A(7).a)         // 7
    println(B().a)          // 12
    S().zzz()               // foobar
    S().yyy()               // bar

    // u, v, w are not defined in the handout — example values:
    val u = BarX(3, 4)
    val v = BarY()
    val w = listOf(u, v, BarX(1, 2))
    println(u.f())          // 7
    println(v.f())          // 0
    println(ff(w))          // 10

    println("--- Part B ---")
    println("[" + IndentedLine(listOf("Hello", "World"), 4).display() + "]") // [    Hello World]

    println("--- Part C ---")
    val notifiers: List<Notifier> = listOf(Notifier(), EmailNotifier())
    for (n in notifiers) n.sendNotification("Exam in 2 days!", "student")
}
