package org.example.collectionoperation


data class Account(
    val accountNumber: String,
    val accountName: String,
    val accountType : String,
    val accountStatus: String,
    val availableBalance : Double,

)

val accounts = arrayOf(
    Account(
        accountNumber = "001234567890",
        accountName = "Personal Savings Account",
        accountType = "Saving",
        accountStatus = "ACTIVE",
        availableBalance = 1250.50
    ),
    Account(
        accountNumber = "001234567891",
        accountName = "Business Savings Account",
        accountType = "Saving",
        accountStatus = "ACTIVE",
        availableBalance = 8500.00
    ),
    Account(
        accountNumber = "001234567892",
        accountName = "Emergency Savings Account",
        accountType = "Saving",
        accountStatus = "ACTIVE",
        availableBalance = 3200.75
    ),
    Account(
        accountNumber = "001234567893",
        accountName = "USD Fixed Deposit",
        accountType = "Deposit",
        accountStatus = "ACTIVE",
        availableBalance = 10000.00
    ),
    Account(
        accountNumber = "001234567894",
        accountName = "KHR Fixed Deposit",
        accountType = "Deposit",
        accountStatus = "ACTIVE",
        availableBalance = 25000000.00
    ),
    Account(
        accountNumber = "001234567895",
        accountName = "12 Months Fixed Deposit",
        accountType = "Deposit",
        accountStatus = "ACTIVE",
        availableBalance = 5000.00
    ),
    Account(
        accountNumber = "001234567896",
        accountName = "Monthly Payday Account",
        accountType = "Payroll",
        accountStatus = "ACTIVE",
        availableBalance = 2500.00
    ),
    Account(
        accountNumber = "001234567897",
        accountName = "Salary Account",
        accountType = "Payroll",
        accountStatus = "ACTIVE",
        availableBalance = 1800.50
    ),
    Account(
        accountNumber = "001234567898",
        accountName = "Payroll Account",
        accountType = "Payroll",
        accountStatus = "INACTIVE",
        availableBalance = 0.00
    ),
    Account(
        accountNumber = "001234567899",
        accountName = "Employee Payday Account",
        accountType = "Payroll",
        accountStatus = "INACTIVE",
        availableBalance = 4200.25
    )
)
fun main() {
    val payrollAccounts = accounts.filter {
        account -> account.accountType == "Payroll"&& account.accountStatus == "INACTIVE"
    }

    println(payrollAccounts.size)
    println(payrollAccounts)
}