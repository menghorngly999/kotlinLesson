package org.example.controllFlow.jumpexpression

fun main() {
    print("Enter Student age: ")
    val age = readln().toInt()

    println(findMyStudentNameByAge(age))
}

data class Student(
    var name : String,
    var age : Int,
)
val list = listOf(
    Student("Nana", age = 20),
    Student("Mary", age = 30),
    Student("John", age = 18),
    Student("John", age = 27),
)

fun findMyStudentNameByAge(age: Int) :String? {
    for(student in list){
        if (student.age == age){
            return "Student Name ${student.name}, Age $age"
        }
    }
    return null
}