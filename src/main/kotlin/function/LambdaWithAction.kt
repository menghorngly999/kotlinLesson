package org.example.function

import function.AccountModel
import function.accounts

fun loopBankAccount(
    accountList: List<AccountModel>,
    action: (account: AccountModel)-> Unit
){
    for (account in accountList){
        action(account)
    }
}

//fun getRequestApi(
//     body : String,
//     onFailure: (ErrorCode : String, ErrorMessage: String)-> Unit
//     onSuccess:
//){}
fun main() {
    val list = accounts

    loopBankAccount(
        accountList = list,
        action = { account->
            println(account)

        }
    )
}