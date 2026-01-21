package com.sunbeaminfo.app1


fun main(){
    var arr = Array<Int>(5){0}
    for (ele in arr)
        print("$ele, ")
    println()

    println("Element at index 2 = ${arr[2]}")
    println("Element at index 6 = ${arr[6]}")

}

fun main2() {
    var arr = arrayOf(1,2,3,4,5)
    for(i in 0 until arr.size)
        println("elemnt at index $i = ${arr[i]}")

    println("Using for-each ->")
    for(element in arr)
        println("element = $element")

    println("for with index -> ")
    for((i,ele) in arr.withIndex()){
        println("element at index $i = $ele")
    }
}