package openClosed

enum class DiscountType { NONE, NEW_YEAR, VIP }

class BasicDiscountCalculator {
    fun finalPrice(base: Double, type: DiscountType): Double =
        when (type) {
            DiscountType.NONE     -> base
            DiscountType.NEW_YEAR -> base * 0.9
            DiscountType.VIP      -> base * 0.8
        }
}

fun main() {
    val calc = BasicDiscountCalculator()
    val base = 1000.0
    println(calc.finalPrice(base, DiscountType.NONE))
    println(calc.finalPrice(base, DiscountType.NEW_YEAR))
    println(calc.finalPrice(base, DiscountType.VIP))
}
