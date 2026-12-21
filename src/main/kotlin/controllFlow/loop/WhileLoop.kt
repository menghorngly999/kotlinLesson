package org.example.controllFlow.loop

fun main() {
    var retry = 3

    while(retry> 0) {
        println(retry)
        retry--
    }
    println("While loop is done")
}