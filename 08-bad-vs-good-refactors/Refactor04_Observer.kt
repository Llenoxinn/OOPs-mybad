/**
 * Refactor Lab 04: Hardcoded Concrete Dependencies -> Observer Pattern
 */

// ==================== BEFORE (Tightly Coupled) ====================
// class BadChannel(private val mobileApp: MobileApp, private val emailBot: EmailBot) {
//     fun upload(title: String) {
//         mobileApp.push(title)
//         emailBot.sendEmail(title) // Adding DiscordBot requires editing BadChannel!
//     }
// }

// ==================== AFTER (Observer Pattern) ====================
interface ChannelSubscriber {
    fun onNewVideo(channelName: String, videoTitle: String)
}

class YouTubeChannel(val name: String) {
    private val subscribers = mutableListOf<ChannelSubscriber>()

    fun subscribe(sub: ChannelSubscriber) = subscribers.add(sub)
    fun unsubscribe(sub: ChannelSubscriber) = subscribers.remove(sub)

    fun uploadVideo(title: String) {
        println("[$name] Uploaded: '$title'")
        subscribers.forEach { it.onNewVideo(name, title) }
    }
}

class MobilePushSubscriber(private val username: String) : ChannelSubscriber {
    override fun onNewVideo(channelName: String, videoTitle: String) {
        println("  -> Push to @$username: $channelName just posted '$videoTitle'!")
    }
}

class DiscordWebhookSubscriber(private val server: String) : ChannelSubscriber {
    override fun onNewVideo(channelName: String, videoTitle: String) {
        println("  -> Discord #$server: @everyone New video from $channelName: $videoTitle")
    }
}

fun main() {
    val channel = YouTubeChannel("CMSC23 Reviews")
    val dexter = MobilePushSubscriber("dexter")
    val studyServer = DiscordWebhookSubscriber("oop-review")

    channel.subscribe(dexter)
    channel.subscribe(studyServer)

    channel.uploadVideo("SOLID Principles in 10 Minutes")
    channel.unsubscribe(dexter)
    channel.uploadVideo("State vs Strategy Explained")
}
