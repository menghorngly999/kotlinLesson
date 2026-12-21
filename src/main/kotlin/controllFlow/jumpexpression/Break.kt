package org.example.controllFlow.jumpexpression

fun main() {
    val students = arrayOf<String>("Pheaktra", "Bona", "Menghorng","Rathana")
    var findMyStudentName= ""


    for (student in students) {
        if(student.lowercase()== "bona"){
            findMyStudentName = student

        }
        println("Found student: $student")
    }
    println("Student found: $findMyStudentName")
}