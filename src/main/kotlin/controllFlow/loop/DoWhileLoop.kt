package org.example.controllFlow.loop

fun main() {
    do {
        println("Enter Your Username")
        val username: String = readln()
        println("Enter Your Password")
        val password: String = readln()
    }while (username != "Menghorng" || password != "123")

    println("Login Successful")
}