/**
 * Refactor Lab 03: Duplicated `when (status)` Checks -> State Pattern
 * Order Lifecycle: Pending -> Paid -> Shipped -> Delivered (or Cancelled from Pending)
 */

// ==================== BEFORE (Smelly Enum + Duplicated `when`) ====================
// class BadOrder(var status: String = "PENDING") {
//     fun pay() { when (status) { "PENDING" -> status = "PAID" ... } }
//     fun ship() { when (status) { "PAID" -> status = "SHIPPED" ... } }
//     fun cancel() { when (status) { "PENDING" -> status = "CANCELLED" ... } }
// }

// ==================== AFTER (State Pattern) ====================
interface OrderState {
    val label: String
    fun pay(order: OnlineOrder)
    fun ship(order: OnlineOrder)
    fun cancel(order: OnlineOrder)
}

class PendingState : OrderState {
    override val label = "PENDING"
    override fun pay(order: OnlineOrder) {
        println("Payment received! PENDING -> PAID")
        order.state = PaidState()
    }
    override fun ship(order: OnlineOrder) = println("Cannot ship an unpaid order.")
    override fun cancel(order: OnlineOrder) {
        println("Order cancelled. PENDING -> CANCELLED")
        order.state = CancelledState()
    }
}

class PaidState : OrderState {
    override val label = "PAID"
    override fun pay(order: OnlineOrder) = println("Order is already paid.")
    override fun ship(order: OnlineOrder) {
        println("Dispatched courier! PAID -> SHIPPED")
        order.state = ShippedState()
    }
    override fun cancel(order: OnlineOrder) = println("Refund required before cancelling a paid order.")
}

class ShippedState : OrderState {
    override val label = "SHIPPED"
    override fun pay(order: OnlineOrder) = println("Already paid and shipped.")
    override fun ship(order: OnlineOrder) = println("Already shipped.")
    override fun cancel(order: OnlineOrder) = println("Cannot cancel — package is already in transit!")
}

class CancelledState : OrderState {
    override val label = "CANCELLED"
    override fun pay(order: OnlineOrder) = println("Cannot pay a cancelled order.")
    override fun ship(order: OnlineOrder) = println("Cannot ship a cancelled order.")
    override fun cancel(order: OnlineOrder) = println("Already cancelled.")
}

class OnlineOrder(val id: String, var state: OrderState = PendingState()) {
    fun pay() = state.pay(this)
    fun ship() = state.ship(this)
    fun cancel() = state.cancel(this)
}

fun main() {
    val order = OnlineOrder("ORD-1001")
    order.ship()   // rejected in PendingState
    order.pay()    // Pending -> Paid
    order.ship()   // Paid -> Shipped
    order.cancel() // rejected in ShippedState
    println("Final status of ${order.id}: ${order.state.label}")
}
