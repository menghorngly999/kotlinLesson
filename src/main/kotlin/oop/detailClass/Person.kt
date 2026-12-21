package org.example.oop.detailClass

import function.getFullName

class Person(
    val name: String,
    val age: Int
) {
    // Data Member or Property
    var firstName: String = "Menghorng"
    var lastName: String = "Ly"
    // Method or behavior
    fun getFullName() = "$firstName $lastName"

}
class Box<T> (val value: T){
    fun displayValue() : T{
        return value
    }
}
fun main() {
    val john = Person("John", 35)

    println(john.name)
    println(john.age)
    println(getFullName("Menghorng","Ly"))

    val box = Box<Person>(john)
    println(box.displayValue().getFullName())
}

