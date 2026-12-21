package org.example.DataType

fun main() {
    val computer : String = "MacBook M3 Pro"
    val emptyString = ""
    val firstName : String = "Ly"
    val lastName : String = "Menghorng"

    println("${firstName.lowercase()} $lastName")

    println(computer.uppercase())
    println(computer.lowercase())
    println(computer[0])
    println(computer.last())
    println(computer.length)
}