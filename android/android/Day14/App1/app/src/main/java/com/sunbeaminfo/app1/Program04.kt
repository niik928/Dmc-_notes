package com.sunbeaminfo.app1

fun main() {
    var choice = 1

    var result = when (choice) {
        1 -> "One"
        2 -> "Two"
        3 -> "Three"
        else -> "Wrong choice..."
    }
    println("result = case $result selected")
}