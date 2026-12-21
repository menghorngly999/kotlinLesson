package org.example.collectionoperation

import org.example.controllFlow.jumpexpression.Student

fun main() {
    //Perform forEach & forEachIndex with List
    //    forEachWithList()
    //Perform forEach & forEachIndex with Set
    forEachWithSet()

    //Perform forEach & forEachIndex with Map
}

/**
 * List forEach
 */
fun forEachWithList(){
    val students = listOf<String>("Channa", "John Doe", "Vatthanak")
    students.forEach {student ->
        if(student == "John Doe" ) {
            println("Fired")
        }
    }
    students.forEachIndexed { index, student ->
        println("Index $index is $student")
    }
}

/**
 * Set forEach
 */
fun forEachWithSet(){
    val students = setOf<String>("Channa", "John Doe","John Doe" ,"Vatthanak")
    students.forEach {student ->
        if(student == "John Doe" ) {
            println("Fired")
        }
    }
    students.forEachIndexed { index, student ->
        println("Index $index is $student")
    }
}

/**
 * Map forEach
 */
fun forEachWithMap(){
    val students = mapOf<String, Any>(
        "name" to "Menghorng",
        "age" to 21,
        "grade" to "A",
        "Skill" to "Android"
    )
    students.forEach {(key, value) ->
        println("$key is $value")
    }
    students.forEach { (key, value )->
        println("$key is $value")
    }
}

