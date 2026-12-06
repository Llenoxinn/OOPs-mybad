/**
 * Creational Pattern 1: Factory Method Pattern
 * Course Example: Online Marketplace Delivery
 * Creator (MarketplaceOrder) defines abstract createDelivery(); subclasses pick the concrete Delivery.
 */

// --- Product Interface ---
interface Delivery {
    fun deliver(itemName: String): String
    fun shippingFee(): Double
}

// --- Concrete Products ---
class StandardDelivery : Delivery {
    override fun deliver(itemName: String) = "Delivering '$itemName' via Standard Courier (5-7 days)."
    override fun shippingFee() = 50.0
}

class ExpressDelivery : Delivery {
    override fun deliver(itemName: String) = "Delivering '$itemName' via Express Air (1-2 days)."
    override fun shippingFee() = 180.0
}

class SameDayDelivery : Delivery {
    override fun deliver(itemName: String) = "Delivering '$itemName' via Same-Day Rider (within 4 hours)."
    override fun shippingFee() = 320.0
}

// --- Creator (Abstract) ---
abstract class MarketplaceOrder(val itemName: String, val itemPrice: Double) {
    // The Factory Method
    protected abstract fun createDelivery(): Delivery

    // Core business logic depends ONLY on the Delivery abstraction!
    fun processOrder(): String {
        val delivery = createDelivery()
        val total = itemPrice + delivery.shippingFee()
        return "${delivery.deliver(itemName)} Total: PHP %.2f".format(total)
    }
}

// --- Concrete Creators ---
class StandardOrder(itemName: String, itemPrice: Double) : MarketplaceOrder(itemName, itemPrice) {
    override fun createDelivery(): Delivery = StandardDelivery()
}

class ExpressOrder(itemName: String, itemPrice: Double) : MarketplaceOrder(itemName, itemPrice) {
    override fun createDelivery(): Delivery = ExpressDelivery()
}

class SameDayOrder(itemName: String, itemPrice: Double) : MarketplaceOrder(itemName, itemPrice) {
    override fun createDelivery(): Delivery = SameDayDelivery()
}

fun main() {
    val orders: List<MarketplaceOrder> = listOf(
        StandardOrder("Mechanical Keyboard", 2500.0),
        ExpressOrder("USB-C Hub", 950.0),
        SameDayOrder("Birthday Cake", 1200.0)
    )

    for (order in orders) {
        println(order.processOrder())
    }
}
