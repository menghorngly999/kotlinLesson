package org.example.controllFlow

fun main() {
//    val isNotificationAllow =false
//
//    if (isNotificationAllow) {
//        println("Notification is allowed")
//    }else{
//        println("Notification is not allowed")
//    }


    val score: Int = 90

    calculateGrade(score)
}

/**
 * Score (0-10)
 * Score > 5 = pass
 * Score < 5 = Fail
 */

fun checkScore(score: Int) {
    //Start from 5 is passed
    if (score >= 5){
        println("Passed")
    }else{
        println("Failed")
    }
}

/**
 * Student's Score must from 0 -100
 * - Greater than or equal 90 is A
 * - Greater than or equal 80 $$ less than 90 is B
 * - Greater than or equal 70 $$ less than 80 is B
 * - Greater than or equal 60 $$ less than 70 is B
 * - Greater than or equal 50 $$ less than 60 is B
 * - Less than 50 is Fail
 */

fun calculateGrade(score: Int) {
    if (score ==100){
        println("Invalid Score")
        return
    }

    if (score >=90){
        println("A")
    }else if(score >=80){
        println("B")
    }else if (score >=70){
        println("C")
    }else if (score >=60){
        println("D")
    }else if (score >=50){
        println("E")
    }else{
        println("F")
    }
}

// .. Two Dot is range

fun calculateGradeWithWhen (score: Int) {
    when(score){
        in 90..100 -> println("A")
        in 80..89 -> println("B")
        in 70..79 -> println("C")
        in 60..69 -> println("D")
        in 50..59 -> println("E")
        in 0..49 -> println("F")
        else -> println("Invalid Score")
    }
}
fun calculateGradeWithWhen1 (score: Int) {
    val grade =when {
        score >= 90 ->"A"
        score >= 80 ->"B"
        score >= 70 ->"C"
        score >= 60 ->"D"
        score >= 50 ->"E"
        score <  50 ->"F"
        else  -> "Invalid Score"
    }
}









