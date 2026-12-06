/**
 * Creational Pattern 2: Abstract Factory Pattern
 * Course Example: Bootleg Text-based Zelda Game
 * Creates matching FAMILIES of related objects (Enemy + Weapon) per game region.
 */

// --- Abstract Product Family ---
interface Enemy {
    val name: String
    fun attack(): String
}

interface Weapon {
    val name: String
    fun swing(): String
}

// --- Overworld Family ---
class Bokoblin : Enemy {
    override val name = "Bokoblin"
    override fun attack() = "$name swings a rusty club!"
}

class WoodenSword : Weapon {
    override val name = "Wooden Sword"
    override fun swing() = "You slash with the $name (10 dmg)."
}

// --- Dungeon Family ---
class Darknut : Enemy {
    override val name = "Armored Darknut"
    override fun attack() = "$name lunges with a broadsword!"
}

class MasterSword : Weapon {
    override val name = "Master Sword"
    override fun swing() = "You unleash a beam from the $name (50 dmg)!"
}

// --- Abstract Factory ---
interface RegionFactory {
    fun regionName(): String
    fun createEnemy(): Enemy
    fun createWeapon(): Weapon
}

// --- Concrete Factories ---
class OverworldFactory : RegionFactory {
    override fun regionName() = "Hyrule Field (Overworld)"
    override fun createEnemy(): Enemy = Bokoblin()
    override fun createWeapon(): Weapon = WoodenSword()
}

class DungeonFactory : RegionFactory {
    override fun regionName() = "Shadow Temple (Dungeon)"
    override fun createEnemy(): Enemy = Darknut()
    override fun createWeapon(): Weapon = MasterSword()
}

// --- Client (works with ANY factory without knowing concrete classes) ---
class TextZeldaGame(private val factory: RegionFactory) {
    fun playEncounter() {
        val enemy = factory.createEnemy()
        val weapon = factory.createWeapon()
        println("=== Entering ${factory.regionName()} ===")
        println("A wild ${enemy.name} appears! ${enemy.attack()}")
        println("You equip ${weapon.name}. ${weapon.swing()}\n")
    }
}

fun main() {
    TextZeldaGame(OverworldFactory()).playEncounter()
    TextZeldaGame(DungeonFactory()).playEncounter()
}
