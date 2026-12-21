package org.example.function

/**
 * Account Code
 * 00 -> Saving Account
 * 01 -> Term Deposit Account
 * 02 -> Junior Account
 * 03 -> Loan Account
 */

fun convertAccountCodeToValue (code : String): String{
    return when (code) {
        "00" -> "Saving Account"
        "01" -> "Term Deposit Account"
        "02" -> "Junior Account"
        "03" -> "Loan Account"
        else -> "Invalid Account"
    }
}
fun main() {
    println("Enter your account number".trim())
    val account = readln().trim()
    val accountCode = convertAccountCodeToValue(account)

    println(accountCode)
}