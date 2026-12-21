package org.example.collection


data class User(
    val name: String,
    val username: String,
    val age: Int,
    val address: String,
)
fun main() {
    val maps = mutableMapOf(
        "name" to "John",
        "username" to "johndoe",
        "age" to 21,
        "address" to "New York",
    )
//    maps["score"] = 12
//    maps.merge("name", "john"){old, new -> "$old $new"}
//    println(maps.entries)

    val user = convertMapToObject(maps = maps)
    println(user)
}
fun convertMapToObject(maps: Map<String, Any>):  User{
    val user = User(
        name = maps["name"] as String,
        username = maps["username"] as String,
        age = maps["age"] as Int,
        address = maps["address"] as String,
    )
    return user

}