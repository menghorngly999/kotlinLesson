package org.example.oop.polymophism

class Calculate {
    fun plus(x: Int, y: Int) :Int{
        return x + y
    }
    fun plus(x: Float, y: Float) : Float{
        return x + y
    }
    fun plus(x: Double, y: Double) : Double{
        return x + y
    }
    fun plus(x: Double, y: Float) : Double {
        return  x + y
    }
    fun plus(x: Int,y: Float):Float{
        return x + y
    }
    fun plus(x: Float,y: Int):Float{
        return x + y
    }

    fun main() {
        val plus = org.example.function.plus(2, 3)
        println(plus)
    }
}