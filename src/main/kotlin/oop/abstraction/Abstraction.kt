package org.example.oop.abstraction

import function.AccountModel
import function.AccountType
import kh.com.pheaktra.developer.c6.wk.basic.kotlin.function.AccountStatus
import org.example.oop.polymophism.Payment
typealias OnSuccess = (message : String) -> Unit
typealias OnFailure = (errorCode: String, errorMessage: String) -> Unit
abstract class PaymentProcessor {
    abstract fun process(
        amount: Double,
        senderAccountNo: String,
        receiverAccountNo: String,
        onFailure : (errorCode: String, errorMessage: String) -> Unit,
        onSuccess : (message : String) -> Unit
    )
}

class OwnAccountTransfer : PaymentProcessor() {
    override fun process(
        amount: Double,
        senderAccountNo: String,
        receiverAccountNo: String,
        onFailure: OnFailure,
        onSuccess: OnSuccess
    ) {
        if (amount <= 0){
            onFailure( "0001", "Amount must be greater than zero")
            return
        }
        if (amount > account.availableBalance){
            onFailure( "0002", "Not enough balance.")
            return
        }
        if (senderAccountNo.isEmpty()){
            onFailure( "0003", "SenderAccount No must not be empty")
            return
        }
        if (receiverAccountNo.isEmpty()){
            onFailure( "0004", "ReceiverAccount No must not be empty")
            return
        }

        val message = """
            You transfer $amount
            to account.$senderAccountNo
        """.trimIndent()
        onSuccess( message )
    }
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

fun main() {
    val ownAccountTransfer = OwnAccountTransfer()
    ownAccountTransfer.process(
        amount = 5000.0,
        senderAccountNo = "12345678",
        receiverAccountNo = "98765432",
        onFailure = {errorCode, errorMessage ->
            println("errorCode: $errorCode, errorMessage: $errorMessage")
        },
        onSuccess = {message ->
            println("message: $message")
        }
    )
}