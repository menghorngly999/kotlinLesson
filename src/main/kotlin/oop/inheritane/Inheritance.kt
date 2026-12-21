package org.example.oop.inheritane

open class Computer(){
    var modelName : String=""
    var company: String=""
    var cpu: String =""
    var ram : Int = 0
    var serialNumber : String=""
    var size : String=""
    var storage : String=""
    var os : String=""
    var gpu: String=""

    fun boot() {
        println("Booting...")
    }
    fun shutDown(){
        println("Shutting down...")
    }

}
class MacBook : Computer(){
    val npu : String=""
    val usb : String=""
    val screen : String=""

    fun checkRam(){
        if (ram <= 0){
            throw Exception("Ram doesn't exist")
        }
        println("Ram is: ${ram}")
    }
}

class Lenovo : Computer(){
    var hdmi : String=""
}

fun main() {
    val computer = Computer()
    val macBook = MacBook()
    macBook.boot()
}