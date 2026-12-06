/**
 * Behavioral Pattern 4: Observer Pattern
 * Course Example: Push Notifier for Weather & Headlines
 * Subject notifies all subscribed Observers automatically whenever state changes.
 */

// --- Observer (Subscriber) Interface ---
interface WeatherObserver {
    fun update(temperatureC: Double, condition: String)
}

// --- Subject (Publisher) Interface ---
interface WeatherSubject {
    fun subscribe(observer: WeatherObserver)
    fun unsubscribe(observer: WeatherObserver)
    fun notifyObservers()
}

// --- Concrete Subject ---
class WeatherStation : WeatherSubject {
    private val observers = mutableListOf<WeatherObserver>()
    private var temperatureC: Double = 28.0
    private var condition: String = "Sunny"

    override fun subscribe(observer: WeatherObserver) {
        observers.add(observer)
    }

    override fun unsubscribe(observer: WeatherObserver) {
        observers.remove(observer)
    }

    override fun notifyObservers() {
        for (observer in observers) {
            observer.update(temperatureC, condition)
        }
    }

    fun setMeasurements(newTemp: Double, newCondition: String) {
        temperatureC = newTemp
        condition = newCondition
        notifyObservers()
    }
}

// --- Concrete Observers ---
class PhoneAlertDisplay(private val owner: String) : WeatherObserver {
    override fun update(temperatureC: Double, condition: String) {
        println("[Phone - $owner] Weather Update: $temperatureC°C, $condition")
    }
}

class NewsHeadlineTicker : WeatherObserver {
    override fun update(temperatureC: Double, condition: String) {
        val alert = if (temperatureC >= 35.0) "HEAT ADVISORY: " else ""
        println("[TV Ticker] ${alert}Current weather is $condition at $temperatureC°C.")
    }
}

fun main() {
    val station = WeatherStation()
    val phone = PhoneAlertDisplay("Dexter")
    val ticker = NewsHeadlineTicker()

    station.subscribe(phone)
    station.subscribe(ticker)

    println("--- Broadcast 1 ---")
    station.setMeasurements(31.5, "Partly Cloudy")

    println("\n--- Unsubscribing Phone, Broadcast 2 ---")
    station.unsubscribe(phone)
    station.setMeasurements(37.0, "Scorching Sun")
}
