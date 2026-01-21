package com.sunbeaminfo.app1

fun main() {
  //for(int i = 0; i<5; i++)

    for(i in 0..10 step 2)
        print("$i, ")

    println()

    for(i in 0 until 10)
        print("$i, ")

    println()

    for(i in 10 downTo  1)
        print("$i, ")

    println()

    for(i in 10 downTo  1 step 2)
        print("$i, ")
}