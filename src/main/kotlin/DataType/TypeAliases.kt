package org.example.DataType

import java.math.BigDecimal
typealias Money = BigDecimal
typealias Username = String
typealias Password = String
typealias Result = (ByteArray)-> Unit
fun main() {
    val transactionAmount : Money = BigDecimal("10000.00")
    val username: Username ="Menghorng"
    val password: Password = "Menghorng123"


}