/**
 * Capstone 02: Mini RPG Dungeon Engine
 * Combines: Abstract Factory + Decorator + State + Command (with Undo)
 */

// ==================== 1. DECORATOR (Weapon Enchantments) ====================
interface RpgWeapon {
    fun name(): String
    fun damage(): Int
}

class IronSword : RpgWeapon {
    override fun name() = "Iron Sword"
    override fun damage() = 15
}

class ShadowBlade : RpgWeapon {
    override fun name() = "Shadow Blade"
    override fun damage() = 30
}

abstract class WeaponEnchant(protected val wrapped: RpgWeapon) : RpgWeapon

class FireEnchant(wrapped: RpgWeapon) : WeaponEnchant(wrapped) {
    override fun name() = "Flaming ${wrapped.name()}"
    override fun damage() = wrapped.damage() + 10
}

// ==================== 2. ABSTRACT FACTORY (Zone Families) ====================
data class Monster(val name: String, var hp: Int)

interface ZoneFactory {
    fun spawnMonster(): Monster
    fun lootWeapon(): RpgWeapon
}

class DungeonZoneFactory : ZoneFactory {
    override fun spawnMonster() = Monster("Shadow Knight", 80)
    override fun lootWeapon(): RpgWeapon = FireEnchant(ShadowBlade())
}

// ==================== 3. STATE (Hero Status) ====================
interface HeroState {
    val label: String
    fun onTurnStart(hero: Hero)
}

class HealthyState : HeroState {
    override val label = "Healthy"
    override fun onTurnStart(hero: Hero) = println("[State] ${hero.name} feels strong ($label).")
}

class PoisonedState(private var turnsLeft: Int = 2) : HeroState {
    override val label = "Poisoned"
    override fun onTurnStart(hero: Hero) {
        hero.hp -= 5
        turnsLeft--
        println("[State] ${hero.name} takes 5 poison damage! (HP=${hero.hp})")
        if (turnsLeft <= 0) {
            println("[State] Poison wore off! Poisoned -> Healthy")
            hero.state = HealthyState()
        }
    }
}

class Hero(val name: String, var hp: Int = 100, var state: HeroState = HealthyState()) {
    fun startTurn() = state.onTurnStart(this)
}

// ==================== 4. COMMAND (Turn Actions with Undo) ====================
interface TurnCommand {
    fun execute()
    fun undo()
}

class AttackCommand(private val hero: Hero, private val weapon: RpgWeapon, private val target: Monster) : TurnCommand {
    private val dealt = weapon.damage()
    override fun execute() {
        target.hp -= dealt
        println("[Command] ${hero.name} hits ${target.name} with ${weapon.name()} for $dealt dmg! (${target.name} HP=${target.hp})")
    }
    override fun undo() {
        target.hp += dealt
        println("[Undo] Rewound attack! ${target.name} HP restored to ${target.hp}")
    }
}

fun main() {
    val factory: ZoneFactory = DungeonZoneFactory()
    val hero = Hero("Link", state = PoisonedState(turnsLeft = 1))
    val monster = factory.spawnMonster()
    val weapon = factory.lootWeapon() // FireEnchant(ShadowBlade) -> 40 dmg

    val history = ArrayDeque<TurnCommand>()

    hero.startTurn() // Poison ticks, then transitions to HealthyState
    val strike = AttackCommand(hero, weapon, monster)
    strike.execute()
    history.addLast(strike)

    hero.startTurn() // Now Healthy!
    history.removeLast().undo() // Undo previous attack
}
