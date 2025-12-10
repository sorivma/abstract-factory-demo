package facade

class CardValidator {
    fun validate(card: Card): Boolean =
        card.number.length == 16 && card.cvv.length == 3
}

class PaymentLogger {
    fun log(message: String) = println("[LOG] $message")
}

class BonusService {
    fun addBonus(userId: Int, amount: Double) =
        println("Added ${amount * 0.01} bonus points to user $userId")
}

data class Card(val number: String, val cvv: String)

class PaymentFacade(
    private val validator: CardValidator = CardValidator(),
    private val logger: PaymentLogger = PaymentLogger(),
    private val bonusService: BonusService = BonusService()
) {

    fun pay(userId: Int, card: Card, amount: Double): Boolean {
        logger.log("Starting payment of $$amount")

        if (!validator.validate(card)) {
            logger.log("Invalid card")
            return false
        }

        // Имитация оплаты
        logger.log("Processing payment…")
        Thread.sleep(300)

        bonusService.addBonus(userId, amount)
        logger.log("Payment successful")

        return true
    }
}

fun main() {
    val facade = PaymentFacade()

    val card = Card("1234567812345678", "123")

    facade.pay(userId = 42, card = card, amount = 199.99)
}
