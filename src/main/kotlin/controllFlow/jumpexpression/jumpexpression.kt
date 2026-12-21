package org.example.controllFlow.jumpexpression

fun main() {
    outer@ for (i in 1..3) {
        for (j in 1..3) {
            if (j == 2) continue@outer   // skip to next i
            if (i == 3) break@outer      // exit both loops
            println("i=$i, j=$j")
        }
    }
}