package function


//fun getFullName(firstName: String, lastName: String): String {
//    return "$firstName $lastName"
//}
fun getFullName(firstName: String, lastName: String) = "$firstName $lastName"

fun main() {
    val fullName = getFullName("Pheaktra", "Developer")
    println(fullName)
}