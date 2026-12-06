/**
 * Structural Patterns 3 & 4 (Optional Reads): Composite & Facade
 */

// ==================== COMPOSITE (File System Tree) ====================
interface FileSystemNode {
    val name: String
    fun sizeKb(): Int
    fun display(indent: String = "")
}

class FileLeaf(override val name: String, private val kb: Int) : FileSystemNode {
    override fun sizeKb(): Int = kb
    override fun display(indent: String) = println("$indent- $name (${kb}KB)")
}

class FolderComposite(override val name: String) : FileSystemNode {
    private val children = mutableListOf<FileSystemNode>()

    fun add(node: FileSystemNode) = children.add(node)

    override fun sizeKb(): Int = children.sumOf { it.sizeKb() }

    override fun display(indent: String) {
        println("$indent+ $name/ (${sizeKb()}KB total)")
        children.forEach { it.display("$indent  ") }
    }
}

// ==================== FACADE (Simplified Subsystem Entrypoint) ====================
class Projector {
    fun on() = println("[Projector] Power ON, HDMI-1 selected.")
}

class SoundSystem {
    fun setSurroundMode() = println("[Audio] Surround sound 5.1 enabled.")
}

class RoomLights {
    fun dim(level: Int) = println("[Lights] Dimmed to $level%.")
}

class HomeTheaterFacade(
    private val projector: Projector,
    private val audio: SoundSystem,
    private val lights: RoomLights
) {
    fun startMovieNight(movieTitle: String) {
        println("Starting movie night: '$movieTitle'")
        lights.dim(15)
        projector.on()
        audio.setSurroundMode()
    }
}

fun main() {
    println("=== Composite Pattern ===")
    val root = FolderComposite("cmsc23")
    val notes = FolderComposite("notes")
    notes.add(FileLeaf("solid.md", 12))
    notes.add(FileLeaf("patterns.md", 28))
    root.add(notes)
    root.add(FileLeaf("README.md", 4))
    root.display()

    println("\n=== Facade Pattern ===")
    val theater = HomeTheaterFacade(Projector(), SoundSystem(), RoomLights())
    theater.startMovieNight("The Imitation Game")
}
