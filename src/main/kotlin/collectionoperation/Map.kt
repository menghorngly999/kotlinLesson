package org.example.collectionoperation


data class User(
    val id: Int,
    val username: String,
    val age: Int
)
data class Student(
    val id: Int,
    val username: String,
)

fun main() {
    val list = listOf<User>(
        User(id=1, username="Meng", age=20),
        User(id=2, username="Horng", age=21),
        User(id=3, username="Vanda", age=22),
    )
    val studentList = list.map{user ->
        Student(id = user.id, username = user.username)
    }
    println(list)
    println(studentList)
}