package org.example.oop.detailClass


class Product(
    val productName: String,
    val price : Double,
    val currency: String,
    val id: Int,
    val code: String,
    val size: String,
    val expireDate: String,
)
fun main() {
    val product = Product(
        productName = "Mac Book Pro",
        price = 1200.00,
        currency = "USD",
        id = 12345,
        code = "2134556321",
        size = "15",
        expireDate = "20270101"
    )

    println(product.productName)
}