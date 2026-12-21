package org.example.controllFlow.jumpexpression

fun main() {
    val  accountType = listOf<String>(
        "Saving",
        "Term Deposit",
        "Monthly Deposit",
        "Junior"
    )
    for (account in accountType) {
        if (account.lowercase()== "Term Deposit") {
            continue
        }
        println("$account")
    }

}