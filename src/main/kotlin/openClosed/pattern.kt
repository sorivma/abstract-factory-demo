package openClosed

interface DiscountStrategy {
    fun applyTo(amount: Double): Double
}

class NoDiscount : DiscountStrategy {
    override fun applyTo(amount: Double) = amount
}

class NewYearDiscount : DiscountStrategy {
    override fun applyTo(amount: Double) = amount * 0.90
}

class VipDiscount : DiscountStrategy {
    override fun applyTo(amount: Double) = amount * 0.80
}

private class DiscountCalculator(private val policy: DiscountStrategy) {
    fun finalPrice(base: Double): Double = policy.applyTo(base)
}

fun main() {
    val base = 1000.0
    println(DiscountCalculator(NoDiscount()).finalPrice(base))
    println(DiscountCalculator(NewYearDiscount()).finalPrice(base))
    println(DiscountCalculator(VipDiscount()).finalPrice(base))
}
