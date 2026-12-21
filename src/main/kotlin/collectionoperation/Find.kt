package org.example.collectionoperation

import jdk.internal.org.jline.keymap.KeyMap.key

fun main() {
    val account = accounts.find {
        account -> account.accountStatus == "FREEZE"
    }
    accounts.firstOrNull()
    println(account)
}