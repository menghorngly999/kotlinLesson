package org.example.function

/**
 * Plus
 */
fun plus(x: Int, y: Int) :Int{
    return x + y
}
fun plus(x: Float, y: Float) : Float{
    return x + y
}
fun plus(x: Double, y: Double) : Double{
    return x + y
}
fun plus(x: Int,y: Float):Float{
    return x + y
}
fun plus(x: Float,y: Int):Float{
    return x + y
}

fun main() {
    val plus = plus(2,3)
    println(plus)
}