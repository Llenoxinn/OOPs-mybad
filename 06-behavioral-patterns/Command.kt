/**
 * Behavioral Pattern 3: Command Pattern (with Undo)
 * Course Example: Zooming through a Maze
 * Encapsulates movement requests as objects so they can be executed and undone.
 */

// --- Receiver (knows how to perform the actual work) ---
class MazeRunner(var x: Int = 0, var y: Int = 0) {
    fun moveBy(dx: Int, dy: Int) {
        x += dx
        y += dy
    }
    fun position(): String = "($x, $y)"
}

// --- Command Interface ---
interface Command {
    val label: String
    fun execute()
    fun undo()
}

// --- Concrete Commands ---
class MoveCommand(
    private val runner: MazeRunner,
    private val dx: Int,
    private val dy: Int,
    override val label: String
) : Command {
    override fun execute() = runner.moveBy(dx, dy)
    override fun undo() = runner.moveBy(-dx, -dy)
}

// --- Invoker (executes commands and tracks history for Undo) ---
class MazeController {
    private val history = ArrayDeque<Command>()

    fun submit(command: Command) {
        command.execute()
        history.addLast(command)
        println("Executed: ${command.label}")
    }

    fun undoLast() {
        val last = history.removeLastOrNull()
        if (last != null) {
            last.undo()
            println("Undid:    ${last.label}")
        } else {
            println("Nothing to undo.")
        }
    }
}

fun main() {
    val runner = MazeRunner()
    val controller = MazeController()

    println("Start at ${runner.position()}")
    controller.submit(MoveCommand(runner, 0, 1, "Move North"))
    controller.submit(MoveCommand(runner, 1, 0, "Move East"))
    controller.submit(MoveCommand(runner, 1, 0, "Move East"))
    println("Current position: ${runner.position()}")

    controller.undoLast()
    controller.undoLast()
    println("After 2 undos:    ${runner.position()}")
}
