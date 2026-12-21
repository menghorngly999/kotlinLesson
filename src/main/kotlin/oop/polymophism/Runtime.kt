package org.example.oop.polymophism

import function.AccountModel
import function.AccountType
import kh.com.pheaktra.developer.c6.wk.basic.kotlin.function.AccountStatus
import java.util.Currency

open class Payment {
    open var transactionAmount: Double = 0.0
    open lateinit var transactionCurrency: String
    open lateinit var senderAccount: String
    open lateinit var senderAccountNo: String
    open lateinit var receiverAccountName: String
    open lateinit var receiverAccountNo: String
    open var fee: Double= 0.0

    open fun checkAvailableBalance(account: AccountModel) {
        println("Parent class implementation")
        val amount = transactionAmount + fee
        if (account.availableBalance < amount) {
            throw IllegalArgumentException("Not enough balance.")
        }
    }
}

class CardPayment(): Payment(){
    override var transactionAmount: Double
        get() = super.transactionAmount
        set(value){
            super.transactionAmount = value
        }
    var bankFee : Double = 0.0
    var visaFee : Double = 0.0

    override fun checkAvailableBalance(account: AccountModel) {
        super.checkAvailableBalance(account)
        println("Subclass Own Implementation")
        val totalAmount = transactionAmount + bankFee + visaFee
        println("Total Amount is $totalAmount")
        if (account.availableBalance < totalAmount) {
            throw IllegalArgumentException("Not enough balance.")
        }
    }
}

fun main() {
    val cardPayment = CardPayment()
    cardPayment.transactionAmount = 1000.0
    cardPayment.transactionCurrency = "USD"
    cardPayment.bankFee = 1000.0 * 0.1/100
    cardPayment.visaFee = 1000.0 * 0.01/100

    println("===> Bank Fee ${cardPayment.bankFee}")
    println("===> Visa Fee ${cardPayment.visaFee}")
    cardPayment.checkAvailableBalance(account)
}
val account = AccountModel(
    accountId = "ACC001",
    accountNumber = "001234567890",
    accountName = "Personal Savings Account",
    accountType = AccountType.SAVING,
    accountStatus = AccountStatus.ACTIVE,

    availableBalance = 5250.75,
    currentBalance = 5500.75,
    holdBalance = 250.00,
    currency = "USD",

    interestRate = 1.50,
    accruedInterest = 45.25,

    customerId = "CUS001",
    customerName = "John Smith",

    branchCode = "B001",
    branchName = "Phnom Penh Main Branch",

    dailyTransferLimit = 10000.00,
    monthlyTransferLimit = 100000.00,
    minimumBalance = 10.00,

    isPrimary = true,
    isJointAccount = false,
    isDebitCardEnabled = true,
    isOnlineBankingEnabled = true,

    openedDate = "2023-01-15",
    maturityDate = null,
    lastTransactionDate = "2026-11-28",

    description = "Personal savings account for daily banking transactions.",
    createdAt = "2023-01-15T08:30:00",
    updatedAt = "2026-11-28T14:20:00"
)