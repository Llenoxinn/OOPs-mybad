/**
 * Structural Pattern 2: Adapter Pattern
 * Course Example: Printable Shipments
 * Adapts an existing Shipment class (Adaptee) to the Printable interface (Target).
 */

// --- Target Interface (what the Printer client expects) ---
interface Printable {
    fun printableContent(): String
}

// --- Client ---
class ReceiptPrinter {
    fun print(item: Printable) {
        println("=== PRINTER OUTPUT ===")
        println(item.printableContent())
        println("======================\n")
    }
}

// --- Adaptee (existing class we don't want to modify/pollute with printing logic) ---
class Shipment(
    val trackingNumber: String,
    val recipient: String,
    val destination: String,
    val weightKg: Double
) {
    fun shippingCost(): Double = 60.0 + weightKg * 25.0
}

// --- Adapter (implements Target, wraps Adaptee) ---
class PrintableShipmentAdapter(private val shipment: Shipment) : Printable {
    override fun printableContent(): String = buildString {
        appendLine("SHIPPING LABEL")
        appendLine("Tracking #:  ${shipment.trackingNumber}")
        appendLine("Recipient:   ${shipment.recipient}")
        appendLine("Destination: ${shipment.destination}")
        append("Total Cost:  PHP %.2f".format(shipment.shippingCost()))
    }
}

fun main() {
    val shipment = Shipment("PH-2026-9942", "Dexter", "Quezon City", 2.4)
    val printer = ReceiptPrinter()

    // Wrap Shipment in the Adapter so ReceiptPrinter can print it!
    val adaptedShipment: Printable = PrintableShipmentAdapter(shipment)
    printer.print(adaptedShipment)
}
