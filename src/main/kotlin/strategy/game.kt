package strategy

import kotlin.math.hypot
import kotlin.random.Random

data class Vec2(val x: Double, val y: Double) {
    operator fun plus(other: Vec2) = Vec2(x + other.x, y + other.y)
    operator fun minus(other: Vec2) = Vec2(x - other.x, y - other.y)
    operator fun times(scalar: Double) = Vec2(x * scalar, y * scalar)

    fun length(): Double = hypot(x, y)

    fun normalized(): Vec2 {
        val len = length()
        return if (len == 0.0) this else Vec2(x / len, y / len)
    }
}

data class Player(val position: Vec2)

data class Enemy(
    val name: String,
    val position: Vec2,
    val speed: Double
)

data class GameContext(
    val player: Player,
    val deltaTime: Double
)

typealias MovementStrategy = (enemy: Enemy, context: GameContext) -> Enemy

class EnemyController(
    private var movementStrategy: MovementStrategy
) {
    fun changeStrategy(strategy: MovementStrategy) {
        movementStrategy = strategy
    }

    fun update(enemy: Enemy, context: GameContext): Enemy {
        return movementStrategy(enemy, context)
    }
}

val AggressiveMovement: MovementStrategy = { enemy, ctx ->
    val direction = (ctx.player.position - enemy.position).normalized()
    val newPos = enemy.position + direction * enemy.speed * ctx.deltaTime
    enemy.copy(position = newPos)
}

val DefensiveMovement: MovementStrategy = { enemy, ctx ->
    val toPlayer = ctx.player.position - enemy.position
    val distance = toPlayer.length()

    val preferredDistance = 10.0

    val direction = when {
        distance < preferredDistance * 0.8 -> {
            (enemy.position - ctx.player.position).normalized()
        }
        distance > preferredDistance * 1.2 -> {
            (ctx.player.position - enemy.position).normalized()
        }
        else -> {
            // комфортная дистанция — стоим
            Vec2(0.0, 0.0)
        }
    }

    val newPos = enemy.position + direction * enemy.speed * ctx.deltaTime
    enemy.copy(position = newPos)
}

fun randomMovementWithDrift(random: Random = Random.Default): MovementStrategy =
    { enemy, ctx ->
        val randomDir = Vec2(
            random.nextDouble(-1.0, 1.0),
            random.nextDouble(-1.0, 1.0)
        ).normalized()

        val toPlayer = (ctx.player.position - enemy.position).normalized()

        val mixedDir = (randomDir * 0.7 + toPlayer * 0.3).normalized()
        val newPos = enemy.position + mixedDir * enemy.speed * ctx.deltaTime

        enemy.copy(position = newPos)
    }

fun main() {
    val player = Player(position = Vec2(50.0, 50.0))
    val context = GameContext(player = player, deltaTime = 1.0)

    var enemy = Enemy(
        name = "Goblin",
        position = Vec2(0.0, 0.0),
        speed = 5.0
    )

    val controller = EnemyController(AggressiveMovement)

    println("=== Aggressive movement ===")
    repeat(5) { step ->
        enemy = controller.update(enemy, context)
        println("Step $step: ${enemy.name} at ${enemy.position}")
    }

    println("\n=== Defensive movement ===")
    controller.changeStrategy(DefensiveMovement)
    repeat(5) { step ->
        enemy = controller.update(enemy, context)
        println("Step $step: ${enemy.name} at ${enemy.position}")
    }

    println("\n=== Random movement with drift ===")
    controller.changeStrategy(randomMovementWithDrift())
    repeat(5) { step ->
        enemy = controller.update(enemy, context)
        println("Step $step: ${enemy.name} at ${enemy.position}")
    }
}
