package function

import kh.com.pheaktra.developer.c6.wk.basic.kotlin.function.AccountStatus

data class AccountModel(
    val accountId: String,
    val accountNumber: String,
    val accountName: String,
    val accountType: AccountType,
    val accountStatus: AccountStatus,

    // Account balance
    val availableBalance: Double,
    val currentBalance: Double,
    val holdBalance: Double,
    val currency: String,

    // Interest information
    val interestRate: Double,
    val accruedInterest: Double,

    // Account owner
    val customerId: String,
    val customerName: String,

    // Branch information
    val branchCode: String,
    val branchName: String,

    // Account limits
    val dailyTransferLimit: Double,
    val monthlyTransferLimit: Double,
    val minimumBalance: Double,

    // Account settings
    val isPrimary: Boolean,
    val isJointAccount: Boolean,
    val isDebitCardEnabled: Boolean,
    val isOnlineBankingEnabled: Boolean,

    // Dates
    val openedDate: String,
    val maturityDate: String?,
    val lastTransactionDate: String?,

    // Additional information
    val description: String,
    val createdAt: String,
    val updatedAt: String
)
