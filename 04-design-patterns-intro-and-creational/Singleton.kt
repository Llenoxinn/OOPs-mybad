/**
 * Creational Pattern 3: Singleton Pattern (Optional Read)
 * Shows Kotlin's built-in `object` Singleton and explains why it should be used sparingly.
 */

// In Kotlin, `object` declares a thread-safe Singleton automatically.
object AppConfig {
    var environment: String = "PRODUCTION"
    var maxRetries: Int = 3

    fun summary(): String = "AppConfig(env=$environment, maxRetries=$maxRetries)"
}

// Classic manual Singleton (for reference — how it's written in Java/OOP theory)
class ClassicCatalog private constructor() {
    private val entries = mutableListOf<String>()

    fun add(entry: String) = entries.add(entry)
    fun all(): List<String> = entries.toList()

    companion object {
        private var instance: ClassicCatalog? = null

        fun getInstance(): ClassicCatalog {
            if (instance == null) {
                instance = ClassicCatalog()
            }
            return instance!!
        }
    }
}

fun main() {
    println(AppConfig.summary())
    AppConfig.maxRetries = 5
    println("Updated: ${AppConfig.summary()}")

    val c1 = ClassicCatalog.getInstance()
    val c2 = ClassicCatalog.getInstance()
    c1.add("Global Setting A")
    println("Same instance? ${c1 === c2} | Contents via c2: ${c2.all()}")
}
