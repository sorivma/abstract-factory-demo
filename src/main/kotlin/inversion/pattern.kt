package inversion

data class Money(val amount: Long, val currency: String)
data class Receipt(val ok: Boolean, val txId: String?)

interface PaymentProcessor {
    fun charge(amount: Money): Receipt
}

class OrderService(private val payments: PaymentProcessor) {
    fun placeOrder(total: Money): Receipt = payments.charge(total)
}

class SberPayProcessor : PaymentProcessor {
    override fun charge(amount: Money): Receipt {
        println("SberPay: charging ${amount.amount} ${amount.currency}")
        val txId = "sberpay_tx_${System.currentTimeMillis()}"
        return Receipt(ok = true, txId = txId)
    }
}

class VTBProcessor : PaymentProcessor {
    override fun charge(amount: Money): Receipt {
        println("VTB: charging ${amount.amount} ${amount.currency}")
        val txId = "vtb_tx_${System.currentTimeMillis()}"
        return Receipt(ok = true, txId = txId)
    }
}

fun main() {
    val processor: PaymentProcessor = VTBProcessor()
    val orders = OrderService(processor)
    val receipt = orders.placeOrder(Money(2999, "EUR"))
    println("Order placed (good): $receipt")
}
