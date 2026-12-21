package org.example.oop.detailClass

class Teacher( val fullName: String) {
    constructor(firstName: String, lastName: String) : this(
        fullName = "$firstName $lastName"
    ) {
        if(firstName.isEmpty() || lastName.isEmpty()) {
            throw IllegalArgumentException("First name must ")
        }
    }
    fun showName(){
        println(fullName)
    }
}

fun main() {
    val tra = Teacher("Pheaktra Developer")
    println(tra.showName())
}