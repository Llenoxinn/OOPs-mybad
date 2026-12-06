/**
 * SOLID — 04: Interface Segregation Principle (ISP)
 * Course Example: Breath of the Wild Props refactored into Role Interfaces.
 * No class is forced to implement methods that make no sense for it.
 */

// ==================== GOOD (Role Interfaces) ====================
interface Prop {
    val name: String
}

interface BreakableProp : Prop {
    fun smash(): String
}

interface BurnableProp : Prop {
    fun ignite(): String
}

interface ClimbableProp : Prop {
    fun climb(): String
}

class WoodenCrate : BreakableProp, BurnableProp {
    override val name = "Wooden Crate"
    override fun smash() = "$name shatters into splinters and drops apples!"
    override fun ignite() = "$name catches fire and burns to ash!"
}

class StoneCliff : ClimbableProp {
    override val name = "Stone Cliff"
    override fun climb() = "Link climbs up the $name."
    // Notice: StoneCliff is NOT forced to implement smash() or ignite()!
}

class TallGrass : BurnableProp {
    override val name = "Tall Grass"
    override fun ignite() = "$name bursts into flames creating an updraft!"
}

// Expressive, type-safe client functions using Role Interfaces:
fun hitWithHammer(target: BreakableProp) = println(target.smash())
fun shootFireArrow(target: BurnableProp) = println(target.ignite())
fun scaleWall(target: ClimbableProp) = println(target.climb())

fun main() {
    val crate = WoodenCrate()
    val cliff = StoneCliff()
    val grass = TallGrass()

    hitWithHammer(crate)
    shootFireArrow(crate)
    shootFireArrow(grass)
    scaleWall(cliff)
}
