package org.example.oop.abstraction

abstract class Vehicle{
    lateinit var model: String
    lateinit var code: String
    lateinit var plateNumber: String
    lateinit var brand: String
    abstract var maxSpeed : Int
    abstract var minSpeed: Int

    abstract fun start()

    abstract fun turnLeft()

    abstract fun turnRight()

    abstract fun update()

    fun drive(){
        println("$model driving")
    }
    fun onBreak(){
        println("$model break")
    }
    fun stop(){
        println("$model stopped")
    }

}
class Bus(
    override var maxSpeed: Int,
    override var minSpeed: Int
) : Vehicle()
{
    override fun start() {
        println("Bus is starting...")
    }

    override fun turnLeft() {
        TODO("Not yet implemented")
    }

    override fun turnRight() {
        TODO("Not yet implemented")
    }

    override fun update() {
        TODO("Not yet implemented")
    }

}
class MotoCycle(
    override var maxSpeed: Int,
    override var minSpeed: Int
) : Vehicle()
{
    override fun start() {
        println("MotoCycle ${this.model}is starting...")
    }

    override fun turnLeft() {
        TODO("Not yet implemented")
    }

    override fun turnRight() {
        TODO("Not yet implemented")
    }

    override fun update() {
        TODO("Not yet implemented")
    }
}

fun main() {
    val motoCycle = MotoCycle(
        maxSpeed = 110,
        minSpeed = 10,
    )
    motoCycle.model = "PCX"
    motoCycle.brand = "Honda"
    motoCycle.code = "PCX222"

    motoCycle.start()
}