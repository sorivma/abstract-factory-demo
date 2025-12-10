package singleton

enum class ArcaneSpellbook {
    INSTANCE;

    private val spells = mutableMapOf<String, String>()

    init {
        // Pre-register ancient spells
        spells["fireball"] = "A blazing sphere of flame"
        spells["teleport"] = "Instantly move to a known location"
    }

    fun learnSpell(name: String, description: String) {
        spells[name.lowercase()] = description
    }

    fun cast(name: String): String {
        return spells[name.lowercase()]
            ?: "The spell '$name' is unknown to mortal minds."
    }

    fun allSpells(): Map<String, String> = spells.toMap()
}

fun main() {
    // Access the singleton
    val book = ArcaneSpellbook.INSTANCE

    println("=== Arcane Spellbook Demo ===\n")

    println("Initial spells:")
    book.allSpells().forEach { (name, desc) ->
        println("• $name — $desc")
    }

    println("\nLearning new spells...")
    book.learnSpell("shield", "Creates a shimmering protective barrier")
    book.learnSpell("frostbolt", "A shard of freezing magic that chills enemies")

    println("\nCasting spells:")
    println("Fireball → ${book.cast("fireball")}")
    println("Shield → ${book.cast("shield")}")
    println("Unknown → ${book.cast("resurrection")}")

    println("\nAll spells known now:")
    book.allSpells().forEach { (name, desc) ->
        println("• $name — $desc")
    }


}


