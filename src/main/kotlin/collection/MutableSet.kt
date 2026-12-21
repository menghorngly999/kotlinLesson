package org.example.collection

fun main() {
    val items = mutableSetOf("apple","banana", "orange","pear","pear","pearle")
    items.add("apple add")
    println(items)
    println(items.contains("apple"))
    println(items.size)
}