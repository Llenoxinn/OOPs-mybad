/**
 * Refactor Lab 01: Smelly `when (type)` Creation -> Factory Method Pattern
 */

// ==================== BEFORE (Violates OCP & DIP) ====================
class BadNotificationService {
    fun sendNotification(channel: String, message: String): String {
        // SMELL: Adding "PUSH" or "DISCORD" forces editing this class!
        return when (channel) {
            "EMAIL" -> "[Email] Sent: $message"
            "SMS" -> "[SMS] Sent: $message"
            else -> throw IllegalArgumentException("Unknown channel: $channel")
        }
    }
}

// ==================== AFTER (Factory Method) ====================
interface Notifier {
    fun send(message: String): String
}

class EmailNotifier : Notifier {
    override fun send(message: String) = "[Email] Sent: $message"
}

class SmsNotifier : Notifier {
    override fun send(message: String) = "[SMS] Sent: $message"
}

abstract class NotificationDispatcher {
    protected abstract fun createNotifier(): Notifier

    fun notifyUser(message: String): String {
        val notifier = createNotifier()
        return notifier.send(message)
    }
}

class EmailDispatcher : NotificationDispatcher() {
    override fun createNotifier(): Notifier = EmailNotifier()
}

class SmsDispatcher : NotificationDispatcher() {
    override fun createNotifier(): Notifier = SmsNotifier()
}

fun main() {
    val dispatchers: List<NotificationDispatcher> = listOf(EmailDispatcher(), SmsDispatcher())
    dispatchers.forEach { println(it.notifyUser("Your CMSC 23 exam is tomorrow!")) }
}
