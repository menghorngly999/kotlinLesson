package org.example.function

val names = listOf<String>("John", "Denise", "Jan","KiKa")

fun getMatchName(name:String, onResult:(String)->Unit){
    for (item in names){
        if (item.equals(name, ignoreCase = true)){
            onResult(name)
            return
        }
    }
    onResult("Name is not found")
}

fun main() {
    getMatchName(
        name = "John",
        onResult = {name->
            println(name)
        }
    )
    getMatchName("KiKa"){
        println(it)
    }
}