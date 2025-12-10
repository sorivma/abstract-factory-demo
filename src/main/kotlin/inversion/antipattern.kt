data class Money(val amount: Long, val currency: String)
data class Receipt(val ok: Boolean, val txId: String?)

class SberpayGateway {
    fun pay(amount: Money): String {
        println("Sberpay: charging ${amount.amount} ${amount.currency}")
        return "sberpay_tx_${System.currentTimeMillis()}"
    }
}

class OrderService {
    private val gateway = SberpayGateway()

    fun placeOrder(total: Money): Receipt {
        val txId = gateway.pay(total)
        return Receipt(ok = true, txId = txId)
    }
}

fun main() {
    val orders = OrderService()
    val receipt = orders.placeOrder(Money(4999, "EUR"))
    println("Order placed (bad): $receipt")
}
