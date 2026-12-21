package org.example.function
val students : MutableList<String> = mutableListOf()
fun insertStudent (name: String){
    students.add(name)
}
fun removeStudent (name: String){
    students.remove(name)
}

fun main() {
    for (i in 1..3) {
        println("$i Enter your name")
        val name = readln()

        insertStudent(name)
    }
    println(students)

    println("Enter your name to remove from students:".trim())
    val student = readln()
    removeStudent(student)

    println(students)
}