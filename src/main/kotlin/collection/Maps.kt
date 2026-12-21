package org.example.collection

fun main() {
    val map = mapOf<String, String>(
        "name" to "John",
        "username" to "johndoe",
        "age" to "21",
        "address" to "New York",
    )

    println(map["name"])
    println(map["username"])
    println(map.getValue("username"))
    println(map.size)
    println(map.entries)

}