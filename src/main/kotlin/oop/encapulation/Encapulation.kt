package org.example.oop.encapulation
open class BankAccount(){
    private var balance: Double = 0.0
    protected var accountNo : Int = 0

    private fun updateBalance(){
        balance = 1000.0
    }
    protected fun updateAccountNo(account: Int){
        accountNo = account
    }
}
class JuniorAccount(): BankAccount(){
    fun showAccountNo(){
        println(accountNo)
    }

}
fun main() {
    val bankAccount = BankAccount()
}