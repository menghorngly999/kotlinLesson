package org.example.function

import function.AccountModel
import function.accounts
import kh.com.pheaktra.developer.c6.wk.basic.kotlin.function.AccountStatus


fun filterAccountStatus(status: AccountStatus): List<AccountModel> {
    return accounts.filter { account ->
        account.accountStatus == status
    }
}

fun main() {
    val accountList = filterAccountStatus(AccountStatus.PENDING)
    println(accountList)
}