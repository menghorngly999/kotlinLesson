package org.example.oop.polymophism

fun main() {
    val calculate = Calculate()

    val result1 = calculate.plus(23.00,2f  )
    val result2 = calculate.plus(23,3f  )

    println(result1)
    println(result2)
}