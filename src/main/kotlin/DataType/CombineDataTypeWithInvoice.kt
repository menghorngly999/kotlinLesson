package org.example.DataType

import java.util.Currency

/**
 * 1. Watermelon
 * 2. 2.0Kg
 * 3. Price = 2
 * 4. Currency =USD
 * 5. Made In = Cambodia
 * 6. Mart = Preaktra Developer Mart
 * 7. Quantity = 3
 * */
fun main() {
    val productName: String = "Watermelon"
    val weight: Float = 2.0F
    val price : Double = 3.0
    val currency: String = "USD"
    val productCode : String ="Cambodia"
    val martName = "Preaktra Dveloper Mart"
    val quantity : Int= 3
    val isExpired : Boolean = false

    val invoice ="""
        Invoice 
        ====================================================
        Product Name :          $productName
        Weight :                $weight Kg
        Price :                 $price $currency
        Product Code :          $productCode
        MartName :              $martName
        Quantity :              $quantity
        Expired :               ${if(isExpired) "Yes" else "No"}
        ====================================================
        Total Weight :          ${weight*quantity} Kg
        Total Amount :          ${price*quantity} $currency
    """.trimIndent()


    println(invoice)
}