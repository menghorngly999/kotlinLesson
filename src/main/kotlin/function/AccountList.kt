package function

import kh.com.pheaktra.developer.c6.wk.basic.kotlin.function.AccountStatus

val accounts = listOf(
    AccountModel(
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
    ),

    AccountModel(
        accountId = "ACC002",
        accountNumber = "001234567891",
        accountName = "Premium Fixed Deposit",
        accountType = AccountType.DEPOSIT,
        accountStatus = AccountStatus.ACTIVE,

        availableBalance = 0.00,
        currentBalance = 20000.00,
        holdBalance = 20000.00,
        currency = "USD",

        interestRate = 4.50,
        accruedInterest = 450.00,

        customerId = "CUS001",
        customerName = "John Smith",

        branchCode = "B001",
        branchName = "Phnom Penh Main Branch",

        dailyTransferLimit = 0.00,
        monthlyTransferLimit = 0.00,
        minimumBalance = 1000.00,

        isPrimary = false,
        isJointAccount = false,
        isDebitCardEnabled = false,
        isOnlineBankingEnabled = true,

        openedDate = "2026-01-01",
        maturityDate = "2027-01-01",
        lastTransactionDate = "2026-01-01",

        description = "12-month fixed deposit account with competitive interest.",
        createdAt = "2026-01-01T09:00:00",
        updatedAt = "2026-11-01T10:00:00"
    ),

    AccountModel(
        accountId = "ACC003",
        accountNumber = "001234567892",
        accountName = "Monthly Payday Account",
        accountType = AccountType.PAYDAY_ACCOUNT,
        accountStatus = AccountStatus.ACTIVE,

        availableBalance = 3200.00,
        currentBalance = 3200.00,
        holdBalance = 0.00,
        currency = "USD",

        interestRate = 0.75,
        accruedInterest = 12.50,

        customerId = "CUS001",
        customerName = "John Smith",

        branchCode = "B002",
        branchName = "BKK Branch",

        dailyTransferLimit = 5000.00,
        monthlyTransferLimit = 50000.00,
        minimumBalance = 0.00,

        isPrimary = false,
        isJointAccount = false,
        isDebitCardEnabled = true,
        isOnlineBankingEnabled = true,

        openedDate = "2024-06-10",
        maturityDate = null,
        lastTransactionDate = "2026-11-27",

        description = "Salary account for receiving monthly payroll payments.",
        createdAt = "2024-06-10T08:00:00",
        updatedAt = "2026-11-27T16:30:00"
    ),

    AccountModel(
        accountId = "ACC004",
        accountNumber = "001234567893",
        accountName = "KHR Savings Account",
        accountType = AccountType.SAVING,
        accountStatus = AccountStatus.ACTIVE,

        availableBalance = 12000000.00,
        currentBalance = 12500000.00,
        holdBalance = 500000.00,
        currency = "KHR",

        interestRate = 1.25,
        accruedInterest = 85000.00,

        customerId = "CUS001",
        customerName = "John Smith",

        branchCode = "B003",
        branchName = "Sen Sok Branch",

        dailyTransferLimit = 20000000.00,
        monthlyTransferLimit = 200000000.00,
        minimumBalance = 50000.00,

        isPrimary = false,
        isJointAccount = true,
        isDebitCardEnabled = true,
        isOnlineBankingEnabled = true,

        openedDate = "2022-08-20",
        maturityDate = null,
        lastTransactionDate = "2026-11-26",

        description = "KHR savings account for local currency transactions.",
        createdAt = "2022-08-20T10:00:00",
        updatedAt = "2026-11-26T11:15:00"
    ),

    AccountModel(
        accountId = "ACC005",
        accountNumber = "001234567894",
        accountName = "Short Term Deposit",
        accountType = AccountType.DEPOSIT,
        accountStatus = AccountStatus.PENDING,

        availableBalance = 0.00,
        currentBalance = 5000.00,
        holdBalance = 5000.00,
        currency = "USD",

        interestRate = 3.25,
        accruedInterest = 0.00,

        customerId = "CUS001",
        customerName = "John Smith",

        branchCode = "B001",
        branchName = "Phnom Penh Main Branch",

        dailyTransferLimit = 0.00,
        monthlyTransferLimit = 0.00,
        minimumBalance = 5000.00,

        isPrimary = false,
        isJointAccount = false,
        isDebitCardEnabled = false,
        isOnlineBankingEnabled = true,

        openedDate = "2026-11-29",
        maturityDate = "2027-05-29",
        lastTransactionDate = null,

        description = "Six-month fixed deposit account awaiting activation.",
        createdAt = "2026-11-29T09:00:00",
        updatedAt = "2026-11-29T09:00:00"
    )
)