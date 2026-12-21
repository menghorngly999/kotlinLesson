package org.example.oop.detailClass

/**
 * Init payment in backing industry
 */
class InitPayment (
     receiverAccountNo : String,
     receiverAccountName : String,
     senderAccountNo : String,
     senderAccountName : String,
     amount: Double,
     currencyCode: String,
     feeAmount : Double = 0.0
){
    val totalAmount = amount + feeAmount
    init {
        if (receiverAccountNo.length != 8) {
            throw IllegalArgumentException("receiver account does not have 8 digits ")
        }
        if (senderAccountNo.length != 8) {
            throw IllegalArgumentException("Sender account does not have 8 digits ")
        }
        if (receiverAccountName.isEmpty()) {
            throw IllegalArgumentException("receiver account name is empty")
        }
        if (amount < 0.0) {
            throw IllegalArgumentException("Amount must greater than 0")
        }
        if (currencyCode.isEmpty()) {
            throw IllegalArgumentException("Currency code is empty")
        }
        if (currencyCode !="KHR" && currencyCode != "USD") {
            throw IllegalArgumentException("Currency code is not match the format")
        }
        if (senderAccountName.isEmpty()) {
            throw IllegalArgumentException("Sender account name is empty")
        }
    }
}

fun main() {
    val payment = InitPayment(
        receiverAccountNo = "12345678",
        receiverAccountName = "Menghorng Ly",
        senderAccountNo = "90182735",
        senderAccountName = "Pheaktra",
        amount = 0.0,
        currencyCode = "USD",
    )
}